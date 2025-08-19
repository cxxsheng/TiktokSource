package com.ss.android.ugc.aweme.payment.feedrefresh.preload.request;

import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.preload.request.EntBillPreloadRequest$getVipBuyPanel$2", f = "EntBillPreloadAPI.kt", i = {}, l = {107, 117, 117}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EntBillPreloadRequest$getVipBuyPanel$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends JsonObject>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $buySource;
    public final /* synthetic */ boolean $firstEnter;
    public final /* synthetic */ boolean $needCashier;
    public final /* synthetic */ String $productId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntBillPreloadRequest$getVipBuyPanel$2(String str, boolean z, boolean z2, Integer num, Continuation<? super EntBillPreloadRequest$getVipBuyPanel$2> continuation) {
        super(2, continuation);
        this.$productId = str;
        this.$firstEnter = z;
        this.$needCashier = z2;
        this.$buySource = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EntBillPreloadRequest$getVipBuyPanel$2 entBillPreloadRequest$getVipBuyPanel$2 = new EntBillPreloadRequest$getVipBuyPanel$2(this.$productId, this.$firstEnter, this.$needCashier, this.$buySource, continuation);
        entBillPreloadRequest$getVipBuyPanel$2.L$0 = obj;
        return entBillPreloadRequest$getVipBuyPanel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends JsonObject>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<JsonObject>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<JsonObject>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r4 = 3
            r5 = 2
            r6 = 1
            if (r0 == 0) goto L19
            if (r0 == r6) goto Lc4
            if (r0 == r5) goto L7a
            if (r0 == r4) goto Lc4
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r2 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            java.lang.String r0 = r10.$productId
            if (r0 == 0) goto L94
            int r0 = r0.length()
            if (r0 == 0) goto L94
            com.google.gson.JsonObject r6 = new com.google.gson.JsonObject
            r6.<init>()
            java.lang.String r9 = r10.$productId
            boolean r1 = r10.$firstEnter
            boolean r8 = r10.$needCashier
            java.lang.Integer r7 = r10.$buySource
            java.lang.String r0 = "product_id"
            r9.toString()
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZJ(r0, r6, r9)
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            java.lang.String r0 = "first_enter"
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZ(r6, r0, r1)
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            java.lang.String r0 = "need_cashier"
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZ(r6, r0, r1)
            if (r7 == 0) goto L60
            int r0 = r7.intValue()
            java.lang.String r1 = "buy_source"
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZIZ(r6, r1, r0)
        L60:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.feedrefresh.preload.request.EntBillPreloadRequest.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.feedrefresh.preload.request.EntBillPreloadRequest.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.payment.feedrefresh.preload.request.EntBillPreloadAPI r1 = (com.ss.android.ugc.aweme.payment.feedrefresh.preload.request.EntBillPreloadAPI) r1
            r10.L$0 = r2
            r10.label = r5
            java.lang.Object r11 = r1.getVIPBuyPanel(r6, r10)
            if (r11 != r3) goto L81
            return r3
        L7a:
            java.lang.Object r2 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r11)
        L81:
            kotlin.Result.m1866constructorimpl(r11)
            kotlin.Result r1 = kotlin.Result.m1865boximpl(r11)
            r0 = 0
            r10.L$0 = r0
            r10.label = r4
            java.lang.Object r0 = r2.emit(r1, r10)
            if (r0 != r3) goto Lc7
            return r3
        L94:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "productId = "
            r1.append(r0)
            java.lang.String r0 = r10.$productId
            r1.append(r0)
            r0 = 41
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            r10.label = r6
            java.lang.Object r0 = r2.emit(r0, r10)
            if (r0 != r3) goto Lc7
            return r3
        Lc4:
            kotlin.ResultKt.throwOnFailure(r11)
        Lc7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.preload.request.EntBillPreloadRequest$getVipBuyPanel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
