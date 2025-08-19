package com.ss.android.ugc.aweme.crash.ahook.proxy;

import X.C1267530iyq;
import android.content.Context;
import android.view.Display;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class ProxyViewRootImpl {
    private void check(Throwable th, String str) {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
            Ensure.ensureNotReachHereWithLogType("LOG_TYPE_VIEW_ROOT_IMPL", th, "ViewRootImplCreatedInNotMainThread");
            C1267530iyq.LIZ("ProxyViewRootImpl", str, th);
        }
    }

    public ProxyViewRootImpl(Context context, Display display) throws Throwable {
        AHook.callOrigin("android.view.ViewRootImpl(Landroid/content/Context;Landroid/view/Display;)V", this, context, display);
        Throwable th = new Throwable();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyViewRootImpl() called with: context = [");
        sb.append(context);
        sb.append("], display = [");
        sb.append(display);
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        AHook.getCallback().e("ProxyViewRootImpl", strRelease, th);
        check(th, strRelease);
    }

    public ProxyViewRootImpl(Context context, Display display, Object obj) throws Throwable {
        AHook.callOrigin("android.view.ViewRootImpl(Landroid/content/Context;Landroid/view/Display;Landroid/view/IWindowSession;)V", this, context, display, obj);
        Throwable th = new Throwable();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyViewRootImpl() called with: context = [");
        sb.append(context);
        sb.append("], display = [");
        sb.append(display);
        sb.append("], session = [");
        sb.append(obj);
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        AHook.getCallback().e("ProxyViewRootImpl", strRelease, th);
        check(th, strRelease);
    }

    public ProxyViewRootImpl(Context context, Display display, Object obj, boolean z) throws Throwable {
        AHook.callOrigin("android.view.ViewRootImpl(Landroid/content/Context;Landroid/view/Display;Landroid/view/IWindowSession;Z)V", this, context, display, obj, Boolean.valueOf(z));
        Throwable th = new Throwable();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyViewRootImpl() called with: context = [");
        sb.append(context);
        sb.append("], display = [");
        sb.append(display);
        sb.append("], session = [");
        sb.append(obj);
        sb.append("], b = [");
        sb.append(z);
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        AHook.getCallback().e("ProxyViewRootImpl", strRelease, th);
        check(th, strRelease);
    }

    public ProxyViewRootImpl(Context context, Display display, Object obj, Object obj2) throws Throwable {
        AHook.callOrigin("android.view.ViewRootImpl(Landroid/content/Context;Landroid/view/Display;Landroid/view/IWindowSession;Landroid/view/WindowLayout;)V", this, context, display, obj, obj2);
        Throwable th = new Throwable();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyViewRootImpl() called with: context = [");
        sb.append(context);
        sb.append("], display = [");
        sb.append(display);
        sb.append("], session = [");
        sb.append(obj);
        sb.append("], windowLayout = [");
        sb.append(obj2);
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        AHook.getCallback().e("ProxyViewRootImpl", strRelease, th);
        check(th, strRelease);
    }
}
