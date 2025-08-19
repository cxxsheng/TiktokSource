package com.ss.android.ugc.aweme.playlet.schedule;

import X.AbstractC1698820uCT;
import X.C1698830uCU;
import X.RunnableC1698790uCQ;
import X.RunnableC1698800uCR;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletBootSchedule {
    public static final CopyOnWriteArrayList<AbstractC1698820uCT> LIZ = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<AbstractC1698820uCT> LIZIZ = new CopyOnWriteArrayList<>();
    public static final TransmitHandler LIZJ;
    public static final RunnableC1698790uCQ LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayletBootSchedule_<clinit>_mHandler");
        LIZJ = transmitHandler;
        LIZLLL = RunnableC1698790uCQ.a;
    }

    public static void LIZIZ() {
        C1698830uCU.LIZ = true;
        ToolsExtKt.runInUIThread(AFLambdaS331S0000000_33.get$arr$(748));
        QExecutor.INSTANCE.LIZIZ().post(RunnableC1698800uCR.a);
        QmiHandler.removeCallbacks2(LIZJ, LIZLLL);
    }

    public static void LIZ(final AbstractC1698820uCT task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (C1698830uCU.LIZ) {
            if (task.LIZIZ() == 1) {
                if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    task.LIZ();
                    return;
                } else {
                    ToolsExtKt.runInUIThread(new ALambdaS864S0100000_33(task, 970));
                    return;
                }
            }
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0uCS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    task.LIZ();
                }
            });
            return;
        }
        if (task.LIZIZ() == 1) {
            LIZ.add(task);
        } else {
            LIZIZ.add(task);
        }
    }
}
