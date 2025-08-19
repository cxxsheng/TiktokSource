package com.ss.android.ugc.aweme.hotspot.quick.presenter;

import X.AbstractC1319510kKg;
import X.C0QWN;
import X.C1319610kKq;
import X.C1319820kLB;
import X.C509560Jrr;
import Y.AObjectS83S0200000_28;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotDetailPageTypePresenter extends AbstractC1319510kKg {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(577));

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        C1319610kKq c1319610kKq = hotSpotDetailPageContext.h;
        V(hotSpotDetailPageContext);
        hotSpotDetailPageContext.h.h.observe(hotSpotDetailPageContext.a.getViewLifecycleOwner(), new C509560Jrr(new ALambdaS501S0200000_28(this, hotSpotDetailPageContext, 38)));
        hotSpotDetailPageContext.h.c.observe(hotSpotDetailPageContext.a.getViewLifecycleOwner(), new C509560Jrr(new ALambdaS501S0200000_28(this, hotSpotDetailPageContext, 39)));
        T(c1319610kKq.b, new AObjectS83S0200000_28(this, hotSpotDetailPageContext, 11));
        T(c1319610kKq.a, new AObjectS83S0200000_28(this, hotSpotDetailPageContext, 12));
        T(c1319610kKq.g, new AObjectS83S0200000_28(this, hotSpotDetailPageContext, 13));
        T(c1319610kKq.j, new AObjectS83S0200000_28(this, hotSpotDetailPageContext, 14));
        T(hotSpotDetailPageContext.i.d, new AObjectS83S0200000_28(this, hotSpotDetailPageContext, 15));
    }

    public static void W(C1319820kLB c1319820kLB) {
        Integer value;
        Integer value2;
        C1319610kKq c1319610kKq = c1319820kLB.h;
        Boolean value3 = c1319610kKq.b.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value3, bool) || Intrinsics.areEqual(c1319610kKq.h.getValue(), bool) || Intrinsics.areEqual(c1319610kKq.g.getValue(), bool) || Intrinsics.areEqual(c1319610kKq.j.getValue(), bool) || Intrinsics.areEqual(c1319610kKq.a.getValue(), bool) || Intrinsics.areEqual(c1319610kKq.c.getValue(), bool) || (((value = c1319820kLB.i.d.getValue()) != null && value.intValue() == 4) || ((value2 = c1319820kLB.i.d.getValue()) != null && value2.intValue() == 8))) {
            C0QWN.LIZ(c1319610kKq.e, 0);
        } else {
            C0QWN.LIZ(c1319610kKq.e, 1);
        }
    }

    public final void V(C1319820kLB c1319820kLB) {
        Boolean value = c1319820kLB.h.b.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) || (Intrinsics.areEqual(c1319820kLB.h.j.getValue(), bool) && (!((Boolean) this.a.getValue()).booleanValue() || Intrinsics.areEqual(c1319820kLB.h.g.getValue(), bool)))) {
            C0QWN.LIZ(c1319820kLB.h.d, -1);
        } else if (!Intrinsics.areEqual(c1319820kLB.h.h.getValue(), bool) && !c1319820kLB.f.C && !Intrinsics.areEqual(c1319820kLB.h.c.getValue(), bool)) {
            C0QWN.LIZ(c1319820kLB.h.d, 0);
        } else {
            C0QWN.LIZ(c1319820kLB.h.d, 1);
        }
    }
}
