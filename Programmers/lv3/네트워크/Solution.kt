// [네트워크]

// 노드 순회
// - 탐색 완료 시 count
// - 한 번 방문한 노드는 기록하도록

class Solution {
    fun solution(n: Int, computers: Array<IntArray>): Int {
        val visitLog = BooleanArray(n)

        var count = 0
        for (nodeIndex in computers.indices) {
            if (visitLog[nodeIndex]) continue

            val computer = computers[nodeIndex]
            visitGraph(nodeIndex, computers, visitLog)
            count++
        }

        return count
    }

    private fun visitGraph(nodeIndex: Int, computers: Array<IntArray>, visitLog: BooleanArray) {
        visitLog[nodeIndex] = true
        val node = computers[nodeIndex]

        for (i in node.indices) {
            if (visitLog[i]) continue
            if (node[i] == 1) visitGraph(i, computers, visitLog)
        }
    }
}