package com.bytedance.sysoptimizer.javahook;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;

/* loaded from: classes21.dex */
public class ProxyViewRootImpl {
    public ProxyViewRootImpl(Context context, Display display) throws Throwable {
        AHook.callOrigin("android.view.ViewRootImpl(Landroid/content/Context;Landroid/view/Display;)V", this, context, display);
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyViewRootImpl() called with: context = [");
        sb.append(context);
        sb.append("], display = [");
        sb.append(display);
        sb.append("]");
        callback.e("ProxyViewRootImpl", StringBuilderCache.release(sb), new Throwable());
    }

    public ProxyViewRootImpl(Context context, Display display, Object obj) throws Throwable {
        AHook.callOrigin("android.view.ViewRootImpl(Landroid/content/Context;Landroid/view/Display;Landroid/view/IWindowSession;)V", this, context, display, obj);
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProxyViewRootImpl() called with: context = [");
        sb.append(context);
        sb.append("], display = [");
        sb.append(display);
        sb.append("], session = [");
        sb.append(obj);
        sb.append("]");
        callback.e("ProxyViewRootImpl", StringBuilderCache.release(sb), new Throwable());
    }

    public ProxyViewRootImpl(Context context, Display display, Object obj, Object obj2) throws Throwable {
        AHook.callOrigin("android.view.ViewRootImpl(Landroid/content/Context;Landroid/view/Display;Landroid/view/IWindowSession;Landroid/view/WindowLayout;)V", this, context, display, obj, obj2);
        AHook.ICallback callback = AHook.getCallback();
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
        callback.e("ProxyViewRootImpl", StringBuilderCache.release(sb), new Throwable());
    }

    public ProxyViewRootImpl(Context context, Display display, Object obj, boolean z) throws Throwable {
        int i = 0;
        AHook.callOrigin("android.view.ViewRootImpl(Landroid/content/Context;Landroid/view/Display;Landroid/view/IWindowSession;Z)V", this, context, display, obj, Boolean.valueOf(z));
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
        while (context instanceof ContextWrapper) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", ContextWrapper");
            sb2.append(i);
            sb2.append(" = ");
            sb2.append(context);
            strRelease = StringBuilderCache.release(sb2);
            context = ((ContextWrapper) context).getBaseContext();
            i++;
        }
        AHook.getCallback().e("ProxyViewRootImpl", strRelease, new Throwable());
    }
}
