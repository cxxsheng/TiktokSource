package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GFB;
import X.C0GFD;
import X.C0GFI;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {1276}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<AIGCResourceMapKey, ? extends List<? extends LocalAigcResource>>>, Object> {
    public final /* synthetic */ C0GFD $commonConfig;
    public final /* synthetic */ AigcProcessTaskInfoResponse $it;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1(C0GFD c0gfd, AICreationTaskInfo aICreationTaskInfo, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, Continuation<? super AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1> continuation) {
        super(2, continuation);
        this.$commonConfig = c0gfd;
        this.$taskInfo = aICreationTaskInfo;
        this.$it = aigcProcessTaskInfoResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1 aICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1 = new AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1(this.$commonConfig, this.$taskInfo, this.$it, continuation);
        aICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1.L$0 = obj;
        return aICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C0GFI c0gfiLIZ = C2268221DjV.LIZ().LJJJI().LIZ();
            C0GFD c0gfd = this.$commonConfig;
            C0GFB c0gfb = new C0GFB(this.$taskInfo.getSavePath());
            Map<String, List<AigcResource>> resourceMapImpl = this.$it.getResourceMapImpl();
            if (resourceMapImpl == null) {
                resourceMapImpl = MapsKt__MapsKt.emptyMap();
            }
            this.label = 1;
            obj = c0gfiLIZ.LJII(coroutineScope, c0gfd, c0gfb, resourceMapImpl, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
