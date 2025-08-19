package kotlin.jvm.internal;

import X.AbstractC21404118iq;
import X.AnonymousClass1925;
import X.C038M;
import X.C0AQW;
import X.C0IIG;
import X.C0JX6;
import X.C0RK7;
import X.C109X;
import X.C1259950imc;
import X.C1270770j44;
import X.C1279030jHO;
import X.C1395310mIw;
import X.C13DP;
import X.C1560670qbe;
import X.C1865690yXc;
import X.C18BY;
import X.C18C2;
import X.C18CC;
import X.C18CF;
import X.C18CG;
import X.C18CH;
import X.C18CI;
import X.C18CJ;
import X.C18CK;
import X.C18FG;
import X.C18FH;
import X.C18R4;
import X.C18U7;
import X.C18VM;
import X.C18W1;
import X.C18WP;
import X.C18WQ;
import X.C18WR;
import X.C18WZ;
import X.C18XB;
import X.C18YD;
import X.C18ZH;
import X.C1919670zwg;
import X.C197Z;
import X.C19898812md;
import X.C19909912oQ;
import X.C19B2;
import X.C19B3;
import X.C19BC;
import X.C19LK;
import X.C19LL;
import X.C19MK;
import X.C19MQ;
import X.C19P7;
import X.C19QC;
import X.C19RA;
import X.C19SJ;
import X.C19VY;
import X.C1BPH;
import X.C21286418Bv;
import X.C21288718Cs;
import X.C21289418Cz;
import X.C21293218El;
import X.C21327818Rt;
import X.C21330018Sp;
import X.C21330118Sq;
import X.C21330218Sr;
import X.C21333218Tv;
import X.C21337918Vq;
import X.C21340918Wu;
import X.C21341118Ww;
import X.C21402418iZ;
import X.C21404718iw;
import X.C21405118j0;
import X.C21408218jV;
import X.C21428418ml;
import X.C21430018n1;
import X.C21443018p7;
import X.C21443418pB;
import X.C21503218yp;
import X.C21580419Qx;
import X.C21581919Rm;
import X.C21584019Sh;
import X.C21605719aG;
import X.C21615119bm;
import X.C21620319cc;
import X.C21622519cy;
import X.C21643219gJ;
import X.C404950FnW;
import X.C631950Ojm;
import X.C777590UVm;
import X.C930290aCu;
import X.C936340aMf;
import X.C997103oM;
import X.InterfaceC1560910qc2;
import X.InterfaceC21431518nG;
import X.InterpolatorC699100RNp;
import Y.ACListenerS113S0300000_44;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.SystemClock;
import android.os.Vibrator;
import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.collection.RenamedArrayMap;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.aweme.storage.autoclean.PluginAutoCleanService;
import com.aweme.storage.experiments.PluginAutoCleanConfig;
import com.aweme.storage.experiments.PluginAutoCleanExp;
import com.bytedance.android.ad.rewarded.pitaya.RewardAdDayLevelFeatureUtils;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.impl.video.AdVideoSRUtils;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.ad.sheo.ComponentFactory;
import com.bytedance.android.ad.sheo.dev.log.SheoHtdLog;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.atm.api.AtmSDK;
import com.bytedance.android.atm.impl.model.AtmTrackConfigHandler;
import com.bytedance.android.atm.impl.model.AtmTrackConfigHandler$requestDynamicConfigsByNetwork$1;
import com.bytedance.android.livesdk.performance.event.EventType;
import com.bytedance.android.shopping.ligo.context.LigoComponentRegistry;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencySettings;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.AwemeSplashRealtimeModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.AwesomeSplashFirstLaunchExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.RealtimeSplashRequestPreloadOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDataDecodeOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashSmartStartUpAb;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashSmartStartUpModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashLifecycleDelegate;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.pick.CachedSplashPicker;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.LiveStateChecker;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataOptManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdCachePickService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdCachePickServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdCachePickState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealtimeSplashRequestOptHelper;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.novelapi.NovelServiceDummyImpl;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostApp;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostStorage;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.news.common.service.manager.IService;
import com.bytedance.novel.setting.NovelMineCollectionConfig;
import com.bytedance.novel.setting.NovelMineCollectionSetting;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ad.splash.core.SplashAdGradeRepertory;
import com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeConfigManager;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.core.realtime.kv.SplashAdRealtimeRepertory;
import com.ss.android.ad.splash.core.slide.strategy.NormalSlideStrategy;
import com.ss.android.ad.splash.core.ui.material.notification.SplashViewNotificationCenter;
import com.ss.android.ad.splash.monitor.NormalSplashAdBootMonitor;
import com.ss.android.ad.splash.monitor.OriginSplashBootMonitor;
import com.ss.android.ad.splash.unit.resource.ComplianceStyleResourceManager;
import com.ss.android.constants.CommonConstants;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.IVideoCreativeListener;
import com.ss.android.excitingvideo.draw.IRewardAdEnvDepend;
import com.ss.android.excitingvideo.sdk.IDialogInfoListener;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.ab.CameraAppWidgetEffectPathEnabled;
import com.ss.android.ugc.aweme.ab.CameraAppWidgetEffectPathExitSettings;
import com.ss.android.ugc.aweme.ab.CameraAppWidgetEffectPathWhereToShowGuide;
import com.ss.android.ugc.aweme.ab.ImageCachePageWhiteList;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.abtest.FeedDescStableEntryTimeConfig;
import com.ss.android.ugc.aweme.abtest.FeedDescStableForbidEntrySettings;
import com.ss.android.ugc.aweme.account.business.pushverify.PushConfirmSafeUrlHostSettings;
import com.ss.android.ugc.aweme.ad.base.settings.CoroutineComponentOptAB;
import com.ss.android.ugc.aweme.ad.c2.C2DislikePanel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdV2Response;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdV2ShoppingResponse;
import com.ss.android.ugc.aweme.ad.feed.exp.OtherFeedDetailAdRequestCountExp;
import com.ss.android.ugc.aweme.ad.feed.summercharge.AdSummerChargeServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.summercharge.IAdSummerChargeService;
import com.ss.android.ugc.aweme.ad.feed.vibrator.VibrateAdDependManager;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.aggregation.story.experiment.FamiliarStory24Settings;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionUnifyEffectTransition;
import com.ss.android.ugc.aweme.api.FamiliarTaskApi;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.basic.experiment.NearbyMultiPoiCardUIExperiment;
import com.ss.android.ugc.aweme.bridge.IMusicDependService;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeUseNativePlayer;
import com.ss.android.ugc.aweme.c2feed.exp.C2ChunkRequestExp;
import com.ss.android.ugc.aweme.c2page.exp.C2ExitBackOptExp;
import com.ss.android.ugc.aweme.c2page.impl.stats.DualDedupStatsApi;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedRefreshTopGuideConfigExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewAnimOpt;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrySettingStyleExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecReturnFeedBottomGuideConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecTopTabRefreshGuideConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2ReturnFeedBottomGuideConfigExp;
import com.ss.android.ugc.aweme.challenge.recommend.LocalHashTagDataSource;
import com.ss.android.ugc.aweme.challenge.recommend.LocalHashTagProvider;
import com.ss.android.ugc.aweme.comment.util.CommentRelatedArticleUtils;
import com.ss.android.ugc.aweme.commercialize.experiment.ChangeColorConfig;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonChangeColorExp;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.live.AdLokiXBridgeMethodFinderImpl;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.FeedAdHybridDataPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.AdQuickSlideAbForAnim;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.AdSoftAnchorChange;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.ComponentShowSecondsAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.OpenAdQuickSlideAbModel;
import com.ss.android.ugc.aweme.commercialize.rank.ActionMaskAB;
import com.ss.android.ugc.aweme.commercialize.setting.AdLiveDetailEnableVerticalSlideSetting;
import com.ss.android.ugc.aweme.commercialize.setting.SlideJumpOptSchemeExp;
import com.ss.android.ugc.aweme.compliance.business.experiment.IMReportUrlSettings;
import com.ss.android.ugc.aweme.compliance.business.setting.utils.ScenePermissionPreload;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.discover.absettings.SearchPlayInfoLeakOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardV2Exp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.SearchFixCachalotNpeErrorExp;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperiment;
import com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperimentV2;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.experiment.FeedBarRelatedSearchExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt;
import com.ss.android.ugc.aweme.face2face.shake.MotionKitGlobalConfig;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.FeedSlideListenerManager;
import com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.config.BizFeedBottomBtnExitControl;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.config.BizFeedBottomBtnFreqControl;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.config.MainFeedBottomBtnExitControl;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.config.MainFeedBottomBtnFreqControl;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelDescPreloadConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelResidentConfig;
import com.ss.android.ugc.aweme.feed.experiment.ChapterAiRecommendExperimentV2;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdSetting;
import com.ss.android.ugc.aweme.feed.experiment.FpsMonitorManagerConfigExp;
import com.ss.android.ugc.aweme.feed.experiment.SearchFeedBarScrollBackKeepWordFixExperiment;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaViewProperty;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.migration.AdComment;
import com.ss.android.ugc.aweme.feed.model.migration.AdLabelHandler;
import com.ss.android.ugc.aweme.feed.model.migration.AnchorComponentHandler;
import com.ss.android.ugc.aweme.feed.model.migration.BalanceCouponHandler;
import com.ss.android.ugc.aweme.feed.model.migration.ButtonHandler;
import com.ss.android.ugc.aweme.feed.model.migration.CommonNativeComponentHandler;
import com.ss.android.ugc.aweme.feed.model.migration.ContentCardHandler;
import com.ss.android.ugc.aweme.feed.model.migration.ConverseCardHandler;
import com.ss.android.ugc.aweme.feed.model.migration.CreativeComponentHandler;
import com.ss.android.ugc.aweme.feed.model.migration.DownloadCardHandler;
import com.ss.android.ugc.aweme.feed.model.migration.DrawRewardLivePendantHandler;
import com.ss.android.ugc.aweme.feed.model.migration.DrawRewardTimeHandler;
import com.ss.android.ugc.aweme.feed.model.migration.FeedAdRewardPendantComponentHandler;
import com.ss.android.ugc.aweme.feed.model.migration.InteractiveCardHandler;
import com.ss.android.ugc.aweme.feed.model.migration.LiveCardHandler;
import com.ss.android.ugc.aweme.feed.model.migration.LokiLightInteractionHandler;
import com.ss.android.ugc.aweme.feed.model.migration.LokiLuckBoxHandler;
import com.ss.android.ugc.aweme.feed.model.migration.LokiSimilarAdHandler;
import com.ss.android.ugc.aweme.feed.model.migration.MaskHandler;
import com.ss.android.ugc.aweme.feed.model.migration.MixedAreaHandler;
import com.ss.android.ugc.aweme.feed.model.migration.NewConvertAreaHandler;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.pin_tab.ab.FeedFollowPinTabExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.FeedTemplateBtnOfflineList;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.p0_gov_media.P0GovMediaModuleWhiteList;
import com.ss.android.ugc.aweme.feed.preload.exp.FamiliarAvatarPreloadClearTypeSettings;
import com.ss.android.ugc.aweme.feed.quick.presenter.BottomBarDiversionController;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FansRecommendVisibilityGuideSettings;
import com.ss.android.ugc.aweme.feedliveshare.setting.FsFloatWindowExp;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.exp.FluxExpTitleTagSwitch;
import com.ss.android.ugc.aweme.flux.exp.FluxExpTotalSwitch;
import com.ss.android.ugc.aweme.flux.exp.FluxExpV1Switch;
import com.ss.android.ugc.aweme.flux.exp.FluxExpV2Switch;
import com.ss.android.ugc.aweme.flux.exp.FluxExpV3Switch;
import com.ss.android.ugc.aweme.flux.exp.FluxExpV4Switch;
import com.ss.android.ugc.aweme.flux.exp.FluxPreloadView;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.fund.redpacket.settings.RedPacketCommonConfig;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollMonitorConfigExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabPerfOptConfig;
import com.ss.android.ugc.aweme.homepage.tabclean.exp.HpTabFragmentLowMemoryExp;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.hotspot.ab.HotSearchVideoGuideTouchPreloadConfigAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotCacheDirAB;
import com.ss.android.ugc.aweme.hotspot.ab.hotspot_search.HotSpotSearchTabPreloadAB;
import com.ss.android.ugc.aweme.im.abtest.IMQueueConfigExp;
import com.ss.android.ugc.aweme.im.abtest.ImBDUploadConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.ImPigeonTipSetting;
import com.ss.android.ugc.aweme.im.abtest.ImVideoUploadOptExperiment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.ImVideoTransParam;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.VideoCompileParamWrapper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueConfig;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.CompileUploadManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportBaseExperiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMAudioKitStartTimeOptSetting;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushSetIdSettings;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushSetRuleExperiment;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushSetRuleSettings;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.SetIdInfo;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerSettingsV2;
import com.ss.android.ugc.aweme.live.IAdLokiXBridgeMethodFinderService;
import com.ss.android.ugc.aweme.live_ad.landing_page.LiveAdPlayableLandingPageDialogFragment;
import com.ss.android.ugc.aweme.live_ad.room.context.LiveAdContextContainer;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.main.experiment.ViewPagerBgTransparentSettings;
import com.ss.android.ugc.aweme.mix.experiment.MixOneKeyAddOnPanelExperiment;
import com.ss.android.ugc.aweme.ml.video.ab.MLChannelCoverCommonOpt;
import com.ss.android.ugc.aweme.music.dependencies.MusicDependServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.SeriesFeedAds2BtnDisableIntervalSetting;
import com.ss.android.ugc.aweme.payment.experiment.EntBillContainerOpt;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginServiceImpl;
import com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService;
import com.ss.android.ugc.aweme.profile.experiment.LandscapeHomepageCoverExperiment;
import com.ss.android.ugc.aweme.profile.experiment.SmartPostLoadExp;
import com.ss.android.ugc.aweme.profile.settings.ProfileEditLimitHintTextSetting;
import com.ss.android.ugc.aweme.profile.settings.ProfileLimitHintTextStruct;
import com.ss.android.ugc.aweme.qrcode.experiment.ScanCodeSettings;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.MultiAimBarRefreshTimingOptExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarVisibilityOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchSynthesisDarkModeSettings;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoNoteMultiplexingChapterTagExperiment;
import com.ss.android.ugc.aweme.search.components.absettings.FirstRefreshSearchBugfixExperiment;
import com.ss.android.ugc.aweme.search.components.absettings.SearchClickMoreBugfixExperiment;
import com.ss.android.ugc.aweme.search.components.absettings.ShouldCheckSearchParamWhenRefreshExperiment;
import com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractDialogInitConfigExp;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.bean.EffectPathCameraWidgetGuideFrequencySettings;
import com.ss.android.ugc.aweme.services.bean.EffectPathCameraWidgetWhereToShowGuide;
import com.ss.android.ugc.aweme.services.bean.EffectPathExitCountLimitSettings;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOptShootWayBlackList;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.settings.CameraAppWidgetEffectPathGuideFrequency;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationAB;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationActivityMethods;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationEnableLog;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationFixLeak;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationFixNavigationBar;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationFixReshootEffect;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationFixSurfaceView;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationModificationException;
import com.ss.android.ugc.aweme.singlecreation.ToolDeleteLastFragSync;
import com.ss.android.ugc.aweme.singlecreation.ToolFixEditBgColor;
import com.ss.android.ugc.aweme.singlecreation.ToolFixEditorDelegate;
import com.ss.android.ugc.aweme.singlecreation.ToolFixScCrash;
import com.ss.android.ugc.aweme.singlecreation.ToolNoCloneBundle;
import com.ss.android.ugc.aweme.singlecreation.ToolOptBindComponent;
import com.ss.android.ugc.aweme.singlecreation.ToolScAdvancePageCrash;
import com.ss.android.ugc.aweme.singlecreation.ToolSurfaceDestroyThread;
import com.ss.android.ugc.aweme.singlecreation.ToolsOptVeLog;
import com.ss.android.ugc.aweme.singlecreation.ToolsSingleCreationOptRecord;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.activityButton.ActivityButtonResourceManager;
import com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.common.abtest.experiment.TriggerCardPreloadAfterOnUpdateData;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.FeedLargeFontServiceImpl;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AFLambdaS342S0000000_44 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(930);
    public final int $t;

    public static AFLambdaS342S0000000_44 get$arr$(int i) {
        AFLambdaS342S0000000_44 aFLambdaS342S0000000_44 = (AFLambdaS342S0000000_44) arr$.get(i);
        if (aFLambdaS342S0000000_44 != null) {
            return aFLambdaS342S0000000_44;
        }
        arr$.compareAndSet(i, null, new AFLambdaS342S0000000_44(i));
        return (AFLambdaS342S0000000_44) arr$.get(i);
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
            case 867:
                return invoke$867(this);
            case 868:
                return invoke$868(this);
            case 869:
                return invoke$869(this);
            case 870:
                return invoke$870(this);
            case 871:
                return invoke$871(this);
            case 872:
                return invoke$872(this);
            case 873:
                return invoke$873(this);
            case 874:
                return invoke$874(this);
            case 875:
                return invoke$875(this);
            case 876:
                return invoke$876(this);
            case 877:
                return invoke$877(this);
            case 878:
                return invoke$878(this);
            case 879:
                return invoke$879(this);
            case 880:
                return invoke$880(this);
            case 881:
                return invoke$881(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE /* 882 */:
                return invoke$882(this);
            case 883:
                return invoke$883(this);
            case 884:
                return invoke$884(this);
            case 885:
                return invoke$885(this);
            case 886:
                return invoke$886(this);
            case 887:
                return invoke$887(this);
            case 888:
                return invoke$888(this);
            case 889:
                return invoke$889(this);
            case 890:
                return invoke$890(this);
            case 891:
                return invoke$891(this);
            case 892:
                return invoke$892(this);
            case 893:
                return invoke$893(this);
            case 894:
                return invoke$894(this);
            case 895:
                return invoke$895(this);
            case 896:
                return invoke$896(this);
            case 897:
                return invoke$897(this);
            case 898:
                return invoke$898(this);
            case 899:
                return invoke$899(this);
            case 900:
                return invoke$900(this);
            case 901:
                return invoke$901(this);
            case 902:
                return invoke$902(this);
            case 903:
                return invoke$903(this);
            case 904:
                return invoke$904(this);
            case 905:
                return invoke$905(this);
            case 906:
                return invoke$906(this);
            case 907:
                return invoke$907(this);
            case 908:
                return invoke$908(this);
            case 909:
                return invoke$909(this);
            case 910:
                return invoke$910(this);
            case 911:
                return invoke$911(this);
            case 912:
                return invoke$912(this);
            case 913:
                return invoke$913(this);
            case 914:
                return invoke$914(this);
            case 915:
                return invoke$915(this);
            case 916:
                return invoke$916(this);
            case 917:
                return invoke$917(this);
            case 918:
                return invoke$918(this);
            case 919:
                return invoke$919(this);
            case 920:
                return invoke$920(this);
            case 921:
                return invoke$921(this);
            case 922:
                return invoke$922(this);
            case 923:
                return invoke$923(this);
            case 924:
                return invoke$924(this);
            case 925:
                return invoke$925(this);
            case 926:
                return invoke$926(this);
            case 927:
                return invoke$927(this);
            case 928:
                return invoke$928(this);
            case 929:
                return invoke$929(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return NormalSlideStrategy.h;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return SearchSynthesisDarkModeSettings.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "pad_navigation";
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "ILeftSlideToProfile#canSlideToProfile:false intercept by isSkylightShowing";
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "ILeftSlideToProfile#canSlideToProfile:false intercept by aweme is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "ILeftSlideToProfile#canSlideToProfile:false intercept by current aweme isPublishPreview";
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "ILeftSlideToProfile#canSlideToProfile:false intercept by isCommentPanelShowing";
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "ILeftSlideToProfile#canSlideToProfile:false intercept by isSharePanelShowing";
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "ILeftSlideToProfile#canSlideToProfile:false intercept by isLongPressLayerShowing";
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "personal_homepage";
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "NovelPluginUtil";
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "NovelPluginUtil";
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return "NovelProfileService";
    }

    public static /* bridge */ /* synthetic */ Object invoke$918(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS342S0000000_44(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SplashViewNotificationCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new Matrix();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ComplianceStyleResourceManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Keva.getRepo("reward_ad_day_level_feature");
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21503218yp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        FeedDescStableEntryTimeConfig.Config config = FeedDescStableEntryTimeConfig.LIZ;
        return FeedDescStableEntryTimeConfig.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(C2DislikePanel.F);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21615119bm();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21615119bm();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AdVideoSRUtils.LIZ("video_bmf_bin");
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new DrawAdV2Response();
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new DrawAdBaseResponse();
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new DrawAdV2ShoppingResponse();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21408218jV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new android.media.MediaPlayer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new VibrateAdDependManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AdVideoSRUtils.LIZ("video_bmf_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AdVideoSRUtils.LIZ("video_sr_kernel");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return UUID.randomUUID();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ComponentFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AtmSDK.INSTANCE.createATMService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C1560670qbe(new InterfaceC1560910qc2() { // from class: X.18mL
            @Override // X.InterfaceC1560910qc2
            public final void execute() {
                String str = AtmTrackConfigHandler.LIZ;
                BuildersKt__Builders_commonKt.launch$default(C373580Ee1.LIZ(), null, null, new AtmTrackConfigHandler$requestDynamicConfigsByNetwork$1(null), 3, null).invokeOnCompletion(AFLambdaS403S0000000_44.get$arr$(1));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return EzHomePage.getBottomTabAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return EzHomePage.getTopTabAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new LocalHashTagDataSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new LocalHashTagProvider();
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new AbstractC21404118iq() { // from class: X.18iz
            public C1572910qvO LJ;
            public final AObjectS181S0100000_44 LJFF = new AObjectS181S0100000_44(this, 151);

            @Override // X.AbstractC21404118iq, X.InterfaceC21422818lr
            public final void release() {
                QArchLiveData<C959550ay6> qArchLiveData;
                super.release();
                C1572910qvO c1572910qvO = this.LJ;
                if (c1572910qvO != null && (qArchLiveData = c1572910qvO.f3439m) != null) {
                    qArchLiveData.removeObserver(this.LJFF);
                }
                this.LJ = null;
            }

            @Override // X.AbstractC21404118iq
            public final void LIZIZ(C146D provider) {
                QArchLiveData<C959550ay6> qArchLiveData;
                Intrinsics.checkNotNullParameter(provider, "provider");
                Fragment fragment = provider.getFragment();
                if (fragment == null) {
                    return;
                }
                C1572910qvO c1572910qvO = null;
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ != null) {
                    c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class);
                }
                this.LJ = c1572910qvO;
                if (c1572910qvO != null && (qArchLiveData = c1572910qvO.f3439m) != null) {
                    qArchLiveData.observe(fragment, this.LJFF);
                }
                this.LIZLLL = new C21404918iy();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21405118j0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21405118j0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new LigoComponentRegistry();
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AdLogService.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21404718iw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21404718iw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return QExecutor.INSTANCE.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new Object() { // from class: X.19A5
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new RenamedArrayMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21615119bm();
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        FeedDislikeApi.Companion companion = FeedDislikeApi.Companion.LIZ;
        return FeedDislikeApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Keva.getRepo("feed_dislike");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SplashPublicLifecycleVM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new FeedSlideListenerManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SplashLifecycleDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return MiraPluginServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Calendar.getInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SplashStateMachine splashStateMachine = C18VM.LIZ;
        return C18VM.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21337918Vq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C19SJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new MensaTransformEngine();
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SparseBooleanArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new MensaViewProperty();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21337918Vq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Keva.getRepo("keyboard_controller_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C19MQ() { // from class: X.19MO
            public final String LIZ = "diversion_hint_status";
            public final String LIZIZ = "enter_type";

            @Override // X.C19MQ
            public final int getEnterType() {
                return Keva.getRepo(this.LIZ).getInt(this.LIZIZ, 0);
            }

            @Override // X.C19MQ
            public final void LIZ(int i) {
                Keva.getRepo(this.LIZ).storeInt(this.LIZIZ, i);
            }

            @Override // X.C19MQ
            public final void LIZIZ(Context context, Aweme aweme, C19MP callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C19M3.LIZ(ReadingBarDataHelperKt.LIZIZ(aweme))) {
                    callback.LJIIIZ(2, aweme);
                    callback.LJ(aweme, false, false);
                    return;
                }
                FeedBottomArticleAnchorPresenter.F.getClass();
                if (C21566919Ls.LIZIZ(context, aweme)) {
                    if (C780950UdW.LIZ().LJ() == 2) {
                        int iLIZ = BottomBarDiversionController.LIZ(2);
                        callback.LJIIIZ(iLIZ, aweme);
                        if (iLIZ != 0) {
                            if (iLIZ != 1) {
                                if (iLIZ != 2) {
                                    return;
                                }
                                callback.LJ(aweme, false, false);
                                return;
                            }
                            callback.LJIJJ(aweme, false, false);
                            return;
                        }
                        boolean zLIZ = C780950UdW.LIZ().LIZ();
                        C1384405Nf c1384405Nf = new C1384405Nf(context);
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        booleanRef.element = zLIZ;
                        c1384405Nf.LIZ.setChecked(zLIZ);
                        c1384405Nf.LIZ.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.15ev
                            @Override // X.InterfaceC675100QTh
                            public final void LIZ(DuxCheckBox buttonView, boolean z) {
                                Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                                booleanRef.element = z;
                            }
                        });
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                        duxAlertDialogBuilder.title(C780950UdW.LIZ().LIZIZ());
                        duxAlertDialogBuilder.body(c1384405Nf);
                        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS113S0300000_44(booleanRef, callback, aweme, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "打开", new ACListenerS113S0300000_44(booleanRef, callback, aweme, 3), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                        duxAlertDialogBuilder.show();
                        callback.LJIIZILJ(aweme);
                        return;
                    }
                    callback.LJIIIZ(2, aweme);
                    callback.LJ(aweme, false, false);
                    return;
                }
                callback.LJIIIZ(1, aweme);
                callback.LJIJJ(aweme, false, false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C19MQ() { // from class: X.19MR
            public final String LIZ = "diversion_xg_repo";
            public final String LIZIZ = "diversion_enter_type";

            @Override // X.C19MQ
            public final int getEnterType() {
                return Keva.getRepo(this.LIZ).getInt(this.LIZIZ, 0);
            }

            @Override // X.C19MQ
            public final void LIZ(int i) {
                Keva.getRepo(this.LIZ).storeInt(this.LIZIZ, i);
            }

            @Override // X.C19MQ
            public final void LIZIZ(Context context, Aweme aweme, C19MP callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C19N9.LIZ(context, aweme, null, callback);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C18ZH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return SettingServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Keva.getRepo("repo_xg_diversion");
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Keva.getRepo("repo_xigua_diversion_replay_dialog");
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Keva.getRepo("repo_xi_gua_middle_related_video_diversion");
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Keva.getRepo("xg_native_lv_diversion_xg_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SplashAdDataOptManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return EzHomePage.INSTANCE.getMPFScrollMonitorAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return EzHomePage.getBottomTabAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return EzHomePage.getTopTabAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return EzHomePage.INSTANCE.getMPFScrollMonitorAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return EzHomePage.INSTANCE.getMPFScrollMonitorAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new LiveStateChecker();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        RealtimeSplashRequestOptHelper.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        RealtimeSplashRequestOptHelper.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        QueueConfig queueConfig = IMQueueConfigExp.LIZ;
        return IMQueueConfigExp.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new CompileUploadManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_realtime_request_opt", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return InterceptVideoPlayImpl.LIZJ();
    }

    public static final Object invoke$698(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new Object();
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new LiveAdPlayableLandingPageDialogFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new LiveAdContextContainer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new NovelServiceDummyImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new TreeSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C0JX6() { // from class: X.18gI
            public final RenamedArrayMap<String, C21410318jq> LIZ = new RenamedArrayMap<>();
            public final RenamedArrayMap<String, C21388218gH> LIZIZ = new RenamedArrayMap<>();

            @Override // X.C0JX6
            public final void stopBlockMonitor(String scene) throws NoSuchFieldException, SecurityException {
                Intrinsics.checkNotNullParameter(scene, "scene");
                C21410318jq c21410318jq = this.LIZ.get(scene);
                if (c21410318jq != null) {
                    c21410318jq.LIZJ();
                }
            }

            @Override // X.C0JX6
            public final void stopFpsMonitor(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                C21388218gH c21388218gH = this.LIZIZ.get(scene);
                if (c21388218gH != null) {
                    c21388218gH.LIZJ();
                }
            }

            @Override // X.C0JX6
            public final void startFpsMonitor(String scene, C0JXE c0jxe) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                startFpsMonitor(scene, -1L, null);
            }

            @Override // X.C0JX6
            public final void startBlockMonitor(String scene, int i, C0JXE c0jxe) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                startBlockMonitor(scene, i, -1L, null);
            }

            @Override // X.C0JX6
            public final void startFpsMonitor(String scene, long j, C0JXE c0jxe) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                C21388218gH c21388218gH = this.LIZIZ.get(scene);
                if (c21388218gH != null) {
                    c21388218gH.LIZ();
                    if (j == -1) {
                        c21388218gH.LIZIZ();
                        return;
                    } else {
                        if (c21388218gH.LIZLLL) {
                            return;
                        }
                        c21388218gH.LJ = true;
                        c21388218gH.LIZIZ();
                        ThreadUtils.getMainThreadHandler().postDelayed(c21388218gH.LJFF, j);
                        return;
                    }
                }
                C21388218gH c21388218gH2 = new C21388218gH(scene);
                this.LIZIZ.put(scene, c21388218gH2);
                synchronized (c21388218gH2.LIZIZ) {
                }
                if (j == -1) {
                    c21388218gH2.LIZIZ();
                } else {
                    if (c21388218gH2.LIZLLL) {
                        return;
                    }
                    c21388218gH2.LJ = true;
                    c21388218gH2.LIZIZ();
                    ThreadUtils.getMainThreadHandler().postDelayed(c21388218gH2.LJFF, j);
                }
            }

            @Override // X.C0JX6
            public final void startBlockMonitor(String scene, int i, long j, C0JXE c0jxe) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                C21410318jq c21410318jq = this.LIZ.get(scene);
                if (c21410318jq != null) {
                    c21410318jq.LJIIIIZZ = i;
                    c21410318jq.LIZ();
                    if (j == -1) {
                        c21410318jq.LIZIZ();
                        return;
                    } else {
                        if (c21410318jq.LJFF) {
                            return;
                        }
                        c21410318jq.LIZIZ();
                        c21410318jq.LJI = true;
                        ThreadUtils.getMainThreadHandler().postDelayed(c21410318jq.LJ, j);
                        return;
                    }
                }
                C21410318jq c21410318jq2 = new C21410318jq(scene);
                this.LIZ.put(scene, c21410318jq2);
                c21410318jq2.LJIIIIZZ = i;
                synchronized (c21410318jq2) {
                }
                if (j == -1) {
                    c21410318jq2.LIZIZ();
                } else {
                    if (c21410318jq2.LJFF) {
                        return;
                    }
                    c21410318jq2.LIZIZ();
                    c21410318jq2.LJI = true;
                    ThreadUtils.getMainThreadHandler().postDelayed(c21410318jq2.LJ, j);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return MiraPluginServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ClassroomHostApp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return PluginAutoCleanService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ClassroomHostStorage();
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return PluginAutoCleanService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return MiraPluginInternalServiceImpl.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$844(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21327818Rt();
    }

    public static /* bridge */ /* synthetic */ Object invoke$848(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$852(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Keva.getRepo("draw_pendant_v2");
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SplashAdGradeRepertory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return SplashAdRealtimeManager.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return C18WR.LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SplashAdViewEventDispatcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$905(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Keva.getRepo("activity_button_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SplashMonitorEventManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$924(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$926(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$927(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$928(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$929(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new C21341118Ww();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SplashAdRealtimeRepertory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return SplashAdRealtimeConfigManager.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_recycler_view_focus_search_illegal_argument_exception", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(PluginAutoCleanExp.LIZ().getEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Object systemService = C18WZ.LJII.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        return (Vibrator) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (IRewardAdEnvDepend) BDAServiceManager.getService(IRewardAdEnvDepend.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (IDialogInfoListener) BDAServiceManager.getService(IDialogInfoListener.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (IDownloadListener) BDAServiceManager.getService(IDownloadListener.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (IVideoCreativeListener) BDAServiceManager.getService(IVideoCreativeListener.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return ABManager.getInstance().getStringValue(true, "desc_related_video_stable_entry_text", 31744, "展开");
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new InterpolatorC699100RNp(0.15f, 0.12f, 0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SingleCreationAB.LIZ().getEnableAll());
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return SingleCreationAB.LIZ().getShootWayWhiteList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("aweme_block_ce_video_update_aweme", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("aweme_replace_strategy_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AnnieConfigSettingKeys.ENABLE_OPTIMIZE_SCHEMA_PERFORMANCE.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (NearbyMultiPoiCardUIExperiment.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (NearbyMultiPoiCardUIExperiment.LIZ() == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (NearbyMultiPoiCardUIExperiment.LIZ() <= 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (NearbyMultiPoiCardUIExperiment.LIZ() < 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (NearbyMultiPoiCardUIExperiment.LIZ() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AnnieConfigSettingKeys.FIX_SCHEME_PARSE.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(C2PreviewAnimOpt.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_c2_exit_dual_scene_duration", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_moment_close_friends_scope_tag", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_moment_friends_scope_tag", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        WeakHandler weakHandler = new WeakHandler(CommentRelatedArticleUtils.a);
        QmiHandler.setName2(weakHandler, "CommentRelatedArticleUtils$mHandler$2_invoke");
        return weakHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ScreenUtil.INSTANCE.getScreenHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(PluginAutoCleanExp.LIZ().getExpireStatusRepoName(), 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return FeedAdHybridDataPreloadServiceImpl.LJIILIIL().getRegion();
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C197Z.LIZ.getClass();
        return new C930290aCu("AdFeedLiveBottomBarWidget");
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C197Z.LIZ.getClass();
        return new C930290aCu("AdFeedLiveWebCardWidget");
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        FeedDislikeApi.LIZ.getClass();
        return FeedDislikeApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        FeedDislikeApi.LIZ.getClass();
        return FeedDislikeApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("music_teenager_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("music_chart_debug_options", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_ai_emoji_bm_recycle_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("afd_privacy_bottom_bar_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("browse_count_null_entrance_visible", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("co_create_avatar_exchange", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Long.valueOf(FeedBarRelatedSearchExp.LIZ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(FeedBarRelatedSearchExp.LIZ().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_top_tab_blink2", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("familiar_bottom_tab_click_home_route_change_downgrade", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return ABManager.getInstance().getStringValue(true, "desc_toggle_text", 31744, "展开");
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return SplashStateMachine.LIZLLL.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new PsmIdentifier(20038, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new LruCache(SearchFeedBarScrollBackKeepWordFixExperiment.LIZ().getLruBarModelCacheMax());
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("log_live_span_for_ad", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C197Z.LIZ.getClass();
        return new C930290aCu("LivePreviewCommonMannorWidget");
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("hp_bottom_curnode_recreate_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(PluginAutoCleanExp.LIZ().getTriggerTimeRepoName(), 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(SplashAdDataDecodeOpt.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (HpTabPerfOptConfig.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Long.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("multi_tab_layout", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("dylite_home_tab_center_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (HotsoonC2ReplaceExp.LIZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (HotsoonC2ReplaceExp.LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (HotsoonC2ReplaceExp.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (HotsoonC2ReplaceExp.LIZ() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return ((C0AQW) ImPigeonTipSetting.LIZIZ.getValue()).LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(FoldCommonServiceImpl.LJFF().isFoldDevice());
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_audio_kit_rebuild_close_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_audio_kit_start_time_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_digg_share_bug_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("should_enable_hunter_fps_plugin", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("live_enable_show_compliance_dialog", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C936340aMf.LIZ("AudienceEntry", "NO backend response!!!");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_location_passive_init", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("poi_location_synchronized_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("poi_location_synchronized_opt_2", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("miniapp_plugin_ipc_install", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("miniapp_separate_init", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("minigame_hive_load_service", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mini_vip_popup_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ml_interceptor_mute_video", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ml_channel_alog_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ml_channel_cache_cover_cut_when_change", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ml_channel_cache_drop_when_change", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ml_channel_loadmore_duplication_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("music_panel_save_recent_music", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mute_aweme_apply_on_accessibility", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return ABManager.getInstance().getStringValue(true, "search_keyboard_in_video_page_dark_and_light_theme_mode", 31744, "dark");
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("playlet_custom_push_setting_debug", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return FeedLargeFontServiceImpl.LJII().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("simple_social_permission_disable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("privacy_fetch_permission_internal", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mock_permission_set_failed_intercept", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("force_use_server_time", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_post_hot_filter_large_font", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("privacy_policy_enter_on_slide_config", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        FeedDislikeApi.LIZ.getClass();
        return FeedDislikeApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_header_avatar_transition_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$825(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("adapt_moto_fold_screen", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$826(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("adapt_xiaomi_flip_screen", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$827(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AvOutsideServiceImpl.LIZ().abTestService().abCameraAppWidgetEffectPathExitSettings();
    }

    public static /* bridge */ /* synthetic */ Object invoke$828(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AvOutsideServiceImpl.LIZ().settingsService().cameraAppWidgetEffectPathGuideFrequency();
    }

    public static /* bridge */ /* synthetic */ Object invoke$830(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return AvOutsideServiceImpl.LIZ().abTestService().abCameraAppWidgetEffectPathWhereToShowGuide();
    }

    public static /* bridge */ /* synthetic */ Object invoke$855(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (MultiAimBarRefreshTimingOptExp.LIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$856(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (MultiAimBarRefreshTimingOptExp.LIZ != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$868(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SplashService.LJJI().LJJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$876(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_vision_scan_new_page_restore_fix_trigger", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$878(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("check_native_button_error", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$879(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_music_card_blank", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$880(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_top_tab_blink", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$883(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        FeedDislikeApi.LIZ.getClass();
        return FeedDislikeApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$884(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (ISearchService) ServiceManagerExt.getOrNull(ISearchService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$885(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("bd_uploader_add_device_info_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$917(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("new_story_consume_interaction_style_is_enabled_downgrade", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$919(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ToolsLogUtil.e(C0RK7.LIZIZ, "MusicBeatTemplateAnchor_", "login cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$922(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feed_social_gold_decouple_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        int iLIZ;
        C19898812md c19898812md = C18WZ.LIZLLL().LJJIFFI;
        if (c19898812md != null) {
            iLIZ = c19898812md.LIZ();
        } else {
            iLIZ = 800;
        }
        return Integer.valueOf(iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Object systemService = C18WZ.LJII.getSystemService("sensor");
        if (systemService instanceof SensorManager) {
            return (SensorManager) systemService;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("sdk_name", "reward_ad");
        jSONObject.putOpt("sdk_version", "3.8.3");
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean zLJIIIZ;
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings != null) {
            zLJIIIZ = settings.LJIIIZ();
        } else {
            zLJIIIZ = false;
        }
        return Boolean.valueOf(zLJIIIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_add_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_ugc_ref_image", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_notice_support_publish_without_draft", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_multi_portrait_im_entrance", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "camera_app_widget_effect_path_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        if (CameraAppWidgetEffectPathEnabled.LIZ()) {
            ABManager aBManager = ABManager.getInstance();
            EffectPathExitCountLimitSettings effectPathExitCountLimitSettings = CameraAppWidgetEffectPathExitSettings.LIZ;
            EffectPathExitCountLimitSettings effectPathExitCountLimitSettings2 = (EffectPathExitCountLimitSettings) aBManager.getValueSafely(true, "camera_app_widget_effect_path_exit_settings", 31744, EffectPathExitCountLimitSettings.class, effectPathExitCountLimitSettings);
            if (effectPathExitCountLimitSettings2 != null) {
                return effectPathExitCountLimitSettings2;
            }
            return effectPathExitCountLimitSettings;
        }
        return CameraAppWidgetEffectPathExitSettings.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        if (CameraAppWidgetEffectPathEnabled.LIZ()) {
            ABManager aBManager = ABManager.getInstance();
            EffectPathCameraWidgetWhereToShowGuide effectPathCameraWidgetWhereToShowGuide = CameraAppWidgetEffectPathWhereToShowGuide.LIZ;
            EffectPathCameraWidgetWhereToShowGuide effectPathCameraWidgetWhereToShowGuide2 = (EffectPathCameraWidgetWhereToShowGuide) aBManager.getValueSafely(true, "camera_app_widget_effect_path_where_to_show_guide", 31744, EffectPathCameraWidgetWhereToShowGuide.class, effectPathCameraWidgetWhereToShowGuide);
            if (effectPathCameraWidgetWhereToShowGuide2 != null) {
                return effectPathCameraWidgetWhereToShowGuide2;
            }
            return effectPathCameraWidgetWhereToShowGuide;
        }
        return CameraAppWidgetEffectPathWhereToShowGuide.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_async_aigc_sticker", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = ImageCachePageWhiteList.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "image_cache_white_list", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = ImageCachePageWhiteList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "miui_anti_burn_invalidate_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "partner_interceptors_time_upload", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "requestlog_metrics_opt_upload", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = FeedDescStableForbidEntrySettings.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("feed_desc_stable_forbid_entry_list", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = FeedDescStableForbidEntrySettings.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "rv_invalid_video", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "long_video_digg_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "related_video_entry_complex_transition", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "related_video_player_use_fixed_height", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mini_back_alert", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mini_landing_recommend", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mini_luna_fall_back", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (String[]) SettingsManager.getInstance().getValueSafely("account_push_confirm_safe_url_host", String[].class, PushConfirmSafeUrlHostSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean zLJIJI;
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings != null) {
            zLJIJI = settings.LJIJI();
        } else {
            zLJIJI = true;
        }
        return Boolean.valueOf(zLJIJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "submit_login_qr_code_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "data_valid_filter", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_component_view_leak_fix_v1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        AnonymousClass1925 anonymousClass1925 = CoroutineComponentOptAB.LIZ;
        AnonymousClass1925 anonymousClass19252 = (AnonymousClass1925) aBManager.getValueSafely(true, "coroutine_component_opt", 31744, AnonymousClass1925.class, anonymousClass1925);
        if (anonymousClass19252 != null) {
            return anonymousClass19252;
        }
        return anonymousClass1925;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_ad_feed_large_font_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Double.valueOf(SettingsManager.getInstance().getDoubleValue("draw_ad_reward_ecpm_threshold", 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C21622519cy c21622519cy = OtherFeedDetailAdRequestCountExp.LIZ;
        C21622519cy c21622519cy2 = (C21622519cy) aBManager.getValueSafely(true, "aweme_others_profile_ad_request_count", 31744, C21622519cy.class, c21622519cy);
        if (c21622519cy2 != null) {
            return c21622519cy2;
        }
        return c21622519cy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pendant_bug_fix_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdSummerChargeService.class, false);
            if (serviceFromMap != null) {
                return (IAdSummerChargeService) serviceFromMap;
            }
            return AdSummerChargeServiceImpl.LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.summercharge.IAdSummerChargeService$Companion$instance$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        float autoRecycleInvisibleScene;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL()) {
            autoRecycleInvisibleScene = SingleCreationAB.LIZ().getAutoRecycleInvisibleScene();
        } else {
            autoRecycleInvisibleScene = 0.0f;
        }
        return Float.valueOf(autoRecycleInvisibleScene);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getDecoupleActivity()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolDeleteLastFragSync.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getDisableActivityMethods()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((SingleCreationActivityMethods.Config) SingleCreationActivityMethods.LIZIZ.getValue()).getDisableActivityMethods());
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getDisableAlsLog()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getDisableActivityLifeCycleOwner()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((SingleCreationActivityMethods.Config) SingleCreationActivityMethods.LIZIZ.getValue()).getDisableActivityLifeCycleOwner());
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getDisableActivityViewModel()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((SingleCreationActivityMethods.Config) SingleCreationActivityMethods.LIZIZ.getValue()).getDisableActivityViewModel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getEditPublishMerge()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getEnableEditUsePost()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getEnablePublishPageAnim()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getEnablePublishUsePost()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Lazy lazy = SingleCreationEnableLog.LIZ;
        return Boolean.valueOf(((Boolean) SingleCreationEnableLog.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getEnableSurfaceViewReuse()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getEnterEditNewControl()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolScAdvancePageCrash.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolFixEditBgColor.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolFixEditorDelegate.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && ((Boolean) SingleCreationModificationException.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolFixScCrash.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getFixTemplateEdit()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getForbiddenAllIllegalInvoke()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolNoCloneBundle.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolOptBindComponent.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolsOptVeLog.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getRecordMerge()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getRemoveDialogFragment()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (SheoHtdLog) ((IService) com.bytedance.news.common.service.manager.ServiceManager.getService(JvmClassMappingKt.getJavaClass(Reflection.getOrCreateKotlinClass(SheoHtdLog.class))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && ((Boolean) SingleCreationFixLeak.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && ((Boolean) SingleCreationFixNavigationBar.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && ((Boolean) SingleCreationFixReshootEffect.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && ((Boolean) SingleCreationFixSurfaceView.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolsSingleCreationOptRecord.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ToolSurfaceDestroyThread.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZLLL() && SingleCreationAB.LIZ().getUsePost()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_consume_story_in_new_moment_feed", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "disable_corner_for_moment_and_story", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "downloader_clean_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        InterfaceC21431518nG interfaceC21431518nG = (InterfaceC21431518nG) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(InterfaceC21431518nG.class));
        if (interfaceC21431518nG != null) {
            return interfaceC21431518nG.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_enter_moment_feed_from_notes_bubble", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (C19VY) SettingsManager.getInstance().getValueSafely("new_story_settings", C19VY.class, FamiliarStory24Settings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return BrandService.INSTANCE.getString(ABManager.getInstance().getStringValue(true, "forward_title_for_friends_tab", 31744, ""));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_moment_use_vertical_interaction", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_show_story_text_in_skylight", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_query_filter_main_page", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_hot_start_query_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_creation_follow_direct_to_fusion_page", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_follow_default", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (AigcUgcFusionMainConfig.LIZ() && ((Boolean) AigcUgcFusionUnifyEffectTransition.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_unify_effect_transition", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (FamiliarTaskApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FamiliarTaskApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ad_aweme_duplicate_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_opt_config", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_opt_config", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bg_play_opt_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_sw_position_config", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_sw_position_config", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bg_play_sw_position_config", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bg_play_sw_position_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (NearbyMultiPoiCardUIExperiment.LIZ() != 2 && NearbyMultiPoiCardUIExperiment.LIZ() != 4 && NearbyMultiPoiCardUIExperiment.LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "multi_poi_card_info_update", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_native_novel_reader_catalog_timing", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_native_novel_reader_catalog_timing", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_transcoding_confirm", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_transcoding_confirm", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (((Number) VideoTranscodeUseNativePlayer.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_transcode_use_native_player", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_chunk_auto_retry_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_chunk_new_header", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_chunk_request_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_dislike_panel_icon_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_top_tab_hide_touch_intercepted_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (((Number) C2ExitBackOptExp.LIZIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_exit_back_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_first_frame_support", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_intercept_loading_fix_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_rec_focus_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_refresh_crash_slardar_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_router_video_detail_nita_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_dislike_panel_fold_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (DualDedupStatsApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(DualDedupStatsApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_bottom_tab_pre_create_fragment_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_bottom_tab_preload_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_direct_switch_homepage_hot", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        long jLongValue;
        C1919670zwg c1919670zwgLIZ;
        Long lLIZ;
        C21430018n1 c21430018n1 = C21428418ml.LIZLLL;
        if (c21430018n1 != null && (c1919670zwgLIZ = c21430018n1.LIZ()) != null && (lLIZ = c1919670zwgLIZ.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 600;
        }
        return Long.valueOf(jLongValue * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_disable_button_fold", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_disable_button_fold", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_disable_switch_directly_double_to_single_anim", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_feed_animation_force_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_feed_scroll_fix_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_forward_component_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_homepage_panel_refresh_snackbar_hide_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_outer_live_preview_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_recommend_new_entry_default_resource_replace", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_recommend_new_entry_default_resource_replace", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Lazy lazy = C2PreviewAnimOpt.LIZ;
        boolean z = true;
        if (((Number) C2PreviewAnimOpt.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_preview_anim_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_preview_entry_margin_fix_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_preview_entry_setting_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_preview_layout_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_recommend_preview_mode_no_resume_play", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(false, "c2_preview_switch_stage_time_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_preview_tab_icon", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "format_enable_fold_pad_enter", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_selected_btn_gesture_dispatch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "cover_drawee_holder_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "need_redirect_to_full_page_mall", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_clean_mode_fallback", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_disable_unused_trace", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_remove_form_mask", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "loki_component_async", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_async_loki_unbind_log", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_brand_native_button_show_strategy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = NativeButtonChangeColorExp.LIZ;
        return (ChangeColorConfig) aBManager.getValueSafely(true, "color_button_dynamic_flash", 31744, ChangeColorConfig.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "clean_bottom_view_switch", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "click_ad_transform_chain", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_common_video_vm_disable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_live_mob_async", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        JsonObject jsonObject = DialogFrequencySettings.LIZ;
        JsonObject jsonObject2 = (JsonObject) settingsManager.getValueSafely("dialog_frequency_control", JsonObject.class, jsonObject);
        if (jsonObject2 == null) {
            JsonObject jsonObject3 = DialogFrequencySettings.LIZ;
            return jsonObject;
        }
        return jsonObject2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_mask_first_frame_fallback", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_click_event_duration_fix_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "replace_update_progress_task", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "use_trigger_manager", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (C19B2) ABManager.getInstance().getValueSafely(true, "ad_video_quick_slide_for_anim", 31744, C19B2.class, AdQuickSlideAbForAnim.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C19BC c19bc = AdSoftAnchorChange.LIZ;
        C19BC c19bc2 = (C19BC) aBManager.getValueSafely(true, "ad_video_soft_ad_for_anchor", 31744, C19BC.class, c19bc);
        if (c19bc2 == null) {
            C19BC c19bc3 = AdSoftAnchorChange.LIZ;
            return c19bc;
        }
        return c19bc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "dmt_toast_replace_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "force_open_quick_slide_mode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (C13DP) ABManager.getInstance().getValueSafely(true, "ad_video_quick_slide_config", 31744, C13DP.class, OpenAdQuickSlideAbModel.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C21402418iZ c21402418iZ = ActionMaskAB.LIZ;
        C21402418iZ c21402418iZ2 = (C21402418iZ) aBManager.getValueSafely(true, "action_mask_ab", 31744, C21402418iZ.class, c21402418iZ);
        if (c21402418iZ2 == null) {
            C21402418iZ c21402418iZ3 = ActionMaskAB.LIZ;
            return c21402418iZ;
        }
        return c21402418iZ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_ctr_model_onbind_ignore_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = AdLiveDetailEnableVerticalSlideSetting.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("ad_live_detail_enable_vertical_slide_enter_from_list", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = AdLiveDetailEnableVerticalSlideSetting.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SlideJumpOptSchemeExp.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("feed_ad_slide_jump_opt_scheme_config", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = SlideJumpOptSchemeExp.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19RA c19ra = IMReportUrlSettings.LIZ;
        C19RA c19ra2 = (C19RA) settingsManager.getValueSafely("im_report_url_change_setting", C19RA.class, c19ra);
        if (c19ra2 == null) {
            C19RA c19ra3 = IMReportUrlSettings.LIZ;
            return c19ra;
        }
        return c19ra2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ScenePermissionPreload.LIZ;
        return (C1270770j44) settingsManager.getValueSafely("scene_permission_preload_V3", C1270770j44.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ma_onresume_component_delay", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_play_info_leak_opt", 31744, 0);
        Lazy lazy = SearchPlayInfoLeakOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_card_exp", 31744, 1);
        Lazy lazy = SearchTopOneCardExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Integer num = AppContextManager.stringAppNameResId;
        if (num != null) {
            String stringByResId = AppContextManager.INSTANCE.getStringByResId(num.intValue());
            if (stringByResId != null) {
                return stringByResId;
            }
        }
        String str = AppContextManager.stringAppName;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_card_v2_exp", 31744, 1);
        Lazy lazy = SearchTopOneCardV2Exp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_fix_cachalot_context_npe+error", 31744, 1);
        Lazy lazy = SearchFixCachalotNpeErrorExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        FeedDislikeApi.Companion companion = FeedDislikeApi.Companion.LIZ;
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://ad.zijieapi.com").create(FeedDislikeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FeedDislikeApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "low_interactive_applog_flush", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "low_interactive_bitmap_cache_clear_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "low_interactive_dex2oat_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "low_interactive_live_cache_clean_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "low_interactive_nita_clear_ab", 31744, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C1BPH.LIZJ.LJIIIIZZ(new C21293218El("from_business", null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 8190));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_prefetch_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "preload_c2_data_type", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "preload_c2_data_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "entertainment_large_font_adaptation_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "entertainment_large_font_adaptation_playlet_tab_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Lazy lazy = PaymentUnPaid2BuyOptExperiment.LIZ;
        return Boolean.valueOf(((Boolean) PaymentUnPaid2BuyOptExperiment.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "weaken_paid_label_tag", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Lazy lazy = PaymentUnPaid2BuyOptExperimentV2.LIZ;
        return Boolean.valueOf(((Boolean) PaymentUnPaid2BuyOptExperimentV2.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "weaken_paid_label_tag_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "playlet_video_high_light_ids_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "precreate_fragment_mob_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AnrApmDisableFeatureOptAB", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aweme_splash_first_launch_enabled", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AnrMainThreadOptV1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AnrNpthDisableDumpOptAB", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AnrNpthDisableFeatureOptAB", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_avatar_link_enable_click", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "barrage_mode_hide_info_layout_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "boot_home_style_disable_relaunch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "boot_home_style_task_clear", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hp_bottom_theme_change_delay_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "splash_lite_intercept_video", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_slide_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_slide_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ck_mark_used_async", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ChapterSeekBarColorOptExperiment.INSTANCE.getClass();
        boolean z = true;
        if (ChapterSeekBarColorOptExperiment.LIZ() != 1 && ChapterSeekBarColorOptExperiment.LIZ() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ChapterSeekBarColorOptExperiment.INSTANCE.getClass();
        boolean z = true;
        if (ChapterSeekBarColorOptExperiment.LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        ChapterSeekBarColorOptExperiment.INSTANCE.getClass();
        if (ChapterSeekBarColorOptExperiment.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "publish_chapter_bar_color_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "effect_remote_asset_clean", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "clean_effect_task_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_storage_clean_protect_effectmodel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "DLiteBadDex2oatAB", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lite_feed_cache_with_splash_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "delete_sheet_for_recent_delete", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edge_left_slide_guide_init_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_ad_views_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_enhance_delete_postwork_confirm", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C21580419Qx c21580419Qx = FeedBarRelatedSearchExp.LIZ;
        C21580419Qx c21580419Qx2 = (C21580419Qx) aBManager.getValueSafely(true, "feed_bottom_bar_related_search_press_config", 31744, C21580419Qx.class, c21580419Qx);
        if (c21580419Qx2 == null) {
            C21580419Qx c21580419Qx3 = FeedBarRelatedSearchExp.LIZ;
            return c21580419Qx;
        }
        return c21580419Qx2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (FeedBarRelatedSearchExp.LIZ().LJ() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (FeedBarRelatedSearchExp.LIZ().LJ() == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (FeedBarRelatedSearchExp.LIZ().LJ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (FeedBarRelatedSearchExp.LIZ().LJ() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (FeedBarRelatedSearchExp.LIZ().LJ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_cache_center", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_can_scroll_support_whitelist_all_feed", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_slow_scroll_error", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_out_push_jump_in_living_room", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = false;
        if (Keva.getRepo("ab_repo_cold_boot").getInt("splash_ad_downgrade_opt", 0) == 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "main_page_fling_end_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "FrescoReleaseReferenceAB", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "FrescoRunInSubThreadAB", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "FrescoSimpleDraweeViewAnrAB", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gc_madvise_free_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_struct_log_single_instance", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bugfix_phone_top_tab_offset", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bugfix_tab_loading_cold_launch_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_fragment_delay_page_selected_load_delay", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = false;
        if (Keva.getRepo("ab_repo_cold_boot").getInt("splash_ad_downgrade_opt", 0) == 3) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_no_new_fragment_after_destroy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_tab_data_request_intercept", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_tab_frag_last_tab_not_load_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_tetris_use_lifecycle_monitor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_top_tab_align_offset", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "intercept_desc_click_span_for_lvideo_split_line", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lottie_fix_anr", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lottie_fix_asset_and_gc", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lottie_fix_async_draw_crash", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mpf_landing_default_Component_delay_to_focus", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = false;
        if (Keva.getRepo("ab_repo_cold_boot").getInt("splash_ad_downgrade_opt", 0) > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "homepage_mediumvideo_enable_bottom_bar_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mini_luna_commerce_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "multi_pool_recycle_test_leak", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_video_play_time_aweme_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "preset_mob_mark_used", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "private_label_large_font_adapt", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_fix_visit_myself_load_more_refresh", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "publish_permission_dialog_ext_enable", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "refresh_intent_on_new_intent", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        SplashSmartStartUpModel splashSmartStartUpModel = SplashSmartStartUpAb.LIZ;
        SplashSmartStartUpModel splashSmartStartUpModel2 = (SplashSmartStartUpModel) aBManager.getValueSafely(true, "AWESplashIntelligentRequestConfig", 31744, SplashSmartStartUpModel.class, splashSmartStartUpModel);
        if (splashSmartStartUpModel2 == null) {
            SplashSmartStartUpModel splashSmartStartUpModel3 = SplashSmartStartUpAb.LIZ;
            return splashSmartStartUpModel;
        }
        return splashSmartStartUpModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "restore_tab_problem_opt_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "should_studio_comment_include_text", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "skylight_control_by_debug", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sweep_interpretercache_opt_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "SystemGcExperiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "uninstall_clean_user_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "dmt_vp_predict_test_logic", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vp_prepopulate_opt_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "waitforgc_once_opt_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "weak_ref_stw_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "top_view_init_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "weak_ref_unblock_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_donation_familiar", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_donation_often_watch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_donation_recommend", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = MotionKitGlobalConfig.LIZ;
        return (C21330218Sr) aBManager.getValueSafely(true, "motionkit_global_config", 31744, C21330218Sr.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "familiar_tab_fragment_downgrade", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LJFF().getValue() > 1.0f) {
            return c21620319cc.LJFF();
        }
        return FeedFontMode.SCALE_100;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "sub_container_left_margin", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "top_view_show_notify_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_anchor_animation_opt", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_anchor_double_line_animation_idl_update", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_anchor_framework_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_anchor_framework_page_selected_on_ui_thread", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_anchor_framework_visibility_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_anchor_log_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "template_anchor_big_font_adapt_v2", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "template_anchor_line_height_adapt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "anchor_double_line_reverse", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "anchor_double_line_revert_helper_enable", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "top_view_store_path_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_filter_ads", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "anchor_func_double_line_reverse", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "anchor_func_double_line_revert_helper_enable", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LJFF().getValue() > 1.0f) {
            return c21620319cc.LJFF();
        }
        return FeedFontMode.SCALE_100;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LJFF().getValue() > 1.0f) {
            return c21620319cc.LJFF();
        }
        return FeedFontMode.SCALE_100;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_template_button", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C19LK c19lk = (C19LK) SettingsManager.getInstance().getValueSafely("biz_feed_bottom_btn_exit_control_default", C19LK.class, BizFeedBottomBtnExitControl.DEFAULT);
        if (c19lk == null) {
            return BizFeedBottomBtnExitControl.INSTANCE.getDEFAULT();
        }
        return c19lk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C19LK c19lk = (C19LK) SettingsManager.getInstance().getValueSafely("main_feed_bottom_btn_exit_control", C19LK.class, MainFeedBottomBtnExitControl.DEFAULT);
        if (c19lk == null) {
            return MainFeedBottomBtnExitControl.INSTANCE.getDEFAULT();
        }
        return c19lk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C19LL c19ll = (C19LL) SettingsManager.getInstance().getValueSafely("biz_feed_bottom_btn_freq_control_default", C19LL.class, BizFeedBottomBtnFreqControl.DEFAULT);
        if (c19ll == null) {
            return BizFeedBottomBtnFreqControl.INSTANCE.getDEFAULT();
        }
        return c19ll;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C19LL c19ll = (C19LL) SettingsManager.getInstance().getValueSafely("main_feed_bottom_btn_freq_control", C19LL.class, MainFeedBottomBtnFreqControl.DEFAULT);
        if (c19ll == null) {
            return MainFeedBottomBtnFreqControl.INSTANCE.getDEFAULT();
        }
        return c19ll;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "chapter_cover_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_chapter_next_button_experiment", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "intelligent_chapter_auto_apply_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "chapter_edit_click_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "each_chapter_share_landscape_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "sync_smart_chapter_auto_apply_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "caption_long_press_enter_detail", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C21584019Sh c21584019Sh = DetailPagePanelDescPreloadConfig.LIZ;
        C21584019Sh c21584019Sh2 = (C21584019Sh) aBManager.getValueSafely(true, "dpp_desc_preload_config", 31744, C21584019Sh.class, c21584019Sh);
        if (c21584019Sh2 != null) {
            return c21584019Sh2;
        }
        return c21584019Sh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C21581919Rm c21581919Rm = DetailPagePanelResidentConfig.LIZ;
        C21581919Rm c21581919Rm2 = (C21581919Rm) aBManager.getValueSafely(true, "detail_page_panel_resident_token", 31744, C21581919Rm.class, c21581919Rm);
        if (c21581919Rm2 != null) {
            return c21581919Rm2;
        }
        return c21581919Rm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("app_market_download_xigua_switch", 0) >= 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("app_market_download_xigua_switch", 0) >= 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "chapter_key_point_panel_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (((Number) ChapterAiRecommendExperimentV2.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "optimize_chapter_panel_delete_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_clean_mode_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C19MK c19mk = FeedDetailAdSetting.LIZ;
        C19MK c19mk2 = (C19MK) aBManager.getValueSafely(true, "aweme_others_profile_ad_video", 31744, C19MK.class, c19mk);
        if (c19mk2 == null) {
            C19MK c19mk3 = FeedDetailAdSetting.LIZ;
            return c19mk;
        }
        return c19mk2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_enter_detail_page_cover_all", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEFeedAlbumShortDescShowExpansion", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C404950FnW c404950FnW = FpsMonitorManagerConfigExp.LIZ;
        C404950FnW c404950FnW2 = (C404950FnW) aBManager.getValueSafely(true, "ui_sample_report_ad_config", 31744, C404950FnW.class, c404950FnW);
        if (c404950FnW2 == null) {
            C404950FnW c404950FnW3 = FpsMonitorManagerConfigExp.LIZ;
            return c404950FnW;
        }
        return c404950FnW2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "short_play_ad_insert", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_bar_animation_opt_v2", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        SearchFeedBarScrollBackKeepWordFixExperiment.BarLRUCacheConfig barLRUCacheConfig = SearchFeedBarScrollBackKeepWordFixExperiment.LIZ;
        SearchFeedBarScrollBackKeepWordFixExperiment.BarLRUCacheConfig barLRUCacheConfig2 = (SearchFeedBarScrollBackKeepWordFixExperiment.BarLRUCacheConfig) aBManager.getValueSafely(true, "feed_bar_scroll_back_keep_word_fix", 31744, SearchFeedBarScrollBackKeepWordFixExperiment.BarLRUCacheConfig.class, barLRUCacheConfig);
        if (barLRUCacheConfig2 == null) {
            SearchFeedBarScrollBackKeepWordFixExperiment.BarLRUCacheConfig barLRUCacheConfig3 = SearchFeedBarScrollBackKeepWordFixExperiment.LIZ;
            return barLRUCacheConfig;
        }
        return barLRUCacheConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("xigua_dialog_cancelable_switch", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_desc_toggle_position_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_desc_touch_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "line_count_exemption_soft_ad", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mensa_default_line_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mensa_line_width_issue_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mensa_preload_logic_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mensa_render_monitor_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mensa_render_task_clean", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (C21605719aG) ABManager.getInstance().getValueSafely(true, "feed_follow_pin_tab", 31744, C21605719aG.class, FeedFollowPinTabExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ug_activity_show_button", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        IActivityButtonResourceManager iActivityButtonResourceManagerLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IActivityButtonResourceManager.class, false);
        if (serviceFromMap != null) {
            iActivityButtonResourceManagerLIZIZ = (IActivityButtonResourceManager) serviceFromMap;
        } else {
            iActivityButtonResourceManagerLIZIZ = ActivityButtonResourceManager.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iActivityButtonResourceManagerLIZIZ, "getService(...)");
        return new C21643219gJ(iActivityButtonResourceManagerLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        IActivityButtonResourceManager iActivityButtonResourceManagerLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IActivityButtonResourceManager.class, false);
        if (serviceFromMap != null) {
            iActivityButtonResourceManagerLIZIZ = (IActivityButtonResourceManager) serviceFromMap;
        } else {
            iActivityButtonResourceManagerLIZIZ = ActivityButtonResourceManager.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iActivityButtonResourceManagerLIZIZ, "getService(...)");
        return new C21643219gJ(iActivityButtonResourceManagerLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (String[]) ABManager.getInstance().getValueSafely(true, "feed_template_btn_offline_list", 31744, FeedTemplateBtnOfflineList.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gov_media_account_mock", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (C19QC) SettingsManager.getInstance().getValueSafely("p0_gov_media_module_white_list", C19QC.class, P0GovMediaModuleWhiteList.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gov_media_account_ctrl_switch_v2", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = FamiliarAvatarPreloadClearTypeSettings.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("familiar_avatar_preload_clear_type_settings", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_jx_elder_adapt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jx_feed_avatar_show_live_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("feed_chapter_guide_show_time_delay", 2000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("feed_chapter_guide_show_time_delay", 2000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_net_recover_opt_config", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_net_recover_opt_config", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_net_recover_opt_config", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_net_recover_opt_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "video_scaling_opt_config", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_scaling_opt_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        IAdLokiXBridgeMethodFinderService iAdLokiXBridgeMethodFinderServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLokiXBridgeMethodFinderService.class, false);
        if (serviceFromMap != null) {
            iAdLokiXBridgeMethodFinderServiceLIZIZ = (IAdLokiXBridgeMethodFinderService) serviceFromMap;
        } else {
            iAdLokiXBridgeMethodFinderServiceLIZIZ = AdLokiXBridgeMethodFinderImpl.LIZIZ();
        }
        return iAdLokiXBridgeMethodFinderServiceLIZIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (C21289418Cz) SettingsManager.getInstance().getValueSafely("xrtc_fs_float_window", C21289418Cz.class, FsFloatWindowExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) FluxPreloadView.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (FluxExp.LIZIZ() && ((Boolean) FluxExpTitleTagSwitch.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SplashAdServices.LJ().LJIIIZ("get_splash_manager", true);
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        C18WQ c18wq = C777590UVm.LIZ.LIZ;
        Intrinsics.checkNotNullExpressionValue(c18wq, "getsAdManager(...)");
        SplashAdServices.LJ().LJIIIZ("get_splash_manager", false);
        return c18wq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (FluxExp.LIZIZ() && ((Boolean) FluxExpV1Switch.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (FluxExp.LIZIZ() && ((Boolean) FluxExpV2Switch.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (FluxExp.LIZIZ() && ((Boolean) FluxExpV3Switch.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (FluxExp.LIZIZ() && ((Boolean) FluxExpV4Switch.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flux_exp_title_tag_switch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((C18C2) FluxExpTotalSwitch.LIZJ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C18C2 c18c2 = (C18C2) ABManager.getInstance().getValueSafely(true, "flux_exp_total_switch", 31744, C18C2.class, FluxExpTotalSwitch.LIZIZ);
        if (c18c2 == null) {
            C18C2 c18c22 = FluxExpTotalSwitch.LIZ;
            return FluxExpTotalSwitch.LIZ;
        }
        return c18c2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flux_exp_v1_switch", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flux_exp_v2_switch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flux_exp_v3_switch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flux_exp_v4_switch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flux_preload_view", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "wifi_to_mobile_toast_remove", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "input_stage_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Lazy lazy = AwesomeSplashFirstLaunchExperiment.LIZ;
        return Boolean.valueOf(((Boolean) AwesomeSplashFirstLaunchExperiment.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "anti_burn_bugfix_bottom_right_icon", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "anti_burn_bugfix_init_publish_icon", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "anti_burn_enable_mob_alpha", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "force_popview_use_pizza_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_dialog_force_monitor_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_get_color_by_lancet", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_bubble_clean_mode_optimize_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C21330118Sq c21330118Sq = HomeScrollMonitorConfigExp.LIZ;
        C21330118Sq c21330118Sq2 = (C21330118Sq) aBManager.getValueSafely(true, "home_scroll_monitor_config", 31744, C21330118Sq.class, c21330118Sq);
        if (c21330118Sq2 == null) {
            C21330118Sq c21330118Sq3 = HomeScrollMonitorConfigExp.LIZ;
            return c21330118Sq;
        }
        return c21330118Sq2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "home_scroll_monitor_optimize", 31744, 31));
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bugfix_cold_landing_hot_container_sub_tab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bugfix_top_scrollview_handler_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_mf_dismiss_title_event_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "hp_relaunch_optimize", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Lazy lazy = HpTabPerfOptConfig.LIZ;
        boolean z = true;
        if ((((Number) HpTabPerfOptConfig.LIZ.getValue()).intValue() & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_tab_perf_opt_v1", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_top_tab_frag_load_check", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "opt_force_measure_tab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "scroll_can_scroll_opt_p", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_bottom_tab_right_icon_scale", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "android_homepage_fix_badge_degrade_time_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "android_homepage_fix_empty_badge_mob_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_enable_mob_hp_enter_from_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_hot_switch_c2_preview_close_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_hot_switch_enter_homepage_tab_event_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_switch_account_bottom_2_replace_disable_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_mpf_key_down_callback", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "home_tab_scroll_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tab_show_percent_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_predict_start_loading_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (C21288718Cs) ABManager.getInstance().getValueSafely(true, "hp_fragment_recycle_low_memory_exp", 31744, C21288718Cs.class, HpTabFragmentLowMemoryExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_bubble_dialog_observer_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_badge_tab_invisible_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "message_reach_add_popview_intercept_callback", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "message_reach_after_push_show_bubble", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "message_reach_optimize_bubble_pre_verify", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "inner_reach_add_up_check_same_count", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "dylite_home_page_opt_luckybag", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hts_dc_feed_refactor", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (C19P7) ABManager.getInstance().getValueSafely(true, "hot_search_video_guide_touch_preload_config", 31744, C19P7.class, HotSearchVideoGuideTouchPreloadConfigAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return (C631950Ojm) ABManager.getInstance().getValueSafely(true, "enable_hotspot_cache_dir", 31744, C631950Ojm.class, HotSpotCacheDirAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hot_spot_channel_init_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "hotspot_channel_skylight_first_enter_animation_ab", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hotspot_skylight_container_type", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hotspot_hot_soon_common_bottom_bar", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hotspot_search_ai_tab_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hotspot_search_ai_pull_refresh_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C038M c038m = HotSpotSearchTabPreloadAB.LIZIZ;
        C038M c038m2 = (C038M) aBManager.getValueSafely(true, "hotspot_fusion_multi_tab_preload_config", 31744, C038M.class, c038m);
        if (c038m2 != null) {
            return c038m2;
        }
        return c038m;
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "click_avatar_jump_personal_page", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "detail_drag_exit_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_card_recommend_reason", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "middle_page_feed_default_genre_type", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "middle_page_feed_support_digg", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C1395310mIw c1395310mIw = IMQueueConfigExp.LIZIZ;
        C1395310mIw c1395310mIw2 = (C1395310mIw) aBManager.getValueSafely(true, "im_queue_config_key", 31744, C1395310mIw.class, c1395310mIw);
        if (c1395310mIw2 != null) {
            return c1395310mIw2;
        }
        return c1395310mIw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C21443018p7 c21443018p7 = ImBDUploadConfigSetting.LIZ;
        C21443018p7 c21443018p72 = (C21443018p7) settingsManager.getValueSafely("im_next_generation_upload_config", C21443018p7.class, c21443018p7);
        if (c21443018p72 == null) {
            C21443018p7 c21443018p73 = ImBDUploadConfigSetting.LIZ;
            return c21443018p7;
        }
        return c21443018p72;
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Long.valueOf(((C0AQW) ImPigeonTipSetting.LIZIZ.getValue()).LIZ() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        C21443418pB c21443418pB = ImVideoUploadOptExperiment.LIZ;
        C21443418pB c21443418pB2 = (C21443418pB) aBManager.getValueSafely(true, "im_upload_speed_opt", 31744, C21443418pB.class, c21443418pB);
        if (c21443418pB2 == null) {
            C21443418pB c21443418pB3 = ImVideoUploadOptExperiment.LIZ;
            return c21443418pB;
        }
        return c21443418pB2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(((Boolean) ABIMAudioKitStartTimeOptSetting.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        VideoCompileParamWrapper videoCompileParamWrapper = ImVideoTransParam.LIZ;
        VideoCompileParamWrapper videoCompileParamWrapper2 = (VideoCompileParamWrapper) settingsManager.getValueSafely("im_video_quality_parameter", VideoCompileParamWrapper.class, videoCompileParamWrapper);
        if (videoCompileParamWrapper2 != null) {
            return videoCompileParamWrapper2;
        }
        return videoCompileParamWrapper;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = false;
        if (ABManager.getInstance().getIntValue(false, "hit_vital_message_config", 31744, 0) == 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = false;
        if (ABManager.getInstance().getIntValue(false, "hit_vital_message_config", 31744, 0) != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_new_live_push_avoid_rules", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_url_parse_to_video_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_ab_short_name_break_emoji_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_biz_tracker", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (((Boolean) ImAbNewReportExperiment.LIZ.getValue()).booleanValue() && ImAbNewReportBaseExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_biz_track_v1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (((Boolean) ImAbNewReportV2Experiment.LIZ.getValue()).booleanValue() && ImAbNewReportBaseExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_biz_track_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (((Boolean) ImAbNewReportV3Experiment.LIZ.getValue()).booleanValue() && ImAbNewReportBaseExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_biz_track_v3", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_share_icon_flip_with_incentive_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_thread_set_priority_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "new_live_mode_live_photo_not_enable_remux_video_false", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "new_loop_mode_live_photo_not_enable_remux_video_false", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "SightMemoryLeakFix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_inner_push_refactor_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "visitor_page_remove_publish_button", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jx_bottom_bar_priority_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_post_show_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "juggle_client_ocr_pile_avoid_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "page_select_observe_forever", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "BackgroundClearStorageExperiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jx_dark_mode_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ScenePageContainer.LIZ.getClass();
        if (!Intrinsics.areEqual(ScenePageContainer.LIZJ, "")) {
            return ScenePageContainer.LIZJ;
        }
        return ScenePageContainer.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_feed_plugin_call_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_plugin_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_play_independent_multi_sys_task_config", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_windmill_card_observe_data_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_live_ad_room_provider_evict", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hunter_init_anniex_config", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_bottom_card_show_direct", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_windmill_support_backend", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "use_hunter", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_lv_theater_dynamic", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "KevaCleanAB", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "exit_back_toast_time_adjust", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "home_reject_default_bubble_component_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "main_activity_reconstruction_monitor", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("viewpager_bg_transparent", 1);
        Lazy lazy = ViewPagerBgTransparentSettings.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "comment_enable_preload_microgame", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "alien_card_mini_game_feed_context_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_mix_entry_group_on_panel", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Lazy lazy = MixOneKeyAddOnPanelExperiment.LIZ;
        boolean z = true;
        if (((Number) MixOneKeyAddOnPanelExperiment.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ml_channel_open_aweme_dialog", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_open_aweme_dialog", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "background_play_status_event_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ml_channel_fast_refresh_request", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_video_banner_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "early_prepare_cache_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_mediumvideo_super_resolution", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_mediumvideo_title_display_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jingxuan_push_disable_new_process", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        if (((C18FG) MLChannelCoverCommonOpt.LIZIZ.getValue()).LIZ()) {
            return Bitmap.Config.ARGB_8888;
        }
        return Bitmap.Config.RGB_565;
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ml_channel_new_arch_focus_mode", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jx_feed_live_card_preview_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_enable_fix_music_crash", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_enable_fix_trim_panel_release", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicDependService.class, false);
        if (serviceFromMap != null) {
            return (IMusicDependService) serviceFromMap;
        }
        return MusicDependServiceImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_promotion_tag_is_support_new_page", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "count_down_preview_use_music_player", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mute_cover_show_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mute_cover_show_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "nunki_anchor_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_feed_load_more_bounce_back_optimize", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "homepage_mediumvideo_launch_optimization", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_mediumvideo_launch_optimization", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pad_multi_tab_update_timing_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pad_cast_init_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        int intValue;
        if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
            intValue = 0;
        } else {
            intValue = ABManager.getInstance().getIntValue(true, "pad_multi_screen_scale_opt", 31744, 1);
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_split_button_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_split_visible", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "split_screen_player_view_exclude_live_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pad_fix_flipped_view_pager_recompute", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pad_jx_append_query_params", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C18R4 c18r4 = SeriesFeedAds2BtnDisableIntervalSetting.LIZ;
        C18R4 c18r42 = (C18R4) settingsManager.getValueSafely("series_feed_ads_2btn_disable_interval", C18R4.class, c18r4);
        if (c18r42 != null) {
            return c18r42;
        }
        return c18r4;
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "player_enable_music_volume_balance", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "auto_create_channel", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_series_tab_three_column_user", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_container_frag_commit_fix", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_tab_init_first_data_prepare", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_poi_anchor_large_font_adaptation", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "permission_panel_refactor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (((Number) LandscapeHomepageCoverExperiment.LIZIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_homepage_cover_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_mock_common_clean_currently", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "profile_enter_detail_anim_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (((Number) SmartPostLoadExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "smart_post_load_count_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "format_enable_create_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "others_detail_replace", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "profile_detail_replace", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_inner_play_fail_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_long_video_auto_play_next_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_play_url_http_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_preload_plugin", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_live_portrait_stream_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$816(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_search_ui_panel_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$817(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "send_try_cast_media_opt_3", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$818(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cast_inner_use_recommend_stream", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$819(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_cast_h265_disabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$820(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_cast_use_stream_data", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$821(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_compile_single_video_file", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$822(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_parallel_upload_reduce_produce", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$823(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_ugc_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$824(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "change_ai_lora_to_left_custom_btn", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$829(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(AvOutsideServiceImpl.LIZ().abTestService().abCameraAppWidgetEffectPathEnabled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$831(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_network_interceptor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$832(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_prop_reuse_preload_hint_icon", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$833(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "FixCountdownAccessibility", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$834(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_countdown_music_preview_cant_pause", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$835(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_effect_context_leak", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$836(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "post_page_enable_image_use_new_preview_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$837(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "post_page_enable_note_use_new_preview_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$838(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "post_page_enable_video_use_new_preview_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$839(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "template_followup_inherit_music", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$840(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_sticker_time_edit_crash", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$841(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_publish_hardware_accelerated", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$842(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_effect_traffic_route_out", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$843(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "volume_and_switch_linkage", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$845(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ScanCodeSettings.LIZ;
        return (C21327818Rt) settingsManager.getValueSafely("scan_code_config_v1", C21327818Rt.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$846(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "scan_qrcode_type_change", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$847(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "video_scanner_recycle_memory", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$849(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "replay_init_timing", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$850(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_miniapp_live_message_manager", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$851(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_pangolin_ad_sdk", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$853(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_feed_search_component_font_mode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$854(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_hubble_change_slide_right_action", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$857(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (((Number) SearchBarVisibilityOpt.LIZJ.getValue()).intValue() != 1 && !SearchBarVisibilityOpt.LIZIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$858(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (((Number) SearchBarVisibilityOpt.LIZJ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$859(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_bar_visibility_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$860(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_bottom_bar_show_switch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$861(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_bottom_bar_show_switch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$862(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Gson gson = GsonUtil.getGson();
        Lazy lazy = SearchSynthesisDarkModeSettings.LIZ;
        return (C21286418Bv) GsonProtectorUtils.fromJson(gson, "{\n    \"inject_script\" : \"(function(){var scriptId='darkreader-script-inject';function loadDarkReader(){if(document.querySelector('#'+scriptId)){return}var script=document.createElement('script');script.src='https://unpkg.byted-static.com/byted/darkreader/0.4.2-alpha.0/dist/webview_inject.min.js';script.id=scriptId;if(document.head.firstChild){document.head.insertBefore(script,document.head.firstChild);return}document.head.appendChild(script)}if(!document.head){var headObserver=new MutationObserver(function(){if(document.head){headObserver.disconnect();loadDarkReader()}});headObserver.observe(document,{childList:true,subtree:true});return}loadDarkReader();})();\",\n    \"disable_script\" : \"try{console.info('dark mode:disable');typeof DarkReader!=='undefined'&&DarkReader.disable()}catch(error){console.log('bytedance://tt_dark_mode?event_name=1&error='+encodeURIComponent(error.message))}\",\n    \"enable_script\" : \"try{console.info('dark mode:enable');typeof DarkReader!=='undefined'&&DarkReader.enable()}catch(error){console.log('bytedance://tt_dark_mode?event_name=1&error='+encodeURIComponent(error.message))}\"\n}", C21286418Bv.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$863(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_note_multiplexing_chapter_tag", 31744, 0);
        Lazy lazy = VideoNoteMultiplexingChapterTagExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$864(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "first_refresh_search_bugfix", 31744, 1);
        Lazy lazy = FirstRefreshSearchBugfixExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$865(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_click_more_bugfix", 31744, 0);
        Lazy lazy = SearchClickMoreBugfixExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$866(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "should_check_search_param_when_refresh", 31744, 1);
        Lazy lazy = ShouldCheckSearchParamWhenRefreshExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$867(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_abstract_dialog_init_config_exp", 31744, 1);
        Lazy lazy = SearchAbstractDialogInitConfigExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$869(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_library_entrance_homepage_os", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (Intrinsics.areEqual("1128", C18WZ.LIZ().LIZIZ()) && SplashAdRealtimeConfigManager.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$870(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_enable_camera_support_cancel_anchor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$871(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ep_effect_icon_download_url_not_join_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$872(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cahce_clean_ignore_pitaya", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$873(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "platform_diskmanager_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$874(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "publish_privacy_params_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$875(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = PublishPrivacyParamsOptShootWayBlackList.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("publish_privacy_params_opt_shoot_way_blacklist", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$877(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        if (CameraAppWidgetEffectPathEnabled.LIZ()) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            EffectPathCameraWidgetGuideFrequencySettings effectPathCameraWidgetGuideFrequencySettings = CameraAppWidgetEffectPathGuideFrequency.LIZ;
            EffectPathCameraWidgetGuideFrequencySettings effectPathCameraWidgetGuideFrequencySettings2 = (EffectPathCameraWidgetGuideFrequencySettings) settingsManager.getValueSafely("camera_app_widget_effect_path_guide_frequency", EffectPathCameraWidgetGuideFrequencySettings.class, effectPathCameraWidgetGuideFrequencySettings);
            if (effectPathCameraWidgetGuideFrequencySettings2 != null) {
                return effectPathCameraWidgetGuideFrequencySettings2;
            }
            return effectPathCameraWidgetGuideFrequencySettings;
        }
        return CameraAppWidgetEffectPathGuideFrequency.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$881(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_top_shadow_disable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$882(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "delete_aweme_pc_guide_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$886(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_sidebar_fold_screen_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$887(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        SingleCreationAB.Config config = SingleCreationAB.LIZ;
        SingleCreationAB.Config config2 = (SingleCreationAB.Config) aBManager.getValueSafely(true, "tool_single_creation", 31744, SingleCreationAB.Config.class, config);
        if (config2 == null) {
            SingleCreationAB.Config config3 = SingleCreationAB.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$888(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ABManager aBManager = ABManager.getInstance();
        SingleCreationActivityMethods.Config config = SingleCreationActivityMethods.LIZ;
        SingleCreationActivityMethods.Config config2 = (SingleCreationActivityMethods.Config) aBManager.getValueSafely(true, "tool_single_creation_activity_methods", 31744, SingleCreationActivityMethods.Config.class, config);
        if (config2 == null) {
            SingleCreationActivityMethods.Config config3 = SingleCreationActivityMethods.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$889(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_single_creation_enable_log", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$890(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_single_creation_fix_leak", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$891(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_single_creation_fix_navigation_bar", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$892(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_single_creation_fix_reshoot_effect", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$893(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_single_creation_fix_surface_view", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$894(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_single_creation_modification_exception", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$895(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "delete_last_frag_sync", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$896(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_edit_bg_color", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$897(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_editor_delegate", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$898(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_sc_crash", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$899(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_no_clone_bundle", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        PluginAutoCleanConfig pluginAutoCleanConfig = (PluginAutoCleanConfig) ABManager.getInstance().getValueSafely(true, "plugin_auto_clean_exp", 31744, PluginAutoCleanConfig.class, PluginAutoCleanExp.LIZIZ);
        if (pluginAutoCleanConfig == null) {
            return new PluginAutoCleanConfig();
        }
        return pluginAutoCleanConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$900(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_opt_bind_component", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$901(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_sc_advance_page_crash", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$902(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_surface_destroy_thread", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$903(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_opt_ve_log", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$904(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_single_creation_opt_record", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$906(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_red_packet_permanent_pandent", 31744, 0) == 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$907(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_red_packet_permanent_pandent", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$908(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_feed_pendant_crash_drill", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$909(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_pendant_crash_drill", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$910(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "collapse_when_close", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$911(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "collapse_when_close", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$912(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_activity_sync", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$913(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_activity_sync", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$914(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fix_lottie_only_once_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$915(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_lottie_only_once_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$916(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "new_story_consume_interaction_style_is_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (Intrinsics.areEqual("1128", C18WZ.LIZ().LIZIZ()) && SplashAdRealtimeConfigManager.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$920(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
        if (iAVInitialIzerConfigProviderService != null) {
            return iAVInitialIzerConfigProviderService.getBehaviorReporter();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$921(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "splash_bg_in_huawei_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$923(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "trigger_card_preload_after_on_update_data", 31744, 0);
        Lazy lazy = TriggerCardPreloadAfterOnUpdateData.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (Intrinsics.areEqual("1128", C18WZ.LIZ().LIZIZ()) && SplashAdRealtimeConfigManager.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        int rotation;
        WindowManager windowManager;
        Display defaultDisplay;
        Object systemService = C18WZ.LJII.getSystemService("window");
        if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            rotation = defaultDisplay.getRotation();
        } else {
            rotation = 0;
        }
        return Integer.valueOf(rotation);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Lazy lazy = C2ChunkRequestExp.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        int iLIZ;
        if (C2PreviewEntrySettingStyleExp.LIZ()) {
            AhaUtil.Companion.getClass();
            iLIZ = C1865690yXc.LIZ(44.0f);
        } else {
            AhaUtil.Companion.getClass();
            iLIZ = C1865690yXc.LIZ(48.0f);
        }
        return Integer.valueOf(iLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.AFLambdaS342S0000000_44 r3) {
        /*
            X.18n1 r0 = X.C21428418ml.LIZLLL
            r3 = 0
            if (r0 == 0) goto L3d
            X.0zwg r0 = r0.LIZ()
            if (r0 == 0) goto L3d
            java.lang.Boolean r0 = r0.LIZIZ()
        Lf:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L3b
            X.14OJ r0 = X.C21428418ml.LJI
            if (r0 == 0) goto L2f
            java.util.Map r1 = r0.LIZIZ()
            if (r1 == 0) goto L2f
            java.lang.String r0 = "is_debug"
            java.lang.Object r0 = r1.get(r0)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L2f
            java.lang.Object r3 = r0.invoke()
        L2f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r0 != 0) goto L3b
            r0 = 0
        L36:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L3b:
            r0 = 1
            goto L36
        L3d:
            r0 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS342S0000000_44.invoke$25(kotlin.jvm.internal.AFLambdaS342S0000000_44):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C2RecTopTabRefreshGuideConfig c2RecTopTabRefreshGuideConfig = C2FeedRefreshTopGuideConfigExp.LIZ;
            C2RecTopTabRefreshGuideConfig c2RecTopTabRefreshGuideConfig2 = (C2RecTopTabRefreshGuideConfig) aBManager.getValueSafely(true, "feed_refresh_top_guide_config", 31744, C2RecTopTabRefreshGuideConfig.class, c2RecTopTabRefreshGuideConfig);
            if (c2RecTopTabRefreshGuideConfig2 != null) {
                return c2RecTopTabRefreshGuideConfig2;
            }
            return c2RecTopTabRefreshGuideConfig;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2r.ex.C2FeedRefreshTopGuideConfigExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return C2FeedRefreshTopGuideConfigExp.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C2RecReturnFeedBottomGuideConfig c2RecReturnFeedBottomGuideConfig = C2ReturnFeedBottomGuideConfigExp.LIZ;
            C2RecReturnFeedBottomGuideConfig c2RecReturnFeedBottomGuideConfig2 = (C2RecReturnFeedBottomGuideConfig) aBManager.getValueSafely(true, "c2_return_feed_bottom_guide_config", 31744, C2RecReturnFeedBottomGuideConfig.class, c2RecReturnFeedBottomGuideConfig);
            if (c2RecReturnFeedBottomGuideConfig2 != null) {
                return c2RecReturnFeedBottomGuideConfig2;
            }
            return c2RecReturnFeedBottomGuideConfig;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2r.ex.C2ReturnFeedBottomGuideConfigExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return C2ReturnFeedBottomGuideConfigExp.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new EventType[]{C18CG.LIZLLL, new EventType<MotionEvent>() { // from class: X.18CD
        }, C18CH.LIZLLL, C18CJ.LIZLLL, new EventType<Map<String, ? extends Object>>() { // from class: X.18CB
        }, C18CI.LIZLLL, C18CF.LIZLLL, C18CK.LIZLLL, C18CC.LIZLLL});
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        HashMap map = new HashMap();
        Iterator<T> it = EventType.LIZIZ.getValue().iterator();
        while (it.hasNext()) {
            EventType eventType = (EventType) it.next();
            map.put(eventType.LIZ, eventType);
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
        concurrentHashSet.add(AFLambdaS497S0000000_44.get$arr$(0));
        concurrentHashSet.add(AFLambdaS497S0000000_44.get$arr$(1));
        concurrentHashSet.add(AFLambdaS497S0000000_44.get$arr$(2));
        return concurrentHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return MapsKt__MapsKt.linkedMapOf(TuplesKt.to(CommonFeedComponentEnum.FeedUIControlCenter, AFLambdaS403S0000000_44.get$arr$(113)), TuplesKt.to(CommonFeedComponentEnum.AdFpsTracerComponent, AFLambdaS403S0000000_44.get$arr$(114)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C19B3 c19b3 = ComponentShowSecondsAB.LIZ;
            C19B3 c19b32 = (C19B3) aBManager.getValueSafely(true, "comp_show_seconds_model", 31744, C19B3.class, c19b3);
            if (c19b32 == null) {
                C19B3 c19b33 = ComponentShowSecondsAB.LIZ;
                return c19b3;
            }
            return c19b32;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.ab.ComponentShowSecondsAB$componentShowSecondsConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C19B3 c19b34 = ComponentShowSecondsAB.LIZ;
            return ComponentShowSecondsAB.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C18XB c18xb = AwemeSplashRealtimeModel.Companion;
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        c18xb.getClass();
        return new AwemeSplashRealtimeModel(repo.getInt("key_enable", 0), repo.getInt("key_aweme_frame_delay", 0), repo.getInt("key_use_get_request", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Keva kevaLIZIZ = RealtimeSplashRequestPreloadOpt.LIZIZ();
        C21333218Tv c21333218Tv = RealtimeSplashRequestPreloadOpt.LIZ;
        return new C21333218Tv(kevaLIZIZ.getInt("key_realtime_request_aweme_preload_type", c21333218Tv.LIZIZ()), RealtimeSplashRequestPreloadOpt.LIZIZ().getInt("key_realtime_request_env_preload_type", c21333218Tv.LIZLLL()), RealtimeSplashRequestPreloadOpt.LIZIZ().getInt("key_realtime_request_before_preload_count", c21333218Tv.LIZJ()), RealtimeSplashRequestPreloadOpt.LIZIZ().getInt("key_realtime_request_after_preload_count", c21333218Tv.LIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        if (!((Boolean) FeedBarRelatedSearchExp.LJIIIZ.getValue()).booleanValue() && !((Boolean) FeedBarRelatedSearchExp.LJIIJ.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Lazy lazy = ChapterAiRecommendExperimentV2.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "optimize_chapter_panel_height", 31744, 0) != 1 || !((Boolean) ChapterAiRecommendExperimentV2.LIZJ.getValue()).booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C18FH c18fh = FansRecommendVisibilityGuideSettings.LIZ;
            C18FH c18fh2 = (C18FH) settingsManager.getValueSafely("fans_recommend_visibility_guide_config", C18FH.class, c18fh);
            if (c18fh2 != null) {
                return c18fh2;
            }
            return c18fh;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.rec2.ex.FansRecommendVisibilityGuideSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return FansRecommendVisibilityGuideSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        boolean z2 = true;
        if (((C18C2) FluxExpTotalSwitch.LIZJ.getValue()).LIZ() && Build.VERSION.SDK_INT == 24) {
            z = true;
        } else {
            z = false;
        }
        if (!((Boolean) FluxExpTotalSwitch.LIZLLL.getValue()).booleanValue() || z) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        RedPacketCommonConfig redPacketCommonConfig;
        try {
            redPacketCommonConfig = (RedPacketCommonConfig) SettingsManager.getInstance().getValueSafely("im_red_packet_common_config", RedPacketCommonConfig.class, IMRedPacketCommonConfig.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.set1.IMRedPacketCommonConfig$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            redPacketCommonConfig = IMRedPacketCommonConfig.LIZIZ;
        }
        if (redPacketCommonConfig == null) {
            return IMRedPacketCommonConfig.LIZIZ;
        }
        return redPacketCommonConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C1259950imc c1259950imc = C997103oM.LIZ;
        long j = c1259950imc.LJIIIIZZ;
        C18U7 c18u7 = NormalSplashAdBootMonitor.LIZ;
        c18u7.LIZ(j, "splash_pre_init_duration");
        c18u7.LIZJ(System.currentTimeMillis(), "splash_pre_init_duration");
        c18u7.LIZ(SystemClock.uptimeMillis(), "splash_init_duration");
        long j2 = c1259950imc.LJIIIIZZ;
        C18U7 c18u72 = OriginSplashBootMonitor.LIZ;
        c18u72.LIZ(j2, "splash_pre_init_duration");
        c18u72.LIZJ(System.currentTimeMillis(), "splash_pre_init_duration");
        c18u72.LIZ(SystemClock.uptimeMillis(), "splash_init_duration");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Lazy lazy = HotsoonC2ReplaceExp.LIZ;
        if (!((Boolean) HotsoonC2ReplaceExp.LIZLLL.getValue()).booleanValue() && !((Boolean) HotsoonC2ReplaceExp.LJ.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        C0AQW c0aqw;
        try {
            c0aqw = (C0AQW) SettingsManager.getInstance().getValue("im_pigeon_tip_setting", C0AQW.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ImPigeonTipSetting$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C0AQW c0aqw2 = ImPigeonTipSetting.LIZ;
            c0aqw = ImPigeonTipSetting.LIZ;
        }
        if (c0aqw == null) {
            C0AQW c0aqw3 = ImPigeonTipSetting.LIZ;
            return ImPigeonTipSetting.LIZ;
        }
        return c0aqw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            SetIdInfo[] setIdInfoArr = (SetIdInfo[]) SettingsManager.getInstance().getValueSafely("inner_push_exit_range_mapping_v3", SetIdInfo[].class, InnerPushSetIdSettings.DEFAULT);
            if (setIdInfoArr == null) {
                return InnerPushSetIdSettings.INSTANCE.getDEFAULT();
            }
            return setIdInfoArr;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ab.InnerPushSetIdSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return InnerPushSetIdSettings.INSTANCE.getDEFAULT();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            InnerPushExitInfo[] innerPushExitInfoArr = (InnerPushExitInfo[]) ABManager.getInstance().getValueSafely(true, "inner_push_exp_exit_rules", 31744, InnerPushExitInfo[].class, InnerPushSetRuleExperiment.DEFAULT);
            if (innerPushExitInfoArr == null) {
                return InnerPushSetRuleExperiment.INSTANCE.getDEFAULT();
            }
            return innerPushExitInfoArr;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ab.InnerPushSetRuleExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return InnerPushSetRuleExperiment.INSTANCE.getDEFAULT();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            InnerPushExitInfo[] innerPushExitInfoArr = (InnerPushExitInfo[]) SettingsManager.getInstance().getValueSafely("inner_push_result_exit_rules_v3", InnerPushExitInfo[].class, InnerPushSetRuleSettings.DEFAULT);
            if (innerPushExitInfoArr == null) {
                return InnerPushSetRuleSettings.INSTANCE.getDEFAULT();
            }
            return innerPushExitInfoArr;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ab.InnerPushSetRuleSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return InnerPushSetRuleSettings.INSTANCE.getDEFAULT();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ScenePageContainerSettingsV2 scenePageContainerSettingsV2 = ScenePageContainerSettingsV2.LIZ;
        JsonObject jsonObject = (JsonObject) settingsManager.getValueSafely("scene_page_container_v2", JsonObject.class, null);
        if (jsonObject == null) {
            ScenePageContainerSettingsV2.LIZ.getClass();
            return (JsonObject) Json.INSTANCE.fromJson("{\n  \"scene_config\": {\n    \"/life/rank/lynx/poi_lynx_heart_restaurant_rank/home/template.js\": {\n      \"default\":\"shopping\"\n    },\n    \"/marketing/redirect\": {\n      \"default\":\"shopping\"\n    },\n    \"/life/creator/showcase/\": {\n      \"default\":\"shopping\"\n    },\n    \"/life/trade/fe/poi_lynx_trade_pay_bill_create/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"ulike_lynx_share\": {\n      \"default\": \"publish\"\n    },\n    \"lynx_shoot_position\": {\n      \"default\": \"publish\"\n    },\n    \"/magic/eco/runtime/release/67bdb4554210c506e2a588ef\": {\n      \"default\": \"shopping\"\n    },\n    \"life_nearby_partner\": {\n      \"default\": \"shopping\"\n    },\n    \"/wow_h5/index.html\": {\n      \"default\": \"shopping\"\n    },\n    \"/life/ugc/poi/life_ugc_check_in/result_page/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/life/rank/lynx/life_rank_channel/home/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/homed_douyin_consumer_services/subsidy_venue/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"com.bytedance.locallife.page.poi.LifePoiActivity\": {\n      \"default\": \"shopping\"\n    },\n    \"/homed_douyin_consumer_services/spu_detail_page/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/homed_douyin_consumer_services/applicable_merchant_list_popup/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/life_rank_inspector_rank/home/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"fangchan_xfl_community\": {\n      \"default\": \"shopping\"\n    },\n    \"/falcon/douyin_falcon/dou_plus/target_delivery/\": {\n      \"default\": \"main\"\n    },\n    \"/life/ugc/lynx/life_ugc_foot_print_surrounding/address_select/template.js\": {\n      \"default\": \"publish\"\n    },\n    \"/lifeservice/goodsdetail/movie/ls_comprehensive_movie_components/movie_book_detail/template.js\": {\n      \"default\": \"main\"\n    },\n    \"/magic/eco/runtime/release/67174926fa76100812082b93\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/6717568d8ad22c48da201092\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/67175d8c41997205933c9429\": {\n      \"default\": \"shopping\"\n    },\n    \"/poi/lynx/poi_lynx_life_mall_travel/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/671716fe74f5c44dbaabb202\": {\n      \"default\": \"shopping\"\n    },\n    \"/poi_feedback/take-photos\": {\n      \"default\": \"main\"\n    },\n    \"/poi_feedback/take-photos-map-model\": {\n      \"default\": \"main\"\n    },\n    \"/poi_feedback/take-photos-search\": {\n      \"default\": \"main\"\n    },\n    \"/poi_feedback/find-poi-by-clue\": {\n      \"default\": \"main\"\n    },\n    \"/poi_feedback/add-poi-by-user\": {\n      \"default\": \"main\"\n    },\n    \"/poi_feedback/task-poi-name-search\": {\n      \"default\": \"main\"\n    },\n    \"/poi_feedback/crowd-sourcing/add-supply-phone\": {\n      \"default\": \"main\"\n    },\n    \"/magic/eco/runtime/release/671a14a7a40d8b06131f533a\": {\n      \"default\": \"shopping\"\n    },\n    \"/poi/lynx/life_mc_lynx_free_samples/home/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/67064739d99647059dd105a2\": {\n      \"default\": \"shopping\"\n    },\n    \"/webcast/mono/h5/community_end_live_douyin/pages/end_live_v3/index.html\": {\n      \"default\": \"publish\"\n    },\n    \"/magic/eco/runtime/release/6715b1ceefada15dc6a777f2\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/62ea2160395249035fcb6fc6\": {\n      \"default\": \"main\"\n    },\n    \"/life/canal/lynx/canal_hotel_mall/pages/index/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/671d24b59e29bf6cee60f52a\": {\n      \"default\": \"shopping\"\n    },\n    \"/homed_douyin_consumer_services/activity/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/671772a3d220c00575ab4557\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/66e293aeaaf5eda78d9fd09a\": {\n      \"default\": \"shopping\"\n    },\n    \"/ecommerce_address_instant_aweme/address_instant/poi_map/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/falcon/douyin_falcon/dou_plus/amateur_delivery_v2\": {\n      \"default\": \"main\"\n    },\n    \"/ecommerce_address_instant_aweme/address_instant/list_new/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/66ac535588ff26060c3ab2f3\": {\n      \"default\": \"shopping\"\n    },\n    \"/annie/magic/activity/runner_club_douyin/pages/detail/template.js\": {\n      \"default\": \"main\"\n    },\n    \"/webcast/end_live_ssr/end_live_ssr.html\": {\n      \"default\": \"publish\"\n    },\n    \"/magic/eco/runtime/release/66b9ce0f5e647605e3d46ae4\": {\n      \"default\": \"shopping\"\n    },\n    \"/goofy/groupon/merchant/merchant_access/poi_detail\": {\n      \"default\": \"main\"\n    },\n    \"/wikiid/\": {\n      \"default\": \"main\"\n    },\n    \"/life_house/creator/resource/life_house_creator_lynx/community_search/template.js\": {\n      \"default\": \"main\"\n    },\n    \"/search/fe_lynx_main_search_transfer_v2/search_transfer_poi/template.js\": {\n      \"default\": \"main\"\n    },\n    \"/life/canal/lynx/canal_delicacy_mall/pages/index/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/life/canal/lynx/canal_food_next_mall/pages/index/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/goofy/groupon/merchant/merchant_access/claim\": {\n      \"default\": \"main\"\n    },\n    \"/fe-ecom-pro/product\": {\n      \"default\": \"shopping\"\n    },\n    \"/poi/lynx/poi_rlynx_poi_map/select_poi_list_popup/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/668b5fef287c9208c7868b82\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/6686a746ea456905e69b21e5\": {\n      \"default\": \"shopping\"\n    },\n    \"/motor/feoffline/ecom/oil-home.html\": {\n      \"default\": \"shopping\"\n    },\n    \"life_marketing_lynx_group_buy/guest_buy_page/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/h5/growth/settle-h5\": {\n      \"default\": \"main\"\n    },\n    \"/fe/pet-hospital\": {\n      \"default\": \"shopping\"\n    },\n    \"/h5/growth/newSettle\": {\n      \"default\": \"shopping\"\n    },\n    \"/poi/lynx/poi_rlynx_poi_map/suitable_poi_map/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/poi/lynx/poi_rlynx_poi_map/navigation_poi_map/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/life/mc/lynx/life_mc_lynx_middle_landing_page/home/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/canal_food_mall/pages/index/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/life/canal/lynx/canal_travel_mall/pages/index/template.js\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/66599193b89ebb05e3a3eec6\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/6666c5face41f1059401234d\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/666966d7977d450571b7c6dc\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/66753204f4e7ba056d3489cf\": {\n      \"default\": \"shopping\"\n    },\n    \"/magic/eco/runtime/release/6672c0e7c67a3e06c3fc528e\": {\n      \"default\": \"shopping\"\n    },\n    \"obj/byte-gurd-source-gr/webcast/mono/h5/community_end_live_douyin/pages/end_live_v3/index.html\": {\n      \"default\": \"publish\"\n    },\n    \"poi_lynx_trade_confirm_order_delivery\": {\n      \"default\": \"shopping\"\n    },\n    \"poi_rlynx_order_center\": {\n      \"default\": \"shopping\"\n    },\n    \"groupon_lynx_confirm_order_page\": {\n      \"default\": \"shopping\"\n    },\n    \"ls_comprehensive\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\"\n    },\n    \"canal_food_mall\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\"\n    },\n    \"canal_travel_mall\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\"\n    },\n    \"canal_comprehensive_mall\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\"\n    },\n    \"mono/lynx/wallet_index_douyin\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity\": \"shopping\",\n      \"com.bytedance.android.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity\": \"shopping\"\n    },\n    \"fe_app_lynx\": {\n      \"com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJLiveDummyActivity\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"poi_lynx\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"poi_detail\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"life_mc_web\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"poi_rlynx\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"groupon_lynx\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"life_mc_lynx\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"lf-normal-gr\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"city_groupon\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"https: //fxg.jinritemai.com/\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"magic/eco/\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"product_poi\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"poi_feedback\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"poi_mwa\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\",\n      \"com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.poi.anchor.poi.publish.lynx.SelectPoiActivity.publish\": \"publish\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.publish\": \"publish\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.wallet.ui.WalletActivity\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity.shopping\": \"shopping\"\n    },\n    \"poi/feedback/resource/feedback_mono/\": {\n      \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\": \"main\"\n    },\n    \"poi_rlynx_poi_map\": {\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity\": \"main\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity\": \"main\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity\": \"main\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity\": \"main\",\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"main\"\n    },\n    \"poi_lynx_cps\": {\n      \"com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.poi.anchor.poi.publish.lynx.SelectPoiActivity.publish\": \"publish\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.publish\": \"publish\"\n    },\n    \"life_creator_lynx\": {\n      \"com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.poi.anchor.poi.publish.lynx.SelectPoiActivity.publish\": \"publish\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.publish\": \"publish\"\n    },\n    \"falcon/poi_mwa/spu_detail_list/\": {\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"main\"\n    },\n    \"falcon/poi_mwa/suitable_poi_list/\": {\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"main\"\n    },\n    \"douyin_mp_publish_lynx_store_promotion\": {\n      \"default\": \"publish\"\n    },\n    \"ecommerce_address_aweme\": {\n      \"default\": \"shopping\"\n    },\n    \"ecommerce_instant\": {\n      \"default\": \"shopping\"\n    },\n    \"poi_lync\": {\n      \"default\": \"shopping\"\n    },\n    \"ecommerce_instant_channel_aweme\": {\n      \"default\": \"shopping\"\n    },\n    \"ecommerce_order_detail_aweme\": {\n      \"default\": \"shopping\"\n    },\n    \"ecommerce_orders_douyin\": {\n      \"default\": \"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.container.c2.c2_impl.GroupBuyPageActivity\": {\n      \"default\": \"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.container.common.page.pagegroupbuy.GroupBuyPageActivity\": {\n      \"default\": \"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.live.LiveDummyActivity\": {\n      \"com.ss.android.ecomcs.im.plugin.impl.chat.EccsChatRoomActivity.shopping\": \"shopping\",\n      \"com.ss.android.ecomcs.im.plugin.impl.messagelist.EccsMessageListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity.shopping\": \"shopping\"\n    },\n    \"com.ss.android.ecomcs.im.plugin.impl.chat.EccsChatRoomActivity\": {\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ecomcs.im.plugin.impl.chat.EccsChatRoomActivity.shopping\": \"shopping\",\n      \"com.ss.android.ecomcs.im.plugin.impl.messagelist.EccsMessageListActivity\": \"shopping\",\n      \"com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity.shopping\": \"shopping\"\n    },\n    \"com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity\": {\n      \"com.ss.android.ugc.aweme.main.MainActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ecomcs.im.plugin.impl.chat.EccsChatRoomActivity.shopping\": \"shopping\",\n      \"com.ss.android.ecomcs.im.plugin.impl.messagelist.EccsMessageListActivity\": \"shopping\",\n      \"com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.poi.anchor.poi.publish.lynx.SelectPoiActivity\": {\n      \"com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity\": \"publish\",\n      \"com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity\": \"publish\"\n    },\n    \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity\": {\n      \"com.ss.android.ugc.aweme.search.activity.SearchResultActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment\": \"shopping\",\n      \"com.bytedance.android.anniex.container.ui.AnnieXFragment.shopping\": \"shopping\",\n      \"com.bytedance.android.anniex.container.AnnieXHostActivity.shopping\": \"shopping\"\n    },\n    \"com.bytedance.android.anniex.container.AnnieXHostActivity\": {\n      \"com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment\":\"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity\": {\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity\": {\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity\": {\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity\": {\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity\": {\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\"\n    },\n    \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity\": {\n      \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\": \"shopping\",\n      \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\": \"shopping\",\n      \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\": \"shopping\",\n      \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\": \"shopping\",\n      \"com.ss.android.ugc.aweme.detail.ui.DetailActivity\": \"shopping\",\n      \"com.bytedance.locallife.page.poi.LifePoiActivity.shopping\": \"shopping\"\n    }\n  },\n  \"fragment_list\": [\n    \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\",\n    \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\",\n    \"com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordFragment\",\n    \"com.bytedance.ies.ugc.aweme.dito.core.DitoCommonDialogFragment\",\n    \"com.ss.android.ugc.aweme.local_test.impl.permission_keeper.fragment.PermissionKeeperFragmentA\",\n    \"com.ss.android.ugc.aweme.local_test.impl.permission_keeper.fragment.PermissionKeeperFragmentB\",\n    \"com.ss.android.ugc.aweme.local_test.impl.permission_keeper.fragment.PermissionKeeperFragmentC\",\n    \"com.ss.android.ugc.aweme.local_test.impl.permission_keeper.fragment.PermissionKeeperFragmentD\",\n    \"com.ss.android.ugc.aweme.local_test.impl.permission_keeper.fragment.PermissionKeeperFragmentE\",\n    \"com.ss.android.ugc.aweme.local_test.impl.permission_keeper.fragment.PermissionKeeperFragmentF\",\n    \"com.bytedance.android.anniex.lite.AnnieXLiteFragment\",\n    \"com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment\",\n    \"com.bytedance.android.anniex.container.ui.AnnieXFragment\"\n  ],\n  \"ignore_page_name_list\": [\n    \"com.bytedance.timon.permission_keeper.activity.RequestPermissionActivity\",\n    \"com.ss.android.ugc.aweme.location.permission.guide.FloatGuideInSettingActivity\",\n    \"com.ss.android.ugc.aweme.setting.ui.TimonScenePermissionManageActivity\"\n  ],\n  \"url_position_list\": {\n    \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity\": [\n      \"url\",\n      \"surl\",\n      \"DATA\"\n    ],\n    \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity\": [\n      \"url\",\n      \"surl\",\n      \"DATA\"\n    ],\n    \"com.ss.android.ugc.aweme.live.LiveDummyActivity\": [\n      \"origin_scheme\",\n      \"url\"\n    ]\n  },\n  \"page_scenes\": {\n      \"scene_main\": [\n        \"com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment\",\n        \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity:scene_main\",\n        \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity:scene_main\",\n        \"com.ss.android.ugc.aweme.live.LiveDummyActivity:scene_main\",\n        \"com.ss.android.ugc.aweme.main.MainActivity\"\n      ],\n      \"scene_publish\": [\n        \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.publish\",\n        \"com.ss.android.ugc.aweme.live.LiveBroadcastActivity\",\n        \"com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity\",\n        \"com.ss.android.ugc.gamora.editor.text.TextEditingActivity\",\n        \"com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity\",\n        \"com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity\",\n        \"com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity\",\n        \"com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity\",\n        \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.publish\",\n        \"com.ss.android.ugc.aweme.poi.anchor.poi.publish.lynx.SelectPoiActivity.publish\",\n        \"com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordFragment\"\n      ],\n      \"scene_shopping\": [\n        \"com.bytedance.android.anniex.container.AnnieXHostActivity.shopping\",\n        \"com.bytedance.locallife.page.poi.LifePoiActivity.shopping\",\n        \"com.bytedance.android.anniex.container.ui.AnnieXFragment.shopping\",\n        \"com.bytedance.android.anniex.lite.AnnieXLiteFragment.shopping\",\n        \"com.ss.android.ugc.aweme.live.LivePlayActivityV2.shopping\",\n        \"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity.shopping\",\n        \"com.ss.android.ugc.aweme.live.LivePlayActivity.shopping\",\n        \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\",\n        \"com.ss.android.ugc.aweme.fullscreen.ui.NearbyBottomDialogFragment\",\n        \"com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment\",\n        \"com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment\",\n        \"com.bytedance.android.live.browser.webview.fragment.LiveAnnieFragment\",\n        \"com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity\",\n        \"com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity.shopping\",\n        \"com.ss.android.ugc.aweme.live.LiveDummyHybridTransparentActivity\",\n        \"com.bytedance.android.shopping.store.tabkit.container.TabKitActivity\",\n        \"com.ss.android.ugc.aweme.newdetail.DitoPoiDetailActivity.shopping\",\n        \"com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxActivity.shopping\",\n        \"com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.shopping\",\n        \"com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity.shopping\",\n        \"com.bytedance.android.shopping.buynow.container.BuyNowFullscreenActivity\",\n        \"com.ss.android.ugc.aweme.dito.container.ui.DitoContainerActivity.shopping\",\n        \"com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity.shopping\",\n        \"com.bytedance.android.shopping.orderlist.list.container.OrderListActivity\",\n        \"com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.shopping\",\n        \"com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment\",\n        \"com.ss.android.ecomcs.im.plugin.impl.chat.EccsChatRoomActivity.shopping\",\n        \"com.ss.android.ecomcs.im.plugin.impl.messagelist.EccsMessageListActivity\",\n        \"com.ss.android.ugc.aweme.live.LiveDummyActivity.shopping\",\n        \"com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity.shopping\"\n      ]\n  },\n  \"interested_jsb\": [\n    \"x.getLocation\",\n    \"poi_location_service\",\n    \"md.getLocation\",\n    \"luckycatStartLocation\",\n    \"openPlatform.getLocation\",\n    \"getCurrentLocation\",\n    \"getCurrentGCJLocation\",\n    \"getLocation\",\n    \"x.checkPermissionV2\",\n    \"x.requestPermission\",\n    \"checkLocationEnable\",\n    \"x.getLocation\",\n    \"requirePermission\",\n    \"coverLocationPermissionScene\",\n    \"checkPermission\",\n    \"requestPermission\",\n    \"checkLocationEnable\"\n  ],\n  \"jsb_scenes\": {\n    \"scene_main\": [],\n    \"scene_publish\": [],\n    \"scene_shopping\": []\n  },\n  \"ignore_activity_fragment\": [\n    \"com.bytedance.ies.ezresult.EzResultFragment\",\n    \"com.bytedance.timon.permission_keeper.activity.RequestPermissionActivity\"\n  ]\n}", JsonObject.class);
        }
        return jsonObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C18FG c18fg = MLChannelCoverCommonOpt.LIZ;
            C18FG c18fg2 = (C18FG) aBManager.getValueSafely(true, "ml_channel_cover_common_opt", 31744, C18FG.class, c18fg);
            if (c18fg2 == null) {
                C18FG c18fg3 = MLChannelCoverCommonOpt.LIZ;
                return c18fg;
            }
            return c18fg2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.ab.MLChannelCoverCommonOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C18FG c18fg4 = MLChannelCoverCommonOpt.LIZ;
            return MLChannelCoverCommonOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "large_screen_black_list_exp", 31744, false);
        C109X.LIZ("LargeScreenBlackListExperiment", "value=" + booleanValue);
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "large_screen_white_list_exp", 31744, false);
        C109X.LIZ("LargeScreenWhiteListExperiment", "value=" + booleanValue);
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        String strLIZ;
        ABManager aBManager = ABManager.getInstance();
        C18BY c18by = EntBillContainerOpt.LIZ;
        C18BY c18by2 = (C18BY) aBManager.getValueSafely(true, "ent_bill_playlet_fmp_opt", 31744, C18BY.class, c18by);
        if (c18by2 == null || (strLIZ = c18by2.LIZ()) == null) {
            C18BY c18by3 = EntBillContainerOpt.LIZ;
            return c18by.LIZ();
        }
        return strLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean zLIZIZ;
        ABManager aBManager = ABManager.getInstance();
        C18BY c18by = EntBillContainerOpt.LIZ;
        C18BY c18by2 = (C18BY) aBManager.getValueSafely(true, "ent_bill_playlet_fmp_opt", 31744, C18BY.class, c18by);
        if (c18by2 != null) {
            zLIZIZ = c18by2.LIZIZ();
        } else {
            C18BY c18by3 = EntBillContainerOpt.LIZ;
            zLIZIZ = c18by.LIZIZ();
        }
        return Boolean.valueOf(zLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ProfileLimitHintTextStruct profileLimitHintTextStruct = ProfileEditLimitHintTextSetting.LIZ;
            ProfileLimitHintTextStruct profileLimitHintTextStruct2 = (ProfileLimitHintTextStruct) settingsManager.getValueSafely("profile_edit_limit_hint_text", ProfileLimitHintTextStruct.class, profileLimitHintTextStruct);
            if (profileLimitHintTextStruct2 != null) {
                return profileLimitHintTextStruct2;
            }
            return profileLimitHintTextStruct;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.ProfileEditLimitHintTextSetting$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return ProfileEditLimitHintTextSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            NovelMineCollectionConfig novelMineCollectionConfig = NovelMineCollectionSetting.LIZIZ;
            NovelMineCollectionConfig novelMineCollectionConfig2 = (NovelMineCollectionConfig) settingsManager.getValueSafely("novel_mine_collection_config", NovelMineCollectionConfig.class, novelMineCollectionConfig);
            if (novelMineCollectionConfig2 == null) {
                NovelMineCollectionSetting.LIZ.getClass();
                return novelMineCollectionConfig;
            }
            return novelMineCollectionConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.set.NovelMineCollectionSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            NovelMineCollectionSetting.LIZ.getClass();
            return NovelMineCollectionSetting.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$925(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ad_special", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        jSONObject.put("life_live", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        jSONObject.put("live", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        jSONObject.put("movie_detail", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        jSONObject.put("poi_detail", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        jSONObject.put("shop", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        jSONObject.put(UGCMonitor.TYPE_VIDEO, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        String str = RewardAdDayLevelFeatureUtils.LIZJ;
        int iLIZIZ = RewardAdDayLevelFeatureUtils.LIZIZ("WATCH_FIRST_AD_TIMES", str);
        int iLIZIZ2 = RewardAdDayLevelFeatureUtils.LIZIZ("WATCH_ONE_MORE_AD_TIMES", str);
        int iLIZIZ3 = RewardAdDayLevelFeatureUtils.LIZIZ("WATCH_ONE_MORE_PANEL_TIMES", str);
        int iLIZIZ4 = RewardAdDayLevelFeatureUtils.LIZIZ("CLICK_ONE_MORE_NEXT_TIMES", str);
        JSONObject jSONObject = new JSONObject();
        com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.safePut(jSONObject, "today_first_ad_show", Integer.valueOf(iLIZIZ));
        com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.safePut(jSONObject, "today_next_ad_show", Integer.valueOf(iLIZIZ2));
        com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.safePut(jSONObject, "today_ad_show", Integer.valueOf(iLIZIZ + iLIZIZ2));
        com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.safePut(jSONObject, "today_next_ad_ctr", Float.valueOf(iLIZIZ4 / iLIZIZ3));
        com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.safePut(jSONObject, "today_next_panel_show", Integer.valueOf(iLIZIZ3));
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
        concurrentHashSet.add(AFLambdaS497S0000000_44.get$arr$(3));
        concurrentHashSet.add(AFLambdaS497S0000000_44.get$arr$(4));
        concurrentHashSet.add(AFLambdaS497S0000000_44.get$arr$(5));
        concurrentHashSet.add(AFLambdaS497S0000000_44.get$arr$(6));
        concurrentHashSet.add(AFLambdaS497S0000000_44.get$arr$(7));
        concurrentHashSet.add(AFLambdaS497S0000000_44.get$arr$(8));
        return concurrentHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        int i = -1;
        if (PrivacyFeedDescFlashOpt.LIZ) {
            Lazy lazy = PrivacyFeedDescFlashOpt.LIZIZ;
            int i2 = ((Keva) lazy.getValue()).getInt("key_privacy_feed_desc_flash_opt", -1);
            if (i2 == -1) {
                int iNextInt = new SecureRandom().nextInt(1200);
                if (iNextInt < 300) {
                    i = 0;
                } else if (iNextInt < 600) {
                    i = 1;
                } else if (iNextInt < 900) {
                    i = 2;
                } else if (iNextInt < 1200) {
                    i = 3;
                }
                ((Keva) lazy.getValue()).storeInt("key_privacy_feed_desc_flash_opt", i);
            } else {
                i = i2;
            }
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{BottomBarName.COMPILATION_DETAIL.getNameValue(), BottomBarName.TRENDING_PAGE.getNameValue(), BottomBarName.RELATED_SEARCH.getNameValue(), BottomBarName.RELATED_VIDEO.getNameValue(), BottomBarName.RELATED_LIVE.getNameValue(), BottomBarName.RELATED_TOUTIAO.getNameValue(), BottomBarName.FAN_QIE_NOVEL.getNameValue()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        Object objLIZ;
        if (C19909912oQ.LIZ) {
            C19909912oQ.LJIIJJI = System.currentTimeMillis();
        }
        ISplashAdCachePickService iSplashAdCachePickServiceLIZLLL = SplashAdCachePickServiceImpl.LIZLLL();
        if (iSplashAdCachePickServiceLIZLLL == null || (objLIZ = iSplashAdCachePickServiceLIZLLL.LIZ()) == null) {
            objLIZ = -1;
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZIZ(CachedSplashPicker.LIZIZ, objLIZ);
        c1259950imc.LIZLLL("method_splash_try_show_ad_duration", false);
        C18U7 c18u7 = NormalSplashAdBootMonitor.LIZ;
        c18u7.LIZJ(SystemClock.uptimeMillis(), "splash_pre_pick_duration");
        c18u7.LIZ(SystemClock.uptimeMillis(), "splash_pick_model_duration");
        C18U7 c18u72 = OriginSplashBootMonitor.LIZ;
        c18u72.LIZJ(SystemClock.uptimeMillis(), "splash_pre_pick_duration");
        c18u72.LIZ(SystemClock.uptimeMillis(), "splash_pick_model_duration");
        SplashAdCachePickServiceImpl.LIZLLL().LIZIZ(SplashAdCachePickState.PICKING);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        List<C18YD> list = C18W1.LIZIZ().LIZ;
        C18WP.LIZ().getClass();
        if (C18WP.LIZIZ() && list != null) {
            Iterator<C18YD> it = list.iterator();
            while (it.hasNext()) {
                it.next().H1 = true;
            }
        }
        HashMap<String, Object> adExtra = C18WP.LIZ().LIZJ;
        Intrinsics.checkNotNullExpressionValue(adExtra, "adExtra");
        adExtra.put("show_type", 0);
        adExtra.put("is_rt_creative", 0);
        adExtra.put("is_cache_show", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        boolean z;
        Object objCreateFailure;
        SplashAdRealtimeRepertory splashAdRealtimeRepertoryLJ = SplashAdRealtimeManager.LJ();
        String jsonStr = splashAdRealtimeRepertoryLJ.LIZLLL().getString("splash_remote_realtime_config", "");
        Intrinsics.checkNotNullExpressionValue(jsonStr, "jsonStr");
        if (jsonStr.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (z) {
            return null;
        }
        try {
            objCreateFailure = (C21330018Sp) new Gson().fromJson(jsonStr, C21330018Sp.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.rea11.kv.SplashAdRealtimeRepertory", "getPreloadConfig", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            C21340918Wu.LIZ("getPreloadConfig解析json失败：jsonStr = ".concat(jsonStr));
            splashAdRealtimeRepertoryLJ.LIZLLL().erase("splash_remote_realtime_config");
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C21330018Sp) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        return CollectionsKt__CollectionsKt.arrayListOf(new ContentCardHandler(), new DownloadCardHandler(), new InteractiveCardHandler(), new MaskHandler(), new ButtonHandler(), new NewConvertAreaHandler(), new AdLabelHandler(), new AdComment(), new ConverseCardHandler(), new CreativeComponentHandler(), new MixedAreaHandler(), new LiveCardHandler(), new AnchorComponentHandler(), new BalanceCouponHandler(), new DrawRewardTimeHandler(), new DrawRewardLivePendantHandler(), new LokiLuckBoxHandler(), new LokiSimilarAdHandler(), new LokiLightInteractionHandler(), new CommonNativeComponentHandler(), new FeedAdRewardPendantComponentHandler());
    }

    /* JADX WARN: Type inference failed for: r0v290, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS342S0000000_44 aFLambdaS342S0000000_44) {
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to(AdFeedComponentEnum.AD_VIDEO_SPEED, AFLambdaS403S0000000_44.get$arr$(51)), TuplesKt.to(AdFeedComponentEnum.AD_LOW_POWER, AFLambdaS403S0000000_44.get$arr$(62)), TuplesKt.to(AdFeedComponentEnum.SEARCH_COMMON_LOGIC, AFLambdaS403S0000000_44.get$arr$(73)), TuplesKt.to(AdFeedComponentEnum.TOPVIEW_COMMON_EVENT, AFLambdaS403S0000000_44.get$arr$(84)), TuplesKt.to(AdFeedComponentEnum.BOOST, AFLambdaS403S0000000_44.get$arr$(95)), TuplesKt.to(AdFeedComponentEnum.NATIVE_BUTTON, AFLambdaS403S0000000_44.get$arr$(106)), TuplesKt.to(AdFeedComponentEnum.NATIVE_BUTTON_V2, AFLambdaS403S0000000_44.get$arr$(110)), TuplesKt.to(AdFeedComponentEnum.MixCard, AFLambdaS403S0000000_44.get$arr$(111)), TuplesKt.to(AdFeedComponentEnum.NATIVE_NEW_BUTTON, AFLambdaS403S0000000_44.get$arr$(112)), TuplesKt.to(AdFeedComponentEnum.LYNX_BUTTON, AFLambdaS403S0000000_44.get$arr$(41)), TuplesKt.to(AdFeedComponentEnum.ATM_SDK_COMPONENT, AFLambdaS403S0000000_44.get$arr$(42)), TuplesKt.to(AdFeedComponentEnum.MannorVideoComponent, AFLambdaS403S0000000_44.get$arr$(43)), TuplesKt.to(AdFeedComponentEnum.AD_LYNX_PREFETCH, AFLambdaS403S0000000_44.get$arr$(44)), TuplesKt.to(AdFeedComponentEnum.AD_V1_CARD, AFLambdaS403S0000000_44.get$arr$(45)), TuplesKt.to(AdFeedComponentEnum.FEED_MASK, AFLambdaS403S0000000_44.get$arr$(46)), TuplesKt.to(AdFeedComponentEnum.FEED_CONVERT_FEEDBACK_SHEET, AFLambdaS403S0000000_44.get$arr$(47)), TuplesKt.to(AdFeedComponentEnum.MiniAppCard, AFLambdaS403S0000000_44.get$arr$(48)), TuplesKt.to(AdFeedComponentEnum.FeedAdAppCompliance, AFLambdaS403S0000000_44.get$arr$(49)), TuplesKt.to(AdFeedComponentEnum.FeedTopAdAppComplianceV1, AFLambdaS403S0000000_44.get$arr$(50)), TuplesKt.to(AdFeedComponentEnum.FeedTopAdAppComplianceV2, AFLambdaS403S0000000_44.get$arr$(52)), TuplesKt.to(AdFeedComponentEnum.MultiMaterial, AFLambdaS403S0000000_44.get$arr$(53)), TuplesKt.to(AdFeedComponentEnum.FeedBottomLightFeedBackBar, AFLambdaS403S0000000_44.get$arr$(54)), TuplesKt.to(AdFeedComponentEnum.FeedBottomLightFeedBackBarNative, AFLambdaS403S0000000_44.get$arr$(55)), TuplesKt.to(AdFeedComponentEnum.FeedBottomLightFeedBackBarSheo, AFLambdaS403S0000000_44.get$arr$(56)), TuplesKt.to(AdFeedComponentEnum.HYBRID_INTERACTION, AFLambdaS403S0000000_44.get$arr$(57)), TuplesKt.to(AdFeedComponentEnum.FeedTwistComponent, AFLambdaS403S0000000_44.get$arr$(58)), TuplesKt.to(AdFeedComponentEnum.BONUS_TAG, AFLambdaS403S0000000_44.get$arr$(59)), TuplesKt.to(AdFeedComponentEnum.AdPhotoCommonControlCenter, AFLambdaS403S0000000_44.get$arr$(60)), TuplesKt.to(AdFeedComponentEnum.AdPhotoHardAdControlCenter, AFLambdaS403S0000000_44.get$arr$(61)), TuplesKt.to(AdFeedComponentEnum.CNYPendant, AFLambdaS403S0000000_44.get$arr$(63)), TuplesKt.to(AdFeedComponentEnum.FullScreenCard, AFLambdaS403S0000000_44.get$arr$(64)), TuplesKt.to(AdFeedComponentEnum.CNYTurnaround, AFLambdaS403S0000000_44.get$arr$(65)), TuplesKt.to(AdFeedComponentEnum.SummerCharge, AFLambdaS403S0000000_44.get$arr$(66)), TuplesKt.to(AdFeedComponentEnum.ANCHOR_LIGHT_WEB_PAGE, AFLambdaS403S0000000_44.get$arr$(67)), TuplesKt.to(AdFeedComponentEnum.LIGHT_WEB_PAGE, AFLambdaS403S0000000_44.get$arr$(68)), TuplesKt.to(AdFeedComponentEnum.SEARCH_LYNX_BUTTON, AFLambdaS403S0000000_44.get$arr$(69)), TuplesKt.to(AdFeedComponentEnum.AD_NEW_BUTTON, AFLambdaS403S0000000_44.get$arr$(70)), TuplesKt.to(AdFeedComponentEnum.INDICATION_LINK, AFLambdaS403S0000000_44.get$arr$(71)), TuplesKt.to(AdFeedComponentEnum.AD_TAG, AFLambdaS403S0000000_44.get$arr$(72)), TuplesKt.to(AdFeedComponentEnum.ADS4ADSBUTTON, AFLambdaS403S0000000_44.get$arr$(74)), TuplesKt.to(AdFeedComponentEnum.DUAL_BUTTON, AFLambdaS403S0000000_44.get$arr$(75)), TuplesKt.to(AdFeedComponentEnum.POP_UP_WEB_PAGE, AFLambdaS403S0000000_44.get$arr$(76)), TuplesKt.to(AdFeedComponentEnum.ACTIVITY_BOTTOM_BAR, AFLambdaS403S0000000_44.get$arr$(77)), TuplesKt.to(AdFeedComponentEnum.FEED_BOTTOM_SEARCH_BAR, AFLambdaS403S0000000_44.get$arr$(78)), TuplesKt.to(AdFeedComponentEnum.FEED_PENDANT, AFLambdaS403S0000000_44.get$arr$(79)), TuplesKt.to(AdFeedComponentEnum.AD_PLAY_FUN, AFLambdaS403S0000000_44.get$arr$(80)), TuplesKt.to(AdFeedComponentEnum.VIBRATOR_AD, AFLambdaS403S0000000_44.get$arr$(81)), TuplesKt.to(AdFeedComponentEnum.ADX_EXPLAIN_BANNER, AFLambdaS403S0000000_44.get$arr$(82)), TuplesKt.to(AdFeedComponentEnum.FEED_EGG, AFLambdaS403S0000000_44.get$arr$(83)), TuplesKt.to(AdFeedComponentEnum.FEED_3D_VIDEO, AFLambdaS403S0000000_44.get$arr$(85)), TuplesKt.to(AdFeedComponentEnum.PHONE_NUMBER_HALF_PAGE, AFLambdaS403S0000000_44.get$arr$(86)), TuplesKt.to(AdFeedComponentEnum.COMPONENT_TRACE, AFLambdaS403S0000000_44.get$arr$(87)), TuplesKt.to(AdFeedComponentEnum.AD_PTY_FEED, AFLambdaS403S0000000_44.get$arr$(88)), TuplesKt.to(AdFeedComponentEnum.AD_VIDEO_ZOOM, AFLambdaS403S0000000_44.get$arr$(89)), TuplesKt.to(AdFeedComponentEnum.AD_LAND_PAGE_PRELOAD, AFLambdaS403S0000000_44.get$arr$(90)), TuplesKt.to(AdFeedComponentEnum.AIGC, AFLambdaS403S0000000_44.get$arr$(91)), TuplesKt.to(AdFeedComponentEnum.AUTOMATIC_TAG, AFLambdaS403S0000000_44.get$arr$(92)), TuplesKt.to(AdFeedComponentEnum.AD_COMMENT_ENTRANCE, AFLambdaS403S0000000_44.get$arr$(93)), TuplesKt.to(AdFeedComponentEnum.LOKI_EGG, AFLambdaS403S0000000_44.get$arr$(94)), TuplesKt.to(AdFeedComponentEnum.LOKI_EGG_MORE, AFLambdaS403S0000000_44.get$arr$(96)), TuplesKt.to(AdFeedComponentEnum.LOKI_3D_VIDEO, AFLambdaS403S0000000_44.get$arr$(97)), TuplesKt.to(AdFeedComponentEnum.GOODS_DETAIL_PRELOAD, AFLambdaS403S0000000_44.get$arr$(98)), TuplesKt.to(AdFeedComponentEnum.CLOUD_GAME, AFLambdaS403S0000000_44.get$arr$(99)), TuplesKt.to(AdFeedComponentEnum.AD_FEED_PLAYER_BG, AFLambdaS403S0000000_44.get$arr$(100)), TuplesKt.to(AdFeedComponentEnum.AD_FEED_ORDER_CENTER_GUIDE, AFLambdaS403S0000000_44.get$arr$(101)), TuplesKt.to(AdFeedComponentEnum.AD_FEED_GESTURE, AFLambdaS403S0000000_44.get$arr$(102)), TuplesKt.to(AdFeedComponentEnum.AD_DYNAMIC_COLOR, AFLambdaS403S0000000_44.get$arr$(103)), TuplesKt.to(AdFeedComponentEnum.AD_BUTTON_MESSAGE_TAG, AFLambdaS403S0000000_44.get$arr$(104)), TuplesKt.to(AdFeedComponentEnum.FEED_TOP_COMPLIANCE, AFLambdaS403S0000000_44.get$arr$(105)), TuplesKt.to(AdFeedComponentEnum.AD_BRIGHTNESS_CONTROL, AFLambdaS403S0000000_44.get$arr$(107)), TuplesKt.to(AdFeedComponentEnum.AD_LAND_PAGE_PRERENDER, AFLambdaS403S0000000_44.get$arr$(108)), TuplesKt.to(AdFeedComponentEnum.AD_ROUTER_MONITOR, AFLambdaS403S0000000_44.get$arr$(109)));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return linkedHashMapLinkedMapOf;
    }
}
