package com.bytedance.byted_bach_sdk.finder;

import com.GlobalProxyLancet;

/* loaded from: classes6.dex */
public abstract class BachResourceFinder {
    public boolean isDestroyed;
    public long m_nativePtr;

    public abstract void destroy();

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bach-sdk-jni");
    }
}
