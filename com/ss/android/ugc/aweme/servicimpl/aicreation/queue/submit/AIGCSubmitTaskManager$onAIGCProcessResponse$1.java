package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit;

import X.C416880GGd;
import X.C416920GGh;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryManager;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit.AIGCSubmitTaskManager$onAIGCProcessResponse$1", f = "AIGCSubmitTaskManager.kt", i = {}, l = {287}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCSubmitTaskManager$onAIGCProcessResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcProcessResponse $response;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCSubmitTaskManager$onAIGCProcessResponse$1(AigcProcessResponse aigcProcessResponse, Continuation<? super AIGCSubmitTaskManager$onAIGCProcessResponse$1> continuation) {
        super(2, continuation);
        this.$response = aigcProcessResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCSubmitTaskManager$onAIGCProcessResponse$1(this.$response, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C416920GGh c416920GGhLIZ;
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
            Lazy lazy = RetryManager.LIZ;
            AIProcessResultForRetryHandler aIProcessResultForRetryHandler = AIProcessResultForRetryHandler.LIZ;
            AigcProcessResponse aigcProcessResponse = this.$response;
            this.label = 1;
            if (aigcProcessResponse != null) {
                c416920GGhLIZ = C416880GGd.LIZ(aigcProcessResponse);
            } else {
                c416920GGhLIZ = null;
            }
            if (AIProcessResultForRetryHandler.LJ(aIProcessResultForRetryHandler, c416920GGhLIZ) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
