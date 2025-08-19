package com.bytedance.pangle.util;

import O.O;
import android.app.Activity;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.activity.IPluginActivity;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public final class a {
    public static int[] a(Activity activity) {
        Resources.Theme theme = activity.getTheme();
        if (theme == null) {
            return null;
        }
        try {
            if (i.h()) {
                Object field = FieldUtils.readField(theme, "mThemeImpl");
                if (field == null) {
                    return null;
                }
                try {
                    Object objInvokeMethod = MethodUtils.invokeMethod(field, "getKey", new Object[0]);
                    if (objInvokeMethod != null) {
                        return (int[]) FieldUtils.readField(objInvokeMethod, "mResId");
                    }
                } catch (Exception unused) {
                }
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(com.bytedance.pangle.b.b.a.a(field.getClass(), "getKey", new Class[0]), field, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                    ZeusLogger.d("Zeus/activity_pangle", "getKey failed!");
                    return null;
                }
                ZeusLogger.d("Zeus/activity_pangle", "getKey success by doubleReflector!");
                return (int[]) com.bytedance.pangle.b.b.a.a(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass(), "mResId").get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            }
            Object objInvokeMethod2 = MethodUtils.invokeMethod(theme, "getKey", new Object[0]);
            if (objInvokeMethod2 == null) {
                return null;
            }
            return (int[]) FieldUtils.readField(objInvokeMethod2, "mResId");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.uti.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.d("Zeus/activity_pangle", O.C("getKey exception!", th.getMessage()));
            return null;
        }
    }

    public static void a(com.bytedance.pangle.wrapper.a aVar, Activity activity) {
        try {
            FieldUtils.writeField(aVar, "mTheme", (Object) null);
            FieldUtils.writeField((Object) aVar, "mThemeResource", (Object) 0);
            int[] iArrA = a(activity);
            if (iArrA == null) {
                return;
            }
            for (int i : iArrA) {
                if (i != 0) {
                    aVar.setWrapperActivityTheme(i);
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void a(IPluginActivity iPluginActivity, Activity activity) {
        try {
            FieldUtils.writeField(iPluginActivity, "mTheme", (Object) null);
            FieldUtils.writeField((Object) iPluginActivity, "mThemeResource", (Object) 0);
            int[] iArrA = a(activity);
            if (iArrA == null) {
                return;
            }
            for (int i : iArrA) {
                if (i != 0) {
                    iPluginActivity.setProxyTheme2Plugin(i);
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
