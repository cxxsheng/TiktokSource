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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyRepo$fetchMateApplyList$1", f = "MateApplyRepo.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_16, 48}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class MateApplyRepo$fetchMateApplyList$1 extends SuspendLambda implements Function2<FlowCollector<? super MateApplyListResponse>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ boolean $isRefresh;
    public final /* synthetic */ long $maxTimestamp;
    public final /* synthetic */ long $minTimestamp;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyRepo$fetchMateApplyList$1(boolean z, long j, long j2, int i, Continuation<? super MateApplyRepo$fetchMateApplyList$1> continuation) {
        super(2, continuation);
        this.$isRefresh = z;
        this.$maxTimestamp = j;
        this.$minTimestamp = j2;
        this.$count = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MateApplyRepo$fetchMateApplyList$1 mateApplyRepo$fetchMateApplyList$1 = new MateApplyRepo$fetchMateApplyList$1(this.$isRefresh, this.$maxTimestamp, this.$minTimestamp, this.$count, continuation);
        mateApplyRepo$fetchMateApplyList$1.L$0 = obj;
        return mateApplyRepo$fetchMateApplyList$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super MateApplyListResponse> flowCollector, Continuation<? super Unit> continuation) {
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
            boolean z = this.$isRefresh;
            long j = this.$maxTimestamp;
            long j2 = this.$minTimestamp;
            int i2 = this.$count;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = iMateApplyApi.fetchMateApplyList(z, j, j2, i2, this);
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
