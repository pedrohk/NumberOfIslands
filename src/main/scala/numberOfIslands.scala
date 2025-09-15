object numberOfIslands {
  def numIslands(grid: Array[Array[Char]]): Int = {
    if (grid == null || grid.isEmpty || grid(0).isEmpty) {
      0
    } else {
      val rows = grid.length
      val cols = grid(0).length
      var count = 0

      def dfs(r: Int, c: Int): Unit = {
        if (r < 0 || c < 0 || r >= rows || c >= cols) return
        if (grid(r)(c) != '1') return

        grid(r)(c) = '0'
        dfs(r + 1, c)
        dfs(r - 1, c)
        dfs(r, c + 1)
        dfs(r, c - 1)
      }

      for (r <- 0 until rows) {
        for (c <- 0 until cols) {
          if (grid(r)(c) == '1') {
            count += 1
            dfs(r, c)
          }
        }
      }

      count
    }
  }
}
