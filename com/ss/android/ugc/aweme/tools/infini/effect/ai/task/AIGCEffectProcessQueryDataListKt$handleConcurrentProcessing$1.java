package com.ss.android.ugc.aweme.tools.infini.effect.ai.task;

import X.AbstractC384060Euv;
import X.C0GNG;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1", f = "AIGCEffectProcessQueryDataList.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1 extends SuspendLambda implements Function2<Pair<? extends AigcProcessTaskInfoResponse, ? extends AICreationTaskInfo>, Continuation<? super Flow<? extends AbstractC384060Euv>>, Object> {
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ ConcurrentHashMap<String, Boolean> $processedLocks;
    public final /* synthetic */ String $querySource;
    public final /* synthetic */ int $scene;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1(ConcurrentHashMap<String, Boolean> concurrentHashMap, String str, int i, C0GNG c0gng, Continuation<? super AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1> continuation) {
        super(2, continuation);
        this.$processedLocks = concurrentHashMap;
        this.$querySource = str;
        this.$scene = i;
        this.$procedure = c0gng;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1 aIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1 = new AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1(this.$processedLocks, this.$querySource, this.$scene, this.$procedure, continuation);
        aIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1.L$0 = obj;
        return aIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Pair<? extends AigcProcessTaskInfoResponse, ? extends AICreationTaskInfo> pair, Continuation<? super Flow<? extends AbstractC384060Euv>> continuation) {
        return invoke2((Pair<AigcProcessTaskInfoResponse, AICreationTaskInfo>) pair, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Pair<AigcProcessTaskInfoResponse, AICreationTaskInfo> pair, Continuation<? super Flow<? extends AbstractC384060Euv>> continuation) {
        return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) this.L$0;
            AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) pair.getFirst();
            return FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(this.$processedLocks, (AICreationTaskInfo) pair.getSecond(), aigcProcessTaskInfoResponse, this.$querySource, this.$scene, this.$procedure, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1$1", f = "AIGCEffectProcessQueryDataList.kt", i = {0}, l = {89, 98}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super AbstractC384060Euv>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GNG $procedure;
        public final /* synthetic */ ConcurrentHashMap<String, Boolean> $processedLocks;
        public final /* synthetic */ String $querySource;
        public final /* synthetic */ AigcProcessTaskInfoResponse $response;
        public final /* synthetic */ int $scene;
        public final /* synthetic */ AICreationTaskInfo $taskInfo;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ConcurrentHashMap<String, Boolean> concurrentHashMap, AICreationTaskInfo aICreationTaskInfo, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, String str, int i, C0GNG c0gng, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$processedLocks = concurrentHashMap;
            this.$taskInfo = aICreationTaskInfo;
            this.$response = aigcProcessTaskInfoResponse;
            this.$querySource = str;
            this.$scene = i;
            this.$procedure = c0gng;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$processedLocks, this.$taskInfo, this.$response, this.$querySource, this.$scene, this.$procedure, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super AbstractC384060Euv> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0133 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 316
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCEffectProcessQueryDataListKt$handleConcurrentProcessing$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
