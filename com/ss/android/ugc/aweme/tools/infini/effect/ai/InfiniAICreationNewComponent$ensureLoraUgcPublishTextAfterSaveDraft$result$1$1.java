package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$result$1$1", f = "InfiniAICreationNewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$result$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$result$1$1(InfiniAICreationNewComponent infiniAICreationNewComponent, Continuation<? super InfiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$result$1$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$result$1$1 infiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$result$1$1 = new InfiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$result$1$1(this.this$0, continuation);
        infiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$result$1$1.L$0 = obj;
        return infiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$result$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            PublishModel publish = awemeDraft.LJJIJ().getPublish();
            if (publish != null) {
                publish.setText(this.this$0.getCreationData().getPublishModel().getText());
            }
            PublishModel publish2 = awemeDraft.LJJIJ().getPublish();
            if (publish2 != null) {
                publish2.setDisableDeleteTitleChain(this.this$0.getCreationData().getPublishModel().getDisableDeleteTitleChain());
            }
            PublishModel publish3 = awemeDraft.LJJIJ().getPublish();
            if (publish3 != null) {
                publish3.setFixChain(this.this$0.getCreationData().getPublishModel().getFixChain());
            }
            PublishModel publish4 = awemeDraft.LJJIJ().getPublish();
            if (publish4 != null) {
                publish4.setTextExtra(this.this$0.getCreationData().getPublishModel().getTextExtra());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
