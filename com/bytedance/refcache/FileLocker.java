package com.bytedance.refcache;

import com.GlobalProxyLancet;

/* loaded from: classes43.dex */
public class FileLocker {
    public static native int getStatus(String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("flock-lib");
    }
}
