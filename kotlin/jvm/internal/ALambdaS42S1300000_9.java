package kotlin.jvm.internal;

import X.AbstractC751790TUg;
import X.C0GC9;
import X.C0GJT;
import X.C0GK2;
import X.C0GNG;
import X.C0GNX;
import X.C0TDB;
import X.C1281390jLC;
import X.C1FTD;
import X.C432500Gqr;
import X.C500380Jd3;
import X.InterfaceC2259561DPj;
import android.app.Activity;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController;
import com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.external.ui.ChangeBanMusicConfig;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloadService;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloader;
import com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.MusicEditButton;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ALambdaS42S1300000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S1300000_9(MusicModel musicModel, MusicDetailBottomController musicDetailBottomController, String str, C1281390jLC c1281390jLC, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicModel;
        this.l3 = musicDetailBottomController;
        this.s0 = str;
        this.l2 = c1281390jLC;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        C0GNX path = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.LIZIZ(aLambdaS42S1300000_9.s0, (C0GNG) aLambdaS42S1300000_9.l2, (Long) aLambdaS42S1300000_9.l3, (Function1) aLambdaS42S1300000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        C0GNX path = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.LIZLLL(aLambdaS42S1300000_9.s0, (C0GNG) aLambdaS42S1300000_9.l2, (Long) aLambdaS42S1300000_9.l3, (Function1) aLambdaS42S1300000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        AlbumLivePhotoRepo.LIZJ = (Effect) obj;
        ((InfiniAICreationNewComponent) aLambdaS42S1300000_9.l3).h1(aLambdaS42S1300000_9.s0, CollectionsKt__CollectionsJVMKt.listOf((AIGenerationLivePhotoInfo) aLambdaS42S1300000_9.l2), (List) aLambdaS42S1300000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        InfiniComposer infini = (InfiniComposer) obj;
        Intrinsics.checkNotNullParameter(infini, "$this$infini");
        infini.setEnterFrom("change_music_video");
        infini.pack(new ALambdaS91S1200000_9(aLambdaS42S1300000_9.s0, (ChangeBanMusicConfig) aLambdaS42S1300000_9.l2, (VEUtils.VEVideoFileInfo) aLambdaS42S1300000_9.l3, 5));
        Aweme aweme = (Aweme) aLambdaS42S1300000_9.l1;
        MusicEditButton musicEditButton = aweme.musicEditButton;
        if (musicEditButton != null && musicEditButton.inMusicEditExpire) {
            infini.audio(new ALambdaS893S0100000_9(aweme, 164));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        MusicModel musicModel = (MusicModel) aLambdaS42S1300000_9.l1;
        Intrinsics.checkNotNull(musicModel);
        MusicDetailBottomController musicDetailBottomController = (MusicDetailBottomController) aLambdaS42S1300000_9.l3;
        if (MusicDetailShootUtils.LIZ(musicModel, musicDetailBottomController.LIZIZ, musicDetailBottomController.LIZ)) {
            C432500Gqr.LIZ(((MusicDetailBottomController) aLambdaS42S1300000_9.l3).LIZ, (C1281390jLC) aLambdaS42S1300000_9.l2, aLambdaS42S1300000_9.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS42S1300000_9.l1;
        final Creation creation = (Creation) aLambdaS42S1300000_9.l2;
        final String str = aLambdaS42S1300000_9.s0;
        final Map map = (Map) aLambdaS42S1300000_9.l3;
        execute.asyncService(activity, "im", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils$startEmojiEdit$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = execute.composerService();
                final String str2 = str;
                final Activity activity2 = activity;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0Glm
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "IMEmojiEditFinishCallback";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str3, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        if (z && flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, str2)) {
                            activity2.finish();
                        }
                    }
                });
                Activity activity3 = activity;
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity3, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), null, null, 384, null);
                CreativeMonitorExperiment.LJII("enter_emoji_edit", new ALambdaS886S0100000_2(map, (Map<String, String>) 373));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS42S1300000_9.l2).LJJIII());
        creativeMobEvent.appendParam("shoot_way", ((AwemeDraft) aLambdaS42S1300000_9.l2).LJLZ());
        creativeMobEvent.appendParam("content_type", ((AwemeDraft) aLambdaS42S1300000_9.l2).LJJI());
        creativeMobEvent.appendParam("content_source", ((AwemeDraft) aLambdaS42S1300000_9.l2).LJJ());
        creativeMobEvent.appendParam("error_msg", aLambdaS42S1300000_9.s0);
        creativeMobEvent.appendParam("draft_type", ((AwemeDraft) aLambdaS42S1300000_9.l2).LJJIJIL());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((AbstractC751790TUg) aLambdaS42S1300000_9.l3).LIZ);
        ((Function1) aLambdaS42S1300000_9.l1).invoke(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        long jCurrentTimeMillis;
        C0GNX path = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        path.step(AIGCPerfMonitor.LIZIZ(aLambdaS42S1300000_9.s0, false), (Long) aLambdaS42S1300000_9.l3);
        path.param("step_name", aLambdaS42S1300000_9.s0);
        Long l = (Long) aLambdaS42S1300000_9.l3;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        path.param("timestamp", jCurrentTimeMillis);
        Function1 function1 = (Function1) aLambdaS42S1300000_9.l1;
        if (function1 != null) {
            function1.invoke(path);
        }
        path.LJ((C0GNG) aLambdaS42S1300000_9.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        InfiniProjectData editorData;
        EditPermissionModel editPermissionModel;
        CreationData creationData = (CreationData) obj;
        if (creationData == null) {
            Continuation continuation = (Continuation) aLambdaS42S1300000_9.l1;
            C0GC9 c0gc9 = new C0GC9(null, "草稿损坏，不支持存本地");
            Result.m1866constructorimpl(c0gc9);
            continuation.resumeWith(c0gc9);
        } else {
            creationData.setRestoreType(1);
            creationData.setFromDraft(true);
            EditReportModel editReportModel = creationData.getEditReportModel();
            if (editReportModel != null) {
                editReportModel.setEnterMethod(aLambdaS42S1300000_9.s0);
            }
            if (((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().isDataFriendsDailyPermissionIllegal(creationData) && (editPermissionModel = creationData.getEditPermissionModel()) != null) {
                AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.DRAFT_SAVE_CHECK;
                String creationId = creationData.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                C0TDB.LJIIJJI(new C1FTD(awemePermissionModifierTag, creationId, null), editPermissionModel);
            }
            if (((DraftLoadFrom) aLambdaS42S1300000_9.l2).getEditDraftFrom() == 5 && EditorPerfOptSwitch.LIZ().getEditPublishReeditClearTimesOpt() && (editorData = creationData.getEditorData()) != null) {
                editorData.setTimeStamp(new InfiniTimeStampData());
            }
            C0GJT c0gjt = (C0GJT) aLambdaS42S1300000_9.l3;
            if (c0gjt != null) {
                c0gjt.LIZJ(creationData, DraftRestorerFrom.SAVE_LOCAL_FROM_DRAFT);
            }
            Continuation continuation2 = (Continuation) aLambdaS42S1300000_9.l1;
            C0GC9 c0gc92 = new C0GC9(creationData, "");
            Result.m1866constructorimpl(c0gc92);
            continuation2.resumeWith(c0gc92);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS42S1300000_9 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS42S1300000_9.invoke$2(kotlin.jvm.internal.ALambdaS42S1300000_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0GiW] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS42S1300000_9 aLambdaS42S1300000_9, Object obj) {
        List<String> listEmptyList;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final ChangeBanMusicHelper changeBanMusicHelper = (ChangeBanMusicHelper) aLambdaS42S1300000_9.l3;
        String str = aLambdaS42S1300000_9.s0;
        Intrinsics.checkNotNull(str);
        final Aweme aweme = (Aweme) aLambdaS42S1300000_9.l1;
        final Activity activity = (Activity) aLambdaS42S1300000_9.l2;
        changeBanMusicHelper.getClass();
        CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - start download video and voice");
        changeBanMusicHelper.LJIIJ = execute.configService().cacheConfig().cacheDir();
        StringBuilder sb = StringBuilderCache.get();
        String str2 = changeBanMusicHelper.LJIIJ;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOutPutDir");
            str2 = null;
        }
        sb.append(str2);
        sb.append(str);
        sb.append(".mp4");
        changeBanMusicHelper.LJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        String str3 = changeBanMusicHelper.LJIIJ;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOutPutDir");
            str3 = null;
        }
        sb2.append(str3);
        sb2.append("temp_");
        sb2.append(str);
        sb2.append(".mp4");
        changeBanMusicHelper.LJFF = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        String str4 = changeBanMusicHelper.LJIIJ;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOutPutDir");
            str4 = null;
        }
        sb3.append(str4);
        sb3.append("temp_");
        sb3.append(str);
        sb3.append(".wav");
        changeBanMusicHelper.LJI = StringBuilderCache.release(sb3);
        if (FileHelper.LIZ(changeBanMusicHelper.LJ) && new File(changeBanMusicHelper.LJ).length() != 0) {
            changeBanMusicHelper.LIZLLL(aweme);
        } else {
            if (!FileHelper.LIZ(changeBanMusicHelper.LJ)) {
                String str5 = changeBanMusicHelper.LJIIJ;
                if (str5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOutPutDir");
                    str5 = null;
                }
                FileHelper.LIZJ(str5, false);
            }
            final String str6 = changeBanMusicHelper.LJIIJ;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOutPutDir");
                str6 = null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append(".mp4");
            String strRelease = StringBuilderCache.release(sb4);
            if (ABManager.getInstance().getBooleanValue(true, "ban_music_change_loading_support_cancel", 31744, true)) {
                List<String> list = changeBanMusicHelper.LIZLLL;
                if (list != null && (!((ArrayList) list).isEmpty())) {
                    if (list.size() > 1) {
                        listEmptyList = list.subList(1, list.size());
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
                    AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(list.get(0));
                    absDownloadTaskWith.LIZJ(listEmptyList);
                    absDownloadTaskWith.name(strRelease);
                    absDownloadTaskWith.savePath(str6);
                    absDownloadTaskWith.retryCount(3);
                    absDownloadTaskWith.LJJIJIIJIL = 3;
                    absDownloadTaskWith.monitorScene("change_ban_music_download_image");
                    absDownloadTaskWith.autoRemoveListener(downloadServiceManager.isAutoRemoveListener());
                    absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0Gih
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onStart(DownloadInfo downloadInfo) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("change ban music - downloadVideo - start, filePath=");
                            sb5.append(str6);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb5));
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onCanceled(DownloadInfo downloadInfo) {
                            super.onCanceled(downloadInfo);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("change ban music - downloadVideo - cancel, filePath=");
                            sb5.append(str6);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb5));
                            changeBanMusicHelper.LJII(0, "download cancel", false);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            String strLIZ = C427480Gil.LIZ(downloadInfo);
                            if (new File(strLIZ).length() == 0) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("change music ban download file size == 0: ");
                                sb5.append(changeBanMusicHelper.LIZLLL);
                                CrashlyticsWrapper.logException(new Exception(StringBuilderCache.release(sb5)));
                                changeBanMusicHelper.LJII(-100001, "download success but file size is 0", false);
                                ChangeBanMusicHelper changeBanMusicHelper2 = changeBanMusicHelper;
                                Activity activity2 = changeBanMusicHelper2.LIZ;
                                if (activity2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    activity2 = null;
                                }
                                changeBanMusicHelper2.LJFF(activity2.getString(R.string.__res_0x7f112621));
                                return;
                            }
                            ChangeBanMusicHelper changeBanMusicHelper3 = changeBanMusicHelper;
                            changeBanMusicHelper3.LJ = strLIZ;
                            changeBanMusicHelper3.LIZLLL(aweme);
                            changeBanMusicHelper.LJII(0, "", true);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("change ban music - downloadVideo - success, filePath=");
                            sb6.append(str6);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb6));
                        }

                        /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onFailed(com.ss.android.socialbase.downloader.model.DownloadInfo r6, com.ss.android.socialbase.downloader.exception.BaseException r7) {
                            /*
                                r5 = this;
                                com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper r0 = r2
                                r4 = 0
                                r0.LJFF(r4)
                                com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper r3 = r2
                                r2 = 0
                                if (r7 == 0) goto L41
                                int r1 = r7.getErrorCode()
                                java.lang.String r0 = r7.getErrorMessage()
                                if (r0 != 0) goto L17
                            L15:
                                java.lang.String r0 = ""
                            L17:
                                r3.LJII(r1, r0, r2)
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "change ban music - downloadVideoWithDownloader - fail, filePath="
                                r1.append(r0)
                                java.lang.String r0 = r3
                                r1.append(r0)
                                java.lang.String r0 = ", msg="
                                r1.append(r0)
                                if (r7 == 0) goto L33
                                java.lang.String r4 = r7.getErrorMessage()
                            L33:
                                r1.append(r4)
                                java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                r1 = 4
                                java.lang.String r0 = "change_ban_music"
                                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
                                return
                            L41:
                                r1 = 0
                                goto L15
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C427440Gih.onFailed(com.ss.android.socialbase.downloader.model.DownloadInfo, com.ss.android.socialbase.downloader.exception.BaseException):void");
                        }
                    });
                    changeBanMusicHelper.LJIIJJI = Integer.valueOf(absDownloadTaskWith.download());
                }
            } else {
                DuetReactVideoDownloadService duetReactVideoDownloadServiceLJ = DuetReactVideoDownloader.LJ();
                if (duetReactVideoDownloadServiceLJ != 0) {
                    duetReactVideoDownloadServiceLJ.LIZLLL(aweme, str6, strRelease, new InterfaceC2259561DPj() { // from class: X.0GiW
                        @Override // X.InterfaceC2259561DPj
                        public final String getFrom() {
                            return "banmusic";
                        }

                        @Override // X.InterfaceC2259561DPj
                        public final void onStart() {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("change ban music - downloadVideoWithDownloader - start, filePath=");
                            sb5.append(str6);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb5));
                        }

                        @Override // X.InterfaceC2259561DPj
                        public final void onProgress(int i, long j, long j2) {
                            ChangeBanMusicHelper changeBanMusicHelper2 = changeBanMusicHelper;
                            changeBanMusicHelper2.LJIIZILJ = i;
                            changeBanMusicHelper2.getClass();
                        }

                        @Override // X.InterfaceC2259561DPj
                        public final void LIZIZ(Exception exc, Integer num, String str7) {
                            int iIntValue;
                            String str8;
                            changeBanMusicHelper.LJFF(null);
                            ChangeBanMusicHelper changeBanMusicHelper2 = changeBanMusicHelper;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (str7 == null) {
                                str8 = "";
                            } else {
                                str8 = str7;
                            }
                            changeBanMusicHelper2.LJII(iIntValue, str8, false);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("change ban music - downloadVideoWithDownloader - fail, filePath=");
                            sb5.append(str6);
                            sb5.append(", msg=");
                            sb5.append(str7);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb5));
                        }

                        @Override // X.InterfaceC2259561DPj
                        public final void LIZJ(String url, int i, Aweme aweme2, String fullFilePath) {
                            Intrinsics.checkNotNullParameter(url, "url");
                            Intrinsics.checkNotNullParameter(fullFilePath, "fullFilePath");
                            if (new File(fullFilePath).length() == 0) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("change music ban download file size == 0: ");
                                sb5.append(changeBanMusicHelper.LIZLLL);
                                CrashlyticsWrapper.logException(new Exception(StringBuilderCache.release(sb5)));
                                changeBanMusicHelper.LJII(-100001, "download success but file size is 0", false);
                                ChangeBanMusicHelper changeBanMusicHelper2 = changeBanMusicHelper;
                                Activity activity2 = changeBanMusicHelper2.LIZ;
                                if (activity2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    activity2 = null;
                                }
                                changeBanMusicHelper2.LJFF(activity2.getString(R.string.__res_0x7f112621));
                                return;
                            }
                            ChangeBanMusicHelper changeBanMusicHelper3 = changeBanMusicHelper;
                            changeBanMusicHelper3.LJ = fullFilePath;
                            changeBanMusicHelper3.LIZLLL(aweme);
                            changeBanMusicHelper.LJII(0, "", true);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("change ban music - downloadVideoWithDownloader - success, filePath=");
                            sb6.append(str6);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb6));
                        }
                    });
                }
            }
            changeBanMusicHelper.LJIIZILJ = 0;
            changeBanMusicHelper.LJIJ.postDelayed(new Runnable() { // from class: X.0Gid
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ChangeBanMusicHelper changeBanMusicHelper2 = changeBanMusicHelper;
                    if (changeBanMusicHelper2.LJIIZILJ == 0) {
                        changeBanMusicHelper2.LJFF(activity.getString(R.string.__res_0x7f112624));
                    }
                }
            }, 60000L);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S1300000_9(String str, String str2, C0GNG c0gng, Long l, Function1<? super C0GK2, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l3 = c0gng;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S1300000_9(Activity activity, Activity activity2, Creation creation, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = activity;
        this.l2 = activity2;
        this.s0 = creation;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S1300000_9(String str, String str2, Long l, Function1<? super C0GNX, Unit> function1, C0GNG c0gng) {
        super(1);
        this.$t = c0gng;
        this.s0 = str;
        this.l3 = str2;
        this.l1 = l;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S1300000_9(AwemeDraft awemeDraft, AwemeDraft awemeDraft2, String str, AbstractC751790TUg abstractC751790TUg, Function1<? super EventMapBuilder, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = awemeDraft;
        this.s0 = awemeDraft2;
        this.l3 = str;
        this.l1 = abstractC751790TUg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S1300000_9(Aweme aweme, String str, ChangeBanMusicConfig changeBanMusicConfig, VEUtils.VEVideoFileInfo vEVideoFileInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.s0 = str;
        this.l2 = changeBanMusicConfig;
        this.l3 = vEVideoFileInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S1300000_9(Continuation continuation, Continuation<? super C0GC9> continuation2, String str, DraftLoadFrom draftLoadFrom, C0GJT c0gjt) {
        super(1);
        this.$t = c0gjt;
        this.l1 = continuation;
        this.s0 = continuation2;
        this.l2 = str;
        this.l3 = draftLoadFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S1300000_9(ChangeBanMusicHelper changeBanMusicHelper, String str, Aweme aweme, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l3 = changeBanMusicHelper;
        this.s0 = str;
        this.l1 = aweme;
        this.l2 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S1300000_9(InfiniAICreationNewComponent infiniAICreationNewComponent, InfiniAICreationNewComponent infiniAICreationNewComponent2, AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo, List<String> list, String str) {
        super(1);
        this.$t = str;
        this.l3 = infiniAICreationNewComponent;
        this.l2 = infiniAICreationNewComponent2;
        this.l1 = aIGenerationLivePhotoInfo;
        this.s0 = list;
    }
}
