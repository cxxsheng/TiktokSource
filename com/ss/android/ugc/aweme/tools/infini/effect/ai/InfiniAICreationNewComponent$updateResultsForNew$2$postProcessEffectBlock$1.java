package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GKB;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$1", f = "InfiniAICreationNewComponent.kt", i = {}, l = {1500}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Effect>, Object> {
    public final /* synthetic */ String $postProcessEffectId;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$1(InfiniAICreationNewComponent infiniAICreationNewComponent, String str, Continuation<? super InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
        this.$postProcessEffectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$1(this.this$0, this.$postProcessEffectId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Effect> continuation) {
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
            C0GKB c0gkbX0 = this.this$0.x0();
            if (c0gkbX0 != null) {
                String str = this.$postProcessEffectId;
                this.label = 1;
                obj = c0gkbX0.iY0(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return null;
            }
        }
        return obj;
    }
}
