package com.ss.android.ugc.aweme.c2recommend.landing.optimize;

import X.C2317708vs;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Lazy;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeStrategy$updateConsumeFall$1", f = "C2LandingOptimizeStrategy.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class C2LandingOptimizeStrategy$updateConsumeFall$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2317708vs $requestParam;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2LandingOptimizeStrategy$updateConsumeFall$1(C2317708vs c2317708vs, Continuation<? super C2LandingOptimizeStrategy$updateConsumeFall$1> continuation) {
        super(2, continuation);
        this.$requestParam = c2317708vs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2LandingOptimizeStrategy$updateConsumeFall$1(this.$requestParam, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            Lazy lazy = C2LandingOptimizeAPI.LIZ;
            C2317708vs param = this.$requestParam;
            Intrinsics.checkNotNullParameter(param, "param");
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flow(new C2LandingOptimizeAPI$updateConsumeStrategy$1(param, null)), new C2LandingOptimizeAPI$updateConsumeStrategy$2(null));
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08vl
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                    Integer numBoxInt;
                    Result result = (Result) obj2;
                    String str = null;
                    if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                        Object objM1875unboximpl = result.m1875unboximpl();
                        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                            objM1875unboximpl = null;
                        }
                        BaseResponse baseResponse = (BaseResponse) objM1875unboximpl;
                        if (baseResponse == null || (numBoxInt = Boxing.boxInt(baseResponse.status_code)) == null || numBoxInt.intValue() != 0) {
                            Log log = Log.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("更新失败 msg：");
                            Object objM1875unboximpl2 = result.m1875unboximpl();
                            if (Result.m1872isFailureimpl(objM1875unboximpl2)) {
                                objM1875unboximpl2 = null;
                            }
                            BaseResponse baseResponse2 = (BaseResponse) objM1875unboximpl2;
                            if (baseResponse2 != null) {
                                str = baseResponse2.status_msg;
                            }
                            sb.append(str);
                            log.d("C2LandingOptimizeStrategy", StringBuilderCache.release(sb));
                        }
                    } else if (Result.m1872isFailureimpl(result.m1875unboximpl())) {
                        Log log2 = Log.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("更新失败 msg：");
                        Object objM1875unboximpl3 = result.m1875unboximpl();
                        if (Result.m1872isFailureimpl(objM1875unboximpl3)) {
                            objM1875unboximpl3 = null;
                        }
                        BaseResponse baseResponse3 = (BaseResponse) objM1875unboximpl3;
                        if (baseResponse3 != null) {
                            str = baseResponse3.status_msg;
                        }
                        sb2.append(str);
                        log2.d("C2LandingOptimizeStrategy", StringBuilderCache.release(sb2));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
