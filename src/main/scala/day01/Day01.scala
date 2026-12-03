package day01

import utils.readLines

private val InputPath = "src/main/resources/day01.txt"

enum Frequency:
  case Most, Least

def run(): Unit =
  // Not really optimal because we read the file twice
  val ids = readLines(InputPath)(_.toInt)

  Frequency.values.foreach { frequency =>
    val top = rankByFrequency(ids, 3, frequency)
    println(s"$frequency common IDs: ${top.mkString(", ")}")
    println(s"Result: ${top.map(_.toLong).product}")
    println("--------------------------------")
  }

/** Rank the IDs by frequency, in the given direction.
  * On a tie, the smallest ID comes first.
  */
def rankByFrequency(ids: Seq[Int], n: Int, frequency: Frequency): Seq[Int] =
  val direction = frequency match
    case Frequency.Most  => -1
    case Frequency.Least => 1

  ids
    .groupMapReduce(identity)(_ => 1)(_ + _)
    .toSeq
    .sortBy((id, count) => (direction * count, id))
    .take(n)
    .map((id, _) => id)
