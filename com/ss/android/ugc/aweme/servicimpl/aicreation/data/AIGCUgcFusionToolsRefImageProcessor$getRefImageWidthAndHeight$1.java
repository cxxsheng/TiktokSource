package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {0}, l = {486}, m = "getRefImageWidthAndHeight", n = {"this"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsRefImageProcessor$getRefImageWidthAndHeight$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsRefImageProcessor$getRefImageWidthAndHeight$1(AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, Continuation<? super AIGCUgcFusionToolsRefImageProcessor$getRefImageWidthAndHeight$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, null, this);
    }
}
