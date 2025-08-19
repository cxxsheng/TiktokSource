package com.ss.android.ugc.aweme.crash.ahook.proxy;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class ProxyActivity {
    public static Activity toActivity(Object obj) {
        return (Activity) obj;
    }

    public void setTheme(int i) throws Throwable {
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTheme() called with: resid = [");
        sb.append(i);
        sb.append("], key = [");
        sb.append("android.app.Activity.setTheme(I)V");
        sb.append("]");
        callback.e("ProxyActivity", StringBuilderCache.release(sb));
        AHook.callOrigin("android.app.Activity.setTheme(I)V", this, Integer.valueOf(i));
        AHook.ICallback callback2 = AHook.getCallback();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setTheme() called with: resid = [");
        sb2.append(i);
        sb2.append("]");
        callback2.e("ProxyActivity", StringBuilderCache.release(sb2), new Throwable());
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(toActivity(this).getWindow());
        }
    }
}
