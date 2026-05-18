package com.bignerdranch.android.pr17_arina

import java.util.Date
import java.util.UUID

class Crime {
    val id: UUID = UUID.randomUUID()
    var title: String=""
    var date: Date = Date()
    var solved:Boolean=false
}