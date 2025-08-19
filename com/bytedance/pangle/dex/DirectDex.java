package com.bytedance.pangle.dex;

import android.os.Build;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class DirectDex {
    public static native boolean native_init(int i);

    public static native Object native_load_direct_dex(String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("zeus_direct_dex");
        native_init(Build.VERSION.SDK_INT);
    }
}
