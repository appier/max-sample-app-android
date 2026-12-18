package com.appier.android.sample;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.appier.ads.Appier;
import com.appier.android.sample.common.SectionsPagerAdapter;
import com.appier.android.sample.helper.AppierAdHelper;
import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView sdkSource = findViewById(R.id.sdk_source);
        sdkSource.setText(getString(R.string.sdk_source, Appier.getVersionName()));

        final String[] titles = IntegrationProfile.titles();

        SectionsPagerAdapter sectionsPagerAdapter = new SectionsPagerAdapter(getSupportFragmentManager(), titles) {
            @Override
            public Fragment getItem(int position) {

                return IntegrationProfile.fragment(position, titles[position]);

            }
        };

        ViewPager viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(sectionsPagerAdapter);
        TabLayout tabs = findViewById(R.id.tabs);
        tabs.setupWithViewPager(viewPager);
        tabs.setTabMode(TabLayout.MODE_SCROLLABLE);

        /*
         * Apply Appier global settings
         */
        AppierAdHelper.setAppierGlobal();

        IntegrationProfile.initializeNetworks(this);
    }
}
