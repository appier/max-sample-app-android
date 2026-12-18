package com.appier.android.sample;

/**
 * AppLovin MAX settings for this sample.
 * Replace each value with the SDK key and ad unit IDs from your MAX dashboard.
 */
public final class MaxConfig {
    /** MAX dashboard > Account > Keys > SDK Key. */
    public static final String SDK_KEY = "YOUR_MAX_SDK_KEY";

    /** Ad unit IDs (MAX dashboard > MAX > Mediation > Manage > Ad Units). */
    public static final String BANNER_AD_UNIT_ID = "YOUR_BANNER_AD_UNIT_ID";
    public static final String MREC_AD_UNIT_ID = "YOUR_MREC_AD_UNIT_ID";
    public static final String INTERSTITIAL_AD_UNIT_ID = "YOUR_INTERSTITIAL_AD_UNIT_ID";
    public static final String NATIVE_AD_UNIT_ID = "YOUR_NATIVE_AD_UNIT_ID";

    private MaxConfig() {
    }
}
