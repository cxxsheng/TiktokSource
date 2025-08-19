package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity", f = "AICreationQueueInfoActivity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 9, 9, 9, 10, 10, 10, 11, 11, 11, 12, 12, 12}, l = {438, 445, 447, 472, 477, 494, 495, 520, 525, 551, 555, 559, 563}, m = "handleAITaskResponse", n = {"this", "effect", "killPage", "statusCode", "statusMsg", "taskId", "waitingTimeTip", "waitingMinutes", "this", "effect", "killPage", "statusCode", "statusMsg", "taskId", "waitingTimeTip", "waitingMinutes", "this", "effect", "killPage", "statusCode", "statusMsg", "taskId", "waitingTimeTip", "waitingMinutes", "this", "taskId", "waitingTimeTip", "waitingMinutes", "this", "taskId", "waitingMinutes", "this", "effect", "killPage", "statusCode", "statusMsg", "taskId", "waitingTimeTip", "waitingMinutes", "this", "effect", "killPage", "statusCode", "statusMsg", "taskId", "waitingTimeTip", "coverPath", "waitingMinutes", "this", "taskId", "waitingTimeTip", "waitingMinutes", "this", "taskId", "waitingMinutes", "this", "effect", "taskId", "this", "effect", "taskId", "this", "effect", "taskId", "this", "effect", "taskId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$handleAITaskResponse$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AICreationQueueInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$handleAITaskResponse$1(AICreationQueueInfoActivity aICreationQueueInfoActivity, Continuation<? super AICreationQueueInfoActivity$handleAITaskResponse$1> continuation) {
        super(continuation);
        this.this$0 = aICreationQueueInfoActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c4(null, null, null, this);
    }
}
