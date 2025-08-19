package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaWithStandByBottomActionDelegate$tryMoveToManualUnlock$1", f = "SeriesIaaWithStandByBottomActionDelegate.kt", i = {}, l = {624, 626, 628}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class SeriesIaaWithStandByBottomActionDelegate$tryMoveToManualUnlock$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $fromUserCancel;
    public int label;
    public final /* synthetic */ SeriesIaaWithStandByBottomActionDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesIaaWithStandByBottomActionDelegate$tryMoveToManualUnlock$1(boolean z, SeriesIaaWithStandByBottomActionDelegate seriesIaaWithStandByBottomActionDelegate, Continuation<? super SeriesIaaWithStandByBottomActionDelegate$tryMoveToManualUnlock$1> continuation) {
        super(2, continuation);
        this.$fromUserCancel = z;
        this.this$0 = seriesIaaWithStandByBottomActionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesIaaWithStandByBottomActionDelegate$tryMoveToManualUnlock$1(this.$fromUserCancel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 3
            r3 = 2
            r1 = 1
            if (r0 == 0) goto L19
            if (r0 == r1) goto L31
            if (r0 == r3) goto L52
            if (r0 == r4) goto L52
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r0 = r5.$fromUserCancel
            if (r0 == 0) goto L43
            boolean r0 = com.ss.android.ugc.aweme.payment.experiment.IAAWithStandByPaidWayExperiment.LIZIZ()
            if (r0 != 0) goto L34
            r5.label = r1
            r0 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r5)
            if (r0 != r2) goto L34
            return r2
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
        L34:
            com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaWithStandByBottomActionDelegate r0 = r5.this$0
            kotlinx.coroutines.flow.MutableSharedFlow<com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus> r1 = r0.LIZJ
            com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus r0 = com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus.DOUBLE_EMPHASIZE_SWEEP
            r5.label = r3
            java.lang.Object r0 = r1.emit(r0, r5)
            if (r0 != r2) goto L55
            return r2
        L43:
            com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaWithStandByBottomActionDelegate r0 = r5.this$0
            kotlinx.coroutines.flow.MutableSharedFlow<com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus> r1 = r0.LIZJ
            com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus r0 = com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus.DOUBLE_EMPHASIZE
            r5.label = r4
            java.lang.Object r0 = r1.emit(r0, r5)
            if (r0 != r2) goto L55
            return r2
        L52:
            kotlin.ResultKt.throwOnFailure(r6)
        L55:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaWithStandByBottomActionDelegate$tryMoveToManualUnlock$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
