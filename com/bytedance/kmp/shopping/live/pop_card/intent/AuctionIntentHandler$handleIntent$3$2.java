package com.bytedance.kmp.shopping.live.pop_card.intent;

import X.C0FGA;
import X.C0FGB;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.AuctionIntentHandler$handleIntent$3$2", f = "AuctionIntentHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AuctionIntentHandler$handleIntent$3$2 extends SuspendLambda implements Function2<C0FGB, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AuctionIntentHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuctionIntentHandler$handleIntent$3$2(AuctionIntentHandler auctionIntentHandler, Continuation<? super AuctionIntentHandler$handleIntent$3$2> continuation) {
        super(2, continuation);
        this.this$0 = auctionIntentHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AuctionIntentHandler$handleIntent$3$2 auctionIntentHandler$handleIntent$3$2 = new AuctionIntentHandler$handleIntent$3$2(this.this$0, continuation);
        auctionIntentHandler$handleIntent$3$2.L$0 = obj;
        return auctionIntentHandler$handleIntent$3$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0FGB c0fgb, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c0fgb, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LIZ.LIZ(new C0FGA((C0FGB) this.L$0, MapsKt__MapsKt.emptyMap()));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
