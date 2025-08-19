package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.C1369280lcx;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class FilterUIComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<C1369280lcx, Unit> {
    public FilterUIComponent$sceneActions$1$5(Object obj) {
        super(1, obj, FilterUIComponent.class, "onContentClick", "onContentClick(Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/model/FilterContentModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1369280lcx c1369280lcx) {
        invoke2(c1369280lcx);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1369280lcx c1369280lcx) {
        FilterUIComponent filterUIComponent = (FilterUIComponent) this.receiver;
        if (c1369280lcx == null) {
            filterUIComponent.getClass();
        } else {
            if (Intrinsics.areEqual(c1369280lcx, filterUIComponent.r) && c1369280lcx.LIZIZ != -1) {
                return;
            }
            filterUIComponent.x0(new ALambdaS554S0200000_29(filterUIComponent, c1369280lcx, 101));
        }
    }
}
