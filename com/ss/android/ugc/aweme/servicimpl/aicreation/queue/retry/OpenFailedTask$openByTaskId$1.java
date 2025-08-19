package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask", f = "OpenFailedTask.kt", i = {0, 0, 0, 3, 3}, l = {138, 161, 168, 172, 175, 194, CameraPositionSearchWaitTime.DEFAULT, 212, 216}, m = "openByTaskId", n = {"this", "aiQueueService", "originTaskInfo", "this", "aiQueueService"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class OpenFailedTask$openByTaskId$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ OpenFailedTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenFailedTask$openByTaskId$1(OpenFailedTask openFailedTask, Continuation<? super OpenFailedTask$openByTaskId$1> continuation) {
        super(continuation);
        this.this$0 = openFailedTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
