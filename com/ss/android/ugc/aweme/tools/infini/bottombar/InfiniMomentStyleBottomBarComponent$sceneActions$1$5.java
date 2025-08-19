package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.C0GOD;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniMomentStyleBottomBarComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public InfiniMomentStyleBottomBarComponent$sceneActions$1$5(Object obj) {
        super(1, obj, InfiniMomentStyleBottomBarComponent.class, "onBottomBackClick", "onBottomBackClick(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = (InfiniMomentStyleBottomBarComponent) this.receiver;
        C0GOD c0god = (C0GOD) infiniMomentStyleBottomBarComponent.o.getValue(infiniMomentStyleBottomBarComponent, InfiniMomentStyleBottomBarComponent.u[8]);
        if (c0god != null) {
            c0god.MG0(p0);
        }
    }
}
