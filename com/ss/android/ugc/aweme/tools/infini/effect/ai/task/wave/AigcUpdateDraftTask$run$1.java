package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.C0R93;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.AigcUpdateDraftTask$run$1", f = "AigcUpdateDraftTask.kt", i = {0}, l = {76, 93, 99, 110}, m = "invokeSuspend", n = {"queryDataProcessor"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AigcUpdateDraftTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<AIGCResourceMapKey, List<LocalAigcResource>> $downloadResult;
    public final /* synthetic */ String $draftId;
    public final /* synthetic */ C0R93 $nodeCallback;
    public final /* synthetic */ IAICreationQueueService $queueService;
    public final /* synthetic */ AigcProcessTaskInfoResponse $response;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public Object L$0;
    public int label;
    public final /* synthetic */ AigcUpdateDraftTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AigcUpdateDraftTask$run$1(AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>> map, AigcUpdateDraftTask aigcUpdateDraftTask, C0R93 c0r93, AICreationTaskInfo aICreationTaskInfo, IAICreationQueueService iAICreationQueueService, String str, Continuation<? super AigcUpdateDraftTask$run$1> continuation) {
        super(2, continuation);
        this.$response = aigcProcessTaskInfoResponse;
        this.$downloadResult = map;
        this.this$0 = aigcUpdateDraftTask;
        this.$nodeCallback = c0r93;
        this.$taskInfo = aICreationTaskInfo;
        this.$queueService = iAICreationQueueService;
        this.$draftId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcUpdateDraftTask$run$1(this.$response, this.$downloadResult, this.this$0, this.$nodeCallback, this.$taskInfo, this.$queueService, this.$draftId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0139 A[Catch: Exception -> 0x01f1, TryCatch #1 {Exception -> 0x01f1, blocks: (B:41:0x00dc, B:42:0x00df, B:88:0x01de, B:34:0x00b0, B:35:0x00b3, B:47:0x011c, B:48:0x011f, B:50:0x0139, B:55:0x0144, B:57:0x014b, B:59:0x0151, B:12:0x0028, B:74:0x01b7, B:76:0x01bf, B:80:0x01c8, B:85:0x01d3, B:87:0x01da, B:14:0x0031, B:16:0x003f, B:18:0x0047, B:20:0x004f, B:22:0x0057, B:24:0x005f, B:26:0x0067, B:28:0x0076, B:29:0x0084, B:36:0x00b7, B:38:0x00bf, B:43:0x00e3, B:44:0x0101, B:62:0x015d, B:64:0x0165, B:69:0x0177, B:71:0x017d), top: B:95:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bf A[Catch: Exception -> 0x01f1, TryCatch #1 {Exception -> 0x01f1, blocks: (B:41:0x00dc, B:42:0x00df, B:88:0x01de, B:34:0x00b0, B:35:0x00b3, B:47:0x011c, B:48:0x011f, B:50:0x0139, B:55:0x0144, B:57:0x014b, B:59:0x0151, B:12:0x0028, B:74:0x01b7, B:76:0x01bf, B:80:0x01c8, B:85:0x01d3, B:87:0x01da, B:14:0x0031, B:16:0x003f, B:18:0x0047, B:20:0x004f, B:22:0x0057, B:24:0x005f, B:26:0x0067, B:28:0x0076, B:29:0x0084, B:36:0x00b7, B:38:0x00bf, B:43:0x00e3, B:44:0x0101, B:62:0x015d, B:64:0x0165, B:69:0x0177, B:71:0x017d), top: B:95:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d1 A[PHI: r4 r5
      0x01d1: PHI (r4v15 boolean) = (r4v11 boolean), (r4v11 boolean), (r4v11 boolean), (r4v16 boolean) binds: [B:75:0x01bd, B:79:0x01c6, B:81:0x01cd, B:83:0x01d0] A[DONT_GENERATE, DONT_INLINE]
      0x01d1: PHI (r5v21 com.ss.android.ugc.aweme.draft.model.AwemeDraft) = 
      (r5v15 com.ss.android.ugc.aweme.draft.model.AwemeDraft)
      (r5v15 com.ss.android.ugc.aweme.draft.model.AwemeDraft)
      (r5v15 com.ss.android.ugc.aweme.draft.model.AwemeDraft)
      (r5v22 com.ss.android.ugc.aweme.draft.model.AwemeDraft)
     binds: [B:75:0x01bd, B:79:0x01c6, B:81:0x01cd, B:83:0x01d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.AigcUpdateDraftTask$run$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
