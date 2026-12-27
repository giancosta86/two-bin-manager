package info.gianlucacosta.twobinmanager.importers

import info.gianlucacosta.twobinpack.io.FileExtensions

import java.nio.file.Path

/**
  * Imports problem bundles - according to version 2 of the document format
  */
class ProblemBundleImporter2 extends ProblemBundleImporterBase {
  override def canImport(file: Path): Boolean =
    file.getFileName.toString.toLowerCase.endsWith(FileExtensions.ProblemBundle_v2)
}
