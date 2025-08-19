package com.bytedance.bdturing.livedetect.yuv;

import com.GlobalProxyLancet;
import com.bytedance.bdturing.livedetect.camera.ImageDataWrapper;

/* loaded from: classes14.dex */
public class TuringYuv {
    public static native ImageDataWrapper I420ToBitmap(byte[] bArr, byte[] bArr2, int i, int i2, int i3);

    public static native String readMsg(byte[] bArr);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("yuv");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("TuringYuvUtils");
    }
}
