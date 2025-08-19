package com.example.nlecomponent.component;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.example.nlecomponent.component.NLEComponentPipeline", f = "NLEComponentPipeline.kt", i = {0}, l = {30}, m = "start", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes11.dex */
public final class NLEComponentPipeline$start$1 extends ContinuationImpl {
    public long J$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NLEComponentPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEComponentPipeline$start$1(NLEComponentPipeline nLEComponentPipeline, Continuation<? super NLEComponentPipeline$start$1> continuation) {
        super(continuation);
        this.this$0 = nLEComponentPipeline;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
