package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {}, l = {421}, m = "getDefaultRefImageUploadInfo", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsRefImageProcessor$getDefaultRefImageUploadInfo$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsRefImageProcessor$getDefaultRefImageUploadInfo$1(AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, Continuation<? super AIGCUgcFusionToolsRefImageProcessor$getDefaultRefImageUploadInfo$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, this);
    }
}
