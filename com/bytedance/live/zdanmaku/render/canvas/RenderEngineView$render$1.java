package com.bytedance.live.zdanmaku.render.canvas;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.live.zdanmaku.render.canvas.RenderEngineView", f = "RenderEngineView.kt", i = {0, 0}, l = {126}, m = "render$suspendImpl", n = {"this", "renderRequest"}, s = {"L$0", "L$1"})
/* loaded from: classes27.dex */
public final class RenderEngineView$render$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RenderEngineView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderEngineView$render$1(RenderEngineView renderEngineView, Continuation continuation) {
        super(continuation);
        this.this$0 = renderEngineView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return RenderEngineView.LJI(this.this$0, null, this);
    }
}
