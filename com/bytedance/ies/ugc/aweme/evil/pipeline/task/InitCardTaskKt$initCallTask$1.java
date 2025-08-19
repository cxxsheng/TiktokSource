package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.InitCardTaskKt", f = "InitCardTask.kt", i = {0, 0}, l = {15}, m = "initCallTask", n = {"loadContext", "startTimestamps"}, s = {"L$0", "J$0"})
/* loaded from: classes32.dex */
public final class InitCardTaskKt$initCallTask$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public InitCardTaskKt$initCallTask$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return InitCardTaskKt.LIZ(null, null, this);
    }
}
