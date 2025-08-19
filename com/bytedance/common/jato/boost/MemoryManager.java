package com.bytedance.common.jato.boost;

import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes21.dex */
public class MemoryManager {
    public static native void nativePagePreFault(int i, int i2, boolean z, boolean z2);

    public static void pagePreFault(int i, int i2, boolean z, boolean z2) {
        if (!JatoNativeLoader.loadLibrary()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ByteHookLancet_init(new ByteHook.ConfigBuilder().build());
        nativePagePreFault(i, i2, z, z2);
    }
}
