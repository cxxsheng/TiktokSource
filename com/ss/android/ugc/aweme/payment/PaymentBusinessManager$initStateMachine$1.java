package com.ss.android.ugc.aweme.payment;

import X.AbstractC909660Zfd;
import X.C1694220u53;
import X.C1CZE;
import X.C1CZM;
import X.C1CZO;
import X.C1CZV;
import X.C2236651CZg;
import X.C2236691CZk;
import X.C2237591CbC;
import X.C2237611CbE;
import X.C2237621CbF;
import X.C2237631CbG;
import X.C2237641CbH;
import X.C2237651CbI;
import X.C909650Zfc;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.agilelogger.ALog;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final /* synthetic */ class PaymentBusinessManager$initStateMachine$1 extends FunctionReferenceImpl implements Function1<AbstractC909660Zfd<? extends C2236651CZg, ? extends C1CZV, ? extends C2237591CbC>, Unit> {
    public PaymentBusinessManager$initStateMachine$1(Object obj) {
        super(1, obj, PaymentBusinessManager.class, "onPaidStateTransition", "onPaidStateTransition(Lcom/ss/android/ugc/aweme/payment/state/StateMachine$Transition;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC909660Zfd<? extends C2236651CZg, ? extends C1CZV, ? extends C2237591CbC> abstractC909660Zfd) {
        invoke2(abstractC909660Zfd);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC909660Zfd<? extends C2236651CZg, ? extends C1CZV, ? extends C2237591CbC> p0) {
        C909650Zfc c909650Zfc;
        C2236691CZk c2236691CZk;
        Intrinsics.checkNotNullParameter(p0, "p0");
        PaymentBusinessManager paymentBusinessManager = (PaymentBusinessManager) this.receiver;
        paymentBusinessManager.getClass();
        Integer numValueOf = null;
        if ((p0 instanceof C909650Zfc) && (c909650Zfc = (C909650Zfc) p0) != null) {
            String str = paymentBusinessManager.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPaidStateTransition: fromState=");
            C909650Zfc c909650Zfc2 = (C909650Zfc) p0;
            sb.append(((C2236651CZg) c909650Zfc2.LIZ).LIZ);
            sb.append(", toState=");
            sb.append(((C2236651CZg) c909650Zfc2.LIZJ).LIZ);
            sb.append(", event=");
            sb.append(((C1CZV) c909650Zfc2.LIZIZ).LIZ);
            ALog.i(str, StringBuilderCache.release(sb));
            SIDE_EFFECT side_effect = c909650Zfc.LIZLLL;
            if (side_effect instanceof C2237611CbE) {
                C1CZO c1czo = (C1CZO) paymentBusinessManager.LJJIIZI(C1CZO.class);
                if (c1czo != null) {
                    c1czo.startPreview();
                }
                C1CZE c1cze = (C1CZE) paymentBusinessManager.LJJIIZI(C1CZE.class);
                if (c1cze != null) {
                    c1cze.LJIIIZ("start_preview");
                    return;
                }
                return;
            }
            if (side_effect instanceof C2237621CbF) {
                C1CZM c1czm = (C1CZM) paymentBusinessManager.LJJIIZI(C1CZM.class);
                if (c1czm != null) {
                    c1czm.LJIILLIIL(new ALambdaS932S0100000_48(paymentBusinessManager, 291));
                }
                C1CZE c1cze2 = (C1CZE) paymentBusinessManager.LJJIIZI(C1CZE.class);
                if (c1cze2 == null) {
                    return;
                }
                c1cze2.LJIIIZ("start_award_timing");
                return;
            }
            if (side_effect instanceof C2237641CbH) {
                C1CZO c1czo2 = (C1CZO) paymentBusinessManager.LJJIIZI(C1CZO.class);
                if (c1czo2 != null) {
                    c1czo2.LIZIZ("show_block");
                }
                C1CZM c1czm2 = (C1CZM) paymentBusinessManager.LJJIIZI(C1CZM.class);
                if (c1czm2 != null) {
                    c1czm2.LIZLLL("showBlock");
                }
                C1CZE c1cze3 = (C1CZE) paymentBusinessManager.LJJIIZI(C1CZE.class);
                if (c1cze3 == null) {
                    return;
                }
                String str2 = paymentBusinessManager.LJI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showBlockView: ability=");
                sb2.append(c1cze3);
                ALog.i(str2, StringBuilderCache.release(sb2));
                STATE state = c909650Zfc.LIZJ;
                if ((state instanceof C2236691CZk) && (c2236691CZk = (C2236691CZk) state) != null) {
                    numValueOf = Integer.valueOf(c2236691CZk.LIZIZ);
                }
                c1cze3.LJIILIIL(numValueOf);
                return;
            }
            if (side_effect instanceof C2237651CbI) {
                C1CZO c1czo3 = (C1CZO) paymentBusinessManager.LJJIIZI(C1CZO.class);
                if (c1czo3 != null) {
                    c1czo3.LIZIZ("delivery");
                }
                C1CZM c1czm3 = (C1CZM) paymentBusinessManager.LJJIIZI(C1CZM.class);
                if (c1czm3 != null) {
                    c1czm3.LIZLLL("delivery");
                }
                C1CZE c1cze4 = (C1CZE) paymentBusinessManager.LJJIIZI(C1CZE.class);
                if (c1cze4 != null) {
                    c1cze4.LJIIIZ("delivery");
                }
                paymentBusinessManager.LJIILL();
                paymentBusinessManager.LJFF(new C1694220u53(null, null, null, null, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ce_paid_entrance", "doDelivery")), 0, BuildConfig.VERSION_CODE));
                return;
            }
            if (!(side_effect instanceof C2237631CbG)) {
                return;
            }
            paymentBusinessManager.LJJIJ();
            paymentBusinessManager.LJJIJIIJI(false);
            return;
        }
        String str3 = paymentBusinessManager.LJI;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onPaidStateTransition: InValid transition from: ");
        sb3.append(p0.LIZIZ().LIZ);
        sb3.append(", event: ");
        sb3.append(p0.LIZ());
        sb3.append(". toState=");
        sb3.append(p0);
        sb3.append('}');
        ALog.i(str3, StringBuilderCache.release(sb3));
    }
}
