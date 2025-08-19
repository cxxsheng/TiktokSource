package com.bytedance.locallife.aweme.groupon.guesslike.vm;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM", f = "GuessLikeFeedRequestVM.kt", i = {}, l = {83}, m = "loadMore", n = {}, s = {})
/* loaded from: classes17.dex */
public final class GuessLikeFeedRequestVM$loadMore$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GuessLikeFeedRequestVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeFeedRequestVM$loadMore$1(GuessLikeFeedRequestVM guessLikeFeedRequestVM, Continuation<? super GuessLikeFeedRequestVM$loadMore$1> continuation) {
        super(continuation);
        this.this$0 = guessLikeFeedRequestVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Zk1(null, this);
    }
}
