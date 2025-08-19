package com.ttreader.tttext.lite;

import com.GlobalProxyLancet;

/* loaded from: classes46.dex */
public class TTText {
    public static native void nativeInitialCache();

    public static void Initial() {
        Initial(true);
    }

    public static void Initial(boolean z) {
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("tttext_lite");
        }
        nativeInitialCache();
    }
}
