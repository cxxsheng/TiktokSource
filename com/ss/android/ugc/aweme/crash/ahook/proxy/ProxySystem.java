package com.ss.android.ugc.aweme.crash.ahook.proxy;

import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;

/* loaded from: classes21.dex */
public class ProxySystem {
    public static void exit(int i) throws Throwable {
        Throwable th = new Throwable();
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exit() called with: status = [");
        sb.append(i);
        sb.append("]");
        callback.e("ProxySystem", StringBuilderCache.release(sb), th);
        Ensure.ensureNotReachHereWithLogType("LOG_TYPE_SYSTEM_EXIT", th, "system_exit");
        AHook.callOrigin("java.lang.System.exit(I)V", null, Integer.valueOf(i));
    }
}
