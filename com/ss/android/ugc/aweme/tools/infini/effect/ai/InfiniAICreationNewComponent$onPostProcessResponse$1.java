package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GKB;
import X.C2268221DjV;
import X.C500380Jd3;
import X.InterfaceC701680RXn;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$onPostProcessResponse$1", f = "InfiniAICreationNewComponent.kt", i = {}, l = {1295}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$onPostProcessResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $firstFramePath;
    public final /* synthetic */ String $postResultPath;
    public final /* synthetic */ String $postWatermarkResultPath;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$onPostProcessResponse$1(InfiniAICreationNewComponent infiniAICreationNewComponent, String str, String str2, String str3, Continuation<? super InfiniAICreationNewComponent$onPostProcessResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
        this.$postResultPath = str;
        this.$postWatermarkResultPath = str2;
        this.$firstFramePath = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationNewComponent$onPostProcessResponse$1(this.this$0, this.$postResultPath, this.$postWatermarkResultPath, this.$firstFramePath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String creationId;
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
            InterfaceC701680RXn interfaceC701680RXnLJJJJJ = C2268221DjV.LIZ().LJJJJJ();
            CreationData creationData = this.this$0.getCreationData();
            EditContextModel editContextModel = this.this$0.getCreationData().getEditContextModel();
            Effect effectKH0 = null;
            if (editContextModel != null) {
                creationId = editContextModel.getCreationId();
            } else {
                creationId = null;
            }
            interfaceC701680RXnLJJJJJ.saveInfiniCheckPoint(creationData, creationId, 4, null);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                String creationId2 = this.this$0.getCreationData().getEditContextModel().getCreationId();
                if (creationId2 == null) {
                    creationId2 = C500380Jd3.LIZ();
                }
                String str = this.$postResultPath;
                String str2 = this.$postWatermarkResultPath;
                String str3 = this.$firstFramePath;
                C0GKB c0gkbX0 = this.this$0.x0();
                if (c0gkbX0 != null) {
                    effectKH0 = c0gkbX0.KH0();
                }
                this.label = 1;
                if (iAICreationQueueServiceAiCreationQueueService.updateDraftForPostProcess(creationId2, str, str2, str3, effectKH0, null, null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
