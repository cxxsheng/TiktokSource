package com.bytedance.android.shopping.ligo.strategy.decision.scheduler;

import X.InterfaceC2236281CXv;
import X.InterfaceC624390OUg;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LigoDecisionSchedulerDelayRun implements InterfaceC624390OUg {
    public final int LIZ;
    public final InterfaceC2236281CXv LIZIZ;
    public volatile boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((LigoDecisionSchedulerDelayRun$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.shopping.ligo.strategy.decision.scheduler.LigoDecisionSchedulerDelayRun$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LigoDecisionSchedulerDelayRun$mainHandler$2_invoke");
            return transmitHandler;
        }
    });

    @Override // X.InterfaceC624390OUg
    public final boolean isCompleted() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC624390OUg
    public final void cancel() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZLLL.getValue(), null);
        this.LIZJ = false;
    }

    @Override // X.InterfaceC624390OUg
    public final void LIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((Handler) this.LIZLLL.getValue()).postDelayed(new Runnable() { // from class: X.1CXw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC2236281CXv interfaceC2236281CXv = this.a.LIZIZ;
                if (interfaceC2236281CXv != null) {
                    interfaceC2236281CXv.LIZIZ();
                }
                action.invoke();
                InterfaceC2236281CXv interfaceC2236281CXv2 = this.a.LIZIZ;
                if (interfaceC2236281CXv2 != null) {
                    interfaceC2236281CXv2.LIZ();
                }
                this.a.LIZJ = true;
            }
        }, this.LIZ);
    }

    public LigoDecisionSchedulerDelayRun(int i, InterfaceC2236281CXv interfaceC2236281CXv) {
        this.LIZ = i;
        this.LIZIZ = interfaceC2236281CXv;
    }
}
