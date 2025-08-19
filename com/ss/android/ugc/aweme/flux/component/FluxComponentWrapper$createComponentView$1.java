package com.ss.android.ugc.aweme.flux.component;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.component.FluxComponentWrapper", f = "FluxComponentWrapper.kt", i = {0, 0, 1, 1, 1, 1, 2, 2}, l = {102, 105, 108}, m = "createComponentView", n = {"this", "parentView", "this", "pageParams", "context", "parentView", "this", "parentView"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
/* loaded from: classes13.dex */
public final class FluxComponentWrapper$createComponentView$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FluxComponentWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxComponentWrapper$createComponentView$1(FluxComponentWrapper fluxComponentWrapper, Continuation<? super FluxComponentWrapper$createComponentView$1> continuation) {
        super(continuation);
        this.this$0 = fluxComponentWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
