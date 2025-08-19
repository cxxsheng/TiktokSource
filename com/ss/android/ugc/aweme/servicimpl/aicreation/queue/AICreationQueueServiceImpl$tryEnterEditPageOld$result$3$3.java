package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GFS;
import X.C0GNG;
import X.C0GNS;
import X.C1G59;
import X.C418540GMn;
import X.InterfaceC679930Qey;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3", f = "AICreationQueueServiceImpl.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4}, l = {2771, 2775, 2793, 2800, 2823, 2834}, m = "invokeSuspend", n = {"multiImageList", "aiType", "multiImageList", "aiType", "livePhotoVideoResult", "index$iv", "aiType", "livePhotoVideoResult", "rawMediaList", "aiType", "livePhotoVideoResult", "cover", "index$iv", "index", "livePhotoVideoResult", "cover", "status"}, s = {"L$0", "I$0", "L$0", "I$0", "Z$0", "I$1", "I$0", "Z$0", "L$0", "I$0", "Z$0", "I$1", "I$2", "I$3", "Z$0", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $deleteUnreadRecordList;
    public final /* synthetic */ InterfaceC679930Qey $dialog;
    public final /* synthetic */ AwemeDraft $draftPlaceholder;
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ String $modelId;
    public final /* synthetic */ List<String> $multiImageUrlList;
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ List<String> $rawMediaUrlList;
    public final /* synthetic */ String $resourceUrl;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public final /* synthetic */ long $taskStartTime;
    public final /* synthetic */ AICreationQueueServiceImpl $this_breaking;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3(C0GNG c0gng, AICreationTaskInfo aICreationTaskInfo, AICreationQueueServiceImpl aICreationQueueServiceImpl, String str, List<String> list, List<String> list2, InterfaceC679930Qey interfaceC679930Qey, Ref.ObjectRef<Job> objectRef, String str2, AwemeDraft awemeDraft, boolean z, long j, Continuation<? super AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3> continuation) {
        super(2, continuation);
        this.$procedure = c0gng;
        this.$taskInfo = aICreationTaskInfo;
        this.$this_breaking = aICreationQueueServiceImpl;
        this.$resourceUrl = str;
        this.$multiImageUrlList = list;
        this.$rawMediaUrlList = list2;
        this.$dialog = interfaceC679930Qey;
        this.$job = objectRef;
        this.$modelId = str2;
        this.$draftPlaceholder = awemeDraft;
        this.$deleteUnreadRecordList = z;
        this.$taskStartTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3(this.$procedure, this.$taskInfo, this.$this_breaking, this.$resourceUrl, this.$multiImageUrlList, this.$rawMediaUrlList, this.$dialog, this.$job, this.$modelId, this.$draftPlaceholder, this.$deleteUnreadRecordList, this.$taskStartTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3$6", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3$6, reason: invalid class name */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $deleteUnreadRecordList;
        public final /* synthetic */ InterfaceC679930Qey $dialog;
        public final /* synthetic */ AwemeDraft $draftPlaceholder;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ String $modelId;
        public final /* synthetic */ C0GNG $procedure;
        public final /* synthetic */ AICreationTaskInfo $taskInfo;
        public final /* synthetic */ long $taskStartTime;
        public final /* synthetic */ AICreationQueueServiceImpl $this_breaking;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(InterfaceC679930Qey interfaceC679930Qey, Ref.ObjectRef<Job> objectRef, C0GNG c0gng, AICreationTaskInfo aICreationTaskInfo, AICreationQueueServiceImpl aICreationQueueServiceImpl, String str, AwemeDraft awemeDraft, boolean z, long j, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$dialog = interfaceC679930Qey;
            this.$job = objectRef;
            this.$procedure = c0gng;
            this.$taskInfo = aICreationTaskInfo;
            this.$this_breaking = aICreationQueueServiceImpl;
            this.$modelId = str;
            this.$draftPlaceholder = awemeDraft;
            this.$deleteUnreadRecordList = z;
            this.$taskStartTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$dialog, this.$job, this.$procedure, this.$taskInfo, this.$this_breaking, this.$modelId, this.$draftPlaceholder, this.$deleteUnreadRecordList, this.$taskStartTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            boolean z;
            C0GNS c0gnsAigcPerfMonitorService;
            C0GNS c0gnsAigcPerfMonitorService2;
            String aigcGeneratedMode;
            String strLJIIJ;
            C0GNS c0gnsAigcPerfMonitorService3;
            Effect effect;
            String effectId;
            Effect effect2;
            AICreationEditModel aiCreationEditModel;
            C0GNS c0gnsAigcPerfMonitorService4;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$dialog.dismiss();
                Job job2 = this.$job.element;
                List listListOf = null;
                if (job2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("job");
                    job = null;
                } else {
                    job = job2;
                }
                if (job.isCancelled()) {
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null && (c0gnsAigcPerfMonitorService4 = orNull.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService4.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(285));
                    }
                    return Unit.INSTANCE;
                }
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                List<AIGenerationLivePhotoInfo> list = this.$taskInfo.LJIJJ;
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && validTopActivity != null) {
                    AICreationQueueServiceImpl aICreationQueueServiceImpl = this.$this_breaking;
                    String draftId = this.$taskInfo.getDraftId();
                    List<AIGenerationLivePhotoInfo> list2 = this.$taskInfo.LJIJJ;
                    Intrinsics.checkNotNull(list2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.$taskInfo.getSavePath());
                    this.$this_breaking.getClass();
                    sb.append("image_0.png");
                    if (aICreationQueueServiceImpl.changeToNormalLivePhotoDraftAndOpen(validTopActivity, draftId, list2, StringBuilderCache.release(sb), "click_notice", this.$modelId)) {
                        EditPageSlideEffectMobModel editEffectModel = this.$this_breaking.getEditEffectModel(this.$draftPlaceholder);
                        if (editEffectModel == null || (aiCreationEditModel = editEffectModel.getAiCreationEditModel()) == null || (aigcGeneratedMode = aiCreationEditModel.getAigcGeneratedMode()) == null) {
                            AICreationQueueServiceImpl aICreationQueueServiceImpl2 = this.$this_breaking;
                            AwemeDraft awemeDraft = this.$draftPlaceholder;
                            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                            EditPageSlideEffectMobModel editEffectModel2 = aICreationQueueServiceImpl2.getEditEffectModel(awemeDraft);
                            unifyAIGCEffectConfig.getClass();
                            if (UnifyAIGCEffectConfig.LJIILLIIL(editEffectModel2, null, false, false)) {
                                aigcGeneratedMode = "choose_async";
                            } else {
                                aigcGeneratedMode = "async";
                            }
                        }
                        EditPageSlideEffectMobModel editEffectModel3 = this.$this_breaking.getEditEffectModel(this.$draftPlaceholder);
                        if (editEffectModel3 != null && (effect2 = editEffectModel3.getEffect()) != null) {
                            strLJIIJ = C418540GMn.LJIIJ(effect2);
                        } else {
                            strLJIIJ = null;
                        }
                        EditPageSlideEffectMobModel editEffectModel4 = this.$this_breaking.getEditEffectModel(this.$draftPlaceholder);
                        if (editEffectModel4 != null && (effect = editEffectModel4.getEffect()) != null && (effectId = effect.getEffectId()) != null) {
                            listListOf = CollectionsKt__CollectionsJVMKt.listOf(effectId);
                        }
                        InfiniAIStickerMobExtKt.LJIIL("notification", String.valueOf(listListOf), strLJIIJ, aigcGeneratedMode);
                        C1G59.LJIILJJIL(C0GFS.LIZIZ, "ai_creation_async", "jump to edit, success");
                        InfiniAIStickerMobExtKt.LJIILL(this.$taskInfo.getTaskId(), this.$taskInfo.getAigcType(), this.$taskInfo.getEffectId(), this.$taskInfo.getCreateTime());
                        IExternalService orNull2 = IExternalService.Companion.getOrNull();
                        if (orNull2 != null && (c0gnsAigcPerfMonitorService3 = orNull2.aigcPerfMonitorService()) != null) {
                            c0gnsAigcPerfMonitorService3.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(286));
                        }
                        if (this.$deleteUnreadRecordList && AigcUgcFusionMainConfig.LIZ()) {
                            AICreationQueueServiceImpl aICreationQueueServiceImpl3 = this.$this_breaking;
                            String taskId = this.$taskInfo.getTaskId();
                            aICreationQueueServiceImpl3.getClass();
                            AICreationQueueServiceImpl.LJJIFFI(taskId);
                        }
                        return Unit.INSTANCE;
                    }
                    AICreationQueueMobHelper.LJIIL(this.$taskInfo, this.$taskStartTime, false, 3, Boxing.boxInt(-100015), "task failed, open draft error");
                    IExternalService orNull3 = IExternalService.Companion.getOrNull();
                    if (orNull3 != null && (c0gnsAigcPerfMonitorService2 = orNull3.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService2.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(287));
                    }
                } else {
                    AICreationQueueMobHelper.LJIIL(this.$taskInfo, this.$taskStartTime, false, 3, Boxing.boxInt(-100017), "task failed, download error");
                    IExternalService orNull4 = IExternalService.Companion.getOrNull();
                    if (orNull4 != null && (c0gnsAigcPerfMonitorService = orNull4.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(288));
                    }
                }
                C1G59.LJII(C0GFS.LIZIZ, "ai_creation_async", "jump to edit, failed");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00b3, code lost:
    
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0221, code lost:
    
        r1 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0325 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0335 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03e2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
