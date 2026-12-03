package example

import java.nio.file.Files
import java.nio.file.Paths

object ExampleApp {
  def main(args: Array[String]): Unit = {
    println(s"Sleeping for 1 second.")
    Thread.sleep(1000)
    val output = Paths.get(args(0))
    Files.createFile(output)
    println(s"Created file at ${System.currentTimeMillis()}.")
    println(s"Sleeping for 1 second.")
    Thread.sleep(1000)
    println(s"Finishing process at ${System.currentTimeMillis()}.")
  }
}
