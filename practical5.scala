import breeze.linalg._
import scala.util.Random

object practical5 {

  def main(args: Array[String]): Unit = {

    val matrix = DenseMatrix.fill(4, 4) {
      Random.nextDouble() * 10
    }

    val transposeMatrix = matrix.t

    println("Original Matrix:")
    println(matrix)

    println("\nTranspose:")
    println(transposeMatrix)

    println("\nDeterminant:")
    println(det(matrix))
  }
}