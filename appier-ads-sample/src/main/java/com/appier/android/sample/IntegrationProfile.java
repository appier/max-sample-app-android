package com.appier.android.sample;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.appier.android.sample.fragment.navigation.AppLovinMediationNavigationFragment;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.appier.ads.Appier;

final class IntegrationProfile {
    static String[] titles() {
        return new String[]{"AppLovin Mediation"};
    }

    static Fragment fragment(int position, String title) {
        if (position != 0) throw new IndexOutOfBoundsException();
        return AppLovinMediationNavigationFragment.newInstance(title);
    }

    static void initializeNetworks(Context context) {
        // AppLovin
        // Create the initialization configuration
        AppLovinSdkInitializationConfiguration initConfig = AppLovinSdkInitializationConfiguration.builder(MaxConfig.SDK_KEY, context)
                .setMediationProvider(AppLovinMediationProvider.MAX)
                .build();

        AppLovinSdk.getInstance(context).initialize(initConfig, new AppLovinSdk.SdkInitializationListener() {
            @Override
            public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                Appier.log("AppLovinSdk", "AppLovinSdk SDK initialized");
            }
        });
    }
}
