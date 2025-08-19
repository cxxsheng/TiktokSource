package com.bytedance.sysoptimizer.javahook;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.bytedance.sysoptimizer.perflock.DoubleReflectUtils;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public class ProxyDisplayListenerDelegate {
    public ProxyDisplayListenerDelegate(DisplayManager.DisplayListener displayListener, Looper looper) throws Throwable {
        AHook.callOrigin("android.hardware.display.DisplayManagerGlobal$DisplayListenerDelegate(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Looper;)V", this, displayListener, looper);
        Throwable th = new Throwable();
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyDisplayListenerDelegate() called with: listener = [");
        sb.append(displayListener);
        sb.append("], looper = [");
        sb.append(looper);
        sb.append("]");
        callback.e("ProxyDisplayListenerDelegate", StringBuilderCache.release(sb), th);
        if (looper != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != looper) {
            throw new IllegalStateException();
        }
    }

    public ProxyDisplayListenerDelegate(DisplayManager.DisplayListener displayListener, Executor executor, long j) throws Throwable {
        Object field;
        AHook.callOrigin("android.hardware.display.DisplayManagerGlobal$DisplayListenerDelegate(Landroid/hardware/display/DisplayManager$DisplayListener;Ljava/util/concurrent/Executor;)V", this, displayListener, executor, Long.valueOf(j));
        Throwable th = new Throwable();
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyDisplayListenerDelegate() called with: listener = [");
        sb.append(displayListener);
        sb.append("], executor = [");
        sb.append(executor);
        sb.append("], eventsMask = [");
        sb.append(j);
        sb.append("]");
        callback.e("ProxyDisplayListenerDelegate", StringBuilderCache.release(sb), th);
        if (executor != null && executor.getClass().getName().equals("android.os.HandlerExecutor") && (field = DoubleReflectUtils.readField(executor, "mHandler")) != null && ((Handler) field).getLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            throw new IllegalStateException();
        }
    }

    public ProxyDisplayListenerDelegate(DisplayManager.DisplayListener displayListener, Looper looper, long j) throws Throwable {
        AHook.callOrigin("android.hardware.display.DisplayManagerGlobal$DisplayListenerDelegate(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Looper;J)V", this, displayListener, looper, Long.valueOf(j));
        Throwable th = new Throwable();
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyDisplayListenerDelegate() called with: listener = [");
        sb.append(displayListener);
        sb.append("], looper = [");
        sb.append(looper);
        sb.append("], eventsMask = [");
        sb.append(j);
        sb.append("]");
        callback.e("ProxyDisplayListenerDelegate", StringBuilderCache.release(sb), th);
        if (looper != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != looper) {
            throw new IllegalStateException();
        }
    }
}
