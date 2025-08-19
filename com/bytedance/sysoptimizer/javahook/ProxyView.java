package com.bytedance.sysoptimizer.javahook;

import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class ProxyView {
    public Matrix getMatrix() {
        AHook.getCallback().e("ProxyView", "getMatrix() called", new Throwable());
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
            AHook.getCallback().e("ProxyView", "getMatrix() called in sub thread", new Throwable());
        }
        return (Matrix) AHook.callOrigin("android.view.View.getMatrix()Landroid/graphics/Matrix;", this, new Object[0]);
    }
}
