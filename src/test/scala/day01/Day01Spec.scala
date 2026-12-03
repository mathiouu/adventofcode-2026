package day01

import org.scalatest.funsuite.AnyFunSuite

class Day01Spec extends AnyFunSuite:

  private val example = "57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76"
    .split(" ")
    .toSeq
    .map(_.toInt)

  test("puzzle statement example") {
    assert(rankByFrequency(example, 3, Frequency.Most).toSet == Set(76, 57, 43))
    assert(rankByFrequency(example, 3, Frequency.Most).product == 186276)
  }

  test("puzzle statement example, part two") {
    val least = rankByFrequency(example, 3, Frequency.Least)
    assert(least == Seq(55, 45, 78))
    assert(least.product == 193050)
  }

  test("on a tie, the smallest ID comes first") {
    assert(rankByFrequency(Seq(9, 2, 5, 5), 2, Frequency.Most) == Seq(5, 2))
  }
