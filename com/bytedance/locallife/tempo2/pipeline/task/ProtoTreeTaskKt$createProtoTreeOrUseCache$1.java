package com.bytedance.locallife.tempo2.pipeline.task;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.task.ProtoTreeTaskKt", f = "ProtoTreeTask.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {570}, m = "createProtoTreeOrUseCache", n = {"tempoRuntime", "templateBytes", "preCreateNodeView", "threadSwitchCallback", "uuidParser", "finalUUID", "$this$withLock_u24default$iv$iv", "result$iv", "beforeLockTimestamp$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0"})
/* loaded from: classes32.dex */
public final class ProtoTreeTaskKt$createProtoTreeOrUseCache$1 extends ContinuationImpl {
    public long J$0;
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

    public ProtoTreeTaskKt$createProtoTreeOrUseCache$1(Continuation<? super ProtoTreeTaskKt$createProtoTreeOrUseCache$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ProtoTreeTaskKt.LIZIZ(null, null, null, null, null, this);
    }
}
