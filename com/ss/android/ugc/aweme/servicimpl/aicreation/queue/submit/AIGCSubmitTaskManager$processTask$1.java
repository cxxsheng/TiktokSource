package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit.AIGCSubmitTaskManager", f = "AIGCSubmitTaskManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2}, l = {118, 158, 168, 181}, m = "processTask", n = {"scope", "taskId", "source", "taskId", "draft", "backgroundState", "commonConfig", "aigcProcessRequest", "needToUploadResources", "preUploadedResources", "taskId", "draft", "backgroundState"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class AIGCSubmitTaskManager$processTask$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCSubmitTaskManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCSubmitTaskManager$processTask$1(AIGCSubmitTaskManager aIGCSubmitTaskManager, Continuation<? super AIGCSubmitTaskManager$processTask$1> continuation) {
        super(continuation);
        this.this$0 = aIGCSubmitTaskManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIIZZ(null, null, null, this);
    }
}
