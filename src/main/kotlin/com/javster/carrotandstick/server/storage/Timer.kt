package com.javster.carrotandstick.server.storage

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Table(name = "Timer")
@Entity
open class Timer(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    open var id: Long? = null,

    @Column(name = "userId", nullable = false)
    open var userId: String? = null,

    @Column(name = "timestamp", nullable = false)
    open var timestamp: Long? = null,
)