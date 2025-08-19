package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GNG;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AICreationQueueTaskResponse;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1", f = "AICreationQueueServiceImpl.kt", i = {0, 0, 0, 1, 1}, l = {585, 618, 620, 640}, m = "invokeSuspend", n = {"$this$launch", "successSize", "error", "successSize", "error"}, s = {"L$0", "L$8", "L$9", "L$3", "L$4"})
/* loaded from: classes54.dex */
public final class AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Integer, String, Unit> $onFailed;
    public final /* synthetic */ Function0<Unit> $onSuccess;
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ String $querySource;
    public final /* synthetic */ int $scene;
    public final /* synthetic */ Set<String> $taskIdList;
    public final /* synthetic */ Map<String, AICreationTaskInfo> $taskInfoMap;
    public final /* synthetic */ AICreationQueueTaskResponse $this_apply;
    public final /* synthetic */ boolean $useNew;
    public int I$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1(AICreationQueueTaskResponse aICreationQueueTaskResponse, int i, Set<String> set, Map<String, AICreationTaskInfo> map, C0GNG c0gng, boolean z, String str, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2, Continuation<? super AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1> continuation) {
        super(2, continuation);
        this.$this_apply = aICreationQueueTaskResponse;
        this.$scene = i;
        this.$taskIdList = set;
        this.$taskInfoMap = map;
        this.$procedure = c0gng;
        this.$useNew = z;
        this.$querySource = str;
        this.$onSuccess = function0;
        this.$onFailed = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1 aICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1 = new AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1(this.$this_apply, this.$scene, this.$taskIdList, this.$taskInfoMap, this.$procedure, this.$useNew, this.$querySource, this.$onSuccess, this.$onFailed, continuation);
        aICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1.L$0 = obj;
        return aICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014b A[Catch: all -> 0x023d, TryCatch #0 {all -> 0x023d, blocks: (B:64:0x022e, B:65:0x0231, B:68:0x0239, B:66:0x0234, B:67:0x0237, B:57:0x01ec, B:58:0x01ef, B:36:0x0126, B:37:0x0129, B:38:0x0139, B:40:0x013f, B:46:0x014b, B:50:0x0173, B:54:0x019e, B:14:0x0083, B:16:0x0087, B:18:0x0091, B:20:0x009b, B:22:0x00ab, B:28:0x00b7, B:30:0x00bd, B:31:0x00c1, B:33:0x0120, B:61:0x021d), top: B:85:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x021c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
