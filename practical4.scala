import breeze.linalg._

object DenseVectorExample {
  def main(args: Array[String]): Unit = {

    val vectorA = DenseVector(4.0, 6.0, 8.0, 10.0)
    val vectorB = DenseVector(1.0, 3.0, 5.0, 7.0)

    val total = sum(vectorA)
    val average = total / vectorA.length
    val product = vectorA.dot(vectorB)

    println("Vector A : " + vectorA)
    println("Vector B : " + vectorB)
    println("Sum = " + total)
    println("Mean = " + average)
    println("Dot Product = " + product)
  }
}