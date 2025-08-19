package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GFS;
import X.C0GGK;
import X.C0GHU;
import X.C0GJ3;
import X.C0GJI;
import X.C1G59;
import X.C2268221DjV;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt;
import com.ss.android.ugc.aweme.aicreation.ProcessType;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EffectMsgData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateDraft$2$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {1501}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$updateDraft$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcInfoModel $aigcInfoModel;
    public final /* synthetic */ CancellableContinuation<AwemeDraft> $continuation;
    public final /* synthetic */ C0GJ3 $dataProcessor;
    public final /* synthetic */ String $draftId;
    public final /* synthetic */ List<String> $mediaList;
    public final /* synthetic */ String $savePath;
    public final /* synthetic */ int $status;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public final /* synthetic */ Long $waitingTime;
    public final /* synthetic */ String $waitingTimeTip;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AICreationQueueServiceImpl$updateDraft$2$1(String str, int i, AICreationTaskInfo aICreationTaskInfo, AigcInfoModel aigcInfoModel, C0GJ3 c0gj3, String str2, Long l, String str3, List<String> list, CancellableContinuation<? super AwemeDraft> cancellableContinuation, Continuation<? super AICreationQueueServiceImpl$updateDraft$2$1> continuation) {
        super(2, continuation);
        this.$draftId = str;
        this.$status = i;
        this.$taskInfo = aICreationTaskInfo;
        this.$aigcInfoModel = aigcInfoModel;
        this.$dataProcessor = c0gj3;
        this.$savePath = str2;
        this.$waitingTime = l;
        this.$waitingTimeTip = str3;
        this.$mediaList = list;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$updateDraft$2$1(this.$draftId, this.$status, this.$taskInfo, this.$aigcInfoModel, this.$dataProcessor, this.$savePath, this.$waitingTime, this.$waitingTimeTip, this.$mediaList, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo962updateDraft0E7RQCE;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objMo962updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            final String str = this.$draftId;
            DraftSaveFrom draftSaveFrom = DraftSaveFrom.AI_CREATION_QUEUE;
            final int i2 = this.$status;
            final AICreationTaskInfo aICreationTaskInfo = this.$taskInfo;
            final AigcInfoModel aigcInfoModel = this.$aigcInfoModel;
            final C0GJ3 c0gj3 = this.$dataProcessor;
            final String str2 = this.$savePath;
            final Long l = this.$waitingTime;
            final String str3 = this.$waitingTimeTip;
            final List<String> list = this.$mediaList;
            SaveRequest saveRequestSave = SaveRequestKt.save(draftSaveFrom, new Function1<SaveRequest, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateDraft$2$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SaveRequest saveRequest) {
                    SaveRequest save = saveRequest;
                    Intrinsics.checkNotNullParameter(save, "$this$save");
                    save.setNotify(true);
                    save.setOnPreSave(new C03651(i2, aICreationTaskInfo, aigcInfoModel, c0gj3, str2, str, l, str3, list, null));
                    return Unit.INSTANCE;
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateDraft$2$1$1$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {1683}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateDraft$2$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C03651 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ AigcInfoModel $aigcInfoModel;
                    public final /* synthetic */ C0GJ3 $dataProcessor;
                    public final /* synthetic */ String $draftId;
                    public final /* synthetic */ List<String> $mediaList;
                    public final /* synthetic */ String $savePath;
                    public final /* synthetic */ int $status;
                    public final /* synthetic */ AICreationTaskInfo $taskInfo;
                    public final /* synthetic */ Long $waitingTime;
                    public final /* synthetic */ String $waitingTimeTip;
                    public /* synthetic */ Object L$0;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03651(int i, AICreationTaskInfo aICreationTaskInfo, AigcInfoModel aigcInfoModel, C0GJ3 c0gj3, String str, String str2, Long l, String str3, List<String> list, Continuation<? super C03651> continuation) {
                        super(2, continuation);
                        this.$status = i;
                        this.$taskInfo = aICreationTaskInfo;
                        this.$aigcInfoModel = aigcInfoModel;
                        this.$dataProcessor = c0gj3;
                        this.$savePath = str;
                        this.$draftId = str2;
                        this.$waitingTime = l;
                        this.$waitingTimeTip = str3;
                        this.$mediaList = list;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C03651 c03651 = new C03651(this.$status, this.$taskInfo, this.$aigcInfoModel, this.$dataProcessor, this.$savePath, this.$draftId, this.$waitingTime, this.$waitingTimeTip, this.$mediaList, continuation);
                        c03651.L$0 = obj;
                        return c03651;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        InfiniProjectData infiniProjectData;
                        List<InfiniPackData> packData;
                        InfiniPackData infiniPackData;
                        String coverUrl;
                        CoverImgModel coverImgModel;
                        AigcLoraCoverImgModel aigcLoraCoverImgModel;
                        InfiniProjectData infiniProjectData2;
                        List<InfiniPackData> packData2;
                        InfiniPackData infiniPackData2;
                        String coverUrl2;
                        CoverImgModel coverImgModel2;
                        AigcLoraCoverImgModel aigcLoraCoverImgModel2;
                        Boolean boolBoxBoolean;
                        InfiniProjectData infiniProjectData3;
                        List<InfiniPackData> packData3;
                        InfiniPackData infiniPackData3;
                        InfiniEditEffectData editPageEffectData;
                        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
                        ProcessType processType;
                        InfiniProjectData infiniProjectData4;
                        List<InfiniPackData> packData4;
                        InfiniPackData infiniPackData4;
                        String coverUrl3;
                        String coverUrl4;
                        AICreationEditModel aiCreationEditModel;
                        InfiniProjectData infiniProjectData5;
                        List<InfiniPackData> packData5;
                        InfiniPackData infiniPackData5;
                        InfiniProjectData infiniProjectData6;
                        List<InfiniPackData> packData6;
                        InfiniPackData infiniPackData6;
                        InfiniProjectData infiniProjectData7;
                        List<InfiniPackData> packData7;
                        InfiniPackData infiniPackData7;
                        InfiniProjectData infiniProjectData8;
                        AigcLivePhotoInfo aILivePhotoInfo;
                        InfiniProjectData infiniProjectData9;
                        List<AigcMedia> asyncGeneratedResult;
                        SaveLocalMedias saveLocalMedias;
                        String strLJFF;
                        AIGCUgcFusionToolsData fusionToolsData;
                        AIGCUgcFusionToolsData fusionToolsData2;
                        AIGCUgcFusionToolsData fusionToolsData3;
                        CoverImgModel coverImgModel3;
                        AigcLoraCoverImgModel aigcLoraCoverImgModel3;
                        InfiniProjectData infiniProjectData10;
                        List<InfiniPackData> packData8;
                        InfiniPackData infiniPackData8;
                        Object next;
                        String path;
                        Object next2;
                        String path2;
                        InfiniProjectData infiniProjectData11;
                        InfiniProjectData infiniProjectData12;
                        AigcLivePhotoInfo aILivePhotoInfo2;
                        InfiniProjectData infiniProjectData13;
                        InfiniProjectData infiniProjectData14;
                        AigcInfoModel aIGCInfoModel;
                        InfiniProjectData infiniProjectData15;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
                            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
                            if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData3 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData3 = infiniProjectData3.getPackData()) != null && (infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData3)) != null && (editPageEffectData = infiniPackData3.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                                AigcInfoModel aigcInfoModel = this.$aigcInfoModel;
                                C0GJ3 c0gj3 = this.$dataProcessor;
                                int i2 = this.$status;
                                String str = this.$savePath;
                                AICreationTaskInfo aICreationTaskInfo = this.$taskInfo;
                                String str2 = this.$draftId;
                                Long l = this.$waitingTime;
                                String str3 = this.$waitingTimeTip;
                                List<String> list = this.$mediaList;
                                if (aigcInfoModel != null) {
                                    InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ2 = awemeDraft.LJJLIIIIJ();
                                    if ((infiniProjectDraftDataLJJLIIIIJ2 instanceof InfiniProjectData) && (infiniProjectData15 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ2) != null) {
                                        infiniProjectData15.setAIGCLivePhotoInfo(new ALambdaS893S0100000_9(aigcInfoModel, 456));
                                    }
                                    InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ3 = awemeDraft.LJJLIIIIJ();
                                    if ((infiniProjectDraftDataLJJLIIIIJ3 instanceof InfiniProjectData) && (infiniProjectData14 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ3) != null && (aIGCInfoModel = infiniProjectData14.getAIGCInfoModel()) != null) {
                                        aIGCInfoModel.setAigcAsyncTemplateInfo(aigcInfoModel.getAigcAsyncTemplateInfo());
                                    }
                                }
                                if (c0gj3 != null) {
                                    processType = c0gj3.processType();
                                } else {
                                    processType = null;
                                }
                                if (processType == ProcessType.MULTI_MODE) {
                                    Effect effectLJIIIIZZ = c0gj3.LJIIIIZZ();
                                    if (effectLJIIIIZZ != null) {
                                        editPageSlideEffectMobModel.setCustomizedPropId(effectLJIIIIZZ.getEffect_id());
                                        editPageSlideEffectMobModel.setEffect(effectLJIIIIZZ);
                                        AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
                                        if (aiCreationEditModel2 != null) {
                                            aiCreationEditModel2.setBackupEffect(effectLJIIIIZZ);
                                        }
                                    }
                                    AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
                                    if (aiCreationEditModel3 != null) {
                                        AICreationQueueInfo aiCreationQueueInfo = aiCreationEditModel3.getAiCreationQueueInfo();
                                        if (aiCreationQueueInfo != null) {
                                            C0GFS c0gfs = C0GFS.LIZIZ;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("update draft ");
                                            sb.append(str2);
                                            sb.append(':');
                                            sb.append(i2);
                                            C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
                                            aiCreationQueueInfo.setTaskId(aICreationTaskInfo.getTaskId());
                                            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ4 = awemeDraft.LJJLIIIIJ();
                                            if ((infiniProjectDraftDataLJJLIIIIJ4 instanceof InfiniProjectData) && (infiniProjectData12 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ4) != null && (aILivePhotoInfo2 = infiniProjectData12.getAILivePhotoInfo()) != null && aILivePhotoInfo2.taskIsRunning()) {
                                                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ5 = awemeDraft.LJJLIIIIJ();
                                                if ((infiniProjectDraftDataLJJLIIIIJ5 instanceof InfiniProjectData) && (infiniProjectData13 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ5) != null) {
                                                    infiniProjectData13.setAIGCLivePhotoInfo(new ALambdaS24S0001000_9(i2, 3));
                                                }
                                            }
                                            aiCreationQueueInfo.setStatus(i2);
                                            aiCreationQueueInfo.setMediaType(c0gj3.getMediaType().getValue());
                                            if (l != null) {
                                                l.longValue();
                                                aiCreationQueueInfo.setWaitingTime(l.longValue());
                                            }
                                            aiCreationQueueInfo.setWaitingTimeTip(str3);
                                        }
                                        if (i2 == 3 || i2 == 4) {
                                            aiCreationEditModel3.setAigcGenerateResourceType(C0GHU.LIZIZ(c0gj3.getMediaType(), false).getValue());
                                            AICreationQueueInfo aiCreationQueueInfo2 = aiCreationEditModel3.getAiCreationQueueInfo();
                                            if (aiCreationQueueInfo2 != null) {
                                                aiCreationQueueInfo2.setAsyncGeneratedResult(c0gj3.LJIIJJI());
                                            }
                                            if (c0gj3.getMediaType().getValue() == AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto.getValue()) {
                                                List<AigcMedia> listLJIIJJI = c0gj3.LJIIJJI();
                                                String strLIZIZ = c0gj3.LIZIZ();
                                                List<String> listLJIILIIL = c0gj3.LJIILIIL();
                                                Iterator<T> it = listLJIIJJI.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        if (Intrinsics.areEqual(((AigcMedia) next).getType(), "image")) {
                                                            break;
                                                        }
                                                    } else {
                                                        next = null;
                                                        break;
                                                    }
                                                }
                                                AigcMedia aigcMedia = (AigcMedia) next;
                                                if (aigcMedia != null) {
                                                    path = aigcMedia.getPath();
                                                } else {
                                                    path = null;
                                                }
                                                Iterator<T> it2 = listLJIIJJI.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        next2 = it2.next();
                                                        if (Intrinsics.areEqual(((AigcMedia) next2).getType(), UGCMonitor.TYPE_VIDEO)) {
                                                            break;
                                                        }
                                                    } else {
                                                        next2 = null;
                                                        break;
                                                    }
                                                }
                                                AigcMedia aigcMedia2 = (AigcMedia) next2;
                                                if (aigcMedia2 != null) {
                                                    path2 = aigcMedia2.getPath();
                                                } else {
                                                    path2 = null;
                                                }
                                                AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo = new AIGenerationLivePhotoInfo(path, path2, (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIILIIL), strLIZIZ, c0gj3.LJIIJ());
                                                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ6 = awemeDraft.LJJLIIIIJ();
                                                if ((infiniProjectDraftDataLJJLIIIIJ6 instanceof InfiniProjectData) && (infiniProjectData11 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ6) != null) {
                                                    infiniProjectData11.setAIGCLivePhotoInfo(new ALambdaS89S0400000_9(aIGenerationLivePhotoInfo, editPageSlideEffectMobModel, aICreationTaskInfo, c0gj3, 8));
                                                }
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("asyncGeneratedResult ");
                                            AICreationQueueInfo aiCreationQueueInfo3 = aiCreationEditModel3.getAiCreationQueueInfo();
                                            if (aiCreationQueueInfo3 != null) {
                                                asyncGeneratedResult = aiCreationQueueInfo3.getAsyncGeneratedResult();
                                            } else {
                                                asyncGeneratedResult = null;
                                            }
                                            sb2.append(asyncGeneratedResult);
                                            StringBuilderCache.release(sb2);
                                            AICreationQueueInfo aiCreationQueueInfo4 = aiCreationEditModel3.getAiCreationQueueInfo();
                                            if (aiCreationQueueInfo4 != null) {
                                                aiCreationQueueInfo4.setMediaType(c0gj3.getMediaType().getValue());
                                            }
                                            aiCreationEditModel3.setStaticFirstFramePath(c0gj3.LIZLLL());
                                            aiCreationEditModel3.setRawMediaList(c0gj3.LJIILIIL());
                                            AIGCUgcFusionToolsData fusionToolsData4 = aiCreationEditModel3.getFusionToolsData();
                                            if (fusionToolsData4 != null) {
                                                fusionToolsData4.setSaveLocalMedias(c0gj3.LJIIJ());
                                            }
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("saveLocalMedias:");
                                            AIGCUgcFusionToolsData fusionToolsData5 = aiCreationEditModel3.getFusionToolsData();
                                            if (fusionToolsData5 != null) {
                                                saveLocalMedias = fusionToolsData5.getSaveLocalMedias();
                                            } else {
                                                saveLocalMedias = null;
                                            }
                                            sb3.append(saveLocalMedias);
                                            StringBuilderCache.release(sb3);
                                            aiCreationEditModel3.setCoverPath(c0gj3.LIZIZ());
                                            String strLIZIZ2 = c0gj3.LIZIZ();
                                            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ7 = awemeDraft.LJJLIIIIJ();
                                            if ((infiniProjectDraftDataLJJLIIIIJ7 instanceof InfiniProjectData) && (infiniProjectData10 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ7) != null && (packData8 = infiniProjectData10.getPackData()) != null && (infiniPackData8 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData8)) != null) {
                                                infiniPackData8.setCoverUrl(strLIZIZ2);
                                            }
                                            PublishModel publishModelLJLJLJ = awemeDraft.LJLJLJ();
                                            if (publishModelLJLJLJ != null) {
                                                publishModelLJLJLJ.setCoverImagePath(strLIZIZ2);
                                            }
                                            PublishModel publishModelLJLJLJ2 = awemeDraft.LJLJLJ();
                                            if (publishModelLJLJLJ2 != null && (coverImgModel3 = publishModelLJLJLJ2.getCoverImgModel()) != null && (aigcLoraCoverImgModel3 = coverImgModel3.getAigcLoraCoverImgModel()) != null) {
                                                aigcLoraCoverImgModel3.setAigcResultImg(strLIZIZ2);
                                            }
                                            aiCreationEditModel3.setEffectExtra(c0gj3.LJII());
                                            EffectMsgData effectMsgData = aiCreationEditModel3.getEffectMsgData();
                                            if (effectMsgData != null && effectMsgData.getNeedOutPut()) {
                                                aiCreationEditModel3.setAipOutput(c0gj3.LJIIIZ());
                                            }
                                            if ((aiCreationEditModel3.getPublishModePicPath() == null || !FileUtils.LIZJ(aiCreationEditModel3.getPublishModePicPath())) && (strLJFF = c0gj3.LJFF()) != null && FileUtils.LIZJ(strLJFF)) {
                                                aiCreationEditModel3.setPublishModePicPath(strLJFF);
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("updateDraft: ");
                                                sb4.append(strLJFF);
                                                StringBuilderCache.release(sb4);
                                                Boxing.boxInt(0);
                                            }
                                            Effect effectLIZ = c0gj3.LIZ();
                                            if (effectLIZ != null && (fusionToolsData3 = aiCreationEditModel3.getFusionToolsData()) != null) {
                                                C0GJI.LIZIZ(fusionToolsData3, effectLIZ);
                                            }
                                            List<UGCFusionPostProcessResource> listLJ = c0gj3.LJ();
                                            if (listLJ != null && (fusionToolsData2 = aiCreationEditModel3.getFusionToolsData()) != null) {
                                                fusionToolsData2.setPostProcessResources(listLJ);
                                            }
                                            UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabelLIZJ = c0gj3.LIZJ();
                                            if (uGCFusionResultAlgorithmLabelLIZJ != null && (fusionToolsData = aiCreationEditModel3.getFusionToolsData()) != null) {
                                                fusionToolsData.setResultAlgorithmLabel(uGCFusionResultAlgorithmLabelLIZJ);
                                            }
                                            boolean zLJIIL = c0gj3.LJIIL();
                                            AIGCUgcFusionToolsData fusionToolsData6 = aiCreationEditModel3.getFusionToolsData();
                                            if (fusionToolsData6 != null) {
                                                fusionToolsData6.setNeedRequestMultiSlotTemplate(Boxing.boxBoolean(zLJIIL));
                                            }
                                        }
                                    }
                                } else {
                                    if ((i2 == 3 || i2 == 4) && StringExtKt.isNotNullOrEmpty(str)) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(str);
                                        sb5.append("image_0.png");
                                        if (FileUtils.LIZJ(StringBuilderCache.release(sb5))) {
                                            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ8 = awemeDraft.LJJLIIIIJ();
                                            if ((infiniProjectDraftDataLJJLIIIIJ8 instanceof InfiniProjectData) && (infiniProjectData7 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ8) != null && (packData7 = infiniProjectData7.getPackData()) != null && (infiniPackData7 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData7)) != null) {
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append(str);
                                                sb6.append("image_0.png");
                                                infiniPackData7.setCoverUrl(StringBuilderCache.release(sb6));
                                            }
                                        } else {
                                            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ9 = awemeDraft.LJJLIIIIJ();
                                            if ((infiniProjectDraftDataLJJLIIIIJ9 instanceof InfiniProjectData) && (infiniProjectData4 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ9) != null && (packData4 = infiniProjectData4.getPackData()) != null && (infiniPackData4 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData4)) != null) {
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append(str);
                                                sb7.append("reI.png");
                                                infiniPackData4.setCoverUrl(StringBuilderCache.release(sb7));
                                            }
                                        }
                                        C0GFS c0gfs2 = C0GFS.LIZIZ;
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("set cover: ");
                                        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ10 = awemeDraft.LJJLIIIIJ();
                                        if ((infiniProjectDraftDataLJJLIIIIJ10 instanceof InfiniProjectData) && (infiniProjectData6 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ10) != null && (packData6 = infiniProjectData6.getPackData()) != null && (infiniPackData6 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData6)) != null) {
                                            coverUrl3 = infiniPackData6.getCoverUrl();
                                        } else {
                                            coverUrl3 = null;
                                        }
                                        sb8.append(coverUrl3);
                                        C1G59.LJII(c0gfs2, "ai_creation_async", StringBuilderCache.release(sb8));
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("set cover：");
                                        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ11 = awemeDraft.LJJLIIIIJ();
                                        if ((infiniProjectDraftDataLJJLIIIIJ11 instanceof InfiniProjectData) && (infiniProjectData5 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ11) != null && (packData5 = infiniProjectData5.getPackData()) != null && (infiniPackData5 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData5)) != null) {
                                            coverUrl4 = infiniPackData5.getCoverUrl();
                                        } else {
                                            coverUrl4 = null;
                                        }
                                        sb9.append(coverUrl4);
                                        StringBuilderCache.release(sb9);
                                        if (AigcUgcFusionMainConfig.LIZ() && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
                                            aiCreationEditModel.setAigcGenerateResourceType(C0GHU.LIZIZ(aICreationTaskInfo.getMediaType(), false).getValue());
                                        }
                                    }
                                    AICreationEditModel aiCreationEditModel4 = editPageSlideEffectMobModel.getAiCreationEditModel();
                                    if (aiCreationEditModel4 != null) {
                                        AICreationQueueInfo aiCreationQueueInfo5 = aiCreationEditModel4.getAiCreationQueueInfo();
                                        if (aiCreationQueueInfo5 != null) {
                                            C0GFS c0gfs3 = C0GFS.LIZIZ;
                                            StringBuilder sb10 = StringBuilderCache.get();
                                            sb10.append("update draft ");
                                            sb10.append(str2);
                                            sb10.append(':');
                                            sb10.append(i2);
                                            C1G59.LJII(c0gfs3, "ai_creation_async", StringBuilderCache.release(sb10));
                                            aiCreationQueueInfo5.setTaskId(aICreationTaskInfo.getTaskId());
                                            aiCreationQueueInfo5.setStatus(i2);
                                            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ12 = awemeDraft.LJJLIIIIJ();
                                            if ((infiniProjectDraftDataLJJLIIIIJ12 instanceof InfiniProjectData) && (infiniProjectData8 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ12) != null && (aILivePhotoInfo = infiniProjectData8.getAILivePhotoInfo()) != null && aILivePhotoInfo.taskIsRunning()) {
                                                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ13 = awemeDraft.LJJLIIIIJ();
                                                if ((infiniProjectDraftDataLJJLIIIIJ13 instanceof InfiniProjectData) && (infiniProjectData9 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ13) != null) {
                                                    infiniProjectData9.setAIGCLivePhotoInfo(new ALambdaS63S0201000_9(i2, editPageSlideEffectMobModel, aICreationTaskInfo, 4));
                                                }
                                            }
                                            if (l != null) {
                                                aiCreationQueueInfo5.setWaitingTime(l.longValue());
                                                aiCreationQueueInfo5.setWaitingTimeTip(str3);
                                            }
                                            aiCreationQueueInfo5.setImageUrl(list);
                                            aiCreationQueueInfo5.setMediaType(aICreationTaskInfo.getMediaType().getValue());
                                            if (!AigcUgcFusionMainConfig.LIZ()) {
                                                aiCreationEditModel4.setAigcGenerateResourceType(C0GHU.LIZIZ(aICreationTaskInfo.getMediaType(), false).getValue());
                                            }
                                        }
                                        if (list != null && !list.isEmpty() && StringExtKt.isNotNullOrEmpty(str)) {
                                            aiCreationEditModel4.setRawMediaList(list);
                                        }
                                        List<String> list2 = aICreationTaskInfo.LJIIJ;
                                        if (list2 != null && !list2.isEmpty()) {
                                            aiCreationEditModel4.setRawMediaList(aICreationTaskInfo.LJIIJ);
                                        }
                                        if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.LJIILL)) {
                                            aiCreationEditModel4.setEffectExtra(aICreationTaskInfo.LJIILL);
                                        }
                                        List<AIGenerationLivePhotoInfo> list3 = aICreationTaskInfo.LJIJJ;
                                        if (list3 != null && !list3.isEmpty()) {
                                            aiCreationEditModel4.setAigcGenerateLivePhotoList(aICreationTaskInfo.LJIJJ);
                                        }
                                    }
                                }
                            }
                            int i3 = this.$status;
                            if (i3 == 3 || i3 == 4) {
                                if (AICreationCancelInProgressTask.LIZIZ()) {
                                    if (this.$status != -1) {
                                        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ14 = awemeDraft.LJJLIIIIJ();
                                        if ((infiniProjectDraftDataLJJLIIIIJ14 instanceof InfiniProjectData) && (infiniProjectData2 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ14) != null && (packData2 = infiniProjectData2.getPackData()) != null && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData2)) != null && (coverUrl2 = infiniPackData2.getCoverUrl()) != null) {
                                            PublishModel publishModelLJLJLJ3 = awemeDraft.LJLJLJ();
                                            if (publishModelLJLJLJ3 != null) {
                                                publishModelLJLJLJ3.setCoverImagePath(coverUrl2);
                                            }
                                            PublishModel publishModelLJLJLJ4 = awemeDraft.LJLJLJ();
                                            if (publishModelLJLJLJ4 != null && (coverImgModel2 = publishModelLJLJLJ4.getCoverImgModel()) != null && (aigcLoraCoverImgModel2 = coverImgModel2.getAigcLoraCoverImgModel()) != null) {
                                                aigcLoraCoverImgModel2.setAigcResultImg(coverUrl2);
                                            }
                                        }
                                    }
                                } else {
                                    InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ15 = awemeDraft.LJJLIIIIJ();
                                    if ((infiniProjectDraftDataLJJLIIIIJ15 instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ15) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (coverUrl = infiniPackData.getCoverUrl()) != null) {
                                        PublishModel publishModelLJLJLJ5 = awemeDraft.LJLJLJ();
                                        if (publishModelLJLJLJ5 != null) {
                                            publishModelLJLJLJ5.setCoverImagePath(coverUrl);
                                        }
                                        PublishModel publishModelLJLJLJ6 = awemeDraft.LJLJLJ();
                                        if (publishModelLJLJLJ6 != null && (coverImgModel = publishModelLJLJLJ6.getCoverImgModel()) != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                                            aigcLoraCoverImgModel.setAigcResultImg(coverUrl);
                                        }
                                    }
                                }
                            }
                            if (AIGCRetryConfig.LIZ()) {
                                AICreationQueueServiceImpl.LIZ.getClass();
                                AICreationTaskInfo aICreationTaskInfo2 = this.$taskInfo;
                                this.label = 1;
                                if (aICreationTaskInfo2.getTaskStatus() != -1 && aICreationTaskInfo2.getTaskStatus() != 1) {
                                    boolBoxBoolean = Boxing.boxBoolean(false);
                                } else {
                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                }
                                if (boolBoxBoolean == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            });
            this.label = 1;
            objMo962updateDraft0E7RQCE = draftSaveService.mo962updateDraft0E7RQCE(str, saveRequestSave, this);
            if (objMo962updateDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AICreationTaskInfo aICreationTaskInfo2 = this.$taskInfo;
        int i3 = this.$status;
        String str4 = this.$draftId;
        CancellableContinuation<AwemeDraft> cancellableContinuation = this.$continuation;
        if (Result.m1873isSuccessimpl(objMo962updateDraft0E7RQCE)) {
            String taskId = aICreationTaskInfo2.getTaskId();
            int aITypeScene = IAICreationQueueServiceKt.getAITypeScene(Boxing.boxInt(aICreationTaskInfo2.getAigcType()));
            obj2 = objMo962updateDraft0E7RQCE;
            AICreationQueueStateHandlerKt.LIZLLL(aICreationTaskInfo2.getCreateTime(), true, taskId, aICreationTaskInfo2.getEffectId(), aITypeScene, Boxing.boxInt(aICreationTaskInfo2.getMediaType().getValue()), null, i3, null, null);
            C0GFS c0gfs = C0GFS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update draft async image ");
            sb.append(str4);
            sb.append(" success, taskStatus: ");
            sb.append(i3);
            C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(objMo962updateDraft0E7RQCE);
            cancellableContinuation.resumeWith(objMo962updateDraft0E7RQCE);
        } else {
            obj2 = objMo962updateDraft0E7RQCE;
        }
        AICreationTaskInfo aICreationTaskInfo3 = this.$taskInfo;
        int i4 = this.$status;
        String str5 = this.$draftId;
        CancellableContinuation<AwemeDraft> cancellableContinuation2 = this.$continuation;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj2);
        if (thM1869exceptionOrNullimpl != null) {
            String taskId2 = aICreationTaskInfo3.getTaskId();
            int aITypeScene2 = IAICreationQueueServiceKt.getAITypeScene(Boxing.boxInt(aICreationTaskInfo3.getAigcType()));
            String effectId = aICreationTaskInfo3.getEffectId();
            long createTime = aICreationTaskInfo3.getCreateTime();
            int value = aICreationTaskInfo3.getMediaType().getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update to normal draft, async image error: ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            AICreationQueueStateHandlerKt.LIZLLL(createTime, false, taskId2, effectId, aITypeScene2, Boxing.boxInt(value), StringBuilderCache.release(sb2), i4, Boxing.boxInt(-100009), null);
            C0GFS c0gfs2 = C0GFS.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("update draft ");
            sb3.append(str5);
            sb3.append(" failed, error: ");
            sb3.append(thM1869exceptionOrNullimpl.getMessage());
            sb3.append(" taskStatus: ");
            sb3.append(i4);
            C1G59.LJII(c0gfs2, "ai_creation_async", StringBuilderCache.release(sb3));
            Result.m1866constructorimpl(null);
            cancellableContinuation2.resumeWith(null);
        }
        return Unit.INSTANCE;
    }
}
