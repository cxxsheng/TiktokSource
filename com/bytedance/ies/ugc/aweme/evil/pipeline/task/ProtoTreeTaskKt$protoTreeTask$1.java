package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.ProtoTreeTaskKt", f = "ProtoTreeTask.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL, 65, 73}, m = "protoTreeTask", n = {"loadContext", "key$iv", "block$iv", "this_$iv$iv", "$this$withLock$iv$iv$iv", "result$iv$iv", "loadContext", "key$iv", "this_$iv$iv", "$this$withLock$iv$iv$iv", "result$iv$iv", "loadContext"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
/* loaded from: classes32.dex */
public final class ProtoTreeTaskKt$protoTreeTask$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;

    public ProtoTreeTaskKt$protoTreeTask$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ProtoTreeTaskKt.LIZ(null, null, null, this);
    }
}
