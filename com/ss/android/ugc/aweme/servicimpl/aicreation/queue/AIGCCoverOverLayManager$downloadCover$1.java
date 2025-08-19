package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCCoverOverLayManager", f = "AIGCCoverOverLayManager.kt", i = {}, l = {129}, m = "downloadCover", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCCoverOverLayManager$downloadCover$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCCoverOverLayManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCCoverOverLayManager$downloadCover$1(AIGCCoverOverLayManager aIGCCoverOverLayManager, Continuation<? super AIGCCoverOverLayManager$downloadCover$1> continuation) {
        super(continuation);
        this.this$0 = aIGCCoverOverLayManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
