package com.ss.android.ugc.aweme.payment.repurchase.model;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest$applyCoupon$2", f = "RePurchaseAPI.kt", i = {}, l = {94, BalanceExecutionNormalHighType0.ID, BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RePurchaseRequest$applyCoupon$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends ContentPayCouponApplyResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $currentEpisode;
    public final /* synthetic */ String $itemId;
    public final /* synthetic */ String $mixId;
    public final /* synthetic */ String $productId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RePurchaseRequest$applyCoupon$2(String str, int i, String str2, String str3, Continuation<? super RePurchaseRequest$applyCoupon$2> continuation) {
        super(2, continuation);
        this.$productId = str;
        this.$currentEpisode = i;
        this.$mixId = str2;
        this.$itemId = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RePurchaseRequest$applyCoupon$2 rePurchaseRequest$applyCoupon$2 = new RePurchaseRequest$applyCoupon$2(this.$productId, this.$currentEpisode, this.$mixId, this.$itemId, continuation);
        rePurchaseRequest$applyCoupon$2.L$0 = obj;
        return rePurchaseRequest$applyCoupon$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends ContentPayCouponApplyResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<ContentPayCouponApplyResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<ContentPayCouponApplyResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r4 = 3
            r6 = 2
            r5 = 1
            if (r0 == 0) goto L19
            if (r0 == r5) goto L95
            if (r0 == r6) goto L46
            if (r0 == r4) goto L95
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r3 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            java.lang.String r0 = r13.$productId
            r1 = 0
            if (r0 == 0) goto L60
            int r0 = r0.length()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseAPI r7 = com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest.LIZJ()
            java.lang.String r8 = r13.$productId
            int r9 = r13.$currentEpisode
            java.lang.String r10 = r13.$mixId
            java.lang.String r11 = r13.$itemId
            r13.L$0 = r3
            r13.label = r6
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
            java.lang.Object r14 = r7.applyCoupon(r8, r9, r10, r11, r12, r13)
            if (r14 != r2) goto L4d
            return r2
        L46:
            java.lang.Object r3 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r14)
        L4d:
            kotlin.Result.m1866constructorimpl(r14)
            kotlin.Result r1 = kotlin.Result.m1865boximpl(r14)
            r0 = 0
            r13.L$0 = r0
            r13.label = r4
            java.lang.Object r0 = r3.emit(r1, r13)
            if (r0 != r2) goto L98
            return r2
        L60:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "productId = "
            r1.append(r0)
            java.lang.String r0 = r13.$productId
            r1.append(r0)
            java.lang.String r0 = " currentEpisode = "
            r1.append(r0)
            int r0 = r13.$currentEpisode
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            r13.label = r5
            java.lang.Object r0 = r3.emit(r0, r13)
            if (r0 != r2) goto L98
            return r2
        L95:
            kotlin.ResultKt.throwOnFailure(r14)
        L98:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest$applyCoupon$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
