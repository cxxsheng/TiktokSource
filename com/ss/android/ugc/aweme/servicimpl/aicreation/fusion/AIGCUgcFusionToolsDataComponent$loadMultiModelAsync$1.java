package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1", f = "AIGCUgcFusionToolsDataComponent.kt", i = {}, l = {658}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1(AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, Continuation<? super AIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsDataComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1(this.this$0, continuation);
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
            AIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1$modelListResponse$1 aIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1$modelListResponse$1 = new AIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1$modelListResponse$1(this.this$0, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(1000L, aIGCUgcFusionToolsDataComponent$loadMultiModelAsync$1$modelListResponse$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.n.postValue(obj);
        return Unit.INSTANCE;
    }
}
