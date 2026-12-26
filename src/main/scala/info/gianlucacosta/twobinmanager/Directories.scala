package info.gianlucacosta.twobinmanager

import info.gianlucacosta.helios.desktop.DesktopUtils

import java.nio.file.Path

object Directories {
  private val MajorVersion =
    AppInfo.version.split('.').head

  val StorageDirectory: Path =
    DesktopUtils.homeDirectory.get
      .resolve(
        s".${AppInfo.name}${MajorVersion}"
      )

  val PluginsDirectory: Path =
    StorageDirectory.resolve(
      "plugins"
    )
}
