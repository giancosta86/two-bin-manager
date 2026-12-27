package info.gianlucacosta.twobinmanager.importers

import java.nio.file.{FileAlreadyExistsException, Files, Path, Paths}
import info.gianlucacosta.twobinmanager.Directories
import info.gianlucacosta.twobinmanager.sdk.importers.Importer
import info.gianlucacosta.twobinmanager.sdk.io.OutputWriter
import info.gianlucacosta.twobinpack.io.repositories.{ProblemRepository, SolutionRepository}

/**
  * Imports plugin JAR files
  */
class PluginImporter extends Importer {
  override def canImport(file: Path): Boolean =
    file.getFileName.toString.toLowerCase.endsWith(".jar")

  override def importFile(
                           file: Path,
                           outputWriter: OutputWriter,
                           problemRepository: ProblemRepository,
                           solutionRepository: SolutionRepository
                         ): Unit = {
    outputWriter.printSubHeader(s"Importing plugin JAR...")
    outputWriter.println()

    Files.createDirectories(
      Directories.PluginsDirectory
    )

    val targetPath =
      Paths.get(
        Directories.PluginsDirectory.toString,
        file.getFileName.toString
      )


    try {
      Files.copy(file, targetPath)

      outputWriter.printOutcome("Plugin successfully imported")
    } catch {
      case ex: FileAlreadyExistsException =>
        outputWriter.printOutcome(s"The file '${targetPath}' already exists, so it will not be overwritten!")
      case ex: Exception =>
        outputWriter.printException(ex)
    }
  }
}
