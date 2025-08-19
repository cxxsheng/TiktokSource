package com.ss.android.ugc.aweme.face2face.v2.api;

import X.C2331608y7;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.api.InstantShareRepo$cancel$1", f = "InstantShareApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InstantShareRepo$cancel$1 extends SuspendLambda implements Function2<FlowCollector<? super InstantShareResponse>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2331608y7 $params;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstantShareRepo$cancel$1(C2331608y7 c2331608y7, Continuation<? super InstantShareRepo$cancel$1> continuation) {
        super(2, continuation);
        this.$params = c2331608y7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InstantShareRepo$cancel$1 instantShareRepo$cancel$1 = new InstantShareRepo$cancel$1(this.$params, continuation);
        instantShareRepo$cancel$1.L$0 = obj;
        return instantShareRepo$cancel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super InstantShareResponse> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object obj2;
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
            obj2 = this.L$1;
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            obj2 = InstantShareRepo.LIZ;
            IInstantShareApi iInstantShareApi = InstantShareRepo.LIZIZ;
            String str = this.$params.LIZ;
            this.L$0 = flowCollector;
            this.L$1 = obj2;
            this.label = 1;
            obj = iInstantShareApi.cancel(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        obj2.getClass();
        InstantShareRepo.LIZ(baseResponse);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (flowCollector.emit(baseResponse, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
