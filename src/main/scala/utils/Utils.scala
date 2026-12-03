package utils

import scala.io.Source
import scala.util.Using

def readLines[A](path: String)(f: String => A): List[A] =
  Using.resource(Source.fromFile(path))(_.getLines().map(f).toList)
