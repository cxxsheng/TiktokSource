package com.ss.android.ugc.aweme.tools.infini.effect.ai.task;

import X.C0GNG;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$downloadAigcEffectResultAndUpdateStatus$2", f = "AIGCEffectProcessQueryDataList.kt", i = {0, 1, 1, 2, 2}, l = {BaseNotice.CREATOR, IMOptSubThreadExperiment.ALL_OPEN, 64}, m = "invokeSuspend", n = {"results", "results", "successResults", "successResults", "failedResults"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class AIGCEffectProcessQueryDataListKt$downloadAigcEffectResultAndUpdateStatus$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends List<? extends AICreationTaskInfo>, ? extends List<? extends Throwable>, ? extends List<? extends String>>>, Object> {
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ String $querySource;
    public final /* synthetic */ List<AigcProcessTaskInfoResponse> $responseList;
    public final /* synthetic */ int $scene;
    public final /* synthetic */ Set<String> $taskIdList;
    public final /* synthetic */ Map<String, AICreationTaskInfo> $taskInfoMap;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectProcessQueryDataListKt$downloadAigcEffectResultAndUpdateStatus$2(List<AigcProcessTaskInfoResponse> list, Map<String, AICreationTaskInfo> map, String str, int i, Set<String> set, C0GNG c0gng, Continuation<? super AIGCEffectProcessQueryDataListKt$downloadAigcEffectResultAndUpdateStatus$2> continuation) {
        super(2, continuation);
        this.$responseList = list;
        this.$taskInfoMap = map;
        this.$querySource = str;
        this.$scene = i;
        this.$taskIdList = set;
        this.$procedure = c0gng;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCEffectProcessQueryDataListKt$downloadAigcEffectResultAndUpdateStatus$2(this.$responseList, this.$taskInfoMap, this.$querySource, this.$scene, this.$taskIdList, this.$procedure, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends List<? extends AICreationTaskInfo>, ? extends List<? extends Throwable>, ? extends List<? extends String>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<? extends List<AICreationTaskInfo>, ? extends List<? extends Throwable>, ? extends List<String>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<? extends List<AICreationTaskInfo>, ? extends List<? extends Throwable>, ? extends List<String>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bf  */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectIgnoredResults$$inlined$filterIsInstance$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectSuccessResults$$inlined$filterIsInstance$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectErrorResults$$inlined$filterIsInstance$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$processValidTasks$$inlined$filter$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r4 = 3
            r6 = 2
            r12 = 0
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 == r3) goto L78
            if (r0 == r6) goto L1f
            if (r0 != r4) goto Lc3
            java.lang.Object r1 = r13.L$1
            java.lang.Object r6 = r13.L$0
            kotlin.ResultKt.throwOnFailure(r14)
        L19:
            kotlin.Triple r0 = new kotlin.Triple
            r0.<init>(r6, r1, r14)
            return r0
        L1f:
            java.lang.Object r6 = r13.L$1
            java.lang.Object r5 = r13.L$0
            kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
            kotlin.ResultKt.throwOnFailure(r14)
            goto La0
        L29:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.concurrent.ConcurrentHashMap r8 = new java.util.concurrent.ConcurrentHashMap
            r8.<init>()
            java.util.List<com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse> r0 = r13.$responseList
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo> r5 = r13.$taskInfoMap
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.asFlow(r0)
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$processValidTasks$1 r0 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$processValidTasks$1
            r0.<init>(r12)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.onEach(r1, r0)
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$processValidTasks$$inlined$filter$1 r1 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$processValidTasks$$inlined$filter$1
            r1.<init>()
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$processValidTasks$$inlined$map$1 r0 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$processValidTasks$$inlined$map$1
            r0.<init>()
            java.lang.String r9 = r13.$querySource
            int r10 = r13.$scene
            X.0GNG r11 = r13.$procedure
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1 r7 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1
            r7.<init>(r8, r9, r10, r11, r12)
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.flatMapMerge(r0, r3, r7)
            r13.L$0 = r5
            r13.label = r3
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectSuccessResults$$inlined$filterIsInstance$1 r0 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectSuccessResults$$inlined$filterIsInstance$1
            r0.<init>()
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectSuccessResults$$inlined$map$1 r1 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectSuccessResults$$inlined$map$1
            r1.<init>()
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.flowOn(r1, r0)
            java.lang.Object r14 = kotlinx.coroutines.flow.FlowKt.toList$default(r0, r12, r13, r3, r12)
            if (r14 != r2) goto L7f
            return r2
        L78:
            java.lang.Object r5 = r13.L$0
            kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
            kotlin.ResultKt.throwOnFailure(r14)
        L7f:
            r13.L$0 = r5
            r13.L$1 = r14
            r13.label = r6
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectErrorResults$$inlined$filterIsInstance$1 r0 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectErrorResults$$inlined$filterIsInstance$1
            r0.<init>()
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectErrorResults$$inlined$map$1 r1 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectErrorResults$$inlined$map$1
            r1.<init>()
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.flowOn(r1, r0)
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.toList$default(r0, r12, r13, r3, r12)
            if (r0 != r2) goto L9e
            return r2
        L9e:
            r6 = r14
            r14 = r0
        La0:
            r13.L$0 = r6
            r13.L$1 = r14
            r13.label = r4
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectIgnoredResults$$inlined$filterIsInstance$1 r0 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectIgnoredResults$$inlined$filterIsInstance$1
            r0.<init>()
            com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectIgnoredResults$$inlined$map$1 r1 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$collectIgnoredResults$$inlined$map$1
            r1.<init>()
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.flowOn(r1, r0)
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.toList$default(r0, r12, r13, r3, r12)
            if (r0 != r2) goto Lbf
            return r2
        Lbf:
            r1 = r14
            r14 = r0
            goto L19
        Lc3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$downloadAigcEffectResultAndUpdateStatus$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
