package com.bytedance.interaction.game.ext.compress;

import com.GlobalProxyLancet;

/* loaded from: classes.dex */
public final class MotionCompressSdk {
    public static final MotionCompressSdk INSTANCE = new MotionCompressSdk();

    public final native void nativeBindKTX2(long j);

    public final native void nativeUnbindKTX2();

    public final void unbindKtx2() {
        nativeUnbindKTX2();
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("motion_compress");
    }

    public final void bindKtx2(long j) {
        nativeBindKTX2(j);
    }
}
