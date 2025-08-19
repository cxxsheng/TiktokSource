package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadResults$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {1278}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadResults$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<AIGCResourceMapKey, ? extends List<? extends LocalAigcResource>>>, Object> {
    public final /* synthetic */ Deferred<Map<AIGCResourceMapKey, List<LocalAigcResource>>> $downloadTask;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadResults$1(Deferred<? extends Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>>> deferred, Continuation<? super AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadResults$1> continuation) {
        super(2, continuation);
        this.$downloadTask = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadResults$1(this.$downloadTask, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<AIGCResourceMapKey, ? extends List<? extends LocalAigcResource>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>>> continuation) {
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
            Deferred<Map<AIGCResourceMapKey, List<LocalAigcResource>>> deferred = this.$downloadTask;
            this.label = 1;
            obj = deferred.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
