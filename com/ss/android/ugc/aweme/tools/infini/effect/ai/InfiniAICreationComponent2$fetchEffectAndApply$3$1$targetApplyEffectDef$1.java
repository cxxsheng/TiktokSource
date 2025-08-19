package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Result;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$1$targetApplyEffectDef$1", f = "InfiniAICreationComponent2.kt", i = {}, l = {1304}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationComponent2$fetchEffectAndApply$3$1$targetApplyEffectDef$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Effect>, Object> {
    public final /* synthetic */ String $targetApplyEffectId;
    public int label;
    public final /* synthetic */ InfiniAICreationComponent2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationComponent2$fetchEffectAndApply$3$1$targetApplyEffectDef$1(InfiniAICreationComponent2 infiniAICreationComponent2, String str, Continuation<? super InfiniAICreationComponent2$fetchEffectAndApply$3$1$targetApplyEffectDef$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationComponent2;
        this.$targetApplyEffectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationComponent2$fetchEffectAndApply$3$1$targetApplyEffectDef$1(this.this$0, this.$targetApplyEffectId, continuation);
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
            InfiniAICreationComponent2 infiniAICreationComponent2 = this.this$0;
            final String str = this.$targetApplyEffectId;
            this.label = 1;
            infiniAICreationComponent2.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
            IFetchEffectListener iFetchEffectListener = new IFetchEffectListener() { // from class: X.0G1G
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Continuation<Effect> continuation = safeContinuation;
                    Result.m1866constructorimpl(effect);
                    continuation.resumeWith(effect);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadEffect from effectId onFail: failed to download effect: e = ");
                    sb.append(e);
                    C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
                    Continuation<Effect> continuation = safeContinuation;
                    int errorCode = e.getErrorCode();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchEffect ");
                    sb2.append(str);
                    sb2.append(" onFail: ");
                    sb2.append(e.getMsg());
                    Object objCreateFailure = ResultKt.createFailure(new InfiniAICreationComponent2.EffectDownloadException(errorCode, StringBuilderCache.release(sb2), e.getException()));
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation.resumeWith(objCreateFailure);
                }
            };
            aICreationEffectDownloader.getClass();
            AICreationEffectDownloader.LIZ(str, iFetchEffectListener);
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
