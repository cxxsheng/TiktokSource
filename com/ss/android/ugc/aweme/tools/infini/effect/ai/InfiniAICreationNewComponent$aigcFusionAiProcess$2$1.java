package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AigcUgcFusionServiceTaskBizImpl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$aigcFusionAiProcess$2$1", f = "InfiniAICreationNewComponent.kt", i = {}, l = {999}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$aigcFusionAiProcess$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InfiniAICreationNewComponent$aigcFusionAiProcess$2$callback$1 $callback;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$aigcFusionAiProcess$2$1(InfiniAICreationNewComponent infiniAICreationNewComponent, InfiniAICreationNewComponent$aigcFusionAiProcess$2$callback$1 infiniAICreationNewComponent$aigcFusionAiProcess$2$callback$1, Continuation<? super InfiniAICreationNewComponent$aigcFusionAiProcess$2$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
        this.$callback = infiniAICreationNewComponent$aigcFusionAiProcess$2$callback$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationNewComponent$aigcFusionAiProcess$2$1(this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            AigcUgcFusionServiceTaskBizImpl aigcUgcFusionServiceTaskBizImpl = (AigcUgcFusionServiceTaskBizImpl) this.this$0.z.getValue();
            List<AigcMedia> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            InfiniAICreationNewComponent$aigcFusionAiProcess$2$callback$1 infiniAICreationNewComponent$aigcFusionAiProcess$2$callback$1 = this.$callback;
            this.label = 1;
            if (aigcUgcFusionServiceTaskBizImpl.LIZIZ(listEmptyList, infiniAICreationNewComponent$aigcFusionAiProcess$2$callback$1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
