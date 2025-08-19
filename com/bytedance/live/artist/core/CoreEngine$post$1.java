package com.bytedance.live.artist.core;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.live.artist.core.CoreEngine", f = "CoreEngine.kt", i = {0, 0, 0}, l = {249}, m = "post", n = {"this", "runnable", "$this$withPermit$iv"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes40.dex */
public final class CoreEngine$post$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CoreEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreEngine$post$1(CoreEngine coreEngine, Continuation continuation) {
        super(continuation);
        this.this$0 = coreEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
