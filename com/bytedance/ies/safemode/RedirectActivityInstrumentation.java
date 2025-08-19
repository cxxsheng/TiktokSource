package com.bytedance.ies.safemode;

import X.InterfaceC452960Hil;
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
    public final InterfaceC452960Hil mActivityRedirect;
    public final Instrumentation mInstrumentation;

    public static void hookInstrumentation(InterfaceC452960Hil interfaceC452960Hil) {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                return;
            }
            Field declaredField = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            Instrumentation instrumentation = (Instrumentation) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            if (instrumentation == null) {
                return;
            }
            declaredField.set(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new RedirectActivityInstrumentation(instrumentation, interfaceC452960Hil));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.red4", "hoins5", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RedirectActivityInstrumentation(Instrumentation instrumentation, InterfaceC452960Hil interfaceC452960Hil) {
        this.mInstrumentation = instrumentation;
        this.mActivityRedirect = interfaceC452960Hil;
    }

    private String redirect(String str, Intent intent) {
        InterfaceC452960Hil interfaceC452960Hil;
        if (!TextUtils.isEmpty(str) && intent != null && (interfaceC452960Hil = this.mActivityRedirect) != null) {
            return interfaceC452960Hil.LIZ(str, intent);
        }
        return str;
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) {
        return this.mInstrumentation.newActivity(classLoader, redirect(str, intent), intent);
    }
}
