package com.bytedance.kmp.shopping.live.pop_card.card;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$fetchCardDataInternal$2", f = "PopCardViewModel.kt", i = {0, 0}, l = {268, 273}, m = "emit", n = {"this", "result"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class PopCardViewModel$fetchCardDataInternal$2$emit$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PopCardViewModel$fetchCardDataInternal$2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PopCardViewModel$fetchCardDataInternal$2$emit$1(PopCardViewModel$fetchCardDataInternal$2<? super T> popCardViewModel$fetchCardDataInternal$2, Continuation<? super PopCardViewModel$fetchCardDataInternal$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = popCardViewModel$fetchCardDataInternal$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(Result.m1865boximpl(null), this);
    }
}
