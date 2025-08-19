package kotlin.jvm.internal;

import X.AbstractC1380720lvP;
import X.AbstractC707570RiS;
import X.C0B9D;
import X.C0GDR;
import X.C0GH8;
import X.C0GHI;
import X.C0GU1;
import X.C0QOY;
import X.C0QPB;
import X.C0QUJ;
import X.C0QUK;
import X.C0QUU;
import X.C0QZO;
import X.C0QZV;
import X.C0R0Z;
import X.C0R9J;
import X.C0RAX;
import X.C0RE8;
import X.C0REJ;
import X.C0RGI;
import X.C0RGM;
import X.C0RKV;
import X.C0RLU;
import X.C0ROV;
import X.C0RPB;
import X.C0RQD;
import X.C0RR2;
import X.C0RR7;
import X.C0RT1;
import X.C0RUB;
import X.C0RW8;
import X.C0RWJ;
import X.C0RWK;
import X.C0RYS;
import X.C0S6X;
import X.C0TM6;
import X.C1389930mAG;
import X.C1707080uPn;
import X.C1776050wD2;
import X.C1776240wDL;
import X.C1776250wDM;
import X.C1787420wVN;
import X.C1868010ybM;
import X.C19865312hE;
import X.C1A31;
import X.C1AOH;
import X.C1F9G;
import X.C1G59;
import X.C1I4U;
import X.C2252381Cz3;
import X.C2268221DjV;
import X.C2301231Eve;
import X.C2317371Fga;
import X.C431090Goa;
import X.C500380Jd3;
import X.C530450KkS;
import X.C620802Nn;
import X.C675840QWd;
import X.C676380QYf;
import X.C676480QYp;
import X.C676610QZc;
import X.C676690QZk;
import X.C676900Qa5;
import X.C676990QaE;
import X.C677030QaI;
import X.C677370Qaq;
import X.C678170Qc8;
import X.C679470QeE;
import X.C679540QeL;
import X.C680850QgS;
import X.C681010Qgi;
import X.C682280Qil;
import X.C683080Qk3;
import X.C683250QkK;
import X.C683890QlM;
import X.C684000QlX;
import X.C684100Qlh;
import X.C684200Qlr;
import X.C684220Qlt;
import X.C684300Qm1;
import X.C684590QmU;
import X.C685320Qnf;
import X.C687030QqQ;
import X.C687130Qqa;
import X.C689190Qtu;
import X.C689200Qtv;
import X.C689270Qu2;
import X.C690140QvR;
import X.C691690Qxw;
import X.C692300Qyv;
import X.C693630R2o;
import X.C693740R2z;
import X.C694460R5t;
import X.C694510R5y;
import X.C694830R7e;
import X.C695510R9u;
import X.C696390RDe;
import X.C696810REu;
import X.C696980RFl;
import X.C697300RGr;
import X.C697550RHq;
import X.C698000RJj;
import X.C698490RLg;
import X.C698830RMo;
import X.C699960RQx;
import X.C700480RSx;
import X.C700890RUm;
import X.C700910RUo;
import X.C700940RUr;
import X.C704310RdC;
import X.C704590Rde;
import X.C704810Re0;
import X.C705520Rf9;
import X.C705560RfD;
import X.C705740RfV;
import X.C705750RfW;
import X.C706770RhA;
import X.C706930RhQ;
import X.C707040Rhb;
import X.C707540RiP;
import X.C707630RiY;
import X.C708800RkR;
import X.C739390Ssg;
import X.C765500Tth;
import X.HandlerC705500Rf7;
import X.HandlerC705510Rf8;
import X.InterfaceC10727041i;
import X.InterfaceC1771610w5s;
import X.InterfaceC1778310wGg;
import X.InterfaceC1868030ybO;
import X.InterfaceC673750QOc;
import X.InterfaceC682210Qie;
import X.InterfaceC688640Qt1;
import X.InterfaceC690160QvT;
import X.InterfaceC696140RCf;
import X.InterfaceC699250ROe;
import X.InterfaceC699930RQu;
import X.InterfaceC700950RUs;
import X.InterfaceC703200RbP;
import X.InterfaceC748180TGj;
import Y.AComparatorS69S0000000_16;
import Y.AObjectS59S1100000_16;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bef.effectsdk.GeneralParam;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.als.AttachOption;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.Visibility;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.creativex.camerakit.camera.recorder.factory.BizApiRecorderFactory;
import com.bytedance.creativex.camerakit.camera.recorder.factory.IRecorderFactory;
import com.bytedance.creativex.recorder.filter.swipe.FilterSwitcher;
import com.bytedance.framwork.core.sdklib.util.ListUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Scan;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.wave.core.WaveNode;
import com.google.common.base.Supplier;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.SearchVisionQuestionTabEnable;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.experiment.AccountOverseaOtherLoginUIOptExp;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.aicreation.AICreationAlbumLegalHintKeva;
import com.ss.android.ugc.aweme.album.AlbumComponentFactoryImpl;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.album.AlbumTimeConstraint;
import com.ss.android.ugc.aweme.album.MomentAlbumLauncher;
import com.ss.android.ugc.aweme.album.als.search.repository.api.TagTypeSearchInfo;
import com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory;
import com.ss.android.ugc.aweme.album.api.impl.InterAlbumServiceImpl;
import com.ss.android.ugc.aweme.album.flow.component.CommentSelectCheckBoxComponent;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.mediachoose.data.MediaRepository;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.album.preview.PreviewRootScene;
import com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.settings.AlbumSearchQuickSearchCluster;
import com.ss.android.ugc.aweme.album.settings.AlbumSupportMoreLivePhoto;
import com.ss.android.ugc.aweme.album.settings.OpenOptimizeCreateAlbumView;
import com.ss.android.ugc.aweme.album.utils.AlbumBitmapProcessors;
import com.ss.android.ugc.aweme.album.utils.MediaModelObjectPool;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import com.ss.android.ugc.aweme.experiment.AIGCEffectSupportReload;
import com.ss.android.ugc.aweme.experiment.AIGCSyncEffectShootWayBlockList;
import com.ss.android.ugc.aweme.experiment.CameraBottomTabSortOrder;
import com.ss.android.ugc.aweme.experiment.CommentEvaluationKeyboardExperiment;
import com.ss.android.ugc.aweme.experiment.CommentSupportShootLiveExp;
import com.ss.android.ugc.aweme.experiment.EffectSupportAsyncBlackListExperiment;
import com.ss.android.ugc.aweme.experiment.EnableQuickShootOptimizationNeed24;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.PitayaDuetEffectShootWayBlockList;
import com.ss.android.ugc.aweme.experiment.ShootLandingTabByShootWay;
import com.ss.android.ugc.aweme.external.ConfigServiceImpl;
import com.ss.android.ugc.aweme.external.ability.MvThemeServiceImpl;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuVelocityInterpolatorAB;
import com.ss.android.ugc.aweme.filter.services.impl.FilterComponentService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.business.readedpage.bottom.HasReadLikeBottomDialog;
import com.ss.android.ugc.aweme.im.business.readedpage.bottom.HaveReadItemFragment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.livenoticesticker.controler.LiveNoticeStickerController;
import com.ss.android.ugc.aweme.livenoticesticker.main.EditLiveNoticeStickerState;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.AlbumType;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.SortKey;
import com.ss.android.ugc.aweme.memories.settings.AnnualMemoryAggregateConfig;
import com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil;
import com.ss.android.ugc.aweme.moments.service.MomentsServiceImpl;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.performance.brightness.BrightnessEnhanceConfig;
import com.ss.android.ugc.aweme.performance.brightness.StrategyConfig;
import com.ss.android.ugc.aweme.photo.PhotoMvEnable1080p;
import com.ss.android.ugc.aweme.photo.TakePhotoSize;
import com.ss.android.ugc.aweme.photo.jump.PhotoJumper;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import com.ss.android.ugc.aweme.property.AutoTestImageEffectMock;
import com.ss.android.ugc.aweme.property.BeautyMemoryPreloadConfig;
import com.ss.android.ugc.aweme.property.BeautyMemoryPreloadConfigModel;
import com.ss.android.ugc.aweme.property.BeautyModel;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.property.CountdownOpt;
import com.ss.android.ugc.aweme.property.CreateEnableTemplate;
import com.ss.android.ugc.aweme.property.EffectBindFlashMobShootWay;
import com.ss.android.ugc.aweme.property.EffectPreloadConfig;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.property.EnableSimplePublisher;
import com.ss.android.ugc.aweme.property.EnableVideoQualityMigrateByteBench;
import com.ss.android.ugc.aweme.property.EnableVideoQualityMigrateByteBenchV3;
import com.ss.android.ugc.aweme.property.MusicEntranceVolumeTipsFrequency;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.RecordDelayConfig;
import com.ss.android.ugc.aweme.property.RecordDelayConfigModel;
import com.ss.android.ugc.aweme.property.RecordPageAddStyleBeauty;
import com.ss.android.ugc.aweme.property.RecordTakePhotoWithRetry;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordFirstFrame;
import com.ss.android.ugc.aweme.property.TemplateFollowSupportCropHighLightTime;
import com.ss.android.ugc.aweme.property.ToolEffectHorizonSlideAutoOpen;
import com.ss.android.ugc.aweme.property.ToolLowEndLazyUiComponent;
import com.ss.android.ugc.aweme.property.ToolOptEffectDelay;
import com.ss.android.ugc.aweme.property.ToolPreLoadEditPublishConfig;
import com.ss.android.ugc.aweme.property.ToolRecordFakeFrameDriveBeautyShootWay;
import com.ss.android.ugc.aweme.property.ToolRecordFirstFrameOptIntent;
import com.ss.android.ugc.aweme.property.ToolsPresetAlbumSmartVideoConfig;
import com.ss.android.ugc.aweme.property.ToolsRecordRatioChangeSurfaceSize;
import com.ss.android.ugc.aweme.property.VideoQualityScoreEnable;
import com.ss.android.ugc.aweme.property.VideoQualitySetting;
import com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy;
import com.ss.android.ugc.aweme.publish.JumpType;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.record.AICreationRecordHintComponent;
import com.ss.android.ugc.aweme.record.AwemeRecordPageFactory;
import com.ss.android.ugc.aweme.record.IMRecognizeSenseRecordComponent;
import com.ss.android.ugc.aweme.record.IMShootTogetherRecordComponent;
import com.ss.android.ugc.aweme.record.IMSocialSpecificRecordComponent;
import com.ss.android.ugc.aweme.record.SolidRecordPageFactory;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiShootConfirmHighFrequencyWordsShowExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiQRCodeExp;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.CreativeRecordEffectServiceImpl;
import com.ss.android.ugc.aweme.services.CreativeRecordMusicServiceImpl;
import com.ss.android.ugc.aweme.services.CreativeRecordServiceImpl;
import com.ss.android.ugc.aweme.services.IAVInitializer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.ScanExtServiceImpl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.services.external.IQrCodeService;
import com.ss.android.ugc.aweme.services.external.ability.IAVMusicService;
import com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService;
import com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser;
import com.ss.android.ugc.aweme.services.external.legacy.IAvatarDecoHintManager;
import com.ss.android.ugc.aweme.services.external.legacy.IGeneralParam;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyEffectSDKService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyMainService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyPublishService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyRouterService;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ShootScanConfig;
import com.ss.android.ugc.aweme.services.video.VideoRecordEntranceServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCLoraCameraEffect;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCLoraCameraInstructionsConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCLoraCameraZoomConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewScene;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.setting.ImBottomUiConfigConfig;
import com.ss.android.ugc.aweme.setting.ImEditPageBottomUiSettingExperiment;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.RecordAIGCEffectSpeedRecordConfig;
import com.ss.android.ugc.aweme.setting.SpeedRecordConfig;
import com.ss.android.ugc.aweme.setting.jingxuan.JxUploadTabSupportShootWaySettings;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewCameraEnable;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewGraphTrigger;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageOPT;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdNotSupportEffectType;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.PublishCommonDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.PublishDialogFragmentV2;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TemplateSlotHintStringConfig;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CkBeautyDataGlobalFetcherDelegate;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.RecordCKBeautyExperiment;
import com.ss.android.ugc.aweme.shortvideo.config.RecordPageComponentDelayTimingShootWay;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutModeState;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.gesture.RecordGestureOptimizeExperiment;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.PointType;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse;
import com.ss.android.ugc.aweme.shortvideo.scan.CreativeScanServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.scan.record.orientation.OrientationManager;
import com.ss.android.ugc.aweme.shortvideo.scan.record.orientation.OrientationSensor;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.SearchScanCameraPopEntranceConfig;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.SearchScanSampleImageGuide;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide.ScanAlbumGuideExpr;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.StickerRecordComponentOptimizeConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.RememberLastPublishTabConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordStatus;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.performance.RecordFirstFrameBoostAB;
import com.ss.android.ugc.aweme.shortvideo.util.performance.RecordFirstFrameBoostConfig;
import com.ss.android.ugc.aweme.social.FlowControlServiceManager;
import com.ss.android.ugc.aweme.social.camera.exp.CameraFirstFrameAddRatioParamSetting;
import com.ss.android.ugc.aweme.social.camera.record.RecordRatioEffectComponent;
import com.ss.android.ugc.aweme.social.camera.record.SlideFilterGuideComponent;
import com.ss.android.ugc.aweme.social.camera.record.SocialRecordRatioMobComponent;
import com.ss.android.ugc.aweme.social.camera.record.SocialTextShootModeComponent;
import com.ss.android.ugc.aweme.social.camera.service.DefaultSocialCameraRuntimeFlavorService;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeFlavorService;
import com.ss.android.ugc.aweme.social.camera.text.SocialTextBackgroundWrapper;
import com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextPreOpenComponent;
import com.ss.android.ugc.aweme.social.util.ComposerMobUtilKt;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.beauty.StickerBeautyFilterIntensityExperiment;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.experiment.StickerIconOptimizeConfig;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew;
import com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfig;
import com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfigModel;
import com.ss.android.ugc.aweme.sticker.perf.EnableEffectMemoryPreload;
import com.ss.android.ugc.aweme.sticker.perf.OptFirstEffectMemoryPreload;
import com.ss.android.ugc.aweme.sticker.preset.presetOpti.StickerPresetOptimizeExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipAutoUseLastScrollEffect;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EffectPreloadConfigModel;
import com.ss.android.ugc.aweme.sticker.types.opacity.ExternalOpacityExperiment;
import com.ss.android.ugc.aweme.story.newinteract.RecordHandsFreeState;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateEdit;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransTopBarScene;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.music.proxy.OldMusicService;
import com.ss.android.ugc.aweme.tools.mvtemplate.integration.CreativeMvTemplateServiceBaseImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.net.MvNetModule;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.gamora.editor.corner.EditCornerScene;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSlideSlipEffectShootWayBlockList;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicApi;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicModule;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.TeenMusicInterceptor;
import com.ss.android.ugc.gamora.recorder.control.LiveDuetPanelState;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.algorithm.VEBachAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBachObjectScanParam;
import com.ss.android.vesdk.algorithm.VEBachQRCodeParam;
import com.ss.android.vesdk.algorithm.VEBachQRCodeResult;
import com.ss.android.vesdk.algorithm.VEScanResult;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.ScanLandingToQRListExp;
import defpackage.SearchVisionSmallQrcodeDetectExp;
import defpackage.ShootScanObjectBlockList;
import defpackage.ShootScanQrCodeResolution;
import io.reactivex.subjects.PublishSubject;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class AFLambdaS314S0000000_16 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(867);
    public final int $t;

    public static AFLambdaS314S0000000_16 get$arr$(int i) {
        AFLambdaS314S0000000_16 aFLambdaS314S0000000_16 = (AFLambdaS314S0000000_16) arr$.get(i);
        if (aFLambdaS314S0000000_16 != null) {
            return aFLambdaS314S0000000_16;
        }
        arr$.compareAndSet(i, null, new AFLambdaS314S0000000_16(i));
        return (AFLambdaS314S0000000_16) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            case 410:
                return invoke$410(this);
            case 411:
                return invoke$411(this);
            case 412:
                return invoke$412(this);
            case 413:
                return invoke$413(this);
            case 414:
                return invoke$414(this);
            case 415:
                return invoke$415(this);
            case 416:
                return invoke$416(this);
            case 417:
                return invoke$417(this);
            case 418:
                return invoke$418(this);
            case 419:
                return invoke$419(this);
            case 420:
                return invoke$420(this);
            case 421:
                return invoke$421(this);
            case 422:
                return invoke$422(this);
            case 423:
                return invoke$423(this);
            case 424:
                return invoke$424(this);
            case 425:
                return invoke$425(this);
            case 426:
                return invoke$426(this);
            case 427:
                return invoke$427(this);
            case 428:
                return invoke$428(this);
            case 429:
                return invoke$429(this);
            case 430:
                return invoke$430(this);
            case 431:
                return invoke$431(this);
            case 432:
                return invoke$432(this);
            case 433:
                return invoke$433(this);
            case 434:
                return invoke$434(this);
            case 435:
                return invoke$435(this);
            case 436:
                return invoke$436(this);
            case 437:
                return invoke$437(this);
            case 438:
                return invoke$438(this);
            case 439:
                return invoke$439(this);
            case 440:
                return invoke$440(this);
            case 441:
                return invoke$441(this);
            case 442:
                return invoke$442(this);
            case 443:
                return invoke$443(this);
            case 444:
                return invoke$444(this);
            case 445:
                return invoke$445(this);
            case 446:
                return invoke$446(this);
            case 447:
                return invoke$447(this);
            case 448:
                return invoke$448(this);
            case 449:
                return invoke$449(this);
            case 450:
                return invoke$450(this);
            case 451:
                return invoke$451(this);
            case 452:
                return invoke$452(this);
            case 453:
                return invoke$453(this);
            case 454:
                return invoke$454(this);
            case 455:
                return invoke$455(this);
            case 456:
                return invoke$456(this);
            case 457:
                return invoke$457(this);
            case 458:
                return invoke$458(this);
            case 459:
                return invoke$459(this);
            case 460:
                return invoke$460(this);
            case 461:
                return invoke$461(this);
            case 462:
                return invoke$462(this);
            case 463:
                return invoke$463(this);
            case 464:
                return invoke$464(this);
            case 465:
                return invoke$465(this);
            case 466:
                return invoke$466(this);
            case 467:
                return invoke$467(this);
            case 468:
                return invoke$468(this);
            case 469:
                return invoke$469(this);
            case 470:
                return invoke$470(this);
            case 471:
                return invoke$471(this);
            case 472:
                return invoke$472(this);
            case 473:
                return invoke$473(this);
            case 474:
                return invoke$474(this);
            case 475:
                return invoke$475(this);
            case 476:
                return invoke$476(this);
            case 477:
                return invoke$477(this);
            case 478:
                return invoke$478(this);
            case 479:
                return invoke$479(this);
            case 480:
                return invoke$480(this);
            case 481:
                return invoke$481(this);
            case 482:
                return invoke$482(this);
            case 483:
                return invoke$483(this);
            case 484:
                return invoke$484(this);
            case 485:
                return invoke$485(this);
            case 486:
                return invoke$486(this);
            case 487:
                return invoke$487(this);
            case 488:
                return invoke$488(this);
            case 489:
                return invoke$489(this);
            case 490:
                return invoke$490(this);
            case 491:
                return invoke$491(this);
            case 492:
                return invoke$492(this);
            case 493:
                return invoke$493(this);
            case 494:
                return invoke$494(this);
            case 495:
                return invoke$495(this);
            case 496:
                return invoke$496(this);
            case 497:
                return invoke$497(this);
            case 498:
                return invoke$498(this);
            case 499:
                return invoke$499(this);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this);
            case 501:
                return invoke$501(this);
            case 502:
                return invoke$502(this);
            case 503:
                return invoke$503(this);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this);
            case 505:
                return invoke$505(this);
            case 506:
                return invoke$506(this);
            case 507:
                return invoke$507(this);
            case 508:
                return invoke$508(this);
            case 509:
                return invoke$509(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this);
            case 512:
                return invoke$512(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this);
            case 515:
                return invoke$515(this);
            case 516:
                return invoke$516(this);
            case 517:
                return invoke$517(this);
            case 518:
                return invoke$518(this);
            case 519:
                return invoke$519(this);
            case 520:
                return invoke$520(this);
            case 521:
                return invoke$521(this);
            case 522:
                return invoke$522(this);
            case 523:
                return invoke$523(this);
            case 524:
                return invoke$524(this);
            case 525:
                return invoke$525(this);
            case 526:
                return invoke$526(this);
            case 527:
                return invoke$527(this);
            case 528:
                return invoke$528(this);
            case 529:
                return invoke$529(this);
            case 530:
                return invoke$530(this);
            case 531:
                return invoke$531(this);
            case 532:
                return invoke$532(this);
            case 533:
                return invoke$533(this);
            case 534:
                return invoke$534(this);
            case 535:
                return invoke$535(this);
            case 536:
                return invoke$536(this);
            case 537:
                return invoke$537(this);
            case 538:
                return invoke$538(this);
            case 539:
                return invoke$539(this);
            case 540:
                return invoke$540(this);
            case 541:
                return invoke$541(this);
            case 542:
                return invoke$542(this);
            case 543:
                return invoke$543(this);
            case 544:
                return invoke$544(this);
            case 545:
                return invoke$545(this);
            case 546:
                return invoke$546(this);
            case 547:
                return invoke$547(this);
            case 548:
                return invoke$548(this);
            case 549:
                return invoke$549(this);
            case 550:
                return invoke$550(this);
            case 551:
                return invoke$551(this);
            case 552:
                return invoke$552(this);
            case 553:
                return invoke$553(this);
            case 554:
                return invoke$554(this);
            case 555:
                return invoke$555(this);
            case 556:
                return invoke$556(this);
            case 557:
                return invoke$557(this);
            case 558:
                return invoke$558(this);
            case 559:
                return invoke$559(this);
            case 560:
                return invoke$560(this);
            case 561:
                return invoke$561(this);
            case 562:
                return invoke$562(this);
            case 563:
                return invoke$563(this);
            case 564:
                return invoke$564(this);
            case 565:
                return invoke$565(this);
            case 566:
                return invoke$566(this);
            case 567:
                return invoke$567(this);
            case 568:
                return invoke$568(this);
            case 569:
                return invoke$569(this);
            case 570:
                return invoke$570(this);
            case 571:
                return invoke$571(this);
            case 572:
                return invoke$572(this);
            case 573:
                return invoke$573(this);
            case 574:
                return invoke$574(this);
            case 575:
                return invoke$575(this);
            case 576:
                return invoke$576(this);
            case 577:
                return invoke$577(this);
            case 578:
                return invoke$578(this);
            case 579:
                return invoke$579(this);
            case 580:
                return invoke$580(this);
            case 581:
                return invoke$581(this);
            case 582:
                return invoke$582(this);
            case 583:
                return invoke$583(this);
            case 584:
                return invoke$584(this);
            case 585:
                return invoke$585(this);
            case 586:
                return invoke$586(this);
            case 587:
                return invoke$587(this);
            case 588:
                return invoke$588(this);
            case 589:
                return invoke$589(this);
            case 590:
                return invoke$590(this);
            case 591:
                return invoke$591(this);
            case 592:
                return invoke$592(this);
            case 593:
                return invoke$593(this);
            case 594:
                return invoke$594(this);
            case 595:
                return invoke$595(this);
            case 596:
                return invoke$596(this);
            case 597:
                return invoke$597(this);
            case 598:
                return invoke$598(this);
            case 599:
                return invoke$599(this);
            case 600:
                return invoke$600(this);
            case 601:
                return invoke$601(this);
            case 602:
                return invoke$602(this);
            case 603:
                return invoke$603(this);
            case 604:
                return invoke$604(this);
            case 605:
                return invoke$605(this);
            case 606:
                return invoke$606(this);
            case 607:
                return invoke$607(this);
            case 608:
                return invoke$608(this);
            case 609:
                return invoke$609(this);
            case 610:
                return invoke$610(this);
            case 611:
                return invoke$611(this);
            case 612:
                return invoke$612(this);
            case 613:
                return invoke$613(this);
            case 614:
                return invoke$614(this);
            case 615:
                return invoke$615(this);
            case 616:
                return invoke$616(this);
            case 617:
                return invoke$617(this);
            case 618:
                return invoke$618(this);
            case 619:
                return invoke$619(this);
            case 620:
                return invoke$620(this);
            case 621:
                return invoke$621(this);
            case 622:
                return invoke$622(this);
            case 623:
                return invoke$623(this);
            case 624:
                return invoke$624(this);
            case 625:
                return invoke$625(this);
            case 626:
                return invoke$626(this);
            case 627:
                return invoke$627(this);
            case 628:
                return invoke$628(this);
            case 629:
                return invoke$629(this);
            case 630:
                return invoke$630(this);
            case 631:
                return invoke$631(this);
            case 632:
                return invoke$632(this);
            case 633:
                return invoke$633(this);
            case 634:
                return invoke$634(this);
            case 635:
                return invoke$635(this);
            case 636:
                return invoke$636(this);
            case 637:
                return invoke$637(this);
            case 638:
                return invoke$638(this);
            case 639:
                return invoke$639(this);
            case 640:
                return invoke$640(this);
            case 641:
                return invoke$641(this);
            case 642:
                return invoke$642(this);
            case 643:
                return invoke$643(this);
            case 644:
                return invoke$644(this);
            case 645:
                return invoke$645(this);
            case 646:
                return invoke$646(this);
            case 647:
                return invoke$647(this);
            case 648:
                return invoke$648(this);
            case 649:
                return invoke$649(this);
            case 650:
                return invoke$650(this);
            case 651:
                return invoke$651(this);
            case 652:
                return invoke$652(this);
            case 653:
                return invoke$653(this);
            case 654:
                return invoke$654(this);
            case 655:
                return invoke$655(this);
            case 656:
                return invoke$656(this);
            case 657:
                return invoke$657(this);
            case 658:
                return invoke$658(this);
            case 659:
                return invoke$659(this);
            case 660:
                return invoke$660(this);
            case 661:
                return invoke$661(this);
            case 662:
                return invoke$662(this);
            case 663:
                return invoke$663(this);
            case 664:
                return invoke$664(this);
            case 665:
                return invoke$665(this);
            case 666:
                return invoke$666(this);
            case 667:
                return invoke$667(this);
            case 668:
                return invoke$668(this);
            case 669:
                return invoke$669(this);
            case 670:
                return invoke$670(this);
            case 671:
                return invoke$671(this);
            case 672:
                return invoke$672(this);
            case 673:
                return invoke$673(this);
            case 674:
                return invoke$674(this);
            case 675:
                return invoke$675(this);
            case 676:
                return invoke$676(this);
            case 677:
                return invoke$677(this);
            case 678:
                return invoke$678(this);
            case 679:
                return invoke$679(this);
            case 680:
                return invoke$680(this);
            case 681:
                return invoke$681(this);
            case 682:
                return invoke$682(this);
            case 683:
                return invoke$683(this);
            case 684:
                return invoke$684(this);
            case 685:
                return invoke$685(this);
            case 686:
                return invoke$686(this);
            case 687:
                return invoke$687(this);
            case 688:
                return invoke$688(this);
            case 689:
                return invoke$689(this);
            case 690:
                return invoke$690(this);
            case 691:
                return invoke$691(this);
            case 692:
                return invoke$692(this);
            case 693:
                return invoke$693(this);
            case 694:
                return invoke$694(this);
            case 695:
                return invoke$695(this);
            case 696:
                return invoke$696(this);
            case 697:
                return invoke$697(this);
            case 698:
                return invoke$698(this);
            case 699:
                return invoke$699(this);
            case 700:
                return invoke$700(this);
            case 701:
                return invoke$701(this);
            case 702:
                return invoke$702(this);
            case 703:
                return invoke$703(this);
            case 704:
                return invoke$704(this);
            case 705:
                return invoke$705(this);
            case 706:
                return invoke$706(this);
            case 707:
                return invoke$707(this);
            case 708:
                return invoke$708(this);
            case 709:
                return invoke$709(this);
            case 710:
                return invoke$710(this);
            case 711:
                return invoke$711(this);
            case 712:
                return invoke$712(this);
            case 713:
                return invoke$713(this);
            case 714:
                return invoke$714(this);
            case 715:
                return invoke$715(this);
            case 716:
                return invoke$716(this);
            case 717:
                return invoke$717(this);
            case 718:
                return invoke$718(this);
            case 719:
                return invoke$719(this);
            case OpenOptimizeTakePhotoMaxW.OPTION_W /* 720 */:
                return invoke$720(this);
            case 721:
                return invoke$721(this);
            case 722:
                return invoke$722(this);
            case 723:
                return invoke$723(this);
            case 724:
                return invoke$724(this);
            case 725:
                return invoke$725(this);
            case 726:
                return invoke$726(this);
            case 727:
                return invoke$727(this);
            case 728:
                return invoke$728(this);
            case 729:
                return invoke$729(this);
            case 730:
                return invoke$730(this);
            case 731:
                return invoke$731(this);
            case 732:
                return invoke$732(this);
            case 733:
                return invoke$733(this);
            case 734:
                return invoke$734(this);
            case 735:
                return invoke$735(this);
            case 736:
                return invoke$736(this);
            case 737:
                return invoke$737(this);
            case 738:
                return invoke$738(this);
            case 739:
                return invoke$739(this);
            case 740:
                return invoke$740(this);
            case 741:
                return invoke$741(this);
            case 742:
                return invoke$742(this);
            case 743:
                return invoke$743(this);
            case 744:
                return invoke$744(this);
            case 745:
                return invoke$745(this);
            case 746:
                return invoke$746(this);
            case 747:
                return invoke$747(this);
            case 748:
                return invoke$748(this);
            case 749:
                return invoke$749(this);
            case 750:
                return invoke$750(this);
            case 751:
                return invoke$751(this);
            case 752:
                return invoke$752(this);
            case 753:
                return invoke$753(this);
            case 754:
                return invoke$754(this);
            case 755:
                return invoke$755(this);
            case 756:
                return invoke$756(this);
            case 757:
                return invoke$757(this);
            case 758:
                return invoke$758(this);
            case 759:
                return invoke$759(this);
            case 760:
                return invoke$760(this);
            case 761:
                return invoke$761(this);
            case 762:
                return invoke$762(this);
            case 763:
                return invoke$763(this);
            case 764:
                return invoke$764(this);
            case 765:
                return invoke$765(this);
            case 766:
                return invoke$766(this);
            case 767:
                return invoke$767(this);
            case CameraPositionConfigMaxFrameSize.DEFAULT /* 768 */:
                return invoke$768(this);
            case 769:
                return invoke$769(this);
            case 770:
                return invoke$770(this);
            case 771:
                return invoke$771(this);
            case 772:
                return invoke$772(this);
            case 773:
                return invoke$773(this);
            case 774:
                return invoke$774(this);
            case 775:
                return invoke$775(this);
            case 776:
                return invoke$776(this);
            case 777:
                return invoke$777(this);
            case 778:
                return invoke$778(this);
            case 779:
                return invoke$779(this);
            case 780:
                return invoke$780(this);
            case 781:
                return invoke$781(this);
            case 782:
                return invoke$782(this);
            case 783:
                return invoke$783(this);
            case 784:
                return invoke$784(this);
            case 785:
                return invoke$785(this);
            case 786:
                return invoke$786(this);
            case 787:
                return invoke$787(this);
            case 788:
                return invoke$788(this);
            case 789:
                return invoke$789(this);
            case 790:
                return invoke$790(this);
            case 791:
                return invoke$791(this);
            case 792:
                return invoke$792(this);
            case 793:
                return invoke$793(this);
            case 794:
                return invoke$794(this);
            case 795:
                return invoke$795(this);
            case 796:
                return invoke$796(this);
            case 797:
                return invoke$797(this);
            case 798:
                return invoke$798(this);
            case 799:
                return invoke$799(this);
            case 800:
                return invoke$800(this);
            case 801:
                return invoke$801(this);
            case 802:
                return invoke$802(this);
            case 803:
                return invoke$803(this);
            case 804:
                return invoke$804(this);
            case 805:
                return invoke$805(this);
            case 806:
                return invoke$806(this);
            case 807:
                return invoke$807(this);
            case 808:
                return invoke$808(this);
            case 809:
                return invoke$809(this);
            case 810:
                return invoke$810(this);
            case 811:
                return invoke$811(this);
            case 812:
                return invoke$812(this);
            case 813:
                return invoke$813(this);
            case 814:
                return invoke$814(this);
            case 815:
                return invoke$815(this);
            case 816:
                return invoke$816(this);
            case 817:
                return invoke$817(this);
            case 818:
                return invoke$818(this);
            case 819:
                return invoke$819(this);
            case 820:
                return invoke$820(this);
            case 821:
                return invoke$821(this);
            case 822:
                return invoke$822(this);
            case 823:
                return invoke$823(this);
            case 824:
                return invoke$824(this);
            case 825:
                return invoke$825(this);
            case 826:
                return invoke$826(this);
            case 827:
                return invoke$827(this);
            case 828:
                return invoke$828(this);
            case 829:
                return invoke$829(this);
            case 830:
                return invoke$830(this);
            case 831:
                return invoke$831(this);
            case 832:
                return invoke$832(this);
            case 833:
                return invoke$833(this);
            case 834:
                return invoke$834(this);
            case 835:
                return invoke$835(this);
            case 836:
                return invoke$836(this);
            case 837:
                return invoke$837(this);
            case 838:
                return invoke$838(this);
            case 839:
                return invoke$839(this);
            case 840:
                return invoke$840(this);
            case 841:
                return invoke$841(this);
            case 842:
                return invoke$842(this);
            case 843:
                return invoke$843(this);
            case 844:
                return invoke$844(this);
            case 845:
                return invoke$845(this);
            case 846:
                return invoke$846(this);
            case 847:
                return invoke$847(this);
            case 848:
                return invoke$848(this);
            case 849:
                return invoke$849(this);
            case 850:
                return invoke$850(this);
            case 851:
                return invoke$851(this);
            case 852:
                return invoke$852(this);
            case 853:
                return invoke$853(this);
            case 854:
                return invoke$854(this);
            case 855:
                return invoke$855(this);
            case 856:
                return invoke$856(this);
            case 857:
                return invoke$857(this);
            case 858:
                return invoke$858(this);
            case 859:
                return invoke$859(this);
            case 860:
                return invoke$860(this);
            case 861:
                return invoke$861(this);
            case 862:
                return invoke$862(this);
            case 863:
                return invoke$863(this);
            case 864:
                return invoke$864(this);
            case 865:
                return invoke$865(this);
            case 866:
                return invoke$866(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        PointType pointType = PointType.EARLY;
        PointType pointType2 = PointType.NORMAL;
        return MapsKt__MapsKt.mapOf(TuplesKt.to("creative_tools_pref_path_record_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("all__ui_first_frame", "click_next", "first_do_frame_end", null, null, false, false, 248), new C676900Qa5("all__camera_first_frame", "click_next", "camera_first_frame_end", null, null, false, false, 248), new C676900Qa5("serial_1_1__record_prepare", "click_next", "start_activity", null, null, false, false, 248), new C676900Qa5("serial_1_1_1__prepare_creation", "click_next", "creation_created", null, null, false, false, 248), new C676900Qa5("serial_1_2__feed_pause", "start_activity", "activity_on_create", null, null, false, false, 248), new C676900Qa5("serial_1_3__activity_create", "activity_on_create", "activity_on_start", null, null, false, false, 248), new C676900Qa5("serial_1_4__activity_start", "activity_on_start", "activity_on_resume", null, null, false, false, 248), new C676900Qa5("serial_1_5__activity_resume", "activity_on_resume", "activity_resume_end", null, null, false, false, 248), new C676900Qa5("serial_1_6__first_do_frame", "activity_resume_end", "first_do_frame_end", null, null, false, false, 248), new C676900Qa5("serial_1_7__first_do_frame_to_camera_first_frame", "first_do_frame_end", "camera_first_frame_end", null, null, false, true, 184), new C676900Qa5("serial_2_1__open_camera_to_create", "open_camera", "activity_on_create", pointType, pointType, false, true, BalanceExecutionNormalLow.ID), new C676900Qa5("serial_2_2__open_camera_to_open_success", "open_camera", "camera_open_success", pointType, pointType, false, false, 224), new C676900Qa5("serial_2_3__verecord_init_to_start_camera_preview", "verecord_init_start", "camera_start_preview", pointType, pointType, false, false, 224), new C676900Qa5("serial_2_4__start_camera_preview_to_camera_capture_frame", "camera_start_preview", "camera_capture_first_frame_shown", pointType, pointType, false, false, 224), new C676900Qa5("serial_2_5__camera_capture_frame_to_camera_frame_end", "camera_capture_first_frame_shown", "camera_first_frame_end", pointType, pointType, false, false, 224), new C676900Qa5("serial_3_1__open_camera_success_to_start_camera_preview", "camera_open_success", "camera_start_preview", pointType, pointType, false, true, BalanceExecutionNormalLow.ID), new C676900Qa5("serial_3_2__start_camera_preview_to_view_set_surface", "camera_start_preview", "view_set_surface", pointType, pointType, false, true, BalanceExecutionNormalLow.ID), new C676900Qa5("serial_3_3__open_camera_to_first_frame", "open_camera", "camera_first_frame_end", pointType, pointType2, false, false, 224), new C676900Qa5("serial_3_4__new_ve_first_frame_to_old_first_frame", "first_frame_v2", "camera_first_frame_end", null, null, false, true, 184), new C676900Qa5("serial_4_1__do_frame_to_view_set_surface", "first_do_frame_end", "view_set_surface", pointType, pointType, false, true, BalanceExecutionNormalLow.ID), new C676900Qa5("serial_4_2__view_set_surface_to_ve_set_surface", "view_set_surface", "ve_set_surface", pointType, pointType, false, false, 224), new C676900Qa5("serial_4_3__ve_set_surface_to_camera_capture_frame_shown", "ve_set_surface", "camera_capture_first_frame_shown", pointType, pointType, false, true, BalanceExecutionNormalLow.ID), new C676900Qa5("serial_4_4__view_set_surface_to_camera_capture_frame_shown", "view_set_surface", "camera_capture_first_frame_shown", pointType, pointType, false, true, BalanceExecutionNormalLow.ID), new C676900Qa5("serial_4_5__click_next_to_ve_recorder_init", "click_next", "verecord_init_start", null, null, false, false, 248), new C676900Qa5("serial_5_1__ve_recorder_init_duration", "verecord_init_start", "verecord_init_end", null, null, false, false, 248), new C676900Qa5("serial_5_2__ve_recorder_init_to_gl_ready", "verecord_init_start", "verecord_gl_ready", null, null, false, false, 248), new C676900Qa5("serial_5_3__ve_recorder_init_to_init_short_context", "verecord_init_start", "verecord_init_short_video_context", null, null, false, false, 248), new C676900Qa5("serial_5_4__ve_recorder_init_short_context_to_init_end", "verecord_init_short_video_context", "verecord_init_end", null, null, false, false, 248), new C676900Qa5("serial_5_5__open_camera_to_ve_recorder_init", "open_camera", "verecord_init_start", pointType, null, false, true, 176), new C676900Qa5("serial_6_1__gl_ready_to_effect_init", "verecord_gl_ready", "verecord_effect_init_start", null, null, false, false, 248), new C676900Qa5("serial_6_2__effect_init_to_effect_finish", "verecord_effect_init_start", "verecord_effect_init_finish", null, null, false, false, 248), new C676900Qa5("serial_6_3__effect_finish_to_camera_capture_frame_shown", "verecord_effect_init_finish", "camera_capture_first_frame_shown", null, null, false, true, 184), new C676900Qa5("parallel__activity_create_scene_create", "activity_on_create", "activity_on_scene_create", null, null, false, false, 248), new C676900Qa5("parallel__record_scene_create", "record_scene_create_start", "record_scene_create_end", null, null, false, false, 248), new C676900Qa5("parallel__record_all_component_create", "record_all_component_create_start", "record_all_component_create_end", null, null, false, false, 248), new C676900Qa5("parallel__tool_bar_component_create", "tool_bar_component_create_start", "tool_bar_component_create_end", null, null, false, false, 248), new C676900Qa5("parallel__bottom_tab_component_create", "bottom_tab_component_create_start", "bottom_tab_component_create_end", null, null, false, false, 248)})), TuplesKt.to("creative_tools_pref_path_edit_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("all__ui_first_frame", "click_next", "first_do_frame_end", null, null, false, false, 248), new C676900Qa5("all__ve_first_frame", "click_next", "editor_first_frame_end", null, null, false, false, 248), new C676900Qa5("serial_1_1__import_prepare", "click_next", "start_activity", null, null, false, false, 248), new C676900Qa5("serial_1_2__record_page_pause", "start_activity", "activity_on_create", null, null, false, false, 248), new C676900Qa5("serial_1_3__activity_create", "activity_on_create", "activity_on_start", null, null, false, false, 248), new C676900Qa5("serial_1_4__activity_start", "activity_on_start", "activity_on_resume", null, null, false, false, 248), new C676900Qa5("serial_1_5__activity_resume", "activity_on_resume", "activity_resume_end", null, null, false, false, 248), new C676900Qa5("serial_1_6__first_do_frame", "activity_resume_end", "first_do_frame_end", null, null, false, false, 248), new C676900Qa5("serial_2_1__create_to_ve_editor_prepare", "activity_on_create", "ve_editor_prepare", null, null, false, false, 248), new C676900Qa5("serial_2_2__ve_editor_prepare_to_first_frame", "ve_editor_prepare", "editor_first_frame_end", null, null, false, false, 248)})), TuplesKt.to("creative_tools_pref_path_publish_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("all__ui_first_frame", "click_next", "first_do_frame_end", null, null, false, false, 248), new C676900Qa5("serial_1_1__publish_prepare", "click_next", "start_activity", null, null, false, false, 248), new C676900Qa5("serial_1_2__edit_page_pause", "start_activity", "activity_on_create", null, null, false, false, 248), new C676900Qa5("serial_1_3__activity_create", "activity_on_create", "activity_on_resume", null, null, false, false, 248), new C676900Qa5("serial_1_4__activity_resume", "activity_on_resume", "activity_resume_end", null, null, false, false, 248), new C676900Qa5("serial_1_5__first_do_frame", "activity_resume_end", "first_do_frame_end", null, null, false, false, 248)})), TuplesKt.to("creative_tools_pref_path_music_record_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("all__music_first_frame", "click_next", "apply_music_end", null, null, false, false, 248), new C676900Qa5("serial_1_1__record_prepare", "click_next", "start_activity", null, null, false, false, 248), new C676900Qa5("serial_1_2__detail_page_pause", "start_activity", "activity_on_create", null, null, false, false, 248), new C676900Qa5("serial_1_3__activity_create", "activity_on_create", "activity_on_start", null, null, false, false, 248), new C676900Qa5("serial_1_4__activity_start", "activity_on_start", "activity_on_resume", null, null, false, false, 248), new C676900Qa5("serial_1_5__activity_resume", "activity_on_resume", "activity_resume_end", null, null, false, false, 248), new C676900Qa5("serial_1_6__record_first_frame", "activity_resume_end", "first_do_frame_end", null, null, false, false, 248), new C676900Qa5("serial_1_7__load_other_component", "first_do_frame_end", "load_music_resource_start", null, null, false, false, 248), new C676900Qa5("serial_1_8__load_music_resource_and_apply", "load_music_resource_start", "apply_music_end", null, null, false, false, 248), new C676900Qa5("all_music_ui_loading", "music_entrance_show", "apply_music_end", pointType, pointType2, false, false, 224)})), TuplesKt.to("creative_tools_pref_path_effect_record_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("all__effect_first_frame", "click_next", "effect_first_frame_end", null, null, false, false, 248), new C676900Qa5("serial_1_1__record_prepare", "click_next", "start_activity", null, null, false, false, 248), new C676900Qa5("serial_1_2__detail_page_pause", "start_activity", "activity_on_create", null, null, false, false, 248), new C676900Qa5("serial_1_3__activity_create", "activity_on_create", "activity_on_start", null, null, false, false, 248), new C676900Qa5("serial_1_4__activity_start", "activity_on_start", "activity_on_resume", null, null, false, false, 248), new C676900Qa5("serial_1_5__activity_resume", "activity_on_resume", "activity_resume_end", null, null, false, false, 248), new C676900Qa5("serial_1_6__resume_to_first_do_frame", "activity_resume_end", "first_do_frame_end", null, null, false, false, 248), new C676900Qa5("serial_1_7__first_do_frame_to_load_effect_component", "first_do_frame_end", "load_effect_component_start", null, null, false, false, 248), new C676900Qa5("serial_1_8__load_effect_component", "load_effect_component_start", "load_effect_resource_start", null, null, false, false, 248), new C676900Qa5("serial_1_9__load_effect_resource", "load_effect_resource_start", "apply_effect_start", pointType2, pointType, false, false, 224), new C676900Qa5("serial_1_10__apply_effect", "apply_effect_start", "effect_first_frame_end", pointType, null, false, false, ReportExperiment.MASK_REPORT)})), TuplesKt.to("creative_tools_pref_path_beauty_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("all__beauty_first_time", "click_next", "beauty_first_frame_end", null, null, false, false, 248), new C676900Qa5("serial_1_1__record_prepare", "click_next", "start_activity", null, null, false, false, 248), new C676900Qa5("serial_1_2__feed_pause", "start_activity", "activity_on_create", null, null, false, false, 248), new C676900Qa5("serial_1_3__on_create_to_load_component", "activity_on_create", "load_beauty_component_start", null, null, false, false, 248), new C676900Qa5("serial_1_4__start_fetch_to_end_fetch_deal_data", "load_beauty_component_start", "fetch_beauty_data_ready", null, null, false, false, 248), new C676900Qa5("serial_1_5__end_fetch_deal_data_to_set_composer", "fetch_beauty_data_ready", "set_composer_nodes", pointType2, pointType, false, false, 224), new C676900Qa5("serial_1_6__set_composer_ve_duration", "set_composer_nodes", "beauty_first_frame_end", pointType, pointType2, false, false, 224), new C676900Qa5("serial_2_1__open_camera_to_set_composer", "open_camera", "set_composer_nodes", pointType, pointType, false, false, 224), new C676900Qa5("serial_2_2__camera_first_frame_to_set_composer", "camera_first_frame_end", "set_composer_nodes", pointType2, pointType, false, true, BalanceExecutionNormalLow.ID), new C676900Qa5("serial_2_3__camera_first_frame_to_beauty_first_frame", "camera_first_frame_end", "beauty_first_frame_end", null, null, false, false, 248), new C676900Qa5("serial_2_3_1__camera_first_frame_to_beauty_first_frame", "camera_first_frame_end", "beauty_first_frame_end", pointType, pointType, true, false, 192), new C676900Qa5("parallel__fetch_beauty_data_ep", "load_beauty_component_start", "fetch_beauty_data_end", pointType2, pointType, false, false, 224), new C676900Qa5("parallel__deal_beauty_data", "fetch_beauty_data_end", "fetch_beauty_data_ready", pointType, null, false, false, ReportExperiment.MASK_REPORT)})), TuplesKt.to("creative_tools_pref_path_album_icon_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("all__icon_show", "first_do_frame_end", "icon_show", null, null, true, false, 216), new C676900Qa5("parallel__create_to_do_frame", "activity_on_create", "first_do_frame_end", null, null, false, false, 248)})), TuplesKt.to("creative_tools_pref_path_effect_icon_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("all__icon_show", "first_do_frame_end", "icon_show", null, null, true, false, 216), new C676900Qa5("serial_1_1__go_record_to_request", "go_record", "start_request", null, pointType, false, false, 232), new C676900Qa5("serial_1_2__request", "start_request", "finish_request", pointType, pointType, false, false, 224), new C676900Qa5("serial_2_1__go_record_to_icon_wait_show", "go_record", "icon_wait_show", null, null, false, false, 248), new C676900Qa5("serial_2_2__icon_wait_show", "icon_wait_show", "icon_start_show", null, null, false, false, 248), new C676900Qa5("serial_2_3__icon_show", "icon_start_show", "icon_show", null, null, true, false, 216), new C676900Qa5("parallel__go_record_to_do_frame", "go_record", "first_do_frame_end", null, null, false, false, 248)})), TuplesKt.to("creative_tools_pref_path_album_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("all__album_first_frame", "album_first_frame_start", "album_first_frame_end", null, null, false, false, 248), new C676900Qa5("serial_1_1_camera_pause", "album_first_frame_start", "to_upload_activity", null, null, false, false, 248), new C676900Qa5("serial_1_2_start_album_page", "to_upload_activity", "scene_on_create", null, null, false, false, 248), new C676900Qa5("serial_1_3_album_scene_create", "scene_on_create", "scene_on_view_created", null, null, false, false, 248), new C676900Qa5("serial_1_4_album_scene_view_created", "scene_on_view_created", "scene_on_activity_created", null, null, false, false, 248), new C676900Qa5("serial_1_5_album_scene_activity_created", "scene_on_activity_created", "scene_on_start", null, null, false, false, 248), new C676900Qa5("serial_1_6_album_scene_start", "scene_on_start", "scene_on_resume", null, null, false, false, 248), new C676900Qa5("serial_1_7_album_scene_resume", "scene_on_resume", "scene_on_resume_end", null, null, false, false, 248), new C676900Qa5("serial_1_8_album_populate_fragment", "scene_on_resume", "album_fragment_on_create", null, pointType, false, false, 232), new C676900Qa5("serial_1_9_album_fragment_create", "album_fragment_on_create", "album_on_view_created", pointType, pointType, false, false, 224), new C676900Qa5("serial_1_10_album_fragment_view_created", "album_on_view_created", "album_on_activity_created", pointType, pointType, false, false, 224), new C676900Qa5("serial_1_11_album_fragment_activity_created", "album_on_activity_created", "album_on_activity_created_end", pointType, pointType, false, false, 224), new C676900Qa5("serial_1_12_album_refresh_data", "album_on_activity_created_end", "refresh_data_list", pointType, pointType, false, false, 224), new C676900Qa5("serial_1_13_album_adapter_bind_first", "refresh_data_list", "adapter_on_bind_first_complete", pointType, pointType, false, false, 224), new C676900Qa5("serial_1_14_album_adapter_all_bind", "adapter_on_bind_first_complete", "adapter_all_on_bind_complete", pointType, pointType, false, false, 224), new C676900Qa5("serial_1_15_album_adapter_load_all", "adapter_all_on_bind_complete", "album_first_frame_end", pointType, null, false, false, ReportExperiment.MASK_REPORT), new C676900Qa5("parallel__load_first_from_media", "load_data_start", "load_data_end", null, null, false, false, 248), new C676900Qa5("parallel__load_first_image", "adapter_on_bind_first_start", "album_first_image_load", pointType, pointType, false, false, 224)})), TuplesKt.to("creative_tools_pref_path_social_text_first_frame", CollectionsKt__CollectionsKt.listOf((Object[]) new C676900Qa5[]{new C676900Qa5("click_next_2_nav_edit", "click_next", "nav_edit", null, null, false, false, 248), new C676900Qa5("nav_edit_2_sticker_env_ready", "nav_edit", "sticker_env_ready", null, null, false, false, 248), new C676900Qa5("sticker_env_ready_2_keyboard_show", "sticker_env_ready", "keyboard_show", null, null, false, false, 248), new C676900Qa5("first_frame", "click_next", "keyboard_show", null, null, false, false, 248)})));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return TagTypeSearchInfo.ALL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$817(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$847(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return RecommendMusicModule.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$849(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$852(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$853(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$854(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$857(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS314S0000000_16(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C2268221DjV.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C676380QYf();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new InterfaceC1771610w5s() { // from class: X.0QiC
            @Override // X.InterfaceC1771610w5s
            public final MomentAlbumLauncher createMomentAlbumLauncher() {
                return new MomentAlbumLauncher();
            }

            @Override // X.InterfaceC1771610w5s
            public final void LIZ(int i, Function2 onMediaModelLoaded) {
                Intrinsics.checkNotNullParameter(onMediaModelLoaded, "onMediaModelLoaded");
                C2268221DjV.LIZ().LJJLIIIIJ().getAlbumPhotoMedia(i, 0, onMediaModelLoaded);
            }

            @Override // X.InterfaceC1771610w5s
            public final void LIZLLL(Fragment fragment, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(fragment, bundle, 1026);
            }

            @Override // X.InterfaceC1771610w5s
            public final Bundle LIZJ(Context context, boolean z) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(context, "context");
                C681840Qi3 c681840Qi3 = new C681840Qi3(15);
                c681840Qi3.LIZJ = "im_shoot";
                c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
                c681840Qi3.LJ(3);
                c681840Qi3.LJIIJ(z);
                c681840Qi3.LIZ.putBoolean("key_enable_choose_tab", false);
                String string = context.getResources().getString(R.string.__res_0x7f112e28);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c681840Qi3.LIZ.putString("key_item_top_title_content", string);
                String string2 = context.getResources().getString(R.string.__res_0x7f112e27);
                if (string2 != null) {
                    c681840Qi3.LIZ.putString("key_no_media_hint_text", string2);
                }
                return c681840Qi3.LIZLLL();
            }

            @Override // X.InterfaceC1771610w5s
            public final String saveToSystemAlbumFile(String str, String str2, boolean z) {
                if (z) {
                    return C1893040zFj.LJFF(16, str, str2, true, false, null);
                }
                return C1893040zFj.LJFF(17, str, str2, false, false, null);
            }

            @Override // X.InterfaceC1771610w5s
            public final Bundle LIZIZ(long j, Context context, boolean z, boolean z2) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(context, "context");
                C681840Qi3 c681840Qi3 = new C681840Qi3(15);
                c681840Qi3.LIZJ = "close_friends_moment";
                c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
                c681840Qi3.LJ(3);
                c681840Qi3.LJIIJ(z);
                int i = 0;
                if (j != -1) {
                    c681840Qi3.LIZ.putBoolean("key_enable_choose_tab", false);
                    String string = context.getResources().getString(R.string.__res_0x7f112e25);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    c681840Qi3.LIZ.putString("key_item_top_title_content", string);
                    String string2 = context.getResources().getString(R.string.__res_0x7f112e24);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    c681840Qi3.LJJIIZ(string2);
                    String string3 = context.getResources().getString(R.string.__res_0x7f112e23);
                    if (string3 != null) {
                        c681840Qi3.LIZ.putString("key_no_media_hint_text", string3);
                    }
                    AlbumTimeConstraint albumTimeConstraint = AlbumTimeConstraint.HOUR;
                    albumTimeConstraint.setValue((System.currentTimeMillis() - j) / 3600000.0f);
                    if (albumTimeConstraint.getValue() > 0.0f) {
                        c681840Qi3.LIZ.putSerializable("key_filter_by_time", albumTimeConstraint);
                    }
                }
                Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                if (z2) {
                    i = 25;
                }
                bundleLIZLLL.putInt("shoot_mode", i);
                return bundleLIZLLL;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("ck_beauty_keva_store");
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new AbstractC1380720lvP() { // from class: X.0lvT
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C676480QYp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new InterAlbumServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new CreativeAlbumServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new InterfaceC688640Qt1() { // from class: X.0Rb7
            @Override // X.InterfaceC688640Qt1
            public final Effect LJ() {
                return C703000Rb5.LIZLLL.LIZIZ;
            }

            @Override // X.InterfaceC688640Qt1
            public final void LIZ() {
                C703000Rb5 c703000Rb5 = C703000Rb5.LIZLLL;
                c703000Rb5.LIZIZ = null;
                c703000Rb5.LIZJ = -1;
                C0GU1 c0gu1 = c703000Rb5.LIZ;
                if (c0gu1 != null) {
                    c0gu1.destroy();
                }
                c703000Rb5.LIZ = null;
            }

            @Override // X.InterfaceC688640Qt1
            public final MutableLiveData LJFF() {
                C703000Rb5 c703000Rb5 = C703000Rb5.LIZLLL;
                final MutableLiveData mutableLiveData = new MutableLiveData();
                C413780G4f.LJI(C703000Rb5.LIZIZ(c703000Rb5), "livestreaming", false, "", 0, 0, 0, "0", false, true, false, new IFetchPanelInfoListener() { // from class: X.0Rb8
                    public final /* synthetic */ C703000Rb5 LIZIZ = C703000Rb5.LIZLLL;

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(PanelInfoModel panelInfoModel) {
                        PanelInfoModel panelInfoModel2 = panelInfoModel;
                        if (panelInfoModel2 != null && !Lists.isEmpty(panelInfoModel2.getCategoryList())) {
                            for (EffectCategoryModel effectCategoryModel : panelInfoModel2.getCategoryList()) {
                                this.LIZIZ.getClass();
                                if (effectCategoryModel != null && !TextUtils.isEmpty(effectCategoryModel.getExtra())) {
                                    try {
                                        if (new JSONObject(effectCategoryModel.getExtra()).optBoolean("icon_random", false)) {
                                            final C703000Rb5 c703000Rb52 = this.LIZIZ;
                                            String key = effectCategoryModel.getKey();
                                            final MutableLiveData<LiveDataWrapper<Pair<Boolean, Integer>>> mutableLiveData2 = mutableLiveData;
                                            c703000Rb52.getClass();
                                            if (!TextUtils.isEmpty(key) && mutableLiveData2 != null) {
                                                C703000Rb5.LIZIZ(c703000Rb52).LJIILJJIL("livestreaming", key, 10, 0, "0", new IFetchCategoryEffectListener() { // from class: X.0Rb2
                                                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                                                    public final void onFail(ExceptionResult exceptionResult) {
                                                        String msg;
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("fetchLiveEffectcategory onFail ");
                                                        if (exceptionResult != null) {
                                                            msg = exceptionResult.getMsg();
                                                        } else {
                                                            msg = null;
                                                        }
                                                        sb.append(msg);
                                                        StringBuilderCache.release(sb);
                                                        mutableLiveData2.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                                                    }

                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                                    public final void onSuccess(CategoryPageModel categoryPageModel) {
                                                        List<Effect> effects;
                                                        CategoryEffectModel categoryEffects;
                                                        CategoryPageModel categoryPageModel2 = categoryPageModel;
                                                        Effect effect = null;
                                                        if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null) {
                                                            effects = categoryEffects.getEffects();
                                                        } else {
                                                            effects = null;
                                                        }
                                                        if (Lists.isEmpty(effects)) {
                                                            mutableLiveData2.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                                                            return;
                                                        }
                                                        C703000Rb5 c703000Rb53 = c703000Rb52;
                                                        c703000Rb53.getClass();
                                                        boolean z = false;
                                                        if (!ListUtils.isEmpty(effects)) {
                                                            C841800WtT c841800WtT = new C841800WtT((int) (null == true ? 1 : 0));
                                                            Application applicationLIZIZ = C2268221DjV.LIZIZ();
                                                            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                                                            long zTLastInsertTime = ((VideoRecordPreferences) c841800WtT.LIZ(applicationLIZIZ, VideoRecordPreferences.class)).getZTLastInsertTime(0L);
                                                            if (zTLastInsertTime == 0 || !C682360Qit.LIZIZ(zTLastInsertTime)) {
                                                                Intrinsics.checkNotNull(effects);
                                                                Iterator<T> it = effects.iterator();
                                                                while (true) {
                                                                    if (!it.hasNext()) {
                                                                        break;
                                                                    }
                                                                    Effect effect2 = (Effect) it.next();
                                                                    if (!TextUtils.isEmpty(effect2.getExtra())) {
                                                                        try {
                                                                            if (new JSONObject(effect2.getExtra()).optBoolean("icon_insert", false)) {
                                                                                C841800WtT c841800WtT2 = new C841800WtT((int) (null == true ? 1 : 0));
                                                                                Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
                                                                                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ2, "getApplication(...)");
                                                                                ((VideoRecordPreferences) c841800WtT2.LIZ(applicationLIZIZ2, VideoRecordPreferences.class)).setZTLastInsertTime(System.currentTimeMillis());
                                                                                effect = effect2;
                                                                                break;
                                                                            }
                                                                            continue;
                                                                        } catch (Exception e) {
                                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.l.liv131", "for2insef", "java/lang/Exception", ProfileManager.VERSION);
                                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        c703000Rb53.LIZIZ = effect;
                                                        C703000Rb5 c703000Rb54 = c703000Rb52;
                                                        if (c703000Rb54.LIZIZ == null) {
                                                            Intrinsics.checkNotNull(effects);
                                                            c703000Rb54.LIZIZ = effects.get(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(effects), Random.Default));
                                                        }
                                                        C703000Rb5 c703000Rb55 = c703000Rb52;
                                                        c703000Rb55.LIZJ = 1;
                                                        if (c703000Rb55.LIZIZ != null) {
                                                            z = true;
                                                        }
                                                        mutableLiveData2.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.SUCCESS, new Pair(Boolean.valueOf(z), 1)));
                                                        C703000Rb5.LIZIZ(c703000Rb52).fetchEffect(c703000Rb52.LIZIZ, new IFetchEffectListener() { // from class: X.0Rb3
                                                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                                            public final void onFail(Effect effect3, ExceptionResult e2) {
                                                                Intrinsics.checkNotNullParameter(e2, "e");
                                                            }

                                                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                                            public final void onStart(Effect effect3) {
                                                            }

                                                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                                            public final /* bridge */ /* synthetic */ void onSuccess(Effect effect3) {
                                                            }
                                                        });
                                                    }
                                                });
                                                return;
                                            } else {
                                                new MutableLiveData().setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                                                return;
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.l.liv131", "isvaltab", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                }
                            }
                            return;
                        }
                        mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                    }
                });
                return mutableLiveData;
            }

            @Override // X.InterfaceC688640Qt1
            public final MutableLiveData LIZIZ(String str) {
                C703000Rb5 c703000Rb5 = C703000Rb5.LIZLLL;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(C703000Rb5.LIZJ(str))) {
                    return c703000Rb5.LIZ(C703000Rb5.LIZJ(str));
                }
                new MutableLiveData().setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                return new MutableLiveData();
            }

            @Override // X.InterfaceC688640Qt1
            public final MutableLiveData LIZJ(Effect effect) {
                C703000Rb5 c703000Rb5 = C703000Rb5.LIZLLL;
                String strOptString = null;
                if (effect == null) {
                    new MutableLiveData().setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                    return new MutableLiveData();
                }
                String extra = effect.getExtra();
                if (!TextUtils.isEmpty(extra)) {
                    try {
                        strOptString = new JSONObject(extra).optString("map_to_live_sticker_id");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.l.liv131", "gmalivefid", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (TextUtils.isEmpty(strOptString)) {
                    String resourceId = effect.getResourceId();
                    final MutableLiveData mutableLiveData = new MutableLiveData();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("panel", "livestreaming");
                    C703000Rb5.LIZIZ(c703000Rb5).LJJLIIIIJ(CollectionsKt__CollectionsKt.mutableListOf(resourceId), linkedHashMap, new IFetchEffectListByIdsListener() { // from class: X.0Rb6
                        public final /* synthetic */ C703000Rb5 LIZIZ = C703000Rb5.LIZLLL;

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectListResponse effectListResponse) {
                            List<Effect> data;
                            EffectListResponse effectListResponse2 = effectListResponse;
                            if (effectListResponse2 != null) {
                                data = effectListResponse2.getData();
                            } else {
                                data = null;
                            }
                            if (ListUtils.isEmpty(data)) {
                                mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                                return;
                            }
                            Intrinsics.checkNotNull(data);
                            boolean z = false;
                            if (data.get(0) == null) {
                                mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                                return;
                            }
                            this.LIZIZ.LIZIZ = data.get(0);
                            C703000Rb5 c703000Rb52 = this.LIZIZ;
                            c703000Rb52.LIZJ = 2;
                            if (c703000Rb52.LIZIZ != null) {
                                z = true;
                            }
                            mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.SUCCESS, new Pair(Boolean.valueOf(z), 2)));
                            C703000Rb5.LIZIZ(this.LIZIZ).fetchEffect(this.LIZIZ.LIZIZ, new IFetchEffectListener() { // from class: X.0RbA
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                public final void onFail(Effect effect2, ExceptionResult e2) {
                                    Intrinsics.checkNotNullParameter(e2, "e");
                                }

                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                public final void onStart(Effect effect2) {
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final /* bridge */ /* synthetic */ void onSuccess(Effect effect2) {
                                }
                            });
                        }
                    });
                    return mutableLiveData;
                }
                return c703000Rb5.LIZ(strOptString);
            }

            @Override // X.InterfaceC688640Qt1
            public final boolean LIZLLL(boolean z, boolean z2) {
                if (z2 && !z) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new CreativeMvTemplateServiceBaseImpl() { // from class: X.0Rk9
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new CreativeRecordServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new CreativeScanServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new FlowControlServiceManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new FilterComponentService() { // from class: X.0RM7
            public final C0RM6 LJIIIIZZ = C0RM6.a;

            @Override // com.ss.android.ugc.aweme.filter.services.impl.FilterComponentService, X.C0RIT
            public final Supplier<String> LIZIZ() {
                return this.LJIIIIZZ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0R0Z() { // from class: X.0R3g
            @Override // X.C0R0Z
            public final void LIZ(FragmentActivity fragmentActivity, ShortVideoContext shortVideoContext, LifecycleOwner lifecycleOwner, String creationId, IMediaController mediaController, Function2 callback) {
                int i;
                int i2;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Intrinsics.checkNotNullParameter(mediaController, "mediaController");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C0R84 c0r84 = new C0R84(fragmentActivity, lifecycleOwner, creationId, mediaController, null, null);
                if ((shortVideoContext instanceof ShortVideoContext) && shortVideoContext != null) {
                    c0r84.j = shortVideoContext;
                }
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                ((C0KYC) c0r84.LIZIZ()).LIZIZ = compressFormat;
                String strLIZIZ = ((C0KYC) c0r84.LIZIZ()).LIZIZ();
                ShortVideoContext shortVideoContext2 = c0r84.j;
                if (shortVideoContext2 != null) {
                    i = shortVideoContext2.N6;
                } else {
                    i = -1;
                }
                int iLIZ = TakePhotoSize.LIZ();
                if (PhotoMvEnable1080p.LIZ()) {
                    i2 = 1920;
                } else {
                    i2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
                }
                mediaController.LJJIJLIJ(strLIZIZ, iLIZ, i2, false, compressFormat, new AObjectS59S1100000_16(callback, strLIZIZ, 6), false, i);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new InterfaceC748180TGj() { // from class: X.0RFi
            @Override // X.InterfaceC748180TGj
            public final boolean LIZJ() {
                if (RememberLastPublishTabConfig.LIZ().LIZ() && RememberLastPublishTabConfig.LIZ().LIZJ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC748180TGj
            public final boolean LIZ(String str) {
                return C696970RFk.LIZ(str);
            }

            @Override // X.InterfaceC748180TGj
            public final boolean LIZLLL(String str) {
                return C696970RFk.LIZIZ(str);
            }

            @Override // X.InterfaceC748180TGj
            public final void LIZIZ(String tab) {
                if (tab != null && tab.length() != 0) {
                    Keva keva = C697030RFq.LIZ;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    C697030RFq.LIZ.storeString("last_publish_tab", tab);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0RE8();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("record_permission_mode", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C694510R5y();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C705740RfV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0RW8();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ConfigServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new IAVMusicService() { // from class: X.0Rby
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVMusicService
            public final void preDownloadMusic(FragmentActivity activity, String creationId, int i) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                C2268221DjV.LIZ().LJLJL().LIZJ().LJII(activity, activity, null, creationId, i);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new IAVUtilsService() { // from class: X.0QlL
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService
            public final boolean validSDWritableWithLogger(String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                return C704080Rcp.LIZ(from);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService
            public final Dialog createCreativeProgressDialog(Activity context, int i, String str) {
                Intrinsics.checkNotNullParameter(context, "context");
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                c1883160yzn.LIZJ = str;
                c1883160yzn.LJIIIIZZ = R.drawable.__res_0x7f084905;
                return CreativeStyleProgressFactory.LIZ(context, i, creativeStyleProgressBuilder).LIZ();
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService
            public final boolean showToast(Activity context, int i, long j, long j2) {
                Intrinsics.checkNotNullParameter(context, "context");
                CreativeStyleToastFactory creativeStyleToastFactory = CreativeStyleToastFactory.LIZ;
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = context.getString(i);
                InterfaceC683340QkT interfaceC683340QkTLIZ = CreativeStyleToastFactory.LIZ(context, c677850Qbc);
                if (System.currentTimeMillis() - j >= j2) {
                    interfaceC683340QkTLIZ.show();
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService
            public final Dialog showCreativeDialog(Activity context, int i, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2) {
                Intrinsics.checkNotNullParameter(context, "context");
                C1DRD c1drd = new C1DRD();
                C2260271DSc c2260271DSc = c1drd.LIZ;
                c2260271DSc.LJIILL = true;
                c2260271DSc.LIZIZ = str;
                c2260271DSc.LIZ = str2;
                c1drd.LIZIZ(str3, onClickListener);
                c1drd.LIZ(str4, onClickListener2);
                InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(context, i, c1drd);
                interfaceC428000GjbLIZ.show();
                return interfaceC428000GjbLIZ.LIZIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MvThemeServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ILegacyEffectSDKService() { // from class: X.0RZl
            @Override // com.ss.android.ugc.aweme.services.external.legacy.ILegacyEffectSDKService
            public final IGeneralParam generalParam() {
                return new IGeneralParam() { // from class: X.0IPa
                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IGeneralParam
                    public final void setNetWorkInfoCallback() {
                        GeneralParam.setNetWorkInfoCallback(new GeneralParam.GetNetWorkInfo() { // from class: X.0Kos
                            @Override // com.bef.effectsdk.GeneralParam.GetNetWorkInfo
                            public final int checkUrl(String str) {
                                int iCheckUrlValid = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().effectService().checkUrlValid(str);
                                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NetworkManager check: ");
                                sb.append(iCheckUrlValid);
                                ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
                                if (str != null) {
                                    C533450KpI.LIZ(null, str, "3", iCheckUrlValid);
                                }
                                return iCheckUrlValid;
                            }

                            @Override // com.bef.effectsdk.GeneralParam.GetNetWorkInfo
                            public final HashMap<String, String> getHeader(String str) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (C432050Gq8.LIZJ(str)) {
                                    linkedHashMap.put("X-App-Id", String.valueOf(DeviceRegisterManager.getAppId()));
                                    linkedHashMap.put("X-Device-Id", DeviceRegisterManager.getDeviceId());
                                    linkedHashMap.put("X-Tt-Token", String.valueOf(C2268221DjV.LIZ().getAccountService().getUserTTToken()));
                                    linkedHashMap.put("Sdk-Version", String.valueOf(C2268221DjV.LIZ().getAccountService().getSDKVersion()));
                                    linkedHashMap.put("Passport-Sdk-Version", ProfileManager.VERSION);
                                }
                                return linkedHashMap;
                            }

                            @Override // com.bef.effectsdk.GeneralParam.GetNetWorkInfo
                            public final HashMap<String, String> getParam(String str) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (C432050Gq8.LIZJ(str)) {
                                    Uri uri = Uri.parse(str);
                                    String path = uri.getPath();
                                    String str2 = "";
                                    if (path == null) {
                                        path = "";
                                    }
                                    String host = uri.getHost();
                                    if (host == null) {
                                        host = "";
                                    }
                                    NetworkCommonParams.loadTo$default(linkedHashMap, path, host, true, null, null, 48, null);
                                    String path2 = uri.getPath();
                                    if (path2 == null) {
                                        path2 = "";
                                    }
                                    linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path2);
                                    String host2 = uri.getHost();
                                    if (host2 != null) {
                                        str2 = host2;
                                    }
                                    linkedHashMap.put("host", str2);
                                }
                                return linkedHashMap;
                            }
                        });
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IGeneralParam
                    public final String getParamByKey(String str) {
                        return GeneralParam.getParamByKey(str);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IGeneralParam
                    public final void setParams(HashMap<String, String> params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        GeneralParam.setParams(params);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IGeneralParam
                    public final void setParamWithKey(String str, String str2) {
                        GeneralParam.setParamWithKey(str, str2);
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.services.external.legacy.ILegacyEffectSDKService
            public final IMessageCenter messageCenter() {
                return new IMessageCenter() { // from class: X.1H0O
                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter
                    public final void destroy() {
                        MessageCenter.destroy();
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter
                    public final void init() {
                        MessageCenter.init();
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter
                    public final void addListener(IMessageCenter.Listener listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        MessageCenter.addListener(new C1H0P(listener));
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter
                    public final void removeListener(IMessageCenter.Listener listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        MessageCenter.removeListener(new C1H0P(listener));
                    }
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ILegacyMainService() { // from class: X.0RZm
            @Override // com.ss.android.ugc.aweme.services.external.legacy.ILegacyMainService
            public final IAvatarDecoHintManager provideAvatarDecoHintManager() {
                return new IAvatarDecoHintManager() { // from class: X.0RZo
                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAvatarDecoHintManager
                    public final void reset() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAvatarDecoHintManager
                    public final void setAvatarAchieved(boolean z) {
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAvatarDecoHintManager
                    public final void updateAwemeId(String str) {
                    }
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ILegacyPublishService() { // from class: X.1Cy7
            @Override // com.ss.android.ugc.aweme.services.external.legacy.ILegacyPublishService
            public final IPublishCommonDialogFragment createPublishCommonDialogFragment() {
                return new PublishCommonDialogFragment();
            }

            @Override // com.ss.android.ugc.aweme.services.external.legacy.ILegacyPublishService
            public final IPublishDialogFragment createPublishDialogFragment(Integer num) {
                if (num != null && num.intValue() > 0) {
                    return new PublishDialogFragmentV2(num.intValue());
                }
                return new PublishDialogFragmentV2();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ILegacyRouterService() { // from class: X.0l1k
            @Override // com.ss.android.ugc.aweme.services.external.legacy.ILegacyRouterService
            public final IAVRouterIntentParser provideRouterIntentParser() {
                return AVRouterIntentParse.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.external.legacy.ILegacyRouterService
            public final IAVRouterIntentParser provideScanRouterIntentParser() {
                return new IAVRouterIntentParser() { // from class: X.0l1e
                    public static IAVRouterIntentParser.Callback LIZIZ;

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
                    public final void directFromPushIntent(Activity activity, Uri uri, boolean z) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
                    public final void parserToDraftBox(Context context, Uri routeUri) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
                    public final void parserToEdit(Context context, RouteIntent routeIntent) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
                    public final void parserTo(Context context, Uri routeUri) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
                        parserTo(context, routeUri, false);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
                    public final void parserTo(Context context, Uri routeUri, Intent intent) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
                        LIZ(false, context, intent, routeUri);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
                    public final void liveCallBack(Integer num, String str, String str2) {
                        int iIntValue;
                        IAVRouterIntentParser.Callback callback = LIZIZ;
                        if (callback != null) {
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            if (str == null) {
                                str = "";
                            }
                            if (str2 == null) {
                                str2 = "";
                            }
                            callback.response(iIntValue, str, str2);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
                    public final void parserTo(Context context, Uri routeUri, boolean z) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
                        LIZ(z, context, null, routeUri);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
                    public final void handlePublishVideoIntent(Context context, Intent intent, IAVRouterIntentParser.Callback callback) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        LIZIZ = callback;
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//publish_video");
                        smartRouteBuildRoute.withParam("jump_type", JumpType.LOCAL_VIDEO);
                        smartRouteBuildRoute.withParam(intent.getExtras());
                        smartRouteBuildRoute.open();
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
                    public final void handlePublishVideoRouteUri(Context context, Uri routeUri, JumpType type) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
                        Intrinsics.checkNotNullParameter(type, "type");
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//publish_video");
                        smartRouteBuildRoute.withParam("route_uri", routeUri.toString());
                        smartRouteBuildRoute.withParam("jump_type", type);
                        smartRouteBuildRoute.open();
                        if (context instanceof Activity) {
                            ((Activity) context).overridePendingTransition(0, 0);
                        }
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    public final void LIZ(boolean z, Context context, Intent intent, Uri uri) {
                        boolean z2;
                        boolean z3;
                        boolean z4;
                        boolean z5;
                        String stringExtra;
                        String queryParameter;
                        String queryParameter2;
                        String strDecode;
                        String queryParameter3;
                        String queryParameter4;
                        boolean z6;
                        String queryParameter5;
                        String queryParameter6;
                        String queryParameter7;
                        String queryParameter8;
                        String queryParameter9;
                        String className;
                        final Context context2 = context;
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("context=");
                        sb.append(context2.getClass().getName());
                        C1G59.LIZLLL(c530450KkS, "ScanRouterIntentParse parserTo", StringBuilderCache.release(sb));
                        boolean zIsAppHot = AppMonitor.INSTANCE.isAppHot();
                        Intent intentBuildIntent = SmartRouter.buildRoute(context2, "aweme://deeplink/handler").buildIntent();
                        ComponentName component = null;
                        if (intentBuildIntent != null) {
                            component = intentBuildIntent.getComponent();
                        }
                        if (component != null && (className = component.getClassName()) != null && className.equals(context2.getClass().getName())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int length = ActivityStack.getStartedActivitys().length;
                        if (zIsAppHot || (!z2 && length > 0)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2 && component != null) {
                            Activity[] activityStack = ActivityStack.getActivityStack();
                            int length2 = activityStack.length - 1;
                            if (length2 >= 0) {
                                while (true) {
                                    int i = length2 - 1;
                                    Activity activity = activityStack[length2];
                                    if (activity != null && !Intrinsics.areEqual(activity.getClass().getCanonicalName(), component.getClassName()) && !activity.isDestroyed() && !activity.isFinishing()) {
                                        context2 = activity;
                                        break;
                                    } else if (i < 0) {
                                        break;
                                    } else {
                                        length2 = i;
                                    }
                                }
                            }
                        }
                        final RecordConfig.Builder builder = new RecordConfig.Builder();
                        String queryParameter10 = uri.getQueryParameter("from");
                        if (queryParameter10 != null && queryParameter10.length() != 0) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            queryParameter10 = "schema";
                        }
                        if (!TextUtils.isEmpty(uri.getQueryParameter("enter_from"))) {
                            queryParameter10 = uri.getQueryParameter("enter_from");
                        }
                        if (!TextUtils.isEmpty(uri.getQueryParameter("shoot_way"))) {
                            queryParameter10 = uri.getQueryParameter("shoot_way");
                        }
                        builder.shootWay(queryParameter10);
                        String queryParameter11 = uri.getQueryParameter("uid");
                        String queryParameter12 = uri.getQueryParameter("nickname");
                        if (queryParameter11 != null && queryParameter11.length() != 0 && queryParameter12 != null && queryParameter12.length() != 0) {
                            builder.mentionUser(queryParameter11, queryParameter12);
                        }
                        if (C0RZI.LIZ()) {
                            builder.recreateRecordPage(true);
                        }
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        CreationParamsConfig creationParamsConfig = new CreationParamsConfig();
                        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (!z5) {
                            for (String str : queryParameterNames) {
                                if (str != null) {
                                    switch (str.hashCode()) {
                                        case -2116416774:
                                            if (str.equals("track_params")) {
                                                builder.trackingParams(uri.getQueryParameter("track_params"));
                                                break;
                                            } else {
                                                break;
                                            }
                                        case -1166205093:
                                            if (str.equals("lynx_debug_url")) {
                                                builder.lynxDebugUrl(uri.getQueryParameter("lynx_debug_url"));
                                                break;
                                            } else {
                                                break;
                                            }
                                        case -1137465135:
                                            if (!str.equals("shoot_enter_from") || (queryParameter9 = uri.getQueryParameter("shoot_enter_from")) == null) {
                                                break;
                                            } else {
                                                builder.shootEnterFrom(queryParameter9);
                                                break;
                                            }
                                            break;
                                        case -818786127:
                                            if (!str.equals("enter_from") || (queryParameter8 = uri.getQueryParameter("enter_from")) == null) {
                                                break;
                                            } else {
                                                builder.enterFrom(queryParameter8);
                                                break;
                                            }
                                            break;
                                        case -818413692:
                                            if (!str.equals("enter_scan") || (queryParameter7 = uri.getQueryParameter("enter_scan")) == null || (!StringsKt__StringsJVMKt.equals("true", queryParameter7, true) && !Intrinsics.areEqual(ProfileManager.VERSION, queryParameter7))) {
                                                break;
                                            } else {
                                                AVPerformance.a.start("shoot_scan_page_boot", "schemaBegin");
                                                if (C0RZI.LIZ()) {
                                                    builder.recreateRecordPage(true);
                                                }
                                                builder.cameraFacing(0);
                                                String queryParameter13 = uri.getQueryParameter("enter_scan_from");
                                                if (queryParameter13 == null) {
                                                    queryParameter13 = "";
                                                }
                                                String queryParameter14 = uri.getQueryParameter("enter_from");
                                                if (queryParameter14 == null) {
                                                    queryParameter14 = uri.getQueryParameter("enter_scan_from");
                                                }
                                                builder.shootScanConfig(new ShootScanConfig(true, queryParameter13, queryParameter14, C432050Gq8.LIZ(uri, "enable_object", true), C432050Gq8.LIZ(uri, "enable_ar_image", true), C432050Gq8.LIZ(uri, "enable_publish", true), C432050Gq8.LIZ(uri, "enable_album", true), C432050Gq8.LIZ(uri, "enable_back_main", true), C432050Gq8.LIZ(uri, "disable_scan_auto_jump", false), uri.getQueryParameter("perception_scan_id"), uri.getQueryParameter("scan_buzi_extra"), uri.getQueryParameter("landing_tab"), C432050Gq8.LIZ(uri, "avoid_login", false)));
                                                builder.contentType("reality");
                                                break;
                                            }
                                        case -685906904:
                                            if (!str.equals("enter_method") || (queryParameter6 = uri.getQueryParameter("enter_method")) == null) {
                                                break;
                                            } else {
                                                builder.enterMethod(queryParameter6);
                                                break;
                                            }
                                        case 114581:
                                            if (!str.equals("tab") || (queryParameter5 = uri.getQueryParameter("tab")) == null || queryParameter5.hashCode() != 3322092 || !queryParameter5.equals("live")) {
                                                break;
                                            } else {
                                                builder.defaultTab(2);
                                                break;
                                            }
                                        case 176397815:
                                            if (str.equals("activity_mob_json")) {
                                                builder.activityMobContent(uri.getQueryParameter("activity_mob_json"));
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 747541373:
                                            if (str.equals("extra_info")) {
                                                builder.extraInfo(uri.getQueryParameter("extra_info"));
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 756558544:
                                            if (!str.equals("enter_record_from_other_platform") || (queryParameter4 = uri.getQueryParameter("enter_record_from_other_platform")) == null) {
                                                break;
                                            } else {
                                                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter4);
                                                if (intOrNull != null && intOrNull.intValue() == 1) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                builder.fromOtherPlatform(z6);
                                                break;
                                            }
                                            break;
                                        case 916737767:
                                            if (!str.equals("activity_extra_json") || (queryParameter3 = uri.getQueryParameter("activity_extra_json")) == null) {
                                                break;
                                            } else {
                                                builder.activityExtraJsonContent(queryParameter3);
                                                break;
                                            }
                                        case 1046359873:
                                            if (str.equals("commerce_data_in_tools_line")) {
                                                if (Intrinsics.areEqual(uri.getQueryParameter("decode"), "0")) {
                                                    strDecode = uri.getQueryParameter(str);
                                                } else {
                                                    strDecode = URLDecoder.decode(uri.getQueryParameter(str));
                                                }
                                                builder.commerceModel(C2268221DjV.LIZ().getCommerceService().getCommerceModelFromSchema(strDecode));
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1364878333:
                                            if (!str.equals("search_params") || (queryParameter2 = uri.getQueryParameter("search_params")) == null) {
                                                break;
                                            } else {
                                                builder.searchParams(queryParameter2);
                                                break;
                                            }
                                            break;
                                        case 1405093848:
                                            if (str.equals("show_effect_panel")) {
                                                builder.showEffectPanel(uri.getBooleanQueryParameter("show_effect_panel", false));
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1482657263:
                                            if (!str.equals("activity_task_token") || (queryParameter = uri.getQueryParameter("activity_task_token")) == null) {
                                                break;
                                            } else {
                                                builder.activityTaskToken(queryParameter);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }
                            builder.creationParamsConfig(creationParamsConfig);
                        }
                        if (TextUtils.equals("retarget", uri.getQueryParameter("gd_label"))) {
                            CreativeMonitorExperiment.LJII("shoot", new ALambdaS67S1000000_16("retarget", 14));
                        }
                        String queryParameter15 = uri.getQueryParameter("dylite_open_album");
                        if (queryParameter15 != null) {
                            builder.dyliteOpenAlbum(queryParameter15);
                        }
                        String queryParameter16 = uri.getQueryParameter("red_packet_coupon_id");
                        if (queryParameter16 != null) {
                            builder.rpCouponId(queryParameter16);
                        }
                        builder.isFromSchema(true);
                        if (intent != null && (stringExtra = intent.getStringExtra("enter_from")) != null && stringExtra.length() > 0) {
                            builder.enterFrom(stringExtra);
                        }
                        builder.permissionActivityRequired(false);
                        RecordConfig recordConfigConfig = builder.config();
                        ComposerMobUtilKt.LIZLLL(new C542960LBb(recordConfigConfig.getCreationId(), recordConfigConfig.getShootway(), recordConfigConfig.getType()));
                        if (z3) {
                            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                                if (AccountProxyService.userService().isLogin()) {
                                    CreativeStyleToastFactory.LIZJ(context2, context2.getString(R.string.__res_0x7f1188ca));
                                    return;
                                }
                                C0VSS c0vss = new C0VSS();
                                c0vss.LIZ.putString("login_title", context2.getString(R.string.__res_0x7f1181fe));
                                AccountProxyService.showLogin(context2, "schema", "schema", c0vss.LIZ);
                                return;
                            }
                            ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncServiceWithActivity(context2, "route", new IExternalService.ServiceLoadCallback() { // from class: X.0l1g
                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onDismiss() {
                                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                                }

                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onFailed() {
                                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                                    try {
                                        Context context3 = context2;
                                        if (context3 instanceof Activity) {
                                            ((Activity) context3).finish();
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.ScanRouterIntentParse$startRecordActivity$1", "ofai", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onOK() {
                                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                                    try {
                                        Context context3 = context2;
                                        if (context3 instanceof Activity) {
                                            ((Activity) context3).finish();
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.ScanRouterIntentParse$startRecordActivity$1", "onOK", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onLoad(AsyncAVService service, long j) {
                                    Intrinsics.checkNotNullParameter(service, "service");
                                    service.uiService().scanService().startScan(context2, builder.build());
                                }
                            });
                            return;
                        }
                        Intent intent2 = new Intent();
                        int flags = intent2.getFlags();
                        C1346190l1i.LIZ(flags, context2, intent2);
                        intent2.setFlags(flags);
                        new Bundle();
                        builder.creationId(UUID.randomUUID().toString());
                        intent2.putExtra("EXTRA_AV_RECORD_CONFIG", builder.build());
                        intent2.putExtras(intent2.putExtra("enter_record_from_other_platform", true));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent2);
                    }
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C689190Qtu.LIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C689200Qtv.LIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return QrCodeScanImpl.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new HaveReadItemFragment(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new LiveNoticeStickerController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C704310RdC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("live_photo_duration");
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ila_repo_album_existed", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("ila_repo_sdk_presetup");
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("filter_auto_use_last");
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ConfigServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new IQrCodeService() { // from class: X.0RN8
            @Override // com.ss.android.ugc.aweme.services.external.IQrCodeService
            public final String scanPicture(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                C2317371Fga.LJII();
                VEBachQRCodeParam.Builder builder = new VEBachQRCodeParam.Builder();
                builder.setScanMode(VEBachQRCodeParam.VE_SCAN_MODE.PICTURE);
                builder.LIZ.LIZ = path;
                builder.setCodeType(3);
                boolean zIsOpen = SearchMultiQRCodeExp.INSTANCE.isOpen();
                VEBachQRCodeParam vEBachQRCodeParam = builder.LIZ;
                vEBachQRCodeParam.LJIILIIL = zIsOpen;
                vEBachQRCodeParam.LJIIIIZZ = true;
                if (SearchVisionSmallQrcodeDetectExp.LIZ() && LIZ(CollectionsKt__CollectionsJVMKt.listOf("enigma_detect"))) {
                    builder.LIZ.LJIJ = "enigma_detect";
                }
                VEBachQRCodeResult vEBachQRCodeResultScanPicture = VEUtils.scanPicture(builder.build());
                if (vEBachQRCodeResultScanPicture != null) {
                    return vEBachQRCodeResultScanPicture.getResult();
                }
                return null;
            }

            public static boolean LIZ(List modelsName) throws JSONException {
                Intrinsics.checkNotNullParameter(modelsName, "modelsName");
                DownloadableModelSupport downloadableModelSupport = DownloadableModelSupport.getInstance();
                EffectManager effectManager = EffectPlatformExtension.LIZIZ(C765500Tth.LIZIZ(), true, null).getEffectManager();
                Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                effect.setName("stub.ScanParams");
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator it = modelsName.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("models", jSONArray);
                effect.setModelNames(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return downloadableModelSupport.areRequirementsReady(effectManager, effect);
            }

            @Override // com.ss.android.ugc.aweme.services.external.IQrCodeService
            public final List<String> scanPicture(String path, boolean z, boolean z2) {
                String result;
                Intrinsics.checkNotNullParameter(path, "path");
                C2317371Fga.LJII();
                VEBachQRCodeParam.Builder builder = new VEBachQRCodeParam.Builder();
                builder.setScanMode(VEBachQRCodeParam.VE_SCAN_MODE.PICTURE);
                builder.LIZ.LIZ = path;
                builder.setCodeType(3);
                VEBachQRCodeParam vEBachQRCodeParam = builder.LIZ;
                vEBachQRCodeParam.LJIILIIL = z;
                vEBachQRCodeParam.LJIIIIZZ = true;
                if (z2 && SearchVisionSmallQrcodeDetectExp.LIZ() && LIZ(CollectionsKt__CollectionsJVMKt.listOf("enigma_detect"))) {
                    builder.LIZ.LJIJ = "enigma_detect";
                }
                VEBachQRCodeParam vEBachQRCodeParamBuild = builder.build();
                if (z) {
                    if (!(vEBachQRCodeParamBuild instanceof VEBachAlgorithmParam)) {
                        vEBachQRCodeParamBuild = null;
                    }
                    List<VEScanResult> listScanPicture = VEUtils.scanPicture((VEBachAlgorithmParam) vEBachQRCodeParamBuild);
                    if (listScanPicture == null) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listScanPicture) {
                        VEScanResult vEScanResult = (VEScanResult) obj;
                        if ((vEScanResult instanceof VEBachQRCodeResult) && ((VEBachQRCodeResult) vEScanResult).getResult() != null) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        VEScanResult vEScanResult2 = (VEScanResult) it.next();
                        Intrinsics.checkNotNull(vEScanResult2, "null cannot be cast to non-null type com.ss.android.vesdk.algorithm.VEBachQRCodeResult");
                        arrayList2.add(((VEBachQRCodeResult) vEScanResult2).getResult());
                    }
                    return arrayList2;
                }
                VEBachQRCodeResult vEBachQRCodeResultScanPicture = VEUtils.scanPicture(vEBachQRCodeParamBuild);
                if (vEBachQRCodeResultScanPicture == null || (result = vEBachQRCodeResultScanPicture.getResult()) == null) {
                    return null;
                }
                return CollectionsKt__CollectionsJVMKt.listOf(result);
            }

            @Override // com.ss.android.ugc.aweme.services.external.IQrCodeService
            public final List<String> scanPicture(Bitmap bitmap, boolean z, boolean z2, boolean z3) {
                VEBachQRCodeParam.VE_SCAN_MODE ve_scan_mode;
                boolean z4;
                String result;
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                C2317371Fga.LJII();
                VEBachQRCodeParam.Builder builder = new VEBachQRCodeParam.Builder();
                builder.setCodeType(3);
                if (z3) {
                    ve_scan_mode = VEBachQRCodeParam.VE_SCAN_MODE.PICTURE;
                } else {
                    ve_scan_mode = VEBachQRCodeParam.VE_SCAN_MODE.CAMERA;
                }
                builder.setScanMode(ve_scan_mode);
                builder.LIZ.bitmap = bitmap;
                if (SearchMultiQRCodeExp.INSTANCE.isOpen() && z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                builder.LIZ.LJIILIIL = z4;
                if (z2 && SearchVisionSmallQrcodeDetectExp.LIZ() && LIZ(CollectionsKt__CollectionsJVMKt.listOf("enigma_detect"))) {
                    builder.LIZ.LJIJ = "enigma_detect";
                }
                builder.LIZ.LJIIIIZZ = true;
                VEBachQRCodeParam vEBachQRCodeParamBuild = builder.build();
                if (z) {
                    if (!(vEBachQRCodeParamBuild instanceof VEBachAlgorithmParam)) {
                        vEBachQRCodeParamBuild = null;
                    }
                    List<VEScanResult> listScanPicture = VEUtils.scanPicture((VEBachAlgorithmParam) vEBachQRCodeParamBuild);
                    if (listScanPicture == null) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listScanPicture) {
                        VEScanResult vEScanResult = (VEScanResult) obj;
                        if ((vEScanResult instanceof VEBachQRCodeResult) && ((VEBachQRCodeResult) vEScanResult).getResult() != null) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        VEScanResult vEScanResult2 = (VEScanResult) it.next();
                        Intrinsics.checkNotNull(vEScanResult2, "null cannot be cast to non-null type com.ss.android.vesdk.algorithm.VEBachQRCodeResult");
                        arrayList2.add(((VEBachQRCodeResult) vEScanResult2).getResult());
                    }
                    return arrayList2;
                }
                VEBachQRCodeResult vEBachQRCodeResultScanPicture = VEUtils.scanPicture(vEBachQRCodeParamBuild);
                if (vEBachQRCodeResultScanPicture == null || (result = vEBachQRCodeResultScanPicture.getResult()) == null) {
                    return null;
                }
                return CollectionsKt__CollectionsJVMKt.listOf(result);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ScanExtServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0R9J() { // from class: X.0R9H
            /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00ec  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00fd  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x010a  */
            @Override // X.AbstractC753930Tb2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C0T42 r13, X.C0R93 r14) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 353
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0R9H.LIZJ(X.0T42, X.0R93):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0R9J() { // from class: X.0R9G
            /* JADX WARN: Removed duplicated region for block: B:57:0x0133  */
            /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
            @Override // X.AbstractC753930Tb2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C0T42 r14, X.C0R93 r15) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 371
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0R9G.LIZJ(X.0T42, X.0R93):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new FilterSwitcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C1I4U(new Executor() { // from class: com.ss.android.ugc.aweme.photo.jump.PhotoJumper$mainExecutor$2$1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C620802Nn.LIZ(new ALambdaS847S0100000_16(runnable, 384));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C707630RiY();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C707630RiY();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C707630RiY();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C707630RiY();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C707630RiY();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C707630RiY();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C689270Qu2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new AwemeRecordPageFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new SolidRecordPageFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C689270Qu2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new CreativeRecordEffectServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new CreativeRecordMusicServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new Object() { // from class: X.0Qgh
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new AIGCPhotoPreviewScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("record_hd_photo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C683250QkK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0RT1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new InterfaceC696140RCf() { // from class: X.0RCh
            @Override // X.InterfaceC696140RCf
            public final boolean intercept() {
                return true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C676690QZk(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C676610QZc(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("following_window_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_creation_album_legal_hint", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("record_permission_mode");
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return PublishSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return PublishSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C695510R9u.LIZ("firstFrame, delay 200ms");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C695510R9u.LIZ("firstExpandFrame, delay 200ms");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C695510R9u.LIZ("firstShrinkFrame, delay 200ms");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C1I4U(new Executor() { // from class: com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.VideoJumper$mainExecutor$2$1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C620802Nn.LIZ(new ALambdaS847S0100000_16(runnable, 573));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0RLU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0RLU.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0RLU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0RLU.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0QUK.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0RLU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("record_permission_mode");
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0RLU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0RLU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C684220Qlt(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0RLU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C0RLU.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C683250QkK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C684000QlX(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new Object() { // from class: X.0Qla
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C684100Qlh(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new OrientationManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new Object() { // from class: X.0RLd
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C684300Qm1(false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_scan_sample_guide", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C431090Goa(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C687130Qqa(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("compliance_dialog_confirmed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C687030QqQ(null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        return AsyncAIEffectUtils.LIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C431090Goa(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(C0RR2.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(R.layout.__res_0x7f0d2e9a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("AuthorityDataCenter");
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ConcurrentLinkedDeque();
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("EffectIconPrefetchTask");
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0RYS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("upload_server_sticker_privacy_notice", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new InterfaceC703200RbP() { // from class: X.0RQa
            public boolean LIZ;

            @Override // X.InterfaceC703200RbP
            public final void LIZIZ() {
                AVPerformance.a.step("tool_performance_open_choose_sticker", "start_sticker_anim");
            }

            @Override // X.InterfaceC703200RbP
            public final void start() {
                AVPerformance.a.start("tool_performance_open_choose_sticker", "click_open_sticker");
            }

            @Override // X.InterfaceC703200RbP
            public final void LIZ(String str) {
                boolean z;
                if (!this.LIZ) {
                    AVPerformance.a.step("tool_performance_open_choose_sticker", str);
                    z = true;
                } else {
                    AVPerformance.a.end("tool_performance_open_choose_sticker", str);
                    z = false;
                }
                this.LIZ = z;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0RYS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0RQD() { // from class: X.0RQM
            public final int LIZ = R.id.vps;
            public View LIZIZ;
            public LottieAnimationView LIZJ;

            @Override // X.C0RQD
            public final void LIZ() {
            }

            @Override // X.C0RQD
            public final void startAnimation() {
                LottieAnimationView lottieAnimationView = this.LIZJ;
                if (lottieAnimationView != null) {
                    lottieAnimationView.playAnimation();
                }
            }

            @Override // X.C0RQD
            public final void stopAnimation() {
                LottieAnimationView lottieAnimationView = this.LIZJ;
                if (lottieAnimationView != null) {
                    lottieAnimationView.cancelAnimation();
                }
            }

            @Override // X.C0RQD
            public final void dismissLoading() {
                LottieAnimationView lottieAnimationView = this.LIZJ;
                if (lottieAnimationView != null) {
                    C1373670lk2.LIZIZ(lottieAnimationView);
                }
                LottieAnimationView lottieAnimationView2 = this.LIZJ;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.cancelAnimation();
                }
            }

            @Override // X.C0RQD
            public final void hide() {
                LottieAnimationView lottieAnimationView = this.LIZJ;
                if (lottieAnimationView != null) {
                    C1373670lk2.LIZIZ(lottieAnimationView);
                }
                LottieAnimationView lottieAnimationView2 = this.LIZJ;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.cancelAnimation();
                }
            }

            @Override // X.C0RQD
            public final void show() {
                LottieAnimationView lottieAnimationView = this.LIZJ;
                if (lottieAnimationView != null) {
                    C1373670lk2.LJI(lottieAnimationView);
                }
                LottieAnimationView lottieAnimationView2 = this.LIZJ;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.playAnimation();
                }
            }

            @Override // X.C0RQD
            public final void LIZIZ(AppCompatActivity activity, Function0 onDialogCancel) {
                LottieAnimationView lottieAnimationView;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(onDialogCancel, "onDialogCancel");
                if (this.LIZIZ == null) {
                    View viewFindViewById = activity.findViewById(this.LIZ);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    ViewGroup viewGroup = (ViewGroup) viewFindViewById;
                    this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d0311, viewGroup, false);
                    int iLJIIIZ = C706770RhA.LJIIIZ(activity);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    int i = (int) (iLJIIIZ * 0.6d);
                    layoutParams.width = i;
                    layoutParams.height = i;
                    View view = this.LIZIZ;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    }
                    View view2 = this.LIZIZ;
                    if (view2 != null) {
                        lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p9b);
                    } else {
                        lottieAnimationView = null;
                    }
                    this.LIZJ = lottieAnimationView;
                    viewGroup.addView(this.LIZIZ);
                }
                LottieAnimationView lottieAnimationView2 = this.LIZJ;
                if (lottieAnimationView2 != null) {
                    C1373670lk2.LJI(lottieAnimationView2);
                }
                LottieAnimationView lottieAnimationView3 = this.LIZJ;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.playAnimation();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("sticker_preset_optimize_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C706930RhQ c706930RhQ = SlideSlipBottomStickerExperiment.LIZ;
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(10.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return 10;
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return StickerIconOptimizeConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C678170Qc8.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new InterfaceC10727041i() { // from class: X.0Rhj
            @Override // X.InterfaceC10727041i
            public final void LIZ() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new InterfaceC10727041i() { // from class: X.0Rhk
            @Override // X.InterfaceC10727041i
            public final void LIZ() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(10.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return 10;
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return StickerIconOptimizeConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new DistinctMutableLiveState(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new DistinctMutableLiveState(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new VEBachObjectScanParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new AbstractC707570RiS() { // from class: X.0QsI
            @Override // X.C1FYZ
            public final C0RCS scene() {
                return new C0RCS() { // from class: X.0QsJ
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new Object() { // from class: X.0QV9
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C696390RDe.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new Object() { // from class: X.0QV8
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new DraftTransTopBarScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C683890QlM(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new Object() { // from class: X.0QeC
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0RWJ((C0RWK) null, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0QZO(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0REJ() { // from class: X.0REO
            @Override // X.C0REJ, X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                Object obj;
                Object next;
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                super.LIZJ(args, nodeCallback);
                Iterator<T> it = args.LIZ.iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof AVMusic) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof AVMusic) {
                    obj = next;
                }
                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(obj, false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0REJ() { // from class: X.0REP
            @Override // X.C0REJ, X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                Object obj;
                Object next;
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                super.LIZJ(args, nodeCallback);
                Iterator<T> it = args.LIZ.iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof C1875430ynK) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof C1875430ynK) {
                    obj = next;
                }
                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(obj, false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C679540QeL(null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("tools_publish_images");
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("music_entrance_prompt_frequency_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0QZV(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C692300Qyv(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C692300Qyv(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C2317371Fga.LJIIZILJ.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MvNetModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C708800RkR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("ila_scan_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C692300Qyv(C0RKV.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$818(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C1389930mAG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$819(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new EditCornerScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$829(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("tools_publish_images");
    }

    public static /* bridge */ /* synthetic */ Object invoke$834(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Keva.getRepo("repo_origin_text");
    }

    public static /* bridge */ /* synthetic */ Object invoke$835(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C696390RDe.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$837(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C500380Jd3.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$838(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C500380Jd3.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$839(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C705560RfD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$841(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C692300Qyv(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$842(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C692300Qyv(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$843(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C692300Qyv(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$844(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C692300Qyv(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$850(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C682280Qil();
    }

    public static /* bridge */ /* synthetic */ Object invoke$851(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C682280Qil();
    }

    public static /* bridge */ /* synthetic */ Object invoke$855(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return QrCodeScanImpl.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$858(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C739390Ssg.LIZJ(R.string.__res_0x7f117428);
    }

    public static /* bridge */ /* synthetic */ Object invoke$859(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C739390Ssg.LIZJ(R.string.__res_0x7f117429);
    }

    public static /* bridge */ /* synthetic */ Object invoke$860(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C739390Ssg.LIZJ(R.string.__res_0x7f11742a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$861(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C704590Rde.LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return 30L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new MediaRepository();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return ThreadPoolHelper.getIOExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("bugfix_album_import_resource_from_modify", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return AVExternalServiceImpl.LIZ().momentsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return AVExternalServiceImpl.LIZ().momentsService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ToolsLogUtil.e(C1776250wDM.LIZIZ, "ECommerceMediaImportLogicComponent scale and cut image fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(!C685320Qnf.LIZ.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C705750RfW.LIZ(AFLambdaS371S0000000_16.get$arr$(93));
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C705750RfW.LIZ(AFLambdaS371S0000000_16.get$arr$(94));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(BoeUtils.inst().isEnableBoe());
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return IMProxy.get().getShootPublishShare().getImOptResolution();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(NetworkUtils.LJFF(AppContextManager.INSTANCE.getApplicationContext()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return ABManager.getInstance().getStringValue(true, "tools_split_shoot_default_tab", 31744, "video_15s");
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        EmojiServiceProxy.get().LJI();
        return HadesEmojiResManager.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        HasReadLikeBottomDialog.Companion.getClass();
        return new C675840QWd((List<? extends C1707080uPn>) HasReadLikeBottomDialog.likeItemList, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return ABManager.getInstance().getStringValue(true, "tool_record_inspire_tab_name", 31744, "灵感");
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new EditLiveNoticeStickerState(null, null, 1.0f, new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(C2252381Cz3.LIZIZ.LIZIZ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        int i;
        Lazy lazy = PhotoMvEnable1080p.LIZ;
        if (PhotoMvEnable1080p.LIZIZ) {
            i = 1920;
        } else {
            i = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        int i;
        Lazy lazy = PhotoMvEnable1080p.LIZ;
        if (PhotoMvEnable1080p.LIZIZ) {
            i = 1080;
        } else {
            i = OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        return new C1I4U(iOExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return (C698000RJj) RecordTakePhotoWithRetry.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("beauty_model", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z;
        if (EnableSimplePublisher.LIZJ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(EnableVideoQualityMigrateByteBench.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(EnableVideoQualityMigrateByteBenchV3.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("music_entrance_volume_tips_frequency", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("settings_enable_modern_big_font_adapt", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC682210Qie() { // from class: X.0QiR
            @Override // X.InterfaceC682210Qie
            public final void getTag() {
            }

            @Override // X.InterfaceC682210Qie
            public final C681810Qi0 LIZ(ObjectContainer diContainer, AbstractC2274651Dts parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                return new C681810Qi0(parent, diContainer);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(((C681010Qgi[]) AIGCLoraCameraInstructionsConfig.LIZIZ.getValue()).length);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Long.valueOf(C694460R5t.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C680850QgS(new Pair(Boolean.FALSE, null), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return (C681010Qgi[]) AIGCLoraCameraInstructionsConfig.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C1868010ybM c1868010ybMLIZ = C0QUK.LIZ();
        c1868010ybMLIZ.LJIILL(new InterfaceC1868030ybO<C0QUU, Long>() { // from class: X.0QUQ
            @Override // X.InterfaceC1868030ybO
            public final Class<Long> LIZ() {
                return Long.TYPE;
            }

            @Override // X.InterfaceC1868030ybO
            public final Object LIZIZ(C0QUU input) {
                Intrinsics.checkNotNullParameter(input, "input");
                if (input instanceof C0QUW) {
                    String asset_id_ = ((C0QUW) input).LIZIZ.getAsset_id_();
                    if (asset_id_ != null) {
                        return Long.valueOf(DataTransferHelperKt.LJFF(asset_id_));
                    }
                    return null;
                }
                if (input instanceof C0QUV) {
                    return Long.valueOf(DataTransferHelperKt.LJFF(input.LIZ));
                }
                return null;
            }
        });
        c1868010ybMLIZ.LJIILJJIL();
        return c1868010ybMLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf((int) UIUtils.dip2Px(72.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(BeautyModel.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        CkBeautyDataGlobalFetcherDelegate ckBeautyDataGlobalFetcherDelegate = CkBeautyDataGlobalFetcherDelegate.LIZ;
        return (C0GDR) CkBeautyDataGlobalFetcherDelegate.LJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(CountdownOpt.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return OldMusicService.LIZJ().LJIIIIZZ("count_down_preview");
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new DuetLayoutModeState(0, 0, 0, 0, null, null, 63, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C1G59.LJII(C530450KkS.LIZIZ, "theme", "music download error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(RecordCameraFlowRefactor.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ToolsRecordRatioChangeSurfaceSize.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(C2252381Cz3.LIZIZ.LIZIZ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        return new C1I4U(iOExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C0RLU.LIZ().log();
        return C697550RHq.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        OrientationSensor orientationSensor = new OrientationSensor();
        if (!orientationSensor.c) {
            return null;
        }
        return orientationSensor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C684200Qlr(false, new Pair(0, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return (C684590QmU) SearchScanCameraPopEntranceConfig.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return (ISearchService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(ISearchService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return ABManager.getInstance().getStringValue(true, "search_scan_sample_image_guide", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        MomentsServiceImpl.LIZ.getValue().onRecordActivityOpen();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feature_config_tab_landing_handler_order", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(DimensUtilKt.LIZ(16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.0Rf7
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i == RecordStatus.RECORD_ON_FIRST_FRAME.ordinal()) {
                    Lazy lazy = RecordTaskManager.LIZ;
                    Handler handler = (Handler) RecordTaskManager.LJI.getValue();
                    Message messageObtain = Message.obtain();
                    messageObtain.what = RecordTaskManager.WorkSignal.TASK_EXEC.ordinal();
                    handler.sendMessageDelayed(messageObtain, ((Number) RecordTaskManager.LIZIZ.getValue()).longValue());
                }
                if (i == RecordStatus.RECORD_ON_DESTROY.ordinal()) {
                    Lazy lazy2 = RecordTaskManager.LIZ;
                    RecordTaskManager.LIZLLL = RecordStatus.RECORD_ON_NONE;
                    ((ConcurrentLinkedDeque) RecordTaskManager.LJ.getValue()).clear();
                    QmiHandler.removeCallbacksAndMessages2((Handler) RecordTaskManager.LJFF.getValue(), null);
                    QmiHandler.removeCallbacksAndMessages2((Handler) RecordTaskManager.LJI.getValue(), null);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "RecordTaskManager$uiHandler$2_invoke");
        return (HandlerC705500Rf7) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("record_task_manager");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(DimensUtilKt.LIZ(6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("camera_first_frame_add_ratio_param", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("social_camera_bottom_tab_hint_times", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_social_camera_effect_auto_expand", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(DimensUtilKt.LIZ(16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return MusicServiceV2Impl.LIZJ().LJIIIIZZ(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC699250ROe() { // from class: X.0ROy
            @Override // X.InterfaceC699250ROe
            public final void getTag() {
            }

            @Override // X.InterfaceC699250ROe
            public final C699820RQj LIZ(AppCompatActivity activity, ShortVideoContext shortVideoContext, LifecycleOwner lifecycleOwner, InterfaceC692890Qzs recordControlApi, RecordStickerLogicComponent stickerModule, InterfaceC687550QrG cameraApi) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
                Intrinsics.checkNotNullParameter(stickerModule, "stickerModule");
                Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
                return new C699820RQj(activity, shortVideoContext, lifecycleOwner, recordControlApi, stickerModule, cameraApi);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return CollectionsKt__CollectionsJVMKt.listOf(new C0RPB() { // from class: X.0RP9
            @Override // X.C0RPB
            public final void getTag() {
            }

            @Override // X.C0RPB
            public final C695590RAc LIZ() {
                return C695590RAc.LIZ;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        List<InterfaceC690160QvT> list = C690140QvR.LIZ;
        C690140QvR.LIZJ(ScheduleType.EFFECT_UI_FRAME_AVAILABLE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C2268221DjV.LIZ().getPoiService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(AlbumSearchConfig.LIZ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C705750RfW.LIZ(AFLambdaS371S0000000_16.get$arr$(361));
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        IPM.LIZ.LJI("tool_perf_record_apply_slide_panel_prop", "start_download", null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(AlbumSearchConfig.LIZ().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIIZILJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(!SlideSlipBottomStickerExperiment.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(CategoryEffectFetchByPageExperiment.support());
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(CategoryEffectFetchByPageExperiment.nextFetchCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(CategoryEffectFetchByPageExperiment.slideSlipFetchNextPageCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIJJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = C0RR7.LIZ;
        return Boolean.valueOf(C0RR7.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = C0RR7.LIZ;
        return Boolean.valueOf(C0RR7.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipAutoUseLastScrollEffect.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIILLIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(StudioCreateCameraSpecificationsRecord.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIILJJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIIZILJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipAutoUseLastScrollEffect.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIILLIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(!SlideSlipBottomStickerExperiment.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(StudioCreateCameraSpecificationsRecord.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ToolsLogUtil.e(C1776250wDM.LIZIZ, "VideoChosenResultImpl scale and cut image fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(CategoryEffectFetchByPageExperiment.support());
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(CategoryEffectFetchByPageExperiment.nextFetchCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(CategoryEffectFetchByPageExperiment.slideSlipFetchNextPageCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new RecordHandsFreeState(false, false, false, new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(CameraUIUnifyV1.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf((int) UIUtils.dip2Px(0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(UIUtils.dip2Px(44.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(UIUtils.dip2Px(170.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(UIUtils.dip2Px(44.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(UIUtils.dip2Px(170.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(EnableGenericTemplateEdit.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return EffectPlatformExtension.LIZIZ(C765500Tth.LIZIZ(), true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C2268221DjV.LIZ().LJJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        Intrinsics.checkNotNull(c1aohLJLJLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.port.in.IAnotherMusicService");
        return c1aohLJLJLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        Intrinsics.checkNotNull(c1aohLJLJLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.port.in.IAnotherMusicService");
        return c1aohLJLJLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf((int) UIUtils.dip2Px(56.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf((int) UIUtils.dip2Px(56.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return OldMusicService.LIZJ().LJIIIIZZ("voice_clone_preview");
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ToolsLogUtil.e(C1776250wDM.LIZIZ, "SmartVideoMediaChosenResultImpl scale and cut image fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        Intrinsics.checkNotNull(c1aohLJLJLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.port.in.IAnotherMusicService");
        return c1aohLJLJLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C0TM6(new CopyOnWriteArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return AVExternalServiceImpl.LIZ().abilityService().creativeVBoostService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return AVExternalServiceImpl.LIZ().abilityService().creativeVBoostService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return AVExternalServiceImpl.LIZ().abilityService().creativeVBoostService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(-((int) UIUtils.dip2Px(8.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(-((int) UIUtils.dip2Px(8.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$816(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C692300Qyv(get$arr$(815));
    }

    public static /* bridge */ /* synthetic */ Object invoke$820(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(UIUtils.dip2Px(44.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$821(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(UIUtils.dip2Px(140.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$825(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIIJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$826(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$827(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIILJJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$828(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(SlideSlipBottomStickerExperiment.LIZIZ().LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$833(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C692300Qyv(24);
    }

    public static /* bridge */ /* synthetic */ Object invoke$848(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new LiveDuetPanelState(new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$863(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(UIUtils.dip2Px(2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$864(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return C2268221DjV.LIZ().LIZ().getFileProvider();
    }

    public static /* bridge */ /* synthetic */ Object invoke$865(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Application application = C2317371Fga.LIZ;
        CreativeStyleToastFactory.LIZJ(application, application.getString(R.string.__res_0x7f11b518));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$866(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C2268221DjV.LIZ().LJJJJ().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        AVMusic aVMusic = new AVMusic();
        aVMusic.id = -10L;
        return aVMusic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        if (C19865312hE.LIZJ()) {
            return new ReentrantLock();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new TTVideoEngine(C2268221DjV.LIZIZ(), 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC673750QOc() { // from class: X.0QOv
            @Override // X.InterfaceC673750QOc
            public final void getTag() {
            }

            @Override // X.InterfaceC673750QOc
            public final void LIZ(AlsComponentBuilder diContainer, PreviewRootScene parentScene) {
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                Visibility visibility = Visibility.SHOW;
                AttachOption attachOption = AttachOption.IMMEDIATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register slotUIComponent ");
                sb.append(CommentSelectCheckBoxComponent.class.getName());
                sb.append(" api ");
                sb.append(C0QOT.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb));
                diContainer.LIZ.LIZIZ(null, attachOption, null, C0QOT.class, CommentSelectCheckBoxComponent.class, C0QV7.class, R.id.ecf, visibility, new ALambdaS239S0300000_16(new C0GW1(), diContainer, parentScene, 12));
            }
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creative_video_performance_test_write_log_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "scan_album_path_read", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_auto_zoom_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "album_change_live_photo_state", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_optimize_album_view_inflate", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "studio_optimize_album_fragment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "album_live_photo_preview_play_all", 31744, false) || !AlbumChangeLivePhotoState.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "studio_optimize_album_common", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "studio_preload_album_fragment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "studio_album_preload_tab_interval", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "creative_tools_album_search_optimize", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creative_tools_album_quick_search_cluster", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_memory_opt_qrcode_bitmap_cache", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "album_strengthen_permission_guidance", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z;
        boolean zLIZJ = C19865312hE.LIZJ();
        if ((AlbumSupportMoreLivePhoto.LIZ() & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(zLIZJ & z & (!AlbumSupportMoreLivePhoto.LIZIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        boolean z2 = !AlbumSupportMoreLivePhoto.LIZIZ();
        if ((AlbumSupportMoreLivePhoto.LIZ() & 16) == 0) {
            z = false;
        }
        return Boolean.valueOf(z2 & z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z;
        boolean zLIZ = C19865312hE.LIZ();
        boolean z2 = true;
        if ((AlbumSupportMoreLivePhoto.LIZ() & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = zLIZ & z;
        if (Build.VERSION.SDK_INT < 32) {
            z2 = false;
        }
        return Boolean.valueOf(z3 & z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z;
        boolean zLIZ = C19865312hE.LIZ();
        boolean z2 = true;
        if ((AlbumSupportMoreLivePhoto.LIZ() & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = zLIZ & z;
        if (Build.VERSION.SDK_INT < 33) {
            z2 = false;
        }
        return Boolean.valueOf(z3 & z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "studio_album_support_more_livephoto", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        boolean z2 = !AlbumSupportMoreLivePhoto.LIZIZ();
        if ((AlbumSupportMoreLivePhoto.LIZ() & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z2 & z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enter_main_album_when_select_effect", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "local_audio_enter_edit_page_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_small_qrcode_detect_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "material_followup_album_ability_unified", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "creative_tools_optimize_create_album_view", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "studio_optimize_create_album_view", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "photo_tab_live_photo_static", 31744, false) || !AlbumChangeLivePhotoState.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = ShootScanObjectBlockList.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("shoot_scan_object_enable_block_list", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = ShootScanObjectBlockList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new int[]{960, OpenOptimizeTakePhotoMaxH.OPTION_H, 1920};
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().creativeVBoostService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_image_album_column_count_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_beauty_component_layer_config", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(Math.min(SettingsManager.getInstance().getIntValue("shoot_scan_qrcode_size", 0), ((int[]) ShootScanQrCodeResolution.LIZ.getValue()).length - 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_bach_script_detect", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_prop_tray_cache_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_prop_tray_logic_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_prop_tray_preview_use_path", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "prop_tray_scan_count", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_right_area_zoom_for_dislike_osmotic", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new int[]{540, OpenOptimizeTakePhotoMaxW.OPTION_W, 1080};
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_record_edit_snap_boost_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_record_manual_recycle_fake_frame", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_record_edit_page_view_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_record_edit_page_view_preload_new", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_enable_record_sideslip_panel_refactor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        int[] iArr = AIGCEffectSupportReload.LIZ;
        int[] iArr2 = (int[]) aBManager.getValueSafely(true, "tool_aigc_prop_support_reload", 31744, int[].class, iArr);
        if (iArr2 == null) {
            int[] iArr3 = AIGCEffectSupportReload.LIZ;
            return iArr;
        }
        return iArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = AIGCSyncEffectShootWayBlockList.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "aweme_ai_consuming_prop_shoot_way_block_list", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = AIGCSyncEffectShootWayBlockList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = CameraBottomTabSortOrder.LIZ;
        ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("record_bottom_tab_sort_list", ArrayList.class, arrayList);
        if (arrayList2 == null) {
            ArrayList<String> arrayList3 = CameraBottomTabSortOrder.LIZ;
            return arrayList;
        }
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ArrayList<String> arrayList = CameraBottomTabSortOrder.LIZ;
        return Boolean.valueOf(!((ArrayList) CameraBottomTabSortOrder.LIZIZ.getValue()).isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "comment_evaluate_keyboard", 31744, 1);
        Lazy lazy = CommentEvaluationKeyboardExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "comment_support_live_shoot", 31744, 0);
        Lazy lazy = CommentSupportShootLiveExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "default_prop_no_render_no_insert_into_edit_slide", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Set<String> set = EffectSupportAsyncBlackListExperiment.LIZ;
        Set set2 = (Set) settingsManager.getValueSafely("effect_support_async_ai_black_list", Set.class, set);
        if (set2 == null) {
            Set<String> set3 = EffectSupportAsyncBlackListExperiment.LIZ;
            return set;
        }
        return set2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_mode_optimization_younger_than_24", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "scan_album_search_bar", 31744, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return (Boolean) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_remember_split_shoot_mode", 31744, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return (Boolean) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_right_area_zoom_in_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(IMProxy.get().getShootPublishShare().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(IMProxy.get().getShootPublishShare().LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(IMProxy.get().getShootPublishShare().isImSupportLivePhoto());
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "partial_access_when_enter_album_from_record", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = PitayaDuetEffectShootWayBlockList.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "aweme_ai_pitaya_duet_prop_shoot_way_block_list", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = PitayaDuetEffectShootWayBlockList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = ShootLandingTabByShootWay.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("shoot_page_tab_landing_by_shootway", Map.class, map);
        if (map2 == null) {
            Map<String, String> map3 = ShootLandingTabByShootWay.LIZ;
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_enable_global_airplane_with_tabbar", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "note_image_template_anchor_support_shoot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_inspire_preload_category", 31744, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return (Boolean) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("past_memory_spite_range_size", 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = false;
        if (MusicSupportStreamDownload.LIZ() && ABManager.getInstance().getBooleanValue(true, "effect_music_use_stream_download", 31744, false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_support_landscape_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        StrategyConfig strategyConfig = BrightnessEnhanceConfig.LIZ;
        StrategyConfig strategyConfig2 = (StrategyConfig) aBManager.getValueSafely(true, "tools_brightness_enhance_config", 31744, StrategyConfig.class, strategyConfig);
        if (strategyConfig2 == null) {
            StrategyConfig strategyConfig3 = BrightnessEnhanceConfig.LIZ;
            return strategyConfig;
        }
        return strategyConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_opti_fake_flash", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new PhotoJumper.PhotoJumpNodeTag[]{PhotoJumper.PhotoJumpNodeTag.PhotoTakeByGLCacheTask, PhotoJumper.PhotoJumpNodeTag.PhotoTakeEffectFrameTask, PhotoJumper.PhotoJumpNodeTag.PhotoTakeTaskWithTwoFrames});
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio());
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_fix_edit_savedraft_rechoose", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_fix_edit_savedraft_rechoose_new", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_hide_camera_in_album", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_show_aitab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_main_support_camera_upload_image_replace", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_mob_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "album_preload_scan_model_list", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "album_preview_play_control", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        BeautyMemoryPreloadConfigModel beautyMemoryPreloadConfigModel = BeautyMemoryPreloadConfig.LIZ;
        BeautyMemoryPreloadConfigModel beautyMemoryPreloadConfigModel2 = (BeautyMemoryPreloadConfigModel) aBManager.getValueSafely(true, "beauty_memory_preload_config", 31744, BeautyMemoryPreloadConfigModel.class, beautyMemoryPreloadConfigModel);
        if (beautyMemoryPreloadConfigModel2 == null) {
            BeautyMemoryPreloadConfigModel beautyMemoryPreloadConfigModel3 = BeautyMemoryPreloadConfig.LIZ;
            return beautyMemoryPreloadConfigModel;
        }
        return beautyMemoryPreloadConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "clear_tarot_feature_cache_when_album_destroy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_template_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "create_image_album_note_btn_style", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "create_image_album_note_enable_template_recommend_time_out", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_image_album_note_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_creative_fix_album_partial_permission", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "duet_record_audio_aec", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        ArrayList<String> arrayList = EffectBindFlashMobShootWay.LIZ;
        ArrayList arrayList2 = (ArrayList) aBManager.getValueSafely(true, "studio_effect_bind_flashmob_link_shoot_way", 31744, ArrayList.class, arrayList);
        if (arrayList2 != null) {
            return arrayList2;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "effect_followup_inherit_music", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        EffectPreloadConfigModel effectPreloadConfigModel = EffectPreloadConfig.LIZ;
        EffectPreloadConfigModel effectPreloadConfigModel2 = (EffectPreloadConfigModel) aBManager.getValueSafely(true, "effect_preload_config", 31744, EffectPreloadConfigModel.class, effectPreloadConfigModel);
        if (effectPreloadConfigModel2 == null) {
            EffectPreloadConfigModel effectPreloadConfigModel3 = EffectPreloadConfig.LIZ;
            return effectPreloadConfigModel;
        }
        return effectPreloadConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "effect_recommend_music_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_album_icon_show_all", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_camera_kit_bytebench_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_delay_old_record_pref_task", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_use_ialsdk_scan", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_init_camera_early", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_init_camera_early_background", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_one_click_filming_scroll_fps_monitor_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_record_change_ratio_remember", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "record_effect_icon_load_opti", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_remove_useless_sticker_storage_permission_check", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = ScanLandingToQRListExp.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "search_visual_to_qrcode", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = ScanLandingToQRListExp.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_simple_publisher", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_enable_topbar_items_alignment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_video_template_proceed_edit", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_clean_useless_record_draft", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_duet_origin_frame_cutout", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_effect_slide_cancel_click", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_photo_hd_fov", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_real_camera_ai_use_first_frame", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_record_sticker_leak", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_save_draft_music_play", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_template_live_photo_select", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_upload_sticker_not_use", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "tool_record_live_photo_only_after_record_score", 31744, -1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_record_live_photo_pre_record_duration", 31744, 1500));
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_preview_enable_new_livecore", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "live_preview_render_strategy", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lora_portrait_support_manage", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_record_audio_le", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "move_record_activity_check_early", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "open_template_follow_effect_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_pre_load_effect_resource", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "prop_record_same_mob_delay_ms", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ratio_support_1_1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "record_album_icon_load_opti", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_beauty_fix_check_exclusion", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_beauty_switch_bugfix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if ((ABManager.getInstance().getIntValue(true, "record_camera_flow_refactor", 31744, 0) & 2) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if ((ABManager.getInstance().getIntValue(true, "record_camera_flow_refactor", 31744, 0) & 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if ((ABManager.getInstance().getIntValue(true, "record_camera_flow_refactor", 31744, 0) & 4) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if ((ABManager.getInstance().getIntValue(true, "record_camera_flow_refactor", 31744, 0) & 16) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if ((ABManager.getInstance().getIntValue(true, "record_camera_flow_refactor", 31744, 0) & 8) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        RecordDelayConfigModel recordDelayConfigModel = RecordDelayConfig.LIZ;
        RecordDelayConfigModel recordDelayConfigModel2 = (RecordDelayConfigModel) aBManager.getValueSafely(true, "record_delay_config", 31744, RecordDelayConfigModel.class, recordDelayConfigModel);
        if (recordDelayConfigModel2 == null) {
            RecordDelayConfigModel recordDelayConfigModel3 = RecordDelayConfig.LIZ;
            return recordDelayConfigModel;
        }
        return recordDelayConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_dockerbar_fix_font_scale", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_duration_new_text_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "record_effect_icon_fetch_count", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "record_max_duration_setting", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_microphone_permission_request_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        C700940RUr c700940RUr = RecordPageAddStyleBeauty.LIZ;
        C700940RUr c700940RUr2 = (C700940RUr) aBManager.getValueSafely(true, "record_page_add_style_beauty", 31744, C700940RUr.class, c700940RUr);
        if (c700940RUr2 != null) {
            return c700940RUr2;
        }
        return c700940RUr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_component_delay_timing_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_page_select_filter_prompt_bugfix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_sticker_null_crash_bugfix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "support_record_effect_music_clip_consume", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_template_video_implicit_load_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_template_video_preview_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_top_tab_padding_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_preview_size_by_bytebench", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_single_creation_lazy_mask_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        int intValue = ABManager.getInstance().getIntValue(true, "slide_slip_bottom_preload_size_left", 31744, -1);
        if (intValue < 0) {
            intValue = 2;
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        int intValue = ABManager.getInstance().getIntValue(true, "slide_slip_bottom_preload_size_right", 31744, -1);
        if (intValue < 0) {
            intValue = 2;
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "slides_maximum_count", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_camera_specifications_record_big_text", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_camera_specifications_record_first_frame", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_camera_specifications_record_count_down", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_camera_specifications_record_gray", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_camera_specifications_start_record_anim", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "support_tool_music_effect_pack", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        int intValue = 0;
        if (TemplateFollowSupportCropHighLightTime.LIZ()) {
            intValue = ABManager.getInstance().getIntValue(true, "template_follow_support_crop_test_sleep_time", 31744, 0);
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_add_camera_first_frame_event", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_camera_gl_decouple", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_delete_record_file_control", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_disable_beauty_log_new", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_disable_preload_media_not_create", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        ToolEffectHorizonSlideAutoOpen.Config config = ToolEffectHorizonSlideAutoOpen.LIZ;
        ToolEffectHorizonSlideAutoOpen.Config config2 = (ToolEffectHorizonSlideAutoOpen.Config) aBManager.getValueSafely(true, "tool_effect_horizon_slide_auto_open", 31744, ToolEffectHorizonSlideAutoOpen.Config.class, config);
        if (config2 == null) {
            ToolEffectHorizonSlideAutoOpen.Config config3 = ToolEffectHorizonSlideAutoOpen.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_beauty_event", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_sticker_callback_list", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_fix_sticker_lifecycle", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        ToolLowEndLazyUiComponent.Config config = ToolLowEndLazyUiComponent.LIZ;
        ToolLowEndLazyUiComponent.Config config2 = (ToolLowEndLazyUiComponent.Config) aBManager.getValueSafely(true, "tool_low_end_lazy_ui_components", 31744, ToolLowEndLazyUiComponent.Config.class, config);
        if (config2 == null) {
            ToolLowEndLazyUiComponent.Config config3 = ToolLowEndLazyUiComponent.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_low_end_optimize_state_dispatch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_nita_pre_load_publish_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        ToolOptEffectDelay.Config config = ToolOptEffectDelay.LIZ;
        ToolOptEffectDelay.Config config2 = (ToolOptEffectDelay.Config) aBManager.getValueSafely(true, "tool_opt_effect_delay", 31744, ToolOptEffectDelay.Config.class, config);
        if (config2 == null) {
            ToolOptEffectDelay.Config config3 = ToolOptEffectDelay.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_opt_recover_apply_effect", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_opt_slip_panel_show", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_opti_fetch_effect_music", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_opti_record_anim", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_opti_record_live_task", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "tool_opti_record_live_task_delay_time", 31744, 700L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_optimize_rest_effect_et_data", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_performance_record_power_statistic", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if ((((Number) ToolPreLoadEditPublishConfig.LIZ.getValue()).intValue() & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z;
        if ((((Number) ToolPreLoadEditPublishConfig.LIZ.getValue()).intValue() & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_pre_load_edit_publish_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_camera_back_close_beauty_fake_frame", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_camera_back_lazy_beauty_component", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return (String[]) SettingsManager.getInstance().getValueSafely("tool_record_fake_frame_drive_beauty_shootway", String[].class, ToolRecordFakeFrameDriveBeautyShootWay.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        return Boolean.valueOf(luckyCatConfigManager.isDebug());
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_record_first_frame_end_number", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        ToolRecordFirstFrameOptIntent.Config config = ToolRecordFirstFrameOptIntent.LIZ;
        ToolRecordFirstFrameOptIntent.Config config2 = (ToolRecordFirstFrameOptIntent.Config) aBManager.getValueSafely(true, "tool_record_first_frame_opt_intent", 31744, ToolRecordFirstFrameOptIntent.Config.class, config);
        if (config2 == null) {
            ToolRecordFirstFrameOptIntent.Config config3 = ToolRecordFirstFrameOptIntent.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_fix_record_button_color", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_gl_ready_start_camera", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_live_preload_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_opti_beauty_report_lite_mob", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_record_beauty_opti_first_frame", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_opti_beauty_force_cache", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_pre_init_del_audio_check", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_record_pre_init_ve_recorder", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "scan_pitaya_pre_init", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_shoot_photo_fix_preview_stop", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_surface_size_calculate", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_take_photo_pause_preview", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_enable_video_record_fragment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_album_apicenter_close", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_fix_album_find_als_container", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_fix_short_video_context_build_local_music_path", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_opt_redundant_stop_preview", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = false;
        if (CreateEnableTemplate.LIZ() && ABManager.getInstance().getBooleanValue(true, "tools_album_auto_film_main_config", 31744, false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_fix_livephoto_stop_record", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_fix_social_camera_change_preview", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_ratio_change_surface_size", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_shoot_clean_storage_check_amount_mb", 31744, 250));
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_shoot_clean_storage_duration_limit", 31744, 10000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_shoot_clean_storage_ignore_old_strategy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_qv_mob_report_hd_shot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "tools_vq_score_image_enable", 31744, true) || !VideoQualityScoreEnable.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
        if (c1787420wVNLIZJ == null || (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) == null) {
            return null;
        }
        return (VideoQualityStrategy) interfaceC1778310wGgLIZ.LIZLLL(VideoQualityStrategy.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "video_to_pic_reset_progress", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_performance_downgrade_for_effect_prefer_preser", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "health_lazy_load_shoot_component_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = false;
        if (!NewHubbleHomePageSearchPlan.LIZ()) {
            boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_aigc_confirm_activity_high_frequency_words_show", 31744, false);
            Lazy lazy = SearchAiShootConfirmHighFrequencyWordsShowExperiment.LIZ;
            if (booleanValue) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_vision_multi_qrcode_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        IAVInitializer iAVInitializer = (IAVInitializer) ServiceManagerExt.getOrNull(IAVInitializer.class);
        if (iAVInitializer != null) {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            iAVInitializer.ensureInitialize(applicationLIZIZ);
        }
        return new VideoRecordEntranceServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_camera_disable_effect", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        String stringValue = ABManager.getInstance().getStringValue(true, "tools_ai_creation_lora_capture_use_effect", 31744, "53585366");
        if (stringValue == null) {
            Lazy lazy = AIGCLoraCameraEffect.LIZ;
            return "53585366";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        C681010Qgi[] c681010QgiArr = AIGCLoraCameraInstructionsConfig.LIZ;
        C681010Qgi[] c681010QgiArr2 = (C681010Qgi[]) aBManager.getValueSafely(true, "tools_ai_creation_lora_camera_instructions_config", 31744, C681010Qgi[].class, c681010QgiArr);
        if (c681010QgiArr2 == null) {
            C681010Qgi[] c681010QgiArr3 = AIGCLoraCameraInstructionsConfig.LIZ;
            return c681010QgiArr;
        }
        return c681010QgiArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        C683080Qk3 c683080Qk3 = AIGCLoraCameraZoomConfig.LIZ;
        C683080Qk3 c683080Qk32 = (C683080Qk3) aBManager.getValueSafely(true, "tools_ai_creation_lora_capture_zoom_config", 31744, C683080Qk3.class, c683080Qk3);
        if (c683080Qk32 == null) {
            C683080Qk3 c683080Qk33 = AIGCLoraCameraZoomConfig.LIZ;
            return c683080Qk3;
        }
        return c683080Qk32;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "create_enable_limit_max_images_count", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_dyeh_ai_real_camera_native_loading_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_dyeh_ai_real_camera_native_loading_view_pause_music", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_dyeh_ai_real_camera_loading_unify", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_question_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ImBottomUiConfigConfig imBottomUiConfigConfig = ImEditPageBottomUiSettingExperiment.DEFAULT;
        ImBottomUiConfigConfig imBottomUiConfigConfig2 = (ImBottomUiConfigConfig) settingsManager.getValueSafely("im_edit_page_bottom_ui_key", ImBottomUiConfigConfig.class, imBottomUiConfigConfig);
        if (imBottomUiConfigConfig2 != null) {
            return imBottomUiConfigConfig2;
        }
        return imBottomUiConfigConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "inspiration_tab_all_materials_support_collection", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        SpeedRecordConfig speedRecordConfig = (SpeedRecordConfig) ABManager.getInstance().getValueSafely(true, "dyeh_ai_real_camera_full_speed_record_config", 31744, SpeedRecordConfig.class, RecordAIGCEffectSpeedRecordConfig.f64default);
        if (speedRecordConfig == null) {
            return RecordAIGCEffectSpeedRecordConfig.INSTANCE.getDefault();
        }
        return speedRecordConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_beauty_migrate_all_business", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_record_down_fps", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_vision_scan_new_page_opt", 31744, 0);
        SearchVisionScanNewPageOPT.INSTANCE.getClass();
        if (intValue != SearchVisionScanNewPageOPT.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_hd_photo_close_for_effect_follow_shoot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_vision_question_tab_enable", 31744, 0);
        SearchVisionQuestionTabEnable.INSTANCE.getClass();
        if (intValue != SearchVisionQuestionTabEnable.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_hd_photo_fix_multi_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_hd_photo_only_main_shoot", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_hd_photo_size_opti", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_hd_photo_switch_by_shoot_mode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_hd_photo_switch_by_timing", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_record_hd_photo_iso_threshold", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_hd_photo_preview_iso", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_take_photo_hd_block_effect", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_record_take_photo_hd_close_camera_timeout", 31744, 3000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "account_sms_send_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_take_photo_hd_default_setting", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        C0RAX c0rax = ToolsRecordTakePhotoHdNotSupportEffectType.LIZ;
        C0RAX c0rax2 = (C0RAX) aBManager.getValueSafely(true, "tools_record_take_photo_hd_not_support_effect_type", 31744, C0RAX.class, c0rax);
        if (c0rax2 != null) {
            return c0rax2;
        }
        return c0rax;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_record_take_photo_hd_plan", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_take_photo_hd_use_gl_cache", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "flexible_slot_template_min_count_rate", 31744, 0.5d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "template_slot_hint_main_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Looper looper = C705520Rf9.LIZ.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "AIGCPerfMonitor$monitorHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "acc_sticker_gesture_optimize_refactor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_record_audio_aec", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_record_audio_da", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Keva repo = Keva.getRepo("hubble_launch_repo");
        boolean z = repo.getBoolean("key_first_launch", true);
        if (z) {
            repo.storeBoolean("key_first_launch", false);
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_performance_record_page_lego_execution", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return (String[]) SettingsManager.getInstance().getValueSafely("tools_record_component_delay_timing_shootway", String[].class, RecordPageComponentDelayTimingShootWay.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_component_delay_timing_timeout", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "tools_record_component_delay_timing_timeout_time", 31744, 5000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_main_shoot_text_mode", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_split_toolbar_new_icon", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "scan_ui_hint_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_pad_screen_orientation", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C696810REu c696810REu;
        if (C700480RSx.LIZIZ) {
            c696810REu = new C696810REu((Integer) 1, 1);
        } else {
            c696810REu = new C696810REu((Integer) null, 3);
        }
        return new MutableStateContainer(c696810REu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        int iLJIILIIL;
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        if (Build.VERSION.SDK_INT >= 30) {
            Application application = AVScreenAdaptPresenter.LIZJ;
            Intrinsics.checkNotNullExpressionValue(application, "access$getContext$p(...)");
            iLJIILIIL = AVScreenAdaptPresenter.LJIIJ(application);
        } else {
            iLJIILIIL = C706770RhA.LJIILIIL(AVScreenAdaptPresenter.LIZJ);
        }
        return Integer.valueOf(iLJIILIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Looper looper = C705520Rf9.LIZ.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looper, AVPerformance.a);
        QmiHandler.setName2(transmitHandler, "AVPerformance$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_optimize_record_album_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_optimize_open_camera_logic", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_optimize_sticker_entrance_logic", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Looper looper = C705520Rf9.LIZ.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "PerfStepMonitor$monitorHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_components_performance_optimization", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_enable_download_replace_local_face_model", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_piem_app_background_cancel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_piem_fps_monitor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "av_performance_monitor_recording_fps", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "add_feed_recommend_score_to_shoot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(((Keva) AICreationAlbumLegalHintKeva.LIZ.getValue()).getBoolean("should_show_legal_hint", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_inspire_bottom_fusion_create_switch_component", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAlbumComponentFactory.class, false);
        if (serviceFromMap != null) {
            return (IAlbumComponentFactory) serviceFromMap;
        }
        return AlbumComponentFactoryImpl.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = SearchScanCameraPopEntranceConfig.LIZ;
        return (C684590QmU) settingsManager.getValueSafely("search_scan_camera_pop_entrance_config", C684590QmU.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z;
        Object value = SearchScanSampleImageGuide.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((String) value).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "visual_search_image_guide_in_scan", 31744, 0);
        Lazy lazy = ScanAlbumGuideExpr.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_tab_shoot_mode_switch_state_observe_forever", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "scan_ui_shoot_btn_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(((Boolean) AlbumSearchQuickSearchCluster.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_prop_follow_record_music_name", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "prop_shoot_sticker_component_direct_load", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "record_page_enable_andInflater", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_page_components_load_on_demand", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_sticker_component_delay_load", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_record_page_components_lazy_load_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(AVServiceImpl.LIZIZ().avSettingsService().showMvThemeRecordMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        C696980RFl c696980RFl = RememberLastPublishTabConfig.LIZ;
        C696980RFl c696980RFl2 = (C696980RFl) aBManager.getValueSafely(true, "remember_last_publish_tab_config", 31744, C696980RFl.class, c696980RFl);
        if (c696980RFl2 != null) {
            return c696980RFl2;
        }
        return c696980RFl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(309));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        if (AutoTestImageEffectMock.LIZ()) {
            IRecorderFactory.LIZ.getClass();
            return new C704810Re0();
        }
        return new BizApiRecorderFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        long jLongValue;
        if (C699960RQx.LJ) {
            Lazy lazy = RecordTaskManager.LIZ;
            jLongValue = ((Number) RecordTaskManager.LIZ.getValue()).longValue();
        } else {
            jLongValue = 200;
        }
        return Long.valueOf(jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(AVServiceImpl.LIZIZ().avSettingsService().enableTaskDegradationOpti());
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Lazy lazy = RecordTaskManager.LIZ;
        final Looper looper = ((HandlerThread) RecordTaskManager.LIZJ.getValue()).getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0Rf8
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looper);
                Intrinsics.checkNotNullParameter(looper, "looper");
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                RecordTaskManager.WorkSignal workSignal = RecordTaskManager.WorkSignal.TASK_EXEC;
                if (i == workSignal.ordinal()) {
                    Lazy lazy2 = RecordTaskManager.LIZ;
                    ITask iTask = (ITask) ((ConcurrentLinkedDeque) RecordTaskManager.LJ.getValue()).poll();
                    if (iTask != null) {
                        iTask.run();
                        Handler handler = (Handler) RecordTaskManager.LJI.getValue();
                        Message messageObtain = Message.obtain();
                        messageObtain.what = workSignal.ordinal();
                        handler.sendMessageDelayed(messageObtain, ((Number) RecordTaskManager.LIZ.getValue()).longValue());
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "RecordTaskManager$workerHandler$2_invoke");
        return (HandlerC705510Rf8) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "CameraPreloadTask";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_record_vboost", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        RecordFirstFrameBoostConfig recordFirstFrameBoostConfig = RecordFirstFrameBoostAB.LIZ;
        RecordFirstFrameBoostConfig recordFirstFrameBoostConfig2 = (RecordFirstFrameBoostConfig) aBManager.getValueSafely(true, "record_first_frame_boost_config", 31744, RecordFirstFrameBoostConfig.class, recordFirstFrameBoostConfig);
        if (recordFirstFrameBoostConfig2 == null) {
            RecordFirstFrameBoostConfig recordFirstFrameBoostConfig3 = RecordFirstFrameBoostAB.LIZ;
            return recordFirstFrameBoostConfig;
        }
        return recordFirstFrameBoostConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("social_text_popover_duration_in_ms", PageSessionHandleDelay.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_upload_sticker_bar_material_count", 60));
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        EffectMemoryPreloadConfigModel effectMemoryPreloadConfigModel = EffectMemoryPreloadConfig.LIZ;
        EffectMemoryPreloadConfigModel effectMemoryPreloadConfigModel2 = (EffectMemoryPreloadConfigModel) aBManager.getValueSafely(true, "effect_memory_preload_config", 31744, EffectMemoryPreloadConfigModel.class, effectMemoryPreloadConfigModel);
        if (effectMemoryPreloadConfigModel2 == null) {
            EffectMemoryPreloadConfigModel effectMemoryPreloadConfigModel3 = EffectMemoryPreloadConfig.LIZ;
            return effectMemoryPreloadConfigModel;
        }
        return effectMemoryPreloadConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_effect_memory_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "opt_first_effect_memory_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z;
        Lazy lazy = OptFirstEffectMemoryPreload.LIZ;
        if (((Boolean) OptFirstEffectMemoryPreload.LIZIZ.getValue()).booleanValue() && EnableEffectMemoryPreload.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "scan_ui_tag_tool_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        int i;
        if (SlideSlipBottomStickerExperiment.LIZIZ().LJFF()) {
            i = 6;
        } else {
            i = 5;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "slide_slip_auto_use_last_effect_after_cancel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "slide_slip_master_config", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_template_material_proceed_edit", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_template_material_panel_show_cursor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_template_material_proceed_edit_support_album", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_generic_template_material_reorder", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_template_follow_shoot_support_live_photo", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_template_edit_interactive_simplify", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_split_shoot_time_toolbar_experiment", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "toolbar_optim_show_more_with_shadow", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "studio_optim_sidebar_record_max_item_count", 31744, 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            ((C0S6X) ServiceManager.get().getService(C0S6X.class)).LIZIZ(topActivity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            ((C0S6X) ServiceManager.get().getService(C0S6X.class)).LIZIZ(topActivity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            ((C0S6X) ServiceManager.get().getService(C0S6X.class)).LIZIZ(topActivity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(new C2301231Eve());
            i++;
        } while (i < 5);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Lazy lazy = MusicEntranceVolumeTipsFrequency.LIZ;
        return Long.valueOf(((Number) MusicEntranceVolumeTipsFrequency.LIZ.getValue()).intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return new C691690Qxw(new C693630R2o(null), new JediBooleanEvent(false), Boolean.TRUE, new JediBooleanEvent(false), null, 0 == true ? 1 : 0, 8161);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "visual_search_scan_opt_network", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "init_vesdk_in_choose_photo", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mob_mv_type_unified_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(DefaultSchedules.LIZ);
        builderNewBuilder.LIZIZ = "import-pipeline-background";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$822(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return (List) ABManager.getInstance().getValueSafely(true, "edit_page_support_slide_effect_block_by_shoot_way", 31744, List.class, EditPageSlideSlipEffectShootWayBlockList.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$823(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_album_auto_film_data_count", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$824(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return CollectionsKt__CollectionsKt.arrayListOf("slide_left", "slide_right", "slide_up", "click_entrance", "single_tap", "auto_open", "click_more");
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(1);
        builderNewBuilder.LIZIZ = "import-pipeline-compile";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$831(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "edit-next-task-launch-pool";
        builderNewBuilder.nThread(1);
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$832(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "text_mode_is_open_snapshot_async_not_in_publish", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(2);
        builderNewBuilder.LIZIZ = "import-pipeline-extract-feature";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$845(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        String strLIZJ = CreativeNetworkFactory.LIZJ();
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new TeenMusicInterceptor());
        return (RecommendMusicApi) CreativeNetworkFactory.LIZ(strLIZJ, RecommendMusicApi.class, 1118, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$846(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        RecommendMusicModule recommendMusicModule = RecommendMusicModule.LIZ;
        recommendMusicModule.getClass();
        RecommendMusicApi recommendMusicApi = (RecommendMusicApi) RecommendMusicModule.LIZIZ.getValue();
        RenamedLruCache<String, C0RGI> renamedLruCache = RecommendMusicModule.LJ;
        recommendMusicModule.getClass();
        return new C0RGM(recommendMusicApi, renamedLruCache, RecommendMusicModule.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(DefaultSchedules.LIZ);
        builderNewBuilder.LIZIZ = "import-pipeline-io";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(2);
        builderNewBuilder.LIZIZ = "import-pipeline-recommend-frame";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$862(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        InterfaceC699930RQu logger;
        CukaieManifest cukaieManifest = CukaieManifest.LIZ;
        cukaieManifest.getClass();
        InterfaceC700950RUs interfaceC700950RUs = (InterfaceC700950RUs) CukaieManifest.LJIIJ.getValue(cukaieManifest, CukaieManifest.LIZIZ[8]);
        if (interfaceC700950RUs == null || (logger = interfaceC700950RUs.getLogger()) == null) {
            return C700910RUo.LIZ;
        }
        return logger;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_enable_tarot_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "visual_search_scan_opt_network_time", 31744, 8000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C1A31 c1a31 = new C1A31();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        c1a31.setContext(applicationLIZIZ);
        return c1a31;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(AlbumExecutors.LIZ);
        builderNewBuilder.LIZIZ = "av-background";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.nThread(1);
        builderNewBuilder.LIZIZ = "av-serial";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z;
        if (((Number) OpenOptimizeCreateAlbumView.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(0, AlbumBitmapProcessors.TopBottomBlackProcessors.LIZ);
        linkedHashMap.put(90, AlbumBitmapProcessors.TopBottomBlackProcessors.LIZIZ);
        linkedHashMap.put(180, AlbumBitmapProcessors.TopBottomBlackProcessors.LIZJ);
        linkedHashMap.put(270, AlbumBitmapProcessors.TopBottomBlackProcessors.LIZLLL);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628525a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        C0GU1 c0gu1LIZIZ;
        if (SettingsManager.getInstance().getBooleanValue("scan_preload_reuse_ep", true)) {
            c0gu1LIZIZ = EffectPlatformExtension.LIZLLL();
        } else {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
        }
        C1F9G c1f9g = new C1F9G(c0gu1LIZIZ, C697550RHq.LIZ, C698490RLg.LIZ);
        C698830RMo.LIZ.put(c1f9g.LJIIIIZZ.getNickname(), c1f9g);
        c1f9g.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        FragmentActivity fragmentActivity;
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
            try {
                ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(fragmentActivity).LJFF();
                if (objectContainerLJFF != null) {
                    return (VideoPublishEditModel) objectContainerLJFF.LJII(null, VideoPublishEditModel.class);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.vid41", "fincuedmod", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628501a";
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628408a";
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47902081a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C0QUJ c0quj = AlbumSearchConfig.LIZ;
            C0QUJ c0quj2 = (C0QUJ) aBManager.getValueSafely(true, "album_search_config", 31744, C0QUJ.class, c0quj);
            if (c0quj2 != null) {
                return c0quj2;
            }
            return c0quj;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.AlbumSearchConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return AlbumSearchConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        int i;
        if (EnableRecordEffectIconOpti.LIZ(1024)) {
            i = 60000;
        } else if (EnableRecordEffectIconOpti.LIZ(2048)) {
            i = 360000;
        } else if (EnableRecordEffectIconOpti.LIZ(4096)) {
            i = 720000;
        } else if (EnableRecordEffectIconOpti.LIZ(8192)) {
            i = 1440000;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C698000RJj c698000RJj = RecordTakePhotoWithRetry.LIZ;
            C698000RJj c698000RJj2 = (C698000RJj) aBManager.getValueSafely(true, "record_take_photo_with_retry", 31744, C698000RJj.class, c698000RJj);
            if (c698000RJj2 != null) {
                return c698000RJj2;
            }
            return c698000RJj;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.RecordTakePhotoWithRetry$retryConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return RecordTakePhotoWithRetry.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean albumScanPermissionEnable;
        boolean z = true;
        try {
            albumScanPermissionEnable = SettingServiceImpl.LIZ().getAlbumScanPermissionEnable();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.TemplateFollowSupportCropHighLightTime$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            albumScanPermissionEnable = true;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "template_follow_support_crop_high_light_time", 31744, false) || !albumScanPermissionEnable || !CreateEnableTemplate.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean booleanValue = false;
        if (((Boolean) ToolsPresetAlbumSmartVideoConfig.LIZ.getValue()).booleanValue()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "tools_album_auto_film_close_one_key_mv", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            return (C0B9D) SettingsManager.getInstance().getValueSafely("jx_publish_support_shoot_way", C0B9D.class, JxUploadTabSupportShootWaySettings.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.jin1.JxUploadTabSupportShootWaySettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C0B9D c0b9d = JxUploadTabSupportShootWaySettings.LIZ;
            return JxUploadTabSupportShootWaySettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_vision_scan_new_camera_enable", 31744, 0);
        SearchVisionScanNewCameraEnable.INSTANCE.getClass();
        if (intValue != SearchVisionScanNewCameraEnable.LIZ || !SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_vision_scan_new_graph_trigger", 31744, 0);
        SearchVisionScanNewGraphTrigger.INSTANCE.getClass();
        if (intValue != SearchVisionScanNewGraphTrigger.LIZ || !SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0QOY[] c0qoyArr = TemplateSlotHintStringConfig.LIZ;
            C0QOY[] c0qoyArr2 = (C0QOY[]) settingsManager.getValueSafely("template_slot_hint_string_config", C0QOY[].class, c0qoyArr);
            if (c0qoyArr2 == null) {
                C0QOY[] c0qoyArr3 = TemplateSlotHintStringConfig.LIZ;
                return c0qoyArr;
            }
            return c0qoyArr2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.TemplateSlotHintStringConfig$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C0QOY[] c0qoyArr4 = TemplateSlotHintStringConfig.LIZ;
            return TemplateSlotHintStringConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = AccountOverseaOtherLoginUIOptExp.LIZ;
        List<String> list2 = (List) aBManager.getValueSafely(true, "account_sms_panel_oversea_third_layout_list", 31744, List.class, list);
        if (list2 != null) {
            list = list2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("实验曝光 ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
        AccountLog.LIZJ("oversea_login_ui", StringBuilderCache.release(sb));
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C700890RUm c700890RUm = RecordCKBeautyExperiment.LIZ;
            C700890RUm c700890RUm2 = (C700890RUm) settingsManager.getValueSafely("record_ck_beauty_refactoring", C700890RUm.class, c700890RUm);
            if (c700890RUm2 == null) {
                C700890RUm c700890RUm3 = RecordCKBeautyExperiment.LIZ;
                return c700890RUm;
            }
            return c700890RUm2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ckb1.RecordCKBeautyExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C700890RUm c700890RUm4 = RecordCKBeautyExperiment.LIZ;
            return RecordCKBeautyExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C707540RiP c707540RiP = RecordGestureOptimizeExperiment.LIZ;
            C707540RiP c707540RiP2 = (C707540RiP) settingsManager.getValueSafely("tools_record_gesture_config", C707540RiP.class, c707540RiP);
            if (c707540RiP2 == null) {
                C707540RiP c707540RiP3 = RecordGestureOptimizeExperiment.LIZ;
                return c707540RiP;
            }
            return c707540RiP2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ges.RecordGestureOptimizeExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C707540RiP c707540RiP4 = RecordGestureOptimizeExperiment.LIZ;
            return RecordGestureOptimizeExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        FlashMobInteractStickerViewNew flashMobInteractStickerViewNew = new FlashMobInteractStickerViewNew(applicationLIZIZ, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(flashMobInteractStickerViewNew, new FrameLayout.LayoutParams(-2, -2));
        flashMobInteractStickerViewNew.setClipChildren(false);
        flashMobInteractStickerViewNew.setClipToPadding(false);
        FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
        flashMobInteractStickerViewNew.setScaleX(companion.getActualDefaultScale());
        flashMobInteractStickerViewNew.setScaleY(companion.getActualDefaultScale());
        return flashMobInteractStickerViewNew;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        FlashMobInteractStickerViewNew flashMobInteractStickerViewNew = new FlashMobInteractStickerViewNew(applicationLIZIZ, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(flashMobInteractStickerViewNew, new FrameLayout.LayoutParams(-2, -2));
        flashMobInteractStickerViewNew.setClipChildren(false);
        flashMobInteractStickerViewNew.setClipToPadding(false);
        FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
        flashMobInteractStickerViewNew.setScaleX(companion.getActualDefaultScale());
        flashMobInteractStickerViewNew.setScaleY(companion.getActualDefaultScale());
        return flashMobInteractStickerViewNew;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C697300RGr c697300RGr = StickerRecordComponentOptimizeConfig.LIZ;
            C697300RGr c697300RGr2 = (C697300RGr) settingsManager.getValueSafely("tools_record_sticker_ui_component_config", C697300RGr.class, c697300RGr);
            if (c697300RGr2 == null) {
                C697300RGr c697300RGr3 = StickerRecordComponentOptimizeConfig.LIZ;
                return c697300RGr;
            }
            return c697300RGr2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.cam1.StickerRecordComponentOptimizeConfig$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C697300RGr c697300RGr4 = StickerRecordComponentOptimizeConfig.LIZ;
            return StickerRecordComponentOptimizeConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        long j;
        if (C699960RQx.LJFF) {
            j = 1000;
        } else {
            Lazy lazy = RecordTaskManager.LIZ;
            if (((Boolean) RecordTaskManager.LJII.getValue()).booleanValue()) {
                j = 500;
            } else {
                j = 100;
            }
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0ROV c0rov = StickerBeautyFilterIntensityExperiment.LIZ;
            C0ROV c0rov2 = (C0ROV) settingsManager.getValueSafely("tool_prop_beauty_filter_intensity_config", C0ROV.class, c0rov);
            if (c0rov2 == null) {
                C0ROV c0rov3 = StickerBeautyFilterIntensityExperiment.LIZ;
                return c0rov;
            }
            return c0rov2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.bea.StickerBeautyFilterIntensityExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C0ROV c0rov4 = StickerBeautyFilterIntensityExperiment.LIZ;
            return StickerBeautyFilterIntensityExperiment.LIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$669(kotlin.jvm.internal.AFLambdaS314S0000000_16 r3) {
        /*
            com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfigModel r0 = com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfig.LIZ()
            int r0 = r0.getMinDeviceMemoryAllMB()
            if (r0 <= 0) goto L24
            android.content.Context r0 = X.C765500Tth.LIZIZ()
            long r2 = X.C0SAL.LIZ(r0)
            r0 = 1024(0x400, float:1.435E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            long r2 = r2 / r0
            int r1 = (int) r2
            if (r1 <= 0) goto L2a
            com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfigModel r0 = com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfig.LIZ()
            int r0 = r0.getMinDeviceMemoryAllMB()
            if (r1 <= r0) goto L2a
        L24:
            r0 = 1
        L25:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2a:
            r0 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS314S0000000_16.invoke$669(kotlin.jvm.internal.AFLambdaS314S0000000_16):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        boolean z;
        if (((Boolean) EnableEffectMemoryPreload.LIZIZ.getValue()).booleanValue() && ((Boolean) EffectMemoryPreloadConfig.LIZJ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C707040Rhb c707040Rhb = StickerPresetOptimizeExperiment.LIZ;
            C707040Rhb c707040Rhb2 = (C707040Rhb) settingsManager.getValueSafely("sticker_optimize_fetch_error", C707040Rhb.class, c707040Rhb);
            if (c707040Rhb2 == null) {
                C707040Rhb c707040Rhb3 = StickerPresetOptimizeExperiment.LIZ;
                return c707040Rhb;
            }
            return c707040Rhb2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.preset.presetOpti.StickerPresetOptimizeExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C707040Rhb c707040Rhb4 = StickerPresetOptimizeExperiment.LIZ;
            return StickerPresetOptimizeExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C706930RhQ c706930RhQ = SlideSlipBottomStickerExperiment.LIZ;
            C706930RhQ c706930RhQ2 = (C706930RhQ) settingsManager.getValueSafely("sticker_bottom_slide_slip", C706930RhQ.class, c706930RhQ);
            if (c706930RhQ2 == null) {
                C706930RhQ c706930RhQ3 = SlideSlipBottomStickerExperiment.LIZ;
                return c706930RhQ;
            }
            return c706930RhQ2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.sli3.con1.SlideSlipBottomStickerExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C706930RhQ c706930RhQ4 = SlideSlipBottomStickerExperiment.LIZ;
            return SlideSlipBottomStickerExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        int i = 0;
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            float f = 1.15f;
            if (LargeFontModeService.LIZ().getFontMode().getFontScale() < 1.15f) {
                f = 1.0f;
            }
            i = (int) (f * 76.0f);
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0RUB c0rub = ExternalOpacityExperiment.LIZ;
            C0RUB c0rub2 = (C0RUB) settingsManager.getValueSafely("tool_prop_external_g_opacity", C0RUB.class, c0rub);
            if (c0rub2 == null) {
                C0RUB c0rub3 = ExternalOpacityExperiment.LIZ;
                return c0rub;
            }
            return c0rub2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.opacity.ExternalOpacityExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C0RUB c0rub4 = ExternalOpacityExperiment.LIZ;
            return ExternalOpacityExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Scan scan;
        try {
            C1776050wD2.LIZ.getClass();
            scan = ILASDKImpl.LJIIIIZZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ila.ComplianceEventListener$onGuestModeChangeEvent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1776240wDL.LIZJ.LJI("ComplianceEventListener", e);
        }
        if (scan != null) {
            scan.CancelAllTask();
            return Unit.INSTANCE;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Scan scan;
        try {
            C1776050wD2.LIZ.getClass();
            scan = ILASDKImpl.LJIIIIZZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ila.ComplianceEventListener$onTeenModeChangeEvent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1776240wDL.LIZJ.LJI("ComplianceEventListener", e);
        }
        if (scan != null) {
            scan.CancelAllTask();
            return Unit.INSTANCE;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$830(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "edit-next-task-pool";
        builderNewBuilder.nThread(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)));
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$836(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        FlashMobInteractStickerViewNew flashMobInteractStickerViewNew = new FlashMobInteractStickerViewNew(applicationLIZIZ, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(flashMobInteractStickerViewNew, new FrameLayout.LayoutParams(-2, -2));
        flashMobInteractStickerViewNew.setClipChildren(false);
        flashMobInteractStickerViewNew.setClipToPadding(false);
        FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
        flashMobInteractStickerViewNew.setScaleX(companion.getActualDefaultScale());
        flashMobInteractStickerViewNew.setScaleY(companion.getActualDefaultScale());
        return flashMobInteractStickerViewNew;
    }

    public static /* bridge */ /* synthetic */ Object invoke$856(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        UIEvent uIEvent = new UIEvent(15);
        Boolean bool = Boolean.FALSE;
        return new C694830R7e(false, uIEvent, new UIEvent(bool), new UIEvent(bool), new UIEvent(Boolean.TRUE), new UIEvent(bool), new UIEvent(bool), new UIEvent("16:9"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, AlbumBitmapProcessors.RotateProcessors.LIZ), TuplesKt.to(90, AlbumBitmapProcessors.RotateProcessors.LIZIZ), TuplesKt.to(180, AlbumBitmapProcessors.RotateProcessors.LIZJ), TuplesKt.to(270, AlbumBitmapProcessors.RotateProcessors.LIZLLL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        SparseArray sparseArray = new SparseArray();
        Application application = MediaModelObjectPool.c;
        sparseArray.put(R.string.__res_0x7f112387, application.getString(R.string.__res_0x7f112387));
        sparseArray.put(R.string.__res_0x7f11239a, application.getString(R.string.__res_0x7f11239a));
        sparseArray.put(R.string.__res_0x7f1123ab, application.getString(R.string.__res_0x7f1123ab));
        sparseArray.put(R.string.__res_0x7f1123aa, application.getString(R.string.__res_0x7f1123aa));
        sparseArray.put(R.string.__res_0x7f1123a8, application.getString(R.string.__res_0x7f1123a8));
        sparseArray.put(R.string.__res_0x7f1123ae, application.getString(R.string.__res_0x7f1123ae));
        sparseArray.put(R.string.__res_0x7f1123a7, application.getString(R.string.__res_0x7f1123a7));
        sparseArray.put(R.string.__res_0x7f112399, application.getString(R.string.__res_0x7f112399));
        sparseArray.put(R.string.__res_0x7f112384, application.getString(R.string.__res_0x7f112384));
        sparseArray.put(R.string.__res_0x7f112380, application.getString(R.string.__res_0x7f112380));
        sparseArray.put(R.string.__res_0x7f11238d, application.getString(R.string.__res_0x7f11238d));
        return sparseArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C0QPB[]{new C0QPB() { // from class: X.0QP0
            @Override // X.C0QPB
            public final String getTag() {
                return "IMShootTogetherRecordComponent";
            }

            @Override // X.C0QPB
            public final void LIZ(AttachOption attachOption, C692300Qyv c692300Qyv, AlsComponentBuilder diContainer, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                Intrinsics.checkNotNullParameter(attachOption, "attachOption");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                AttachOption attachOption2 = AttachOption.IMMEDIATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register component ");
                sb.append(IMShootTogetherRecordComponent.class.getName());
                sb.append(" api ");
                sb.append(C0QP9.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb));
                diContainer.LIZ.LIZ(null, attachOption2, null, C0QP9.class, IMShootTogetherRecordComponent.class, new ALambdaS239S0300000_16(new C0GW1(), diContainer, parentScene, 128));
            }
        }, new C0QPB() { // from class: X.0QP2
            @Override // X.C0QPB
            public final String getTag() {
                return "IMRecognizeSenseRecordComponent";
            }

            @Override // X.C0QPB
            public final void LIZ(AttachOption attachOption, C692300Qyv c692300Qyv, AlsComponentBuilder diContainer, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                Intrinsics.checkNotNullParameter(attachOption, "attachOption");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                AttachOption attachOption2 = AttachOption.IMMEDIATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register component ");
                sb.append(IMRecognizeSenseRecordComponent.class.getName());
                sb.append(" api ");
                sb.append(C0QP8.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb));
                diContainer.LIZ.LIZ(null, attachOption2, null, C0QP8.class, IMRecognizeSenseRecordComponent.class, new ALambdaS239S0300000_16(new C0GW1(), diContainer, parentScene, NitaOptAB.OPEN_ALL));
            }
        }, new C0QPB() { // from class: X.0QP1
            @Override // X.C0QPB
            public final String getTag() {
                return "aicreation_record_hint_component";
            }

            @Override // X.C0QPB
            public final void LIZ(AttachOption attachOption, C692300Qyv c692300Qyv, AlsComponentBuilder diContainer, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                Intrinsics.checkNotNullParameter(attachOption, "attachOption");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                AttachOption attachOption2 = AttachOption.IMMEDIATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register component ");
                sb.append(AICreationRecordHintComponent.class.getName());
                sb.append(" api ");
                sb.append(C0QP7.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb));
                diContainer.LIZ.LIZ(null, attachOption2, null, C0QP7.class, AICreationRecordHintComponent.class, new ALambdaS239S0300000_16(new C0GW1(), diContainer, parentScene, 83));
            }
        }, new C0QPB() { // from class: X.0QP6
            @Override // X.C0QPB
            public final String getTag() {
                return "comment_camera_custom_component";
            }

            @Override // X.C0QPB
            public final void LIZ(AttachOption attachOption, C692300Qyv c692300Qyv, AlsComponentBuilder diContainer, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                Intrinsics.checkNotNullParameter(attachOption, "attachOption");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                AttachOption attachOption2 = AttachOption.IMMEDIATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register component ");
                sb.append(C0L2K.class.getName());
                sb.append(" api ");
                sb.append(C0L2L.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb));
                diContainer.LIZ.LIZ(null, attachOption2, null, C0L2L.class, C0L2K.class, new ALambdaS235S0300000_12(new C0GW1(), diContainer, parentScene, 61));
            }
        }, new C0QPB() { // from class: X.0QnG
            @Override // X.C0QPB
            public final String getTag() {
                return "social_camera_custom_component";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r11v4, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r11v5, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r11v6, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r11v9, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v17, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v7, types: [java.util.List] */
            @Override // X.C0QPB
            public final void LIZ(AttachOption attachOption, C692300Qyv c692300Qyv, AlsComponentBuilder diContainer, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
                boolean z;
                ISocialCameraRuntimeFlavorService iSocialCameraRuntimeFlavorServiceLIZIZ;
                ?? EmptyList;
                ?? EmptyList2;
                ?? EmptyList3;
                ?? EmptyList4;
                AttachOption attachOption2;
                C692300Qyv c692300Qyv2;
                AttachOption attachOption3;
                C692300Qyv c692300Qyv3;
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                Intrinsics.checkNotNullParameter(attachOption, "attachOption");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
                boolean zLIZIZ = c2252381Cz3.LIZIZ().LIZIZ();
                if (C0LPD.LIZIZ.LIZ()) {
                    if (zLIZIZ) {
                        attachOption3 = attachOption;
                        c692300Qyv3 = c692300Qyv;
                    } else {
                        attachOption3 = AttachOption.IMMEDIATE;
                        c692300Qyv3 = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("register component ");
                    sb.append(SlideFilterGuideComponent.class.getName());
                    sb.append(" api ");
                    sb.append(InterfaceC685090QnI.class.getName());
                    C2269431DlS.LIZ(StringBuilderCache.release(sb));
                    diContainer.LIZ.LIZ(null, attachOption3, c692300Qyv3, InterfaceC685090QnI.class, SlideFilterGuideComponent.class, new ALambdaS239S0300000_16(new C0GW1(), diContainer, parentScene, 244));
                }
                if (C701330RWe.LJIIZILJ(shortVideoContext)) {
                    FeatureCameraTab featureCameraTabLJIIJ = C701330RWe.LJIIJ(shortVideoContext);
                    if (featureCameraTabLJIIJ == null || !featureCameraTabLJIIJ.containsMode(CameraShootMode.SHOOT_MODE_STORY_TEXT.getLabel())) {
                        return;
                    }
                    String strLJJJLIIL = C701330RWe.LJJJLIIL(shortVideoContext);
                    if (strLJJJLIIL == null) {
                        strLJJJLIIL = "";
                    }
                    C684930Qn2 c684930Qn2LJ = c2252381Cz3.LIZIZ().LJ();
                    String simpleName = C0QRB.class.getSimpleName();
                    List<String> listLIZJ = c684930Qn2LJ.LIZJ();
                    if (listLIZJ != null) {
                        EmptyList3 = new ArrayList();
                        for (Object obj : listLIZJ) {
                            if (obj != null) {
                                EmptyList3.add(obj);
                            }
                        }
                    } else {
                        EmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> listLIZ = c684930Qn2LJ.LIZ();
                    if (listLIZ != null) {
                        EmptyList4 = new ArrayList();
                        for (Object obj2 : listLIZ) {
                            if (obj2 != null) {
                                EmptyList4.add(obj2);
                            }
                        }
                    } else {
                        EmptyList4 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (c684930Qn2LJ.LIZIZ() && ((EmptyList3.isEmpty() || EmptyList3.contains(strLJJJLIIL)) && (EmptyList4.isEmpty() || !EmptyList4.contains(simpleName)))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("register component ");
                        sb2.append(C0QRB.class.getName());
                        sb2.append(" api ");
                        sb2.append(InterfaceC421930GZo.class.getName());
                        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
                        z = false;
                        diContainer.LIZ.LIZ(null, attachOption, c692300Qyv, InterfaceC421930GZo.class, C0QRB.class, new ALambdaS489S0200000_16(new C0GW1(), diContainer, 272));
                    } else {
                        z = false;
                        AttachOption attachOption4 = AttachOption.IMMEDIATE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("register component ");
                        sb3.append(C0QRB.class.getName());
                        sb3.append(" api ");
                        sb3.append(InterfaceC421930GZo.class.getName());
                        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
                        diContainer.LIZ.LIZ(null, attachOption4, null, InterfaceC421930GZo.class, C0QRB.class, new ALambdaS489S0200000_16(new C0GW1(), diContainer, 273));
                    }
                    if (C2252381Cz3.LIZIZ.LIZIZ().LJIIL()) {
                        C2269431DlS.LIZ("register component " + InfiniSocialTextPreOpenComponent.class.getName() + " api " + InterfaceC421850GZg.class.getName());
                        diContainer.LIZ.LIZ(null, attachOption, c692300Qyv, InterfaceC421850GZg.class, InfiniSocialTextPreOpenComponent.class, new ALambdaS482S0200000_9(new C0GW1(), diContainer, 122));
                    }
                    CameraShootMode cameraShootMode = shortVideoContext.C2;
                    CameraShootMode cameraShootMode2 = CameraShootMode.SHOOT_MODE_STORY_TEXT;
                    if (cameraShootMode != cameraShootMode2 && !zLIZIZ) {
                        attachOption2 = attachOption;
                    } else {
                        attachOption2 = AttachOption.IMMEDIATE;
                    }
                    if (cameraShootMode != cameraShootMode2 && !zLIZIZ) {
                        c692300Qyv2 = c692300Qyv;
                    } else {
                        c692300Qyv2 = null;
                    }
                    C2269431DlS.LIZ("register component " + SocialTextShootModeComponent.class.getName() + " api " + InterfaceC685080QnH.class.getName());
                    diContainer.LIZ.LIZ(null, attachOption2, c692300Qyv2, InterfaceC685080QnH.class, SocialTextShootModeComponent.class, new ALambdaS94S0400000_16(new C0GW1(), diContainer, cameraShootMode2, parentScene, 39));
                } else {
                    z = false;
                }
                if (C0RE4.LJIJJ(shortVideoContext, true) && C0RE4.LJIILL(shortVideoContext)) {
                    String strLJJJLIIL2 = C701330RWe.LJJJLIIL(shortVideoContext);
                    if (strLJJJLIIL2 == null) {
                        strLJJJLIIL2 = "";
                    }
                    C684930Qn2 c684930Qn2LJ2 = C2252381Cz3.LIZIZ.LIZIZ().LJ();
                    String simpleName2 = RecordRatioEffectComponent.class.getSimpleName();
                    List<String> listLIZJ2 = c684930Qn2LJ2.LIZJ();
                    if (listLIZJ2 != null) {
                        EmptyList = new ArrayList();
                        for (Object obj3 : listLIZJ2) {
                            if (obj3 != null) {
                                EmptyList.add(obj3);
                            }
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> listLIZ2 = c684930Qn2LJ2.LIZ();
                    if (listLIZ2 != null) {
                        EmptyList2 = new ArrayList();
                        for (Object obj4 : listLIZ2) {
                            if (obj4 != null) {
                                EmptyList2.add(obj4);
                            }
                        }
                    } else {
                        EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (c684930Qn2LJ2.LIZIZ() && ((EmptyList.isEmpty() || EmptyList.contains(strLJJJLIIL2)) && (EmptyList2.isEmpty() || !EmptyList2.contains(simpleName2)))) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("register component ");
                        sb4.append(RecordRatioEffectComponent.class.getName());
                        sb4.append(" api ");
                        sb4.append(InterfaceC685100QnJ.class.getName());
                        C2269431DlS.LIZ(StringBuilderCache.release(sb4));
                        diContainer.LIZ.LIZ(null, attachOption, c692300Qyv, InterfaceC685100QnJ.class, RecordRatioEffectComponent.class, new ALambdaS489S0200000_16(new C0GW1(), diContainer, 274));
                    } else {
                        AttachOption attachOption5 = AttachOption.IMMEDIATE;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("register component ");
                        sb5.append(RecordRatioEffectComponent.class.getName());
                        sb5.append(" api ");
                        sb5.append(InterfaceC685100QnJ.class.getName());
                        C2269431DlS.LIZ(StringBuilderCache.release(sb5));
                        diContainer.LIZ.LIZ(null, attachOption5, null, InterfaceC685100QnJ.class, RecordRatioEffectComponent.class, new ALambdaS489S0200000_16(new C0GW1(), diContainer, 271));
                    }
                }
                if (((Boolean) CameraFirstFrameAddRatioParamSetting.LIZ.getValue()).booleanValue()) {
                    AttachOption attachOption6 = AttachOption.IMMEDIATE;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("register component ");
                    sb6.append(SocialRecordRatioMobComponent.class.getName());
                    sb6.append(" api ");
                    sb6.append(InterfaceC685060QnF.class.getName());
                    C2269431DlS.LIZ(StringBuilderCache.release(sb6));
                    diContainer.LIZ.LIZ(null, attachOption6, null, InterfaceC685060QnF.class, SocialRecordRatioMobComponent.class, new ALambdaS489S0200000_16(new C0GW1(), diContainer, 270));
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialCameraRuntimeFlavorService.class, z);
                if (serviceFromMap != null) {
                    iSocialCameraRuntimeFlavorServiceLIZIZ = (ISocialCameraRuntimeFlavorService) serviceFromMap;
                } else {
                    iSocialCameraRuntimeFlavorServiceLIZIZ = DefaultSocialCameraRuntimeFlavorService.LIZIZ();
                }
                if (iSocialCameraRuntimeFlavorServiceLIZIZ != null) {
                    iSocialCameraRuntimeFlavorServiceLIZIZ.LIZ(attachOption, diContainer, parentScene, shortVideoContext);
                }
            }
        }, new C0QPB() { // from class: X.0QP4
            @Override // X.C0QPB
            public final String getTag() {
                return "life_comment_camera_tips";
            }

            @Override // X.C0QPB
            public final void LIZ(AttachOption attachOption, C692300Qyv c692300Qyv, AlsComponentBuilder diContainer, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                Intrinsics.checkNotNullParameter(attachOption, "attachOption");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                AttachOption attachOption2 = AttachOption.IMMEDIATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register component ");
                sb.append(C0L2M.class.getName());
                sb.append(" api ");
                sb.append(C0L2N.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb));
                diContainer.LIZ.LIZ(null, attachOption2, null, C0L2N.class, C0L2M.class, new ALambdaS235S0300000_12(new C0GW1(), diContainer, parentScene, 62));
            }
        }, new C0QPB() { // from class: X.0QP3
            @Override // X.C0QPB
            public final String getTag() {
                return "IMSocialSpecialEffectRecordComponent";
            }

            @Override // X.C0QPB
            public final void LIZ(AttachOption attachOption, C692300Qyv c692300Qyv, AlsComponentBuilder diContainer, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
                BizData bizData;
                InfiniIMShareModel infiniIMShareModel;
                BizDataCompat bizDataCompat;
                Map<PassDataType, ComposerPassData> composerPassData;
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                Intrinsics.checkNotNullParameter(attachOption, "attachOption");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                Creation creation = shortVideoContext.U6;
                ComposerPassData composerPassData2 = null;
                if (creation != null) {
                    bizData = creation.getBizData();
                } else {
                    bizData = null;
                }
                if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
                    composerPassData2 = composerPassData.get(PassDataType.IM_SHARE);
                }
                if ((composerPassData2 instanceof InfiniIMShareModel) && (infiniIMShareModel = (InfiniIMShareModel) composerPassData2) != null && infiniIMShareModel.isSocialEffect()) {
                    AttachOption attachOption2 = AttachOption.IMMEDIATE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("register component ");
                    sb.append(IMSocialSpecificRecordComponent.class.getName());
                    sb.append(" api ");
                    sb.append(C0QPA.class.getName());
                    C2269431DlS.LIZ(StringBuilderCache.release(sb));
                    diContainer.LIZ.LIZ(null, attachOption2, null, C0QPA.class, IMSocialSpecificRecordComponent.class, new ALambdaS239S0300000_16(new C0GW1(), diContainer, parentScene, 129));
                }
            }
        }, new C0QPB() { // from class: X.0QP5
            @Override // X.C0QPB
            public final String getTag() {
                return "ec_comment_publish_guide";
            }

            @Override // X.C0QPB
            public final void LIZ(AttachOption attachOption, C692300Qyv c692300Qyv, AlsComponentBuilder diContainer, C689640Qud parentScene, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                Intrinsics.checkNotNullParameter(attachOption, "attachOption");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(parentScene, "parentScene");
                AttachOption attachOption2 = AttachOption.IMMEDIATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register component ");
                sb.append(C0L2O.class.getName());
                sb.append(" api ");
                sb.append(C0L2P.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb));
                diContainer.LIZ.LIZ(null, attachOption2, null, C0L2P.class, C0L2O.class, new ALambdaS235S0300000_12(new C0GW1(), diContainer, parentScene, 63));
            }
        }});
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        List listFilterNotNull;
        List<String> listLIZ = C2252381Cz3.LIZIZ.LIZJ().LIZ();
        if (listLIZ != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZ)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (SocialTextBackgroundWrapper.LIZIZ.matcher((String) obj).matches()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(SocialTextBackgroundWrapper.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$840(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) EnableQuickShootOptimizationNeed24.LIZ.getValue()).booleanValue() && C2268221DjV.LIZ().getAccountService().getCurUser().recommendAgeStage > 2) {
            FamiliarRecordPageUtil.LIZJ.getClass();
            arrayList.add(FamiliarRecordPageUtil.LIZLLL);
            arrayList.add(FamiliarRecordPageUtil.LJIIZILJ);
            arrayList.add(FamiliarRecordPageUtil.LJFF);
        } else {
            FamiliarRecordPageUtil.LIZJ.getClass();
            arrayList.add(FamiliarRecordPageUtil.LJFF);
            arrayList.add(FamiliarRecordPageUtil.LIZLLL);
            arrayList.add(FamiliarRecordPageUtil.LJIIZILJ);
        }
        FamiliarRecordPageUtil.LIZJ.getClass();
        arrayList.add(FamiliarRecordPageUtil.LJ);
        return arrayList.toArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Map map = (Map) ABManager.getInstance().getValueSafely(true, "danmaku_velocity_interpolator_by_width", 31744, Map.class, DanmakuVelocityInterpolatorAB.LIZ);
        if (map == null || map.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (TextUtils.isDigitsOnly((CharSequence) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList.add(new C677370Qaq(DimensUtilKt.LIZ(Integer.valueOf(Integer.parseInt((String) entry2.getKey()))), ((Number) entry2.getValue()).floatValue()));
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS69S0000000_16(16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
        int iIntValue = C677030QaI.LIZJ().getFirst().intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ANNUALMEMORIES_");
        sb.append(iIntValue);
        String strRelease = StringBuilderCache.release(sb);
        int iIntValue2 = C677030QaI.LIZJ().getFirst().intValue();
        C676990QaE c676990QaE = new C676990QaE();
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        c676990QaE.LJI = strRelease;
        AlbumType albumType = AlbumType.AnnualMemories;
        Intrinsics.checkNotNullParameter(albumType, "<set-?>");
        c676990QaE.LJFF = albumType;
        Map<SortKey, Boolean> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(SortKey.AssetCreateTime, Boolean.TRUE));
        Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
        c676990QaE.LJII = mapMutableMapOf;
        Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("${year}", String.valueOf(iIntValue2)), TuplesKt.to("${selectNum}", String.valueOf(AnnualMemoryAggregateConfig.LIZ().LJIIJJI())));
        Intrinsics.checkNotNullParameter(mapMutableMapOf2, "<set-?>");
        c676990QaE.LJIIIIZZ = mapMutableMapOf2;
        c676990QaE.LIZJ = false;
        ArrayList<Pair<Long, Long>> arrayList = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.set(iIntValue2, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(1, 1);
        long j = 1000;
        arrayList.add(new Pair<>(Long.valueOf(timeInMillis / j), Long.valueOf((calendar.getTimeInMillis() / j) + 1)));
        c676990QaE.LIZ = arrayList;
        c676990QaE.LJIIIZ = Integer.valueOf(AnnualMemoryAggregateConfig.LIZ().LJIILIIL());
        c676990QaE.LJIIJJI = Integer.valueOf(AnnualMemoryAggregateConfig.LIZ().LJIIIZ());
        return c676990QaE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        Boolean boolValueOf;
        Boolean bool;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Lazy lazy = VideoQualitySetting.LIZ;
            Boolean boolValueOf2 = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_1080p_photo_mv", false));
            VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
            if (videoQualityStrategyLIZ != null) {
                boolValueOf = Boolean.valueOf(videoQualityStrategyLIZ.enable1080pPhotoMv());
            } else {
                boolValueOf = null;
            }
            boolean zLIZ = EnableVideoQualityMigrateByteBenchV3.LIZ();
            if (zLIZ && boolValueOf != null) {
                bool = boolValueOf;
            } else {
                bool = boolValueOf2;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" \nbyteBench enable: ");
            sb.append(zLIZ);
            sb.append(" \n key: ");
            sb.append("enable_1080p_photo_mv");
            sb.append(" \n libraValue: ");
            sb.append(boolValueOf2);
            sb.append(" \n byteBenchValue: ");
            Comparable comparable = boolValueOf;
            if (boolValueOf == null) {
                comparable = "null";
            }
            sb.append(comparable);
            sb.append(" \n FinalValue: ");
            sb.append(bool);
            sb.append(' ');
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            callResult.value = Boolean.valueOf(bool.booleanValue());
        }
        return (Boolean) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS314S0000000_16 aFLambdaS314S0000000_16) {
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(R.layout.__res_0x7f0d01a1), Integer.valueOf(R.layout.__res_0x7f0d4440), Integer.valueOf(R.layout.__res_0x7f0d2e82), Integer.valueOf(R.layout.__res_0x7f0d2e90), Integer.valueOf(R.layout.__res_0x7f0d443b), Integer.valueOf(R.layout.__res_0x7f0d35ac), Integer.valueOf(R.layout.__res_0x7f0d2e8a), Integer.valueOf(R.layout.__res_0x7f0d12be), Integer.valueOf(R.layout.__res_0x7f0d20a5), Integer.valueOf(R.layout.__res_0x7f0d1f33));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d2e9a));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d034d));
        if (StudioCreateCameraSpecificationsRecord.LIZ() && ((Boolean) StudioCreateCameraSpecificationsRecordFirstFrame.LIZ.getValue()).booleanValue()) {
            listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d4443));
            listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d4444));
            listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d4444));
            return listMutableListOf;
        }
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d4445));
        return listMutableListOf;
    }
}
