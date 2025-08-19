package com.bytedance.kmp.play_feedback.network;

import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.play_feedback.model.VideoHistoryResp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.network.PlayerFeedbackUsecaseKt$getVideoHistoryUseCase$2", f = "PlayerFeedbackUsecase.kt", i = {0}, l = {MotionEventCompat.AXIS_TILT, 26}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class PlayerFeedbackUsecaseKt$getVideoHistoryUseCase$2 extends SuspendLambda implements Function2<FlowCollector<? super VideoHistoryResp>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $count;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerFeedbackUsecaseKt$getVideoHistoryUseCase$2(int i, Continuation<? super PlayerFeedbackUsecaseKt$getVideoHistoryUseCase$2> continuation) {
        super(2, continuation);
        this.$count = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerFeedbackUsecaseKt$getVideoHistoryUseCase$2 playerFeedbackUsecaseKt$getVideoHistoryUseCase$2 = new PlayerFeedbackUsecaseKt$getVideoHistoryUseCase$2(this.$count, continuation);
        playerFeedbackUsecaseKt$getVideoHistoryUseCase$2.L$0 = obj;
        return playerFeedbackUsecaseKt$getVideoHistoryUseCase$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super VideoHistoryResp> flowCollector, Continuation<? super Unit> continuation) {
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
            int i2 = this.$count;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = PlayerFeedbackDataSourceKt.LIZ(i2, this);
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
