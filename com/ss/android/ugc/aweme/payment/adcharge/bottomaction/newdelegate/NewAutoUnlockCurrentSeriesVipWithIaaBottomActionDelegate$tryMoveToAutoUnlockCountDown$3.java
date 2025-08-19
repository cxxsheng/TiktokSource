package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C1691780u17;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCountDown$3", f = "NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate.kt", i = {}, l = {434}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCountDown$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1691780u17 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCountDown$3(C1691780u17 c1691780u17, Continuation<? super NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCountDown$3> continuation) {
        super(2, continuation);
        this.this$0 = c1691780u17;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCountDown$3(this.this$0, continuation);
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
            MutableSharedFlow<AdsPaymentBottomButtonStatus> mutableSharedFlow = this.this$0.LIZJ;
            AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus = AdsPaymentBottomButtonStatus.DOUBLE_EMPHASIZE;
            this.label = 1;
            if (mutableSharedFlow.emit(adsPaymentBottomButtonStatus, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
