package com.ss.android.ugc.aweme.im.ui;

import X.C1743760vMx;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final /* synthetic */ class IncentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$1 extends FunctionReferenceImpl implements Function1<C1743760vMx, Unit> {
    public IncentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$1(Object obj) {
        super(1, obj, ContinuationKt.class, "resume", "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1743760vMx c1743760vMx) {
        invoke2(c1743760vMx);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1743760vMx p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Continuation continuation = (Continuation) this.receiver;
        Result.m1866constructorimpl(p0);
        continuation.resumeWith(p0);
    }
}
