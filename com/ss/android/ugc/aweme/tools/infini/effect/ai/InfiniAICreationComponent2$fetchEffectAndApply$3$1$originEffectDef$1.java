package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$1$originEffectDef$1", f = "InfiniAICreationComponent2.kt", i = {}, l = {1308}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationComponent2$fetchEffectAndApply$3$1$originEffectDef$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Effect> $bizEffect;
    public Object L$0;
    public int label;
    public final /* synthetic */ InfiniAICreationComponent2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationComponent2$fetchEffectAndApply$3$1$originEffectDef$1(InfiniAICreationComponent2 infiniAICreationComponent2, Ref.ObjectRef<Effect> objectRef, Continuation<? super InfiniAICreationComponent2$fetchEffectAndApply$3$1$originEffectDef$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationComponent2;
        this.$bizEffect = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationComponent2$fetchEffectAndApply$3$1$originEffectDef$1(this.this$0, this.$bizEffect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.ss.android.ugc.effectmanager.effect.model.Effect] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.c.getEffect() == null && StringExtKt.isNotNullOrEmpty(this.this$0.c.getEffectListString())) {
                InfiniAICreationComponent2 infiniAICreationComponent2 = this.this$0;
                editPageSlideEffectMobModel = infiniAICreationComponent2.c;
                String effectListString = editPageSlideEffectMobModel.getEffectListString();
                Intrinsics.checkNotNull(effectListString);
                this.L$0 = editPageSlideEffectMobModel;
                this.label = 1;
                infiniAICreationComponent2.getClass();
                SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                AICreationEffectDownloader.LIZ.LIZJ(effectListString, new ALambdaS888S0100000_4(safeContinuation, (Continuation<? super List<? extends AVChallenge>>) 762), new ALambdaS135S1100000_9((Continuation) safeContinuation, (Continuation<? super Effect>) effectListString, (String) 59));
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        editPageSlideEffectMobModel.setEffect((Effect) obj);
        this.$bizEffect.element = this.this$0.c.getEffect();
        return Unit.INSTANCE;
    }
}
