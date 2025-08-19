package com.bytedance.kmp.shopping.live.pop_card.intent;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.AuctionIntentHandler", f = "AuctionIntentHandler.kt", i = {3, 3}, l = {82, 94, 112, 178}, m = "handleIntent", n = {"this", "message"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class AuctionIntentHandler$handleIntent$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AuctionIntentHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuctionIntentHandler$handleIntent$1(AuctionIntentHandler auctionIntentHandler, Continuation<? super AuctionIntentHandler$handleIntent$1> continuation) {
        super(continuation);
        this.this$0 = auctionIntentHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
