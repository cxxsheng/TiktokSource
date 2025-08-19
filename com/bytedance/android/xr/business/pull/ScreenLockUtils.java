package com.bytedance.android.xr.business.pull;

import X.C1822360xPj;
import X.C438820H2n;
import X.InterfaceC438830H2o;
import android.app.KeyguardManager;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ScreenLockUtils {
    public static InterfaceC438830H2o LIZIZ;
    public static final ScreenLockUtils LIZ = new ScreenLockUtils();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(29));

    public final synchronized void LIZJ() {
        if (LIZIZ != null) {
            LIZIZ = null;
            C1822360xPj.LJIIIIZZ(AFLambdaS334S0000000_36.get$arr$(100), null);
        }
    }

    public static boolean LIZ() {
        try {
            Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("keyguard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
            return ((KeyguardManager) systemService).isKeyguardLocked();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.pul.scr40", "isscrloc4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final synchronized void LIZIZ(InterfaceC438830H2o listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LIZIZ == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            if (Build.VERSION.SDK_INT >= 34) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(XQContext.INSTANCE.getContextSecurity(), (C438820H2n) LIZJ.getValue(), intentFilter, 2);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(XQContext.INSTANCE.getContextSecurity(), (C438820H2n) LIZJ.getValue(), intentFilter);
            }
        }
        LIZIZ = listener;
    }
}
