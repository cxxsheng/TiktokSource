package com.ss.android.ugc.aweme.payment.feedrefresh.preload.request;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.preload.request.EntBillPreloadRequest$getBuyPanel$2", f = "EntBillPreloadAPI.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN, 90, 90}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EntBillPreloadRequest$getBuyPanel$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends JsonObject>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $adId;
    public final /* synthetic */ int $buySource;
    public final /* synthetic */ int $currentEpisode;
    public final /* synthetic */ boolean $firstEnter;
    public final /* synthetic */ boolean $isPurchaseAll;
    public final /* synthetic */ boolean $isSelectedDeduct;
    public final /* synthetic */ int $personalStrategy;
    public final /* synthetic */ String $productId;
    public final /* synthetic */ String $selectedCoupon;
    public final /* synthetic */ Object $selectedPurchasePackage;
    public final /* synthetic */ String $tradePassThrough;
    public final /* synthetic */ boolean $useDefaultCoupon;
    public final /* synthetic */ boolean $useDefaultDeduct;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntBillPreloadRequest$getBuyPanel$2(String str, int i, boolean z, boolean z2, Object obj, boolean z3, boolean z4, boolean z5, String str2, String str3, int i2, int i3, String str4, Continuation<? super EntBillPreloadRequest$getBuyPanel$2> continuation) {
        super(2, continuation);
        this.$productId = str;
        this.$currentEpisode = i;
        this.$firstEnter = z;
        this.$isPurchaseAll = z2;
        this.$selectedPurchasePackage = obj;
        this.$useDefaultDeduct = z3;
        this.$useDefaultCoupon = z4;
        this.$isSelectedDeduct = z5;
        this.$selectedCoupon = str2;
        this.$adId = str3;
        this.$buySource = i2;
        this.$personalStrategy = i3;
        this.$tradePassThrough = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EntBillPreloadRequest$getBuyPanel$2 entBillPreloadRequest$getBuyPanel$2 = new EntBillPreloadRequest$getBuyPanel$2(this.$productId, this.$currentEpisode, this.$firstEnter, this.$isPurchaseAll, this.$selectedPurchasePackage, this.$useDefaultDeduct, this.$useDefaultCoupon, this.$isSelectedDeduct, this.$selectedCoupon, this.$adId, this.$buySource, this.$personalStrategy, this.$tradePassThrough, continuation);
        entBillPreloadRequest$getBuyPanel$2.L$0 = obj;
        return entBillPreloadRequest$getBuyPanel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends JsonObject>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<JsonObject>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<JsonObject>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x010e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.preload.request.EntBillPreloadRequest$getBuyPanel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
