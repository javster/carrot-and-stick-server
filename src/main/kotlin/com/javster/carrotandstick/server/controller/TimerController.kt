package com.javster.carrotandstick.server.controller

import com.javster.carrotandstick.server.storage.Timer
import com.javster.carrotandstick.server.storage.TimerRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import kotlin.time.Clock
import kotlin.time.ExperimentalTime


@RestController
@RequestMapping("/timer")
class TimerController(
    val timerRepository: TimerRepository
) {
    @OptIn(ExperimentalTime::class)
    @GetMapping("/get")
    fun get(@RequestParam("userId") userId: String): ResponseEntity<Long> {
        val target = timerRepository.findAll().filter { it.userId == userId }
        if (target.isNotEmpty()) {
            return ResponseEntity.ok(target[0].timestamp)
        } else {
            val timer = Timer(
                userId = userId,
                timestamp = Clock.System.now().epochSeconds
            )
            timerRepository.save(timer)
            return ResponseEntity.ok(timer.timestamp)
        }
    }

    @GetMapping("/set")
    fun set(@RequestParam("userId") userId: String, @RequestParam("timestamp") timestamp: Long) {
        val timer = timerRepository.findAll().filter { it.userId == userId }
        if (timer.isNotEmpty()) {
            timer[0].timestamp = timestamp
            timerRepository.save(timer[0])
        } else {
            val timer = Timer(
                userId = userId,
                timestamp = timestamp
            )
            timerRepository.save(timer)
        }
    }
}