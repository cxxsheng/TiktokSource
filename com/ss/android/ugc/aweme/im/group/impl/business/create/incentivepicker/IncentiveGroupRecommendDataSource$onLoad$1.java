package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource", f = "IncentiveGroupRecommendDataSource.kt", i = {}, l = {40}, m = "onLoad-IoAF18A", n = {}, s = {})
/* loaded from: classes31.dex */
public final class IncentiveGroupRecommendDataSource$onLoad$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IncentiveGroupRecommendDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveGroupRecommendDataSource$onLoad$1(IncentiveGroupRecommendDataSource incentiveGroupRecommendDataSource, Continuation<? super IncentiveGroupRecommendDataSource$onLoad$1> continuation) {
        super(continuation);
        this.this$0 = incentiveGroupRecommendDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJI = this.this$0.LJI(this);
        return objLJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJI : Result.m1865boximpl(objLJI);
    }
}
