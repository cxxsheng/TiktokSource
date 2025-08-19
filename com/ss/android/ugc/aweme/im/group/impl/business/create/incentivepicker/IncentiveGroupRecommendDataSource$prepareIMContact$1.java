package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource", f = "IncentiveGroupRecommendDataSource.kt", i = {0}, l = {21}, m = "prepareIMContact", n = {"this"}, s = {"L$0"})
/* loaded from: classes31.dex */
public final class IncentiveGroupRecommendDataSource$prepareIMContact$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IncentiveGroupRecommendDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveGroupRecommendDataSource$prepareIMContact$1(IncentiveGroupRecommendDataSource incentiveGroupRecommendDataSource, Continuation<? super IncentiveGroupRecommendDataSource$prepareIMContact$1> continuation) {
        super(continuation);
        this.this$0 = incentiveGroupRecommendDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(this);
    }
}
