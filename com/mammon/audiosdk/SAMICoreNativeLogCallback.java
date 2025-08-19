package com.mammon.audiosdk;

/* loaded from: classes47.dex */
public class SAMICoreNativeLogCallback {
    public static SAMICoreLogCallback userCallback;

    public static void setLogCallback(SAMICoreLogCallback sAMICoreLogCallback) {
        userCallback = sAMICoreLogCallback;
    }

    public static void onLogReceived(int i, String str) {
        SAMICoreLogCallback sAMICoreLogCallback = userCallback;
        if (sAMICoreLogCallback != null) {
            sAMICoreLogCallback.onHandle(i, str);
        }
    }
}
