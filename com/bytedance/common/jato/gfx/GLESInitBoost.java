package com.bytedance.common.jato.gfx;

import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes21.dex */
public class GLESInitBoost {
    public static boolean sInited;

    public static native int nativeBoost(boolean z);

    public static synchronized void init(boolean z) {
        if (sInited) {
            return;
        }
        sInited = true;
        if (!JatoNativeLoader.loadLibrary()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ByteHookLancet_init(new ByteHook.ConfigBuilder().build());
        nativeBoost(z);
    }
}
