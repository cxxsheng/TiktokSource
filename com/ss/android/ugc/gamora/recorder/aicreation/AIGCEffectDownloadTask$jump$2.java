package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GMF;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.AIGCEffectDownloadTask$jump$2", f = "AIGCEffectDownloadTask.kt", i = {0, 1}, l = {64, 67}, m = "invokeSuspend", n = {"loadingController", "loadingController"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class AIGCEffectDownloadTask$jump$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C0GMF this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectDownloadTask$jump$2(C0GMF c0gmf, Continuation<? super AIGCEffectDownloadTask$jump$2> continuation) {
        super(2, continuation);
        this.this$0 = c0gmf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCEffectDownloadTask$jump$2 aIGCEffectDownloadTask$jump$2 = new AIGCEffectDownloadTask$jump$2(this.this$0, continuation);
        aIGCEffectDownloadTask$jump$2.L$0 = obj;
        return aIGCEffectDownloadTask$jump$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        LoadingController loadingController;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        loadingController = (LoadingController) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            loadingController.LIZ();
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            loadingController.LIZ();
                            throw th;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                loadingController = (LoadingController) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                loadingController = new LoadingController(this.this$0.LIZ.LIZ, (CoroutineScope) this.L$0);
                loadingController.LIZIZ();
                AIGCEffectDownloadTask$jump$2$effect$1 aIGCEffectDownloadTask$jump$2$effect$1 = new AIGCEffectDownloadTask$jump$2$effect$1(this.this$0, null);
                this.L$0 = loadingController;
                this.label = 1;
                obj = TimeoutKt.withTimeout(30000L, aIGCEffectDownloadTask$jump$2$effect$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C0GMF c0gmf = this.this$0;
            this.L$0 = loadingController;
            this.label = 2;
            c0gmf.getClass();
            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AIGCEffectDownloadTask$processEffect$2(c0gmf, (Effect) obj, null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            loadingController.LIZ();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
