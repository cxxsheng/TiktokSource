package com.mammon.audiosdk;

import com.GlobalProxyLancet;

/* loaded from: classes8.dex */
public class AutoVolume {
    public static native float Native_GetAutoVolume(float[] fArr);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("audioeffect");
    }

    public static float GetAutoVolume(float[] fArr) {
        return Native_GetAutoVolume(fArr);
    }
}
