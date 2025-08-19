package com.bytedance.ies.ugc.aweme.evil.pipeline;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController", f = "DefaultPipeLineController.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2}, l = {202, 207, 209, 220}, m = "updateImpl", n = {"card", "context", "rootView", "oldLoadConfig", "endCallback", "card", "context", "rootView", "oldLoadConfig", "endCallback", "endCallback"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$updateImpl$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DefaultPipeLineController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPipeLineController$updateImpl$1(DefaultPipeLineController defaultPipeLineController, Continuation continuation) {
        super(continuation);
        this.this$0 = defaultPipeLineController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, null, null, null, this);
    }
}
