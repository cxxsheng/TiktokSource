package com.bytedance.android.ug.expore.suggestion.oppo.card;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ug.expore.suggestion.oppo.card.BaseLiveCardStrategy", f = "BaseLiveCardStrategy.kt", i = {0, 0, 0}, l = {245}, m = "dispatchUpdateData", n = {"this", "card", "currentMessage"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
public final class BaseLiveCardStrategy$dispatchUpdateData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseLiveCardStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLiveCardStrategy$dispatchUpdateData$1(BaseLiveCardStrategy baseLiveCardStrategy, Continuation<? super BaseLiveCardStrategy$dispatchUpdateData$1> continuation) {
        super(continuation);
        this.this$0 = baseLiveCardStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(null, null, null, this);
    }
}
