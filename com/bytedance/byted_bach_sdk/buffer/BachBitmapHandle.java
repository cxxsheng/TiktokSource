package com.bytedance.byted_bach_sdk.buffer;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;

/* loaded from: classes6.dex */
public class BachBitmapHandle {
    public long m_nativeHandle;

    private native Bitmap nativeGet(long j);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bach-sdk-jni");
    }

    public Bitmap get() {
        return nativeGet(this.m_nativeHandle);
    }
}
