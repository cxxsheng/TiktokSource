package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld", f = "SerialTaskDispatcher.kt", i = {1}, l = {69, 74, 75}, m = "execute", n = {"replyChannel"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class SerialTaskDispatcherOld$execute$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SerialTaskDispatcherOld this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SerialTaskDispatcherOld$execute$1(SerialTaskDispatcherOld serialTaskDispatcherOld, Continuation continuation) {
        super(continuation);
        this.this$0 = serialTaskDispatcherOld;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this, null);
    }
}
