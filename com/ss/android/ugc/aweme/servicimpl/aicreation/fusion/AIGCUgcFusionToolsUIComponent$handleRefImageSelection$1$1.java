package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$handleRefImageSelection$1$1", f = "AIGCUgcFusionToolsUIComponent.kt", i = {}, l = {936}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsUIComponent$handleRefImageSelection$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcRefImageResource $refImageResource;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsUIComponent$handleRefImageSelection$1$1(AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, AigcRefImageResource aigcRefImageResource, Continuation<? super AIGCUgcFusionToolsUIComponent$handleRefImageSelection$1$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsUIComponent;
        this.$refImageResource = aigcRefImageResource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsUIComponent$handleRefImageSelection$1$1(this.this$0, this.$refImageResource, continuation);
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
            AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor = (AIGCUgcFusionToolsRefImageProcessor) this.this$0.o.getValue();
            AigcRefImageResource aigcRefImageResource = this.$refImageResource;
            this.label = 1;
            if (aIGCUgcFusionToolsRefImageProcessor.LJII(aigcRefImageResource, true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
