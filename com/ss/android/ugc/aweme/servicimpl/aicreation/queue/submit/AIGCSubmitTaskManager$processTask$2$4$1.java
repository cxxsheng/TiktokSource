package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit;

import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit.AIGCSubmitTaskManager$processTask$2$4$1", f = "AIGCSubmitTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCSubmitTaskManager$processTask$2$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ AigcProcessResponse $response;
    public final /* synthetic */ AigcAsyncProcessResponseJson $result;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCSubmitTaskManager$processTask$2$4$1(AigcProcessResponse aigcProcessResponse, AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson, AwemeDraft awemeDraft, Continuation<? super AIGCSubmitTaskManager$processTask$2$4$1> continuation) {
        super(2, continuation);
        this.$response = aigcProcessResponse;
        this.$result = aigcAsyncProcessResponseJson;
        this.$draft = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCSubmitTaskManager$processTask$2$4$1(this.$response, this.$result, this.$draft, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AIGCSubmitTaskManager aIGCSubmitTaskManager = AIGCSubmitTaskManager.LIZ;
            AigcProcessResponse aigcProcessResponse = this.$response;
            AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson = this.$result;
            AwemeDraft awemeDraft = this.$draft;
            aIGCSubmitTaskManager.getClass();
            AIGCSubmitTaskManager.LJII(aigcProcessResponse, aigcAsyncProcessResponseJson, awemeDraft);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
