package kotlin.jvm.internal;

import X.AbstractC19658911p2;
import X.AbstractC19782212Lh;
import X.AbstractC19782412Lj;
import X.AnonymousClass1243;
import X.AnonymousClass1274;
import X.AnonymousClass1296;
import X.AnonymousClass1297;
import X.AnonymousClass1298;
import X.C0CZF;
import X.C0I75;
import X.C0ISK;
import X.C0PLE;
import X.C0WPS;
import X.C0WTU;
import X.C1104730ekG;
import X.C11LM;
import X.C11NB;
import X.C11NV;
import X.C11OA;
import X.C11PN;
import X.C11PW;
import X.C11R4;
import X.C11SL;
import X.C11UM;
import X.C11VE;
import X.C123Q;
import X.C124T;
import X.C124V;
import X.C125C;
import X.C12A1;
import X.C12E6;
import X.C12F3;
import X.C12GW;
import X.C12IV;
import X.C12J1;
import X.C12J3;
import X.C12O4;
import X.C12P0;
import X.C12P1;
import X.C12QW;
import X.C12RQ;
import X.C12TL;
import X.C12W1;
import X.C12WO;
import X.C12YE;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C1881280ywl;
import X.C19526411Kx;
import X.C19547111Sw;
import X.C19548911To;
import X.C19572411b5;
import X.C19575311bY;
import X.C19594711eg;
import X.C19594811eh;
import X.C19602311fu;
import X.C19603111g2;
import X.C19605111gM;
import X.C19605211gN;
import X.C19616411iB;
import X.C19617411iL;
import X.C19641711mG;
import X.C19644211mf;
import X.C19645211mp;
import X.C19669211qh;
import X.C19686611tV;
import X.C19686811tX;
import X.C197347123a;
import X.C197368123v;
import X.C197485128i;
import X.C197521129s;
import X.C19759312Cm;
import X.C19759412Cn;
import X.C19765312Eu;
import X.C19776212Iz;
import X.C19808512Vk;
import X.C19816612Yn;
import X.C19816712Yo;
import X.C19816812Yp;
import X.C19822412aJ;
import X.C19831112bi;
import X.C19854212fR;
import X.C1EWE;
import X.C1GBB;
import X.C20135113je;
import X.C2254751D6w;
import X.C2319031FjG;
import X.C2357811HBg;
import X.C318940CVl;
import X.C405090Fnk;
import X.C407060Fqv;
import X.C826900WPd;
import X.C936210aMS;
import X.InterfaceC1494020os9;
import X.InterfaceC19532011Nb;
import X.InterfaceC19548411Tj;
import X.InterfaceC197469127s;
import X.InterfaceC19762012Dn;
import X.InterfaceC19762112Do;
import X.InterfaceC19830712be;
import X.InterfaceC19830812bf;
import X.InterfaceC19831312bk;
import X.InterfaceC19831512bm;
import X.InterfaceC19832212bt;
import X.InterfaceC19832412bv;
import X.InterfaceC19854112fQ;
import X.InterfaceC19870312i2;
import X.InterfaceC19892912lg;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPWsMessage;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.DownloadOuterService;
import com.bytedance.android.gamecp.business.download.DownloadViewWhiteTestCase;
import com.bytedance.android.gamecp.business.download.GameCenterStrategy;
import com.bytedance.android.gamecp.business.download.InstallTipsManager;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstaller;
import com.bytedance.android.gamecp.business.downloadopt.GameCenterStrategyOpt;
import com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager;
import com.bytedance.android.gamecp.business.gamedetail.page.root.AudienceDetailWhiteBoxTestCase;
import com.bytedance.android.gamecp.business.orderdownload.api.entity.GameOrderDownloadLaunchType;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GameResItem;
import com.bytedance.android.gamecp.business.orderdownload.order.cache.GameOrderTriggerDownloadRecordCacheImpl;
import com.bytedance.android.gamecp.business.orderdownload.order.impl.GameOrderDownloadRealTriggerImpl;
import com.bytedance.android.gamecp.business.orderdownload.order.impl.GlobalGameOrderDownloadCompleteListener;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameCustomOrderItem;
import com.bytedance.android.gamecp.business.orderdownload.order.multistrategy.GameOrderDownloadByClientRecordManager;
import com.bytedance.android.gamecp.business.orderdownload.order.net.impl.GameOrderDownloadNetworkImpl;
import com.bytedance.android.gamecp.business.orderdownload.order.ws.GameOrderDownloadByWebSocketManager;
import com.bytedance.android.gamecp.business.orderdownload.order.ws.impl.GameOrderDownloadByWebSocketImpl;
import com.bytedance.android.gamecp.business.orderdownload.order.ws.impl.GameOrderDownloadWebSocketMessageBackupHandlerImpl;
import com.bytedance.android.gamecp.common.network.networklib.gson.BaseListResponseTypeAdapter;
import com.bytedance.android.gamecp.common.network.networklib.gson.BaseResponseTypeAdapter;
import com.bytedance.android.gamecp.common.network.networklib.gson.EmptyResponseInstanceCreator;
import com.bytedance.android.gamecp.common.network.networklib.gson.ExtraResponseInstanceCreator;
import com.bytedance.android.gamecp.common.network.networklib.gson.ListResponseTypeAdapter;
import com.bytedance.android.gamecp.common.network.networklib.gson.ResponseTypeAdapter;
import com.bytedance.android.gamecp.common.network.networklib.gson.SimpleResponseInstanceCreator;
import com.bytedance.android.gamecp.common.network.networklib.response.ExtraResponse;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.whiteboxtest.GamecpWhiteBoxTester;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.gamecp.hybrid_impl.lynx.AnnieXManager;
import com.bytedance.android.gamecp_business_impl.service.ws.GameWsManager;
import com.bytedance.android.gamecp_business_impl.service.ws.GameWsMessageBasicStrategy;
import com.bytedance.android.gamecp_business_impl.service.ws.GameWsMessageImpl;
import com.bytedance.android.gamecp_business_impl.service.ws.GameWsMessageStickyStrategy;
import com.bytedance.android.gamecp_business_impl.service.ws.cache.GameWsMessageCacheImpl;
import com.bytedance.android.gamecp_business_impl.service.ws.cache.GameWsMessageDiskCache;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolService;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.network.BdpNetRespFilter;
import com.bytedance.bdp.appbase.network.BdpNetVoucherStrategy;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.appbase.settingservice.IBdpSettingService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.auth.CertAuthEntry;
import com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService;
import com.bytedance.caijing.sdk.biz.outerpay.api.CJOuterPayApiService;
import com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService;
import com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.kvstore.CJKVStoreService;
import com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService;
import com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService;
import com.bytedance.caijing.sdk.infra.base.api.ui.ICJHostUIService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.order.OrderDownloadRealTriggerImpl;
import com.bytedance.gamecenter.base.order.cache.TriggerDownloadRecordCacheImpl;
import com.bytedance.gamecenter.base.order.ws.impl.WebSocketMessageBackupHandlerImpl;
import com.bytedance.gamecp.cloudgame_impl.utils.CGLowMemoryProtector;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.experiment.PoiNavigationBarAndHeadImageDelayExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.engine.sc.ipc.SCXMainIpcProvider;
import com.bytedance.ttcjpaysdk.code.common.CJCodeCommon;
import com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonInnerService;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonService;
import com.bytedance.ttcjpaysdk.code.fkm.CJFkm;
import com.bytedance.ttcjpaysdk.code.fkm.api.CJFkmService;
import com.bytedance.ttcjpaysdk.code.fkm.bean.CJFkmDefaultRouteInterceptor;
import com.bytedance.ttcjpaysdk.code.skm.api.CJSkm;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.CJSkmDefaultRouteInterceptor;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.lynx.tasm.base.LLog;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.agilelogger.ALog;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.monitor.DownloadMonitor;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.appdownload.api.AppDownloadServiceManager;
import com.ss.android.ugc.appdownload.impl.AppDownloadServiceDelegate;
import com.ss.android.ugc.appdownload.impl.DownloadMonitorLogSender;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.settings.AccountVcdSwitchUseTPAuthSettings;
import com.ss.android.ugc.aweme.ad.download.AdDownloadService;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService;
import com.ss.android.ugc.aweme.ad.download.settings.DownloadCacheInitOpt;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXGroundContainerProvider;
import com.ss.android.ugc.aweme.ad_xplayer_impl.experiment.AdPushParamsExperiment;
import com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl;
import com.ss.android.ugc.aweme.cjpay.DidCheckControl;
import com.ss.android.ugc.aweme.closefriends.util.MomentLargeFontModeUtil;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.opt.doframe.impl.ECMallDoFrameMessageSendProxy;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.ab.LegouDownloadOptAB;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.ab.LegouDownloadOptConfig;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallDoFrameExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallOptSwitchExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallScrollJitExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallScrollTaskExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallThreadPriorityExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.AdOrderRecordServiceSettings;
import com.ss.android.ugc.aweme.commercialize.applink.AppLinkHelper;
import com.ss.android.ugc.aweme.commercialize.applink.WeChatApi;
import com.ss.android.ugc.aweme.commercialize.pythia.FeedAdPythiaImpl;
import com.ss.android.ugc.aweme.commercialize.pythia.IFeedAdPythiaService;
import com.ss.android.ugc.aweme.commercialize.service.preload.EnableFeedAdBundleCacheAB;
import com.ss.android.ugc.aweme.commercialize.service.preload.EnableFeedTypePreloadAB;
import com.ss.android.ugc.aweme.commercialize.service.preload.FeedAdPythiaPreloadOpt;
import com.ss.android.ugc.aweme.discover.absettings.AmbientScrollDistanceFix;
import com.ss.android.ugc.aweme.discover.absettings.AmbientSwitchTabSetResultContainerFix;
import com.ss.android.ugc.aweme.discover.absettings.AmbientUnreigsterAppBarLayouChangeFix;
import com.ss.android.ugc.aweme.discover.absettings.RefactorResultBlankOffsetSettings;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import com.ss.android.ugc.aweme.download.impl.component_impl.DownloadServiceImpl;
import com.ss.android.ugc.aweme.dsp.download.LunaAPKDownloadStatus;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.guide.frequencycontrol.MiniLunaProfileCardGuideFC;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dux.experiment.DuxComponentRefinedExperiment;
import com.ss.android.ugc.aweme.emoji.experiment.ImAIEmojiExp;
import com.ss.android.ugc.aweme.experiment.AIGCStickerTaskExpireDuration;
import com.ss.android.ugc.aweme.experiment.ANRDownloaderOptAB;
import com.ss.android.ugc.aweme.experiment.DownloaderConfig;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.PopViewInterceptorsDemotionStrategySettings;
import com.ss.android.ugc.aweme.feed.anchor.GamePromoteAnchorCgAB;
import com.ss.android.ugc.aweme.feed.experiment.JXPadAutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestartHintConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.WsExperimentServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.WsMessageServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.WsReportServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.hamlet.api.WorldEngineType;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabBarRefreshSkinThresholdAfterBackgroundExp;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelGuideShow;
import com.ss.android.ugc.aweme.im.abtest.ABBulletCardResetExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImChangePictureReplySetting;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMChatRoomActionBarMemCache;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushBannerFrequencyControlSetting;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMPadLandScopeOptExp;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.local_test.services.cj.ICJAwemeLocalTestService;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.SideBarMiniAppOrGameOptAB;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.android.ugc.aweme.net.NetworkConfigProvider;
import com.ss.android.ugc.aweme.payment.experiment.SeriesMixAwemeNoPreview;
import com.ss.android.ugc.aweme.payment.trace.api.ITraceMonitorApi;
import com.ss.android.ugc.aweme.playlet.experiment.RelatedBarIntoPlayletInnerOptExperiment;
import com.ss.android.ugc.aweme.playlet.feed.bottom.SeriesBarNativeEnable;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.settings.EnterpriseDisableCommerceSettings;
import com.ss.android.ugc.aweme.profile.settings.EnterpriseTransformDynamicSettings;
import com.ss.android.ugc.aweme.profile.settings.HotSortPreloadFixSettings;
import com.ss.android.ugc.aweme.property.AICreationAddOtherPluginResources;
import com.ss.android.ugc.aweme.property.ToolRecordFakeFrameDriveBeauty;
import com.ss.android.ugc.aweme.search.abtest.exp.SearchFilterDumplicateShowFix;
import com.ss.android.ugc.aweme.search.abtest.experiment.RenderUnlockExperiment;
import com.ss.android.ugc.aweme.search.entrance.poi.search.settings.SearchOuterBarCommonLabelEnable;
import com.ss.android.ugc.aweme.services.INetworkConfigProvider;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.EnlargeUploadTimeDurationExp;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.SwitchNetSetting;
import com.ss.android.ugc.aweme.settings.MiniOptConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.update.UpdateGrayApkPreDownloadHelper;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.ab.UpdateColdBootCheckDelayTimeExp;
import com.ss.android.ugc.aweme.update.ab.UpdateDialogCanShowTabListExp;
import com.ss.android.ugc.aweme.update.ab.UpdateDialogStyle;
import com.ss.android.ugc.aweme.update.ab.UpdateDialogStyleSetting;
import com.ss.android.ugc.aweme.update.ab.UpdateJumpInstallSaveVideoToastGravityAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.video.simplayer.legacy.FeedPrerenderBySurfaceDelay;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterRemoveFix;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterSidebarRefresh;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseDropFrameExperiment;
import com.ss.android.ugc.im.fps.ImEnterChatDrawListDetailExperiment;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS127S0201000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AFLambdaS337S0000000_39 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(821);
    public final int $t;

    public static AFLambdaS337S0000000_39 get$arr$(int i) {
        AFLambdaS337S0000000_39 aFLambdaS337S0000000_39 = (AFLambdaS337S0000000_39) arr$.get(i);
        if (aFLambdaS337S0000000_39 != null) {
            return aFLambdaS337S0000000_39;
        }
        arr$.compareAndSet(i, null, new AFLambdaS337S0000000_39(i));
        return (AFLambdaS337S0000000_39) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "openMainPage";
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "openMainPage And success";
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "direct success";
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GameOrderTriggerDownloadRecordCacheImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GameOrderTriggerDownloadRecordCacheImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GameOrderDownloadRealTriggerImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GameWsMessageCacheImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$21(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ImageModelLive.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return TriggerDownloadRecordCacheImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return TriggerDownloadRecordCacheImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return OrderDownloadRealTriggerImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new IEffectNetWorker() { // from class: X.12N1
            @Override // com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker
            public final InputStream execute(EffectRequest effectRequest) throws JSONException, IOException {
                InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
                if (effectRequest != null) {
                    URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(effectRequest.getUrl()));
                    if (uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection != null) {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(1000);
                        httpURLConnection.setRequestMethod(effectRequest.getHttpMethod());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "Content-Type", effectRequest.getContentType());
                        Map<String, String> headers = effectRequest.getHeaders();
                        if (headers != null) {
                            for (Map.Entry<String, String> entry : headers.entrySet()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
                            }
                        }
                        if (Intrinsics.areEqual(effectRequest.getHttpMethod(), "POST")) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "Content-Encoding", "gzip");
                            httpURLConnection.setDoOutput(true);
                            JSONObject jSONObject = new JSONObject();
                            Map<String, Object> params = effectRequest.getParams();
                            Intrinsics.checkNotNullExpressionValue(params, "request.params");
                            for (Map.Entry<String, Object> entry2 : params.entrySet()) {
                                jSONObject.put(entry2.getKey(), entry2.getValue().toString());
                            }
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "params.toString()");
                            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                            outputStream.write(bytes);
                        }
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) != 200 && GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) != 201 && GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) != 202) {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnection);
                        } else {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                        }
                        C1113830eyw.LIZ("EffectNetworker", Intrinsics.stringPlus("code = ", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection))));
                        return inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "DelayJobForCustomPopViewTask is cancelled.";
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "generate coroutines PopViewManagerTask";
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "dequeue is cancelled.";
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "Empty task calls canShowBySync(), something must be wrong.";
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "Empty task calls showPopView(), something must be wrong.";
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "openMainPage";
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "openMainPage And success";
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return "direct success";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS337S0000000_39(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new TTCJPayUtils();
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new AudienceDetailWhiteBoxTestCase();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("micro_game_keva", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new InterfaceC19532011Nb() { // from class: X.11NY
            public static void LIZLLL() {
                String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
                if (!TextUtils.isEmpty(curUserId) && !Intrinsics.areEqual(curUserId, "0")) {
                    ((InterfaceC19533411Np) GameOrderDownloadByWebSocketManager.LIZIZ.getValue()).LIZ(curUserId);
                }
            }

            {
                Object objCreateFailure;
                try {
                    Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
                    if (!C19533811Nt.LJII()) {
                        C11LO.LIZ("GameCP_ContextOpt", "已关闭context优化");
                    } else if (appContext == null) {
                        C11LO.LIZ("GameCP_ContextOpt", "初始化时context为空");
                    } else {
                        C11NV.LIZ = appContext.getApplicationContext();
                    }
                    LIZJ();
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.lau1.GameOrderDownloadLauncherImpl", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C11LO.LIZIZ("GameOrderDownloadImpl", "init exception = " + thM1869exceptionOrNullimpl, null);
                }
            }

            public static void LIZJ() {
                Object objCreateFailure;
                try {
                    C19550511Ue.LIZLLL(C11NV.LIZ()).LIZ(new GlobalGameOrderDownloadCompleteListener());
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.lau1.GameOrderDownloadLauncherImpl", "prepareGlobalDownloadListener", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C11LO.LIZIZ("GameOrderDownloadImpl", "prepareGlobalDownloadListener Exception = " + thM1869exceptionOrNullimpl, null);
                }
            }

            public static void LIZIZ(GameOrderDownloadLaunchType gameOrderDownloadLaunchType) {
                final C19536211Or c19536211OrLJIIJ = C19536211Or.LJIIJ();
                c19536211OrLJIIJ.getClass();
                if (GameCpTargetUtils.isSaaS()) {
                    C11L7.LIZ.LJ(new Runnable() { // from class: X.11NZ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c19536211OrLJIIJ.LJIIZILJ();
                        }
                    }, 5000L);
                } else {
                    c19536211OrLJIIJ.LJIIZILJ();
                }
                C19584311d0 c19584311d0 = C19584311d0.a;
                C19532311Ne callback = C19532211Nd.LIZ;
                Intrinsics.checkNotNullParameter(callback, "callback");
                C19584311d0.d = callback;
                GameOrderDownloadByClientRecordManager.LIZIZ.LIZ(gameOrderDownloadLaunchType, null);
                C11L7.LIZ.LJ(new Runnable() { // from class: X.11LJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String string;
                        GameResItem gameResItem;
                        try {
                            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_order_game_online", 0);
                            Map<String, ?> all = sharedPreferences.getAll();
                            if (all != null && !all.isEmpty()) {
                                for (Map.Entry<String, ?> entry : all.entrySet()) {
                                    Object value = entry.getValue();
                                    if (value != null && (string = value.toString()) != null && (gameResItem = (GameResItem) new Gson().fromJson(string, GameResItem.class)) != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("上架时间：");
                                        sb.append(gameResItem.getShelvedTime());
                                        sb.append(" 当前时间：");
                                        sb.append(System.currentTimeMillis());
                                        sb.append(" 资源是否使用：");
                                        sb.append(gameResItem.getUseRes());
                                        C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb));
                                        if (gameResItem.getShelvedTime() > 0 && System.currentTimeMillis() - (gameResItem.getShelvedTime() * 1000) > 1209600000 && !gameResItem.getUseRes()) {
                                            C11LO.LIZ("GPreDownloadRes", "资源已过期，超过游戏上线的14天，执行清理操作");
                                            if (C19535711Om.LJ(gameResItem)) {
                                                C19535711Om.LIZLLL(gameResItem, true);
                                                sharedPreferences.edit().remove(entry.getKey()).apply();
                                            }
                                        }
                                    }
                                }
                                return;
                            }
                            C11LO.LIZ("GPreDownloadRes", "startCheckResValid return empty");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre30.gpr", "dostchres4val", "java/lang/Throwable", ProfileManager.VERSION);
                            C11LO.LIZIZ("GPreDownloadRes", "startCheckResValid", th);
                        }
                    }
                }, 0L);
                LIZLLL();
            }

            @Override // X.InterfaceC19532011Nb
            public final <T> void LIZ(GameOrderDownloadLaunchType launchType, T t2) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(launchType, "launchType");
                try {
                    C11LO.LIZ("GameOrderDownloadImpl", "launch launchType=" + launchType.name() + "---launchParams=" + t2);
                    int i = C19532511Ng.LIZ[launchType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (t2 instanceof JSONObject) {
                                    ((InterfaceC19531911Na) GameOrderDownloadByWebSocketManager.LIZ.getValue()).LIZ(GameOrderDownloadLaunchType.WEB_SOCKET, t2);
                                } else {
                                    C11LO.LIZIZ("GameOrderDownloadImpl", "长连接链路参数传入非JSONObject 类型，请添加支持类型参数", null);
                                    ((InterfaceC19531911Na) GameOrderDownloadByWebSocketManager.LIZ.getValue()).LIZ(GameOrderDownloadLaunchType.WEB_SOCKET, null);
                                }
                            } else if (t2 instanceof String) {
                                GameOrderDownloadByClientRecordManager.LIZIZ.LIZ(launchType, t2);
                            } else {
                                C11LO.LIZIZ("GameOrderDownloadImpl", "通过定时器启动静默下载流程，launchParams不是String类型，请适配新增参数类型", null);
                                GameOrderDownloadByClientRecordManager.LIZIZ.LIZ(launchType, null);
                            }
                        } else {
                            GameOrderDownloadByClientRecordManager.LIZIZ.LIZ(launchType, null);
                            LIZLLL();
                        }
                    } else {
                        LIZIZ(launchType);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.lau1.GameOrderDownloadLauncherImpl", "lau", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    C11LO.LIZIZ("GameOrderDownloadImpl", "launch exception", null);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new InterfaceC19548411Tj() { // from class: X.11OL
            @Override // X.InterfaceC19548411Tj
            public final boolean LIZ(Context context, JSONObject params) throws JSONException {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("order_id");
                String strOptString2 = params.optString("order_url");
                C11P6 c11p6 = new C11P6();
                c11p6.LIZ(params.optJSONObject("download_model"));
                C11UI c11uiLIZ = C11P5.LIZ(context, c11p6);
                Intrinsics.checkNotNullExpressionValue(c11uiLIZ, "createDownloadModel(...)");
                boolean z = false;
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty("game") && !TextUtils.isEmpty(strOptString2)) {
                    C11OO c11oo = new C11OO();
                    c11oo.LIZJ = strOptString;
                    c11oo.LIZLLL = "game";
                    c11oo.LJ = strOptString2;
                    c11oo.LJFF = c11p6.LJIJI;
                    c11oo.LJI = c11uiLIZ;
                    GameCustomOrderItem gameCustomOrderItem = new GameCustomOrderItem();
                    gameCustomOrderItem.LIZJ = c11oo.LIZJ;
                    gameCustomOrderItem.LIZ = c11oo.LIZ;
                    gameCustomOrderItem.LIZIZ = c11oo.LIZIZ;
                    gameCustomOrderItem.LIZLLL = c11oo.LIZLLL;
                    gameCustomOrderItem.LJ = c11oo.LJ;
                    gameCustomOrderItem.LJFF = c11oo.LJFF;
                    gameCustomOrderItem.LJI = c11oo.LJI;
                    gameCustomOrderItem.LJII = c11oo.LJII;
                    gameCustomOrderItem.LJIIJ = HostProxy.getHostService().getUserService().getCurUserId();
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_download", 0);
                    Map<String, ?> all = sharedPreferences.getAll();
                    if (gameCustomOrderItem.LJFF() || all == null || (!all.containsKey(gameCustomOrderItem.LIZLLL()) && !all.containsKey(gameCustomOrderItem.LIZ()))) {
                        gameCustomOrderItem.LJII = System.currentTimeMillis();
                        sharedPreferences.edit().putString(gameCustomOrderItem.LIZ(), gameCustomOrderItem.toString()).apply();
                        C11OW.LJIIIZ(gameCustomOrderItem, "add_order_download", null);
                        z = true;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("点击了预约-有了新的预约，是否添加预约信息成功：");
                    sb.append(z);
                    GameCPLogger.LIZ("GameOrderImpl", StringBuilderCache.release(sb));
                    GameOrderDownloadByClientRecordManager.LIZJ.LIZIZ = true;
                }
                return z;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0053  */
            @Override // X.InterfaceC19548411Tj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean cancelOrder(android.content.Context r7, org.json.JSONObject r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    X.11OM r3 = new X.11OM
                    r3.<init>()
                    java.lang.String r1 = "game_id"
                    java.lang.String r0 = ""
                    java.lang.String r0 = r8.optString(r1, r0)
                    r3.LIZJ = r0
                    com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$RESERVE_TYPE r0 = com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD
                    int r1 = r0.getType()
                    java.lang.String r0 = "reserve_type"
                    int r0 = r8.optInt(r0, r1)
                    r3.LIZLLL = r0
                    java.lang.String r0 = "promote_scene"
                    r5 = 0
                    int r0 = r8.optInt(r0, r5)
                    r3.LIZIZ = r0
                    com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
                    com.bytedance.android.gamecp.host_api.service.IHostUserService r0 = r0.getUserService()
                    java.lang.String r0 = r0.getCurUserId()
                    r3.LIZ = r0
                    java.lang.String r2 = r3.LIZ()     // Catch: java.lang.Exception -> L55
                    java.lang.String r1 = r3.LIZIZ()     // Catch: java.lang.Exception -> L55
                    r0 = 1
                    boolean r0 = X.C11OR.LIZIZ(r2, r0, r3)     // Catch: java.lang.Exception -> L55
                    if (r0 != 0) goto L53
                    boolean r0 = X.C11OR.LIZIZ(r1, r5, r3)     // Catch: java.lang.Exception -> L55
                    if (r0 == 0) goto L75
                L53:
                    r5 = 1
                    goto L75
                L55:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.g.bu.orderdownload.ord.ut.GameOrderDownloaderUtils"
                    java.lang.String r0 = "can1ord"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r0 = "cancel order exception = "
                    r1.<init>(r0)
                    r1.append(r4)
                    java.lang.String r2 = r1.toString()
                    java.lang.String r1 = "GAppOrderDownloaderUtils"
                    r0 = 0
                    X.C11LO.LIZIZ(r1, r2, r0)
                L75:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "触发了取消预约，删除预约记录是否成功："
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "GameOrderImpl"
                    com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r0, r1)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C11OL.cancelOrder(android.content.Context, org.json.JSONObject):boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("install_fail_games", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C11OA();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GameOrderDownloadNetworkImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GameOrderDownloadByWebSocketImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GameOrderDownloadWebSocketMessageBackupHandlerImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("kv_g_order_download_intercept_ws_message", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19602311fu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Keva.getRepo("cg_keva_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Keva.getRepo("cg_tx_login_session");
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GamecpWhiteBoxTester();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        AnnieXManager.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C12IV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C12IV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GameWsMessageImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GameWsMessageBasicStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GameWsMessageStickyStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GameWsMessageDiskCache();
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new InterfaceC19762012Dn() { // from class: X.12Dr
            public final ConcurrentHashMap<Long, GameCPWsMessage> LIZ = new ConcurrentHashMap<>();

            @Override // X.InterfaceC19762012Dn
            public final ConcurrentHashMap<Long, GameCPWsMessage> getAll() {
                ConcurrentHashMap<Long, GameCPWsMessage> concurrentHashMap = this.LIZ;
                try {
                    Iterator<Map.Entry<Long, GameCPWsMessage>> it = concurrentHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        it.next().getValue().LJFF = 1;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageMemoryCache", "gal", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZIZ("WebSocket", "GameWsMessageMemoryCache getAll e = " + e);
                }
                return concurrentHashMap;
            }

            public final void LIZJ(GameCPWsMessage gameCPWsMessage) {
                Intrinsics.checkNotNullParameter(gameCPWsMessage, "gameCPWsMessage");
                try {
                    this.LIZ.remove(Long.valueOf(gameCPWsMessage.LIZLLL));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageMemoryCache", "rem", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZIZ("WebSocket", "GameWsMessageMemoryCache remove e = " + e);
                }
            }

            @Override // X.InterfaceC19762012Dn
            public final void LIZ(ConcurrentHashMap<Long, GameCPWsMessage> messageMap) {
                Intrinsics.checkNotNullParameter(messageMap, "messageMap");
                try {
                    ConcurrentHashMap<Long, GameCPWsMessage> concurrentHashMap = this.LIZ;
                    if (messageMap.size() != 0 && concurrentHashMap.size() != 0) {
                        Iterator<Map.Entry<Long, GameCPWsMessage>> it = messageMap.entrySet().iterator();
                        while (it.hasNext()) {
                            concurrentHashMap.remove(Long.valueOf(it.next().getKey().longValue()));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageMemoryCache", "removeMessageMap", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZIZ("WebSocket", "GameWsMessageMemoryCache removeMessageMap e = " + e);
                }
            }

            @Override // X.InterfaceC19762012Dn
            public final void LIZIZ(GameCPWsMessage gameCPWsMessage) {
                Intrinsics.checkNotNullParameter(gameCPWsMessage, "gameCPWsMessage");
                try {
                    C19762312Dq c19762312Dq = C19762212Dp.LIZ;
                    if (c19762312Dq.LIZIZ() <= 0) {
                        GameCPLogger.LIZ("WebSocket", "最大消息缓存数小于等于0，不进行内存缓存");
                        return;
                    }
                    GameCPLogger.LIZ("WebSocket", "开始内存缓存 gameCPWsMessage = " + gameCPWsMessage);
                    ConcurrentHashMap<Long, GameCPWsMessage> concurrentHashMap = this.LIZ;
                    long j = gameCPWsMessage.LIZLLL;
                    if (!concurrentHashMap.contains(Long.valueOf(j))) {
                        LIZLLL(c19762312Dq.LIZIZ());
                        concurrentHashMap.put(Long.valueOf(j), gameCPWsMessage);
                    } else {
                        GameCPLogger.LIZ("WebSocket", "内存缓存已包含相同的key gameCPWsMessage = " + gameCPWsMessage);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageMemoryCache", "sa", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZIZ("WebSocket", "GameWsMessageMemoryCache save e = " + e);
                }
            }

            public final void LIZLLL(int i) {
                try {
                    ConcurrentHashMap<Long, GameCPWsMessage> all = getAll();
                    if (all.size() >= i) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Iterator<Map.Entry<Long, GameCPWsMessage>> it = all.entrySet().iterator();
                        GameCPWsMessage gameCPWsMessage = null;
                        while (it.hasNext()) {
                            GameCPWsMessage value = it.next().getValue();
                            long j = value.LJ;
                            if (j <= jCurrentTimeMillis) {
                                gameCPWsMessage = value;
                                jCurrentTimeMillis = j;
                            }
                        }
                        if (gameCPWsMessage != null) {
                            GameCPLogger.LIZIZ("WebSocket", "超过最大内存缓存数，开始清理最早缓存的消息--gameCpWsMessage = " + gameCPWsMessage);
                            LIZJ(gameCPWsMessage);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageMemoryCache", "trimToSize", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZIZ("WebSocket", "GameWsMessageMemoryCache trimToSize e = " + e);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return MiniAppSettingsHelper.getSettings("bdp_streamload_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new WebSocketMessageBackupHandlerImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("kv_g_order_download_intercept_ws_message", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C197485128i();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("xplay_debug_component_info", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C125C() { // from class: X.125F
            public long LIZ = -1;
            public long LIZIZ;
            public boolean LIZJ;
            public boolean LIZLLL;

            @Override // X.C125C
            public final void LIZ() {
                this.LIZJ = true;
                if (this.LIZLLL) {
                    this.LIZ = System.currentTimeMillis();
                }
            }

            @Override // X.C125C
            public final void onPlaySuccess() {
                this.LIZLLL = true;
                if (this.LIZJ) {
                    this.LIZ = System.currentTimeMillis();
                }
            }

            @Override // X.C125C
            public final void restart() {
                this.LIZLLL = false;
                this.LIZ = -1L;
                this.LIZIZ = 0L;
            }

            @Override // X.C125C
            public final void LIZIZ() {
                this.LIZJ = false;
                if (this.LIZ != -1) {
                    this.LIZIZ += System.currentTimeMillis() - this.LIZ;
                }
                this.LIZ = -1L;
            }

            @Override // X.C125C
            public final long getDuration() {
                if (!this.LIZLLL) {
                    return -1L;
                }
                if (this.LIZ != -1) {
                    return this.LIZIZ + (System.currentTimeMillis() - this.LIZ);
                }
                return this.LIZIZ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new Object() { // from class: X.125D
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new Object() { // from class: X.125E
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C124V();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new CGLowMemoryProtector();
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821ae);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821af);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821b0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new DownloadMonitor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AppDownloadServiceDelegate.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new DownloadMonitorLogSender();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new AdXGroundContainerProvider();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C1881280ywl.LIZ.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C1881280ywl.LIZ.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new InstallTipsManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new DownloadViewWhiteTestCase();
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CJApiServiceImpl.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GameCenterStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CJApiServiceImpl.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CJCodeCommon.INSTANCE.getMainAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CJCodeCommon.INSTANCE.nfcService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CJApiServiceImpl.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return WsServiceManager.INSTANCE.getWsChannelBridgeService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return WsServiceManager.INSTANCE.getWsMessageService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CJApiServiceImpl.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return PushService.createIPushApibyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ECMallDoFrameMessageSendProxy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19526411Kx();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AppDownloadServiceManager.INSTANCE.getAppDownloadService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("install_fail_games", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Keva.getRepo("gamecp_custom_install_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("gamecp_sp_transfer_tip_frequency", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Keva.getRepo("MusicFrequencyControl");
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AppDownloadServiceManager.INSTANCE.getAppDownloadService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new MiniLunaProfileCardGuideFC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ActivityStack.OnAppBackGroundListener() { // from class: X.12P7
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                DownloadInfo downloadInfoLIZIZ;
                if (GuideUseLunaUtils.LJIL(false)) {
                    C12P9.LIZIZ = System.currentTimeMillis();
                    LunaAPKDownloadStatus lunaAPKDownloadStatus = LunaAPKDownloadStatus.InstalledDelay;
                    LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                    LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
                    if (lunaDownloadDelegate != null) {
                        downloadInfoLIZIZ = lunaDownloadDelegate.LIZIZ();
                    } else {
                        downloadInfoLIZIZ = null;
                    }
                    C12OC.LJIIJ(lunaAPKDownloadStatus, downloadInfoLIZIZ, C12P9.LIZ(C12P9.LJ), LunaDownloadUtils.LJIIIZ, null, null);
                }
                ActivityStack.removeAppBackGroundListener(this);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new GameCenterStrategyOpt();
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C11SL() { // from class: X.11SM
            @Override // X.C11SL
            public final void LIZ(C19545211Sd downloadInfo) {
                IGameCpCloudGameService iGameCpCloudGameService;
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                if (downloadInfo.LJJZZIII == 3 && (iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class)) != null) {
                    iGameCpCloudGameService.userExecInstall();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new DownloadOuterService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new AbstractC19658911p2<C19669211qh>() { // from class: X.11ph
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
                C19626811jr c19626811jr;
                String strLIZIZ;
                C19619511ig c19619511ig;
                String strLIZIZ2;
                C19669311qi c19669311qi;
                C19669311qi c19669311qi2;
                InterfaceC19618611iX interfaceC19618611iX = this.LJII;
                Object objCreateFailure = null;
                if (interfaceC19618611iX instanceof C19626811jr) {
                    c19626811jr = (C19626811jr) interfaceC19618611iX;
                } else {
                    c19626811jr = null;
                }
                C19660911pM c19660911pMLJI = LJI();
                if (jSONObject != null) {
                    strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                } else {
                    strLIZIZ = "scaffold";
                }
                InterfaceC19618611iX interfaceC19618611iX2 = this.LJI;
                if (interfaceC19618611iX2 instanceof C19619511ig) {
                    c19619511ig = (C19619511ig) interfaceC19618611iX2;
                } else {
                    c19619511ig = null;
                }
                DetailPageViewItemProps detailPageViewItemPropsLJFF = c19660911pMLJI.LJFF(strLIZIZ, jSONObject, c19619511ig, c19626811jr, z, i);
                if (detailPageViewItemPropsLJFF == null) {
                    return null;
                }
                C19660911pM c19660911pMLJI2 = LJI();
                if (jSONObject != null) {
                    strLIZIZ2 = C19643411mX.LIZIZ(jSONObject);
                } else {
                    strLIZIZ2 = "";
                }
                PureWidget<DetailPageViewItemProps> pureWidgetLIZJ = c19660911pMLJI2.LIZJ(strLIZIZ2);
                if (pureWidgetLIZJ != null) {
                    if (c19626811jr != null && c19626811jr.LJI) {
                        try {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cache rootWidget is ");
                            sb.append(pureWidgetLIZJ);
                            GameCPLogger.LIZJ("AudienceGameRootPage", StringBuilderCache.release(sb));
                            LifecycleOwner lifecycleOwner = this.LIZIZ;
                            if ((lifecycleOwner instanceof C19669311qi) && (c19669311qi2 = (C19669311qi) lifecycleOwner) != null) {
                                c19669311qi2.wh(pureWidgetLIZJ);
                                objCreateFailure = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.aud66", "gpro7", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    } else {
                        LifecycleOwner lifecycleOwner2 = this.LIZIZ;
                        if ((lifecycleOwner2 instanceof C19669311qi) && (c19669311qi = (C19669311qi) lifecycleOwner2) != null) {
                            c19669311qi.wh(pureWidgetLIZJ);
                        }
                    }
                }
                return new C19669211qh(new C19663111pi(z, i), detailPageViewItemPropsLJFF);
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final PureWidget<C19669211qh> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19669211qh>, Unit> function1) {
                return new C19669311qi(c19664911q0);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("FamiliarRecommendGuideFreqManager", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("FamiliarRecommendGuideFreqManagerOpt", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return WsChannelBridgeServiceImpl.createWsChannelBridgeServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return WsExperimentServiceImpl.createWsExperimentServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return WsMessageServiceImpl.createWsMessageServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return WsReportServiceImpl.createWsReportServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CJApiServiceImpl.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CJApiServiceImpl.LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return PushService.createIPushApibyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new Object() { // from class: X.12l4
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821dc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821da);
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821db);
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821de);
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Keva.getRepo("update_version_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821dd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821de);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821e9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C826900WPd.LJFF(R.drawable.__res_0x7f0821da);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (AppLogService) CJServiceManager.INSTANCE.getServiceNonNull(AppLogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C0WTU.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C0WTU.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C0WTU.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C0WTU.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19616411iB.class);
        if (!(c1627510sLSLJFF instanceof C19616411iB)) {
            c1627510sLSLJFF = null;
        }
        return (C19616411iB) c1627510sLSLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C19616411iB c19616411iB = new C19616411iB();
        C183Q.LIZ(C19616411iB.class, c19616411iB);
        return c19616411iB;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_download_trigger_game_ids", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) throws NoSuchFieldException, SecurityException {
        Field declaredField = ExtraResponse.class.getDeclaredField("logId");
        declaredField.setAccessible(true);
        return declaredField;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C19605111gM.LIZ.getValue().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C19605211gN.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C19605211gN.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C19645211mp c19645211mp = C19644211mf.LIZ;
        return Boolean.valueOf(C19644211mf.LIZ.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return HostProxy.getHostService().getHostContext().getApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C1EWE.LIZIZ(6, "CGLynxPageRouter", "open cloud game lynx page fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C19645211mp c19645211mp = C19644211mf.LIZ;
        return Boolean.valueOf(C19644211mf.LIZ.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new PsmIdentifier(16778218, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) throws NoSuchFieldException, SecurityException {
        Field declaredField = com.bytedance.android.live.network.response.ExtraResponse.class.getDeclaredField("logId");
        declaredField.setAccessible(true);
        return declaredField;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(BdpNetRespFilter.LIZIZ().optBoolean("enable_filter_rules"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(BdpNetRespFilter.LIZIZ().optBoolean("enable_report_response"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(BdpNetRespFilter.LIZIZ().optInt("length_threshold"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJCommonApiService) CJServiceManager.INSTANCE.getService(CJCommonApiService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (ALogService) CJServiceManager.INSTANCE.getServiceNonNull(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download_trigger_game_ids", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AnonymousClass1296.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C197368123v.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        ToastUtil.LIZIZ("跳转相册失败，请再次尝试", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return HostProxy.getHostService().getLiveService().getLiveFloatViewService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C1EWE.LIZIZ(4, "LiveCloudGamePay", "onPayCallback retry fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new SettingKey<C123Q>() { // from class: X.123R
            {
                new C123Q(-1, 0);
                new C123Q(-1, 0);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AnonymousClass1243.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AnonymousClass1297.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AnonymousClass1298.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AnonymousClass1243.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new SettingKey<C197521129s>() { // from class: X.129r
            {
                new C197521129s(true, 4000L);
                new C197521129s(true, 4000L);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new SettingKey<AnonymousClass1274>() { // from class: X.129Q
            {
                new AnonymousClass1274(null, false, 0L, null, false, 31, null);
                new AnonymousClass1274(null, false, 0L, null, false, 31, null);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AnonymousClass1296.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C197347123a.LIZLLL("CGQueueProviderV2", "launchCheckAnotherGameQueue, ask switch, cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new SettingKey<C12A1>() { // from class: X.129t
            {
                new C12A1(27000L);
                new C12A1(27000L);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new SettingKey<C124T>() { // from class: X.124S
            {
                new C124T(true, 1100L, true);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C826900WPd.LIZJ(R.color.__res_0x7f060c9f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C826900WPd.LIZJ(R.color.__res_0x7f060ca2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C826900WPd.LIZJ(R.color.__res_0x7f060ca3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(HostServiceUtilsKt.LJIJJ().LIZ("poi_head_widget_onlayout_opt", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (InterfaceC19830812bf) C19831112bi.LIZ.LIZ(InterfaceC19830812bf.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (InterfaceC19831312bk) C19831112bi.LIZ.LIZ(InterfaceC19831312bk.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (InterfaceC19830712be) C19831112bi.LIZ.LIZ(InterfaceC19830712be.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (InterfaceC19832412bv) C19831112bi.LIZ.LIZ(InterfaceC19832412bv.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (InterfaceC19831512bm) C19831112bi.LIZ.LIZ(InterfaceC19831512bm.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (InterfaceC19832212bt) C19831112bi.LIZ.LIZ(InterfaceC19832212bt.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJCodeCommonHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJCodeCommonHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJCodeCommonInnerService) CJServiceManager.INSTANCE.getServiceNonNull(CJCodeCommonInnerService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJCodeCommonService) CJServiceManager.INSTANCE.getServiceNonNull(CJCodeCommonService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        CJCodeCommon.INSTANCE.getClass();
        CJCodeCommon.LIZIZ().preloadConfigFromAB();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (MonitorService) CJServiceManager.INSTANCE.getService(MonitorService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C11VE.LIZ.getValue().LJIIZILJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJFkmService) CJServiceManager.INSTANCE.getService(CJFkmService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ALog.createInstance("im_alog", AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CollectionsKt__CollectionsKt.mutableListOf(new C12WO() { // from class: X.12Vn
            /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // X.C12WO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ad.applinksdk.model.AppLinkResult intercept(X.C12WB r17) {
                /*
                    Method dump skipped, instructions count: 419
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19808812Vn.intercept(X.12WB):com.ss.android.ad.applinksdk.model.AppLinkResult");
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("dy_switch_vcd_use_tp_auth", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new SettingKey<C19603111g2>() { // from class: X.11g3
            {
                new C19603111g2();
                new C19603111g2();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ((C19572411b5) AdOrderRecordServiceSettings.LIZIZ.getValue()).LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_transcode_scc_optimize_webview_blank_max_element_count", 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("c2_helper_activity_switch", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("new_publish_more_music", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        DidCheckControl didCheckControl = DidCheckControl.LIZ;
        DidCheckControl.LIZ(4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (AppLogService) CJServiceManager.INSTANCE.getServiceNonNull(AppLogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJKVStoreService) CJServiceManager.INSTANCE.getServiceNonNull(CJKVStoreService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (ICJHostUIService) CJServiceManager.INSTANCE.getService(ICJHostUIService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(OldPluginService.createIPluginServicebyMonsterPlugin(false).getInstalledVersion("com.ss.android.ugc.aweme.cjplugin"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (ICJAwemeLocalTestService) ServiceManager.get().getService(ICJAwemeLocalTestService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (CJSecService) CJServiceManager.INSTANCE.getServiceNonNull(CJSecService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (BpeaService) CJServiceManager.INSTANCE.getServiceNonNull(BpeaService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_image_upload_fail_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AppDownloadServiceDelegate.LJIIL().LJIIIIZZ(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C0I75.LIZ().LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(C0I75.LIZ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        if ((MallScrollTaskExperiment.LIZ() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Collections.synchronizedMap(new WeakHashMap());
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("client_ab_filter_label_clear_interval_days", 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new SettingKey<C1104730ekG>() { // from class: X.11Rp
            {
                new C1104730ekG("sslocal://webcast_lynxview?trans_status_bar=1&disable_url_handle=1&enable_latch=1&web_bg_color=%23FFFFFF&hide_nav_bar=1&type=popup&height_percent=73&width_percent=100&gravity=bottom&mask_alpha=0.3&pull_down_close=1&add_safe_area_height=0&pull_down_indicator_not_show=1&top_level=1&business_type=gamecp_group&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fgame_priority_normal_lynx_douyin%2Fpages%2Fmigration_asset_notification%2Ftemplate.js", 3);
                new C1104730ekG("sslocal://webcast_lynxview?trans_status_bar=1&disable_url_handle=1&enable_latch=1&web_bg_color=%23FFFFFF&hide_nav_bar=1&type=popup&height_percent=73&width_percent=100&gravity=bottom&mask_alpha=0.3&pull_down_close=1&add_safe_area_height=0&pull_down_indicator_not_show=1&top_level=1&business_type=gamecp_group&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fgame_priority_normal_lynx_douyin%2Fpages%2Fmigration_asset_notification%2Ftemplate.js", 3);
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ab_filter_label_launch_cache", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("client_ab_filter_label_nearby_range", 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ab_filter_label_solid_toggle", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C12P1.LIZ().LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C12P0.LIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(C12P0.LIZ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AppDownloadServiceDelegate.LJIIL().LJIIIIZZ(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return AppDownloadServiceDelegate.LJIIL().LJIIIIZZ(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadUtils.LJIJI(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C12P1.LIZ().LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_top_bar_music_high_priority", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return HostProxy.getHostService().getHostContext().getAppContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_game_anchor_leak_memory_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_track_force_fill_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("feed_drawable_cache", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(C0WPS.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("dmt_view_pager_forbid_scroll_when_configuration", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return C19547111Sw.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("music_collection_loading_opt", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("media_playlet_list_view_model_fix_config", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("dmt_fix_full_video_black_issue_parent_report", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("feed_share_voice_trait_support", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return GsonHolder.LIZIZ().getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(C12TL.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(C12TL.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("home_bottom_tab_lottie_preload_exp", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_share_guide_force_frequency_settings", 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("webcast_check_alive_rollback", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) throws NoSuchFieldException, SecurityException {
        Field declaredField = com.ss.android.ugc.aweme.im.format.base.network.ExtraResponse.class.getDeclaredField("logId");
        declaredField.setAccessible(true);
        return declaredField;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("social_group_qrcode_cache_timeout_minute", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_exchange_single_unlock_for_reply", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_msg_aweme_push_insert_topK", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_cold_launch_friends_online_switch", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_conv_cell_smart_preload_clean_strategy", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_conv_cell_smart_preload_switch_thread", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_friend_active_switch", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_flame_time_zone_to_8_hour", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_live_subscribe_tag_show", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_schema_landing_page_special_with_rich_text", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C0WTU.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_web_link_online_buried_add", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("message_notice_show_append_social_ext", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_chat_room_acb_mem_cache", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CollectionsKt__CollectionsJVMKt.listOf(new PadElementPacker() { // from class: X.1IEo
            public final ArrayList<Aweme> LIZ = new ArrayList<>();
            public final String LIZIZ = "double_horizontal";
            public final boolean LIZJ = true;
            public final boolean LIZLLL = true;
            public final ConcurrentLinkedDeque<Aweme> LJ = new ConcurrentLinkedDeque<>();

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final int LIZ() {
                return 12;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final void LIZLLL() {
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final String LJFF() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final String LJIIIIZZ(InterfaceC2384161IEp padPackState) {
                Intrinsics.checkNotNullParameter(padPackState, "padPackState");
                return "small";
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final void LJIIJJI() {
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final int LJIIL(InterfaceC2384161IEp padPackState) {
                Intrinsics.checkNotNullParameter(padPackState, "padPackState");
                return 12;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final int getPriority() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final boolean LIZIZ() {
                return this.LIZJ;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final ArrayList<Aweme> LJI() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final boolean LJII() {
                return this.LIZLLL;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final void LJIIJ() {
                C2384141IEn.LIZIZ(this);
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final String getKey() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final ConcurrentLinkedDeque<Aweme> getList() {
                return this.LJ;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final void LJIILIIL() {
                LJI().clear();
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final void clear() {
                this.LJ.clear();
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final void LJ(Aweme item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final boolean LIZJ(Aweme item) {
                Intrinsics.checkNotNullParameter(item, "item");
                ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
                String str = null;
                if (chanFeedVideoStruct != null && chanFeedVideoStruct.smallCardUrl != null) {
                    if (chanFeedVideoStruct != null) {
                        str = chanFeedVideoStruct.type;
                    }
                    if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker
            public final C1CY7 LJIILJJIL(InterfaceC2384161IEp interfaceC2384161IEp, String str) {
                return C2384141IEn.LIZ(this, interfaceC2384161IEp, str);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new PsmIdentifier(33554503, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("request_info_sensitive_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-open-platform-get-location");
        tokenCertWith.auth("sktk");
        return tokenCertWith;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-open-platform-get-location-immediately-or-from-cache");
        tokenCertWith.auth("wwac");
        return tokenCertWith;
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return TokenCert.Companion.with("bpea-bpea-open-platform-get-location-permission");
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(C0WTU.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("privacy_createId_limit", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("unlogin_guide_refresh_user", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJ(11));
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("enterprise_disable_commerce_info", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_enterprise_info_dynamic", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("preload_hot_sort_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_add_other_plugin_resources", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_outer_bar_common_label_enable", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(EnlargeUploadTimeDurationExp.INSTANCE.getValue() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJ(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("social_camera_record_default_ratio", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("notice_multi_retry_count", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("disable_activity_video_has_showed_record", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("clear_pendant_close_history", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("pendant_disable_frequent_limit", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("hide_last_pendant_resource_when_change", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("pendant_last_resource_set_null_when_hide", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("monitor_activity_stage_data", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJ(10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("pendant_close_check", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("pendant_force_closed_state", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("pendant_last_resource_to_null", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("pendant_video_task_timing", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C12GW.LIZIZ.set(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C12GW.LIZIZ.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C12F3(1, UpdateGrayApkPreDownloadHelper.LIZLLL, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ABManager.getInstance().getStringValue(true, "android_update_gray_apk_install_dialog_id", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("recommend_me_to_familiar_toast_for_8_1)", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(9));
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1affffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99ffffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ffffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFDFD"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0CFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFF5F5"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08FE2C55"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(C19641711mG.LIZ.getValue().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(C19641711mG.LIZ.getValue().LJI());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$130(kotlin.jvm.internal.AFLambdaS337S0000000_39 r1) {
        /*
            X.11R6 r0 = X.C11R6.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L16:
            r1 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS337S0000000_39.invoke$130(kotlin.jvm.internal.AFLambdaS337S0000000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
        try {
            strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(C936210aMS.LIZ.getContentResolver(), "android_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.mon8.MonitorData$Companion$androidId$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString == null) {
            return "";
        }
        return strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "open_game_execute_record", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "open_game", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ((int) (16 * 1.15f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "network_toolbox");
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        BdpPoolService bdpPoolService = (BdpPoolService) BdpManager.getInst().getService(BdpPoolService.class);
        if (bdpPoolService == null) {
            return new C2357811HBg();
        }
        return bdpPoolService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        JSONArray jSONArrayOptJSONArray = BdpNetRespFilter.LIZIZ().optJSONArray("business_code_keys");
        if (jSONArrayOptJSONArray == null) {
            return new JSONArray();
        }
        return jSONArrayOptJSONArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        JSONArray jSONArrayOptJSONArray = BdpNetRespFilter.LIZIZ().optJSONArray("keywords");
        if (jSONArrayOptJSONArray == null) {
            return new JSONArray();
        }
        return jSONArrayOptJSONArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        JSONArray jSONArrayOptJSONArray = BdpNetRespFilter.LIZIZ().optJSONArray("ignored_urls");
        if (jSONArrayOptJSONArray == null) {
            return new JSONArray();
        }
        return jSONArrayOptJSONArray;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        JSONObject jSONObjectOptJSONObject = BdpNetRespFilter.LIZIZ().optJSONObject("sampling_rules");
        if (jSONObjectOptJSONObject == null) {
            return new JSONObject();
        }
        return jSONObjectOptJSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(((JSONObject) BdpNetRespFilter.LJII.getValue()).optInt("rp_length_threshold"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ((IBdpScreenshotFeedbackService) BdpManager.getInst().getService(IBdpScreenshotFeedbackService.class)).getNetFilterConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean zOptBoolean;
        JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_httpdns_cost_statistics_config");
        if (miniAppSettings != null) {
            zOptBoolean = miniAppSettings.optBoolean("enable");
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ((IBdpSettingService) BdpManager.getInst().getService(IBdpSettingService.class)).getExceptionPopupRegex();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        int iIntValue;
        Integer popupDetectionDuration;
        IBdpScreenshotFeedbackService iBdpScreenshotFeedbackService = (IBdpScreenshotFeedbackService) BdpManager.getInst().getService(IBdpScreenshotFeedbackService.class);
        if (iBdpScreenshotFeedbackService != null && (popupDetectionDuration = iBdpScreenshotFeedbackService.getPopupDetectionDuration()) != null) {
            iIntValue = popupDetectionDuration.intValue();
        } else {
            iIntValue = 0;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        CJCcmApiService cJCcmApiService = (CJCcmApiService) CJServiceManager.INSTANCE.getService(CJCcmApiService.class);
        if (cJCcmApiService != null) {
            cJCcmApiService.initInMainProcess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        CJCcmApiService cJCcmApiService = (CJCcmApiService) CJServiceManager.INSTANCE.getService(CJCcmApiService.class);
        if (cJCcmApiService != null) {
            cJCcmApiService.preloadBeforeRouter();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        CJOuterPayApiService cJOuterPayApiService = (CJOuterPayApiService) CJServiceManager.INSTANCE.getService(CJOuterPayApiService.class);
        if (cJOuterPayApiService != null) {
            cJOuterPayApiService.preLoadOptConfigFromAB();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean zIsLocalTestChannel;
        CJHostService cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
        if (cJHostService != null) {
            zIsLocalTestChannel = cJHostService.isLocalTestChannel();
        } else {
            zIsLocalTestChannel = false;
        }
        return Boolean.valueOf(zIsLocalTestChannel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Application hostApplication;
        CJHostService cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
        if (cJHostService != null) {
            hostApplication = cJHostService.getHostApplication();
        } else {
            hostApplication = null;
        }
        return ALog.createInstance("cj_alog", hostApplication);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        if (numberFormat != null) {
            DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
            decimalFormatSymbols.setDecimalSeparator('.');
            decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
            return decimalFormat;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.text.DecimalFormat");
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean zBooleanValue;
        Boolean boolLIZLLL = C11VE.LIZ.getValue().LIZLLL();
        if (boolLIZLLL != null) {
            zBooleanValue = boolLIZLLL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Float.valueOf(HostProxy.getHostService().getHostAppService().getDeviceScore());
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        return (String) ((HashMap) GamecpTracker.LJIIJ(null, null)).get("traffic_source");
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        InterfaceC197469127s interfaceC197469127sLLIILII = HostProxy.getHostService().getCloudGameService().LLIILII();
        if (interfaceC197469127sLLIILII != null) {
            return interfaceC197469127sLLIILII.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        int iIntValue;
        Integer numLJIIIIZZ = C11VE.LIZ.getValue().LJIIIIZZ();
        if (numLJIIIIZZ != null) {
            iIntValue = numLJIIIIZZ.intValue();
        } else {
            iIntValue = 1;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        int iIntValue;
        Integer numLIZJ = C11VE.LIZ.getValue().LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("All dynamic PopView configs convert succeed with ");
        PopViewManagerDelegate.LIZ.getClass();
        sb.append(PopViewManagerDelegate.LJJIFFI);
        sb.append(" ms. ");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean zBooleanValue;
        Boolean boolLJI = C11VE.LIZ.getValue().LJI();
        if (boolLJI != null) {
            zBooleanValue = boolLJI.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_add_intercept_notification", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "learning_old_feed_chunk", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "zerocopy_converter_refactor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        int iIntValue;
        Integer numLJII = C11VE.LIZ.getValue().LJII();
        if (numLJII != null) {
            iIntValue = numLJII.intValue();
        } else {
            iIntValue = 0;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        Intrinsics.checkNotNull(numberFormat, "null cannot be cast to non-null type java.text.DecimalFormat");
        DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        return decimalFormat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        InterfaceC1494020os9 interfaceC1494020os9LJIJJ = HostServiceUtilsKt.LJIJJ();
        Lazy lazy = PoiNavigationBarAndHeadImageDelayExp.LIZ;
        return Integer.valueOf(interfaceC1494020os9LJIJJ.LIZ("poi_navigation_bar_and_head_image_delay", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean zBooleanValue;
        C19854212fR pIAConfig;
        Boolean boolLJII;
        Lazy<Settings> lazy = Settings.LJJIII;
        InterfaceC19854112fQ interfaceC19854112fQ = C1GBB.LIZJ;
        if (interfaceC19854112fQ != null && (pIAConfig = interfaceC19854112fQ.getPIAConfig()) != null && (boolLJII = pIAConfig.LJII()) != null) {
            zBooleanValue = boolLJII.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(!zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (SCXMainIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(SCXMainIpcProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (SCXMainIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(SCXMainIpcProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean zBooleanValue;
        Boolean boolLIZLLL = C11VE.LIZ.getValue().LIZLLL();
        if (boolLIZLLL != null) {
            zBooleanValue = boolLIZLLL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        CJFkm.INSTANCE.getClass();
        CJFkmService cJFkmService = (CJFkmService) CJFkm.LIZJ.getValue();
        if (cJFkmService != null) {
            cJFkmService.preload();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        CJFkm.INSTANCE.getClass();
        CJFkmService cJFkmService = (CJFkmService) CJFkm.LIZJ.getValue();
        if (cJFkmService != null) {
            cJFkmService.preloadConfigFromAB();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "network_toolbox");
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C12W1.LIZ.getClass();
        return Integer.valueOf(C12W1.LIZ().getSetting().optInt("auto_intercept_mode", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C12W1.LIZ.getClass();
        return Boolean.valueOf(C12W1.LIZ().getSetting().optBoolean("auto_intercept_optimize", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C12W1.LIZ.getClass();
        return Boolean.valueOf(C12W1.LIZ().getSetting().optBoolean("enable_auto_intercept_global", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C12W1.LIZ.getClass();
        return Boolean.valueOf(C12W1.LIZ().getSetting().optBoolean("applink_enable_new_depend_impl", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "alog_level_restrict_ab", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean zBooleanValue;
        Boolean boolLJIIL = C11VE.LIZ.getValue().LJIIL();
        if (boolLJIIL != null) {
            zBooleanValue = boolLJIIL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "report_display_fps", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_effect_preload_resource_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "slide_settle_interpolator", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "medium_related_use_sort_cache", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "related_feed_same_screen_filter", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("diversion_song_emphasize_popup", 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "diversion_luna_btn_text_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "luna_8_elements_v2", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "luna_download_cancel_optimization", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "luna_download_opt3_retry_group", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean zBooleanValue;
        Boolean boolLJIIL = C11VE.LIZ.getValue().LJIIL();
        if (boolLJIIL != null) {
            zBooleanValue = boolLJIIL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        Lazy lazy = AccountVcdSwitchUseTPAuthSettings.LIZ;
        if (((Number) AccountVcdSwitchUseTPAuthSettings.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        C19617411iL c19617411iL = AdDownloadService.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdDownloadService.class, false);
        if (serviceFromMap != null) {
            return (IAdDownloadService) serviceFromMap;
        }
        return AdDownloadService.LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "delay_init_download_cache_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_download_settings_cache", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "use_new_download_runnable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landpage_download_button_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "use_http1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_ad_request_interval", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "order_center_entrance", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_adaptation_optimize_vn_player_adapt_result_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_ai_search_sse_buffer_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "main_on_resume_connect_ws_when_need", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lucky_sdk_init_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "luckydog_parse_optimizer", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "share_token_style", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mp_feed_present_group", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "benchmark_strategy_flavor_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_novel_pre_transcode_threshold", 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_video_pre_transcode_threshold", 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2rec_use_cache_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_avatar_priority_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_direct_switch_click_preload_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_preview_tab_icon_alpha_replace", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_landing_remember_count", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_get_region_cache_timeout_dur", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
            return new C11PN() { // from class: X.11Ot
                @Override // X.C11PN
                public final void LIZJ(Context context, JSONObject params) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("action params = ");
                    sb.append(params);
                    GameCPLogger.LIZ("GameResDownloader", StringBuilderCache.release(sb));
                    C19536211Or.LJIIJ().LIZ(params.optJSONObject("download_info"));
                }

                @Override // X.C11PN
                public final void LIZ(Context context, JSONObject params) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unSubscribe params = ");
                    sb.append(params);
                    GameCPLogger.LIZ("GameResDownloader", StringBuilderCache.release(sb));
                    C19536211Or c19536211OrLJIIJ = C19536211Or.LJIIJ();
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("download_info");
                    c19536211OrLJIIJ.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unSubscribe params = ");
                    sb2.append(jSONObjectOptJSONObject);
                    C11LO.LIZ("GFileDownloader", StringBuilderCache.release(sb2));
                    if (jSONObjectOptJSONObject == null) {
                        C11LO.LIZ("GFileDownloader", "unSubscribe params is null");
                        return;
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt("token", -1);
                    String strOptString = jSONObjectOptJSONObject.optString("download_url");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("unSubscribe token = ");
                    sb3.append(iOptInt);
                    C11LO.LIZ("GFileDownloader", StringBuilderCache.release(sb3));
                    ((ConcurrentHashMap) c19536211OrLJIIJ.LJ).remove(Integer.valueOf(iOptInt));
                    Map map = (Map) ((ConcurrentHashMap) c19536211OrLJIIJ.LJ).get(strOptString);
                    if (map != null) {
                        map.remove(Integer.valueOf(iOptInt));
                        if (map.isEmpty()) {
                            ((ConcurrentHashMap) c19536211OrLJIIJ.LJ).remove(strOptString);
                        }
                    }
                    ((ConcurrentHashMap) c19536211OrLJIIJ.LJIIJJI(iOptInt, strOptString, null).LIZ).remove(Integer.valueOf(iOptInt));
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.gamecp.business.GameResDownloaderNew$subscribe$1] */
                @Override // X.C11PN
                public final void LIZIZ(Context context, JSONObject params, final C11R3 listener) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("subscribe params = ");
                    sb.append(params);
                    GameCPLogger.LIZ("GameResDownloader", StringBuilderCache.release(sb));
                    final Boolean value = C192182100j.LIZ.getValue();
                    C19536211Or.LJIIJ().LIZJ(params.optJSONObject("download_info"), new InterfaceC19536711Ow() { // from class: com.bytedance.android.gamecp.business.GameResDownloaderNew$subscribe$1
                        @Override // X.InterfaceC19536711Ow
                        public final void LIZJ(C11PW c11pw) {
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LIZ(C11UM downloadModel) {
                            Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                            getClass();
                            GameCPLogger.LIZ("GameResDownloader", "subscribe onDownloadStart");
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LJFF(boolean z) {
                            getClass();
                            GameCPLogger.LIZ("GameResDownloader", "subscribe onIdle");
                            listener.LJIJJ(0);
                            listener.onReady();
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LIZIZ(C11PW c11pw) {
                            Integer numValueOf;
                            int i;
                            getClass();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("subscribe onDownloadFailed percent = ");
                            if (c11pw != null) {
                                numValueOf = Integer.valueOf(c11pw.LJFF);
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            GameCPLogger.LIZ("GameResDownloader", StringBuilderCache.release(sb2));
                            listener.LJIJJ(5);
                            C11R4 c11r4 = listener;
                            int i2 = 0;
                            if (c11pw != null) {
                                i = c11pw.LJFF;
                                i2 = c11pw.LJIIIIZZ;
                            } else {
                                i = 0;
                            }
                            c11r4.onError(i, i2);
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LJIIIIZZ(C11PW c11pw) {
                            String str;
                            getClass();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("subscribe onDownloadFinished fileName = ");
                            String str2 = null;
                            if (c11pw != null) {
                                str = c11pw.LJ;
                            } else {
                                str = null;
                            }
                            sb2.append(str);
                            GameCPLogger.LIZ("GameResDownloader", StringBuilderCache.release(sb2));
                            listener.LJIJJ(3);
                            C11R4 c11r4 = listener;
                            if (c11pw != null) {
                                str2 = c11pw.LJ;
                            }
                            c11r4.LJJI(str2);
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LJI(C11PW c11pw, int i) {
                            getClass();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("subscribe onDownloadActive percent = ");
                            sb2.append(i);
                            GameCPLogger.LIZ("GameResDownloader", StringBuilderCache.release(sb2));
                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS127S0201000_39(listener, i, value, 0));
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LJ(C11PW c11pw, int i) {
                            getClass();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("subscribe onDownloadPaused percent = ");
                            sb2.append(i);
                            GameCPLogger.LIZ("GameResDownloader", StringBuilderCache.release(sb2));
                            listener.LJIJJ(2);
                            C11R4 c11r4 = listener;
                            Boolean bool = value;
                            Intrinsics.checkNotNull(bool);
                            c11r4.LJJLIIIIJ(new ProgressData(i, "0Kb/s", 0, "0Kb/s", 0, 0L, 0L, 0.0f, "", "0", bool.booleanValue()));
                        }
                    });
                }
            };
        }
        return new C11PN() { // from class: X.11Ou
            @Override // X.C11PN
            public final void LIZ(Context context, JSONObject params) throws JSONException {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unSubscribe params = ");
                sb.append(params);
                GameCPLogger.LIZ("GameResDownloaderOld", StringBuilderCache.release(sb));
                GameCenterBase.LJIIIIZZ().LJIIL(context, params, null);
            }

            @Override // X.C11PN
            public final void LIZJ(Context context, JSONObject params) throws JSONException {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("action params = ");
                sb.append(params);
                GameCPLogger.LIZ("GameResDownloaderOld", StringBuilderCache.release(sb));
                GameCenterBase.LJIIIIZZ().LIZ(context, params, null);
            }

            @Override // X.C11PN
            public final void LIZIZ(Context context, JSONObject params, final C11R3 listener) throws JSONException {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(listener, "listener");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("subscribe params = ");
                sb.append(params);
                GameCPLogger.LIZ("GameResDownloaderOld", StringBuilderCache.release(sb));
                final Boolean value = C192182100j.LIZ.getValue();
                GameCenterBase.LJIIIIZZ().LJIIJJI(context, params, null, new InterfaceC19528811Lv() { // from class: com.bytedance.android.gamecp.business.download.GameResDownloaderOld$subscribe$1
                    @Override // X.InterfaceC19528811Lv
                    public final void LLLFF(JSONObject jSONObject) {
                    }

                    @Override // X.InterfaceC19528811Lv
                    public final void Q0(JSONObject jSONObject) {
                    }

                    @Override // X.InterfaceC19528811Lv
                    public final void S0(JSONObject jSONObject) {
                    }

                    @Override // X.InterfaceC19528811Lv
                    public final void k(DownloadInfo downloadInfo) {
                    }

                    @Override // X.InterfaceC19528811Lv
                    public final void onInstallFailed(DownloadShortInfo downloadShortInfo, int i) {
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
                    }

                    @Override // X.InterfaceC19528811Lv
                    public final void onJumpInstall(DownloadShortInfo downloadShortInfo, int i) {
                    }

                    @Override // X.InterfaceC19528811Lv
                    public final void onShow() {
                    }

                    @Override // X.InterfaceC19528811Lv
                    public final void onUpdate() {
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener2
                    public final void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) {
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onIdle() {
                        getClass();
                        GameCPLogger.LIZ("GameResDownloaderOld", "subscribe onIdle");
                        listener.LJIJJ(0);
                        listener.onReady();
                    }

                    @Override // X.InterfaceC19528811Lv
                    public final void C0(DownloadShortInfo downloadShortInfo) {
                        getClass();
                        GameCPLogger.LIZ("GameResDownloaderOld", "subscribe onCanceled");
                        listener.LJIJJ(4);
                        listener.onCancel();
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                        Integer numValueOf;
                        int i;
                        getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("subscribe onDownloadFailed percent = ");
                        if (downloadShortInfo != null) {
                            numValueOf = Integer.valueOf(downloadShortInfo.failStatus);
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        GameCPLogger.LIZ("GameResDownloaderOld", StringBuilderCache.release(sb2));
                        listener.LJIJJ(5);
                        C11R4 c11r4 = listener;
                        int i2 = 0;
                        if (downloadShortInfo != null) {
                            i = downloadShortInfo.failStatus;
                            i2 = downloadShortInfo.realPercent;
                        } else {
                            i = 0;
                        }
                        c11r4.onError(i, i2);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                        String str;
                        getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("subscribe onDownloadFinished fileName = ");
                        String str2 = null;
                        if (downloadShortInfo != null) {
                            str = downloadShortInfo.fileName;
                        } else {
                            str = null;
                        }
                        sb2.append(str);
                        GameCPLogger.LIZ("GameResDownloaderOld", StringBuilderCache.release(sb2));
                        listener.LJIJJ(3);
                        C11R4 c11r4 = listener;
                        if (downloadShortInfo != null) {
                            str2 = downloadShortInfo.fileName;
                        }
                        c11r4.LJJI(str2);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                        getClass();
                        GameCPLogger.LIZ("GameResDownloaderOld", "subscribe onDownloadStart");
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
                        getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("subscribe onDownloadActive percent = ");
                        sb2.append(i);
                        GameCPLogger.LIZ("GameResDownloaderOld", StringBuilderCache.release(sb2));
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS127S0201000_39(listener, i, value, 1));
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
                        getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("subscribe onDownloadPaused percent = ");
                        sb2.append(i);
                        GameCPLogger.LIZ("GameResDownloaderOld", StringBuilderCache.release(sb2));
                        listener.LJIJJ(2);
                        C11R4 c11r4 = listener;
                        Boolean bool = value;
                        Intrinsics.checkNotNull(bool);
                        c11r4.LJJLIIIIJ(new ProgressData(i, "0Kb/s", 0, "0Kb/s", 0, 0L, 0L, 0.0f, "", "0", bool.booleanValue()));
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(C19641711mG.LIZ.getValue().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_unread_color_ring_remind_bubble_time_interval", 31744, 3600));
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_unread_color_ring_remind_bubble_display_strategy_1", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        MomentLargeFontModeUtil momentLargeFontModeUtil = MomentLargeFontModeUtil.LIZ;
        if (((Number) MomentLargeFontModeUtil.LIZIZ.getValue()).floatValue() > FontMode.StandardFont100.getFontScale()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Float.valueOf(LargeFontModeService.LIZ().getFontMode().getFontScale());
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_live_download_settings", 29));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disk_usage_report_storage_interval", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Float.valueOf(C0I75.LIZ().LIZJ() / 1024.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((((Number) MallThreadPriorityExperiment.LIZ.getValue()).intValue() & 4) == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((MallScrollTaskExperiment.LIZ() & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((MallScrollTaskExperiment.LIZ() & 4) == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        if ((((Number) MallDoFrameExperiment.LIZ.getValue()).intValue() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((((Number) MallDoFrameExperiment.LIZ.getValue()).intValue() & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = MallOptSwitchExperiment.LIZ;
        boolean z = true;
        if ((((Number) MallOptSwitchExperiment.LIZ.getValue()).intValue() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((((Number) MallScrollJitExperiment.LIZ.getValue()).intValue() & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        if ((((Number) MallScrollJitExperiment.LIZ.getValue()).intValue() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((MallScrollTaskExperiment.LIZ() & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        if ((((Number) MallThreadPriorityExperiment.LIZ.getValue()).intValue() & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((((Number) MallThreadPriorityExperiment.LIZ.getValue()).intValue() & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mall_do_frame_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_mall_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mall_scroll_jit_block_scene", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(HostProxy.getHostService().getHostAppService().isPreinstall());
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mall_scroll_task_block", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mall_thread_priority", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "shop_inflow_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "shop_window_card_click_intercept", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        IRetrofit iRetrofitBuild = AppLinkHelper.LIZJ;
        if (iRetrofitBuild == null) {
            iRetrofitBuild = RetrofitFactoryExtKt.createRetrofitBuilder("https://clue.oceanengine.com").build();
        }
        return (WeChatApi) iRetrofitBuild.create(WeChatApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        if (((Number) EnableFeedAdBundleCacheAB.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        if (((Number) EnableFeedTypePreloadAB.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "qpon_quick_slide_show_second", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdPythiaService.class, false);
        if (serviceFromMap != null) {
            return (IFeedAdPythiaService) serviceFromMap;
        }
        return FeedAdPythiaImpl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ad_sec_manager_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_download_handler_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_ad_bundle_cache", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_ad_component_preload_fallback", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_type_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_ad_component_preload_provider", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        ABManager aBManager = ABManager.getInstance();
        C12E6 c12e6 = FeedAdPythiaPreloadOpt.LIZ;
        C12E6 c12e62 = (C12E6) aBManager.getValueSafely(true, "feed_ad_pythia_preload_opt", 31744, C12E6.class, c12e6);
        if (c12e62 != null) {
            return c12e62;
        }
        return c12e6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_ad_volume_preload_strategy", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("client_ab_filter_label_create_save_days", 180));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("client_ab_filter_label_read_save_days", 365));
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("ambient_fix_scroll_distance", 1);
        Lazy lazy = AmbientScrollDistanceFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("ambient_switch_tab_set_result_container_fix", 1);
        Lazy lazy = AmbientSwitchTabSetResultContainerFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("ambient_unregister_appbar_layoutchange_fix", 1);
        Lazy lazy = AmbientUnreigsterAppBarLayouChangeFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("refactor_result_background_blank_offset", 1);
        Lazy lazy = RefactorResultBlankOffsetSettings.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_poi_authorization_popup", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDownloadService.class, false);
        if (serviceFromMap != null) {
            return (IDownloadService) serviceFromMap;
        }
        return DownloadServiceImpl.LJIIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(false, "download_use_new_path", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "low_interactive_actions_timeout_reset_ab", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Float.valueOf(C12P0.LIZ().LIZ() / 1024.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "write_ids_to_cb_before_installing_luna", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = DuxComponentRefinedExperiment.LIZIZ;
        List list2 = (List) aBManager.getValueSafely(true, "dux_big_font_component_optimize", 31744, List.class, list);
        if (list2 != null) {
            return list2;
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        String stringValue = ABManager.getInstance().getStringValue(true, "im_enable_ai_emoji", 31744, "");
        Lazy lazy = ImAIEmojiExp.LIZ;
        return Boolean.valueOf(Intrinsics.areEqual(stringValue, ProfileManager.VERSION));
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "extra_info_json_cache_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_mini_preload_android", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "effect_support_async_ai_expire_duration", 31744, 86400));
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "effect_support_async_ai_mock_duration", 31744, CameraPositionSearchWaitTime.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        ABManager aBManager = ABManager.getInstance();
        DownloaderConfig downloaderConfig = ANRDownloaderOptAB.LIZIZ;
        DownloaderConfig downloaderConfig2 = (DownloaderConfig) aBManager.getValueSafely(true, "ANRDownloaderOptAB", 31744, DownloaderConfig.class, downloaderConfig);
        if (downloaderConfig2 != null) {
            return downloaderConfig2;
        }
        return downloaderConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ad_half_web_page_preload_delay", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ad_half_web_page_preload_threshold", 31744, 3000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AnrLockThreadPriortyOpt", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "avatar_concurrent_fix_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aweme_onbind_opt_size", 31744, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aweme_onbind_opt_time", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "boot_logger_upload_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bottom_btn_selected_fix_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "effect_remote_asset_clean_config_m", 31744, 14));
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_storage_clean_config_m", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_storage_clean_config_n", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dark_mode_smooth_optimize", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dex_cache_expand_class_ab", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dex_cache_expand_ab", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dex_cache_expand_methodtype_ab", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dex_cache_expand_string_ab", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "download_monit_report_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dy_select_anchor_hide_max_num_exp", 31744, 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_custom_executor_empty_submit", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "exp_detail_slide_back_style", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_ad_component_preload_version", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_cache_quick_async_init", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "setting_clean_cache_support_non_scene", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_share_photos_volume_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_share_watch_live_volume_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_notice_card_manager_style_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_cache_total_width_exp", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_feed_slide_error_trigger_config", 31744, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hubble_state_manager_no_element_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lottie_async_draw_size", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "nterp_jit_hotness_opt_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_custom_task_conflict_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_custom_task_mob_show_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_custom_error_mob_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_mob_trigger_end_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "popview_time_cost_opt_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "preset_effect_storage_clean_config_m", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "preset_model_storage_clean_config_m", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "preset_template_storage_clean_config_m", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_fav_tab_my_comps_opt_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_fav_tab_user_comps_opt_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_post_tab_my_comps_opt_v2_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_post_tab_user_comps_opt_v2_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_self_post_cache_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "recommend_detail_slide_back_style", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "region_mlock_opt_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("feed_related_video_enter_anim_duration", 250L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "thread_suspension_timeout_ab", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "optimize_top_tab_long_click_duration_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dmt_vp_predict_max_filter_frame", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "xiaoyi_donation_familiar_hour_interval", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("familiar_shake_guard_touch_duration", -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_notice_new_story_debug", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("familiar_tab_portrait_cold_launch_mob_limit_config", 24));
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        ABManager aBManager = ABManager.getInstance();
        C405090Fnk c405090Fnk = GamePromoteAnchorCgAB.LIZ;
        C405090Fnk c405090Fnk2 = (C405090Fnk) aBManager.getValueSafely(true, "gamecp_video_anchor_cg_config", 31744, C405090Fnk.class, c405090Fnk);
        if (c405090Fnk2 != null) {
            return c405090Fnk2;
        }
        return c405090Fnk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "offline_active_cache_video_store_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_cocreate_tag_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = FeedPrerenderBySurfaceDelay.LIZ;
        return Integer.valueOf(((Number) FeedPrerenderBySurfaceDelay.LIZ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "interaction_denoise_cocreator_chapter_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_desc_lines_count", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("works_detail_data_cache_expire_seconds", 1800));
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getIntValue("friends_tab_tracks_for_recommend_time_interval", 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "others_profile_ad_gap_time", 31744, 60));
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_drag_refresh_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_refresh_fix__no_scroll", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_refresh_test_no_scroll", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_refresh_toast_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if (((Number) JXPadAutoPlayExperiment.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_pad_auto_play", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "location_permission_dialog_display_position", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("dmt_fix_full_video_black_issue_parent_count", 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C12RQ c12rq = RestartHintConfig.LIZ;
        C12RQ c12rq2 = (C12RQ) settingsManager.getValueSafely("restart_hint_config", C12RQ.class, c12rq);
        if (c12rq2 == null) {
            C12RQ c12rq3 = RestartHintConfig.LIZ;
            return c12rq;
        }
        return c12rq2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        if (SwitchNetSetting.INSTANCE.isEnable()) {
            return C20135113je.LIZ;
        }
        return new InterfaceC19892912lg() { // from class: X.12iW
            @Override // X.InterfaceC19892912lg
            public final void LIZ() {
            }

            @Override // X.InterfaceC19892912lg
            public final void LIZJ(long j, String str, boolean z) {
            }

            @Override // X.InterfaceC19892912lg
            public final QArchLiveData<Boolean> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC19892912lg
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC19892912lg
            public final void LJI() {
            }

            @Override // X.InterfaceC19892912lg
            public final void LJII(String str, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19892912lg
            public final void onPlayPrepare(String str) {
            }

            @Override // X.InterfaceC19892912lg
            public final void onRenderFirstFrame(String str) {
            }

            @Override // X.InterfaceC19892912lg
            public final void reset(String str) {
            }

            @Override // X.InterfaceC19892912lg
            public final void LJIIIIZZ(InterfaceC20134313jW listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.InterfaceC19892912lg
            public final void LIZIZ(int i, int i2, Aweme aweme, Aweme aweme2) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_interaction_component_avoid_num_threshold", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_recommend_label_related_action_frequency_count_digg", 31744, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_recommend_label_related_action_frequency_count_play_progress", 31744, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_recommend_label_related_action_frequency_count_share", 31744, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_recommend_label_related_action_frequency_count_total", 31744, 15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "familiar_recommend_label_related_action_frequency_time_interval", 31744, 8L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("familiar_recommend_show_entrance_passive_store_max_size", 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_main_tab_right_tab_expose_num", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_bugfix_top_tab_show_clod_launch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hp_tab_bar_refresh_skin_threshold_after_background", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ds_installed_entry", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99ffffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "message_reach_common_dialog_disable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = HpTabBarRefreshSkinThresholdAfterBackgroundExp.LIZ;
        return Integer.valueOf(((Number) HpTabBarRefreshSkinThresholdAfterBackgroundExp.LIZ.getValue()).intValue() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tab_red_dot_check_delay", 31744, 3000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "top_tab_title_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_bubble_enable_intercept_mob", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = HotSpotChannelGuideShow.LIZ;
        boolean z = true;
        if (((Number) HotSpotChannelGuideShow.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "show_guide_in_hotspot_tab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hotspot_channel_optimize_reverse", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_channel_prefetch", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_channel_push_landing_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1affffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_channel_skylight_leak_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_channel_prefetch_cache", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_channel_route_prefetch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_skylight_lynx_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = ABBulletCardResetExp.LIZ;
        boolean z = true;
        if (((Number) ABBulletCardResetExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_bullet_card_reset_exp", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_audio_post_buffer_size", 1048576));
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_quick_share_btn_show_opt_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_feed_quick_share_playx_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        boolean z = false;
        if (iAppContextDepend != null && iAppContextDepend.isDebug()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99ffffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_upload_speed_test_interval", 300000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("csb_box_init_page_count", 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_global_plane_avatar_interval", 3600));
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_timestamp_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = ABImChangePictureReplySetting.LIZ;
        boolean z = true;
        if (((Number) ABImChangePictureReplySetting.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ffffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "badge_contain_mytab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_chat_push_dialog_frequency_time", 24));
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getIntValue("im_fans_creator_red_packet_role_setting", 19));
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_support_live_photo_key", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = AbIMChatRoomActionBarMemCache.LIZ;
        boolean z = true;
        if (((Number) AbIMChatRoomActionBarMemCache.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = PushBannerFrequencyControlSetting.LIZ;
        return Long.valueOf(((Number) PushBannerFrequencyControlSetting.LIZ.getValue()).intValue() * 60 * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("push_banner_frequency_control_setting", 10080));
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("im_sky_eye_global_dialog_launch_delay", 15000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_sky_eye_global_dialog_max_cache_count", 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pull_extend_overdraw_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = IMPadLandScopeOptExp.LIZ;
        boolean z = true;
        if (((Number) IMPadLandScopeOptExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_pad_opt_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_session_hint_emoji_count_setting", 25));
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_vibrate_condition", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("inner_push_anim_duration", 300L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        float fCoerceAtMost;
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fontMode.getFontScale(), 1.3f);
        } else {
            fCoerceAtMost = 1.0f;
        }
        return Float.valueOf(fCoerceAtMost);
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_pad_landscape_video_height_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        CertAuthEntry.Companion.checkSDKCert(TokenCert.Companion.with("bpea-preload"), null, "BPEA", "preLoad");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "block_relief_strategy_thread_priority_boot", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("location_common_click_outside_time_diff_for_mob_setting", 600L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_auto_rotate_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "landscape_auto_rotate_switch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "exit_back_time_threshold_ms", 31744, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_android_night_mode_color_abnormal", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(((Number) SideBarMiniAppOrGameOptAB.LIZ.getValue()).intValue() & 8191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((((Number) SideBarMiniAppOrGameOptAB.LIZ.getValue()).intValue() & 8192) == 8192) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((((Number) SideBarMiniAppOrGameOptAB.LIZ.getValue()).intValue() & 8191) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sidebar_mini_app_game_preload_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
        if (lunaDownloadDelegate == null || lunaDownloadDelegate.LIZIZ() == null) {
            LunaDownloadUtils.LJIIIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_card_click_guide_max_times", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_video_banner_cache_size_limit", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_video_banner_req_timeout_limit", 31744, 3000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "custom_pure_request_interceptor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_general_notice_page_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_general_notice_page_preload_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_video_preload_parallel_num", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_fold_adapt_dux_info_panel_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bugfix_comment_split_enable", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bugfix_multi_screen_get_window_width", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "is_dy_pad_multi_app", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "is_hs_pad_multi_app", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mi_pad_continue_play", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_multi_ui_component_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_execute_operation_in_dy_pad_mode", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_home_feed_lite_gold_entrance", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_jingxuan_ui_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_jingxuan_theater_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_profile_page_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_screen_cast_sink_multi_apps", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "shop_member_multi_screen_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "libra_pad_story_progress_bar_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_comment_split_horizontal_touch_event", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_bottom_control_clean_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "multi_screen_scale_reset_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = SeriesMixAwemeNoPreview.LIZ;
        boolean z = true;
        if (((Number) SeriesMixAwemeNoPreview.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "series_mix_aweme_no_preview", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return (ITraceMonitorApi.API) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast.amemv.com").build().create(ITraceMonitorApi.API.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_center_cache_strategy_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = RelatedBarIntoPlayletInnerOptExperiment.LIZ;
        boolean z = true;
        if (((Number) RelatedBarIntoPlayletInnerOptExperiment.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "related_bar_into_playlet_inner_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = SeriesBarNativeEnable.LIZ;
        boolean z = true;
        if (((Number) SeriesBarNativeEnable.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "series_bottom_bar_native_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "series_push_landing_page", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "plugin_output_log_level", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "life_creation_poi_list_enable_prefetch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "life_creation_poi_list_enable_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "poi_location_request_freq_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "traffic_live_balance", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("privacy_route_limit", 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("click_publish_to_start_task_interval_time_stamp", 8000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("post_locate_magic_number_bias", 50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        InterfaceC19870312i2 imPopViewFrequencyManager = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().getImPopViewFrequencyManager();
        Intrinsics.checkNotNull(imPopViewFrequencyManager);
        return imPopViewFrequencyManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = EnterpriseDisableCommerceSettings.LIZ;
        boolean z = true;
        if (((Number) EnterpriseDisableCommerceSettings.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = EnterpriseTransformDynamicSettings.LIZ;
        boolean z = true;
        if (((Number) EnterpriseTransformDynamicSettings.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = HotSortPreloadFixSettings.LIZ;
        boolean z = true;
        if (((Number) HotSortPreloadFixSettings.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "cast_search_ui_panel_opt_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "cast_start_query_time", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_parallel_upload_reduce_produce_threshold", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        Lazy lazy = AICreationAddOtherPluginResources.LIZ;
        if (((Number) AICreationAddOtherPluginResources.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_configuration_temporary_mcc", 1268520685));
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mlv_direct_upload_mp4_header_size", 31744, 5120));
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_pre_load_max_number", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sp_ve_wait_data_time_out", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if (((Number) ToolRecordFakeFrameDriveBeauty.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        int i = 2;
        if ((((Number) ToolRecordFakeFrameDriveBeauty.LIZ.getValue()).intValue() & 2) == 0) {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        if ((((Number) ToolRecordFakeFrameDriveBeauty.LIZ.getValue()).intValue() & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_record_fake_frame_drive_beauty", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ecom_photo_search_target15", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "message_reach_replace_feed_recommend_alert", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = SearchFilterDumplicateShowFix.LIZ;
        boolean z = true;
        if (((Number) SearchFilterDumplicateShowFix.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_filter_dumplicate_show_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_render_lock", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = SearchOuterBarCommonLabelEnable.LIZ;
        boolean z = true;
        if (((Number) SearchOuterBarCommonLabelEnable.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetworkConfigProvider.class, false);
        if (serviceFromMap != null) {
            return (INetworkConfigProvider) serviceFromMap;
        }
        return NetworkConfigProvider.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = AIGCStickerTaskExpireDuration.LIZ;
        return Long.valueOf(((Number) AIGCStickerTaskExpireDuration.LIZ.getValue()).intValue() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "record_enlarge_upload_time_duration", 31744, 900));
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "setting_search_highlight_delay", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C12YE c12ye = MiniOptConfig.LIZ;
        C12YE c12ye2 = (C12YE) settingsManager.getValueSafely("mini_optimize_config", C12YE.class, c12ye);
        if (c12ye2 == null) {
            C12YE c12ye3 = MiniOptConfig.LIZ;
            return c12ye;
        }
        return c12ye2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("shoot_page_music_auto_play_fade_out_time", 2000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "shoot_position_create_enable_smart_recognition", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "recent_delete_entrance_request_count", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "notice_cache_max_size", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("2024_pitaya_timer_interval", 60L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("activity_video_auto_close_big_view_time", 3L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "effect_time_nearby_interval", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "draft_ui_new_mb_format_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_topic_publish_inner_flow_bottom_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "flow_toast_style_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(AppContextManager.INSTANCE.getApplicationContext(), null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
            return null;
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "update_check_downloading_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        long j;
        int intValue = ABManager.getInstance().getIntValue(true, "update_dialog_cold_launch_delay", 31744, 10);
        if (intValue < 0) {
            Lazy lazy = UpdateColdBootCheckDelayTimeExp.LIZ;
            j = 10;
        } else {
            j = intValue;
        }
        return Long.valueOf(j * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "update_dialog_avoid_other_dialog_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = UpdateDialogCanShowTabListExp.LIZ;
        return (List) aBManager.getValueSafely(true, "update_dialog_can_show_tab_list", 31744, List.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        List list = (List) UpdateDialogCanShowTabListExp.LIZ.getValue();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "update_dialog_diff_package_cache_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "android_update_dialog_ignore_server_limit", 31744, false) || !C2254751D6w.LIZIZ.LIZIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "android_update_dialog_split_package_type", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = UpdateDialogStyleSetting.LIZ;
        return (C19816612Yn) settingsManager.getValueSafely("update_dialog_config", C19816612Yn.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "update_dialog_use_pizza", 31744, false) || !C2254751D6w.LIZIZ.LIZIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "android_update_dialog_use_popview", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "update_downloading_cache_expired_time", 31744, 24) * 60 * 60 * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "update_downloading_package_cache_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "android_update_gray_apk_exit_trigger_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "android_update_gray_apk_pre_download_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "update_gray_cache_expired_time", 31744, 24) * 60 * 60 * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "android_update_helper_init_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "android_update_dialog_ignore_server_latency", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "update_install_save_video_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "update_install_save_video_just_recommend_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "update_jump_install_mob_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "update_jump_install_toast_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "update_jump_install_toast_gravity_ab", 31744, 0);
        Lazy lazy = UpdateJumpInstallSaveVideoToastGravityAB.LIZ;
        if (intValue != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sim_radar_transmitter_sdk_kernel_log_lever_exp", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sim_radar_transmitter_sdk_kernel_log_lever_precise_exp", 31744, 50331648));
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sim_radar_transmitter_sdk_log_notify_level_exp", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_prerender_by_surface_delay", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = WatchLaterRemoveFix.LIZ;
        boolean z = true;
        if (((Number) WatchLaterRemoveFix.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "watch_later_remove_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = WatchLaterSidebarRefresh.LIZ;
        boolean z = true;
        if (((Number) WatchLaterSidebarRefresh.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "watch_later_jx_sidebar_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mlv_progress_from_zero_threshold", 31744, 180000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mlv_publish_progress_start_from_zero", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("bugfix_change_speed_video_compile_fps", 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        Lazy lazy = ImChatFpsReportUseDropFrameExperiment.LIZ;
        if (((Number) ImChatFpsReportUseDropFrameExperiment.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_fps_trace_monitor_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        Lazy lazy = ImEnterChatDrawListDetailExperiment.LIZ;
        if (((Number) ImEnterChatDrawListDetailExperiment.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$816(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_enter_chat_draw_msg_list_detail", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$817(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "download_task_manager_bugfix1", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$819(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$820(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ((int) (18 * 1.15f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFDFD"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0CFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFF5F5"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08FE2C55"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFDFD"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0CFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFF5F5"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return new C19686611tV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08FE2C55"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CollectionsKt__CollectionsKt.mutableListOf("click_start", "click_pause", "click_continue", "download_finish", "download_failed", "install_finish", "install_failed", "click_install", "download_notification_pause", "download_notification_continue", "download_cancel", "install_view_result");
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start registerWsDataReceive---currentThread = ");
        sb.append(ThreadMethodProxy.currentThread());
        GameCPLogger.LIZ("WebSocket", StringBuilderCache.release(sb));
        ((InterfaceC19762112Do) GameWsManager.LIZ.getValue()).LIZIZ(new C11LM());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        JSONObject netRespFilterSettings = ((IBdpSettingService) BdpManager.getInst().getService(IBdpSettingService.class)).getNetRespFilterSettings();
        if (netRespFilterSettings == null) {
            netRespFilterSettings = new JSONObject();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network_response_monitor_config = ");
        sb.append(netRespFilterSettings);
        BdpLogger.d("BdpNetRespFilter", StringBuilderCache.release(sb));
        return netRespFilterSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CollectionsKt__CollectionsKt.mutableListOf(new C12WO() { // from class: X.12Vp
            @Override // X.C12WO
            public final AppLinkResult intercept(C12WB chain) {
                boolean z;
                Object objCreateFailure;
                InterfaceC19563611Zf interfaceC19563611Zf;
                String scheme;
                boolean zStartsWith$default;
                List<String> listLIZJ;
                Intrinsics.checkNotNullParameter(chain, "chain");
                C12W5 c12w5 = chain.LIZIZ;
                if (c12w5.LIZIZ == null) {
                    C12W7.LIZ("context not init");
                    AppLinkResult.Type.Companion.getClass();
                    AppLinkResult.Message.Companion.getClass();
                    return new AppLinkResult(-1, 15);
                }
                String str = c12w5.LIZLLL.LJFF;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                Object obj = null;
                if (!z && (scheme = Uri.parse(str).getScheme()) != null) {
                    if (C0WAV.LIZ().optInt("enable_snssdk_url", 0) == 1) {
                        zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(scheme, "snssdk", false, 2, null);
                    } else {
                        zStartsWith$default = false;
                    }
                    C12WA c12wa = C19585611dD.LIZ.get();
                    if ((c12wa == null || (listLIZJ = c12wa.LIZJ()) == null || !listLIZJ.contains(scheme)) && !zStartsWith$default && !Intrinsics.areEqual(scheme, "microgame") && !Intrinsics.areEqual(scheme, "microapp") && !Intrinsics.areEqual(scheme, "sslocal") && !Intrinsics.areEqual(scheme, "aweme") && !Intrinsics.areEqual(scheme, "bytedance") && !Intrinsics.areEqual(scheme, "intent")) {
                        return chain.LIZ();
                    }
                }
                try {
                    objCreateFailure = new JSONObject().putOpt("do_not_handle_url", chain.LIZIZ.LIZLLL.LJFF);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.int2.url4.RulerCheckInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                C19808612Vl.LJIIIZ("bdal_ruler_not_match", (JSONObject) obj);
                AppLinkResult.Type.Companion.getClass();
                AppLinkResult.Message.Companion.getClass();
                AppLinkResult appLinkResult = new AppLinkResult(-1, 12);
                C19807512Va c19807512Va = chain.LIZIZ.LIZ;
                C11ZY c11zy = c19807512Va.LIZ;
                if (c11zy != null && c11zy.LIZLLL && (interfaceC19563611Zf = c19807512Va.LIZIZ) != null) {
                    interfaceC19563611Zf.onResponse(appLinkResult);
                }
                return appLinkResult;
            }
        }, new C12WO() { // from class: X.12Vr
            @Override // X.C12WO
            public final AppLinkResult intercept(C12WB chain) {
                InterfaceC19563611Zf interfaceC19563611Zf;
                Intrinsics.checkNotNullParameter(chain, "chain");
                C12VK c12vk = chain.LIZIZ.LIZLLL;
                if (c12vk.LIZLLL && c12vk.LJIIIIZZ) {
                    String str = c12vk.LJFF;
                    if (str != null && str.length() != 0) {
                        JSONArray jSONArrayOptJSONArray = C0WAV.LIZ().optJSONArray("settings_block_list");
                        if (jSONArrayOptJSONArray != null && ((ArrayList) C0WAV.LIZIZ).isEmpty()) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                List<String> list = C0WAV.LIZIZ;
                                String strOptString = jSONArrayOptJSONArray.optString(i);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "blockJsonArray.optString(i)");
                                ((ArrayList) list).add(strOptString);
                            }
                        }
                        ArrayList arrayList = (ArrayList) C0WAV.LIZIZ;
                        arrayList.addAll(((C0IQQ) chain.LIZIZ.LIZJ.getValue()).LIZ);
                        String str2 = chain.LIZIZ.LIZLLL.LJFF;
                        Intrinsics.checkNotNull(str2);
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (StringsKt__StringsJVMKt.startsWith$default(str2, (String) next, false, 2, null)) {
                                if (next != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str2);
                                    sb.append(" in blockList");
                                    String strRelease = StringBuilderCache.release(sb);
                                    C12W1.LIZ.getClass();
                                    C12W1.LIZIZ().LIZ(3, strRelease);
                                    C19807512Va c19807512Va = chain.LIZIZ.LIZ;
                                    c19807512Va.LIZLLL.LJIIJ = true;
                                    C19808612Vl.LIZJ("applink_click", null, c19807512Va);
                                    AppLinkResult.Type.Companion.getClass();
                                    AppLinkResult.Message.Companion.getClass();
                                    AppLinkResult appLinkResult = new AppLinkResult(1, 18);
                                    C19807512Va c19807512Va2 = chain.LIZIZ.LIZ;
                                    C11ZY c11zy = c19807512Va2.LIZ;
                                    if (c11zy != null && c11zy.LIZLLL && (interfaceC19563611Zf = c19807512Va2.LIZIZ) != null) {
                                        interfaceC19563611Zf.onResponse(appLinkResult);
                                    }
                                    return appLinkResult;
                                }
                            }
                        }
                        return chain.LIZ();
                    }
                    return chain.LIZ();
                }
                return chain.LIZ();
            }
        }, new C12WO() { // from class: X.12Vs
            @Override // X.C12WO
            public final AppLinkResult intercept(C12WB chain) {
                Object objCreateFailure;
                Object objCreateFailure2;
                InterfaceC19563611Zf interfaceC19563611Zf;
                Intrinsics.checkNotNullParameter(chain, "chain");
                String str = chain.LIZIZ.LIZLLL.LJFF;
                String scheme = Uri.parse(str).getScheme();
                Object obj = null;
                if (!StringsKt__StringsJVMKt.equals$default(scheme, "https", false, 2, null) && !StringsKt__StringsJVMKt.equals$default(scheme, "http", false, 2, null)) {
                    return chain.LIZ();
                }
                if (C19809412Vt.LIZJ(str)) {
                    try {
                        objCreateFailure = new JSONObject().putOpt("open_url", str).put("cid", chain.LIZIZ.LIZLLL.LIZIZ);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.int2.url4.HttpCheckInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    C19808612Vl.LJIIIZ("bdal_applink_quick_url_http", (JSONObject) objCreateFailure);
                    if (str != null && str.length() != 0 && C0WAV.LIZ().optInt("enable_change_quick_url", 0) != 0) {
                        if (StringsKt__StringsJVMKt.startsWith$default(str, "http://hapjs.org/app", false, 2, null)) {
                            chain.LIZIZ.LIZLLL.LJFF = StringsKt__StringsJVMKt.replace$default(str, "http://hapjs.org/app", "hap://app", false, 4, (Object) null);
                        } else {
                            chain.LIZIZ.LIZLLL.LJFF = StringsKt__StringsJVMKt.replace$default(str, "https://hapjs.org/app", "hap://app", false, 4, (Object) null);
                        }
                    }
                    return chain.LIZ();
                }
                try {
                    objCreateFailure2 = new JSONObject().putOpt("do_not_handle_url", str);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.ad.app65.int2.url4.HttpCheckInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                    obj = objCreateFailure2;
                }
                C19808612Vl.LJIIIZ("bdal_ruler_not_match", (JSONObject) obj);
                AppLinkResult.Type.Companion.getClass();
                AppLinkResult.Message.Companion.getClass();
                AppLinkResult appLinkResult = new AppLinkResult(-1, 12);
                C19807512Va c19807512Va = chain.LIZIZ.LIZ;
                C11ZY c11zy = c19807512Va.LIZ;
                if (c11zy != null && c11zy.LIZLLL && (interfaceC19563611Zf = c19807512Va.LIZIZ) != null) {
                    interfaceC19563611Zf.onResponse(appLinkResult);
                }
                return appLinkResult;
            }
        }, new C12WO() { // from class: X.12Vq
            public static AppLinkResult LIZ(C12WB c12wb) {
                InterfaceC19563611Zf interfaceC19563611Zf;
                C12W1.LIZ.getClass();
                C12W1.LIZIZ().LIZ(3, "isAutoJump");
                C19807512Va c19807512Va = c12wb.LIZIZ.LIZ;
                c19807512Va.LIZLLL.LJIIJ = true;
                C19808612Vl.LIZJ("auto_open", null, c19807512Va);
                AppLinkResult.Type.Companion.getClass();
                AppLinkResult.Message.Companion.getClass();
                AppLinkResult appLinkResult = new AppLinkResult(1, 16);
                C19807512Va c19807512Va2 = c12wb.LIZIZ.LIZ;
                C11ZY c11zy = c19807512Va2.LIZ;
                if (c11zy != null && c11zy.LIZLLL && (interfaceC19563611Zf = c19807512Va2.LIZIZ) != null) {
                    interfaceC19563611Zf.onResponse(appLinkResult);
                }
                return appLinkResult;
            }

            /* JADX WARN: Code restructure failed: missing block: B:36:0x008d, code lost:
            
                if (r4 != null) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
            
                r11.LIZIZ.LIZ.LIZLLL.LIZ = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x009b, code lost:
            
                return r11.LIZ();
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x00c2, code lost:
            
                return LIZ(r11);
             */
            @Override // X.C12WO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ad.applinksdk.model.AppLinkResult intercept(X.C12WB r11) {
                /*
                    Method dump skipped, instructions count: 302
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19809112Vq.intercept(X.12WB):com.ss.android.ad.applinksdk.model.AppLinkResult");
            }
        }, new C19808512Vk());
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        return CollectionsKt__CollectionsKt.mutableListOf("click_start", "click_pause", "click_continue", "download_finish", "download_failed", "install_finish", "install_failed", "click_install", "download_notification_pause", "download_notification_continue", "download_cancel", "install_view_result");
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        try {
            if (C2319031FjG.LJ()) {
                return new C19575311bY(true, LivePhotoEditExperiments.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, 10000, false);
            }
            ABManager aBManager = ABManager.getInstance();
            C19575311bY c19575311bY = DownloadCacheInitOpt.LIZ;
            C19575311bY c19575311bY2 = (C19575311bY) aBManager.getValueSafely(true, "download_cache_init_opt", 31744, C19575311bY.class, c19575311bY);
            if (c19575311bY2 == null) {
                C19575311bY c19575311bY3 = DownloadCacheInitOpt.LIZ;
                return c19575311bY;
            }
            return c19575311bY2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.set1.DownloadCacheInitOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C19575311bY c19575311bY4 = DownloadCacheInitOpt.LIZ;
            return DownloadCacheInitOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        AdPushParamsExperiment.Data data = AdPushParamsExperiment.LIZ;
        AdPushParamsExperiment.Data data2 = (AdPushParamsExperiment.Data) ExperimentManager.getExperimentValue("cloud_game_ad_push_interval", AdPushParamsExperiment.Data.class, data, false, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getIntervalData:");
        sb.append(data2.getFirst_interval());
        sb.append(", ");
        sb.append(data2.getSecond_interval());
        ALog.i("AdPushParams", StringBuilderCache.release(sb));
        if (data2 != data) {
            ALog.i("AdPushParams", "receive abtest");
            ExperimentManager.getExperimentValue("cloud_game_ad_push_interval", AdPushParamsExperiment.Data.class, data, false, true);
        }
        return data2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        LegouDownloadOptConfig legouDownloadOptConfig = (LegouDownloadOptConfig) ABManager.getInstance().getValueSafely(true, "legou_download_opt_v2", 31744, LegouDownloadOptConfig.class, LegouDownloadOptAB.LIZ);
        C12O4.LIZLLL("legou download config " + legouDownloadOptConfig);
        return legouDownloadOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C19572411b5 c19572411b5 = AdOrderRecordServiceSettings.LIZ;
            C19572411b5 c19572411b52 = (C19572411b5) settingsManager.getValueSafely("ad_service_record_settings", C19572411b5.class, c19572411b5);
            if (c19572411b52 == null) {
                C19572411b5 c19572411b53 = AdOrderRecordServiceSettings.LIZ;
                return c19572411b5;
            }
            return c19572411b52;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.AdOrderRecordServiceSettings$adOrderRecordAB$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C19572411b5 c19572411b54 = AdOrderRecordServiceSettings.LIZ;
            return AdOrderRecordServiceSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("命中实验：");
        sb.append(C407060Fqv.LIZ.getValue());
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        if (CustomInstaller.LIZJ()) {
            return new C19594711eg();
        }
        return new C19594811eh();
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C19822412aJ c19822412aJ = PopViewInterceptorsDemotionStrategySettings.LIZ;
            C19822412aJ c19822412aJ2 = (C19822412aJ) settingsManager.getValueSafely("awe_alert_demotion_strategy_interceptors", C19822412aJ.class, c19822412aJ);
            if (c19822412aJ2 != null) {
                return c19822412aJ2;
            }
            return c19822412aJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.PopViewInterceptorsDemotionStrategySettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return PopViewInterceptorsDemotionStrategySettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        if (!WorldActivityManager.LJ) {
            if (WorldActivityManager.LJI == null) {
                LogUtil.LIZ("WorldActivity", "menuState is null");
                WorldTechMonitor.monitorException("menuStateNull", "");
            }
            if (WorldActivityManager.LJI == null && !WorldActivityManager.LJIIL && WorldActivityManager.LJIILIIL) {
                WorldActivityManager.LJFF();
                LogUtil.LIZ("WorldActivity", "releaseAll in saveMenuState callback.");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("firstUnLock : ");
        boolean z2 = true;
        if ((RenderUnlockExperiment.LIZ() & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if ((RenderUnlockExperiment.LIZ() & 1) != 1) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unLockForever : ");
        boolean z2 = true;
        if ((RenderUnlockExperiment.LIZ() & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if ((RenderUnlockExperiment.LIZ() & 2) != 2) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$124(kotlin.jvm.internal.AFLambdaS337S0000000_39 r5) {
        /*
            r5 = 0
            X.11nt r0 = X.C19651811nt.LIZ     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L1c
            X.11nq r0 = (X.C19651511nq) r0     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L1a
            int r1 = r0.LIZJ()     // Catch: java.lang.Throwable -> L1c
            r0 = 1
            if (r1 != r0) goto L1a
        L12:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L1c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1c
            goto L2f
        L1a:
            r0 = 0
            goto L12
        L1c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.bu.hy.GameDetailLynxConfigProvider$lyncCacheInContext$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L2f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L36
            r1 = 0
        L36:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L3e
            boolean r5 = r1.booleanValue()
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS337S0000000_39.invoke$124(kotlin.jvm.internal.AFLambdaS337S0000000_39):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$126(kotlin.jvm.internal.AFLambdaS337S0000000_39 r5) {
        /*
            r5 = 0
            X.11nt r0 = X.C19651811nt.LIZ     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L1c
            X.11nq r0 = (X.C19651511nq) r0     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L1a
            int r1 = r0.LJI()     // Catch: java.lang.Throwable -> L1c
            r0 = 1
            if (r1 != r0) goto L1a
        L12:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L1c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1c
            goto L2f
        L1a:
            r0 = 0
            goto L12
        L1c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.bu.hy.GameDetailLynxConfigProvider$optLynxInitParams$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L2f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L36
            r1 = 0
        L36:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L3e
            boolean r5 = r1.booleanValue()
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS337S0000000_39.invoke$126(kotlin.jvm.internal.AFLambdaS337S0000000_39):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$129(kotlin.jvm.internal.AFLambdaS337S0000000_39 r5) {
        /*
            r5 = 0
            X.11nt r0 = X.C19651811nt.LIZ     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L1c
            X.11nq r0 = (X.C19651511nq) r0     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L1a
            int r1 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L1c
            r0 = 1
            if (r1 != r0) goto L1a
        L12:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L1c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1c
            goto L2f
        L1a:
            r0 = 0
            goto L12
        L1c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.bu.hy.GameDetailLynxConfigProvider$preLoadEnableWhenLiveRoomIdle$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L2f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L36
            r1 = 0
        L36:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L3e
            boolean r5 = r1.booleanValue()
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS337S0000000_39.invoke$129(kotlin.jvm.internal.AFLambdaS337S0000000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Gson gson = GsonHelper.get();
        GsonBuilder gsonBuilder = C19776212Iz.LIZ;
        gsonBuilder.registerTypeAdapter(C19759312Cm.class, new BaseResponseTypeAdapter(gson));
        gsonBuilder.registerTypeAdapter(C19759412Cn.class, new ResponseTypeAdapter(gson));
        gsonBuilder.registerTypeAdapter(C12J1.class, new BaseListResponseTypeAdapter(gson));
        gsonBuilder.registerTypeAdapter(C12J3.class, new ListResponseTypeAdapter(gson));
        Intrinsics.checkNotNull(gson);
        gsonBuilder.registerTypeAdapter(AbstractC19782212Lh.class, new SimpleResponseInstanceCreator(gson));
        gsonBuilder.registerTypeAdapter(ExtraResponse.class, new ExtraResponseInstanceCreator(gson));
        gsonBuilder.registerTypeAdapter(AbstractC19782412Lj.class, new EmptyResponseInstanceCreator(gson));
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject httpStatusCode = ((IBdpScreenshotFeedbackService.NetFilterConfig) BdpNetVoucherStrategy.LIZ.getValue()).getHttpStatusCode();
        if (httpStatusCode != null && (jSONArrayOptJSONArray = httpStatusCode.optJSONArray("contains")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("containedCode is ");
        sb.append(arrayList);
        BdpLogger.d("BdpNetVoucherStrategy", StringBuilderCache.release(sb));
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject httpStatusCode = ((IBdpScreenshotFeedbackService.NetFilterConfig) BdpNetVoucherStrategy.LIZ.getValue()).getHttpStatusCode();
        if (httpStatusCode != null && (jSONArrayOptJSONArray = httpStatusCode.optJSONArray("not_contains")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notContainedCode is ");
            sb.append(arrayList);
            BdpLogger.d("BdpNetVoucherStrategy", StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject httpPath = ((IBdpScreenshotFeedbackService.NetFilterConfig) BdpNetVoucherStrategy.LIZ.getValue()).getHttpPath();
        if (httpPath != null && (jSONArrayOptJSONArray = httpPath.optJSONArray("regex_not_match")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("regexNotMatchPath is ");
        sb.append(arrayList);
        BdpLogger.d("BdpNetVoucherStrategy", StringBuilderCache.release(sb));
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject httpResponse = ((IBdpScreenshotFeedbackService.NetFilterConfig) BdpNetVoucherStrategy.LIZ.getValue()).getHttpResponse();
        if (httpResponse != null && (jSONArrayOptJSONArray = httpResponse.optJSONArray("regex_not_match")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("regexNotMatchResponse is ");
        sb.append(arrayList);
        BdpLogger.d("BdpNetVoucherStrategy", StringBuilderCache.release(sb));
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        if (ProcessUtil.isMiniGameProcess(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication())) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"minigame.zijieapi.com", "lf3-mgsdk-sign.dailygn.com", "lf6-mgsdk-sign.dailygn.com", "lf9-mgsdk-sign.dailygn.com"});
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"i.snssdk.com", "ma.zijieapi.com", "mon.zijieapi.com", "lf3-developer-sign.bytemastatic.com", "lf6-developer-sign.bytemastatic.com", "lf3-open-ma-pkg-sign.bytemastatic.com", "lf6-open-ma-pkg-sign.bytemastatic.com", "lf9-open-ma-pkg-sign.bytemastatic.com", "lf26-open-ma-pkg-sign.bytemastatic.com"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) throws NoSuchMethodException, SecurityException {
        Class superclass = AppBarLayout.Behavior.class.getSuperclass();
        Method declaredMethod = null;
        if (superclass != null) {
            try {
                declaredMethod = superclass.getDeclaredMethod("animateOffsetTo", CoordinatorLayout.class, AppBarLayout.class, Integer.TYPE, Float.TYPE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.foldview.BaseLynxFoldView$animateOffsetToMethod$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init animateOffsetToMethod error ");
                sb.append(e.getMessage());
                LLog.e("LynxFoldView", StringBuilderCache.release(sb));
            }
        }
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) throws NoSuchMethodException, SecurityException {
        Class superclass = AppBarLayout.Behavior.class.getSuperclass();
        Method declaredMethod = null;
        if (superclass != null) {
            try {
                Class<?> cls = Integer.TYPE;
                declaredMethod = superclass.getDeclaredMethod("setHeaderTopBottomOffset", CoordinatorLayout.class, AppBarLayout.class, cls, cls, cls);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.foldview.BaseLynxFoldView$offsetWithoutAnimToMethod$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init animateOffsetToMethod error ");
                sb.append(e.getMessage());
                LLog.e("LynxFoldView", StringBuilderCache.release(sb));
            }
        }
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        RouteInterceptor cJSkmDefaultRouteInterceptor;
        RouteInterceptor cJFkmDefaultRouteInterceptor;
        IHostEnvController envController;
        RouteInterceptor[] routeInterceptorArr = new RouteInterceptor[2];
        CJSkm.INSTANCE.getClass();
        CJSkm.LIZJ("getRouteInterceptor");
        if (CJSkm.LIZIZ()) {
            cJSkmDefaultRouteInterceptor = CJSkm.LIZ().getRouteInterceptor();
        } else {
            cJSkmDefaultRouteInterceptor = new CJSkmDefaultRouteInterceptor();
        }
        routeInterceptorArr[0] = cJSkmDefaultRouteInterceptor;
        CJFkm.INSTANCE.getClass();
        Lazy lazy = CJFkm.LIZ;
        ALogService aLogService = (ALogService) lazy.getValue();
        if (aLogService != null) {
            aLogService.i("CJFkm", "getRouteInterceptor");
        }
        CJHostService cJHostService = (CJHostService) CJFkm.LIZIZ.getValue();
        if (cJHostService != null && (envController = cJHostService.getEnvController()) != null && envController.getPluginInfo() != null) {
            CJFkmService cJFkmService = (CJFkmService) CJFkm.LIZJ.getValue();
            if (cJFkmService == null || (cJFkmDefaultRouteInterceptor = cJFkmService.getRouteInterceptor()) == null) {
                cJFkmDefaultRouteInterceptor = new CJFkmDefaultRouteInterceptor();
            }
        } else {
            ALogService aLogService2 = (ALogService) lazy.getValue();
            if (aLogService2 != null) {
                aLogService2.i("CJFkm", "getRouteInterceptor: plugin is not installed");
            }
            cJFkmDefaultRouteInterceptor = new CJFkmDefaultRouteInterceptor();
        }
        routeInterceptorArr[1] = cJFkmDefaultRouteInterceptor;
        return CollectionsKt__CollectionsKt.listOf((Object[]) routeInterceptorArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        String str = "";
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("sp_gamecp_debug_tool", 0).getString("GameCPDownloadFailConfig", "");
        if (string != null) {
            str = string;
        }
        if (!TextUtils.isEmpty(str)) {
            GameCPLogger.LIZ("DisasterRecoveryManager", str);
            try {
                return (C0ISK) new Gson().fromJson(str, C0ISK.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.rec40.DisasterRecoveryManager$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return new SettingKey<C0ISK>() { // from class: X.11Rc
                    {
                        new C0ISK(true, new ArrayList());
                        new C0ISK(true, new ArrayList());
                    }
                }.getValue();
            }
        }
        return new SettingKey<C0ISK>() { // from class: X.11Rc
            {
                new C0ISK(true, new ArrayList());
                new C0ISK(true, new ArrayList());
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ("NativeWorldProxy", "downgrade to cloud game.");
        String engineType = WorldEngineType.CLOUD_GAME.getValue();
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeWorldProxy, engineType:");
        sb.append(engineType);
        sb.append(", newPage:");
        sb.append(false);
        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
        WorldActivityManager.LJI(engineType, null, null, null, null);
        C12QW.LIZ("unity_process_die_count");
        C12QW.LIZ("unity_process_die_time");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        String str;
        String[] strArr = new String[3];
        StringBuilder sb = StringBuilderCache.get();
        UpdateManager.LIZ.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(UpdateManager.LJIIIIZZ());
        sb2.append('/');
        sb2.append("install_dmt.apk");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(".tp");
        strArr[0] = StringBuilderCache.release(sb);
        StringBuilder sb3 = StringBuilderCache.get();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(UpdateManager.LJIIIIZZ());
        sb4.append('/');
        sb4.append("install_dmt.apk.diff");
        sb3.append(StringBuilderCache.release(sb4));
        sb3.append(".tp");
        strArr[1] = StringBuilderCache.release(sb3);
        UpdateHelper updateHelper = UpdateHelper.LJJJ;
        if (updateHelper != null) {
            str = updateHelper.LJII;
        } else {
            str = null;
        }
        strArr[2] = str;
        return CollectionsKt__CollectionsKt.listOfNotNull((Object[]) strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$128(kotlin.jvm.internal.AFLambdaS337S0000000_39 r13) {
        /*
            java.lang.String r10 = "geckoResReady="
            r13 = 0
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()     // Catch: java.lang.Throwable -> La7
            com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService r1 = r0.getBrowserService()     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = "game_promote_tools_lynx_douyin"
            java.lang.Long r0 = r1.getGeckoLatestChannelVersion(r0)     // Catch: java.lang.Throwable -> La7
            r11 = 0
            if (r0 == 0) goto L28
            long r2 = r0.longValue()     // Catch: java.lang.Throwable -> La7
        L19:
            X.11nt r1 = X.C19651811nt.LIZ     // Catch: java.lang.Throwable -> La7
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> La7
            X.11nq r0 = (X.C19651511nq) r0     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L2b
            long r4 = r0.LJFF()     // Catch: java.lang.Throwable -> La7
            goto L2d
        L28:
            r2 = 0
            goto L19
        L2b:
            r4 = 0
        L2d:
            r6 = 1
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 1
            if (r0 > 0) goto L3a
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 > 0) goto L3a
            r9 = 1
            goto L3b
        L3a:
            r9 = 0
        L3b:
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> La7
            X.11nq r0 = (X.C19651511nq) r0     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L4b
            int r0 = r0.LIZ()     // Catch: java.lang.Throwable -> La7
            if (r0 != r7) goto L4b
            r8 = 1
            goto L4c
        L4b:
            r8 = 0
        L4c:
            X.11mG r0 = X.C19641711mG.LIZ     // Catch: java.lang.Throwable -> La7
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> La7
            X.11mH r0 = (X.C19641811mH) r0     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L5d
            boolean r0 = r0.LJFF()     // Catch: java.lang.Throwable -> La7
            if (r0 != r7) goto L5d
            goto L5f
        L5d:
            r0 = 0
            goto L60
        L5f:
            r0 = 1
        L60:
            if (r0 == 0) goto L6d
            if (r9 != 0) goto L68
            int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r0 != 0) goto L72
        L68:
            if (r8 == 0) goto L72
        L6a:
            if (r7 != 0) goto L9f
            goto L74
        L6d:
            if (r9 == 0) goto L72
            if (r8 == 0) goto L72
            goto L6a
        L72:
            r7 = 0
            goto L6a
        L74:
            kotlin.Lazy r0 = com.bytedance.android.gamecp.business.hybrid.GameDetailLynxConfigProvider.LIZ     // Catch: java.lang.Throwable -> La7
            java.lang.String r6 = "GameDetailLynxConfigProvider"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7
            r1.<init>(r10)     // Catch: java.lang.Throwable -> La7
            r1.append(r9)     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = ", enableLynxPreload="
            r1.append(r0)     // Catch: java.lang.Throwable -> La7
            r1.append(r8)     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = ", minVersion="
            r1.append(r0)     // Catch: java.lang.Throwable -> La7
            r1.append(r4)     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = ", currentVersion="
            r1.append(r0)     // Catch: java.lang.Throwable -> La7
            r1.append(r2)     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> La7
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZJ(r6, r0)     // Catch: java.lang.Throwable -> La7
        L9f:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Throwable -> La7
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> La7
            goto Lba
        La7:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.bu.hy.GameDetailLynxConfigProvider$preLoadEnable$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        Lba:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto Lc1
            r1 = 0
        Lc1:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto Lc9
            boolean r13 = r1.booleanValue()
        Lc9:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS337S0000000_39.invoke$128(kotlin.jvm.internal.AFLambdaS337S0000000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        boolean z;
        Object objCreateFailure;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        String strLIZJ = C19686811tX.LIZ.getValue().LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z) {
            return null;
        }
        try {
            HashMap map = (HashMap) C19548911To.LJ(strLIZJ);
            String str = (String) map.get("xplay_container_height");
            if (str != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            } else {
                intOrNull = null;
            }
            String str2 = (String) map.get("xplay_container_width");
            if (str2 != null) {
                intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
            } else {
                intOrNull2 = null;
            }
            String str3 = (String) map.get("xplay_background_color");
            if (str3 == null) {
                str3 = "";
            }
            String strLIZIZ = C0PLE.LIZIZ(str3);
            String str4 = (String) map.get("xplay_container_radius");
            if (str4 != null) {
                intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str4);
            } else {
                intOrNull3 = null;
            }
            objCreateFailure = new C318940CVl(intOrNull, intOrNull2, strLIZIZ, intOrNull3);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.dat.clo57", "fsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C318940CVl) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$47(kotlin.jvm.internal.AFLambdaS337S0000000_39 r14) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS337S0000000_39.invoke$47(kotlin.jvm.internal.AFLambdaS337S0000000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS337S0000000_39 aFLambdaS337S0000000_39) {
        Integer numValueOf;
        C19816612Yn c19816612Yn;
        boolean z;
        String strLJIIL;
        String strLIZ;
        String strLIZLLL;
        String strLJFF;
        String strLIZIZ;
        String strLIZ2;
        String strLJI;
        String strLJIIL2;
        Lazy lazy = UpdateDialogStyleSetting.LIZ;
        String strLIZ3 = null;
        if (lazy.getValue() != null) {
            UpdateDialogStyle.Companion.getClass();
            Set<Integer> set = C0CZF.LIZIZ;
            C19816612Yn c19816612Yn2 = (C19816612Yn) lazy.getValue();
            if (c19816612Yn2 != null) {
                numValueOf = Integer.valueOf(c19816612Yn2.LJIIIZ());
            } else {
                numValueOf = null;
            }
            if (CollectionsKt___CollectionsKt.contains(set, numValueOf) && (c19816612Yn = (C19816612Yn) lazy.getValue()) != null) {
                String strLJIIJ = c19816612Yn.LJIIJ();
                if (strLJIIJ != null && strLJIIJ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && (strLIZLLL = c19816612Yn.LIZLLL()) != null && strLIZLLL.length() != 0 && (strLJFF = c19816612Yn.LJFF()) != null && strLJFF.length() != 0 && (strLIZIZ = c19816612Yn.LIZIZ()) != null && strLIZIZ.length() != 0 && (strLIZ2 = c19816612Yn.LIZ()) != null && strLIZ2.length() != 0 && (strLJI = c19816612Yn.LJI()) != null && strLJI.length() != 0) {
                    int iLJIIIZ = c19816612Yn.LJIIIZ();
                    boolean zLJIIIIZZ = c19816612Yn.LJIIIIZZ();
                    UpdateManager.LIZ.getClass();
                    C19765312Eu c19765312Eu = UpdateManager.LIZJ;
                    if (c19765312Eu != null) {
                        strLJIIL2 = c19765312Eu.LJIIL();
                    } else {
                        strLJIIL2 = null;
                    }
                    String strLIZ4 = C19816812Yp.LIZ(strLJIIL2, c19816612Yn.LJIIJ(), "发现新版本啦！");
                    String strLIZ5 = C19816812Yp.LIZ(UpdateManager.LJIIJ(), c19816612Yn.LIZLLL(), "升级最新版本，获取更好的使用体验");
                    int iLIZJ = c19816612Yn.LIZJ();
                    C19765312Eu c19765312Eu2 = UpdateManager.LIZJ;
                    if (c19765312Eu2 != null) {
                        strLIZ3 = c19765312Eu2.LIZ();
                    }
                    String strLIZ6 = C19816812Yp.LIZ(strLIZ3, c19816612Yn.LJFF(), "升级最新版本，获取更好的使用体验");
                    int iLJ = c19816612Yn.LJ();
                    String strLIZIZ2 = c19816612Yn.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "立即升级";
                    }
                    String strLJI2 = c19816612Yn.LJI();
                    if (strLJI2 == null) {
                        strLJI2 = "立即安装";
                    }
                    String strLIZ7 = c19816612Yn.LIZ();
                    if (strLIZ7 == null) {
                        strLIZ7 = "以后再说";
                    }
                    return new C19816712Yo(iLJIIIZ, zLJIIIIZZ, strLIZ4, strLIZ5, iLIZJ, strLIZ6, iLJ, strLIZIZ2, strLJI2, strLIZ7, c19816612Yn.LJII());
                }
                int iLJIIIZ2 = c19816612Yn.LJIIIZ();
                UpdateManager.LIZ.getClass();
                C19765312Eu c19765312Eu3 = UpdateManager.LIZJ;
                if (c19765312Eu3 != null) {
                    strLJIIL = c19765312Eu3.LJIIL();
                } else {
                    strLJIIL = null;
                }
                String strLIZ8 = C19816812Yp.LIZ(strLJIIL, null, "发现新版本啦！");
                String strLIZ9 = C19816812Yp.LIZ(UpdateManager.LJIIJ(), null, "升级最新版本，获取更好的使用体验");
                C19765312Eu c19765312Eu4 = UpdateManager.LIZJ;
                if (c19765312Eu4 != null) {
                    strLIZ = c19765312Eu4.LIZ();
                } else {
                    strLIZ = null;
                }
                return new C19816712Yo(iLJIIIZ2, true, strLIZ8, strLIZ9, 0, C19816812Yp.LIZ(strLIZ, null, "升级最新版本，获取更好的使用体验"), 0, "立即升级", "立即安装", "以后再说", "");
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a9 A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:3:0x0008, B:7:0x0018, B:8:0x004a, B:10:0x0059, B:12:0x007d, B:13:0x0085, B:15:0x008b, B:17:0x0097, B:18:0x00a1, B:20:0x00a9, B:22:0x00ae, B:26:0x00d8, B:27:0x00df, B:24:0x00d2, B:23:0x00b0), top: B:31:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d8 A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:3:0x0008, B:7:0x0018, B:8:0x004a, B:10:0x0059, B:12:0x007d, B:13:0x0085, B:15:0x008b, B:17:0x0097, B:18:0x00a1, B:20:0x00a9, B:22:0x00ae, B:26:0x00d8, B:27:0x00df, B:24:0x00d2, B:23:0x00b0), top: B:31:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$818(kotlin.jvm.internal.AFLambdaS337S0000000_39 r7) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS337S0000000_39.invoke$818(kotlin.jvm.internal.AFLambdaS337S0000000_39):java.lang.Object");
    }
}
