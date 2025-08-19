package com.ttreader.tthtmlparser.dyreader;

import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class TTEpubGlobalConfig {
    public static native void nativeEnableFloatElement(boolean z);

    public static native void nativeEnableFontCache(boolean z);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("TTHtmlParser_dyreader");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("tttext_dyreader");
    }

    public static void SetEnableFloatElement(boolean z) {
        nativeEnableFloatElement(z);
    }

    public static void SetEnableFontCache(boolean z) {
        nativeEnableFontCache(z);
    }
}
