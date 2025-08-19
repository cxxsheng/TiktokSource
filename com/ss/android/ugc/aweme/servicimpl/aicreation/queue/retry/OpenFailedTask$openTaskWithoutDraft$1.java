package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask", f = "OpenFailedTask.kt", i = {5, 5, 5, 5, 5, 5, 5, 7, 7, 7, 7, 7, 7, 7, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12}, l = {229, 233, 238, 248, 257, 269, 277, 282, 288, 292, 307, 316, 318}, m = "openTaskWithoutDraft", n = {"this", "taskToOpen", "retryData", "aiQueueService", "retryScene", "effect", "effectId", "this", "taskToOpen", "retryData", "aiQueueService", "retryScene", "effect", "effectId", "this", "taskToOpen", "aiQueueService", "retryScene", "effect", "effectId", "data", "this", "taskToOpen", "retryScene", "effect", "effectId", "data", "challenges", "creationId", "this", "taskToOpen", "retryScene", "effect", "effectId", "data", "challenges", "creationId", "publishModelId", "model", "this", "taskToOpen", "retryScene", "effect", "effectId", "data", "challenges", "creationId", "publishModelId", "model"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
/* loaded from: classes2.dex */
public final class OpenFailedTask$openTaskWithoutDraft$1 extends ContinuationImpl {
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
    public final /* synthetic */ OpenFailedTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenFailedTask$openTaskWithoutDraft$1(OpenFailedTask openFailedTask, Continuation<? super OpenFailedTask$openTaskWithoutDraft$1> continuation) {
        super(continuation);
        this.this$0 = openFailedTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
