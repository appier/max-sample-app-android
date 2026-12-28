# Appier AppLovin MAX Sample

This sample app shows Appier ads served through AppLovin MAX mediation on Android.

It uses:

| Component | Version |
| --- | --- |
| AppLovin MAX SDK | 13.7.1 |
| Appier Ads SDK (`com.appier:ads-android`) | 2.4.1-release.1-SNAPSHOT |
| Appier AppLovin mediation adapter (`com.appier:applovin-mediation`) | 2.4.1-release.1-SNAPSHOT |

Both Appier versions are pre-release builds of 2.4.1. They come from the Maven Central snapshots repository, which is set in the root `build.gradle`:

```groovy
maven {
    url 'https://central.sonatype.com/repository/maven-snapshots/'
    content { includeGroup 'com.appier' }
}
```

To use these builds in your own app, add the same repository and the two Appier dependencies from `appier-ads-sample/build.gradle`.

## Requirements

- JDK 17
- Android SDK with API 34 installed (Android Studio installs it for you)
- A device or emulator running Android 7.0 (API 24) or later

## 1. Set up AppLovin MAX

In your MAX dashboard:

1. Add Appier as a custom network (**MAX > Mediation > Manage > Networks > Click here to add a Custom Network**):
   - Network Type: **SDK**
   - Custom Network Name: `Appier`
   - Android Adapter Class Name: `com.appier.ads.applovin.AppierMediationAdapter`
2. Create one ad unit for each format this app shows: **Banner**, **MREC**, **Interstitial** and **Native**.
3. In each ad unit, enable the Appier custom network and set its **Placement ID** to the Appier zone ID for that format. Appier provides these zone IDs.

## 2. Add your app settings

### Package name

MAX ad units belong to an app, which MAX identifies by its package name. Change `applicationId` in `appier-ads-sample/build.gradle` to the package name of the app your ad units belong to:

```groovy
applicationId "com.appier.android.sample" // replace with your package name
```

### SDK key and ad unit IDs

Edit `appier-ads-sample/src/main/java/com/appier/android/sample/MaxConfig.java` and replace each placeholder:

| Constant | Value |
| --- | --- |
| `SDK_KEY` | Your MAX SDK key |
| `BANNER_AD_UNIT_ID` | Banner ad unit ID |
| `MREC_AD_UNIT_ID` | MREC ad unit ID |
| `INTERSTITIAL_AD_UNIT_ID` | Interstitial ad unit ID |
| `NATIVE_AD_UNIT_ID` | Native ad unit ID |

## 3. Build the APK

```bash
./gradlew :appier-ads-sample:assembleDebug
```

The APK is written to `appier-ads-sample/build/outputs/apk/debug/appier-ads-sample-debug.apk`.

You can also open the project in Android Studio and run the `appier-ads-sample` configuration.

## Screens

The **AppLovin Mediation** tab lists these screens:

| Screen | Ad unit used |
| --- | --- |
| Interstitial | Interstitial |
| Banner - basic format | Banner and MREC |
| Banner - in a listview | Banner (ListView tab), MREC (RecyclerView tab) |
| Banner - in a floating window | MREC |
| Native - Basic format | Native |
| Native - In a ListView | Native (ListView and RecyclerView tabs) |
| Native - In a floating window | Native |

## Verify the mediation

Filter logcat to the sample app, the Appier SDK and the MAX SDK:

```bash
adb logcat -s "[Sample App]" Appier AppLovinSdk
```

When MAX calls the Appier adapter, the `Appier` tag shows the request and its result:

```
D Appier  : [AppierMediationAdapter] Load AdViewAd:... for placement id:<Appier zone ID> ...
D Appier  : [AppierMediationAdapter] onAdLoaded:...
```

`onAdNoBid` or `onAdLoadFail` there means MAX reached Appier but Appier returned no ad.

When an ad loads, the `[Sample App]` tag shows which network served it:

```
D [Sample App]: [AppLovin BannerAd] onAdLoaded
D [Sample App]: [AppLovin BannerAd] network name:Appier
```

If the `[Sample App]` tag shows `onAdLoadFailed` and the `Appier` tag shows no `[AppierMediationAdapter]` lines, MAX did not call the Appier adapter. Check that the Appier custom network is enabled in the ad unit and that the package name matches.
