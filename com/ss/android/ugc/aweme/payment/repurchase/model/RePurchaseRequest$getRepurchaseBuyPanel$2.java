package com.ss.android.ugc.aweme.payment.repurchase.model;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest$getRepurchaseBuyPanel$2", f = "RePurchaseAPI.kt", i = {}, l = {72, 78, 78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RePurchaseRequest$getRepurchaseBuyPanel$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends EntertainmentRepurchaseBuyPanelResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $currentEpisode;
    public final /* synthetic */ String $productId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RePurchaseRequest$getRepurchaseBuyPanel$2(String str, int i, Continuation<? super RePurchaseRequest$getRepurchaseBuyPanel$2> continuation) {
        super(2, continuation);
        this.$productId = str;
        this.$currentEpisode = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RePurchaseRequest$getRepurchaseBuyPanel$2 rePurchaseRequest$getRepurchaseBuyPanel$2 = new RePurchaseRequest$getRepurchaseBuyPanel$2(this.$productId, this.$currentEpisode, continuation);
        rePurchaseRequest$getRepurchaseBuyPanel$2.L$0 = obj;
        return rePurchaseRequest$getRepurchaseBuyPanel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends EntertainmentRepurchaseBuyPanelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<EntertainmentRepurchaseBuyPanelResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<EntertainmentRepurchaseBuyPanelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 3
            r7 = 2
            r3 = 1
            if (r0 == 0) goto L19
            if (r0 == r3) goto La2
            if (r0 == r7) goto L53
            if (r0 == r6) goto La2
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.String r0 = r8.$productId
            if (r0 == 0) goto L6d
            int r0 = r0.length()
            if (r0 == 0) goto L6d
            com.google.gson.JsonObject r3 = new com.google.gson.JsonObject
            r3.<init>()
            java.lang.String r1 = r8.$productId
            int r2 = r8.$currentEpisode
            java.lang.String r0 = "product_id"
            r1.toString()
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZJ(r0, r3, r1)
            java.lang.String r1 = "current_episode"
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt.LIZIZ(r3, r1, r0)
            com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseAPI r0 = com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest.LIZJ()
            r8.L$0 = r5
            r8.label = r7
            java.lang.Object r9 = r0.getRepurchaseBuyPanel(r3, r8)
            if (r9 != r4) goto L5a
            return r4
        L53:
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            kotlin.ResultKt.throwOnFailure(r9)
        L5a:
            kotlin.Result.m1866constructorimpl(r9)
            kotlin.Result r1 = kotlin.Result.m1865boximpl(r9)
            r0 = 0
            r8.L$0 = r0
            r8.label = r6
            java.lang.Object r0 = r5.emit(r1, r8)
            if (r0 != r4) goto La5
            return r4
        L6d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "productId = "
            r1.append(r0)
            java.lang.String r0 = r8.$productId
            r1.append(r0)
            java.lang.String r0 = " currentEpisode = "
            r1.append(r0)
            int r0 = r8.$currentEpisode
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            r8.label = r3
            java.lang.Object r0 = r5.emit(r0, r8)
            if (r0 != r4) goto La5
            return r4
        La2:
            kotlin.ResultKt.throwOnFailure(r9)
        La5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest$getRepurchaseBuyPanel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
