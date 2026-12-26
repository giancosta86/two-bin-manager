package info.gianlucacosta.twobinmanager

import info.gianlucacosta.twobinmanager.db.{DbConnection, DbProblemRepository, DbSolutionRepository}

import java.nio.file.{Files, Path, Paths}

/**
  * Simplifies access to the application's database
  */
object AppDb {
  val DbFile: Path =
    Directories.StorageDirectory
      .resolve("db")

  val DbConnection: DbConnection = {
    val ddlSetupMode: String =
      if (dbExists)
        "none"
      else
        "create"

    new DbConnection(
      "javax.persistence.jdbc.url" -> s"jdbc:hsqldb:file:${DbFile}",
      "hibernate.show_sql" -> (!AppInfo.release).toString,
      "format_sql" -> (!AppInfo.release).toString,
      "hibernate.hbm2ddl.auto" -> ddlSetupMode
    )
  }

  lazy val problemRepository =
    new DbProblemRepository(DbConnection.entityManagerFactory)

  lazy val solutionRepository =
    new DbSolutionRepository(DbConnection.entityManagerFactory)


  private def dbExists: Boolean = {
    val absoluteDbPath =
      DbFile.toAbsolutePath

    val dbTempDirectory =
      Paths.get(
        absoluteDbPath.toString + ".tmp"
      )

    val dbLogFile =
      Paths.get(
        absoluteDbPath.toString + ".log"
      )

    val dbScriptFile =
      Paths.get(
        absoluteDbPath.toString + ".script"
      )

    val dbPropertiesFile =
      Paths.get(
        absoluteDbPath.toString + ".properties"
      )

    Files.isDirectory(dbTempDirectory) ||
      Files.isRegularFile(dbLogFile) ||
      Files.isRegularFile(dbScriptFile) ||
      Files.isRegularFile(dbPropertiesFile)
  }
}
