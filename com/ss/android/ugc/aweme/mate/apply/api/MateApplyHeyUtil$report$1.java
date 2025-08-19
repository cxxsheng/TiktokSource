package com.ss.android.ugc.aweme.mate.apply.api;

import X.C378180ElR;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.api.MateApplyHeyUtil$report$1", f = "IMateApplyHeyApi.kt", i = {}, l = {21, 21}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateApplyHeyUtil$report$1 extends SuspendLambda implements Function2<FlowCollector<? super BaseResponse>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $mateApplyId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyHeyUtil$report$1(String str, Continuation<? super MateApplyHeyUtil$report$1> continuation) {
        super(2, continuation);
        this.$mateApplyId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MateApplyHeyUtil$report$1 mateApplyHeyUtil$report$1 = new MateApplyHeyUtil$report$1(this.$mateApplyId, continuation);
        mateApplyHeyUtil$report$1.L$0 = obj;
        return mateApplyHeyUtil$report$1;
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
            IMateApplyHeyApi iMateApplyHeyApi = (IMateApplyHeyApi) C378180ElR.LIZIZ.create(IMateApplyHeyApi.class);
            String str = this.$mateApplyId;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = iMateApplyHeyApi.reportSayHello(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
