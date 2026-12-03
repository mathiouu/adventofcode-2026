import utils.readLines

val days: Map[Int, () => Unit] = Map(
  1 -> (() => day01.run()),
  2 -> (() => day02.run()),
)

@main def main(args: String*): Unit =
  val inputDay = args.headOption.fold(days.keys.max)(_.toInt)
  days.get(inputDay) match
    case Some(run) => run()
    case _         =>
      println(
        s"Invalid day: $inputDay. Available days are: ${days.keys.toList.sorted.mkString(", ")}"
      )
