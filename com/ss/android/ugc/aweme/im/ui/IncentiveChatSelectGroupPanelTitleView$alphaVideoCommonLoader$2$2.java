package com.ss.android.ugc.aweme.im.ui;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final /* synthetic */ class IncentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public IncentiveChatSelectGroupPanelTitleView$alphaVideoCommonLoader$2$2(Object obj) {
        super(1, obj, ContinuationKt.class, "resumeWithException", "resumeWithException(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Continuation continuation = (Continuation) this.receiver;
        Object objCreateFailure = ResultKt.createFailure(p0);
        Result.m1866constructorimpl(objCreateFailure);
        continuation.resumeWith(objCreateFailure);
    }
}
