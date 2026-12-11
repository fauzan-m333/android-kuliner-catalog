package com.example.katalogkuliner.model

import com.example.katalogkuliner.R

object MenuData {
    val items: List<MenuItem> = listOf(
        MenuItem(R.string.nasi_goreng_name, R.string.nasi_goreng_summary,
            R.string.nasi_goreng_detail, R.drawable.food_nasi_goreng),
        MenuItem(R.string.sate_name, R.string.sate_summary,
            R.string.sate_detail, R.drawable.food_sate),
        MenuItem(R.string.rendang_name, R.string.rendang_summary,
            R.string.rendang_detail, R.drawable.food_rendang),
        MenuItem(R.string.soto_name, R.string.soto_summary,
            R.string.soto_detail, R.drawable.food_soto),
        MenuItem(R.string.gado_name, R.string.gado_summary,
            R.string.gado_detail, R.drawable.food_gado),
        MenuItem(R.string.bakso_name, R.string.bakso_summary,
            R.string.bakso_detail, R.drawable.food_bakso),
        MenuItem(R.string.mie_name, R.string.mie_summary,
            R.string.mie_detail, R.drawable.food_mie),
        MenuItem(R.string.pempek_name, R.string.pempek_summary,
            R.string.pempek_detail, R.drawable.food_pempek)
    )
}
