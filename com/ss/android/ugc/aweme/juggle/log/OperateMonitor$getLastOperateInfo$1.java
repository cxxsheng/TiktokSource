package com.ss.android.ugc.aweme.juggle.log;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.juggle.log.OperateMonitor", f = "OperateMonitor.kt", i = {0}, l = {101}, m = "getLastOperateInfo", n = {"this"}, s = {"L$0"})
/* loaded from: classes14.dex */
public final class OperateMonitor$getLastOperateInfo$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ OperateMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateMonitor$getLastOperateInfo$1(OperateMonitor operateMonitor, Continuation<? super OperateMonitor$getLastOperateInfo$1> continuation) {
        super(continuation);
        this.this$0 = operateMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0L, this);
    }
}
