package com.ss.android.ugc.aweme.mate.apply;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public final /* synthetic */ class MateApplyFragment$initStatusView$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public MateApplyFragment$initStatusView$1(Object obj) {
        super(0, obj, MateApplyFragment.class, "onRefresh", "onRefresh()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((MateApplyFragment) this.receiver).onRefresh();
    }
}
