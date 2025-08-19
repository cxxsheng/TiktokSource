package com.bytedance.kmp.shopping.live.pop_card.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository", f = "PopCardRepository.kt", i = {0, 1}, l = {110, 113}, m = "fetchCardData", n = {"this", "response"}, s = {"L$0", "L$0"})
/* loaded from: classes54.dex */
public final class PopCardRepository$fetchCardData$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PopCardRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardRepository$fetchCardData$1(PopCardRepository popCardRepository, Continuation<? super PopCardRepository$fetchCardData$1> continuation) {
        super(continuation);
        this.this$0 = popCardRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, null, null, this);
    }
}
