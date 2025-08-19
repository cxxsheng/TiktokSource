package com.lynx.jsbridge;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;

/* loaded from: classes3.dex */
public class WebAssemblyBridge {
    public static native void nativeInitWasm(long j);

    public static void LIZ() {
        try {
            long jLongValue = ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.vmsdk.wasm.RegisterWebAssembly").getMethod("registerWebAssembly", new Class[0]), null, new Object[0])).longValue();
            if (jLongValue != 0) {
                nativeInitWasm(jLongValue);
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No webassembly found in the host [ ");
            sb.append(e.getMessage());
            sb.append(", ");
            sb.append(e.getCause());
            sb.append(" ]");
            LLog.e("lynx", StringBuilderCache.release(sb));
        }
    }
}
