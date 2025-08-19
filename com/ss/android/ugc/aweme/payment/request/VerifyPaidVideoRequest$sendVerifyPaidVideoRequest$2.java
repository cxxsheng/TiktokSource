package com.ss.android.ugc.aweme.payment.request;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.request.VerifyPaidVideoRequest$sendVerifyPaidVideoRequest$2", f = "VerifyPaidVideoRequest.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4, MotionEventCompat.AXIS_GENERIC_6, MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class VerifyPaidVideoRequest$sendVerifyPaidVideoRequest$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends BaseResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyPaidVideoRequest$sendVerifyPaidVideoRequest$2(Aweme aweme, Continuation<? super VerifyPaidVideoRequest$sendVerifyPaidVideoRequest$2> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VerifyPaidVideoRequest$sendVerifyPaidVideoRequest$2 verifyPaidVideoRequest$sendVerifyPaidVideoRequest$2 = new VerifyPaidVideoRequest$sendVerifyPaidVideoRequest$2(this.$aweme, continuation);
        verifyPaidVideoRequest$sendVerifyPaidVideoRequest$2.L$0 = obj;
        return verifyPaidVideoRequest$sendVerifyPaidVideoRequest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Result<? extends BaseResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r7 = 3
            r8 = 2
            r6 = 0
            r1 = 1
            if (r0 == 0) goto L1a
            if (r0 == r1) goto Lb8
            if (r0 == r8) goto L66
            if (r0 == r7) goto Lb8
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L1a:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r3 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.$aweme
            java.lang.String r9 = r0.getAid()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.$aweme
            com.ss.ugc.aweme.EntertainmentProductStruct r0 = r0.entertainmentProductInfo
            if (r0 == 0) goto L63
            java.lang.String r5 = r0.productIdStr
            java.lang.String r4 = r0.skuIdStr
        L31:
            if (r9 == 0) goto L7f
            int r0 = r9.length()
            if (r0 == 0) goto L7f
            if (r5 == 0) goto L7f
            int r0 = r5.length()
            if (r0 == 0) goto L7f
            if (r4 == 0) goto L7f
            int r0 = r4.length()
            if (r0 == 0) goto L7f
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.request.VerifyPaidVideoRequest.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.request.VerifyPaidVideoRequest.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.payment.request.VerifyPaidVideoRequest$VerifyPaidVideoAPI r1 = (com.ss.android.ugc.aweme.payment.request.VerifyPaidVideoRequest.VerifyPaidVideoAPI) r1
            r10.L$0 = r3
            r10.label = r8
            java.lang.Object r11 = r1.getConfig(r9, r4, r5, r10)
            if (r11 != r2) goto L6d
            return r2
        L63:
            r5 = r6
            r4 = r6
            goto L31
        L66:
            java.lang.Object r3 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r11)
        L6d:
            kotlin.Result.m1866constructorimpl(r11)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r11)
            r10.L$0 = r6
            r10.label = r7
            java.lang.Object r0 = r3.emit(r0, r10)
            if (r0 != r2) goto Lbb
            return r2
        L7f:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aid = "
            r6.append(r0)
            r6.append(r9)
            java.lang.String r0 = " productId = "
            r6.append(r0)
            r6.append(r5)
            java.lang.String r0 = " skuId = "
            r6.append(r0)
            r6.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            r7.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r7)
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            r10.label = r1
            java.lang.Object r0 = r3.emit(r0, r10)
            if (r0 != r2) goto Lbb
            return r2
        Lb8:
            kotlin.ResultKt.throwOnFailure(r11)
        Lbb:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.request.VerifyPaidVideoRequest$sendVerifyPaidVideoRequest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
