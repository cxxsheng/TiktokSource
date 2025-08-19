package com.bytedance.sysoptimizer.javahook;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import java.security.AccessControlContext;

/* loaded from: classes21.dex */
public class ProxyThread {
    public void run() {
    }

    public synchronized void start() {
    }

    public ProxyThread() throws Throwable {
        AHook.callOrigin("java.lang.Thread()V", this, new Object[0]);
        AHook.getCallback().d("ProxyThread", "ProxyThread() called");
    }

    public ProxyThread(String str) {
    }

    public ProxyThread(Runnable runnable) throws Throwable {
        AHook.callOrigin("java.lang.Thread(Ljava/lang/Runnable;)V", this, runnable);
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyThread() called with: target = [");
        sb.append(runnable);
        sb.append("], this = [");
        sb.append(this);
        sb.append("]");
        callback.d("ProxyThread", StringBuilderCache.release(sb));
    }

    public ProxyThread(Runnable runnable, AccessControlContext accessControlContext) {
    }

    public ProxyThread(ThreadGroup threadGroup, Runnable runnable) {
    }

    public ProxyThread(Runnable runnable, String str) {
    }

    public ProxyThread(ThreadGroup threadGroup, String str) {
    }

    public ProxyThread(ThreadGroup threadGroup, Runnable runnable, String str) {
    }

    public ProxyThread(ThreadGroup threadGroup, Runnable runnable, String str, long j) {
    }

    public ProxyThread(ThreadGroup threadGroup, String str, int i, boolean z) {
    }
}
