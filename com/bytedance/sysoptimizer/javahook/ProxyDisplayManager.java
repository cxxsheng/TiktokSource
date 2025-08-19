package com.bytedance.sysoptimizer.javahook;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;

/* loaded from: classes21.dex */
public class ProxyDisplayManager {
    public void registerDisplayListener(DisplayManager.DisplayListener displayListener, Handler handler) throws Throwable {
        Throwable th = new Throwable();
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerDisplayListener() called with: listener = [");
        sb.append(displayListener);
        sb.append("], handler = [");
        sb.append(handler);
        sb.append("]");
        callback.e("ProxyDisplayManager", StringBuilderCache.release(sb), th);
        if (handler != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            handler.getLooper();
        }
        AHook.callOrigin("android.hardware.display.DisplayManager.registerDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Handler;)V", this, displayListener, handler);
    }
}
