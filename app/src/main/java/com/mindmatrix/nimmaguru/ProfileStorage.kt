package com.mindmatrix.nimmaguru

import android.content.Context

data class Profile(val fullName: String = "", val rollNumber: String = "", val phone: String = "", val other: String = "")

object ProfileStorage {
    private const val PREF = "nimma_profile"
    private const val KEY_NAME = "profile_fullName"
    private const val KEY_ROLL = "profile_rollNumber"
    private const val KEY_PHONE = "profile_phone"
    private const val KEY_OTHER = "profile_other"

    fun getProfile(context: Context): Profile {
        val sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        return Profile(
            fullName = sp.getString(KEY_NAME, "") ?: "",
            rollNumber = sp.getString(KEY_ROLL, "") ?: "",
            phone = sp.getString(KEY_PHONE, "") ?: "",
            other = sp.getString(KEY_OTHER, "") ?: ""
        )
    }

    fun saveProfile(context: Context, profile: Profile) {
        val ed = context.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit()
        ed.putString(KEY_NAME, profile.fullName.trim())
        ed.putString(KEY_ROLL, profile.rollNumber.trim())
        ed.putString(KEY_PHONE, profile.phone.trim())
        ed.putString(KEY_OTHER, profile.other.trim())
        ed.apply()
    }
}

