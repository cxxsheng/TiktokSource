package com.ss.android.ugc.aweme.mate.apply;

import X.C378130ElM;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyRepo$deleteMateApply$1", f = "MateApplyRepo.kt", i = {0}, l = {32, MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class MateApplyRepo$deleteMateApply$1 extends SuspendLambda implements Function2<FlowCollector<? super BaseResponse>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $mateApplyId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyRepo$deleteMateApply$1(String str, Continuation<? super MateApplyRepo$deleteMateApply$1> continuation) {
        super(2, continuation);
        this.$mateApplyId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MateApplyRepo$deleteMateApply$1 mateApplyRepo$deleteMateApply$1 = new MateApplyRepo$deleteMateApply$1(this.$mateApplyId, continuation);
        mateApplyRepo$deleteMateApply$1.L$0 = obj;
        return mateApplyRepo$deleteMateApply$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super BaseResponse> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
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
            IMateApplyApi iMateApplyApi = C378130ElM.LIZ;
            String str = this.$mateApplyId;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = iMateApplyApi.deleteMateApply(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        C378130ElM.LIZ(baseResponse);
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(baseResponse, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
