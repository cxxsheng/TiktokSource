package com.ss.android.ugc.aweme.framework.services;

import android.text.TextUtils;
import com.benchmark.BHApplogDowngrade;
import com.benchmark.BHNetTagDowngrade;
import com.benchmark.BHSlardarDowngrade;
import com.benchmark.BTCHConfigDowngrade;
import com.bytedance.android.gamecp_business_api.service.BusinessInnerServiceDefault;
import com.bytedance.android.ug.legacy.api.UGUndertakeServiceDowngrade;
import com.bytedance.android.xferrari.effect.api.XQBeautyApiEmptyImpl;
import com.bytedance.android.xferrari.network.XQCallEmptyImpl;
import com.bytedance.android.xferrari.network.XQHostNetworkEmptyImpl;
import com.bytedance.android.xferrari.toast.XQToastApiEmptyImpl;
import com.bytedance.android.xferrari.toast.XQToastEmptyImpl;
import com.bytedance.android.xr.business.rtcmanager.RtcViewProxyEmptyImpl;
import com.bytedance.android.xr.group.VoipServiceEmptyImpl;
import com.bytedance.android.xr.performance.XrPerformanceApiEmptyImpl;
import com.bytedance.android.xr.xrsdk_api.base.env.XrAppEnvApiEmptyImpl;
import com.bytedance.android.xr.xrsdk_api.base.setting.XrConfigFetchApiEmptyImpl;
import com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApiEmptyImpl;
import com.bytedance.android.xr.xrsdk_api.base.user.XrUserActiveCallbackEmptyImpl;
import com.bytedance.android.xr.xrsdk_api.base.user.XrUserQueryCallbackEmptyImpl;
import com.bytedance.android.xr.xrsdk_api.base.ws.XrWsMsgDispatcherEmptyImpl;
import com.bytedance.android.xr.xrsdk_api.business.XrRtcServiceUtilsEmptyImpl;
import com.bytedance.android.xrsdk.api.ab.XrtcAbServiceEmptyImpl;
import com.bytedance.android.xrsdk.api.jsb.XrtcJsbServiceEmptyImpl;
import com.bytedance.android.xrsdk.api.sdk.XrRingToneServiceEmptyImpl;
import com.bytedance.android.xrsdk.api.sdk.XrtcSdkInquireServiceEmptyImpl;
import com.bytedance.android.xrsdk.api.sdk.XrtcSdkServiceEmptyImpl;
import com.bytedance.bmf_mods_api.AdaptiveGradingAPIDefault;
import com.bytedance.bmf_mods_api.ByteStreamHDCallbackAPIDefault;
import com.bytedance.bmf_mods_api.ByteStreamHDDefault;
import com.bytedance.bmf_mods_api.ColorHistAPIDefault;
import com.bytedance.bmf_mods_api.ColorShiftAPIDefault;
import com.bytedance.bmf_mods_api.DenoiseAPIDefault;
import com.bytedance.bmf_mods_api.HydraHDRAPIDefault;
import com.bytedance.bmf_mods_api.MotionSenseAPIDefault;
import com.bytedance.bmf_mods_api.NoiseDetectAPIDefault;
import com.bytedance.bmf_mods_api.NoiseDetectCallbackAPIDefault;
import com.bytedance.bmf_mods_api.NoiseLiveAPIDefault;
import com.bytedance.bmf_mods_api.NoiseLiveCallbackAPIDefault;
import com.bytedance.bmf_mods_api.SitiAPIDefault;
import com.bytedance.bmf_mods_api.TdiLiteStrategyAPIDefault;
import com.bytedance.bmf_mods_api.VideoBrightAPIDefault;
import com.bytedance.bmf_mods_api.VideoBrightCallBackAPIDefault;
import com.bytedance.bmf_mods_api.VideoOCLSRAPIDefault;
import com.bytedance.bmf_mods_api.VideoSRLutAPIDefault;
import com.bytedance.bmf_mods_api.VideoSRLutDspAPIDefault;
import com.bytedance.bmf_mods_api.VideoSRRaisrAPIDefault;
import com.bytedance.bmf_mods_api.VideoSuperResolutionAPIDefault;
import com.bytedance.bmf_mods_api.VqscoreLiveAPIDefault;
import com.bytedance.bmf_mods_api.VqscoreLiveCallbackAPIDefault;
import com.bytedance.bmf_mods_api.VqscoreProcessCallbackAPIDefault;
import com.bytedance.contactsKit.ConfigProviderDowngrade;
import com.bytedance.dux.api.DuxComponentServiceDefault;
import com.bytedance.dux.api.DuxEmojiServiceDefault;
import com.bytedance.dux.drawable.api.DoubleColorInitConfigServiceDefault;
import com.bytedance.ies.abmock.datacenter.init.ABMockInitConfigDefault;
import com.bytedance.ies.abmock.sync.config.InitSyncConfigDefault;
import com.bytedance.ies.android.rifle.RifleAdConfigDowngrade;
import com.bytedance.ies.android.rifle.initializer.BaseConfigDowngrade;
import com.bytedance.ies.android.rifle.initializer.RifleConfigDefault;
import com.bytedance.ies.beat.BeatInitConfigProviderDowngrade;
import com.bytedance.ies.security.deeplink.impl.EmptyDebugSkipDeeplinkSecurityServiceImpl;
import com.bytedance.ies.ugc.aweme.book_api.BookServiceDefault;
import com.bytedance.ies.ugc.aweme.cube.api.impl.DefaultCubeServiceImpl;
import com.bytedance.ies.ugc.aweme.evil.debug.api.p013default.DefaultModulesCollectorService;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutServiceDefault;
import com.bytedance.ies.ugc.aweme.knowledge.api.KnowledgeServiceDefault;
import com.bytedance.ies.ugc.aweme.learning.api.LearningServiceDefault;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.ies.ugc.aweme.novelapi.NovelServiceDummyImpl;
import com.bytedance.ies.ugc.aweme.plugin.service.PluginExperimentDefault;
import com.bytedance.ies.ugc.aweme.plugin.service.PluginInstallLoadExperimentDefault;
import com.bytedance.ies.ugc.aweme.plugin.service.PluginLocalCheckDefault;
import com.bytedance.ies.ugc.aweme.plugin.service.PluginSoLoadExperimentDefault;
import com.bytedance.ies.ugc.aweme.plugin.service.PluginTriggerMonitorDowngrade;
import com.bytedance.ies.web.jsbridge2.JsBridge2ConfigDefault;
import com.bytedance.jirafast.base.DefaultJIRAService;
import com.bytedance.locallife.tempo2.debug.api.p014default.DefaultTempoTagShowService;
import com.bytedance.nita.NitaConfigServiceDefault;
import com.bytedance.novel.open_novel_api.service.DefaultNovelHomepageService;
import com.bytedance.novel.utils.FlavorCompatServiceDowngrade;
import com.bytedance.pia.core.spi.ConfigTask;
import com.bytedance.router.SmartRouterConfigDefault;
import com.bytedance.squirtle.security.route.api.TrafficShieldDowngrade;
import com.bytedance.timon.disclosure_detection_api.DisclosureDetectionEmptyService;
import com.bytedance.timon.douyin.NetTransEmptyImpl;
import com.bytedance.timon.douyin.UITrackerEmptyImpl;
import com.bytedance.timon.douyin.UITrackerRecordEmptyImpl;
import com.bytedance.timon.douyin.UITrackerUserEmptyImpl;
import com.bytedance.timon.foundation.impl.AndroidLoggerImpl;
import com.bytedance.timon.foundation.impl.AppLogImpl;
import com.bytedance.timon.foundation.impl.EventMonitorDowngradeImpl;
import com.bytedance.timon.foundation.impl.ExceptionMonitorImpl;
import com.bytedance.timon.foundation.impl.SPStoreImpl;
import com.bytedance.timon.network.api.EmptyTimonWebViewBasicServiceImpl;
import com.bytedance.timon.network.api.EmptyWebviewHookServiceTimon;
import com.bytedance.timon.network.api.service.NetTransDetectServiceEmptyImpl;
import com.bytedance.timon.network.api.v2.service.WebViewModuleFilterServiceV2EmptyImpl;
import com.bytedance.timon.ruler.adapter.impl.RulerBusinessEmptyImpl;
import com.bytedance.timon.scenecontext.api.SceneContextEmptyImpl;
import com.bytedance.timonbase.TimonLifecycleServiceDowngradeImp;
import com.bytedance.ug.sdk.lucky.service.motion.MotionServiceDownGradeImpl;
import com.bytedance.ug.sdk.lucky.service.popup.PopUpServiceDownGradeImpl;
import com.bytedance.ug.sdk.lucky.service.timertask.TimerSceneServiceDownGradeImpl;
import com.bytedance.ug.sdk.lucky.service.timertask.TimerTaskServiceDownGradeImpl;
import com.fackbook.drawee.DraweeConfigOutServiceDowngrade;
import com.minigame.merge.miniapp.cloudminigame.base.BatmanManagerDowngradeImpl;
import com.ss.android.common.util.NetworkUtilsConfigServiceDefault;
import com.ss.android.portrait.api.AppPortraitInitializeDefault;
import com.ss.android.sdk.webview.di.MainServiceProviderDefualt;
import com.ss.android.ugc.appdownload.impl.AppDownloadServiceDefaultImpl;
import com.ss.android.ugc.aweme.activitytab.DefaultActivityTopicTabService;
import com.ss.android.ugc.aweme.ad.comment.service.AdCommentSearchMobServiceDefault;
import com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorServiceDownGrade;
import com.ss.android.ugc.aweme.ad.feed.coupon.CouponServiceDefaultImpl;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdHintPersonalRecommendService;
import com.ss.android.ugc.aweme.ad.preload.DefaultPreloadAdWebHelper;
import com.ss.android.ugc.aweme.album.api.impl.DefaultIAlbumComponentImpl;
import com.ss.android.ugc.aweme.aweme_luckydog_api.CampaignShakeServiceDowngrade;
import com.ss.android.ugc.aweme.aweme_luckydog_api.LuckyDogServiceProviderDowngrade;
import com.ss.android.ugc.aweme.campaign_api.api.CampaignBaseServiceDowngrade;
import com.ss.android.ugc.aweme.campaign_api.api.CampaignPendantAndDialogServiceDowngrade;
import com.ss.android.ugc.aweme.campaign_api.api.FlowerRouterOpenHelperDowngrade;
import com.ss.android.ugc.aweme.commerce.anchor.ShopAnchorServiceDefault;
import com.ss.android.ugc.aweme.commerce.service.CommerceServiceDefault;
import com.ss.android.ugc.aweme.commerce.service.preload.ShopAnchorPreloadDefault;
import com.ss.android.ugc.aweme.commercialize.SearchRankServiceDefaultImpl;
import com.ss.android.ugc.aweme.commercialize.bottombar.AdSuggestWordServiceDefaultImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedSearchBarMobServiceDefaultImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProviderDefault;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadServiceDefault;
import com.ss.android.ugc.aweme.commercialize.locallife.FeedAdsLocalLifeMobServiceDefaultImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogBasicService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.rank.ContextTargetAdServiceDefaultImpl;
import com.ss.android.ugc.aweme.commercialize.rank.DefaultDetailFeedSearchRankSearchRankDepend;
import com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRDowngradeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdFeedVideoShrinkDefaultImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdPreloadViewProviderDefault;
import com.ss.android.ugc.aweme.commercialize.service.AdQuickModuleViewProviderDefault;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceDefault;
import com.ss.android.ugc.aweme.commercialize.service.RifleAdPreloadServiceDefault;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.AntiAddictionServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.AntiAddictionMaskServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.ComplianceBusinessServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.guide.TeenModeEnterOptServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.network.NetWorkControlServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.ParentalPlatformServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.PrivacyDialogManagerEmptyService;
import com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.PrivacyDialogBusinessEmptyService;
import com.ss.android.ugc.aweme.compliance.api.services.report.ReportServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.settings.ComplianceSettingsServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeResourceServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance_protection_business_api.parental_platform.service.ParentalPlatformBusinessServiceEmptyImpl;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenModeBusinessServiceEmptyImpl;
import com.ss.android.ugc.aweme.detail.arch.DefaultDetailBackExtensionImpl;
import com.ss.android.ugc.aweme.detail.c2recommend.C2RecommendServiceDowngradeImpl;
import com.ss.android.ugc.aweme.detail.layermask.LayerMaskServiceDowngradeImpl;
import com.ss.android.ugc.aweme.discover.extensions.DefaultLegoTaskProviderImpl;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeLuckyBagService;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeOperatorGenerator;
import com.ss.android.ugc.aweme.download.component_api.service.DownloadServiceDefaultImpl;
import com.ss.android.ugc.aweme.draft.model.DraftUpdateServiceDefault;
import com.ss.android.ugc.aweme.dylite_assistant.DataAssistantServiceDowngradeImpl;
import com.ss.android.ugc.aweme.feature.api.SmartByteBenchServiceDefault;
import com.ss.android.ugc.aweme.feed.FeedSlideMobDefaultImp;
import com.ss.android.ugc.aweme.feed.InterceptVideoPlayDefault;
import com.ss.android.ugc.aweme.feed.core.service.CommonFeedDefaultImpl;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuConfigInit;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuServiceDefaultImpl;
import com.ss.android.ugc.aweme.feed.opt.LoadDownloadModelInfoDefaultImpl;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.DefaultFeedConfigExtImpl;
import com.ss.android.ugc.aweme.feedliveshare.api.service.DefaultCommonUserService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.DefaultFeedVoipShareService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.DefaultManageRoomService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.DefaultMobService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.DefaultStateProviderServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.api.service.DefaultUIServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.api.viewmodel.DefaultFeedShareCommandViewModel;
import com.ss.android.ugc.aweme.feedliveshare.api.viewmodel.DefaultFeedShareViewModel;
import com.ss.android.ugc.aweme.goldbooster.downgrade.DowngradeEntranceDataSourceImpl;
import com.ss.android.ugc.aweme.homepage.tab.top.DefaultISpecialContentViewModifyImpl;
import com.ss.android.ugc.aweme.hotsoon.core.api.AwemeHotsoonServiceDefault;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.HtsAccountSwitchServiceDefault;
import com.ss.android.ugc.aweme.hotsoon.core.api.shop.HotsoonApiParamsDefault;
import com.ss.android.ugc.aweme.hotsoon.core.api.sidebar.HotsoonSidebarServiceDefault;
import com.ss.android.ugc.aweme.hotsoon.draft.api.HotsoonDraftServiceDefault;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.service.FollowUIDefaultService;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.service.HtsFollowFeedServiceDefault;
import com.ss.android.ugc.aweme.hotsoon.feed.service.HotsoonFeedMobServiceDefault;
import com.ss.android.ugc.aweme.hotsoon.feed.service.HotsoonFeedServiceDefault;
import com.ss.android.ugc.aweme.hotsoon.feed.service.HsvFeedRefreshStatisticsDefault;
import com.ss.android.ugc.aweme.hotsoon.feed.service.HsvLaunchStatisticsDefault;
import com.ss.android.ugc.aweme.hotsoon.flame.FlamePendantDefault;
import com.ss.android.ugc.aweme.hotsoon.flame.api.FlameServiceDefault;
import com.ss.android.ugc.aweme.hotsoon.social.api.HtsSocialServiceDefault;
import com.ss.android.ugc.aweme.im.DefaultExternalMessageSplitService;
import com.ss.android.ugc.aweme.im.DefaultIMCoreService;
import com.ss.android.ugc.aweme.im.audiorecord.api.AudioRecordServiceEmptyImpl;
import com.ss.android.ugc.aweme.im.biz.api.IMBizServiceEmptyImpl;
import com.ss.android.ugc.aweme.im.document.api.DocumentServiceEmptyImpl;
import com.ss.android.ugc.aweme.im.sdk.firego.DefaultIMFireGoService;
import com.ss.android.ugc.aweme.im.sdk.service.IMInternalFormatDowngradeImpl;
import com.ss.android.ugc.aweme.im.service.CSBBoxDefaultService;
import com.ss.android.ugc.aweme.im.service.IMFlavorDefaultService;
import com.ss.android.ugc.aweme.im.service.sessionlist.DefaultIMBusinessSessionService;
import com.ss.android.ugc.aweme.im.test.test_util.IMGrowthDebugDefaultImpl;
import com.ss.android.ugc.aweme.im.test.test_util.IMUserUCMigrateDebugDefault;
import com.ss.android.ugc.aweme.image.ImageTemplateServiceDefault;
import com.ss.android.ugc.aweme.innerpush.api.impl.DefaultInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.impl.DefaultPortingService;
import com.ss.android.ugc.aweme.interaction.api.mentionfeed.MentionFeedServiceDefault;
import com.ss.android.ugc.aweme.interfaces.LiveAdvancedInitOptDefault;
import com.ss.android.ugc.aweme.jingxuan.core.api.AwemeJingXuanServiceDefault;
import com.ss.android.ugc.aweme.lab.empty.history.HistoryServiceImpl;
import com.ss.android.ugc.aweme.lab.empty.music.dislike.MusicDislikeServiceImpl;
import com.ss.android.ugc.aweme.lab.empty.rapid.position.RapidPositionImpl;
import com.ss.android.ugc.aweme.lab.empty.resumeplay.ResumePlayImpl;
import com.ss.android.ugc.aweme.lab.empty.shakeshake.ShakeSwitchVideoImpl;
import com.ss.android.ugc.aweme.lab.empty.visionsearch.VisionSearchServiceImpl;
import com.ss.android.ugc.aweme.lancet.transfer.ProtobufAwemeVideoDecodeDefaultInvoker;
import com.ss.android.ugc.aweme.live.LiveFilterTopLiveDefault;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestServiceDefaultImpl;
import com.ss.android.ugc.aweme.local_test.services.mobvisual.MobVisualServiceDefault;
import com.ss.android.ugc.aweme.local_test.services.openplatform.DefaultMiniGameLocalImpl;
import com.ss.android.ugc.aweme.local_test.services.openplatform.DefaultMiniGameReflectImpl;
import com.ss.android.ugc.aweme.location.LaunchTimeProviderDefualtService;
import com.ss.android.ugc.aweme.location.LocationInitServiceDefaultImpl;
import com.ss.android.ugc.aweme.loki.LokiServiceFallbackImpl;
import com.ss.android.ugc.aweme.longervideo.DefaultXiGuaGuideService;
import com.ss.android.ugc.aweme.luckycat.LuckyCatServiceDummy;
import com.ss.android.ugc.aweme.lvideo.theater.api.service.LVTServiceDefaultImpl;
import com.ss.android.ugc.aweme.main.landing.boot.interceptor.DefaultLandingStrategyProviderImpl;
import com.ss.android.ugc.aweme.miniapp_api.services.downgrade.MiniAppMessageDowngradeService;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.downgrade.MiniAppSoLoadDowngradeService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.downgrade.mgl.SocialGameLauncherDowngradeService;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameHostDownLoadServiceImpl;
import com.ss.android.ugc.aweme.mix.service.p030default.AddCompilationHelperDefaultImpl;
import com.ss.android.ugc.aweme.ml.api.SmartByteNNServiceDefault;
import com.ss.android.ugc.aweme.ml.api.SmartCDNRankServiceDefault;
import com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainServiceDefault;
import com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadTrainServiceDefault;
import com.ss.android.ugc.aweme.ml.api.SmartTrainServiceDefault;
import com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadTrainServiceDefault;
import com.ss.android.ugc.aweme.modeo.ModeoImitDefaultImpl;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalServiceDefault;
import com.ss.android.ugc.aweme.music.model.AwemeMusicHandlerDefault;
import com.ss.android.ugc.aweme.music.service.MusicServiceDefault;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityManagerFactoryDowngrade;
import com.ss.android.ugc.aweme.o.pip.OPiPServiceDowngrade;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.DefaultPadPIPService;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.DefaultPadHomepageGridService;
import com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.DefaultPadLongVideoTabService;
import com.ss.android.ugc.aweme.pad_api.business.tab.PadBottomTabServiceDefaultImpl;
import com.ss.android.ugc.aweme.pad_api.mob.DefaultPadImageMonitorService;
import com.ss.android.ugc.aweme.pad_api.mob.DefaultPadPageLoadMobDelegateService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.ec.IECSplitServiceDefaultImpl;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIServiceDefaultImpl;
import com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceDowngrade;
import com.ss.android.ugc.aweme.pay.service.EmptyPayService;
import com.ss.android.ugc.aweme.playable.interactive.service.DefaultInteractivePlayableService;
import com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend;
import com.ss.android.ugc.aweme.poi.anchor.preload.PoiPreloadServiceDefault;
import com.ss.android.ugc.aweme.port.in.CommerceMediaServiceDefault;
import com.ss.android.ugc.aweme.port.in.DowngradeFestivalServiceImpl;
import com.ss.android.ugc.aweme.port.in.HashTagServiceDefault;
import com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtilDefault;
import com.ss.android.ugc.aweme.profile.favorites.FavoritesServiceDefault;
import com.ss.android.ugc.aweme.profile.service.ProfileDependentComponentServiceDefault;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerServiceDefaultImpl;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastServiceDefaultImpl;
import com.ss.android.ugc.aweme.qiaofu.QiaofuServiceDefault;
import com.ss.android.ugc.aweme.rank.api.search.DefaultSearchAsyncParamManagerImpl;
import com.ss.android.ugc.aweme.requesttask.idle.GeckoLowStorageConfigDefault;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdFeedServiceDowngrade;
import com.ss.android.ugc.aweme.routemonitorapi.RouteMonitorDefault;
import com.ss.android.ugc.aweme.ruler_adapter_impl.RulerServiceImpl;
import com.ss.android.ugc.aweme.sandbox_api.DefaultOpenPlatformDevelopModeService;
import com.ss.android.ugc.aweme.sdk.downgradeimpl.WalletMainProxyDowngradeImpl;
import com.ss.android.ugc.aweme.search.DownGradeSearchService;
import com.ss.android.ugc.aweme.search.SearchHandlerImpl;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetServiceFakeImpl;
import com.ss.android.ugc.aweme.search.common.impl.DownGradeECSearchService;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken;
import com.ss.android.ugc.aweme.search.smart.common.DefaultSearchSmartPostService;
import com.ss.android.ugc.aweme.search.smart.event.DefaultSearchSmartMobService;
import com.ss.android.ugc.aweme.search.smart.feature.DefaultSearchSmartFeatureService;
import com.ss.android.ugc.aweme.search.smart.paging.DefaultSearchSmartPagingService;
import com.ss.android.ugc.aweme.search.smart.task.DefaultSearchSmartTaskService;
import com.ss.android.ugc.aweme.services.ExternalServiceDefault;
import com.ss.android.ugc.aweme.services.SmartVideoAnchorServiceDefault;
import com.ss.android.ugc.aweme.services.beauty.BeautyValueChangeServiceDefault;
import com.ss.android.ugc.aweme.services.composer.DefaultComposerService;
import com.ss.android.ugc.aweme.services.mvtheme.ToolsTemplateServiceDefault;
import com.ss.android.ugc.aweme.services.settings.FetchSettingServiceDefault;
import com.ss.android.ugc.aweme.services.social.DefaultVideoComposerService;
import com.ss.android.ugc.aweme.services.story.AVStoryProxyServiceDefault;
import com.ss.android.ugc.aweme.services.template.ImuseTemplateServiceDefault;
import com.ss.android.ugc.aweme.services.watermark.WaterMarkServiceDefault;
import com.ss.android.ugc.aweme.setting.services.p034default.DefaultDouLabHelper;
import com.ss.android.ugc.aweme.setting.services.p034default.DefaultDouLabService;
import com.ss.android.ugc.aweme.setting.services.p034default.DefaultPushSettingManager;
import com.ss.android.ugc.aweme.setting.services.p034default.DefaultVerifyActionManager;
import com.ss.android.ugc.aweme.share.UgScreenshotShareServiceDowngrade;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogServiceDefault;
import com.ss.android.ugc.aweme.social.camera.depend.SocialCameraEditDependDowngrade;
import com.ss.android.ugc.aweme.social.camera.depend.SocialCameraRecordDependDowngrade;
import com.ss.android.ugc.aweme.social.camera.service.SocialCameraRecordServiceDowngrade;
import com.ss.android.ugc.aweme.social.camera.service.SocialCameraRuntimeServiceDowngrade;
import com.ss.android.ugc.aweme.specact.pendant.sync.DefaultByteSyncRegisterImpl;
import com.ss.android.ugc.aweme.sticker.DefaultRecommendStickerCardService;
import com.ss.android.ugc.aweme.story.api.StoryRingServiceDowngrade;
import com.ss.android.ugc.aweme.story.api.StoryServiceDowngrade;
import com.ss.android.ugc.aweme.task.business.BizTaskServiceDowngrade;
import com.ss.android.ugc.aweme.teen.albumfeed.services.TeenAlbumServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.api.HomepageBackStrategyEmpty;
import com.ss.android.ugc.aweme.teen.api.SearchServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.api.TeenCreationRecordServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.api.TeenCreationServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.api.TeenHomepageServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.api.TeenSwitchServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.api.TeenXBridgeServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.api.account.TeenAccountInfoServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.detailfeed.api.TeenDetailFeedServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.homepage.api.services.EyeProtectionServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.notice.api.TeenNoticeServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.profile.api.TeenAccountServiceEmptyImpl;
import com.ss.android.ugc.aweme.teen.search.api.SpeechServiceEmptyImpl;
import com.ss.android.ugc.aweme.tools.AVApiDefault;
import com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishServiceDefault;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteServiceDefault;
import com.ss.android.ugc.aweme.utils.gecko.GeckoAppSettingsServiceDefault;
import com.ss.android.ugc.awemepushapi.PushApiDefault;
import com.ss.android.ugc.awemepushapi.RewardInnerPushServiceDowngrade;
import com.ss.android.ugc.campaign.api.coin.alienation.AlienationStateManagerDowngradeImpl;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessOwnerServiceDowngradeImpl;
import com.ss.android.ugc.campaign.api.coin.digg.CoinFriendDiggTaskDefaultService;
import com.ss.android.ugc.campaign.api.coin.fusion.FusionCoinAdapterDowngradeImpl;
import com.ss.android.ugc.campaign.api.coin.fusion.FusionNewCoinServiceDowngradeImpl;
import com.ss.android.ugc.customactivityoncrash_base.DefaultCustomActivityOnCrashService;
import com.ss.android.ugc.pendant.mainpage.DowngradePendantOnMainChangeServiceImpl;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.NewPendantFactoryDefaultImpl;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.PendantLayerFactoryDefaultImpl;
import com.ss.android.ugc.pendant.p036default.DowngradePendantTypeServiceImpl;
import com.ss.android.ugc.pendant.p036default.PendantAvoidDefaultImpl;
import com.ss.android.ugc.pendant.p036default.PendantConfigDefaultImpl;
import com.ss.android.ugc.pendant.p036default.PendantFactoryDefaultImpl;
import com.ss.android.ugc.pendant.p036default.PendantSafeZoneServiceDefaultImpl;
import com.ss.android.ugc.pendant.p036default.PendantTestEmptyImpl;
import com.ss.android.ugc.quota.BDNetworkTagConfigDefault;
import com.ss.android.ugc.route_monitor.api.RouteLazyConfigEmptyImpl;
import com.ss.ugc.android.cachalot.api.CachalotInnerDefault;
import com.ss.ugc.android.cachalot.common.DefaultFactory;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.monitor.Stub;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline;
import com.ss.ugc.android.editor.components.album.DefaultAlbumService;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import m.l.lynx.svs.api.BDXBridgeLynxServiceDownGrade;
import m.l.lynx.svs.api.LynxServiceDummy;

