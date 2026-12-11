package com.example.katalogkuliner.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.example.katalogkuliner.R
import com.example.katalogkuliner.databinding.ActivityMainBinding
import com.example.katalogkuliner.fragment.DetailFragment
import com.example.katalogkuliner.fragment.HomeFragment
import com.example.katalogkuliner.fragment.ProfileFragment
import com.example.katalogkuliner.model.MenuItem

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (savedInstanceState == null) {
            showRoot(HomeFragment())
        }
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> { showRoot(HomeFragment()); true }
                R.id.nav_profile -> { showRoot(ProfileFragment()); true }
                else -> false
            }
        }
        binding.bottomNav.setOnItemReselectedListener { item ->
            if (item.itemId == R.id.nav_home &&
                supportFragmentManager.backStackEntryCount > 0) {
                supportFragmentManager.popBackStack()
            }
        }
    }

    private fun showRoot(fragment: Fragment) {
        supportFragmentManager.popBackStackImmediate(
            null, FragmentManager.POP_BACK_STACK_INCLUSIVE
        )
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    fun openDetail(item: MenuItem) {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, DetailFragment.newInstance(item))
            .addToBackStack("detail")
            .commit()
    }
}
