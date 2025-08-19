package com.ss.android.ugc.aweme.payment.repurchase;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$getRepurchaseInfo$1", f = "RePurchaseVM.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {106, 111, 117, 134}, m = "invokeSuspend", n = {"$this$launch", "requestStartTime", "$this$launch", "rePurchaseInfoFlow", "requestStartTime", "rePurchaseInfoFlow", "requestStartTime"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0", "L$0", "J$0"})
/* loaded from: classes45.dex */
public final class RePurchaseVM$getRepurchaseInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ int $currentEpisode;
    public final /* synthetic */ boolean $needApplyCoupon;
    public final /* synthetic */ String $productId;
    public final /* synthetic */ String $seriesId;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ RePurchaseVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RePurchaseVM$getRepurchaseInfo$1(String str, int i, boolean z, String str2, String str3, RePurchaseVM rePurchaseVM, Aweme aweme, Continuation<? super RePurchaseVM$getRepurchaseInfo$1> continuation) {
        super(2, continuation);
        this.$productId = str;
        this.$currentEpisode = i;
        this.$needApplyCoupon = z;
        this.$seriesId = str2;
        this.$aid = str3;
        this.this$0 = rePurchaseVM;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RePurchaseVM$getRepurchaseInfo$1 rePurchaseVM$getRepurchaseInfo$1 = new RePurchaseVM$getRepurchaseInfo$1(this.$productId, this.$currentEpisode, this.$needApplyCoupon, this.$seriesId, this.$aid, this.this$0, this.$aweme, continuation);
        rePurchaseVM$getRepurchaseInfo$1.L$0 = obj;
        return rePurchaseVM$getRepurchaseInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r8 = r18
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r7 = r17
            int r0 = r7.label
            r5 = 0
            r4 = 4
            r10 = 3
            r11 = 2
            r2 = 1
            if (r0 == 0) goto L2d
            if (r0 == r2) goto L4b
            if (r0 == r11) goto L1f
            if (r0 == r10) goto L92
            if (r0 != r4) goto Lb4
            kotlin.ResultKt.throwOnFailure(r8)
        L1c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1f:
            long r12 = r7.J$0
            java.lang.Object r0 = r7.L$1
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            java.lang.Object r9 = r7.L$0
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            kotlin.ResultKt.throwOnFailure(r8)
            goto L78
        L2d:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r9 = r7.L$0
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            long r12 = java.lang.System.currentTimeMillis()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest.LIZ
            java.lang.String r1 = r7.$productId
            int r0 = r7.$currentEpisode
            r7.L$0 = r9
            r7.J$0 = r12
            r7.label = r2
            kotlinx.coroutines.flow.Flow r8 = com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest.LIZLLL(r0, r1)
            if (r8 != r6) goto L54
            return r6
        L4b:
            long r12 = r7.J$0
            java.lang.Object r9 = r7.L$0
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            kotlin.ResultKt.throwOnFailure(r8)
        L54:
            kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
            boolean r0 = r7.$needApplyCoupon
            if (r0 == 0) goto L9c
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest.LIZ
            java.lang.String r3 = r7.$productId
            int r2 = r7.$currentEpisode
            java.lang.String r1 = r7.$seriesId
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r7.$aid
            r7.L$0 = r9
            r7.L$1 = r8
            r7.J$0 = r12
            r7.label = r11
            kotlinx.coroutines.flow.Flow r1 = com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest.LIZ(r3, r2, r1, r0)
            if (r1 != r6) goto L76
            return r6
        L76:
            r0 = r8
            r8 = r1
        L78:
            kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
            com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$getRepurchaseInfo$1$1 r3 = new com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$getRepurchaseInfo$1$1
            java.lang.String r2 = r7.$aid
            com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM r1 = r7.this$0
            r3.<init>()
            r7.L$0 = r0
            r7.L$1 = r5
            r7.J$0 = r12
            r7.label = r10
            java.lang.Object r1 = r8.collect(r3, r7)
            if (r1 != r6) goto L9b
            return r6
        L92:
            long r12 = r7.J$0
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            kotlin.ResultKt.throwOnFailure(r8)
        L9b:
            r8 = r0
        L9c:
            X.0992 r11 = new X.0992
            java.lang.String r14 = r7.$aid
            com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM r15 = r7.this$0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.$aweme
            r16 = r0
            r11.<init>()
            r7.L$0 = r5
            r7.label = r4
            java.lang.Object r0 = r8.collect(r11, r7)
            if (r0 != r6) goto L1c
            return r6
        Lb4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$getRepurchaseInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