/* loaded from: classes43.dex */
public class DowngradeImplManager {
    public Map<String, ServiceProvider> downgradeImplMap = new ConcurrentHashMap();
    public Map<String, Object> staticDowngradeImplCache = new ConcurrentHashMap();
    public final Map<String, String> componentsMap = new ConcurrentHashMap();
    public final Set<String> downgradeComponents = Collections.synchronizedSet(new HashSet());
    public final Set<String> staticDowngradeNotExistSet = Collections.synchronizedSet(new HashSet());

    /* loaded from: classes12.dex */
    public static class SingleInstanceHolder {
        public static final DowngradeImplManager INSTANCE = new DowngradeImplManager();
    }

    public static DowngradeImplManager getInstance() {
        return SingleInstanceHolder.INSTANCE;
    }

    private <T> T getStaticDowngradeImpl(Class<T> cls) {
        switch (cls.getName().hashCode()) {
            case -2122286756:
                if (cls.getName().equals("com.ss.android.ugc.aweme.location.ILocationInitService")) {
                    T t2 = (T) new LocationInitServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.location.ILocationInitService", t2);
                    return t2;
                }
                break;
            case -2120450731:
                if (cls.getName().equals("com.ss.android.ugc.aweme.music.model.IAwemeMusicHandler")) {
                    T t3 = (T) new AwemeMusicHandlerDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.music.model.IAwemeMusicHandler", t3);
                    return t3;
                }
                break;
            case -2082729518:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.document.api.IDocumentService")) {
                    T t4 = (T) new DocumentServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.document.api.IDocumentService", t4);
                    return t4;
                }
                break;
            case -2072028217:
                if (cls.getName().equals("com.bytedance.jirafast.base.IJIRAService")) {
                    T t5 = (T) new DefaultJIRAService();
                    putStaticDowngradeImplCache("com.bytedance.jirafast.base.IJIRAService", t5);
                    return t5;
                }
                break;
            case -2049562031:
                if (cls.getName().equals("com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService")) {
                    T t6 = (T) new TimerTaskServiceDownGradeImpl();
                    putStaticDowngradeImplCache("com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService", t6);
                    return t6;
                }
                break;
            case -2022025180:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.locallife.IFeedAdsLocalLifeMobService")) {
                    T t7 = (T) new FeedAdsLocalLifeMobServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.locallife.IFeedAdsLocalLifeMobService", t7);
                    return t7;
                }
                break;
            case -2002071954:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.TdiLiteStrategyAPI")) {
                    T t8 = (T) new TdiLiteStrategyAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.TdiLiteStrategyAPI", t8);
                    return t8;
                }
                break;
            case -1988855108:
                if (cls.getName().equals("com.ss.android.ugc.aweme.interfaces.ILiveAdvancedInitOpt")) {
                    T t9 = (T) new LiveAdvancedInitOptDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.interfaces.ILiveAdvancedInitOpt", t9);
                    return t9;
                }
                break;
            case -1982442816:
                if (cls.getName().equals("com.bytedance.android.xr.group.IVoipService")) {
                    T t10 = (T) new VoipServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xr.group.IVoipService", t10);
                    return t10;
                }
                break;
            case -1980112181:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility$IFactory")) {
                    T t11 = (T) new ISearchDynamicAbility.DefaultFactory();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility$IFactory", t11);
                    return t11;
                }
                break;
            case -1975772510:
                if (cls.getName().equals("m.l.lynx.svs.api.IBDXBridgeLynxService")) {
                    T t12 = (T) new BDXBridgeLynxServiceDownGrade();
                    putStaticDowngradeImplCache("m.l.lynx.svs.api.IBDXBridgeLynxService", t12);
                    return t12;
                }
                break;
            case -1971258211:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.NoiseLiveCallbackAPI")) {
                    T t13 = (T) new NoiseLiveCallbackAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.NoiseLiveCallbackAPI", t13);
                    return t13;
                }
                break;
            case -1965764639:
                if (cls.getName().equals("com.bytedance.android.xr.business.rtcmanager.RtcViewProxy")) {
                    T t14 = (T) new RtcViewProxyEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xr.business.rtcmanager.RtcViewProxy", t14);
                    return t14;
                }
                break;
            case -1960212981:
                if (cls.getName().equals("com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService")) {
                    T t15 = (T) new AddCompilationHelperDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService", t15);
                    return t15;
                }
                break;
            case -1951440285:
                if (cls.getName().equals("com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService")) {
                    T t16 = (T) new DefaultActivityTopicTabService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService", t16);
                    return t16;
                }
                break;
            case -1948969083:
                if (cls.getName().equals("com.bytedance.ies.security.deeplink.IDebugSkipDeeplinkSecurityService")) {
                    T t17 = (T) new EmptyDebugSkipDeeplinkSecurityServiceImpl();
                    putStaticDowngradeImplCache("com.bytedance.ies.security.deeplink.IDebugSkipDeeplinkSecurityService", t17);
                    return t17;
                }
                break;
            case -1935019322:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feature.api.SmartByteBenchService")) {
                    T t18 = (T) new SmartByteBenchServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feature.api.SmartByteBenchService", t18);
                    return t18;
                }
                break;
            case -1932420942:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorService")) {
                    T t19 = (T) new LandPageInterceptorServiceDownGrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorService", t19);
                    return t19;
                }
                break;
            case -1921311182:
                if (cls.getName().equals("com.ss.android.ugc.aweme.longervideo.IXiGuaGuideService")) {
                    T t20 = (T) new DefaultXiGuaGuideService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.longervideo.IXiGuaGuideService", t20);
                    return t20;
                }
                break;
            case -1917570800:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.plugin.service.IPluginLocalCheck")) {
                    T t21 = (T) new PluginLocalCheckDefault();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.plugin.service.IPluginLocalCheck", t21);
                    return t21;
                }
                break;
            case -1909214602:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordService")) {
                    T t22 = (T) new AudioRecordServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordService", t22);
                    return t22;
                }
                break;
            case -1891048851:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.ColorShiftAPI")) {
                    T t23 = (T) new ColorShiftAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.ColorShiftAPI", t23);
                    return t23;
                }
                break;
            case -1886784005:
                if (cls.getName().equals("com.bytedance.android.xr.xrsdk_api.base.user.IXrUserActiveCallback")) {
                    T t24 = (T) new XrUserActiveCallbackEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xr.xrsdk_api.base.user.IXrUserActiveCallback", t24);
                    return t24;
                }
                break;
            case -1886780188:
                if (cls.getName().equals("com.bytedance.ies.android.rifle.initializer.IBaseConfig")) {
                    return (T) new BaseConfigDowngrade();
                }
                break;
            case -1882254261:
                if (cls.getName().equals("com.bytedance.novel.utils.IFlavorCompatService")) {
                    T t25 = (T) new FlavorCompatServiceDowngrade();
                    putStaticDowngradeImplCache("com.bytedance.novel.utils.IFlavorCompatService", t25);
                    return t25;
                }
                break;
            case -1865931821:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.beauty.IBeautyValueChangeService")) {
                    T t26 = (T) new BeautyValueChangeServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.beauty.IBeautyValueChangeService", t26);
                    return t26;
                }
                break;
            case -1863477916:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService")) {
                    T t27 = (T) new IDanmakuServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService", t27);
                    return t27;
                }
                break;
            case -1859502304:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VideoSuperResolutionAPI")) {
                    T t28 = (T) new VideoSuperResolutionAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VideoSuperResolutionAPI", t28);
                    return t28;
                }
                break;
            case -1850420664:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.service.IIMCoreService")) {
                    T t29 = (T) new DefaultIMCoreService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.service.IIMCoreService", t29);
                    return t29;
                }
                break;
            case -1819458174:
                if (cls.getName().equals("com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantLayerFactory")) {
                    T t30 = (T) new PendantLayerFactoryDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantLayerFactory", t30);
                    return t30;
                }
                break;
            case -1816007461:
                if (cls.getName().equals("com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager")) {
                    T t31 = (T) new AlienationStateManagerDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager", t31);
                    return t31;
                }
                break;
            case -1788325683:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VideoSRRaisrAPI")) {
                    T t32 = (T) new VideoSRRaisrAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VideoSRRaisrAPI", t32);
                    return t32;
                }
                break;
            case -1753842266:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ml.api.SmartCDNRankService")) {
                    T t33 = (T) new SmartCDNRankServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ml.api.SmartCDNRankService", t33);
                    return t33;
                }
                break;
            case -1748441402:
                if (cls.getName().equals("com.ss.android.ugc.quota.IBDNetworkTagConfig")) {
                    T t34 = (T) new BDNetworkTagConfigDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.quota.IBDNetworkTagConfig", t34);
                    return t34;
                }
                break;
            case -1689796830:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.NoiseLiveAPI")) {
                    T t35 = (T) new NoiseLiveAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.NoiseLiveAPI", t35);
                    return t35;
                }
                break;
            case -1680501902:
                if (cls.getName().equals("com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppMessageService")) {
                    T t36 = (T) new MiniAppMessageDowngradeService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppMessageService", t36);
                    return t36;
                }
                break;
            case -1679295022:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.service.ICSBBoxService")) {
                    T t37 = (T) new CSBBoxDefaultService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.service.ICSBBoxService", t37);
                    return t37;
                }
                break;
            case -1676701535:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.rank.IContextTargetAdService")) {
                    T t38 = (T) new ContextTargetAdServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.rank.IContextTargetAdService", t38);
                    return t38;
                }
                break;
            case -1665237004:
                if (cls.getName().equals("com.ss.android.ugc.aweme.lab.inner.service.IHistoryService")) {
                    T t39 = (T) new HistoryServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.lab.inner.service.IHistoryService", t39);
                    return t39;
                }
                break;
            case -1645103051:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.settings.IFetchSettingService")) {
                    T t40 = (T) new FetchSettingServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.settings.IFetchSettingService", t40);
                    return t40;
                }
                break;
            case -1624334826:
                if (cls.getName().equals("com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService")) {
                    T t41 = (T) new IMusicExternalServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService", t41);
                    return t41;
                }
                break;
            case -1614766624:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VqscoreLiveCallbackAPI")) {
                    T t42 = (T) new VqscoreLiveCallbackAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VqscoreLiveCallbackAPI", t42);
                    return t42;
                }
                break;
            case -1606699208:
                if (cls.getName().equals("com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher")) {
                    T t43 = (T) new SocialGameLauncherDowngradeService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.ISocialGameLauncher", t43);
                    return t43;
                }
                break;
            case -1600162924:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService")) {
                    T t44 = (T) new IFeedAdHybridDataPreloadServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService", t44);
                    return t44;
                }
                break;
            case -1580118619:
                if (cls.getName().equals("com.ss.android.ugc.aweme.aweme_luckydog_api.ICampaignShakeService")) {
                    T t45 = (T) new CampaignShakeServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.aweme_luckydog_api.ICampaignShakeService", t45);
                    return t45;
                }
                break;
            case -1557737553:
                if (cls.getName().equals("com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService")) {
                    T t46 = (T) new RewardedAdFeedServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService", t46);
                    return t46;
                }
                break;
            case -1555425231:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.feed.service.IHotsoonFeedMobService")) {
                    T t47 = (T) new HotsoonFeedMobServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.feed.service.IHotsoonFeedMobService", t47);
                    return t47;
                }
                break;
            case -1543234637:
                if (cls.getName().equals("com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter")) {
                    T t48 = (T) new FusionCoinAdapterDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter", t48);
                    return t48;
                }
                break;
            case -1526305897:
                if (cls.getName().equals("com.bytedance.timon.network.api.ITimonWebViewBasicService")) {
                    T t49 = (T) new EmptyTimonWebViewBasicServiceImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.network.api.ITimonWebViewBasicService", t49);
                    return t49;
                }
                break;
            case -1505831438:
                if (cls.getName().equals("com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService")) {
                    T t50 = (T) new DowngradePendantTypeServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService", t50);
                    return t50;
                }
                break;
            case -1501542287:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.knowledge.api.IKnowledgeService")) {
                    T t51 = (T) new KnowledgeServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.knowledge.api.IKnowledgeService", t51);
                    return t51;
                }
                break;
            case -1496781406:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.book_api.IBookService")) {
                    T t52 = (T) new BookServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.book_api.IBookService", t52);
                    return t52;
                }
                break;
            case -1494693547:
                if (cls.getName().equals("com.ss.android.ugc.aweme.download.component_api.service.IDownloadService")) {
                    T t53 = (T) new DownloadServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.download.component_api.service.IDownloadService", t53);
                    return t53;
                }
                break;
            case -1489251235:
                if (cls.getName().equals("com.ss.android.ugc.aweme.task.business.IBizTaskService")) {
                    T t54 = (T) new BizTaskServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.task.business.IBizTaskService", t54);
                    return t54;
                }
                break;
            case -1462546109:
                if (cls.getName().equals("com.ss.android.ugc.aweme.setting.services.IVerifyActionManager")) {
                    T t55 = (T) new DefaultVerifyActionManager();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.setting.services.IVerifyActionManager", t55);
                    return t55;
                }
                break;
            case -1455527265:
                if (cls.getName().equals("com.bytedance.locallife.tempo2.debug.api.ITempoTagShowService")) {
                    T t56 = (T) new DefaultTempoTagShowService();
                    putStaticDowngradeImplCache("com.bytedance.locallife.tempo2.debug.api.ITempoTagShowService", t56);
                    return t56;
                }
                break;
            case -1423874434:
                if (cls.getName().equals("com.ss.android.ugc.aweme.log.ToolsLogService")) {
                    T t57 = (T) new ToolsLogServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.log.ToolsLogService", t57);
                    return t57;
                }
                break;
            case -1419735749:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance_protection_business_api.parental_platform.service.IParentalPlatformBusinessService")) {
                    T t58 = (T) new ParentalPlatformBusinessServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance_protection_business_api.parental_platform.service.IParentalPlatformBusinessService", t58);
                    return t58;
                }
                break;
            case -1381469460:
                if (cls.getName().equals("com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService")) {
                    T t59 = (T) new CampaignPendantAndDialogServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService", t59);
                    return t59;
                }
                break;
            case -1381034643:
                if (cls.getName().equals("com.bytedance.android.gamecp_business_api.service.IBusinessInnerService")) {
                    T t60 = (T) new BusinessInnerServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.android.gamecp_business_api.service.IBusinessInnerService", t60);
                    return t60;
                }
                break;
            case -1364971920:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VideoOCLSRAPI")) {
                    T t61 = (T) new VideoOCLSRAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VideoOCLSRAPI", t61);
                    return t61;
                }
                break;
            case -1363137090:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService")) {
                    T t62 = (T) new DefaultCubeServiceImpl();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService", t62);
                    return t62;
                }
                break;
            case -1346684514:
                if (cls.getName().equals("com.ss.android.ugc.aweme.main.landing.boot.interceptor.LandingStrategyProvider")) {
                    T t63 = (T) new DefaultLandingStrategyProviderImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.main.landing.boot.interceptor.LandingStrategyProvider", t63);
                    return t63;
                }
                break;
            case -1342536936:
                if (cls.getName().equals("com.bytedance.nita.INitaConfigService")) {
                    T t64 = (T) new NitaConfigServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.nita.INitaConfigService", t64);
                    return t64;
                }
                break;
            case -1317882728:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VideoSRLutDspAPI")) {
                    T t65 = (T) new VideoSRLutDspAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VideoSRLutDspAPI", t65);
                    return t65;
                }
                break;
            case -1314636330:
                if (cls.getName().equals("com.bytedance.android.xr.xrsdk_api.base.ws.IXrWsMsgDispatcher")) {
                    T t66 = (T) new XrWsMsgDispatcherEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xr.xrsdk_api.base.ws.IXrWsMsgDispatcher", t66);
                    return t66;
                }
                break;
            case -1292055660:
                if (cls.getName().equals("com.bytedance.timon.douyin.INetTransService")) {
                    T t67 = (T) new NetTransEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.douyin.INetTransService", t67);
                    return t67;
                }
                break;
            case -1286297499:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService")) {
                    T t68 = (T) new DefaultPadPIPService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService", t68);
                    return t68;
                }
                break;
            case -1266406491:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService")) {
                    T t69 = (T) new HtsAccountSwitchServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService", t69);
                    return t69;
                }
                break;
            case -1255148166:
                if (cls.getName().equals("com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService")) {
                    T t70 = (T) new AwemeJingXuanServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService", t70);
                    return t70;
                }
                break;
            case -1248360499:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy")) {
                    T t71 = (T) new HomepageBackStrategyEmpty();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy", t71);
                    return t71;
                }
                break;
            case -1234330575:
                if (cls.getName().equals("com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService")) {
                    T t72 = (T) new DefaultPortingService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService", t72);
                    return t72;
                }
                break;
            case -1230972817:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService")) {
                    T t73 = (T) new ToolsTemplateServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService", t73);
                    return t73;
                }
                break;
            case -1205351241:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.api.ITeenCreationService")) {
                    T t74 = (T) new TeenCreationServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.api.ITeenCreationService", t74);
                    return t74;
                }
                break;
            case -1170781839:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.ISmartVideoAnchorService")) {
                    T t75 = (T) new SmartVideoAnchorServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.ISmartVideoAnchorService", t75);
                    return t75;
                }
                break;
            case -1168600802:
                if (cls.getName().equals("com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService")) {
                    T t76 = (T) new CampaignBaseServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService", t76);
                    return t76;
                }
                break;
            case -1139302695:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commerce.service.ICommerceService")) {
                    T t77 = (T) new CommerceServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commerce.service.ICommerceService", t77);
                    return t77;
                }
                break;
            case -1117009069:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.api.ITeenXBridgeService")) {
                    T t78 = (T) new TeenXBridgeServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.api.ITeenXBridgeService", t78);
                    return t78;
                }
                break;
            case -1114081933:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.core.api.shop.IHotsoonApiParamsService")) {
                    T t79 = (T) new HotsoonApiParamsDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.core.api.shop.IHotsoonApiParamsService", t79);
                    return t79;
                }
                break;
            case -1109888699:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.bottombar.IAdSuggestWordService")) {
                    T t80 = (T) new AdSuggestWordServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.bottombar.IAdSuggestWordService", t80);
                    return t80;
                }
                break;
            case -1098470164:
                if (cls.getName().equals("com.ss.ugc.android.cachalot.api.ICachalotInner")) {
                    T t81 = (T) new CachalotInnerDefault();
                    putStaticDowngradeImplCache("com.ss.ugc.android.cachalot.api.ICachalotInner", t81);
                    return t81;
                }
                break;
            case -1095571356:
                if (cls.getName().equals("com.ss.android.sdk.webview.di.IMainServiceProvider")) {
                    T t82 = (T) new MainServiceProviderDefualt();
                    putStaticDowngradeImplCache("com.ss.android.sdk.webview.di.IMainServiceProvider", t82);
                    return t82;
                }
                break;
            case -1088566414:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService")) {
                    T t83 = (T) new FlameServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService", t83);
                    return t83;
                }
                break;
            case -1085267478:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageService")) {
                    T t84 = (T) new IHomepageServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageService", t84);
                    return t84;
                }
                break;
            case -1077200566:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.AdaptiveGradingAPI")) {
                    T t85 = (T) new AdaptiveGradingAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.AdaptiveGradingAPI", t85);
                    return t85;
                }
                break;
            case -1075302972:
                if (cls.getName().equals("com.ss.android.ugc.pendant.IPendantConfig")) {
                    T t86 = (T) new PendantConfigDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.pendant.IPendantConfig", t86);
                    return t86;
                }
                break;
            case -1060693999:
                if (cls.getName().equals("com.bytedance.ug.sdk.lucky.service.popup.IPopUpService")) {
                    T t87 = (T) new PopUpServiceDownGradeImpl();
                    putStaticDowngradeImplCache("com.bytedance.ug.sdk.lucky.service.popup.IPopUpService", t87);
                    return t87;
                }
                break;
            case -1060147572:
                if (cls.getName().equals("com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider")) {
                    T t88 = (T) new LuckyDogServiceProviderDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider", t88);
                    return t88;
                }
                break;
            case -1045050299:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService")) {
                    T t89 = (T) new CouponServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService", t89);
                    return t89;
                }
                break;
            case -1029263236:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService")) {
                    T t90 = (T) new AdViewPreloadServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService", t90);
                    return t90;
                }
                break;
            case -1024464597:
                if (cls.getName().equals("com.bytedance.android.xferrari.network.IXQHostNetworkManager")) {
                    T t91 = (T) new XQHostNetworkEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xferrari.network.IXQHostNetworkManager", t91);
                    return t91;
                }
                break;
            case -1017653560:
                if (cls.getName().equals("com.ss.android.ugc.pendant.IPendantFactory")) {
                    T t92 = (T) new PendantFactoryDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.pendant.IPendantFactory", t92);
                    return t92;
                }
                break;
            case -983081991:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.test.test_util.IIMUserUCMigrateDebug")) {
                    T t93 = (T) new IMUserUCMigrateDebugDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.test.test_util.IIMUserUCMigrateDebug", t93);
                    return t93;
                }
                break;
            case -924463720:
                if (cls.getName().equals("com.ss.android.ugc.aweme.story.api.IStoryService")) {
                    T t94 = (T) new StoryServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.story.api.IStoryService", t94);
                    return t94;
                }
                break;
            case -921002732:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.notice.api.ITeenNoticeService")) {
                    T t95 = (T) new TeenNoticeServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.notice.api.ITeenNoticeService", t95);
                    return t95;
                }
                break;
            case -909760372:
                if (cls.getName().equals("com.ss.ugc.android.cachalot.common.CachalotCardDataType")) {
                    T t96 = (T) new DefaultFactory();
                    putStaticDowngradeImplCache("com.ss.ugc.android.cachalot.common.CachalotCardDataType", t96);
                    return t96;
                }
                break;
            case -892718263:
                if (cls.getName().equals("com.benchmark.IBTCHSlardar")) {
                    T t97 = (T) new BHSlardarDowngrade();
                    putStaticDowngradeImplCache("com.benchmark.IBTCHSlardar", t97);
                    return t97;
                }
                break;
            case -888070215:
                if (cls.getName().equals("com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameHostDownLoadService")) {
                    T t98 = (T) new MiniGameHostDownLoadServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameHostDownLoadService", t98);
                    return t98;
                }
                break;
            case -884425869:
                if (cls.getName().equals("com.ss.android.ugc.aweme.music.service.IMusicService")) {
                    T t99 = (T) new MusicServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.music.service.IMusicService", t99);
                    return t99;
                }
                break;
            case -876880018:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pad_api.profile.IPadUIService")) {
                    T t100 = (T) new IPadUIServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.pad_api.profile.IPadUIService", t100);
                    return t100;
                }
                break;
            case -871033003:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadTrainService")) {
                    T t101 = (T) new SmartVirtualPreloadTrainServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadTrainService", t101);
                    return t101;
                }
                break;
            case -868882467:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.api.ICommonSearchService")) {
                    T t102 = (T) new SearchServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.api.ICommonSearchService", t102);
                    return t102;
                }
                break;
            case -853885006:
                if (cls.getName().equals("com.ss.android.ugc.aweme.setting.services.IPushSettingManager")) {
                    T t103 = (T) new DefaultPushSettingManager();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.setting.services.IPushSettingManager", t103);
                    return t103;
                }
                break;
            case -837691745:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ad.comment.service.IAdCommentSearchMobService")) {
                    T t104 = (T) new AdCommentSearchMobServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ad.comment.service.IAdCommentSearchMobService", t104);
                    return t104;
                }
                break;
            case -824581630:
                if (cls.getName().equals("com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestService")) {
                    T t105 = (T) new IDanmakuTestServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestService", t105);
                    return t105;
                }
                break;
            case -810007728:
                if (cls.getName().equals("com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils")) {
                    T t106 = (T) new XrRtcServiceUtilsEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils", t106);
                    return t106;
                }
                break;
            case -807759562:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService")) {
                    T t107 = (T) new DefaultSearchSmartTaskService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService", t107);
                    return t107;
                }
                break;
            case -773168944:
                if (cls.getName().equals("com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider")) {
                    T t108 = (T) new DefaultLegoTaskProviderImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider", t108);
                    return t108;
                }
                break;
            case -772536237:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService")) {
                    T t109 = (T) new TeenModeServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService", t109);
                    return t109;
                }
                break;
            case -767436525:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VideoBrightAPI")) {
                    T t110 = (T) new VideoBrightAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VideoBrightAPI", t110);
                    return t110;
                }
                break;
            case -757369727:
                if (cls.getName().equals("com.ss.android.ugc.aweme.draft.model.DraftUpdateService")) {
                    T t111 = (T) new DraftUpdateServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.draft.model.DraftUpdateService", t111);
                    return t111;
                }
                break;
            case -757161414:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.biz.api.IIMBizService")) {
                    T t112 = (T) new IMBizServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.biz.api.IIMBizService", t112);
                    return t112;
                }
                break;
            case -750925047:
                if (cls.getName().equals("com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi")) {
                    T t113 = (T) new RouteMonitorDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi", t113);
                    return t113;
                }
                break;
            case -735675311:
                if (cls.getName().equals("com.bytedance.novel.open_novel_api.service.INovelHomepageService")) {
                    T t114 = (T) new DefaultNovelHomepageService();
                    putStaticDowngradeImplCache("com.bytedance.novel.open_novel_api.service.INovelHomepageService", t114);
                    return t114;
                }
                break;
            case -734659778:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService")) {
                    T t115 = (T) new DefaultUIServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService", t115);
                    return t115;
                }
                break;
            case -713629314:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.rank.IDetailFeedSearchRankDepend")) {
                    T t116 = (T) new DefaultDetailFeedSearchRankSearchRankDepend();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.rank.IDetailFeedSearchRankDepend", t116);
                    return t116;
                }
                break;
            case -711080622:
                if (cls.getName().equals("com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper")) {
                    T t117 = (T) new FlowerRouterOpenHelperDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper", t117);
                    return t117;
                }
                break;
            case -707368300:
                if (cls.getName().equals("com.ss.android.ugc.aweme.port.in.IFestivalService")) {
                    T t118 = (T) new DowngradeFestivalServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.port.in.IFestivalService", t118);
                    return t118;
                }
                break;
            case -706028711:
                if (cls.getName().equals("com.ss.android.ugc.aweme.modeo.IModeoInit")) {
                    T t119 = (T) new ModeoImitDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.modeo.IModeoInit", t119);
                    return t119;
                }
                break;
            case -703329023:
                if (cls.getName().equals("com.fackbook.drawee.IDraweeConfigOutService")) {
                    return (T) new DraweeConfigOutServiceDowngrade();
                }
                break;
            case -700207644:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.service.IAdQuickModuleViewProvider")) {
                    T t120 = (T) new AdQuickModuleViewProviderDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.service.IAdQuickModuleViewProvider", t120);
                    return t120;
                }
                break;
            case -615658185:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ml.api.SmartTrainService")) {
                    T t121 = (T) new SmartTrainServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ml.api.SmartTrainService", t121);
                    return t121;
                }
                break;
            case -607424883:
                if (cls.getName().equals("com.ss.android.ugc.customactivityoncrash_base.ICustomActivityOnCrashService")) {
                    T t122 = (T) new DefaultCustomActivityOnCrashService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.customactivityoncrash_base.ICustomActivityOnCrashService", t122);
                    return t122;
                }
                break;
            case -597745565:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ml.api.SmartByteNNService")) {
                    T t123 = (T) new SmartByteNNServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ml.api.SmartByteNNService", t123);
                    return t123;
                }
                break;
            case -596148806:
                if (cls.getName().equals("com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil")) {
                    T t124 = (T) new IAVInternalFamiliarUtilDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil", t124);
                    return t124;
                }
                break;
            case -570979083:
                if (cls.getName().equals("com.bytedance.pia.core.spi.api.IPiaConfigTask")) {
                    T t125 = (T) new ConfigTask();
                    putStaticDowngradeImplCache("com.bytedance.pia.core.spi.api.IPiaConfigTask", t125);
                    return t125;
                }
                break;
            case -557478961:
                if (cls.getName().equals("com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService")) {
                    T t126 = (T) new LVTServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService", t126);
                    return t126;
                }
                break;
            case -556677612:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.service.IIMMessageSplitService")) {
                    T t127 = (T) new DefaultExternalMessageSplitService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.service.IIMMessageSplitService", t127);
                    return t127;
                }
                break;
            case -549838689:
                if (cls.getName().equals("com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory")) {
                    T t128 = (T) new LayoutHelperFactory.Stub();
                    putStaticDowngradeImplCache("com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory", t128);
                    return t128;
                }
                break;
            case -546525545:
                if (cls.getName().equals("com.ss.android.ugc.aweme.local_test.services.openplatform.IMiniGameLocalService")) {
                    T t129 = (T) new DefaultMiniGameLocalImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.local_test.services.openplatform.IMiniGameLocalService", t129);
                    return t129;
                }
                break;
            case -540069432:
                if (cls.getName().equals("com.ss.ugc.android.cachalot.core.container.ContainerCore$Factory")) {
                    T t130 = (T) new ContainerCore.Stub();
                    putStaticDowngradeImplCache("com.ss.ugc.android.cachalot.core.container.ContainerCore$Factory", t130);
                    return t130;
                }
                break;
            case -539986555:
                if (cls.getName().equals("com.benchmark.IBTCHApplog")) {
                    T t131 = (T) new BHApplogDowngrade();
                    putStaticDowngradeImplCache("com.benchmark.IBTCHApplog", t131);
                    return t131;
                }
                break;
            case -447085346:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService")) {
                    T t132 = (T) new HotsoonDraftServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService", t132);
                    return t132;
                }
                break;
            case -436964178:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.search.api.ISearchService")) {
                    T t133 = (T) new SpeechServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.search.api.ISearchService", t133);
                    return t133;
                }
                break;
            case -426268003:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.novelapi.INovelService")) {
                    T t134 = (T) new NovelServiceDummyImpl();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.novelapi.INovelService", t134);
                    return t134;
                }
                break;
            case -425791920:
                if (cls.getName().equals("com.ss.android.common.util.INetworkUtilsConfigService")) {
                    T t135 = (T) new NetworkUtilsConfigServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.common.util.INetworkUtilsConfigService", t135);
                    return t135;
                }
                break;
            case -423215179:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor")) {
                    T t136 = (T) new PluginTriggerMonitorDowngrade();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor", t136);
                    return t136;
                }
                break;
            case -415730111:
                if (cls.getName().equals("com.bytedance.ies.abmock.sync.config.IInitSyncConfig")) {
                    return (T) new InitSyncConfigDefault();
                }
                break;
            case -414853446:
                if (cls.getName().equals("com.ss.android.ugc.aweme.luckycat.ILuckyCatService")) {
                    T t137 = (T) new LuckyCatServiceDummy();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.luckycat.ILuckyCatService", t137);
                    return t137;
                }
                break;
            case -378288955:
                if (cls.getName().equals("com.bytedance.android.ug.legacy.api.IUGUndertakeService")) {
                    T t138 = (T) new UGUndertakeServiceDowngrade();
                    putStaticDowngradeImplCache("com.bytedance.android.ug.legacy.api.IUGUndertakeService", t138);
                    return t138;
                }
                break;
            case -350046469:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.ISearchHandler")) {
                    return (T) new SearchHandlerImpl();
                }
                break;
            case -339376448:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.ISearchRankService")) {
                    T t139 = (T) new SearchRankServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.ISearchRankService", t139);
                    return t139;
                }
                break;
            case -338797404:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.watermark.IWaterMarkService")) {
                    T t140 = (T) new WaterMarkServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.watermark.IWaterMarkService", t140);
                    return t140;
                }
                break;
            case -336112860:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService")) {
                    T t141 = (T) new ComplianceBusinessServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService", t141);
                    return t141;
                }
                break;
            case -323309453:
                if (cls.getName().equals("com.ss.android.ugc.aweme.goldbooster_api.entrance.IEntranceDataSource")) {
                    T t142 = (T) new DowngradeEntranceDataSourceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.goldbooster_api.entrance.IEntranceDataSource", t142);
                    return t142;
                }
                break;
            case -320917640:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.api.account.ITeenAccountInfoService")) {
                    T t143 = (T) new TeenAccountInfoServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.api.account.ITeenAccountInfoService", t143);
                    return t143;
                }
                break;
            case -302593784:
                if (cls.getName().equals("com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline$IFactory")) {
                    T t144 = (T) new RenderPipeline.DefaultFactory();
                    putStaticDowngradeImplCache("com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipeline$IFactory", t144);
                    return t144;
                }
                break;
            case -277823689:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.feed.follow.service.IFollowUIService")) {
                    T t145 = (T) new FollowUIDefaultService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.feed.follow.service.IFollowUIService", t145);
                    return t145;
                }
                break;
            case -268819570:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.evil.debug.api.ITempoTagShowService")) {
                    T t146 = (T) new com.bytedance.ies.ugc.aweme.evil.debug.api.p013default.DefaultTempoTagShowService();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.evil.debug.api.ITempoTagShowService", t146);
                    return t146;
                }
                break;
            case -268569559:
                if (cls.getName().equals("com.bytedance.timon.foundation.interfaces.IEventMonitor")) {
                    T t147 = (T) new EventMonitorDowngradeImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.foundation.interfaces.IEventMonitor", t147);
                    return t147;
                }
                break;
            case -265451667:
                if (cls.getName().equals("com.bytedance.dux.drawable.api.IDoubleColorInitConfigService")) {
                    T t148 = (T) new DoubleColorInitConfigServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.dux.drawable.api.IDoubleColorInitConfigService", t148);
                    return t148;
                }
                break;
            case -257684497:
                if (cls.getName().equals("com.bytedance.ug.sdk.lucky.service.motion.IMotionService")) {
                    T t149 = (T) new MotionServiceDownGradeImpl();
                    putStaticDowngradeImplCache("com.bytedance.ug.sdk.lucky.service.motion.IMotionService", t149);
                    return t149;
                }
                break;
            case -257254226:
                if (cls.getName().equals("com.ss.ugc.android.cachalot.core.monitor.CachalotEvent$IService")) {
                    T t150 = (T) new CachalotEvent.Stub();
                    putStaticDowngradeImplCache("com.ss.ugc.android.cachalot.core.monitor.CachalotEvent$IService", t150);
                    return t150;
                }
                break;
            case -237521545:
                if (cls.getName().equals("com.ss.android.ugc.aweme.detail.c2recommend.IC2RecommendService")) {
                    T t151 = (T) new C2RecommendServiceDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.detail.c2recommend.IC2RecommendService", t151);
                    return t151;
                }
                break;
            case -229074492:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService")) {
                    T t152 = (T) new AwemeHotsoonServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService", t152);
                    return t152;
                }
                break;
            case -228506742:
                if (cls.getName().equals("com.bytedance.android.xferrari.toast.IXQToast")) {
                    T t153 = (T) new XQToastEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xferrari.toast.IXQToast", t153);
                    return t153;
                }
                break;
            case -209874636:
                if (cls.getName().equals("com.ss.android.ugc.aweme.loki.ILokiService")) {
                    T t154 = (T) new LokiServiceFallbackImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.loki.ILokiService", t154);
                    return t154;
                }
                break;
            case -198174397:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.core.api.sidebar.IHotsoonSidebarService")) {
                    T t155 = (T) new HotsoonSidebarServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.core.api.sidebar.IHotsoonSidebarService", t155);
                    return t155;
                }
                break;
            case -195055300:
                if (cls.getName().equals("com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService")) {
                    T t156 = (T) new MentionFeedServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService", t156);
                    return t156;
                }
                break;
            case -183084925:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.story.IAVStoryProxyService")) {
                    T t157 = (T) new AVStoryProxyServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.story.IAVStoryProxyService", t157);
                    return t157;
                }
                break;
            case -177870657:
                if (cls.getName().equals("com.benchmark.IBTCHNetTag")) {
                    T t158 = (T) new BHNetTagDowngrade();
                    putStaticDowngradeImplCache("com.benchmark.IBTCHNetTag", t158);
                    return t158;
                }
                break;
            case -176940257:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.social.api.IHtsSocialService")) {
                    T t159 = (T) new HtsSocialServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.social.api.IHtsSocialService", t159);
                    return t159;
                }
                break;
            case -166380543:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.SitiAPI")) {
                    T t160 = (T) new SitiAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.SitiAPI", t160);
                    return t160;
                }
                break;
            case -151376924:
                if (cls.getName().equals("com.ss.android.ugc.aweme.share.IUgScreenshotShareService")) {
                    T t161 = (T) new UgScreenshotShareServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.share.IUgScreenshotShareService", t161);
                    return t161;
                }
                break;
            case -139129493:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment")) {
                    T t162 = (T) new PluginInstallLoadExperimentDefault();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment", t162);
                    return t162;
                }
                break;
            case -130657778:
                if (cls.getName().equals("com.ss.android.ugc.aweme.tools.AVApi")) {
                    T t163 = (T) new AVApiDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.tools.AVApi", t163);
                    return t163;
                }
                break;
            case -112964090:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.detailfeed.api.ITeenDetailFeedService")) {
                    T t164 = (T) new TeenDetailFeedServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.detailfeed.api.ITeenDetailFeedService", t164);
                    return t164;
                }
                break;
            case -100843759:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService")) {
                    T t165 = (T) new AntiAddictionMaskServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService", t165);
                    return t165;
                }
                break;
            case -98133502:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commerce.service.preload.IShopAnchorPreload")) {
                    T t166 = (T) new ShopAnchorPreloadDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commerce.service.preload.IShopAnchorPreload", t166);
                    return t166;
                }
                break;
            case -96552233:
                if (cls.getName().equals("com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperatorGenerator")) {
                    T t167 = (T) new DowngradeOperatorGenerator();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperatorGenerator", t167);
                    return t167;
                }
                break;
            case -96371599:
                if (cls.getName().equals("com.bytedance.ies.beat.IBeatInitConfigProvider")) {
                    return (T) new BeatInitConfigProviderDowngrade();
                }
                break;
            case -85178318:
                if (cls.getName().equals("com.bytedance.timon.network.api.service.INetTransDetectService")) {
                    T t168 = (T) new NetTransDetectServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.network.api.service.INetTransDetectService", t168);
                    return t168;
                }
                break;
            case -57997492:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feed.ILoadDownloadModelInfo")) {
                    T t169 = (T) new LoadDownloadModelInfoDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feed.ILoadDownloadModelInfo", t169);
                    return t169;
                }
                break;
            case -52183774:
                if (cls.getName().equals("com.bytedance.timon.network.api.ITimonWebViewHookService")) {
                    T t170 = (T) new EmptyWebviewHookServiceTimon();
                    putStaticDowngradeImplCache("com.bytedance.timon.network.api.ITimonWebViewHookService", t170);
                    return t170;
                }
                break;
            case -50977177:
                if (cls.getName().equals("com.ss.android.ugc.aweme.profile.favorites.IFavoritesService")) {
                    T t171 = (T) new FavoritesServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.profile.favorites.IFavoritesService", t171);
                    return t171;
                }
                break;
            case -47388782:
                if (cls.getName().equals("com.ss.android.ugc.aweme.o.pip.OIPiPService")) {
                    T t172 = (T) new OPiPServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.o.pip.OIPiPService", t172);
                    return t172;
                }
                break;
            case -15892700:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.evil.debug.api.IModulesCollectorService")) {
                    T t173 = (T) new DefaultModulesCollectorService();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.evil.debug.api.IModulesCollectorService", t173);
                    return t173;
                }
                break;
            case -13586913:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider")) {
                    T t174 = (T) new IFeedAdComponentPreloadProviderDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider", t174);
                    return t174;
                }
                break;
            case 21584753:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.IPrivacyDialogManagerService")) {
                    T t175 = (T) new PrivacyDialogManagerEmptyService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.IPrivacyDialogManagerService", t175);
                    return t175;
                }
                break;
            case 21702994:
                if (cls.getName().equals("com.ss.ugc.android.editor.components.base.api.IAlbumService")) {
                    T t176 = (T) new DefaultAlbumService();
                    putStaticDowngradeImplCache("com.ss.ugc.android.editor.components.base.api.IAlbumService", t176);
                    return t176;
                }
                break;
            case 26004728:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.HydraHDRAPI")) {
                    T t177 = (T) new HydraHDRAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.HydraHDRAPI", t177);
                    return t177;
                }
                break;
            case 31558049:
                if (cls.getName().equals("com.ss.android.ugc.aweme.lab.inner.service.IShakeSwitchVideoService")) {
                    T t178 = (T) new ShakeSwitchVideoImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.lab.inner.service.IShakeSwitchVideoService", t178);
                    return t178;
                }
                break;
            case 34008366:
                if (cls.getName().equals("com.ss.android.ugc.aweme.newhubble.ability.IAbilityManagerFactory")) {
                    T t179 = (T) new AbilityManagerFactoryDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.newhubble.ability.IAbilityManagerFactory", t179);
                    return t179;
                }
                break;
            case 39042808:
                if (cls.getName().equals("com.bytedance.dux.api.IDuxEmojiService")) {
                    T t180 = (T) new DuxEmojiServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.dux.api.IDuxEmojiService", t180);
                    return t180;
                }
                break;
            case 40272405:
                if (cls.getName().equals("com.bytedance.android.xferrari.network.XQCall")) {
                    T t181 = (T) new XQCallEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xferrari.network.XQCall", t181);
                    return t181;
                }
                break;
            case 49204930:
                if (cls.getName().equals("com.ss.android.ugc.aweme.lab.inner.service.IMusicDislikeService")) {
                    T t182 = (T) new MusicDislikeServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.lab.inner.service.IMusicDislikeService", t182);
                    return t182;
                }
                break;
            case 69297680:
                if (cls.getName().equals("com.ss.android.ugc.aweme.location.ILaunchTimeProviderService")) {
                    T t183 = (T) new LaunchTimeProviderDefualtService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.location.ILaunchTimeProviderService", t183);
                    return t183;
                }
                break;
            case 78879280:
                if (cls.getName().equals("com.bytedance.android.xferrari.toast.IXQToastApi")) {
                    T t184 = (T) new XQToastApiEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xferrari.toast.IXQToastApi", t184);
                    return t184;
                }
                break;
            case 83816909:
                if (cls.getName().equals("com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService")) {
                    T t185 = (T) new DisclosureDetectionEmptyService();
                    putStaticDowngradeImplCache("com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService", t185);
                    return t185;
                }
                break;
            case 84587809:
                if (cls.getName().equals("com.ss.android.ugc.aweme.lab.inner.service.IResumePlayService")) {
                    T t186 = (T) new ResumePlayImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.lab.inner.service.IResumePlayService", t186);
                    return t186;
                }
                break;
            case 87343796:
                if (cls.getName().equals("com.benchmark.IBTCHConfiguration")) {
                    T t187 = (T) new BTCHConfigDowngrade();
                    putStaticDowngradeImplCache("com.benchmark.IBTCHConfiguration", t187);
                    return t187;
                }
                break;
            case 111142315:
                if (cls.getName().equals("com.ss.android.ugc.aweme.lab.inner.service.IVisionSearchLabService")) {
                    T t188 = (T) new VisionSearchServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.lab.inner.service.IVisionSearchLabService", t188);
                    return t188;
                }
                break;
            case 117442327:
                if (cls.getName().equals("com.ss.android.ugc.aweme.image.ImageTemplateService")) {
                    T t189 = (T) new ImageTemplateServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.image.ImageTemplateService", t189);
                    return t189;
                }
                break;
            case 126860504:
                if (cls.getName().equals("com.ss.android.ugc.aweme.innerpush.api.IInnerPushService")) {
                    T t190 = (T) new DefaultInnerPushService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.innerpush.api.IInnerPushService", t190);
                    return t190;
                }
                break;
            case 128063043:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService")) {
                    T t191 = (T) new AntiAddictionServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService", t191);
                    return t191;
                }
                break;
            case 137751139:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feed.danmaku.IDanmakuConfigInit")) {
                    T t192 = (T) new IDanmakuConfigInit.DanmakuConfigInitDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feed.danmaku.IDanmakuConfigInit", t192);
                    return t192;
                }
                break;
            case 163017647:
                if (cls.getName().equals("com.ss.android.ugc.awemepushapi.IPushApi")) {
                    T t193 = (T) new PushApiDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.awemepushapi.IPushApi", t193);
                    return t193;
                }
                break;
            case 166148813:
                if (cls.getName().equals("com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService")) {
                    T t194 = (T) new MiniAppSoLoadDowngradeService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService", t194);
                    return t194;
                }
                break;
            case 166364084:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider")) {
                    T t195 = (T) new AdPreloadViewProviderDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider", t195);
                    return t195;
                }
                break;
            case 169908045:
                if (cls.getName().equals("com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService")) {
                    T t196 = (T) new DefaultInteractivePlayableService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService", t196);
                    return t196;
                }
                break;
            case 170996726:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.smart.feature.ISearchSmartFeatureService")) {
                    T t197 = (T) new DefaultSearchSmartFeatureService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.smart.feature.ISearchSmartFeatureService", t197);
                    return t197;
                }
                break;
            case 174990420:
                if (cls.getName().equals("com.bytedance.timon.foundation.interfaces.IExceptionMonitor")) {
                    T t198 = (T) new ExceptionMonitorImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.foundation.interfaces.IExceptionMonitor", t198);
                    return t198;
                }
                break;
            case 176888700:
                if (cls.getName().equals("com.bytedance.timon.douyin.IUITrackerUserService")) {
                    T t199 = (T) new UITrackerUserEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.douyin.IUITrackerUserService", t199);
                    return t199;
                }
                break;
            case 186203506:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.plugin.service.IPluginSoLoadExperiment")) {
                    T t200 = (T) new PluginSoLoadExperimentDefault();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.plugin.service.IPluginSoLoadExperiment", t200);
                    return t200;
                }
                break;
            case 204698949:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService")) {
                    T t201 = (T) new DefaultPadHomepageGridService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService", t201);
                    return t201;
                }
                break;
            case 216203106:
                if (cls.getName().equals("com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService")) {
                    T t202 = (T) new DataAssistantServiceDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService", t202);
                    return t202;
                }
                break;
            case 225036552:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.ByteStreamHDAPI")) {
                    T t203 = (T) new ByteStreamHDDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.ByteStreamHDAPI", t203);
                    return t203;
                }
                break;
            case 226934154:
                if (cls.getName().equals("com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory")) {
                    T t204 = (T) new DefaultIAlbumComponentImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory", t204);
                    return t204;
                }
                break;
            case 237010739:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ad.preload.IPreloadAdWebHelper")) {
                    T t205 = (T) new DefaultPreloadAdWebHelper();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ad.preload.IPreloadAdWebHelper", t205);
                    return t205;
                }
                break;
            case 269556408:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.feed.follow.service.IHtsFollowFeedService")) {
                    T t206 = (T) new HtsFollowFeedServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.feed.follow.service.IHtsFollowFeedService", t206);
                    return t206;
                }
                break;
            case 276506138:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService")) {
                    T t207 = (T) new DefaultPadImageMonitorService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService", t207);
                    return t207;
                }
                break;
            case 283237408:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService")) {
                    T t208 = (T) new DefaultCommonUserService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService", t208);
                    return t208;
                }
                break;
            case 295720072:
                if (cls.getName().equals("com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService")) {
                    T t209 = (T) new XrtcJsbServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService", t209);
                    return t209;
                }
                break;
            case 310989435:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService")) {
                    T t210 = (T) new TeenModeBusinessServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService", t210);
                    return t210;
                }
                break;
            case 315142144:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.sdk.firego.IIMFireGoService")) {
                    T t211 = (T) new DefaultIMFireGoService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.sdk.firego.IIMFireGoService", t211);
                    return t211;
                }
                break;
            case 316936864:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService")) {
                    T t212 = (T) new SearchAdCCRDowngradeServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService", t212);
                    return t212;
                }
                break;
            case 331201467:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.service.IAdFeedVideoShrink")) {
                    T t213 = (T) new AdFeedVideoShrinkDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.service.IAdFeedVideoShrink", t213);
                    return t213;
                }
                break;
            case 338776356:
                if (cls.getName().equals("com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService")) {
                    T t214 = (T) new MobVisualServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService", t214);
                    return t214;
                }
                break;
            case 340750265:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.template.IImuseTemplateService")) {
                    T t215 = (T) new ImuseTemplateServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.template.IImuseTemplateService", t215);
                    return t215;
                }
                break;
            case 385923827:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService")) {
                    T t216 = (T) new TeenModeEnterOptServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.guide.ITeenModeEnterOptService", t216);
                    return t216;
                }
                break;
            case 402541669:
                if (cls.getName().equals("com.ss.android.ugc.awemepushapi.IRewardInnerPushService")) {
                    T t217 = (T) new RewardInnerPushServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.awemepushapi.IRewardInnerPushService", t217);
                    return t217;
                }
                break;
            case 421547254:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feedliveshare.api.service.FlsStateProviderService")) {
                    T t218 = (T) new DefaultStateProviderServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feedliveshare.api.service.FlsStateProviderService", t218);
                    return t218;
                }
                break;
            case 429234800:
                if (cls.getName().equals("com.ss.android.ugc.aweme.detail.hubble.IC2HubbleInnerFeedService")) {
                    T t219 = (T) new com.ss.android.ugc.aweme.detail.hubble.C2RecommendServiceDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.detail.hubble.IC2HubbleInnerFeedService", t219);
                    return t219;
                }
                break;
            case 437708184:
                if (cls.getName().equals("com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService")) {
                    T t220 = (T) new RulerBusinessEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService", t220);
                    return t220;
                }
                break;
            case 440733840:
                if (cls.getName().equals("com.bytedance.ies.android.rifle.IRifleAdConfig")) {
                    return (T) new RifleAdConfigDowngrade();
                }
                break;
            case 444255774:
                if (cls.getName().equals("com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule$IFactory")) {
                    T t221 = (T) new IModule.DefaultFactory();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule$IFactory", t221);
                    return t221;
                }
                break;
            case 461099302:
                if (cls.getName().equals("com.ss.android.ugc.appdownload.api.service.IAppDownloadService")) {
                    T t222 = (T) new AppDownloadServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.appdownload.api.service.IAppDownloadService", t222);
                    return t222;
                }
                break;
            case 477254501:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VqscoreLiveAPI")) {
                    T t223 = (T) new VqscoreLiveAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VqscoreLiveAPI", t223);
                    return t223;
                }
                break;
            case 490677210:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.common.ICommonSearchService")) {
                    T t224 = (T) new DownGradeECSearchService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.common.ICommonSearchService", t224);
                    return t224;
                }
                break;
            case 501025197:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.IExternalService")) {
                    T t225 = (T) new ExternalServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.IExternalService", t225);
                    return t225;
                }
                break;
            case 505870447:
                if (cls.getName().equals("com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService")) {
                    T t226 = (T) new ToolsDetailRouteServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService", t226);
                    return t226;
                }
                break;
            case 520088603:
                if (cls.getName().equals("com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory")) {
                    T t227 = (T) new NewPendantFactoryDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory", t227);
                    return t227;
                }
                break;
            case 521924950:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService")) {
                    T t228 = (T) new DefaultManageRoomService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService", t228);
                    return t228;
                }
                break;
            case 524166580:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.service.IMFlavorService")) {
                    T t229 = (T) new IMFlavorDefaultService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.service.IMFlavorService", t229);
                    return t229;
                }
                break;
            case 527493429:
                if (cls.getName().equals("com.bytedance.android.xrsdk.api.sdk.IXrRingToneService")) {
                    T t230 = (T) new XrRingToneServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xrsdk.api.sdk.IXrRingToneService", t230);
                    return t230;
                }
                break;
            case 528747650:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService")) {
                    T t231 = (T) new TeenAccountServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService", t231);
                    return t231;
                }
                break;
            case 535462097:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feedliveshare.api.viewmodel.IFeedShareViewModel")) {
                    T t232 = (T) new DefaultFeedShareViewModel();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feedliveshare.api.viewmodel.IFeedShareViewModel", t232);
                    return t232;
                }
                break;
            case 567859681:
                if (cls.getName().equals("com.bytedance.dux.api.IDuxComponentService")) {
                    T t233 = (T) new DuxComponentServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.dux.api.IDuxComponentService", t233);
                    return t233;
                }
                break;
            case 594965633:
                if (cls.getName().equals("com.ss.android.ugc.pendant.demo.IPendantTest")) {
                    T t234 = (T) new PendantTestEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.pendant.demo.IPendantTest", t234);
                    return t234;
                }
                break;
            case 597646317:
                if (cls.getName().equals("com.minigame.merge.miniapp.cloudminigame.base.IBatManManger")) {
                    T t235 = (T) new BatmanManagerDowngradeImpl();
                    putStaticDowngradeImplCache("com.minigame.merge.miniapp.cloudminigame.base.IBatManManger", t235);
                    return t235;
                }
                break;
            case 598617163:
                if (cls.getName().equals("com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService")) {
                    T t236 = (T) new DefaultOpenPlatformDevelopModeService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService", t236);
                    return t236;
                }
                break;
            case 616852116:
                if (cls.getName().equals("com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService")) {
                    T t237 = (T) new CoinFriendDiggTaskDefaultService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService", t237);
                    return t237;
                }
                break;
            case 619531874:
                if (cls.getName().equals("com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi")) {
                    T t238 = (T) new XrConfigFetchApiEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi", t238);
                    return t238;
                }
                break;
            case 628556450:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService")) {
                    T t239 = (T) new PrivacyDialogBusinessEmptyService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.privacy_dialog.business.IPrivacyDialogBusinessService", t239);
                    return t239;
                }
                break;
            case 632905848:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService")) {
                    T t240 = (T) new PadBottomTabServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService", t240);
                    return t240;
                }
                break;
            case 634505157:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.report.IReportService")) {
                    T t241 = (T) new ReportServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.report.IReportService", t241);
                    return t241;
                }
                break;
            case 640444788:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.test.test_util.IIMGrowthDebug")) {
                    T t242 = (T) new IMGrowthDebugDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.test.test_util.IIMGrowthDebug", t242);
                    return t242;
                }
                break;
            case 641119813:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService")) {
                    T t243 = (T) new com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService", t243);
                    return t243;
                }
                break;
            case 642369832:
                if (cls.getName().equals("com.bytedance.ies.web.jsbridge2.IJsBridge2Config")) {
                    return (T) new JsBridge2ConfigDefault();
                }
                break;
            case 643478078:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.feed.IAdFeedSearchBarMobService")) {
                    T t244 = (T) new AdFeedSearchBarMobServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.feed.IAdFeedSearchBarMobService", t244);
                    return t244;
                }
                break;
            case 667544776:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.api.ITeenHomepageService")) {
                    T t245 = (T) new TeenHomepageServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.api.ITeenHomepageService", t245);
                    return t245;
                }
                break;
            case 682082159:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VqscoreProcessCallbackAPI")) {
                    T t246 = (T) new VqscoreProcessCallbackAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VqscoreProcessCallbackAPI", t246);
                    return t246;
                }
                break;
            case 685095210:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pad_api.multi_screen.ec.IECSplitService")) {
                    T t247 = (T) new IECSplitServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.pad_api.multi_screen.ec.IECSplitService", t247);
                    return t247;
                }
                break;
            case 690131681:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pad_api.mob.IPadPageLoadMobDelegateService")) {
                    T t248 = (T) new DefaultPadPageLoadMobDelegateService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.pad_api.mob.IPadPageLoadMobDelegateService", t248);
                    return t248;
                }
                break;
            case 697685437:
                if (cls.getName().equals("com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard$IFactory")) {
                    T t249 = (T) new CachalotCard.DefaultFactory();
                    putStaticDowngradeImplCache("com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard$IFactory", t249);
                    return t249;
                }
                break;
            case 708334181:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeResourceService")) {
                    T t250 = (T) new TeenModeResourceServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeResourceService", t250);
                    return t250;
                }
                break;
            case 730292072:
                if (cls.getName().equals("com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService")) {
                    T t251 = (T) new XrtcSdkServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService", t251);
                    return t251;
                }
                break;
            case 753514383:
                if (cls.getName().equals("com.bytedance.android.xferrari.effect.api.IXQBeautyApi")) {
                    T t252 = (T) new XQBeautyApiEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xferrari.effect.api.IXQBeautyApi", t252);
                    return t252;
                }
                break;
            case 760684664:
                if (cls.getName().equals("com.bytedance.geckox.AppSettingsManager$IGeckoAppSettings")) {
                    T t253 = (T) new GeckoAppSettingsServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.geckox.AppSettingsManager$IGeckoAppSettings", t253);
                    return t253;
                }
                break;
            case 783034037:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feed.model.IProtobufAwemeVideoDecodeInvoker")) {
                    T t254 = (T) new ProtobufAwemeVideoDecodeDefaultInvoker();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feed.model.IProtobufAwemeVideoDecodeInvoker", t254);
                    return t254;
                }
                break;
            case 793875143:
                if (cls.getName().equals("com.bytedance.timon.douyin.IUITrackerService")) {
                    T t255 = (T) new UITrackerEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.douyin.IUITrackerService", t255);
                    return t255;
                }
                break;
            case 796521242:
                if (cls.getName().equals("com.ss.android.ugc.aweme.homepage.tab.top.ISpecialContentViewModify")) {
                    T t256 = (T) new DefaultISpecialContentViewModifyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.homepage.tab.top.ISpecialContentViewModify", t256);
                    return t256;
                }
                break;
            case 800642807:
                if (cls.getName().equals("com.bytedance.timonbase.ITMLifecycleService")) {
                    T t257 = (T) new TimonLifecycleServiceDowngradeImp();
                    putStaticDowngradeImplCache("com.bytedance.timonbase.ITMLifecycleService", t257);
                    return t257;
                }
                break;
            case 823048330:
                if (cls.getName().equals("com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer")) {
                    T t258 = (T) new PoiPreloadServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer", t258);
                    return t258;
                }
                break;
            case 823090321:
                if (cls.getName().equals("com.ss.android.ugc.route_monitor.api.IRouteLazyConfig")) {
                    T t259 = (T) new RouteLazyConfigEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.route_monitor.api.IRouteLazyConfig", t259);
                    return t259;
                }
                break;
            case 830335291:
                if (cls.getName().equals("com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend")) {
                    T t260 = (T) new SocialCameraEditDependDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend", t260);
                    return t260;
                }
                break;
            case 845166963:
                if (cls.getName().equals("com.bytedance.squirtle.security.route.api.ITrafficShield")) {
                    T t261 = (T) new TrafficShieldDowngrade();
                    putStaticDowngradeImplCache("com.bytedance.squirtle.security.route.api.ITrafficShield", t261);
                    return t261;
                }
                break;
            case 848491617:
                if (cls.getName().equals("com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService")) {
                    T t262 = (T) new ICastInnerServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService", t262);
                    return t262;
                }
                break;
            case 851946393:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.feed.service.IHotsoonFeedService")) {
                    T t263 = (T) new HotsoonFeedServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.feed.service.IHotsoonFeedService", t263);
                    return t263;
                }
                break;
            case 870047165:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService")) {
                    T t264 = (T) new ParentalPlatformServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService", t264);
                    return t264;
                }
                break;
            case 877331534:
                if (cls.getName().equals("com.ss.android.ugc.aweme.lab.IDouLabService")) {
                    T t265 = (T) new DefaultDouLabService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.lab.IDouLabService", t265);
                    return t265;
                }
                break;
            case 885632920:
                if (cls.getName().equals("com.bytedance.geckox.IGeckoLowStorageConfig")) {
                    T t266 = (T) new GeckoLowStorageConfigDefault();
                    putStaticDowngradeImplCache("com.bytedance.geckox.IGeckoLowStorageConfig", t266);
                    return t266;
                }
                break;
            case 908196424:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.homepage.api.services.IEyeProtectionService")) {
                    T t267 = (T) new EyeProtectionServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.homepage.api.services.IEyeProtectionService", t267);
                    return t267;
                }
                break;
            case 922519942:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.NoiseDetectCallbackAPI")) {
                    T t268 = (T) new NoiseDetectCallbackAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.NoiseDetectCallbackAPI", t268);
                    return t268;
                }
                break;
            case 924031944:
                if (cls.getName().equals("com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService")) {
                    T t269 = (T) new TimerSceneServiceDownGradeImpl();
                    putStaticDowngradeImplCache("com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService", t269);
                    return t269;
                }
                break;
            case 928637270:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService")) {
                    T t270 = (T) new DefaultSearchSmartPagingService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService", t270);
                    return t270;
                }
                break;
            case 941303398:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.ISearchService")) {
                    T t271 = (T) new DownGradeSearchService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.ISearchService", t271);
                    return t271;
                }
                break;
            case 954576646:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.network.NetworkCommonParams$INetworkCommonParams")) {
                    T t272 = (T) new NetworkCommonParams.Default();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.network.NetworkCommonParams$INetworkCommonParams", t272);
                    return t272;
                }
                break;
            case 961674288:
                if (cls.getName().equals("com.ss.android.ugc.aweme.sticker.IRecommendStickerCardService")) {
                    T t273 = (T) new DefaultRecommendStickerCardService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.sticker.IRecommendStickerCardService", t273);
                    return t273;
                }
                break;
            case 962231784:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken$IProvider")) {
                    T t274 = (T) new SearchServiceToken.DefaultProvider();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken$IProvider", t274);
                    return t274;
                }
                break;
            case 973502065:
                if (cls.getName().equals("com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi")) {
                    T t275 = (T) new XrAppEnvApiEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi", t275);
                    return t275;
                }
                break;
            case 977494770:
                if (cls.getName().equals("com.ss.android.ugc.aweme.live.ILiveFilterTopLive")) {
                    T t276 = (T) new LiveFilterTopLiveDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.live.ILiveFilterTopLive", t276);
                    return t276;
                }
                break;
            case 1008920291:
                if (cls.getName().equals("com.ss.android.ugc.aweme.lab.inner.service.IRapidPositionService")) {
                    T t277 = (T) new RapidPositionImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.lab.inner.service.IRapidPositionService", t277);
                    return t277;
                }
                break;
            case 1014566064:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment")) {
                    T t278 = (T) new PluginExperimentDefault();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment", t278);
                    return t278;
                }
                break;
            case 1017830282:
                if (cls.getName().equals("com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi")) {
                    T t279 = (T) new IXrUserApiEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi", t279);
                    return t279;
                }
                break;
            case 1027671391:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.feed.service.IHsvFeedRefreshStatistics")) {
                    T t280 = (T) new HsvFeedRefreshStatisticsDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.feed.service.IHsvFeedRefreshStatistics", t280);
                    return t280;
                }
                break;
            case 1044485708:
                if (cls.getName().equals("com.ss.android.ugc.aweme.qiaofu.IQiaofuService")) {
                    T t281 = (T) new QiaofuServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.qiaofu.IQiaofuService", t281);
                    return t281;
                }
                break;
            case 1053771019:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.NoiseDetectAPI")) {
                    T t282 = (T) new NoiseDetectAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.NoiseDetectAPI", t282);
                    return t282;
                }
                break;
            case 1062645553:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.sse.common.SseBusinessDataType")) {
                    T t283 = (T) new com.ss.android.ugc.aweme.search.sse.common.DefaultFactory();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.sse.common.SseBusinessDataType", t283);
                    return t283;
                }
                break;
            case 1076198995:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pay.service.IPayService")) {
                    return (T) new EmptyPayService();
                }
                break;
            case 1096855660:
                if (cls.getName().equals("com.ss.android.ugc.aweme.setting.services.IDouLabHelper")) {
                    T t284 = (T) new DefaultDouLabHelper();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.setting.services.IDouLabHelper", t284);
                    return t284;
                }
                break;
            case 1127668523:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feed.IFeedSlideMobService")) {
                    T t285 = (T) new FeedSlideMobDefaultImp();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feed.IFeedSlideMobService", t285);
                    return t285;
                }
                break;
            case 1127805601:
                if (cls.getName().equals("com.ss.android.ugc.aweme.local_test.LocalTestApi")) {
                    T t286 = (T) new LocalTest.DefaultLocalTestService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.local_test.LocalTestApi", t286);
                    return t286;
                }
                break;
            case 1131888645:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService")) {
                    T t287 = (T) new DefaultPadLongVideoTabService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService", t287);
                    return t287;
                }
                break;
            case 1141291340:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService")) {
                    T t288 = (T) new ComplianceSettingsServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService", t288);
                    return t288;
                }
                break;
            case 1156138633:
                if (cls.getName().equals("com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantAvoidService")) {
                    T t289 = (T) new PendantAvoidDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantAvoidService", t289);
                    return t289;
                }
                break;
            case 1159930051:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.ColorHistAPI")) {
                    T t290 = (T) new ColorHistAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.ColorHistAPI", t290);
                    return t290;
                }
                break;
            case 1164032055:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService")) {
                    T t291 = (T) new RulerServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService", t291);
                    return t291;
                }
                break;
            case 1168158867:
                if (cls.getName().equals("com.ss.android.ugc.aweme.projectscreen_api.api.ICastService")) {
                    T t292 = (T) new ICastServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.projectscreen_api.api.ICastService", t292);
                    return t292;
                }
                break;
            case 1184083658:
                if (cls.getName().equals("com.ss.android.portrait.api.IAppPortraitInitialize")) {
                    T t293 = (T) new AppPortraitInitializeDefault();
                    putStaticDowngradeImplCache("com.ss.android.portrait.api.IAppPortraitInitialize", t293);
                    return t293;
                }
                break;
            case 1193951105:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService")) {
                    T t294 = (T) new SmartCommentPreloadTrainServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService", t294);
                    return t294;
                }
                break;
            case 1236771238:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService")) {
                    T t295 = (T) new TeenCreationRecordServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService", t295);
                    return t295;
                }
                break;
            case 1240659274:
                if (cls.getName().equals("com.ss.android.ugc.pendant.safe_zone.IPendantSafeZoneService")) {
                    T t296 = (T) new PendantSafeZoneServiceDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.pendant.safe_zone.IPendantSafeZoneService", t296);
                    return t296;
                }
                break;
            case 1244792465:
                if (cls.getName().equals("com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend")) {
                    T t297 = (T) new XGroundPlayerDepend.DefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend", t297);
                    return t297;
                }
                break;
            case 1255521271:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadTrainService")) {
                    T t298 = (T) new SmartProfilePreloadTrainServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadTrainService", t298);
                    return t298;
                }
                break;
            case 1257969879:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.feed.service.IHsvLaunchStatistics")) {
                    T t299 = (T) new HsvLaunchStatisticsDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.feed.service.IHsvLaunchStatistics", t299);
                    return t299;
                }
                break;
            case 1260672350:
                if (cls.getName().equals("com.bytedance.android.xrsdk.api.ab.IXrtcAbService")) {
                    T t300 = (T) new XrtcAbServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xrsdk.api.ab.IXrtcAbService", t300);
                    return t300;
                }
                break;
            case 1275874404:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.albumfeed.api.ITeenAlbumService")) {
                    T t301 = (T) new TeenAlbumServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.albumfeed.api.ITeenAlbumService", t301);
                    return t301;
                }
                break;
            case 1308582146:
                if (cls.getName().equals("com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend")) {
                    T t302 = (T) new SocialCameraRecordDependDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend", t302);
                    return t302;
                }
                break;
            case 1309034040:
                if (cls.getName().equals("com.bytedance.timon.foundation.interfaces.IStore")) {
                    T t303 = (T) new SPStoreImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.foundation.interfaces.IStore", t303);
                    return t303;
                }
                break;
            case 1312967210:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService")) {
                    T t304 = (T) new com.ss.android.ugc.aweme.teen.homepage.api.services.SpeechServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService", t304);
                    return t304;
                }
                break;
            case 1325245580:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService")) {
                    T t305 = (T) new HangoutServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService", t305);
                    return t305;
                }
                break;
            case 1346968802:
                if (cls.getName().equals("com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishService")) {
                    T t306 = (T) new ToolsPublishServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishService", t306);
                    return t306;
                }
                break;
            case 1357480588:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feedliveshare.api.viewmodel.IFeedShareCommandViewModel")) {
                    T t307 = (T) new DefaultFeedShareCommandViewModel();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feedliveshare.api.viewmodel.IFeedShareCommandViewModel", t307);
                    return t307;
                }
                break;
            case 1358477422:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.social.IVideoComposerService")) {
                    T t308 = (T) new DefaultVideoComposerService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.social.IVideoComposerService", t308);
                    return t308;
                }
                break;
            case 1376179009:
                if (cls.getName().equals("com.bytedance.timon.scenecontext.api.ISceneContextService")) {
                    T t309 = (T) new SceneContextEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.scenecontext.api.ISceneContextService", t309);
                    return t309;
                }
                break;
            case 1383289288:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService")) {
                    T t310 = (T) new DefaultSearchSmartMobService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService", t310);
                    return t310;
                }
                break;
            case 1397196767:
                if (cls.getName().equals("com.ss.android.ugc.aweme.rank.api.search.ISearchAsyncParamManager")) {
                    T t311 = (T) new DefaultSearchAsyncParamManagerImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.rank.api.search.ISearchAsyncParamManager", t311);
                    return t311;
                }
                break;
            case 1406324460:
                if (cls.getName().equals("com.bytedance.timon.foundation.interfaces.IAppLog")) {
                    T t312 = (T) new AppLogImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.foundation.interfaces.IAppLog", t312);
                    return t312;
                }
                break;
            case 1409956465:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt")) {
                    T t313 = (T) new DefaultFeedConfigExtImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt", t313);
                    return t313;
                }
                break;
            case 1420069191:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.ISearchServiceAttendant")) {
                    T t314 = (T) new DownGradeSearchService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.ISearchServiceAttendant", t314);
                    return t314;
                }
                break;
            case 1444083653:
                if (cls.getName().equals("com.ss.android.ugc.aweme.local_test.services.openplatform.IMiniGameReflectService")) {
                    T t315 = (T) new DefaultMiniGameReflectImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.local_test.services.openplatform.IMiniGameReflectService", t315);
                    return t315;
                }
                break;
            case 1450097963:
                if (cls.getName().equals("com.ss.android.ugc.aweme.sdk.IWalletMainProxy")) {
                    T t316 = (T) new WalletMainProxyDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.sdk.IWalletMainProxy", t316);
                    return t316;
                }
                break;
            case 1452840555:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService")) {
                    T t317 = (T) new ShopAnchorServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService", t317);
                    return t317;
                }
                break;
            case 1461596397:
                if (cls.getName().equals("com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2")) {
                    T t318 = (T) new WebViewModuleFilterServiceV2EmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2", t318);
                    return t318;
                }
                break;
            case 1468378976:
                if (cls.getName().equals("com.bytedance.router.ISmartRouterConfig")) {
                    return (T) new SmartRouterConfigDefault();
                }
                break;
            case 1476771971:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.ByteStreamHDCallbackAPI")) {
                    T t319 = (T) new ByteStreamHDCallbackAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.ByteStreamHDCallbackAPI", t319);
                    return t319;
                }
                break;
            case 1513106673:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.log.IAdLogBasicService")) {
                    T t320 = (T) new AdLogBasicService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.log.IAdLogBasicService", t320);
                    return t320;
                }
                break;
            case 1515762939:
                if (cls.getName().equals("com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig")) {
                    return (T) new ABMockInitConfigDefault();
                }
                break;
            case 1515765290:
                if (cls.getName().equals("com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService")) {
                    T t321 = (T) new NetWorkControlServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.compliance.api.services.network.INetWorkControlService", t321);
                    return t321;
                }
                break;
            case 1519345907:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService")) {
                    T t322 = (T) new DefaultIMBusinessSessionService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService", t322);
                    return t322;
                }
                break;
            case 1539237075:
                if (cls.getName().equals("com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService")) {
                    T t323 = (T) new SocialCameraRuntimeServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService", t323);
                    return t323;
                }
                break;
            case 1557434247:
                if (cls.getName().equals("com.bytedance.ies.ugc.aweme.learning.api.ILearningService")) {
                    T t324 = (T) new LearningServiceDefault();
                    putStaticDowngradeImplCache("com.bytedance.ies.ugc.aweme.learning.api.ILearningService", t324);
                    return t324;
                }
                break;
            case 1569470169:
                if (cls.getName().equals("com.bytedance.ies.android.rifle.initializer.IRifleConfig")) {
                    return (T) new RifleConfigDefault();
                }
                break;
            case 1582865334:
                if (cls.getName().equals("com.bytedance.timon.douyin.IUITrackerRecordService")) {
                    T t325 = (T) new UITrackerRecordEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.douyin.IUITrackerRecordService", t325);
                    return t325;
                }
                break;
            case 1586748783:
                if (cls.getName().equals("com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService")) {
                    T t326 = (T) new XrtcSdkInquireServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService", t326);
                    return t326;
                }
                break;
            case 1597708818:
                if (cls.getName().equals("com.ss.android.ugc.aweme.port.in.IHashTagService")) {
                    T t327 = (T) new HashTagServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.port.in.IHashTagService", t327);
                    return t327;
                }
                break;
            case 1598025891:
                if (cls.getName().equals("com.ss.android.ugc.pendant.mainpage.IPendantOnMainChangeService")) {
                    T t328 = (T) new DowngradePendantOnMainChangeServiceImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.pendant.mainpage.IPendantOnMainChangeService", t328);
                    return t328;
                }
                break;
            case 1606800821:
                if (cls.getName().equals("com.bytedance.locallife.tempo2.debug.api.IModulesCollectorService")) {
                    T t329 = (T) new com.bytedance.locallife.tempo2.debug.api.p014default.DefaultModulesCollectorService();
                    putStaticDowngradeImplCache("com.bytedance.locallife.tempo2.debug.api.IModulesCollectorService", t329);
                    return t329;
                }
                break;
            case 1606968750:
                if (cls.getName().equals("com.ss.android.ugc.aweme.services.composer.IComposerService")) {
                    T t330 = (T) new DefaultComposerService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.services.composer.IComposerService", t330);
                    return t330;
                }
                break;
            case 1627812547:
                if (cls.getName().equals("com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider")) {
                    T t331 = (T) new DefaultByteSyncRegisterImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.specact.pendant.sync.UgDebugButtonViewProvider", t331);
                    return t331;
                }
                break;
            case 1657433858:
                if (cls.getName().equals("com.ss.android.ugc.aweme.teen.api.ITeenSwitchService")) {
                    T t332 = (T) new TeenSwitchServiceEmptyImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.teen.api.ITeenSwitchService", t332);
                    return t332;
                }
                break;
            case 1657737555:
                if (cls.getName().equals("com.ss.android.ugc.aweme.goldbooster_api.ILuckyBagService")) {
                    T t333 = (T) new DowngradeLuckyBagService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.goldbooster_api.ILuckyBagService", t333);
                    return t333;
                }
                break;
            case 1660655893:
                if (cls.getName().equals("com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService")) {
                    T t334 = (T) new ProfileDependentComponentServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService", t334);
                    return t334;
                }
                break;
            case 1675935927:
                if (cls.getName().equals("com.ss.android.ugc.aweme.detail.layermask.ILayerMaskService")) {
                    T t335 = (T) new LayerMaskServiceDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.detail.layermask.ILayerMaskService", t335);
                    return t335;
                }
                break;
            case 1678604719:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.DenoiseAPI")) {
                    T t336 = (T) new DenoiseAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.DenoiseAPI", t336);
                    return t336;
                }
                break;
            case 1713965791:
                if (cls.getName().equals("com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService")) {
                    T t337 = (T) new IMInternalFormatDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService", t337);
                    return t337;
                }
                break;
            case 1719558863:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService")) {
                    T t338 = (T) new RifleAdPreloadServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService", t338);
                    return t338;
                }
                break;
            case 1720079129:
                if (cls.getName().equals("com.bytedance.timon.foundation.interfaces.ILogger")) {
                    T t339 = (T) new AndroidLoggerImpl();
                    putStaticDowngradeImplCache("com.bytedance.timon.foundation.interfaces.ILogger", t339);
                    return t339;
                }
                break;
            case 1738596336:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.MotionSenseAPI")) {
                    T t340 = (T) new MotionSenseAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.MotionSenseAPI", t340);
                    return t340;
                }
                break;
            case 1748654143:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService")) {
                    T t341 = (T) new SearchWidgetServiceFakeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService", t341);
                    return t341;
                }
                break;
            case 1750824020:
                if (cls.getName().equals("com.bytedance.contactsKit.IContactsConfigProvider")) {
                    return (T) new ConfigProviderDowngrade();
                }
                break;
            case 1771368059:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VideoSRLutAPI")) {
                    T t342 = (T) new VideoSRLutAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VideoSRLutAPI", t342);
                    return t342;
                }
                break;
            case 1775605996:
                if (cls.getName().equals("com.bytedance.ies.popviewmanager.IConfigProvider")) {
                    return (T) new com.bytedance.ies.popviewmanager.ConfigProviderDowngrade();
                }
                break;
            case 1779870365:
                if (cls.getName().equals("com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback")) {
                    T t343 = (T) new XrUserQueryCallbackEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback", t343);
                    return t343;
                }
                break;
            case 1790875022:
                if (cls.getName().equals("com.bytedance.bmf_mods_api.VideoBrightCallbackAPI")) {
                    T t344 = (T) new VideoBrightCallBackAPIDefault();
                    putStaticDowngradeImplCache("com.bytedance.bmf_mods_api.VideoBrightCallbackAPI", t344);
                    return t344;
                }
                break;
            case 1795885043:
                if (cls.getName().equals("com.ss.android.ugc.campaign.api.coin.alienation.IBusinessOwnerService")) {
                    T t345 = (T) new BusinessOwnerServiceDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.campaign.api.coin.alienation.IBusinessOwnerService", t345);
                    return t345;
                }
                break;
            case 1813762382:
                if (cls.getName().equals("com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRecordService")) {
                    T t346 = (T) new SocialCameraRecordServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRecordService", t346);
                    return t346;
                }
                break;
            case 1815024096:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feed.core.service.ICommonFeedCoreService")) {
                    T t347 = (T) new CommonFeedDefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feed.core.service.ICommonFeedCoreService", t347);
                    return t347;
                }
                break;
            case 1819746618:
                if (cls.getName().equals("com.bytedance.android.xferrari.effect.api.IXrPerformanceApi")) {
                    T t348 = (T) new XrPerformanceApiEmptyImpl();
                    putStaticDowngradeImplCache("com.bytedance.android.xferrari.effect.api.IXrPerformanceApi", t348);
                    return t348;
                }
                break;
            case 1830943688:
                if (cls.getName().equals("com.ss.android.ugc.aweme.story.api.IStoryRingService")) {
                    T t349 = (T) new StoryRingServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.story.api.IStoryRingService", t349);
                    return t349;
                }
                break;
            case 1907081217:
                if (cls.getName().equals("com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService")) {
                    T t350 = (T) new PangolinAdSdkServiceDowngrade();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService", t350);
                    return t350;
                }
                break;
            case 1965921662:
                if (cls.getName().equals("com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade")) {
                    T t351 = (T) new Stub();
                    putStaticDowngradeImplCache("com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade", t351);
                    return t351;
                }
                break;
            case 1993928235:
                if (cls.getName().equals("com.ss.android.ugc.aweme.commercialize.log.IAdLogService")) {
                    T t352 = (T) new AdLogService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.commercialize.log.IAdLogService", t352);
                    return t352;
                }
                break;
            case 2008361621:
                if (cls.getName().equals("com.ss.android.ugc.aweme.port.in.ICommerceMediaService")) {
                    T t353 = (T) new CommerceMediaServiceDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.port.in.ICommerceMediaService", t353);
                    return t353;
                }
                break;
            case 2028361389:
                if (cls.getName().equals("com.ss.android.ugc.aweme.hotsoon.flame.IFlamePendant")) {
                    T t354 = (T) new FlamePendantDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.hotsoon.flame.IFlamePendant", t354);
                    return t354;
                }
                break;
            case 2074351083:
                if (cls.getName().equals("com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService")) {
                    T t355 = (T) new XGroundService.DefaultImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService", t355);
                    return t355;
                }
                break;
            case 2077766508:
                if (cls.getName().equals("com.ss.android.ugc.aweme.ad.feed.feedback.IAdHintPersonalRecommendService")) {
                    T t356 = (T) new AdHintPersonalRecommendService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.ad.feed.feedback.IAdHintPersonalRecommendService", t356);
                    return t356;
                }
                break;
            case 2078118675:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService")) {
                    T t357 = (T) new DefaultFeedVoipShareService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService", t357);
                    return t357;
                }
                break;
            case 2094200417:
                if (cls.getName().equals("com.ss.android.ugc.aweme.search.smart.common.ISearchSmartPostService")) {
                    T t358 = (T) new DefaultSearchSmartPostService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.search.smart.common.ISearchSmartPostService", t358);
                    return t358;
                }
                break;
            case 2104953546:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feed.IInterceptVideoPlay")) {
                    T t359 = (T) new InterceptVideoPlayDefault();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feed.IInterceptVideoPlay", t359);
                    return t359;
                }
                break;
            case 2120840136:
                if (cls.getName().equals("com.ss.android.ugc.aweme.detail.arch.DetailBackExtension")) {
                    T t360 = (T) new DefaultDetailBackExtensionImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.detail.arch.DetailBackExtension", t360);
                    return t360;
                }
                break;
            case 2133990939:
                if (cls.getName().equals("m.l.lynx.svs.api.ILynxService")) {
                    T t361 = (T) new LynxServiceDummy();
                    putStaticDowngradeImplCache("m.l.lynx.svs.api.ILynxService", t361);
                    return t361;
                }
                break;
            case 2142770196:
                if (cls.getName().equals("com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService")) {
                    T t362 = (T) new DefaultMobService();
                    putStaticDowngradeImplCache("com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService", t362);
                    return t362;
                }
                break;
            case 2142982859:
                if (cls.getName().equals("com.ss.android.ugc.campaign.api.coin.fusion.IFusionNewCoinServiceApi")) {
                    T t363 = (T) new FusionNewCoinServiceDowngradeImpl();
                    putStaticDowngradeImplCache("com.ss.android.ugc.campaign.api.coin.fusion.IFusionNewCoinServiceApi", t363);
                    return t363;
                }
                break;
        }
        this.staticDowngradeNotExistSet.add(cls.getName());
        return null;
    }

    public void downgradeComponent(String str) {
        if (!TextUtils.isEmpty(str) && !this.downgradeComponents.contains(str)) {
            this.downgradeComponents.add(str);
        }
    }

    public boolean isServiceForceDowngrade(Class cls) {
        String str = this.componentsMap.get(cls.getName());
        if (!TextUtils.isEmpty(str)) {
            return this.downgradeComponents.contains(str);
        }
        return false;
    }

    public <T> T getDowngradeImpl(Class<T> cls) {
        String name = cls.getName();
        ServiceProvider serviceProvider = this.downgradeImplMap.get(name);
        if (serviceProvider != null) {
            return (T) serviceProvider.get();
        }
        T t2 = (T) this.staticDowngradeImplCache.get(name);
        if (t2 == null && !this.staticDowngradeNotExistSet.contains(name)) {
            return (T) getStaticDowngradeImpl(cls);
        }
        return t2;
    }

    private void addServiceComponent(String str, String str2) {
        this.componentsMap.put(str, str2);
    }

    private void putStaticDowngradeImplCache(String str, Object obj) {
        this.staticDowngradeImplCache.put(str, obj);
    }

    public <T> void bindDowngradeImpl(Class<T> cls, ServiceProvider<T> serviceProvider) {
        this.downgradeImplMap.put(cls.getName(), serviceProvider);
    }
}
