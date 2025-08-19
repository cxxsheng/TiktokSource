package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent", f = "InfiniAICreationComponent.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {2638, 2642}, m = "downloadAsyncImage", n = {"this", "queueInfo", "effectId", "queueService", "queueInfo", "effectId", "queueService", "result"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes2.dex */
public final class InfiniAICreationComponent$downloadAsyncImage$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniAICreationComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationComponent$downloadAsyncImage$1(InfiniAICreationComponent infiniAICreationComponent, Continuation<? super InfiniAICreationComponent$downloadAsyncImage$1> continuation) {
        super(continuation);
        this.this$0 = infiniAICreationComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.I0(null, null, this);
    }
}
