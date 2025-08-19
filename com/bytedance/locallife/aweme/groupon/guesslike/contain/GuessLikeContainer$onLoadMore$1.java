package com.bytedance.locallife.aweme.groupon.guesslike.contain;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer", f = "GuessLikeContainer.kt", i = {0, 0, 0, 0, 0}, l = {1075}, m = "onLoadMore", n = {"this", "requestEvent", "renderPriorityBoostAbility", "boostRenderScene", "enableBoostRender"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
/* loaded from: classes17.dex */
public final class GuessLikeContainer$onLoadMore$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GuessLikeContainer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeContainer$onLoadMore$1(GuessLikeContainer guessLikeContainer, Continuation<? super GuessLikeContainer$onLoadMore$1> continuation) {
        super(continuation);
        this.this$0 = guessLikeContainer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJI(false, this);
    }
}
