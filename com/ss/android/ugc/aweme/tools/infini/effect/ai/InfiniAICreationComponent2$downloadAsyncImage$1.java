package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2", f = "InfiniAICreationComponent2.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {1531, 1535}, m = "downloadAsyncImage", n = {"this", "queueInfo", "effectId", "queueService", "this", "queueInfo", "effectId", "queueService", "result"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "Z$0"})
/* loaded from: classes2.dex */
public final class InfiniAICreationComponent2$downloadAsyncImage$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniAICreationComponent2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationComponent2$downloadAsyncImage$1(InfiniAICreationComponent2 infiniAICreationComponent2, Continuation<? super InfiniAICreationComponent2$downloadAsyncImage$1> continuation) {
        super(continuation);
        this.this$0 = infiniAICreationComponent2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.u0(null, null, this);
    }
}
