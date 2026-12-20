// [디스크 컨트롤러]

// 입력값을 요청 시간이 짧은 순으로 정렬하여 작업 q에 저장

// 현재 시간에 실행 가능한 작업은 pq에 저장
// - pq에 execTime 작은 순으로 저장

// 작업이 완료되면 pq로부터 작업 추출

import java.util.PriorityQueue

class Solution {
    private class Process(val requestTime: Int, val execTime: Int)

    fun solution(rawJobs: Array<IntArray>): Int {
        val q = ArrayDeque<Process>()
        val pq = PriorityQueue<Process>(compareBy { it.execTime })

        val processes = rawJobs.map { Process(it[0], it[1]) }
        processes.sortedWith(compareBy { it.requestTime }).forEach { q.add(it) }

        var currentTime = 0
        var totalProcessingTime = 0

        while (q.isNotEmpty() || pq.isNotEmpty()) {
            // 현재 시간에서 수행 가능한 q 작업이 존재할 경우 pq에 저장
            while (q.isNotEmpty() && q.first().requestTime <= currentTime) {
                pq.add(q.removeFirst())
            }

            // 당장 수행 가능한 pq 작업이 존재할 경우 처리
            if (pq.isNotEmpty()) {
                val process = pq.poll()
                totalProcessingTime += (process.execTime + currentTime - process.requestTime)
                currentTime += process.execTime
            }
            // 당장 수행 가능한 pq 작업이 존재하지 않을 경우, 시간 경과 지켜보기
            else {
                currentTime = q.first().requestTime
            }
        }

        return totalProcessingTime / rawJobs.size
    }
}