package com.bytedance.locallife.aweme.groupon.guesslike.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository", f = "GuessLikeRepository.kt", i = {0, 0, 0, 0}, l = {161}, m = "fetchDataInternal", n = {"this", "params", "event", "map"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes17.dex */
public final class GuessLikeRepository$fetchDataInternal$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GuessLikeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeRepository$fetchDataInternal$1(GuessLikeRepository guessLikeRepository, Continuation<? super GuessLikeRepository$fetchDataInternal$1> continuation) {
        super(continuation);
        this.this$0 = guessLikeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
