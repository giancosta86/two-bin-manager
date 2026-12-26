package info.gianlucacosta.twobinmanager.plugins

import info.gianlucacosta.helios.services.ServiceDirectory
import info.gianlucacosta.twobinmanager.{AppDb, Directories}
import info.gianlucacosta.twobinmanager.sdk.analytics.{AnalyticsProvider, ChartRetriever}
import info.gianlucacosta.twobinmanager.sdk.generators.ProblemGenerator
import info.gianlucacosta.twobinmanager.sdk.importers.Importer

import java.nio.file.Files
import java.time.Duration

/**
  * Contains all the plugins for the application
  */
class PluginsRegistry {
  Files.createDirectories(
    Directories.PluginsDirectory
  )

  private val serviceDirectory: ServiceDirectory =
    new ServiceDirectory(
      directory =
        Directories.PluginsDirectory,
      internalRootPackage =
        Some(AppDb.getClass.getPackage.getName),
      pollInterval =
        Duration.ofMillis(4500)
    )

  private val analyticsProviders:Set[AnalyticsProvider] =
    serviceDirectory
      .servicesOfType[AnalyticsProvider]

  val analyticsDimensions: Map[String, ChartRetriever] =
    analyticsProviders
      .flatMap(provider =>
        provider.analyticsDimensions
      )
      .toMap

  val problemGenerators: List[ProblemGenerator] =
    serviceDirectory
      .servicesOfType[ProblemGenerator]
      .toList
      .sortBy(_.name)

  val importers: Set[Importer] = {
    serviceDirectory
      .servicesOfType[Importer]
  }
}
