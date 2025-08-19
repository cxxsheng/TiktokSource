package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GNG;
import X.C0GNS;
import X.C0TQ4;
import X.C417680GJf;
import X.InterfaceC679930Qey;
import android.content.Context;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.port.in.common.AigcQuerySource;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2", f = "AICreationQueueServiceImpl.kt", i = {}, l = {2092, 2108}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ boolean $deleteUnreadRecordList;
    public final /* synthetic */ InterfaceC679930Qey $dialog;
    public final /* synthetic */ Ref.ObjectRef<AwemeDraft> $draft;
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public final /* synthetic */ long $taskStartTime;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2(AICreationTaskInfo aICreationTaskInfo, C0GNG c0gng, InterfaceC679930Qey interfaceC679930Qey, Ref.ObjectRef<Job> objectRef, Ref.ObjectRef<AwemeDraft> objectRef2, Context context, boolean z, long j, Continuation<? super AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2> continuation) {
        super(2, continuation);
        this.$taskInfo = aICreationTaskInfo;
        this.$procedure = c0gng;
        this.$dialog = interfaceC679930Qey;
        this.$job = objectRef;
        this.$draft = objectRef2;
        this.$context = context;
        this.$deleteUnreadRecordList = z;
        this.$taskStartTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2(this.$taskInfo, this.$procedure, this.$dialog, this.$job, this.$draft, this.$context, this.$deleteUnreadRecordList, this.$taskStartTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(orThrow);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orThrow);
        } else {
            ResultKt.throwOnFailure(orThrow);
            AICreationTaskInfo aICreationTaskInfo = this.$taskInfo;
            C0GNG c0gng = this.$procedure;
            this.L$0 = aICreationTaskInfo;
            this.L$1 = c0gng;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            AICreationQueueServiceImpl.LIZ.queryTask(AigcQuerySource.NOTICE.getValue(), CollectionsKt__CollectionsJVMKt.listOf(aICreationTaskInfo.getTaskId()), 3, true, true, c0gng, new Function1<Map<String, ? extends AICreationTaskInfo>, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2$result$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends AICreationTaskInfo> map) {
                    Map<String, ? extends AICreationTaskInfo> it = map;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Continuation<Boolean> continuation = safeContinuation;
                    Boolean bool = Boolean.TRUE;
                    Result.m1866constructorimpl(bool);
                    continuation.resumeWith(bool);
                    return Unit.INSTANCE;
                }
            }, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2$result$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Continuation<Boolean> continuation = safeContinuation;
                    Boolean bool = Boolean.FALSE;
                    Result.m1866constructorimpl(bool);
                    continuation.resumeWith(bool);
                    return Unit.INSTANCE;
                }
            });
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        boolean zBooleanValue = ((Boolean) orThrow).booleanValue();
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$dialog, this.$job, this.$procedure, zBooleanValue, this.$draft, this.$taskInfo, this.$context, this.$deleteUnreadRecordList, this.$taskStartTime, null);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ boolean $deleteUnreadRecordList;
        public final /* synthetic */ InterfaceC679930Qey $dialog;
        public final /* synthetic */ Ref.ObjectRef<AwemeDraft> $draft;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ C0GNG $procedure;
        public final /* synthetic */ boolean $result;
        public final /* synthetic */ AICreationTaskInfo $taskInfo;
        public final /* synthetic */ long $taskStartTime;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC679930Qey interfaceC679930Qey, Ref.ObjectRef<Job> objectRef, C0GNG c0gng, boolean z, Ref.ObjectRef<AwemeDraft> objectRef2, AICreationTaskInfo aICreationTaskInfo, Context context, boolean z2, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dialog = interfaceC679930Qey;
            this.$job = objectRef;
            this.$procedure = c0gng;
            this.$result = z;
            this.$draft = objectRef2;
            this.$taskInfo = aICreationTaskInfo;
            this.$context = context;
            this.$deleteUnreadRecordList = z2;
            this.$taskStartTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dialog, this.$job, this.$procedure, this.$result, this.$draft, this.$taskInfo, this.$context, this.$deleteUnreadRecordList, this.$taskStartTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            C0GNS c0gnsAigcPerfMonitorService;
            C0GNS c0gnsAigcPerfMonitorService2;
            C0GNS c0gnsAigcPerfMonitorService3;
            C417680GJf c417680GJfLIZJ;
            boolean z;
            IAVDraftService iAVDraftServiceDraftService;
            IDraftQueryService queryService;
            C0GNS c0gnsAigcPerfMonitorService4;
            C0GNS c0gnsAigcPerfMonitorService5;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$dialog.dismiss();
                Job job2 = this.$job.element;
                T tQueryDraft = 0;
                tQueryDraft = 0;
                tQueryDraft = 0;
                if (job2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("job");
                    job = null;
                } else {
                    job = job2;
                }
                if (job.isCancelled()) {
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null && (c0gnsAigcPerfMonitorService5 = orNull.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService5.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(296));
                    }
                    return Unit.INSTANCE;
                }
                if (this.$result) {
                    IExternalService.Companion companion = IExternalService.Companion;
                    IExternalService orNull2 = companion.getOrNull();
                    if (orNull2 != null && (c0gnsAigcPerfMonitorService4 = orNull2.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService4.stepConcurrentStartAndReport("tools_aigc_core_ai_post_process_all", "query_draft", this.$procedure, null, null);
                    }
                    Ref.ObjectRef<AwemeDraft> objectRef = this.$draft;
                    IExternalService orNull3 = companion.getOrNull();
                    if (orNull3 != null && (iAVDraftServiceDraftService = orNull3.draftService()) != null && (queryService = iAVDraftServiceDraftService.getQueryService()) != null) {
                        tQueryDraft = queryService.queryDraft(this.$taskInfo.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(297)));
                    }
                    objectRef.element = tQueryDraft;
                    C0GNG c0gng = this.$procedure;
                    if (c0gng != null) {
                        c0gng.LJII(this.$draft.element);
                    }
                    C0GNG c0gng2 = this.$procedure;
                    if (c0gng2 != null && (c417680GJfLIZJ = c0gng2.LIZJ()) != null) {
                        if (this.$draft.element != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c417680GJfLIZJ.LIZJ = z;
                    }
                    IExternalService orNull4 = companion.getOrNull();
                    if (orNull4 != null && (c0gnsAigcPerfMonitorService3 = orNull4.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService3.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_draft", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(298));
                    }
                    Ref.ObjectRef<AwemeDraft> objectRef2 = this.$draft;
                    if (objectRef2.element == null) {
                        IExternalService orNull5 = companion.getOrNull();
                        if (orNull5 != null && (c0gnsAigcPerfMonitorService2 = orNull5.aigcPerfMonitorService()) != null) {
                            c0gnsAigcPerfMonitorService2.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(299));
                        }
                        return Unit.INSTANCE;
                    }
                    AICreationQueueServiceImpl.LJJII(this.$procedure, objectRef2);
                    AICreationTaskInfo aICreationTaskInfo = this.$taskInfo;
                    InfiniAIStickerMobExtKt.LJIILL(aICreationTaskInfo.getTaskId(), aICreationTaskInfo.getAigcType(), aICreationTaskInfo.getEffectId(), aICreationTaskInfo.getCreateTime());
                    C0TQ4 c0tq4 = C0TQ4.LIZ;
                    Context context = this.$context;
                    AwemeDraft awemeDraft = this.$draft.element;
                    Intrinsics.checkNotNull(awemeDraft);
                    c0tq4.LIZIZ(context, awemeDraft, new DraftLoadFrom(18, true), null, null);
                    if (this.$deleteUnreadRecordList && AigcUgcFusionMainConfig.LIZ()) {
                        AICreationQueueServiceImpl aICreationQueueServiceImpl = AICreationQueueServiceImpl.LIZ;
                        String taskId = this.$taskInfo.getTaskId();
                        aICreationQueueServiceImpl.getClass();
                        AICreationQueueServiceImpl.LJJIFFI(taskId);
                    }
                } else {
                    AICreationTaskInfo aICreationTaskInfo2 = this.$taskInfo;
                    long j = this.$taskStartTime;
                    C0GNG c0gng3 = this.$procedure;
                    AICreationQueueServiceImpl aICreationQueueServiceImpl2 = AICreationQueueServiceImpl.LIZ;
                    AICreationQueueMobHelper.LJIIL(aICreationTaskInfo2, j, false, 3, -100015, "task failed, open draft error");
                    IExternalService orNull6 = IExternalService.Companion.getOrNull();
                    if (orNull6 != null && (c0gnsAigcPerfMonitorService = orNull6.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng3, null, AFLambdaS362S0000000_9.get$arr$(294));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
