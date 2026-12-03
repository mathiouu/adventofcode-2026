package day02

import org.scalatest.funsuite.AnyFunSuite

class Day02Spec extends AnyFunSuite:

  private val track = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv".toList

  val instructions = Seq("obbvb", "roygbv", "vbgyor", "vvvvvv")
  val expected     = Seq(16, 11, 30, 35)

  instructions.zip(expected).foreach { (instructions, expected) =>
    test(s"instructions $instructions travel $expected") {
      assert(distance(instructions) == expected)
    }
  }

  private def distance(instructions: String): Int =
    travelledDistance(track, instructions.toList, instructions.head, 0)
