package com.ss.avframework.utils;

import android.content.Context;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class TransportContextUtils {
    public static WeakReference<Context> mContext;

    public static Context getContext() {
        WeakReference<Context> weakReference = mContext;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void initContext(Context context) {
        if (context != null && mContext == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TransportContextUtils calling setContext :");
            sb.append(context);
            AVLog.ioe("TransportContextUtils", StringBuilderCache.release(sb), new AndroidRuntimeException("TransportContextUtils initContext"));
            mContext = new WeakReference<>(context.getApplicationContext());
            try {
                Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.live.ttquic.ContextUtils").getMethod("initApplicationContext", Context.class);
                method.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{context.getApplicationContext()});
                Method method2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.live.ttquic.JNIUtils").getMethod("setClassLoader", ClassLoader.class);
                method2.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{context.getClassLoader()});
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.ut.TransportContextUtils", "initContext", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TransportContextUtils initApplicationContext :");
                sb2.append(e);
                AVLog.ioe("TransportContextUtils", StringBuilderCache.release(sb2), new AndroidRuntimeException("initApplicationContext fail"));
                AVLog.logKibana(6, "TransportContextUtils", "initContext", e);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("TransportContextUtils no need to set Context:");
        Object obj = mContext;
        if (obj == null) {
            obj = "[null]";
        }
        sb3.append(obj);
        Object obj2 = context;
        if (context == null) {
            obj2 = "[null]";
        }
        sb3.append(obj2);
        AVLog.ioe("TransportContextUtils", StringBuilderCache.release(sb3), new AndroidRuntimeException("TransportContextUtils initContext"));
    }
}
