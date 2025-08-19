package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$showErrorForWebsocket$2", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {984}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$showErrorForWebsocket$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditTaskLogicComponent$showErrorForWebsocket$2(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, String str, Continuation<? super UnifyAIGCEditTaskLogicComponent$showErrorForWebsocket$2> continuation) {
        super(2, continuation);
        this.this$0 = unifyAIGCEditTaskLogicComponent;
        this.$taskId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditTaskLogicComponent$showErrorForWebsocket$2(this.this$0, this.$taskId, continuation);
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
            UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = this.this$0;
            String str = this.$taskId;
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayJd1 = unifyAIGCEditTaskLogicComponent.jd1();
            this.label = 1;
            if (unifyAIGCEditTaskLogicComponent.N0(str, unifyAIGCLoadingSceneDisplayJd1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
