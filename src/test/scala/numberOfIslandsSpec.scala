import org.scalatest.funsuite.AnyFunSuite

class numberOfIslandsSpec extends AnyFunSuite {

  test("empty grid") {
    val grid = Array.empty[Array[Char]]
    assert(numberOfIslands.numIslands(grid) == 0)
  }

  test("grid with no land") {
    val grid = Array(
      Array('0', '0', '0'),
      Array('0', '0', '0')
    )
    assert(numberOfIslands.numIslands(grid) == 0)
  }

  test("grid with one island") {
    val grid = Array(
      Array('1', '1', '1', '1', '0'),
      Array('1', '1', '0', '1', '0'),
      Array('1', '1', '0', '0', '0'),
      Array('0', '0', '0', '0', '0')
    )
    assert(numberOfIslands.numIslands(grid) == 1)
  }

  test("grid with multiple islands") {
    val grid = Array(
      Array('1', '1', '0', '0', '0'),
      Array('1', '1', '0', '0', '0'),
      Array('0', '0', '1', '0', '0'),
      Array('0', '0', '0', '1', '1')
    )
    assert(numberOfIslands.numIslands(grid) == 3)
  }

  test("checkerboard pattern") {
    val grid = Array(
      Array('1', '0', '1'),
      Array('0', '1', '0'),
      Array('1', '0', '1')
    )
    assert(numberOfIslands.numIslands(grid) == 5)
  }
}
