package com.ss.android.ugc.aweme.account.business.network.transformer;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedCarrierLoginTransformer", f = "IntegratedCarrierLoginTransformer.kt", i = {}, l = {130}, m = "getAuthToken", n = {}, s = {})
/* loaded from: classes13.dex */
public final class IntegratedCarrierLoginTransformer$getAuthToken$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IntegratedCarrierLoginTransformer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegratedCarrierLoginTransformer$getAuthToken$1(IntegratedCarrierLoginTransformer integratedCarrierLoginTransformer, Continuation<? super IntegratedCarrierLoginTransformer$getAuthToken$1> continuation) {
        super(continuation);
        this.this$0 = integratedCarrierLoginTransformer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(this);
    }
}
