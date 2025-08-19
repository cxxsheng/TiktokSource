package com.bytedance.kmp.live.ug.livetab.skylight.operation.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.operation.data.OperationFlexDataUseCase", f = "OperationFlexDataUseCase.kt", i = {0, 0}, l = {95}, m = "doRequest", n = {"this", "request"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class OperationFlexDataUseCase$doRequest$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ OperationFlexDataUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationFlexDataUseCase$doRequest$1(OperationFlexDataUseCase operationFlexDataUseCase, Continuation<? super OperationFlexDataUseCase$doRequest$1> continuation) {
        super(continuation);
        this.this$0 = operationFlexDataUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
