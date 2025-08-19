package com.bytedance.bdlocation.utils;

import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class BDLocationReflectUtils {
    public static final Method AWEME_INIT_LOCATION_METHOD;
    public static final Object COMPANION_OBJECT_IN_AWEME;

    static {
        Object obj;
        Method declaredMethod = null;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.location.SimpleLocationHelper");
            Logger.i("passive-init", "reflectInvokeAwemeLocationInit: SimpleLocationHelperClass: " + clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            Logger.i("passive-init", "reflectInvokeAwemeLocationInit: CompanionField: " + declaredField);
            obj = declaredField.get(null);
            try {
                Class<?> cls = obj.getClass();
                Logger.i("passive-init", "reflectInvokeAwemeLocationInit: CompanionClass: " + cls);
                declaredMethod = cls.getDeclaredMethod("weakEnsureLocationInitialized", new Class[0]);
                declaredMethod.setAccessible(true);
                Logger.i("passive-init", "reflectInvokeAwemeLocationInit: initLocationMethod: " + declaredMethod);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.bdl.ut.BDLocationReflectUtils", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Logger.e("passive-init", "reflectInvokeAwemeLocationInit: error", th);
                AWEME_INIT_LOCATION_METHOD = declaredMethod;
                COMPANION_OBJECT_IN_AWEME = obj;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
        AWEME_INIT_LOCATION_METHOD = declaredMethod;
        COMPANION_OBJECT_IN_AWEME = obj;
    }

    public static void weakEnsureAwemeLocationInit() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        long jUptimeMillis = SystemClock.uptimeMillis();
        String str2 = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sdk weakEnsureAwemeLocationInit, mainThread: ");
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                z5 = true;
            } else {
                z5 = false;
            }
            sb.append(z5);
            sb.append(", threadName: ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append(", AWEME_INIT_LOCATION_METHOD: ");
            Method method = AWEME_INIT_LOCATION_METHOD;
            sb.append(method);
            sb.append(", COMPANION_OBJECT_IN_AWEME_ILT: ");
            Object obj = COMPANION_OBJECT_IN_AWEME;
            sb.append(obj);
            Logger.i("passive-init", StringBuilderCache.release(sb));
            if (method != null && obj != null) {
                str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
                z = true;
            } else {
                str = "reflect_method_not_found";
                z = false;
            }
            th = null;
            str2 = str;
        } catch (Throwable th) {
            th = th;
            CatcherTrace.reportThrowable(th, "c.b.bdl.ut.BDLocationReflectUtils", "weakEnsureAwemeLocationInit", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.e("passive-init", "weakEnsureAwemeLocationInit: error", th);
            z = false;
        }
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            z2 = true;
        } else {
            z2 = false;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (AWEME_INIT_LOCATION_METHOD != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (COMPANION_OBJECT_IN_AWEME != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (str2 == null) {
            str2 = "error_result_null";
        }
        LocationMonitor.monitorPassiveInit(z2, jUptimeMillis2, z3, z4, z, str2, th);
    }
}
