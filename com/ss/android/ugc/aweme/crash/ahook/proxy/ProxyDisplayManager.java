package com.ss.android.ugc.aweme.crash.ahook.proxy;

import X.C1267530iyq;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class ProxyDisplayManager {
    public void registerDisplayListener(DisplayManager.DisplayListener displayListener, Handler handler) throws Throwable {
        Looper looper;
        Throwable th = new Throwable();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerDisplayListener() called with: listener = [");
        sb.append(displayListener);
        sb.append("], handler = [");
        sb.append(handler);
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        AHook.getCallback().e("ProxyDisplayManager", strRelease, th);
        if (handler != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != (looper = handler.getLooper())) {
            Ensure.ensureNotReachHereWithLogType("LOG_TYPE_DISPLAY_MANAGER", th, "DisplayManagerCreatedInNotMainThread");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", looper = [");
            sb2.append(looper);
            sb2.append("], queue = [");
            sb2.append(Looper.myQueue());
            sb2.append("], thread = [");
            sb2.append(ThreadMethodProxy.getLooperThread(looper));
            sb2.append("]");
            C1267530iyq.LIZ("ProxyDisplayManager", StringBuilderCache.release(sb2), th);
        }
        AHook.callOrigin("android.hardware.display.DisplayManager.registerDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Handler;)V", this, displayListener, handler);
    }
}
