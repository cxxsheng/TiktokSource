package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit;

import X.C0GGK;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit.AIGCSubmitTaskManager$processTask$draft$1", f = "AIGCSubmitTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCSubmitTaskManager$processTask$draft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AwemeDraft>, Object> {
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCSubmitTaskManager$processTask$draft$1(String str, Continuation<? super AIGCSubmitTaskManager$processTask$draft$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCSubmitTaskManager$processTask$draft$1(this.$taskId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AwemeDraft> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            return C0GGK.LIZJ.queryDraft(AIGCSubmitTaskManager.LIZIZ.LIZ(this.$taskId), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(325)));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
