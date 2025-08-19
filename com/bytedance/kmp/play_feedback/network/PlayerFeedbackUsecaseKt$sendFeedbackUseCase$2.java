package com.bytedance.kmp.play_feedback.network;

import com.bytedance.kmp.play_feedback.model.FeedbackResp;
import com.bytedance.kmp.play_feedback.model.UploadImageResponse;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.network.PlayerFeedbackUsecaseKt$sendFeedbackUseCase$2", f = "PlayerFeedbackUsecase.kt", i = {0}, l = {18, 19}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class PlayerFeedbackUsecaseKt$sendFeedbackUseCase$2 extends SuspendLambda implements Function2<FlowCollector<? super FeedbackResp>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $detailIssueName;
    public final /* synthetic */ String $errorVideoRange;
    public final /* synthetic */ String $issueGroupName;
    public final /* synthetic */ String $qrId;
    public final /* synthetic */ List<UploadImageResponse> $screenShotList;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerFeedbackUsecaseKt$sendFeedbackUseCase$2(String str, String str2, String str3, String str4, List<UploadImageResponse> list, Continuation<? super PlayerFeedbackUsecaseKt$sendFeedbackUseCase$2> continuation) {
        super(2, continuation);
        this.$issueGroupName = str;
        this.$detailIssueName = str2;
        this.$qrId = str3;
        this.$errorVideoRange = str4;
        this.$screenShotList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerFeedbackUsecaseKt$sendFeedbackUseCase$2 playerFeedbackUsecaseKt$sendFeedbackUseCase$2 = new PlayerFeedbackUsecaseKt$sendFeedbackUseCase$2(this.$issueGroupName, this.$detailIssueName, this.$qrId, this.$errorVideoRange, this.$screenShotList, continuation);
        playerFeedbackUsecaseKt$sendFeedbackUseCase$2.L$0 = obj;
        return playerFeedbackUsecaseKt$sendFeedbackUseCase$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super FeedbackResp> flowCollector, Continuation<? super Unit> continuation) {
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
            String str = this.$issueGroupName;
            String str2 = this.$detailIssueName;
            String str3 = this.$qrId;
            String str4 = this.$errorVideoRange;
            List<UploadImageResponse> list = this.$screenShotList;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = PlayerFeedbackDataSourceKt.LIZIZ(str, str2, str3, str4, list, this);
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
