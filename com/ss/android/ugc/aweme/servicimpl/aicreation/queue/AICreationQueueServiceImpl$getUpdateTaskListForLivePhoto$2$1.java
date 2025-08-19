package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GNG;
import X.C416880GGd;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1", f = "AICreationQueueServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6}, l = {1278, 1358, 1377, 1399, 1411, 1419, 1446}, m = "invokeSuspend", n = {"$this$launch", "resultList", "it", "taskInfo", "mediaList", "supportUnify", "taskStartTime", "$this$launch", "resultList", "taskInfo", "mediaList", "respJson", "supportUnify", "taskStartTime", "result", "$this$launch", "resultList", "taskInfo", "supportUnify", "taskStartTime", "result", "$this$launch", "resultList", "taskInfo", "supportUnify", "taskStartTime", "$this$launch", "resultList", "it", "taskInfo", "supportUnify", "taskStartTime", "$this$launch", "resultList", "taskInfo", "taskStartTime", "$this$launch", "resultList", "taskInfo"}, s = {"L$0", "L$1", "L$6", "L$7", "L$8", "I$1", "J$0", "L$0", "L$1", "L$6", "L$7", "L$8", "I$1", "J$0", "I$2", "L$0", "L$1", "L$6", "I$1", "J$0", "I$2", "L$0", "L$1", "L$6", "I$1", "J$0", "L$0", "L$1", "L$6", "L$7", "I$1", "J$0", "L$0", "L$1", "L$6", "J$0", "L$0", "L$1", "L$6"})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<List<AICreationTaskInfo>> $continuation;
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ List<AigcProcessTaskInfoResponse> $responseList;
    public final /* synthetic */ int $scene;
    public final /* synthetic */ Set<String> $taskIdList;
    public final /* synthetic */ Map<String, AICreationTaskInfo> $taskInfoMap;
    public int I$0;
    public int I$1;
    public int I$2;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1(List<AigcProcessTaskInfoResponse> list, CancellableContinuation<? super List<AICreationTaskInfo>> cancellableContinuation, Map<String, AICreationTaskInfo> map, Set<String> set, C0GNG c0gng, int i, Continuation<? super AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1> continuation) {
        super(2, continuation);
        this.$responseList = list;
        this.$continuation = cancellableContinuation;
        this.$taskInfoMap = map;
        this.$taskIdList = set;
        this.$procedure = c0gng;
        this.$scene = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1 aICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1 = new AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1(this.$responseList, this.$continuation, this.$taskInfoMap, this.$taskIdList, this.$procedure, this.$scene, continuation);
        aICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1.L$0 = obj;
        return aICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02bd, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt.LJIIIIZZ(r3) != true) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02bf, code lost:
    
        r25 = X.C416740GFp.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02c1, code lost:
    
        r15 = new com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadResults$1(kotlinx.coroutines.BuildersKt__Builders_commonKt.async$default(r7, null, null, new com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$1$downloadTask$1(new X.C0GFD(r25, 30000, com.ss.android.ugc.aweme.property.ToolsAigcLoraP2PTimeOutTime.LIZ() * 1000, r15, null, "", null), r1, r5, null), 3, null), null);
        r37.L$0 = r7;
        r37.L$1 = r6;
        r37.L$2 = r8;
        r37.L$3 = r9;
        r37.L$4 = r2;
        r37.L$5 = r10;
        r37.L$6 = r5;
        r37.L$7 = r1;
        r37.L$8 = r22;
        r37.I$0 = r12;
        r37.I$1 = r11;
        r37.J$0 = r13;
        r37.label = 1;
        r4 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(com.ss.android.ugc.aweme.property.ToolsAigcEffectTaskTimeout.LIZ() * 1000, r15, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0331, code lost:
    
        if (r4 != r23) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0333, code lost:
    
        return r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0334, code lost:
    
        r25 = X.C416750GFq.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x078b, code lost:
    
        r24 = com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.LIZ;
        r26 = r1.getDraftId();
        r37.L$0 = r7;
        r37.L$1 = r6;
        r37.L$2 = r8;
        r37.L$3 = r9;
        r37.L$4 = r2;
        r37.L$5 = r10;
        r37.L$6 = r1;
        r37.L$7 = null;
        r37.I$0 = r12;
        r37.I$1 = r11;
        r37.J$0 = r13;
        r37.label = 4;
        r4 = r24.updateDraft(r1, r26, -1, null, null, null, null, null, null, null, null, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x07c7, code lost:
    
        if (r4 != r23) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x07c9, code lost:
    
        return r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0816, code lost:
    
        if (com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig.LIZ() == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0818, code lost:
    
        com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.LIZ.getClass();
        com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl.LIZJ.LJ(X.C416880GGd.LIZIZ(r5), r1.getTaskId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x082a, code lost:
    
        r1.LJIJI = com.ss.android.ugc.aweme.utils.ObjectExtKt.toInt(r5.getInProgressImpl());
        r6.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x002f, code lost:
    
        com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper.LJIIJJI(r1, r12);
        r1.setTaskStatus(-1);
        com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper.LJIIL(r1, r13, false, r12, kotlin.coroutines.jvm.internal.Boxing.boxInt(-100016), "task failed, savePath error");
        r6.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a7, code lost:
    
        if (X.C418540GMn.LJJJJIZL(r3) == true) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x002f, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
    
        r3 = com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LIZ;
        r3 = r1.LJIIL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ad, code lost:
    
        if (r3 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        r3 = r3.getEffectId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b7, code lost:
    
        if (com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LJIILJJIL(r3) != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b9, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ba, code lost:
    
        r13 = java.lang.System.currentTimeMillis();
        r4 = r5.getTaskStatusImpl();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c3, code lost:
    
        if (r4 == 1) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c6, code lost:
    
        if (r4 == 2) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c9, code lost:
    
        if (r4 == 3) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cc, code lost:
    
        if (r4 == 4) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d0, code lost:
    
        if (r4 != 9) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d6, code lost:
    
        if (com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig.LIZ() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d8, code lost:
    
        com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.LIZ.getClass();
        com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl.LIZJ.LJ(X.C416880GGd.LIZIZ(r5), r1.getTaskId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ea, code lost:
    
        LIZ(r1, r5);
        r1.LJFF(2, true);
        r1.setTaskStatus(-1);
        r24 = com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.LIZ;
        r26 = r1.getDraftId();
        r37.L$0 = r7;
        r37.L$1 = r6;
        r37.L$2 = r8;
        r37.L$3 = r9;
        r37.L$4 = r2;
        r37.L$5 = r10;
        r37.L$6 = r1;
        r37.L$7 = null;
        r37.I$0 = r12;
        r37.label = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012e, code lost:
    
        if (r24.updateDraft(r1, r26, -1, null, null, null, null, null, null, null, null, r37) != r23) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0130, code lost:
    
        return r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0131, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013c, code lost:
    
        if (X.C418540GMn.LJJIJLIJ(r3) == r4) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x013e, code lost:
    
        r3 = r1.LJIIL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
    
        if (r3 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0146, code lost:
    
        if (X.C418540GMn.LJJIIJ(r3) != r4) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0152, code lost:
    
        if (X.C418540GMn.LJJJIL(r3) == r4) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        if (r1.LJIIL == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0165, code lost:
    
        if (r1.getAigcType() == 3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0169, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x018b, code lost:
    
        r6.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0190, code lost:
    
        r24 = com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.LIZ;
        r26 = r1.getDraftId();
        r37.L$0 = r7;
        r37.L$1 = r6;
        r37.L$2 = r8;
        r37.L$3 = r9;
        r37.L$4 = r2;
        r37.L$5 = r10;
        r37.L$6 = r5;
        r37.L$7 = r1;
        r37.I$0 = r12;
        r37.I$1 = r11;
        r37.J$0 = r13;
        r37.label = 5;
        r4 = r24.updateDraft(r1, r26, -1, null, null, null, null, null, null, null, null, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cb, code lost:
    
        if (r4 != r23) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01cd, code lost:
    
        return r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0299, code lost:
    
        if (r9.contains(r15) == false) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02a3, code lost:
    
        if (com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1.getSavePath()) == false) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02a5, code lost:
    
        r22 = new java.util.ArrayList<>();
        r3 = X.C418540GMn.LJJL(kotlin.coroutines.jvm.internal.Boxing.boxInt(r1.getAigcType()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02b6, code lost:
    
        if (r3 == null) goto L105;
     */
    /* JADX WARN: Path cross not found for [B:263:0x072e, B:279:0x0784], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:279:0x0784, B:263:0x072e], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:31:0x00a9, B:55:0x0134], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:31:0x00a9, B:73:0x0160], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:31:0x00a9, B:76:0x0169], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:59:0x013e, B:64:0x014a], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:59:0x013e, B:69:0x0155], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:64:0x014a, B:57:0x0138], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:69:0x0155, B:59:0x013e], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:73:0x0160, B:71:0x015c], limit reached: 391 */
    /* JADX WARN: Path cross not found for [B:76:0x0169, B:31:0x00a9], limit reached: 391 */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:259:0x0727 -> B:7:0x002f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:286:0x07f1 -> B:7:0x002f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01f9 -> B:7:0x002f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r38) {
        /*
            Method dump skipped, instructions count: 2144
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final void LIZ(AICreationTaskInfo aICreationTaskInfo, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse) {
        String effectId;
        AigcProcessResponseJson aigcProcessResponseJsonLIZLLL = C416880GGd.LIZLLL(aigcProcessTaskInfoResponse);
        String effectId2 = null;
        if (aigcProcessResponseJsonLIZLLL != null) {
            effectId = aigcProcessResponseJsonLIZLLL.getEffectId();
        } else {
            effectId = null;
        }
        if (StringExtKt.isNotNullOrEmpty(effectId)) {
            if (aigcProcessResponseJsonLIZLLL != null) {
                effectId2 = aigcProcessResponseJsonLIZLLL.getEffectId();
            }
            Intrinsics.checkNotNull(effectId2);
        } else if (StringExtKt.isNotNullOrEmpty(aigcProcessTaskInfoResponse.getUgcEffectIdImpl())) {
            effectId2 = aigcProcessTaskInfoResponse.getUgcEffectIdImpl();
            Intrinsics.checkNotNull(effectId2);
        } else if (StringExtKt.isNotNullOrEmpty(aigcProcessTaskInfoResponse.getEffectIdImpl())) {
            effectId2 = aigcProcessTaskInfoResponse.getEffectIdImpl();
            Intrinsics.checkNotNull(effectId2);
        } else {
            effectId2 = aICreationTaskInfo.getEffectId();
        }
        aICreationTaskInfo.LJ(effectId2);
    }
}
