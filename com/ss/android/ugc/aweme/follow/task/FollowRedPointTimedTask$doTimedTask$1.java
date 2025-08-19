package com.ss.android.ugc.aweme.follow.task;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask", f = "FollowRedPointTimedTask.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "doTimedTask", n = {"this", "delayTime"}, s = {"L$0", "J$0"})
/* loaded from: classes54.dex */
public final class FollowRedPointTimedTask$doTimedTask$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FollowRedPointTimedTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowRedPointTimedTask$doTimedTask$1(FollowRedPointTimedTask followRedPointTimedTask, Continuation<? super FollowRedPointTimedTask$doTimedTask$1> continuation) {
        super(continuation);
        this.this$0 = followRedPointTimedTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
