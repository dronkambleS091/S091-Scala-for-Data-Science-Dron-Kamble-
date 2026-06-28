object Statistics {
  def main(args: Array[String]): Unit = {

    val marks = List(12, 18, 25, 18, 40, 32, 18, 55, 70)

    // Mean
    val mean = marks.sum.toDouble / marks.size

    // Median
    val sortedMarks = marks.sorted
    val median =
      if (sortedMarks.size % 2 == 1)
        sortedMarks(sortedMarks.size / 2)
      else {
        val mid = sortedMarks.size / 2
        (sortedMarks(mid - 1) + sortedMarks(mid)) / 2.0
      }

    // Mode
    val frequency = marks.groupBy(x => x)
    val mode = frequency.maxBy(_._2.length)._1

    println("Data = " + marks)
    println("Mean = " + mean)
    println("Median = " + median)
    println("Mode = " + mode)
  }
}
