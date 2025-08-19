package com.ss.android.ugc.aweme.service;

import X.C1233720i6J;
import X.C1249440iVf;
import X.C1256310igk;
import X.C1256330igm;
import X.C1256340ign;
import X.C1256350igo;
import X.C1256380igr;
import X.C1256430igw;
import X.C1676560tcZ;
import X.C20346614cf;
import X.C465560I7j;
import X.C466820ICf;
import X.C5838029h;
import X.C709802j7;
import X.InterfaceC1255000ied;
import X.InterfaceC1270100j2z;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.android.ec.base.plugin.IHookResources;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.core.hybrid.ECBridgeProviderInjector;
import com.bytedance.android.ec.core.hybrid.ECBridgeProviderInjector$Companion$INSTANCE$2;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory;
import com.bytedance.android.ec.host.api.sp.IECSPService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.ec.window.api.IECWindowService;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.IHostSocial;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.business.IHostWallet;
import com.bytedance.android.livehostapi.foundation.flavor.douyin.IHostContextForDouyin;
import com.bytedance.android.livesdk.livecommerce.hybrid.LiveCommerceBridgeProvider;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.api.AppLifecycleObserver;
import com.bytedance.android.shopping.api.IECBoughtService;
import com.bytedance.android.shopping.api.IECVisualSearchService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.hybrid.EShoppingBridgeProvider;
import com.bytedance.android.shopping.service.ECAnchorV3Service;
import com.bytedance.android.shopping.store.service.ECStoreService;
import com.bytedance.apimetric.WindowCallback;
import com.bytedance.apimetric.WindowCallback$focus$1;
import com.bytedance.apimetric.WindowCallback$keyEvent$1;
import com.bytedance.apimetric.WindowCallback$windowAttr$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.app.OnBindWsChannelServiceListener;
import com.bytedance.crash.Ensure;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.android.rifle.utils.RifleUtils;
import com.bytedance.ies.android.rifle.utils.RifleUtils$gson$2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.show.SplashAdActivity;
import com.bytedance.ies.ugc.statisticlogger.SessionChangeType;
import com.bytedance.ies.ugc.statisticlogger.config.ConfigUpdateEvent;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.uikit.statusbar.WindowTintManager;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.EventCenter$eventQueue$2;
import com.bytedance.ies.xbridge.event.EventCenter$eventSubscribers$2;
import com.bytedance.ies.xbridge.event.EventCenter$nativeSubscribers$2;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.event.Subscriber;
import com.bytedance.keva.Keva;
import com.bytedance.keva.ext.KevaMultiProcessCache;
import com.bytedance.mira.core.res.AssetManagerProcessor;
import com.bytedance.monitor.collector.AbsMonitor;
import com.bytedance.monitor.collector.BinderMonitor;
import com.bytedance.monitor.collector.IOMonitor;
import com.bytedance.monitor.collector.LockMonitorManager;
import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.nita.api.TtlType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.DigestUtil;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.common.base.PatternCompiler;
import com.google.common.base.Platform;
import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.google.gson.internal.ConstructorConstructor;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.common.applog.LogReaper;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.newmedia.message.SmartIntentUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2AdConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2FamiliarConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2LiveConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2PlayerEventConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2SceneConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optEnablePlayerEventDelay$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2AdEnable$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2FamiliarEnable$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2LiveEnable$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventClearEvent$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventDelayFactor$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventDelayFactor2$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventPlayStatusHook$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventShortEventThreshold$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventStopDaemonDelay$2;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optScrollerType$2;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager$KEVA_REPO$2;
import com.ss.android.ugc.aweme.antiaddic.AppStateReporterHelper;
import com.ss.android.ugc.aweme.app.AppLinkHandler;
import com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.base.component.EventActivityComponent;
import com.ss.android.ugc.aweme.base.model.VerifyCaptchaData;
import com.ss.android.ugc.aweme.base.ui.CustomInterceptTouchEventFrameLayout;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.AppLifecycleObserverProxy;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.AppLifecycleObserverProxy$appLifecycleObserver$2;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.AppLifecycleObserverProxy$appLifecycleObserver$3;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commercialize.depend.AdRouterHandlerDependImpl;
import com.ss.android.ugc.aweme.commercialize.utils.RocketActivityProxy;
import com.ss.android.ugc.aweme.commercialize.utils.RocketActivityProxy$onActivityStart$1;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.business.recommend.RecommendSwitchManager;
import com.ss.android.ugc.aweme.compliance.business.recommend.RecommendSwitchManager$kevaRepo$2;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ContinuousTimeCalculator;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder$isOn$2;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager$addictionInfo$2;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager$feedReminderStyleFactory$2;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent$addAwemeChangeListenerTask$1;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.UsageStatisticPersistence;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenModeBackManager;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.experiment.BDXPermissionSettingsExp;
import com.ss.android.ugc.aweme.experiment.ColdStartBackPreloadOptAB;
import com.ss.android.ugc.aweme.experiment.LowDeviceBootOptMainActivityConfigV1;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.PushDetailOptAB;
import com.ss.android.ugc.aweme.experiment.PushPreloadOptAB;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.controller.CommerceController;
import com.ss.android.ugc.aweme.feed.controller.PlaySessionTracker;
import com.ss.android.ugc.aweme.feed.controller.PlaySessionTracker$prepareOKMap$1;
import com.ss.android.ugc.aweme.feed.controller.PlaySessionTracker$sourceIdSessionIdMap$1;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.ProtobufLogPbStructV2Adapter;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState$Companion$argbEvaluator$2;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledView;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledView$visibilityManager$2;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinConfig;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinSettings;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinSettings$config$2;
import com.ss.android.ugc.aweme.homepage.ui.view.MainFlippableViewPager;
import com.ss.android.ugc.aweme.homepage.ui.view.TabMode;
import com.ss.android.ugc.aweme.im.sdk.core.task2.IMTaskTrigger;
import com.ss.android.ugc.aweme.impl.PushProcessLaunchImp;
import com.ss.android.ugc.aweme.impl.RoutePageReportHelper;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import com.ss.android.ugc.aweme.interfaces.IBootTypeChangeListener;
import com.ss.android.ugc.aweme.interfaces.IConfigManager;
import com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo;
import com.ss.android.ugc.aweme.interfaces.IDexImageManager;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelper;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory;
import com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch;
import com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper;
import com.ss.android.ugc.aweme.interfaces.RoutePageReportHelperDefault;
import com.ss.android.ugc.aweme.ipc.NetworkChangeMonitor;
import com.ss.android.ugc.aweme.lancet.ActivityLancet;
import com.ss.android.ugc.aweme.lancet.AndroidOActivityLancet;
import com.ss.android.ugc.aweme.lancet.DeviceRegisterManagerLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.location.ByteLocationTtnetHttpClientImpl;
import com.ss.android.ugc.aweme.location.LocationMonitor;
import com.ss.android.ugc.aweme.location.LocationMonitor$locationMonitorImpl$2;
import com.ss.android.ugc.aweme.location.UploadMccAndSysRegionInfoTask;
import com.ss.android.ugc.aweme.log.AppVideoLog;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadResultListener;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.api.DouyinNoticeManager;
import com.ss.android.ugc.aweme.notice.api.DouyinNoticeManager$noticeCountService$2;
import com.ss.android.ugc.aweme.notice.api.DouyinNoticeManager$noticeListService$2;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.notification.bridgeservice.DouYinNoticeBridgeService;
import com.ss.android.ugc.aweme.notification.bridgeservice.INoticeBridgeService;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp$instanceOptionList$2;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp$lazyConfig$2;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp$staticOptionList$2;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.playkit.common.ServiceManager;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.preload.FeedPreloadCheckTask;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.aweme.push.IPushParamsManager$ParamsBuilder$Companion$buildByUri$1;
import com.ss.android.ugc.aweme.route_preload.PreloadScene;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.service.HomeMainService;
import com.ss.android.ugc.aweme.services.HomeMainServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.ShareSettingApi;
import com.ss.android.ugc.aweme.setting.TikTokRegionList;
import com.ss.android.ugc.aweme.simkit.ISimKitConfig;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.aweme.simkit.config.SimPlayerConfigWrapper;
import com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfigWrapper;
import com.ss.android.ugc.aweme.simkit.model.BaseResponse;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.BandwidthSet;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.GearSet;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.aweme.simkit.model.hwdec.PlayerTypeAbConfigV2;
import com.ss.android.ugc.aweme.specact.common.CampaignCommonServiceImpl;
import com.ss.android.ugc.aweme.specact.common.ICampaignCommonService;
import com.ss.android.ugc.aweme.specact.route.CampaignEntryType;
import com.ss.android.ugc.aweme.specact.route.CampaignType;
import com.ss.android.ugc.aweme.specact.route.ISpecActRouteService;
import com.ss.android.ugc.aweme.specact.route.SpecActRouteServiceImpl;
import com.ss.android.ugc.aweme.task.OptFirstFrameTask;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tetris.MFPerfComponent;
import com.ss.android.ugc.aweme.tetris.MPFPerfComponent;
import com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayInfoCallback;
import com.ss.android.ugc.aweme.video.PlayerKitInitHelper$1;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.aweme.video.config.ISimPlayerConfig;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.aweme.video.preload.experiment.SaveLastPlayerConfigExp;
import com.ss.android.ugc.aweme.video.preload.experiment.SaveLastPlayerConfigExp$expValue$2;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTask;
import com.ss.android.ugc.aweme.video.simcommon.SimAppConfig;
import com.ss.android.ugc.aweme.video.simkit.PlayerTypeAbConfigV2Aweme;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mALog$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mAppConfig$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mCommonConfig$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mEvent$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mMonitor$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mPlayerExperiment$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mPlayerGlobalConfig$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mPlayerSettingService$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mPreloaderExperiment$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mSimPlayerConfig$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mSimReporterConfig$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mSpeedCalculatorConfig$2;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mVideoPreloaderConfig$2;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.aweme.video.simplayer.PlayerConfigImpl;
import com.ss.android.ugc.aweme.video.simplayer.PlayerExperimentImpl;
import com.ss.android.ugc.aweme.video.simplayer.PlayerSettingServiceImpl;
import com.ss.android.ugc.aweme.video.simplayer.tt.TTSimPlayerServiceImpl;
import com.ss.android.ugc.aweme.video.simpreloader.PreloaderExperiment;
import com.ss.android.ugc.aweme.video.simpreloader.PreloaderExperiment$mPreloadExpModel$2;
import com.ss.android.ugc.aweme.video.simpreloader.VideoPreloadConfigImpl;
import com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenterKt$lazySettingVal$1;
import com.ss.android.ugc.playerkit.exp.PlayerSettingService;
import com.ss.android.ugc.playerkit.log.IVideoLog;
import com.ss.android.ugc.playerkit.simapicommon.IAppConfig;
import com.ss.android.ugc.playerkit.videoview.CommonWidget;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.mediakit.medialoader.LoaderListener;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineLogListener;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import okio.SegmentPool;
import wr.a;

