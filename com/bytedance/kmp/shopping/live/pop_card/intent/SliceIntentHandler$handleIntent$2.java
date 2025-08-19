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

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.SliceIntentHandler$handleIntent$2", f = "SliceIntentHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SliceIntentHandler$handleIntent$2 extends SuspendLambda implements Function2<C0FGB, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SliceIntentHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliceIntentHandler$handleIntent$2(SliceIntentHandler sliceIntentHandler, Continuation<? super SliceIntentHandler$handleIntent$2> continuation) {
        super(2, continuation);
        this.this$0 = sliceIntentHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SliceIntentHandler$handleIntent$2 sliceIntentHandler$handleIntent$2 = new SliceIntentHandler$handleIntent$2(this.this$0, continuation);
        sliceIntentHandler$handleIntent$2.L$0 = obj;
        return sliceIntentHandler$handleIntent$2;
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
            this.this$0.LIZ.LIZ(new C0FGG((C0FGB) this.L$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
