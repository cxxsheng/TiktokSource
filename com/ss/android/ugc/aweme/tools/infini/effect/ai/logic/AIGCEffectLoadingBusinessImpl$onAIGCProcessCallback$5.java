package com.ss.android.ugc.aweme.tools.infini.effect.ai.logic;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl$onAIGCProcessCallback$5", f = "AIGCEffectLoadingBusinessImpl.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCEffectLoadingBusinessImpl$onAIGCProcessCallback$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<AICreationTaskInfo> $aiCreationTaskInfo;
    public int label;
    public final /* synthetic */ AIGCEffectLoadingBusinessImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectLoadingBusinessImpl$onAIGCProcessCallback$5(Ref.ObjectRef<AICreationTaskInfo> objectRef, AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, Continuation<? super AIGCEffectLoadingBusinessImpl$onAIGCProcessCallback$5> continuation) {
        super(2, continuation);
        this.$aiCreationTaskInfo = objectRef;
        this.this$0 = aIGCEffectLoadingBusinessImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCEffectLoadingBusinessImpl$onAIGCProcessCallback$5(this.$aiCreationTaskInfo, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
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
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                AICreationTaskInfo aICreationTaskInfo = this.$aiCreationTaskInfo.element;
                String creationId = this.this$0.LJIIZILJ().getEditContextModel().getCreationId();
                Intrinsics.checkNotNull(creationId);
                String savePath = this.$aiCreationTaskInfo.element.getSavePath();
                this.label = 1;
                if (iAICreationQueueServiceAiCreationQueueService.updateDraft(aICreationTaskInfo, creationId, 1, savePath, null, null, null, null, null, null, null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
