package com.bytedance.locallife.aweme.groupon.guesslike.repository;

import com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository$Companion", f = "GuessLikeRepository.kt", i = {0, 0, 0}, l = {116}, m = "prefetch", n = {"this", "onSuccess", "requestParams"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes17.dex */
public final class GuessLikeRepository$Companion$prefetch$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GuessLikeRepository.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeRepository$Companion$prefetch$1(GuessLikeRepository.Companion companion, Continuation<? super GuessLikeRepository$Companion$prefetch$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
