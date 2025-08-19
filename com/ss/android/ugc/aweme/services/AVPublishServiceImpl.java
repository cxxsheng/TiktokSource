package com.ss.android.ugc.aweme.services;

import X.C0GES;
import X.C0GFS;
import X.C0GHI;
import X.C0LKW;
import X.C0QZ8;
import X.C0R66;
import X.C0REM;
import X.C0S1E;
import X.C0S1H;
import X.C0SYG;
import X.C0T4B;
import X.C0TAY;
import X.C0TD8;
import X.C0TEP;
import X.C0TEQ;
import X.C0TJP;
import X.C0TK4;
import X.C0TMS;
import X.C0TRK;
import X.C0TXK;
import X.C0TXV;
import X.C0TYF;
import X.C1763920vtT;
import X.C1879630yu6;
import X.C1898770zOy;
import X.C1ANI;
import X.C1BSO;
import X.C1DRD;
import X.C1DSH;
import X.C1G59;
import X.C21448618q1;
import X.C2255641DAh;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C2276561Dwx;
import X.C2317371Fga;
import X.C2325508x8;
import X.C362201Mb;
import X.C416000GCt;
import X.C426320Ggt;
import X.C427270GiQ;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C545560LLb;
import X.C676230QXq;
import X.C695660RAj;
import X.C701330RWe;
import X.C701360RWh;
import X.C701580RXd;
import X.C701690RXo;
import X.C715310Ruw;
import X.C719710S4w;
import X.C746370T9k;
import X.C746410T9o;
import X.C747690TEm;
import X.C748080TFz;
import X.C749650TMa;
import X.C751210TSa;
import X.C752570TXg;
import X.C754730TcK;
import X.C756580TfJ;
import X.C763670Tqk;
import X.C763710Tqo;
import X.InterfaceC1114790f0U;
import X.InterfaceC428000Gjb;
import X.InterfaceC701680RXn;
import X.InterfaceC748680TIh;
import X.InterfaceC750720TQd;
import X.ViewOnClickListenerC763630Tqg;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.autoretry.AutoRetryInfo;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.cache.LocalImageCache;
import com.ss.android.ugc.aweme.cache.LocalUrlModel;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.checkpoint.CheckPointExitInfoHelper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl;
import com.ss.android.ugc.aweme.download.DownloadImageManager;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.extension.group.GroupPublishExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppMessageServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGamePublishServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.ABToolsCompileSingleVideoFile;
import com.ss.android.ugc.aweme.property.EnableUploadMetadata;
import com.ss.android.ugc.aweme.property.MusicPanelMicPermissionTips;
import com.ss.android.ugc.aweme.property.PinchCanvasRememberLast;
import com.ss.android.ugc.aweme.property.VegaAnchorConfig;
import com.ss.android.ugc.aweme.publish.HealthScoreSwitch;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.scheduler.PublishLifecycleRegistry;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.AVPublishServiceImpl;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.download.DuetResourceDownloadListener;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.services.publish.GroupPublishModel;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IPublishService;
import com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason;
import com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder;
import com.ss.android.ugc.aweme.services.utils.PublishServicesKtAdapterKt;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.services.video.IMiniGameMergePublishService;
import com.ss.android.ugc.aweme.services.video.IMiniGamePublishCallback;
import com.ss.android.ugc.aweme.services.video.IPublishMaterialsCacheMockTool;
import com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService;
import com.ss.android.ugc.aweme.setting.LiveNoticeSettings;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.callback.AvatarPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.callback.CanvasBackgroundPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.callback.MiniAppShortVideoPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.callback.XiguaShortVideoPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic.ChangeBanMusicPublishHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.model.BehaviorType;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishAweme;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.ImShortCutPublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.ui.ChangeBanMusicFailedPopView;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.LivePublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.UploadRecoverPopView;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPermissionUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.util.PublishSuccessCustomAlterManager;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper;
import com.ss.android.ugc.aweme.shortvideo.widget.ShareCommentPublishDialog;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectLegacyKt;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.RecommendCameraPositionCache;
import com.ss.android.ugc.aweme.utils.RecommendCameraPositionCacheSwitch;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.wavepublish.MLVPublishProgressStartFromZero;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.SlidesForceClearStartAtlasDataSwitch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS41S0100100_13;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public class AVPublishServiceImpl implements IAVPublishService {
    public static AVPublishServiceImpl sInstance;
    public IAVPublishService.EncodeSynthetiseCallback encodeSynthetiseCallback;
    public FragmentActivity liveActivity;
    public InterfaceC428000Gjb liveDialog;
    public IAVPublishService.onLivePublishCallback livePublishCallback;
    public IAVPublishService.LiveThumCallback liveThumCallback;

    public static /* synthetic */ Unit lambda$checkIsAlreadyPublished$9(EventMapBuilder eventMapBuilder) {
        return null;
    }

    public static /* synthetic */ void lambda$needRestoreCheckPoint$1() {
    }

    public static /* synthetic */ Unit lambda$requestMusicPanelAudioPermission$23() {
        return null;
    }

    public static /* synthetic */ Unit lambda$requestMusicPanelAudioPermission$24() {
        return null;
    }

    public static /* synthetic */ Unit lambda$startECPublishDirectly$4(AwemeDraft awemeDraft) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean getPublishParallelAB() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void markFromClick() {
        C695660RAj.LIZ = 0;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int publishedAwemeMaxReeditMinute() {
        return 30;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public ISyncToBeautyMeService creationSyncService() {
        return SyncToBeautyMeService.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public AVChallenge getCurChallenge() {
        return C701580RXd.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean getKitManageRegister() {
        return C701690RXo.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public IAVPublishService.onLivePublishCallback getLivePublishCallback() {
        return this.livePublishCallback;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public IAVPublishService.LiveThumCallback getLiveThumCallback() {
        return this.liveThumCallback;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public IPublishMaterialsCacheMockTool getPublishMaterialsCacheMockTool() {
        return new IPublishMaterialsCacheMockTool() { // from class: X.0TYA
            @Override // com.ss.android.ugc.aweme.services.video.IPublishMaterialsCacheMockTool
            public final boolean mockImageCacheFileBroke(String imageUri) {
                Intrinsics.checkNotNullParameter(imageUri, "imageUri");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.video.IPublishMaterialsCacheMockTool
            public final boolean mockImageClearCache() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.video.IPublishMaterialsCacheMockTool
            public final boolean mockVideoCacheFileBroke(String awemeId) {
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.video.IPublishMaterialsCacheMockTool
            public final boolean mockVideoClearCache() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.video.IPublishMaterialsCacheMockTool
            public final boolean mockVideoUriNotMatch(String awemeId) {
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setTasksStatusByPublishParallelType() {
        PublishScheduler.isEnterPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startCacheTask() {
        PublishScheduler.startCacheTask();
    }

    /* renamed from: com.ss.android.ugc.aweme.services.AVPublishServiceImpl$6, reason: invalid class name */
    public class AnonymousClass6 implements Function0<Unit> {
        public final /* synthetic */ FragmentActivity val$activity;
        public final /* synthetic */ CreationData val$creationData;
        public final /* synthetic */ String val$enterFrom;
        public final /* synthetic */ Intent val$intent;
        public final /* synthetic */ IAVPublishService.QuickPublishFrom val$quickPublishFrom;

        public static /* synthetic */ Object lambda$invoke$0() {
            throw new IllegalArgumentException("这里为啥不实现？");
        }

        /* JADX WARN: Removed duplicated region for block: B:128:0x0435  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0442  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x0450  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x0462  */
        /* JADX WARN: Removed duplicated region for block: B:147:0x04a9  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x04d5  */
        /* JADX WARN: Removed duplicated region for block: B:156:0x0503  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x0506  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x01c2  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x01f2  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x024f  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x02c1  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public kotlin.Unit invoke() throws java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 1759
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.AnonymousClass6.invoke():kotlin.Unit");
        }

        public AnonymousClass6(IAVPublishService.QuickPublishFrom quickPublishFrom, FragmentActivity fragmentActivity, Intent intent, CreationData creationData, String str) {
            this.val$quickPublishFrom = quickPublishFrom;
            this.val$activity = fragmentActivity;
            this.val$intent = intent;
            this.val$creationData = creationData;
            this.val$enterFrom = str;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean checkIsAlreadyPublishedWithoutToast() {
        return PublishScheduler.isEnterPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public AVNationalTask getAVNationalTask() {
        return C701690RXo.LJ().LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public C701360RWh getAVNationalTaskTips() {
        return C701690RXo.LJ().LJFF;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<PublishModel> getAllPublishModel() {
        return PublishScheduler.getAllPublishModel();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<PublishAweme> getAllPublishPreviewAweme() {
        return PublishScheduler.getAllPublishPreviewAweme();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public AVMusic getCurMusic() {
        return C701690RXo.LJ().LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getLastTaskId() {
        return PublishScheduler.getLastPublishTaskId();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int getLiveNoticeSetting() {
        return LiveNoticeSettings.get();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int getPublishTaskSize() {
        return PublishScheduler.getPublishTaskListSize();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<String> getPublishingDraftKey() {
        return PublishScheduler.getPublishingDraftKey();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getShootWay() {
        return C701690RXo.LJ().LJI;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public VideoBindMaterial getVideoBindMaterial() {
        return C701690RXo.LJ().LJ;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishable() {
        return !PublishScheduler.isPublishing();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishing() {
        return PublishScheduler.isPublishing();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean nextPublishTaskExist() {
        return PublishScheduler.nextPublishTaskExist();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int nextPublishTaskSize() {
        return PublishScheduler.nextPublishTaskSize();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void removeAVNationalTaskTips() {
        C701690RXo.LJ().LJFF = null;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void removeVideoBindMaterial() {
        C701690RXo.LJ().LJ = null;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean disableHeicInLowDevice() {
        return SettingsManager.getInstance().getBooleanValue("disable_heic_in_low_device", true);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean duetWithOriginImageProfile() {
        return ABManager.getInstance().getBooleanValue(true, "record_image_album_duet_with_origin_profile_enable", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean duetWithOriginVideoProfile() {
        return ABManager.getInstance().getBooleanValue(true, "record_video_duet_with_origin_profile_enable", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean enablePreUpload() {
        return C2268221DjV.LIZ().LJIJJLI().getEnablePreUpload(false);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int getPublishDialogProgressBg() {
        C749650TMa.LIZ.getClass();
        return R.drawable.__res_0x7f080cbb;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getUploadRecoverPath() {
        C749650TMa.LIZ.getClass();
        return C749650TMa.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isLocationPermissionGranted() {
        return CreativePermissionManager.LIZ(C2268221DjV.LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String musicPanelNoMicPermissionTips() {
        Lazy lazy = MusicPanelMicPermissionTips.LIZ;
        return (String) MusicPanelMicPermissionTips.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean needRestoreCheckPoint() {
        return C2317371Fga.LJJIII.LJJJJJ().getNeedRestoreImmediately();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean optPassAnchorId() {
        return ABManager.getInstance().getBooleanValue(true, "opt_publish_pass_anchor_id", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean vegaUseNewImplement() {
        return VegaAnchorConfig.LIZ().LIZLLL();
    }

    /* renamed from: com.ss.android.ugc.aweme.services.AVPublishServiceImpl$1, reason: invalid class name */
    public class AnonymousClass1 implements IPublishService.OnGetRecoverDraftCallback {
        public final /* synthetic */ FragmentActivity val$context;
        public final /* synthetic */ boolean val$isAppRecover;
        public final /* synthetic */ boolean val$isServerException;

        @Override // com.ss.android.ugc.aweme.services.publish.IPublishService.OnGetRecoverDraftCallback
        public void onFail() {
            C749650TMa.LIZ.getClass();
            String strLJFF = C749650TMa.LJFF();
            if (this.val$isServerException || !TextUtils.isEmpty(strLJFF)) {
                C749650TMa.LJIIJ("");
                C545560LLb.LIZJ.LJIIJ("AVPublishServiceImpl showUploadRecoverIfNeed show toast publish onFail");
            }
        }

        @Override // com.ss.android.ugc.aweme.services.publish.IPublishService.OnGetRecoverDraftCallback
        public void onSuccess(final AwemeDraft awemeDraft) {
            IExternalService.Companion.asyncSpi(this.val$context).execute(new Function1<IExternalService, Object>() { // from class: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.1.1
                @Override // kotlin.jvm.functions.Function1
                public Object invoke(IExternalService iExternalService) {
                    iExternalService.asyncServiceWithOutPanel("AVPublishServiceImpl#showUploadRecoverIfNeed", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.1.1.1
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public void onLoad(AsyncAVService asyncAVService, long j) {
                            C03561 c03561 = C03561.this;
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            AVPublishServiceImpl.this.showErrorDialog(awemeDraft, anonymousClass1.val$context, anonymousClass1.val$isAppRecover);
                        }
                    });
                    return null;
                }
            });
        }

        public AnonymousClass1(FragmentActivity fragmentActivity, boolean z, boolean z2) {
            this.val$context = fragmentActivity;
            this.val$isAppRecover = z;
            this.val$isServerException = z2;
        }
    }

    public static AVPublishServiceImpl getInstance() {
        if (sInstance == null) {
            synchronized (C0SYG.class) {
                if (sInstance == null) {
                    sInstance = new AVPublishServiceImpl();
                }
            }
        }
        return sInstance;
    }

    public static /* synthetic */ void lambda$needRestoreCheckPoint$0() {
        if (C2268221DjV.LIZ() == null) {
            AVInitializerImpl.LIZIZ().initAvEnv(ApplicationHolder.getApplication());
            AVInitializerImpl.LIZIZ().initialize(ApplicationHolder.getApplication());
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public MusicModel getCurMusicModel() {
        return C2268221DjV.LIZ().LJLJLLL().LJIIL(C701690RXo.LJ().LIZ);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getHideDraftCreationIdOnAutoRetry() {
        AutoRetryInfo autoRetryInfo;
        if (AutoRetryController.LIZLLL() && (autoRetryInfo = AutoRetryController.LIZIZ().LIZ) != null) {
            return autoRetryInfo.getCreationId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<InputFilter> getPublishTitleInputFilterList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0TK4());
        arrayList.add(new C746370T9k());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showUploadingDialog() {
        InterfaceC428000Gjb interfaceC428000Gjb = this.liveDialog;
        if (interfaceC428000Gjb != null && !interfaceC428000Gjb.isShowing()) {
            this.liveDialog.show();
        }
        this.liveDialog = null;
    }

    /* renamed from: com.ss.android.ugc.aweme.services.AVPublishServiceImpl$9, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass9 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$ugc$aweme$services$video$IAVPublishService$QuickPublishFrom;

        static {
            int[] iArr = new int[IAVPublishService.QuickPublishFrom.values().length];
            $SwitchMap$com$ss$android$ugc$aweme$services$video$IAVPublishService$QuickPublishFrom = iArr;
            try {
                iArr[IAVPublishService.QuickPublishFrom.PUBLISH_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.AVPublishServiceImpl$9", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$aweme$services$video$IAVPublishService$QuickPublishFrom[IAVPublishService.QuickPublishFrom.EDIT_PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser.AVPublishServiceImpl$9", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Set<C1BSO> getAllLandingInfo() {
        List<PublishModel> allPublishModel = getAllPublishModel();
        if (allPublishModel != null) {
            HashSet hashSet = new HashSet();
            Iterator<PublishModel> it = allPublishModel.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getLandingInfo());
            }
            return hashSet;
        }
        return new HashSet();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getSyncXiguaIncomeSetting() {
        C362201Mb c362201Mb;
        String strLIZ;
        try {
            c362201Mb = (C362201Mb) SettingsManager.getInstance().getValue("xigua_synchro_income_text", C362201Mb.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sha.syn16", "gsetva", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            c362201Mb = null;
        }
        if (c362201Mb == null || (strLIZ = c362201Mb.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Triple<Integer, Integer, Pair<List<User>, List<User>>> loadPrivacySettingFromKeva() {
        List listLJI;
        C0GES c0ges = C0GES.LIZ;
        boolean zLJII = C0GES.LJII();
        List listLJI2 = C0GES.LJI();
        List<User> listLJ = c0ges.LJ();
        Keva keva = C0GES.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0GES.LJIIIIZZ());
        sb.append("single_allow_recommend_setting");
        int i = !keva.getBoolean(StringBuilderCache.release(sb), true) ? 1 : 0;
        int i2 = 0;
        if (CollectionUtils.isEmpty(listLJI2) && zLJII) {
            return new Triple<>(Integer.valueOf(i), 0, new Pair(listLJI2, listLJ));
        }
        Integer numValueOf = Integer.valueOf(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C0GES.LJIIIIZZ());
        sb2.append("last_select_permission");
        int i3 = keva.getInt(StringBuilderCache.release(sb2), 0);
        if (i3 != 4 && i3 != 5 && C0GES.LJII() && (listLJI = C0GES.LJI()) != null && (!listLJI.isEmpty())) {
            i2 = 3;
        }
        return new Triple<>(numValueOf, Integer.valueOf(i2), new Pair(listLJI2, listLJ));
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void hideUploadRecoverWindow(String str) {
        C0TYF.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void loadPrivacySettingFromKeva(BaseShortVideoContext baseShortVideoContext) {
        C0TD8.LIZJ(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void removeAutoRetryInfo(String str) {
        AutoRetryController.LJIIIIZZ(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setKitManageRegister(boolean z) {
        C701690RXo.LJIIZILJ = z;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void userClosePublishRetry(String str) {
        ECEditModelBuilder.removeStashedECCallback(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addAVNationalTaskTips(C701360RWh c701360RWh) {
        C701690RXo.LJ().LJFF = c701360RWh;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addNationalTask(AVNationalTask aVNationalTask) {
        C701690RXo.LJ().LIZLLL = aVNationalTask;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addVideoBindMaterial(VideoBindMaterial videoBindMaterial) {
        C701690RXo.LJ().LJ = videoBindMaterial;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean checkMusicPanelAudioPermission(FragmentActivity fragmentActivity) {
        return CreativePermissionManager.LIZLLL(56, fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public IGroupPublishExtension createGroupExtension(GroupPublishModel groupPublishModel) {
        return new GroupPublishExtension(groupPublishModel);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Bitmap getCover(PublishModel publishModel) {
        return PublishScheduler.getCover(publishModel);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public PublishModel getPublishModel(String str) {
        return PublishScheduler.getPublishModel(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void initCheckPointService(Context context) {
        CheckPointExitInfoHelper.LIZ.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setMusicChooseType(int i) {
        C701690RXo.LJ().LJII = i;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public long slimLocalImageCache(long j) {
        return LocalImageCache.LJIIIIZZ.LJIILL(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLivePublishFailedPopwindow$12(String str) {
        new C754730TcK(this.liveActivity, str).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addChallenge(Challenge challenge) {
        C701580RXd.LIZ = C2317371Fga.LJII.tranformMusicModelToChallenge(challenge);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void deleteLivePublishItem(String str) {
        Keva repo = Keva.getRepo("live_publish_repo");
        if (repo != null) {
            repo.erase(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getCoverFilePath(PublishModel publishModel) {
        if (publishModel == null) {
            return "";
        }
        return PublishScheduler.getCoverFilePath(publishModel.getEditModel());
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getProductFromSourceInfo(BaseShortVideoContext baseShortVideoContext) {
        return new C0TEQ(baseShortVideoContext).LIZ().Nq();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getPublishedDraftIdBy(String str) {
        PublishedEditHelper.Record recordLIZJ = PublishedEditHelper.LIZ.LIZJ(str);
        if (recordLIZJ != null) {
            return recordLIZJ.getCreationId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getSDKShareClientKey(BaseShortVideoContext baseShortVideoContext) {
        return new C0TEQ(baseShortVideoContext).LIZ().um();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Integer getShowAnchorInSourceInfo(BaseShortVideoContext baseShortVideoContext) {
        return new C0TEQ(baseShortVideoContext).LIZ().Vl();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getSourceInfo(BaseShortVideoContext baseShortVideoContext) {
        return new C0TEQ(baseShortVideoContext).LIZ().vj();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPoiOrderRate(PublishModel publishModel) {
        return publishModel.getEditModel().isPoiOrderRate();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishActivity(Activity activity) {
        if (!(activity instanceof VideoPublishActivity) && !(activity instanceof ImagesPublishActivity) && !(activity instanceof PublishActivity)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setCurMusic(MusicModel musicModel) {
        C701690RXo.LJ().LJI(C2317371Fga.LJII.LJJIIJZLJL(musicModel), false);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setUploadRecoverPath(String str) {
        C749650TMa.LIZ.getClass();
        C749650TMa.LJIIJ(str);
    }

    private boolean isValidCommerceShare(PublishModel publishModel) {
        if (ECEditModelBuilder.getStashedCallback(publishModel.getCreationId()) != null && (publishModel.getEditModel() instanceof VideoPublishEditModel) && publishModel.getDraft() != null) {
            return true;
        }
        return false;
    }

    private boolean isValidInfiniCommerceShare(PublishModel publishModel) {
        if (ECEditModelBuilder.getStashedCallback(publishModel.getCreationId()) != null && (publishModel.getEditModel() instanceof CreationData) && publishModel.getDraft() != null) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ CallResult lambda$getVideoPublishExtraParams$21(CallScope callScope) {
        callScope.on(2, new Function0() { // from class: X.0TY8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.TRUE;
            }
        });
        return callScope.onDefault(new Function0() { // from class: X.0TY9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.FALSE;
            }
        });
    }

    public static /* synthetic */ CallResult lambda$needRestoreCheckPoint$2(CallScope callScope) {
        callScope.on(2, new Runnable() { // from class: X.0TY1
            @Override // java.lang.Runnable
            public final void run() {
                AVPublishServiceImpl.lambda$needRestoreCheckPoint$0();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.0TY2
            @Override // java.lang.Runnable
            public final void run() {
                AVPublishServiceImpl.lambda$needRestoreCheckPoint$1();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void anchorMonitoringTerminalMonitor(BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            final VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext;
            CreativeMonitorExperiment.LJIIIIZZ(0, "anchor_monitor_end", new Function1() { // from class: X.0TXw
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AVPublishServiceImpl.lambda$anchorMonitoringTerminalMonitor$18(videoPublishEditModel, (JSONObject) obj);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean checkIsAlreadyPublished(Context context) {
        if (PublishScheduler.isEnterPublish()) {
            return true;
        }
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1105cc, context.getApplicationContext());
        CreativeMonitorExperiment.LJII("block_publish_toast_show", new Function1() { // from class: X.0TY5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AVPublishServiceImpl.lambda$checkIsAlreadyPublished$9((EventMapBuilder) obj);
            }
        });
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void clearRecommendCameraPositioCache(String str) {
        Lazy lazy = RecommendCameraPositionCache.LIZ;
        if (((Boolean) RecommendCameraPositionCacheSwitch.LIZ.getValue()).booleanValue() && str != null && str.length() != 0) {
            RecommendCameraPositionCache.LIZIZ().erase(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int getNoClickPublishProgress(String str) {
        if (((Number) MLVPublishProgressStartFromZero.LIZ.getValue()).intValue() > 0) {
            return PublishScheduler.getNoClickPublishProgress(str);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isHideDraftOnAutoRetry(String creationId) {
        Lazy lazy = AutoRetryController.LIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (AutoRetryController.LIZLLL() && AutoRetryController.LIZIZ().LIZ(creationId) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishPreview(String str) {
        PublishModel publishModel = PublishScheduler.getPublishModel(str);
        if (publishModel == null || TextUtils.isEmpty(publishModel.getPublishPreviewAid())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishingShowToast(Context context) {
        if (PublishScheduler.isPublishing()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1105cc, context.getApplicationContext());
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setLiveThumCallback(IAVPublishService.LiveThumCallback liveThumCallback) {
        this.liveThumCallback = liveThumCallback;
        if (liveThumCallback == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task.callInBackground(new Callable() { // from class: X.0TXz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$setLiveThumCallback$11(jCurrentTimeMillis);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean shouldRemoveStarAtlasPublishData(BaseShortVideoContext baseShortVideoContext) {
        if (!(baseShortVideoContext instanceof CreationData)) {
            return false;
        }
        CreationData creationData = (CreationData) baseShortVideoContext;
        Lazy lazy = SlidesForceClearStartAtlasDataSwitch.LIZ;
        if (!((Boolean) SlidesForceClearStartAtlasDataSwitch.LIZ.getValue()).booleanValue() || !CreationReviewerExtKt.j(creationData)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addMusic(MusicModel musicModel) {
        if (musicModel.getMusic().getChallenge() != null) {
            C701580RXd.LIZ = C2317371Fga.LJII.tranformMusicModelToChallenge(musicModel.getMusic().getChallenge());
        }
        C701690RXo.LJ().LJI(C2317371Fga.LJII.LJJIIJZLJL(musicModel), false);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean shouldShowCustomPublishSuccessAlter(CreateBaseAwemeResponse createBaseAwemeResponse) {
        CreateAwemeResponse.AfterPublishAlertTip afterPublishAlertTip;
        PublishSuccessCustomAlterManager.LIZ.getClass();
        if (HealthScoreSwitch.LIZ().LIZ() && (createBaseAwemeResponse instanceof CreateAwemeResponse) && (afterPublishAlertTip = ((CreateAwemeResponse) createBaseAwemeResponse).afterPublishAlertTip) != null && !TextUtils.isEmpty(afterPublishAlertTip.text) && !TextUtils.isEmpty(afterPublishAlertTip.btnText) && !TextUtils.isEmpty(afterPublishAlertTip.linkUrl)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setLiveThumCallback$11(long j) {
        Keva repo = Keva.getRepo("live_publish_repo");
        for (Map.Entry<String, ?> entry : repo.getAll().entrySet()) {
            JSONObject jSONObject = new JSONObject((String) entry.getValue());
            if (j - jSONObject.optLong("time") >= 86400000) {
                repo.erase(entry.getKey());
            } else {
                this.liveThumCallback.onCallback(entry.getKey(), jSONObject.optString("video_thum_url"));
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public HashMap<String, String> getVideoPublishExtraParams(Object obj) {
        if (((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0TXs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return AVPublishServiceImpl.lambda$getVideoPublishExtraParams$21((CallScope) obj2);
            }
        })).booleanValue()) {
            if (obj instanceof VideoPublishEditModel) {
                return new C748080TFz().LJIIIZ(new C0TEP((VideoPublishEditModel) obj, null).LIZ());
            }
            if (obj instanceof CreationData) {
                return new C748080TFz().LJIIIZ(new C0TEP(null, (CreationData) obj).LIZ());
            }
            return new HashMap<>();
        }
        return new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishImageEditMode(BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext;
            if (videoPublishEditModel.isImageEditMode() || C2268221DjV.LIZ().LJIIZILJ().LJJJJ(videoPublishEditModel, false)) {
                return true;
            }
            return false;
        }
        if (!(baseShortVideoContext instanceof CreationData)) {
            return false;
        }
        CreationData creationData = (CreationData) baseShortVideoContext;
        if ((CreationReviewerExtKt.LLZZZIL(creationData) && !C2268221DjV.LIZ().LJIIZILJ().LJJII(creationData)) || CreationReviewerExtKt.LLLLLLZ(creationData) || CreationReviewerExtKt.j(creationData)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void needRestoreCheckPoint(final Function2<Boolean, Boolean, Void> function2) {
        try {
            AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0TXx
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AVPublishServiceImpl.lambda$needRestoreCheckPoint$2((CallScope) obj);
                }
            });
            if (!isPublishing()) {
                C1G59.LJIILJJIL(C0GFS.LIZIZ, "CheckPoint", "not is publishing, draft executor call checkpointservice getNeedRestore");
                final InterfaceC701680RXn interfaceC701680RXnLJJJJJ = C2317371Fga.LJJIII.LJJJJJ();
                Objects.requireNonNull(interfaceC701680RXnLJJJJJ);
                Callable callable = new Callable() { // from class: X.0TXm
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return Boolean.valueOf(interfaceC701680RXnLJJJJJ.getNeedRestore());
                    }
                };
                ExecutorService executorService = C756580TfJ.LIZ;
                Task.call(callable, C756580TfJ.LIZ).continueWith(new Continuation() { // from class: X.0TXl
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        return AVPublishServiceImpl.lambda$needRestoreCheckPoint$3(function2, task);
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
            function2.invoke(Boolean.TRUE, Boolean.FALSE);
            C1G59.LJIILJJIL(C0GFS.LIZIZ, "CheckPoint", "is publishing, do nothing");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.avp", "neeres7chpoi1", "java/lang/Throwable", ProfileManager.VERSION);
            C0GFS c0gfs = C0GFS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error on check: ");
            sb.append(Log.getStackTraceString(new Throwable()));
            C1G59.LJIILJJIL(c0gfs, "CheckPoint", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<PublishCallback> getOtherPublishCallback(PublishModel publishModel) {
        IMiniGamePublishCallback iMiniGamePublishCallbackLIZ;
        ArrayList arrayList = new ArrayList();
        if (publishModel.getPublishType() == 0) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniGameMergePublishService.class, false);
            if (serviceFromMap != null) {
                iMiniGamePublishCallbackLIZ = (IMiniGamePublishCallback) serviceFromMap;
            } else {
                iMiniGamePublishCallbackLIZ = MiniGamePublishServiceImpl.LIZ();
            }
            arrayList.add(iMiniGamePublishCallbackLIZ.createPublishCallback());
        }
        arrayList.add(new MiniAppShortVideoPublishCallback());
        if (isValidCommerceShare(publishModel)) {
            arrayList.add(ECEditModelBuilder.createECPublishCallback((VideoPublishEditModel) publishModel.getEditModel(), publishModel.getDraft()));
        }
        if (isValidInfiniCommerceShare(publishModel)) {
            arrayList.add(ECEditModelBuilder.createECPublishCallback((CreationData) publishModel.getEditModel(), publishModel.getDraft()));
        }
        if ((publishModel.getEditModel() instanceof VideoPublishEditModel) && ((VideoPublishEditModel) publishModel.getEditModel()).isFromAppletPublish.booleanValue()) {
            arrayList.add(new XiguaShortVideoPublishCallback());
        }
        if (publishModel.getShootWay().equals("aweme_avatar")) {
            arrayList.add(new AvatarPublishCallback());
        }
        if ((publishModel.getEditModel() instanceof CreationData) && PinchCanvasRememberLast.LIZ()) {
            arrayList.add(new CanvasBackgroundPublishCallback());
        }
        arrayList.add(new PublishCallback() { // from class: com.ss.android.ugc.aweme.eventhook.ReactPublishCallback$createPublishCallback$1
            public boolean isBeginEvent;

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "React";
            }

            public final boolean isBeginEvent() {
                return this.isBeginEvent;
            }

            public final void setBeginEvent(boolean z) {
                this.isBeginEvent = z;
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel2) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel2);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) throws JSONException {
                String reactId;
                String aid;
                DefaultXReadableMapImpl defaultXReadableMapImpl;
                EditReportModel editReportModel;
                String reactId2;
                String reactId3;
                EditReportModel editReportModel2;
                EditReportModel editReportModel3;
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                HashMap map = new HashMap();
                BaseShortVideoContext editModel = model.getEditModel();
                Object obj = "";
                if (editModel == null || (editReportModel3 = editModel.getEditReportModel()) == null || (reactId = editReportModel3.getReactId()) == null) {
                    reactId = "";
                }
                map.put("react_id", reactId);
                if (result instanceof C520050KKy) {
                    map.put("type", "publish_failed");
                } else if (result instanceof C519560KJb) {
                    map.put("type", "publish_cancel");
                } else if (result instanceof C502410JgK) {
                    map.put("type", "publish_success");
                    CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                    if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
                        Intrinsics.checkNotNull(createBaseAwemeResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse");
                        Aweme aweme = ((CreateAwemeResponse) createBaseAwemeResponse).aweme;
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        map.put("aweme_id", aid);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                JSONObject jSONObjectMap2Json = Json.INSTANCE.map2Json(map);
                if (jSONObjectMap2Json != null) {
                    defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObjectMap2Json);
                } else {
                    defaultXReadableMapImpl = null;
                }
                EventCenter.enqueueEvent(new Event("publish_callback", System.currentTimeMillis(), defaultXReadableMapImpl));
                BaseShortVideoContext editModel2 = model.getEditModel();
                if (editModel2 != null && (editReportModel = editModel2.getEditReportModel()) != null && (reactId2 = editReportModel.getReactId()) != null && StringsKt__StringsJVMKt.startsWith$default(reactId2, "miniapp", false, 2, null)) {
                    JSONObject jSONObject = new JSONObject();
                    BaseShortVideoContext editModel3 = model.getEditModel();
                    if (editModel3 == null || (editReportModel2 = editModel3.getEditReportModel()) == null || (reactId3 = editReportModel2.getReactId()) == null) {
                        reactId3 = "";
                    }
                    jSONObject.put("react_id", reactId3);
                    Object obj2 = map.get("type");
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    jSONObject.put("type", obj2);
                    Object obj3 = map.get("aweme_id");
                    if (obj3 != null) {
                        obj = obj3;
                    }
                    jSONObject.put("aweme_id", obj);
                    if ((model.getPrePublishType() == 0 && (result instanceof C519560KJb)) || !(result instanceof C519560KJb)) {
                        MiniAppMessageServiceImpl.LIZ().sendJsBroadcastEventToMiniApp("publish_callback", jSONObject);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel model) throws JSONException {
                String reactId;
                DefaultXReadableMapImpl defaultXReadableMapImpl;
                EditReportModel editReportModel;
                String reactId2;
                EditReportModel editReportModel2;
                String reactId3;
                EditReportModel editReportModel3;
                String reactId4;
                DefaultXReadableMapImpl defaultXReadableMapImpl2;
                EditReportModel editReportModel4;
                String reactId5;
                String reactId6;
                EditReportModel editReportModel5;
                EditReportModel editReportModel6;
                Intrinsics.checkNotNullParameter(model, "model");
                String str = "";
                if (!this.isBeginEvent) {
                    HashMap map = new HashMap();
                    BaseShortVideoContext editModel = model.getEditModel();
                    if (editModel == null || (editReportModel6 = editModel.getEditReportModel()) == null || (reactId4 = editReportModel6.getReactId()) == null) {
                        reactId4 = "";
                    }
                    map.put("react_id", reactId4);
                    map.put("type", "publish_begin");
                    JSONObject jSONObjectMap2Json = Json.INSTANCE.map2Json(map);
                    if (jSONObjectMap2Json != null) {
                        defaultXReadableMapImpl2 = new DefaultXReadableMapImpl(jSONObjectMap2Json);
                    } else {
                        defaultXReadableMapImpl2 = null;
                    }
                    EventCenter.enqueueEvent(new Event("publish_callback", System.currentTimeMillis(), defaultXReadableMapImpl2));
                    this.isBeginEvent = true;
                    BaseShortVideoContext editModel2 = model.getEditModel();
                    if (editModel2 != null && (editReportModel4 = editModel2.getEditReportModel()) != null && (reactId5 = editReportModel4.getReactId()) != null && StringsKt__StringsJVMKt.startsWith$default(reactId5, "miniapp", false, 2, null)) {
                        JSONObject jSONObject = new JSONObject();
                        BaseShortVideoContext editModel3 = model.getEditModel();
                        if (editModel3 == null || (editReportModel5 = editModel3.getEditReportModel()) == null || (reactId6 = editReportModel5.getReactId()) == null) {
                            reactId6 = "";
                        }
                        jSONObject.put("react_id", reactId6);
                        jSONObject.put("type", "publish_begin");
                        MiniAppMessageServiceImpl.LIZ().sendJsBroadcastEventToMiniApp("publish_callback", jSONObject);
                    }
                }
                HashMap map2 = new HashMap();
                BaseShortVideoContext editModel4 = model.getEditModel();
                if (editModel4 == null || (editReportModel3 = editModel4.getEditReportModel()) == null || (reactId = editReportModel3.getReactId()) == null) {
                    reactId = "";
                }
                map2.put("react_id", reactId);
                map2.put("progress", Integer.valueOf(i));
                JSONObject jSONObjectMap2Json2 = Json.INSTANCE.map2Json(map2);
                if (jSONObjectMap2Json2 != null) {
                    defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObjectMap2Json2);
                } else {
                    defaultXReadableMapImpl = null;
                }
                EventCenter.enqueueEvent(new Event("publish_callback", System.currentTimeMillis(), defaultXReadableMapImpl));
                BaseShortVideoContext editModel5 = model.getEditModel();
                if (editModel5 != null && (editReportModel = editModel5.getEditReportModel()) != null && (reactId2 = editReportModel.getReactId()) != null && StringsKt__StringsJVMKt.startsWith$default(reactId2, "miniapp", false, 2, null)) {
                    JSONObject jSONObject2 = new JSONObject();
                    BaseShortVideoContext editModel6 = model.getEditModel();
                    if (editModel6 != null && (editReportModel2 = editModel6.getEditReportModel()) != null && (reactId3 = editReportModel2.getReactId()) != null) {
                        str = reactId3;
                    }
                    jSONObject2.put("react_id", str);
                    jSONObject2.put("progress", i);
                    MiniAppMessageServiceImpl.LIZ().sendJsBroadcastEventToMiniApp("publish_callback", jSONObject2);
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            @Deprecated(message = "请使用onStageUpdateV2")
            public void onStageUpdate(String str, State state, PublishModel publishModel2, Object obj) {
                PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel2, obj);
            }
        });
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addPublishCallback(PublishCallback publishCallback, String str) {
        PublishScheduler.addCallback(publishCallback, str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void cancelAndRemovePublish(String str, boolean z) {
        PublishScheduler.cancelAndRemovePublish(str, z);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void enterPublishPage(Context context, VideoPublishConfig videoPublishConfig) {
        PublishServicesKtAdapterKt.enterPublishPage(context, videoPublishConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void mobActivityPrivateDialog(HashMap<String, String> map, String str) {
        PublishPermissionUtilsKt.LJ(map, str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void quickImageAlbumPublish(FragmentActivity fragmentActivity, VideoPublishConfig videoPublishConfig) {
        PublishServicesKtAdapterKt.quickImageAlbumPublish(fragmentActivity, videoPublishConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void quickPublish(FragmentActivity fragmentActivity, VideoPublishConfig videoPublishConfig) {
        PublishServicesKtAdapterKt.quickPublish(fragmentActivity, videoPublishConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void removePublishCallback(PublishCallback publishCallback, String str) {
        PublishScheduler.removeCallback(publishCallback, str);
    }

    private void tryMobLastExitAppInfo(FragmentActivity fragmentActivity, boolean z) {
        if (!z) {
            return;
        }
        PublishScheduler.tryMobLastExitAppInfo(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int concatVideo(String[] strArr, String str) {
        return VEUtils.concatVideo(strArr, str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPlanBAllowAutoRetry(String str, boolean z) {
        return AutoRetryController.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String mixCaption(String str, String str2) {
        return C0TJP.LJ(str, str2);
    }

    public static /* synthetic */ void lambda$showLivePublishFailedPopwindow$13(FragmentActivity fragmentActivity, String str) {
        new C754730TcK(fragmentActivity, str).LIZJ();
    }

    public static /* synthetic */ Unit lambda$showPublishSuccessToast$22(Context context, Integer num) {
        CreativeStyleToastFactory.LIZIZ(num.intValue(), context);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startLivePublishActivity$10(DialogInterface dialogInterface, int i) {
        InterfaceC428000Gjb interfaceC428000Gjb = this.liveDialog;
        if (interfaceC428000Gjb != null && interfaceC428000Gjb.isShowing()) {
            this.liveDialog.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> getInitAdvancedSettingsAction(FragmentActivity fragmentActivity, BaseShortVideoContext baseShortVideoContext) {
        return new PublishAdvancedSettingsPanelManager(fragmentActivity, baseShortVideoContext, null, null).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void getRecoverDraftIfHave(Context context, IPublishService.OnGetRecoverDraftCallback onGetRecoverDraftCallback) {
        C749650TMa.LIZ.getClass();
        C749650TMa.LJ(onGetRecoverDraftCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishing(String str, Boolean bool) {
        return PublishScheduler.isPublishing(str, bool.booleanValue());
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean processChangeBanMusic(FragmentActivity fragmentActivity, Intent intent) {
        return new ChangeBanMusicPublishHelper().LIZLLL(fragmentActivity, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean processPublish(FragmentActivity fragmentActivity, Intent intent) {
        C749650TMa.LIZ.getClass();
        return C749650TMa.LJI(fragmentActivity, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setShowAnchorInSourceInfo(BaseShortVideoContext baseShortVideoContext, boolean z) {
        new C0TEQ(baseShortVideoContext).LIZ().eo(z ? 1 : 0);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public View showCustomPublishSuccessAlter(Activity activity, CreateBaseAwemeResponse createBaseAwemeResponse) {
        PublishSuccessCustomAlterManager.LIZ.getClass();
        return PublishSuccessCustomAlterManager.LIZ(activity, createBaseAwemeResponse);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean showPermissionConfirmToast(int i, C0TAY descriptions) {
        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
        return PublishPermissionUtilsKt.LJI(i, descriptions, null, null);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showUploadRecoverIfNeed(boolean z, FragmentActivity fragmentActivity) {
        showUploadRecoverIfNeed(null, z, fragmentActivity);
    }

    public static /* synthetic */ Void lambda$needRestoreCheckPoint$3(Function2 function2, Task task) {
        C1G59.LJIILJJIL(C0GFS.LIZIZ, "CheckPoint", "not is publishing, draft executor back");
        function2.invoke(Boolean.FALSE, task.getResult());
        return null;
    }

    public static /* synthetic */ Unit lambda$startECPublishDirectly$5(CreationData creationData, EventMapBuilder eventMapBuilder) {
        if (ECEditModelBuilder.isCommerceDetailShare(creationData)) {
            eventMapBuilder.appendParam("is_fast_shoot", 1);
            eventMapBuilder.appendParam("content_type", "share");
            return null;
        }
        return null;
    }

    public static /* synthetic */ Unit lambda$startECPublishDirectly$7(VideoPublishEditModel videoPublishEditModel, EventMapBuilder eventMapBuilder) {
        if (ECEditModelBuilder.isCommerceDetailShare(videoPublishEditModel)) {
            eventMapBuilder.appendParam("is_fast_shoot", 1);
            eventMapBuilder.appendParam("content_type", "share");
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void requestMusicPanelAudioPermission(final FragmentActivity fragmentActivity, final IAVPublishService.PermissionCallback permissionCallback) {
        CreativePermissionManager.LJJI(fragmentActivity, new String[]{"android.permission.RECORD_AUDIO"}, 56, new PermissionResultListener() { // from class: X.0TXn
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List list, List list2) {
                AVPublishServiceImpl.lambda$requestMusicPanelAudioPermission$25(fragmentActivity, permissionCallback, z, list, list2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveRecommendCameraPositioCache(String str, Object obj) {
        List list;
        if (obj != null) {
            try {
                list = (List) obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.avp", "saveRecommendCameraPositioCache", "java/lang/Exception", ProfileManager.VERSION);
                new Function0<Object>() { // from class: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.8
                    @Override // kotlin.jvm.functions.Function0
                    public Object invoke() throws Exception {
                        throw e;
                    }
                };
            }
        } else {
            list = null;
        }
        RecommendCameraPositionCache.LIZJ(str, list);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showLivePublishFailedPopwindow(final FragmentActivity fragmentActivity, final String str) {
        FragmentActivity fragmentActivity2 = this.liveActivity;
        if (fragmentActivity2 != null && !fragmentActivity2.isFinishing()) {
            TimonTransmit.android_app_Activity_runOnUiThread(this.liveActivity, new Runnable() { // from class: X.0TY0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$showLivePublishFailedPopwindow$12(str);
                }
            });
        } else if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.0TXq
                @Override // java.lang.Runnable
                public final void run() {
                    AVPublishServiceImpl.lambda$showLivePublishFailedPopwindow$13(fragmentActivity, str);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean showPublishSuccessToast(Context context, Aweme aweme) {
        int i;
        if ((aweme == null || (aweme.videoRedPacketInfo == null && aweme.getAwemeType() != 133 && aweme.getAwemeType() != 134)) && TextUtils.isEmpty(aweme.getHotSpot())) {
            if (PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                i = R.string.__res_0x7f1107f9;
            } else {
                i = R.string.__res_0x7f1107ff;
            }
            ToastOpt.LIZJ(i, new Function2() { // from class: X.0TXu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AVPublishServiceImpl.lambda$showPublishSuccessToast$22((Context) obj, (Integer) obj2);
                }
            }, C2317371Fga.LIZ);
        }
        return true;
    }

    public static /* synthetic */ Unit lambda$anchorMonitoringTerminalMonitor$18(VideoPublishEditModel videoPublishEditModel, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("createId", videoPublishEditModel.getEditContextModel().getCreationId());
            jSONObject.put("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
            jSONObject.put("enter_from", videoPublishEditModel.getEditReportModel().getEnterFrom());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.avp", "lam35mon1ter1mon5", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (videoPublishEditModel.getCommerceModel() != null && videoPublishEditModel.getCommerceModel().getAnchor() != null) {
            try {
                Anchor anchor = videoPublishEditModel.getCommerceModel().getAnchor();
                jSONObject.put("anchor_id", anchor.getId());
                jSONObject.put("anchor_business_type", anchor.getType());
                jSONObject.put("anchor_content", anchor.getContent());
                jSONObject.put("anchor_source", anchor.getSource());
                return null;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser.avp", "lam35mon1ter1mon5", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        if (videoPublishEditModel.getEditReportModel().getNonCommerceAnchor() != null) {
            try {
                Anchor nonCommerceAnchor = videoPublishEditModel.getEditReportModel().getNonCommerceAnchor();
                jSONObject.put("anchor_id", nonCommerceAnchor.getId());
                jSONObject.put("anchor_business_type", nonCommerceAnchor.getType());
                jSONObject.put("anchor_content", nonCommerceAnchor.getContent());
                jSONObject.put("anchor_source", nonCommerceAnchor.getSource());
                return null;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ser.avp", "lam35mon1ter1mon5", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startEditAwemePublishPage(Activity activity, VideoPublishConfig videoPublishConfig, Aweme aweme) {
        PublishServicesKtAdapterKt.internalStartEditAwemeActivity(activity, videoPublishConfig, aweme);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Function1<Activity, Unit> getEditAction(AwemeDraft awemeDraft, boolean z, boolean z2) {
        return PublishedEditHelper.LIZIZ(awemeDraft, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showUploadRecoverIfNeed(AwemeDraft awemeDraft, boolean z, FragmentActivity fragmentActivity) {
        showUploadRecoverIfNeed(awemeDraft, z, fragmentActivity, true);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Bitmap getCover(PublishModel publishModel, int i, int i2) {
        return PublishScheduler.getCover(publishModel.getEditModel(), i, i2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getLocalImagePath(String str, String str2, ImageUrlStruct imageUrlStruct) {
        LocalUrlModel localUrlModelLIZJ;
        if (str2 == null || (localUrlModelLIZJ = LocalImageCache.LJIIIIZZ.LIZJ(str, str2, imageUrlStruct)) == null) {
            return null;
        }
        return localUrlModelLIZJ.getPath();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Dialog showRestoreCheckPointDialog(Activity activity, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        return C2317371Fga.LJJIII.LJJJJJ().showRestoreWorkPopView(activity, z, onCancelListener);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Dialog getShareCommentPublishDialog(Activity activity, Aweme aweme, Object args) {
        ShareCommentPublishDialog.Companion.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(args, "args");
        return new ShareCommentPublishDialog(activity, aweme, args);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveEditImageToLocal(FragmentActivity fragmentActivity, Intent intent, View view) {
        new SaveImageToLocalPublishEntrance(fragmentActivity, (VideoPublishEditModel) intent.getSerializableExtra("args"), view, null).realPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveEditVideoToLocal(FragmentActivity fragmentActivity, Intent intent, View view) {
        new SaveVideoToLocalPublishEntrance(fragmentActivity, intent.getExtras(), (VideoPublishEditModel) intent.getSerializableExtra("args"), view, null).realPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveSingleImageToLocal(FragmentActivity fragmentActivity, Intent intent, View view) {
        new SaveSingleImageToLocalPublishEntrance(fragmentActivity, intent.getExtras(), (VideoPublishEditModel) intent.getSerializableExtra("args"), view).realPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Function1<Activity, Unit> getEditAction(String str, boolean z, boolean z2) {
        PublishedEditHelper.Record recordLIZJ = PublishedEditHelper.LIZ.LIZJ(str);
        if (recordLIZJ != null) {
            C2268221DjV.LIZ().LJJIIZ();
            AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(recordLIZJ.getCreationId());
            if (awemeDraftQueryDraft != null) {
                return PublishedEditHelper.LIZIZ(awemeDraftQueryDraft, z, z2);
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void quickPublish(final FragmentActivity fragmentActivity, final Intent intent, final String str) {
        if (fragmentActivity == null) {
            return;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quickPublish enterFrom:");
        sb.append(str);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        final VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) intent.getSerializableExtra("args");
        PublicationExamineController.LIZIZ(fragmentActivity, videoPublishEditModel, true, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.4
            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                BasePublishEntrance shortCutPublishEntrance;
                C746410T9o c746410T9o = new C746410T9o(videoPublishEditModel);
                final FragmentActivity context = fragmentActivity;
                final Bundle inputBundle = intent.getExtras();
                String str2 = str;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(inputBundle, "inputBundle");
                Lazy lazy = ImVideoPublishExperimentWrapper.LIZ;
                String shootWay = c746410T9o.LIZ.getEditReportModel().getShootWay();
                if (shootWay != null && C701330RWe.LJJIJLIJ(shootWay)) {
                    shortCutPublishEntrance = new ImShortCutPublishEntrance(context, inputBundle, c746410T9o.LIZ, str2);
                } else if (c746410T9o.LIZ.isOriginTextMode()) {
                    final VideoPublishEditModel videoPublishEditModel2 = c746410T9o.LIZ;
                    shortCutPublishEntrance = new ShortCutPublishEntrance(context, inputBundle, videoPublishEditModel2) { // from class: X.0T9h
                        @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance, com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
                        public final void realPublish() {
                            UploadSaveModel uploadSaveModelLIZ;
                            com.ss.ugc.aweme.creative.PublishModel publishModel = getModel().getPublishModel();
                            C2317371Fga.LJIIL.getClass();
                            if (((Boolean) new C0TCY().LIZ()).booleanValue()) {
                                uploadSaveModelLIZ = C749400TLb.LIZ(getModel().getPublishModel().getSaveModel(), 1, false);
                            } else {
                                uploadSaveModelLIZ = null;
                            }
                            publishModel.setSaveModel(uploadSaveModelLIZ);
                            UploadSaveModel saveModel = getModel().getPublishModel().getSaveModel();
                            if (saveModel != null) {
                                getContext();
                                saveModel.setSaveLocal(false);
                            }
                            if (getModel().getEditReportModel().getNonCommerceAnchor() != null) {
                                getModel().getCommerceModel().setAnchor(getModel().getEditReportModel().getNonCommerceAnchor());
                            }
                            super.realPublish();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, inputBundle, videoPublishEditModel2, RealStartPublishServiceFrom.ORIGIN_TEXT, true, null);
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(inputBundle, "inputBundle");
                            Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                        }
                    };
                } else {
                    shortCutPublishEntrance = new ShortCutPublishEntrance(context, inputBundle, c746410T9o.LIZ, RealStartPublishServiceFrom.EDIT_PAGE_STORY, true, str2);
                }
                shortCutPublishEntrance.realPublish();
                return null;
            }
        }, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.5
            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                return null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setCurMusic(MusicModel musicModel, Boolean bool, Boolean bool2) {
        AVChallenge aVChallenge;
        C701690RXo c701690RXoLJ = C701690RXo.LJ();
        AVMusic aVMusicLJJIIJZLJL = C2317371Fga.LJII.LJJIIJZLJL(musicModel);
        boolean zBooleanValue = bool2.booleanValue();
        if (bool.booleanValue()) {
            c701690RXoLJ.getClass();
            if (aVMusicLJJIIJZLJL != null && (aVChallenge = aVMusicLJJIIJZLJL.challenge) != null) {
                C701580RXd.LIZ = aVChallenge;
            } else {
                C701580RXd.LIZ = null;
            }
        }
        c701690RXoLJ.LJI(aVMusicLJJIIJZLJL, zBooleanValue);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showLivePublishSuccessPopwindow(final FragmentActivity fragmentActivity, final String str, final String str2) {
        FragmentActivity fragmentActivity2 = this.liveActivity;
        if (fragmentActivity2 != null && !fragmentActivity2.isFinishing()) {
            TimonTransmit.android_app_Activity_runOnUiThread(this.liveActivity, new Runnable() { // from class: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    new C763670Tqk(AVPublishServiceImpl.this.liveActivity, str, str2).LJ();
                }
            });
        } else if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    new C763670Tqk(fragmentActivity, str, str2).LJ();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startLivePublishActivity(Context context, Intent intent, IAVPublishService.onLivePublishCallback onlivepublishcallback) throws Resources.NotFoundException {
        this.liveActivity = (FragmentActivity) context;
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = context.getString(R.string.__res_0x7f11705a);
        c1drd.LIZ.LIZ = context.getString(R.string.__res_0x7f1121cf);
        c1drd.LIZIZ(context.getString(R.string.__res_0x7f1121ce), new DialogInterface.OnClickListener() { // from class: X.0TXp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.lambda$startLivePublishActivity$10(dialogInterface, i);
            }
        });
        Drawable drawable = context.getResources().getDrawable(R.drawable.__res_0x7f0806e3);
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LJIJ = drawable;
        c2260271DSc.LJIJI = 1;
        this.liveDialog = CreativeStyleDialogFactory.LIZ(context, 1207, c1drd);
        this.livePublishCallback = onlivepublishcallback;
        intent.setClass(context, LivePublishActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public void showErrorDialog(AwemeDraft awemeDraft, FragmentActivity activity, boolean z) {
        if (!TextUtils.equals(awemeDraft.LJLZ(), "shopping_comment") && !TextUtils.equals(awemeDraft.LJLZ(), "re_edit_after_publish")) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (awemeDraft.LJJLIIIJILLIZJL()) {
                ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).draftService().deleteDraft(1, awemeDraft, "isNewComerVideo");
                C749650TMa.LIZ.getClass();
                C749650TMa.LJIIJ(null);
                return;
            }
            if (awemeDraft.LLIIIZ() == 1060) {
                return;
            }
            if (CreativeLoginDSLKt.LJIIIIZZ() && PublishFailOpt.LIZ().getNoLoginOpt()) {
                return;
            }
            if (z) {
                PublishSafeModel publishSafeModel = awemeDraft.LJLJLJ().getPublishSafeModel();
                if (publishSafeModel == null) {
                    publishSafeModel = new PublishSafeModel(null, null, null, null, null, null, null, null, null, null, null, null);
                }
                awemeDraft.LJLJLJ().setPublishSafeModel(publishSafeModel);
                publishSafeModel.setAppRestartRecoverPublishTaskTime(Long.valueOf(System.currentTimeMillis()));
            }
            String strLJJIII = awemeDraft.LJJIII();
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
            if (AutoRetryController.LJ(strLJJIII)) {
                if (AutoRetryController.LJIIJ(awemeDraft, activity, z)) {
                    return;
                }
                List<UploadRecoverPopView> list = C0TYF.LIZ;
                UploadRecoverPopView uploadRecoverPopView = new UploadRecoverPopView(awemeDraft, activity, z);
                uploadRecoverPopView.LIZJ();
                ((ArrayList) list).add(uploadRecoverPopView);
                return;
            }
            List<UploadRecoverPopView> list2 = C0TYF.LIZ;
            UploadRecoverPopView uploadRecoverPopView2 = new UploadRecoverPopView(awemeDraft, activity, z);
            uploadRecoverPopView2.LIZJ();
            ((ArrayList) list2).add(uploadRecoverPopView2);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startEncodeSynthetise(String filePath, int i, final IAVPublishService.EncodeSynthetiseCallback encodeSynthetiseCallback) {
        this.encodeSynthetiseCallback = encodeSynthetiseCallback;
        if (encodeSynthetiseCallback == null) {
            return;
        }
        if (!new File(filePath).exists()) {
            encodeSynthetiseCallback.onCallback("", C2268221DjV.LIZIZ().getString(R.string.__res_0x7f112c2e));
        }
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
        VideoPublishEditModelExtKt.LJJLIIIJ(videoPublishEditModel, filePath, encodeSynthetiseCallback);
        VideoPublishEditModelExtKt.LJIILL(videoPublishEditModel, AwemePermissionModifierTag.THIRD_LINK_PATH_CONSTRUCT_VIDEO);
        videoPublishEditModel.isCommerceEncode = true;
        videoPublishEditModel.mEncodeBitrate = i;
        final C752570TXg c752570TXg = new C752570TXg();
        c752570TXg.a = videoPublishEditModel;
        String str = ProfileManager.VERSION;
        boolean z = false;
        SynthesisSettingsResolverKt.LJFF(new C0TEQ(c752570TXg.LIZ()).LIZIZ(0));
        try {
            c752570TXg.b = new C21448618q1(c752570TXg.LIZ().mParallelUploadOutputFile, String.valueOf(System.currentTimeMillis()), true);
            C2317371Fga.LJII();
            C0S1E c0s1eLIZLLL = C719710S4w.LIZLLL(c752570TXg.LIZ(), new PublishLifecycleRegistry(), 1);
            Intrinsics.checkNotNullExpressionValue(c0s1eLIZLLL, "createFromVideoPublishEditModel(...)");
            c752570TXg.i = c0s1eLIZLLL;
            c752570TXg.LIZIZ().LJIJJ.LJIJJLI(0);
            VideoPublishEditModel videoPublishEditModelLIZ = c752570TXg.LIZ();
            SynthetiseResult synthetiseResult = c752570TXg.h;
            synthetiseResult.draftHardEncode = videoPublishEditModelLIZ.mHardEncode;
            synthetiseResult.outputFile = videoPublishEditModelLIZ.getOutputFile();
            SynthetiseResult synthetiseResult2 = c752570TXg.h;
            if (C719710S4w.LJIIIZ(new C0TEQ(videoPublishEditModelLIZ).LIZ()) != 0) {
                z = true;
            }
            synthetiseResult2.needRecode = z;
            SynthetiseResult synthetiseResult3 = c752570TXg.h;
            synthetiseResult3.flags = 1 | synthetiseResult3.flags;
            synthetiseResult3.isEnableFpsSet = C0TRK.LIZ();
            c752570TXg.h.editPreviewInfo = videoPublishEditModelLIZ.getPreviewInfo();
            c752570TXg.h.isFastImport = videoPublishEditModelLIZ.getEditImportModel().isFastImportForLog();
            c752570TXg.h.fastImportResolution = videoPublishEditModelLIZ.getEditImportModel().getFastImportResolution();
            c752570TXg.h.setTabName(VideoPublishEditModelExtKt.LJJJLZIJ(videoPublishEditModelLIZ));
            c752570TXg.h.segmentCount = videoPublishEditModelLIZ.segmentCounts();
            c752570TXg.h.hasSubtitle = videoPublishEditModelLIZ.hasSubtitle();
            if (c752570TXg.LIZ().isFastImport()) {
                List<EditVideoSegment> videoList = c752570TXg.LIZ().getPreviewInfo().getVideoList();
                C0S1H mVEEditor = c752570TXg.LIZIZ().LJIJJ;
                Intrinsics.checkNotNullExpressionValue(mVEEditor, "mVEEditor");
                C1ANI.LIZ(mVEEditor, videoList);
            }
            C0TMS.LJIJ(c752570TXg.LIZIZ().LJIJJ, c752570TXg.LIZ().getMainBusinessContext());
            final C0S1E c0s1eLIZIZ = c752570TXg.LIZIZ();
            final SynthetiseResult synthetiseResult4 = c752570TXg.h;
            VECommonCallback vECommonCallback = new VECommonCallback() { // from class: X.0TYW
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i2, int i3, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i2, i3, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i2, int i3, float f, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VECompiler failed. type = ");
                    sb.append(i2);
                    sb.append(" ext = ");
                    sb.append(i3);
                    sb.append(" f = ");
                    sb.append(f);
                    sb.append(" msg = ");
                    sb.append(msg);
                    sb.append(" clone=");
                    sb.append(synthetiseResult4);
                    String strRelease = StringBuilderCache.release(sb);
                    if (i3 == -214) {
                        C704590Rde.LIZ = true;
                    }
                    c0s1eLIZIZ.LJIJJ.destroy();
                    RuntimeBehaviorManager.LJIILIIL(synthetiseResult4.ret, String.valueOf(System.currentTimeMillis()), strRelease);
                    IAVPublishService.EncodeSynthetiseCallback encodeSynthetiseCallback2 = encodeSynthetiseCallback;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("转码失败，");
                    sb2.append(strRelease);
                    encodeSynthetiseCallback2.onCallback("", StringBuilderCache.release(sb2));
                    C752570TXg c752570TXg2 = c752570TXg;
                    c752570TXg2.LIZIZ().LJIJJ.destroy();
                    InterfaceC753490TaK interfaceC753490TaK = c752570TXg2.b;
                    if (interfaceC753490TaK == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mUploadStrategy");
                        interfaceC753490TaK = null;
                    }
                    interfaceC753490TaK.LJ(false);
                }
            };
            c752570TXg.d = vECommonCallback;
            C0S1H c0s1h = c0s1eLIZIZ.LJIJJ;
            Intrinsics.checkNotNull(vECommonCallback);
            c0s1h.LL(vECommonCallback);
            final C0S1E c0s1eLIZIZ2 = c752570TXg.LIZIZ();
            final SynthetiseResult synthetiseResult5 = c752570TXg.h;
            VECommonCallback vECommonCallback2 = new VECommonCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.encode.EncodeSynthetiseTask$initInfoCallBack$1
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i2, int i3, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i2, i3, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i2, int i3, float f, String str2) {
                    String resultInfo;
                    String str3;
                    String str4;
                    if (i2 != 4103) {
                        if (i2 != 4105) {
                            if (i2 != 4116) {
                                if (i2 != 4118) {
                                    if (i2 != 4130) {
                                        if (i2 != 4176) {
                                            switch (i2) {
                                                case 4112:
                                                    synthetiseResult5.synthetiseCPUEncode = i3 ^ 1;
                                                    C0GHI c0ghi = C0GHI.LIZIZ;
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("SynthesisMode NotSkip: ");
                                                    if (i3 == 1) {
                                                        str4 = "Hw";
                                                    } else {
                                                        str4 = "Sw";
                                                    }
                                                    sb.append(str4);
                                                    C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                                                    break;
                                                case 4113:
                                                    synthetiseResult5.audioLength = f;
                                                    break;
                                                case 4114:
                                                    ArrayList<String> arrayList = c752570TXg.g;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("type:");
                                                    sb2.append(i2);
                                                    sb2.append(" ext:");
                                                    sb2.append(i3);
                                                    sb2.append(" f:");
                                                    sb2.append(f);
                                                    arrayList.add(StringBuilderCache.release(sb2));
                                                    break;
                                            }
                                            return;
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("TE_INFO_COMPILE_TIMEOUT ret:");
                                        sb3.append(i2);
                                        sb3.append(", ext:");
                                        sb3.append(i3);
                                        sb3.append(", videoExt:");
                                        sb3.append(0);
                                        String strRelease = StringBuilderCache.release(sb3);
                                        C1G59.LJI(C0GHI.LIZIZ, strRelease);
                                        try {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("log", strRelease);
                                            TerminalMonitor.monitorDuration("compile_timeout", new JSONObject().put("duration", 0), jSONObject);
                                            Result.m1866constructorimpl(Unit.INSTANCE);
                                            return;
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.enc4.EncodeSynthetiseTask$initInfoCallBack$1", "ocal1", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            return;
                                        }
                                    }
                                    synthetiseResult5.unableRemuxCode = i3;
                                    C0GHI c0ghi2 = C0GHI.LIZIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("SynthesisMode IsSkipReEncode: ");
                                    if (i3 == 0) {
                                        str3 = "true";
                                    } else {
                                        str3 = "false";
                                    }
                                    sb4.append(str3);
                                    C1G59.LJIILIIL(c0ghi2, StringBuilderCache.release(sb4));
                                    return;
                                }
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("TE_INFO_HW_FAILED_TRY_SW_COMPILE ext:");
                                sb5.append(i3);
                                sb5.append(" videoExt:");
                                sb5.append(0);
                                String strRelease2 = StringBuilderCache.release(sb5);
                                IAVPublishService.EncodeSynthetiseCallback encodeSynthetiseCallback2 = encodeSynthetiseCallback;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("转码失败，");
                                sb6.append(strRelease2);
                                encodeSynthetiseCallback2.onCallback("", StringBuilderCache.release(sb6));
                                C1G59.LJI(C0GHI.LIZIZ, strRelease2);
                                try {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("log", strRelease2);
                                    TerminalMonitor.monitorDuration("aweme_synthesis_compile_log_vesdk", new JSONObject().put("duration", 0), jSONObject2);
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                    return;
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.enc4.EncodeSynthetiseTask$initInfoCallBack$1", "ocal1", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                    return;
                                }
                            }
                            if (EnableUploadMetadata.LIZ()) {
                                if (c752570TXg.LIZ().metadataMap == null) {
                                    c752570TXg.LIZ().metadataMap = C1763920vtT.LIZJ();
                                } else {
                                    Map<String, Object> map = c752570TXg.LIZ().metadataMap;
                                    Map<String, Object> mapLIZJ = C1763920vtT.LIZJ();
                                    Intrinsics.checkNotNullExpressionValue(mapLIZJ, "buildEditorInfoJson(...)");
                                    map.putAll(mapLIZJ);
                                }
                            }
                            C1G59.LJIILIIL(C0GHI.LIZIZ, "receive prepare done event in vecomplier");
                            C0S1H mVEEditor2 = c0s1eLIZIZ2.LJIJJ;
                            Intrinsics.checkNotNullExpressionValue(mVEEditor2, "mVEEditor");
                            C715310Ruw.LIZLLL("EncodeSynthetiseTask#setInfoStickerBufferCallback", mVEEditor2, new ALambdaS901S0100000_17(c752570TXg, 155));
                            return;
                        }
                        if (i3 != 0) {
                            return;
                        }
                        C0GHI c0ghi3 = C0GHI.LIZIZ;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("ProgressCalculator.STEP_SYNTHETISE Progress=");
                        sb7.append((int) (100 * f));
                        sb7.append("  f=");
                        sb7.append(f);
                        C1G59.LJIILIIL(c0ghi3, StringBuilderCache.release(sb7));
                        return;
                    }
                    C0GHI c0ghi4 = C0GHI.LIZIZ;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("TE_INFO_COMPILE_DONE ext:");
                    sb8.append(i3);
                    sb8.append(" videoExt:");
                    sb8.append(0);
                    C1G59.LJIILIIL(c0ghi4, StringBuilderCache.release(sb8));
                    if (i3 == 0) {
                        synthetiseResult5.videoLength = f;
                    }
                    if (synthetiseResult5 == null) {
                        resultInfo = "";
                    } else {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("encode:");
                        sb9.append(synthetiseResult5.synthetiseCPUEncode);
                        resultInfo = StringBuilderCache.release(sb9);
                    }
                    String publishId = String.valueOf(System.currentTimeMillis());
                    Intrinsics.checkNotNull(resultInfo);
                    RuntimeBehaviorManager runtimeBehaviorManager = RuntimeBehaviorManager.LIZ;
                    Intrinsics.checkNotNullParameter(publishId, "publishId");
                    Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                    RuntimeBehaviorManager runtimeBehaviorManager2 = RuntimeBehaviorManager.LIZ;
                    BehaviorType behaviorType = BehaviorType.SUCCESS;
                    runtimeBehaviorManager2.getClass();
                    RuntimeBehaviorManager.LJIIJJI(publishId, behaviorType, "SN", "", resultInfo);
                    synthetiseResult5.outputVideoFileInfo = C0T4B.LIZ(c752570TXg.LIZ().mOutputFile);
                    encodeSynthetiseCallback.onCallback(c752570TXg.LIZ().mOutputFile, null);
                    c0s1eLIZIZ2.LJIJJ.destroy();
                }
            };
            c752570TXg.e = vECommonCallback2;
            C0S1H c0s1h2 = c0s1eLIZIZ2.LJIJJ;
            Intrinsics.checkNotNull(vECommonCallback2);
            c0s1h2.LJJJI(vECommonCallback2);
            C0S1E c0s1eLIZIZ3 = c752570TXg.LIZIZ();
            final SynthetiseResult synthetiseResult6 = c752570TXg.h;
            c0s1eLIZIZ3.LJIJJ.LJJJLZIJ(new InterfaceC1114790f0U() { // from class: X.0TYV
                @Override // X.InterfaceC1114790f0U
                public final void onEncoderDataAvailable(byte[] bytes, long j, int i2, boolean z2) {
                    boolean z3;
                    Intrinsics.checkNotNullParameter(bytes, "bytes");
                    InterfaceC753490TaK interfaceC753490TaK = null;
                    try {
                        InterfaceC753490TaK interfaceC753490TaK2 = c752570TXg.b;
                        if (interfaceC753490TaK2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mUploadStrategy");
                            interfaceC753490TaK2 = null;
                        }
                        interfaceC753490TaK2.LJII(bytes, j, i2, z2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.enc4.EncodeSynthetiseTask$initEncoderListener$1", "onEncoderDataAvailable", "java/lang/Exception", ProfileManager.VERSION);
                        SynthetiseResult synthetiseResultM968clone = synthetiseResult6.m968clone();
                        Intrinsics.checkNotNullExpressionValue(synthetiseResultM968clone, "clone(...)");
                        Application applicationLIZIZ = C2268221DjV.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                        long jMin = Math.min(C0LAF.LIZJ(applicationLIZIZ), 2147483647L);
                        int i3 = (int) jMin;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            Throwable cause = e.getCause();
                            Intrinsics.checkNotNull(cause);
                            jSONObject.put("error_info", cause.getMessage());
                            TerminalMonitor.monitorStatusRate("parallel_upload_write_data_error_left_space", i3, jSONObject);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.enc4.EncodeSynthetiseTask$initEncoderListener$1", "isDiskFull", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        CreativeMonitorExperiment.LJII("parallel_upload_write_data_error_left_space", new ALambdaS41S0100100_13(jMin, e, 6));
                        if ((e.getCause() instanceof IOException) && (TextUtils.equals(e.getMessage(), "write failed: ENOSPC (No space left on device)") || jMin < 100)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            StorageManagerService.LIZ().showStorageFullDialog();
                            synthetiseResultM968clone.ret = 100101;
                            encodeSynthetiseCallback.onCallback("", "转码失败，磁盘空间不足");
                        } else {
                            synthetiseResultM968clone.ret = 1001;
                            encodeSynthetiseCallback.onCallback("", "转码失败，fail code produce data");
                        }
                        String strValueOf = String.valueOf(System.currentTimeMillis());
                        SynthetiseResult synthetiseResult7 = synthetiseResult6;
                        RuntimeBehaviorManager.LJIILIIL(synthetiseResult7.ret, strValueOf, synthetiseResult7.toString());
                        C752570TXg c752570TXg2 = c752570TXg;
                        c752570TXg2.LIZIZ().LJIJJ.destroy();
                        InterfaceC753490TaK interfaceC753490TaK3 = c752570TXg2.b;
                        if (interfaceC753490TaK3 != null) {
                            interfaceC753490TaK = interfaceC753490TaK3;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("mUploadStrategy");
                        }
                        interfaceC753490TaK.LJ(false);
                    }
                }
            });
            CapabilityScheduler.requestOptimizedScene(CustomScene.DY_CONCURRENT_UPLOAD_COMPILE, 10000);
            if (ABToolsCompileSingleVideoFile.LIZ()) {
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ve.compile outFilePath: ");
                sb.append(c752570TXg.LIZ().getOutputFile());
                sb.append(", ve not generate file");
                C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            } else {
                C0GHI c0ghi2 = C0GHI.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ve.compile outFilePath: ");
                sb2.append(c752570TXg.LIZ().getOutputFile());
                sb2.append(", ve generate file");
                C1G59.LJIILIIL(c0ghi2, StringBuilderCache.release(sb2));
            }
            VideoPublishEditModel videoPublishEditModelLIZ2 = c752570TXg.LIZ();
            SynthetiseResult synthetiseResult7 = c752570TXg.h;
            C0S1H mVEEditor2 = c752570TXg.LIZIZ().LJIJJ;
            Intrinsics.checkNotNullExpressionValue(mVEEditor2, "mVEEditor");
            c752570TXg.f = SynthesisSettingsResolverKt.LIZLLL(videoPublishEditModelLIZ2, synthetiseResult7, null, mVEEditor2, String.valueOf(System.currentTimeMillis()), null, false, ABToolsCompileSingleVideoFile.LIZ());
            C0GHI c0ghi3 = C0GHI.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PublishDurationMonitor SynthetiseStart ");
            VEVideoEncodeSettings vEVideoEncodeSettings = c752570TXg.f;
            VEVideoEncodeSettings vEVideoEncodeSettings2 = null;
            if (vEVideoEncodeSettings == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settings");
                vEVideoEncodeSettings = null;
            }
            sb3.append(vEVideoEncodeSettings);
            C1G59.LJIILIIL(c0ghi3, StringBuilderCache.release(sb3));
            C0S1H c0s1h3 = c752570TXg.LIZIZ().LJIJJ;
            if (!c752570TXg.LIZ().getEditImportModel().isFastImportForLog()) {
                str = "0";
            }
            c0s1h3.LJJJIL("te_is_fast_import", str);
            if (c752570TXg.LIZ().isMultiVideoEdit() && !TextUtils.isEmpty(c752570TXg.LIZ().multiEditVideoRecordData.videoMetaData)) {
                C0S1H c0s1h4 = c752570TXg.LIZIZ().LJIJJ;
                String videoMetaData = c752570TXg.LIZ().multiEditVideoRecordData.videoMetaData;
                Intrinsics.checkNotNullExpressionValue(videoMetaData, "videoMetaData");
                c0s1h4.LJJJIL(MiPushMessage.KEY_DESC, videoMetaData);
            }
            c752570TXg.LIZIZ().LJIJJ.LJJJIL("com.apple.quicktime.artwork", UploadInfoHelper.LJ(new C0TEQ(c752570TXg.LIZ()).LIZ()));
            if (C0TXV.LIZ()) {
                c752570TXg.LIZIZ().LJIJJ.LJLI();
            }
            C0S1H c0s1h5 = c752570TXg.LIZIZ().LJIJJ;
            String outputFile = c752570TXg.LIZ().getOutputFile();
            VEVideoEncodeSettings vEVideoEncodeSettings3 = c752570TXg.f;
            if (vEVideoEncodeSettings3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settings");
            } else {
                vEVideoEncodeSettings2 = vEVideoEncodeSettings3;
            }
            c0s1h5.LJJLIIJ(outputFile, vEVideoEncodeSettings2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.enc4.enc5", "stenc", "java/lang/Exception", ProfileManager.VERSION);
            encodeSynthetiseCallback.onCallback("", "转码失败，创建转码视频文件失败");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startEditAwemeChapterPage(Activity activity, ChapterLaunchConfig chapterLaunchConfig, Aweme aweme, IAVPublishService.ReeditChapterCallback reeditChapterCallback) {
        PublishServicesKtAdapterKt.internalStartEditAwemeChapterActivity(activity, chapterLaunchConfig, aweme, reeditChapterCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void trackVegaAnchor(boolean z, String str, EditReportModel editReportModel, VegaAnchorDeleteReason vegaAnchorDeleteReason) {
        C0TXK.LIZ(z, str, editReportModel, vegaAnchorDeleteReason);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean draftEdit(String str, Activity activity, String str2, String str3) {
        return PublishedEditHelper.LJFF(activity, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean showActivityPrivateDialogIfNeeded(Context context, int i, int i2, String str) {
        return PublishPermissionUtilsKt.LJFF(context, i, i2, str);
    }

    public static /* synthetic */ void lambda$showChangeBanMusiPublishSuccessPopwindow$15(String str, FragmentActivity fragmentActivity, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        new C763710Tqo(fragmentActivity, str, str2, str3).LJ();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public InterfaceC748680TIh showPublishPermissionDialog(FragmentManager fragmentManager, C2255641DAh c2255641DAh, Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> function3, Function1<C747690TEm, Unit> onPermissionSetListener) {
        Intrinsics.checkNotNullParameter(onPermissionSetListener, "onPermissionSetListener");
        return PrivacyPermissionService.LIZIZ.LJJIIZ(fragmentManager, c2255641DAh, function3, onPermissionSetListener);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startDuetResourceDownload(String str, String str2, String str3, DuetResourceDownloadListener duetResourceDownloadListener) {
        new DownloadImageManager().LIZLLL(str, str2, str3, duetResourceDownloadListener);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showChangeBanMusiPublishSuccessPopwindow(final FragmentActivity fragmentActivity, final String str, final String str2, final String str3) {
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.0TXo
            @Override // java.lang.Runnable
            public final void run() {
                AVPublishServiceImpl.lambda$showChangeBanMusiPublishSuccessPopwindow$15(str, fragmentActivity, str2, str3);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public CanShowPopupWindow createQuickSavePopWithDraft(Activity activity, AwemeDraft draft, int i, View.OnClickListener onClickListener) {
        final ViewOnClickListenerC763630Tqg viewOnClickListenerC763630Tqg = new ViewOnClickListenerC763630Tqg(i, activity, onClickListener);
        Intrinsics.checkNotNullParameter(draft, "draft");
        AwemeDraftExtension.LJJIFFI(draft, new InterfaceC750720TQd() { // from class: X.0GjH
            @Override // X.InterfaceC750720TQd
            public final void onGetVideoCoverFailed(int i2) {
                RemoteImageView remoteImageView = viewOnClickListenerC763630Tqg.g;
                if (remoteImageView != null) {
                    remoteImageView.setImageResource(R.drawable.__res_0x7f08309c);
                }
            }

            @Override // X.InterfaceC750720TQd
            public final void LIZIZ(C427880GjP coverResult) {
                Intrinsics.checkNotNullParameter(coverResult, "coverResult");
                if (!TextUtils.isEmpty(coverResult.LIZ)) {
                    Fresco.getImagePipeline().evictFromCache(Uri.fromFile(new File(coverResult.LIZ)));
                    C445820HTl.LIZIZ(coverResult.LIZ);
                    AVFrescoHelper.bindImage(viewOnClickListenerC763630Tqg.g, Uri.fromFile(new File(coverResult.LIZ)).toString());
                    return;
                }
                Bitmap bitmap = coverResult.LIZIZ;
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                RemoteImageView remoteImageView = viewOnClickListenerC763630Tqg.g;
                if (!(!bitmap.isRecycled()) || remoteImageView == null) {
                    return;
                }
                try {
                    remoteImageView.setImageBitmap(bitmap);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.qui4", "sebitsaf1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }, false);
        int i2 = viewOnClickListenerC763630Tqg.b;
        if (i2 != 1) {
            if (i2 != 2) {
                TextView textView = viewOnClickListenerC763630Tqg.f;
                if (textView != null) {
                    textView.setText("");
                }
            } else {
                TextView textView2 = viewOnClickListenerC763630Tqg.f;
                if (textView2 != null) {
                    textView2.setText(R.string.__res_0x7f117315);
                    return viewOnClickListenerC763630Tqg;
                }
            }
        } else {
            TextView textView3 = viewOnClickListenerC763630Tqg.f;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f117316);
                return viewOnClickListenerC763630Tqg;
            }
        }
        return viewOnClickListenerC763630Tqg;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void infiniQuickPublish(FragmentActivity fragmentActivity, Intent intent, IAVPublishService.QuickPublishFrom quickPublishFrom, String str) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("infiniQuickPublish enterFrom:");
        sb.append(str);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        CreationData creationData = (CreationData) intent.getParcelableExtra("extra_infini_publish_args");
        PublicationExamineController.LIZIZ(fragmentActivity, creationData, true, new AnonymousClass6(quickPublishFrom, fragmentActivity, intent, creationData, str), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.7
            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                return null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showUploadRecoverIfNeed(AwemeDraft awemeDraft, boolean z, FragmentActivity fragmentActivity, boolean z2) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPublishServiceImpl showUploadRecoverIfNeed isAppRecover:");
        sb.append(z2);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        tryMobLastExitAppInfo(fragmentActivity, z2);
        if (awemeDraft == null) {
            C749650TMa c749650TMa = C749650TMa.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(fragmentActivity, z2, z);
            c749650TMa.getClass();
            C749650TMa.LJ(anonymousClass1);
            return;
        }
        showErrorDialog(awemeDraft, fragmentActivity, z2);
    }

    public static /* synthetic */ void lambda$requestMusicPanelAudioPermission$25(FragmentActivity fragmentActivity, IAVPublishService.PermissionCallback permissionCallback, boolean z, List list, List list2) {
        if (!z) {
            C1DSH.LJ(fragmentActivity, new Function0() { // from class: X.0TY6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AVPublishServiceImpl.lambda$requestMusicPanelAudioPermission$23();
                }
            }, new Function0() { // from class: X.0TY7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AVPublishServiceImpl.lambda$requestMusicPanelAudioPermission$24();
                }
            });
        }
        permissionCallback.onResult(Boolean.valueOf(z), list, list2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveImageAndConvertToVideo(FragmentActivity fragmentActivity, Intent intent, View view, String str, Function1<Boolean, Unit> function1) {
        new SaveImageListAndConvertToVideoEntrance(fragmentActivity, (VideoPublishEditModel) intent.getSerializableExtra("args"), view, str, function1).realPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveToLocalAndUploadToCloud(FragmentActivity fragmentActivity, int i, Intent intent, View view, Function1<Pair<Boolean, Boolean>, Unit> function1) {
        new SaveToLocalAndUploadToCloudEntrance(fragmentActivity, (VideoPublishEditModel) intent.getSerializableExtra("args"), i, view, function1).realPublish();
    }

    public static String lambda$startECPublishDirectly$6(final CreationData creationData, HashMap map, FragmentActivity fragmentActivity, Function2 function2, Bundle bundle) {
        AwemeDraft awemeDraftCreateDraft;
        if (C416000GCt.LIZ()) {
            awemeDraftCreateDraft = ECEditModelBuilder.saveEcDraft(creationData, DraftSaveFrom.EC, map);
        } else {
            awemeDraftCreateDraft = ECEditModelBuilder.createDraft(creationData, (HashMap<String, String>) map);
            C2268221DjV.LIZ().LJIJI().LJIIIZ(new C426320Ggt(DraftSaveFrom.EC, awemeDraftCreateDraft, creationData, DraftVisibility.INVISIBLE), true, new Function1() { // from class: X.0TY4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AVPublishServiceImpl.lambda$startECPublishDirectly$4((AwemeDraft) obj);
                }
            });
        }
        PublishMob.LJJIJ(fragmentActivity, new C0TEP(null, creationData).LIZ(), "video_edit_page", false, new Function1() { // from class: X.0TXt
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AVPublishServiceImpl.lambda$startECPublishDirectly$5(creationData, (EventMapBuilder) obj);
            }
        });
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            return "";
        }
        ECEditModelBuilder.stashPublishData(creationId, function2);
        C749650TMa c749650TMa = C749650TMa.LIZ;
        RealStartPublishServiceFrom realStartPublishServiceFrom = RealStartPublishServiceFrom.OUTER;
        ECEditModelBuilder.buildParams(bundle, creationData);
        c749650TMa.getClass();
        return C749650TMa.LJIILIIL(realStartPublishServiceFrom, fragmentActivity, bundle, awemeDraftCreateDraft);
    }

    public static String lambda$startECPublishDirectly$8(AwemeDraft awemeDraft, final VideoPublishEditModel videoPublishEditModel, FragmentActivity fragmentActivity, Function2 function2, Bundle bundle) {
        C427270GiQ.LIZ.getClass();
        ((C751210TSa) C427270GiQ.LIZ()).LJJIIZI(DraftSaveFrom.PUBLISH_EC.getUniqueCode(), DraftVisibility.INVISIBLE, awemeDraft);
        PublishMob.LJJIJ(fragmentActivity, new C0TEP(videoPublishEditModel, null).LIZ(), "video_edit_page", false, new Function1() { // from class: X.0TXv
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AVPublishServiceImpl.lambda$startECPublishDirectly$7(videoPublishEditModel, (EventMapBuilder) obj);
            }
        });
        ECEditModelBuilder.stashPublishData(videoPublishEditModel.getEditContextModel().getCreationId(), function2);
        C749650TMa c749650TMa = C749650TMa.LIZ;
        RealStartPublishServiceFrom realStartPublishServiceFrom = RealStartPublishServiceFrom.OUTER;
        ECEditModelBuilder.buildParams(bundle, videoPublishEditModel);
        c749650TMa.getClass();
        return C749650TMa.LJIILIIL(realStartPublishServiceFrom, fragmentActivity, bundle, awemeDraft);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void anchorMonitoringMobForMicroApp(final String str, final String str2, final String str3, final MicroAppModel microAppModel, final String str4) {
        final String strLIZJ;
        final int i;
        if (microAppModel == null) {
            strLIZJ = "";
        } else {
            strLIZJ = C2325508x8.LIZJ(microAppModel);
        }
        if (microAppModel != null && !TextUtils.isEmpty(microAppModel.getAppId())) {
            i = 1;
        } else {
            i = 0;
        }
        CreativeMonitorExperiment.LJII("anchors_monitoring", new Function1() { // from class: X.0TXr
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AVPublishServiceImpl.lambda$anchorMonitoringMobForMicroApp$16(str, str2, str3, strLIZJ, str4, i, microAppModel, (EventMapBuilder) obj);
            }
        });
        CreativeMonitorExperiment.LJIIJ("anchors_monitoring", new Function1() { // from class: X.0TY3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AVPublishServiceImpl.lambda$anchorMonitoringMobForMicroApp$17(str, str2, str3, strLIZJ, str4, i, (JSONObject) obj);
            }
        });
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchors_monitoring creationId ");
        sb.append(str);
        sb.append(" stepType=");
        sb.append(str4);
        sb.append(" shootWay=");
        sb.append(str3);
        sb.append(" enterFrom=");
        sb.append(str2);
        sb.append(" microAppData=");
        sb.append(strLIZJ);
        c545560LLb.LJ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startECPublishDirectly(final FragmentActivity fragmentActivity, final Bundle bundle, final HashMap<String, String> map, Object obj, final Function2<Boolean, String, Unit> function2) {
        if (obj instanceof CreationData) {
            final CreationData creationDataBuildCreationData = ECEditModelBuilder.buildCreationData(bundle, map, obj);
            if (creationDataBuildCreationData.getEditorData() != null) {
                creationDataBuildCreationData.getEditorData().getAudioData().getMusicModel().setVoiceVolume(1.0d);
            }
            Task.callInBackground(new Callable() { // from class: X.0TXi
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return AVPublishServiceImpl.lambda$startECPublishDirectly$6(creationDataBuildCreationData, map, fragmentActivity, function2, bundle);
                }
            });
            return;
        }
        final VideoPublishEditModel videoPublishEditModelBuildEditModel = ECEditModelBuilder.buildEditModel(bundle, map, obj);
        videoPublishEditModelBuildEditModel.voiceVolume = 1.0f;
        final AwemeDraft awemeDraftCreateDraft = ECEditModelBuilder.createDraft(videoPublishEditModelBuildEditModel, map);
        Task.callInBackground(new Callable() { // from class: X.0TXj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AVPublishServiceImpl.lambda$startECPublishDirectly$8(awemeDraftCreateDraft, videoPublishEditModelBuildEditModel, fragmentActivity, function2, bundle);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public BaseShortVideoContext importMediaToCreationData(Activity activity, ObjectContainer objectContainer, String str, List<Pair<String, Integer>> list, boolean z) {
        Tarot tarotLIZIZ;
        TarotV2 tarotV2LIZIZ;
        List<C1879630yu6> listLJII;
        if (EnableTarotV2.LIZ()) {
            tarotV2LIZIZ = C0QZ8.LIZIZ(str, activity, new C0REM(), null, null, Boolean.valueOf(z));
            tarotLIZIZ = null;
        } else {
            tarotLIZIZ = C676230QXq.LIZIZ(str, activity, null, null, Boolean.valueOf(z));
            tarotV2LIZIZ = null;
        }
        for (Pair<String, Integer> pair : list) {
            if (tarotLIZIZ != null) {
                tarotLIZIZ.LIZ(pair.getSecond().intValue(), Uri.fromFile(C1898770zOy.LIZ(pair.getFirst(), true)));
            } else if (tarotV2LIZIZ != null) {
                tarotV2LIZIZ.LIZ(pair.getSecond().intValue(), Uri.fromFile(C1898770zOy.LIZ(pair.getFirst(), true)));
            }
        }
        try {
            if (tarotLIZIZ == null) {
                if (tarotV2LIZIZ != null) {
                    listLJII = tarotV2LIZIZ.LJIIIZ();
                } else {
                    listLJII = new ArrayList<>();
                }
            } else {
                listLJII = tarotLIZIZ.LJII();
            }
            if (listLJII.isEmpty()) {
                return null;
            }
            InfiniComposerImportBuilder infiniComposerImportBuilder = new InfiniComposerImportBuilder(System.currentTimeMillis(), activity, C0R66.LJ(objectContainer, (ComponentActivity) activity, false));
            infiniComposerImportBuilder.LJFF(listLJII, null, false, null, null, null);
            InfiniComposer infiniComposer = infiniComposerImportBuilder.LIZIZ;
            CreationData creationDataLIZ = C0LKW.LIZ(null, infiniComposer);
            InfiniProjectLegacyKt.LIZ(creationDataLIZ, null).LJIILLIIL(infiniComposer, C2276561Dwx.LIZJ(false));
            for (InfiniPackData infiniPackData : creationDataLIZ.getEditorData().getPackData()) {
                List<InfiniClipOriginalData> originDataList = infiniPackData.getOriginDataList();
                if (!originDataList.isEmpty()) {
                    InfiniClipOriginalData infiniClipOriginalData = originDataList.get(0);
                    infiniPackData.getSyntheticData().setCanvasWidthOnSurface(infiniClipOriginalData.getOriginWidth());
                    infiniPackData.getSyntheticData().setCanvasHeightOnSurface(infiniClipOriginalData.getOriginHeight());
                    infiniPackData.getSyntheticData().setOriginalWidthOnSurface(infiniClipOriginalData.getOriginWidth());
                    infiniPackData.getSyntheticData().setOriginalHeightOnSurface(infiniClipOriginalData.getOriginHeight());
                    infiniPackData.getSyntheticData().setTotalPlayDuration((int) infiniClipOriginalData.getPlayDuration());
                }
            }
            return creationDataLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.avp", "imp1medtcred", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void lambda$showChangeBanMusicPublishFailedPopwindow$14(FragmentActivity fragmentActivity, String str, String str2, String str3, EditMusicStruct editMusicStruct, EditOriginalAudioStruct editOriginalAudioStruct, int i) {
        ChangeBanMusicFailedPopView changeBanMusicFailedPopView = new ChangeBanMusicFailedPopView(fragmentActivity, str);
        changeBanMusicFailedPopView.g = str2;
        changeBanMusicFailedPopView.h = str3;
        changeBanMusicFailedPopView.i = editMusicStruct;
        changeBanMusicFailedPopView.j = editOriginalAudioStruct;
        changeBanMusicFailedPopView.k = i;
        changeBanMusicFailedPopView.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showChangeBanMusicPublishFailedPopwindow(final FragmentActivity fragmentActivity, final String str, final String str2, final String str3, final EditMusicStruct editMusicStruct, final EditOriginalAudioStruct editOriginalAudioStruct, final int i) {
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.0TXk
            @Override // java.lang.Runnable
            public final void run() {
                AVPublishServiceImpl.lambda$showChangeBanMusicPublishFailedPopwindow$14(fragmentActivity, str, str2, str3, editMusicStruct, editOriginalAudioStruct, i);
            }
        });
    }

    public static /* synthetic */ Unit lambda$anchorMonitoringMobForMicroApp$17(String str, String str2, String str3, String str4, String str5, int i, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("creation_id", str);
            jSONObject.put("enter_from", str2);
            jSONObject.put("shoot_way", str3);
            jSONObject.put("commerce_data", str4);
            jSONObject.put("step_type", str5);
            jSONObject.put("anchor_error", i);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.avp", "lam35mon1mfomicapp17", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* synthetic */ Unit lambda$anchorMonitoringMobForMicroApp$16(String str, String str2, String str3, String str4, String str5, int i, MicroAppModel microAppModel, EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("creation_id", str);
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("shoot_way", str3);
        eventMapBuilder.appendParam("commerce_data", str4);
        eventMapBuilder.appendParam("step_type", str5);
        eventMapBuilder.appendParam("fans_count", C2268221DjV.LIZ().getAccountService().getCurUser().getFansCount());
        eventMapBuilder.appendParam("anchor_error", i);
        if (microAppModel != null) {
            eventMapBuilder.appendParam("anchor_micro_appid", microAppModel.getAppId());
            eventMapBuilder.appendParam("anchor_micro_app_title", microAppModel.getAppTitle());
            eventMapBuilder.appendParam("anchor_micro_app_url", microAppModel.getAppUrl());
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void anchorMonitoringMob(java.lang.String r16, java.lang.String r17, java.lang.String r18, com.ss.ugc.aweme.commerce.CommerceModel r19, com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel r20, com.ss.ugc.aweme.poi.POIModel r21, com.ss.ugc.aweme.commerce.Anchor r22, java.lang.String r23) {
        /*
            r15 = this;
            r2 = -1
            r0 = 1
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r7 = r23
            r6 = r19
            r5 = r18
            r4 = r17
            r3 = r16
            if (r6 == 0) goto L8c
            com.ss.ugc.aweme.commerce.Anchor r0 = r6.getAnchor()
            if (r0 == 0) goto L8c
            com.ss.ugc.aweme.commerce.Anchor r0 = r6.getAnchor()
            int r0 = r0.getType()
            if (r0 == r2) goto L8c
            com.ss.android.ugc.aweme.services.utils.AnchorMonitorUtilsKt.anchorMonitoringCommon(r3, r4, r5, r6, r7, r8)
            r1 = 1
        L26:
            com.ss.ugc.aweme.commerce.Mission r0 = r6.getMission()
            if (r0 == 0) goto L43
            com.ss.ugc.aweme.commerce.Mission r0 = r6.getMission()
            java.lang.String r0 = r0.getType()
            if (r0 == 0) goto L43
            com.ss.ugc.aweme.commerce.Mission r12 = r6.getMission()
            r9 = r3
            r10 = r4
            r11 = r5
            r13 = r7
            r14 = r8
            com.ss.android.ugc.aweme.services.utils.AnchorMonitorUtilsKt.anchorMonitoringMission(r9, r10, r11, r12, r13, r14)
            r1 = 1
        L43:
            r12 = r20
            if (r12 == 0) goto L56
            java.lang.String r0 = r12.getAppId()
            if (r0 == 0) goto L56
            r9 = r3
            r10 = r4
            r11 = r5
            r13 = r7
            r14 = r8
            com.ss.android.ugc.aweme.services.utils.AnchorMonitorUtilsKt.anchorMonitoringMicroApp(r9, r10, r11, r12, r13, r14)
            r1 = 1
        L56:
            r12 = r21
            if (r12 == 0) goto L6f
            java.lang.String r0 = r12.getSourcePoiId()
            if (r0 != 0) goto L66
            java.lang.String r0 = r12.getSelectPoiId()
            if (r0 == 0) goto L6f
        L66:
            r9 = r3
            r10 = r4
            r11 = r5
            r13 = r7
            r14 = r8
            com.ss.android.ugc.aweme.services.utils.AnchorMonitorUtilsKt.anchorMonitoringPoi(r9, r10, r11, r12, r13, r14)
            r1 = 1
        L6f:
            r12 = r22
            if (r12 == 0) goto L82
            int r0 = r12.getType()
            if (r0 == r2) goto L82
            r9 = r3
            r10 = r4
            r11 = r5
            r13 = r7
            r14 = r8
            com.ss.android.ugc.aweme.services.utils.AnchorMonitorUtilsKt.anchorMonitoringNonCommerce(r9, r10, r11, r12, r13, r14)
        L81:
            return
        L82:
            if (r1 != 0) goto L81
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            com.ss.android.ugc.aweme.services.utils.AnchorMonitorUtilsKt.anchorMonitoringCommon(r3, r4, r5, r6, r7, r8)
            return
        L8c:
            r1 = 0
            if (r6 == 0) goto L43
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.AVPublishServiceImpl.anchorMonitoringMob(java.lang.String, java.lang.String, java.lang.String, com.ss.ugc.aweme.commerce.CommerceModel, com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel, com.ss.ugc.aweme.poi.POIModel, com.ss.ugc.aweme.commerce.Anchor, java.lang.String):void");
    }
}
