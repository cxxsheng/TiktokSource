package com.ss.android.ugc.aweme.aigc;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl", f = "AigcTaskServiceImpl.kt", i = {1, 1}, l = {433, 442}, m = "deleteAITask", n = {"taskIdList", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes2.dex */
public final class AigcTaskServiceImpl$deleteAITask$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AigcTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcTaskServiceImpl$deleteAITask$1(AigcTaskServiceImpl aigcTaskServiceImpl, Continuation<? super AigcTaskServiceImpl$deleteAITask$1> continuation) {
        super(continuation);
        this.this$0 = aigcTaskServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
