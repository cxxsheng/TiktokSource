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
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3", f = "AICreationQueueServiceImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6}, l = {2291, 2302, 2316, 2328, 2346, 2355, 2392, 2415}, m = "invokeSuspend", n = {"mediaList", "multiImageList", "fileName", "aiType", "mediaList", "multiImageList", "fileName", "aiType", "cover", "mediaList", "multiImageList", "fileName", "aiType", "cover", "index$iv", "index", "mediaList", "multiImageList", "fileName", "aiType", "cover", "index$iv", "index", "mediaList", "multiImageList", "fileName", "aiType", "cover", "mediaList", "multiImageList", "fileName", "effect", "fileName", "aiType", "cover", "mediaList", "multiImageList", "fileName", "effect", "aiType", "cover", "result"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "I$0", "Z$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0", "Z$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "I$1"})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3(C0GNG c0gng, AICreationTaskInfo aICreationTaskInfo, AICreationQueueServiceImpl aICreationQueueServiceImpl, String str, List<String> list, List<String> list2, InterfaceC679930Qey interfaceC679930Qey, Ref.ObjectRef<Job> objectRef, AwemeDraft awemeDraft, String str2, boolean z, long j, Continuation<? super AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3> continuation) {
        super(2, continuation);
        this.$procedure = c0gng;
        this.$taskInfo = aICreationTaskInfo;
        this.$this_breaking = aICreationQueueServiceImpl;
        this.$resourceUrl = str;
        this.$rawMediaUrlList = list;
        this.$multiImageUrlList = list2;
        this.$dialog = interfaceC679930Qey;
        this.$job = objectRef;
        this.$draftPlaceholder = awemeDraft;
        this.$modelId = str2;
        this.$deleteUnreadRecordList = z;
        this.$taskStartTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3(this.$procedure, this.$taskInfo, this.$this_breaking, this.$resourceUrl, this.$rawMediaUrlList, this.$multiImageUrlList, this.$dialog, this.$job, this.$draftPlaceholder, this.$modelId, this.$deleteUnreadRecordList, this.$taskStartTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3$6", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3$6, reason: invalid class name */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $aiType;
        public final /* synthetic */ boolean $deleteUnreadRecordList;
        public final /* synthetic */ InterfaceC679930Qey $dialog;
        public final /* synthetic */ AwemeDraft $draft;
        public final /* synthetic */ AwemeDraft $draftPlaceholder;
        public final /* synthetic */ Effect $effect;
        public final /* synthetic */ String $fileName;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ String $modelId;
        public final /* synthetic */ C0GNG $procedure;
        public final /* synthetic */ boolean $result;
        public final /* synthetic */ AICreationTaskInfo $taskInfo;
        public final /* synthetic */ long $taskStartTime;
        public final /* synthetic */ AICreationQueueServiceImpl $this_breaking;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(InterfaceC679930Qey interfaceC679930Qey, Ref.ObjectRef<Job> objectRef, C0GNG c0gng, boolean z, AICreationQueueServiceImpl aICreationQueueServiceImpl, AICreationTaskInfo aICreationTaskInfo, AwemeDraft awemeDraft, String str, int i, Effect effect, String str2, AwemeDraft awemeDraft2, boolean z2, long j, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$dialog = interfaceC679930Qey;
            this.$job = objectRef;
            this.$procedure = c0gng;
            this.$result = z;
            this.$this_breaking = aICreationQueueServiceImpl;
            this.$taskInfo = aICreationTaskInfo;
            this.$draftPlaceholder = awemeDraft;
            this.$fileName = str;
            this.$aiType = i;
            this.$effect = effect;
            this.$modelId = str2;
            this.$draft = awemeDraft2;
            this.$deleteUnreadRecordList = z2;
            this.$taskStartTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$dialog, this.$job, this.$procedure, this.$result, this.$this_breaking, this.$taskInfo, this.$draftPlaceholder, this.$fileName, this.$aiType, this.$effect, this.$modelId, this.$draft, this.$deleteUnreadRecordList, this.$taskStartTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            C0GNS c0gnsAigcPerfMonitorService;
            C0GNS c0gnsAigcPerfMonitorService2;
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ;
            String strLJIIJ;
            C0GNS c0gnsAigcPerfMonitorService3;
            String effectId;
            InfiniProjectData infiniProjectData;
            List<InfiniPackData> packData;
            InfiniPackData infiniPackData;
            InfiniEditEffectData editPageEffectData;
            EditPageSlideEffectMobModel editPageSlideEffectMobModel;
            AICreationEditModel aiCreationEditModel;
            String aigcGeneratedMode;
            String draftDirFilePath;
            InfiniProjectData infiniProjectData2;
            List<InfiniPackData> packData2;
            InfiniPackData infiniPackData2;
            List<InfiniClipOriginalData> originDataList;
            InfiniClipOriginalData infiniClipOriginalData;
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
                        c0gnsAigcPerfMonitorService4.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(269));
                    }
                    return Unit.INSTANCE;
                }
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (this.$result && validTopActivity != null) {
                    AICreationQueueServiceImpl aICreationQueueServiceImpl = this.$this_breaking;
                    AICreationTaskInfo aICreationTaskInfo = this.$taskInfo;
                    String draftId = aICreationTaskInfo.getDraftId();
                    List<String> listListOf2 = this.$taskInfo.LJIIJJI;
                    String str = "";
                    if (listListOf2 == null) {
                        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ2 = this.$draftPlaceholder.LJJLIIIIJ();
                        if (!(infiniProjectDraftDataLJJLIIIIJ2 instanceof InfiniProjectData) || (infiniProjectData2 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ2) == null || (packData2 = infiniProjectData2.getPackData()) == null || (infiniPackData2 = packData2.get(0)) == null || (originDataList = infiniPackData2.getOriginDataList()) == null || (infiniClipOriginalData = originDataList.get(0)) == null || (draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath()) == null) {
                            draftDirFilePath = "";
                        }
                        listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(draftDirFilePath);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.$taskInfo.getSavePath());
                    sb.append(this.$fileName);
                    String strRelease = StringBuilderCache.release(sb);
                    int i = this.$aiType;
                    Effect effect = this.$effect;
                    if (effect == null) {
                        effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                    }
                    if (aICreationQueueServiceImpl.changeToImagesDraftAndOpen(validTopActivity, aICreationTaskInfo, draftId, listListOf2, strRelease, "click_notice", i, effect, this.$modelId)) {
                        AwemeDraft awemeDraft = this.$draft;
                        if (awemeDraft != null) {
                            infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
                        } else {
                            infiniProjectDraftDataLJJLIIIIJ = null;
                        }
                        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = packData.get(0)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (aigcGeneratedMode = aiCreationEditModel.getAigcGeneratedMode()) != null) {
                            str = aigcGeneratedMode;
                        }
                        Effect effect2 = this.$effect;
                        if (effect2 != null) {
                            strLJIIJ = C418540GMn.LJIIJ(effect2);
                        } else {
                            strLJIIJ = null;
                        }
                        Effect effect3 = this.$effect;
                        if (effect3 != null && (effectId = effect3.getEffectId()) != null) {
                            listListOf = CollectionsKt__CollectionsJVMKt.listOf(effectId);
                        }
                        InfiniAIStickerMobExtKt.LJIIL("notification", String.valueOf(listListOf), strLJIIJ, str);
                        IExternalService orNull2 = IExternalService.Companion.getOrNull();
                        if (orNull2 != null && (c0gnsAigcPerfMonitorService3 = orNull2.aigcPerfMonitorService()) != null) {
                            c0gnsAigcPerfMonitorService3.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(270));
                        }
                        C1G59.LJIILJJIL(C0GFS.LIZIZ, "ai_creation_async", "jump to edit, success");
                        InfiniAIStickerMobExtKt.LJIILL(this.$taskInfo.getTaskId(), this.$taskInfo.getAigcType(), this.$taskInfo.getEffectId(), this.$taskInfo.getCreateTime());
                        if (this.$deleteUnreadRecordList && AigcUgcFusionMainConfig.LIZ()) {
                            AICreationQueueServiceImpl aICreationQueueServiceImpl2 = this.$this_breaking;
                            String taskId = this.$taskInfo.getTaskId();
                            aICreationQueueServiceImpl2.getClass();
                            AICreationQueueServiceImpl.LJJIFFI(taskId);
                        }
                        return Unit.INSTANCE;
                    }
                    AICreationQueueMobHelper.LJIIL(this.$taskInfo, this.$taskStartTime, false, 3, Boxing.boxInt(-100015), "task failed, open draft error");
                    IExternalService orNull3 = IExternalService.Companion.getOrNull();
                    if (orNull3 != null && (c0gnsAigcPerfMonitorService2 = orNull3.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService2.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(271));
                    }
                } else {
                    AICreationQueueMobHelper.LJIIL(this.$taskInfo, this.$taskStartTime, false, 3, Boxing.boxInt(-100017), "task failed, download error");
                    IExternalService orNull4 = IExternalService.Companion.getOrNull();
                    if (orNull4 != null && (c0gnsAigcPerfMonitorService = orNull4.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", this.$procedure, null, AFLambdaS362S0000000_9.get$arr$(272));
                    }
                }
                C1G59.LJII(C0GFS.LIZIZ, "ai_creation_async", "jump to edit, failed");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0152, code lost:
    
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0211, code lost:
    
        r5 = r14;
     */
    /* JADX WARN: Path cross not found for [B:22:0x00f2, B:27:0x0126], limit reached: 128 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x043e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x054b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0125 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0317 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03fe  */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean, int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r38) {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
