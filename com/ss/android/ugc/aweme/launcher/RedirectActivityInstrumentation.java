package com.ss.android.ugc.aweme.launcher;

import X.InterfaceC452940Hij;
import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class RedirectActivityInstrumentation extends Instrumentation {
    public final InterfaceC452940Hij mActivityRedirect;
    public final Instrumentation mInstrumentation;

    public static void hookInstrumentation(InterfaceC452940Hij interfaceC452940Hij) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Field declaredField;
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
            if (declaredMethod == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null || (declaredField = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getDeclaredField("mInstrumentation")) == null) {
                return;
            }
            declaredField.setAccessible(true);
            Instrumentation instrumentation = (Instrumentation) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            if (instrumentation == null) {
                return;
            }
            declaredField.set(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new RedirectActivityInstrumentation(instrumentation, interfaceC452940Hij));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lau1.red4", "hoins5", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private String redirect(String str, Intent intent) {
        TextUtils.isEmpty(str);
        return str;
    }

    public RedirectActivityInstrumentation(Instrumentation instrumentation, InterfaceC452940Hij interfaceC452940Hij) {
        this.mInstrumentation = instrumentation;
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) {
        redirect(str, intent);
        return this.mInstrumentation.newActivity(classLoader, str, intent);
    }
}
