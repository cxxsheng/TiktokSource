package com.he;

import com.GlobalProxyLancet;

/* loaded from: classes30.dex */
public class Library {
    public static Loader _loader;

    public interface Loader {
        void load(String str);
    }

    public static void setLoader(Loader loader) {
        _loader = loader;
    }

    public static void load(String str) {
        Loader loader = _loader;
        if (loader != null) {
            loader.load(str);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
        }
    }
}
