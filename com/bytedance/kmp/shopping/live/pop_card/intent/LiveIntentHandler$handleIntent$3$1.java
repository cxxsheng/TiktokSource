package com.bytedance.kmp.shopping.live.pop_card.intent;

import X.C0FGB;
import X.C0FGG;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.LiveIntentHandler$handleIntent$3$1", f = "LiveIntentHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveIntentHandler$handleIntent$3$1 extends SuspendLambda implements Function2<C0FGB, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LiveIntentHandler $this_run;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveIntentHandler$handleIntent$3$1(LiveIntentHandler liveIntentHandler, Continuation<? super LiveIntentHandler$handleIntent$3$1> continuation) {
        super(2, continuation);
        this.$this_run = liveIntentHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveIntentHandler$handleIntent$3$1 liveIntentHandler$handleIntent$3$1 = new LiveIntentHandler$handleIntent$3$1(this.$this_run, continuation);
        liveIntentHandler$handleIntent$3$1.L$0 = obj;
        return liveIntentHandler$handleIntent$3$1;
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
            this.$this_run.LIZ.LIZ(new C0FGG((C0FGB) this.L$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
