package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GKE;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent$applyEffectChallenge$1", f = "UnifyAIGCEditMainComponent.kt", i = {}, l = {672}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditMainComponent$applyEffectChallenge$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $stickerId;
    public int label;
    public final /* synthetic */ UnifyAIGCEditMainComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditMainComponent$applyEffectChallenge$1(UnifyAIGCEditMainComponent unifyAIGCEditMainComponent, String str, Continuation<? super UnifyAIGCEditMainComponent$applyEffectChallenge$1> continuation) {
        super(2, continuation);
        this.this$0 = unifyAIGCEditMainComponent;
        this.$stickerId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditMainComponent$applyEffectChallenge$1(this.this$0, this.$stickerId, continuation);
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
            UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = this.this$0;
            C0GKE c0gke = (C0GKE) unifyAIGCEditMainComponent.s.getValue(unifyAIGCEditMainComponent, UnifyAIGCEditMainComponent.G[13]);
            if (c0gke != null) {
                String str = this.$stickerId;
                this.label = 1;
                if (c0gke.LR(2, str, 1500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
