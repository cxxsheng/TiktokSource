package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.C1369280lcx;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class FilterUIComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public FilterUIComponent$sceneActions$1$12(Object obj) {
        super(1, obj, FilterUIComponent.class, "onSeekBarProgress", "onSeekBarProgress(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        FilterUIComponent filterUIComponent = (FilterUIComponent) this.receiver;
        C1369280lcx c1369280lcx = filterUIComponent.r;
        if (c1369280lcx != null) {
            c1369280lcx.LJFF = i;
            filterUIComponent.u0(filterUIComponent.D0().r5(), c1369280lcx, AFLambdaS327S0000000_29.get$arr$(675), AFLambdaS327S0000000_29.get$arr$(676), AFLambdaS327S0000000_29.get$arr$(677));
        }
    }
}
