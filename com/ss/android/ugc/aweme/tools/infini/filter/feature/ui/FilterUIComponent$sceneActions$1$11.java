package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.C1369280lcx;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class FilterUIComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function1<C1369280lcx, Unit> {
    public FilterUIComponent$sceneActions$1$11(Object obj) {
        super(1, obj, FilterUIComponent.class, "scrollEnd", "scrollEnd(Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/model/FilterContentModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1369280lcx c1369280lcx) {
        invoke2(c1369280lcx);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1369280lcx p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FilterUIComponent) this.receiver).I0(p0);
    }
}
