package com.bytedance.platform.godzilla.sysopt;

import com.GlobalProxyLancet;

/* loaded from: classes.dex */
public class PthreadCreateHook {
    public static native void end();

    public static native void start(int i);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("godzilla-sysopt");
    }
}
