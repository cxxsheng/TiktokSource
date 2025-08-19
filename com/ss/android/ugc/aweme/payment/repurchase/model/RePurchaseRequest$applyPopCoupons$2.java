package com.ss.android.ugc.aweme.payment.repurchase.model;

import com.ss.android.ugc.aweme.payment.request.ApplyCouponScene;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest$applyPopCoupons$2", f = "RePurchaseAPI.kt", i = {}, l = {111, 111}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RePurchaseRequest$applyPopCoupons$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends ContentPayCouponApplyResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $currentEpisode;
    public final /* synthetic */ String $itemId;
    public final /* synthetic */ String $mixId;
    public final /* synthetic */ String $productId;
    public final /* synthetic */ ApplyCouponScene $scene;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RePurchaseRequest$applyPopCoupons$2(String str, int i, String str2, String str3, ApplyCouponScene applyCouponScene, Continuation<? super RePurchaseRequest$applyPopCoupons$2> continuation) {
        super(2, continuation);
        this.$productId = str;
        this.$currentEpisode = i;
        this.$mixId = str2;
        this.$itemId = str3;
        this.$scene = applyCouponScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RePurchaseRequest$applyPopCoupons$2 rePurchaseRequest$applyPopCoupons$2 = new RePurchaseRequest$applyPopCoupons$2(this.$productId, this.$currentEpisode, this.$mixId, this.$itemId, this.$scene, continuation);
        rePurchaseRequest$applyPopCoupons$2.L$0 = obj;
        return rePurchaseRequest$applyPopCoupons$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends ContentPayCouponApplyResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<ContentPayCouponApplyResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<ContentPayCouponApplyResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Integer numBoxInt;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            RePurchaseAPI rePurchaseAPILIZJ = RePurchaseRequest.LIZJ();
            String str = this.$productId;
            int i2 = this.$currentEpisode;
            String str2 = this.$mixId;
            String str3 = this.$itemId;
            ApplyCouponScene applyCouponScene = this.$scene;
            if (applyCouponScene != null) {
                numBoxInt = Boxing.boxInt(applyCouponScene.getSceneType());
            } else {
                numBoxInt = null;
            }
            this.L$0 = flowCollector;
            this.label = 1;
            obj = rePurchaseAPILIZJ.applyCoupon(str, i2, str2, str3, numBoxInt, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(obj);
        Result resultM1865boximpl = Result.m1865boximpl(obj);
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
