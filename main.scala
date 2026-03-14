// Scala 3 元组示例
@main
def main(): Unit =
  // 创建元组
  val person = ("Alice", 30, "Beijing")

  // 访问元组元素
  println(s"姓名: ${person(0)}")
  println(s"年龄: ${person(1)}")
  println(s"城市: ${person(2)}")

  // 使用 _N 访问
  println(s"姓名: ${person._1}")

  // 元组解构
  val (name, age, city) = person
  println(s"$name 今年 $age 岁，住在 $city")

  // 元组嵌套
  val nested = ((1, 2), (3, 4))
  println(s"嵌套元组: ${nested._1._1}")

  // 元组作为函数返回值
  val result = divide(10, 3)
  println(s"商: ${result._1}, 余数: ${result._2}")

  // 元组列表
  val points = List((1, 2), (3, 4), (5, 6))
  points.foreach { case (x, y) => println(s"点: ($x, $y)") }

// 返回元组的函数
def divide(a: Int, b: Int): (Int, Int) =
  (a / b, a % b)
