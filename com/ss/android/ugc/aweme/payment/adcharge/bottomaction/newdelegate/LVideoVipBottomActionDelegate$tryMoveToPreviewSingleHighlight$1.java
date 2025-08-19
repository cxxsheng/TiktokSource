package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C1691090u00;
import com.bytedance.vcloud.vctrace.BuildConfig;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.LVideoVipBottomActionDelegate$tryMoveToPreviewSingleHighlight$1", f = "LVideoVipBottomActionDelegate.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class LVideoVipBottomActionDelegate$tryMoveToPreviewSingleHighlight$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1691090u00 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVideoVipBottomActionDelegate$tryMoveToPreviewSingleHighlight$1(C1691090u00 c1691090u00, Continuation<? super LVideoVipBottomActionDelegate$tryMoveToPreviewSingleHighlight$1> continuation) {
        super(2, continuation);
        this.this$0 = c1691090u00;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVideoVipBottomActionDelegate$tryMoveToPreviewSingleHighlight$1(this.this$0, continuation);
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
            AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus = AdsPaymentBottomButtonStatus.SINGLE_EMPHASIZE;
            this.label = 1;
            if (mutableSharedFlow.emit(adsPaymentBottomButtonStatus, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
