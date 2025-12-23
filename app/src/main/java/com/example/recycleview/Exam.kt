package com.example.recycleview

class Exam {

    private var subject: String
    private var date: String
    private var time: String
    private var room: String

    constructor(subject: String, date: String, time: String, room: String) {
        this.subject = subject
        this.date = date
        this.time = time
        this.room = room
    }

    fun getSubject(): String {
        return subject
    }

    fun setSubject(subject: String) {
        this.subject = subject
    }

    fun getDate(): String {
        return date
    }

    fun setDate(date: String) {
        this.date = date
    }

    fun getTime(): String {
        return time
    }

    fun setTime(time: String) {
        this.time = time
    }

    fun getRoom(): String {
        return room
    }

    fun setRoom(room: String) {
        this.room = room
    }
}
