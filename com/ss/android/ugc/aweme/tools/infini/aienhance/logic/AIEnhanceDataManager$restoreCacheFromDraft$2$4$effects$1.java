package com.ss.android.ugc.aweme.tools.infini.aienhance.logic;

import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$restoreCacheFromDraft$2$4$effects$1", f = "AIEnhanceDataManager.kt", i = {}, l = {742}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIEnhanceDataManager$restoreCacheFromDraft$2$4$effects$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Effect>>, Object> {
    public final /* synthetic */ List<String> $effectIds;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIEnhanceDataManager$restoreCacheFromDraft$2$4$effects$1(List<String> list, Continuation<? super AIEnhanceDataManager$restoreCacheFromDraft$2$4$effects$1> continuation) {
        super(2, continuation);
        this.$effectIds = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIEnhanceDataManager$restoreCacheFromDraft$2$4$effects$1(this.$effectIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Effect>> continuation) {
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
            List<String> list = this.$effectIds;
            this.L$0 = list;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            EffectManager effectManager = EffectPlatformExtension.LIZLLL().getEffectManager();
            if (effectManager == null) {
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                Result.m1866constructorimpl(listEmptyList);
                cancellableContinuationImpl.resumeWith(listEmptyList);
            } else {
                effectManager.fetchEffectList(list, new IFetchEffectListListener() { // from class: X.0G9b
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        CancellableContinuation<List<? extends Effect>> cancellableContinuation = cancellableContinuationImpl;
                        List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        Result.m1866constructorimpl(listEmptyList2);
                        cancellableContinuation.resumeWith(listEmptyList2);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(List<Effect> list2) {
                        CancellableContinuation<List<? extends Effect>> cancellableContinuation = cancellableContinuationImpl;
                        if (list2 == null) {
                            list2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Result.m1866constructorimpl(list2);
                        cancellableContinuation.resumeWith(list2);
                    }
                });
            }
            obj = cancellableContinuationImpl.getResult();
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
