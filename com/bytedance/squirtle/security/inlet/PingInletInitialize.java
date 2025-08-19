package com.bytedance.squirtle.security.inlet;

import X.C0H25;
import X.C710202jB;
import X.InterfaceC2395571IjQ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PingInletInitialize implements InterfaceC2395571IjQ {
    public static final PingInletInitialize LIZJ = new PingInletInitialize();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PingInletInitialize$wakeMethod$2) new Function0<Method>() { // from class: com.bytedance.squirtle.security.inlet.PingInletInitialize$wakeMethod$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.squirtle.security.ini.PingEvent").getDeclaredMethod("onWakeupInletShield", Context.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.PingInletInitialize$wakeMethod$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Method) objCreateFailure;
        }
    });
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    @Override // X.InterfaceC2395571IjQ
    public final void LIZ(Activity activity) {
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LIZIZ(Context context, Intent intent, int i, Bundle bundle) {
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LIZJ(Context context, Intent intent, Bundle bundle) {
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LIZLLL(Activity activity, Intent intent) {
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LJ(Activity activity) {
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LJFF(Context context, Intent intent, int i) {
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LJII(Context context, Intent intent) {
    }

    @Override // X.InterfaceC2395571IjQ
    public final void callActivityOnPause(Activity activity) {
    }

    @Override // X.InterfaceC2395571IjQ
    public final void callActivityOnResume(Activity activity) {
    }

    @Override // X.InterfaceC2395571IjQ
    public final void callActivityOnStop(Activity activity) {
    }

    public static boolean LJIIIIZZ(Context context) {
        Method method;
        if (LIZIZ.compareAndSet(false, true) && (method = (Method) LIZ.getValue()) != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{context});
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.PingInletInitialize", "forceWakeup", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return false;
    }

    @Override // X.InterfaceC2395571IjQ
    public final void LJI(Activity activity, Bundle bundle) {
        if (!C710202jB.LIZIZ(activity.getApplication())) {
            Intent intent = activity.getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
            String strLIZIZ = C0H25.LIZIZ(intent, "__inlet_traffic_route_through__");
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkExpressionValueIsNotNull(applicationContext, "activity.applicationContext");
                LJIIIIZZ(applicationContext);
            }
        }
    }
}
