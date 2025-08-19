package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.InterfaceC417940GKf;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$3$1$1", f = "UnifyAIGCEditMainComponent.kt", i = {}, l = {476}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcProcessResponse $serverResponse;
    public int label;
    public final /* synthetic */ UnifyAIGCEditMainComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$3$1$1(UnifyAIGCEditMainComponent unifyAIGCEditMainComponent, AigcProcessResponse aigcProcessResponse, Continuation<? super UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$3$1$1> continuation) {
        super(2, continuation);
        this.this$0 = unifyAIGCEditMainComponent;
        this.$serverResponse = aigcProcessResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$3$1$1(this.this$0, this.$serverResponse, continuation);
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
            InterfaceC417940GKf interfaceC417940GKfO0 = this.this$0.O0();
            if (interfaceC417940GKfO0 != null) {
                UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = UnifyAIGCLoadingSceneDisplay.PROP;
                AigcProcessResponse aigcProcessResponse = this.$serverResponse;
                Effect effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(this.this$0.A0());
                this.label = 1;
                if (interfaceC417940GKfO0.KK(unifyAIGCLoadingSceneDisplay, aigcProcessResponse, effectLJJIIZI, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
