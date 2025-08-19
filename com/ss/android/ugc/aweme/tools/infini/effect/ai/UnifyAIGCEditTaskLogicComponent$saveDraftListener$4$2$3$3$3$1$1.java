package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GIP;
import X.C0GIT;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {669}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $coverToUse;
    public final /* synthetic */ C0GIP $draftAndNoticeCover;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1(C0GIP c0gip, String str, Continuation<? super UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1> continuation) {
        super(2, continuation);
        this.$draftAndNoticeCover = c0gip;
        this.$coverToUse = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1 unifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1 = new UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1(this.$draftAndNoticeCover, this.$coverToUse, continuation);
        unifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1.L$0 = obj;
        return unifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PublishModel publish;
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
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            C0GIP c0gip = this.$draftAndNoticeCover;
            if (c0gip != null) {
                String str = this.$coverToUse;
                if (AIGCRetryConfig.LIZ()) {
                    C0GIT coverOverlayManager = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService().getCoverOverlayManager();
                    String str2 = c0gip.LIZIZ;
                    this.label = 1;
                    if (coverOverlayManager.LIZ(awemeDraft, str, str2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
                    if (awemeDraftModelLJJIJ != null && (publish = awemeDraftModelLJJIJ.getPublish()) != null) {
                        publish.setCoverImagePath(c0gip.LIZJ);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
