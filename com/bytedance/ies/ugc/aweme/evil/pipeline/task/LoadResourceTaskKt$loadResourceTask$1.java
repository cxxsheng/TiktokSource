package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.LoadResourceTaskKt", f = "LoadResourceTask.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2}, l = {103, 109, 117}, m = "loadResourceTask", n = {"loadContext", "uri", "block$iv", "this_$iv$iv", "$this$withLock$iv$iv$iv", "result$iv$iv", "loadResStartTimestamps", "loadContext", "uri", "this_$iv$iv", "$this$withLock$iv$iv$iv", "result$iv$iv", "loadResStartTimestamps", "loadContext", "uri", "loadResStartTimestamps"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes32.dex */
public final class LoadResourceTaskKt$loadResourceTask$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;

    public LoadResourceTaskKt$loadResourceTask$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LoadResourceTaskKt.LIZ(null, null, this);
    }
}
