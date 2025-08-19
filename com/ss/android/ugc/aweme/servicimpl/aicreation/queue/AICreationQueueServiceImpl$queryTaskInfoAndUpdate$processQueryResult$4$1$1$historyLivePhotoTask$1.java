package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GNG;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AICreationQueueTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$historyLivePhotoTask$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {602}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$historyLivePhotoTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ int $scene;
    public final /* synthetic */ Ref.IntRef $successSize;
    public final /* synthetic */ Set<String> $taskIdList;
    public final /* synthetic */ Map<String, AICreationTaskInfo> $taskInfoMap;
    public final /* synthetic */ AICreationQueueTaskResponse $this_apply;
    public final /* synthetic */ boolean $useNew;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$historyLivePhotoTask$1(boolean z, AICreationQueueTaskResponse aICreationQueueTaskResponse, int i, Set<String> set, Map<String, AICreationTaskInfo> map, C0GNG c0gng, Ref.IntRef intRef, Continuation<? super AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$historyLivePhotoTask$1> continuation) {
        super(2, continuation);
        this.$useNew = z;
        this.$this_apply = aICreationQueueTaskResponse;
        this.$scene = i;
        this.$taskIdList = set;
        this.$taskInfoMap = map;
        this.$procedure = c0gng;
        this.$successSize = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$historyLivePhotoTask$1(this.$useNew, this.$this_apply, this.$scene, this.$taskIdList, this.$taskInfoMap, this.$procedure, this.$successSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object result = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(result);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(result);
            if (!this.$useNew) {
                List<AigcProcessTaskInfoResponse> listLJJLIIJ = this.$this_apply.LJJLIIJ();
                if (listLJJLIIJ == null) {
                    listLJJLIIJ = CollectionsKt__CollectionsKt.emptyList();
                }
                AICreationQueueServiceImpl aICreationQueueServiceImpl = AICreationQueueServiceImpl.LIZ;
                int i2 = this.$scene;
                Set<String> set = this.$taskIdList;
                Map<String, AICreationTaskInfo> map = this.$taskInfoMap;
                C0GNG c0gng = this.$procedure;
                this.label = 1;
                aICreationQueueServiceImpl.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1(listLJJLIIJ, cancellableContinuationImpl, map, set, c0gng, i2, null), 3, null);
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        List<AICreationTaskInfo> list = (List) result;
        AICreationQueueServiceImpl.LIZ.updateTaskInfoStatus(list);
        this.$successSize.element += list.size();
        return Unit.INSTANCE;
    }
}
