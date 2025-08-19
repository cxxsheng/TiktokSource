package com.ss.android.ugc.aweme.crash.ahook.proxy;

import X.C1267530iyq;
import android.content.Context;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class ProxyDecorView {
    public ProxyDecorView(Context context, int i, Object obj, WindowManager.LayoutParams layoutParams) throws Throwable {
        AHook.callOrigin("com.android.internal.policy.DecorView(Landroid/content/Context;ILcom/android/internal/policy/PhoneWindow;Landroid/view/WindowManager$LayoutParams;)V", this, context, Integer.valueOf(i), obj, layoutParams);
        Throwable th = new Throwable();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyDecorView() called with: context = [");
        sb.append(context);
        sb.append("], featureId = [");
        sb.append(i);
        sb.append("], window = [");
        sb.append(obj);
        sb.append("], params = [");
        sb.append(layoutParams);
        sb.append("], this = [");
        sb.append(this);
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        AHook.getCallback().e("ProxyDecorView", strRelease, th);
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
            Ensure.ensureNotReachHereWithLogType("LOG_TYPE_DECOR_VIEW", th, "DecorViewCreatedInNotMainThread");
            C1267530iyq.LIZ("ProxyDecorView", strRelease, th);
        }
    }
}
