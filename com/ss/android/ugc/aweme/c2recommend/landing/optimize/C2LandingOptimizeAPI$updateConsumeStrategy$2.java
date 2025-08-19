package com.ss.android.ugc.aweme.c2recommend.landing.optimize;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeAPI$updateConsumeStrategy$2", f = "C2LandingOptimizeAPI.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class C2LandingOptimizeAPI$updateConsumeStrategy$2 extends SuspendLambda implements Function3<FlowCollector<? super Result<? extends BaseResponse>>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public C2LandingOptimizeAPI$updateConsumeStrategy$2(Continuation<? super C2LandingOptimizeAPI$updateConsumeStrategy$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Result<? extends BaseResponse>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        C2LandingOptimizeAPI$updateConsumeStrategy$2 c2LandingOptimizeAPI$updateConsumeStrategy$2 = new C2LandingOptimizeAPI$updateConsumeStrategy$2(continuation);
        c2LandingOptimizeAPI$updateConsumeStrategy$2.L$0 = flowCollector;
        c2LandingOptimizeAPI$updateConsumeStrategy$2.L$1 = th;
        return c2LandingOptimizeAPI$updateConsumeStrategy$2.invokeSuspend(Unit.INSTANCE);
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object objCreateFailure = ResultKt.createFailure((Throwable) this.L$1);
            Result.m1866constructorimpl(objCreateFailure);
            Result resultM1865boximpl = Result.m1865boximpl(objCreateFailure);
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
