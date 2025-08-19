package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager", f = "AIGCCoverOverLayManager.kt", i = {0, 0}, l = {51}, m = "getNoticeCoverForFailedTask", n = {"context", "draft"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AIGCCoverOverLayManager$getNoticeCoverForFailedTask$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCCoverOverLayManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCCoverOverLayManager$getNoticeCoverForFailedTask$1(AIGCCoverOverLayManager aIGCCoverOverLayManager, Continuation<? super AIGCCoverOverLayManager$getNoticeCoverForFailedTask$1> continuation) {
        super(continuation);
        this.this$0 = aIGCCoverOverLayManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, this);
    }
}
