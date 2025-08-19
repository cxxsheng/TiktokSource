package com.bytedance.android.shopping.ligo.strategy.decision.scheduler;

import X.InterfaceC2236281CXv;
import X.InterfaceC624390OUg;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LigoDecisionSchedulerDefault implements InterfaceC624390OUg {
    public final InterfaceC2236281CXv LIZ;
    public volatile boolean LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((LigoDecisionSchedulerDefault$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.shopping.ligo.strategy.decision.scheduler.LigoDecisionSchedulerDefault$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LigoDecisionSchedulerDefault$mainHandler$2_invoke");
            return transmitHandler;
        }
    });

    @Override // X.InterfaceC624390OUg
    public final void cancel() {
    }

    @Override // X.InterfaceC624390OUg
    public final boolean isCompleted() {
        return this.LIZIZ;
    }

    public LigoDecisionSchedulerDefault(InterfaceC2236281CXv interfaceC2236281CXv) {
        this.LIZ = interfaceC2236281CXv;
    }

    @Override // X.InterfaceC624390OUg
    public final void LIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            InterfaceC2236281CXv interfaceC2236281CXv = this.LIZ;
            if (interfaceC2236281CXv != null) {
                interfaceC2236281CXv.LIZIZ();
            }
            action.invoke();
            InterfaceC2236281CXv interfaceC2236281CXv2 = this.LIZ;
            if (interfaceC2236281CXv2 != null) {
                interfaceC2236281CXv2.LIZ();
            }
            this.LIZIZ = true;
            return;
        }
        ((Handler) this.LIZJ.getValue()).post(new Runnable() { // from class: X.1CXu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC2236281CXv interfaceC2236281CXv3 = this.a.LIZ;
                if (interfaceC2236281CXv3 != null) {
                    interfaceC2236281CXv3.LIZIZ();
                }
                action.invoke();
                InterfaceC2236281CXv interfaceC2236281CXv4 = this.a.LIZ;
                if (interfaceC2236281CXv4 != null) {
                    interfaceC2236281CXv4.LIZ();
                }
                this.a.LIZIZ = true;
            }
        });
    }
}
