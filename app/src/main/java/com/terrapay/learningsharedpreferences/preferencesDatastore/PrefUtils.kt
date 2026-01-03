package com.terrapay.learningsharedpreferences.preferencesDatastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map


class PrefUtils(val context: Context){

    private val Context.datastore by preferencesDataStore("datastore")



    suspend fun saveData(email: String, password: String, date: String) {
        context.datastore.edit {
            it[stringPreferencesKey(email)] = password
        }
    }



    suspend fun getData(email: String): String? {
        return context.datastore.data.map{
            it[stringPreferencesKey(email)]
        }.first()   // return type is flow, that's why i am using here --> .first() --> to collect the first value only once.
    }



}