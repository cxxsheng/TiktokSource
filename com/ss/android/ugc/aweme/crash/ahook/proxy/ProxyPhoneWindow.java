package com.ss.android.ugc.aweme.crash.ahook.proxy;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;

/* loaded from: classes21.dex */
public class ProxyPhoneWindow {
    public void installDecor() {
        synchronized (this) {
            AHook.callOrigin("com.android.internal.policy.PhoneWindow.installDecor()V", this, new Object[0]);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("installDecor() called this = [");
        sb.append(this);
        sb.append("");
        AHook.getCallback().e("ProxyPhoneWindow", StringBuilderCache.release(sb), new Throwable());
    }
}
