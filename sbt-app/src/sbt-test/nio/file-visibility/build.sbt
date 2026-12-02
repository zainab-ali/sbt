lazy val outputFile = settingKey[File]("Output file, written by example app.")
lazy val exampleTask =
  taskKey[Unit]("Run example app and check output file exists")

lazy val example = project
  .in(file("."))
  .settings(
    outputFile := target.value / "output.txt",
    exampleTask := Def
      .sequential(
        Def.taskDyn {
          val conv = fileConverter.value
          Def.declareOutput(conv.toVirtualFile(outputFile.value.toPath))
          (Compile / runMain).toTask(s" example.ExampleApp ${outputFile.value}")
        },
        Def.task {
          import scala.sys.process.*
          val parent = outputFile.value.getParent
          val result = s"ls ${parent}".!!
          streams.value.log.info(s"Directory contains: $result")
          // check the file exists
          if (!outputFile.value.exists) {
            throw new Error(s"Doesn't exist! ${outputFile.value}")
          }
        }
      )
      .value
  )
