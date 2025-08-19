package com.bytedance.nita.schduler;

import X.C1F6P;
import X.C2305501F6b;
import android.content.Context;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaMonitor;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.NitaThreadMode;
import com.bytedance.nita.schduler.AbsSchduler$getInflateFunc$func$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes47.dex */
public final class AbsSchduler$getInflateFunc$func$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $count;
    public final /* synthetic */ Function0 $getContext;
    public final /* synthetic */ Function0 $inflate;
    public final /* synthetic */ INitaView $nitaView;
    public final /* synthetic */ Function0 $predicate;
    public final /* synthetic */ AbsSchduler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSchduler$getInflateFunc$func$1(AbsSchduler absSchduler, Function0 function0, INitaView iNitaView, Function0 function02, Function0 function03, int i, Context context) {
        super(0);
        this.this$0 = absSchduler;
        this.$getContext = function0;
        this.$nitaView = iNitaView;
        this.$predicate = function02;
        this.$inflate = function03;
        this.$count = i;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        Context context = (Context) this.$getContext.invoke();
        if (context != null && C2305501F6b.LIZ(context)) {
            if (this.$nitaView.threadMode() == NitaThreadMode.SINGLE) {
                C1F6P.LJ.LIZIZ().post(new Runnable() { // from class: X.1F6Y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (((Boolean) this.a.$predicate.invoke()).booleanValue()) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.a.$inflate.invoke();
                            Nita.INSTANCE.getClass();
                            INitaMonitor iNitaMonitorLJIIIZ = Nita.LJIIIZ();
                            if (iNitaMonitorLJIIIZ != null) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                AbsSchduler$getInflateFunc$func$1 absSchduler$getInflateFunc$func$1 = this.a;
                                iNitaMonitorLJIIIZ.logPreCreateTimeCost(jCurrentTimeMillis2, absSchduler$getInflateFunc$func$1.$nitaView, absSchduler$getInflateFunc$func$1.$count, absSchduler$getInflateFunc$func$1.$context);
                            }
                            AbsSchduler$getInflateFunc$func$1 absSchduler$getInflateFunc$func$12 = this.a;
                            absSchduler$getInflateFunc$func$12.this$0.LJFF(absSchduler$getInflateFunc$func$12.$nitaView);
                        }
                    }
                });
            } else {
                C1F6P.LJ.LIZJ().execute(new Runnable() { // from class: X.1F6Z
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (((Boolean) this.a.$predicate.invoke()).booleanValue()) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.a.$inflate.invoke();
                            Nita.INSTANCE.getClass();
                            INitaMonitor iNitaMonitorLJIIIZ = Nita.LJIIIZ();
                            if (iNitaMonitorLJIIIZ != null) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                AbsSchduler$getInflateFunc$func$1 absSchduler$getInflateFunc$func$1 = this.a;
                                iNitaMonitorLJIIIZ.logPreCreateTimeCost(jCurrentTimeMillis2, absSchduler$getInflateFunc$func$1.$nitaView, absSchduler$getInflateFunc$func$1.$count, absSchduler$getInflateFunc$func$1.$context);
                            }
                            AbsSchduler$getInflateFunc$func$1 absSchduler$getInflateFunc$func$12 = this.a;
                            absSchduler$getInflateFunc$func$12.this$0.LJFF(absSchduler$getInflateFunc$func$12.$nitaView);
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
