package info.gianlucacosta.twobinmanager

import java.util.concurrent.atomic.AtomicReference
import javafx.stage.Stage
import info.gianlucacosta.helios.desktop.DesktopUtils
import info.gianlucacosta.helios.fx.app.{AppBase, AppInfo, AppMain, SplashStage}
import info.gianlucacosta.twobinmanager.main.MainScene
import info.gianlucacosta.twobinmanager.plugins.{PluginsRegistry}
import scalafx.Includes._
import scalafx.application.Platform
import scalafx.stage.WindowEvent

import java.nio.file.Files

object App extends AppMain[App](classOf[App]) {
  val PluginsRegistry =
    new PluginsRegistry
}

/**
  * Program's entry point
  */
class App extends AppBase(AppInfo) {
  override def startup(appInfo: AppInfo, splashStage: SplashStage, primaryStage: Stage): Unit = {
    Files.createDirectories(
      Directories.StorageDirectory
    )

    AppDb.DbConnection.open()

    val scene =
      new MainScene(appInfo, primaryStage)

    Platform.runLater {
      primaryStage.resizable =
        false

      primaryStage.setScene(scene)

      primaryStage.title =
        appInfo.name

      primaryStage.onShown =
        (event: WindowEvent) => {
          primaryStage.sizeToScene()
          primaryStage.centerOnScreen()
        }
    }
  }

  override def stop(): Unit = {
    AppDb.DbConnection.close()
  }
}