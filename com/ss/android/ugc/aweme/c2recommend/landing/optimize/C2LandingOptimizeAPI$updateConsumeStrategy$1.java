package com.ss.android.ugc.aweme.c2recommend.landing.optimize;

import X.C2317708vs;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeAPI;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeAPI$updateConsumeStrategy$1", f = "C2LandingOptimizeAPI.kt", i = {}, l = {48, MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class C2LandingOptimizeAPI$updateConsumeStrategy$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends BaseResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2317708vs $param;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2LandingOptimizeAPI$updateConsumeStrategy$1(C2317708vs c2317708vs, Continuation<? super C2LandingOptimizeAPI$updateConsumeStrategy$1> continuation) {
        super(2, continuation);
        this.$param = c2317708vs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2LandingOptimizeAPI$updateConsumeStrategy$1 c2LandingOptimizeAPI$updateConsumeStrategy$1 = new C2LandingOptimizeAPI$updateConsumeStrategy$1(this.$param, continuation);
        c2LandingOptimizeAPI$updateConsumeStrategy$1.L$0 = obj;
        return c2LandingOptimizeAPI$updateConsumeStrategy$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Result<? extends BaseResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object objUpdateConsumeStrategy = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objUpdateConsumeStrategy);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(objUpdateConsumeStrategy);
        } else {
            ResultKt.throwOnFailure(objUpdateConsumeStrategy);
            flowCollector = (FlowCollector) this.L$0;
            Lazy lazy = C2LandingOptimizeAPI.LIZ;
            C2LandingOptimizeAPI.API api = (C2LandingOptimizeAPI.API) C2LandingOptimizeAPI.LIZ.getValue();
            C2317708vs c2317708vs = this.$param;
            int i2 = c2317708vs.LIZ;
            long j = c2317708vs.LIZIZ;
            long j2 = c2317708vs.LIZJ;
            int i3 = c2317708vs.LIZLLL;
            int i4 = c2317708vs.LJ;
            int i5 = c2317708vs.LJFF;
            int i6 = c2317708vs.LJI;
            int i7 = c2317708vs.LJII;
            this.L$0 = flowCollector;
            this.label = 1;
            objUpdateConsumeStrategy = api.updateConsumeStrategy(i2, j, j2, i3, i4, i5, i6, i7, this);
            if (objUpdateConsumeStrategy == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(objUpdateConsumeStrategy);
        Result resultM1865boximpl = Result.m1865boximpl(objUpdateConsumeStrategy);
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
