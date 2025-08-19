package com.ss.android.ugc.aweme.network;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.network.RecommendRelatedDataSource", f = "RecommendRelatedDataSource.kt", i = {}, l = {193, 217}, m = "callRequest", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RecommendRelatedDataSource$callRequest$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RecommendRelatedDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendRelatedDataSource$callRequest$1(RecommendRelatedDataSource recommendRelatedDataSource, Continuation<? super RecommendRelatedDataSource$callRequest$1> continuation) {
        super(continuation);
        this.this$0 = recommendRelatedDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(0, null, this);
    }
}
