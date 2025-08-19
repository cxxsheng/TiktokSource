package com.ss.android.ugc.aweme.tools.infini.effect.ai.task;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$processValidTasks$1", f = "AIGCEffectProcessQueryDataList.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCEffectProcessQueryDataListKt$processValidTasks$1 extends SuspendLambda implements Function2<AigcProcessTaskInfoResponse, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public AIGCEffectProcessQueryDataListKt$processValidTasks$1(Continuation<? super AIGCEffectProcessQueryDataListKt$processValidTasks$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCEffectProcessQueryDataListKt$processValidTasks$1 aIGCEffectProcessQueryDataListKt$processValidTasks$1 = new AIGCEffectProcessQueryDataListKt$processValidTasks$1(continuation);
        aIGCEffectProcessQueryDataListKt$processValidTasks$1.L$0 = obj;
        return aIGCEffectProcessQueryDataListKt$processValidTasks$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(aigcProcessTaskInfoResponse, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
