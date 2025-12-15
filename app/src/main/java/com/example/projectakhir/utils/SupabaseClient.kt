package com.example.projectakhir.utils

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth  // <-- Yang baru pakai 'Auth', bukan 'GoTrue'
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage

// Ganti URL dan KEY dengan punya Anda
private const val SUPABASE_URL = "https://khrhlksaaljuvcljpqg.supabase.co"
private const val SUPABASE_ANON_KEY = "sb_public_sdz2a05n778-o8WNHB1Ksg_LTC6av6f"

object SupabaseClientManager {

    val client = createSupabaseClient(
        supabaseUrl = "https://khrhlksaaljuvcljpqg.supabase.co",
        supabaseKey = "sb_public_sdz2a05n778-o8WNHB1Ksg_LTC6av6f"
    ) {
        // Instalasi Plugin
        install(Auth)      // Auth (Login/Register)
        install(Postgrest) // Database
        install(Storage)   // Gambar
    }
}