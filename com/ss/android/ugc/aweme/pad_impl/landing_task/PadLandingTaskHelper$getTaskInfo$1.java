package com.ss.android.ugc.aweme.pad_impl.landing_task;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper", f = "PadLandingTaskHelper.kt", i = {0, 0}, l = {142}, m = "getTaskInfo", n = {"this", "kevaKey"}, s = {"L$0", "L$1"})
/* loaded from: classes33.dex */
public final class PadLandingTaskHelper$getTaskInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PadLandingTaskHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadLandingTaskHelper$getTaskInfo$1(PadLandingTaskHelper padLandingTaskHelper, Continuation<? super PadLandingTaskHelper$getTaskInfo$1> continuation) {
        super(continuation);
        this.this$0 = padLandingTaskHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
