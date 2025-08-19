package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest", f = "SolariaNearLineRequest.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "executeApiCall-gIAlu-s", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SolariaNearLineRequest$executeApiCall$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SolariaNearLineRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolariaNearLineRequest$executeApiCall$1(SolariaNearLineRequest solariaNearLineRequest, Continuation<? super SolariaNearLineRequest$executeApiCall$1> continuation) {
        super(continuation);
        this.this$0 = solariaNearLineRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZ = this.this$0.LIZ(null, this);
        return objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZ : Result.m1865boximpl(objLIZ);
    }
}
