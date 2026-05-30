package com.example.midexamandroid2;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.midexamandroid2.databinding.ActivityModeBinding;
import com.google.android.material.tabs.TabLayoutMediator;

public class ModeActivity extends AppCompatActivity {

    ActivityModeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityModeBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

        ViewPagerAdapter adapter =
                new ViewPagerAdapter(this);

        binding.viewPager.setAdapter(adapter);

        new TabLayoutMediator(
                binding.tabLayout,
                binding.viewPager,
                (tab, position) -> {

                    switch (position) {

                        case 0:
                            tab.setText("First");
                            break;

                        case 1:
                            tab.setText("Second");
                            break;

                        case 2:
                            tab.setText("Third");
                            break;
                    }

                }).attach();

        ActionBar actionBar = getSupportActionBar();

        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }

        binding.btnMode.setOnClickListener(
                this::showPopupMenu);

        getOnBackPressedDispatcher().addCallback(this,
                new OnBackPressedCallback(true) {

                    @Override
                    public void handleOnBackPressed() {

                        if (binding.viewPager
                                .getCurrentItem() != 0) {

                            binding.viewPager
                                    .setCurrentItem(0);

                        } else {

                            finish();
                        }
                    }
                });
    }

    private void showPopupMenu(View view) {

        PopupMenu popupMenu =
                new PopupMenu(this, view);

        popupMenu.getMenu().add("Light");

        popupMenu.getMenu().add("Night");

        popupMenu.getMenu().add("System");

        popupMenu.setOnMenuItemClickListener(item -> {

            String mode =
                    item.getTitle().toString();

            switch (mode) {

                case "Light":

                    AppCompatDelegate.setDefaultNightMode(
                            AppCompatDelegate.MODE_NIGHT_NO);

                    break;

                case "Night":

                    AppCompatDelegate.setDefaultNightMode(
                            AppCompatDelegate.MODE_NIGHT_YES);

                    break;

                case "System":

                    AppCompatDelegate.setDefaultNightMode(
                            AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);

                    break;
            }

            return true;
        });

        popupMenu.show();
    }

    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {

        if (item.getItemId()
                == android.R.id.home) {

            finish();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}