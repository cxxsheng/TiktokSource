package com.ss.android.ugc.aweme.crash.ahook.proxy;

import X.C1267530iyq;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class ProxyView {
    public Matrix getMatrix() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
            Throwable th = new Throwable("getMatrix() called in not main thread");
            AHook.getCallback().e("ProxyView", "getMatrix() called in not main thread", th);
            Ensure.ensureNotReachHereWithLogType("LOG_TYPE_VIEW_GET_MATRIX", th, "ViewGetMatrixInNotMainThread");
            C1267530iyq.LIZ("ViewGetMatrixInNotMainThread", "getMatrix() called in not main thread", th);
        }
        return (Matrix) AHook.callOrigin("android.view.View.getMatrix()Landroid/graphics/Matrix;", this, new Object[0]);
    }
}
