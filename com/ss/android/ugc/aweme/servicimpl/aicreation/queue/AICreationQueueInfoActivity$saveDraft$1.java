package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity", f = "AICreationQueueInfoActivity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {670, 715}, m = "saveDraft", n = {"this", "taskId", "waitingTimeTip", "effect", "filePath", "shortVideoContext", "creationId", "savePath", "queueBackgroundPathInDraft", "draftCoverBackgroundPathInDraft", "waitingMinutes", "this", "taskId", "waitingTimeTip", "effect", "creationId", "savePath", "queueBackgroundPathInDraft", "draftCoverBackgroundPathInDraft", "infiniComposer", "creationData", "waitingMinutes"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$saveDraft$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AICreationQueueInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$saveDraft$1(AICreationQueueInfoActivity aICreationQueueInfoActivity, Continuation<? super AICreationQueueInfoActivity$saveDraft$1> continuation) {
        super(continuation);
        this.this$0 = aICreationQueueInfoActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.k4(null, 0, null, null, null, this);
    }
}
