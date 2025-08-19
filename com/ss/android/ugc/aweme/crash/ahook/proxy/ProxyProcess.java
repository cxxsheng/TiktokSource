package com.ss.android.ugc.aweme.crash.ahook.proxy;

import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;

/* loaded from: classes21.dex */
public class ProxyProcess {
    public static final void killProcess(int i) throws Throwable {
        Throwable th = new Throwable();
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("killProcess() called with: pid = [");
        sb.append(i);
        sb.append("]");
        callback.e("ProxyProcess", StringBuilderCache.release(sb), th);
        Ensure.ensureNotReachHereWithLogType("LOG_TYPE_KILL_PROCESS", th, "killProcess");
        AHook.callOrigin("android.os.Process.killProcess(I)V", null, Integer.valueOf(i));
    }
}
