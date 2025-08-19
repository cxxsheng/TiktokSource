package com.ss.android.ugc.aweme.payment.service;

import X.C1681230tk6;
import X.C1693640u47;
import X.C1694220u53;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.service.AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$1", f = "AdsPaymentUIUtilsService.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Lazy<C1681230tk6> $feedRefreshVM$delegate;
    public final /* synthetic */ C1694220u53 $params;
    public final /* synthetic */ C1693640u47 $result;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$1(C1693640u47 c1693640u47, Lazy<? extends C1681230tk6> lazy, C1694220u53 c1694220u53, Continuation<? super AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$1> continuation) {
        super(2, continuation);
        this.$result = c1693640u47;
        this.$feedRefreshVM$delegate = lazy;
        this.$params = c1694220u53;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdsPaymentUIUtilsService$loadAdChargeAd$3$onHasFullRight$1(this.$result, this.$feedRefreshVM$delegate, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow<C1693640u47> mutableSharedFlow;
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
            C1681230tk6 value = this.$feedRefreshVM$delegate.getValue();
            if (value != null && (mutableSharedFlow = value.a) != null) {
                C1693640u47 c1693640u47 = this.$result;
                C1694220u53 c1694220u53 = this.$params;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求发放奖励成功 ");
                sb.append(c1694220u53);
                Log.i("loadAdChargeAd", StringBuilderCache.release(sb));
                this.label = 1;
                if (mutableSharedFlow.emit(c1693640u47, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
