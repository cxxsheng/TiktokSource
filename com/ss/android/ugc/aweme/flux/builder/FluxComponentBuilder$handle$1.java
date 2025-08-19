package com.ss.android.ugc.aweme.flux.builder;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.builder.FluxComponentBuilder", f = "FluxComponentBuilder.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2}, l = {103, 106, 134}, m = "handle", n = {"this", "event", "arrayList", "asyncCreateList", "this", "event", "arrayList", "this", "event"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes13.dex */
public final class FluxComponentBuilder$handle$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FluxComponentBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxComponentBuilder$handle$1(FluxComponentBuilder fluxComponentBuilder, Continuation<? super FluxComponentBuilder$handle$1> continuation) {
        super(continuation);
        this.this$0 = fluxComponentBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
