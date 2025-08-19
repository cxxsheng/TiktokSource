package com.bytedance.ttcjpaysdk.code.common.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class CJReferrerUtil {
    public static Object LIZ(Object obj) {
        try {
            return LIZIZ(obj);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.ttcjpaysdk.code.com.uti.CJReferrerUtil", "gfie", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ttcjpaysdk.code.com.uti.CJReferrerUtil", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static Object LIZIZ(Object obj) throws NoSuchFieldException, SecurityException {
        Class<?> superclass = obj.getClass();
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = superclass.getDeclaredField("mReferrer");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.ttcjpaysdk.code.com.uti.CJReferrerUtil", "gfieorthr2", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                superclass = superclass.getSuperclass();
            }
            if (superclass == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    public static String[] LIZJ(Activity activity) {
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(ActivityManager.class.getMethod("getService", new Class[0]), null, new Object[0]);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getPackagesForUid(activity.getPackageManager(), ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getMethod("getLaunchedFromUid", IBinder.class), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{(IBinder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Activity.class.getMethod("getActivityToken", new Class[0]), activity, new Object[0])})).intValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttcjpaysdk.code.com.uti.CJReferrerUtil", "reRealPackages", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
