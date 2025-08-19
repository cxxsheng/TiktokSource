package com.ss.android.ugc.aweme.publish;

import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$downloadEffectJob$1", f = "OptimizedInfiniEditSceneSaveAllPackToVideoTask.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$downloadEffectJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public int label;
    public final /* synthetic */ OptimizedInfiniEditSceneSaveAllPackToVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$downloadEffectJob$1(OptimizedInfiniEditSceneSaveAllPackToVideoTask optimizedInfiniEditSceneSaveAllPackToVideoTask, Continuation<? super OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$downloadEffectJob$1> continuation) {
        super(2, continuation);
        this.this$0 = optimizedInfiniEditSceneSaveAllPackToVideoTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OptimizedInfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1$downloadEffectJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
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
            OptimizedInfiniEditSceneSaveAllPackToVideoTask optimizedInfiniEditSceneSaveAllPackToVideoTask = this.this$0;
            this.label = 1;
            obj = optimizedInfiniEditSceneSaveAllPackToVideoTask.LJIL(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
