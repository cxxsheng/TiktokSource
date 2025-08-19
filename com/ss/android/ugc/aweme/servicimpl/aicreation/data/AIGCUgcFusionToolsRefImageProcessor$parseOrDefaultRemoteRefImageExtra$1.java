package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {0, 0, 0, 0, 1, 1}, l = {450, 456}, m = "parseOrDefaultRemoteRefImageExtra", n = {"this", "remoteRefImageResource", "coverLocalPath", "originRemoteRefImageExtra", "originRemoteRefImageExtra", "checkResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsRefImageProcessor$parseOrDefaultRemoteRefImageExtra$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsRefImageProcessor$parseOrDefaultRemoteRefImageExtra$1(AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, Continuation<? super AIGCUgcFusionToolsRefImageProcessor$parseOrDefaultRemoteRefImageExtra$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIZ(null, null, this);
    }
}
