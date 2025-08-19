package com.ss.android.ugc.aweme.utils;

import X.C083Q;
import Y.ACallableS389S0100000_1;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ThreadExtensionKt {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadExtensionKt_<clinit>_uiHandler");
        LIZ = transmitHandler;
    }

    public static final void LIZ(Runnable run) {
        Intrinsics.checkNotNullParameter(run, "run");
        QmiHandler.removeCallbacks2(LIZ, run);
    }

    public static final void LJFF(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        AsyncStackHandler.postAtFrontOfQueue(LIZ, new C083Q(action));
    }

    public static void LIZIZ(Function0 action) {
        ExecutorService executor = Task.BACKGROUND_EXECUTOR;
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            Task.call(new ACallableS389S0100000_1(action, 24), executor);
        } else {
            action.invoke();
        }
    }

    public static final void LIZJ(long j, Runnable run) {
        Intrinsics.checkNotNullParameter(run, "run");
        if (j > 0) {
            LIZ.postDelayed(run, j);
        } else {
            LIZ.post(run);
        }
    }

    public static final void LIZLLL(long j, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (j <= 0) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                action.invoke();
                return;
            } else {
                LIZ.post(new C083Q(action));
                return;
            }
        }
        LIZ.postDelayed(new C083Q(action), j);
    }

    public static final void postOnUIThread(long j, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (j <= 0) {
            LIZ.post(new C083Q(action));
        } else {
            LIZ.postDelayed(new C083Q(action), j);
        }
    }
}
