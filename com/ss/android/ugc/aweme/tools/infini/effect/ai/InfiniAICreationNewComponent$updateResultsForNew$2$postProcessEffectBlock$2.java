package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GKB;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraSyncPostProcessEffectId;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$2", f = "InfiniAICreationNewComponent.kt", i = {}, l = {1509}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Effect>, Object> {
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$2(InfiniAICreationNewComponent infiniAICreationNewComponent, Continuation<? super InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$2(this.this$0, continuation);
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
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use fallback post process effect id = ");
            Lazy lazy = AICreationUgcLoraSyncPostProcessEffectId.LIZ;
            sb.append((String) lazy.getValue());
            C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_sync", StringBuilderCache.release(sb));
            C0GKB c0gkbX0 = this.this$0.x0();
            if (c0gkbX0 != null) {
                String str = (String) lazy.getValue();
                Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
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
