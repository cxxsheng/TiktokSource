package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C416330GEa;
import X.C416920GGh;
import com.ss.android.ugc.aweme.aicreation.IDTaskInflater;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1$retryDataToUse$1", f = "UnifyAIGCEditLoadingUIComponent.kt", i = {0}, l = {1389}, m = "invokeSuspend", n = {"tmpTaskId"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1$retryDataToUse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C416920GGh>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ UnifyAIGCEditLoadingUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1$retryDataToUse$1(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, Continuation<? super UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1$retryDataToUse$1> continuation) {
        super(2, continuation);
        this.this$0 = unifyAIGCEditLoadingUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditLoadingUIComponent$setRetryBtnStateForError$1$retryDataToUse$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C416920GGh> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AICreationQueueInfo aiCreationQueueInfo;
        String taskId;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                taskId = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            AICreationEditModel aiCreationEditModel = this.this$0.k.getAiCreationEditModel();
            if (aiCreationEditModel == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null || (taskId = aiCreationQueueInfo.getTaskId()) == null) {
                return null;
            }
            IDTaskInflater iDTaskInflaterLIZ = C416330GEa.LIZ(taskId, true, 4);
            this.L$0 = taskId;
            this.label = 1;
            if (iDTaskInflaterLIZ.LIZ(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService().getRetryController().LIZIZ().LIZIZ(taskId);
    }
}
