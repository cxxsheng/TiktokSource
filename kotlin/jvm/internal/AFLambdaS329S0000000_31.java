package kotlin.jvm.internal;

import X.AbstractC1573420qwD;
import X.C0KZV;
import X.C1016670cSE;
import X.C1016680cSF;
import X.C1032240crL;
import X.C1032260crN;
import X.C1033090csi;
import X.C1147990fs2;
import X.C1181120gjT;
import X.C1292480jd5;
import X.C12ZD;
import X.C1486650ogG;
import X.C1494300osb;
import X.C1494310osc;
import X.C1505360pAR;
import X.C1508120pEt;
import X.C1508130pEu;
import X.C1509870pHi;
import X.C1509880pHj;
import X.C1512070pLG;
import X.C1520950pZa;
import X.C1521500paT;
import X.C1522490pc4;
import X.C1523140pd7;
import X.C1523160pd9;
import X.C1523800peB;
import X.C1524150pek;
import X.C1524750pfi;
import X.C1525090pgG;
import X.C1528490plk;
import X.C1528750pmA;
import X.C1529770pno;
import X.C1529990poA;
import X.C1530190poU;
import X.C1530340poj;
import X.C1531300pqH;
import X.C1531880prD;
import X.C1532120prb;
import X.C1532150pre;
import X.C1534290pv6;
import X.C1534400pvH;
import X.C1536160py7;
import X.C1536780pz7;
import X.C1536990pzS;
import X.C1537780q0j;
import X.C1539540q3Z;
import X.C1542440q8F;
import X.C1544500qBZ;
import X.C1547140qFp;
import X.C1547620qGb;
import X.C1549880qKF;
import X.C1553310qPm;
import X.C1553370qPs;
import X.C1553400qPv;
import X.C1557180qW1;
import X.C1557620qWj;
import X.C1558900qYn;
import X.C1559520qZn;
import X.C1560990qcA;
import X.C1561560qd5;
import X.C1561860qdZ;
import X.C1564160qhH;
import X.C1564170qhI;
import X.C1565410qjI;
import X.C1565580qjZ;
import X.C1566240qkd;
import X.C1569770qqK;
import X.C1570060qqn;
import X.C1571500qt7;
import X.C1571510qt8;
import X.C1572140qu9;
import X.C1572400quZ;
import X.C1574130qxM;
import X.C1574160qxP;
import X.C1574170qxQ;
import X.C1574180qxR;
import X.C1574190qxS;
import X.C1574200qxT;
import X.C1574210qxU;
import X.C1574220qxV;
import X.C1574230qxW;
import X.C1574340qxh;
import X.C1574350qxi;
import X.C1574360qxj;
import X.C1574880qyZ;
import X.C16PI;
import X.C16PJ;
import X.C16PK;
import X.C1902910zVe;
import X.C19567211aF;
import X.C2353651Gy0;
import X.C2401111IsM;
import X.C282470AvS;
import X.C417520GIp;
import X.C497001pt;
import X.C547780LTp;
import X.C631940Ojl;
import X.C815500Vs9;
import X.C8287035m;
import X.C962900b3V;
import X.C962910b3W;
import X.InterfaceC1482660oZp;
import X.InterfaceC1515270pQQ;
import X.InterfaceC1529160pmp;
import X.InterfaceC1529500pnN;
import X.InterfaceC1536740pz3;
import X.InterfaceC1536750pz4;
import X.InterfaceC1540880q5j;
import X.InterfaceC1542230q7u;
import X.InterfaceC1545530qDE;
import X.InterfaceC1549010qIq;
import X.InterfaceC1549070qIw;
import X.InterfaceC1553860qQf;
import X.InterfaceC1561020qcD;
import X.InterfaceC1564270qhS;
import X.InterfaceC21151417jB;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.util.LongSparseArray;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.event.BridgeEventCenter;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.business.latch.AnnieBusinessLatchScriptContentLoader;
import com.bytedance.android.annie.card.web.resource.WebResourceProvider;
import com.bytedance.android.annie.lynx.service.latch.LatchScriptContentLoader;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.depend.ApplicationDepend;
import com.bytedance.android.anniex.base.depend.DeviceDepend;
import com.bytedance.android.anniex.lite.utils.AnnieXSettings;
import com.bytedance.android.anniex.worker.WorkerReadableMapBridgeHandler;
import com.bytedance.android.btm.bridge.BtmBridgeProvider;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.android.btm.bridge.IHybridContainerContext;
import com.bytedance.android.btm.bridge.TTWebViewContainerContext;
import com.bytedance.android.btm.bridge.provider.BtmBridgeDefaultConfigProvider;
import com.bytedance.android.btm.bridge.provider.IBtmBridgeDefaultConfig;
import com.bytedance.android.ec.core.bullet.ECBulletBase;
import com.bytedance.android.ec.core.bullet.ECBulletBridgeProvider;
import com.bytedance.android.formatapi.experiment.FormatTopicTitleFontSetting;
import com.bytedance.android.gamecp_business_impl.service.download.bridge.GameDownloadService;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.lynx.ILynxModuleService;
import com.bytedance.android.live.lynx.open.OpenAvatar;
import com.bytedance.android.live.lynx.open.OpenImage;
import com.bytedance.android.live.lynx.open.OpenLynxBehaviorProvider;
import com.bytedance.android.live.lynx.open.OpenNicknameShadowNode;
import com.bytedance.android.live.lynx.ui.ECLynxLiveView;
import com.bytedance.android.live.lynx.ui.GameFeedVideoView;
import com.bytedance.android.live.lynx.ui.LiveLynxBehaviorProvider;
import com.bytedance.android.live.lynx.ui.LynxLottieView;
import com.bytedance.android.live.lynx.ui.paidlive.LynxLiveFeature;
import com.bytedance.android.live.lynx.ui.replay.ReplayVideoLynxView;
import com.bytedance.android.live.pcdn.api.IPCDNDownloaderListener;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gecko.LiveGeckoClientImpl;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.MonitorService;
import com.bytedance.android.monitorV2.constant.MonitorGlobalSp;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.webview.service.IWebNavigationInfoCollector;
import com.bytedance.android.sif.Sif;
import com.bytedance.android.sif.container.SifContainerActivity;
import com.bytedance.android.sif.container.SifContainerView;
import com.bytedance.android.sif.container.loader.SifContainerFragmentLoader;
import com.bytedance.android.sif.container.loader.SifContainerViewByDynamicAddLoader;
import com.bytedance.android.sif.container.xscreen.SifXScreenDialogFragment;
import com.bytedance.android.sif.container.xscreen.SifXScreenVideoActivity;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.settings.SifSettingManager;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.bdp.app.miniapp.lynx.env.BdpAnnieXIniter;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.ContainerService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.forest.Forest;
import com.bytedance.forest.InternalReporter;
import com.bytedance.forest.chain.fetchers.CDNFetcher;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.OfflineUtil;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import com.bytedance.ies.android.loki.ability.DefaultBridgeRegistry;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerActivityStrategy;
import com.bytedance.ies.android.rifle.container.ContainerType;
import com.bytedance.ies.android.rifle.container.ContainerViewStubInflatedStrategy;
import com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy;
import com.bytedance.ies.android.rifle.container.ILoadContainerStrategy;
import com.bytedance.ies.android.rifle.container.RifleContainerActivity;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import com.bytedance.ies.android.rifle.container.loader.RifleContainerFragmentLoader;
import com.bytedance.ies.android.rifle.container.loader.RifleContainerViewByDynamicAddLoader;
import com.bytedance.ies.android.rifle.container.loader.ViewStubCacheManager;
import com.bytedance.ies.android.rifle.container.prerender.RiflePreRenderContainerActivity;
import com.bytedance.ies.android.rifle.initializer.BulletCoreManager;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.settings.RifleAdSettingManager;
import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.argus.api.ArgusGlobalDelegate;
import com.bytedance.ies.argus.aspect.eventCenter.GlobalEventCenter;
import com.bytedance.ies.argus.base.ArgusEnv;
import com.bytedance.ies.argus.base.ArgusMonitor;
import com.bytedance.ies.argus.base.ArgusServiceManager;
import com.bytedance.ies.argus.plugin.PluginManager;
import com.bytedance.ies.argus.plugin.SecLinkPluginHandler;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.ies.argus.repository.ArgusGeckoLoader;
import com.bytedance.ies.argus.strategy.ArgusTTMStrategyManagerWrapper;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.model.ResourceLoaderType;
import com.bytedance.ies.bullet.kit.web.download.WebResourceDownloader;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import com.bytedance.ies.bullet.secure.GeckoLoaderSecureManager;
import com.bytedance.ies.bullet.secure.HybridSecureManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletMonitorIntercept;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.router.config.StackManager;
import com.bytedance.ies.bullet.service.base.settings.AppInfo;
import com.bytedance.ies.bullet.service.base.settings.BulletSettingsConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsNetwork;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.ResourceLoaderSettingsConfig;
import com.bytedance.ies.bullet.service.base.settings.SettingsResponse;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.DefaultBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.page.PageConfig;
import com.bytedance.ies.bullet.service.schema.BulletSchemaMonitor;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletInterceptor;
import com.bytedance.ies.bullet.service.schema.interceptor.FallbackUrlInterceptor;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.settings.data.IBulletSettings;
import com.bytedance.ies.seclink.impl.v2.SeclinkNetClient;
import com.bytedance.ies.seclink.impl.v2.SeclinkVerifyApiV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.uimodule.AdHybridInteractionUIModule;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealtimeSplashRequestOptHelper;
import com.bytedance.ies.ugc.aweme.cube.PoiLynxKitSettings;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeCustomizeInterceptor;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterPreActiveCommon;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterResourceCommon;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fontscale.AdapteBigFontsettings;
import com.bytedance.ies.ugc.aweme.tempo.impl.TempoGlobalProps;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatform;
import com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor;
import com.bytedance.ies.xbridge.websocket.utils.SocketManager;
import com.bytedance.ies.xelement.XElementConfigLite;
import com.bytedance.ies.xelement.XElementInitializerLite;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.ies.xelement.input.AutoHeightInputShadowNode;
import com.bytedance.ies.xelement.input.LynxInputView;
import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.bytedance.ies.xelement.text.text.LynxTextShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextUI;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.experiment.LifeLynxOptExperiment;
import com.bytedance.locallife.live.dsl.LiveLifeEngineHelper;
import com.bytedance.locallife.live.experiment.LiveLocalLifeIsDSLCacheExperiment;
import com.bytedance.locallife.live.experiment.LiveLocalLifeMultiThreadOPT;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatInitializer;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.setting.DefaultSettings;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.text.UIText;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.ui.image.FrescoInlineImageShadowNode;
import com.lynx.tasm.ui.image.UIFilterImage;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.constants.CommonConstants;
import com.ss.android.newmedia.awemepaas_adapt.douyin.UserAgentServiceImplForDouyin;
import com.ss.android.newmedia.ui.webview.IUserAgentService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.bridge.service.PublicBridgeProvider;
import com.ss.android.ugc.aweme.ad.container.AdCommonUtil;
import com.ss.android.ugc.aweme.ad.container.AdContainerService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdCommonUtil;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.container.api.business.IRifleBusinessDelegate;
import com.ss.android.ugc.aweme.ad.container.business.RifleBusinessDelegate;
import com.ss.android.ugc.aweme.ad.download.api.AdDownloadServiceProvider;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridServiceCreated;
import com.ss.android.ugc.aweme.ad.lynx.card.AdLynxCardService;
import com.ss.android.ugc.aweme.ad.lynx.card.api.IAdLynxCardService;
import com.ss.android.ugc.aweme.ad.mask.api.IWebMaskService;
import com.ss.android.ugc.aweme.api.redpacket.IRedPacketService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.redpacket.service.RedPacketServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.SearchBulletRegister;
import com.ss.android.ugc.aweme.bullet.api.IBulletSecService;
import com.ss.android.ugc.aweme.bullet.helper.BulletContainerFragmentHelper;
import com.ss.android.ugc.aweme.bullet.impl.BulletSecService;
import com.ss.android.ugc.aweme.bullet.impl.BulletWebSchemaInterceptor;
import com.ss.android.ugc.aweme.bullet.impl.LocationSchemaInterceptor;
import com.ss.android.ugc.aweme.bullet.network.IBulletNetworkApi;
import com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity;
import com.ss.android.ugc.aweme.closefriends.api.ReverseCloseFriendsApi;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.ab.LynxBtnToLokiExp;
import com.ss.android.ugc.aweme.commercialize.depend.hybrid.AdHybridServiceCreatedDouyinImpl;
import com.ss.android.ugc.aweme.commercialize.exp.FeedOrangeLandPagePreload;
import com.ss.android.ugc.aweme.commercialize.pitaya.IAdShortConvertService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.ShortConvertServiceImpl;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLiveWidgetPowerDowngradeOpt;
import com.ss.android.ugc.aweme.commercialize.setting.AdRouterUrlCheckSwitchExp;
import com.ss.android.ugc.aweme.crossplatform.monitor.HybridChannelMonitor;
import com.ss.android.ugc.aweme.crossplatform.monitor.MonitorSessionManager;
import com.ss.android.ugc.aweme.dito.api.PoiUpdateNeverUserRequest;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.experiment.AdLandPagePreRenderAB;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.share.bullet.IIMBulletApi;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.settings.PoiOrderSettings;
import com.ss.android.ugc.aweme.local.LocaleBusinessUtils;
import com.ss.android.ugc.aweme.loki.ab.LokiComponentsPreloadAB;
import com.ss.android.ugc.aweme.minigame_api.merge.settings.CommonInteractiveAbConfig;
import com.ss.android.ugc.aweme.minigame_api.merge.settings.InteractiveAbConfigSettings;
import com.ss.android.ugc.aweme.mix.api.ProfileCompilationTabApi;
import com.ss.android.ugc.aweme.mix.api.RecCompilationV2Api;
import com.ss.android.ugc.aweme.openplatform.auth.AuthModelManager;
import com.ss.android.ugc.aweme.pad_api.business.hybrid.IPadBusinessHybridService;
import com.ss.android.ugc.aweme.pad_impl.business.hybrid.PadBusinessHybridServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.web.MultiScreenWebQueryBlackList;
import com.ss.android.ugc.aweme.poi.PoiRequestVersionInterceptManager;
import com.ss.android.ugc.aweme.poi.bullet.experiment.PoiDirectTemplateBundlePassAB;
import com.ss.android.ugc.aweme.poi.experiment.InAppPermissionStyleExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageOptimizeSecond;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageRuleWhiteList;
import com.ss.android.ugc.aweme.search.common.result.sug.viewholder.slice.init.EcomSearchSliceHelper;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.AppLinkWeChatInterceptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.InterceptAbModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.h2;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AFLambdaS329S0000000_31 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(367);
    public final int $t;

    public static AFLambdaS329S0000000_31 get$arr$(int i) {
        AFLambdaS329S0000000_31 aFLambdaS329S0000000_31 = (AFLambdaS329S0000000_31) arr$.get(i);
        if (aFLambdaS329S0000000_31 != null) {
            return aFLambdaS329S0000000_31;
        }
        arr$.compareAndSet(i, null, new AFLambdaS329S0000000_31(i));
        return (AFLambdaS329S0000000_31) arr$.get(i);
    }

    public static final Object invoke$323(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return "read builtin bcm_config";
    }

    public static final Object invoke$324(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return "registerGeckoShouldUpdate";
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return "reset data";
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return "Hybrid view is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return "Hybrid view is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS329S0000000_31(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new InterfaceC1515270pQQ() { // from class: X.0pEp
            {
                new WebPlatformDataProcessor();
            }

            @Override // X.InterfaceC1515270pQQ
            public final JSONObject readableMap2Json(XReadableMap xReadableMap) {
                Map<String, Object> mapEmptyMap;
                if (xReadableMap == null || (mapEmptyMap = xReadableMap.toMap()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                return new JSONObject(mapEmptyMap);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ReentrantReadWriteLock();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ReentrantReadWriteLock();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new IPCDNDownloaderListener() { // from class: X.0qbY
            @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloaderListener
            public final void notifyAllCompleteFiles(String[] strArr) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[pcdn]Odl perform notifyAllCompleteFiles, fileNamesWithPath=");
                sb.append(strArr);
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloaderListener
            public final void notifyAllUnfinishedFiles(String[] strArr) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[pcdn]Odl perform notifyAllUnfinishedFiles, fileNamesWithPath=");
                sb.append(strArr);
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloaderListener
            public final void notifyMsg(String str, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[pcdn]Odl perform notifyAllUnfinishedFiles, msgType=");
                sb.append(str);
                sb.append(", msgValue=");
                sb.append(str2);
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloaderListener
            public final void notifyOdlLog(int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[pcdn]Odl perform notifyOdlLog, msgType=");
                sb.append(i);
                sb.append(", msgValue=");
                sb.append(str);
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloaderListener
            public final void notifyPointLog(int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[pcdn]Odl perform notifyPointLog, msgType=");
                sb.append(i);
                sb.append(", msgValue=");
                sb.append(str);
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1508130pEu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Rifle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AdGeckoUtils.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ViewStubCacheManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new GeckoXDepender();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new RifleAdSettingManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new RifleSettingManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new RifleEventCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ArgusGlobalDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new GlobalEventCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ArgusEnv();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ArgusServiceManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new PluginManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ArgusConfigManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ArgusTTMStrategyManagerWrapper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ShareInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new DefaultBulletMonitorCallback();
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new BulletContextManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new WebResourceDownloader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new GeckoLoaderSecureManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new HybridSecureManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("webview_grant_permission_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new StackManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new AbsBulletMonitorCallback();
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AFLambdaS488S0000000_31.get$arr$(3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new SchemaService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1528490plk();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new AbstractC1573420qwD<C1566240qkd>() { // from class: X.0qus
            public QUIManager LJFF;

            @Override // X.AbstractC1573420qwD
            public final void LIZLLL() throws JSONException {
                int iHashCode;
                if (!C1572450que.LIZ((C1566240qkd) this.LJ)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Entrance onViewHolderUnBind: ");
                sb.append(hashCode());
                sb.append(", model: ");
                T t2 = this.LJ;
                if (t2 != 0) {
                    iHashCode = t2.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
                QUIManager qUIManager = this.LJFF;
                if (qUIManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uiManager");
                    qUIManager = null;
                }
                qUIManager.unbind(AdHybridInteractionUIModule.class);
            }

            @Override // X.AbstractC1573420qwD
            public final void LIZJ() {
                int iHashCode;
                View viewInflate;
                ViewGroup viewGroup;
                if (!C1572450que.LIZ((C1566240qkd) this.LJ)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Entrance onViewHolderBind: ");
                sb.append(hashCode());
                sb.append(", model: ");
                T t2 = this.LJ;
                if (t2 != 0) {
                    iHashCode = t2.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
                C1566240qkd c1566240qkd = (C1566240qkd) this.LJ;
                if (c1566240qkd != null) {
                    QUIManager qUIManager = null;
                    if (this.LJFF == null) {
                        ViewStub viewStub = c1566240qkd.b;
                        if (viewStub != null) {
                            viewStub.setLayoutResource(R.layout.__res_0x7f0d01b9);
                            viewInflate = viewStub.inflate();
                        } else {
                            viewInflate = null;
                        }
                        if ((viewInflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewInflate) != null) {
                            QUIManager qUIManager2 = new QUIManager();
                            this.LJFF = qUIManager2;
                            qUIManager2.init((QUIModule) new AdHybridInteractionUIModule(viewGroup), c1566240qkd.d, true);
                            Fragment fragment = c1566240qkd.c;
                            if (fragment != null) {
                                QUIManager qUIManager3 = this.LJFF;
                                if (qUIManager3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("uiManager");
                                    qUIManager3 = null;
                                }
                                qUIManager3.setFragment(fragment);
                            }
                        } else {
                            return;
                        }
                    }
                    QUIManager qUIManager4 = this.LJFF;
                    if (qUIManager4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("uiManager");
                    } else {
                        qUIManager = qUIManager4;
                    }
                    qUIManager.bind(AdHybridInteractionUIModule.class, c1566240qkd);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1508130pEu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new SocketManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new XElementInitializerLite();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return C2401111IsM.LIZIZ.LLIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LiveLifeEngineHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LiveLifeEngineHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LiveLifeEngineHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LiveLifeEngineHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new BridgeEventCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new WorkerReadableMapBridgeHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return C1528750pmA.LIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1508130pEu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1508130pEu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1508120pEt();
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1508120pEt();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1520950pZa();
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LuckyCatInitializer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return C1530190poU.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1572400quZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AdContainerService.LJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return SetsKt__SetsJVMKt.setOf("card_3");
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new InterfaceC1564270qhS() { // from class: X.0qZA
            public final String LIZ = "bpea-aweme_playable_FeedPlayableActionProxy";

            @Override // X.InterfaceC1564270qhS
            public final String getAppName() {
                return AppContextManager.INSTANCE.getAppName();
            }

            @Override // X.InterfaceC1564270qhS
            public final String getAppVersion() {
                return AppContextManager.INSTANCE.getVersionName();
            }

            @Override // X.InterfaceC1564270qhS
            public final String getVersionName() {
                return AppContextManager.INSTANCE.getBussinessVersionName();
            }

            @Override // X.InterfaceC1564270qhS
            public final String getAppID() {
                return String.valueOf(AppContextManager.INSTANCE.getAppId());
            }

            @Override // X.InterfaceC1564270qhS
            public final String getDeviceId() {
                String deviceId;
                IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                if (iHostContextDepend == null || (deviceId = iHostContextDepend.getDeviceId()) == null) {
                    return "";
                }
                return deviceId;
            }

            @Override // X.InterfaceC1564270qhS
            public final String getNetType() {
                String networkAccessTypeWithCert = NetworkUtils.getNetworkAccessTypeWithCert(AppContextManager.INSTANCE.getApplicationContext(), TokenCert.Companion.with(this.LIZ));
                Intrinsics.checkNotNullExpressionValue(networkAccessTypeWithCert, "getNetworkAccessTypeWithCert(...)");
                return networkAccessTypeWithCert;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new PageConfig(BulletContainerActivity.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1536160py7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new InterfaceC1529500pnN() { // from class: X.0pnO
            public volatile C1529480pnL LIZ;
            public long LIZIZ = System.currentTimeMillis();

            @Override // X.InterfaceC1529500pnN
            public final C1529480pnL LIZ() {
                Object predefineAbOpen;
                int iHashCode;
                Boolean predefineAbOpen2;
                if (this.LIZ != null && System.currentTimeMillis() <= this.LIZIZ) {
                    C1529480pnL c1529480pnL = this.LIZ;
                    Intrinsics.checkNotNull(c1529480pnL);
                    return c1529480pnL;
                }
                C1529480pnL c1529480pnL2 = new C1529480pnL();
                CommonInteractiveAbConfig commonInteractiveAbConfig = (CommonInteractiveAbConfig) ABManager.getInstance().getValueSafely(false, "bdi_ab_config", 31744, CommonInteractiveAbConfig.class, InteractiveAbConfigSettings.value);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommonInteractiveAbConfig:");
                if (commonInteractiveAbConfig == null || (predefineAbOpen = commonInteractiveAbConfig.getPredefineAbOpen()) == null) {
                    predefineAbOpen = "";
                }
                sb.append(predefineAbOpen);
                sb.append(':');
                if (commonInteractiveAbConfig != null) {
                    iHashCode = commonInteractiveAbConfig.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                hybridLogger.i("XInit", StringBuilderCache.release(sb), null, null);
                if (commonInteractiveAbConfig != null) {
                    predefineAbOpen2 = commonInteractiveAbConfig.getPredefineAbOpen();
                } else {
                    predefineAbOpen2 = null;
                }
                c1529480pnL2.LIZ = predefineAbOpen2;
                this.LIZIZ = System.currentTimeMillis() + 60000;
                this.LIZ = c1529480pnL2;
                return c1529480pnL2;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new BulletContainerFragmentHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1292480jd5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1292480jd5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return 1000L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        Intrinsics.checkNotNull(iAdContainerServiceLIZIZ);
        return iAdContainerServiceLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        Intrinsics.checkNotNull(iAdContainerServiceLIZIZ);
        return iAdContainerServiceLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        Intrinsics.checkNotNull(iAdContainerServiceLIZIZ);
        return iAdContainerServiceLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ShareInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        Intrinsics.checkNotNull(iAdContainerServiceLIZIZ);
        return iAdContainerServiceLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.behavior.ui.scroll.AndroidScrollView");
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView");
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.behavior.ui.scroll.AndroidScrollView$OnScrollListener");
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new HybridChannelMonitor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new MonitorSessionManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Keva.getRepo("local_life_lynx");
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new AuthModelManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1561560qd5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ICubeCustomizeInterceptor() { // from class: X.0qME
            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeCustomizeInterceptor
            public final Float getFontScale(CubeConfig cubeConfig) {
                C785590Ul0 c785590Ul0;
                List<String> listLIZ;
                Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
                if (!AnonymousClass0979.LIZ() || (c785590Ul0 = (C785590Ul0) AdapteBigFontsettings.LIZ.getValue()) == null || (listLIZ = c785590Ul0.LIZ()) == null || !listLIZ.contains(cubeConfig.getScene()) || Intrinsics.areEqual(cubeConfig.getLynxInitConfig().getFontScaleEnable(), Boolean.FALSE)) {
                    return null;
                }
                float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
                if (currentFontScale >= 1.15f) {
                    return Float.valueOf(1.15f);
                }
                return Float.valueOf(currentFontScale);
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeCustomizeInterceptor
            public final Uri interceptSchema(Uri originSchemaUri) {
                Object obj;
                String string;
                Intrinsics.checkNotNullParameter(originSchemaUri, "originSchemaUri");
                String queryParameter = originSchemaUri.getQueryParameter("request_version");
                String str = "";
                if (queryParameter == null) {
                    queryParameter = "";
                }
                C1523430pda.LIZ.LIZLLL();
                if (queryParameter.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("开始拦截判断，包含requestVersion,url = ");
                    sb.append(originSchemaUri);
                    ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb));
                    C087H.LIZ.getClass();
                    boolean zLIZ = C087H.LIZ();
                    String str2 = ProfileManager.VERSION;
                    if (!zLIZ) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    HashMap map = new HashMap();
                    String string2 = originSchemaUri.toString();
                    if (string2 == null) {
                        string2 = "";
                    }
                    map.put("origin_url", string2);
                    map.put("enable_request_version", obj);
                    map.put("result", "0");
                    HashMap map2 = new HashMap();
                    if (!C087H.LIZ() || !PoiRequestVersionInterceptManager.LIZJ(originSchemaUri, map)) {
                        str2 = "0";
                    } else {
                        map2.put("disable_gecko", ProfileManager.VERSION);
                        map2.put("enable_memory_cache", "0");
                        map.put("result", ProfileManager.VERSION);
                    }
                    map2.put("enable_request_version", obj);
                    map2.put("intercept_request_result", str2);
                    originSchemaUri = C028K.LIZ(false, map2, originSchemaUri);
                    if (originSchemaUri != null && (string = originSchemaUri.toString()) != null) {
                        str = string;
                    }
                    map.put("result_url", str);
                    C1002310c54.LIZJ("intercept_gecko_request_version", map);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("完成拦截处理，埋点参数，");
                    sb2.append(JsonParseUtils.LIZLLL(map));
                    ALog.i("PoiVersionIntercept", StringBuilderCache.release(sb2));
                }
                return originSchemaUri;
            }

            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeCustomizeInterceptor
            public final String appendCacheUniqueKey(CubeInternalSchemaModel schemaModel, Uri schemaUri) {
                Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
                Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
                String queryParameter = schemaUri.getQueryParameter("request_version");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                if (queryParameter.length() <= 0 || !Intrinsics.areEqual(schemaUri.getQueryParameter("disable_gecko"), ProfileManager.VERSION)) {
                    return "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append("-requestVersion");
                sb.append(queryParameter);
                return StringBuilderCache.release(sb);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1537780q0j(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return C2401111IsM.LIZIZ.LLIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return C1530190poU.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return C1530190poU.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Observer<Boolean>() { // from class: X.0prx
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(Boolean bool) {
                C1532360prz c1532360przLIZ;
                Long l;
                if (!bool.booleanValue() && (c1532360przLIZ = C965530b7k.LIZ()) != null && c1532360przLIZ.LIZJ()) {
                    AuthRecoveryManager.LIZ.getClass();
                    if (AuthRecoveryManager.LJI == null) {
                        AuthRecoveryManager.LJI = Long.valueOf(System.currentTimeMillis());
                        return;
                    }
                    Long l2 = AuthRecoveryManager.LJFF;
                    if (l2 == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(l2);
                    if (l2.longValue() <= 0 || (l = AuthRecoveryManager.LJI) == null) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                    Long l3 = AuthRecoveryManager.LJFF;
                    Intrinsics.checkNotNull(l3);
                    if (jCurrentTimeMillis <= l3.longValue() * 1000) {
                        return;
                    }
                    Task.callInBackground(CallableC1521820paz.a);
                    AuthRecoveryManager.LJI = Long.valueOf(System.currentTimeMillis());
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new C1534400pvH(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new WorkerReadableMapBridgeHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return BtmBridgeDefaultConfigProvider.INSTANCE.getHybridContainerContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ECBulletBase.INSTANCE.init();
        return "EC";
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ECBulletBridgeProvider();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return GameDownloadService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LiveGeckoClientImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Object() { // from class: X.0oyu
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Object() { // from class: X.0p2i
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Sif();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new com.bytedance.android.sif.container.loader.ViewStubCacheManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new GeckoXDepender();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new SifSettingManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ALogService) CJServiceManager.INSTANCE.getServiceNonNull(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (PlugInContainerService) CJServiceManager.INSTANCE.getService(PlugInContainerService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ContainerService) CJServiceManager.INSTANCE.getServiceNonNull(ContainerService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ALogService) CJServiceManager.INSTANCE.getServiceNonNull(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ALogService) CJServiceManager.INSTANCE.getServiceNonNull(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ExecutorService iOThreadExecutor;
        IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
        if (iThreadPoolExecutorDepend == null || (iOThreadExecutor = iThreadPoolExecutorDepend.getIOThreadExecutor()) == null) {
            return TTExecutors.getIOThreadPool();
        }
        return iOThreadExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ExecutorService normalThreadExecutor;
        IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
        if (iThreadPoolExecutorDepend == null || (normalThreadExecutor = iThreadPoolExecutorDepend.getNormalThreadExecutor()) == null) {
            return TTExecutors.getNormalExecutor();
        }
        return normalThreadExecutor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 83;
        return layoutParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(IConditionCallKt.enableBulletPrerenderCallMonitor());
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (IBulletSettings) IndividualManager.obtainManager("Bullet").obtain(IBulletSettings.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (IBulletSettings) IndividualManager.obtainManager("Bullet").obtain(IBulletSettings.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IndividualManager.obtainManager("Bullet").updateSettings(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (C497001pt) C1505360pAR.LIZ.getSettings(C497001pt.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (C962900b3V) HostServiceUtilsKt.LJJJJLI().LIZ(C962900b3V.class, null, "fe_trade_c_confirm");
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        HostServiceUtilsKt.LJIIZILJ().LJIIL();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return HostServiceUtilsKt.LJJLI().getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(HostServiceUtilsKt.LJJIIZI().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.SEC_LINK_WHITE_LIST.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(HostServiceUtilsKt.LJIJJ().LIZ("life_large_mode_compat_v2", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(HostServiceUtilsKt.LJJIIZI().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(HostServiceUtilsKt.LJJIIZI().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(HostServiceUtilsKt.LJJIIZI().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.ALLOW_WEB_USE_NETWORK_PAUSED.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ALogService) CJServiceManager.INSTANCE.getServiceNonNull(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        KProperty[] kPropertyArr = DefaultSettings.LIZ;
        return C1571510qt8.LIZ(DefaultSettings.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_add_comment_tab", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.WEB_FOREST_EXPERIMENT_CONFIG.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AdDownloadServiceProvider.getIMPL().LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdDownloadService impl = AdDownloadServiceProvider.getIMPL();
        if (impl != null) {
            return impl.LIZIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AdDownloadServiceProvider.getIMPL().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return TokenCert.Companion.with("bpea-ug_flower_access_dog_request_permission");
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.FORCE_USE_FOREST.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        MonitorConfig monitorConfig = new MonitorConfig("AnnieX");
        monitorConfig.setIntercept(new BulletMonitorIntercept() { // from class: X.0pri
            @Override // com.bytedance.ies.bullet.service.base.BulletMonitorIntercept
            public final void onReport(ReportInfo info) throws JSONException {
                String url;
                JSONObject category;
                Intrinsics.checkNotNullParameter(info, "info");
                String url2 = info.getUrl();
                if (((url2 != null && StringsKt__StringsKt.contains$default((CharSequence) url2, (CharSequence) "aweme_lite_react_lynx", false, 2, (Object) null)) || ((url = info.getUrl()) != null && StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "aweme_gold", false, 2, (Object) null))) && (category = info.getCategory()) != null) {
                    category.put("params_for_special", "performance");
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.BulletMonitorIntercept
            public final boolean shouldReportToTea(String str, String str2, String str3) {
                Uri uri;
                C1532200prj c1532200prj = C1532180prh.LIZ;
                C1532200prj c1532200prj2 = C1532180prh.LIZ;
                if (str != null && str2 != null && c1532200prj2 != null && (c1532200prj2.LIZIZ() == null || c1532200prj2.LIZLLL(str))) {
                    if (!c1532200prj2.LJ(str2)) {
                        Uri uri2 = Uri.parse(str2);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        if (str3 != null) {
                            uri = Uri.parse(str3);
                        } else {
                            uri = null;
                        }
                        List<InterfaceC1532220prl> list = C1532180prh.LIZIZ;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                if (((InterfaceC1532220prl) it.next()).LIZ(uri2, uri)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
        });
        return monitorConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C1181120gjT.LIZLLL("SearchBulletRegister", "real register component optimize");
        SearchBulletRegister.LIZIZ();
        SearchBulletRegister.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C417520GIp.LIZ(get$arr$(258));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.ANNIE_CHANGE_CONFIG_DIALOG_TIME.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdDownloadService impl = AdDownloadServiceProvider.getIMPL();
        if (impl != null) {
            return impl.LIZIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_bad_history_intercept", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ALogService) CJServiceManager.INSTANCE.getServiceNonNull(ALogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (TTNetService) CJServiceManager.INSTANCE.getServiceNonNull(TTNetService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.TRY_FIX_REUSE_PARENT_VIEW_CHECK.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (TTNetService) CJServiceManager.INSTANCE.getServiceNonNull(TTNetService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AdCardServiceImpl.LIZ().getDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.TRY_FIX_PENDING_LOAD.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdShortConvertService iAdShortConvertServiceLJ = ShortConvertServiceImpl.LJ();
        if (iAdShortConvertServiceLJ != null) {
            iAdShortConvertServiceLJ.LIZLLL(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdShortConvertService iAdShortConvertServiceLJ = ShortConvertServiceImpl.LJ();
        if (iAdShortConvertServiceLJ != null) {
            iAdShortConvertServiceLJ.LIZLLL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(C1539540q3Z.LIZ(44.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean shouldResetPageUrlWhenErrorSettings = false;
        IBulletSecService iBulletSecServiceCreateIBulletSecServicebyMonsterPlugin = BulletSecService.createIBulletSecServicebyMonsterPlugin(false);
        if (iBulletSecServiceCreateIBulletSecServicebyMonsterPlugin != null) {
            shouldResetPageUrlWhenErrorSettings = iBulletSecServiceCreateIBulletSecServicebyMonsterPlugin.getShouldResetPageUrlWhenErrorSettings();
        }
        return Boolean.valueOf(shouldResetPageUrlWhenErrorSettings);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.FIX_ANNIE_INPUT_ADAPTER_HEIGHT.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.TRY_FIX_VIEW_SIZE_ON_PRE_DRAW.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.USE_RESOURCE_LOAD_LYNX_IMG.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (C1565410qjI) LokiComponentsPreloadAB.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (String) MultiScreenWebQueryBlackList.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (LatchScriptContentLoader.ILatchRetrofitApi) C1525090pgG.LIZ("https://your.api.url/").create(LatchScriptContentLoader.ILatchRetrofitApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("local_life_goods_anchor_voice_fix_roll_back", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("scan_display_text_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.PERFORMANCE_CONFIG.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.ANNIE_MONITOR_AB_CONFIG.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.ANNIE_MONITOR_AB_CONFIG.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.FOREST_MEM_CACHE_CONFIG.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return AnnieConfigSettingKeys.LIVE_HYBRID_PRELOAD_MEM_SIZE.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(AnnieXSettings.LIZ("optimize_bullet_init"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(AnnieXSettings.LIZ("optimize_webcast_init"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (IBtmBridgeDefaultConfig) ServiceManager.get().getService(IBtmBridgeDefaultConfig.class, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IService iServiceLJIIJ = com.bytedance.android.live.utility.ServiceManager.LJIIJ(ILynxModuleService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (ILynxModuleService) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IService iServiceLJIIJ = com.bytedance.android.live.utility.ServiceManager.LJIIJ(ILynxModuleService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (ILynxModuleService) iServiceLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return LiveInfraSettingKeys.LIVE_GECKO_SLOW_METHOD_OPT.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Application application = MonitorGlobalSp.LIZJ;
        if (application != null) {
            return KevaSpAopHook.getSharedPreferences(application, "bd_hybrid_monitor_global_shared_preference", 4);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "SifPassBackWebInfoHandler$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        MonitorConfig monitorConfig = new MonitorConfig("bullet");
        monitorConfig.setIntercept(new BulletMonitorIntercept() { // from class: X.1C3g
            @Override // com.bytedance.ies.bullet.service.base.BulletMonitorIntercept
            public final boolean shouldReportToTea(String str, String str2, String str3) {
                return true;
            }

            @Override // com.bytedance.ies.bullet.service.base.BulletMonitorIntercept
            public final void onReport(ReportInfo info) throws JSONException {
                PageTimeline pageTimeline;
                Intrinsics.checkNotNullParameter(info, "info");
                final JSONObject jSONObject = new JSONObject();
                BdpAnnieXIniter.LIZIZ(jSONObject, info.getCategory());
                BdpAnnieXIniter.LIZIZ(jSONObject, info.getMetrics());
                BdpAnnieXIniter.LIZIZ(jSONObject, info.getExtra());
                BdpAnnieXIniter.LIZIZ(jSONObject, info.getCommon());
                jSONObject.put("bid", "miniapp");
                BdpAppContext appContextByAppId = com.bytedance.bdp.app.miniapp.core.AppContextManager.getAppContextByAppId(jSONObject.optString("mp_id", null));
                Event.Builder builder = Event.builder(info.getEventName(), appContextByAppId, null, null);
                builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0wio
                    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                    public final void lazyParams() {
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "params.keys()");
                        JSONObject jSONObject2 = jSONObject;
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            kv(next, jSONObject2.opt(next));
                        }
                    }
                });
                builder.flush();
                if (Intrinsics.areEqual(info.getEventName(), "bdx_monitor_timeline_full") && appContextByAppId != null && (pageTimeline = (PageTimeline) appContextByAppId.getService(PageTimeline.class)) != null) {
                    pageTimeline.bulletContainerResult(jSONObject);
                }
            }
        });
        return monitorConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        MonitorConfig monitorConfig = new MonitorConfig("bullet");
        monitorConfig.setIntercept(new BulletMonitorIntercept() { // from class: X.1C3f
            @Override // com.bytedance.ies.bullet.service.base.BulletMonitorIntercept
            public final boolean shouldReportToTea(String str, String str2, String str3) {
                return true;
            }

            @Override // com.bytedance.ies.bullet.service.base.BulletMonitorIntercept
            public final void onReport(ReportInfo info) throws JSONException {
                GameTimeline gameTimeline;
                Intrinsics.checkNotNullParameter(info, "info");
                final JSONObject jSONObject = new JSONObject();
                com.bytedance.bdp.app.minigame.lynx.env.BdpAnnieXIniter.LIZIZ(jSONObject, info.getCategory());
                com.bytedance.bdp.app.minigame.lynx.env.BdpAnnieXIniter.LIZIZ(jSONObject, info.getMetrics());
                com.bytedance.bdp.app.minigame.lynx.env.BdpAnnieXIniter.LIZIZ(jSONObject, info.getExtra());
                com.bytedance.bdp.app.minigame.lynx.env.BdpAnnieXIniter.LIZIZ(jSONObject, info.getCommon());
                jSONObject.put("bid", "minigame");
                BdpAppContext appContextByAppId = com.bytedance.bdp.app.miniapp.core.AppContextManager.getAppContextByAppId(jSONObject.optString("mp_id", null));
                C473260IaP c473260IaP = new C473260IaP(info.getEventName(), appContextByAppId, null, null);
                c473260IaP.LIZ.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0wip
                    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                    public final void lazyParams() {
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "params.keys()");
                        JSONObject jSONObject2 = jSONObject;
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            kv(next, jSONObject2.opt(next));
                        }
                    }
                });
                c473260IaP.LIZ();
                if (Intrinsics.areEqual(info.getEventName(), "bdx_monitor_timeline_full") && appContextByAppId != null && (gameTimeline = (GameTimeline) appContextByAppId.getService(GameTimeline.class)) != null) {
                    gameTimeline.bulletContainerResult(jSONObject);
                }
            }
        });
        return monitorConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(Forest.Companion.getApp()), CDNFetcher.DIR_NAME);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        LogUtils.INSTANCE.getClass();
        LogUtils.LJFF("GkFS", "gkfs clean finished", false, null, "", null);
        OfflineUtil.LIZJ.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null) {
            return Boolean.valueOf(c1574880qyZLIZ.LJIJ());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        String channel = null;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null) {
            channel = iAppContextDepend.getChannel();
        }
        return Boolean.valueOf(Intrinsics.areEqual(channel, "local_test"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null) {
            return Boolean.valueOf(c1574880qyZLIZ.LJIJ());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zLJI;
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null) {
            zLJI = c1574880qyZLIZ.LJI();
        } else {
            zLJI = false;
        }
        return Boolean.valueOf(zLJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zLJIIIZ;
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null) {
            zLJIIIZ = c1574880qyZLIZ.LJIIIZ();
        } else {
            zLJIIIZ = false;
        }
        return Boolean.valueOf(zLJIIIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zLJIIJ;
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null) {
            zLJIIJ = c1574880qyZLIZ.LJIIJ();
        } else {
            zLJIIJ = false;
        }
        return Boolean.valueOf(zLJIIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zLJIIJJI;
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null) {
            zLJIIJJI = c1574880qyZLIZ.LJIIJJI();
        } else {
            zLJIIJJI = false;
        }
        return Boolean.valueOf(zLJIIJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zLJIILL;
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null) {
            zLJIILL = c1574880qyZLIZ.LJIILL();
        } else {
            zLJIILL = false;
        }
        return Boolean.valueOf(zLJIILL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        BulletCoreManager.LIZLLL.getClass();
        if (!BulletCoreManager.LIZIZ) {
            C0KZV.LIZ("BulletCoreManager");
            Rifle.Companion.getLazyInitCallback().invoke();
            return "Rifle";
        }
        return "Rifle";
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        InterfaceC1561020qcD interfaceC1561020qcD = (InterfaceC1561020qcD) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(InterfaceC1561020qcD.class));
        if (interfaceC1561020qcD != null) {
            return interfaceC1561020qcD.LIZ("loki", new C1560990qcA(CollectionsKt__CollectionsKt.emptyList()));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C282470AvS c282470AvSLIZJ;
        Map<String, Integer> mapLIZ;
        Lazy lazy = ArgusMonitor.LIZ;
        Lazy<ArgusConfigManager> lazy2 = ArgusConfigManager.LJIIJJI;
        C1524150pek c1524150pek = C1522490pc4.LIZ().LJIIIZ;
        if (c1524150pek == null || (c282470AvSLIZJ = c1524150pek.LIZJ()) == null || (mapLIZ = c282470AvSLIZJ.LIZ()) == null) {
            return null;
        }
        return new ConcurrentHashMap(mapLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null) {
            return KevaSpAopHook.getSharedPreferences(application, "annie-x-storage", 0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        try {
            return (IBulletSettings) IndividualManager.obtainManager("Bullet").obtain(IBulletSettings.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.red8.dat.GeckoCDNSource$settings$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return InterfaceC1536750pz4.LIZJ.LIZ(new AnnieBusinessLatchScriptContentLoader(), AFLambdaS389S0000000_31.get$arr$(1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Object objCreateSsService = RetrofitUtils.createSsService(SeclinkNetClient.LIZ(), SeclinkVerifyApiV2.class);
        Intrinsics.checkNotNullExpressionValue(objCreateSsService, "createSsService(...)");
        return (SeclinkVerifyApiV2) objCreateSsService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Object systemService;
        Application application;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (application = iHostContextDepend.getApplication()) != null) {
            systemService = application.getSystemService("vibrator");
        } else {
            systemService = null;
        }
        if (!(systemService instanceof Vibrator)) {
            return null;
        }
        return (Vibrator) systemService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return ((Keva) RealtimeSplashRequestOptHelper.LIZLLL.getValue()).getStringArray("preload_splash_id_list", new String[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "close_hunter_container_tag", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1561860qdZ c1561860qdZ = HunterPreActiveCommon.LIZ;
        C1561860qdZ c1561860qdZ2 = (C1561860qdZ) settingsManager.getValueSafely("hunter_pre_active_common", C1561860qdZ.class, c1561860qdZ);
        if (c1561860qdZ2 == null) {
            C1561860qdZ c1561860qdZ3 = HunterPreActiveCommon.LIZ;
            return c1561860qdZ;
        }
        return c1561860qdZ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1530340poj c1530340poj = HunterResourceCommon.LIZ;
        C1530340poj c1530340poj2 = (C1530340poj) settingsManager.getValueSafely("hunter_resource_common", C1530340poj.class, c1530340poj);
        if (c1530340poj2 == null) {
            C1530340poj c1530340poj3 = HunterResourceCommon.LIZ;
            return c1530340poj;
        }
        return c1530340poj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C1494300osb c1494300osb = (C1494300osb) HostServiceUtilsKt.LJIJJ().LIZJ("life_dito_lynx_base_opt", C1494300osb.class, null);
        if (c1494300osb == null) {
            return LifeLynxOptExperiment.LIZ;
        }
        return c1494300osb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        String str = (String) C1534290pv6.LIZ.LIZ(String.class, null, "poi_tempo2_settings");
        if (str == null) {
            return null;
        }
        return (C1902910zVe) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, C1902910zVe.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zBooleanValue;
        Boolean boolLJ;
        C16PI c16pi = C16PK.LIZ;
        C16PI c16pi2 = C16PK.LIZ;
        if (c16pi2 != null && (boolLJ = c16pi2.LJ()) != null) {
            zBooleanValue = boolLJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zAreEqual;
        C16PI c16pi = C16PK.LIZ;
        C16PI c16pi2 = C16PK.LIZ;
        if (c16pi2 != null) {
            zAreEqual = Intrinsics.areEqual(c16pi2.LIZJ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        return Boolean.valueOf(zAreEqual);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserAgentService.class, false);
        if (serviceFromMap != null) {
            return (IUserAgentService) serviceFromMap;
        }
        return UserAgentServiceImplForDouyin.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean z;
        ResourceLoaderHelper.LIZ.getClass();
        if (AnnieConfigSettingKeys.RL_FOREST_RESOLUTION.LIZ().intValue() % 2 != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_landpage_url_cid_covert_cid_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRifleBusinessDelegate.class, false);
        if (serviceFromMap != null) {
            return (IRifleBusinessDelegate) serviceFromMap;
        }
        return RifleBusinessDelegate.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdCommonUtil.class, false);
        if (serviceFromMap != null) {
            return (IAdCommonUtil) serviceFromMap;
        }
        return AdCommonUtil.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "ad_profile_page_init_delay_opt", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_link_ad_migration", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "ad_goods_detail_preload_ectr", 31744, 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_goods_detail_preload_negative_ectr_intercept", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_goods_detail_preload_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C1547140qFp<List<String>> c1547140qFp = AnnieConfigSettingKeys.GECKO_LOADER_RES_TYPE_ALLOW_LIST;
        if (c1547140qFp.LIZ().isEmpty()) {
            return WebResourceProvider.i;
        }
        return c1547140qFp.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLynxCardService.class, false);
        if (serviceFromMap != null) {
            return (IAdLynxCardService) serviceFromMap;
        }
        return AdLynxCardService.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.ad.mask.WebMaskServiceImpl").newInstance();
            if (objNewInstance instanceof IWebMaskService) {
                return (IWebMaskService) objNewInstance;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.mas.api.IWebMaskService$Companion$instance$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_webview_preconnect_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_webView_preload_use_handler_thread", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        List<String> listLJIILL;
        InterfaceC1549070qIw interfaceC1549070qIwLIZJ = C1033090csi.LIZ.LIZJ();
        if (interfaceC1549070qIwLIZJ == null || (listLJIILL = interfaceC1549070qIwLIZJ.LJIILL()) == null) {
            return new ArrayList();
        }
        return listLJIILL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_landing_page_block_list_url_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRedPacketService.class, false);
        if (serviceFromMap != null) {
            return (IRedPacketService) serviceFromMap;
        }
        return RedPacketServiceImpl.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "anniex_gp_container_size_migration", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setPriorityHigh(CollectionsKt__CollectionsKt.mutableListOf(C1529990poA.class));
        return customLoaderConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return (ReverseCloseFriendsApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ReverseCloseFriendsApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_ad_lynx_render_strategy_v2", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ABManager aBManager = ABManager.getInstance();
        C1572140qu9 c1572140qu9 = LynxBtnToLokiExp.LIZ;
        C1572140qu9 c1572140qu92 = (C1572140qu9) aBManager.getValueSafely(true, "ad_lynx_btn_to_loki_exp", 31744, C1572140qu9.class, c1572140qu9);
        if (c1572140qu92 == null) {
            C1572140qu9 c1572140qu93 = LynxBtnToLokiExp.LIZ;
            return c1572140qu9;
        }
        return c1572140qu92;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ABManager aBManager = ABManager.getInstance();
        C1570060qqn c1570060qqn = FeedOrangeLandPagePreload.LIZ;
        C1570060qqn c1570060qqn2 = (C1570060qqn) aBManager.getValueSafely(true, "feed_ad_orange_preload_config", 31744, C1570060qqn.class, c1570060qqn);
        if (c1570060qqn2 == null) {
            C1570060qqn c1570060qqn3 = FeedOrangeLandPagePreload.LIZ;
            return c1570060qqn;
        }
        return c1570060qqn2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Double.valueOf(ABManager.getInstance().getDoubleValue(true, "feed_ad_webView_preload_ectr", 31744, 0.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_webView_preload_negative_ectr_intercept", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_ad_webView_preload_memory_limit", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_ad_webView_preload_network_limit_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_preload_orange_gecko", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_ad_loki_jsb_use_xbridge", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IWebMaskService.LIZ.getClass();
        IWebMaskService value = IWebMaskService.Companion.LIZIZ.getValue();
        if (value != null) {
            return value.getEntrance();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ABManager aBManager = ABManager.getInstance();
        C631940Ojl c631940Ojl = FeedAdLiveWidgetPowerDowngradeOpt.LIZ;
        C631940Ojl c631940Ojl2 = (C631940Ojl) aBManager.getValueSafely(true, "feed_ad_live_widget_power_downgrade_opt", 31744, C631940Ojl.class, c631940Ojl);
        if (c631940Ojl2 != null) {
            return c631940Ojl2;
        }
        return c631940Ojl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_ad_webView_preload_memory_limit", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_ad_webView_preload_network_limit_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_ad_webview_preconnect_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_ad_lynx_page_prelaod", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_rifle_title_bar_resource_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_warm_lynx_class_config", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ABManager aBManager = ABManager.getInstance();
        C1557620qWj c1557620qWj = AdRouterUrlCheckSwitchExp.LIZ;
        C1557620qWj c1557620qWj2 = (C1557620qWj) aBManager.getValueSafely(true, "ad_router_url_check_switch_exp", 31744, C1557620qWj.class, c1557620qWj);
        if (c1557620qWj2 == null) {
            C1557620qWj c1557620qWj3 = AdRouterUrlCheckSwitchExp.LIZ;
            return c1557620qWj;
        }
        return c1557620qWj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        PoiUpdateNeverUserRequest.PoiUpdateNeverUserApi.LIZ.getClass();
        RenamedLruCache<String, C1016670cSE> renamedLruCache = C1016680cSF.LIZ;
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        return (PoiUpdateNeverUserRequest.PoiUpdateNeverUserApi) C1016680cSF.LIZ(API_URL_PREFIX_SI, false).LIZIZ().LIZ(PoiUpdateNeverUserRequest.PoiUpdateNeverUserApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_h5_opt_slow_method", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_h5_opt_un_need", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "avatar_deco_pre_page_opt", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_bullet_ad_xbridge_v3", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hybrid_monitor_bid_regex_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hybrid_monitor_blank_detect_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ABManager aBManager = ABManager.getInstance();
        C1494310osc c1494310osc = com.ss.android.ugc.aweme.experiment.LifeLynxOptExperiment.LIZ;
        C1494310osc c1494310osc2 = (C1494310osc) aBManager.getValueSafely(true, "life_dito_lynx_base_opt", 31744, C1494310osc.class, c1494310osc);
        if (c1494310osc2 == null) {
            C1494310osc c1494310osc3 = com.ss.android.ugc.aweme.experiment.LifeLynxOptExperiment.LIZ;
            return c1494310osc;
        }
        return c1494310osc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "poi_life_scene_tickets_preload_gecko", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "press_predict_launch_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "salamander_anniex_monitor", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ABManager aBManager = ABManager.getInstance();
        C1569770qqK c1569770qqK = AdLandPagePreRenderAB.LIZ;
        C1569770qqK c1569770qqK2 = (C1569770qqK) aBManager.getValueSafely(true, "ad_land_page_pre_render", 31744, C1569770qqK.class, c1569770qqK);
        if (c1569770qqK2 == null) {
            C1569770qqK c1569770qqK3 = AdLandPagePreRenderAB.LIZ;
            return c1569770qqK;
        }
        return c1569770qqK2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        return (IIMBulletApi) platformAbility.getNetwork().LJFF(IIMBulletApi.class, platformAbility.getLegacy().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_waste_rate_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "land_page_auto_jump_button_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = PoiOrderSettings.LIZ;
        return (C962910b3W) settingsManager.getValueSafely("fe_trade_c_confirm", C962910b3W.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ABManager aBManager = ABManager.getInstance();
        C1565410qjI c1565410qjI = LokiComponentsPreloadAB.LIZ;
        C1565410qjI c1565410qjI2 = (C1565410qjI) aBManager.getValueSafely(true, "loki_components_preload_config", 31744, C1565410qjI.class, c1565410qjI);
        if (c1565410qjI2 != null) {
            return c1565410qjI2;
        }
        return c1565410qjI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "theater_anniex_card_reuse_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ProfileCompilationTabApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ProfileCompilationTabApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ProfileCompilationTabApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        RecCompilationV2Api.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(RecCompilationV2Api.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (RecCompilationV2Api) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        String stringValue = ABManager.getInstance().getStringValue(true, "multi_screen_web_query_black_list", 31744, "");
        if (stringValue == null) {
            return "";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ent_bill_show_process_indicator", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ent_bill_data_processor_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "is_use_popup_inject", 31744, 0) < 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "is_use_popup_inject", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "poi_bullet_image_async_create_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ABManager aBManager = ABManager.getInstance();
        h2 h2Var = InAppPermissionStyleExperiment.LIZ;
        h2 h2Var2 = (h2) aBManager.getValueSafely(true, "groupon_location_inapp_optimize_v2", 31744, h2.class, h2Var);
        if (h2Var2 == null) {
            h2 h2Var3 = InAppPermissionStyleExperiment.LIZ;
            return h2Var;
        }
        return h2Var2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("text_view_handler_block_weird_toast", 0) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_landing_page_optimize_second", 31744, 0);
        Lazy lazy = SearchLandingPageOptimizeSecond.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Gson gson = GsonUtil.getGson();
        Lazy lazy = SearchLandingPageRuleWhiteList.LIZ;
        return (C1549880qKF) GsonProtectorUtils.fromJson(gson, "{\n    \"landing_page_h5\": {\n        \"search_input\": {\n            \"online\": [\n\n            ],\n            \"libra_key\": {\n                \"libra_enable_key\": \"search_landing_page_optimize_second\",\n                \"libra_config\": [\n                    \"https://lf3-static.bytednsdoc.com/obj/eden-cn/ubrvhozpoz/search_lynx/search_landing_page.html%3Fpage%3Dinput\"\n                ]\n            }\n        },\n        \"search_title\": {\n            \"online\": [\n\n            ],\n            \"libra_key\": {\n                \"libra_enable_key\": \"search_landing_page_optimize_second\",\n                \"libra_config\": [\n                    \"https://lf3-static.bytednsdoc.com/obj/eden-cn/ubrvhozpoz/search_lynx/search_landing_page.html%3Fpage%3Dtitle\"\n                ]\n            }\n        }\n    },\n    \"landing_page_lynx\": {\n        \"search_input\": {\n            \"online\": [\n\n            ],\n            \"libra_key\": {\n                \"libra_enable_key\": \"search_landing_page_optimize_second\",\n                \"libra_config\": [\n                    {\n                        \"channel\": \"morphling_normal\",\n                        \"bundle\": \"test-open_landing_page_demo%2Finput%2Ftemplate.js\"\n                    }\n                ]\n            }\n        },\n        \"search_title\": {\n            \"online\": [\n\n            ],\n            \"libra_key\": {\n                \"libra_enable_key\": \"search_landing_page_optimize_second\",\n                \"libra_config\": [\n                    {\n                        \"channel\": \"morphling_normal\",\n                        \"bundle\": \"test-open_landing_page_demo%2Findex%2Ftemplate.js\"\n                    }\n                ]\n            }\n        }\n    }\n}", C1549880qKF.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        InterceptAbModel interceptAbModel = (InterceptAbModel) ABManager.getInstance().getValueSafely(true, "no_close_wechat_intercept", 31744, InterceptAbModel.class, AppLinkWeChatInterceptAB.NO_OPEN);
        if (interceptAbModel == null) {
            return AppLinkWeChatInterceptAB.INSTANCE.getNO_OPEN();
        }
        return interceptAbModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ad_douplus_operator_specific_icon", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("sdk_name", "sif_ad");
        jSONObject.putOpt("sdk_version", "0.0.91");
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ApplicationDepend applicationDependCreateApplicationDepend;
        InterfaceC1529160pmp interfaceC1529160pmp = (InterfaceC1529160pmp) AnnieXRuntime.LIZ.getValue();
        if (interfaceC1529160pmp == null || (applicationDependCreateApplicationDepend = interfaceC1529160pmp.createApplicationDepend()) == null) {
            return new ApplicationDepend();
        }
        return applicationDependCreateApplicationDepend;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        DeviceDepend deviceDependCreateDeviceDepend;
        InterfaceC1529160pmp interfaceC1529160pmp = (InterfaceC1529160pmp) AnnieXRuntime.LIZ.getValue();
        if (interfaceC1529160pmp == null || (deviceDependCreateDeviceDepend = interfaceC1529160pmp.createDeviceDepend()) == null) {
            return new DeviceDepend();
        }
        return deviceDependCreateDeviceDepend;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            return bulletSettingsProvideBulletSettings.getAnniexVids();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        BulletEnv.Companion companion = BulletEnv.Companion;
        return new BaseServiceContext(companion.getInstance().getApplication(), companion.getInstance().LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ArrayList arrayList = new ArrayList();
        List<Class<? extends View>> hybridViewClasses = BtmBridgeDefaultConfigProvider.INSTANCE.getHybridViewClasses();
        if (hybridViewClasses != null) {
            arrayList.addAll(hybridViewClasses);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1531880prD c1531880prD = FormatTopicTitleFontSetting.LIZ;
        C1531880prD c1531880prD2 = (C1531880prD) settingsManager.getValueSafely("format_topic_title_font_config", C1531880prD.class, c1531880prD);
        if (c1531880prD2 == null) {
            C1531880prD c1531880prD3 = FormatTopicTitleFontSetting.LIZ;
            return c1531880prD;
        }
        return c1531880prD2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zLJFF;
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            zLJFF = c1542440q8F.LJFF();
        } else {
            zLJFF = true;
        }
        return Boolean.valueOf(zLJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) throws IllegalAccessException, InstantiationException {
        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.rifle.lynx.LynxDataTransformer").newInstance();
        if (objNewInstance != null) {
            return (InterfaceC1515270pQQ) objNewInstance;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ad.rifle.bridge.params.IPlatformDataTransformer");
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            return c1542440q8F.LJJIII();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Forest.Companion.getApp().hashCode());
        sb.append('-');
        sb.append(InternalReporter.LIZJ.hashCode());
        sb.append('-');
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        GeckoGlobalConfig.ENVType env;
        GeckoGlobalConfig globalConfig;
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        if (geckoGlobalManagerInst != null && (globalConfig = geckoGlobalManagerInst.getGlobalConfig()) != null) {
            env = globalConfig.getEnv();
        } else {
            env = null;
        }
        boolean z = true;
        if (env != null) {
            if (env == GeckoGlobalConfig.ENVType.PROD) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null && iAppContextDepend.isDebug()) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("resource_suffix", CollectionsKt__CollectionsKt.arrayListOf(".image", ".zip", ".jpg", ".JPEG", ".js", ".png", ".html", ".mp3", ".webp", ".css", ".ttf", ".htm", ".gif", ".heic", ".jpeg", ".woff", ".php", ".do", ".aspx", ".PNG", ".xml"));
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ResourceLoaderType resourceLoaderType;
        Lazy lazy = ArgusGeckoLoader.LIZ;
        C1531300pqH resourceLoaderEnvData = ResourceLoader.INSTANCE.getResourceLoaderEnvData();
        if (resourceLoaderEnvData != null && (resourceLoaderType = resourceLoaderEnvData.LIZ) != null) {
            int i = C1529770pno.LIZ[resourceLoaderType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return "afe58e0f6709cd80a6524f309678f67d";
                }
                return "d8feacce0eae150c8140e5c435ccbbda";
            }
            return "e1927d8fdbbf6786914e8ca27307104b";
        }
        return "d8feacce0eae150c8140e5c435ccbbda";
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        int iLIZJ;
        ResourceLoaderSettingsConfig resourceLoaderSettingsConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (resourceLoaderSettingsConfig = (ResourceLoaderSettingsConfig) iBulletSettingsService.obtainSettings(ResourceLoaderSettingsConfig.class)) != null) {
            iLIZJ = resourceLoaderSettingsConfig.LIZJ();
        } else {
            iLIZJ = 100;
        }
        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedirectManager generate cache size ");
        sb.append(iLIZJ);
        preloadLogger.i(StringBuilderCache.release(sb));
        return new LruCache(iLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        int iIntValue = 1;
        try {
            Class cls = Integer.TYPE;
            Lazy lazy = LiveLocalLifeIsDSLCacheExperiment.LIZ;
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(cls, 1, "locallife_dsl_cell_cache");
            if (num != null) {
                iIntValue = num.intValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LiveLocalLifeIsDSLCacheExperiment$lazyValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = LiveLocalLifeIsDSLCacheExperiment.LIZ;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        int iIntValue = 0;
        try {
            Class cls = Integer.TYPE;
            Lazy lazy = LiveLocalLifeMultiThreadOPT.LIZ;
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(cls, 0, "locallife_dsl_multi_thread_opt");
            if (num != null) {
                iIntValue = num.intValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LiveLocalLifeMultiThreadOPT$lazyValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = LiveLocalLifeIsDSLCacheExperiment.LIZ;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zLJ;
        C1523160pd9 c1523160pd9;
        C1523140pd7 c1523140pd7LIZIZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (c1523160pd9 = (C1523160pd9) iBulletSettingsService.obtainSettings(C1523160pd9.class)) != null && (c1523140pd7LIZIZ = c1523160pd9.LIZIZ()) != null) {
            zLJ = c1523140pd7LIZIZ.LJ();
        } else {
            zLJ = false;
        }
        return Boolean.valueOf(zLJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Object objCreateFailure;
        try {
            objCreateFailure = new GeckoXDepender();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.se.ResourceLoaderDepender$depender$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (GeckoXDepender) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        LuckyCatInitializer.LIZJ.getClass();
        Lazy lazy = LuckyCatInitializer.LIZIZ;
        KProperty[] kPropertyArr = C1558900qYn.LIZ;
        LuckyCatInitializer luckyCatInitializer = (LuckyCatInitializer) lazy.getValue();
        XElementConfigLite.Builder builder = new XElementConfigLite.Builder();
        builder.setDeclarativeVideoPlayBoxViewProvider(AFLambdaS389S0000000_31.get$arr$(44));
        luckyCatInitializer.LIZ = builder.build();
        return (LuckyCatInitializer) lazy.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdHybridServiceCreated adHybridServiceCreatedDouyinImpl;
        ArrayList arrayList = new ArrayList();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdHybridServiceCreated.class, false);
        if (serviceFromMap != null) {
            adHybridServiceCreatedDouyinImpl = (IAdHybridServiceCreated) serviceFromMap;
        } else {
            adHybridServiceCreatedDouyinImpl = new AdHybridServiceCreatedDouyinImpl();
        }
        List<InterfaceC1553860qQf> listLIZ = adHybridServiceCreatedDouyinImpl.LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IAdHybridServiceCreated adHybridServiceCreatedDouyinImpl;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdHybridServiceCreated.class, false);
        if (serviceFromMap != null) {
            adHybridServiceCreatedDouyinImpl = (IAdHybridServiceCreated) serviceFromMap;
        } else {
            adHybridServiceCreatedDouyinImpl = new AdHybridServiceCreatedDouyinImpl();
        }
        List<Pair<Class<?>, InterfaceC1545530qDE<?>>> listLIZIZ = adHybridServiceCreatedDouyinImpl.LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                concurrentHashMap.put(pair.getFirst(), pair.getSecond());
            }
        }
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        EventCenter.enqueueEvent(new com.bytedance.ies.xbridge.event.Event("shakeEvent", System.currentTimeMillis(), new LynxPlatform().createXReadableMap(Collections.emptyMap())));
        C1147990fs2.LIZ("ShakeDisableUtils", "send shake event to fe");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C1509870pHi c1509870pHi = C1509880pHj.LIZ;
        try {
            ABManager aBManager = ABManager.getInstance();
            C1509870pHi c1509870pHi2 = C1509880pHj.LIZ;
            C1509870pHi c1509870pHi3 = (C1509870pHi) aBManager.getValueSafely(true, "cjpay_webview_plugin_config", 31744, C1509870pHi.class, c1509870pHi2);
            if (c1509870pHi3 != null) {
                return c1509870pHi3;
            }
            return c1509870pHi2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.overrideurl.CJPayOverrideUrlLoadingSettings", "g", "java/lang/Exception", ProfileManager.VERSION);
            return C1509880pHj.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C8287035m c8287035m = PoiDirectTemplateBundlePassAB.LIZ;
            C8287035m c8287035m2 = (C8287035m) aBManager.getValueSafely(true, "poi_anniex_lite_container_template_bundle_opt", 31744, C8287035m.class, c8287035m);
            if (c8287035m2 != null) {
                return c8287035m2;
            }
            return c8287035m;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.bul.ex.PoiDirectTemplateBundlePassAB$currentConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return PoiDirectTemplateBundlePassAB.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zBooleanValue;
        Boolean boolLJ;
        String[] strArr = C16PJ.LIZ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (boolLJ = c16pi.LJ()) != null) {
            zBooleanValue = boolLJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zAreEqual;
        String[] strArr = C16PJ.LIZ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null) {
            zAreEqual = Intrinsics.areEqual(c16pi.LIZJ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        return Boolean.valueOf(zAreEqual);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        C1536780pz7 c1536780pz7 = InterfaceC1536740pz3.LIZIZ;
        LatchScriptContentLoader latchScriptContentLoader = new LatchScriptContentLoader();
        AFLambdaS389S0000000_31 configAction = AFLambdaS389S0000000_31.get$arr$(2);
        c1536780pz7.getClass();
        Intrinsics.checkNotNullParameter(configAction, "configAction");
        c1536780pz7.LIZ.getClass();
        C1521500paT c1521500paT = new C1521500paT(latchScriptContentLoader);
        configAction.invoke(c1521500paT);
        return new C1536990pzS(c1521500paT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.anniex.assemble.initialize.AnnieXHostDepend").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance instanceof InterfaceC1529160pmp) {
                return (InterfaceC1529160pmp) objNewInstance;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.ba.dep.AnnieXRuntime$hostDepend$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            HybridLogger.INSTANCE.e("XInit", "create AnnieXHostDepend by reflect failed", null, null);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        ArrayList arrayList = new ArrayList();
        HybridContainerContextManager hybridContainerContextManager = HybridContainerContextManager.INSTANCE;
        IHybridContainerContext bulletContext = hybridContainerContextManager.getBulletContext();
        if (bulletContext != null) {
            arrayList.add(bulletContext);
        }
        IHybridContainerContext liveContext = hybridContainerContextManager.getLiveContext();
        if (liveContext != null) {
            arrayList.add(liveContext);
        }
        arrayList.add(new TTWebViewContainerContext());
        IHybridContainerContext hybridContainerContext = BtmBridgeProvider.INSTANCE.getHybridContainerContext();
        if (hybridContainerContext != null) {
            arrayList.add(hybridContainerContext);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Lazy lazy = DefaultBridgeRegistry.LIZ;
        linkedHashMap.put("setScrollableView", C1574190qxS.class);
        linkedHashMap.put("close", C1574230qxW.class);
        linkedHashMap.put("getSelfPosition", C1574360qxj.class);
        linkedHashMap.put("getViewPositionInfo", C1574130qxM.class);
        linkedHashMap.put("setLayout", C1574350qxi.class);
        linkedHashMap.put("setAlpha", C1574200qxT.class);
        linkedHashMap.put("setVisible", C1559520qZn.class);
        linkedHashMap.put("sendEvent", C1574340qxh.class);
        linkedHashMap.put("loadComponent", C1574210qxU.class);
        linkedHashMap.put("downgrade", C1574220qxV.class);
        linkedHashMap.put("fetch", C1564160qhH.class);
        linkedHashMap.put("x.request", C1564170qhI.class);
        linkedHashMap.put("registerAnchorsChanged", C1574160qxP.class);
        linkedHashMap.put("unregisterAnchorsChanged", C1574170qxQ.class);
        linkedHashMap.put("changeSlot", C1574180qxR.class);
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(ContainerType.VIEW_BY_DYNAMIC_ADD, new RifleContainerViewByDynamicAddLoader());
        linkedHashMap.put(ContainerType.VIEW_BY_STUB_INFLATE, new InterfaceC1540880q5j() { // from class: X.0q8I
            public static final String LIZ = C1542470q8I.class.getSimpleName();

            @Override // X.InterfaceC1540880q5j
            public final IRifleContainerHandler load(RifleLoaderBuilder rifleLoaderBuilder) {
                ContextProviderFactory contextProviderFactory = rifleLoaderBuilder.LJ;
                C1541970q7U c1541970q7U = C1543000q99.LJJIIJ;
                String str = rifleLoaderBuilder.LJJJ;
                String str2 = rifleLoaderBuilder.LJJIIJZLJL;
                c1541970q7U.getClass();
                C1543000q99 c1543000q99 = new C1543000q99(C1541970q7U.LIZ(), str, "view_stub", str2, true);
                c1543000q99.LIZIZ("init");
                contextProviderFactory.registerHolder(C1543000q99.class, c1543000q99);
                ILoadContainerStrategy iLoadContainerStrategy = rifleLoaderBuilder.LJJJI;
                if (iLoadContainerStrategy != null) {
                    ContainerViewStubStrategy containerViewStubStrategy = (ContainerViewStubStrategy) iLoadContainerStrategy;
                    ViewStub viewStub = containerViewStubStrategy.getViewStub();
                    if (viewStub == null) {
                        String TAG = LIZ;
                        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                        C0KZV.LIZIZ(TAG);
                        return null;
                    }
                    viewStub.setLayoutResource(R.layout.__res_0x7f0d2ce6);
                    View viewInflate = viewStub.inflate();
                    if (viewInflate != null) {
                        final RifleContainerView rifleContainerView = (RifleContainerView) viewInflate;
                        if (containerViewStubStrategy.useCache()) {
                            ViewStubCacheManager.LIZLLL.getClass();
                            ViewStubCacheManager viewStubCacheManagerLIZ = C1542500q8L.LIZ();
                            int iHashCode = rifleContainerView.hashCode();
                            synchronized (viewStubCacheManagerLIZ.LIZ()) {
                                viewStubCacheManagerLIZ.LIZ().put(iHashCode, new WeakReference<>(rifleContainerView));
                            }
                        }
                        ViewGroup.LayoutParams layoutParamsAdjustLayoutParams = containerViewStubStrategy.adjustLayoutParams(rifleContainerView.getLayoutParams());
                        if (layoutParamsAdjustLayoutParams != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rifleContainerView, layoutParamsAdjustLayoutParams);
                        }
                        return C1540990q5u.LIZ(containerViewStubStrategy.getContext(), containerViewStubStrategy.needAutoReleaseWhenDetached(), rifleContainerView, rifleLoaderBuilder, new InterfaceC1541510q6k() { // from class: X.0q8M
                            @Override // X.InterfaceC1541510q6k
                            public final void onRelease() {
                                ViewStubCacheManager.LIZLLL.getClass();
                                ViewStubCacheManager viewStubCacheManagerLIZ2 = C1542500q8L.LIZ();
                                int iHashCode2 = rifleContainerView.hashCode();
                                synchronized (viewStubCacheManagerLIZ2.LIZ()) {
                                    viewStubCacheManagerLIZ2.LIZ().remove(iHashCode2);
                                }
                            }
                        });
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.RifleContainerView");
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy");
            }

            @Override // X.InterfaceC1540880q5j
            public final IRiflePreRenderHandler preRender(RifleLoaderBuilder rifleLoaderBuilder, IPreRenderCallback iPreRenderCallback, InterfaceC1540970q5s interfaceC1540970q5s) {
                throw new YieldError("not support preRender right now");
            }
        });
        linkedHashMap.put(ContainerType.VIEW_BY_STUB_INFLATED_HASH_CODE, new InterfaceC1540880q5j() { // from class: X.0q8H
            public static final String LIZ = C1542460q8H.class.getSimpleName();

            @Override // X.InterfaceC1540880q5j
            public final IRifleContainerHandler load(RifleLoaderBuilder rifleLoaderBuilder) {
                final RifleContainerView rifleContainerView;
                ContextProviderFactory contextProviderFactory = rifleLoaderBuilder.LJ;
                C1541970q7U c1541970q7U = C1543000q99.LJJIIJ;
                String str = rifleLoaderBuilder.LJJJ;
                String str2 = rifleLoaderBuilder.LJJIIJZLJL;
                c1541970q7U.getClass();
                C1543000q99 c1543000q99 = new C1543000q99(C1541970q7U.LIZ(), str, "view_stub", str2, true);
                c1543000q99.LIZIZ("init");
                contextProviderFactory.registerHolder(C1543000q99.class, c1543000q99);
                ILoadContainerStrategy iLoadContainerStrategy = rifleLoaderBuilder.LJJJI;
                if (iLoadContainerStrategy != null) {
                    ContainerViewStubInflatedStrategy containerViewStubInflatedStrategy = (ContainerViewStubInflatedStrategy) iLoadContainerStrategy;
                    int viewHashCodeByStubInflated = containerViewStubInflatedStrategy.getViewHashCodeByStubInflated();
                    ViewStubCacheManager.LIZLLL.getClass();
                    ViewStubCacheManager viewStubCacheManagerLIZ = C1542500q8L.LIZ();
                    synchronized (viewStubCacheManagerLIZ.LIZ()) {
                        WeakReference<RifleContainerView> weakReference = viewStubCacheManagerLIZ.LIZ().get(viewHashCodeByStubInflated);
                        if (weakReference != null) {
                            rifleContainerView = weakReference.get();
                        } else {
                            rifleContainerView = null;
                        }
                    }
                    if (rifleContainerView == null) {
                        String TAG = LIZ;
                        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hashCodeByStubInflated:");
                        sb.append(viewHashCodeByStubInflated);
                        sb.append(" is not in cache, may be already released!");
                        StringBuilderCache.release(sb);
                        C0KZV.LIZIZ(TAG);
                        return null;
                    }
                    ViewGroup.LayoutParams layoutParamsAdjustLayoutParams = containerViewStubInflatedStrategy.adjustLayoutParams(rifleContainerView.getLayoutParams());
                    if (layoutParamsAdjustLayoutParams != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rifleContainerView, layoutParamsAdjustLayoutParams);
                    }
                    Context context = rifleContainerView.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "rifleContainerView.context");
                    return C1540990q5u.LIZ(context, containerViewStubInflatedStrategy.needAutoReleaseWhenDetached(), rifleContainerView, rifleLoaderBuilder, new InterfaceC1541510q6k() { // from class: X.0q8K
                        @Override // X.InterfaceC1541510q6k
                        public final void onRelease() {
                            ViewStubCacheManager.LIZLLL.getClass();
                            ViewStubCacheManager viewStubCacheManagerLIZ2 = C1542500q8L.LIZ();
                            int iHashCode = rifleContainerView.hashCode();
                            synchronized (viewStubCacheManagerLIZ2.LIZ()) {
                                viewStubCacheManagerLIZ2.LIZ().remove(iHashCode);
                            }
                        }
                    });
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerViewStubInflatedStrategy");
            }

            @Override // X.InterfaceC1540880q5j
            public final IRiflePreRenderHandler preRender(RifleLoaderBuilder rifleLoaderBuilder, IPreRenderCallback iPreRenderCallback, InterfaceC1540970q5s interfaceC1540970q5s) {
                throw new YieldError("not support preRender right now");
            }
        });
        linkedHashMap.put(ContainerType.FRAGMENT, new RifleContainerFragmentLoader());
        linkedHashMap.put(ContainerType.ACTIVITY, new InterfaceC1540880q5j() { // from class: X.0q6Y
            public static final String LIZ = C1541390q6Y.class.getSimpleName();

            @Override // X.InterfaceC1540880q5j
            public final IRifleContainerHandler load(RifleLoaderBuilder rifleLoaderBuilder) {
                InterfaceC1526680pip webKitUrlHook;
                InterfaceC1526670pio interfaceC1526670pioLIZIZ;
                if (!rifleLoaderBuilder.LJ.has(C1543000q99.class)) {
                    ContextProviderFactory contextProviderFactory = rifleLoaderBuilder.LJ;
                    C1541970q7U c1541970q7U = C1543000q99.LJJIIJ;
                    String str = rifleLoaderBuilder.LJJJ;
                    String str2 = rifleLoaderBuilder.LJJIIJZLJL;
                    c1541970q7U.getClass();
                    C1543000q99 c1543000q99 = new C1543000q99(C1541970q7U.LIZ(), str, "activity", str2, true);
                    c1543000q99.LIZIZ("init");
                    contextProviderFactory.registerHolder(C1543000q99.class, c1543000q99);
                } else {
                    C1543000q99 c1543000q992 = (C1543000q99) rifleLoaderBuilder.LJ.provideInstance(C1543000q99.class);
                    if (c1543000q992 != null) {
                        c1543000q992.LIZIZ("init");
                    }
                }
                ILoadContainerStrategy iLoadContainerStrategy = rifleLoaderBuilder.LJJJI;
                if (iLoadContainerStrategy != null) {
                    ContainerActivityStrategy containerActivityStrategy = (ContainerActivityStrategy) iLoadContainerStrategy;
                    String str3 = rifleLoaderBuilder.LJJJ;
                    ArrayList arrayListLIZ = C1537620q0T.LIZ(rifleLoaderBuilder.LJIIIZ);
                    Bundle bundle = rifleLoaderBuilder.LIZ;
                    Bundle activityLaunchBundle = null;
                    if (rifleLoaderBuilder.LJJIJIL && (interfaceC1526670pioLIZIZ = C1515510pQo.LIZIZ()) != null) {
                        webKitUrlHook = interfaceC1526670pioLIZIZ.getWebKitUrlHook(containerActivityStrategy.getContext());
                    } else {
                        webKitUrlHook = null;
                    }
                    Uri uriLIZIZ = C1526650pim.LIZIZ(str3, arrayListLIZ, bundle, webKitUrlHook);
                    Intent intent = new Intent(containerActivityStrategy.getContext(), (Class<?>) RifleContainerActivity.class);
                    intent.setData(uriLIZIZ);
                    Bundle bundle2 = rifleLoaderBuilder.LIZ;
                    if (bundle2 != null) {
                        intent.putExtras(bundle2);
                    }
                    if (!(containerActivityStrategy.getContext() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    RifleContainerActivity.n.getClass();
                    RifleContainerActivity.f7562m.put(uriLIZIZ, new C1541320q6R(rifleLoaderBuilder, containerActivityStrategy));
                    ILoadContainerStrategy iLoadContainerStrategy2 = rifleLoaderBuilder.LJJJI;
                    if (!(iLoadContainerStrategy2 instanceof ContainerActivityStrategy)) {
                        iLoadContainerStrategy2 = null;
                    }
                    ContainerActivityStrategy containerActivityStrategy2 = (ContainerActivityStrategy) iLoadContainerStrategy2;
                    if (containerActivityStrategy2 != null) {
                        activityLaunchBundle = containerActivityStrategy2.getActivityLaunchBundle();
                    }
                    String TAG = LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("activityLaunchBundle: ");
                    sb.append(activityLaunchBundle);
                    StringBuilderCache.release(sb);
                    C0KZV.LIZ(TAG);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(containerActivityStrategy.getContext(), intent, activityLaunchBundle);
                    return new IRifleContainerHandler() { // from class: X.0q6c
                        @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                        public final String getContainerId() {
                            return "";
                        }

                        @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                        public void onEvent(String str4, Object obj) {
                        }

                        @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                        public final void reload() {
                        }
                    };
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerActivityStrategy");
            }

            @Override // X.InterfaceC1540880q5j
            public final IRiflePreRenderHandler preRender(final RifleLoaderBuilder rifleLoaderBuilder, IPreRenderCallback iPreRenderCallback, InterfaceC1540970q5s interfaceC1540970q5s) {
                ContextProviderFactory contextProviderFactory = rifleLoaderBuilder.LJ;
                C1541970q7U c1541970q7U = C1543000q99.LJJIIJ;
                String str = rifleLoaderBuilder.LJJJ;
                String str2 = rifleLoaderBuilder.LJJIIJZLJL;
                c1541970q7U.getClass();
                contextProviderFactory.registerHolder(C1543000q99.class, new C1543000q99(C1541970q7U.LIZ(), str, "activity", str2, false));
                ILoadContainerStrategy iLoadContainerStrategy = rifleLoaderBuilder.LJJJI;
                if (iLoadContainerStrategy != null) {
                    final C1541470q6g c1541470q6g = new C1541470q6g(iLoadContainerStrategy.getContext());
                    RifleLoaderBuilder rifleLoaderBuilder2 = c1541470q6g.n;
                    if (rifleLoaderBuilder2 != null && rifleLoaderBuilder2.LJJIJL) {
                        Context context = c1541470q6g.getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        View viewLIZIZ = C1543300q9d.LIZIZ(context);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZIZ, new View.OnTouchListener() { // from class: X.0q6b
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                return true;
                            }
                        });
                        if (viewLIZIZ != null) {
                            IBulletContainer.DefaultImpls.setLoadingView$default(c1541470q6g, viewLIZIZ, 0, 0, 0, 0, 0, 62, null);
                        }
                    }
                    C1540990q5u.LIZ(iLoadContainerStrategy.getContext(), false, c1541470q6g, rifleLoaderBuilder, new InterfaceC1541510q6k() { // from class: X.0q6e
                        @Override // X.InterfaceC1541510q6k
                        public final void onRelease() {
                        }
                    });
                    return new IRiflePreRenderHandler() { // from class: X.0q6Z
                        @Override // com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler
                        public final void remove() {
                            RiflePreRenderContainerActivity.d.remove(Integer.valueOf(c1541470q6g.hashCode()));
                            ViewGroup rootContainerView = c1541470q6g.getRootContainerView();
                            ViewParent parent = rootContainerView.getParent();
                            if (!(parent instanceof ViewGroup)) {
                                parent = null;
                            }
                            ViewGroup viewGroup = (ViewGroup) parent;
                            if (viewGroup != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, rootContainerView);
                            }
                            c1541470q6g.release();
                        }

                        @Override // com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler
                        public final IRifleContainerHandler show() {
                            C1541390q6Y c1541390q6Y = this;
                            RifleLoaderBuilder rifleLoaderBuilder3 = rifleLoaderBuilder;
                            C1541470q6g c1541470q6g2 = c1541470q6g;
                            c1541390q6Y.getClass();
                            ILoadContainerStrategy iLoadContainerStrategy2 = rifleLoaderBuilder3.LJJJI;
                            if (iLoadContainerStrategy2 != null) {
                                if (!rifleLoaderBuilder3.LJ.has(C1543000q99.class)) {
                                    ContextProviderFactory contextProviderFactory2 = rifleLoaderBuilder3.LJ;
                                    C1541970q7U c1541970q7U2 = C1543000q99.LJJIIJ;
                                    String str3 = rifleLoaderBuilder3.LJJJ;
                                    String str4 = rifleLoaderBuilder3.LJJIIJZLJL;
                                    c1541970q7U2.getClass();
                                    C1543000q99 c1543000q99 = new C1543000q99(C1541970q7U.LIZ(), str3, "activity", str4, true);
                                    c1543000q99.LIZIZ("init");
                                    contextProviderFactory2.registerHolder(C1543000q99.class, c1543000q99);
                                } else {
                                    C1543000q99 c1543000q992 = (C1543000q99) rifleLoaderBuilder3.LJ.provideInstance(C1543000q99.class);
                                    if (c1543000q992 != null) {
                                        c1543000q992.LIZIZ("init");
                                    }
                                }
                                RiflePreRenderContainerActivity.d.put(Integer.valueOf(c1541470q6g2.hashCode()), c1541470q6g2);
                                Intent intent = new Intent(iLoadContainerStrategy2.getContext(), (Class<?>) RiflePreRenderContainerActivity.class);
                                intent.putExtra("pre_render_view_hash", c1541470q6g2.hashCode());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(iLoadContainerStrategy2.getContext(), intent);
                                return new IRifleContainerHandler() { // from class: X.0q6d
                                    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                                    public final String getContainerId() {
                                        return "";
                                    }

                                    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                                    public void onEvent(String str5, Object obj) {
                                    }

                                    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                                    public final void reload() {
                                    }
                                };
                            }
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerActivityStrategy");
                        }
                    };
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerActivityStrategy");
            }
        });
        linkedHashMap.put(ContainerType.POPUP, new InterfaceC1540880q5j() { // from class: X.0q6a
            @Override // X.InterfaceC1540880q5j
            public final IRifleContainerHandler load(RifleLoaderBuilder rifleLoaderBuilder) {
                ContextProviderFactory contextProviderFactory = rifleLoaderBuilder.LJ;
                C1541970q7U c1541970q7U = C1543000q99.LJJIIJ;
                String str = rifleLoaderBuilder.LJJJ;
                String str2 = rifleLoaderBuilder.LJJIIJZLJL;
                c1541970q7U.getClass();
                C1543000q99 c1543000q99 = new C1543000q99(C1541970q7U.LIZ(), str, "view", str2, true);
                c1543000q99.LIZIZ("init");
                contextProviderFactory.registerHolder(C1543000q99.class, c1543000q99);
                ILoadContainerStrategy iLoadContainerStrategy = rifleLoaderBuilder.LJJJI;
                if (iLoadContainerStrategy != null) {
                    RifleContainerView rifleContainerView = new RifleContainerView(iLoadContainerStrategy.getContext(), null, 6, 0);
                    Context context = iLoadContainerStrategy.getContext();
                    BulletCoreManager.LIZLLL.getClass();
                    rifleContainerView.LJJI(BulletCoreManager.LIZ(), rifleLoaderBuilder);
                    String strValueOf = String.valueOf(rifleContainerView.hashCode());
                    C1534990pwE.b.put(strValueOf, new Pair<>(rifleContainerView, rifleLoaderBuilder));
                    return new C1537600q0R(rifleContainerView, rifleLoaderBuilder, context, strValueOf);
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerPopUpStrategy");
            }

            @Override // X.InterfaceC1540880q5j
            public final IRiflePreRenderHandler preRender(RifleLoaderBuilder rifleLoaderBuilder, IPreRenderCallback iPreRenderCallback, InterfaceC1540970q5s interfaceC1540970q5s) {
                throw new YieldError("not support preRender right now");
            }
        });
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Object objCreateFailure;
        boolean z;
        Lazy<String> lazy = SecLinkPluginHandler.LJ;
        try {
            objCreateFailure = C1571500qt7.LIZJ().LJFF();
            if (objCreateFailure == null) {
                C1557180qW1 c1557180qW1 = SecLinkFacade.LIZIZ;
                if (c1557180qW1 != null) {
                    objCreateFailure = c1557180qW1.LJFF;
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.plu.SecLinkPluginHandler$Companion", "initSecLinkHost", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return str;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Application application;
        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
        C1524750pfi c1524750pfi = C1523800peB.LIZ().LIZ;
        LinkedHashMap linkedHashMap = null;
        if (c1524750pfi != null && (application = c1524750pfi.LIZLLL) != null) {
            List<String> listLJIIIIZZ = AppConfig.getInstance(application).LJIIIIZZ();
            Intrinsics.checkNotNullExpressionValue(listLJIIIIZZ, "getInstance(it).shareCookieHostList");
            linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10)), 16));
            Iterator it = ((ArrayList) listLJIIIIZZ).iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), 1);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        MonitorConfig monitorConfig = new MonitorConfig("AnnieX");
        try {
            monitorConfig.setTeaReporter(new ALambdaS957S0100000_20(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.lib.AppLogNewUtils").getMethod("onEventV3", String.class, JSONObject.class), 1));
            BulletLogger.INSTANCE.printLog("hook default tea reporter success: com.ss.android.common.lib.AppLogNewUtils.onEventV3", LogLevel.I, "Monitor-Report");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.mon.MonitorReportService$Companion$FallbackDefault$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printLog("hook default tea reporter failed: com.ss.android.common.lib.AppLogNewUtils.onEventV3", LogLevel.E, "Monitor-Report");
            if (BulletEnv.Companion.getInstance().LIZ) {
                CustomInfo.Builder builder = new CustomInfo.Builder("bdx_monitor_tea_reporter_inject");
                builder.setBid("bullet_custom_bid");
                builder.setSample(0);
                HybridMultiMonitor.getInstance().customReport(builder.build());
            }
        }
        return new MonitorReportService(monitorConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        IPadBusinessHybridService iPadBusinessHybridServiceLIZ;
        GlobalSchemaConfig globalSchemaConfig = new GlobalSchemaConfig(new BulletSchemaMonitor("default_bid"));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessHybridService.class, false);
        if (serviceFromMap != null) {
            iPadBusinessHybridServiceLIZ = (IPadBusinessHybridService) serviceFromMap;
        } else {
            iPadBusinessHybridServiceLIZ = PadBusinessHybridServiceImpl.LIZ();
        }
        iPadBusinessHybridServiceLIZ.setHybridPadConfig(new ALambdaS915S0100000_31(globalSchemaConfig, 124));
        globalSchemaConfig.addInterceptor(new C1512070pLG());
        globalSchemaConfig.addInterceptor(new BulletWebSchemaInterceptor());
        globalSchemaConfig.addInterceptor(new LocationSchemaInterceptor());
        globalSchemaConfig.addInterceptor(new BulletInterceptor("default_bid"));
        globalSchemaConfig.addInterceptor(new FallbackUrlInterceptor());
        return globalSchemaConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String strValueOf = String.valueOf(appContextManager.getAppId());
        String versionName = appContextManager.getVersionName();
        String installId = TeaAgent.getInstallId();
        String str = "";
        if (installId == null) {
            installId = "";
        }
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId != null) {
            str = serverDeviceId;
        }
        BulletSettingsConfig bulletSettingsConfig = new BulletSettingsConfig(new AppInfo(strValueOf, versionName, installId, str, appContextManager.getChannel()), new IBulletSettingsNetwork() { // from class: X.0HnT
            public IBulletNetworkApi LIZ;

            @Override // com.bytedance.ies.bullet.service.base.settings.IBulletSettingsNetwork
            public final SettingsResponse post(String url, Map<String, String> headers, Map<String, String> body) {
                Call<String> callDoPost;
                SsResponse<String> ssResponseExecute;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(body, "body");
                if (this.LIZ == null) {
                    this.LIZ = (IBulletNetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).needCommonParams(true).build().create(IBulletNetworkApi.class);
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
                try {
                    IBulletNetworkApi iBulletNetworkApi = this.LIZ;
                    if (iBulletNetworkApi != null && (callDoPost = iBulletNetworkApi.doPost(url, body, arrayList)) != null && (ssResponseExecute = callDoPost.execute()) != null) {
                        SettingsResponse settingsResponse = new SettingsResponse();
                        settingsResponse.setBodyString(ssResponseExecute.body());
                        settingsResponse.setStatusCode(ssResponseExecute.code());
                        return settingsResponse;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.BulletDefaultInitializer$Companion$defaultSettingsConfig$2$1", "po", "java/lang/Throwable", ProfileManager.VERSION);
                    BulletLogger.INSTANCE.onReject(th, "bullet settings request");
                }
                return new SettingsResponse();
            }
        });
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "bullet_settings_update_async", 31744, 0) != 1) {
            z = false;
        }
        bulletSettingsConfig.LIZJ = z;
        return bulletSettingsConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        C1532150pre c1532150pre = C1532150pre.LJ;
        c1532150pre.getClass();
        String str = C1532120prb.LIZ;
        String strLIZ = c1532150pre.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
        long appId = appContextManager.getAppId();
        String bussinessVersionName = appContextManager.getBussinessVersionName();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
        String currentRegionCode = RegionHelper.getCurrentRegionCode();
        Intrinsics.checkNotNullExpressionValue(currentRegionCode, "getCurrentRegionCode(...)");
        return new Forest((Application) applicationContext, new ForestConfig("gecko.zijieapi.com", new GeckoConfig(appId, strLIZ, "offlineX", bussinessVersionName, serverDeviceId, currentRegionCode, true), null, 4, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        C1532150pre c1532150pre = C1532150pre.LJ;
        c1532150pre.getClass();
        String str = C1532120prb.LIZ;
        String strLIZ = c1532150pre.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
        long appId = appContextManager.getAppId();
        String bussinessVersionName = appContextManager.getBussinessVersionName();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
        String currentRegionCode = RegionHelper.getCurrentRegionCode();
        Intrinsics.checkNotNullExpressionValue(currentRegionCode, "getCurrentRegionCode(...)");
        return new Forest((Application) applicationContext, new ForestConfig("gecko.zijieapi.com", new GeckoConfig(appId, strLIZ, "offlineX", bussinessVersionName, serverDeviceId, currentRegionCode, true), null, 4, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Lazy lazy = EcomSearchSliceHelper.LIZ;
        String str = C1565580qjZ.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        long appId = appContextManager.getAppId();
        String bussinessVersionName = appContextManager.getBussinessVersionName();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
        return new Forest((Application) applicationContext, new ForestConfig("gecko.zijieapi.com", new GeckoConfig(appId, str, "offlineX", bussinessVersionName, serverDeviceId, "cn", true), null, 4, 0 == true ? 1 : 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0qrw
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIFilterImage(context);
            }
        }, new Behavior() { // from class: X.0qrz
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new FrescoInlineImageShadowNode();
            }
        }, new Behavior() { // from class: com.bytedance.android.live.lynx.open.OpenLynxBehaviorProvider$behaviorList$2$list$3
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(final LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UISimpleView<AndroidView>(context) { // from class: com.bytedance.android.live.lynx.open.OpenLynxBehaviorProvider$behaviorList$2$list$3$createUI$1
                    @Override // com.lynx.tasm.behavior.ui.LynxUI
                    public AndroidView createView(Context context2) {
                        return new AndroidView(context2);
                    }
                };
            }
        }, new Behavior() { // from class: X.0qHw
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperView(context);
            }
        }, new Behavior() { // from class: X.0qZI
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIView(context);
            }
        }, new Behavior() { // from class: X.0qZe
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoHeightInputShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxTextAreaView(context);
            }
        }, new Behavior() { // from class: X.0qZJ
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxInputView(context);
            }
        }, new Behavior() { // from class: X.0qZH
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new OpenImage(context);
            }
        }, new Behavior() { // from class: X.0qZK
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new OpenAvatar(context);
            }
        }, new Behavior() { // from class: X.0zQJ
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new OpenNicknameShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIText(context);
            }
        });
        Lazy lazy = OpenLynxBehaviorProvider.LIZ;
        listMutableListOf.add(((ILynxModuleService) OpenLynxBehaviorProvider.LIZ.getValue()).getLynxPullRefreshView());
        return listMutableListOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        MonitorService.INSTANCE.getClass();
        Object obj = ((ConcurrentHashMap) MonitorService.LIZ).get(IWebNavigationInfoCollector.class);
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot find service implementation of ");
            sb.append(IWebNavigationInfoCollector.class);
            MonitorLog.e("MonitorService", StringBuilderCache.release(sb), new Throwable());
        } else {
            if (!(obj instanceof IWebNavigationInfoCollector)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Internal error, service is not instance of ");
                sb2.append(IWebNavigationInfoCollector.class);
                sb2.append(", is that call register and get in different classloader?");
                MonitorLog.e("MonitorService", StringBuilderCache.release(sb2), new Throwable());
            }
            return (IWebNavigationInfoCollector) obj;
        }
        obj = null;
        return (IWebNavigationInfoCollector) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(com.bytedance.android.sif.container.ContainerType.VIEW_BY_DYNAMIC_ADD, new SifContainerViewByDynamicAddLoader());
        linkedHashMap.put(com.bytedance.android.sif.container.ContainerType.VIEW_BY_STUB_INFLATE, new InterfaceC1542230q7u() { // from class: X.0qCi
            public static final String LIZ = C1545210qCi.class.getSimpleName();

            @Override // X.InterfaceC1542230q7u
            public final InterfaceC1553110qPS load(SifLoaderBuilder sifLoaderBuilder) {
                AbstractC1545280qCp abstractC1545280qCp;
                Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
                InterfaceC1541730q76 interfaceC1541730q76 = sifLoaderBuilder.LIZIZ;
                if ((interfaceC1541730q76 instanceof AbstractC1545280qCp) && (abstractC1545280qCp = (AbstractC1545280qCp) interfaceC1541730q76) != null) {
                    ViewStub viewStubLIZ = abstractC1545280qCp.LIZ();
                    viewStubLIZ.setLayoutResource(R.layout.__res_0x7f0d3507);
                    View viewInflate = viewStubLIZ.inflate();
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.android.sif.container.SifContainerView");
                    final SifContainerView sifContainerView = (SifContainerView) viewInflate;
                    com.bytedance.android.sif.container.loader.ViewStubCacheManager value = com.bytedance.android.sif.container.loader.ViewStubCacheManager.LIZIZ.getValue();
                    int iHashCode = sifContainerView.hashCode();
                    value.getClass();
                    synchronized (value.LIZ()) {
                        value.LIZ().put(iHashCode, new WeakReference<>(sifContainerView));
                    }
                    sifContainerView.getLayoutParams();
                    return C1541770q7A.LIZ.LIZ(abstractC1545280qCp.getContext(), true, sifContainerView, sifLoaderBuilder, new InterfaceC1541840q7H() { // from class: X.0qCn
                        @Override // X.InterfaceC1541840q7H
                        public final void onRelease() {
                            com.bytedance.android.sif.container.loader.ViewStubCacheManager value2 = com.bytedance.android.sif.container.loader.ViewStubCacheManager.LIZIZ.getValue();
                            int iHashCode2 = sifContainerView.hashCode();
                            synchronized (value2.LIZ()) {
                                value2.LIZ().remove(iHashCode2);
                            }
                        }
                    });
                }
                String TAG = LIZ;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                SifLogger.e(TAG, "containerStrategy is not ContainerViewStubStrategy", null);
                return null;
            }
        });
        linkedHashMap.put(com.bytedance.android.sif.container.ContainerType.VIEW_BY_STUB_INFLATED_HASH_CODE, new InterfaceC1542230q7u() { // from class: X.0qCh
            public static final String LIZ = C1545200qCh.class.getSimpleName();

            @Override // X.InterfaceC1542230q7u
            public final InterfaceC1553110qPS load(SifLoaderBuilder sifLoaderBuilder) {
                AbstractC1545330qCu abstractC1545330qCu;
                final SifContainerView sifContainerView;
                Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
                InterfaceC1541730q76 interfaceC1541730q76 = sifLoaderBuilder.LIZIZ;
                if ((interfaceC1541730q76 instanceof AbstractC1545330qCu) && (abstractC1545330qCu = (AbstractC1545330qCu) interfaceC1541730q76) != null) {
                    int iLIZ = abstractC1545330qCu.LIZ();
                    com.bytedance.android.sif.container.loader.ViewStubCacheManager value = com.bytedance.android.sif.container.loader.ViewStubCacheManager.LIZIZ.getValue();
                    synchronized (value.LIZ()) {
                        WeakReference<SifContainerView> weakReference = value.LIZ().get(iLIZ);
                        if (weakReference != null) {
                            sifContainerView = weakReference.get();
                        } else {
                            sifContainerView = null;
                        }
                    }
                    if (sifContainerView == null) {
                        String TAG = LIZ;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hashCodeByStubInflated:");
                        sb.append(iLIZ);
                        sb.append(" is not in cache, may be already released!");
                        SifLogger.e(TAG, StringBuilderCache.release(sb), null);
                        return null;
                    }
                    sifContainerView.getLayoutParams();
                    C1541770q7A c1541770q7A = C1541770q7A.LIZ;
                    Context context = sifContainerView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "sifContainerView.context");
                    return c1541770q7A.LIZ(context, true, sifContainerView, sifLoaderBuilder, new InterfaceC1541840q7H() { // from class: X.0qCm
                        @Override // X.InterfaceC1541840q7H
                        public final void onRelease() {
                            com.bytedance.android.sif.container.loader.ViewStubCacheManager value2 = com.bytedance.android.sif.container.loader.ViewStubCacheManager.LIZIZ.getValue();
                            int iHashCode = sifContainerView.hashCode();
                            synchronized (value2.LIZ()) {
                                value2.LIZ().remove(iHashCode);
                            }
                        }
                    });
                }
                String TAG2 = LIZ;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                SifLogger.e(TAG2, "containerStrategy is not ContainerViewStubInflatedStrategy", null);
                return null;
            }
        });
        linkedHashMap.put(com.bytedance.android.sif.container.ContainerType.FRAGMENT, new SifContainerFragmentLoader());
        linkedHashMap.put(com.bytedance.android.sif.container.ContainerType.ACTIVITY, new InterfaceC1542230q7u() { // from class: X.0q73
            public static final String LIZ = C1541700q73.class.getSimpleName();

            @Override // X.InterfaceC1542230q7u
            public final InterfaceC1553110qPS load(SifLoaderBuilder sifLoaderBuilder) {
                AbstractC1544910qCE abstractC1544910qCE;
                Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
                InterfaceC1541730q76 interfaceC1541730q76 = sifLoaderBuilder.LIZIZ;
                if (interfaceC1541730q76 instanceof AbstractC1544910qCE) {
                    abstractC1544910qCE = (AbstractC1544910qCE) interfaceC1541730q76;
                } else {
                    abstractC1544910qCE = null;
                }
                String TAG = LIZ;
                if (abstractC1544910qCE != null) {
                    final Uri uriLIZJ = C1541770q7A.LIZJ(sifLoaderBuilder, sifLoaderBuilder.LIZ);
                    Intent intent = new Intent(abstractC1544910qCE.getContext(), (Class<?>) SifContainerActivity.class);
                    intent.setData(uriLIZJ);
                    Bundle bundle = sifLoaderBuilder.LIZJ;
                    if (bundle != null) {
                        intent.putExtras(bundle);
                    }
                    if (!(abstractC1544910qCE.getContext() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    SifContainerActivity.f7297m.put(uriLIZJ, new C1541520q6l(sifLoaderBuilder, abstractC1544910qCE));
                    boolean z = sifLoaderBuilder.LIZIZ instanceof AbstractC1544910qCE;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("activityLaunchBundle: ");
                    sb.append((Object) null);
                    SifLogger.d(TAG, StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(abstractC1544910qCE.getContext(), intent, null);
                    return new InterfaceC1553110qPS() { // from class: X.0q74
                        @Override // X.InterfaceC1553110qPS
                        public void onEvent(String name, Object obj) {
                            Intrinsics.checkNotNullParameter(name, "name");
                        }

                        @Override // X.InterfaceC1553110qPS
                        public final ViewGroup LIZ() {
                            View view;
                            AbstractC1543270q9a abstractC1543270q9a = SifContainerActivity.n.get(uriLIZJ);
                            if (abstractC1543270q9a != null) {
                                view = abstractC1543270q9a.f3411J;
                            } else {
                                view = null;
                            }
                            if (!(view instanceof ViewGroup)) {
                                return null;
                            }
                            return (ViewGroup) view;
                        }

                        @Override // X.InterfaceC1553110qPS
                        public final View LIZIZ() {
                            View view;
                            AbstractC1543270q9a abstractC1543270q9a = SifContainerActivity.n.get(uriLIZJ);
                            if (abstractC1543270q9a == null || (view = abstractC1543270q9a.f3411J) == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybg);
                        }

                        @Override // X.InterfaceC1553110qPS
                        public final ViewGroup LIZJ() {
                            View view;
                            AbstractC1543270q9a abstractC1543270q9a = SifContainerActivity.n.get(uriLIZJ);
                            if (abstractC1543270q9a == null || (view = abstractC1543270q9a.f3411J) == null) {
                                return null;
                            }
                            return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybf);
                        }

                        @Override // X.InterfaceC1553110qPS
                        public final ViewGroup getBulletContainer() {
                            AbstractC1543270q9a abstractC1543270q9a = SifContainerActivity.n.get(uriLIZJ);
                            if (abstractC1543270q9a != null) {
                                return abstractC1543270q9a.provideBulletContainer();
                            }
                            return null;
                        }

                        @Override // X.InterfaceC1553110qPS
                        public final ViewGroup jh() {
                            View view;
                            AbstractC1543270q9a abstractC1543270q9a = SifContainerActivity.n.get(uriLIZJ);
                            if (abstractC1543270q9a == null || (view = abstractC1543270q9a.f3411J) == null) {
                                return null;
                            }
                            return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybm);
                        }
                    };
                }
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                SifLogger.e(TAG, "containerStrategy is not ContainerActivityStrategy", null);
                return null;
            }
        });
        linkedHashMap.put(com.bytedance.android.sif.container.ContainerType.XSCREEN_DIALOG, new InterfaceC1542230q7u() { // from class: X.0qCl
            @Override // X.InterfaceC1542230q7u
            public final InterfaceC1553110qPS load(SifLoaderBuilder sifLoaderBuilder) {
                Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
                try {
                    InterfaceC1541730q76 interfaceC1541730q76 = sifLoaderBuilder.LIZIZ;
                    Intrinsics.checkNotNull(interfaceC1541730q76, "null cannot be cast to non-null type com.bytedance.android.sif.container.ContainerXScreenStrategy");
                    FragmentTransaction fragmentTransactionBeginTransaction = ((AbstractC1545290qCq) interfaceC1541730q76).LIZ().getSupportFragmentManager().beginTransaction();
                    Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "containerStrategy.getCon…anager.beginTransaction()");
                    SifXScreenDialogFragment sifXScreenDialogFragment = new SifXScreenDialogFragment();
                    sifXScreenDialogFragment.bind(sifLoaderBuilder);
                    fragmentTransactionBeginTransaction.add(sifXScreenDialogFragment, "sif_xscreen_dialog");
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    return null;
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sif.con.loa.SifXScreenDialogLoader", "lo", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    SifLogger.e("Sif-", message, null);
                    return null;
                }
            }
        });
        linkedHashMap.put(com.bytedance.android.sif.container.ContainerType.XSCREEN_VIDEO_ACTIVITY, new InterfaceC1542230q7u() { // from class: X.0qCk
            @Override // X.InterfaceC1542230q7u
            public final InterfaceC1553110qPS load(SifLoaderBuilder sifLoaderBuilder) {
                AbstractC1545340qCv abstractC1545340qCv;
                Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
                InterfaceC1541730q76 interfaceC1541730q76 = sifLoaderBuilder.LIZIZ;
                if ((interfaceC1541730q76 instanceof AbstractC1545340qCv) && (abstractC1545340qCv = (AbstractC1545340qCv) interfaceC1541730q76) != null) {
                    SifXScreenVideoActivity.b = sifLoaderBuilder;
                    Intent intent = new Intent(abstractC1545340qCv.getContext(), (Class<?>) SifXScreenVideoActivity.class);
                    if (!(abstractC1545340qCv.getContext() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(abstractC1545340qCv.getContext(), intent);
                }
                return null;
            }
        });
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Lazy lazy = PoiLynxKitSettings.LIZ;
        int iPx2dp = UnitUtils.px2dp(ScreenUtils.getStatusBarHeight());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("os", "android");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        linkedHashMap.put("osVersion", RELEASE);
        String string = LocaleBusinessUtils.getCurrentLocale().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        linkedHashMap.put("language", string);
        linkedHashMap.put("statusBarHeight", Integer.valueOf(iPx2dp));
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        linkedHashMap.put("channel", appContextManager.getChannel());
        linkedHashMap.put("appName", appContextManager.getAppName());
        linkedHashMap.put("appVersion", appContextManager.getBussinessVersionName());
        linkedHashMap.put("updateVersionCode", String.valueOf(appContextManager.getUpdateVersionCode()));
        linkedHashMap.put("aid", Integer.valueOf(appContextManager.getAppId()));
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId == null) {
            serverDeviceId = "";
        }
        linkedHashMap.put("deviceId", serverDeviceId);
        String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
        Intrinsics.checkNotNullExpressionValue(strCurrentSkinName, "currentSkinName(...)");
        linkedHashMap.put("appTheme", strCurrentSkinName);
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null) {
            linkedHashMap.put("font_scale", Float.valueOf(iLargeFontModeServiceLIZ.getCurrentFontScale()));
        }
        String lynxVersion = LynxEnv.inst().getLynxVersion();
        Intrinsics.checkNotNullExpressionValue(lynxVersion, "getLynxVersion(...)");
        linkedHashMap.put("lynxSdkVersion", lynxVersion);
        Context applicationContext = appContextManager.getApplicationContext();
        int iPx2dp2 = UnitUtils.px2dp(ScreenUtils.getScreenWidth(applicationContext));
        int iPx2dp3 = UnitUtils.px2dp(ScreenUtils.getScreenHeight(applicationContext));
        if (!CubeSettings.LIZIZ().getDisableGlobalPropsWidthHeight()) {
            linkedHashMap.put("screenWidth", Integer.valueOf(iPx2dp2));
            linkedHashMap.put("screenHeight", Integer.valueOf(iPx2dp3));
        }
        linkedHashMap.put("cubeScreenWidth", Integer.valueOf(iPx2dp2));
        linkedHashMap.put("cubeScreenHeight", Integer.valueOf(iPx2dp3));
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        Lazy lazy = TempoGlobalProps.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        int iPx2dp = UnitUtils.px2dp(ScreenUtils.getScreenWidth(applicationContext));
        int iPx2dp2 = UnitUtils.px2dp(ScreenUtils.getScreenHeight(applicationContext));
        int iPx2dp3 = UnitUtils.px2dp(ScreenUtils.getStatusBarHeight());
        int iPx2dp4 = UnitUtils.px2dp(ScreenUtils.getNavigationBarHeight());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("screenWidth", Integer.valueOf(iPx2dp));
        linkedHashMap.put("screenHeight", Integer.valueOf(iPx2dp2));
        linkedHashMap.put("os", "android");
        linkedHashMap.put("osVersion", Build.VERSION.RELEASE);
        linkedHashMap.put("language", LocaleBusinessUtils.getCurrentLocale().toString());
        linkedHashMap.put("statusBarHeight", Integer.valueOf(iPx2dp3));
        linkedHashMap.put("topHeight", Integer.valueOf(iPx2dp3));
        linkedHashMap.put("bottomHeight", Integer.valueOf(iPx2dp4));
        linkedHashMap.put("channel", appContextManager.getChannel());
        linkedHashMap.put("appName", appContextManager.getAppName());
        linkedHashMap.put("appVersion", appContextManager.getBussinessVersionName());
        linkedHashMap.put("updateVersionCode", String.valueOf(appContextManager.getUpdateVersionCode()));
        linkedHashMap.put("aid", Integer.valueOf(appContextManager.getAppId()));
        linkedHashMap.put("deviceId", TeaAgent.getServerDeviceId());
        linkedHashMap.put("appTheme", TiktokSkinHelper.currentSkinName());
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null) {
            linkedHashMap.put("font_scale", Float.valueOf(iLargeFontModeServiceLIZ.getCurrentFontScale()));
        }
        linkedHashMap.put("tempoSDKVersion", "0.7.7");
        linkedHashMap.put("density", Float.valueOf(applicationContext.getResources().getDisplayMetrics().density));
        linkedHashMap.put("isPad", Integer.valueOf(PadCommonServiceImpl.LIZJ().isPad() ? 1 : 0));
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        LongSparseArray<ArrayList<Function1<ContextProviderFactory, IBridgeMethod>>> longSparseArray = PublicBridgeProvider.LIZ;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(PublicBridgeProvider.LIZ(C2353651Gy0.class), AFLambdaS389S0000000_31.get$arr$(47)), TuplesKt.to(PublicBridgeProvider.LIZ(C815500Vs9.class), AFLambdaS377S0000000_19.get$arr$(273)), TuplesKt.to(PublicBridgeProvider.LIZ(C1032260crN.class), AFLambdaS382S0000000_24.get$arr$(16)), TuplesKt.to(PublicBridgeProvider.LIZ(C1032240crL.class), AFLambdaS382S0000000_24.get$arr$(17)), TuplesKt.to(PublicBridgeProvider.LIZ(C1553310qPm.class), AFLambdaS389S0000000_31.get$arr$(48)), TuplesKt.to(PublicBridgeProvider.LIZ(C1553370qPs.class), AFLambdaS389S0000000_31.get$arr$(49)), TuplesKt.to(PublicBridgeProvider.LIZ(C1553400qPv.class), AFLambdaS389S0000000_31.get$arr$(50))});
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b7  */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$253(kotlin.jvm.internal.AFLambdaS329S0000000_31 r24) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS329S0000000_31.invoke$253(kotlin.jvm.internal.AFLambdaS329S0000000_31):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        boolean zIsCheckEnable;
        boolean zIsPureBlankCheckEnable;
        long checkTimeoutMs;
        long snapShotTimeoutMs;
        float snapShotMaxQuality;
        float pureColorCheckThreshold;
        long pureColorCheckTimeoutMs;
        long detectFrequencyInternal;
        BulletSettings bulletSettingsProvideBulletSettings;
        BulletSettings bulletSettingsProvideBulletSettings2;
        BulletSettings bulletSettingsProvideBulletSettings3;
        BulletSettings bulletSettingsProvideBulletSettings4;
        BulletSettings bulletSettingsProvideBulletSettings5;
        BulletSettings bulletSettingsProvideBulletSettings6;
        BulletSettings bulletSettingsProvideBulletSettings7;
        BulletSettings bulletSettingsProvideBulletSettings8;
        BulletSettings bulletSettingsProvideBulletSettings9;
        BulletSettings bulletSettingsProvideBulletSettings10;
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        ISettingService iSettingService = (ISettingService) companion.instance().get(ISettingService.class);
        boolean zIsPartialBlankCheckEnable = false;
        if (iSettingService != null && (bulletSettingsProvideBulletSettings10 = iSettingService.provideBulletSettings()) != null) {
            zIsCheckEnable = bulletSettingsProvideBulletSettings10.isCheckEnable();
        } else {
            zIsCheckEnable = false;
        }
        ISettingService iSettingService2 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService2 != null && (bulletSettingsProvideBulletSettings9 = iSettingService2.provideBulletSettings()) != null) {
            zIsPureBlankCheckEnable = bulletSettingsProvideBulletSettings9.isPureBlankCheckEnable();
        } else {
            zIsPureBlankCheckEnable = false;
        }
        ISettingService iSettingService3 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService3 != null && (bulletSettingsProvideBulletSettings8 = iSettingService3.provideBulletSettings()) != null) {
            zIsPartialBlankCheckEnable = bulletSettingsProvideBulletSettings8.isPartialBlankCheckEnable();
        }
        ISettingService iSettingService4 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService4 != null && (bulletSettingsProvideBulletSettings7 = iSettingService4.provideBulletSettings()) != null) {
            checkTimeoutMs = bulletSettingsProvideBulletSettings7.getCheckTimeoutMs();
        } else {
            checkTimeoutMs = 1500;
        }
        ISettingService iSettingService5 = (ISettingService) companion.instance().get(ISettingService.class);
        long partialBlankCheckTimeoutMs = 500;
        if (iSettingService5 != null && (bulletSettingsProvideBulletSettings6 = iSettingService5.provideBulletSettings()) != null) {
            snapShotTimeoutMs = bulletSettingsProvideBulletSettings6.getSnapShotTimeoutMs();
        } else {
            snapShotTimeoutMs = 500;
        }
        ISettingService iSettingService6 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService6 != null && (bulletSettingsProvideBulletSettings5 = iSettingService6.provideBulletSettings()) != null) {
            snapShotMaxQuality = bulletSettingsProvideBulletSettings5.getSnapShotMaxQuality();
        } else {
            snapShotMaxQuality = 360.0f;
        }
        ISettingService iSettingService7 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService7 != null && (bulletSettingsProvideBulletSettings4 = iSettingService7.provideBulletSettings()) != null) {
            pureColorCheckThreshold = bulletSettingsProvideBulletSettings4.getPureColorCheckThreshold();
        } else {
            pureColorCheckThreshold = 0.9f;
        }
        ISettingService iSettingService8 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService8 != null && (bulletSettingsProvideBulletSettings3 = iSettingService8.provideBulletSettings()) != null) {
            pureColorCheckTimeoutMs = bulletSettingsProvideBulletSettings3.getPureColorCheckTimeoutMs();
        } else {
            pureColorCheckTimeoutMs = 500;
        }
        ISettingService iSettingService9 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService9 != null && (bulletSettingsProvideBulletSettings2 = iSettingService9.provideBulletSettings()) != null) {
            partialBlankCheckTimeoutMs = bulletSettingsProvideBulletSettings2.getPartialBlankCheckTimeoutMs();
        }
        ISettingService iSettingService10 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService10 != null && (bulletSettingsProvideBulletSettings = iSettingService10.provideBulletSettings()) != null) {
            detectFrequencyInternal = bulletSettingsProvideBulletSettings.getDetectFrequencyInternal();
        } else {
            detectFrequencyInternal = 60000;
        }
        return new C547780LTp(zIsCheckEnable, zIsPureBlankCheckEnable, zIsPartialBlankCheckEnable, checkTimeoutMs, snapShotTimeoutMs, snapShotMaxQuality, pureColorCheckThreshold, pureColorCheckTimeoutMs, partialBlankCheckTimeoutMs, detectFrequencyInternal);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS329S0000000_31 aFLambdaS329S0000000_31) {
        List rechargeLynxBehaviorList;
        List commonLynxBehaviorList;
        List eCLynxBehaviorList;
        List<Behavior> listLJ;
        List<Object> behaviorList;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0qPj
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxLottieView(context);
            }
        }, new Behavior() { // from class: X.0qPk
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxLottieView(context);
            }
        }, new Behavior() { // from class: X.0aXz
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new ReplayVideoLynxView(context);
            }
        }, new Behavior() { // from class: X.0aYh
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxLiveFeature(context);
            }
        }, new Behavior() { // from class: X.1EhB
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxTextShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxTextUI(context);
            }
        }, new Behavior() { // from class: X.0qPl
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new GameFeedVideoView(context);
            }
        });
        listMutableListOf.add(new Behavior() { // from class: X.0aZ0
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new ECLynxLiveView(lynxContext);
            }
        });
        listMutableListOf.addAll(((ILynxModuleService) LiveLynxBehaviorProvider.LIZ.getValue()).getBehaviorList());
        IHostGameCP iHostGameCP = (IHostGameCP) com.bytedance.android.live.utility.ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null && (behaviorList = iHostGameCP.getBehaviorList()) != null) {
            for (Object obj : behaviorList) {
                if (obj instanceof Behavior) {
                    listMutableListOf.add(obj);
                }
            }
        }
        InterfaceC1549010qIq interfaceC1549010qIq = (InterfaceC1549010qIq) C1547620qGb.LIZ(InterfaceC1549010qIq.class);
        if (interfaceC1549010qIq != null && (listLJ = interfaceC1549010qIq.LJ()) != null) {
            listMutableListOf.addAll(listLJ);
        }
        IHostAction iHostAction = (IHostAction) com.bytedance.android.live.utility.ServiceManager.getService(IHostAction.class);
        if (iHostAction != null && (eCLynxBehaviorList = iHostAction.getECLynxBehaviorList()) != null) {
            for (Object obj2 : eCLynxBehaviorList) {
                if (obj2 instanceof Behavior) {
                    listMutableListOf.add(obj2);
                }
            }
        }
        IHostAction iHostAction2 = (IHostAction) com.bytedance.android.live.utility.ServiceManager.getService(IHostAction.class);
        if (iHostAction2 != null && (commonLynxBehaviorList = iHostAction2.getCommonLynxBehaviorList()) != null) {
            for (Object obj3 : commonLynxBehaviorList) {
                if (obj3 instanceof Behavior) {
                    listMutableListOf.add(obj3);
                }
            }
        }
        InterfaceC21151417jB interfaceC21151417jB = (InterfaceC21151417jB) C1486650ogG.LIZLLL(InterfaceC21151417jB.class);
        if (interfaceC21151417jB != null && (rechargeLynxBehaviorList = interfaceC21151417jB.getRechargeLynxBehaviorList()) != null) {
            for (Object obj4 : rechargeLynxBehaviorList) {
                if (obj4 instanceof Behavior) {
                    listMutableListOf.add(obj4);
                }
            }
        }
        if (new SSettingKey<Boolean>() { // from class: X.0OoG
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            listMutableListOf.add(new Behavior() { // from class: X.1Eh9
                @Override // com.lynx.tasm.behavior.Behavior
                public final ShadowNode createShadowNode() {
                    LynxTextShadowNode lynxTextShadowNode = new LynxTextShadowNode();
                    if (com.bytedance.android.live.utility.ServiceManager.getService(InterfaceC1742480vKt.class) != null && com.bytedance.android.live.utility.ServiceManager.getService(InterfaceC1742480vKt.class) != null) {
                        lynxTextShadowNode.setAdapterProvider(AFLambdaS392S0000000_34.get$arr$(0));
                    }
                    return lynxTextShadowNode;
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxTextUI(context);
                }
            });
        }
        return listMutableListOf;
    }
}
