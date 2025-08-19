package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AigcUgcFusionServiceTaskBizImpl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent$submitAIServerProcessTask$1", f = "UnifyAIGCEditEffectComponent.kt", i = {}, l = {962}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditEffectComponent$submitAIServerProcessTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ UnifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1 $callback;
    public final /* synthetic */ List<AigcMedia> $medias;
    public int label;
    public final /* synthetic */ UnifyAIGCEditEffectComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditEffectComponent$submitAIServerProcessTask$1(UnifyAIGCEditEffectComponent unifyAIGCEditEffectComponent, List<AigcMedia> list, UnifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1 unifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1, Continuation<? super UnifyAIGCEditEffectComponent$submitAIServerProcessTask$1> continuation) {
        super(2, continuation);
        this.this$0 = unifyAIGCEditEffectComponent;
        this.$medias = list;
        this.$callback = unifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditEffectComponent$submitAIServerProcessTask$1(this.this$0, this.$medias, this.$callback, continuation);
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
            AigcUgcFusionServiceTaskBizImpl aigcUgcFusionServiceTaskBizImpl = (AigcUgcFusionServiceTaskBizImpl) this.this$0.H.getValue();
            List<AigcMedia> list = this.$medias;
            UnifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1 unifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1 = this.$callback;
            this.label = 1;
            if (aigcUgcFusionServiceTaskBizImpl.LIZIZ(list, unifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
