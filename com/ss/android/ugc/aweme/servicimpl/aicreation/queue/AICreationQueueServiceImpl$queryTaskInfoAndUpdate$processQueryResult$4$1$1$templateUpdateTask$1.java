package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GF9;
import X.C0GNG;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AICreationQueueTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$templateUpdateTask$1", f = "AICreationQueueServiceImpl.kt", i = {0}, l = {595}, m = "invokeSuspend", n = {"updateDataList"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$templateUpdateTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ Ref.IntRef $successSize;
    public final /* synthetic */ Map<String, AICreationTaskInfo> $taskInfoMap;
    public final /* synthetic */ AICreationQueueTaskResponse $this_apply;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$templateUpdateTask$1(AICreationQueueTaskResponse aICreationQueueTaskResponse, Map<String, AICreationTaskInfo> map, C0GNG c0gng, Ref.IntRef intRef, Continuation<? super AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$templateUpdateTask$1> continuation) {
        super(2, continuation);
        this.$this_apply = aICreationQueueTaskResponse;
        this.$taskInfoMap = map;
        this.$procedure = c0gng;
        this.$successSize = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$templateUpdateTask$1(this.$this_apply, this.$taskInfoMap, this.$procedure, this.$successSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Pair<AICreationTaskInfo, AigcProcessTaskInfoResponse>> listLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                listLIZIZ = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<AigcProcessTaskInfoResponse> listLJJLIIJ = this.$this_apply.LJJLIIJ();
            if (listLJJLIIJ == null) {
                listLJJLIIJ = CollectionsKt__CollectionsKt.emptyList();
            }
            listLIZIZ = C0GF9.LIZIZ(listLJJLIIJ, this.$taskInfoMap, (AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$templateUpdateTask$1$updateDataList$1) new Function1<AICreationTaskInfo, Boolean>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$templateUpdateTask$1$updateDataList$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(AICreationTaskInfo aICreationTaskInfo) {
                    boolean z;
                    AICreationTaskInfo it = aICreationTaskInfo;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.getAigcType() == 7) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            });
            C0GNG c0gng = this.$procedure;
            this.L$0 = listLIZIZ;
            this.label = 1;
            if (C0GF9.LIZ(listLIZIZ, c0gng) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$successSize.element += listLIZIZ.size();
        return Unit.INSTANCE;
    }
}
