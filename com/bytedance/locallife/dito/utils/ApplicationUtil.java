package com.bytedance.locallife.dito.utils;

import X.C623302Om;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ApplicationUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ApplicationUtil$application$2) new Function0<Application>() { // from class: com.bytedance.locallife.dito.utils.ApplicationUtil$application$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.reflect.Method] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Application invoke() throws NoSuchMethodException, SecurityException {
            C623302Om c623302OmLIZIZ;
            Method declaredMethod;
            Lazy lazy = ApplicationUtil.LIZ;
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
                C623302Om c623302Om = new C623302Om(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                Object[] objArr = new Object[0];
                Class<?>[] clsArr = new Class[0];
                try {
                    try {
                        declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("currentApplication", clsArr);
                    } catch (NoSuchMethodException e) {
                        declaredMethod = "exactMethod";
                        CatcherTrace.reportThrowable(e, "c.b.lo.dit.ut.Reflect", "exactMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                        do {
                            try {
                                declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("currentApplication", clsArr);
                            } catch (NoSuchMethodException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.lo.dit.ut.Reflect", declaredMethod, "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getSuperclass();
                                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                                    throw new NoSuchMethodException();
                                }
                            }
                        } while (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null);
                        throw new NoSuchMethodException();
                    }
                    c623302OmLIZIZ = C623302Om.LIZIZ(c623302Om.LIZIZ, declaredMethod, objArr);
                } catch (NoSuchMethodException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.lo.dit.ut.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    try {
                        c623302OmLIZIZ = C623302Om.LIZIZ(c623302Om.LIZIZ, c623302Om.LIZJ(clsArr), objArr);
                    } catch (NoSuchMethodException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.lo.dit.ut.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                        throw new ReflectException(e4);
                    }
                }
                Object obj = c623302OmLIZIZ.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(obj, "onClass(\"android.app.Act…\")\n                .get()");
                return (Application) obj;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.b.lo.dit.ut.Reflect", "fona", "java/lang/Exception", ProfileManager.VERSION);
                throw new ReflectException(e5);
            }
        }
    });

    public static Application LIZ() {
        return (Application) LIZ.getValue();
    }
}
