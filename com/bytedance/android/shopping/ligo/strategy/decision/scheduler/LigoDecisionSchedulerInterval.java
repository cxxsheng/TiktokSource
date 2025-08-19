package com.bytedance.android.shopping.ligo.strategy.decision.scheduler;

import X.InterfaceC2236281CXv;
import X.InterfaceC624390OUg;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LigoDecisionSchedulerInterval implements InterfaceC624390OUg {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;
    public final InterfaceC2236281CXv LJ;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((LigoDecisionSchedulerInterval$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.shopping.ligo.strategy.decision.scheduler.LigoDecisionSchedulerInterval$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LigoDecisionSchedulerInterval$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public int LJI;
    public volatile boolean LJII;

    @Override // X.InterfaceC624390OUg
    public final boolean isCompleted() {
        return this.LJII;
    }

    @Override // X.InterfaceC624390OUg
    public final void cancel() {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoScheduler");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scheduler [");
        sb.append(hashCode());
        sb.append("] is canceled");
        eCLoggerTag.d(StringBuilderCache.release(sb));
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJFF.getValue(), null);
        this.LJI = 0;
        this.LJII = false;
    }

    @Override // X.InterfaceC624390OUg
    public final void LIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((Handler) this.LJFF.getValue()).postDelayed(new Runnable() { // from class: X.1CY0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ(action);
            }
        }, this.LIZ);
    }

    public final void LIZIZ(final Function0<Unit> function0) {
        if (!this.LIZLLL) {
            InterfaceC2236281CXv interfaceC2236281CXv = this.LJ;
            if (interfaceC2236281CXv != null) {
                interfaceC2236281CXv.LIZIZ();
            }
            function0.invoke();
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoScheduler");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scheduler [");
            sb.append(hashCode());
            sb.append("] run ");
            sb.append(this.LJI);
            sb.append(" times.");
            eCLoggerTag.d(StringBuilderCache.release(sb));
            this.LJI++;
            InterfaceC2236281CXv interfaceC2236281CXv2 = this.LJ;
            if (interfaceC2236281CXv2 != null) {
                interfaceC2236281CXv2.LIZ();
            }
        }
        this.LIZLLL = false;
        int i = this.LIZJ;
        if (i == 0 || (i > 0 && this.LJI < i)) {
            ((Handler) this.LJFF.getValue()).postDelayed(new Runnable() { // from class: X.1CXz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(function0);
                }
            }, this.LIZIZ);
        } else {
            this.LJII = true;
        }
    }

    public LigoDecisionSchedulerInterval(int i, int i2, int i3, boolean z, InterfaceC2236281CXv interfaceC2236281CXv) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = interfaceC2236281CXv;
    }
}
