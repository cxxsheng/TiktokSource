package com.bytedance.locallife.tempo2.pipeline.task;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.task.LoadResourceTaskKt", f = "LoadResourceTask.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {109, 49}, m = "loadResourceTask", n = {"tempoRuntime", "uri", "threadSwitchCallback", "logMonitor", "metricsEvent", "resLoader", "$this$withLock_u24default$iv$iv", "result$iv", "loadResStartTimestamps", "beforeLockTimestamp$iv", "tempoRuntime", "uri", "logMonitor", "metricsEvent", "$this$withLock_u24default$iv$iv", "result$iv", "loadResStartTimestamps"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
/* loaded from: classes32.dex */
public final class LoadResourceTaskKt$loadResourceTask$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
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

    public LoadResourceTaskKt$loadResourceTask$1(Continuation<? super LoadResourceTaskKt$loadResourceTask$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LoadResourceTaskKt.LIZ(null, null, null, this);
    }
}
