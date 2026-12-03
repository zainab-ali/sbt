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
          (Compile / runMain).toTask(s" example.ExampleApp ${outputFile.value}")
        },
        Def.task {
          val time = System.currentTimeMillis()
          streams.value.log.info(s"Checking file at: ${System.currentTimeMillis}.")
          // check the file exists
          if (!outputFile.value.exists) {
            throw new Error(s"Doesn't exist! ${outputFile.value}")
          }
        }
      )
      .value
  )
