package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingLogic$tryObserveInputStatus$1$onGetP2PMessage$2", f = "SingleTypingUI.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SingleTypingLogic$tryObserveInputStatus$1$onGetP2PMessage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SingleTypingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTypingLogic$tryObserveInputStatus$1$onGetP2PMessage$2(SingleTypingLogic singleTypingLogic, Continuation<? super SingleTypingLogic$tryObserveInputStatus$1$onGetP2PMessage$2> continuation) {
        super(2, continuation);
        this.this$0 = singleTypingLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleTypingLogic$tryObserveInputStatus$1$onGetP2PMessage$2(this.this$0, continuation);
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
            this.label = 1;
            if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.postState(AFLambdaS392S0000000_34.get$arr$(122));
        return Unit.INSTANCE;
    }
}
