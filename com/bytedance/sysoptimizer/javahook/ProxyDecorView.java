package com.bytedance.sysoptimizer.javahook;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class ProxyDecorView {
    public static ViewGroup asDecorView(Object obj) {
        return (ViewGroup) obj;
    }

    public ProxyDecorView(Context context, int i, Object obj, WindowManager.LayoutParams layoutParams) throws Throwable {
        int i2 = 0;
        AHook.callOrigin("com.android.internal.policy.DecorView(Landroid/content/Context;ILcom/android/internal/policy/PhoneWindow;Landroid/view/WindowManager$LayoutParams;)V", this, context, Integer.valueOf(i), obj, layoutParams);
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
        while (context instanceof ContextWrapper) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", ContextWrapper");
            sb2.append(i2);
            sb2.append(" = ");
            sb2.append(context);
            strRelease = StringBuilderCache.release(sb2);
            context = ((ContextWrapper) context).getBaseContext();
            i2++;
        }
        ViewGroup viewGroupAsDecorView = asDecorView(this);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", decorView.getContext = ");
        sb3.append(viewGroupAsDecorView.getContext());
        String strRelease2 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append(", window.getContext = ");
        sb4.append(((Window) obj).getContext());
        AHook.getCallback().e("ProxyDecorView", StringBuilderCache.release(sb4), new Throwable());
        ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        ThreadMethodProxy.currentThread();
    }
}
