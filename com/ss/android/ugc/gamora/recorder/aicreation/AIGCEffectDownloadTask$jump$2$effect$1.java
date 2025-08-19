package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GMF;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.IOException;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.AIGCEffectDownloadTask$jump$2$effect$1", f = "AIGCEffectDownloadTask.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCEffectDownloadTask$jump$2$effect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Effect>, Object> {
    public int label;
    public final /* synthetic */ C0GMF this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectDownloadTask$jump$2$effect$1(C0GMF c0gmf, Continuation<? super AIGCEffectDownloadTask$jump$2$effect$1> continuation) {
        super(2, continuation);
        this.this$0 = c0gmf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCEffectDownloadTask$jump$2$effect$1(this.this$0, continuation);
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
            String effectList = this.this$0.LIZ.LIZJ.getEffectList();
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().fetchAndDownloadEffects(CollectionsKt__CollectionsJVMKt.listOf(effectList), false, new IFetchEffectListListener() { // from class: X.0GMR
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    Exception iOException;
                    CancellableContinuation<Effect> cancellableContinuation = cancellableContinuationImpl;
                    if (exceptionResult == null || (iOException = exceptionResult.getException()) == null) {
                        iOException = new IOException("Unknown error");
                    }
                    Object objCreateFailure = ResultKt.createFailure(iOException);
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    Object objFirstOrNull;
                    List<Effect> list2 = list;
                    if (list2 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                        CancellableContinuation<Effect> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(objFirstOrNull);
                        cancellableContinuation.resumeWith(objFirstOrNull);
                    } else {
                        CancellableContinuation<Effect> cancellableContinuation2 = cancellableContinuationImpl;
                        Object objCreateFailure = ResultKt.createFailure(new IllegalStateException("Empty effect response"));
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation2.resumeWith(objCreateFailure);
                    }
                }
            });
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
