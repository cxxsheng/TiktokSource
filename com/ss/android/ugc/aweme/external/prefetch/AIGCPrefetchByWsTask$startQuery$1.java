package com.ss.android.ugc.aweme.external.prefetch;

import X.C417650GJc;
import android.content.Context;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.external.prefetch.AIGCPrefetchByWsTask$startQuery$1", f = "AIGCPrefetchByWsTask.kt", i = {1, 1, 2, 2}, l = {104, 128, 146}, m = "invokeSuspend", n = {"procedure", "startTime", "procedure", "startTime"}, s = {"L$0", "J$0", "L$0", "J$0"})
/* loaded from: classes2.dex */
public final class AIGCPrefetchByWsTask$startQuery$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IAICreationQueueService $aiCreationQueueService;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C417650GJc $prefetchConfig;
    public final /* synthetic */ String $taskId;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ AIGCPrefetchByWsTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCPrefetchByWsTask$startQuery$1(C417650GJc c417650GJc, String str, IAICreationQueueService iAICreationQueueService, AIGCPrefetchByWsTask aIGCPrefetchByWsTask, Context context, Continuation<? super AIGCPrefetchByWsTask$startQuery$1> continuation) {
        super(2, continuation);
        this.$prefetchConfig = c417650GJc;
        this.$taskId = str;
        this.$aiCreationQueueService = iAICreationQueueService;
        this.this$0 = aIGCPrefetchByWsTask;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCPrefetchByWsTask$startQuery$1(this.$prefetchConfig, this.$taskId, this.$aiCreationQueueService, this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x021a -> B:8:0x001f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.prefetch.AIGCPrefetchByWsTask$startQuery$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
