package kotlin.jvm.internal;

import X.AbstractC20457614uZ;
import X.AnonymousClass1593;
import X.C0HKM;
import X.C14OL;
import X.C14OO;
import X.C14OQ;
import X.C14P2;
import X.C14P8;
import X.C14PB;
import X.C14PC;
import X.C14PE;
import X.C14PF;
import X.C14PK;
import X.C14PT;
import X.C14PU;
import X.C14QF;
import X.C14R2;
import X.C14S1;
import X.C14S2;
import X.C14S9;
import X.C14SR;
import X.C14T0;
import X.C14W7;
import X.C154S;
import X.C158Z;
import X.C16PF;
import X.C1740710vI2;
import X.C1754660veX;
import X.C1831510xeU;
import X.C1857550yKU;
import X.C1IIL;
import X.C20299514Og;
import X.C20299814Oj;
import X.C20301214Ox;
import X.C20301414Oz;
import X.C20304214Qb;
import X.C20306214Qv;
import X.C20308914Rw;
import X.C20325514Yg;
import X.C20345614cV;
import X.C20346914ci;
import X.C20347414cn;
import X.C20352014dX;
import X.C20433714qi;
import X.C20434714qs;
import X.C20436914rE;
import X.C20446014sh;
import X.C20446314sk;
import X.C20451114tW;
import X.C20453214tr;
import X.C20458614uj;
import X.C20460414v1;
import X.C20477714xo;
import X.C20479414y5;
import X.C20480714yI;
import X.C20480814yJ;
import X.C20481614yR;
import X.C20481714yS;
import X.C20481814yT;
import X.C20481914yU;
import X.C205056155n;
import X.C205066155x;
import X.C205139158s;
import X.C2397141Ilx;
import X.C851220XKr;
import X.C887703Se;
import X.HandlerC2357881HBn;
import X.InterfaceC20326114Ym;
import X.InterfaceC20333014aT;
import X.InterfaceC20333514aY;
import X.InterfaceC20335314aq;
import X.InterfaceC20342514c0;
import X.InterfaceC20457214uV;
import X.InterfaceC20459114uo;
import X.InterfaceC20464414vf;
import X.InterfaceC205124158d;
import X.InterfaceC205125158e;
import Y.AConsumerS128S0100000_41;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.basic.performance.log.IMTaskLog;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.monitor.common.performance.Perf;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.yata.common.executor.TaskQueue;
import com.bytedance.android.ec.yata.common.executor.TaskRunner;
import com.bytedance.android.ec.yata.common.executor.YataExecutor;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.initialize.LiveWTO;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.WTOSingleTaskCollection;
import com.bytedance.android.live.initialize.WTOThreadPoolHelper;
import com.bytedance.android.live.initialize.scheduler.WTOSchedulerNotify;
import com.bytedance.android.live.initialize.scheduler.WTOTaskScheduler;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utility.plugin_adapter.IPluginClassFinder;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.wto.IWTOManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.IOOMCallback;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import com.bytedance.ies.im.core.api.exp.IMSdkConversationExtOpAB;
import com.bytedance.ies.im.core.api.exp.IMSdkMsgNotShownFixOpt;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.ies.im.core.api.exp.ImDbEncryptedSetting;
import com.bytedance.ies.im.core.api.exp.OptConfigTypeAdapter;
import com.bytedance.ies.im.core.api.exp.PullConfigAb;
import com.bytedance.ies.im.core.api.exp.PullMsgConfigAb;
import com.bytedance.ies.im.core.exp.ImSdkDbSchemaCheckAndFixSettings;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.im.core.exp.ImSdkThreadMsgInitExperiment;
import com.bytedance.ies.im.core.exp.SDKRequestZTExperiment;
import com.bytedance.ies.im.core.exp.SendMsgWsRetryIntervalExperiment;
import com.bytedance.ies.im.core.exp.SplitDbMigrateSettings;
import com.bytedance.ies.im.core.opt.ImGroupMemberUpdateFetchMinIndexSetting;
import com.bytedance.ies.im.core.opt.SDKHttpConfigExperiment;
import com.bytedance.ies.im.core.opt.SDKRetryConfigExperiment;
import com.bytedance.ies.im.core.opt.SdkOptionsGroupCheckUserInfo;
import com.bytedance.ies.im.core.opt.SdkOptionsTraceConfigSettings;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.ab_settings.ABSettingsValueMemoryCache;
import com.bytedance.im.core.abtest.ConversationExtOpConfig;
import com.bytedance.im.core.abtest.DbSchemaCheckAndFixConfig;
import com.bytedance.im.core.abtest.GroupErrorProcessConfig;
import com.bytedance.im.core.abtest.GroupMemberUpdateFetchMinIndexConfig;
import com.bytedance.im.core.abtest.IMDBReconstructSettingConfig;
import com.bytedance.im.core.abtest.IMMsgEncryptedDBSettingConfig;
import com.bytedance.im.core.abtest.IMSdkFixMsgNotShownConfig;
import com.bytedance.im.core.abtest.PullConfig;
import com.bytedance.im.core.abtest.PullMsgConfig;
import com.bytedance.im.core.abtest.RequestZTConfig;
import com.bytedance.im.core.abtest.SdkOptionsConvLabelConfig;
import com.bytedance.im.core.abtest.SendMsgWsRetryIntervalConfig;
import com.bytedance.im.core.abtest.SplitDbMigrateConfig;
import com.bytedance.im.core.abtest.ThreadMessageInitConfig;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.IMSdkOptionsHttpHostConfig;
import com.bytedance.im.core.client.IMSdkOptionsRetryConfig;
import com.bytedance.im.core.client.IMSdkTraceConfig;
import com.bytedance.im.core.exp.StrategyConfig;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.proto.AuthType;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.sdk.account.monitor.IAccountSdkMonitorService;
import com.bytedance.sdk.account.monitor.MonitorProcessor;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.sync.v4.protocal.BsyncHeader;
import com.bytedance.sync.v4.protocal.BsyncPacket;
import com.bytedance.sync.v4.protocal.BsyncTopic;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.sync.v4.protocal.Ctrl;
import com.bytedance.sync.v4.protocal.Flag;
import com.bytedance.sync.v4.protocal.Reason;
import com.bytedance.sync.v4.protocal.TopicStatus;
import com.bytedance.sync.v4.protocal.TopicType;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogActionExecutorConfig;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.im.platform.PlatformAbility;
import com.ss.android.ecom.pigeon.base.thread.MonitorExecutor$EventThreadFactory;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecomcs.service.EcomcsCSBBoxSyncServiceImpl;
import com.ss.android.ecomcs.service.api.csb.IEcomcsCSBBoxSyncApi;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IMEnterChatServiceLogicDispatchOptExp;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnExperiment;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemenotice.api.NoticeApi;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.back_ground_play.settings.SupportBgConnectionConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.SupportBgConnectionConfigNew;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.report.ab.NewAppsAdConfigExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchDoFrameOptExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchLifeLocationDialogConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadLynxAndroidView;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchCardStatusTriggerRefactorFirstExp;
import com.ss.android.ugc.aweme.dislike.contentpref.ContentPrefNoticeAb;
import com.ss.android.ugc.aweme.dislike.contentpref.ContentPrefNoticeConfig;
import com.ss.android.ugc.aweme.dot.FollowFlowerYellowDotDowngrade;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveStorageCleanAB;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateEmojiDiskOpt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.HotSwitchInActivityTabExp;
import com.ss.android.ugc.aweme.experiment.JITBlockCheckExperiment;
import com.ss.android.ugc.aweme.experiment.ShareCopySortSettings;
import com.ss.android.ugc.aweme.experiment.SkylightBusinessBlacklistSettings;
import com.ss.android.ugc.aweme.experiment.ViewHolderBootPreloadExp;
import com.ss.android.ugc.aweme.experiment.ViewHolderSlidePreloadExp;
import com.ss.android.ugc.aweme.experiment.ViewPagerPopulateOptAB;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.generalpost.CreationFeedCardGeneralPostPreloadTiming;
import com.ss.android.ugc.aweme.feed.adapter.load.LoadFactoryEnum;
import com.ss.android.ugc.aweme.feed.anchor.framework.impl.MLFeedJXAnchorOpt;
import com.ss.android.ugc.aweme.feed.experiment.FeedSurfaceSizeMonitorSettings;
import com.ss.android.ugc.aweme.feed.experiment.SurfaceSizeMonitorConfig;
import com.ss.android.ugc.aweme.feed.mensa.config.LineCountBrandHardAdAB;
import com.ss.android.ugc.aweme.feed.mensa.config.LineCountHardAdAB;
import com.ss.android.ugc.aweme.feed.settings.FeedLiveReserveBottomSettings;
import com.ss.android.ugc.aweme.feed.tag.ab.FeedTagsPrioritySetting;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.HpRenderReqWaitToken;
import com.ss.android.ugc.aweme.homepage.experiment.HpTopTabShowEventAddParamsExp;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotFirstSkyLightShow;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.AnrExceptionConfig;
import com.ss.android.ugc.aweme.im.abtest.IMASRSetting;
import com.ss.android.ugc.aweme.im.abtest.IMAddThreadCountOnScrollSetting;
import com.ss.android.ugc.aweme.im.abtest.IMWeakNetWorkOptExp;
import com.ss.android.ugc.aweme.im.abtest.ImDbSchemaCheckAndRepairConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorSetting;
import com.ss.android.ugc.aweme.im.abtest.ImMessageCardRefreshSetting;
import com.ss.android.ugc.aweme.im.abtest.MonitorConfig;
import com.ss.android.ugc.aweme.im.audiorecord.ABIMAudioKitCrashSetting;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.pushrefresh.IMPushRefreshWsBridge;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMPopViewSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatMarkReadDelayExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingNetWorkExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatThreadPriorityOptExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLandingDSBannerSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShootReplyKConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.SessionCacheExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingEnterPriseChangeNotification;
import com.ss.android.ugc.aweme.im.sdk.abtest.TabPushGuideSettings;
import com.ss.android.ugc.aweme.im.sdk.core.init.HLGImRainBubbleFor2023SpringFestival;
import com.ss.android.ugc.aweme.im.sdk.core.task2.IMTaskTrigger;
import com.ss.android.ugc.aweme.im.sdk.core.task2.PreloadTaskHelp;
import com.ss.android.ugc.aweme.im.sdk.iescore.api.PlatformApi;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageManager;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.settings.ImStrangerTabTextSettings;
import com.ss.android.ugc.aweme.im.sdk.notification.vibrate.ImMsgVibrateSetting;
import com.ss.android.ugc.aweme.im.sdk.notification.vibrate.VibrateManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.experiment.ABAudioKitVolumeInValidSetting;
import com.ss.android.ugc.aweme.im.service.experiment.AudioRecordCommonSetting;
import com.ss.android.ugc.aweme.im.service.experiment.CommonSettingData;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessagesNewTabLabelDataControl;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImChatRoomThreadExecutor;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxFeedRecommendStyle;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderConsumptionExp;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakOpt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.init.LiveHostInitExecutor;
import com.ss.android.ugc.aweme.live.livehostimpl.im.LiveIMManager;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoStyleOptExp;
import com.ss.android.ugc.aweme.main.experiment.BackFakeQuitExp;
import com.ss.android.ugc.aweme.miniapp_api.experiment.MiniAppFeedAnchorOptimizeAB;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardAutoPlay;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCoverDowngradeOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCoverImageHeicOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFirstFeedReadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFirstScreenCoverOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelSmallWindowExp;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLUGFeatureExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.AutoRefreshSetting;
import com.ss.android.ugc.aweme.net.experiment.NetGsonPreloadExperiment;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.NoticeListServiceImpl;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.list.NoticeListService;
import com.ss.android.ugc.aweme.notice.api.ws.WsFrontierExportService;
import com.ss.android.ugc.aweme.notice.ws.WsFrontierExportServiceImpl;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationConfigExitInfoExperiment;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationConfigExitTypeExperiment;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeSidebarCompressExperiment;
import com.ss.android.ugc.aweme.notification.general.GeneralNotificationUISetting;
import com.ss.android.ugc.aweme.notification.rips.NoticePopMenuOptSetting;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2CoverUseARGB8888Exp;
import com.ss.android.ugc.aweme.o.oplayer.experiment.FeedSlidesVideoPreRenderExp;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelVideoPreRenderExperiments;
import com.ss.android.ugc.aweme.playlet.experiment.VideoAnchorIntoPlayletInnerOptExperiment;
import com.ss.android.ugc.aweme.poi.common.optimization.libra.WPOptimization1Experiment;
import com.ss.android.ugc.aweme.replay.setting.ReplayAllAttributeExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayKeyActionExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayOPPODumpExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayThreadDumpExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayTouchEventDetectExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUseNewScreenRecordDetectExp;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPage;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.settings.CloseFriendVisiblePrivacyTagTextSetting;
import com.ss.android.ugc.aweme.settings.FriendsVisiblePrivacyTagTextSetting;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarEntryConfig;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyGroupMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyHintMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueFetcher;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueStore;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy;
import com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager;
import com.ss.android.ugc.aweme.specact.utils.ActivityChangeMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.utils.AtFriendLogPbManager;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.gecko.GeckoExperiments;
import com.ss.android.ugc.aweme.utils.gecko.GeckoExperimentsType;
import com.ss.android.ugc.aweme.video.simkit.VideoSlideConfigOpt;
import com.ss.android.ugc.aweme.video.simkit.VideoSmartSlideConfig;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.ThreadPoolService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.core.fastloader.util.ParseRequestInfoUtil;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnable;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelHotsCounts;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.large_font_mode_impl.cache.callback.ElderModeChangeManager;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class AFLambdaS339S0000000_41 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(696);
    public final int $t;

    public static AFLambdaS339S0000000_41 get$arr$(int i) {
        AFLambdaS339S0000000_41 aFLambdaS339S0000000_41 = (AFLambdaS339S0000000_41) arr$.get(i);
        if (aFLambdaS339S0000000_41 != null) {
            return aFLambdaS339S0000000_41;
        }
        arr$.compareAndSet(i, null, new AFLambdaS339S0000000_41(i));
        return (AFLambdaS339S0000000_41) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return "cancelAll";
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return "destroy";
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.TRUE;
    }

    public static final Object invoke$168(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return InteractiveGroupValueStore.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return "task-queue is shutdown!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return "task-queue is shutdown!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return "already scheduled";
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS339S0000000_41(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20325514Yg();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("24_story_obd_popView_keva", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new JsonParser();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new WTOSchedulerNotify();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ThreadPoolHelper.getIOExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new InterfaceC20459114uo() { // from class: X.14un
            @Override // X.InterfaceC20459114uo
            public final void LIZ(Class<?> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
                String simpleName = clazz.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                liveInitAssistant.getClass();
                if (!LiveInitAssistant.LJIILJJIL) {
                    LiveInitAssistant.LIZLLL.add(simpleName);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20458614uj();
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return C2397141Ilx.LIZIZ.LJJIII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return C2397141Ilx.LIZIZ.LJJIII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new StringBuilder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new PthreadHandlerThreadV2("CommandExecutor");
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return LiveOuterService.LLLLLLIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new AnrListener() { // from class: X.14Tn
            @Override // com.bytedance.sysoptimizer.anr.AnrListener
            public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
                C20313314To c20313314To;
                long anrReportInternal;
                int anrLevel;
                Integer numValueOf;
                if (anrReason != null) {
                    c20313314To = new C20313314To(anrReason.getReason(), anrReason.getTotalPss());
                } else {
                    c20313314To = null;
                }
                ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                if (z) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - ImExceptionMonitor.LJIIIZ;
                    AnrExceptionConfig anrExceptionConfig = ImExceptionMonitorSetting.LIZJ().getAnrExceptionConfig();
                    if (anrExceptionConfig != null) {
                        anrReportInternal = anrExceptionConfig.getAnrReportInternal();
                    } else {
                        anrReportInternal = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                    }
                    if (ImExceptionMonitor.LJIIIIZZ || jCurrentTimeMillis > anrReportInternal) {
                        AnrExceptionConfig anrExceptionConfig2 = ImExceptionMonitorSetting.LIZJ().getAnrExceptionConfig();
                        if (anrExceptionConfig2 != null) {
                            anrLevel = anrExceptionConfig2.getAnrLevel();
                        } else {
                            anrLevel = 5;
                        }
                        IMModuleTag iMModuleTag = IMModuleTag.IM_EXCEPTION_MONITOR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAnrChange isAnr:");
                        sb.append(z);
                        sb.append(", anrLevel:");
                        sb.append(i);
                        sb.append(", anrReason:");
                        if (c20313314To != null) {
                            numValueOf = Integer.valueOf(c20313314To.LIZ);
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (i >= anrLevel && ImExceptionMonitor.LJIIJJI().LIZ > 0) {
                            ImExceptionMonitor.LJIIIIZZ = false;
                            ImExceptionMonitor.LJIIIZ = System.currentTimeMillis();
                            HashMap map = new HashMap();
                            if (c20313314To != null) {
                                map.put("total_pss", String.valueOf(c20313314To.LIZIZ));
                                map.put("anr_reason", String.valueOf(c20313314To.LIZ));
                            }
                            imExceptionMonitor.LJII(new RunnableC20313514Tq(map, 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ImExceptionMonitor.LJIIIIZZ = true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ICrashCallback() { // from class: X.14Tu
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType type, String str, Thread thread) {
                Intrinsics.checkNotNullParameter(type, "type");
                ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                ImExceptionMonitor.LJIIZILJ(type);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new IOOMCallback() { // from class: X.14Ts
            @Override // com.bytedance.crash.IOOMCallback
            public final void onCrash(CrashType type, Throwable th, Thread thread, long j) {
                Intrinsics.checkNotNullParameter(type, "type");
                ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                ImExceptionMonitor.LJIIZILJ(CrashType.OOM);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new IMPushRefreshWsBridge();
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ArrayDeque();
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new IUpdateSettingFinishListener() { // from class: X.154F
            @Override // com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener
            public final void onUpdateSettingFinish(ILuckyDogCommonSettingsService.Channel channel, boolean z) {
                if (channel == ILuckyDogCommonSettingsService.Channel.DYNAMIC) {
                    HLGImRainBubbleFor2023SpringFestival.LIZ(0, "onUpdateSettingFinish");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMTaskTrigger.LIZ(256);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMTaskTrigger.LIZ(256);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new AbstractC20457614uZ() { // from class: X.14ud
            @Override // X.InterfaceC1114010ezE
            public final int LIZ() {
                return 0;
            }

            @Override // X.InterfaceC1114010ezE
            public final void doWork() {
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new InterfaceC20457214uV() { // from class: X.14uU
            @Override // X.InterfaceC20457214uV
            public final void LIZ(int i) {
                int iLIZJ;
                StrategyConfig strategyConfigLJ;
                int iLIZ;
                StrategyConfig strategyConfigLJ2;
                int iLIZIZ;
                if (IMTaskLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preload task handler: ");
                    sb.append(C1828430xZW.LIZ(i));
                    IMTaskLog.LIZ(StringBuilderCache.release(sb));
                }
                if (i != 8) {
                    if (i != 16 && i != 32 && i != 64) {
                        if (i == 128 && !PreloadTaskHelp.LIZIZ) {
                            if (IMTaskLog.LIZ) {
                                IMTaskLog.LIZ("preloadByRecentLink()");
                            }
                            StrategyConfig strategyConfigLJ3 = IMServiceInitOptAB.LJ();
                            if (strategyConfigLJ3 != null && (strategyConfigLJ3.LIZJ() & 4) > 0 && (strategyConfigLJ2 = IMServiceInitOptAB.LJ()) != null && (iLIZIZ = strategyConfigLJ2.LIZIZ()) > 0) {
                                PreloadTaskHelp.LIZIZ(0L, (iLIZIZ % 1000) * 100, ((iLIZIZ / 1000) % 1000) * 100);
                                return;
                            } else {
                                PreloadTaskHelp.LIZ(0L);
                                return;
                            }
                        }
                        return;
                    }
                    PreloadTaskHelp.LIZ(0L);
                    return;
                }
                if (PreloadTaskHelp.LIZIZ) {
                    return;
                }
                if (IMTaskLog.LIZ) {
                    IMTaskLog.LIZ("preload()");
                }
                StrategyConfig strategyConfigLJ4 = IMServiceInitOptAB.LJ();
                if (strategyConfigLJ4 != null && (iLIZJ = strategyConfigLJ4.LIZJ() & 3) > 0 && (strategyConfigLJ = IMServiceInitOptAB.LJ()) != null && (iLIZ = strategyConfigLJ.LIZ()) > 0) {
                    long j = (iLIZ % 1000) * 100;
                    if (1 == iLIZJ) {
                        PreloadTaskHelp.LIZ(j);
                        return;
                    } else {
                        PreloadTaskHelp.LIZIZ(j, ((iLIZ / 1000) % 1000) * 100, ((iLIZ / 1000000) % 1000) * 100);
                        return;
                    }
                }
                PreloadTaskHelp.LIZ(0L);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SubscriptionMessageManager.e.run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Keva.getRepo("landing_ds_banner_frequency_control");
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return C1740710vI2.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20446014sh();
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return C20451114tW.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return C20451114tW.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return C20451114tW.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return C20451114tW.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ImChatRoomThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new LiveIMManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Keva.getRepo("live_multi_task_independent_config_host");
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Keva.getRepo("keva_splash_ad_async_task");
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ThreadPoolDispatcherKt.newSingleThreadContext("ml_first_screen_cover");
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return NoticeCountServiceImpl.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20460414v1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ThreadPoolDispatcherKt.newSingleThreadContext("feed_preloader");
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C1754660veX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20433714qi();
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Keva.getRepo("CAMERA_FACING_VERSION_REPO");
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Keva.getRepo("interactive_general_group");
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new InterfaceC205124158d() { // from class: X.158N
            @Override // X.InterfaceC205124158d
            public final void LJIL(String str) {
                C2242281Cil.LJII(str);
            }

            @Override // X.InterfaceC205124158d
            public final void LJ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("In 4 tag mode, group ");
                sb.append(i);
                sb.append(" could not be queried ");
                C2241281Ch9.LJ(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC205124158d
            public final void LIZIZ(List<? extends C205079156k> list) throws JSONException {
                Intrinsics.checkNotNullParameter(list, "list");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((C205079156k) it.next()).LIZ()));
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("group_list", arrayList);
                    C157Y.LIZIZ(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.int22", "lint9grremul", "org/json/JSONException", ProfileManager.VERSION);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("interactive_group_request_multi", jSONObject, "com.ss.android.ugc.aweme.socialnotice.utils.InteractiveGroupValueLogger", "com.ss.android.ugc.aweme.socialnotice.utils.InteractiveGroupValueLogger", "logInteractiveGroupRequestMulti", "(Ljava/util/List;)V", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "Interactive_group", String.valueOf(arrayList));
            }

            @Override // X.InterfaceC205124158d
            public final void LJIIIIZZ(Integer num) throws JSONException {
                if (num != null) {
                    num.intValue();
                    if (NoticeConstantsHelper.LIZJ().contains(num)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("group", num.intValue());
                            C157Y.LIZIZ(jSONObject);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.int22", "lint9grcleunrcou", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("interactive_group_clear_unread_count", jSONObject, "com.ss.android.ugc.aweme.socialnotice.utils.InteractiveGroupValueLogger", "com.ss.android.ugc.aweme.socialnotice.utils.InteractiveGroupValueLogger", "logInteractiveGroupClearUnreadCount", "(Ljava/lang/Integer;)V", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(4, "Interactive_group", "interactive_group_clear_unread_count group " + num);
                    }
                }
            }

            @Override // X.InterfaceC205124158d
            public final void LIZLLL(int i, int i2) {
                Lazy lazy = NoticeManager.LIZ;
                PlatformAbility.LIZIZ.getSocialNotice().LJIJI(i, i2);
            }

            @Override // X.InterfaceC205124158d
            public final void LJIJI(int i, int i2) {
                C157Y.LIZ(i, i2, NoticeManager.LIZJ().getInteractiveShowType(i2));
            }

            @Override // X.InterfaceC205124158d
            public final void LIZ(int i, int i2) {
                C194881116e c194881116ePutIfAbsent;
                if (NoticeConsistencyGroupMonitorExp.LIZ()) {
                    ConcurrentHashMap<Integer, C194881116e> concurrentHashMap = C194880116d.LIZJ;
                    Integer numValueOf = Integer.valueOf(i);
                    C194881116e c194881116e = concurrentHashMap.get(numValueOf);
                    if (c194881116e == null && (c194881116ePutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (c194881116e = new C194881116e(i)))) != null) {
                        c194881116e = c194881116ePutIfAbsent;
                    }
                    C194881116e c194881116e2 = c194881116e;
                    Intrinsics.checkNotNull(c194881116e2);
                    c194881116e2.LIZJ = true;
                    c194881116e2.LIZIZ = i2;
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startGroupConsistencyMonitor: detailType ");
                    sb.append(c194881116e2.LIZ);
                    sb.append(", group: ");
                    sb.append(i2);
                    socialLog.LIZLLL("Notice_Consis", StringBuilderCache.release(sb));
                }
            }

            @Override // X.InterfaceC205124158d
            public final void LJFF(boolean z, List list) throws JSONException {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((C205079156k) it.next()).LIZ()));
                    }
                } else {
                    arrayList = null;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("success", z);
                    if (arrayList != null) {
                        jSONObject.put("request_group", arrayList);
                    }
                    jSONObject.put("current_group", NoticeConstantsHelper.LIZJ());
                    C157Y.LIZIZ(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.int22", "lint9mulres11", "org/json/JSONException", ProfileManager.VERSION);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("interactive_group_multi_response", jSONObject, "com.ss.android.ugc.aweme.socialnotice.utils.InteractiveGroupValueLogger", "com.ss.android.ugc.aweme.socialnotice.utils.InteractiveGroupValueLogger", "logInteractiveMultiResp", "(ZLcom/ss/android/ugc/aweme/socialnotice/bean/MultiNoticeResponse;Ljava/util/List;)V", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "Interactive_group", "is success " + z + " groupList " + arrayList);
            }

            @Override // X.InterfaceC205124158d
            public final void LIZJ(int i, int i2, String hint, String defaultHint) {
                Integer num;
                Intrinsics.checkNotNullParameter(hint, "hint");
                Intrinsics.checkNotNullParameter(defaultHint, "defaultHint");
                if (((Boolean) NoticeConsistencyHintMonitorExp.LIZ.getValue()).booleanValue()) {
                    if (Intrinsics.areEqual(hint, C194880116d.LIZIZ) && (num = C194880116d.LIZ) != null && i2 == num.intValue()) {
                        return;
                    }
                    C194880116d.LIZIZ = hint;
                    C194880116d.LIZ = Integer.valueOf(i2);
                    SocialLog.LIZ.LIZLLL("Notice_Consis", "onGenerateHint, group: " + i + ", default: " + defaultHint + ", hint: " + hint + ", unread: " + i2);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("hint_group", i);
                    eventMapBuilderNewBuilder.appendParam("hint_empty_content", SocialExtentionsKt.LIZIZ(Boolean.valueOf(Intrinsics.areEqual(hint, defaultHint))));
                    eventMapBuilderNewBuilder.appendParam("hint_notice_count", i2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_hint_consistency", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeConsistencyMonitorManager", "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeConsistencyMonitorManager", "onGenerateHint", "(IILjava/lang/String;Ljava/lang/String;)V", "0");
                }
            }

            @Override // X.InterfaceC205124158d
            public final void LJI(Integer num, String str, int i, int i2, Integer num2) {
                C2241281Ch9.LIZIZ(0, num, str, i, i2, null, num2, 0, 0);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new AnonymousClass1593() { // from class: X.158w
            @Override // X.AnonymousClass1593
            public final void LIZ() {
            }

            @Override // X.AnonymousClass1593
            public final void LIZIZ() {
            }

            @Override // X.AnonymousClass1593
            public final void LIZJ() {
            }

            @Override // X.AnonymousClass1593
            public final void LIZLLL() {
            }

            @Override // X.AnonymousClass1593
            public final void LJ() {
            }

            @Override // X.AnonymousClass1593
            public final void LJI() {
            }

            @Override // X.AnonymousClass1593
            public final void LJIIIIZZ() {
            }

            @Override // X.AnonymousClass1593
            public final void LJIIIZ() {
            }

            @Override // X.AnonymousClass1593
            public final String LJII(BaseNotice notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                return C2241731Chs.LJ(notice);
            }

            @Override // X.AnonymousClass1593
            public final String LJFF(AbstractC1859050yMu session) {
                BaseNotice baseNoticeLJJLI;
                Intrinsics.checkNotNullParameter(session, "session");
                if ((session instanceof AbstractC205131158k) && (baseNoticeLJJLI = ((AbstractC205131158k) session).LJJLI()) != null) {
                    return C2241731Chs.LJ(baseNoticeLJJLI);
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new InterfaceC205125158e() { // from class: X.158v
            @Override // X.InterfaceC205125158e
            public final int LIZ() {
                return NoticeConstantsHelper.LJII();
            }

            @Override // X.InterfaceC205125158e
            public final int LIZIZ() {
                return NoticeConstantsHelper.LJIIIIZZ();
            }

            @Override // X.InterfaceC205125158e
            public final int LIZJ() {
                return NoticeConstantsHelper.LJI();
            }

            @Override // X.InterfaceC205125158e
            public final int LJIJJLI() {
                return NoticeConstantsHelper.LJFF();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("social_notice_cache", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ThreadPoolHelper.getScheduledExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new AtomicLong(0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ABSettingsValueMemoryCache();
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new PthreadHandlerThreadV2("RelatedVideoTransitionFragmentV2");
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new AtFriendLogPbManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.retrofit2.ExecutorCallAdapterFactory$ExecutorCallbackCall");
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ElderModeChangeManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return LargeFontModeService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new ThreadLocal();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return TTExecutors.getScheduledThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return TTExecutors.getScheduledThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20480814yJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20481614yR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20480714yI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20481714yS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20479414y5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20481814yT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20477714xo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C20481914yU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_linear_layout_card_spacing_fix_on_slide_back_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("sticky_support_item_gap_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(FeedLiveReserveBottomSettings.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(FeedLiveReserveBottomSettings.LIZ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(FeedLiveReserveBottomSettings.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Nita.INSTANCE.preCreateView("MainRootFragmentNitaView", 1, null);
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        TaskQueue taskQueue;
        TaskRunner taskRunner = TaskRunner.LJI;
        synchronized (taskRunner) {
            taskQueue = new TaskQueue(taskRunner);
        }
        return taskQueue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Nita.INSTANCE.preCreateView("MainRootFragmentNitaView", 1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        if ((C2CoverUseARGB8888Exp.LIZ() & 1) != 0) {
            return Bitmap.Config.ARGB_8888;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if ((C2CoverUseARGB8888Exp.LIZ() & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TraceMonitorThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (SearchDoFrameOptExp.LIZ() == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (SearchDoFrameOptExp.LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (SearchDoFrameOptExp.LIZ() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (SearchDoFrameOptExp.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return new C14W7(WTOSingleTaskCollection.INSTANCE.getSingleTasks());
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(FollowFlowerYellowDotDowngrade.LIZIZ.getInt("yellow_dot_demotion_max_time", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(FollowFlowerYellowDotDowngrade.LIZIZ.getInt("follow_yellow_dot_demotion_threshold", UserPublishActiveness.INVALID_VALUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(FollowFlowerYellowDotDowngrade.LIZIZ.getInt("familiar_yellow_dot_demotion_threshold", UserPublishActiveness.INVALID_VALUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("notice_preference_monitor_switch", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(LiveWTO.INSTANCE.getEnableJatoOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (IWTOManager) ServiceManager.getService(IWTOManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(FeedSurfaceSizeMonitorSettings.LIZ().getEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(FeedSurfaceSizeMonitorSettings.LIZ().getAutoReplay());
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("feed_landscape_ent_nopreview_hide_setting", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(FeedLiveReserveBottomSettings.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(FeedLiveReserveBottomSettings.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(FeedLiveReserveBottomSettings.LIZ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMDBReconstructSettingConfig dBReconstructConfig = IMDBReconstructSetting.getDBReconstructConfig();
        if (dBReconstructConfig == null) {
            return IMDBReconstructSetting.INSTANCE.getDEFAULT();
        }
        return dBReconstructConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_url_jump_out_add_ug_custom_cert", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_db_null_uid_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ABManager.getInstance().getStringValue(true, "im_highly_active_users_tag", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABIMAudioKitCrashSetting.LIZ().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (C205056155n) SettingEnterPriseChangeNotification.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return IMServiceInitOptAB.LIZJ(IMServiceInitOptAB.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("im_exception_monitor");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMMsgEncryptedDBSettingConfig encryptedDBConfig = ImDbEncryptedSetting.getEncryptedDBConfig();
        if (encryptedDBConfig == null) {
            return ImDbEncryptedSetting.INSTANCE.getDEFAULT();
        }
        return encryptedDBConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("friend_online_and_launch_loading_setting", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ImEnterChatMarkReadDelayExp.LIZIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (ImEnterChatMarkReadDelayExp.LIZIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_net_page_report_on_off", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_net_report_on_off", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return CollectionsKt___CollectionsJvmKt.toSortedSet(new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AnniePerformanceThread", 0);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (PlatformApi) C1831510xeU.LIZIZ(PlatformApi.class, Constants.LIZ, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_account_change_result_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_audio_kit_volume_invalid_setting", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("im_work_handler");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ImThreadManager imThreadManager = ImThreadManager.LIZ;
        return ExecutorsKt.from((ExecutorService) ImThreadManager.LJI.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (IMLargeFontModeOpt.LIZIZ() == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (PopupWindowLeakOpt.INSTANCE.getValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (PopupWindowLeakOpt.INSTANCE.getValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (BackFakeQuitExp.LIZIZ() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (MLChannelSmallWindowExp.LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (MLChannelSmallWindowExp.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_shop_session_icon_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Float.valueOf(PlatformAbility.LIZIZ.getFont().LJIILL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Float.valueOf(PlatformAbility.LIZIZ.getFont().LJIILL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return NativeProviderFactory.providerNativeStorage(C1740710vI2.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Float.valueOf(PlatformAbility.LIZIZ.getFont().LJIILL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("notice_pop_menu_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (C851220XKr.LIZIZ.LJIIZILJ() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (C851220XKr.LIZIZ.LJIIZILJ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TraceMonitorThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        InterfaceC20326114Ym.LIZ.getClass();
        return new YataExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(HomeSideBarEntryConfig.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(HomeSideBarEntryConfig.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(HomeSideBarEntryConfig.LIZ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(HomeSideBarEntryConfig.LIZ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if ((SideBarLoadOptV1AB.LJ() & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if ((SideBarLoadOptV1AB.LJ() & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if ((SideBarLoadOptV1AB.LJ() & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ABManager.getInstance().getStringValue(true, "high_fans_recommend_tab_name", 31744, "其他");
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ABManager.getInstance().getStringValue(true, "fans_entry_text", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        C158Z c158z = C158Z.LIZIZ;
        c158z.LJIJJ();
        c158z.LJJIIZI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(C20306214Qv.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(C20306214Qv.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(C20306214Qv.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(C20306214Qv.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ((Class) ParseRequestInfoUtil.LIZ.getValue()).getDeclaredField("delegate");
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("pia_back_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("pia_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (IAccountSdkMonitorService) com.bytedance.news.common.service.manager.ServiceManager.getService(IAccountSdkMonitorService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (InterfaceC20333514aY) C0HKM.LIZ(InterfaceC20333514aY.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (InterfaceC20333514aY) C0HKM.LIZ(InterfaceC20333514aY.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC20335314aq<Flag>() { // from class: X.14af
            @Override // X.InterfaceC20335314aq
            public final boolean LIZ(Flag flag) {
                Intrinsics.checkNotNullParameter(flag, "flag");
                if (flag == Flag.ACK) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC20335314aq
            public final void LIZIZ(BsyncHeader header, List<BsyncTopic> topics) {
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(topics, "topics");
                InterfaceC20333014aT interfaceC20333014aT = (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
                for (BsyncTopic bsyncTopic : topics) {
                    try {
                        Long l = bsyncTopic.sync_id;
                        Intrinsics.checkNotNullExpressionValue(l, "it.sync_id");
                        long jLongValue = l.longValue();
                        Long l2 = bsyncTopic.new_cursor;
                        Intrinsics.checkNotNullExpressionValue(l2, "it.new_cursor");
                        interfaceC20333014aT.LJI(jLongValue, l2.longValue());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sy.v4.upstream.UploadAckHandlerV4", "h", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                ((C14ZZ) C0HKM.LIZ(C14ZZ.class)).LJLIIIL();
            }
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC20335314aq<Reason>() { // from class: X.14ae
            @Override // X.InterfaceC20335314aq
            public final boolean LIZ(Reason obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                if (obj != Reason.Init && obj != Reason.Switch) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC20335314aq
            public final void LIZIZ(BsyncHeader header, List<BsyncTopic> topics) {
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(topics, "topics");
                C20332614aP.LIZJ(Intrinsics.stringPlus("[InitMsgHandler] ", "recv init msg , try send msg to server"));
                try {
                    Triple tripleLIZJ = LIZJ(header, topics);
                    List<String> list = (List) tripleLIZJ.getFirst();
                    ((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LJLILLLLZI((List) tripleLIZJ.getSecond(), list, (List) tripleLIZJ.getThird());
                    ((InterfaceC20327914Ze) C0HKM.LIZ(InterfaceC20327914Ze.class)).LIZ();
                    ((InterfaceC20327714Zc) C0HKM.LIZ(InterfaceC20327714Zc.class)).LIZ();
                    ((C14ZZ) C0HKM.LIZ(C14ZZ.class)).LJJIIJ();
                    try {
                        ((C14TW) C0HKM.LIZ(C14TW.class)).config().getClass();
                        throw null;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.reason.InitAndSwitchMsgHandler", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sy.v4.pro3.reason.InitAndSwitchMsgHandler", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    C20332614aP.LIZIZ(Intrinsics.stringPlus(" recv init msg err:", th2));
                }
            }

            public static Triple LIZJ(BsyncHeader bsyncHeader, List list) {
                List<C20334314ag> arrayList2;
                String str;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((BsyncTopic) it.next()).topic_type);
                }
                Set set = CollectionsKt___CollectionsKt.toSet(arrayList3);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : list) {
                    BsyncTopic bsyncTopic = (BsyncTopic) obj;
                    if (bsyncTopic.topic_type != TopicType.CustomTopic || bsyncTopic.topic_status == TopicStatus.Active) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    BsyncTopic bsyncTopic2 = (BsyncTopic) it2.next();
                    arrayList5.add(TuplesKt.to(String.valueOf(bsyncTopic2.sync_id), bsyncTopic2));
                }
                Map map = MapsKt__MapsKt.toMap(arrayList5);
                Set setKeySet = map.keySet();
                try {
                    arrayList2 = ((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LJIIZILJ(new C20328414Zj(bsyncHeader.did, bsyncHeader.uid));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sy.v4.pro3.reason.InitAndSwitchMsgHandler", "tra2", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    arrayList2 = new ArrayList<>();
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (set.contains(((C20334314ag) obj2).LIZLLL)) {
                        arrayList6.add(obj2);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                Iterator it3 = arrayList6.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (!setKeySet.contains(((C20334314ag) next).LIZ)) {
                        arrayList7.add(next);
                    }
                }
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
                Iterator it4 = arrayList7.iterator();
                while (it4.hasNext()) {
                    arrayList8.add(((C20334314ag) it4.next()).LIZ);
                }
                ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                for (C20334314ag c20334314ag : arrayList2) {
                    arrayList9.add(TuplesKt.to(c20334314ag.LIZ, c20334314ag));
                }
                Map map2 = MapsKt__MapsKt.toMap(arrayList9);
                ArrayList arrayList10 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    C20334314ag c20334314ag2 = (C20334314ag) map2.get(entry.getKey());
                    if (c20334314ag2 == null) {
                        c20334314ag2 = new C20334314ag();
                    }
                    BsyncTopic bsyncTopic3 = (BsyncTopic) entry.getValue();
                    Intrinsics.checkNotNull(bsyncTopic3);
                    c20334314ag2.LIZ = String.valueOf(bsyncTopic3.sync_id);
                    c20334314ag2.LIZIZ = bsyncHeader.did;
                    Bucket bucket = bsyncTopic3.bucket;
                    if (bucket == Bucket.Device) {
                        str = "0";
                    } else {
                        str = bsyncHeader.uid;
                    }
                    c20334314ag2.LIZJ = str;
                    c20334314ag2.LJ = bucket;
                    c20334314ag2.LIZLLL = bsyncTopic3.topic_type;
                    Long l = bsyncTopic3.ref_cursor;
                    Intrinsics.checkNotNullExpressionValue(l, "topic.ref_cursor");
                    if (l.longValue() > c20334314ag2.LJI) {
                        Long l2 = bsyncTopic3.ref_cursor;
                        Intrinsics.checkNotNullExpressionValue(l2, "topic.ref_cursor");
                        c20334314ag2.LJI = l2.longValue();
                    }
                    arrayList10.add(c20334314ag2);
                }
                ArrayList arrayList11 = new ArrayList();
                for (BsyncTopic bsyncTopic4 : map.values()) {
                    List<BsyncPacket> list2 = bsyncTopic4.packets;
                    if (list2 != null) {
                        for (BsyncPacket bsyncPacket : list2) {
                            if (bsyncPacket != null) {
                                C20334814al c20334814al = new C20334814al();
                                Integer num = bsyncPacket.payload.business;
                                Intrinsics.checkNotNullExpressionValue(num, "pkg.payload.business");
                                c20334814al.LIZ = num.intValue();
                                c20334814al.LIZJ = bsyncTopic4.bucket;
                                c20334814al.LIZIZ = bsyncPacket.payload.consume_type;
                                arrayList11.add(c20334814al);
                            }
                        }
                    }
                }
                return new Triple(arrayList8, arrayList10, arrayList11);
            }
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (InterfaceC20333514aY) C0HKM.LIZ(InterfaceC20333514aY.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ExecutorsKt.from((ExecutorService) new TransmitThreadPoolExecutor(0, 64, PigeonDispatchers.LIZJ, TimeUnit.SECONDS, new SynchronousQueue(), new MonitorExecutor$EventThreadFactory("pigeon-io-dispatcher")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new MonitorExecutor$EventThreadFactory("pigeon-single-dispatcher"));
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(…le-dispatcher\")\n        )");
        return ExecutorsKt.from(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pigeon_im_sdk_enable_new_cmd_process_pipeline", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) IMEnterChatServiceLogicDispatchOptExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_enter_chat_service_logic_dispatch_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "related_video_page_layout_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "related_video_page_layout_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "rv_bar_single_list_cover_ratio_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "rv_bar_single_list_cover_ratio_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "rv_channel_single_list_cover_ratio_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "rv_channel_single_list_cover_ratio_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "related_comment_height_change", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "related_comment_height_change", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "related_mix_cover_ratio_change", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "related_mix_cover_ratio_change", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "related_video_opt_for_medium_chan_tab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "related_video_opt_for_medium_chan_tab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_related_hotspot", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_related_hotspot", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "base_feed_lifecycle_changed_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) AdaptationOptimizeVnExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_adaptation_optimize_vn", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMProxy.get().getSecurityService().LIZ();
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_audio_play_photo_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bg_audio_play_photo_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_leak_opt_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bg_play_leak_opt_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "detail_load_latest_opt_config", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_load_latest_opt_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) SupportBgConnectionConfig.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) SupportBgConnectionConfig.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "support_bg_connection_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        C14P8 c14p8 = SupportBgConnectionConfigNew.LIZ;
        C14P8 c14p82 = (C14P8) aBManager.getValueSafely(true, "bg_play_widget_exp", 31744, C14P8.class, c14p8);
        if (c14p82 == null) {
            C14P8 c14p83 = SupportBgConnectionConfigNew.LIZ;
            return c14p8;
        }
        return c14p82;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(((C14P8) SupportBgConnectionConfigNew.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Long.valueOf(((C14P8) SupportBgConnectionConfigNew.LIZIZ.getValue()).LIZJ() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Long.valueOf(((C14P8) SupportBgConnectionConfigNew.LIZIZ.getValue()).LIZLLL() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_hit_scc_back_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_hit_scc_back_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_bullet_full_screen", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_bullet_full_screen", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_transcoding_client_black_list", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_transcoding_client_black_list", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_pop_window_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_pop_window_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_title_bar_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_title_bar_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_feed_switch_preview_entry_impact_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_feed_switch_preview_entry_impact_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_pinch_entrance_performance_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_touch_down_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_landing_ab", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_landing_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "detail_feed_comment_input_preload_xml_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_feed_comment_input_preload_xml_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "loki_component_bind_render", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "common_video_delegate_observe_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        TraceMonitor.INSTANCE.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(((HandlerThread) TraceMonitor.LJIIIZ.getValue()).getLooper());
        QmiHandler.setName2(transmitHandler, "TraceMonitor$azyncHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "common_video_delegate_observe_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hard_ad_use_new_report_url", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        NewAppsAdConfigExp.NewAppsAdConfig newAppsAdConfig = NewAppsAdConfigExp.LIZ;
        NewAppsAdConfigExp.NewAppsAdConfig newAppsAdConfig2 = (NewAppsAdConfigExp.NewAppsAdConfig) aBManager.getValueSafely(true, "new_apps_ad_config", 31744, NewAppsAdConfigExp.NewAppsAdConfig.class, newAppsAdConfig);
        if (newAppsAdConfig2 == null) {
            NewAppsAdConfigExp.NewAppsAdConfig newAppsAdConfig3 = NewAppsAdConfigExp.LIZ;
            return newAppsAdConfig;
        }
        return newAppsAdConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "detail_feed_status_view_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_feed_status_view_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dynamic_card_margin_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dynamic_card_margin_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_filter_selection_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_filter_selection_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "general_search_comment_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_search_comment_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_album_jump_style", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_album_jump_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_comment_update", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_comment_update", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_do_frame_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_margin_horizontal_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_margin_horizontal_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_preload_lynx_android_view", 31744, false);
        Lazy lazy = SearchPreloadLynxAndroidView.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_share_update", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_share_update", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_text_copy_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_text_copy_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_card_status_trigger_refactor_1", 31744, 0);
        Lazy lazy = SearchCardStatusTriggerRefactorFirstExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "stagger_auto_play_bugfix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEcomcsCSBBoxSyncApi.class, false);
        if (serviceFromMap != null) {
            return (IEcomcsCSBBoxSyncApi) serviceFromMap;
        }
        return EcomcsCSBBoxSyncServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "stagger_auto_play_bugfix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "stagger_auto_play_lynx_bugfix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "stagger_auto_play_lynx_bugfix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_series_filings_enable", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_series_filings_enable", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_cachalot_init_layout_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_cachalot_init_layout_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_cachalot_init_layout_preload_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_cachalot_init_layout_preload_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "general_tab_line_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_tab_line_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_show_dislike_popup", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = false;
        if (FollowFlowerYellowDotDowngrade.LIZIZ.getInt("yellow_dot_demotion_switch", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) LowInteractiveStorageCleanAB.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "low_interactive_storage_clean_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "draw_ad_image_reward_time", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "WTO_common_fixed_LiveThreadPool";
        builderNewBuilder.nThread(LiveWTO.INSTANCE.getInitThreadPoolSize());
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "draw_ad_image_reward_time", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "draw_ad_image_reward_time", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) ImAnimateEmojiDiskOpt.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_animate_emoji_disk_opt_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (((Number) ImAnimateEmojiDiskOpt.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) ImAnimateEmojiDiskOpt.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "entertainment_payment_router_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "entertainment_payment_router_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_double_ball_crash", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "notice_pin_highlight", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "WTO_high_priority_fixed_LiveThreadPool";
        builderNewBuilder.nThread(WTOThreadPoolHelper.INSTANCE.getHigPriorityThreadPoolSize());
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aweme_notice_decouple_refactor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dsp_large_font_adaptation", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_slide_error", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_slide_error", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fix_search_panel_leak", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_search_panel_leak", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "adapter_fix_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "adapter_fix_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fps_monitor_shutdown_slardar", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fps_monitor_shutdown_slardar", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = HotSwitchInActivityTabExp.LIZ;
        boolean z = true;
        if (((Number) HotSwitchInActivityTabExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_hot_switch_in_activity_tab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "edge_left_slide_gesture_exclusion_strategy", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "edge_left_slide_gesture_exclusion_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "douyin_jit_block_check_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if ((((Number) JITBlockCheckExperiment.LIZ.getValue()).intValue() & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if ((((Number) JITBlockCheckExperiment.LIZ.getValue()).intValue() & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "notice_multi_unread_counts_opt", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_holder_method_cost_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = ShareCopySortSettings.LIZ;
        ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("aweme_share_copy_channel_sort", ArrayList.class, arrayList);
        if (arrayList2 == null) {
            ArrayList<String> arrayList3 = ShareCopySortSettings.LIZ;
            return arrayList;
        }
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "share_panel_animation_opt_enable", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SkylightBusinessBlacklistSettings.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("homepage_skylight_business_blacklist", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = SkylightBusinessBlacklistSettings.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ug_incentive_precise_exp_v1", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ug_incentive_precise_exp_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ug_incentive_precise_exp_v3", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        C20347414cn c20347414cn = (C20347414cn) ABManager.getInstance().getValueSafely(true, "view_holder_boot_preload_exp", 31744, C20347414cn.class, ViewHolderBootPreloadExp.LIZ);
        if (c20347414cn == null) {
            return new C20347414cn();
        }
        return c20347414cn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        C20346914ci c20346914ci = (C20346914ci) ABManager.getInstance().getValueSafely(true, "view_holder_slide_preload_exp", 31744, C20346914ci.class, ViewHolderSlidePreloadExp.LIZLLL);
        if (c20346914ci == null) {
            return new C20346914ci();
        }
        return c20346914ci;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ArrayList arrayList = new ArrayList();
        IService service = ServiceManager.getService(IPluginClassFinder.class);
        if (service != null) {
            arrayList.add(service);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) CreationFeedCardGeneralPostPreloadTiming.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (((Number) CreationFeedCardGeneralPostPreloadTiming.LIZ.getValue()).intValue() < 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_post_preload_alien_card", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "live_smart_router_load_plugin_expand", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "live_smart_router_load_plugin_expand", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(null);
        if (!(obj instanceof ThreadLocal)) {
            return null;
        }
        return (ThreadLocal) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        C20299814Oj c20299814Oj = MLFeedJXAnchorOpt.LIZ;
        C20299814Oj c20299814Oj2 = (C20299814Oj) aBManager.getValueSafely(true, "ml_feed_jx_anchor_opt_config", 31744, C20299814Oj.class, c20299814Oj);
        if (c20299814Oj2 != null) {
            return c20299814Oj2;
        }
        return c20299814Oj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "familiar_feed_deterioration_cold_launch_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_feed_deterioration_cold_launch_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_feed_deterioration_duplicate_video", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "familiar_feed_deterioration_first_refresh_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_feed_deterioration_first_refresh_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "familiar_feed_deterioration_scroll_end", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_feed_deterioration_scroll_end", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "familiar_feed_deterioration_scroll_start", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_feed_deterioration_scroll_start", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "aweme_shrink_clean_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aweme_shrink_clean_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_recommend_entry_long_press_setting", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_recommend_entry_setting_switch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_desc_interaction_unified", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "load_more_ui_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "load_more_ui_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "live_plugin_install_page_opt", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "live_plugin_install_page_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "set_video_scaling_method", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "set_video_scaling_method", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_mensa_tail_layout_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) LineCountBrandHardAdAB.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "line_count_brand_hard_ad", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) LineCountHardAdAB.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "line_count_hard_ad", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mensa_tail_space_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "handle_play_correct_play_state", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "handle_play_correct_play_state", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "auto_move_view_pager_to_next_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Perf perf = Perf.LIZ;
        Perf.LJIIIIZZ("startMonitorFPS()");
        ((InterfaceC20342514c0) Annie.LJIIIZ(InterfaceC20342514c0.class, "host")).startMonitorFPS("annie_initial_fps");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("BdpPool-Delay", -19);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.1HBn
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public static void LJI(Message msg) {
                Pair pair;
                Object first;
                Pair pair2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i == 1) {
                    Object obj = msg.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.bdp.appbase.base.bdptask.BdpTask");
                    BdpTask bdpTask = (BdpTask) obj;
                    Object obj2 = BdpPoolImpl.LIZ;
                    if (BdpPoolImpl.LJFF(bdpTask.taskId) != null && bdpTask.setTaskStage$bdp_infrastructure_release(BdpTask.Stage.DELAY_FIN)) {
                        BdpPoolImpl.LJII(bdpTask);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    BdpPoolImpl.LIZJ.set(false);
                    while (true) {
                        BdpTask bdpTaskPoll = BdpPoolImpl.LJIIIIZZ.poll();
                        if (bdpTaskPoll == null && (bdpTaskPoll = BdpPoolImpl.LJII.poll()) == null) {
                            return;
                        }
                        BdpPoolImpl.LJIIIZ.decrementAndGet();
                        BdpPoolImpl.LJIIL(bdpTaskPoll);
                    }
                } else {
                    if (i == 3) {
                        Object obj3 = msg.obj;
                        if ((obj3 instanceof Pair) && (pair2 = (Pair) obj3) != null) {
                            int iIntValue = ((Number) pair2.getFirst()).intValue();
                            boolean zBooleanValue = ((Boolean) pair2.getSecond()).booleanValue();
                            BdpTask bdpTaskLJFF = BdpPoolImpl.LJFF(iIntValue);
                            if (bdpTaskLJFF == null) {
                                return;
                            }
                            BdpPoolImpl.LIZJ(bdpTaskLJFF, zBooleanValue);
                            return;
                        }
                        return;
                    }
                    if (i != 4) {
                        return;
                    }
                    Object obj4 = msg.obj;
                    if (!(obj4 instanceof Pair) || (pair = (Pair) obj4) == null || (first = pair.getFirst()) == null) {
                        return;
                    }
                    boolean zBooleanValue2 = ((Boolean) pair.getSecond()).booleanValue();
                    List listLJI = BdpPoolImpl.LJI(first);
                    if (listLJI == null) {
                        return;
                    }
                    Iterator it = listLJI.iterator();
                    while (it.hasNext()) {
                        BdpPoolImpl.LIZIZ(((Number) it.next()).intValue(), zBooleanValue2);
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BdpPoolImpl$mDelayHandler$2_invoke");
        return (HandlerC2357881HBn) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "auto_move_view_pager_to_next_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("feed_landscape_ent_nopreview_hide_setting", 0) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "clear_animation_when_destroy", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "clear_animation_when_destroy", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_player_ctrl_mode_settings_config", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_player_ctrl_mode_settings_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "abs_feed_component_fix_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "abs_feed_component_fix_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "abs_feed_optimize_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_account_change_callback_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "abs_feed_optimize_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_video_music_block_module", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_video_music_block_module", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "video_seek_bar_time_view_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_seek_bar_time_view_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20352014dX c20352014dX = FeedTagsPrioritySetting.LIZ;
        C20352014dX c20352014dX2 = (C20352014dX) settingsManager.getValueSafely("feed_tags_priority", C20352014dX.class, c20352014dX);
        if (c20352014dX2 != null) {
            return c20352014dX2;
        }
        return c20352014dX;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "global_seek_bar_draw_region_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "global_seek_bar_draw_region_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_follow_leak_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_follow_leak_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ws_did_not_equal_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "home_scroll_in_bottom_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if ((((Number) HpRenderReqWaitToken.LIZ.getValue()).intValue() & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ConversationExtOpConfig conversationExtOpConfig = (ConversationExtOpConfig) ABManager.getInstance().getValueSafely(true, "im_sdk_conv_ext_op", 31744, ConversationExtOpConfig.class, IMSdkConversationExtOpAB.DEFAULT);
        if (conversationExtOpConfig == null) {
            return IMSdkConversationExtOpAB.INSTANCE.getDEFAULT();
        }
        return conversationExtOpConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if ((((Number) HpRenderReqWaitToken.LIZ.getValue()).intValue() & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_render_req_wait_tttoken", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = HpTopTabShowEventAddParamsExp.LIZ;
        List list2 = (List) aBManager.getValueSafely(true, "hp_top_tab_show_add_params_support_scene", 31744, List.class, list);
        if (list2 != null) {
            return list2;
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_feed_ab_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        Lazy lazy = HotSpotFirstSkyLightShow.LIZ;
        if (((Number) HotSpotFirstSkyLightShow.LIZ.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_auto_unfold_skylight_in_hotspot_tab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_channel_push_opt_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hotspot_yellow_bar_fix_large_mode", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_yellow_bar_fix_large_mode", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMSdkFixMsgNotShownConfig iMSdkFixMsgNotShownConfig = (IMSdkFixMsgNotShownConfig) ABManager.getInstance().getValueSafely(true, "im_sdk_fix_msg_not_shown", 31744, IMSdkFixMsgNotShownConfig.class, IMSdkMsgNotShownFixOpt.DISABLE);
        if (iMSdkFixMsgNotShownConfig == null) {
            return IMSdkMsgNotShownFixOpt.INSTANCE.getDISABLE();
        }
        return iMSdkFixMsgNotShownConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        int[] iArr = IMWeakNetWorkOptExp.LIZ;
        int[] iArr2 = (int[]) aBManager.getValueSafely(true, "im_weak_network_opt_exp", 31744, int[].class, iArr);
        if (iArr2 != null) {
            return iArr2;
        }
        return iArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20446314sk c20446314sk = ImDbSchemaCheckAndRepairConfigSetting.LIZ;
        C20446314sk c20446314sk2 = (C20446314sk) settingsManager.getValueSafely("im_db_schema_check_and_repair_config", C20446314sk.class, c20446314sk);
        if (c20446314sk2 != null) {
            return c20446314sk2;
        }
        return c20446314sk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_exception_monitor_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MonitorConfig monitorConfig = ImExceptionMonitorSetting.LIZ;
        MonitorConfig monitorConfig2 = (MonitorConfig) settingsManager.getValueSafely("im_exception_monitor_setting", MonitorConfig.class, monitorConfig);
        if (monitorConfig2 != null) {
            return monitorConfig2;
        }
        return monitorConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Long.valueOf(((C20304214Qb) ImUrlParseToVideoSetting.LIZIZ.getValue()).LIZIZ() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Long.valueOf(((C20304214Qb) ImUrlParseToVideoSetting.LIZIZ.getValue()).LIZIZ() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("csb_box_unread_count_limit", 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
        Looper looper = ((HandlerThread) ImExceptionMonitor.LJFF.getValue()).getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        return new ImHandler(looper, new IHandle() { // from class: X.14Tp
            @Override // com.bytedance.im.core.utils.IHandle
            public final void handleMsg(Message message) {
                if (message != null) {
                    if (message.what == 1) {
                        ImExceptionMonitor.LIZ.LJII(RunnableC20312914Tk.a);
                        if (message == null) {
                            return;
                        }
                    }
                    if (message.what == 2) {
                        ImExceptionMonitor.LIZ.LJIIIZ("IHandle");
                    }
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "msg_content_parse_opt", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20308914Rw c20308914Rw = ABIMPopViewSetting.LIZ;
        C20308914Rw c20308914Rw2 = (C20308914Rw) settingsManager.getValueSafely("im_pop_view_config", C20308914Rw.class, c20308914Rw);
        if (c20308914Rw2 == null) {
            C20308914Rw c20308914Rw3 = ABIMPopViewSetting.LIZ;
            return c20308914Rw;
        }
        return c20308914Rw2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_msg_aweme_push_insert_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_enable_biz_account_tip", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_close_friend_guide_open_push", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ImEnterChatMarkReadDelayExp.LIZIZ() != 1 && ImEnterChatMarkReadDelayExp.LIZIZ() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_enter_chat_mark_ready_delay", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_enter_chat_push_show_loading", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        int[] iArr = ImEnterChatPushLoadingNetWorkExp.LIZ;
        int[] iArr2 = (int[]) aBManager.getValueSafely(true, "im_enter_chat_push_show_loading_net_exp", 31744, int[].class, iArr);
        if (iArr2 != null) {
            return iArr2;
        }
        return iArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        PullConfig pullConfig = PullConfigAb.LIZ;
        PullConfig pullConfig2 = (PullConfig) aBManager.getValueSafely(true, "pull_user_msg_opt", 31744, PullConfig.class, pullConfig);
        if (pullConfig2 != null) {
            return pullConfig2;
        }
        return pullConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (ImEnterChatThreadPriorityOptExp.INSTANCE.getValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ImEnterChatThreadPriorityOptExp imEnterChatThreadPriorityOptExp = ImEnterChatThreadPriorityOptExp.INSTANCE;
        boolean z = true;
        if (imEnterChatThreadPriorityOptExp.getValue() != 1 && imEnterChatThreadPriorityOptExp.getValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_enter_chat_init_msg_sdk_thread_priority_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C14PK c14pk = ImLandingDSBannerSettings.LIZ;
        C14PK c14pk2 = (C14PK) settingsManager.getValueSafely("im_landing_ds_banner_settings", C14PK.class, c14pk);
        if (c14pk2 == null) {
            C14PK c14pk3 = ImLandingDSBannerSettings.LIZ;
            return c14pk;
        }
        return c14pk2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWEIMRemindFriendOpenPushReceiver", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20304214Qb c20304214Qb = ImUrlParseToVideoSetting.LIZ;
        C20304214Qb c20304214Qb2 = (C20304214Qb) settingsManager.getValueSafely("im_url_parse_to_video_setting", C20304214Qb.class, c20304214Qb);
        if (c20304214Qb2 != null) {
            return c20304214Qb2;
        }
        return c20304214Qb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            return (C205056155n) SettingsManager.getInstance().getValueSafely("im_biz_account_chat_tip_config", C205056155n.class, SettingEnterPriseChangeNotification.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.SettingEnterPriseChangeNotification$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return SettingEnterPriseChangeNotification.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        PullMsgConfig pullMsgConfig = PullMsgConfigAb.LIZ;
        PullMsgConfig pullMsgConfig2 = (PullMsgConfig) aBManager.getValueSafely(true, "pull_user_msg_opt_v2", 31744, PullMsgConfig.class, pullMsgConfig);
        if (pullMsgConfig2 != null) {
            return pullMsgConfig2;
        }
        return pullMsgConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C14S9 c14s9 = TabPushGuideSettings.LIZ;
        C14S9 c14s92 = (C14S9) settingsManager.getValueSafely("im_push_guide_banner_frequency", C14S9.class, c14s9);
        if (c14s92 == null) {
            C14S9 c14s93 = TabPushGuideSettings.LIZ;
            return c14s9;
        }
        return c14s92;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_stranger_message_limit_change", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_stranger_message_limit_change", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C205066155x c205066155x = ImStrangerTabTextSettings.LIZ;
        C205066155x c205066155x2 = (C205066155x) settingsManager.getValueSafely("im_stranger_tab_text_settings", C205066155x.class, c205066155x);
        if (c205066155x2 != null) {
            return c205066155x2;
        }
        return c205066155x;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20464414vf[]{VibrateManager.LIZLLL, new InterfaceC20464414vf() { // from class: X.14vh
            public static final boolean LIZ;

            static {
                C1919540zwT c1919540zwT = ImMsgVibrateSetting.LIZ;
                boolean z = true;
                if (((Number) ImMsgVibrateSetting.LIZJ.getValue()).intValue() != 1) {
                    z = false;
                }
                LIZ = z;
            }

            @Override // X.InterfaceC20464414vf
            public final boolean LIZ(C20456914uS params) {
                String conversationId;
                Intrinsics.checkNotNullParameter(params, "params");
                String strLIZ = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getConversationService().LIZ();
                com.bytedance.im.core.model.Message message = params.LIZIZ;
                if (message != null) {
                    conversationId = message.getConversationId();
                } else {
                    conversationId = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(strLIZ, conversationId);
                int i = params.LIZ;
                if (i == 0) {
                    return true;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return false;
                        }
                        if (LIZ && zAreEqual) {
                            return false;
                        }
                        return true;
                    }
                    if (LIZ || !zAreEqual) {
                        return false;
                    }
                    return true;
                }
                return !PopViewManager.LJI(MessagePopViewTrigger.LIZ).isEmpty();
            }
        }});
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) ABAudioKitVolumeInValidSetting.LIZIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_interaction_push_banner_ui_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            return (SdkOptionsConvLabelConfig) SettingsManager.getInstance().getValueSafely("im_multitab_data_control_settings", SdkOptionsConvLabelConfig.class, IMMessagesNewTabLabelDataControl.CONFIG);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.ex.IMMessagesNewTabLabelDataControl$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return IMMessagesNewTabLabelDataControl.CONFIG;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_push_or_vibrate_inapp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        DbSchemaCheckAndFixConfig dbSchemaCheckAndFixConfig = ImSdkDbSchemaCheckAndFixSettings.DEFAULT;
        DbSchemaCheckAndFixConfig dbSchemaCheckAndFixConfig2 = (DbSchemaCheckAndFixConfig) settingsManager.getValueSafely("im_sdk_db_schema_check_and_fix_config", DbSchemaCheckAndFixConfig.class, dbSchemaCheckAndFixConfig);
        if (dbSchemaCheckAndFixConfig2 != null) {
            return dbSchemaCheckAndFixConfig2;
        }
        return dbSchemaCheckAndFixConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (IMLargeFontModeOpt.LIZIZ() != 3 && IMLargeFontModeOpt.LIZIZ() != 2 && IMLargeFontModeOpt.LIZIZ() != 4) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (IMLargeFontModeOpt.LIZIZ() != 1 && IMLargeFontModeOpt.LIZIZ() != 3 && IMLargeFontModeOpt.LIZIZ() != 4) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_large_font_view_zoom_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_inner_push_show_detail_opt", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((Number) JxFeedRecommendStyle.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_feed_recommend_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (JxVideoHolderConsumptionExp.LIZIZ && ((Number) JxVideoHolderConsumptionExp.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$448(kotlin.jvm.internal.AFLambdaS339S0000000_41 r1) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderConsumptionExp.LIZIZ
            if (r0 == 0) goto L18
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderConsumptionExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L18
        L13:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L18:
            r0 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS339S0000000_41.invoke$448(kotlin.jvm.internal.AFLambdaS339S0000000_41):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (JxVideoHolderConsumptionExp.LIZIZ && ((Number) JxVideoHolderConsumptionExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_sdk_reuse_im_sdk_client", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_player_extend_consumption_style", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (PopupWindowLeakOpt.INSTANCE.getValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "popup_window_leak_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_aweme_status_anim_leak_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_aweme_status_anim_leak_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "live_relative_layout_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        LiveHostInitExecutor liveHostInitExecutor = LiveHostInitExecutor.INSTANCE;
        Boolean value = liveHostInitExecutor.getInitObservable().getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            liveHostInitExecutor.getInitObservable().onNext(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        ThreadMessageInitConfig threadMessageInitConfig = ImSdkThreadMsgInitExperiment.DEFAULT;
        ThreadMessageInitConfig threadMessageInitConfig2 = (ThreadMessageInitConfig) aBManager.getValueSafely(true, "im_sdk_thread_msg_init_config", 31744, ThreadMessageInitConfig.class, threadMessageInitConfig);
        if (threadMessageInitConfig2 != null) {
            return threadMessageInitConfig2;
        }
        return threadMessageInitConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IndependentTaskManager independentTaskManager = IndependentTaskManager.LIZ;
        Object value = IndependentTaskManager.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return Boolean.valueOf(((Keva) value).getBoolean("live_multi_task_independent_switch_status", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_feed_detail_ecommerce_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        C20301414Oz c20301414Oz = LongVideoStyleOptExp.LIZ;
        C20301414Oz c20301414Oz2 = (C20301414Oz) aBManager.getValueSafely(true, "long_video_plus_feed_style_new_exp_opt", 31744, C20301414Oz.class, c20301414Oz);
        if (c20301414Oz2 != null) {
            return c20301414Oz2;
        }
        return c20301414Oz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(((C20301414Oz) LongVideoStyleOptExp.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(((C20301414Oz) LongVideoStyleOptExp.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        LuckyDogTaskManager.INSTANCE.getClass();
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl != null) {
            return luckyDogTaskImpl.getLuckyActivationTaskService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (BackFakeQuitExp.LIZIZ() != 1 && BackFakeQuitExp.LIZIZ() != 2 && BackFakeQuitExp.LIZIZ() != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        RequestZTConfig requestZTConfig = (RequestZTConfig) ABManager.getInstance().getValueSafely(true, "im_sdk_request_zt", 31744, RequestZTConfig.class, SDKRequestZTExperiment.DEFAULT);
        if (requestZTConfig == null) {
            return SDKRequestZTExperiment.INSTANCE.getDEFAULT();
        }
        return requestZTConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (BackFakeQuitExp.LIZIZ() != 2 && BackFakeQuitExp.LIZIZ() != 3) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "use_fake_quit", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bottom_tab_status_bar_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bottom_tab_status_bar_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ILiveMiniAppService iLiveMiniAppService;
        ILive live = LiveOuterService.LLLLLLIL().getLive();
        if (live != null && (iLiveMiniAppService = (ILiveMiniAppService) live.liveMiniAppService(ILiveMiniAppService.class)) != null) {
            iLiveMiniAppService.closeFloatWindow();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        MiniAppFeedAnchorOptimizeAB miniAppFeedAnchorOptimizeAB = MiniAppFeedAnchorOptimizeAB.INSTANCE;
        boolean z = true;
        if (miniAppFeedAnchorOptimizeAB.getOptType() != 1 && miniAppFeedAnchorOptimizeAB.getOptType() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (MiniAppFeedAnchorOptimizeAB.INSTANCE.getOptType() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mp_feed_anchor_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SendMsgWsRetryIntervalConfig sendMsgWsRetryIntervalConfig = (SendMsgWsRetryIntervalConfig) ABManager.getInstance().getValueSafely(true, "imsdk_send_msg_ws_retry", 31744, SendMsgWsRetryIntervalConfig.class, SendMsgWsRetryIntervalExperiment.DEFAULT);
        if (sendMsgWsRetryIntervalConfig == null) {
            return SendMsgWsRetryIntervalExperiment.INSTANCE.getDEFAULT();
        }
        return sendMsgWsRetryIntervalConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("mix_upper_limit_count", LivePhotoEditExperiments.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "medium_chan_use_bg_color", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "medium_chan_use_bg_color", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "related_video_use_bg_color_twocol", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "related_video_use_bg_color_twocol", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "related_video_use_bg_color_onecol", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "related_video_use_bg_color_onecol", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = MLChannelCardAutoPlay.LIZ;
        boolean z = true;
        if (((Number) MLChannelCardAutoPlay.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_card_auto_play_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SplitDbMigrateConfig splitDbMigrateConfig = (SplitDbMigrateConfig) SettingsManager.getInstance().getValueSafely("im_split_db_migrate_config", SplitDbMigrateConfig.class, SplitDbMigrateSettings.DEFAULT);
        if (splitDbMigrateConfig == null) {
            return SplitDbMigrateSettings.INSTANCE.getDEFAULT();
        }
        return splitDbMigrateConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ml_channel_feed_error_code", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_feed_error_code", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ml_channel_gesture_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_gesture_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (MLChannelSmallWindowExp.LIZ() != 1 && MLChannelSmallWindowExp.LIZ() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Perf perf = Perf.LIZ;
        TransmitHandler transmitHandler = new TransmitHandler(((HandlerThread) Perf.LIZLLL.getValue()).getLooper());
        QmiHandler.setName2(transmitHandler, "Perf$workerHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        GroupMemberUpdateFetchMinIndexConfig groupMemberUpdateFetchMinIndexConfig = ImGroupMemberUpdateFetchMinIndexSetting.DEFAULT;
        GroupMemberUpdateFetchMinIndexConfig groupMemberUpdateFetchMinIndexConfig2 = (GroupMemberUpdateFetchMinIndexConfig) settingsManager.getValueSafely("im_group_member_update_fetch_min_index_setting", GroupMemberUpdateFetchMinIndexConfig.class, groupMemberUpdateFetchMinIndexConfig);
        if (groupMemberUpdateFetchMinIndexConfig2 != null) {
            return groupMemberUpdateFetchMinIndexConfig2;
        }
        return groupMemberUpdateFetchMinIndexConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_mediumvideo_window_play_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = MLUGFeatureExp.LIZ;
        boolean z = true;
        if (((Number) MLUGFeatureExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ug_client_feature_enable", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(((C14PC) MLChannelFirstScreenCoverOpt.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if ((((Number) NetGsonPreloadExperiment.LIZ.getValue()).intValue() & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if ((((Number) NetGsonPreloadExperiment.LIZ.getValue()).intValue() & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if ((((Number) NetGsonPreloadExperiment.LIZ.getValue()).intValue() & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "net_gson_preload_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_count_conflict_check", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_count_hide_check", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(NoticeListService.class, false);
        if (serviceFromMap != null) {
            return (NoticeListService) serviceFromMap;
        }
        return NoticeListServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_common_subscribe_hint_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        int[] iArr = GeneralNoticeMigrationConfigExitTypeExperiment.LIZ;
        int[] iArr2 = (int[]) aBManager.getValueSafely(true, "im_notice_fake_cell_frequency_optimize_service_type", 31744, int[].class, iArr);
        if (iArr2 != null) {
            return iArr2;
        }
        return iArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_move_notice_to_local", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_notification_show_unread_dot", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_notice_sidebar_hint_caption", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = GeneralNotificationUISetting.LIZ;
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_official_notice_number_of_lines", 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (GroupErrorProcessConfig) SettingsManager.getInstance().getValueSafely("im_sdk_group_check_user_info", GroupErrorProcessConfig.class, SdkOptionsGroupCheckUserInfo.DEFAULT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMLog.i("notice", "enable notice cache");
        return new GeneralNoticeCacheManager(C1857550yKU.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (C851220XKr.LIZIZ.LJIIZILJ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sidebar_official_notice", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return (NoticeApi) PlatformAbility.LIZIZ.getNetwork().LIZ(NoticeApi.class, "https://aweme.snssdk.com");
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_cover_use_argb8888_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ABManager aBManager = ABManager.getInstance();
        C14P2 c14p2 = FeedSlidesVideoPreRenderExp.LIZ;
        C14P2 c14p22 = (C14P2) aBManager.getValueSafely(true, "feed_slides_video_pre_render", 31744, C14P2.class, c14p2);
        if (c14p22 != null) {
            return c14p22;
        }
        return c14p2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(((C14P2) FeedSlidesVideoPreRenderExp.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((C14P2) FeedSlidesVideoPreRenderExp.LIZIZ.getValue()).LIZIZ() && FeedSlidesVideoPreRenderExp.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if (((C14P2) FeedSlidesVideoPreRenderExp.LIZIZ.getValue()).LIZJ() && FeedSlidesVideoPreRenderExp.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(((C14P2) FeedSlidesVideoPreRenderExp.LIZIZ.getValue()).LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        Lazy lazy = MLChannelVideoPreRenderExperiments.LIZ;
        if (((Number) MLChannelVideoPreRenderExperiments.LIZIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_video_prerender_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "opip_cover_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "opip_cover_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_bottom_tab_mutli_screen_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = com.ss.android.ugc.aweme.payment.trace.TraceMonitor.LIZ;
        TransmitHandler transmitHandler = new TransmitHandler(((HandlerThread) com.ss.android.ugc.aweme.payment.trace.TraceMonitor.LJIIIIZZ.getValue()).getLooper());
        QmiHandler.setName2(transmitHandler, "TraceMonitor$azyncHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_center_app_widget_guide_style", 31744, 0) != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        int i;
        int intValue = ABManager.getInstance().getIntValue(true, "playlet_center_app_widget_guide_style", 31744, 0);
        if (intValue != 1) {
            if (intValue != 2) {
                i = -1;
            } else {
                i = 15;
            }
        } else {
            i = 5;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = VideoAnchorIntoPlayletInnerOptExperiment.LIZ;
        boolean z = true;
        if (((Number) VideoAnchorIntoPlayletInnerOptExperiment.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_anchor_into_playlet_inner_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_cancel_in_progress_ai_task_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "effect_file_cache_opti_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_downgrade_algo_when_drag_sticker_interval", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_downgrade_algo_when_drag_sticker_interval", 31744, -1) == -1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = ReplayAllAttributeExp.LIZ;
        boolean z = true;
        if (((Number) ReplayAllAttributeExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "replay_all_attribute_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = ReplayKeyActionExp.LIZ;
        boolean z = true;
        if (((Number) ReplayKeyActionExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "replay_key_action_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = ReplayOPPODumpExp.LIZ;
        boolean z = true;
        if (((Number) ReplayOPPODumpExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "replay_oppo_dump_exp", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = ReplayThreadDumpExp.LIZ;
        boolean z = true;
        if (((Number) ReplayThreadDumpExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "replay_thread_dump_exp", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = ReplayTouchEventDetectExp.LIZ;
        boolean z = true;
        if (((Number) ReplayTouchEventDetectExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "replay_touch_detect_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "replay_upload_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = ReplayUseNewScreenRecordDetectExp.LIZ;
        boolean z = true;
        if (((Number) ReplayUseNewScreenRecordDetectExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "replay_use_new_screen_record_exp", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_inner_rerank_delete_duplicate", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_inner_rerank_delete_duplicate", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_inner_rerank_delete_duplicate_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_inner_rerank_delete_duplicate_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_pad_and_fold_update_tab_width", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_pad_and_fold_update_tab_width", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_pad_and_fold_width", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_pad_and_fold_width", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "multi_column_anchor_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "multi_column_anchor_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "multi_column_check_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "multi_column_check_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "multi_column_find_aweme_position_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "multi_column_find_aweme_position_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "rerank_enter_position_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "rerank_enter_position_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "stagger_auto_play_first_long_video_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "stagger_auto_play_first_long_video_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "judge_is_note_after_launch_to_album", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "judge_is_note_after_launch_to_album", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ckresource_enable_cache_bridge", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ckresource_enable_model_check_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ckresource_enable_ttdownloader", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_camera_position", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        String stringValue = SettingsManager.getInstance().getStringValue("close_friend_visible_privacy_tag_text", "密友可见");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (StringsKt__StringsKt.isBlank(stringValue)) {
            Lazy lazy = CloseFriendVisiblePrivacyTagTextSetting.LIZ;
            return "密友可见";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "optimize_hotspot_publish_tag", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "optimize_hotspot_publish_tag", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        String stringValue = SettingsManager.getInstance().getStringValue("friends_visible_privacy_tag_text", "朋友可见");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (StringsKt__StringsKt.isBlank(stringValue)) {
            String str = FriendsVisiblePrivacyTagTextSetting.LIZ;
            return FriendsVisiblePrivacyTagTextSetting.LIZ;
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dialog_showing_leak_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dialog_showing_leak_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "studio_camera_auto_back", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        if ((SideBarLoadOptV1AB.LJ() & 2) == 0 && !SideBarLoadOptV1AB.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sidebar_opt_v1", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "flame_notice_item", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "high_fans_more_tabs_notice_page", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_high_fans_other_tab_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "monitor_traffic_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "high_fans_can_receive_recommend_notice", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_group_consistency_check_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_hint_consistency_check_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "interaction_notice_number_bad_case_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "interaction_notice_downgrade_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_notice_entracne_style_exp_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "interaction_notice_latency_monitor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_notice_deserialize_message_mob_params_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "monitor_traffic_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Long.valueOf(RangesKt___RangesKt.coerceAtLeast(1, CampaignPageReleaseStrategy.LIZJ().getMemMonitorInterval()) * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_red_packet_close_timer", 31744, 0) == 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_red_packet_close_timer", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_pendant_md5_check", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_pendant_md5_check", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Disposable disposable = GlobalPopupManager.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        GlobalPopupManager.LJIIJJI();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            DuxToast.showText(currentActivity, "触发成功");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "remove_pendant_when_data_null", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "remove_pendant_when_data_null", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_pendant_debug_mock_capsule", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_pendant_debug_mock_capsule", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_collapse_when_trans", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_collapse_when_trans", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_show_bubble", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_show_bubble", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_capsule_show_progress", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_capsule_show_progress", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_capsule_show_text", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_capsule_show_text", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "optimize_big_lottie_view_trans", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "optimize_big_lottie_view_trans", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "revert_multi_replace_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "revert_multi_replace_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"MessageModel_initMessageList1", "MessageModel_initMessageList2", "MessageModel_initMessageList3", "MessageModel_initMessageList4", "MessageModel_initMessageListByIndex"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_jump_when_small", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_jump_when_small", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "show_trans_anim", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "show_trans_anim", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        CampaignPageReleaseStrategy.XTabSceneList xTabSceneList = CampaignPageReleaseStrategy.LIZJ().getXTabSceneList();
        if (xTabSceneList != null) {
            return xTabSceneList.getPageHide();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_page_surface_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        VideoSmartSlideConfig videoSmartSlideConfig = VideoSlideConfigOpt.LIZ;
        VideoSlideConfigOpt.LIZ = (VideoSmartSlideConfig) ABManager.getInstance().getValueSafely(true, "video_slide_config_opt", 31744, VideoSmartSlideConfig.class, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_fix_horizontal_card_anchor", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_fix_horizontal_card_anchor", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_fix_sub_holder_card_anchor", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_fix_sub_holder_card_anchor", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        int iLIZ;
        if (EditGenericEffectPanelEnable.LIZ()) {
            iLIZ = ((Number) EditGenericEffectPanelHotsCounts.LIZ.getValue()).intValue();
        } else {
            iLIZ = C20306214Qv.LIZ();
        }
        return Integer.valueOf(iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        int iLIZ;
        if (EditGenericEffectPanelEnable.LIZ()) {
            iLIZ = ((Number) EditGenericEffectPanelHotsCounts.LIZ.getValue()).intValue();
        } else {
            iLIZ = C20306214Qv.LIZ();
        }
        return Integer.valueOf(iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "x_video_pro_optimize_douyin", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "x_video_pro_optimize_douyin", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean zIsDebug;
        MonitorProcessor.LIZLLL.getClass();
        IAccountSdkMonitorService iAccountSdkMonitorServiceLIZ = MonitorProcessor.LIZ();
        if (iAccountSdkMonitorServiceLIZ != null) {
            zIsDebug = iAccountSdkMonitorServiceLIZ.isDebug();
        } else {
            zIsDebug = false;
        }
        return Boolean.valueOf(zIsDebug);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get());
        QmiHandler.setName2(transmitHandler, "DataPatchServiceV4$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC20335314aq<Ctrl>() { // from class: X.14ao
            @Override // X.InterfaceC20335314aq
            public final boolean LIZ(Ctrl obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                if (obj == Ctrl.HttpPoll) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC20335314aq
            public final void LIZIZ(BsyncHeader header, List<BsyncTopic> topics) {
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(topics, "topics");
                C20332614aP.LIZLLL("received http poll cmd, do http poll");
                ((InterfaceC20315814Un) C0HKM.LIZ(InterfaceC20315814Un.class)).LJJJJLL(Reason.HttpPollCtrl.getValue(), true);
            }
        });
        arrayList.add(new InterfaceC20335314aq<Ctrl>() { // from class: X.14an
            @Override // X.InterfaceC20335314aq
            public final boolean LIZ(Ctrl obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                if (obj == Ctrl.NeedAck) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC20335314aq
            public final void LIZIZ(BsyncHeader header, List<BsyncTopic> topics) {
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(topics, "topics");
                C20332614aP.LIZLLL("received ack poll cmd, do http poll");
                ((InterfaceC20315814Un) C0HKM.LIZ(InterfaceC20315814Un.class)).LJJJJLL(Reason.DataAck.getValue(), false);
            }
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get());
        QmiHandler.setName2(transmitHandler, "ProtocolProcessorV4$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return ExecutorsKt.from((ExecutorService) new TransmitThreadPoolExecutor(PigeonDispatchers.LIZ, PigeonDispatchers.LIZIZ, PigeonDispatchers.LIZJ, TimeUnit.SECONDS, new LinkedBlockingQueue(), new MonitorExecutor$EventThreadFactory("pigeon-default-dispatcher")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = IMEnterChatServiceLogicDispatchOptExp.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = AdaptationOptimizeVnExperiment.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        Lazy lazy = SupportBgConnectionConfigNew.LIZIZ;
        if (((C14P8) lazy.getValue()).LIZ() && ((C14P8) lazy.getValue()).LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            SearchLifeLocationDialogConfig.PoiInfoRequestConfig poiInfoRequestConfig = SearchLifeLocationDialogConfig.LIZ;
            SearchLifeLocationDialogConfig.PoiInfoRequestConfig poiInfoRequestConfig2 = (SearchLifeLocationDialogConfig.PoiInfoRequestConfig) settingsManager.getValueSafely("search_poi_info_request_config", SearchLifeLocationDialogConfig.PoiInfoRequestConfig.class, poiInfoRequestConfig);
            if (poiInfoRequestConfig2 == null) {
                SearchLifeLocationDialogConfig.PoiInfoRequestConfig poiInfoRequestConfig3 = SearchLifeLocationDialogConfig.LIZ;
                return poiInfoRequestConfig;
            }
            return poiInfoRequestConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.abs1.SearchLifeLocationDialogConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SearchLifeLocationDialogConfig.PoiInfoRequestConfig poiInfoRequestConfig4 = SearchLifeLocationDialogConfig.LIZ;
            return SearchLifeLocationDialogConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IABParcelWrapperService.LIZ.getClass();
        IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
        ContentPrefNoticeAb.LIZ.getClass();
        ContentPrefNoticeConfig contentPrefNoticeConfig = ContentPrefNoticeAb.LIZIZ;
        ContentPrefNoticeConfig contentPrefNoticeConfig2 = (ContentPrefNoticeConfig) iABParcelWrapperServiceLIZ.LIZIZ(false, ContentPrefNoticeAb.class, ContentPrefNoticeConfig.class, contentPrefNoticeConfig);
        if (contentPrefNoticeConfig2 == null && (contentPrefNoticeConfig2 = (ContentPrefNoticeConfig) ABManager.getInstance().getValueSafely(true, "content_pref_notice_config", 31744, ContentPrefNoticeConfig.class, contentPrefNoticeConfig)) == null) {
            return contentPrefNoticeConfig;
        }
        return contentPrefNoticeConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        if (C1IIL.LJ()) {
            C14SR c14sr = new C14SR();
            c14sr.LIZLLL();
            c14sr.LJ();
            c14sr.LIZJ();
            return c14sr;
        }
        ABManager aBManager = ABManager.getInstance();
        C14SR c14sr2 = ViewPagerPopulateOptAB.LIZ;
        C14SR c14sr3 = (C14SR) aBManager.getValueSafely(true, "vp_opt_ab", 31744, C14SR.class, c14sr2);
        if (c14sr3 == null) {
            return c14sr2;
        }
        return c14sr3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        SparseArray sparseArray = new SparseArray();
        LoadFactoryEnum[] loadFactoryEnumArrValues = LoadFactoryEnum.values();
        ArrayList arrayList = new ArrayList(loadFactoryEnumArrValues.length);
        for (LoadFactoryEnum loadFactoryEnum : loadFactoryEnumArrValues) {
            sparseArray.put(loadFactoryEnum.getKey(), loadFactoryEnum);
            arrayList.add(Unit.INSTANCE);
        }
        return sparseArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            SurfaceSizeMonitorConfig surfaceSizeMonitorConfig = FeedSurfaceSizeMonitorSettings.LIZ;
            SurfaceSizeMonitorConfig surfaceSizeMonitorConfig2 = (SurfaceSizeMonitorConfig) settingsManager.getValueSafely("common_feed_surface_size_monitor_settings", SurfaceSizeMonitorConfig.class, surfaceSizeMonitorConfig);
            if (surfaceSizeMonitorConfig2 == null) {
                SurfaceSizeMonitorConfig surfaceSizeMonitorConfig3 = FeedSurfaceSizeMonitorSettings.LIZ;
                return surfaceSizeMonitorConfig;
            }
            return surfaceSizeMonitorConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.FeedSurfaceSizeMonitorSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SurfaceSizeMonitorConfig surfaceSizeMonitorConfig4 = FeedSurfaceSizeMonitorSettings.LIZ;
            return FeedSurfaceSizeMonitorSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C14R2 c14r2 = FeedLiveReserveBottomSettings.LIZ;
            C14R2 c14r22 = (C14R2) aBManager.getValueSafely(true, "feed_live_bottom_reserve_style", 31744, C14R2.class, c14r2);
            if (c14r22 != null) {
                return c14r22;
            }
            return c14r2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.set1.FeedLiveReserveBottomSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return FeedLiveReserveBottomSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        WsFrontierExportService wsFrontierExportServiceLIZJ;
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(WsFrontierExportService.class, false);
            if (serviceFromMap != null) {
                wsFrontierExportServiceLIZJ = (WsFrontierExportService) serviceFromMap;
            } else {
                wsFrontierExportServiceLIZJ = WsFrontierExportServiceImpl.LIZJ();
            }
            return wsFrontierExportServiceLIZJ.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.WsChannelBridge$payloadParserProxy$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C14PE c14pe = IMASRSetting.LIZ;
            C14PE c14pe2 = (C14PE) settingsManager.getValueSafely("im_audio_to_text_config", C14PE.class, c14pe);
            if (c14pe2 == null) {
                C14PE c14pe3 = IMASRSetting.LIZ;
                return c14pe;
            }
            return c14pe2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMASRSetting$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C14PE c14pe4 = IMASRSetting.LIZ;
            return IMASRSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C14OO c14oo = ImMessageCardRefreshSetting.LIZ;
            C14OO c14oo2 = (C14OO) settingsManager.getValueSafely("im_message_card_update_config_key", C14OO.class, c14oo);
            if (c14oo2 == null) {
                C14OO c14oo3 = ImMessageCardRefreshSetting.LIZ;
                return c14oo;
            }
            return c14oo2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImMessageCardRefreshSetting$allConfig$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C14OO c14oo4 = ImMessageCardRefreshSetting.LIZ;
            return ImMessageCardRefreshSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<C20453214tr> listLIZJ = ((C14OO) ImMessageCardRefreshSetting.LIZIZ.getValue()).LIZJ();
        if (listLIZJ != null) {
            for (C20453214tr c20453214tr : listLIZJ) {
                Integer numLIZ = c20453214tr.LIZ();
                if (numLIZ != null) {
                    linkedHashMap.put(Integer.valueOf(numLIZ.intValue()), c20453214tr);
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("im_service_init_opt_repo", 0).getString("config", "");
            if (!TextUtils.isEmpty(string)) {
                OptConfigTypeAdapter optConfigTypeAdapter = OptConfigTypeAdapter.LIZ;
                JsonReader jsonReader = new JsonReader(new StringReader(string));
                optConfigTypeAdapter.getClass();
                return OptConfigTypeAdapter.LIZ(jsonReader);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.api.exp1.IMServiceInitOptAB$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return IMServiceInitOptAB.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C14QF c14qf = ABIMAudioKitCrashSetting.LIZ;
            C14QF c14qf2 = (C14QF) settingsManager.getValueSafely("im_audiokit_crash_fix", C14QF.class, c14qf);
            if (c14qf2 == null) {
                C14QF c14qf3 = ABIMAudioKitCrashSetting.LIZ;
                return c14qf;
            }
            return c14qf2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.audiorecord.ABIMAudioKitCrashSetting$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C14QF c14qf4 = ABIMAudioKitCrashSetting.LIZ;
            return ABIMAudioKitCrashSetting.LIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$377(kotlin.jvm.internal.AFLambdaS339S0000000_41 r4) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingNetWorkExp.LIZIZ
            java.lang.Object r4 = r0.getValue()
            int[] r4 = (int[]) r4
            int r0 = r4.length
            r3 = 0
            r2 = 1
            if (r0 != 0) goto L21
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto L1c
        L1b:
            r3 = 1
        L1c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L21:
            int r1 = com.bytedance.ttnet.TTNetInit.getEffectiveConnectionType()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto L1c
            boolean r0 = kotlin.collections.ArraysKt.contains(r4, r1)
            if (r0 == 0) goto L1c
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS339S0000000_41.invoke$377(kotlin.jvm.internal.AFLambdaS339S0000000_41):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C14OQ c14oq = ImShootReplyKConfigSettings.LIZIZ;
            C14OQ c14oq2 = (C14OQ) settingsManager.getValueSafely("im_shoot_reply_config_info_key", C14OQ.class, c14oq);
            if (c14oq2 == null) {
                ImShootReplyKConfigSettings.LIZ.getClass();
                return c14oq;
            }
            return c14oq2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImShootReplyKConfigSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ImShootReplyKConfigSettings.LIZ.getClass();
            return ImShootReplyKConfigSettings.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        StrategyConfig strategyConfigLJ = IMServiceInitOptAB.LJ();
        int iCoerceAtLeast = 1;
        if (strategyConfigLJ != null) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(strategyConfigLJ.LJIIIIZZ(), 1);
        }
        builderNewBuilder.nThread(iCoerceAtLeast);
        builderNewBuilder.LIZIZ = "IMTaskHandler";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        C20436914rE c20436914rE = new C20436914rE();
        DefaultFlavorService.LIZIZ().LJIILLIIL();
        c20436914rE.LIZJ = false;
        AuthType authType = DefaultFlavorService.LIZIZ().getAuthType();
        Intrinsics.checkNotNullParameter(authType, "<set-?>");
        c20436914rE.LJ = authType;
        Lazy lazy = SessionCacheExperiment.LIZ;
        c20436914rE.LIZIZ = 20;
        DefaultMessageTabFlavorService.LJIJI().LJIIIIZZ();
        c20436914rE.LIZLLL = true;
        IMMessagesNewTabLabelDataControl.getQueryUnlabeledConvNum$im_export_release();
        c20436914rE.LIZ = 1;
        return c20436914rE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            CommonSettingData commonSettingData = AudioRecordCommonSetting.LIZ;
            CommonSettingData commonSettingData2 = (CommonSettingData) settingsManager.getValueSafely("im_audio_kit_record_common_setting", CommonSettingData.class, commonSettingData);
            if (commonSettingData2 == null) {
                CommonSettingData commonSettingData3 = AudioRecordCommonSetting.LIZ;
                return commonSettingData;
            }
            return commonSettingData2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.ex.AudioRecordCommonSetting$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            CommonSettingData commonSettingData4 = AudioRecordCommonSetting.LIZ;
            return AudioRecordCommonSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        ImThreadPoolExecutor imThreadPoolExecutor = new ImThreadPoolExecutor(ImThreadManager.LJ, ImThreadManager.LJFF, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0Gyg
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IM-BACKGROUND-");
                sb.append(atomicInteger.getAndIncrement());
                return new TransmitThread(null, runnable, StringBuilderCache.release(sb));
            }
        }, ImThreadManager.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(imThreadPoolExecutor, true);
        return imThreadPoolExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        ImThreadPoolExecutor imThreadPoolExecutor = new ImThreadPoolExecutor(ImThreadManager.LJ / 2, ImThreadManager.LJFF / 2, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0Gyh
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IM-high_Priority_THREAD-");
                sb.append(atomicInteger.getAndIncrement());
                return new TransmitThread(null, runnable, StringBuilderCache.release(sb));
            }
        }, ImThreadManager.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(imThreadPoolExecutor, true);
        if (ImEnterChatThreadPriorityOptExp.getIS_OPEN()) {
            ThreadPoolService.INSTANCE.transformExecutor(imThreadPoolExecutor, 11);
        }
        return imThreadPoolExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        int i;
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        if (ImEnterChatThreadPriorityOptExp.getIS_EXP_2()) {
            i = 64;
        } else {
            i = 128;
        }
        return new ImThreadPoolExecutor(0, i, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: X.0v0K
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                if (IMAddThreadCountOnScrollSetting.LIZ()) {
                    int andIncrement = atomicInteger.getAndIncrement();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IM-IO-");
                    sb.append(andIncrement);
                    TransmitThread transmitThread = new TransmitThread(null, runnable, StringBuilderCache.release(sb));
                    ImThreadManager imThreadManager = ImThreadManager.LIZ;
                    ImThreadManager.LJIIIIZZ.put(Integer.valueOf(andIncrement), Long.valueOf(transmitThread.getId()));
                    return transmitThread;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IM-IO-");
                sb2.append(atomicInteger.getAndIncrement());
                return new TransmitThread(null, runnable, StringBuilderCache.release(sb2));
            }
        }, ImThreadManager.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Lazy lazy = JxFeedRecommendStyle.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        Lazy lazy = LongVideoStyleOptExp.LIZIZ;
        if (!((C20301414Oz) lazy.getValue()).LIZ() && !((C20301414Oz) lazy.getValue()).LIZIZ()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C154S c154s = MLChannelCoverDowngradeOpt.LIZ;
            C154S c154s2 = (C154S) aBManager.getValueSafely(true, "ml_channel_feed_cover_downgrade", 31744, C154S.class, c154s);
            if (c154s2 == null) {
                C154S c154s3 = MLChannelCoverDowngradeOpt.LIZ;
                return c154s;
            }
            return c154s2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLChannelCoverDowngradeOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C154S c154s4 = MLChannelCoverDowngradeOpt.LIZ;
            return MLChannelCoverDowngradeOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C20299514Og c20299514Og = MLChannelCoverImageHeicOpt.LIZ;
            C20299514Og c20299514Og2 = (C20299514Og) aBManager.getValueSafely(true, "ml_channel_cover_heic_opt", 31744, C20299514Og.class, c20299514Og);
            if (c20299514Og2 == null) {
                C20299514Og c20299514Og3 = MLChannelCoverImageHeicOpt.LIZ;
                return c20299514Og;
            }
            return c20299514Og2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLChannelCoverImageHeicOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C20299514Og c20299514Og4 = MLChannelCoverImageHeicOpt.LIZ;
            return MLChannelCoverImageHeicOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C14PB c14pb = MLChannelFirstFeedReadOpt.LIZ;
            C14PB c14pb2 = (C14PB) aBManager.getValueSafely(true, "homepage_mediumvideo_first_feed_read_opt", 31744, C14PB.class, c14pb);
            if (c14pb2 == null) {
                C14PB c14pb3 = MLChannelFirstFeedReadOpt.LIZ;
                return c14pb;
            }
            return c14pb2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLChannelFirstFeedReadOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C14PB c14pb4 = MLChannelFirstFeedReadOpt.LIZ;
            return MLChannelFirstFeedReadOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C14PC c14pc = MLChannelFirstScreenCoverOpt.LIZ;
            C14PC c14pc2 = (C14PC) aBManager.getValueSafely(true, "ml_channel_first_screen_cover_opt", 31744, C14PC.class, c14pc);
            if (c14pc2 == null) {
                C14PC c14pc3 = MLChannelFirstScreenCoverOpt.LIZ;
                return c14pc;
            }
            return c14pc2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLChannelFirstScreenCoverOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C14PC c14pc4 = MLChannelFirstScreenCoverOpt.LIZ;
            return MLChannelFirstScreenCoverOpt.LIZ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, X.14OL] */
    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new C14OL();
        }
        C14OL c14ol = (C14OL) callScope.getCallResult().value;
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = AutoRefreshSetting.LIZ;
        C14OL c14ol2 = (C14OL) settingsManager.getValueSafely("ml_video_channel_auto_refresh", C14OL.class, null);
        if (c14ol2 != null) {
            return c14ol2;
        }
        return c14ol;
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        C14PF c14pf;
        try {
            c14pf = (C14PF) ABManager.getInstance().getValueSafely(true, "im_mark_move_notice_new_freqency_setting", 31744, C14PF.class, GeneralNoticeMigrationConfigExitInfoExperiment.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.ab.GeneralNoticeMigrationConfigExitInfoExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            c14pf = GeneralNoticeMigrationConfigExitInfoExperiment.LIZ;
        }
        if (c14pf == null) {
            return GeneralNoticeMigrationConfigExitInfoExperiment.LIZ;
        }
        return c14pf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        C20301214Ox c20301214Ox;
        try {
            c20301214Ox = (C20301214Ox) ABManager.getInstance().getValueSafely(true, "im_notice_sidebar_hint_compress", 31744, C20301214Ox.class, GeneralNoticeSidebarCompressExperiment.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.ab.GeneralNoticeSidebarCompressExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            c20301214Ox = GeneralNoticeSidebarCompressExperiment.LIZ;
        }
        if (c20301214Ox == null) {
            return GeneralNoticeSidebarCompressExperiment.LIZ;
        }
        return c20301214Ox;
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        Lazy lazy = NoticePopMenuOptSetting.LIZ;
        if (!((Boolean) NoticePopMenuOptSetting.LIZ.getValue()).booleanValue() && !IMInternalProxy.get().getExperimentService().LJJI()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMSdkTraceConfig iMSdkTraceConfig;
        try {
            iMSdkTraceConfig = (IMSdkTraceConfig) SettingsManager.getInstance().getValue("im_sdk_trace_config", IMSdkTraceConfig.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.op.SdkOptionsTraceConfigSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            iMSdkTraceConfig = SdkOptionsTraceConfigSettings.INSTANCE.getDEFAULT();
        }
        if (iMSdkTraceConfig == null) {
            return SdkOptionsTraceConfigSettings.INSTANCE.getDEFAULT();
        }
        return iMSdkTraceConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMLog2.LJIIJ(IMModuleTag.IM_LAUNCH_TASK, "call SDKManager.preAsyncConversation", null);
        SDKManager sDKManager = SDKManager.a;
        C20434714qs.a.LIZ();
        if (SDKManager.c != 1) {
            sDKManager.LJIIJ("preAsyncConversation", IMEnum.LoginSdkSource.INTERNAL);
        }
        Task.call(new Callable() { // from class: X.14qv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                IMLog2.LJIIJ(IMModuleTag.IM_LAUNCH_TASK, "call SDKManager.preAsyncConversationInner", null);
                IConversationListModel iConversationListModelLJ = C20433614qh.LJ();
                PreAsyncInfo.Builder builderCreatePreAsyncInfoBuilder = SDKManager.o.getBeanCreateService().createPreAsyncInfoBuilder();
                builderCreatePreAsyncInfoBuilder.LIZIZ("conversationNotAllLoaded");
                iConversationListModelLJ.P2(builderCreatePreAsyncInfoBuilder.LIZ());
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        SDKManager.e = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            CategoryEffectFetchByPage categoryEffectFetchByPage = (CategoryEffectFetchByPage) SettingsManager.getInstance().getValueSafely("effect_fetch_by_page", CategoryEffectFetchByPage.class, CategoryEffectFetchByPageExperiment.DEFAULT);
            if (categoryEffectFetchByPage == null) {
                return CategoryEffectFetchByPageExperiment.INSTANCE.getDEFAULT();
            }
            return categoryEffectFetchByPage;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.CategoryEffectFetchByPageExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return CategoryEffectFetchByPageExperiment.INSTANCE.getDEFAULT();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Set<String> setKeySet;
        JsonObject targetPageMemConfig = CampaignPageReleaseStrategy.LIZJ().getTargetPageMemConfig();
        if (targetPageMemConfig != null && (setKeySet = targetPageMemConfig.keySet()) != null && (!setKeySet.isEmpty())) {
            return new ActivityChangeMonitor();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IABParcelWrapperService.LIZ.getClass();
        IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
        GeckoExperiments.LIZ.getClass();
        GeckoExperimentsType geckoExperimentsType = GeckoExperiments.LIZIZ;
        GeckoExperimentsType geckoExperimentsType2 = (GeckoExperimentsType) iABParcelWrapperServiceLIZ.LIZIZ(false, GeckoExperiments.class, GeckoExperimentsType.class, geckoExperimentsType);
        if (geckoExperimentsType2 == null) {
            return (GeckoExperimentsType) ABManager.getInstance().getValueSafely(true, "gecko_experiments", 31744, GeckoExperimentsType.class, geckoExperimentsType);
        }
        return geckoExperimentsType2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        try {
            Field instance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ecom.bcm.track.impl.monitor.RequestBstMonitor").getDeclaredField("INSTANCE");
            Intrinsics.checkExpressionValueIsNotNull(instance, "instance");
            instance.setAccessible(true);
            Object obj = instance.get(null);
            if (obj != null) {
                return (C14S1) obj;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.bcm.track.api.monitor.IRequestBstMonitor");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.api.EcomBcmTracker$monitor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.INSTANCE.bcm("EcomBcmTracker", false, new ALambdaS833S0100000_2(th, 8));
            return new C14S1() { // from class: X.14S0
                @Override // X.C14S1
                public final Interceptor getInterceptor() {
                    return null;
                }
            };
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        EcomBcmTracker.LIZJ.getClass();
        try {
            try {
                Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ecom.bcm.track.impl.TrackServiceImpl").getDeclaredConstructor(new Class[0]);
                Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(new Object[0]);
                if (objNewInstance != null) {
                    return (C14S2) objNewInstance;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.bcm.track.api.inner.ITrackService");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.api.EcomBcmTracker", "cser", "java/lang/Throwable", ProfileManager.VERSION);
                return new C14S2() { // from class: X.14S3
                    @Override // X.C14S2
                    public final String appendEntranceInfo(IBtmModel iBtmModel, String str, AppendScene appendScene) {
                        return str;
                    }

                    @Override // X.C14S2
                    public final JSONObject appendEntranceInfo(IBtmModel iBtmModel, JSONObject jSONObject, AppendScene appendScene) {
                        return jSONObject;
                    }

                    @Override // X.C14S2
                    public final Map<String, Object> appendEventParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
                        return map;
                    }

                    @Override // X.C14S2
                    public final void appendPageParams(PageFinder pageFinder, BcmParams bcmParams) {
                    }

                    @Override // X.C14S2
                    public final String extractRealUrl(String str) {
                        return "";
                    }

                    @Override // X.C14S2
                    public final String getBcmChainForGlobalProps(Map<String, Object> map) {
                        return null;
                    }

                    @Override // X.C14S2
                    public final InterfaceC1292380jcv getBcmChainInvalidChecker() {
                        return null;
                    }

                    @Override // X.C14S2
                    public final String getBcmChainWithStandardContent(IBtmModel iBtmModel) {
                        return null;
                    }

                    @Override // X.C14S2
                    public final String getBcmChainWithStandardContent(PageFinder pageFinder) {
                        return null;
                    }

                    @Override // X.C14S2
                    public final JSONObject getBcmInfoForGlobalProps(Map<String, Object> map) {
                        return null;
                    }

                    @Override // X.C14S2
                    public final String getCompressedBcmChain(String str, Boolean bool, String str2) {
                        return null;
                    }

                    @Override // X.C14S2
                    public final Map<String, String> getExtraLogParamsForSendLogV3(String str, Map<String, String> map, View view) {
                        return null;
                    }

                    @Override // X.C14S2
                    public final void init() {
                    }

                    @Override // X.C14S2
                    public final BcmParams parseBcmParamsFromLink(String str) {
                        return null;
                    }

                    @Override // X.C14S2
                    public final void setPageParams(PageFinder pageFinder, BcmParams bcmParams) {
                    }

                    @Override // X.C14S2
                    public final void setUnitParams(PageFinder pageFinder, BcmParams bcmParams) {
                    }
                };
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.eco.bc.tr.api.EcomBcmTracker", "cser", "java/lang/Throwable", ProfileManager.VERSION);
            return new C14S2() { // from class: X.14S3
                @Override // X.C14S2
                public final String appendEntranceInfo(IBtmModel iBtmModel, String str, AppendScene appendScene) {
                    return str;
                }

                @Override // X.C14S2
                public final JSONObject appendEntranceInfo(IBtmModel iBtmModel, JSONObject jSONObject, AppendScene appendScene) {
                    return jSONObject;
                }

                @Override // X.C14S2
                public final Map<String, Object> appendEventParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
                    return map;
                }

                @Override // X.C14S2
                public final void appendPageParams(PageFinder pageFinder, BcmParams bcmParams) {
                }

                @Override // X.C14S2
                public final String extractRealUrl(String str) {
                    return "";
                }

                @Override // X.C14S2
                public final String getBcmChainForGlobalProps(Map<String, Object> map) {
                    return null;
                }

                @Override // X.C14S2
                public final InterfaceC1292380jcv getBcmChainInvalidChecker() {
                    return null;
                }

                @Override // X.C14S2
                public final String getBcmChainWithStandardContent(IBtmModel iBtmModel) {
                    return null;
                }

                @Override // X.C14S2
                public final String getBcmChainWithStandardContent(PageFinder pageFinder) {
                    return null;
                }

                @Override // X.C14S2
                public final JSONObject getBcmInfoForGlobalProps(Map<String, Object> map) {
                    return null;
                }

                @Override // X.C14S2
                public final String getCompressedBcmChain(String str, Boolean bool, String str2) {
                    return null;
                }

                @Override // X.C14S2
                public final Map<String, String> getExtraLogParamsForSendLogV3(String str, Map<String, String> map, View view) {
                    return null;
                }

                @Override // X.C14S2
                public final void init() {
                }

                @Override // X.C14S2
                public final BcmParams parseBcmParamsFromLink(String str) {
                    return null;
                }

                @Override // X.C14S2
                public final void setPageParams(PageFinder pageFinder, BcmParams bcmParams) {
                }

                @Override // X.C14S2
                public final void setUnitParams(PageFinder pageFinder, BcmParams bcmParams) {
                }
            };
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Set<WTOExecutePeriod> setKeySet = LiveWTO.INSTANCE.getMWTOTaskManager().LIZLLL.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List list = CollectionsKt___CollectionsKt.toList(setKeySet);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            WTOExecutePeriod wTOExecutePeriod = (WTOExecutePeriod) obj;
            Intrinsics.checkNotNull(wTOExecutePeriod);
            LiveWTO liveWTO = LiveWTO.INSTANCE;
            linkedHashMap.put(obj, new WTOTaskScheduler(wTOExecutePeriod, liveWTO.getMWTOTaskManager(), WTOThreadPoolHelper.INSTANCE.getMCpuMixedCommonThreadPool(), liveWTO.getMSchedulerNotify()));
        }
        concurrentHashMap.putAll(linkedHashMap);
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int[][] iArrLJFF = ViewHolderSlidePreloadExp.LIZ().LJFF();
        if (iArrLJFF != null) {
            for (int[] iArr : iArrLJFF) {
                if (iArr.length == 2) {
                    if (linkedHashMap.get(Integer.valueOf(iArr[0])) == null) {
                        Integer numValueOf = Integer.valueOf(iArr[0]);
                        C20345614cV c20345614cV = LoadFactoryEnum.Companion;
                        int i = iArr[1];
                        c20345614cV.getClass();
                        linkedHashMap.put(numValueOf, CollectionsKt__CollectionsKt.mutableListOf(C20345614cV.LIZ(i)));
                    } else {
                        List list = (List) linkedHashMap.get(Integer.valueOf(iArr[0]));
                        if (list != null) {
                            C20345614cV c20345614cV2 = LoadFactoryEnum.Companion;
                            int i2 = iArr[1];
                            c20345614cV2.getClass();
                            list.add(C20345614cV.LIZ(i2));
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        boolean z;
        ABManager aBManager = ABManager.getInstance();
        C14PT c14pt = ConvCellSmartPredictExp.LIZ;
        C14PT c14pt2 = (C14PT) aBManager.getValueSafely(true, "im_conv_cell_smart_predict", 31744, C14PT.class, c14pt);
        if (c14pt2 == null) {
            c14pt2 = c14pt;
        }
        boolean z2 = true;
        C14PT c14pt3 = (C14PT) ABManager.getInstance().getValueSafely(true, "im_conv_cell_smart_predict_precise", 31744, C14PT.class, C14PU.LIZ);
        if (c14pt3 != null) {
            c14pt = c14pt3;
        }
        if (!c14pt2.LIZIZ() && !c14pt.LIZIZ()) {
            z2 = false;
        }
        float fMax = Math.max(c14pt2.LJFF(), c14pt.LJFF());
        if (!c14pt2.LIZ() && !c14pt.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        return new C14PT(z2, fMax, Math.max(c14pt2.LIZLLL(), c14pt.LIZLLL()), z, Math.max(c14pt2.LIZJ(), c14pt.LIZJ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMSdkOptionsHttpHostConfig iMSdkOptionsHttpHostConfig;
        IMSdkOptionsHttpHostConfig iMSdkOptionsHttpHostConfig2;
        try {
            iMSdkOptionsHttpHostConfig2 = (IMSdkOptionsHttpHostConfig) PlatformAbility.LIZIZ.getPerfOpt().LIZIZ(false, SDKHttpConfigExperiment.class, IMSdkOptionsHttpHostConfig.class, SDKHttpConfigExperiment.INSTANCE.getDEFAULT());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.op.SDKHttpConfigExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            iMSdkOptionsHttpHostConfig = SDKHttpConfigExperiment.INSTANCE.getDEFAULT();
        }
        if (iMSdkOptionsHttpHostConfig2 == null) {
            iMSdkOptionsHttpHostConfig = (IMSdkOptionsHttpHostConfig) ABManager.getInstance().getValueSafely(true, "im_aweme_domain_switch_white_list", 31744, IMSdkOptionsHttpHostConfig.class, SDKHttpConfigExperiment.DEFAULT);
            if (iMSdkOptionsHttpHostConfig == null) {
                return SDKHttpConfigExperiment.INSTANCE.getDEFAULT();
            }
            return iMSdkOptionsHttpHostConfig;
        }
        return iMSdkOptionsHttpHostConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig;
        IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig2;
        try {
            iMSdkOptionsRetryConfig2 = (IMSdkOptionsRetryConfig) PlatformAbility.LIZIZ.getPerfOpt().LIZIZ(false, SDKRetryConfigExperiment.class, IMSdkOptionsRetryConfig.class, SDKRetryConfigExperiment.INSTANCE.getDEFAULT());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.op.SDKRetryConfigExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            iMSdkOptionsRetryConfig = SDKRetryConfigExperiment.INSTANCE.getDEFAULT();
        }
        if (iMSdkOptionsRetryConfig2 == null) {
            iMSdkOptionsRetryConfig = (IMSdkOptionsRetryConfig) ABManager.getInstance().getValueSafely(true, "im_options_retry_config", 31744, IMSdkOptionsRetryConfig.class, SDKRetryConfigExperiment.DEFAULT);
            if (iMSdkOptionsRetryConfig == null) {
                return SDKRetryConfigExperiment.INSTANCE.getDEFAULT();
            }
            return iMSdkOptionsRetryConfig;
        }
        return iMSdkOptionsRetryConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        if (SDKManager.d) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_LAUNCH_TASK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasPreloadConversation: ");
            sb.append(SDKManager.e);
            sb.append(" or hasCalculateUnreadCount: ");
            sb.append(SDKManager.d);
            sb.append(" , return");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        } else {
            IMLog2.LJIIJ(IMModuleTag.IM_LAUNCH_TASK, "call SDKManager.calculateUnreadCount", null);
            SDKManager sDKManager = SDKManager.a;
            C20434714qs.a.LIZ();
            if (SDKManager.c != 1) {
                sDKManager.LJIIJ("calculateUnreadCount", IMEnum.LoginSdkSource.INTERNAL);
            }
            Task.call(new Callable() { // from class: X.0JjP
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    IMLog2.LJIIJ(IMModuleTag.IM_LAUNCH_TASK, "call SDKManager.calculateUnreadCountInner", null);
                    C20433614qh.LJ().M0();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            SDKManager.d = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        Object objCreateFailure;
        Object obj = null;
        try {
            JsonObject jsonObject = (JsonObject) ABManager.getInstance().getValueSafely(true, "opt_whole_process_optimization_1", 31744, JsonObject.class, WPOptimization1Experiment.LIZ);
            if (jsonObject != null) {
                objCreateFailure = (C16PF) new Gson().fromJson(jsonObject, new TypeToken<C16PF>() { // from class: X.14VE
                }.getType());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.com.opt3.libra.WPOptimization1Experiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C16PF) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        CampaignPageReleaseStrategy.StrategyConfig strategyConfig;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            strategyConfig = CampaignPageReleaseStrategy.LIZ;
            CampaignPageReleaseStrategy.StrategyConfig strategyConfig2 = (CampaignPageReleaseStrategy.StrategyConfig) settingsManager.getValueSafely("campaign_page_release_strategy", CampaignPageReleaseStrategy.StrategyConfig.class, strategyConfig);
            if (strategyConfig2 == null) {
                CampaignPageReleaseStrategy.StrategyConfig strategyConfig3 = CampaignPageReleaseStrategy.LIZ;
            } else {
                strategyConfig = strategyConfig2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.com.CampaignPageReleaseStrategy$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "CampaignPageReleaseStrategy", "CampaignPageReleaseStrategy -> error. " + th.getStackTrace());
            CampaignPageReleaseStrategy.StrategyConfig strategyConfig4 = CampaignPageReleaseStrategy.LIZ;
            strategyConfig = CampaignPageReleaseStrategy.LIZ;
        }
        CampaignLogger.INSTANCE.d("CampaignPageReleaseStrategy", "js_call = " + strategyConfig);
        return strategyConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        GlobalPopupManager.LJFF("GlobalPopupManager [registerActivityStage]: 准备注册活动阶段管理");
        if (GlobalPopupManager.LJII) {
            GlobalPopupManager.LJFF("GlobalPopupManager [registerActivityStage]=return: 活动阶段管理已经注册过了");
        } else {
            GlobalPopupManager.LJII = true;
            if (!LuckyDogSDK.registerActivityStatus("douyin_global_popup", 0L, new IActivityStatusListener() { // from class: X.158l
                @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
                public final void onActivityBlock(ActivityStageBean activityStageBean) {
                    Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
                public final void onActivityEnd(ActivityStageBean activityStageBean) {
                    Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
                public final void LIZ(ArrayList<ActivityStageBean> arrayList) {
                    String string;
                    WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
                    StringBuilder sb = new StringBuilder("GlobalPopupManager [registerActivityStage] onActivityDataChange， data=");
                    if (arrayList != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator<ActivityStageBean> it = arrayList.iterator();
                        while (it.hasNext()) {
                            ActivityStageBean next = it.next();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(next.LIZIZ);
                            sb2.append('-');
                            sb2.append(next.LIZJ);
                            arrayList2.add(StringBuilderCache.release(sb2));
                        }
                        string = arrayList2.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    GlobalPopupManager.LJFF(sb.toString());
                    ActivityStageBean entranceStartData = LuckyDogSDK.getEntranceStartData("douyin_global_popup");
                    if (entranceStartData == null || (entranceStartData.LIZIZ.length() == 0 && !entranceStartData.LJIIIZ)) {
                        GlobalPopupManager.LJFF("GlobalPopupManager [registerActivityStage]: 活动数据变更或者下线");
                        Disposable disposable = GlobalPopupManager.LJFF;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
                public final void onActivityStart(ActivityStageBean activityStageBean, long j) {
                    Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
                    if (activityStageBean.LJIIIZ) {
                        WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GlobalPopupManager [registerActivityStage]: 活动阶段管理时间校正失败, id=");
                        sb.append(activityStageBean.LIZIZ);
                        GlobalPopupManager.LJFF(StringBuilderCache.release(sb));
                        return;
                    }
                    String resourceId = activityStageBean.LIZIZ;
                    String cycleId = activityStageBean.LIZJ;
                    Intrinsics.checkNotNullParameter(resourceId, "resourceId");
                    Intrinsics.checkNotNullParameter(cycleId, "cycleId");
                    EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                    eventJsonBuilderNewBuilder.addValuePair("an", resourceId);
                    eventJsonBuilderNewBuilder.addValuePair("cid", cycleId);
                    TerminalMonitor.monitorStatusRate("ug_monitor_f2_enter", 0, eventJsonBuilderNewBuilder.build());
                    WeakReference<LifecycleOwner> weakReference2 = GlobalPopupManager.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("GlobalPopupManager [registerActivityStage]: 触发弹窗，id=");
                    sb2.append(activityStageBean.LIZIZ);
                    sb2.append('_');
                    sb2.append(activityStageBean.LIZJ);
                    sb2.append(", st=");
                    sb2.append(GlobalPopupManager.LJ(activityStageBean.LIZLLL));
                    sb2.append(", et=");
                    sb2.append(GlobalPopupManager.LJ(activityStageBean.LJ));
                    GlobalPopupManager.LJFF(StringBuilderCache.release(sb2));
                    Disposable disposable = GlobalPopupManager.LJFF;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    Disposable disposable2 = GlobalPopupManager.LJ;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    GlobalPopupManager.LJIIJJI();
                }
            })) {
                Observable.timer(60L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(95), 58), new AConsumerS128S0100000_41((Function1) AFLambdaS383S0000000_25.get$arr$(534), 58));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        ConcurrentHashMap<String, Class<? extends BaseActionTaskExecutor>> concurrentHashMap;
        ConcurrentHashMap<String, Class<? extends BaseActionTaskExecutor>> registeredActionExecutor;
        LuckyDogApiConfigManager.INSTANCE.getClass();
        LuckyDogTaskManager.INSTANCE.getClass();
        ILuckyDogTaskConfig luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl();
        if (luckyDogTaskImpl == null || (concurrentHashMap = luckyDogTaskImpl.getRegisteredActionExecutor()) == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        }
        ILuckyDogActionExecutorConfig iLuckyDogActionExecutorConfig = LuckyDogApiConfigManager.LJIILJJIL;
        if (iLuckyDogActionExecutorConfig != null && (registeredActionExecutor = iLuckyDogActionExecutorConfig.getRegisteredActionExecutor()) != null) {
            for (Map.Entry<String, Class<? extends BaseActionTaskExecutor>> entry : registeredActionExecutor.entrySet()) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return concurrentHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v67, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v76, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        int iLIZIZ4;
        int iLIZIZ5;
        int iLIZIZ6;
        int iLIZIZ7;
        int iLIZIZ8;
        int iLIZIZ9;
        int iLIZIZ10;
        int iLIZIZ11;
        int iIntValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("5", Integer.valueOf(InteractiveGroupValueFetcher.LIZ()));
        int iLIZIZ12 = 401;
        if (InteractiveGroupValueFetcher.LIZIZ("4") != -1) {
            iLIZIZ = InteractiveGroupValueFetcher.LIZIZ("4");
        } else {
            iLIZIZ = 401;
        }
        linkedHashMap.put("4", Integer.valueOf(iLIZIZ));
        if (InteractiveGroupValueFetcher.LIZIZ("3") != -1) {
            iLIZIZ2 = InteractiveGroupValueFetcher.LIZIZ("3");
        } else {
            iLIZIZ2 = 6;
        }
        linkedHashMap.put("3", Integer.valueOf(iLIZIZ2));
        if (InteractiveGroupValueFetcher.LIZIZ(ProfileManager.VERSION) != -1) {
            iLIZIZ3 = InteractiveGroupValueFetcher.LIZIZ(ProfileManager.VERSION);
        } else {
            iLIZIZ3 = 435;
        }
        linkedHashMap.put(ProfileManager.VERSION, Integer.valueOf(iLIZIZ3));
        int iLIZIZ13 = 44;
        if (InteractiveGroupValueFetcher.LIZIZ("2") != -1) {
            iLIZIZ4 = InteractiveGroupValueFetcher.LIZIZ("2");
        } else {
            iLIZIZ4 = 44;
        }
        linkedHashMap.put("2", Integer.valueOf(iLIZIZ4));
        if (InteractiveGroupValueFetcher.LIZIZ("11") != -1) {
            iLIZIZ12 = InteractiveGroupValueFetcher.LIZIZ("11");
        }
        linkedHashMap.put("11", Integer.valueOf(iLIZIZ12));
        if (InteractiveGroupValueFetcher.LIZIZ("12") != -1) {
            iLIZIZ5 = InteractiveGroupValueFetcher.LIZIZ("12");
        } else if (AppContextManager.INSTANCE.isDouyinLite()) {
            iLIZIZ5 = 603;
        } else {
            iLIZIZ5 = 602;
        }
        linkedHashMap.put("12", Integer.valueOf(iLIZIZ5));
        if (InteractiveGroupValueFetcher.LIZIZ("13") != -1) {
            iLIZIZ13 = InteractiveGroupValueFetcher.LIZIZ("13");
        }
        linkedHashMap.put("13", Integer.valueOf(iLIZIZ13));
        if (InteractiveGroupValueFetcher.LIZIZ("14") != -1) {
            iLIZIZ6 = InteractiveGroupValueFetcher.LIZIZ("14");
        } else if (AppContextManager.INSTANCE.isDouyinLite()) {
            iLIZIZ6 = 605;
        } else {
            iLIZIZ6 = 604;
        }
        linkedHashMap.put("14", Integer.valueOf(iLIZIZ6));
        if (InteractiveGroupValueFetcher.LIZIZ("15") != -1) {
            iLIZIZ7 = InteractiveGroupValueFetcher.LIZIZ("15");
        } else {
            iLIZIZ7 = 606;
        }
        linkedHashMap.put("15", Integer.valueOf(iLIZIZ7));
        if (InteractiveGroupValueFetcher.LIZIZ("16") != -1) {
            iLIZIZ8 = InteractiveGroupValueFetcher.LIZIZ("16");
        } else {
            iLIZIZ8 = 607;
        }
        linkedHashMap.put("16", Integer.valueOf(iLIZIZ8));
        if (InteractiveGroupValueFetcher.LIZIZ("19") != -1) {
            iLIZIZ9 = InteractiveGroupValueFetcher.LIZIZ("19");
        } else {
            iLIZIZ9 = 488;
        }
        linkedHashMap.put("19", Integer.valueOf(iLIZIZ9));
        if (InteractiveGroupValueFetcher.LIZIZ("21") != -1) {
            iLIZIZ10 = InteractiveGroupValueFetcher.LIZIZ("21");
        } else {
            iLIZIZ10 = 505;
        }
        linkedHashMap.put("21", Integer.valueOf(iLIZIZ10));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (InteractiveGroupValueFetcher.LIZIZ("22") != -1) {
            iLIZIZ11 = InteractiveGroupValueFetcher.LIZIZ("22");
        } else {
            iLIZIZ11 = 608;
        }
        linkedHashMap.put("22", Integer.valueOf(iLIZIZ11));
        if (C205139158s.LIZIZ.LIZIZ().LIZ()) {
            if (InteractiveGroupValueFetcher.LIZIZ("23") != -1) {
                iIntValue = InteractiveGroupValueFetcher.LIZIZ("23");
            } else {
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = 660;
                }
                iIntValue = ((Number) callScope2.getCallResult().value).intValue();
            }
            linkedHashMap.put("23", Integer.valueOf(iIntValue));
            int iLIZIZ14 = InteractiveGroupValueFetcher.LIZIZ("24");
            if (iLIZIZ14 == -1) {
                iLIZIZ14 = 661;
            }
            linkedHashMap.put("24", Integer.valueOf(iLIZIZ14));
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(IMCMD.GET_USER_MESSAGE.getValue()), Integer.valueOf(IMCMD.UNREAD_COUNT_REPORT.getValue()), Integer.valueOf(IMCMD.MARK_CONVERSATION_READ_V3.getValue()), Integer.valueOf(IMCMD.GET_CONFIGS.getValue()), Integer.valueOf(IMCMD.PULL_MARK_MESSAGE.getValue()), Integer.valueOf(IMCMD.GET_MESSAGES_BY_CONVERSATION.getValue()), Integer.valueOf(IMCMD.GET_CONVERSATION_INFO_LIST_V2.getValue()), Integer.valueOf(IMCMD.GET_MESSAGE_INFO_BY_INDEX_V2_RANGE.getValue()), Integer.valueOf(IMCMD.GET_MESSAGES_BY_USER.getValue()), Integer.valueOf(IMCMD.GET_CONVERSATIONS_CHECKINFO.getValue()), Integer.valueOf(IMCMD.GET_CMD_MESSAGE.getValue()), Integer.valueOf(IMCMD.GET_RECENT_MESSAGE.getValue()), Integer.valueOf(IMCMD.MARK_CONVERSATION_DELETE.getValue()), Integer.valueOf(IMCMD.GET_RECENT_STRANGER_MESSAGE.getValue()), Integer.valueOf(IMCMD.GET_MESSAGE_BY_INIT.getValue()), Integer.valueOf(IMCMD.GET_CONVERSATIONS_CHECKINFO_V2.getValue()), Integer.valueOf(IMCMD.MARK_STRANGER_CONVERSATION_READ.getValue()), Integer.valueOf(IMCMD.GET_STRANGER_CONVERSATION_LIST.getValue()), Integer.valueOf(IMCMD.GET_USER_CONVERSATION_LIST.getValue()), Integer.valueOf(IMCMD.ADD_CONVERSATION_PARTICIPANTS.getValue()), Integer.valueOf(IMCMD.CONVERSATION_PARTICIPANTS_LIST.getValue()), Integer.valueOf(IMCMD.GET_MESSAGES_BY_USER_INIT_V2.getValue()), Integer.valueOf(IMCMD.ACK_CONVERSATION_APPLY.getValue()), Integer.valueOf(IMCMD.GET_CONVERSATION_AUDIT_LIST.getValue()), Integer.valueOf(IMCMD.GET_CONVERSATION_SPECIFIED_MESSAGE_LIST.getValue())});
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS339S0000000_41 aFLambdaS339S0000000_41) {
        return SetsKt__SetsKt.setOf((Object[]) new Pair[]{new Pair("TTWebViewChromiumPrefs", 0), new Pair("TimonInstallUUIDPreferences", 0), new Pair("aweme_user", 4), new Pair("d8b674543fc0b023b69f6a3f5a0f287d458ea204", 0), new Pair("applog_stats", 0), new Pair("turing_log_config", 0), new Pair("bd_turning_settings_init", 0), new Pair("ss_app_config", 0), new Pair("test_data", 0), new Pair("account_sdk_settings_sp", 0), new Pair("com.ss.android.ugc.livelite_preferences", 0), new Pair("ttnet_tnc_config", 0), new Pair("sp_gecko", 0), new Pair("codeLocator_config_ignore_list_sp", 0), new Pair("CodeLocatorConfigFetcher", 0), new Pair("sp_TicketGuardHelper", 0), new Pair("BPEA_DEBUG_CONFIG", 0), new Pair("app_env_data_small_data_sp_float", 0), new Pair("fast_small_data_sp_float", 0), new Pair("live_sdk_core", 0), new Pair("sp_TicketGuardManager", 0), new Pair("push_multi_process_config", 4), new Pair("alliance_sp_online", 0), new Pair("local_settings_sp", 0), new Pair("plugin_meta_data_kv", 0), new Pair("alliance_sp_local", 0), new Pair("push_setting", 0), new Pair("multi_process_alliance_sp_local", 0), new Pair("morpheus_pre_download", 0), new Pair("PlayerSettingDebugCache-1", 0), new Pair("SP_EXPERIMENT_CACHE", 0), new Pair("CLIENT_EXPERIMENT_CACHE_TAG", 0), new Pair("SP_EXPERIMENT_CACHE", 0), new Pair("4d_pocket_sp_file", 0), new Pair("SP_EXPERIMENT_CACHE", 0), new Pair("SP_EXPERIMENT_EXPOSURE_CACHE", 0), new Pair("ec_hybrid_cookie_store", 0), new Pair("SP_EXPERIMENT_CACHE", 0), new Pair("SP_CLIENT_EXPOSURE_CACHE$$$app", 0), new Pair("abi_webview_mark", 0), new Pair("SP_CLIENT_EXPOSURE_CACHE$$$feed", 0), new Pair("SP_CLIENT_EXPOSURE_CACHE$$$launch", 0), new Pair("default_config", 0), new Pair("awd_sp", 0), new Pair("SP_CLIENT_EXPOSURE_CACHE$$$lego", 0), new Pair("device_param_fake", 0), new Pair("debug_new_user_mode_sp", 0), new Pair("snssdk_openudid", 0), new Pair("wschannel_multi_process_config", 4), new Pair("ug_install_settings_pref", 0), new Pair("dispatchersdk_httpdns_hardcodeips", 0), new Pair("com.ss.android.deviceregister.utils.Cdid", 0), new Pair("live-app-core-sdk", 0), new Pair("debug_new_user_mode_sp", 0), new Pair("device_register_migrate_detector", 0), new Pair("sp_tea_log_compress", 0), new Pair("snssdk_openudid", 0), new Pair("device_register_oaid_refine", 0), new Pair("monitor_switch_config", 0), new Pair("default_config", 0), new Pair("BDLocationCache", 0), new Pair("ttlive_sdk_shared_pref_cache_v2_test_mock", 0), new Pair("com_ss_android_token_sp_host", 0), new Pair("ttlive_sdk_shared_pref_cache_v2", 0), new Pair("token_shared_preference", 4), new Pair("AMap.privacy.data", 0), new Pair("bcm_cache", 0), new Pair("CsrfTokenManager_sp", 0), new Pair("com_ss_android_token_sp_host", 0), new Pair("default_config", 0), new Pair("snssdk_openudid", 0), new Pair("com_bytedance_sdk_account_utils_common_request_cache_helper", 0), new Pair("com_ss_android_token_sp_host", 0), new Pair("com_ss_android_token_sp_host", 0), new Pair("LeakDetectorSp", 0), new Pair("__ctx_info.sp", 0), new Pair("snssdk_openudid", 0), new Pair("apm_cpu_front", 0), new Pair("HotSwapKey", 0), new Pair("snssdk_openudid", 0), new Pair("account_sdk_ts_sign_cache", 0), new Pair("4d_pocket_sp_file", 0), new Pair("luckycat_product_configs.prefs", 0), new Pair("bst_dev_tool", 0), new Pair("lynx_env_config", 0), new Pair("ProfilePreferences", 0), new Pair("web_x_prefetch_config", 0), new Pair("luckydog_sdk_config.prefs", 0), new Pair("sample_strategy_file", 0), new Pair("local_settings_sp", 0), new Pair("luckydog_ab_settings.prefs", 0), new Pair("activity_local.sp", 0), new Pair("ec_mall_lynx_cache", 0), new Pair("mall_stability_sp", 0), new Pair("aweme-app", 0), new Pair("MainTabPreferences", 0), new Pair("cj_pay_new_settings", 0), new Pair("__settings_meta.sp", 0), new Pair("bd_hybrid_monitor_global_shared_preference", 4), new Pair("monitor_sdk", 4), new Pair("__local_settings_data.sp", 0), new Pair("diff_settings.sp", 0), new Pair("bd_hybrid_monitor_global_shared_preference", 4), new Pair("token_union_sdk_config.prefs", 0), new Pair("sp_luckydog_union", 0), new Pair("deep_link_settings_id", 0), new Pair("luckydog_task_union.prefs", 0), new Pair("bd_hybrid_monitor_global_shared_preference", 4), new Pair("action_task_prefs_config", 0), new Pair("luckydog_task_full_path_config", 0), new Pair("sp_download_sdk_config", 0), new Pair("awesome_splash", 0), new Pair("luckydog_debug_local_config", 0), new Pair("sp_ad_download_event", 0), new Pair("splash_ad_sp", 0), new Pair("device_register_oaid_refine", 0), new Pair("local_user", 4), new Pair("sp_download_cache", 0), new Pair("search", 0), new Pair("ug_install_settings_pref", 0), new Pair("contacts_sp", 0), new Pair("publish", 0), new Pair("aweme-userupdate-hooker", 0), new Pair("hybrid_monitor.sp", 0), new Pair("__ab_vid_info.sp", 0), new Pair("qiaofu_test", 0), new Pair("__ab_exposed_info.sp", 0), new Pair("__ab_local_exposed_info.sp", 0), new Pair("default_config", 0), new Pair("ProfilePreferences", 0), new Pair("aweme_emoji_800091056916334", 0), new Pair("aweme_emoji", 0), new Pair("push_multi_process_config", 0), new Pair("monitor_config", 0), new Pair("MainTabPreferences", 0), new Pair("campaign_time", 0), new Pair("aweme-app", 0), new Pair("red-point-cache", 0), new Pair("default_config", 0), new Pair("home_page_mall_cart", 0), new Pair("contacts_sp", 0)});
    }
}