/* loaded from: classes21.dex */
public final class PerfServiceImpl implements IPerfService {
    public static volatile PerfServiceImpl LIZ;

    public static PerfServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PerfServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PerfServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final IBootInfo getBootInfo() {
        return new IBootInfo() { // from class: X.0ieq
            public static int LIZIZ = 1;
            public static final ArrayList<IBootTypeChangeListener> LIZJ = new ArrayList<>();

            @Override // com.ss.android.ugc.aweme.interfaces.IBootInfo
            public final int getBootType() {
                return LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.interfaces.IBootInfo
            public final void addBootTypeChangeListener(IBootTypeChangeListener iBootTypeChangeListener) {
                if (iBootTypeChangeListener != null) {
                    LIZJ.add(iBootTypeChangeListener);
                }
            }

            @Override // com.ss.android.ugc.aweme.interfaces.IBootInfo
            public final void removeBootTypeChangeListener(IBootTypeChangeListener iBootTypeChangeListener) {
                if (iBootTypeChangeListener != null) {
                    LIZJ.remove(iBootTypeChangeListener);
                }
            }

            @Override // com.ss.android.ugc.aweme.interfaces.IBootInfo
            public final void updateBootType(int i) {
                boolean zPush = SceneContextTracker.push(this, "updateBootType", "business");
                try {
                    LIZIZ = i;
                    Iterator<IBootTypeChangeListener> it = LIZJ.iterator();
                    while (it.hasNext()) {
                        IBootTypeChangeListener next = it.next();
                        if (next != null) {
                            next.onBootTypeChanged(i);
                        }
                    }
                } finally {
                    SceneContextTracker.pop(zPush);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final IConfigManager getConfigManger() {
        return new IConfigManager() { // from class: X.0igq
            @Override // com.ss.android.ugc.aweme.interfaces.IConfigManager
            public final C01HU getPreloadHelperConfig() {
                return (C01HU) PushPreloadOptAB.LIZIZ.getValue();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final IDeviceTypeInfo getDeviceTypeInfo() {
        return new IDeviceTypeInfo() { // from class: X.02FD
            public static final Keva LIZIZ;

            @Override // com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo
            public final boolean isPerformanceHigh() {
                if (LIZIZ.getInt("key_device_type_info", 0) != 0) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo
            public final boolean isPerformanceMedium() {
                if (LIZIZ.getInt("key_device_type_info", 0) != 1) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo
            public final boolean isPerformancePoor() {
                if (LIZIZ.getInt("key_device_type_info", 0) != 2) {
                    return false;
                }
                return true;
            }

            static {
                Keva repoSync = KevaMultiProcessCache.getRepoSync("repo_device_type_info");
                Intrinsics.checkNotNullExpressionValue(repoSync, "getRepoSync(...)");
                LIZIZ = repoSync;
            }

            @Override // com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo
            public final void updateDeviceTypeInfo() {
                LIZIZ.storeInt("key_device_type_info", ABManager.getInstance().getIntValue(true, "judge_device_type_key", 31744, 0));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final InterfaceC1270100j2z getLoadManager() {
        return C20346614cf.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final IPreloadHelperFactory getPreloadHelperFactory() {
        return C1256430igw.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final IPushProcessLaunch getPushProcessLaunch() {
        return PushProcessLaunchImp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final Object getDetailPreloadTaskMatcher() {
        return new InterfaceC1255000ied() { // from class: X.0ier
            @Override // X.InterfaceC1255000ied
            public final String getId() {
                return "DetailPreloadMatcher";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v17, types: [X.0ies] */
            @Override // X.InterfaceC1255000ied
            public final AbstractC2276421Dwj<?> LIZ(final InterfaceC1255020ief preloadContext) {
                C1251120iYN c1251120iYN;
                boolean z;
                String className;
                Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
                Object objLIZ = preloadContext.LIZ();
                if (!(objLIZ instanceof C1251120iYN) || (c1251120iYN = (C1251120iYN) objLIZ) == null || !c1251120iYN.LIZJ) {
                    return null;
                }
                PreloadScene scene = preloadContext.getScene();
                PreloadScene preloadScene = PreloadScene.PUSH;
                if ((preloadScene != scene && PreloadScene.DEEPLINK_EXTERNAL != scene) || !((C1276020jCX) PushDetailOptAB.LIZJ.getValue()).LIZ()) {
                    return null;
                }
                String strLIZIZ = preloadContext.LIZIZ();
                if (TextUtils.isEmpty(strLIZIZ)) {
                    return null;
                }
                Application application = ApplicationHolder.getApplication();
                IDeepLinkService iDeepLinkServiceLIZ = DeepLinkServiceImpl.LIZ();
                if (preloadScene == scene) {
                    z = true;
                } else {
                    z = false;
                }
                final Intent intentBuildIntentByDetailCommand = iDeepLinkServiceLIZ.buildIntentByDetailCommand(application, strLIZIZ, z);
                if (intentBuildIntentByDetailCommand == null && (intentBuildIntentByDetailCommand = iDeepLinkServiceLIZ.buildIntentByPushDetailCommand(application, strLIZIZ, z)) == null) {
                    return null;
                }
                ComponentName component = intentBuildIntentByDetailCommand.getComponent();
                if (component != null) {
                    className = component.getClassName();
                } else {
                    className = null;
                }
                final String scene2 = C1256430igw.LIZIZ.getScene(className, intentBuildIntentByDetailCommand);
                if (scene2 == null || TextUtils.equals("mix_search", scene2)) {
                    return null;
                }
                final IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
                if (iRouteMonitorApiLJJJJLL != 0) {
                    iRouteMonitorApiLJJJJLL.LJJIJ(new InterfaceC1254410idg() { // from class: X.0ies
                        @Override // X.InterfaceC1254410idg
                        public final void LIZ(Intent intent, String routeSession) {
                            ComponentName component2;
                            Intrinsics.checkNotNullParameter(routeSession, "routeSession");
                            if (intent != null && (component2 = intent.getComponent()) != null) {
                                String scene3 = C1256430igw.LIZIZ.getScene(component2.getClassName(), intent);
                                if (TextUtils.equals(scene2, scene3)) {
                                    intent.putExtra("key_from_application", true);
                                    intent.putExtra("key_perf_push_preload", true);
                                    iRouteMonitorApiLJJJJLL.LJJIIJ(this);
                                } else {
                                    if (scene3 == null) {
                                        return;
                                    }
                                    iRouteMonitorApiLJJJJLL.LJJIIJ(this);
                                }
                            }
                        }
                    });
                }
                if (z) {
                    intentBuildIntentByDetailCommand.putExtra("key_from_notification", true);
                }
                if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(className)) {
                    PushDetailOptAB.LIZ = true;
                }
                return new AbstractC2276421Dwj<Boolean>(preloadContext, scene2, intentBuildIntentByDetailCommand) { // from class: X.0iet
                    public final String LJFF;
                    public final Intent LJI;

                    @Override // X.AbstractC2276421Dwj
                    public final Boolean LIZLLL() {
                        this.LJI.putExtra("key_from_application", true);
                        C1256430igw c1256430igw = C1256430igw.LIZIZ;
                        IPreloadHelper<?> iPreloadHelperCreateOrGetPreloadHelper = c1256430igw.createOrGetPreloadHelper(this.LJFF);
                        if (iPreloadHelperCreateOrGetPreloadHelper != null) {
                            c1256430igw.preload(this.LJFF, iPreloadHelperCreateOrGetPreloadHelper, this.LJI);
                        }
                        return Boolean.TRUE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(preloadContext);
                        Intrinsics.checkNotNullParameter(preloadContext, "context");
                        Intrinsics.checkNotNullParameter(scene2, "scene");
                        Intrinsics.checkNotNullParameter(intentBuildIntentByDetailCommand, "intent");
                        this.LJFF = scene2;
                        this.LJI = intentBuildIntentByDetailCommand;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final LegoTask getFeedPreloadCheckTask() {
        return new FeedPreloadCheckTask();
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final BaseComponentGroup<? extends ViewModel> getMFOptimizeGroup() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034r
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MFOptimizeGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MFPerfComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final BaseComponentGroup<? extends ViewModel> getMPFPerfOptimizeGroup() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.0355
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MPFPerfOptimizeGroup";
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    LIZ(new MPFPerfComponent());
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final LegoTask getOptFirstFrameTask() {
        return new OptFirstFrameTask();
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final boolean isMainProcess() {
        return C709802j7.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final boolean newUserFirstLaunchOptEnable() {
        return NewUserFirstLaunchOptAB.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final Executor getBDXPermissionRequestExecutor() {
        if (BDXPermissionSettingsExp.LIZ() == 0) {
            return null;
        }
        return new Executor() { // from class: X.02d2
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                Intrinsics.checkNotNull(runnable);
                transaction.add((LegoTask) new BDXPermissionSettingsExp.OptTask(runnable));
                transaction.commit();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final boolean hasAvailableLaunchCache() {
        FeedCacheLoader.LIZ.getClass();
        return FeedCacheLoader.LJI(true);
    }

    public static IPerfService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPerfService.class, false);
        if (serviceFromMap != null) {
            return (IPerfService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final void preloadDeepLinkLaunchClasses() {
        try {
            new IClassPreloadContainer() { // from class: X.1G9B
                @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
                public final Class<?>[] doPreloadClasses() {
                    return new Class[]{DeepLinkHandlerActivity.class, C0WHN.class, C0H6M.class, C189300hM.class, C0I8Z.class, C0H6K.class, C1070650drI.class, OnBindWsChannelServiceListener.class, C440750H9y.class, JsEventSubscriber.class, EventCenter.class, EventCenter$eventQueue$2.class, EventCenter$eventSubscribers$2.class, EventCenter$nativeSubscribers$2.class, Subscriber.class, AbstractC1254960ieZ.class, C1894220zHd.class, XBridgeMethod.JsEventDelegate.class, C1093670eSQ.class, C0H6I.class, ThreadUtils.class, C0H6J.class, C0H66.class, C0H64.class, MainTabPreferences.class, C465900I8r.class, C0H6C.class, C343400DRn.class, C0H6G.class, ActivityLancet.class, C0H6H.class, C1971507h8.class, HomeSpManager.class, RecommendSwitchManager.class, InterfaceC1027300cjN.class, C858580XfR.class, AssetManagerProcessor.class, C458540Hrl.class, C2320001Fkp.class, C343560DSd.class, C18NV.class, C2320021Fkr.class, C451940Hh7.class, C457960Hqp.class, C2319461Fjx.class, C2319471Fjy.class, C2320111Fl0.class, C0IEM.class, C18NW.class, InterfaceC2209471BSs.class, RecommendSwitchManager$kevaRepo$2.class, InterfaceC2320041Fkt.class, C807910Vfu.class, C20118513gy.class, ShareSettingApi.class, ServiceManager.class, C0IEB.class, SimKitService.class, C0DSZ.class, InterfaceC20059313Tw.class, C13OJ.class, MonitorJni.class, C13OV.class, C13OX.class, BinderMonitor.class, C13OF.class, C13O4.class, C13PF.class, C343590DSg.class, C13PD.class, ISimKitConfig.class, SimKitConfigImpl.class, AndroidOActivityLancet.class, SimKitConfigImpl$mCommonConfig$2.class, C807920Vfv.class, SimKitConfigImpl$mALog$2.class, C692702gM.class, SimKitConfigImpl$mAppConfig$2.class, SimKitConfigImpl$mEvent$2.class, SimKitConfigImpl$mMonitor$2.class, WindowCallback.class, SimKitConfigImpl$mSimPlayerConfig$2.class, C1907440zcx.class, SimKitConfigImpl$mPlayerExperiment$2.class, WindowCallback$focus$1.class, SimKitConfigImpl$mVideoPreloaderConfig$2.class, WindowCallback$keyEvent$1.class, SimKitConfigImpl$mPreloaderExperiment$2.class, WindowCallback$windowAttr$1.class, SimKitConfigImpl$mPlayerGlobalConfig$2.class, SimKitConfigImpl$mSpeedCalculatorConfig$2.class, SimKitConfigImpl$mPlayerSettingService$2.class, SimKitConfigImpl$mSimReporterConfig$2.class, ISimPlayerService.class, ISimPlayerService.Companion.class, SimPlayerConfigCenter.class, C13U6.class, C812490VnI.class, AbsMonitor.class, ISimPlayerConfig.class, PlayerConfigImpl.class, EventActivityComponent.class, SimPlayerConfigWrapper.class, C765260TtJ.class, C811870VmI.class, C334101Bg.class, TTSimPlayerServiceImpl.class, C1289400jY7.class, EShoppingBridgeProvider.class, IECBridgeProviderFactory.class, C13U3.class, InterfaceC343440DRr.class, C1G9E.class, ISimPlayerService.OutputLogListener.class, C1G9J.class, C20092413cl.class, C2322091FoC.class, TTVideoEngineLogListener.class, CommerceController.class, TTVideoEngineLog.class, C13UA.class, C13U7.class, PlayerExperimentImpl.class, IPlayerExperiment.class, C185900go.class, SimAppConfig.class, IAppConfig.class, PlayerLog.class, C1G9I.class, C1256520ih5.class, ECAnchorV3Service.class, IECAnchorV3Service.class, C0D3N.class, IECRouter.class, C336800D2d.class, C009C.class, C442370HGe.class, C442460HGn.class, C0ICE.class, IOMonitor.class, C441470HCs.class, C3097011w.class, C1G9F.class, C441440HCp.class, C13W7.class, C0ICM.class, C441370HCi.class, InterfaceC467160IDn.class, CommonWidget.class, C188200hB.class, RunnableC441380HCj.class, C1G9K.class, C0ICG.class, C1G9L.class, C467000ICx.class, C336810D2e.class, LockMonitorManager.class, AbsActivity.AnonymousClass1.class, InterfaceC20094513d6.class, C0WHO.class, C13VJ.class, PlayInfoCallback.class, C336750D1y.class, IPlayInfoCallback.class, ECStoreService.class, C20101313eC.class, OnUIPlayListener.class, AppVideoLog.class, IECStoreService.class, IECWindowService.class, OnPreRenderListener.class, IVideoLog.class, C1295630jiA.class, IPlayerManager.PlayHost.class, C3095011u.class, InterfaceC2221041Bpb.class, PlayerKitInitHelper$1.class, InterfaceC1256750ihS.class, PlayerLog.PlayerLogCallback.class, C20628615h3.class, IECVisualSearchService.class, C0VZB.class, IPushParamsManager.class, IPushParamsManager.ParamsBuilder.class, IPushParamsManager.ParamsBuilder.Companion.class, C466790ICc.class, IPushParamsManager$ParamsBuilder$Companion$buildByUri$1.class, IPushParamsManager.Params.class, C1282690jNI.class, IVideoPreloadManager.class, C0ICX.class, SmartIntentUtil.class, C1259490ils.class, C441360HCh.class, IECBoughtService.class, C0ICY.class, C454080HkZ.class, C0CUE.class, C20048813Pv.class, ThreadFactoryC1278460jGT.class, C20680515pQ.class, C1241740iJF.class, C466960ICt.class, MultiAccountsDataManager.class, MultiAccountsDataManager$KEVA_REPO$2.class, IVideoPreloadConfig.class, ECBridgeProviderInjector.class, C0ICC.class, C440890HAm.class, VideoPreloadConfigImpl.class, PlaySessionTracker.class, IECBridgeProvider.class, TikTokRegionList.class, ECBridgeProviderInjector.Companion.class, C19890212lF.class, C1070440dqx.class, ECBridgeProviderInjector$Companion$INSTANCE$2.class, ThreadFactoryC1276850jDs.class, WarmBootLogger.class, SimPreloaderConfigWrapper.class, C1284780jQf.class, PlaySessionTracker$sourceIdSessionIdMap$1.class, RunnableC1284990jR0.class, C19808412Vj.class, AdRouterHandlerDependImpl.class, PlaySessionTracker$prepareOKMap$1.class, C1034100cuL.class, C1284810jQi.class, a.class, InterfaceC20060313Ug.class, com.bytedance.android.ec.common.impl.hybrid.EShoppingBridgeProvider.class, C1241180iIL.class, PreloaderExperiment.class, C0WHL.class, WindowTintManager.class, IHookResources.class, ISpecActRouteService.class, C0O7Q.class, LiveCommerceBridgeProvider.class, SpecActRouteServiceImpl.class, IHostShare.class, ContextLancet.class, CampaignType.class, InterfaceC1407950mdK.class, RunnableC1285570jRw.class, CampaignEntryType.class, IPreloaderExperiment.class, InterfaceC940870aTy.class, AppLinkHandler.class, InterfaceC1689710txm.class, C653002Zx.class, InterfaceC1449090nhg.class, SaveLastPlayerConfigExp.class, C1294810jgq.class, C01BX.class, C02TC.class, PreloaderExperiment$mPreloadExpModel$2.class, SaveLastPlayerConfigExp$expValue$2.class, IHostVerify.class, IVideoPreloadManager.Type.class, C0VZ8.class, InterfaceC1408930meu.class, C623902Os.class, C0HCA.class, IHostOCRApiProxy.class, C0ICD.class, EnginePreloader.class, SegmentPool.class, InterfaceC1416230mqg.class, C277480AnP.class, IPreloader.class, InterfaceC1416170mqa.class, C466220I9x.class, C622802Oh.class, Segment.class, C009D.class, ICampaignCommonService.class, EnginePreloader.AnonymousClass1.class, C0ICB.class, IHostAliYunVerifyProxy.class, CampaignCommonServiceImpl.class, C2309951FNe.class, IHostEmoji.class, C20129113ig.class, C437160GyN.class, RunnableC466370IAm.class, Segment.Companion.class, C622902Oi.class, C13S5.class, IHostWallet.class, C1670610tSy.class, C623002Oj.class, LoaderListener.class, DeviceRegisterManagerLancet.class, C1G9D.class, C1670620tSz.class, C153600bb.class, DBHelper.class, RunnableC1671690tUi.class, RifleUtils.class, C625102Pe.class, C02VK.class, C1302770jtg.class, IHostLiveAd.class, IHostLiveLocalLife.class, InterfaceC1479170oUC.class, C21656519iS.class, C1284870jQo.class, C1680030tiA.class, RifleUtils$gson$2.class, RunnableC1358590lLi.class, RunnableC1358600lLj.class, ViewPagerOnPageSelectedOpt.class, ViewPagerOnPageSelectedOpt$optOnPageChange2$2.class, ViewPagerOnPageSelectedOpt$optScrollerType$2.class, ViewPagerOnPageSelectedOpt$optOnPageChange2AdEnable$2.class, ViewPagerOnPageSelectedOpt$optOnPageChange2LiveEnable$2.class, ViewPagerOnPageSelectedOpt$optOnPageChange2FamiliarEnable$2.class, ViewPagerOnPageSelectedOpt$optEnablePlayerEventDelay$2.class, ViewPagerOnPageSelectedOpt$optPlayerEventDelayFactor$2.class, ViewPagerOnPageSelectedOpt$optPlayerEventDelayFactor2$2.class, ViewPagerOnPageSelectedOpt$optPlayerEventPlayStatusHook$2.class, ViewPagerOnPageSelectedOpt$optPlayerEventShortEventThreshold$2.class, ViewPagerOnPageSelectedOpt$optPlayerEventClearEvent$2.class, ViewPagerOnPageSelectedOpt$optPlayerEventStopDaemonDelay$2.class, C2244811Cmq.class, C01I4.class, ViewPagerOnPageChange2Config.class, InterfaceC1286030jSg.class, C459130Hsi.class, C1284860jQn.class, IHostBusiness.class, C21650819hX.class, C803640VXr.class, C15BR.class, ViewPagerOnPageChange2SceneConfig.class, C1285000jR1.class, C1238700iEL.class, RocketActivityProxy.class, RocketActivityProxy$onActivityStart$1.class, ConfigUpdateEvent.class, PlayerSettingCenter.class, ActivityC714350RtO.class, ViewPagerOnPageChange2AdConfig.class, NotificationLite.ErrorNotification.class, ViewPagerOnPageChange2LiveConfig.class, C197500ig.class, C1G9C.class, C21651919hi.class, ViewPagerOnPageChange2FamiliarConfig.class, IAntiAddictionService.class, AbstractC21653119hu.class, AntiAddictionServiceImpl.class, ContinuousTimeCalculator.class, C465930I8u.class, Stopwatch.class, LogReaper.class, Ticker.class, C21654219i5.class, Ticker.AnonymousClass1.class, C21654319i6.class, IHostSocial.class, ViewPagerOnPageChange2PlayerEventConfig.class, C1316060kF7.class, C21654619i9.class, AbstractC1315170kDg.class, C412690G0a.class, InterfaceC1316100kFB.class, C1316070kF8.class, AbstractC1293400jeZ.class, C1284610jQO.class, InterfaceC1293410jea.class, C13R0.class, C1EQF.class, C1315250kDo.class, C21654419i7.class, PlayerSettingCenterKt$lazySettingVal$1.class, C21652019hj.class, C1G9H.class, PlayerTypeAbConfigV2Aweme.class, PlayerTypeAbConfigV2.class, C1F6T.class, C21649919hO.class, C1F6R.class, C1315150kDe.class, RateSettingsResponse.class, C1315160kDf.class, C1F6V.class, BaseResponse.class, C0HST.class, C1680010ti8.class, C0HSU.class, C0AQK.class, InterfaceC20043213Nr.class, C03BF.class, C819560Vyh.class, C13OO.class, TeenModeBackManager.class, C03BG.class, C13OK.class, AppStateReporterHelper.class, HomeMainService.class, C790930Utc.class, InterfaceC20043313Ns.class, HomeMainServiceImpl.class, TtlType.class, C2305561F6h.class, C205161159o.class, SessionChangeType.class, C205162159p.class, AppLifecycleObserverProxy.class, ReplaySubject.class, C934170aJA.class, C21685619n9.class, ReplaySubject.ReplayDisposable.class, C0IE6.class, InterfaceC21685719nA.class, ReplaySubject.UnboundedReplayBuffer.class, C21685519n8.class, InterfaceC1634220sWH.class, MobClickCombiner.class, ConstructorConstructor.AnonymousClass6.class, C13UC.class, CommerceService.C2430601.class, FragmentTabHost.class, ECSdk.AnonymousClass1.class, ShoppingOpenAppBackLogWatcher.class, InterfaceC1267030iy2.class, C1A5U.class, C1486130ofQ.class, AppLifecycleObserver.class, AppLifecycleObserverProxy$appLifecycleObserver$2.class, PlayerSettingService.class, AppLifecycleObserverProxy$appLifecycleObserver$3.class, SupportSeekBarFrameLayout.class, BandwidthSet.class, PermissionStateReporter.AnonymousClass2.class, InterfaceC20043413Nt.class, BDNetworkTagContextProviderAdapter.class, InterfaceC285530B0y.class, C1964007fv.class, InterfaceC1486080ofL.class, NetworkChangeMonitor.class, VisibilityControlledView.class, NetworkChangeMonitor.NetworkChangeCallback.class, NetworkChangeMonitor.AnonymousClass1.class, GearSet.class, VisibilityControlledView$visibilityManager$2.class, C1289590jYQ.class, C13O0.class, HandlerC1288830jXC.class, C1G9G.class, BaseResponse.ServerTimeExtra.class, Platform.class, Platform.JdkPatternCompiler.class, C19RB.class, PatternCompiler.class, AntiAddictionNoticeExperimentHolder.class, C788130Up6.class, PlayerSettingServiceImpl.class, IHostContextForDouyin.class, AntiAddictionNoticeExperimentHolder$isOn$2.class, C1318040kIJ.class, C1681980tlJ.class, C1681990tlK.class, C621102Nq.class, AntiAddictionNoticeComponent.class, C1316940kGX.class, AntiAddictionNoticeComponent$addAwemeChangeListenerTask$1.class, TabMode.class, InterfaceC788160Up9.class, InterfaceC937260aO9.class, PlayerAbDynamicOptionKeysExp.class, C1316930kGW.class, C501500Jer.class, UsageStatisticPersistence.class, InterfaceC1317520kHT.class, C1317530kHU.class, InterfaceC1232080i3f.class, UsageStatistic.class, CallableC1317510kHS.class, DisplayReminderManager.class, C1317600kHb.class, C1317630kHe.class, C1316870kGQ.class, C0630004z.class, C1316880kGR.class, ScreenUtils.class, C1316960kGZ.class, UploadMccAndSysRegionInfoTask.class, ResourceFinder.class, C687302fU.class, C02VL.class, C21761819zR.class, C1A0C.class, DisplayReminderManager$addictionInfo$2.class, PlayerAbDynamicOptionKeysExp$lazyConfig$2.class, C1232310i42.class, PlayerAbDynamicOptionKeysExp$staticOptionList$2.class, PlayerAbDynamicOptionKeysExp$instanceOptionList$2.class, C1690370tyq.class, HomepageBottomSkinSettings.class, C1979107iM.class, HomepageBottomSkinConfig.class, HomepageBottomSkinSettings$config$2.class, C1690500tz3.class, C2405081Iyl.class, C14FI.class, InterfaceC1690510tz4.class, ClientExpManager.class, ClientDataSource.class, C20013813Cj.class, ClientGroup.class, C136B.class, C136A.class, RunnableC1270530j3g.class, ISmartFeedPreloadResultListener.class, C0IRI.class, RoundImageView.class, RunnableC1270610j3o.class, RunnableC1270640j3r.class, PreloadStrategyConfig.class, DisplayReminderManager$feedReminderStyleFactory$2.class, C0ID9.class, InterfaceC466890ICm.class, HandlerC1316150kFG.class, C1316160kFH.class, SplashAdActivity.class, InterfaceC942810aX6.class, RunnableC1317280kH5.class, SeekBarState.class, SeekBarState.State.class, LogPbBean.class, SeekBarAnimateState.class, C1681850tl6.class, SeekBarAnimateState$Companion$argbEvaluator$2.class, C23573095k.class, C466820ICf.class, DigestUtil.class, C466820ICf.a.class, PreloadTask.class, BaseResponse.ServerTimeExtra.class, VerifyCaptchaData.class, ProtobufLogPbStructV2Adapter.class, ClientABTestKey.class, C1316590kFy.class, C1A0A.class, com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform.class, LocationMonitor.class, C927620a8b.class, InterfaceC2176541A0b.class, LocationMonitor$locationMonitorImpl$2.class, C1F9K.class, C1F9I.class, ECSPService.class, InterfaceC21765219zz.class, IECSPService.class, IPoiCreateInstanceService.class, ECBaseHostService.class, PoiCreateInstanceImpl.class, C0NHX.class, ByteLocationTtnetHttpClientImpl.class, C1A0B.class, C2176601A0h.class, InterfaceC927750a8o.class, C16CO.class, C16CS.class, C16IF.class, PoiSetting.class, C933930aIm.class, AnonymousClass0099.class, EffectManager.class, C21655719iK.class, C467240IDv.class, InterfaceC21656119iO.class, C19RC.class, FeedPlayerContext.class, C0W7R.class, C1964907g4.class, DouyinNoticeManager.class, DouyinNoticeManager$noticeListService$2.class, DouyinNoticeManager$noticeCountService$2.class, NoticeCountService.class, NoticeCountServiceImpl.class, CustomInterceptTouchEventFrameLayout.class, C442650HHg.class, MainFlippableViewPager.class, INoticeBridgeService.class, FlippableViewPager.class, DouYinNoticeBridgeService.class, InterfaceC1970107gu.class, C157O.class, InterfaceC1277040jEB.class, IPoiService.class, C624702Pa.class};
                }
            }.doPreloadClasses();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.se.per44", "predeelinlaucla1", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(th);
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final IDexImageManager getDexImageManager() {
        C465560I7j c465560I7j;
        if (C465560I7j.LIZJ != null) {
            c465560I7j = C465560I7j.LIZJ;
        } else {
            synchronized (C465560I7j.class) {
                if (C465560I7j.LIZJ == null) {
                    C465560I7j.LIZJ = new C465560I7j();
                }
            }
            c465560I7j = C465560I7j.LIZJ;
        }
        Intrinsics.checkNotNullExpressionValue(c465560I7j, "getInstance(...)");
        return c465560I7j;
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final void emitEvent(C1676560tcZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PublishSubject<C1676560tcZ> publishSubject = C1256380igr.LIZ;
        C1256380igr.LIZ.onNext(event);
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final boolean isLowDeviceOpt(int i) {
        if (i == 1) {
            return LowDeviceBootOptMainActivityConfigV1.LIZ(1);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final void imTrigger(int i) {
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                i2 = 8;
            } else if (i == 3) {
                i2 = 16;
            } else if (i == 4) {
                i2 = 64;
            } else {
                throw new IllegalArgumentException("trigger type not support");
            }
        }
        IMTaskTrigger.LIZ(i2);
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final boolean isAppAttachCostOptEnable(Context context) {
        if (context == null) {
            context = ApplicationHolder.getApplication().getApplicationContext();
        }
        Intrinsics.checkNotNull(context);
        return C1249440iVf.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final void markPreloadHit(boolean z) {
        C1256310igk c1256310igk = C1256330igm.LIZ;
        if (c1256310igk != null) {
            C1233720i6J c1233720i6J = c1256310igk.LIZJ;
            if (c1233720i6J != null) {
                c1233720i6J.LIZ(z);
                c1256310igk.LIZJ = null;
            }
            C1256330igm.LIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final Disposable observe(Consumer<C1676560tcZ> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        PublishSubject<C1676560tcZ> publishSubject = C1256380igr.LIZ;
        Disposable disposableSubscribe = C1256380igr.LIZ.subscribe(consumer, C1256380igr.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final boolean checkPreloadValid(boolean z) {
        C1256310igk c1256310igk;
        if (C1256330igm.LIZ == null || (c1256310igk = C1256330igm.LIZ) == null) {
            return true;
        }
        if (z) {
            QmiHandler.removeCallbacks2(c1256310igk.LIZLLL, c1256310igk.LJ);
        }
        if (!c1256310igk.LIZ) {
            return true;
        }
        Lazy lazy = ColdStartBackPreloadOptAB.LIZIZ;
        if (((C5838029h) lazy.getValue()).LIZJ() <= 0 || System.currentTimeMillis() - c1256310igk.LIZIZ <= ((C5838029h) lazy.getValue()).LIZJ()) {
            return true;
        }
        C1233720i6J c1233720i6J = c1256310igk.LIZJ;
        if (c1233720i6J != null) {
            c1233720i6J.LIZ(false);
            c1256310igk.LIZJ = null;
        }
        C1256330igm.LIZ = null;
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final IRoutePageReportHelper createOrGetRoutePageReport(String scene, Activity activity) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy<IRouteMonitorApi> lazy = RoutePageReportHelper.LIZJ;
        if (C1256350igo.LIZ().LJJJJLI(activity) && !TextUtils.isEmpty(C1256350igo.LIZ().LJIIJ(activity.getIntent()))) {
            C1256340ign c1256340ign = RoutePageReportHelper.LIZLLL;
            if (c1256340ign != null) {
                if (TextUtils.equals(c1256340ign.LIZ, scene)) {
                    return c1256340ign;
                }
            } else {
                C1256340ign c1256340ign2 = new C1256340ign(scene, new RoutePageReportHelper());
                RoutePageReportHelper.LIZLLL = c1256340ign2;
                return c1256340ign2;
            }
        }
        return RoutePageReportHelperDefault.Companion.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final IRoutePageReportHelper getRoutePageReportHelper(String str, Activity activity) {
        C1256340ign c1256340ign;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy<IRouteMonitorApi> lazy = RoutePageReportHelper.LIZJ;
        if (TextUtils.isEmpty(str)) {
            if (C1256350igo.LIZ().LJJJJLI(activity) && !TextUtils.isEmpty(C1256350igo.LIZ().LJIIJ(activity.getIntent()))) {
                if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(activity)) {
                    str = "main";
                } else if (DetailFeedServiceImpl.LIZ().isDetailActivity(activity)) {
                    str = "detail";
                } else if (ISearchService.Companion.LIZ(ISearchService.LIZ).LJLLJ(activity)) {
                    str = "search";
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    return c1256340ign;
                }
            }
        } else if (!TextUtils.isEmpty(str) && (c1256340ign = RoutePageReportHelper.LIZLLL) != null && TextUtils.equals(c1256340ign.LIZ, str)) {
            return c1256340ign;
        }
        return RoutePageReportHelperDefault.Companion.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.service.IPerfService
    public final void addPageStackExtraData(Activity activity, String key, String value) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Lazy<IRouteMonitorApi> lazy = RoutePageReportHelper.LIZJ;
        String strLJIIJ = C1256350igo.LIZ().LJIIJ(activity.getIntent());
        if (!TextUtils.isEmpty(strLJIIJ)) {
            C1256350igo.LIZ().LJIILL(strLJIIJ, key, value);
        }
    }
}
