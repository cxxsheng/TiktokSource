package com.ss.android.ugc.aweme.poi.share.business;

import X.C396601Zh;
import Y.AConsumerS103S0100000_16;
import com.ss.android.ugc.aweme.poi.share.business.CouponShareInfoModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.share.business.CouponShareInfoManager$requestCouponShareInfo$2", f = "CouponShareInfoManager.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class CouponShareInfoManager$requestCouponShareInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CouponShareInfoModel.CouponShareInfo>, Object> {
    public final /* synthetic */ JSONObject $requestParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponShareInfoManager$requestCouponShareInfo$2(JSONObject jSONObject, Continuation<? super CouponShareInfoManager$requestCouponShareInfo$2> continuation) {
        super(2, continuation);
        this.$requestParams = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CouponShareInfoManager$requestCouponShareInfo$2(this.$requestParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CouponShareInfoModel.CouponShareInfo> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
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
            CouponShareInfoModel couponShareInfoModel = CouponShareInfoManager.LIZ;
            JSONObject jSONObject = this.$requestParams;
            this.label = 1;
            CouponShareInfoModel couponShareInfoModel2 = CouponShareInfoManager.LIZ;
            Map<String, Object> mapLIZ = C396601Zh.LIZ(jSONObject);
            couponShareInfoModel2.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            couponShareInfoModel2.LIZ.getSharePlayInfo(mapLIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new Function1<CouponShareInfoModel.CouponShareInfo, Unit>() { // from class: com.ss.android.ugc.aweme.poi.share.business.CouponShareInfoModel$getCouponShareInfo$2$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CouponShareInfoModel.CouponShareInfo couponShareInfo) {
                    CouponShareInfoModel.CouponShareInfo couponShareInfo2 = couponShareInfo;
                    Continuation<CouponShareInfoModel.CouponShareInfo> continuation = safeContinuation;
                    Result.m1866constructorimpl(couponShareInfo2);
                    continuation.resumeWith(couponShareInfo2);
                    return Unit.INSTANCE;
                }
            }, 17), new AConsumerS103S0100000_16((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.poi.share.business.CouponShareInfoModel$getCouponShareInfo$2$disposable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Continuation<CouponShareInfoModel.CouponShareInfo> continuation = safeContinuation;
                    Result.m1866constructorimpl(null);
                    continuation.resumeWith(null);
                    return Unit.INSTANCE;
                }
            }, 17));
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
