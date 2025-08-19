package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$initObserver$1$2", f = "AIGCUgcFusionToolsUIComponent.kt", i = {}, l = {365}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsUIComponent$initObserver$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AIGCUgcFusionToolsPagePresetData $presetData;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsUIComponent$initObserver$1$2(AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData, Continuation<? super AIGCUgcFusionToolsUIComponent$initObserver$1$2> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsUIComponent;
        this.$presetData = aIGCUgcFusionToolsPagePresetData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsUIComponent$initObserver$1$2(this.this$0, this.$presetData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AigcRefImageResource aigcRefImageResource;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData;
        List<AigcRefImageResource> refImageResources;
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
            AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor = (AIGCUgcFusionToolsRefImageProcessor) this.this$0.o.getValue();
            AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData = this.$presetData;
            if (aIGCUgcFusionToolsPagePresetData != null && (aIGCUgcFusionToolsData = aIGCUgcFusionToolsPagePresetData.LJIIIIZZ) != null && (refImageResources = aIGCUgcFusionToolsData.getRefImageResources()) != null) {
                aigcRefImageResource = (AigcRefImageResource) CollectionsKt___CollectionsKt.firstOrNull((List) refImageResources);
            } else {
                aigcRefImageResource = null;
            }
            this.label = 1;
            if (aIGCUgcFusionToolsRefImageProcessor.LJII(aigcRefImageResource, true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
