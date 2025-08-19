package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import O.O;
import X.C01O9;
import X.C0GD1;
import X.C0GE0;
import X.C0GF6;
import X.C0GFA;
import X.C0GFS;
import X.C0GGK;
import X.C0GIE;
import X.C0GIS;
import X.C0GIT;
import X.C0GJ3;
import X.C0GNG;
import X.C0GNS;
import X.C0GO5;
import X.C0TQ4;
import X.C0XNL;
import X.C1748690vUu;
import X.C1776250wDM;
import X.C1883160yzn;
import X.C1G59;
import X.C2247101CqX;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416440GEl;
import X.C416870GGc;
import X.C416990GGo;
import X.C417680GJf;
import X.C417750GJm;
import X.C417920GKd;
import X.C418540GMn;
import X.C422670Gb0;
import X.C699860RQn;
import X.C702620RaT;
import X.C754690TcG;
import X.InterfaceC417670GJe;
import X.InterfaceC679930Qey;
import Y.AConsumerS97S0100000_9;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AICreationInnerPushKickPolicy;
import com.ss.android.ugc.aweme.aicreation.AICreationNoticeBannerInfo;
import com.ss.android.ugc.aweme.aicreation.AICreationQueryTaskShowInnerPushSwitch;
import com.ss.android.ugc.aweme.aicreation.AICreationQueuePrefetchInNonMultiMode;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aicreation.utils.AILivePhotoWatermarkUtils;
import com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCommonEffectId;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionUseServerMarkPoint;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.LoraPortraitCallback;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AICreationQueueTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.AICreationCheckEffectExtraInSchema;
import com.ss.android.ugc.aweme.property.AICreationFixLoraPostProcessImage;
import com.ss.android.ugc.aweme.property.AICreationQueuePushText;
import com.ss.android.ugc.aweme.property.AiEnableDeleteUnusedKeva;
import com.ss.android.ugc.aweme.property.AigcLoraBannerSupportMsgEffect;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.property.PortraitFinishJumpInspiration;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueRequestApi;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AigcTemplateServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit.AIGCSubmitTaskManager;
import com.ss.android.ugc.aweme.setting.UGCLoraLivePhotoImageDuration;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.LimitedSizeMap;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.ShootModel;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS0S3600000_9;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS6S2300000_9;
import kotlin.jvm.internal.ALambdaS85S0201000_37;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl implements IAICreationQueueService {
    public static final AICreationQueueServiceImpl LIZ = new AICreationQueueServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(512));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(509));

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final C0GIT getCoverOverlayManager() {
        return AIGCCoverOverLayManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final InterfaceC417670GJe getPushManager() {
        return AIGCPushManagerImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final C0GIE getRetryController() {
        return AIGCRetryControllerImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final C0GIS getSubmitTaskManager() {
        return AIGCSubmitTaskManager.LIZ;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$3", f = "AICreationQueueServiceImpl.kt", i = {2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {3175, 3181, 3228, 3230, 3240, 3249, 3279}, m = "invokeSuspend", n = {"effect", "creationId", "savePath", "taskInfo", "mediaType", "originFileName", "enableMultiMode", "aiType", "effect", "creationId", "savePath", "taskInfo", "mediaType", "originFileName", "enableMultiMode", "aiType", "effect", "creationId", "savePath", "taskInfo", "mediaType", "originFileName", "downloadResult", "enableMultiMode", "aiType", "effect", "creationId", "savePath", "taskInfo", "mediaType", "originFileName", "downloadResult", "challenge", "enableMultiMode", "aiType"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1"})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $actionType;
        public final /* synthetic */ String $aiCreatePage;
        public final /* synthetic */ String $aigcCreateWay;
        public final /* synthetic */ String $aigcType;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ String $conversationId;
        public final /* synthetic */ String $coverUrl;
        public final /* synthetic */ boolean $deleteUnreadRecordList;
        public final /* synthetic */ InterfaceC679930Qey $dialog;
        public final /* synthetic */ String $effectId;
        public final /* synthetic */ String $enterFrom;
        public final /* synthetic */ Map<String, String> $extra;
        public final /* synthetic */ boolean $fromIM;
        public final /* synthetic */ String $imageUrl;
        public final /* synthetic */ boolean $isMultiMode;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ List<String> $mediaUrlList;
        public final /* synthetic */ String $modelId;
        public final /* synthetic */ List<String> $multiImageUrlList;
        public final /* synthetic */ String $originUrl;
        public final /* synthetic */ C0GNG $procedure;
        public final /* synthetic */ String $shootEnterFrom;
        public final /* synthetic */ String $shootWay;
        public final /* synthetic */ String $startActivityName;
        public final /* synthetic */ long $startTime;
        public final /* synthetic */ Integer $status;
        public final /* synthetic */ String $taskId;
        public final /* synthetic */ boolean $useModelList;
        public final /* synthetic */ String $videoUrl;
        public int I$0;
        public int I$1;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, String str2, C0GNG c0gng, boolean z, String str3, String str4, List<String> list, List<String> list2, String str5, String str6, int i, String str7, boolean z2, InterfaceC679930Qey interfaceC679930Qey, Ref.ObjectRef<Job> objectRef, Context context, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, Map<String, String> map, boolean z3, boolean z4, long j, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$effectId = str;
            this.$aigcType = str2;
            this.$procedure = c0gng;
            this.$isMultiMode = z;
            this.$taskId = str3;
            this.$videoUrl = str4;
            this.$mediaUrlList = list;
            this.$multiImageUrlList = list2;
            this.$coverUrl = str5;
            this.$imageUrl = str6;
            this.$actionType = i;
            this.$originUrl = str7;
            this.$fromIM = z2;
            this.$dialog = interfaceC679930Qey;
            this.$job = objectRef;
            this.$context = context;
            this.$startActivityName = str8;
            this.$conversationId = str9;
            this.$aigcCreateWay = str10;
            this.$aiCreatePage = str11;
            this.$shootWay = str12;
            this.$enterFrom = str13;
            this.$shootEnterFrom = str14;
            this.$status = num;
            this.$modelId = str15;
            this.$extra = map;
            this.$useModelList = z3;
            this.$deleteUnreadRecordList = z4;
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$effectId, this.$aigcType, this.$procedure, this.$isMultiMode, this.$taskId, this.$videoUrl, this.$mediaUrlList, this.$multiImageUrlList, this.$coverUrl, this.$imageUrl, this.$actionType, this.$originUrl, this.$fromIM, this.$dialog, this.$job, this.$context, this.$startActivityName, this.$conversationId, this.$aigcCreateWay, this.$aiCreatePage, this.$shootWay, this.$enterFrom, this.$shootEnterFrom, this.$status, this.$modelId, this.$extra, this.$useModelList, this.$deleteUnreadRecordList, this.$startTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$3$6", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$3$6, reason: invalid class name */
        public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ String $aiCreatePage;
            public final /* synthetic */ int $aiType;
            public final /* synthetic */ String $aigcCreateWay;
            public final /* synthetic */ String $aigcType;
            public final /* synthetic */ List<AVChallenge> $challenge;
            public final /* synthetic */ Context $context;
            public final /* synthetic */ String $conversationId;
            public final /* synthetic */ String $creationId;
            public final /* synthetic */ boolean $deleteUnreadRecordList;
            public final /* synthetic */ InterfaceC679930Qey $dialog;
            public final /* synthetic */ LocalAigcProcessResponse $downloadResult;
            public final /* synthetic */ Effect $effect;
            public final /* synthetic */ String $effectId;
            public final /* synthetic */ boolean $enableMultiMode;
            public final /* synthetic */ String $enterFrom;
            public final /* synthetic */ Map<String, String> $extra;
            public final /* synthetic */ boolean $fromIM;
            public final /* synthetic */ Ref.ObjectRef<Job> $job;
            public final /* synthetic */ AiProfileModelResponse $loraModel;
            public final /* synthetic */ Ref.ObjectRef<AiGenerationTaskMediaEnum> $mediaType;
            public final /* synthetic */ String $modelId;
            public final /* synthetic */ String $originFileName;
            public final /* synthetic */ C0GNG $procedure;
            public final /* synthetic */ String $savePath;
            public final /* synthetic */ String $shootEnterFrom;
            public final /* synthetic */ String $shootWay;
            public final /* synthetic */ String $startActivityName;
            public final /* synthetic */ long $startTime;
            public final /* synthetic */ Integer $status;
            public final /* synthetic */ String $taskId;
            public final /* synthetic */ AICreationTaskInfo $taskInfo;
            public final /* synthetic */ boolean $useModelList;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass6(InterfaceC679930Qey interfaceC679930Qey, Ref.ObjectRef<Job> objectRef, C0GNG c0gng, LocalAigcProcessResponse localAigcProcessResponse, Context context, boolean z, String str, String str2, String str3, Effect effect, String str4, Ref.ObjectRef<AiGenerationTaskMediaEnum> objectRef2, int i, List<? extends AVChallenge> list, String str5, String str6, String str7, String str8, String str9, String str10, AiProfileModelResponse aiProfileModelResponse, String str11, String str12, String str13, Integer num, String str14, Map<String, String> map, boolean z2, boolean z3, boolean z4, AICreationTaskInfo aICreationTaskInfo, long j, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.$dialog = interfaceC679930Qey;
                this.$job = objectRef;
                this.$procedure = c0gng;
                this.$downloadResult = localAigcProcessResponse;
                this.$context = context;
                this.$fromIM = z;
                this.$startActivityName = str;
                this.$creationId = str2;
                this.$effectId = str3;
                this.$effect = effect;
                this.$aigcType = str4;
                this.$mediaType = objectRef2;
                this.$aiType = i;
                this.$challenge = list;
                this.$savePath = str5;
                this.$originFileName = str6;
                this.$conversationId = str7;
                this.$taskId = str8;
                this.$aigcCreateWay = str9;
                this.$aiCreatePage = str10;
                this.$loraModel = aiProfileModelResponse;
                this.$shootWay = str11;
                this.$enterFrom = str12;
                this.$shootEnterFrom = str13;
                this.$status = num;
                this.$modelId = str14;
                this.$extra = map;
                this.$enableMultiMode = z2;
                this.$useModelList = z3;
                this.$deleteUnreadRecordList = z4;
                this.$taskInfo = aICreationTaskInfo;
                this.$startTime = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass6(this.$dialog, this.$job, this.$procedure, this.$downloadResult, this.$context, this.$fromIM, this.$startActivityName, this.$creationId, this.$effectId, this.$effect, this.$aigcType, this.$mediaType, this.$aiType, this.$challenge, this.$savePath, this.$originFileName, this.$conversationId, this.$taskId, this.$aigcCreateWay, this.$aiCreatePage, this.$loraModel, this.$shootWay, this.$enterFrom, this.$shootEnterFrom, this.$status, this.$modelId, this.$extra, this.$enableMultiMode, this.$useModelList, this.$deleteUnreadRecordList, this.$taskInfo, this.$startTime, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:110:0x0362  */
            /* JADX WARN: Removed duplicated region for block: B:151:0x0460  */
            /* JADX WARN: Removed duplicated region for block: B:169:0x04ad  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x04f1  */
            /* JADX WARN: Removed duplicated region for block: B:186:0x04f6  */
            /* JADX WARN: Removed duplicated region for block: B:210:0x0582  */
            /* JADX WARN: Removed duplicated region for block: B:219:0x05b7  */
            /* JADX WARN: Removed duplicated region for block: B:234:0x05f5  */
            /* JADX WARN: Removed duplicated region for block: B:238:0x05ff  */
            /* JADX WARN: Removed duplicated region for block: B:246:0x0616 A[PHI: r9 r81
              0x0616: PHI (r9v3 boolean) = (r9v26 boolean), (r9v27 boolean) binds: [B:459:0x0c5c, B:245:0x0615] A[DONT_GENERATE, DONT_INLINE]
              0x0616: PHI (r81v1 boolean) = (r81v6 boolean), (r81v7 boolean) binds: [B:459:0x0c5c, B:245:0x0615] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:251:0x0622  */
            /* JADX WARN: Removed duplicated region for block: B:253:0x0628  */
            /* JADX WARN: Removed duplicated region for block: B:286:0x0756  */
            /* JADX WARN: Removed duplicated region for block: B:291:0x07a8  */
            /* JADX WARN: Removed duplicated region for block: B:305:0x0803  */
            /* JADX WARN: Removed duplicated region for block: B:312:0x0818  */
            /* JADX WARN: Removed duplicated region for block: B:319:0x0839  */
            /* JADX WARN: Removed duplicated region for block: B:323:0x0851  */
            /* JADX WARN: Removed duplicated region for block: B:326:0x085a  */
            /* JADX WARN: Removed duplicated region for block: B:330:0x086b  */
            /* JADX WARN: Removed duplicated region for block: B:333:0x0880 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:336:0x0888  */
            /* JADX WARN: Removed duplicated region for block: B:341:0x08aa  */
            /* JADX WARN: Removed duplicated region for block: B:344:0x08b9  */
            /* JADX WARN: Removed duplicated region for block: B:347:0x08ca  */
            /* JADX WARN: Removed duplicated region for block: B:365:0x0933  */
            /* JADX WARN: Removed duplicated region for block: B:366:0x0936  */
            /* JADX WARN: Removed duplicated region for block: B:367:0x0938  */
            /* JADX WARN: Removed duplicated region for block: B:415:0x0a6f  */
            /* JADX WARN: Removed duplicated region for block: B:456:0x0c56  */
            /* JADX WARN: Removed duplicated region for block: B:457:0x0c59  */
            /* JADX WARN: Removed duplicated region for block: B:461:0x0c60 A[PHI: r81
              0x0c60: PHI (r81v5 boolean) = (r81v1 boolean), (r81v1 boolean), (r81v6 boolean) binds: [B:247:0x061a, B:248:0x061c, B:459:0x0c5c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:462:0x0c64  */
            /* JADX WARN: Removed duplicated region for block: B:466:0x0c6f  */
            /* JADX WARN: Removed duplicated region for block: B:99:0x0325  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r90) {
                /*
                    Method dump skipped, instructions count: 3195
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.AnonymousClass3.AnonymousClass6.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$3$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$3$1, reason: invalid class name */
        /* loaded from: classes45.dex */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ InterfaceC679930Qey $dialog;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InterfaceC679930Qey interfaceC679930Qey, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$dialog = interfaceC679930Qey;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$dialog, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$dialog.dismiss();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:110:0x02ea  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x0373  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x03f8  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x0410  */
        /* JADX WARN: Removed duplicated region for block: B:144:0x045b  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x045e  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x0493  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x04b7 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:154:0x04b8  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x04c0  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x04f7  */
        /* JADX WARN: Removed duplicated region for block: B:164:0x051a  */
        /* JADX WARN: Removed duplicated region for block: B:167:0x0527  */
        /* JADX WARN: Removed duplicated region for block: B:169:0x052d  */
        /* JADX WARN: Removed duplicated region for block: B:171:0x0533  */
        /* JADX WARN: Removed duplicated region for block: B:175:0x054c  */
        /* JADX WARN: Removed duplicated region for block: B:183:0x05f1  */
        /* JADX WARN: Removed duplicated region for block: B:186:0x065a A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:187:0x065b  */
        /* JADX WARN: Removed duplicated region for block: B:188:0x065e  */
        /* JADX WARN: Removed duplicated region for block: B:189:0x0661  */
        /* JADX WARN: Removed duplicated region for block: B:190:0x0664  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0141  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x01ba  */
        /* JADX WARN: Type inference failed for: r11v57, types: [T] */
        /* JADX WARN: Type inference failed for: r11v78 */
        /* JADX WARN: Type inference failed for: r11v79 */
        /* JADX WARN: Type inference failed for: r2v20, types: [T, com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum] */
        /* JADX WARN: Type inference failed for: r33v3, types: [X.0GNS] */
        /* JADX WARN: Type inference failed for: r37v3, types: [java.lang.Long] */
        /* JADX WARN: Type inference failed for: r38v3, types: [kotlin.jvm.functions.Function1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r57) {
            /*
                Method dump skipped, instructions count: 1668
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static String LJIIJJI() {
        if (AICreationFixLoraPostProcessImage.LIZ()) {
            return "image_1.png";
        }
        return "image_0.png";
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final AICreationTaskInfo getAICreationTaskInfo(String str) {
        if (str == null) {
            return null;
        }
        return AICreationQueueKeva.LIZ(str);
    }

    public static Pair LJIIJ(boolean z) {
        String str;
        String str2 = "image_0.png";
        if (z) {
            str = "image_0.png";
        } else {
            str = "reI.png";
        }
        if (AICreationFixLoraPostProcessImage.LIZ()) {
            str2 = "image_1.png";
        }
        return new Pair(str, str2);
    }

    public static String LJIIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("image_");
        if (AICreationFixLoraPostProcessImage.LIZ()) {
            i++;
        }
        sb.append(i);
        sb.append(".png");
        return StringBuilderCache.release(sb);
    }

    public static String LJIILJJIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aiLora");
        sb.append(i);
        sb.append(".jpg");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean hasPublishFinish(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (draft.LJLJLLL() == 41) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean isPrePublishDraft(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (draft.LJLJLLL() == 51) {
            return true;
        }
        return false;
    }

    public static boolean LJIILLIIL(AICreationTaskInfo aICreationTaskInfo) {
        Intrinsics.checkNotNullParameter(aICreationTaskInfo, "<this>");
        if (!((Boolean) AICreationCheckEffectExtraInSchema.LIZ.getValue()).booleanValue()) {
            return true;
        }
        String str = aICreationTaskInfo.LJIILL;
        if (str == null || str.length() == 0) {
            return false;
        }
        return LJIIZILJ(str);
    }

    public static boolean LJIIZILJ(String str) {
        try {
            return StringExtKt.isNotNullOrEmpty(new JSONObject(str).optString("image_list"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl", "isEffectExtraValid", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C416440GEl.LIZIZ, "isEffectExtraValid", e);
            return false;
        }
    }

    public static void LJJIFFI(String str) {
        if (!AigcUgcFusionUseServerMarkPoint.LIZ()) {
            C2268221DjV.LIZ().LJIIIZ().LJIIIIZZ(CollectionsKt__CollectionsJVMKt.listOf(str));
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationQueueServiceImpl$reportAIRecordViewed$1(str, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final AICreationEditModel getAICreationModel(AwemeDraft awemeDraft) {
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        if (awemeDraft != null) {
            infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        } else {
            infiniProjectDraftDataLJJLIIIIJ = null;
        }
        if (!(infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) || (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) == null || (packData = infiniProjectData.getPackData()) == null || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null) {
            return null;
        }
        return editPageSlideEffectMobModel.getAiCreationEditModel();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final AICreationTaskInfo getAICreationTaskInfoByDraftId(String draftId) {
        Object next;
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Iterator it = AICreationQueueKeva.LIZIZ(null).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AICreationTaskInfo) next).getDraftId(), draftId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) next;
        if (aICreationTaskInfo == null) {
            return null;
        }
        return aICreationTaskInfo;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final AigcInfoModel getAIGCModelInfo(AwemeDraft awemeDraft) {
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        if (awemeDraft != null) {
            infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        } else {
            infiniProjectDraftDataLJJLIIIIJ = null;
        }
        if (!(infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) || (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) == null || (packData = infiniProjectData.getPackData()) == null || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null) {
            return null;
        }
        return editPageEffectData.getAigcInfoModel();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final EditPageSlideEffectMobModel getEditEffectModel(AwemeDraft awemeDraft) {
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        if (awemeDraft != null) {
            infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        } else {
            infiniProjectDraftDataLJJLIIIIJ = null;
        }
        if (!(infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) || (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) == null || (packData = infiniProjectData.getPackData()) == null || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null) {
            return null;
        }
        return editPageEffectData.getEditPageSlideEffectMobModel();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterPortraitManagePage$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterPortraitManagePage$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2433621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ Ref.BooleanRef $jobCancelled;
        public final /* synthetic */ String $modelId;
        public final /* synthetic */ String $taskId;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433621(Context context, Ref.BooleanRef booleanRef, Ref.ObjectRef<Job> objectRef, String str, String str2, Continuation<? super C2433621> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$jobCancelled = booleanRef;
            this.$job = objectRef;
            this.$modelId = str;
            this.$taskId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2433621 c2433621 = new C2433621(this.$context, this.$jobCancelled, this.$job, this.$modelId, this.$taskId, continuation);
            c2433621.L$0 = obj;
            return c2433621;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AICreationQueueServiceImpl$tryEnterPortraitManagePage$1$dialogJob$1(objectRef, this.$context, this.$jobCancelled, this.$job, null), 3, null);
                FetchPortraitScene scene = FetchPortraitScene.Notice;
                final Ref.ObjectRef<Job> objectRef2 = this.$job;
                final Ref.BooleanRef booleanRef = this.$jobCancelled;
                final String str = this.$modelId;
                final Context context = this.$context;
                final String str2 = this.$taskId;
                LoraPortraitCallback loraPortraitCallback = new LoraPortraitCallback() { // from class: X.0GJi
                    @Override // com.ss.android.ugc.aweme.aigc.LoraPortraitCallback
                    public final void LIZ(AiProfileModelResponse data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        JobKt__JobKt.cancel$default(jobLaunch$default, "dialog no need show", null, 2, null);
                        InterfaceC679930Qey interfaceC679930Qey = objectRef.element;
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.dismiss();
                        }
                        CreativeStyleToastFactory.LIZJ(context, "该形象已删除，新形象制作中请等待");
                        AICreationQueueMobHelper.LJII(str2, 3);
                    }

                    @Override // com.ss.android.ugc.aweme.aigc.LoraPortraitCallback
                    public final void onGetLoraPortraitFailed(AiProfileModelResponse aiProfileModelResponse) {
                        JobKt__JobKt.cancel$default(jobLaunch$default, "dialog no need show", null, 2, null);
                        InterfaceC679930Qey interfaceC679930Qey = objectRef.element;
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.dismiss();
                        }
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/portrait");
                        if (!(aiProfileModelResponse instanceof Parcelable)) {
                            aiProfileModelResponse = null;
                        }
                        smartRouteBuildRoute.withParam("ai_creation_lora_portrait_data", (Parcelable) aiProfileModelResponse);
                        smartRouteBuildRoute.withParam("ai_creation_lora_portrait_show_delete", true);
                        smartRouteBuildRoute.withParam("enter_from", "notification_message");
                        smartRouteBuildRoute.withParam("shoot_way", "notice");
                        smartRouteBuildRoute.withParam("ai_entrance", "notification_message");
                        smartRouteBuildRoute.withParam("is_delete_status", ProfileManager.VERSION);
                        smartRouteBuildRoute.open();
                        AICreationQueueMobHelper.LJII(str2, 2);
                    }

                    @Override // com.ss.android.ugc.aweme.aigc.LoraPortraitCallback
                    public final void onGetLoraPortraitSuccess(AiProfileModelResponse data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        String modeIdImpl = null;
                        JobKt__JobKt.cancel$default(jobLaunch$default, "dialog no need show", null, 2, null);
                        InterfaceC679930Qey interfaceC679930Qey = objectRef.element;
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.dismiss();
                        }
                        Job job = objectRef2.element;
                        if ((job != null && job.isCancelled()) || booleanRef.element) {
                            return;
                        }
                        AiPortraitModelStruct model = data.getModel();
                        if (model != null) {
                            modeIdImpl = model.getModeIdImpl();
                        }
                        if (Intrinsics.areEqual(modeIdImpl, str)) {
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/portrait");
                            smartRouteBuildRoute.withParam("ai_creation_lora_portrait_data", (Parcelable) data);
                            smartRouteBuildRoute.withParam("enter_from", "notification_message");
                            smartRouteBuildRoute.withParam("shoot_way", "notice");
                            smartRouteBuildRoute.withParam("is_delete_status", "0");
                            smartRouteBuildRoute.open();
                            AICreationQueueMobHelper.LJII(str2, 1);
                            return;
                        }
                        CreativeStyleToastFactory.LIZJ(context, "该 AI 形象已删除，请查看最新形象");
                        AICreationQueueMobHelper.LJII(str2, 4);
                    }
                };
                Intrinsics.checkNotNullParameter(scene, "scene");
                LoraPortraitFetcherKt.LIZJ(scene.getScene(), loraPortraitCallback);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2433631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ Ref.BooleanRef $jobCancelled;
        public final /* synthetic */ String $modelId;
        public final /* synthetic */ String $taskId;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433631(Context context, Ref.BooleanRef booleanRef, Ref.ObjectRef<Job> objectRef, String str, String str2, Continuation<? super C2433631> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$jobCancelled = booleanRef;
            this.$job = objectRef;
            this.$taskId = str;
            this.$modelId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2433631 c2433631 = new C2433631(this.$context, this.$jobCancelled, this.$job, this.$taskId, this.$modelId, continuation);
            c2433631.L$0 = obj;
            return c2433631;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1$dialogJob$1(objectRef, this.$context, this.$jobCancelled, this.$job, null), 3, null);
                FetchPortraitScene fetchPortraitScene = FetchPortraitScene.Notice;
                final Ref.ObjectRef<Job> objectRef2 = this.$job;
                final Ref.BooleanRef booleanRef = this.$jobCancelled;
                final Context context = this.$context;
                final String str = this.$taskId;
                final String str2 = this.$modelId;
                LoraPortraitFetcherKt.LIZIZ(fetchPortraitScene, new C0GFA() { // from class: X.0GJj
                    @Override // X.C0GFA
                    public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                    }

                    @Override // X.C0GFA
                    public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                    }

                    @Override // X.C0GFA
                    public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
                    }

                    @Override // X.C0GFA
                    public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                        AiPortraitModelStruct aiPortraitModelStruct;
                        int iIndexOf;
                        UrlStruct coverImpl;
                        List<String> urlListImpl;
                        UrlStruct downloadAddrImpl;
                        List<String> urlListImpl2;
                        String str3;
                        List<String> urlListImpl3;
                        List<String> urlListImpl4;
                        List<AiPortraitModelStruct> modelListImpl;
                        List<AiPortraitModelStruct> modelListImpl2;
                        Object next;
                        Intrinsics.checkNotNullParameter(data, "data");
                        String str4 = null;
                        JobKt__JobKt.cancel$default(jobLaunch$default, "dialog no need show", null, 2, null);
                        InterfaceC679930Qey interfaceC679930Qey = objectRef.element;
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.dismiss();
                        }
                        Job job = objectRef2.element;
                        if ((job != null && job.isCancelled()) || booleanRef.element) {
                            return;
                        }
                        AiPortraitUserModelStruct modelInfoImpl = data.getModelInfoImpl();
                        if (modelInfoImpl != null && (modelListImpl2 = modelInfoImpl.getModelListImpl()) != null) {
                            String str5 = str2;
                            Iterator<T> it = modelListImpl2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((AiPortraitModelStruct) next).getModeIdImpl(), str5)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            aiPortraitModelStruct = (AiPortraitModelStruct) next;
                        } else {
                            aiPortraitModelStruct = null;
                        }
                        AiPortraitUserModelStruct modelInfoImpl2 = data.getModelInfoImpl();
                        if (modelInfoImpl2 != null && (modelListImpl = modelInfoImpl2.getModelListImpl()) != null) {
                            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends AiPortraitModelStruct>) modelListImpl, aiPortraitModelStruct);
                        } else {
                            iIndexOf = -1;
                        }
                        AIGCMobUtils.LJJJLL(iIndexOf);
                        if (aiPortraitModelStruct != null) {
                            if (AIGCRetryConfig.LIZ() && aiPortraitModelStruct.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFailed.getValue()) {
                                AICreationQueueServiceImpl aICreationQueueServiceImpl = AICreationQueueServiceImpl.LIZ;
                                Context context2 = context;
                                aICreationQueueServiceImpl.getClass();
                                AICreationQueueServiceImpl.LJIILL(context2, data);
                                return;
                            }
                            if (((Boolean) PortraitFinishJumpInspiration.LIZ.getValue()).booleanValue() && (coverImpl = aiPortraitModelStruct.getCoverImpl()) != null && (urlListImpl = coverImpl.getUrlListImpl()) != null && (!urlListImpl.isEmpty()) && (downloadAddrImpl = aiPortraitModelStruct.getDownloadAddrImpl()) != null && (urlListImpl2 = downloadAddrImpl.getUrlListImpl()) != null && (!urlListImpl2.isEmpty())) {
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/lora/portrait/save");
                                UrlStruct coverImpl2 = aiPortraitModelStruct.getCoverImpl();
                                if (coverImpl2 != null && (urlListImpl4 = coverImpl2.getUrlListImpl()) != null) {
                                    str3 = urlListImpl4.get(0);
                                } else {
                                    str3 = null;
                                }
                                smartRouteBuildRoute.withParam("portrait_img_url", str3);
                                smartRouteBuildRoute.withParam("model_id", aiPortraitModelStruct.getModeIdImpl());
                                UrlStruct downloadAddrImpl2 = aiPortraitModelStruct.getDownloadAddrImpl();
                                if (downloadAddrImpl2 != null && (urlListImpl3 = downloadAddrImpl2.getUrlListImpl()) != null) {
                                    str4 = urlListImpl3.get(0);
                                }
                                smartRouteBuildRoute.withParam("portrait_img_watermark_url", str4);
                                smartRouteBuildRoute.withParam("create_time", aiPortraitModelStruct.getCreateTimeImpl());
                                smartRouteBuildRoute.withParam("is_show_generate_btn", true);
                                smartRouteBuildRoute.withParam("enter_from", "notification_message");
                                smartRouteBuildRoute.withParam("shoot_way", "notice");
                                smartRouteBuildRoute.withParam("ai_entrance", "notification_message");
                                smartRouteBuildRoute.withParam("is_delete_status", "0");
                                smartRouteBuildRoute.open();
                                return;
                            }
                            AICreationQueueServiceImpl aICreationQueueServiceImpl2 = AICreationQueueServiceImpl.LIZ;
                            Context context3 = context;
                            aICreationQueueServiceImpl2.getClass();
                            AICreationQueueServiceImpl.LJIILL(context3, data);
                            return;
                        }
                        if (AIGCRetryConfig.LIZ()) {
                            AICreationQueueServiceImpl aICreationQueueServiceImpl3 = AICreationQueueServiceImpl.LIZ;
                            Context context4 = context;
                            aICreationQueueServiceImpl3.getClass();
                            AICreationQueueServiceImpl.LJIILL(context4, null);
                        } else {
                            CreativeStyleToastFactory.LIZJ(context, "该 AI 形象已删除，请查看最新形象");
                        }
                        AICreationQueueMobHelper.LJII(str, 4);
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final AwemeDraft getAICreationTaskDraft(String str) {
        Object next;
        if (str == null) {
            return null;
        }
        Iterator it = AICreationQueueKeva.LIZIZ(null).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AICreationTaskInfo) next).getTaskId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) next;
        if (aICreationTaskInfo == null) {
            return null;
        }
        C2268221DjV.LIZ().LJJLIIIJL();
        AwemeDraft awemeDraftQueryDraft = C0GGK.LIZJ.queryDraft(aICreationTaskInfo.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(254)));
        if (awemeDraftQueryDraft == null) {
            return null;
        }
        return awemeDraftQueryDraft;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final List<AwemeDraft> getAICreationTaskDrafts(List<String> taskIdList) {
        Intrinsics.checkNotNullParameter(taskIdList, "taskIdList");
        if (taskIdList.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<AICreationTaskInfo> listLIZIZ = AICreationQueueKeva.LIZIZ(null);
        ArrayList arrayList = new ArrayList();
        for (AICreationTaskInfo aICreationTaskInfo : listLIZIZ) {
            if (taskIdList.contains(aICreationTaskInfo.getTaskId())) {
                C2268221DjV.LIZ().LJJLIIIJL();
                AwemeDraft awemeDraftQueryDraft = C0GGK.LIZJ.queryDraft(aICreationTaskInfo.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(255)));
                if (awemeDraftQueryDraft != null) {
                    arrayList.add(awemeDraftQueryDraft);
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void popTopNotice(AICreationNoticeBannerInfo info) {
        KickInnerPushPolicy kickInnerPushPolicy;
        Intrinsics.checkNotNullParameter(info, "info");
        C417750GJm c417750GJm = C417750GJm.a;
        c417750GJm.getClass();
        InnerPushPriority innerPushPriority = InnerPushPriority.Priority70;
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(new C2247101CqX(info, c417750GJm), info, "SWITCH_NET_NOTICE");
        bannerWindowConfig.setShowDuration((int) TimeUnit.SECONDS.toMillis(5L));
        if (((Boolean) AICreationInnerPushKickPolicy.LIZ.getValue()).booleanValue()) {
            kickInnerPushPolicy = KickInnerPushPolicy.None;
        } else {
            kickInnerPushPolicy = KickInnerPushPolicy.ReplaceOwn;
        }
        c417750GJm.addInnerPushRequest(new InnerPushRequest("ai_creation_queue", innerPushPriority, bannerWindowConfig, kickInnerPushPolicy, null, AFLambdaS321S0000000_23.get$arr$(826)));
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void updateTaskInfo(Function1<? super AICreationTaskInfo, AICreationTaskInfo> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Lazy lazy = AICreationQueueKeva.LIZ;
        List listLIZIZ = AICreationQueueKeva.LIZIZ(null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator it = listLIZIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(block.invoke(it.next()));
        }
        try {
            Keva kevaLIZJ = AICreationQueueKeva.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ai_creation_queue_task_info-");
            sb.append(AICreationQueueKeva.LIZLLL());
            kevaLIZJ.storeString(StringBuilderCache.release(sb), GsonUtil.toJson(arrayList));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.aic5", "updateAICreationTaskInfo", "java/lang/Exception", ProfileManager.VERSION);
            C0GE0 c0ge0 = C0GE0.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update task info failed: ");
            sb2.append(e.getMessage());
            C1G59.LJII(c0ge0, "ai_creation_async", StringBuilderCache.release(sb2));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$saveDraft$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {1475}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$saveDraft$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ BaseShortVideoContext $model;
        public final /* synthetic */ Function1<Throwable, Unit> $onFailed;
        public final /* synthetic */ Function1<AwemeDraft, Unit> $onSuccess;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2433611(BaseShortVideoContext baseShortVideoContext, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12, Continuation<? super C2433611> continuation) {
            super(2, continuation);
            this.$model = baseShortVideoContext;
            this.$onSuccess = function1;
            this.$onFailed = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433611(this.$model, this.$onSuccess, this.$onFailed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo960saveDraft0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objMo960saveDraft0E7RQCE = ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                BaseShortVideoContext baseShortVideoContext = this.$model;
                VisibleSaveRequest visibleSaveRequestVisibleSave = SaveRequestKt.visibleSave(DraftSaveFrom.AI_CREATION_QUEUE, AFLambdaS362S0000000_9.get$arr$(266));
                this.label = 1;
                objMo960saveDraft0E7RQCE = draftSaveService.mo960saveDraft0E7RQCE(baseShortVideoContext, visibleSaveRequestVisibleSave, this);
                if (objMo960saveDraft0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Function1<AwemeDraft, Unit> function1 = this.$onSuccess;
            if (Result.m1873isSuccessimpl(objMo960saveDraft0E7RQCE)) {
                AwemeDraft awemeDraft = (AwemeDraft) objMo960saveDraft0E7RQCE;
                C0GFS c0gfs = C0GFS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("save draft success, ");
                sb.append(awemeDraft.LJJIII());
                C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
                function1.invoke(awemeDraft);
            }
            Function1<Throwable, Unit> function12 = this.$onFailed;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objMo960saveDraft0E7RQCE);
            if (thM1869exceptionOrNullimpl != null) {
                C0GFS c0gfs2 = C0GFS.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("save draft failed, ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                C1G59.LJII(c0gfs2, "ai_creation_async", StringBuilderCache.release(sb2));
                function12.invoke(thM1869exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateDraftForMultiPostProcess$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {1762}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateDraftForMultiPostProcess$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $draftId;
        public final /* synthetic */ Function1<Throwable, Unit> $onFailed;
        public final /* synthetic */ Function1<AwemeDraft, Unit> $onSuccess;
        public final /* synthetic */ C0GD1 $postGetter;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2433641(String str, C0GD1 c0gd1, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12, Continuation<? super C2433641> continuation) {
            super(2, continuation);
            this.$draftId = str;
            this.$onSuccess = function1;
            this.$onFailed = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433641(this.$draftId, null, this.$onSuccess, this.$onFailed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo962updateDraft0E7RQCE;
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
                String str = this.$draftId;
                SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.AI_CREATION_QUEUE, new ALambdaS893S0100000_9((C0GD1) null, 457));
                this.label = 1;
                objMo962updateDraft0E7RQCE = draftSaveService.mo962updateDraft0E7RQCE(str, saveRequestSave, this);
                if (objMo962updateDraft0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str2 = this.$draftId;
            Function1<AwemeDraft, Unit> function1 = this.$onSuccess;
            if (Result.m1873isSuccessimpl(objMo962updateDraft0E7RQCE)) {
                C0GFS c0gfs = C0GFS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update draft async image ");
                sb.append(str2);
                sb.append(" success");
                C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
                if (function1 != 0) {
                    function1.invoke(objMo962updateDraft0E7RQCE);
                }
            }
            String str3 = this.$draftId;
            Function1<Throwable, Unit> function12 = this.$onFailed;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objMo962updateDraft0E7RQCE);
            if (thM1869exceptionOrNullimpl != null) {
                C0GFS c0gfs2 = C0GFS.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("update draft ");
                sb2.append(str3);
                sb2.append(" failed, error: ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                C1G59.LJII(c0gfs2, "ai_creation_async", StringBuilderCache.release(sb2));
                if (function12 != null) {
                    function12.invoke(thM1869exceptionOrNullimpl);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void clearTaskInfo(List<String> taskList) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        Lazy lazy = AICreationQueueKeva.LIZ;
        List listLIZIZ = AICreationQueueKeva.LIZIZ(null);
        List list = CollectionsKt___CollectionsKt.toList(listLIZIZ);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AICreationTaskInfo) it.next()).getTaskId());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (!mutableList.isEmpty() && !listLIZIZ.isEmpty() && !taskList.isEmpty()) {
            try {
                for (String str : taskList) {
                    if (mutableList.contains(str) && (iIndexOf = mutableList.indexOf(str)) >= 0 && iIndexOf < listLIZIZ.size()) {
                        listLIZIZ.remove(iIndexOf);
                        mutableList.remove(iIndexOf);
                    }
                }
                Keva kevaLIZJ = AICreationQueueKeva.LIZJ();
                new StringBuilder();
                kevaLIZJ.storeString(O.C("ai_creation_queue_task_info-", AICreationQueueKeva.LIZLLL()), GsonUtil.toJson(listLIZIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.aic5", "cleaicretai", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJII(C0GE0.LIZIZ, "ai_creation_async", O.C("clear task info failed: ", e.getMessage()));
            }
        }
        for (String str2 : taskList) {
            AICreationQueueServiceImpl aICreationQueueServiceImpl = LIZ;
            AIGCRetryControllerImpl.LIZJ.LIZ(str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void clearTaskInfoForDraft(List<String> draftList) {
        Intrinsics.checkNotNullParameter(draftList, "draftList");
        Lazy lazy = AICreationQueueKeva.LIZ;
        AFLambdaS362S0000000_9 onDeleted = AFLambdaS362S0000000_9.get$arr$(253);
        Intrinsics.checkNotNullParameter(onDeleted, "onDeleted");
        List listLIZIZ = AICreationQueueKeva.LIZIZ(null);
        List list = CollectionsKt___CollectionsKt.toList(listLIZIZ);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AICreationTaskInfo) it.next()).getDraftId());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (!mutableList.isEmpty() && !listLIZIZ.isEmpty() && !draftList.isEmpty()) {
            try {
                for (String str : draftList) {
                    C0GE0 c0ge0 = C0GE0.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clearAICreationTaskInfoForDraft id: ");
                    sb.append(str);
                    C1G59.LJIILJJIL(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
                    if (mutableList.contains(str)) {
                        int iIndexOf = mutableList.indexOf(str);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("clearAICreationTaskInfoForDraft index: ");
                        sb2.append(iIndexOf);
                        C1G59.LJIILJJIL(c0ge0, "ai_creation_async", StringBuilderCache.release(sb2));
                        if (iIndexOf >= 0 && iIndexOf < listLIZIZ.size()) {
                            onDeleted.invoke((AICreationTaskInfo) listLIZIZ.remove(iIndexOf));
                            mutableList.remove(iIndexOf);
                        }
                    }
                }
                AICreationQueueKeva.LIZJ().storeString("ai_creation_queue_task_info-" + AICreationQueueKeva.LIZLLL(), GsonUtil.toJson(listLIZIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.aic5", "cleaicretaifodr", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJII(C0GE0.LIZIZ, "ai_creation_async", "clearAICreationTaskInfoForDraft clear task info failed: " + e.getMessage());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void startTask(AICreationTaskInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Lazy lazy = AICreationQueueKeva.LIZ;
        List listLIZIZ = AICreationQueueKeva.LIZIZ(null);
        try {
            if (!listLIZIZ.contains(info)) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                Iterator it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AICreationTaskInfo) it.next()).getTaskId());
                }
                if (!arrayList.contains(info.getTaskId())) {
                    listLIZIZ.add(info);
                    Keva kevaLIZJ = AICreationQueueKeva.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ai_creation_queue_task_info-");
                    sb.append(AICreationQueueKeva.LIZLLL());
                    kevaLIZJ.storeString(StringBuilderCache.release(sb), GsonUtil.toJson(listLIZIZ));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.aic5", "saaicretai", "java/lang/Exception", ProfileManager.VERSION);
            C0GE0 c0ge0 = C0GE0.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("save task info failed: ");
            sb2.append(e.getMessage());
            C1G59.LJII(c0ge0, "ai_creation_async", StringBuilderCache.release(sb2));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$preloadLoraTaskData$2", f = "AICreationQueueServiceImpl.kt", i = {1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 5, 6, 6, 7, 7, 7}, l = {5477, 5502, 5508, 5516, 5525, 5532, 5547, 5561}, m = "invokeSuspend", n = {"savePath", "aiType", "savePath", "aiType", "savePath", "aiType", "savePath", "aiType", "savePath", "aiType", "index$iv", "savePath", "aiType", "savePath", "aiType", "index$iv"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "I$1", "L$0", "I$0", "L$0", "I$0", "I$1"})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$preloadLoraTaskData$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2433602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $aigcType;
        public final /* synthetic */ String $coverUrl;
        public final /* synthetic */ String $effectId;
        public final /* synthetic */ String $imageUrl;
        public final /* synthetic */ String $livePhotoImageUrl;
        public final /* synthetic */ String $livePhotoVideoUrl;
        public final /* synthetic */ List<String> $mediaUrlList;
        public final /* synthetic */ List<String> $multiImageUrlList;
        public final /* synthetic */ String $taskId;
        public final /* synthetic */ String $videoUrl;
        public int I$0;
        public int I$1;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433602(String str, String str2, String str3, String str4, String str5, String str6, List<String> list, String str7, String str8, List<String> list2, Continuation<? super C2433602> continuation) {
            super(2, continuation);
            this.$effectId = str;
            this.$livePhotoImageUrl = str2;
            this.$livePhotoVideoUrl = str3;
            this.$videoUrl = str4;
            this.$aigcType = str5;
            this.$taskId = str6;
            this.$multiImageUrlList = list;
            this.$imageUrl = str7;
            this.$coverUrl = str8;
            this.$mediaUrlList = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433602(this.$effectId, this.$livePhotoImageUrl, this.$livePhotoVideoUrl, this.$videoUrl, this.$aigcType, this.$taskId, this.$multiImageUrlList, this.$imageUrl, this.$coverUrl, this.$mediaUrlList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x0251  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0267  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0122  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01f3  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0212 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instructions count: 700
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.C2433602.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void updateTaskInfoStatus(List<AICreationTaskInfo> updateTaskList) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(updateTaskList, "updateTaskList");
        Lazy lazy = AICreationQueueKeva.LIZ;
        List listLIZIZ = AICreationQueueKeva.LIZIZ(null);
        List list = CollectionsKt___CollectionsKt.toList(listLIZIZ);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AICreationTaskInfo) it.next()).getTaskId());
        }
        List list2 = CollectionsKt___CollectionsKt.toList(listLIZIZ);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((AICreationTaskInfo) it2.next()).getDraftId());
        }
        if (!arrayList.isEmpty() && !listLIZIZ.isEmpty() && !updateTaskList.isEmpty()) {
            try {
                for (AICreationTaskInfo aICreationTaskInfo : updateTaskList) {
                    C0GE0 c0ge0 = C0GE0.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateTaskList taskId: ");
                    sb.append(aICreationTaskInfo.getTaskId());
                    sb.append(", draftId: ");
                    sb.append(aICreationTaskInfo.getDraftId());
                    sb.append(", draftIds: ");
                    sb.append(arrayList2);
                    C1G59.LJIILJJIL(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
                    long j = 0;
                    if (arrayList2.contains(aICreationTaskInfo.getDraftId()) && StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getDraftId())) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listLIZIZ) {
                            if (Intrinsics.areEqual(((AICreationTaskInfo) obj).getTaskId(), aICreationTaskInfo.getTaskId())) {
                                arrayList3.add(obj);
                            }
                        }
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            AICreationTaskInfo aICreationTaskInfo2 = (AICreationTaskInfo) it3.next();
                            Iterator it4 = arrayList2.iterator();
                            int i = 0;
                            while (it4.hasNext()) {
                                Object next = it4.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (Intrinsics.areEqual((String) next, aICreationTaskInfo2.getDraftId()) && Intrinsics.areEqual(((AICreationTaskInfo) listLIZIZ.get(i)).getTaskId(), aICreationTaskInfo.getTaskId())) {
                                    C0GE0 c0ge02 = C0GE0.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("updateTaskList index: ");
                                    sb2.append(i);
                                    sb2.append(", status: ");
                                    sb2.append(aICreationTaskInfo2.getTaskStatus());
                                    sb2.append(", update_task_status：");
                                    sb2.append(aICreationTaskInfo.getTaskStatus());
                                    sb2.append(" draftId: ");
                                    sb2.append(aICreationTaskInfo2.getDraftId());
                                    sb2.append(", taskId: ");
                                    sb2.append(aICreationTaskInfo2.getTaskId());
                                    C1G59.LJIILJJIL(c0ge02, "ai_creation_async", StringBuilderCache.release(sb2));
                                    ((AICreationTaskInfo) listLIZIZ.get(i)).setTaskStatus(aICreationTaskInfo.getTaskStatus());
                                    ((AICreationTaskInfo) listLIZIZ.get(i)).LJI(aICreationTaskInfo.getMediaType());
                                    ((AICreationTaskInfo) listLIZIZ.get(i)).LJIJI = aICreationTaskInfo.LJIJI;
                                    if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getCoverPath())) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).setCoverPath(aICreationTaskInfo.getCoverPath());
                                    }
                                    List<String> list3 = aICreationTaskInfo.LJIIJJI;
                                    if (list3 != null && !list3.isEmpty()) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).LJIIJJI = aICreationTaskInfo.LJIIJJI;
                                    }
                                    if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getEffectId())) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).LJ(aICreationTaskInfo.getEffectId());
                                    }
                                    if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getEffectName())) {
                                        AICreationTaskInfo aICreationTaskInfo3 = (AICreationTaskInfo) listLIZIZ.get(i);
                                        String effectName = aICreationTaskInfo.getEffectName();
                                        aICreationTaskInfo3.getClass();
                                        Intrinsics.checkNotNullParameter(effectName, "<set-?>");
                                        aICreationTaskInfo3.LIZIZ = effectName;
                                    }
                                    if (aICreationTaskInfo.LJIIL != null) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).LJIIL = aICreationTaskInfo.LJIIL;
                                    }
                                    if (aICreationTaskInfo.LJIILIIL >= j) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).LJIILIIL = aICreationTaskInfo.LJIILIIL;
                                    }
                                    if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.LJIILJJIL)) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).LJIILJJIL = aICreationTaskInfo.LJIILJJIL;
                                    }
                                    List<String> list4 = aICreationTaskInfo.LJIIJ;
                                    if (list4 != null && !list4.isEmpty()) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).LJIIJ = aICreationTaskInfo.LJIIJ;
                                    }
                                    if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.LJIILL)) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).LJIILL = aICreationTaskInfo.LJIILL;
                                    }
                                    if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getSavePath())) {
                                        AICreationTaskInfo aICreationTaskInfo4 = (AICreationTaskInfo) listLIZIZ.get(i);
                                        String savePath = aICreationTaskInfo.getSavePath();
                                        aICreationTaskInfo4.getClass();
                                        Intrinsics.checkNotNullParameter(savePath, "<set-?>");
                                        aICreationTaskInfo4.LJI = savePath;
                                    }
                                    if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.LJIJ)) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).setAiLoraStaticCoverPath(aICreationTaskInfo.LJIJ);
                                    }
                                    ((AICreationTaskInfo) listLIZIZ.get(i)).LJIJJLI = aICreationTaskInfo.LJIJJLI;
                                    if (C1748690vUu.LIZIZ(aICreationTaskInfo.LJIJJ)) {
                                        ((AICreationTaskInfo) listLIZIZ.get(i)).LJIJJ = aICreationTaskInfo.LJIJJ;
                                    }
                                    ((AICreationTaskInfo) listLIZIZ.get(i)).LJIL = aICreationTaskInfo.LJIL;
                                }
                                i = i2;
                                j = 0;
                            }
                        }
                    } else if (arrayList.contains(aICreationTaskInfo.getTaskId()) && (iIndexOf = arrayList.indexOf(aICreationTaskInfo.getTaskId())) >= 0 && iIndexOf < listLIZIZ.size()) {
                        String draftId = ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).getDraftId();
                        if ((draftId == null || draftId.length() == 0) && StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getDraftId()) && AigcRefactorMultiModeEnable.LIZ()) {
                            listLIZIZ.set(iIndexOf, AICreationTaskInfo.LIZ((AICreationTaskInfo) listLIZIZ.get(iIndexOf), null, null, 0, aICreationTaskInfo.getDraftId(), 0, null, null, false, 16777199));
                        }
                        ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).setTaskStatus(aICreationTaskInfo.getTaskStatus());
                        ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJI(aICreationTaskInfo.getMediaType());
                        ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIJI = aICreationTaskInfo.LJIJI;
                        if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getCoverPath())) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).setCoverPath(aICreationTaskInfo.getCoverPath());
                        }
                        List<String> list5 = aICreationTaskInfo.LJIIJJI;
                        if (list5 != null && !list5.isEmpty()) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIIJJI = aICreationTaskInfo.LJIIJJI;
                        }
                        if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getEffectId())) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJ(aICreationTaskInfo.getEffectId());
                        }
                        if (aICreationTaskInfo.LJIIL != null) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIIL = aICreationTaskInfo.LJIIL;
                        }
                        if (aICreationTaskInfo.LJIILIIL >= 0) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIILIIL = aICreationTaskInfo.LJIILIIL;
                        }
                        if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.LJIILJJIL)) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIILJJIL = aICreationTaskInfo.LJIILJJIL;
                        }
                        List<String> list6 = aICreationTaskInfo.LJIIJ;
                        if (list6 != null && !list6.isEmpty()) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIIJ = aICreationTaskInfo.LJIIJ;
                        }
                        if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.LJIILL)) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIILL = aICreationTaskInfo.LJIILL;
                        }
                        if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.LJIJ)) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).setAiLoraStaticCoverPath(aICreationTaskInfo.LJIJ);
                        }
                        if (StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getSavePath())) {
                            AICreationTaskInfo aICreationTaskInfo5 = (AICreationTaskInfo) listLIZIZ.get(iIndexOf);
                            String savePath2 = aICreationTaskInfo.getSavePath();
                            aICreationTaskInfo5.getClass();
                            Intrinsics.checkNotNullParameter(savePath2, "<set-?>");
                            aICreationTaskInfo5.LJI = savePath2;
                        }
                        if (C1748690vUu.LIZIZ(aICreationTaskInfo.LJIJJ)) {
                            ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIJJ = aICreationTaskInfo.LJIJJ;
                        }
                        ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIJJLI = aICreationTaskInfo.LJIJJLI;
                        ((AICreationTaskInfo) listLIZIZ.get(iIndexOf)).LJIL = aICreationTaskInfo.LJIL;
                    }
                }
                AICreationQueueKeva.LIZJ().storeString("ai_creation_queue_task_info-" + AICreationQueueKeva.LIZLLL(), GsonUtil.toJson(listLIZIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.aic5", "utaista", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJII(C0GE0.LIZIZ, "ai_creation_async", "update task info status failed: " + e.getMessage());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void goToAICreationQueueActivity(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/queue");
        if (bundle != null) {
            smartRouteBuildRoute.withParam(bundle);
        }
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void gotoAILoraUgcCustomKeywordsPage(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/add/lora/custom");
        if (bundle != null) {
            smartRouteBuildRoute.withParam(bundle);
        }
        smartRouteBuildRoute.open();
    }

    public static void LJFF(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static String LJIIIIZZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(str2, DraftResourceType.ROOT));
        sb.append(str);
        sb.append("/effect_cache/");
        return StringBuilderCache.release(sb);
    }

    public static Object LJIIIZ(final String str, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AICreationEffectDownloader.LIZ.getClass();
        AICreationEffectDownloader.LJFF().LIZJ(CollectionsKt__CollectionsJVMKt.listOf(str), false, null, new IFetchEffectListListener() { // from class: X.0GEL
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                Integer numValueOf;
                String msg;
                String str2 = str;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (exceptionResult != null) {
                    numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
                    msg = exceptionResult.getMsg();
                } else {
                    numValueOf = null;
                    msg = null;
                }
                AICreationQueueMobHelper.LJIIIZ(false, str2, null, jCurrentTimeMillis2, numValueOf, msg);
                C0GE0 c0ge0 = C0GE0.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download effect failed ");
                sb.append(str);
                sb.append(": ");
                sb.append(exceptionResult);
                C1G59.LJII(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
                Continuation<Effect> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                Effect effect;
                List<Effect> list2 = list;
                Integer numValueOf = null;
                if (list2 != null && (effect = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    String str2 = str;
                    long j = jCurrentTimeMillis;
                    Continuation<Effect> continuation2 = safeContinuation;
                    String strLJIIJ = C418540GMn.LJIIJ(effect);
                    if (strLJIIJ != null) {
                        numValueOf = Integer.valueOf(EditReportModelKt.aigcType(strLJIIJ));
                    }
                    AICreationQueueMobHelper.LJIIIZ(true, str2, numValueOf, System.currentTimeMillis() - j, null, null);
                    Result.m1866constructorimpl(effect);
                    continuation2.resumeWith(effect);
                    return;
                }
                String str3 = str;
                long j2 = jCurrentTimeMillis;
                Continuation<Effect> continuation3 = safeContinuation;
                AICreationQueueMobHelper.LJIIIZ(false, str3, null, System.currentTimeMillis() - j2, null, null);
                C1G59.LJII(C0GE0.LIZIZ, "ai_creation_async", "download effect null");
                Result.m1866constructorimpl(null);
                continuation3.resumeWith(null);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static void LJIILL(Context context, AiPortraitModelListResponse aiPortraitModelListResponse) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/portrait");
        if (!(aiPortraitModelListResponse instanceof Parcelable)) {
            aiPortraitModelListResponse = null;
        }
        smartRouteBuildRoute.withParam("ai_creation_lora_portrait_data", (Parcelable) aiPortraitModelListResponse);
        smartRouteBuildRoute.withParam("enter_from", "notification_message");
        smartRouteBuildRoute.withParam("shoot_way", "notice");
        smartRouteBuildRoute.withParam("ai_entrance", "notification_message");
        smartRouteBuildRoute.withParam("is_delete_status", "0");
        smartRouteBuildRoute.open();
    }

    public static Object LJ(final AICreationTaskInfo aICreationTaskInfo, Continuation continuation) {
        Effect effect;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Lazy lazy = AIGCTaskProcessor.LIZ;
        Context applicationContext = C2317371Fga.LIZ.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String taskId = aICreationTaskInfo.getTaskId();
        String savePath = aICreationTaskInfo.getSavePath();
        String effectId = aICreationTaskInfo.getEffectId();
        AigcProcessResponse aigcProcessResponse = new AigcProcessResponse(0, "", aICreationTaskInfo.getTaskId(), (String) null, (Map<String, ? extends List<AigcResource>>) null, (Map<String, Double>) null, (AigcRetryDetail) null, (AigcTaskCodeInfo) null);
        String strLJJL = C418540GMn.LJJL(Boxing.boxInt(aICreationTaskInfo.getAigcType()));
        if (strLJJL == null && ((effect = aICreationTaskInfo.LJIIL) == null || (strLJJL = C418540GMn.LJIIJ(effect)) == null)) {
            strLJJL = AIType.AIUGCLora.getValue();
        }
        AIGCTaskProcessor.LIZLLL(applicationContext, taskId, savePath, effectId, aigcProcessResponse, true, strLJJL, true, null, false, new C0GF6() { // from class: X.0GEp
            @Override // X.C0GF6
            public final void LIZ() {
            }

            @Override // X.C0GF6
            public final void LIZJ(AigcProcessRequest aigcProcessRequest) {
            }

            @Override // X.C0GF6
            public final void LJ(AigcProcessResponse aigcProcessResponse2) {
            }

            @Override // X.C0GF6
            public final void LJFF() {
            }

            @Override // X.C0GF6
            public final void LIZLLL(int i, LocalAigcProcessResponse localAigcProcessResponse, Exception exc) {
                int i2;
                C1G59.LJIILIIL(C416440GEl.LIZIZ, "[startQueryTaskStatus] onAllTaskResult");
                AICreationTaskInfo aICreationTaskInfo2 = aICreationTaskInfo;
                if (i == 0) {
                    i2 = 4;
                    if (aICreationTaskInfo2.getTaskStatus() != 4) {
                        i2 = 3;
                    }
                } else {
                    i2 = -1;
                }
                aICreationTaskInfo2.setTaskStatus(i2);
                CancellableContinuation<AICreationTaskInfo> cancellableContinuation = cancellableContinuationImpl;
                AICreationTaskInfo aICreationTaskInfo3 = aICreationTaskInfo;
                Result.m1866constructorimpl(aICreationTaskInfo3);
                cancellableContinuation.resumeWith(aICreationTaskInfo3);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static ClipComposer LIZIZ(Activity activity, AigcMedia aigcMedia) {
        if (Intrinsics.areEqual(aigcMedia.getType(), "image")) {
            String path = aigcMedia.getPath();
            TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(activity.getContentResolver(), path);
            ClipComposer clipComposer = new ClipComposer();
            clipComposer.setFileUrl(path);
            clipComposer.setFileUri(path);
            clipComposer.setOriginWidth(imageInfo.getWidth());
            clipComposer.setOriginHeight(imageInfo.getHeight());
            clipComposer.setOriginMimeType(imageInfo.getMimeType());
            clipComposer.setOriginOrientation(imageInfo.getRotation());
            clipComposer.setFastImport(true);
            clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
            clipComposer.setType(InfiniResourceMode.IMAGE);
            return clipComposer;
        }
        if (Intrinsics.areEqual(aigcMedia.getType(), UGCMonitor.TYPE_VIDEO)) {
            String path2 = aigcMedia.getPath();
            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(path2);
            if (videoFileInfo != null) {
                ClipComposer clipComposer2 = new ClipComposer();
                clipComposer2.setType(InfiniResourceMode.VIDEO);
                clipComposer2.setFrom(InfiniResourceFrom.UPLOAD);
                clipComposer2.setFileUri(path2);
                clipComposer2.setFileUrl(path2);
                clipComposer2.setOriginWidth(videoFileInfo.width);
                clipComposer2.setOriginHeight(videoFileInfo.height);
                clipComposer2.setOriginRotation(videoFileInfo.rotation);
                clipComposer2.setDuration(videoFileInfo.duration);
                clipComposer2.setEndTime(videoFileInfo.duration);
                clipComposer2.setOriginFps(videoFileInfo.fps);
                clipComposer2.setOriginBitrate(videoFileInfo.bitrate);
                clipComposer2.setNeedTranscode(true);
                clipComposer2.setFastImport(true);
                return clipComposer2;
            }
            C1G59.LJII(C1776250wDM.LIZIZ, "AICreation_aigc_unify_2", "updatePacks getVideoInfo error");
            return null;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePacks not supported media: ");
        sb.append(aigcMedia.getType());
        C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJJII(C0GNG c0gng, Ref.ObjectRef objectRef) {
        String aigcGeneratedMode;
        String strLJIIJ;
        C0GNS c0gnsAigcPerfMonitorService;
        Effect effect;
        String effectId;
        Effect effect2;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueServiceImpl aICreationQueueServiceImpl = LIZ;
        EditPageSlideEffectMobModel editEffectModel = aICreationQueueServiceImpl.getEditEffectModel((AwemeDraft) objectRef.element);
        List listListOf = null;
        if (editEffectModel == null || (aiCreationEditModel = editEffectModel.getAiCreationEditModel()) == null || (aigcGeneratedMode = aiCreationEditModel.getAigcGeneratedMode()) == null) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            EditPageSlideEffectMobModel editEffectModel2 = aICreationQueueServiceImpl.getEditEffectModel((AwemeDraft) objectRef.element);
            unifyAIGCEffectConfig.getClass();
            if (UnifyAIGCEffectConfig.LJIILLIIL(editEffectModel2, null, false, false)) {
                aigcGeneratedMode = "choose_async";
            } else {
                aigcGeneratedMode = "async";
            }
        }
        EditPageSlideEffectMobModel editEffectModel3 = aICreationQueueServiceImpl.getEditEffectModel((AwemeDraft) objectRef.element);
        if (editEffectModel3 != null && (effect2 = editEffectModel3.getEffect()) != null) {
            strLJIIJ = C418540GMn.LJIIJ(effect2);
        } else {
            strLJIIJ = null;
        }
        EditPageSlideEffectMobModel editEffectModel4 = aICreationQueueServiceImpl.getEditEffectModel((AwemeDraft) objectRef.element);
        if (editEffectModel4 != null && (effect = editEffectModel4.getEffect()) != null && (effectId = effect.getEffectId()) != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(effectId);
        }
        InfiniAIStickerMobExtKt.LJIIL("notification", String.valueOf(listListOf), strLJIIJ, aigcGeneratedMode);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (c0gnsAigcPerfMonitorService = orNull.aigcPerfMonitorService()) != null) {
            c0gnsAigcPerfMonitorService.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(293));
        }
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void cancelRunningTasks(final Map<String, Integer> taskMap, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(taskMap, "taskMap");
        final List<String> taskIds = CollectionsKt___CollectionsKt.toList(taskMap.keySet());
        if (map != null) {
            clearTaskInfoForDraft(CollectionsKt___CollectionsKt.toList(map.keySet()));
        } else {
            clearTaskInfo(taskIds);
        }
        C1G59.LJII(C0GFS.LIZIZ, "ai_creation_async", "cancelRunningTasks start");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AICreationQueueRequestApi.Companion companion = AICreationQueueRequestApi.LIZ;
        Function1<C01O9, Unit> function1 = new Function1<C01O9, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.cancelRunningTasks.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C01O9 c01o9) {
                C01O9 it = c01o9;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.LIZ() == 0) {
                    List<String> list = taskIds;
                    Map<String, Integer> map2 = taskMap;
                    ArrayList arrayList = new ArrayList(map2.size());
                    Iterator<Map.Entry<String, Integer>> it2 = map2.entrySet().iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(it2.next().getValue().intValue()));
                    }
                    AICreationQueueMobHelper.LIZ(true, jCurrentTimeMillis, list, arrayList, null, null);
                } else {
                    List<String> list2 = taskIds;
                    Map<String, Integer> map3 = taskMap;
                    ArrayList arrayList2 = new ArrayList(map3.size());
                    Iterator<Map.Entry<String, Integer>> it3 = map3.entrySet().iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(Integer.valueOf(it3.next().getValue().intValue()));
                    }
                    AICreationQueueMobHelper.LIZ(false, jCurrentTimeMillis, list2, arrayList2, Integer.valueOf(it.LIZ()), it.LIZIZ());
                }
                C0GFS c0gfs = C0GFS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancelRunningTasks success, ");
                sb.append(it);
                C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        };
        Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.cancelRunningTasks.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                List<String> list = taskIds;
                Map<String, Integer> map2 = taskMap;
                ArrayList arrayList = new ArrayList(map2.size());
                Iterator<Map.Entry<String, Integer>> it2 = map2.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(it2.next().getValue().intValue()));
                }
                AICreationQueueMobHelper.LIZ(false, jCurrentTimeMillis, list, arrayList, -100002, it.getMessage());
                C0GFS c0gfs = C0GFS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancelRunningTasks failed, ");
                sb.append(it.getMessage());
                C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        };
        companion.getClass();
        Intrinsics.checkNotNullParameter(taskIds, "taskIds");
        Single.fromObservable(AICreationQueueRequestApi.Companion.LIZIZ.getValue().cancelTask("default", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.take(taskIds, 10), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) function1, 43), new AConsumerS97S0100000_9((Function1) function12, 43));
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void saveDraft(BaseShortVideoContext model, Function1<? super AwemeDraft, Unit> onSuccess, Function1<? super Throwable, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        C1G59.LJII(C0GFS.LIZIZ, "ai_creation_async", "save draft start");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new C2433611(model, onSuccess, onFailed, null), 2, null);
    }

    public static InfiniComposer LIZJ(List list, final AICreationModel aICreationModel, CreationData creationData) {
        final int iLIZJ;
        final boolean z;
        InfiniComposer infiniComposer = new InfiniComposer();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo = (AIGenerationLivePhotoInfo) it.next();
            String videoPath = aIGenerationLivePhotoInfo.getVideoPath();
            String str = "";
            if (videoPath == null) {
                videoPath = "";
            }
            final VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(videoPath);
            if (videoFileInfo != null) {
                ContentResolver contentResolver = ActivityStack.getValidTopActivity().getContentResolver();
                String imagePath = aIGenerationLivePhotoInfo.getImagePath();
                if (imagePath != null) {
                    str = imagePath;
                }
                final TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(contentResolver, str);
                if (imageInfo != null) {
                    if (StudioLivePhotoCompileSwitch.LIZ().getAiCreationLoraSupport()) {
                        iLIZJ = C702620RaT.LIZJ(creationData, null, 2);
                        if (iLIZJ == 1 && StudioLivePhotoCompileSwitch.LIZ().getAiCreationLoraSupport()) {
                            z = true;
                        }
                        infiniComposer.pack(new Function1<PackComposer, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$buildLivePhotoPack$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PackComposer packComposer) {
                                String effectId;
                                Effect effect;
                                PackComposer pack = packComposer;
                                Intrinsics.checkNotNullParameter(pack, "$this$pack");
                                ClipComposer clipComposerLIZLLL = AICreationQueueServiceImpl.LIZLLL(aIGenerationLivePhotoInfo, videoFileInfo, aICreationModel);
                                AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo2 = aIGenerationLivePhotoInfo;
                                TEImageFactory.ImageInfo imageInfo2 = imageInfo;
                                AICreationModel aICreationModel2 = aICreationModel;
                                VEUtils.VEVideoFileInfo vEVideoFileInfo = videoFileInfo;
                                ClipComposer clipComposer = new ClipComposer();
                                clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
                                String imagePath2 = aIGenerationLivePhotoInfo2.getImagePath();
                                Intrinsics.checkNotNull(imagePath2);
                                clipComposer.setFileUri(imagePath2);
                                String imagePath3 = aIGenerationLivePhotoInfo2.getImagePath();
                                Intrinsics.checkNotNull(imagePath3);
                                clipComposer.setFileUrl(imagePath3);
                                clipComposer.setOriginWidth(imageInfo2.getWidth());
                                clipComposer.setOriginHeight(imageInfo2.getHeight());
                                clipComposer.setOriginOrientation(0);
                                clipComposer.setOriginRotation(0);
                                clipComposer.setFastImport(false);
                                clipComposer.setNeedTranscode(false);
                                clipComposer.setType(InfiniResourceMode.IMAGE);
                                clipComposer.setDuration((int) UGCLoraLivePhotoImageDuration.INSTANCE.getConfig().getPhotoDuration());
                                if (aICreationModel2 != null && (effect = aICreationModel2.getEffect()) != null) {
                                    effectId = effect.getEffectId();
                                } else {
                                    effectId = null;
                                }
                                clipComposer.setAigcEffectId(effectId);
                                clipComposer.setStartTime(0);
                                clipComposer.setEndTime(clipComposer.getDuration());
                                clipComposer.setStartTimeInTrack(vEVideoFileInfo.duration);
                                clipComposer.setEndTimeInTrack(vEVideoFileInfo.duration + clipComposer.getDuration());
                                clipComposer.setOriginFps(vEVideoFileInfo.fps);
                                clipComposer.setOriginBitrate(vEVideoFileInfo.bitrate);
                                clipComposer.setLivePhoto(true);
                                if (z) {
                                    clipComposerLIZLLL.setEndTimeInTrack(clipComposerLIZLLL.getDuration());
                                    Boolean bool = Boolean.TRUE;
                                    clipComposerLIZLLL.setEnable(bool);
                                    clipComposerLIZLLL.setClipCropLeftTopPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ())));
                                    clipComposerLIZLLL.setClipCropRightBottomPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL())));
                                    clipComposerLIZLLL.setEndTransition(null);
                                    pack.addClip(clipComposerLIZLLL);
                                    clipComposer.setDuration(AVExternalServiceImpl.LIZ().abTestService().getLivePhotoImageShowDuration());
                                    clipComposer.setStartTime(0);
                                    clipComposer.setEndTime(clipComposer.getDuration());
                                    clipComposer.setStartTimeInTrack(clipComposerLIZLLL.getEndTimeInTrack());
                                    clipComposer.setEndTimeInTrack(clipComposer.getStartTimeInTrack() + clipComposer.getDuration());
                                    clipComposer.setEnable(bool);
                                    clipComposer.setEndTransition(null);
                                    pack.addClip(clipComposer);
                                    ClipComposer clipComposerLIZLLL2 = AICreationQueueServiceImpl.LIZLLL(aIGenerationLivePhotoInfo, videoFileInfo, aICreationModel);
                                    clipComposerLIZLLL2.setStartTimeInTrack(clipComposer.getEndTimeInTrack());
                                    clipComposerLIZLLL2.setEndTimeInTrack(clipComposerLIZLLL2.getStartTimeInTrack() + clipComposerLIZLLL2.getDuration());
                                    clipComposerLIZLLL2.setEnable(Boolean.FALSE);
                                    clipComposerLIZLLL2.setClipCropLeftTopPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ())));
                                    clipComposerLIZLLL2.setClipCropRightBottomPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL())));
                                    clipComposerLIZLLL2.setEndTransition(null);
                                    pack.addClip(clipComposerLIZLLL2);
                                } else {
                                    pack.addClip(clipComposerLIZLLL);
                                    pack.addClip(clipComposer);
                                }
                                pack.livePhoto(new ALambdaS85S0201000_37(clipComposerLIZLLL, clipComposer, iLIZJ, 3));
                                pack.aiCreationComposer(new ALambdaS893S0100000_9(aICreationModel, 443));
                                pack.setType(InfiniPackMode.SINGLE_VIDEO);
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        iLIZJ = 0;
                    }
                    z = false;
                    infiniComposer.pack(new Function1<PackComposer, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$buildLivePhotoPack$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(PackComposer packComposer) {
                            String effectId;
                            Effect effect;
                            PackComposer pack = packComposer;
                            Intrinsics.checkNotNullParameter(pack, "$this$pack");
                            ClipComposer clipComposerLIZLLL = AICreationQueueServiceImpl.LIZLLL(aIGenerationLivePhotoInfo, videoFileInfo, aICreationModel);
                            AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo2 = aIGenerationLivePhotoInfo;
                            TEImageFactory.ImageInfo imageInfo2 = imageInfo;
                            AICreationModel aICreationModel2 = aICreationModel;
                            VEUtils.VEVideoFileInfo vEVideoFileInfo = videoFileInfo;
                            ClipComposer clipComposer = new ClipComposer();
                            clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
                            String imagePath2 = aIGenerationLivePhotoInfo2.getImagePath();
                            Intrinsics.checkNotNull(imagePath2);
                            clipComposer.setFileUri(imagePath2);
                            String imagePath3 = aIGenerationLivePhotoInfo2.getImagePath();
                            Intrinsics.checkNotNull(imagePath3);
                            clipComposer.setFileUrl(imagePath3);
                            clipComposer.setOriginWidth(imageInfo2.getWidth());
                            clipComposer.setOriginHeight(imageInfo2.getHeight());
                            clipComposer.setOriginOrientation(0);
                            clipComposer.setOriginRotation(0);
                            clipComposer.setFastImport(false);
                            clipComposer.setNeedTranscode(false);
                            clipComposer.setType(InfiniResourceMode.IMAGE);
                            clipComposer.setDuration((int) UGCLoraLivePhotoImageDuration.INSTANCE.getConfig().getPhotoDuration());
                            if (aICreationModel2 != null && (effect = aICreationModel2.getEffect()) != null) {
                                effectId = effect.getEffectId();
                            } else {
                                effectId = null;
                            }
                            clipComposer.setAigcEffectId(effectId);
                            clipComposer.setStartTime(0);
                            clipComposer.setEndTime(clipComposer.getDuration());
                            clipComposer.setStartTimeInTrack(vEVideoFileInfo.duration);
                            clipComposer.setEndTimeInTrack(vEVideoFileInfo.duration + clipComposer.getDuration());
                            clipComposer.setOriginFps(vEVideoFileInfo.fps);
                            clipComposer.setOriginBitrate(vEVideoFileInfo.bitrate);
                            clipComposer.setLivePhoto(true);
                            if (z) {
                                clipComposerLIZLLL.setEndTimeInTrack(clipComposerLIZLLL.getDuration());
                                Boolean bool = Boolean.TRUE;
                                clipComposerLIZLLL.setEnable(bool);
                                clipComposerLIZLLL.setClipCropLeftTopPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ())));
                                clipComposerLIZLLL.setClipCropRightBottomPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL())));
                                clipComposerLIZLLL.setEndTransition(null);
                                pack.addClip(clipComposerLIZLLL);
                                clipComposer.setDuration(AVExternalServiceImpl.LIZ().abTestService().getLivePhotoImageShowDuration());
                                clipComposer.setStartTime(0);
                                clipComposer.setEndTime(clipComposer.getDuration());
                                clipComposer.setStartTimeInTrack(clipComposerLIZLLL.getEndTimeInTrack());
                                clipComposer.setEndTimeInTrack(clipComposer.getStartTimeInTrack() + clipComposer.getDuration());
                                clipComposer.setEnable(bool);
                                clipComposer.setEndTransition(null);
                                pack.addClip(clipComposer);
                                ClipComposer clipComposerLIZLLL2 = AICreationQueueServiceImpl.LIZLLL(aIGenerationLivePhotoInfo, videoFileInfo, aICreationModel);
                                clipComposerLIZLLL2.setStartTimeInTrack(clipComposer.getEndTimeInTrack());
                                clipComposerLIZLLL2.setEndTimeInTrack(clipComposerLIZLLL2.getStartTimeInTrack() + clipComposerLIZLLL2.getDuration());
                                clipComposerLIZLLL2.setEnable(Boolean.FALSE);
                                clipComposerLIZLLL2.setClipCropLeftTopPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ())));
                                clipComposerLIZLLL2.setClipCropRightBottomPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL())));
                                clipComposerLIZLLL2.setEndTransition(null);
                                pack.addClip(clipComposerLIZLLL2);
                            } else {
                                pack.addClip(clipComposerLIZLLL);
                                pack.addClip(clipComposer);
                            }
                            pack.livePhoto(new ALambdaS85S0201000_37(clipComposerLIZLLL, clipComposer, iLIZJ, 3));
                            pack.aiCreationComposer(new ALambdaS893S0100000_9(aICreationModel, 443));
                            pack.setType(InfiniPackMode.SINGLE_VIDEO);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
        infiniComposer.setEnterFrom("aigc_sync_image");
        return infiniComposer;
    }

    public static final AigcInfoModel LJIJI(int i, String str, String str2) {
        AigcInfoModel aigcInfoModel = new AigcInfoModel(new AIGCMobParams(new AIGCCoreMobParams("", "", null, null, null, null, null, null), new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L)), null, null, null);
        AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
        if (AILivePhotoEditToolbarExperiment.LIZIZ()) {
            aigcInfoModel.setAigcLivePhotoInfo(new AigcLivePhotoInfo(-1, str, null, 0, null, 0, 0, false, str2, null, i, "lora", true, false, false, null, null));
        }
        return aigcInfoModel;
    }

    public static Map LJJI(int i, boolean z, boolean z2) {
        Lazy lazy = AICreationQueueKeva.LIZ;
        List<AICreationTaskInfo> listLIZIZ = AICreationQueueKeva.LIZIZ(Integer.valueOf(i));
        if (i == 0) {
            AICreationQueueMobHelper.LJIIJ(listLIZIZ, true);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AICreationTaskInfo aICreationTaskInfo : listLIZIZ) {
            if ((aICreationTaskInfo.getTaskStatus() == 0 || aICreationTaskInfo.getTaskStatus() == 1 || z2) && StringExtKt.isNotNullOrEmpty(aICreationTaskInfo.getTaskId())) {
                linkedHashMap.put(aICreationTaskInfo.getTaskId(), aICreationTaskInfo);
            }
            int size = linkedHashMap.size();
            LIZ.getClass();
            if (size >= ((Number) LIZJ.getValue()).intValue() && !z) {
                break;
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final List<String> getPreloadImageList(List<String> multiImageUrlList, String effectId, String taskId) {
        Intrinsics.checkNotNullParameter(multiImageUrlList, "multiImageUrlList");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        if (!multiImageUrlList.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(multiImageUrlList, 10));
            Iterator<T> it = multiImageUrlList.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LIZ.getClass();
                String strLJIIL = LJIIL(i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LJIIIIZZ(effectId, taskId));
                sb.append(strLJIIL);
                arrayList.add(StringBuilderCache.release(sb));
                i = i2;
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlinx.coroutines.Job] */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean tryEnterPortraitManagePage(Context context, String taskId, String modelId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        if (context == null) {
            return false;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, context);
            return false;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433621(context, new Ref.BooleanRef(), objectRef, modelId, taskId, null), 3, null);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlinx.coroutines.Job] */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean tryEnterPortraitManagePageForMultiPortrait(Context context, String taskId, String modelId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        if (context == null) {
            return false;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, context);
            return false;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433631(context, new Ref.BooleanRef(), objectRef, taskId, modelId, null), 3, null);
        return true;
    }

    public static void LIZ(CreationData creationData, String name, String effectId) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (name.length() == 0) {
            return;
        }
        if (!AigcLoraBannerSupportMsgEffect.LIZ.contains(effectId) && !AigcUgcFusionCommonEffectId.LIZ.contains(effectId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(StringsKt__StringsJVMKt.replace$default(name, " ", "", false, 4, (Object) null));
            String strRelease = StringBuilderCache.release(sb);
            PublishModel publishModel = creationData.getPublishModel();
            if (publishModel.getTextExtra() == null) {
                publishModel.setTextExtra(new ArrayList());
            }
            String fixChain = publishModel.getFixChain();
            if (fixChain != null && StringsKt__StringsJVMKt.startsWith$default(fixChain, strRelease, false, 2, null)) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            String fixChain2 = publishModel.getFixChain();
            String str = " ";
            if (fixChain2 == null) {
                fixChain2 = " ";
            }
            sb2.append(fixChain2);
            publishModel.setFixChain(StringBuilderCache.release(sb2));
            publishModel.setDisableDeleteTitleChain(false);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            String text = publishModel.getText();
            if (text != null) {
                str = text;
            }
            sb3.append(str);
            publishModel.setText(StringBuilderCache.release(sb3));
            for (TextExtraStruct textExtraStruct : publishModel.getTextExtra()) {
                textExtraStruct.setStart(textExtraStruct.getStart() + strRelease.length());
                textExtraStruct.setEnd(textExtraStruct.getEnd() + strRelease.length());
            }
            List<TextExtraStruct> textExtra = publishModel.getTextExtra();
            TextExtraStruct textExtraStruct2 = new TextExtraStruct();
            textExtraStruct2.setType(1);
            textExtraStruct2.setSubType(10);
            textExtraStruct2.setStart(0);
            textExtraStruct2.setEnd(strRelease.length() - 1);
            textExtra.add(textExtraStruct2);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("add effect name Challenge in queueService: ");
            sb4.append(name);
            C417920GKd.LIZ(StringBuilderCache.release(sb4));
            return;
        }
        C417920GKd.LIZ("ugc banner id return");
    }

    public static final ClipComposer LIZLLL(AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo, VEUtils.VEVideoFileInfo vEVideoFileInfo, AICreationModel aICreationModel) {
        String effectId;
        Effect effect;
        ClipComposer clipComposer = new ClipComposer();
        clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
        clipComposer.setType(InfiniResourceMode.VIDEO);
        String videoPath = aIGenerationLivePhotoInfo.getVideoPath();
        Intrinsics.checkNotNull(videoPath);
        clipComposer.setFileUri(videoPath);
        String videoPath2 = aIGenerationLivePhotoInfo.getVideoPath();
        Intrinsics.checkNotNull(videoPath2);
        clipComposer.setFileUrl(videoPath2);
        clipComposer.setOriginWidth(vEVideoFileInfo.width);
        clipComposer.setOriginHeight(vEVideoFileInfo.height);
        String zipPath = null;
        if (aICreationModel != null && (effect = aICreationModel.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        clipComposer.setAigcEffectId(effectId);
        clipComposer.setDuration(vEVideoFileInfo.duration);
        clipComposer.setStartTime(0);
        clipComposer.setEndTime(vEVideoFileInfo.duration);
        clipComposer.setStartTimeInTrack(0);
        clipComposer.setEndTimeInTrack(vEVideoFileInfo.duration);
        int i = vEVideoFileInfo.fps;
        if (i > 0) {
            clipComposer.setOriginFps(i);
        }
        clipComposer.setOriginBitrate(vEVideoFileInfo.bitrate);
        clipComposer.setOriginCodeId(vEVideoFileInfo.codec);
        Long lValueOf = Long.valueOf(UGCLoraLivePhotoImageDuration.INSTANCE.getConfig().getTransitionDuration());
        Boolean bool = Boolean.TRUE;
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        Effect effect2 = AlbumLivePhotoRepo.LIZJ;
        if (effect2 != null) {
            zipPath = effect2.getZipPath();
        }
        clipComposer.setEndTransition(new Triple<>(lValueOf, bool, zipPath));
        clipComposer.setLivePhoto(true);
        clipComposer.setInitVolume(1.0f);
        return clipComposer;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void showInnerPushFromPopView(Context context, int i, List<AICreationTaskInfo> taskList) {
        boolean z;
        String effectName;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        String retryScene;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        InterfaceC417670GJe pushManager;
        List<AICreationTaskInfo> listLIZ;
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        String savePath = null;
        List listLIZIZ = AICreationQueueKeva.LIZIZ(null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInnerPushFromPopView ");
        sb.append(taskList.size());
        sb.append('/');
        sb.append(listLIZIZ.size());
        sb.append(' ');
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        new Throwable();
        if (context != null && !taskList.isEmpty()) {
            C0GE0 c0ge0 = C0GE0.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showInnerPushFromPopView, completeSize: ");
            sb2.append(taskList.size());
            C1G59.LJIILJJIL(c0ge0, "ai_creation_async", StringBuilderCache.release(sb2));
            if (!AICreationQueryTaskShowInnerPushSwitch.INSTANCE.getEnable()) {
                C1G59.LJIILJJIL(c0ge0, "ai_creation_async", "showInnerPushFromPopView ab return");
                return;
            }
            if (C2268221DjV.LIZ().LJIILLIIL().isRecording()) {
                C1G59.LJIILJJIL(c0ge0, "ai_creation_async", "showInnerPushFromPopView isRecording");
                return;
            }
            AICreationTaskInfo aICreationTaskInfo = taskList.get(0);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("showInnerPushFromPopView, firstCompleteTask: taskId: ");
            sb3.append(aICreationTaskInfo.getTaskId());
            sb3.append(", taskStatus: ");
            sb3.append(aICreationTaskInfo.getTaskStatus());
            sb3.append(", draftId: ");
            sb3.append(aICreationTaskInfo.getDraftId());
            sb3.append(", from: ");
            sb3.append(aICreationTaskInfo.LJIILLIIL);
            C1G59.LJIILJJIL(c0ge0, "ai_creation_async", StringBuilderCache.release(sb3));
            if (aICreationTaskInfo.getTaskStatus() == 3 && aICreationTaskInfo.getAigcType() == 7) {
                C1G59.LJIILJJIL(c0ge0, "ai_creation_async", "showInnerPushFromPopView, firstCompleteTask is video template");
                AigcTemplateServiceImpl.LIZJ(context, aICreationTaskInfo);
                return;
            }
            if (!AIGCPushManagerImpl.LIZJ(aICreationTaskInfo)) {
                AICreationQueueMobHelper.LJIIIIZZ(aICreationTaskInfo, false, i);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("showInnerPushFromPopView, taskId: ");
                sb4.append(aICreationTaskInfo.getTaskId());
                C1G59.LJIILJJIL(c0ge0, "ai_creation_async", StringBuilderCache.release(sb4));
                return;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) aICreationTaskInfo.getEffectName(), (CharSequence) "AI", false, 2, (Object) null)) {
                effectName = aICreationTaskInfo.getEffectName();
            } else {
                String string = context.getString(R.string.__res_0x7f111ee0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                effectName = String.format(string, Arrays.copyOf(new Object[]{aICreationTaskInfo.getEffectName()}, 1));
                Intrinsics.checkNotNullExpressionValue(effectName, "format(...)");
            }
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftQueryService draftQueryService = C0GGK.LIZJ;
            AwemeDraft awemeDraftQueryDraft = draftQueryService.queryDraft(aICreationTaskInfo.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(309)));
            if (awemeDraftQueryDraft == null) {
                ArrayList arrayList = new ArrayList();
                if (((Boolean) AiEnableDeleteUnusedKeva.LIZ.getValue()).booleanValue()) {
                    C2268221DjV.LIZ().LJJLIIIJL();
                    List listQueryDrafts = draftQueryService.queryDrafts(BriefAwemeDraft.class, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(311)));
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listQueryDrafts, 10));
                    Iterator it = listQueryDrafts.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((BriefAwemeDraft) it.next()).LIZIZ());
                    }
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (pushManager = iAICreationQueueServiceAiCreationQueueService.getPushManager()) != null && (listLIZ = pushManager.LIZ(AICreationQueueKeva.LIZIZ(null))) != null) {
                        for (AICreationTaskInfo aICreationTaskInfo2 : listLIZ) {
                            if (!arrayList2.contains(aICreationTaskInfo2.getDraftId())) {
                                arrayList.add(aICreationTaskInfo2);
                            }
                        }
                    }
                } else {
                    arrayList.add(aICreationTaskInfo);
                }
                AICreationQueueServiceImpl aICreationQueueServiceImpl = LIZ;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((AICreationTaskInfo) it2.next()).getTaskId());
                }
                aICreationQueueServiceImpl.clearTaskInfo(arrayList3);
                C1G59.LJIILJJIL(C0GE0.LIZIZ, "ai_creation_async", "showInnerPushFromPopView, firstCompleteTask draft is null");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    AICreationTaskInfo aICreationTaskInfo3 = (AICreationTaskInfo) it3.next();
                    linkedHashMap.put(aICreationTaskInfo3.getTaskId(), Integer.valueOf(aICreationTaskInfo3.getAigcType()));
                    linkedHashMap2.put(aICreationTaskInfo3.getDraftId(), aICreationTaskInfo3.getTaskId());
                }
                LIZ.cancelRunningTasks(linkedHashMap, linkedHashMap2);
                return;
            }
            LimitedSizeMap<String, AICreationTaskInfo> limitedSizeMap = AIGCPushManagerImpl.LIZIZ;
            if (limitedSizeMap.containsKey(aICreationTaskInfo.getTaskId())) {
                C1G59.LJIILJJIL(c0ge0, "ai_creation_async", "alreadyShowInnerPushFromPopView, taskId: " + aICreationTaskInfo.getTaskId());
                return;
            }
            limitedSizeMap.put(aICreationTaskInfo.getTaskId(), aICreationTaskInfo);
            if (AIGCRetryConfig.LIZ()) {
                AICreationEditModel aICreationModel = LIZ.getAICreationModel(awemeDraftQueryDraft);
                if (aICreationModel != null) {
                    retryScene = aICreationModel.getRetryScene();
                } else {
                    retryScene = null;
                }
                if (Intrinsics.areEqual(retryScene, "custom_ugc_lora")) {
                    effectName = "AI 写真";
                }
            }
            if (AIGCRetryConfig.LIZ() && aICreationTaskInfo.getTaskStatus() == -1) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(effectName);
                sb5.append("制作失败");
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCPushManagerImpl$showInnerPushFromPopView$1(context, awemeDraftQueryDraft, aICreationTaskInfo, StringBuilderCache.release(sb5), "点击查看并重新制作", taskList, i, null), 3, null);
                return;
            }
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraftQueryDraft.LJJLIIIIJ();
            if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
                savePath = aiCreationEditModel.getCoverPath();
            }
            String coverPath = aICreationTaskInfo.getCoverPath();
            if (!StringExtKt.isNotNullOrEmpty(savePath)) {
                if (!StringExtKt.isNotNullOrEmpty(coverPath)) {
                    savePath = aICreationTaskInfo.getSavePath();
                    coverPath = savePath;
                }
            } else {
                coverPath = savePath;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(effectName);
            sb6.append(AICreationQueuePushText.LJ);
            AIGCPushManagerImpl.LIZLLL(awemeDraftQueryDraft, aICreationTaskInfo, coverPath, StringBuilderCache.release(sb6), AICreationQueuePushText.LJFF, context, taskList, aICreationTaskInfo, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x039b A[LOOP:2: B:155:0x0399->B:156:0x039b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9 A[PHI: r18
      0x00c9: PHI (r18v7 java.lang.Integer) = (r18v0 java.lang.Integer), (r18v8 java.lang.Integer) binds: [B:48:0x00e5, B:39:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0126  */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean changeToClientRenderAIGCDraftAndOpen(android.app.Activity r52, java.lang.String r53, java.lang.String r54) {
        /*
            Method dump skipped, instructions count: 1321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.changeToClientRenderAIGCDraftAndOpen(android.app.Activity, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0454 A[PHI: r104
      0x0454: PHI (r104v1 boolean) = (r104v0 boolean), (r104v3 boolean) binds: [B:162:0x0450, B:112:0x0325] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0461  */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean restoreEffectEnvAndOpenAIGCDraft(android.app.Activity r107, java.lang.String r108, boolean r109) {
        /*
            Method dump skipped, instructions count: 1143
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.restoreEffectEnvAndOpenAIGCDraft(android.app.Activity, java.lang.String, boolean):boolean");
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void mobDeleteTask(int i, int i2, List<Integer> aigcTypeList, List<String> propList) {
        Intrinsics.checkNotNullParameter(aigcTypeList, "aigcTypeList");
        Intrinsics.checkNotNullParameter(propList, "propList");
        AICreationQueueMobHelper.LIZIZ(i, i2, aigcTypeList, propList);
    }

    public static Map LJJ(int i, List list, boolean z, boolean z2) {
        Map mapLJJI = LJJI(i, z, z2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) mapLJJI).entrySet()) {
            if (list.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean noticeEnterEditPage(Context context, String aigcType, Uri noticeScheme, C0GNG c0gng) {
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        Intrinsics.checkNotNullParameter(noticeScheme, "noticeScheme");
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("noticeEnterEditPage start noticeScheme=");
        sb.append(noticeScheme);
        C1G59.LJIILJJIL(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
        if (context != null && Intrinsics.areEqual(aigcType, "ai_tmpl")) {
            return AsyncTemplateUtilKt.LIZLLL(context, noticeScheme, c0gng);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void updateDraftForMultiPostProcess(String draftId, C0GD1 c0gd1, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(null, "postGetter");
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update draft start, ");
        sb.append(draftId);
        C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new C2433641(draftId, null, function1, function12, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.aweme.draft.model.AwemeDraft] */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean tryEnterEditPageWithDraftNew(Context context, AICreationTaskInfo taskInfo, final C0GNG c0gng, boolean z) {
        ?? QueryDraft;
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        C417680GJf c417680GJfLIZJ;
        C0GNS c0gnsAigcPerfMonitorService;
        C417680GJf c417680GJfLIZJ2;
        AICreationQueueInfo aiCreationQueueInfo;
        C0GNS c0gnsAigcPerfMonitorService2;
        C417680GJf c417680GJfLIZJ3;
        boolean z2;
        IAVDraftService iAVDraftServiceDraftService;
        IDraftQueryService queryService;
        C0GNS c0gnsAigcPerfMonitorService3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orNull2 = companion.getOrNull();
        if (orNull2 != null && (c0gnsAigcPerfMonitorService3 = orNull2.aigcPerfMonitorService()) != null) {
            c0gnsAigcPerfMonitorService3.stepConcurrentStartAndReport("tools_aigc_core_ai_post_process_all", "query_draft", c0gng, null, null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IExternalService orNull3 = companion.getOrNull();
        Integer numValueOf = null;
        if (orNull3 != null && (iAVDraftServiceDraftService = orNull3.draftService()) != null && (queryService = iAVDraftServiceDraftService.getQueryService()) != null) {
            QueryDraft = queryService.queryDraft(taskInfo.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(292)));
        } else {
            QueryDraft = 0;
        }
        objectRef.element = QueryDraft;
        if (c0gng != 0) {
            c0gng.LJII(QueryDraft);
        }
        if (c0gng != 0 && (c417680GJfLIZJ3 = c0gng.LIZJ()) != null) {
            if (objectRef.element != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c417680GJfLIZJ3.LIZJ = z2;
        }
        IExternalService orNull4 = companion.getOrNull();
        if (orNull4 != null && (c0gnsAigcPerfMonitorService2 = orNull4.aigcPerfMonitorService()) != null) {
            c0gnsAigcPerfMonitorService2.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_draft", c0gng, null, AFLambdaS362S0000000_9.get$arr$(291));
        }
        if (objectRef.element == 0 || (orNull = companion.getOrNull()) == null || (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) == null || iAICreationQueueServiceAiCreationQueueService.hasPublishFinish((AwemeDraft) objectRef.element) || iAICreationQueueServiceAiCreationQueueService.isPrePublishDraft((AwemeDraft) objectRef.element)) {
            return false;
        }
        CreationData creationDataLIZJ = CreationDataDraftExtKt.LIZJ((AwemeDraft) objectRef.element, "ai_queue", null, null);
        if (creationDataLIZJ != null && (editorData = creationDataLIZJ.getEditorData()) != null && (packData = editorData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(creationDataLIZJ);
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
                numValueOf = Integer.valueOf(aiCreationQueueInfo.getStatus());
            }
            if (C0GO5.LJFF(aigcLivePhotoInfoLJJIIJ, numValueOf) < 3 && taskInfo.getTaskStatus() < 3) {
                if (c0gng != 0 && (c417680GJfLIZJ2 = c0gng.LIZJ()) != null) {
                    c417680GJfLIZJ2.LIZLLL = false;
                }
                if (!NetworkStateManager.getInstance().LIZ()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, context);
                    IExternalService orNull5 = companion.getOrNull();
                    if (orNull5 != null && (c0gnsAigcPerfMonitorService = orNull5.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(295));
                    }
                    return true;
                }
                AICreationQueueMobHelper.LJIIJJI(taskInfo, 3);
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                c1883160yzn.LIZJ = "加载中";
                c1883160yzn.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$dialog$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$dialog$1$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$dialog$1$1 aICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$dialog$1$1, View view) {
                        C0GNS c0gnsAigcPerfMonitorService4;
                        Job job = objectRef2.element;
                        String simpleName = null;
                        if (job == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("job");
                        } else {
                            Job job2 = job;
                            if (job2 != null) {
                                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                            }
                        }
                        IExternalService orNull6 = IExternalService.Companion.getOrNull();
                        if (orNull6 != null && (c0gnsAigcPerfMonitorService4 = orNull6.aigcPerfMonitorService()) != null) {
                            c0gnsAigcPerfMonitorService4.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(300));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(aICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$dialog$1$1.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$dialog$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder);
                interfaceC679930QeyLIZ.show();
                objectRef2.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationQueueServiceImpl$tryEnterEditPageWithDraftNew$result$1$2(taskInfo, c0gng, interfaceC679930QeyLIZ, objectRef2, objectRef, context, z, jCurrentTimeMillis, null), 3, null);
                return true;
            }
            if (c0gng != 0 && (c417680GJfLIZJ = c0gng.LIZJ()) != null) {
                c417680GJfLIZJ.LIZLLL = true;
            }
            LJJII(c0gng, objectRef);
            C0TQ4 c0tq4 = C0TQ4.LIZ;
            T t2 = objectRef.element;
            Intrinsics.checkNotNull(t2);
            c0tq4.LIZIZ(context, (AwemeDraft) t2, new DraftLoadFrom(18, true), null, null);
            if (z && AigcUgcFusionMainConfig.LIZ()) {
                AICreationQueueServiceImpl aICreationQueueServiceImpl = LIZ;
                String taskId = taskInfo.getTaskId();
                aICreationQueueServiceImpl.getClass();
                LJJIFFI(taskId);
            }
            return true;
        }
        AICreationQueueMobHelper.LJ(false, taskInfo, -100015, "notice click open draft error", 0L, 48);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void queryTask(String querySource, int i, C0GNG c0gng, Function1<? super Map<String, AICreationTaskInfo>, Unit> function1, Function0<Unit> function0) throws JSONException {
        Intrinsics.checkNotNullParameter(querySource, "querySource");
        Keva kevaLIZJ = AICreationQueueKeva.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ai_creation_queue_task_time-");
        sb.append(AICreationQueueKeva.LIZLLL());
        long j = kevaLIZJ.getLong(StringBuilderCache.release(sb), 0L);
        if (System.currentTimeMillis() - j <= ((Number) LIZLLL.getValue()).intValue() && j > 0) {
            C0GE0 c0ge0 = C0GE0.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("query task not allow, interval:");
            sb2.append(System.currentTimeMillis() - j);
            C1G59.LJII(c0ge0, "ai_creation_async", StringBuilderCache.release(sb2));
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        LJIJJLI(querySource, LJJI(i, true, false), i, c0gng, false, function1, function0);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean openDraft(Context context, Long l, String draftId, List<String> list, String enterMethod) {
        AICreationEditModel aICreationModel;
        AICreationQueueInfo aiCreationQueueInfo;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("editDraft start, ");
        sb.append(draftId);
        C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
        C2268221DjV.LIZ().LJJIIZ();
        AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(draftId);
        if (awemeDraftQueryDraft != null && (aICreationModel = getAICreationModel(awemeDraftQueryDraft)) != null && (aiCreationQueueInfo = aICreationModel.getAiCreationQueueInfo()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("editDraft, ");
            sb2.append(draftId);
            sb2.append(", status:");
            sb2.append(aiCreationQueueInfo.getStatus());
            C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb2));
            int status = aiCreationQueueInfo.getStatus();
            if (status != -1) {
                if (status != 1) {
                    if (status == 3 || status == 4 || status == 5) {
                        aiCreationQueueInfo.setEnterEditMethod(enterMethod);
                        C0TQ4.LIZ.LIZIZ(context, awemeDraftQueryDraft, new DraftLoadFrom(18, true), null, null);
                        return true;
                    }
                } else if (list != null) {
                    aiCreationQueueInfo.setImageUrl(list);
                    aiCreationQueueInfo.setEnterEditMethod(enterMethod);
                    if (l != null) {
                        aiCreationQueueInfo.setCreateTime(l.longValue());
                    }
                    C0TQ4.LIZ.LIZIZ(context, awemeDraftQueryDraft, new DraftLoadFrom(18, true), null, null);
                    return true;
                }
            } else if (AIGCRetryConfig.LIZ()) {
                aiCreationQueueInfo.setEnterEditMethod(enterMethod);
                if (Intrinsics.areEqual("generate_notification", enterMethod)) {
                    InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraftQueryDraft.LJJLIIIIJ();
                    if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                        editPageSlideEffectMobModel.setAigcCreateWay("push_retry");
                    }
                }
                C0TQ4.LIZ.LIZIZ(context, awemeDraftQueryDraft, new DraftLoadFrom(18, true), null, null);
                return true;
            }
        }
        return false;
    }

    public static AigcMedia LJIILIIL(List list, String str, AigcMedia aigcMedia, boolean z, boolean z2, boolean z3) {
        AigcMedia aigcMedia2 = (AigcMedia) CollectionsKt___CollectionsKt.first(list);
        AigcMedia aigcMedia3 = null;
        if (!AigcUgcFusionMainConfig.LIZ() && FileUtils.LIZJ(str) && str != null) {
            aigcMedia3 = new AigcMedia("image", str, null, null, null, null, null);
        }
        if (!z3) {
            return aigcMedia2;
        }
        if (!z2) {
            if (aigcMedia3 != null) {
                return aigcMedia3;
            }
            return aigcMedia2;
        }
        if (!z) {
            if (aigcMedia3 == null) {
                if (aigcMedia != null) {
                    return aigcMedia;
                }
            } else {
                return aigcMedia3;
            }
        }
        return aigcMedia2;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0198  */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean changeToNormalLivePhotoDraftAndOpen(android.app.Activity r45, java.lang.String r46, java.util.List<com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo> r47, java.lang.String r48, java.lang.String r49, java.lang.String r50) {
        /*
            Method dump skipped, instructions count: 948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.changeToNormalLivePhotoDraftAndOpen(android.app.Activity, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean changeToNormalVideoDraftAndOpen(Activity activity, String draftId, String videoPath, String coverPath, String enterMethod, String str) {
        String str2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationQueueInfo aiCreationQueueInfo;
        String taskId;
        AICreationQueueInfo aiCreationQueueInfo2;
        InfiniEditEffectData editPageEffectData;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        String effectListString;
        Integer numValueOf;
        String effectId;
        String strLJIIJ;
        String strLJJ;
        String string;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        List<String> music;
        List<String> rawMediaList;
        String nleString;
        AICreationQueueInfo aiCreationQueueInfo3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C2268221DjV.LIZ().LJJLIIIJL();
        AwemeDraft awemeDraftQueryDraft = C0GGK.LIZJ.queryDraft(draftId, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(251)));
        if (awemeDraftQueryDraft == null) {
            return false;
        }
        String extra = null;
        CreationData creationDataLIZJ = CreationDataDraftExtKt.LIZJ(awemeDraftQueryDraft, "ai_dance_update", null, null);
        if (creationDataLIZJ == null) {
            return false;
        }
        AVMusic music2 = creationDataLIZJ.getEditorData().getAudioData().getMusic();
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData2 = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null) {
            C0GE0 c0ge0 = C0GE0.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeToNormalVideoDraftAndOpen effect: ");
            Effect effect = editPageSlideEffectMobModel2.getEffect();
            if (effect == null || (effectListString = effect.getEffectId()) == null) {
                effectListString = editPageSlideEffectMobModel2.getEffectListString();
            }
            sb.append(effectListString);
            sb.append('}');
            C1G59.LJII(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(creationDataLIZJ);
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel2.getAiCreationEditModel();
            if (aiCreationEditModel != null && (aiCreationQueueInfo3 = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
                numValueOf = Integer.valueOf(aiCreationQueueInfo3.getStatus());
            } else {
                numValueOf = null;
            }
            int iLJFF = C0GO5.LJFF(aigcLivePhotoInfoLJJIIJ, numValueOf);
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
            if (infiniPackData2 != null && (nleString = infiniPackData2.getNleString()) != null && nleString.length() != 0) {
                if (iLJFF == 4 || iLJFF == 5) {
                    C0TQ4.LIZ.LIZIZ(activity, awemeDraftQueryDraft, new DraftLoadFrom(18, true), null, null);
                    C1G59.LJII(c0ge0, "ai_creation_async", "enterEditDraftPage 1");
                    return true;
                }
            } else {
                CreativeMonitorExperiment.LJII("ai_draft_crash", new ALambdaS482S0200000_9(creationDataLIZJ, editPageSlideEffectMobModel2, 78));
            }
            editPageSlideEffectMobModel2.setAICreationProp(false);
            AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel2.getAiCreationEditModel();
            if (aiCreationEditModel2 != null && (rawMediaList = aiCreationEditModel2.getRawMediaList()) != null && C1748690vUu.LIZIZ(rawMediaList)) {
                editPageSlideEffectMobModel2.setAICreationForSave(false);
            }
            Effect effect2 = editPageSlideEffectMobModel2.getEffect();
            if (effect2 != null && (music = effect2.getMusic()) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music);
            } else {
                str2 = null;
            }
            RecordPropModel recordPropModel = creationDataLIZJ.getRecordPropModel();
            String customizedPropId = editPageSlideEffectMobModel2.getCustomizedPropId();
            if (customizedPropId == null) {
                customizedPropId = editPageSlideEffectMobModel2.getEffectListString();
            }
            recordPropModel.setPropId(customizedPropId);
            RecordSegmentStickerModel[] recordSegmentStickerModelArr = new RecordSegmentStickerModel[1];
            String customizedPropId2 = editPageSlideEffectMobModel2.getCustomizedPropId();
            if (customizedPropId2 == null) {
                customizedPropId2 = editPageSlideEffectMobModel2.getEffectListString();
            }
            Effect effect3 = editPageSlideEffectMobModel2.getEffect();
            if (effect3 != null) {
                effectId = effect3.getEffectId();
            } else {
                effectId = null;
            }
            Effect effect4 = editPageSlideEffectMobModel2.getEffect();
            if (effect4 != null) {
                strLJIIJ = C418540GMn.LJIIJ(effect4);
            } else {
                strLJIIJ = null;
            }
            Effect effect5 = editPageSlideEffectMobModel2.getEffect();
            if (effect5 != null) {
                strLJJ = C418540GMn.LJJ(effect5);
            } else {
                strLJJ = null;
            }
            Effect effect6 = editPageSlideEffectMobModel2.getEffect();
            if (effect6 != null) {
                extra = effect6.getExtra();
            }
            recordSegmentStickerModelArr[0] = new RecordSegmentStickerModel(customizedPropId2, effectId, strLJIIJ, strLJJ, Float.valueOf(C699860RQn.LIZ(-1.0f, extra)), null, null);
            recordPropModel.setRecordStickerModel(new RecordStickerModel(CollectionsKt__CollectionsKt.mutableListOf(recordSegmentStickerModelArr)));
            creationDataLIZJ.getPublishModel().setCoverImagePath(coverPath);
            CoverImgModel coverImgModel = creationDataLIZJ.getPublishModel().getCoverImgModel();
            if (coverImgModel != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                aigcLoraCoverImgModel.setAigcResultImg(coverPath);
            }
            creationDataLIZJ.setShootModel(new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null));
            creationDataLIZJ.getEditReportModel().setEnterMethod(enterMethod);
            creationDataLIZJ.getEditReportModel().setContentSource("upload");
            creationDataLIZJ.getEditReportModel().setRealFromDraft(true);
            StickerInfo stickerInfo = creationDataLIZJ.getStickerInfo();
            Effect effect7 = editPageSlideEffectMobModel2.getEffect();
            if (effect7 != null) {
                string = Integer.valueOf(effect7.getProvider()).toString();
            } else {
                string = null;
            }
            stickerInfo.setPropProvider(string);
        } else {
            str2 = null;
        }
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(videoPath);
        C0GE0 c0ge02 = C0GE0.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("changeToNormalVideoDraftAndOpen videoInfo:");
        sb2.append(videoFileInfo);
        C1G59.LJII(c0ge02, "ai_creation_async", StringBuilderCache.release(sb2));
        InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
        if (infiniPackData3 != null && (editPageEffectData = infiniPackData3.getEditPageEffectData()) != null) {
            editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel();
        } else {
            editPageSlideEffectMobModel = null;
        }
        InfiniComposer infiniComposer = new InfiniComposer();
        infiniComposer.setEnterFrom("ai_dance_queue");
        infiniComposer.pack(new ALambdaS6S2300000_9(videoPath, videoFileInfo, creationDataLIZJ, editPageSlideEffectMobModel, str, 1));
        if (str2 != null && StringExtKt.isNotNullOrEmpty(str2)) {
            infiniComposer.audio(new ALambdaS60S1000000_9(str2, 24));
        } else if (music2 != null) {
            infiniComposer.audio(new ALambdaS893S0100000_9(music2, 448));
        } else {
            infiniComposer.audio(AFLambdaS362S0000000_9.get$arr$(252));
        }
        C1G59.LJII(C0GFS.LIZIZ, "ai_creation_async", "content_source: " + creationDataLIZJ.getEditReportModel().getContentSource() + " is_default_prop: " + creationDataLIZJ.getRecordPropModel().isDefaultProp());
        if (editPageSlideEffectMobModel != null) {
            AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel3 != null && (aiCreationQueueInfo2 = aiCreationEditModel3.getAiCreationQueueInfo()) != null) {
                aiCreationQueueInfo2.setStatus(4);
            }
            AICreationEditModel aiCreationEditModel4 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel4 != null && (aiCreationQueueInfo = aiCreationEditModel4.getAiCreationQueueInfo()) != null && (taskId = aiCreationQueueInfo.getTaskId()) != null) {
                LIZ.updateTaskInfoStatus(CollectionsKt__CollectionsKt.arrayListOf(new AICreationTaskInfo(null, null, taskId, 4, null, 0, null, null, 0L, AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo, null, null, null, null, null, 0, 0, false, 16776691)));
            }
        }
        C754690TcG.LIZIZ(new ALambdaS534S0200000_9(infiniComposer, creationDataLIZJ, 26));
        C2268221DjV.LIZ().LJJIIJ().LIZIZ(activity, infiniComposer, creationDataLIZJ);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJLI(java.lang.String r47, java.util.Map r48, final int r49, X.C0GNG r50, boolean r51, final kotlin.jvm.functions.Function1 r52, final kotlin.jvm.functions.Function0 r53) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.LJIJJLI(java.lang.String, java.util.Map, int, X.0GNG, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final void queryTask(String querySource, List<String> taskIdList, int i, boolean z, boolean z2, C0GNG c0gng, Function1<? super Map<String, AICreationTaskInfo>, Unit> function1, Function0<Unit> function0) throws JSONException {
        Intrinsics.checkNotNullParameter(querySource, "querySource");
        Intrinsics.checkNotNullParameter(taskIdList, "taskIdList");
        LJIJJLI(querySource, LJJ(i, taskIdList, z, z2), i, c0gng, false, function1, function0);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final Object updateTask(String str, List<String> list, int i, boolean z, boolean z2, boolean z3, C0GNG c0gng, Continuation<? super Boolean> continuation) throws JSONException {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        LIZ.getClass();
        LJIJJLI(str, LJJ(i, list, z, z2), i, c0gng, z3, new Function1<Map<String, ? extends AICreationTaskInfo>, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateTask$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends AICreationTaskInfo> map) {
                Map<String, ? extends AICreationTaskInfo> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                Continuation<Boolean> continuation2 = safeContinuation;
                Boolean bool = Boolean.TRUE;
                Result.m1866constructorimpl(bool);
                continuation2.resumeWith(bool);
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateTask$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Continuation<Boolean> continuation2 = safeContinuation;
                Boolean bool = Boolean.FALSE;
                Result.m1866constructorimpl(bool);
                continuation2.resumeWith(bool);
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final Object updateDraftForPostProcess(String str, String str2, String str3, String str4, Effect effect, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12, Continuation<? super AwemeDraft> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update draft start, ");
        sb.append(str);
        C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AICreationQueueServiceImpl$updateDraftForPostProcess$2$1(str, str2, str3, effect, str4, cancellableContinuationImpl, null), 2, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean changeToMultiImagesDraftAndOpen(Activity activity, String draftId, List<String> imagePathList, String coverPath, String enterMethod, int i, Effect effect, String str) {
        String taskId;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String str2;
        AIGCUGCLORAData ugcLoraData;
        List<String> rawMediaList;
        String effectExtra;
        AICreationQueueInfo aiCreationQueueInfo;
        String taskId2;
        AICreationQueueInfo aiCreationQueueInfo2;
        AICreationEditModel aiCreationEditModel;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        AICreationEditModel aiCreationEditModel2;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
        AICreationEditModel aiCreationEditModel3;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        AICreationEditModel aiCreationEditModel4;
        AIGCUGCLORAData ugcLoraData2;
        String nleString;
        AICreationQueueInfo aiCreationQueueInfo3;
        Effect effect2;
        List<String> music;
        InfiniEditEffectData editPageEffectData3;
        AICreationQueueInfo aiCreationQueueInfo4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(imagePathList, "imagePathList");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(effect, "effect");
        C2268221DjV.LIZ().LJJLIIIJL();
        AwemeDraft awemeDraftQueryDraft = C0GGK.LIZJ.queryDraft(draftId, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(246)));
        if (awemeDraftQueryDraft == null) {
            return false;
        }
        AICreationEditModel aICreationModel = getAICreationModel(awemeDraftQueryDraft);
        if (aICreationModel == null || (aiCreationQueueInfo4 = aICreationModel.getAiCreationQueueInfo()) == null || (taskId = aiCreationQueueInfo4.getTaskId()) == null) {
            taskId = "";
        }
        AICreationTaskInfo aICreationTaskInfo = getAICreationTaskInfo(taskId);
        Integer numValueOf = null;
        CreationData creationDataLIZJ = CreationDataDraftExtKt.LIZJ(awemeDraftQueryDraft, "ai_dance_update", null, null);
        if (creationDataLIZJ == null) {
            return false;
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData3 = infiniPackData.getEditPageEffectData()) != null) {
            editPageSlideEffectMobModel = editPageEffectData3.getEditPageSlideEffectMobModel();
        } else {
            editPageSlideEffectMobModel = null;
        }
        AVMusic music2 = creationDataLIZJ.getEditorData().getAudioData().getMusic();
        if (editPageSlideEffectMobModel != null && (effect2 = editPageSlideEffectMobModel.getEffect()) != null && (music = effect2.getMusic()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music);
        } else {
            str2 = null;
        }
        if (editPageSlideEffectMobModel != null) {
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(creationDataLIZJ);
            AICreationEditModel aiCreationEditModel5 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel5 != null && (aiCreationQueueInfo3 = aiCreationEditModel5.getAiCreationQueueInfo()) != null) {
                numValueOf = Integer.valueOf(aiCreationQueueInfo3.getStatus());
            }
            int iLJFF = C0GO5.LJFF(aigcLivePhotoInfoLJJIIJ, numValueOf);
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
            if (infiniPackData2 != null && (nleString = infiniPackData2.getNleString()) != null && nleString.length() != 0) {
                if (iLJFF == 4 || iLJFF == 5 || (aICreationTaskInfo != null && aICreationTaskInfo.getTaskStatus() == 4)) {
                    C0TQ4.LIZ.LIZIZ(activity, awemeDraftQueryDraft, new DraftLoadFrom(18, true), null, null);
                    return true;
                }
            } else {
                CreativeMonitorExperiment.LJII("ai_draft_crash", new ALambdaS482S0200000_9(creationDataLIZJ, editPageSlideEffectMobModel, 76));
            }
            editPageSlideEffectMobModel.setAICreationProp(false);
            if (C418540GMn.LJJJIL(effect) && (aiCreationEditModel4 = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (ugcLoraData2 = aiCreationEditModel4.getUgcLoraData()) != null) {
                ugcLoraData2.setLoraUGC(Boolean.TRUE);
            }
            RecordPropModel recordPropModel = creationDataLIZJ.getRecordPropModel();
            String customizedPropId = editPageSlideEffectMobModel.getCustomizedPropId();
            if (customizedPropId == null) {
                customizedPropId = effect.getEffectId();
            }
            recordPropModel.setPropId(customizedPropId);
            RecordSegmentStickerModel[] recordSegmentStickerModelArr = new RecordSegmentStickerModel[1];
            String customizedPropId2 = editPageSlideEffectMobModel.getCustomizedPropId();
            if (customizedPropId2 == null) {
                customizedPropId2 = effect.getEffectId();
            }
            recordSegmentStickerModelArr[0] = new RecordSegmentStickerModel(customizedPropId2, effect.getEffectId(), C418540GMn.LJIIJ(effect), C418540GMn.LJJ(effect), Float.valueOf(C699860RQn.LIZ(-1.0f, effect.getExtra())), null, null);
            recordPropModel.setRecordStickerModel(new RecordStickerModel(CollectionsKt__CollectionsKt.mutableListOf(recordSegmentStickerModelArr)));
            creationDataLIZJ.getPublishModel().setCoverImagePath(coverPath);
            CoverImgModel coverImgModel = creationDataLIZJ.getPublishModel().getCoverImgModel();
            if (coverImgModel != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                aigcLoraCoverImgModel.setAigcResultImg(coverPath);
            }
            creationDataLIZJ.setShootModel(new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null));
            creationDataLIZJ.getEditReportModel().setEnterMethod(enterMethod);
            creationDataLIZJ.getEditReportModel().setContentSource("upload");
            creationDataLIZJ.getEditContextModel().setDisableAddThumbnail(Boolean.TRUE);
            creationDataLIZJ.getStickerInfo().setPropProvider(String.valueOf(effect.getProvider()));
        }
        InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
        if (infiniPackData3 != null && (editPageEffectData2 = infiniPackData3.getEditPageEffectData()) != null && (editPageSlideEffectMobModel3 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel3 = editPageSlideEffectMobModel3.getAiCreationEditModel()) != null) {
            ugcLoraData = aiCreationEditModel3.getUgcLoraData();
        } else {
            ugcLoraData = null;
        }
        InfiniPackData infiniPackData4 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
        if (infiniPackData4 != null && (editPageEffectData = infiniPackData4.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null) {
            rawMediaList = aiCreationEditModel2.getRawMediaList();
        } else {
            rawMediaList = null;
        }
        if (editPageSlideEffectMobModel != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            effectExtra = aiCreationEditModel.getEffectExtra();
        } else {
            effectExtra = null;
        }
        if (i == 6 || C418540GMn.LJJJJL(effect)) {
            LIZ(creationDataLIZJ, effect.getName(), effect.getEffectId());
        }
        InfiniComposer infiniComposer = new InfiniComposer();
        infiniComposer.setEnterFrom("ai_dance_queue");
        int size = imagePathList.size();
        int i2 = 0;
        while (i2 < size) {
            String str3 = imagePathList.get(i2);
            EditPageSlideEffectMobModel editPageSlideEffectMobModel4 = editPageSlideEffectMobModel;
            infiniComposer.pack(new ALambdaS0S3600000_9(str3, (String) TEImageFactory.getImageInfo(activity.getContentResolver(), str3), (TEImageFactory.ImageInfo) creationDataLIZJ, (CreationData) editPageSlideEffectMobModel4, (EditPageSlideEffectMobModel) effect, (Effect) str, effectExtra, (String) rawMediaList, (List<String>) ugcLoraData, (AIGCUGCLORAData) 0));
            i2++;
            editPageSlideEffectMobModel = editPageSlideEffectMobModel4;
        }
        if (str2 != null && StringExtKt.isNotNullOrEmpty(str2)) {
            infiniComposer.audio(new ALambdaS60S1000000_9(str2, 23));
        } else if (music2 != null) {
            infiniComposer.audio(new ALambdaS893S0100000_9(music2, 446));
        } else {
            infiniComposer.audio(AFLambdaS362S0000000_9.get$arr$(247));
        }
        C1G59.LJIILJJIL(C0GFS.LIZIZ, "ai_creation_async", O.C("content_source: ", creationDataLIZJ.getEditReportModel().getContentSource()));
        if (editPageSlideEffectMobModel != null) {
            AICreationEditModel aiCreationEditModel6 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel6 != null && (aiCreationQueueInfo2 = aiCreationEditModel6.getAiCreationQueueInfo()) != null) {
                aiCreationQueueInfo2.setStatus(4);
            }
            AICreationEditModel aiCreationEditModel7 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel7 != null && (aiCreationQueueInfo = aiCreationEditModel7.getAiCreationQueueInfo()) != null && (taskId2 = aiCreationQueueInfo.getTaskId()) != null) {
                LIZ.updateTaskInfoStatus(CollectionsKt__CollectionsKt.arrayListOf(new AICreationTaskInfo(null, null, taskId2, 4, null, 0, null, null, 0L, null, null, null, null, null, null, 0, 0, false, 16777203)));
            }
        }
        C754690TcG.LIZIZ(new ALambdaS534S0200000_9(infiniComposer, creationDataLIZJ, 26));
        C2268221DjV.LIZ().LJJIIJ().LIZIZ(activity, infiniComposer, creationDataLIZJ);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [T, kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v25, types: [T, kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, kotlinx.coroutines.Job] */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean tryEnterEditPageOld(Context context, AICreationTaskInfo aICreationTaskInfo, String str, List<String> list, List<String> list2, String str2, final C0GNG c0gng, boolean z) {
        AICreationTaskInfo aICreationTaskInfo2;
        boolean z2;
        C417680GJf c417680GJfLIZJ;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Integer numValueOf;
        String nleString;
        Long l;
        String aigcGeneratedMode;
        String strLJIIJ;
        Object objListOf;
        C0GNS c0gnsAigcPerfMonitorService;
        Effect effect;
        String effectId;
        Effect effect2;
        AICreationEditModel aiCreationEditModel;
        C417680GJf c417680GJfLIZJ2;
        AICreationEditModel aiCreationEditModel2;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationQueueInfo aiCreationQueueInfo2;
        C0GNS c0gnsAigcPerfMonitorService2;
        boolean z3;
        C0GNS c0gnsAigcPerfMonitorService3;
        String str3;
        Comparable comparable;
        C417680GJf c417680GJfLIZJ3;
        InfiniProjectData editorData2;
        List<InfiniPackData> packData2;
        InfiniPackData infiniPackData2;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        Integer numValueOf2;
        String nleString2;
        String aigcGeneratedMode2;
        String strLJIIJ2;
        List listListOf;
        C0GNS c0gnsAigcPerfMonitorService4;
        Effect effect3;
        String effectId2;
        Effect effect4;
        AICreationEditModel aiCreationEditModel3;
        C417680GJf c417680GJfLIZJ4;
        AICreationEditModel aiCreationEditModel4;
        AICreationQueueInfo aiCreationQueueInfo3;
        AICreationQueueInfo aiCreationQueueInfo4;
        AICreationEditModel aiCreationEditModel5;
        C0GNS c0gnsAigcPerfMonitorService5;
        boolean z4;
        C0GNS c0gnsAigcPerfMonitorService6;
        C417680GJf c417680GJfLIZJ5;
        InfiniProjectData editorData3;
        List<InfiniPackData> packData3;
        InfiniPackData infiniPackData3;
        InfiniEditEffectData editPageEffectData3;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
        Integer numValueOf3;
        String nleString3;
        String aigcGeneratedMode3;
        String strLJIIJ3;
        List listListOf2;
        C0GNS c0gnsAigcPerfMonitorService7;
        Effect effect5;
        String effectId3;
        Effect effect6;
        AICreationEditModel aiCreationEditModel6;
        C417680GJf c417680GJfLIZJ6;
        AICreationEditModel aiCreationEditModel7;
        AICreationQueueInfo aiCreationQueueInfo5;
        AICreationQueueInfo aiCreationQueueInfo6;
        C0GNS c0gnsAigcPerfMonitorService8;
        boolean z5;
        C0GNS c0gnsAigcPerfMonitorService9;
        if (context == null || (aICreationTaskInfo2 = aICreationTaskInfo) == null || str == null || str.length() == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = C416990GGo.LIZ[aICreationTaskInfo2.getMediaType().ordinal()];
        String str4 = "query_draft";
        Comparable comparable2 = null;
        comparable2 = null;
        comparable2 = null;
        String str5 = "choose_async";
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    z2 = false;
                } else {
                    IExternalService.Companion companion = IExternalService.Companion;
                    IExternalService orNull = companion.getOrNull();
                    if (orNull != null && (c0gnsAigcPerfMonitorService9 = orNull.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService9.stepConcurrentStartAndReport("tools_aigc_core_ai_post_process_all", "query_draft", c0gng, null, null);
                    }
                    C2268221DjV.LIZ().LJJLIIIJL();
                    AwemeDraft awemeDraftQueryDraft = C0GGK.LIZJ.queryDraft(aICreationTaskInfo2.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(290)));
                    if (c0gng != null) {
                        c0gng.LJII(awemeDraftQueryDraft);
                        C417680GJf c417680GJfLIZJ7 = c0gng.LIZJ();
                        if (c417680GJfLIZJ7 != null) {
                            if (awemeDraftQueryDraft != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            c417680GJfLIZJ7.LIZJ = z5;
                        }
                    }
                    IExternalService orNull2 = companion.getOrNull();
                    if (orNull2 != null && (c0gnsAigcPerfMonitorService8 = orNull2.aigcPerfMonitorService()) != null) {
                        c0gnsAigcPerfMonitorService8.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_draft", c0gng, null, AFLambdaS362S0000000_9.get$arr$(283));
                    }
                    if (awemeDraftQueryDraft == null) {
                        return false;
                    }
                    CreationData creationDataLIZJ = CreationDataDraftExtKt.LIZJ(awemeDraftQueryDraft, "ai_dance_update", null, null);
                    if (creationDataLIZJ != null && (editorData3 = creationDataLIZJ.getEditorData()) != null && (packData3 = editorData3.getPackData()) != null && (infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData3)) != null && (editPageEffectData3 = infiniPackData3.getEditPageEffectData()) != null && (editPageSlideEffectMobModel3 = editPageEffectData3.getEditPageSlideEffectMobModel()) != null) {
                        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(creationDataLIZJ);
                        AICreationEditModel aiCreationEditModel8 = editPageSlideEffectMobModel3.getAiCreationEditModel();
                        if (aiCreationEditModel8 != null && (aiCreationQueueInfo6 = aiCreationEditModel8.getAiCreationQueueInfo()) != null) {
                            numValueOf3 = Integer.valueOf(aiCreationQueueInfo6.getStatus());
                        } else {
                            numValueOf3 = null;
                        }
                        int iLJFF = C0GO5.LJFF(aigcLivePhotoInfoLJJIIJ, numValueOf3);
                        InfiniPackData infiniPackData4 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ.getEditorData().getPackData());
                        if (infiniPackData4 != null && (nleString3 = infiniPackData4.getNleString()) != null && nleString3.length() != 0) {
                            if (iLJFF == 4 || iLJFF == 5 || (((aiCreationEditModel7 = editPageSlideEffectMobModel3.getAiCreationEditModel()) != null && (aiCreationQueueInfo5 = aiCreationEditModel7.getAiCreationQueueInfo()) != null && aiCreationQueueInfo5.getStatus() == 3 && ((Boolean) AICreationQueuePrefetchInNonMultiMode.LIZ.getValue()).booleanValue()) || aICreationTaskInfo2.getTaskStatus() >= 4)) {
                                if (c0gng != null && (c417680GJfLIZJ6 = c0gng.LIZJ()) != null) {
                                    c417680GJfLIZJ6.LIZLLL = true;
                                }
                                EditPageSlideEffectMobModel editEffectModel = getEditEffectModel(awemeDraftQueryDraft);
                                if (editEffectModel == null || (aiCreationEditModel6 = editEffectModel.getAiCreationEditModel()) == null || (aigcGeneratedMode3 = aiCreationEditModel6.getAigcGeneratedMode()) == null) {
                                    UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                                    EditPageSlideEffectMobModel editEffectModel2 = getEditEffectModel(awemeDraftQueryDraft);
                                    unifyAIGCEffectConfig.getClass();
                                    if (!UnifyAIGCEffectConfig.LJIILLIIL(editEffectModel2, null, false, false)) {
                                        str5 = "async";
                                    }
                                    aigcGeneratedMode3 = str5;
                                }
                                EditPageSlideEffectMobModel editEffectModel3 = getEditEffectModel(awemeDraftQueryDraft);
                                if (editEffectModel3 != null && (effect6 = editEffectModel3.getEffect()) != null) {
                                    strLJIIJ3 = C418540GMn.LJIIJ(effect6);
                                } else {
                                    strLJIIJ3 = null;
                                }
                                EditPageSlideEffectMobModel editEffectModel4 = getEditEffectModel(awemeDraftQueryDraft);
                                if (editEffectModel4 != null && (effect5 = editEffectModel4.getEffect()) != null && (effectId3 = effect5.getEffectId()) != null) {
                                    listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(effectId3);
                                } else {
                                    listListOf2 = null;
                                }
                                InfiniAIStickerMobExtKt.LJIIL("notification", String.valueOf(listListOf2), strLJIIJ3, aigcGeneratedMode3);
                                C0TQ4.LIZ.LIZIZ(context, awemeDraftQueryDraft, new DraftLoadFrom(18, true), null, null);
                                IExternalService orNull3 = companion.getOrNull();
                                if (orNull3 != null && (c0gnsAigcPerfMonitorService7 = orNull3.aigcPerfMonitorService()) != null) {
                                    c0gnsAigcPerfMonitorService7.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(284));
                                }
                                if (z && AigcUgcFusionMainConfig.LIZ()) {
                                    LJJIFFI(aICreationTaskInfo2.getTaskId());
                                }
                                z2 = true;
                            }
                        } else {
                            CreativeMonitorExperiment.LJII("ai_draft_crash", new ALambdaS482S0200000_9(creationDataLIZJ, editPageSlideEffectMobModel3, 83));
                        }
                        if (c0gng != null) {
                            c417680GJfLIZJ5.LIZLLL = false;
                        }
                        AICreationQueueMobHelper.LJIIJJI(aICreationTaskInfo2, 3);
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                        c1883160yzn.LIZJ = "加载中";
                        c1883160yzn.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1 aICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1, View view) {
                                C0GNS c0gnsAigcPerfMonitorService10;
                                Job job = objectRef.element;
                                String simpleName = null;
                                if (job == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("job");
                                } else {
                                    Job job2 = job;
                                    if (job2 != null) {
                                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                                    }
                                }
                                IExternalService orNull4 = IExternalService.Companion.getOrNull();
                                if (orNull4 != null && (c0gnsAigcPerfMonitorService10 = orNull4.aigcPerfMonitorService()) != null) {
                                    c0gnsAigcPerfMonitorService10.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(289));
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(aICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1.toString());
                                        sb.append(',');
                                        if (view != null) {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        };
                        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder);
                        interfaceC679930QeyLIZ.show();
                        comparable2 = null;
                        objectRef.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3(c0gng, aICreationTaskInfo2, this, str, list2, list, interfaceC679930QeyLIZ, objectRef, str2, awemeDraftQueryDraft, z, jCurrentTimeMillis, null), 3, null);
                        z2 = true;
                    } else {
                        if (c0gng != null && (c417680GJfLIZJ5 = c0gng.LIZJ()) != null) {
                            c417680GJfLIZJ5.LIZLLL = false;
                        }
                        AICreationQueueMobHelper.LJIIJJI(aICreationTaskInfo2, 3);
                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        CreativeStyleProgressBuilder creativeStyleProgressBuilder2 = new CreativeStyleProgressBuilder();
                        creativeStyleProgressBuilder2.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                        C1883160yzn c1883160yzn2 = creativeStyleProgressBuilder2.LIZ;
                        c1883160yzn2.LIZJ = "加载中";
                        c1883160yzn2.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1 aICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1, View view) {
                                C0GNS c0gnsAigcPerfMonitorService10;
                                Job job = objectRef2.element;
                                String simpleName = null;
                                if (job == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("job");
                                } else {
                                    Job job2 = job;
                                    if (job2 != null) {
                                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                                    }
                                }
                                IExternalService orNull4 = IExternalService.Companion.getOrNull();
                                if (orNull4 != null && (c0gnsAigcPerfMonitorService10 = orNull4.aigcPerfMonitorService()) != null) {
                                    c0gnsAigcPerfMonitorService10.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(289));
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(aICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1.toString());
                                        sb.append(',');
                                        if (view != null) {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        };
                        InterfaceC679930Qey interfaceC679930QeyLIZ2 = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder2);
                        interfaceC679930QeyLIZ2.show();
                        comparable2 = null;
                        objectRef2.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationQueueServiceImpl$tryEnterEditPageOld$result$3$3(c0gng, aICreationTaskInfo2, this, str, list2, list, interfaceC679930QeyLIZ2, objectRef2, str2, awemeDraftQueryDraft, z, jCurrentTimeMillis, null), 3, null);
                        z2 = true;
                    }
                }
            } else {
                IExternalService.Companion companion2 = IExternalService.Companion;
                IExternalService orNull4 = companion2.getOrNull();
                if (orNull4 != null && (c0gnsAigcPerfMonitorService6 = orNull4.aigcPerfMonitorService()) != null) {
                    str4 = "query_draft";
                    c0gnsAigcPerfMonitorService6.stepConcurrentStartAndReport("tools_aigc_core_ai_post_process_all", str4, c0gng, null, null);
                }
                C2268221DjV.LIZ().LJJLIIIJL();
                AwemeDraft awemeDraftQueryDraft2 = C0GGK.LIZJ.queryDraft(aICreationTaskInfo2.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(282)));
                if (c0gng != null) {
                    c0gng.LJII(awemeDraftQueryDraft2);
                    C417680GJf c417680GJfLIZJ8 = c0gng.LIZJ();
                    if (c417680GJfLIZJ8 != null) {
                        if (awemeDraftQueryDraft2 != null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c417680GJfLIZJ8.LIZJ = z4;
                    }
                }
                IExternalService orNull5 = companion2.getOrNull();
                if (orNull5 != null && (c0gnsAigcPerfMonitorService5 = orNull5.aigcPerfMonitorService()) != null) {
                    c0gnsAigcPerfMonitorService5.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", str4, c0gng, null, AFLambdaS362S0000000_9.get$arr$(275));
                }
                if (awemeDraftQueryDraft2 == null) {
                    return false;
                }
                CreationData creationDataLIZJ2 = CreationDataDraftExtKt.LIZJ(awemeDraftQueryDraft2, "ai_dance_update", null, null);
                if (creationDataLIZJ2 != null && (editorData2 = creationDataLIZJ2.getEditorData()) != null && (packData2 = editorData2.getPackData()) != null && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData2)) != null && (editPageEffectData2 = infiniPackData2.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null) {
                    String str6 = aICreationTaskInfo2.LJIILL;
                    if (str6 != null && StringExtKt.isNotNullOrEmpty(str6) && (aiCreationEditModel5 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null) {
                        aiCreationEditModel5.setEffectExtra(aICreationTaskInfo2.LJIILL);
                    }
                    AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(creationDataLIZJ2);
                    AICreationEditModel aiCreationEditModel9 = editPageSlideEffectMobModel2.getAiCreationEditModel();
                    if (aiCreationEditModel9 != null && (aiCreationQueueInfo4 = aiCreationEditModel9.getAiCreationQueueInfo()) != null) {
                        numValueOf2 = Integer.valueOf(aiCreationQueueInfo4.getStatus());
                    } else {
                        numValueOf2 = null;
                    }
                    int iLJFF2 = C0GO5.LJFF(aigcLivePhotoInfoLJJIIJ2, numValueOf2);
                    InfiniPackData infiniPackData5 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ2.getEditorData().getPackData());
                    if (infiniPackData5 != null && (nleString2 = infiniPackData5.getNleString()) != null && nleString2.length() != 0) {
                        if (iLJFF2 == 4 || iLJFF2 == 5 || (((aiCreationEditModel4 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null && (aiCreationQueueInfo3 = aiCreationEditModel4.getAiCreationQueueInfo()) != null && aiCreationQueueInfo3.getStatus() == 3 && ((Boolean) AICreationQueuePrefetchInNonMultiMode.LIZ.getValue()).booleanValue()) || aICreationTaskInfo2.getTaskStatus() >= 4)) {
                            if (c0gng != null && (c417680GJfLIZJ4 = c0gng.LIZJ()) != null) {
                                c417680GJfLIZJ4.LIZLLL = true;
                            }
                            EditPageSlideEffectMobModel editEffectModel5 = getEditEffectModel(awemeDraftQueryDraft2);
                            if (editEffectModel5 == null || (aiCreationEditModel3 = editEffectModel5.getAiCreationEditModel()) == null || (aigcGeneratedMode2 = aiCreationEditModel3.getAigcGeneratedMode()) == null) {
                                UnifyAIGCEffectConfig unifyAIGCEffectConfig2 = UnifyAIGCEffectConfig.LIZ;
                                EditPageSlideEffectMobModel editEffectModel6 = getEditEffectModel(awemeDraftQueryDraft2);
                                unifyAIGCEffectConfig2.getClass();
                                if (!UnifyAIGCEffectConfig.LJIILLIIL(editEffectModel6, null, false, false)) {
                                    str5 = "async";
                                }
                                aigcGeneratedMode2 = str5;
                            }
                            EditPageSlideEffectMobModel editEffectModel7 = getEditEffectModel(awemeDraftQueryDraft2);
                            if (editEffectModel7 != null && (effect4 = editEffectModel7.getEffect()) != null) {
                                strLJIIJ2 = C418540GMn.LJIIJ(effect4);
                            } else {
                                strLJIIJ2 = null;
                            }
                            EditPageSlideEffectMobModel editEffectModel8 = getEditEffectModel(awemeDraftQueryDraft2);
                            if (editEffectModel8 != null && (effect3 = editEffectModel8.getEffect()) != null && (effectId2 = effect3.getEffectId()) != null) {
                                listListOf = CollectionsKt__CollectionsJVMKt.listOf(effectId2);
                            } else {
                                listListOf = null;
                            }
                            InfiniAIStickerMobExtKt.LJIIL("notification", String.valueOf(listListOf), strLJIIJ2, aigcGeneratedMode2);
                            C0TQ4.LIZ.LIZIZ(context, awemeDraftQueryDraft2, new DraftLoadFrom(18, true), null, null);
                            if (z && AigcUgcFusionMainConfig.LIZ()) {
                                LJJIFFI(aICreationTaskInfo2.getTaskId());
                            }
                            IExternalService orNull6 = companion2.getOrNull();
                            if (orNull6 != null && (c0gnsAigcPerfMonitorService4 = orNull6.aigcPerfMonitorService()) != null) {
                                c0gnsAigcPerfMonitorService4.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(276));
                            }
                            z2 = true;
                        }
                    } else {
                        CreativeMonitorExperiment.LJII("ai_draft_crash", new ALambdaS482S0200000_9(creationDataLIZJ2, editPageSlideEffectMobModel2, 82));
                    }
                    if (c0gng != null) {
                        c417680GJfLIZJ3.LIZLLL = false;
                    }
                    AICreationQueueMobHelper.LJIIJJI(aICreationTaskInfo2, 3);
                    final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    CreativeStyleProgressBuilder creativeStyleProgressBuilder3 = new CreativeStyleProgressBuilder();
                    creativeStyleProgressBuilder3.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                    C1883160yzn c1883160yzn3 = creativeStyleProgressBuilder3.LIZ;
                    c1883160yzn3.LIZJ = "加载中";
                    c1883160yzn3.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1 aICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1, View view) {
                            C0GNS c0gnsAigcPerfMonitorService10;
                            Job job = objectRef3.element;
                            String simpleName = null;
                            if (job == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("job");
                            } else {
                                Job job2 = job;
                                if (job2 != null) {
                                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                                }
                            }
                            IExternalService orNull7 = IExternalService.Companion.getOrNull();
                            if (orNull7 != null && (c0gnsAigcPerfMonitorService10 = orNull7.aigcPerfMonitorService()) != null) {
                                c0gnsAigcPerfMonitorService10.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(281));
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(aICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                    InterfaceC679930Qey interfaceC679930QeyLIZ3 = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder3);
                    interfaceC679930QeyLIZ3.show();
                    aICreationTaskInfo2 = aICreationTaskInfo2;
                    objectRef3.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$3(c0gng, aICreationTaskInfo2, this, str, list, interfaceC679930QeyLIZ3, objectRef3, str2, awemeDraftQueryDraft2, z, jCurrentTimeMillis, null), 3, null);
                    z2 = true;
                    comparable2 = null;
                } else {
                    if (c0gng != null && (c417680GJfLIZJ3 = c0gng.LIZJ()) != null) {
                        c417680GJfLIZJ3.LIZLLL = false;
                    }
                    AICreationQueueMobHelper.LJIIJJI(aICreationTaskInfo2, 3);
                    final Ref.ObjectRef objectRef32 = new Ref.ObjectRef();
                    CreativeStyleProgressBuilder creativeStyleProgressBuilder32 = new CreativeStyleProgressBuilder();
                    creativeStyleProgressBuilder32.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                    C1883160yzn c1883160yzn32 = creativeStyleProgressBuilder32.LIZ;
                    c1883160yzn32.LIZJ = "加载中";
                    c1883160yzn32.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1 aICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1, View view) {
                            C0GNS c0gnsAigcPerfMonitorService10;
                            Job job = objectRef32.element;
                            String simpleName = null;
                            if (job == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("job");
                            } else {
                                Job job2 = job;
                                if (job2 != null) {
                                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                                }
                            }
                            IExternalService orNull7 = IExternalService.Companion.getOrNull();
                            if (orNull7 != null && (c0gnsAigcPerfMonitorService10 = orNull7.aigcPerfMonitorService()) != null) {
                                c0gnsAigcPerfMonitorService10.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(281));
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(aICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                    InterfaceC679930Qey interfaceC679930QeyLIZ32 = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder32);
                    interfaceC679930QeyLIZ32.show();
                    aICreationTaskInfo2 = aICreationTaskInfo2;
                    objectRef32.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationQueueServiceImpl$tryEnterEditPageOld$result$2$3(c0gng, aICreationTaskInfo2, this, str, list, interfaceC679930QeyLIZ32, objectRef32, str2, awemeDraftQueryDraft2, z, jCurrentTimeMillis, null), 3, null);
                    z2 = true;
                    comparable2 = null;
                }
            }
        } else {
            IExternalService.Companion companion3 = IExternalService.Companion;
            IExternalService orNull7 = companion3.getOrNull();
            if (orNull7 != null && (c0gnsAigcPerfMonitorService3 = orNull7.aigcPerfMonitorService()) != null) {
                str4 = "query_draft";
                c0gnsAigcPerfMonitorService3.stepConcurrentStartAndReport("tools_aigc_core_ai_post_process_all", str4, c0gng, null, null);
            }
            C2268221DjV.LIZ().LJJLIIIJL();
            AwemeDraft awemeDraftQueryDraft3 = C0GGK.LIZJ.queryDraft(aICreationTaskInfo2.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(274)));
            if (c0gng != null) {
                c0gng.LJII(awemeDraftQueryDraft3);
                C417680GJf c417680GJfLIZJ9 = c0gng.LIZJ();
                if (c417680GJfLIZJ9 != null) {
                    if (awemeDraftQueryDraft3 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c417680GJfLIZJ9.LIZJ = z3;
                }
            }
            IExternalService orNull8 = companion3.getOrNull();
            if (orNull8 != null && (c0gnsAigcPerfMonitorService2 = orNull8.aigcPerfMonitorService()) != null) {
                c0gnsAigcPerfMonitorService2.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", str4, c0gng, null, AFLambdaS362S0000000_9.get$arr$(267));
            }
            if (awemeDraftQueryDraft3 == null) {
                return false;
            }
            CreationData creationDataLIZJ3 = CreationDataDraftExtKt.LIZJ(awemeDraftQueryDraft3, "ai_queue", null, null);
            if (creationDataLIZJ3 != null && (editorData = creationDataLIZJ3.getEditorData()) != null && (packData = editorData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ3 = CreationReviewerExtKt.LJJIIJ(creationDataLIZJ3);
                AICreationEditModel aiCreationEditModel10 = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel10 != null && (aiCreationQueueInfo2 = aiCreationEditModel10.getAiCreationQueueInfo()) != null) {
                    numValueOf = Integer.valueOf(aiCreationQueueInfo2.getStatus());
                } else {
                    numValueOf = null;
                }
                int iLJFF3 = C0GO5.LJFF(aigcLivePhotoInfoLJJIIJ3, numValueOf);
                InfiniPackData infiniPackData6 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataLIZJ3.getEditorData().getPackData());
                if (infiniPackData6 != null && (nleString = infiniPackData6.getNleString()) != null && nleString.length() != 0) {
                    if (iLJFF3 == 4 || iLJFF3 == 5 || (((aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) != null && aiCreationQueueInfo.getStatus() == 3 && ((Boolean) AICreationQueuePrefetchInNonMultiMode.LIZ.getValue()).booleanValue()) || aICreationTaskInfo2.getTaskStatus() >= 4)) {
                        if (c0gng != null && (c417680GJfLIZJ2 = c0gng.LIZJ()) != null) {
                            c417680GJfLIZJ2.LIZLLL = true;
                        }
                        EditPageSlideEffectMobModel editEffectModel9 = getEditEffectModel(awemeDraftQueryDraft3);
                        if (editEffectModel9 != null && (aiCreationEditModel = editEffectModel9.getAiCreationEditModel()) != null && (aigcGeneratedMode = aiCreationEditModel.getAigcGeneratedMode()) != null) {
                            l = null;
                        } else {
                            UnifyAIGCEffectConfig unifyAIGCEffectConfig3 = UnifyAIGCEffectConfig.LIZ;
                            EditPageSlideEffectMobModel editEffectModel10 = getEditEffectModel(awemeDraftQueryDraft3);
                            l = null;
                            unifyAIGCEffectConfig3.getClass();
                            if (!UnifyAIGCEffectConfig.LJIILLIIL(editEffectModel10, null, false, false)) {
                                str5 = "async";
                            }
                            aigcGeneratedMode = str5;
                        }
                        EditPageSlideEffectMobModel editEffectModel11 = getEditEffectModel(awemeDraftQueryDraft3);
                        if (editEffectModel11 != null && (effect2 = editEffectModel11.getEffect()) != null) {
                            strLJIIJ = C418540GMn.LJIIJ(effect2);
                        } else {
                            strLJIIJ = l;
                        }
                        EditPageSlideEffectMobModel editEffectModel12 = getEditEffectModel(awemeDraftQueryDraft3);
                        if (editEffectModel12 != null && (effect = editEffectModel12.getEffect()) != null && (effectId = effect.getEffectId()) != null) {
                            objListOf = CollectionsKt__CollectionsJVMKt.listOf(effectId);
                        } else {
                            objListOf = l;
                        }
                        InfiniAIStickerMobExtKt.LJIIL("notification", String.valueOf(objListOf), strLJIIJ, aigcGeneratedMode);
                        IExternalService orNull9 = companion3.getOrNull();
                        if (orNull9 != null && (c0gnsAigcPerfMonitorService = orNull9.aigcPerfMonitorService()) != null) {
                            c0gnsAigcPerfMonitorService.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, l, AFLambdaS362S0000000_9.get$arr$(268));
                        }
                        C0TQ4.LIZ.LIZIZ(context, awemeDraftQueryDraft3, new DraftLoadFrom(18, true), l, l);
                        if (z && AigcUgcFusionMainConfig.LIZ()) {
                            LJJIFFI(aICreationTaskInfo2.getTaskId());
                        }
                        z2 = true;
                        comparable2 = l;
                    }
                } else {
                    CreativeMonitorExperiment.LJII("ai_draft_crash", new ALambdaS482S0200000_9(creationDataLIZJ3, editPageSlideEffectMobModel, 81));
                }
                comparable2 = null;
                if (c0gng != null) {
                    c417680GJfLIZJ.LIZLLL = false;
                }
                z2 = true;
                AICreationQueueMobHelper.LJIIJJI(aICreationTaskInfo2, 3);
                final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                CreativeStyleProgressBuilder creativeStyleProgressBuilder4 = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder4.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                C1883160yzn c1883160yzn4 = creativeStyleProgressBuilder4.LIZ;
                c1883160yzn4.LIZJ = "加载中";
                c1883160yzn4.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1 aICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1, View view) {
                        C0GNS c0gnsAigcPerfMonitorService10;
                        Job job = objectRef4.element;
                        String simpleName = null;
                        if (job == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("job");
                        } else {
                            Job job2 = job;
                            if (job2 != null) {
                                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                            }
                        }
                        IExternalService orNull10 = IExternalService.Companion.getOrNull();
                        if (orNull10 != null && (c0gnsAigcPerfMonitorService10 = orNull10.aigcPerfMonitorService()) != null) {
                            c0gnsAigcPerfMonitorService10.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(273));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(aICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                InterfaceC679930Qey interfaceC679930QeyLIZ4 = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder4);
                interfaceC679930QeyLIZ4.show();
                objectRef4.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3(c0gng, aICreationTaskInfo2, this, str, list, list2, interfaceC679930QeyLIZ4, objectRef4, awemeDraftQueryDraft3, str2, z, jCurrentTimeMillis, null), 3, null);
            } else {
                comparable2 = null;
                if (c0gng != null && (c417680GJfLIZJ = c0gng.LIZJ()) != null) {
                    c417680GJfLIZJ.LIZLLL = false;
                }
                z2 = true;
                AICreationQueueMobHelper.LJIIJJI(aICreationTaskInfo2, 3);
                final Ref.ObjectRef objectRef42 = new Ref.ObjectRef();
                CreativeStyleProgressBuilder creativeStyleProgressBuilder42 = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder42.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                C1883160yzn c1883160yzn42 = creativeStyleProgressBuilder42.LIZ;
                c1883160yzn42.LIZJ = "加载中";
                c1883160yzn42.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1 aICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1, View view) {
                        C0GNS c0gnsAigcPerfMonitorService10;
                        Job job = objectRef42.element;
                        String simpleName = null;
                        if (job == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("job");
                        } else {
                            Job job2 = job;
                            if (job2 != null) {
                                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                            }
                        }
                        IExternalService orNull10 = IExternalService.Companion.getOrNull();
                        if (orNull10 != null && (c0gnsAigcPerfMonitorService10 = orNull10.aigcPerfMonitorService()) != null) {
                            c0gnsAigcPerfMonitorService10.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(273));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(aICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                InterfaceC679930Qey interfaceC679930QeyLIZ42 = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder42);
                interfaceC679930QeyLIZ42.show();
                objectRef42.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationQueueServiceImpl$tryEnterEditPageOld$result$1$3(c0gng, aICreationTaskInfo2, this, str, list, list2, interfaceC679930QeyLIZ42, objectRef42, awemeDraftQueryDraft3, str2, z, jCurrentTimeMillis, null), 3, null);
            }
        }
        if (!z2) {
            str3 = "notice click open draft error";
            comparable = -100015;
        } else {
            str3 = comparable2;
            comparable = comparable2;
        }
        AICreationQueueMobHelper.LJ(z2, aICreationTaskInfo2, comparable, str3, 0L, 48);
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0280  */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean changeToImagesDraftAndOpen(android.app.Activity r47, final com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r48, java.lang.String r49, java.util.List<java.lang.String> r50, final java.lang.String r51, java.lang.String r52, final int r53, final com.ss.android.ugc.effectmanager.effect.model.Effect r54, final java.lang.String r55) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.changeToImagesDraftAndOpen(android.app.Activity, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo, java.lang.String, java.util.List, java.lang.String, java.lang.String, int, com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String):boolean");
    }

    @Deprecated(message = "use aigc-core download please")
    public static Object LJI(String str, int i, String str2, int i2, Long l, List list, String str3, String str4, C0GNG c0gng, Continuation continuation) {
        String str5 = str4;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LIZ.getClass();
        Object value = LIZIZ.getValue();
        if (str5 == null) {
            str5 = "aiDance.mp4";
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$downloadVideo$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                Boolean bool = Boolean.TRUE;
                Result.m1866constructorimpl(bool);
                cancellableContinuation.resumeWith(bool);
                return Unit.INSTANCE;
            }
        };
        Function0<Unit> function02 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$downloadVideo$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                Boolean bool = Boolean.FALSE;
                Result.m1866constructorimpl(bool);
                cancellableContinuation.resumeWith(bool);
                return Unit.INSTANCE;
            }
        };
        value.getClass();
        AICreationQueueDownloader.LIZ(str, i, 2, str2, i2, l, list, str5, str3, function0, function02, c0gng);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final Object downloadImage(String str, int i, String str2, int i2, Long l, List<String> list, String str3, String str4, C0GNG c0gng, Continuation<? super Boolean> continuation) {
        String str5 = str4;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LIZ.getClass();
        Object value = LIZIZ.getValue();
        if (str5 == null) {
            str5 = "reI.png";
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$downloadImage$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                Boolean bool = Boolean.TRUE;
                Result.m1866constructorimpl(bool);
                cancellableContinuation.resumeWith(bool);
                return Unit.INSTANCE;
            }
        };
        Function0<Unit> function02 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$downloadImage$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                Boolean bool = Boolean.FALSE;
                Result.m1866constructorimpl(bool);
                cancellableContinuation.resumeWith(bool);
                return Unit.INSTANCE;
            }
        };
        value.getClass();
        AICreationQueueDownloader.LIZ(str, i, 1, str2, i2, l, list, str5, str3, function0, function02, c0gng);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final void LJIL(boolean z, C0GNG c0gng, Function2<? super Integer, ? super String, Unit> function2, int i, Set<String> set, Map<String, AICreationTaskInfo> map, Function0<Unit> function0, boolean z2, String str, AICreationQueueTaskResponse aICreationQueueTaskResponse) {
        C0GNS c0gnsAigcPerfMonitorService;
        C0GNS c0gnsAigcPerfMonitorService2;
        ArrayList arrayList;
        C0GNS c0gnsAigcPerfMonitorService3;
        C0GNS c0gnsAigcPerfMonitorService4;
        if (aICreationQueueTaskResponse == null) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (c0gnsAigcPerfMonitorService4 = orNull.aigcPerfMonitorService()) != null) {
                c0gnsAigcPerfMonitorService4.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_task", c0gng, null, AFLambdaS362S0000000_9.get$arr$(261));
            }
            if (function2 != null) {
                function2.invoke(-100000, "query task response error");
                return;
            }
            return;
        }
        if (z) {
            List<C416870GGc> listLJJLIIIJLLLLLLLZ = aICreationQueueTaskResponse.LJJLIIIJLLLLLLLZ();
            ArrayList arrayList2 = null;
            if (listLJJLIIIJLLLLLLLZ != null) {
                arrayList = new ArrayList();
                for (Object obj : listLJJLIIIJLLLLLLLZ) {
                    C416870GGc c416870GGc = (C416870GGc) obj;
                    Integer numLJIIL = c416870GGc.LJIIL();
                    if (numLJIIL == null || numLJIIL.intValue() != 5) {
                        Integer numLJIIL2 = c416870GGc.LJIIL();
                        if (numLJIIL2 == null || numLJIIL2.intValue() != 1) {
                            arrayList.add(obj);
                        }
                    }
                }
            } else {
                arrayList = null;
            }
            List<AigcProcessTaskInfoResponse> listLJJLIIJ = aICreationQueueTaskResponse.LJJLIIJ();
            if (listLJJLIIJ != null) {
                arrayList2 = new ArrayList();
                for (Object obj2 : listLJJLIIJ) {
                    AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) obj2;
                    if (aigcProcessTaskInfoResponse.getTaskStatusImpl() != AiGenerationTaskStatusEnum.AiGenerationTaskStatusRunning.getValue() && aigcProcessTaskInfoResponse.getTaskStatusImpl() != AiGenerationTaskStatusEnum.AiGenerationTaskGeneratedButNotReviewed.getValue()) {
                        arrayList2.add(obj2);
                    }
                }
            }
            if ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) {
                IExternalService orNull2 = IExternalService.Companion.getOrNull();
                if (orNull2 != null && (c0gnsAigcPerfMonitorService3 = orNull2.aigcPerfMonitorService()) != null) {
                    c0gnsAigcPerfMonitorService3.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_task", c0gng, null, AFLambdaS362S0000000_9.get$arr$(262));
                }
                if (function2 != null) {
                    function2.invoke(-100033, "query return due to interceptor");
                    return;
                }
                return;
            }
        }
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orNull3 = companion.getOrNull();
        if (orNull3 != null && (c0gnsAigcPerfMonitorService2 = orNull3.aigcPerfMonitorService()) != null) {
            c0gnsAigcPerfMonitorService2.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_task", c0gng, null, AFLambdaS362S0000000_9.get$arr$(263));
        }
        IExternalService orNull4 = companion.getOrNull();
        if (orNull4 != null && (c0gnsAigcPerfMonitorService = orNull4.aigcPerfMonitorService()) != null) {
            c0gnsAigcPerfMonitorService.stepConcurrentStartAndReport("tools_aigc_core_ai_post_process_all", "download", c0gng, null, null);
        }
        Lazy lazy = AICreationQueueKeva.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva kevaLIZJ = AICreationQueueKeva.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ai_creation_queue_task_time-");
        sb.append(AICreationQueueKeva.LIZLLL());
        kevaLIZJ.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1(aICreationQueueTaskResponse, i, set, map, c0gng, z2, str, function0, function2, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final Object preloadLoraTaskData(String str, String str2, String str3, String str4, String str5, List<String> list, List<String> list2, String str6, String str7, String str8, Continuation<? super Job> continuation) {
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433602(str2, str7, str8, str5, str6, str, list2, str4, str3, list, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final Object updateDraft(AICreationTaskInfo aICreationTaskInfo, String str, int i, String str2, List<String> list, Long l, String str3, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12, C0GJ3 c0gj3, AigcInfoModel aigcInfoModel, Continuation<? super AwemeDraft> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update draft start, ");
        sb.append(str);
        sb.append(", ");
        sb.append(i);
        C1G59.LJII(c0gfs, "ai_creation_async", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AICreationQueueServiceImpl$updateDraft$2$1(str, i, aICreationTaskInfo, aigcInfoModel, c0gj3, str2, l, str3, list, cancellableContinuationImpl, null), 2, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.shortvideo.model.AICreationModel LJIJ(boolean r69, com.ss.android.ugc.effectmanager.effect.model.Effect r70, int r71, boolean r72, com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse r73, java.lang.String r74, boolean r75, java.lang.String r76, java.lang.Integer r77, java.lang.String r78, java.lang.String r79, com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum r80, java.util.List<com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia> r81, boolean r82, java.lang.String r83, java.lang.String r84, java.lang.String r85, java.lang.String r86, java.util.List<java.lang.String> r87, java.util.Map<java.lang.String, java.lang.String> r88, java.lang.String r89, boolean r90, boolean r91) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl.LJIJ(boolean, com.ss.android.ugc.effectmanager.effect.model.Effect, int, boolean, com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse, java.lang.String, boolean, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum, java.util.List, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.Map, java.lang.String, boolean, boolean):com.ss.android.ugc.aweme.shortvideo.model.AICreationModel");
    }

    public static final void LJIJJ(InfiniComposer infiniComposer, final Activity activity, final String str, final boolean z, final Effect effect, final int i, final boolean z2, final AiProfileModelResponse aiProfileModelResponse, final String str2, final boolean z3, final String str3, final Integer num, final String str4, final String str5, final AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, final List list, final boolean z4, final String str6, final String str7, final String str8, final List list2, final Map map, final String str9, final boolean z5, final boolean z6, final String str10) {
        infiniComposer.pack(new Function1<PackComposer, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$launchToInfiniEditActivityWithoutDraft$buildSingleImagePack$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PackComposer packComposer) {
                PackComposer pack = packComposer;
                Intrinsics.checkNotNullParameter(pack, "$this$pack");
                pack.clip(new ALambdaS33S2100000_9(str10, TEImageFactory.getImageInfo(activity.getContentResolver(), str10), str, 11));
                pack.setType(InfiniPackMode.SINGLE_IMAGE);
                final String str11 = str10;
                final boolean z7 = z;
                final Effect effect2 = effect;
                final int i2 = i;
                final boolean z8 = z2;
                final AiProfileModelResponse aiProfileModelResponse2 = aiProfileModelResponse;
                final String str12 = str2;
                final boolean z9 = z3;
                final String str13 = str3;
                final Integer num2 = num;
                final String str14 = str4;
                final String str15 = str5;
                final AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum2 = aiGenerationTaskMediaEnum;
                final List<AigcMedia> list3 = list;
                final boolean z10 = z4;
                final String str16 = str6;
                final String str17 = str;
                final String str18 = str7;
                final String str19 = str8;
                final List<String> list4 = list2;
                final Map<String, String> map2 = map;
                final String str20 = str9;
                final boolean z11 = z5;
                final boolean z12 = z6;
                pack.aiCreationComposer(new Function1<AICreationComposer, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$launchToInfiniEditActivityWithoutDraft$buildSingleImagePack$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AICreationComposer aICreationComposer) {
                        AICreationComposer aiCreationComposer = aICreationComposer;
                        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
                        aiCreationComposer.setAiCreationModel(AICreationQueueServiceImpl.LJIJ(z7, effect2, i2, z8, aiProfileModelResponse2, str12, z9, str13, num2, str14, str15, aiGenerationTaskMediaEnum2, list3, z10, str16, str17, str18, str19, list4, map2, str20, z11, z12));
                        aiCreationComposer.setAigcInfoModel(AICreationQueueServiceImpl.LJIJI(i2, str14, str11));
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [T, kotlinx.coroutines.Job] */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public final boolean tryEnterEditPageWithoutDraft(final Context context, String taskId, String effectId, String str, String str2, String str3, List<String> list, List<String> list2, String str4, String str5, String str6, boolean z, String str7, String str8, String str9, String str10, String str11, String str12, int i, Integer num, String str13, Map<String, String> map, boolean z2, final C0GNG c0gng, boolean z3, boolean z4) {
        C0GNS c0gnsAigcPerfMonitorService;
        C0GNS c0gnsAigcPerfMonitorService2;
        C417680GJf c417680GJfLIZJ;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (c0gng != null && (c417680GJfLIZJ = c0gng.LIZJ()) != null) {
            c417680GJfLIZJ.LIZLLL = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/edit, tryEnterEditPageWithoutDraft startActivityName=");
        sb.append(str9);
        IMLog.i(StringBuilderCache.release(sb));
        if (context == null || (!z2 && ((str3 == null || str3.length() == 0) && ((str2 == null || str2.length() == 0) && (list2 == null || list2.isEmpty()))))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notice click params error context ");
            sb2.append(context);
            sb2.append(" videoUrl: ");
            sb2.append(str3);
            sb2.append(" imageUrl: ");
            sb2.append(str2);
            sb2.append(" multiImageUrlList: ");
            sb2.append(list2);
            AICreationQueueMobHelper.LJ(false, null, -100011, StringBuilderCache.release(sb2), 0L, 34);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (c0gnsAigcPerfMonitorService = orNull.aigcPerfMonitorService()) != null) {
                c0gnsAigcPerfMonitorService.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(301));
            }
            return false;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, context);
            IExternalService orNull2 = IExternalService.Companion.getOrNull();
            if (orNull2 != null && (c0gnsAigcPerfMonitorService2 = orNull2.aigcPerfMonitorService()) != null) {
                c0gnsAigcPerfMonitorService2.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(302));
            }
            return false;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        long jCurrentTimeMillis = System.currentTimeMillis();
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZJ = "加载中";
        c1883160yzn.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$dialog$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$dialog$1$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$dialog$1$1 aICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$dialog$1$1, View view) {
                C0GNS c0gnsAigcPerfMonitorService3;
                Job job = objectRef.element;
                String simpleName = null;
                if (job == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("job");
                } else {
                    Job job2 = job;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                }
                IExternalService orNull3 = IExternalService.Companion.getOrNull();
                if (orNull3 != null && (c0gnsAigcPerfMonitorService3 = orNull3.aigcPerfMonitorService()) != null) {
                    c0gnsAigcPerfMonitorService3.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng, null, AFLambdaS362S0000000_9.get$arr$(308));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(aICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$dialog$1$1.toString());
                        sb3.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$dialog$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$dialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        final InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        CoroutineExceptionHandler coroutineExceptionHandler = new CoroutineExceptionHandler() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$exceptionHandler$1
            @Override // kotlin.coroutines.CoroutineContext.Element
            public final CoroutineContext.Key<?> getKey() {
                return CoroutineExceptionHandler.Key;
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
                return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
                return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
            }

            @Override // kotlin.coroutines.CoroutineContext
            public final CoroutineContext plus(CoroutineContext coroutineContext) {
                return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
                return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
            }

            @Override // kotlinx.coroutines.CoroutineExceptionHandler
            public final void handleException(CoroutineContext coroutineContext, final Throwable exception) {
                Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
                Intrinsics.checkNotNullParameter(exception, "exception");
                final InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                final Context context2 = context;
                final C0GNG c0gng2 = c0gng;
                FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterEditPageWithoutDraft$exceptionHandler$1$handleException$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0GNS c0gnsAigcPerfMonitorService3;
                        interfaceC679930Qey.dismiss();
                        CreativeStyleToastFactory.LIZJ(context2, "下载失败，请稍后重试");
                        C0GE0 c0ge0 = C0GE0.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("click notice error : ");
                        sb3.append(exception.getMessage());
                        C1G59.LJIILJJIL(c0ge0, "aigc_unify", StringBuilderCache.release(sb3));
                        IExternalService orNull3 = IExternalService.Companion.getOrNull();
                        if (orNull3 != null && (c0gnsAigcPerfMonitorService3 = orNull3.aigcPerfMonitorService()) != null) {
                            c0gnsAigcPerfMonitorService3.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", c0gng2, null, new ALambdaS893S0100000_9(exception, 455));
                        }
                    }
                });
            }
        };
        AILivePhotoWatermarkUtils.LIZIZ();
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(coroutineExceptionHandler)), null, null, new AnonymousClass3(effectId, str4, c0gng, z2, taskId, str3, list, list2, str, str2, i, str5, z, interfaceC679930QeyLIZ, objectRef, context, str9, str6, str7, str8, str10, str11, str12, num, str13, map, z4, z3, jCurrentTimeMillis, null), 3, null);
        if (z3 && AigcUgcFusionMainConfig.LIZ()) {
            LJJIFFI(taskId);
        }
        return true;
    }
}
