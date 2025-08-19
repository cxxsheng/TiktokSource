package com.bytedance.kmp.shopping.live.pop_card.card;

import com.bytedance.kmp.shopping.live.pop_card.intent.IntentProcessor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$handleRawIntent$1", f = "PopCardViewModel.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PopCardViewModel$handleRawIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $intentData;
    public final /* synthetic */ String $intentType;
    public int label;
    public final /* synthetic */ PopCardViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardViewModel$handleRawIntent$1(PopCardViewModel popCardViewModel, String str, String str2, Continuation<? super PopCardViewModel$handleRawIntent$1> continuation) {
        super(2, continuation);
        this.this$0 = popCardViewModel;
        this.$intentType = str;
        this.$intentData = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopCardViewModel$handleRawIntent$1(this.this$0, this.$intentType, this.$intentData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IntentProcessor intentProcessor = this.this$0.LJIIIIZZ;
            String str = this.$intentType;
            String str2 = this.$intentData;
            this.label = 1;
            if (intentProcessor.LIZ(str, str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
