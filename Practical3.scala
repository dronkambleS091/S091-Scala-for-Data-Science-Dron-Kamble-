
import scala.util.Random

object VarianceSD {
  def main(args: Array[String]): Unit = {

    val randomNumbers = Vector.fill(10)(Random.between(10, 90))

    val average = randomNumbers.sum.toDouble / randomNumbers.length

    val variance = randomNumbers
      .map(num => math.pow(num - average, 2))
      .sum / randomNumbers.length

    val standardDeviation = math.sqrt(variance)

    println("Random Numbers: " + randomNumbers.mkString(", "))
    println("Mean = " + average)
    println("Variance = " + variance)
    println("Standard Deviation = " + standardDeviation)
  }
}