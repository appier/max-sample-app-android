package com.appier.android.sample.helper;

import com.appier.ads.Appier;
import com.appier.ads.common.ConsentStatus;

import java.util.HashMap;
import java.util.Map;

public class AppierAdHelper {

    public static void setAppierGlobal() {

        /*
         * (Optional) Enable test mode for Ad responses
         */
        Appier.setTestMode(false);

        /*
         * (Optional) Set GDPR and consent status explicitly
         */
        Appier.setGDPRApplies(true);
        Appier.setConsentStatus(ConsentStatus.EXPLICIT_YES);

        /*
         * (Optional) Set COPPA explicitly to follow the regulations
         */
        Appier.setCoppaApplies(true);

        /*
         * (Optional) Set browser agent explicitly
         */
        Appier.setBrowserAgent(Appier.BrowserAgent.NATIVE);

        /*
         * (Optional) Set Appier custom parameters
         */
        Appier.setCustomParameters(new HashMap<String, String>() {
            {
                put("host", "production");
                put("path", "v2");
            }
        });
    }
}
