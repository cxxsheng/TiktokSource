package com.bytedance.interaction.game.ext.motion;

import com.GlobalProxyLancet;

/* loaded from: classes.dex */
public final class MotionSdk {
    public static final MotionSdk INSTANCE = new MotionSdk();

    public final native void nativeBindMotion(long j);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("motion");
    }

    public void bindMotion(long j) {
        nativeBindMotion(j);
    }
}
