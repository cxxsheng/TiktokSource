package com.ss.android.ugc.aweme.hotspot.quick.presenter;

import X.AbstractC1319510kKg;
import X.C03J6;
import X.C1319820kLB;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotCurShowSpotPresenter extends AbstractC1319510kKg {
    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        hotSpotDetailPageContext.h.w.observe(hotSpotDetailPageContext.a.getViewLifecycleOwner(), new C03J6(new ALambdaS501S0200000_28(this, hotSpotDetailPageContext, 34)));
    }
}
