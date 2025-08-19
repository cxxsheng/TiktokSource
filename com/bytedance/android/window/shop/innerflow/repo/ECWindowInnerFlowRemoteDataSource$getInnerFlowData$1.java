package com.bytedance.android.window.shop.innerflow.repo;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource", f = "ECWindowInnerFlowRemoteDataSource.kt", i = {}, l = {9}, m = "getInnerFlowData", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ECWindowInnerFlowRemoteDataSource$getInnerFlowData$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ECWindowInnerFlowRemoteDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowRemoteDataSource$getInnerFlowData$1(ECWindowInnerFlowRemoteDataSource eCWindowInnerFlowRemoteDataSource, Continuation<? super ECWindowInnerFlowRemoteDataSource$getInnerFlowData$1> continuation) {
        super(continuation);
        this.this$0 = eCWindowInnerFlowRemoteDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
