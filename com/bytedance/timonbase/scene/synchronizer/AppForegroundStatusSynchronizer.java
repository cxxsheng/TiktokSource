package com.bytedance.timonbase.scene.synchronizer;

import X.C0IV4;
import X.C1243720iMR;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timonbase.scene.lifecycle.ForegroundState;
import com.bytedance.timonbase.scene.lifecycle.MultiProcessBackgroundReferee;
import com.bytedance.timonbase.scene.synchronizer.AppForegroundStatusSynchronizer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppForegroundStatusSynchronizer implements C0IV4<ForegroundState> {
    public static ForegroundState LIZ;
    public static final TransmitHandler LIZJ;
    public static final Lazy LIZLLL;
    public static final AppForegroundStatusSynchronizer LJ = new AppForegroundStatusSynchronizer();
    public static final int LIZIZ = Process.myPid();

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppForegroundStatusSynchronizer_<clinit>_handler");
        LIZJ = transmitHandler;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(308));
    }

    @Override // X.C0IV4
    public final void LIZ(final Object obj) {
        if (obj instanceof ForegroundState) {
            ForegroundState foregroundState = (ForegroundState) obj;
            if (foregroundState.a != LIZIZ) {
                MultiProcessBackgroundReferee multiProcessBackgroundReferee = MultiProcessBackgroundReferee.g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) LIZLLL.getValue());
                sb.append(" onBroadcastReceive foreground ");
                sb.append(foregroundState.b);
                C1243720iMR.LJ("MultiProcessBackgroundReferee", StringBuilderCache.release(sb));
                multiProcessBackgroundReferee.LIZJ(foregroundState.a, !foregroundState.b);
                return;
            }
            return;
        }
        if (!(obj instanceof Integer)) {
            return;
        }
        MultiProcessBackgroundReferee multiProcessBackgroundReferee2 = MultiProcessBackgroundReferee.g;
        if (multiProcessBackgroundReferee2.isAppBackground()) {
            multiProcessBackgroundReferee2.LIZJ(((Number) obj).intValue(), false);
        }
        if (!(!Intrinsics.areEqual(obj, Integer.valueOf(LIZIZ)))) {
            return;
        }
        TransmitHandler transmitHandler = LIZJ;
        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        transmitHandler.postDelayed(new Runnable() { // from class: X.0IV3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                ForegroundState foregroundState2 = AppForegroundStatusSynchronizer.LIZ;
                sb2.append((String) AppForegroundStatusSynchronizer.LIZLLL.getValue());
                sb2.append(" 心跳超时, 进入后台");
                C1243720iMR.LJ("MultiProcessBackgroundReferee", StringBuilderCache.release(sb2));
                MultiProcessBackgroundReferee.g.LIZJ(((Number) obj).intValue(), true);
            }
        }, 20000L);
    }
}
