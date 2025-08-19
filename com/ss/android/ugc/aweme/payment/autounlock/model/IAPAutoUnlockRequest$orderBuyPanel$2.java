package com.ss.android.ugc.aweme.payment.autounlock.model;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockRequest$orderBuyPanel$2", f = "IAPAutoUnlockAPI.kt", i = {}, l = {115, 128, 128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IAPAutoUnlockRequest$orderBuyPanel$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends IAPAutoUnlockOrderBuyPanelResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $currentEpisode;
    public final /* synthetic */ int $personalStrategy;
    public final /* synthetic */ String $productId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPAutoUnlockRequest$orderBuyPanel$2(String str, int i, int i2, Continuation<? super IAPAutoUnlockRequest$orderBuyPanel$2> continuation) {
        super(2, continuation);
        this.$productId = str;
        this.$currentEpisode = i;
        this.$personalStrategy = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IAPAutoUnlockRequest$orderBuyPanel$2 iAPAutoUnlockRequest$orderBuyPanel$2 = new IAPAutoUnlockRequest$orderBuyPanel$2(this.$productId, this.$currentEpisode, this.$personalStrategy, continuation);
        iAPAutoUnlockRequest$orderBuyPanel$2.L$0 = obj;
        return iAPAutoUnlockRequest$orderBuyPanel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends IAPAutoUnlockOrderBuyPanelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<IAPAutoUnlockOrderBuyPanelResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<IAPAutoUnlockOrderBuyPanelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00dc A[RETURN] */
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
            r8 = 1
            if (r0 == 0) goto L19
            if (r0 == r8) goto Ldd
            if (r0 == r5) goto Lc3
            if (r0 == r4) goto Ldd
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r2 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            java.lang.String r0 = r10.$productId
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L5d
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "productId = "
            r1.append(r0)
            java.lang.String r0 = r10.$productId
            r1.append(r0)
            java.lang.String r0 = " currentEpisode = "
            r1.append(r0)
            int r0 = r10.$currentEpisode
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            r10.label = r8
            java.lang.Object r0 = r2.emit(r0, r10)
            if (r0 != r3) goto Le0
            return r3
        L5d:
            com.google.gson.JsonObject r6 = new com.google.gson.JsonObject
            r6.<init>()
            java.lang.String r9 = r10.$productId
            int r1 = r10.$currentEpisode
            int r7 = r10.$personalStrategy
            java.lang.String r0 = "product_id"
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZJ(r0, r6, r9)
            r0 = 0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r0 = "current_episode"
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZIZ(r6, r0, r1)
            java.lang.String r1 = "first_enter"
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZ(r6, r1, r0)
            java.lang.String r1 = "use_default_deduct"
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZ(r6, r1, r0)
            java.lang.String r1 = "use_default_coupon"
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZ(r6, r1, r0)
            r0 = 6
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r0 = "buy_source"
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZIZ(r6, r0, r1)
            if (r7 < 0) goto Lab
            java.lang.String r1 = "personal_strategy"
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZIZ(r6, r1, r0)
        Lab:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockRequest.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockAPI r1 = (com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockAPI) r1
            r10.L$0 = r2
            r10.label = r5
            java.lang.Object r11 = r1.getBuyPanel(r6, r10)
            if (r11 != r3) goto Lca
            return r3
        Lc3:
            java.lang.Object r2 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r11)
        Lca:
            kotlin.Result.m1866constructorimpl(r11)
            kotlin.Result r1 = kotlin.Result.m1865boximpl(r11)
            r0 = 0
            r10.L$0 = r0
            r10.label = r4
            java.lang.Object r0 = r2.emit(r1, r10)
            if (r0 != r3) goto Le0
            return r3
        Ldd:
            kotlin.ResultKt.throwOnFailure(r11)
        Le0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockRequest$orderBuyPanel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
