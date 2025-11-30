package com.javster.carrotandstick.server.storage

import org.springframework.data.repository.CrudRepository

interface TimerRepository: CrudRepository<Timer, String>