package com.ss.videoarch.strategy.strategy.networkStrategy;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class LSPreconnDataHandle {

    public static class LiveStartOptToggles {
        public int UseLSQUIC;
        public boolean enableLiveStartingOpt;
        public int enableSuggestSendingRate;
        public int suggestSendingRate;
        public String enableNetworkClass = "0";
        public String httpConfigJson = "";
        public String networkType = "NONE";
        public String LSEngineParamJson = "";
    }

    public static class PreconnToggles {
        public int enablePrecreate;
        public int getPreconnIpTimeout;
        public int socketIdleTimeoutMs;
        public int maxRetryTimes = 3;
        public boolean enableTTQuicH2Q = true;
    }

    private native String nativeGetPreconnectIp(String str);

    private native int nativeSetLSConnectToggles(int i, boolean z, int i2, int i3, int i4);

    private native int nativeSetLiveStartOptToggles(boolean z, String str, int i, String str2, String str3, int i2, int i3, String str4);

    public String getPreconnIp(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return nativeGetPreconnectIp(str);
    }

    public void setLSConnectToggles(PreconnToggles preconnToggles) {
        nativeSetLSConnectToggles(preconnToggles.maxRetryTimes, preconnToggles.enableTTQuicH2Q, preconnToggles.socketIdleTimeoutMs, preconnToggles.getPreconnIpTimeout, preconnToggles.enablePrecreate);
    }

    public void setLiveStartOptToggles(LiveStartOptToggles liveStartOptToggles) {
        nativeSetLiveStartOptToggles(liveStartOptToggles.enableLiveStartingOpt, liveStartOptToggles.enableNetworkClass, liveStartOptToggles.enableSuggestSendingRate, liveStartOptToggles.httpConfigJson, liveStartOptToggles.networkType, liveStartOptToggles.suggestSendingRate, liveStartOptToggles.UseLSQUIC, liveStartOptToggles.LSEngineParamJson);
    }
}
