package example

import java.nio.file.Files
import java.nio.file.Paths

object ExampleApp {
  def main(args: Array[String]): Unit = {
    val output = Paths.get(args(0))
    println(s"Creating $output")
    Files.createFile(output)
    println(s"Created $output. Sleeping for 1 second to demonstrate this is not a race condition.")
    Thread.sleep(1000)
  }
}
