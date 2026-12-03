package day02

import utils.readLines

private val InputPath = "src/main/resources/day02.txt"

private val Colors: Seq[Char] = Seq('r', 'o', 'y', 'g', 'b', 'v')

def run(): Unit =
  val lines = readLines(InputPath)(identity)
  if lines.size != 1 then
    throw new IllegalArgumentException("Expected exactly one line in the input file")
  if lines.head.isEmpty then
    throw new IllegalArgumentException("Expected a non-empty line of instructions")

  val instructions        = lines.head.toList
  val track               = List.fill(instructions.size + 1)(Colors).flatten
  val target              = instructions.head
  val totalSteps          = travelledDistance(track, instructions, target, 0)
  val totalStepsOptimized = travelledDistanceOptimized(lines.head)

  println(s"instructions: $instructions")
  println(s"track: $track")
  println(s"target: $target")

  println(s"Total steps: $totalSteps")
  println(s"Total steps optimized: $totalStepsOptimized")

def travelledDistance(
    track: List[Char],
    remainingInstructions: List[Char],
    target: Char,
    totalSteps: Int = 0,
): Int =
  // End of the loop
  if remainingInstructions.isEmpty then totalSteps
  else
    track match
      case Nil                  => totalSteps
      case head :: next :: tail =>
        val newTotalSteps = totalSteps + 1
        if next == target then
          val nextInstructions = remainingInstructions.tail
          // Set a target character for the next loop but it's unnecessary since we already have it
          if nextInstructions.isEmpty then
            travelledDistance(next :: tail, nextInstructions, target, newTotalSteps)
          else
            travelledDistance(
              next :: tail,
              nextInstructions,
              nextInstructions.head,
              newTotalSteps,
            )
        else
          travelledDistance(next :: tail, remainingInstructions, target, newTotalSteps)
      case _ :: tail => totalSteps

/** Optimized version of the travelled distance calculation */
def travelledDistanceOptimized(instructions: String): Int =
  val colors = "roygbv"
  instructions
    .foldLeft((colors.head, 0)) { case ((current, total), target) =>
      val distance =
        Math.floorMod(colors.indexOf(target) - colors.indexOf(current) - 1, colors.size) + 1
      // println(s"current: $current, target: $target, distance: $distance, total: $total")
      (target, total + distance)
    }
    ._2
