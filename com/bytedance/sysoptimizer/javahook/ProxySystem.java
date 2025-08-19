package com.bytedance.sysoptimizer.javahook;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;

/* loaded from: classes21.dex */
public class ProxySystem {
    public static void exit(int i) throws Throwable {
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exit() called with: status = [");
        sb.append(i);
        sb.append("]");
        callback.e("ProxySystem", StringBuilderCache.release(sb), new Throwable());
        AHook.callOrigin("java.lang.System.exit(I)V", null, Integer.valueOf(i));
    }
}
