package kotlin.jvm.internal;

import X.AbstractC1633080sUR;
import X.C01Z8;
import X.C0GCT;
import X.C0GH8;
import X.C0OEZ;
import X.C0RK8;
import X.C0X0O;
import X.C1020920cZ5;
import X.C1104620ek5;
import X.C1339120kqJ;
import X.C1533980pub;
import X.C15AS;
import X.C15C6;
import X.C1773190w8Q;
import X.C1787420wVN;
import X.C185E;
import X.C1920900zyf;
import X.C19785612Mp;
import X.C19929112rW;
import X.C1BXN;
import X.C1F0P;
import X.C1F58;
import X.C1F59;
import X.C1F5A;
import X.C1F5C;
import X.C1F5D;
import X.C1F5H;
import X.C1F5L;
import X.C1F9D;
import X.C1FCW;
import X.C1FCY;
import X.C1FCZ;
import X.C1FK1;
import X.C1FK6;
import X.C1FSJ;
import X.C1G1J;
import X.C1G38;
import X.C1G41;
import X.C1G6O;
import X.C1G6P;
import X.C1G6U;
import X.C1G98;
import X.C1G9M;
import X.C1GJE;
import X.C1GJI;
import X.C2004907mW;
import X.C2005007mX;
import X.C20318514Vo;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2300141Ett;
import X.C2301871Ewg;
import X.C2301881Ewh;
import X.C2301921Ewl;
import X.C2302581Exp;
import X.C2302961EyR;
import X.C2303031EyY;
import X.C2303181Eyn;
import X.C2303341Ez3;
import X.C2303761Ezj;
import X.C2304051F0m;
import X.C2304101F0r;
import X.C2304421F1x;
import X.C2304431F1y;
import X.C2305161F4t;
import X.C2306511F9y;
import X.C2307291FCy;
import X.C2311171FRw;
import X.C2313281FZz;
import X.C2313301Fa1;
import X.C2315411FdQ;
import X.C2315561Fdf;
import X.C2315641Fdn;
import X.C2316141Feb;
import X.C2316801Fff;
import X.C2317371Fga;
import X.C2317771FhE;
import X.C2318031Fhe;
import X.C2318471FiM;
import X.C2318491FiO;
import X.C2318831Fiw;
import X.C2319301Fjh;
import X.C2320741Fm1;
import X.C2321041FmV;
import X.C2321051FmW;
import X.C2321361Fn1;
import X.C2326981Fw5;
import X.C2330321G3n;
import X.C2330361G3r;
import X.C2330371G3s;
import X.C2330381G3t;
import X.C2330411G3w;
import X.C2330441G3z;
import X.C2333321GFb;
import X.C2342301Gfh;
import X.C2343671Ghu;
import X.C2343681Ghv;
import X.C319690CYi;
import X.C418801dH;
import X.C620170OEa;
import X.C659730PnU;
import X.C765500Tth;
import X.C965920b8N;
import X.InterfaceC1121400fB9;
import X.InterfaceC1377350lpy;
import X.InterfaceC1533830puM;
import X.InterfaceC1778310wGg;
import X.InterfaceC1901250zSy;
import X.InterfaceC20272114Ds;
import X.InterfaceC2137908Ja;
import X.InterfaceC2299871EtS;
import X.InterfaceC2303191Eyo;
import X.InterfaceC2313291Fa0;
import X.InterfaceC2313331Fa4;
import X.InterfaceC561550LtW;
import X.InterfaceC694340R5h;
import X.InterfaceC700950RUs;
import X.InterfaceC720602kr;
import X.InterfaceC938040aPP;
import X.RunnableC2304151F0w;
import X.RunnableC2304161F0x;
import X.RunnableC2304171F0y;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.concurrent.executor.AsyncExecutor;
import bytekn.foundation.encryption.MD5;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.bcm.api.BcmHostDependManager;
import com.bytedance.android.bcm.api.provider.BcmDefaultConfigProvider;
import com.bytedance.android.bcm.api.provider.IBcmDefaultConfig;
import com.bytedance.android.bcm.impl.BcmParamsCheckerOld;
import com.bytedance.android.bcm.impl.BcmRecorder;
import com.bytedance.android.bcm.impl.BcmServiceImpl;
import com.bytedance.android.bcm.impl.config.BcmConfig;
import com.bytedance.android.bcm.impl.spi.BcmConfigForBtmImpl;
import com.bytedance.android.bcm.impl.spi.BcmConfigForBtmImpl$getEnterPageCallback$1;
import com.bytedance.android.bcm.impl.spi.BcmConfigForBtmImpl$getPageShowCallback$1;
import com.bytedance.android.bst.api.config.IBstConfigProvider;
import com.bytedance.android.bst.impl.config.ConfigManagerProvider;
import com.bytedance.android.bst.impl.utils.UtilsKt$nickUUidPairs$2$1;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.btm.api.depend.IAppLogDepend;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.depend.OnSettingUpdateCallback;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.EventChecker;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.btm.api.provider.BtmDefaultConfigProvider;
import com.bytedance.android.btm.api.provider.IBtmDefaultConfig;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.btm.impl.BtmLaunchImpl;
import com.bytedance.android.btm.impl.event.EventParamConfigSetting;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.provider.BtmConfigFromOthersProvider;
import com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm;
import com.bytedance.android.btm.impl.provider.IBtmConfigFromEcom;
import com.bytedance.android.btm.impl.schema.SchemaUtils;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.startnode.StartNodeManager;
import com.bytedance.android.ec.core.address.api.IAddressApi;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ecom.bcm.track.api.provider.EcomDefaultConfigProvider;
import com.bytedance.android.ecom.bcm.track.api.provider.IEcomDefaultConfig;
import com.bytedance.android.ecom.bcm.track.impl.BstGroupTypeChecker;
import com.bytedance.android.ecom.bcm.track.impl.monitor.RequestBstMonitor;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.android.ecom.bcm.track.impl.virtual.VirtualNodeSetting;
import com.bytedance.android.gamecp.common.ui.popup.manager.LivePopupWindowManager;
import com.bytedance.android.live.browser.BrowserServiceImpl$webcastRedirect$2$1;
import com.bytedance.android.live.browser.schema.core.strategy.BlockStateStrategy;
import com.bytedance.android.live.browser.schema.impl.gecko.GeckoCDNCacheInterceptor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.schema.api.WebcastRedirect;
import com.bytedance.android.live.schema.api.WebcastRedirectReportInfo;
import com.bytedance.android.live.schema.poll.RedirectPollHelper;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.SCHEMA_ENTRY;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.BMFInitTask;
import com.bytedance.android.livesdk.init.DynamicStrategyInitTask;
import com.bytedance.android.livesdk.init.EffectUpdateTask;
import com.bytedance.android.livesdk.init.GeckoInitTask;
import com.bytedance.android.livesdk.init.I18nInitTask;
import com.bytedance.android.livesdk.init.IMProxyInitTask;
import com.bytedance.android.livesdk.init.InternalServiceInitTask;
import com.bytedance.android.livesdk.init.LightenInitTask;
import com.bytedance.android.livesdk.init.LynxInitTask;
import com.bytedance.android.livesdk.init.MessageZstdInitTask;
import com.bytedance.android.livesdk.init.ProtoDecoderInjectTask;
import com.bytedance.android.livesdk.init.PushSettingInitTask;
import com.bytedance.android.livesdk.init.TraceFuseInitTask;
import com.bytedance.android.livesdk.init.UnifyMessageInitTask;
import com.bytedance.android.livesdk.init.UplinkInitTask;
import com.bytedance.android.livesdk.liveinit.LiveInitExecutor;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.ug.legacy.bargain.BargainCountdownTaskManager;
import com.bytedance.android.ug.legacy.bargain.BargainServiceImpl;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bmf_mods_lite.downloader.custom.b;
import com.bytedance.classroom.hostapi.foundation.IHostPad;
import com.bytedance.common.jato.boost.RSpaceLiveRatioOpt;
import com.bytedance.common.jato.memory.TlabOpt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPInjectParams;
import com.bytedance.forest.Forest;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.nle.editor_jni.NLEModelDownloaderParams;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostPad;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.experiments.CubeSetting;
import com.bytedance.locallife.live.dsl.GXFastPreviewSource;
import com.bytedance.locallife.live.dsl.GXTemplateInfoSourceDelegate;
import com.bytedance.locallife.live.dsl.GeckoBinarySource;
import com.bytedance.locallife.live.lynx.impl.LiveLifeNativeModule;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.nita.Nita;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.google.common.base.Stopwatch;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.lynx.tasm.LynxEnv;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.PreloadVESoImpl;
import com.ss.android.ugc.aweme.ab.ALogQueueOptAB;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.aigc.mob.AIGCStickerMob;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeManagerABV2;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.comment.api.GifEmojiApi;
import com.ss.android.ugc.aweme.commerce.sdk.ab.TabKitDeeplinkPrefetchAB;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net.ICartNetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.detail.FreeFlowToast.experiment.FreeFlowToastConfig;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneFoldStatusAbnormalExp;
import com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.dux.experiment.DuxAdaptLargeFontExperiment;
import com.ss.android.ugc.aweme.dux.experiment.DuxOptimizeExperiment;
import com.ss.android.ugc.aweme.ecg.EcgServiceApi;
import com.ss.android.ugc.aweme.editor.nle.utils.NLEImageFileSystem;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.experiment.CleanModelByDBAB;
import com.ss.android.ugc.aweme.experiment.CleanModelByDBABConfig;
import com.ss.android.ugc.aweme.experiment.Dex2oatPortraitConfig;
import com.ss.android.ugc.aweme.experiment.DuxRobustnessConfig;
import com.ss.android.ugc.aweme.experiment.DuxRobustnessExperiment;
import com.ss.android.ugc.aweme.experiment.EffectDiskCacheConfig;
import com.ss.android.ugc.aweme.experiment.EffectDiskCacheConfigModel;
import com.ss.android.ugc.aweme.experiment.GCCheckPointOptConfig;
import com.ss.android.ugc.aweme.experiment.GCCheckPointOptExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.HomePageTabBubbleShowJudgeExp;
import com.ss.android.ugc.aweme.experiment.JitOptionsBootFinishExperiment;
import com.ss.android.ugc.aweme.experiment.JitOptionsConfig;
import com.ss.android.ugc.aweme.experiment.JitPassesConfigExperiment;
import com.ss.android.ugc.aweme.experiment.JitPreCompileOptConfig;
import com.ss.android.ugc.aweme.experiment.JitPreCompileOptExperiment;
import com.ss.android.ugc.aweme.experiment.NonMovingExpandConfig;
import com.ss.android.ugc.aweme.experiment.NonMovingExpandExperiment;
import com.ss.android.ugc.aweme.experiment.RegionSpaceLiveRatioOptConfig;
import com.ss.android.ugc.aweme.experiment.RegionSpaceLiveRatioOptimizerExperiment;
import com.ss.android.ugc.aweme.experiment.SoftRefLruOptConfig;
import com.ss.android.ugc.aweme.experiment.SoftRefLruOptExperiment;
import com.ss.android.ugc.aweme.experiment.TlabExpandConfig;
import com.ss.android.ugc.aweme.experiment.TlabExpandConfigItem;
import com.ss.android.ugc.aweme.experiment.TlabExpandExperiment;
import com.ss.android.ugc.aweme.external.InfoServiceImpl;
import com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageTabDotSizeV2Exp;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageTabDotSizeV2ExpProxy;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageTabConfigApiDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieConfigManager;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieConfigManager$notifyLottieConfigUpdate$1;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieScope;
import com.ss.android.ugc.aweme.homepage.tab.preload.IDrawablePreload;
import com.ss.android.ugc.aweme.homepage.touch.utils.ABMessageReachBadgeVerifyProcessReuse;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorSetting;
import com.ss.android.ugc.aweme.im.abtest.ImPickerFeedMoreAbExp;
import com.ss.android.ugc.aweme.im.async.ImTaskMonitorConfigExperiment;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.task.TaskApi;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.sdk.incentivechat.widget.RequestApi;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CustomStickerApi;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CustomStickerNetInterceptor;
import com.ss.android.ugc.aweme.init.runnable.BCMConfigLoader;
import com.ss.android.ugc.aweme.init.runnable.BCMForestLoader;
import com.ss.android.ugc.aweme.init.runnable.ExpressionRunner;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lazydata.LazyDataManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.task.block.collect.CollectorMemoryInfoAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyAppTrimAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyBoostAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyLockTPriAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyMemoryAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyNitaAB;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyTPriorityAB;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.ForestWatcherAB;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.FrescoWatcherAB;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.LargeObjectThresholdAction;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.LeakObjectRemoveAction;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.NitaWatcherAB;
import com.ss.android.ugc.aweme.log.ToolsLogService;
import com.ss.android.ugc.aweme.matrix.MatrixManager;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLChannelBigFontModelExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLClickPreLoadVideoExperiments;
import com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig;
import com.ss.android.ugc.aweme.playlet.setting.PlayletChooseEpisodePreloadExp;
import com.ss.android.ugc.aweme.plugin.experiment.PluginPreDownloadBeforeHostOptV2;
import com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollConfig;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.aweme.property.AICreationLoraUploadShortLength;
import com.ss.android.ugc.aweme.property.IndependentCameraRecordSnapBoost;
import com.ss.android.ugc.aweme.property.PresetEffectDomainConfig;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfigModel;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebShowTitleBarTimingAB;
import com.ss.android.ugc.aweme.serviceimpl.AudioModelServiceFactory;
import com.ss.android.ugc.aweme.services.DuetAndDuetSingServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService;
import com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod;
import com.ss.android.ugc.aweme.services.external.watermark.IAvWaterMarkService;
import com.ss.android.ugc.aweme.services.localtest.ILocalTestService;
import com.ss.android.ugc.aweme.setting.CKResourceDownloaderFastMode;
import com.ss.android.ugc.aweme.setting.CKResourceDownloaderFastModeConfig;
import com.ss.android.ugc.aweme.setting.CKResourceHookRequirements;
import com.ss.android.ugc.aweme.setting.CKResourceHookRequirementsABConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.monitor.downgrade.CreativeMonitorDowngradeConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.downgrade.CreativeMonitorSampleModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.downgrade.SampleMobs;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.performance.monitor.AVPerfBaseMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.reporter.AVPerfReporter;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorPermissionCheckApi;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.performance.CameraPreloadTask;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusServiceImpl;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusServiceImplV2;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListKeva;
import com.ss.android.ugc.aweme.tools.cutsamemv.utils.TemplateInfoTestActivity;
import com.ss.android.ugc.aweme.tools.draft.security.api.XBizAPIs;
import com.ss.android.ugc.aweme.tools.draft.security.base.EventsUploader;
import com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBService;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DAVTTNetClientImpl;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.CameraPositionPageJumper;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl$settingConfig$2$12;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl$settingConfig$2$14;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl$settingConfig$2$3;
import com.ss.android.ugc.aweme.tools.mvtemplate.net.AfrApi;
import com.ss.android.ugc.aweme.tools.mvtemplate.net.AfrIntercept;
import com.ss.android.ugc.aweme.topic.ab.SearchTopicChain;
import com.ss.android.ugc.aweme.topic.ab.SearchTopicChainOpt2;
import com.ss.android.ugc.aweme.topic.network.api.TopicApi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.gamora.editor.cutsame.scene.SmartVideoTestActivity;
import com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper;
import com.ss.android.ugc.gamora.editor.sticker.read.streamtts.TTSStreamManager;
import com.ss.android.ugc.gamora.editor.sticker.read.streamtts.TTSStreamService;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.launcher.Cukaie;
import com.ss.android.ugc.tools.monitor.MonitorServiceName;
import com.ss.android.ugc.tools.service.ICreativexLibRuntimeInitConfigService;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.android.vesdk.VESDK;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.ckresource.cache.CKCacheMemoryManager;
import com.ss.ugc.android.ckresource.database.DBManagerFactory;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import com.ss.ugc.effectplatform.listener.CallbackManager;
import com.ss.ugc.effectplatform.util.EffectPlatformAES;
import com.xiaomi.camera.sdk.BuildConfig;
import dmt.av.video.editorfactory.service.INLECreativeExpProviderService;
import dmt.av.video.superentrance.SuperEntranceServiceImpl;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class AFLambdaS348S0000000_50 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(725);
    public final int $t;

    public static AFLambdaS348S0000000_50 get$arr$(int i) {
        AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = (AFLambdaS348S0000000_50) arr$.get(i);
        if (aFLambdaS348S0000000_50 != null) {
            return aFLambdaS348S0000000_50;
        }
        arr$.compareAndSet(i, null, new AFLambdaS348S0000000_50(i));
        return (AFLambdaS348S0000000_50) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "fetchBcmConfig";
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pre_btm is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "Get top page occur error!!!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "version: v2, BtmManualLifecycleCallbackV2";
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "loadBcmConfig from default";
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pageBtm is null or empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "fe back for nothing";
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "can't find HybridContainer by view";
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pageBtm is null or empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "can't find HybridContainer by view";
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "tryLoadEventConfig";
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "page is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "createBtmBeforeEnterPage: pre_btm is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "fetchBcmConfig parse success";
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pre_btm is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pageBtmQueue is empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "btmQueue is null or empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "not find valid buffer";
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "btmQueue is null or empty, case 1";
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "btmQueue is null or empty, case 2";
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pageNum=0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "random";
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "random";
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "start";
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "top";
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "first resume";
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "page is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "page is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "page is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "page is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "page is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "reuse=true";
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "page is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "instance is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "instance is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "repeat pageInfoStack";
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "not first show";
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "btm is empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "current, create PageInfo";
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "btm_enter_page has send";
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "init BcmRuleStore";
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "wait start node confirm target page!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pausedInfo has sent ";
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "case1";
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "case2";
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "case3";
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "init Error! No GeckoDepend!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "SchemaUtils build start";
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "SchemaUtils build finished";
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "SchemaUtils init failed\nschemaSettingDepend is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "SchemaUtils init start";
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "SchemaUtils try pull setting times run out";
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "SchemaUtils init failed\npull setting failed";
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "Get top page";
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "Get top page occur error!!!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "Not open first btm page!!!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "Get pause info!!!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "start node disable";
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "start node is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "start node disable";
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "createLynxInjectRawData activity is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "start node is confirmed";
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "next page is confirmed";
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "target page is confirmed";
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "page is not activity";
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "start node disable";
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "start node disable";
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "sharePreference is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "start node disable";
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "startNodeInfo is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "start node disable";
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "BST Disable!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "virtual node change pre";
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "is first page resume";
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "create token hot start";
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "get token by pre node";
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "Get top page";
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "Get top page occur error!!!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "onBindView";
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "execute success, do failed next";
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "execute success, do success next";
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "onClick";
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "Error! No bcm key!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "onEnterShelter";
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "onHide";
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "onUnboundPipeline";
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "onUnboundView";
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "data release";
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "bind view, find target node creator, reuse it!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "cancel last pipeline search";
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "bind view, find target node creator, reuse it!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "cancel last pipeline search";
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "application is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new InterfaceC2137908Ja() { // from class: X.1G0v
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                String aid;
                boolean z;
                ProfilePreloadHelper profilePreloadHelper = ProfilePreloadHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAwemeChange(): aid=");
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                StringBuilderCache.release(sb);
                Aweme aweme2 = ProfilePreloadHelper.LJI;
                if (aweme2 == null || !Intrinsics.areEqual(aweme2, aweme)) {
                    if (ProfilePreloadHelper.LIZLLL == null) {
                        int i = ProfilePreloadHelper.LJIIJ + 1;
                        ProfilePreloadHelper.LJIIJ = i;
                        if (i <= C1975507hm.LIZ.LJII()) {
                            z = true;
                        } else {
                            z = false;
                            if (ProfilePreloadHelper.LIZLLL == null) {
                                ProfilePreloadHelper.LJFF();
                            }
                        }
                    } else {
                        z = false;
                    }
                    Aweme aweme3 = ProfilePreloadHelper.LJI;
                    if (aweme3 != null) {
                        SmartProfilePreloadService.Companion.getClass();
                        C199871132c.LIZ.notifyProfilePanelInfo(aweme3);
                    }
                    Aweme aweme4 = ProfilePreloadHelper.LJI;
                    synchronized (C2329631G0w.class) {
                        if (aweme4 != null) {
                            C1G11 c1g11 = C2329631G0w.LIZ;
                            if (c1g11 != null) {
                                if (c1g11.LIZLLL) {
                                    String strLJJIJIL = C16EO.LJJIJIL(aweme4);
                                    String strLJJIJIIJI = C16EO.LJJIJIIJI(aweme4);
                                    if (TextUtils.equals(c1g11.LIZIZ, strLJJIJIL) && TextUtils.equals(c1g11.LIZJ, strLJJIJIIJI)) {
                                        C2329631G0w.LIZIZ(3, c1g11.LIZ);
                                    }
                                }
                                C2329631G0w.LIZ = null;
                            }
                        }
                    }
                    ProfilePreloadHelper.LJ = true;
                    ProfilePreloadHelper.LJFF = true;
                    ProfilePreloadHelper.LJI = null;
                    ProfilePreloadHelper.LJIIIZ = null;
                    if (ProfilePreloadHelper.LJII != null) {
                        QmiHandler.removeCallbacksAndMessages2(ProfilePreloadHelper.LJIIIIZZ, null);
                        ProfilePreloadHelper.LJII = null;
                    }
                    Disposable disposable = ProfilePreloadHelper.LJIIZILJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    ProfilePreloadHelper.LJIIZILJ = null;
                    ProfilePreloadHelper profilePreloadHelper2 = ProfilePreloadHelper.LIZ;
                    ProfilePreloadHelper.LIZJ().LIZJ(ProfilePreloadHelper.LIZIZ);
                    ProfilePreloadHelper.LJI = aweme;
                    if (z) {
                        ProfilePreloadHelper.LJFF = false;
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "PipelineSearchTask is cancel,can not do search again!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Runnable() { // from class: X.1G10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Aweme aweme = ProfilePreloadHelper.LJI;
                if (aweme != null && Intrinsics.areEqual(aweme, ProfilePreloadHelper.LJII)) {
                    ProfilePreloadHelper.LJIIJJI(-1, aweme);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Comparator() { // from class: X.1FK7
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                float fFloatValue;
                C1FK1 c1fk1 = (C1FK1) obj2;
                Float fLJIIZILJ = ((C1FK1) obj).LJIIZILJ();
                float fFloatValue2 = 0.0f;
                if (fLJIIZILJ != null) {
                    fFloatValue = fLJIIZILJ.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                Float fLJIIZILJ2 = c1fk1.LJIIZILJ();
                if (fLJIIZILJ2 != null) {
                    fFloatValue2 = fLJIIZILJ2.floatValue();
                }
                if (fFloatValue <= fFloatValue2) {
                    return -1;
                }
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "findPipelineByView ERROR can't find activity of view";
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new IAvExternalJsBridgeService() { // from class: X.1FZt
            @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService
            public final boolean checkActivityIsActive(Activity activity) {
                if (activity instanceof AbsActivityAdaptationActivity) {
                    return ((AbsActivityAdaptationActivity) activity).b;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService
            public final IToolExternalOpenMethod getRecordOpenMethod(WeakReference<Context> contextRef) {
                Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                return new C1347300l3V(contextRef);
            }

            @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService
            public final void openCameraPositionDetail(Context context, String enterFrom, String fromEntrance, String shootPositionId, String groupId, String fromAuthorId) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
                Intrinsics.checkNotNullParameter(shootPositionId, "shootPositionId");
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(fromAuthorId, "fromAuthorId");
                CameraPositionPageJumper.LIZ(context, new C2313231FZu(enterFrom, fromEntrance, shootPositionId, groupId, fromAuthorId));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "application is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "application is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "createMainPipeline activity is finishing";
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "createMainPipeline activity main pipeline exist";
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "createMainPipeline decorView invalidate";
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pipeline grow up,switch host";
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "activity is null,can't create pipeline!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "mix_sort";
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pipeline grow up-----";
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "main pipeline exist,no need create sub pipeline";
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "findPipelineByView ERROR can't find activity of view";
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "findPipelineByView view is remove of the view tree";
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "findPipelineByView view has not pipeline id";
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "mix_sort";
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pipeline merge start";
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "merge pipeline:";
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "pipeline merge end";
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return XBizDBService.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "monitorWindowOfPipeline window is already focus!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "monitorWindowOfPipeline current window is not focus!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "monitorWindowOfPipeline viewTreeObserver is dead!";
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "application is null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "PipelineSeed is killed,not need water";
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "---watering---";
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "BtmSDK init parameter error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "BtmSDK init parameter error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "BtmSDK init parameter error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "BtmSDK init parameter error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "BtmSDK init parameter error";
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "BtmItem.btm must not empty";
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return "BtmItem.withView/withBtmPage/withPageFinder must be called";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS348S0000000_50(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new MD5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDebugTool.INSTANCE.createService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedHashMap<String, BtmPageInfo>() { // from class: com.bytedance.android.btm.impl.page.BtmPageRecorder$btmIdPageRelatedInfoMap$2$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, BtmPageInfo>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<BtmPageInfo> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(BtmPageInfo btmPageInfo) {
                return super.containsValue((Object) btmPageInfo);
            }

            public /* bridge */ BtmPageInfo get(String str) {
                return (BtmPageInfo) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof String) {
                    return containsKey((String) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof BtmPageInfo) {
                    return containsValue((BtmPageInfo) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            public /* bridge */ BtmPageInfo remove(String str) {
                return (BtmPageInfo) super.remove((Object) str);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, BtmPageInfo> entry) {
                int size = size();
                BtmSetting btmSetting = BtmSetting.LIZLLL;
                if (size >= btmSetting.LIZIZ().LIZLLL().LIZLLL()) {
                    String str = BtmPageRecorder.LIZ;
                    if (!BtmPageRecorder.LJFF) {
                        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1038, String.valueOf(btmSetting.LIZIZ().LIZLLL().LIZLLL()), null, null, false, 28, null);
                        BtmPageRecorder.LJFF = true;
                    }
                    return true;
                }
                return false;
            }

            public /* bridge */ BtmPageInfo getOrDefault(String str, BtmPageInfo btmPageInfo) {
                return (BtmPageInfo) super.getOrDefault((Object) str, (String) btmPageInfo);
            }

            public /* bridge */ boolean remove(String str, BtmPageInfo btmPageInfo) {
                return super.remove((Object) str, (Object) btmPageInfo);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return getOrDefault((String) obj, (BtmPageInfo) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof BtmPageInfo)) {
                    return remove((String) obj, (BtmPageInfo) obj2);
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedHashMap<String, BtmPageInfo>() { // from class: com.bytedance.android.btm.impl.page.BtmPageRecorder$eventBtmIdPageRelatedInfoMap$2$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, BtmPageInfo>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<BtmPageInfo> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(BtmPageInfo btmPageInfo) {
                return super.containsValue((Object) btmPageInfo);
            }

            public /* bridge */ BtmPageInfo get(String str) {
                return (BtmPageInfo) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof String) {
                    return containsKey((String) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof BtmPageInfo) {
                    return containsValue((BtmPageInfo) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            public /* bridge */ BtmPageInfo remove(String str) {
                return (BtmPageInfo) super.remove((Object) str);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, BtmPageInfo> entry) {
                int size = size();
                BtmSetting btmSetting = BtmSetting.LIZLLL;
                if (size >= btmSetting.LIZIZ().LIZLLL().LJIIJJI()) {
                    String str = BtmPageRecorder.LIZ;
                    if (!BtmPageRecorder.LJII) {
                        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1039, String.valueOf(btmSetting.LIZIZ().LIZLLL().LJIIJJI()), null, null, false, 28, null);
                        BtmPageRecorder.LJII = true;
                    }
                    return true;
                }
                return false;
            }

            public /* bridge */ BtmPageInfo getOrDefault(String str, BtmPageInfo btmPageInfo) {
                return (BtmPageInfo) super.getOrDefault((Object) str, (String) btmPageInfo);
            }

            public /* bridge */ boolean remove(String str, BtmPageInfo btmPageInfo) {
                return super.remove((Object) str, (Object) btmPageInfo);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return getOrDefault((String) obj, (BtmPageInfo) obj2);
                }
                return obj2;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof BtmPageInfo)) {
                    return remove((String) obj, (BtmPageInfo) obj2);
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2302581Exp(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new OnSettingUpdateCallback() { // from class: X.1F0O
            @Override // com.bytedance.android.btm.api.depend.OnSettingUpdateCallback
            public final void callback() {
                Object obj = SchemaUtils.LIZ;
                SchemaUtils.LIZJ = 20;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new ReentrantLock();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LivePopupWindowManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return PublishSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new com.bytedance.android.livesdk.popup.manager.LivePopupWindowManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedBlockingDeque();
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
        BargainCountdownTaskManager.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new BargainServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new b();
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new CallbackManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2317771FhE(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new HunterBindParams();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new HunterCreateViewParams();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new HunterLoadParams();
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new HunterProcessParams();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new ClassroomHostPad();
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new GXFastPreviewSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new GXTemplateInfoSourceDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new GeckoBinarySource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new GXTemplateInfoSourceDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return HostServiceUtilsKt.LJJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return HostServiceUtilsKt.LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return HostServiceUtilsKt.LJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return HostServiceUtilsKt.LJJIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return HostServiceUtilsKt.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return HostServiceUtilsKt.LJJIIZI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return HostServiceUtilsKt.LJJIJIIJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2321051FmW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2300141Ett();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new PreloadVESoImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Keva.getRepo("activity_topic_tab");
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return DataUtil.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2326981Fw5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Keva.getRepo("mall_message_local_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new NLEImageFileSystem();
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new InterfaceC1121400fB9() { // from class: X.1G0u
            @Override // X.InterfaceC1121400fB9
            public final void po(IAwemeCollectEventDispatcher.CollectEventReason collectEventReason, Aweme aweme, boolean z) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (z) {
                    ProfilePreloadHelper.LJIIIZ(4, aweme);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return ProfileServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("free_member_manager", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new InterfaceC561550LtW() { // from class: X.1FEA
            @Override // X.InterfaceC561550LtW
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC561550LtW
            public final void LIZJ() {
            }

            @Override // X.InterfaceC561550LtW
            public final String LIZLLL() {
                return "tab_lottie";
            }

            @Override // X.InterfaceC561550LtW
            public final void LIZ(InterfaceC807002yn interfaceC807002yn) {
                C807102yo c807102yo;
                if ((interfaceC807002yn instanceof C807102yo) && (c807102yo = (C807102yo) interfaceC807002yn) != null) {
                    C807102yo c807102yo2 = HomeTabLottieConfigManager.LIZ;
                    HomeTabLottieConfigManager.LIZ = c807102yo;
                    TabLottieScope.LIZ("notifyLottieConfigUpdate");
                    BuildersKt__Builders_commonKt.launch$default((CoroutineScope) TabLottieScope.LIZ.getValue(), null, null, new HomeTabLottieConfigManager$notifyLottieConfigUpdate$1(null), 3, null);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return HomePageTabConfigApiDefaultImpl.LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return HomePageTabConfigApiDefaultImpl.LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("lazy_data_manager_first", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("lazy_data_manager_second", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new com.ss.android.ugc.aweme.live.dsl.GXFastPreviewSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2320741Fm1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new com.ss.android.ugc.aweme.live.dsl.GeckoBinarySource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2320741Fm1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2321041FmV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new InterfaceC1901250zSy() { // from class: X.1FSI
            @Override // X.InterfaceC1901250zSy
            public final void onProgress(long j) {
            }

            @Override // X.InterfaceC1901250zSy
            public final void onStart() {
            }

            @Override // X.InterfaceC1901250zSy
            public final void onSuccess(String url, String fullFilePath) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(fullFilePath, "fullFilePath");
                C1FSJ c1fsjLIZ = MatrixManager.LIZ();
                String name = MatrixManager.LJ;
                c1fsjLIZ.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                c1fsjLIZ.LIZ.storeString("matrix_so", name);
                C1FSJ c1fsjLIZ2 = MatrixManager.LIZ();
                String md5 = MatrixManager.LIZLLL;
                c1fsjLIZ2.getClass();
                Intrinsics.checkNotNullParameter(md5, "md5");
                c1fsjLIZ2.LIZ.storeString("matrix_md5", md5);
                C1FSJ c1fsjLIZ3 = MatrixManager.LIZ();
                c1fsjLIZ3.LIZ.storeInt("last_matrix_mode", ABManager.getInstance().getIntValue(true, "matrix_inject_mode", 31744, 0));
            }

            @Override // X.InterfaceC1901250zSy
            public final void LIZ(Exception exc, Integer num, String str) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download error: ");
                sb.append(num);
                sb.append(' ');
                sb.append(str);
                sb.append(" cost ");
                sb.append(System.currentTimeMillis() - MatrixManager.LJFF);
                sb.append("ms in");
                sb.append(ThreadMethodProxy.currentThread());
                C1G59.LIZLLL(c530450KkS, "MatrixManager", StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C1FSJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new MediaQueryBusinessManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return EventJsonBuilder.newBuilder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return AVInitializerImpl.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new InfoServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new ILocalTestService() { // from class: X.1FZo
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new SpecialPlusServiceImplV2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new IAvWaterMarkService() { // from class: X.1FZd
            @Override // com.ss.android.ugc.aweme.services.external.watermark.IAvWaterMarkService
            public final void initWaterMark() {
                if (C2313121FZj.c == null) {
                    synchronized (C2313121FZj.class) {
                        if (C2313121FZj.c == null) {
                            C2313121FZj.c = new C2313121FZj();
                        }
                    }
                }
                C2313121FZj c2313121FZj = C2313121FZj.c;
                c2313121FZj.getClass();
                if (!((Boolean) C2313111FZi.LIZ.LIZIZ.getValue()).booleanValue()) {
                    FileUtils.LJIIIZ(C2313121FZj.d);
                    return;
                }
                String strLIZ = c2313121FZj.LIZ();
                if (!TextUtils.isEmpty(strLIZ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C2313121FZj.d);
                    sb.append(C2313121FZj.LIZIZ(strLIZ, false));
                    File file = new File(StringBuilderCache.release(sb));
                    if (file.exists() && file.isDirectory() && file.listFiles().length > 0) {
                        c2313121FZj.a = file.getPath();
                        return;
                    }
                }
                if (c2313121FZj.b) {
                    return;
                }
                c2313121FZj.b = true;
                c2313121FZj.a = "";
                String str = C2313121FZj.d;
                FileUtils.LJIIIZ(str);
                FileUtils.LIZJ(str, false);
                String strLIZ2 = c2313121FZj.LIZ();
                if (TextUtils.isEmpty(strLIZ2)) {
                    return;
                }
                DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
                AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(strLIZ2);
                absDownloadTaskWith.name(C2313121FZj.LIZIZ(strLIZ2, true));
                absDownloadTaskWith.savePath(str);
                absDownloadTaskWith.monitorScene("legacy_watermark");
                absDownloadTaskWith.retryCount(downloadServiceManager.getRetryExpCount());
                absDownloadTaskWith.subThreadListener(c2313121FZj);
                absDownloadTaskWith.download();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Keva.getRepo("pad_topic_tab");
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Keva.getRepo("plugin_trace_appkill_file");
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new ActivityStack.OnAppBackGroundListener() { // from class: X.1Fb8
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                CameraPreloadTask.LIZ(false, 0, true, false, false);
                if (IndependentCameraRecordSnapBoost.LIZLLL) {
                    C2314001Fb9.LIZIZ(false, 0, false, true, false);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new AudioModelServiceFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new DuetAndDuetSingServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new AIGCStickerMob();
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new AVPerfBaseMonitor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new AVPerfReporter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2311171FRw(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new AtomicInteger(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Stopwatch.createUnstarted(C1G9M.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Stopwatch.createUnstarted(C1G9M.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        GlobalPopupManager.LJIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Keva.getRepo("MultiResources");
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new SpecialPlusServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new FlashMobRecListKeva();
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2306511F9y();
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2307291FCy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2307291FCy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2307291FCy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2307291FCy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C1920900zyf();
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new DAVTTNetClientImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C19785612Mp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedBlockingQueue(1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new UtilsKt$nickUUidPairs$2$1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C19785612Mp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getALogDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C1920900zyf();
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C19785612Mp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2318831Fiw();
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new com.ss.android.ugc.gamora.editor.effectsticker.davinci.DAVTTNetClientImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new NLECloudCompilerHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new TTSStreamService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new TTSStreamManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Object() { // from class: X.1F99
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new Object() { // from class: X.1F9A
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getAppLaunchDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new CKCacheMemoryManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C2316141Feb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C2315641Fdn.LIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C2315641Fdn.LIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C19785612Mp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new SuperEntranceServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getClientDataTrackerConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getColdStartBPage();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getDeviceId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new ReentrantLock();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getExecutorDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getLocalTestSettingDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getLogDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getMonitorDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getSettingDepend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getShareNodeCD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getUpdateVersionCode();
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getUploadALog();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmDefaultConfigProvider.INSTANCE.getVersionName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmSDK.INSTANCE.createService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (IBtmDefaultConfig) ServiceManager.get().getService(IBtmDefaultConfig.class, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        EventParamConfigSetting.LIZJ.getClass();
        return EventParamConfigSetting.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedBlockingDeque(50000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (IBtmConfigFromBcm) ServiceManager.get().getService(IBtmConfigFromBcm.class, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (IBtmConfigFromEcom) ServiceManager.get().getService(IBtmConfigFromEcom.class, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(BtmDefaultConfigProvider.INSTANCE.isLazyOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        BtmThreadExecutor.DefaultImpls.submitCPUTask$default(C2304101F0r.LJ, new Runnable() { // from class: X.1Eyd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String setting;
                ConcurrentHashMap<String, Pair<Keva, Keva>> concurrentHashMap = LazyDataManager.LIZ;
                ISettingDepend settingDepend = BtmHostDependManager.INSTANCE.getSettingDepend();
                if (settingDepend != null) {
                    setting = settingDepend.getSetting();
                } else {
                    setting = null;
                }
                LazyDataManager.LJII(C2303341Ez3.class, "btm_sdk_config", setting);
            }
        }, false, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (IAddressApi) ECNetworkService.INSTANCE.create("https://ecomuser.snssdk.com", IAddressApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (IEcomDefaultConfig) ServiceManager.get().getService(IEcomDefaultConfig.class, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (IHostPad) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostPad.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        String cubeBid = CubeSettings.LIZIZ().getCubeBid();
        if (cubeBid == null) {
            return "bid_poi";
        }
        return cubeBid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        LynxEnv lynxEnvInst = LynxEnv.inst();
        if (lynxEnvInst != null) {
            lynxEnvInst.registerModule("LiveLifeNativeModule", LiveLifeNativeModule.class);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return ((InterfaceC1533830puM) LiveLifeSaaSUtil.LJIIIZ.getValue()).LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        int i = ALogQueueOptAB.LIZ;
        boolean z = true;
        if ((ALogQueueOptAB.LIZ & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new C1020920cZ5(new Bundle(), new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return ((C1FK6) HomePageTabDotSizeV2Exp.LIZ.getValue()).LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (IDrawablePreload) ServiceManager.get().getService(IDrawablePreload.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (IBstConfigProvider) ServiceManager.get().getService(IBstConfigProvider.class, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        BtmSetting.LIZLLL.getClass();
        return BtmSetting.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (ToolsLogService) ServiceManagerExt.getOrNull(ToolsLogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return AVServiceProxyImpl.createIFoundationAVServiceProxybyMonsterPlugin(false).getAccountService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return AVServiceProxyImpl.createIFoundationAVServiceProxybyMonsterPlugin(false).getAccountService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return ABManager.getInstance().getStringValue(true, "tool_preset_init_effect_domain", 31744, "https://effect.snssdk.com");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (IBcmDefaultConfig) ServiceManager.get().getService(IBcmDefaultConfig.class, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (XBizAPIs) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), XBizAPIs.class, 1320, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        EventsUploader.LIZ.LIZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return new DBManagerFactory(applicationLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return AVServiceProxyImpl.createIFoundationAVServiceProxybyMonsterPlugin(false).getAccountService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return new DBManagerFactory(applicationLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Integer.valueOf(BtmDefaultConfigProvider.INSTANCE.getAppId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (C1FCY) Cukaie.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (C2313281FZz) Cukaie.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (C1FCW) Cukaie.LIZLLL.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (C1FCY) Cukaie.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (C2313281FZz) Cukaie.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(BtmDefaultConfigProvider.INSTANCE.getDebug());
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(BtmDefaultConfigProvider.INSTANCE.getEnableBtmPageAnnotation());
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(BtmDefaultConfigProvider.INSTANCE.getEnableDebugCrash());
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(BtmDefaultConfigProvider.INSTANCE.getHasLancet());
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmSDK.INSTANCE.getService().getALogWriter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return BtmSDK.INSTANCE.getService().getLogWriter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        btmSetting.getClass();
        return GsonProtectorUtils.toJson(BtmSetting.LIZ(), btmSetting.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 != null) {
            return new C2304051F0m(app2, "btm_chain_cache");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        StringBuilder sb = new StringBuilder("loadBcmConfig from cache, success=");
        BcmConfig.LIZ();
        sb.append(!BcmConfig.LIZ.LIZJ().isEmpty());
        return sb.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new LinkedBlockingDeque(BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 != null) {
            return new C2304051F0m(app2, "btm_process_resume_cache");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 != null) {
            return new C2304051F0m(app2, "union_chain_cache");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 != null) {
            return new C2304051F0m(app2, "btm_page_show");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIIJJI() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        BcmHostDependManager bcmHostDependManager = BcmHostDependManager.LJ;
        bcmHostDependManager.getClass();
        InterfaceC720602kr interfaceC720602kr = (InterfaceC720602kr) BcmHostDependManager.LIZLLL.getValue(bcmHostDependManager, BcmHostDependManager.LIZ[2]);
        if (interfaceC720602kr == null) {
            return InterfaceC720602kr.LIZ;
        }
        return interfaceC720602kr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBcmDefaultConfig iBcmDefaultConfig;
        BCMForestLoader bCMForestLoaderLIZJ;
        if (BcmDefaultConfigProvider.LIZ() && (iBcmDefaultConfig = (IBcmDefaultConfig) BcmDefaultConfigProvider.LIZ.getValue()) != null && (bCMForestLoaderLIZJ = iBcmDefaultConfig.LIZJ()) != null) {
            return bCMForestLoaderLIZJ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) throws JSONException {
        String strSave;
        JSONObject jSONObject = new JSONObject();
        StartNodeInfo startNodeInfo = StartNodeManager.LIZ;
        StartNodeInfo startNodeInfo2 = StartNodeManager.LIZ;
        if (startNodeInfo2 == null || (strSave = startNodeInfo2.save()) == null) {
            strSave = "";
        }
        jSONObject.putOpt("star_node_info", strSave);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 != null) {
            return new C2304051F0m(app2, "start_node_cache");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            return iEShoppingHostService.mallDeliveryMonitor();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IEcomDefaultConfig iEcomDefaultConfig;
        C2303761Ezj c2303761EzjLIZ;
        if (EcomDefaultConfigProvider.LIZ() && (iEcomDefaultConfig = (IEcomDefaultConfig) EcomDefaultConfigProvider.LIZ.getValue()) != null && (c2303761EzjLIZ = iEcomDefaultConfig.LIZ()) != null) {
            return c2303761EzjLIZ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IEcomDefaultConfig iEcomDefaultConfig;
        C418801dH settingDepend;
        if (EcomDefaultConfigProvider.LIZ() && (iEcomDefaultConfig = (IEcomDefaultConfig) EcomDefaultConfigProvider.LIZ.getValue()) != null && (settingDepend = iEcomDefaultConfig.getSettingDepend()) != null) {
            return settingDepend;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 != null) {
            return new C2304051F0m(app2, "virtual_node_setting");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C2316801Fff c2316801Fff = new C2316801Fff();
        c2316801Fff.LIZIZ = 5;
        c2316801Fff.LIZ = new AsyncExecutor();
        return c2316801Fff.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        CubeSetting cubeSetting;
        if (C1533980pub.LIZ != null) {
            C1533980pub.LIZLLL().getSettingsService();
            C2301871Ewg c2301871Ewg = C2301871Ewg.LIZ;
            if (c2301871Ewg != null && (cubeSetting = (CubeSetting) c2301871Ewg.LIZ(CubeSetting.class)) != null) {
                return cubeSetting;
            }
        }
        return new CubeSetting();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
        boolean z = true;
        if (c2343681GhvLJFF != null && c2343681GhvLJFF.LJJJJ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.larus.bussiness.markdown.latex.LatexPluginImpl").newInstance();
            if (objNewInstance instanceof InterfaceC2299871EtS) {
                return (InterfaceC2299871EtS) objNewInstance;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z;
        int i = ALogQueueOptAB.LIZ;
        if ((ALogQueueOptAB.LIZ & 4) == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z;
        int i = ALogQueueOptAB.LIZ;
        if ((ALogQueueOptAB.LIZ & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z;
        int i = ALogQueueOptAB.LIZ;
        if ((ALogQueueOptAB.LIZ & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C15C6 c15c6 = AwemeManagerABV2.LIZ;
        C15C6 c15c62 = (C15C6) aBManager.getValueSafely(true, "aweme_manager_cache_opt_v2", 31744, C15C6.class, c15c6);
        if (c15c62 == null) {
            C15C6 c15c63 = AwemeManagerABV2.LIZ;
            return c15c6;
        }
        return c15c62;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        GifEmojiApi.Companion companion = GifEmojiApi.Companion.LIZ;
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(GifEmojiApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (GifEmojiApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        JsonObject jsonObject = (JsonObject) ABManager.getInstance().getValueSafely(true, "tabkit_deeplink_prefetch_config", 31744, JsonObject.class, TabKitDeeplinkPrefetchAB.LIZ);
        if (jsonObject == null) {
            return new JsonObject();
        }
        return jsonObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (ICartNetAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ec.snssdk.com").build().create(ICartNetAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBcmDefaultConfig iBcmDefaultConfig;
        BCMConfigLoader bCMConfigLoaderLIZIZ;
        if (BcmDefaultConfigProvider.LIZ() && (iBcmDefaultConfig = (IBcmDefaultConfig) BcmDefaultConfigProvider.LIZ.getValue()) != null && (bCMConfigLoaderLIZIZ = iBcmDefaultConfig.LIZIZ()) != null) {
            return bCMConfigLoaderLIZIZ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C185E.LIZIZ(8, "expectedKeys");
        C1G6P c1g6p = new C1G6P();
        C185E.LIZIZ(2, "expectedValuesPerKey");
        return new C1G6O(c1g6p).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_fold_status_abnormal_exp", 31744, 1);
        Lazy lazy = SearchTopOneFoldStatusAbnormalExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2005007mX c2005007mX = DuxAdaptLargeFontExperiment.LIZIZ;
        C2005007mX c2005007mX2 = (C2005007mX) aBManager.getValueSafely(true, "dux_adapt_large_font_mode", 31744, C2005007mX.class, c2005007mX);
        if (c2005007mX2 != null) {
            return c2005007mX2;
        }
        return c2005007mX;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2004907mW c2004907mW = DuxOptimizeExperiment.LIZIZ;
        C2004907mW c2004907mW2 = (C2004907mW) aBManager.getValueSafely(true, "dux_component_optimize", 31744, C2004907mW.class, c2004907mW);
        if (c2004907mW2 != null) {
            return c2004907mW2;
        }
        return c2004907mW;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = true;
        return (EcgServiceApi) CreativeNetworkFactory.LIZ("https://sr9lhodn.fn.bytedance.net/", EcgServiceApi.class, 2103, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C185E.LIZIZ(8, "expectedKeys");
        C1G6P c1g6p = new C1G6P();
        C185E.LIZIZ(2, "expectedValuesPerKey");
        return new C1G6O(c1g6p).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        CleanModelByDBABConfig cleanModelByDBABConfig = CleanModelByDBAB.LIZ;
        CleanModelByDBABConfig cleanModelByDBABConfig2 = (CleanModelByDBABConfig) aBManager.getValueSafely(true, "clean_model_by_db", 31744, CleanModelByDBABConfig.class, cleanModelByDBABConfig);
        if (cleanModelByDBABConfig2 == null) {
            CleanModelByDBABConfig cleanModelByDBABConfig3 = CleanModelByDBAB.LIZ;
            return cleanModelByDBABConfig;
        }
        return cleanModelByDBABConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        String str = (String) ArraysKt___ArraysKt.getOrNull((Object[]) Dex2oatPortraitConfig.LIZIZ.getValue(), 0);
        if (str == null) {
            str = "client.dex2oat_portrait_static";
        }
        return Keva.getRepo(str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        DuxRobustnessConfig duxRobustnessConfig = DuxRobustnessExperiment.LIZ;
        DuxRobustnessConfig duxRobustnessConfig2 = (DuxRobustnessConfig) aBManager.getValueSafely(true, "dux_rubostness", 31744, DuxRobustnessConfig.class, duxRobustnessConfig);
        if (duxRobustnessConfig2 != null) {
            return duxRobustnessConfig2;
        }
        return duxRobustnessConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        EffectDiskCacheConfigModel effectDiskCacheConfigModel = EffectDiskCacheConfig.LIZ;
        EffectDiskCacheConfigModel effectDiskCacheConfigModel2 = (EffectDiskCacheConfigModel) aBManager.getValueSafely(true, "effect_disk_cache_config", 31744, EffectDiskCacheConfigModel.class, effectDiskCacheConfigModel);
        if (effectDiskCacheConfigModel2 == null) {
            EffectDiskCacheConfigModel effectDiskCacheConfigModel3 = EffectDiskCacheConfig.LIZ;
            return effectDiskCacheConfigModel;
        }
        return effectDiskCacheConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = GCCheckPointOptExperiment.LIZ;
        GCCheckPointOptConfig gCCheckPointOptConfig = (GCCheckPointOptConfig) aBManager.getValueSafely(true, "gc_checkpoint_opt_ab", 31744, GCCheckPointOptConfig.class, null);
        if (gCCheckPointOptConfig == null) {
            return null;
        }
        return gCCheckPointOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = HomePageTabBubbleShowJudgeExp.LIZ;
        return (C319690CYi) aBManager.getValueSafely(true, "homepage_tab_bubble_show_judge_exp", 31744, C319690CYi.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = JitOptionsBootFinishExperiment.LIZ;
        JitOptionsConfig jitOptionsConfig = (JitOptionsConfig) aBManager.getValueSafely(true, "bootfinish_jit_options_ab", 31744, JitOptionsConfig.class, null);
        if (jitOptionsConfig == null) {
            return null;
        }
        return jitOptionsConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C1G6U c1g6u = JitPassesConfigExperiment.LIZ;
        C1G6U c1g6u2 = (C1G6U) aBManager.getValueSafely(true, "jit_passes_opt_ab", 31744, C1G6U.class, c1g6u);
        if (c1g6u2 != null) {
            return c1g6u2;
        }
        return c1g6u;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = JitPreCompileOptExperiment.LIZ;
        JitPreCompileOptConfig jitPreCompileOptConfig = (JitPreCompileOptConfig) aBManager.getValueSafely(true, "jit_precompile_opt2_ab", 31744, JitPreCompileOptConfig.class, null);
        if (jitPreCompileOptConfig == null) {
            return null;
        }
        return jitPreCompileOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = NonMovingExpandExperiment.LIZ;
        NonMovingExpandConfig nonMovingExpandConfig = (NonMovingExpandConfig) aBManager.getValueSafely(true, "non_moving_expand_ab", 31744, NonMovingExpandConfig.class, null);
        if (nonMovingExpandConfig == null) {
            return null;
        }
        return nonMovingExpandConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = RegionSpaceLiveRatioOptimizerExperiment.LIZ;
        RegionSpaceLiveRatioOptConfig regionSpaceLiveRatioOptConfig = (RegionSpaceLiveRatioOptConfig) aBManager.getValueSafely(true, "region_space_live_ratio_optimize2_ab", 31744, RegionSpaceLiveRatioOptConfig.class, null);
        if (regionSpaceLiveRatioOptConfig == null) {
            return null;
        }
        return regionSpaceLiveRatioOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SoftRefLruOptExperiment.LIZ;
        SoftRefLruOptConfig softRefLruOptConfig = (SoftRefLruOptConfig) aBManager.getValueSafely(true, "soft_ref_lru_opt_ab", 31744, SoftRefLruOptConfig.class, null);
        if (softRefLruOptConfig == null) {
            return null;
        }
        return softRefLruOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = TlabExpandExperiment.LIZ;
        TlabExpandConfig tlabExpandConfig = (TlabExpandConfig) aBManager.getValueSafely(true, "region_space_tlab_expand_ab2", 31744, TlabExpandConfig.class, null);
        if (tlabExpandConfig == null) {
            return null;
        }
        return tlabExpandConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(((C1FK6) HomePageTabDotSizeV2Exp.LIZ.getValue()).isEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        HomePageTabDotSizeV2ExpProxy homePageTabDotSizeV2ExpProxy = HomePageTabDotSizeV2ExpProxy.LIZ;
        return (C1FK1[]) settingsManager.getValueSafely("homepage_tab_badge_config", C1FK1[].class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bugfix_switch_avatar_in_background", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(Keva.getRepo(C1BXN.LIZIZ.a8()).getBoolean("top_tab_title_overlapping_render", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("home_tab_visibility_auto_recover", 7L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2333321GFb c2333321GFb = ABMessageReachBadgeVerifyProcessReuse.LIZIZ;
        C2333321GFb c2333321GFb2 = (C2333321GFb) aBManager.getValueSafely(true, "ab_message_reach_badge_verify_process_reuse", 31744, C2333321GFb.class, c2333321GFb);
        if (c2333321GFb2 == null) {
            ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
            return c2333321GFb;
        }
        return c2333321GFb2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
        return Boolean.valueOf(ABMessageReachBadgeVerifyProcessReuse.LIZ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
        return Boolean.valueOf(ABMessageReachBadgeVerifyProcessReuse.LIZ().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "im_picker_feed_more_key", 31744, 0);
        Lazy lazy = ImPickerFeedMoreAbExp.LIZ;
        if (intValue == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "im_picker_feed_more_key", 31744, 0);
        Lazy lazy = ImPickerFeedMoreAbExp.LIZ;
        if (intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C965920b8N c965920b8N = ImTaskMonitorConfigExperiment.LIZ;
        C965920b8N c965920b8N2 = (C965920b8N) settingsManager.getValueSafely("im_task_monitor_config", C965920b8N.class, c965920b8N);
        if (c965920b8N2 == null) {
            C965920b8N c965920b8N3 = ImTaskMonitorConfigExperiment.LIZ;
            return c965920b8N;
        }
        return c965920b8N2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (TaskApi) PlatformAbility.LIZIZ.getNetwork().LIZ(TaskApi.class, "https://polaris.zijieapi.com");
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (RequestApi) network.LIZ(RequestApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2330361G3r c2330361G3r = CollectorMemoryInfoAB.LIZ;
        C2330361G3r c2330361G3r2 = (C2330361G3r) aBManager.getValueSafely(true, "block_relief_collect_memory", 31744, C2330361G3r.class, c2330361G3r);
        if (c2330361G3r2 == null) {
            C2330361G3r c2330361G3r3 = CollectorMemoryInfoAB.LIZ;
            return c2330361G3r;
        }
        return c2330361G3r2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2330411G3w c2330411G3w = StrategyAppTrimAB.LIZ;
        C2330411G3w c2330411G3w2 = (C2330411G3w) aBManager.getValueSafely(true, "block_relief_strategy_apptrim", 31744, C2330411G3w.class, c2330411G3w);
        if (c2330411G3w2 == null) {
            C2330411G3w c2330411G3w3 = StrategyAppTrimAB.LIZ;
            return c2330411G3w;
        }
        return c2330411G3w2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2330381G3t c2330381G3t = StrategyBoostAB.LIZ;
        C2330381G3t c2330381G3t2 = (C2330381G3t) aBManager.getValueSafely(true, "block_relief_strategy_boost", 31744, C2330381G3t.class, c2330381G3t);
        if (c2330381G3t2 == null) {
            C2330381G3t c2330381G3t3 = StrategyBoostAB.LIZ;
            return c2330381G3t;
        }
        return c2330381G3t2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2321361Fn1 c2321361Fn1 = StrategyLockTPriAB.LIZ;
        C2321361Fn1 c2321361Fn12 = (C2321361Fn1) aBManager.getValueSafely(true, "block_relief_strategy_lock_tpri", 31744, C2321361Fn1.class, c2321361Fn1);
        if (c2321361Fn12 == null) {
            C2321361Fn1 c2321361Fn13 = StrategyLockTPriAB.LIZ;
            return c2321361Fn1;
        }
        return c2321361Fn12;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2330371G3s c2330371G3s = StrategyMemoryAB.LIZ;
        C2330371G3s c2330371G3s2 = (C2330371G3s) aBManager.getValueSafely(true, "block_relief_strategy_memory", 31744, C2330371G3s.class, c2330371G3s);
        if (c2330371G3s2 == null) {
            C2330371G3s c2330371G3s3 = StrategyMemoryAB.LIZ;
            return c2330371G3s;
        }
        return c2330371G3s2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C1F9D c1f9d = StrategyNitaAB.LIZ;
        C1F9D c1f9d2 = (C1F9D) aBManager.getValueSafely(true, "block_relief_strategy_nita", 31744, C1F9D.class, c1f9d);
        if (c1f9d2 == null) {
            C1F9D c1f9d3 = StrategyNitaAB.LIZ;
            return c1f9d;
        }
        return c1f9d2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2330321G3n c2330321G3n = StrategyTPriorityAB.LIZ;
        C2330321G3n c2330321G3n2 = (C2330321G3n) aBManager.getValueSafely(true, "block_relief_strategy_thread_priority", 31744, C2330321G3n.class, c2330321G3n);
        if (c2330321G3n2 == null) {
            C2330321G3n c2330321G3n3 = StrategyTPriorityAB.LIZ;
            return c2330321G3n;
        }
        return c2330321G3n2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (C2330441G3z) ABManager.getInstance().getValueSafely(true, "gc_watcher_fresco_ab", 31744, C2330441G3z.class, FrescoWatcherAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (C1G41) ABManager.getInstance().getValueSafely(true, "gc_watcher_nita_ab", 31744, C1G41.class, NitaWatcherAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        boolean z = true;
        if (c2343671Ghu != null && c2343671Ghu.LJJJJ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Function1<? super String, String> function1 = C2304421F1x.LIZ().LIZIZ;
        if (function1 != null) {
            return function1;
        }
        throw new AndroidRuntimeException("you must setup settingscallback in BstConfig");
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2301921Ewl c2301921Ewl = MLChannelBigFontModelExp.LIZ;
        C2301921Ewl c2301921Ewl2 = (C2301921Ewl) aBManager.getValueSafely(true, "ml_channel_big_font_config", 31744, C2301921Ewl.class, c2301921Ewl);
        if (c2301921Ewl2 == null) {
            C2301921Ewl c2301921Ewl3 = MLChannelBigFontModelExp.LIZ;
            return c2301921Ewl;
        }
        return c2301921Ewl2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ml_click_preload_video", 31744, 0) != MLClickPreLoadVideoExperiments.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        long jLIZIZ;
        C2304101F0r c2304101F0r = C2304101F0r.LJ;
        RunnableC2304171F0y runnableC2304171F0y = new Runnable() { // from class: X.1F0y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap<String, Pair<Keva, Keva>> concurrentHashMap = LazyDataManager.LIZ;
                LazyDataManager.LJII(C2304411F1w.class, "bst_ab_configs", (String) com.bytedance.android.bst.impl.config.SettingsManager.LIZLLL().invoke("bst_ab_configs"));
            }
        };
        IBstConfigProvider iBstConfigProviderLIZ = ConfigManagerProvider.LIZLLL.LIZ();
        if (iBstConfigProviderLIZ != null) {
            jLIZIZ = iBstConfigProviderLIZ.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        c2304101F0r.submitScheduledTask(runnableC2304171F0y, jLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBcmDefaultConfig iBcmDefaultConfig;
        ExpressionRunner expressionRunnerLIZ;
        if (BcmDefaultConfigProvider.LIZ() && (iBcmDefaultConfig = (IBcmDefaultConfig) BcmDefaultConfigProvider.LIZ.getValue()) != null && (expressionRunnerLIZ = iBcmDefaultConfig.LIZ()) != null) {
            return expressionRunnerLIZ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        long jLIZIZ;
        C2304101F0r c2304101F0r = C2304101F0r.LJ;
        RunnableC2304161F0x runnableC2304161F0x = new Runnable() { // from class: X.1F0x
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap<String, Pair<Keva, Keva>> concurrentHashMap = LazyDataManager.LIZ;
                LazyDataManager.LJII(C1F12.class, "bst_config_inner", (String) com.bytedance.android.bst.impl.config.SettingsManager.LIZLLL().invoke("bst_config_inner"));
            }
        };
        IBstConfigProvider iBstConfigProviderLIZ = ConfigManagerProvider.LIZLLL.LIZ();
        if (iBstConfigProviderLIZ != null) {
            jLIZIZ = iBstConfigProviderLIZ.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        c2304101F0r.submitScheduledTask(runnableC2304161F0x, jLIZIZ * 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        long jLIZIZ;
        C2304101F0r c2304101F0r = C2304101F0r.LJ;
        RunnableC2304151F0w runnableC2304151F0w = new Runnable() { // from class: X.1F0w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap<String, Pair<Keva, Keva>> concurrentHashMap = LazyDataManager.LIZ;
                LazyDataManager.LJII(C2304131F0u.class, "bst_rules", (String) com.bytedance.android.bst.impl.config.SettingsManager.LIZLLL().invoke("bst_rules"));
            }
        };
        IBstConfigProvider iBstConfigProviderLIZ = ConfigManagerProvider.LIZLLL.LIZ();
        if (iBstConfigProviderLIZ != null) {
            jLIZIZ = iBstConfigProviderLIZ.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        c2304101F0r.submitScheduledTask(runnableC2304151F0w, jLIZIZ * 3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "playlet_choose_episode_preload", 31744, 0);
        Lazy lazy = PlayletChooseEpisodePreloadExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "playlet_choose_episode_preload", 31744, 0);
        Lazy lazy = PlayletChooseEpisodePreloadExp.LIZ;
        if (intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        C2319301Fjh c2319301Fjh = PluginPreDownloadBeforeHostOptV2.LIZ;
        C2319301Fjh c2319301Fjh2 = (C2319301Fjh) aBManager.getValueSafely(true, "plugin_pre_download_before_host_v2", 31744, C2319301Fjh.class, c2319301Fjh);
        if (c2319301Fjh2 == null) {
            C2319301Fjh c2319301Fjh3 = PluginPreDownloadBeforeHostOptV2.LIZ;
            return c2319301Fjh;
        }
        return c2319301Fjh2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        ProfileNestedScrollConfig profileNestedScrollConfig = ProfileNestedScrollOptExp.LIZ;
        ProfileNestedScrollConfig profileNestedScrollConfig2 = (ProfileNestedScrollConfig) aBManager.getValueSafely(true, "profile_scrollable_layout_react_config", 31744, ProfileNestedScrollConfig.class, profileNestedScrollConfig);
        if (profileNestedScrollConfig2 != null) {
            return profileNestedScrollConfig2;
        }
        return profileNestedScrollConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(((C2301881Ewh) AICreationLoraUploadShortLength.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Integer.valueOf(((C2301881Ewh) AICreationLoraUploadShortLength.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(((C2301881Ewh) AICreationLoraUploadShortLength.LIZIZ.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Boolean.valueOf(((C2301881Ewh) AICreationLoraUploadShortLength.LIZIZ.getValue()).LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return Integer.valueOf(((C2301881Ewh) AICreationLoraUploadShortLength.LIZIZ.getValue()).LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C2301881Ewh c2301881Ewh = (C2301881Ewh) SettingsManager.getInstance().getValueSafely("tools_ai_creation_lora_image_compress_info", C2301881Ewh.class, AICreationLoraUploadShortLength.LIZ);
        if (c2301881Ewh == null) {
            return new C2301881Ewh(true, 1080, 3, true, true);
        }
        return c2301881Ewh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "album_preview_clean_screen_plan", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "album_preview_clean_screen_plan", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "album_preview_clean_screen_plan", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ABManager aBManager = ABManager.getInstance();
        ToolsPreloadConfigModel toolsPreloadConfigModel = ToolsPreloadConfig.LIZ;
        ToolsPreloadConfigModel toolsPreloadConfigModel2 = (ToolsPreloadConfigModel) aBManager.getValueSafely(true, "tools_preload_config", 31744, ToolsPreloadConfigModel.class, toolsPreloadConfigModel);
        if (toolsPreloadConfigModel2 == null) {
            ToolsPreloadConfigModel toolsPreloadConfigModel3 = ToolsPreloadConfig.LIZ;
            return toolsPreloadConfigModel;
        }
        return toolsPreloadConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        int iIntValue;
        if (ToolsPreloadConfig.LIZLLL().getPreloadNitaView()) {
            iIntValue = ((Number) ToolsPreloadConfig.LIZJ.getValue()).intValue();
        } else {
            iIntValue = -1;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        int iIntValue;
        if (ToolsPreloadConfig.LIZLLL().getPreloadVESDK()) {
            iIntValue = ((Number) ToolsPreloadConfig.LIZJ.getValue()).intValue();
        } else {
            iIntValue = -1;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
        if (c1787420wVNLIZJ == null || (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) == null) {
            return null;
        }
        return (SaliencyCutoutConfig) interfaceC1778310wGgLIZ.LIZLLL(SaliencyCutoutConfig.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_web_show_title_bar_timing", 31744, 1);
        Lazy lazy = SearchWebShowTitleBarTimingAB.LIZ;
        if (intValue != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_web_show_title_bar_timing", 31744, 1);
        Lazy lazy = SearchWebShowTitleBarTimingAB.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        CKResourceDownloaderFastModeConfig cKResourceDownloaderFastModeConfig = (CKResourceDownloaderFastModeConfig) ABManager.getInstance().getValueSafely(true, "ckresource_downloader_fast_mode", 31744, CKResourceDownloaderFastModeConfig.class, CKResourceDownloaderFastMode.f55default);
        if (cKResourceDownloaderFastModeConfig == null) {
            return CKResourceDownloaderFastMode.INSTANCE.getDefault();
        }
        return cKResourceDownloaderFastModeConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        CKResourceHookRequirementsABConfig cKResourceHookRequirementsABConfig = (CKResourceHookRequirementsABConfig) ABManager.getInstance().getValueSafely(true, "ckresource_hook_requirements", 31744, CKResourceHookRequirementsABConfig.class, CKResourceHookRequirements.f56default);
        if (cKResourceHookRequirementsABConfig == null) {
            return CKResourceHookRequirements.INSTANCE.getDefault();
        }
        return cKResourceHookRequirementsABConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "publish_video_title_expose", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "publish_video_title_expose", 31744, 0) != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "publish_video_title_expose", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (AnchorPermissionCheckApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(AnchorPermissionCheckApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
        if (iAVInitialIzerConfigProviderService != null) {
            return iAVInitialIzerConfigProviderService.getICreativeStyleSnackBarService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ToolsLogService toolsLogService;
        if (IExternalService.Companion.getOrNull() == null || (toolsLogService = (ToolsLogService) ServiceManagerExt.getOrNull(ToolsLogService.class)) == null) {
            return C1G38.LIZ;
        }
        return toolsLogService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = false;
        return (TemplateInfoTestActivity.NetApi) CreativeNetworkFactory.LIZ("https://cloudapi.bytedance.net", TemplateInfoTestActivity.NetApi.class, 1203, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = false;
        return (TemplateInfoTestActivity.NetApi) CreativeNetworkFactory.LIZ("https://app.bytedance.net", TemplateInfoTestActivity.NetApi.class, 1203, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_topic_publish_page_enable", 31744, 0);
        Lazy lazy = SearchTopicChain.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_topic_publish_optimize", 31744, 0);
        Lazy lazy = SearchTopicChainOpt2.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return (TopicApi.RealApi) RetrofitFactoryExtKt.LIZ().create(TopicApi.LIZ).create(TopicApi.RealApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Lazy lazy = PresetEffectDomainConfig.LIZ;
        String str = (String) lazy.getValue();
        if (str != null && str.length() != 0) {
            String str2 = (String) lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(str2, "<get-value>(...)");
            return str2;
        }
        return "https://effect.snssdk.com";
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = false;
        return (SmartVideoTestActivity.NetApi) CreativeNetworkFactory.LIZ("https://cloudapi.bytedance.net", SmartVideoTestActivity.NetApi.class, 1203, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = false;
        return (SmartVideoTestActivity.NetApi) CreativeNetworkFactory.LIZ("https://app.bytedance.net", SmartVideoTestActivity.NetApi.class, 1203, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application appContext;
        InterfaceC2313291Fa0 interfaceC2313291Fa0LIZIZ = CukaieManifest.LIZ.LIZIZ();
        if (interfaceC2313291Fa0LIZIZ != null && (appContext = interfaceC2313291Fa0LIZIZ.getAppContext()) != null) {
            return appContext;
        }
        throw new RuntimeException("Lazy value not initialized yet.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean zBooleanValue;
        Boolean debug;
        InterfaceC2313291Fa0 interfaceC2313291Fa0LIZIZ = CukaieManifest.LIZ.LIZIZ();
        if (interfaceC2313291Fa0LIZIZ != null && (debug = interfaceC2313291Fa0LIZIZ.getDebug()) != null) {
            zBooleanValue = debug.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C0GCT fileProvider;
        InterfaceC2313291Fa0 interfaceC2313291Fa0LIZIZ = CukaieManifest.LIZ.LIZIZ();
        if (interfaceC2313291Fa0LIZIZ != null && (fileProvider = interfaceC2313291Fa0LIZIZ.getFileProvider()) != null) {
            return fileProvider;
        }
        throw new RuntimeException("Lazy value not initialized yet.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Gson gsonCreate;
        InterfaceC2313291Fa0 interfaceC2313291Fa0LIZIZ = CukaieManifest.LIZ.LIZIZ();
        if (interfaceC2313291Fa0LIZIZ == null || (gsonCreate = interfaceC2313291Fa0LIZIZ.getGson()) == null) {
            gsonCreate = new GsonBuilder().create();
        }
        Intrinsics.checkNotNull(gsonCreate);
        return gsonCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        InterfaceC1377350lpy mob;
        InterfaceC2313291Fa0 interfaceC2313291Fa0LIZIZ = CukaieManifest.LIZ.LIZIZ();
        if (interfaceC2313291Fa0LIZIZ == null || (mob = interfaceC2313291Fa0LIZIZ.getMob()) == null) {
            return new InterfaceC1377350lpy() { // from class: X.0wAu
                @Override // X.InterfaceC1377350lpy
                public void onEvent(String eventName, Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                }
            };
        }
        return mob;
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        InterfaceC694340R5h monitor;
        InterfaceC2313291Fa0 interfaceC2313291Fa0LIZIZ = CukaieManifest.LIZ.LIZIZ();
        if (interfaceC2313291Fa0LIZIZ == null || (monitor = interfaceC2313291Fa0LIZIZ.getMonitor()) == null) {
            return new InterfaceC694340R5h() { // from class: X.0x3f
                @Override // X.InterfaceC694340R5h
                public final void monitorStatusRate(MonitorServiceName serviceName, int i, JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                }
            };
        }
        return monitor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C1773190w8Q c1773190w8Q = CukaieToast.LJ;
        c1773190w8Q.getClass();
        InterfaceC2313291Fa0 value = CukaieToast.LJI.getValue(c1773190w8Q, C1773190w8Q.LIZ[1]);
        if (value != null) {
            return value.LJFF();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        INLECreativeExpProviderService iNLECreativeExpProviderService = (INLECreativeExpProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(INLECreativeExpProviderService.class));
        if (iNLECreativeExpProviderService != null) {
            return iNLECreativeExpProviderService.getAdvancedEditCallback();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        INLECreativeExpProviderService iNLECreativeExpProviderService = (INLECreativeExpProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(INLECreativeExpProviderService.class));
        if (iNLECreativeExpProviderService != null) {
            return iNLECreativeExpProviderService.getCallBack();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        INLECreativeExpProviderService iNLECreativeExpProviderService = (INLECreativeExpProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(INLECreativeExpProviderService.class));
        if (iNLECreativeExpProviderService != null) {
            return iNLECreativeExpProviderService.getVEPublicCallback();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        CopyOnWriteArraySet<HybridContainerClass> hybridContainers = BtmDefaultConfigProvider.INSTANCE.getHybridContainers();
        if (hybridContainers != null) {
            copyOnWriteArraySet.addAll(hybridContainers);
        }
        return copyOnWriteArraySet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ISettingDepend schemaSettingDepend = BtmDefaultConfigProvider.INSTANCE.getSchemaSettingDepend();
        if (schemaSettingDepend != null) {
            schemaSettingDepend.registerUpdateCallback(BtmSDK.INSTANCE.getService().getSchemaSettingCallback());
            return schemaSettingDepend;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 != null) {
            return new C2304051F0m(app2, "BcmConfig");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        CopyOnWriteArraySet<String> unknownWhiteSet = BtmDefaultConfigProvider.INSTANCE.getUnknownWhiteSet();
        if (unknownWhiteSet != null) {
            copyOnWriteArraySet.addAll(unknownWhiteSet);
        }
        return copyOnWriteArraySet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Context applicationContext;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend == null || (applicationContext = iAppContextDepend.getApplicationContext()) == null) {
            return null;
        }
        ALogConfig.Builder builder = new ALogConfig.Builder(applicationContext);
        builder.setOffloadMainThreadWrite(true);
        return ALog.createInstance("ad_alog", builder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBtmConfigFromBcm iBtmConfigFromBcmLIZ;
        Lazy lazy = BtmConfigFromOthersProvider.LIZ;
        if (BcmDefaultConfigProvider.LIZ() && BtmSetting.LIZLLL.LIZIZ().LIZ() == 1 && (iBtmConfigFromBcmLIZ = BtmConfigFromOthersProvider.LIZ()) != null) {
            iBtmConfigFromBcmLIZ.LIZIZ();
            return BcmRecorder.LJ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBtmConfigFromBcm iBtmConfigFromBcmLIZ;
        BcmConfigForBtmImpl$getEnterPageCallback$1 bcmConfigForBtmImpl$getEnterPageCallback$1LJII;
        Lazy lazy = BtmConfigFromOthersProvider.LIZ;
        if (BcmDefaultConfigProvider.LIZ() && BtmSetting.LIZLLL.LIZIZ().LIZ() == 1 && (iBtmConfigFromBcmLIZ = BtmConfigFromOthersProvider.LIZ()) != null && (bcmConfigForBtmImpl$getEnterPageCallback$1LJII = iBtmConfigFromBcmLIZ.LJII()) != null) {
            return bcmConfigForBtmImpl$getEnterPageCallback$1LJII;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBtmConfigFromBcm iBtmConfigFromBcmLIZ;
        C2303031EyY c2303031EyYLJ;
        Lazy lazy = BtmConfigFromOthersProvider.LIZ;
        if (BcmDefaultConfigProvider.LIZ() && BtmSetting.LIZLLL.LIZIZ().LIZ() == 1 && (iBtmConfigFromBcmLIZ = BtmConfigFromOthersProvider.LIZ()) != null && (c2303031EyYLJ = iBtmConfigFromBcmLIZ.LJ()) != null) {
            return c2303031EyYLJ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBtmConfigFromBcm iBtmConfigFromBcmLIZ;
        CopyOnWriteArrayList<InterfaceC2303191Eyo> copyOnWriteArrayListLIZJ;
        Lazy lazy = BtmConfigFromOthersProvider.LIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (BcmDefaultConfigProvider.LIZ() && BtmSetting.LIZLLL.LIZIZ().LIZ() == 1 && (iBtmConfigFromBcmLIZ = BtmConfigFromOthersProvider.LIZ()) != null && (copyOnWriteArrayListLIZJ = iBtmConfigFromBcmLIZ.LIZJ()) != null) {
            copyOnWriteArrayList.addAll(copyOnWriteArrayListLIZJ);
        }
        return copyOnWriteArrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBtmConfigFromEcom iBtmConfigFromEcom;
        ArrayList<EventChecker> arrayListLIZIZ;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(20);
        Lazy lazy = BtmConfigFromOthersProvider.LIZIZ;
        IBtmConfigFromEcom iBtmConfigFromEcom2 = (IBtmConfigFromEcom) lazy.getValue();
        if (iBtmConfigFromEcom2 != null && iBtmConfigFromEcom2.isLazyOpt() && (iBtmConfigFromEcom = (IBtmConfigFromEcom) lazy.getValue()) != null && (arrayListLIZIZ = iBtmConfigFromEcom.LIZIZ()) != null) {
            Iterator<EventChecker> it = arrayListLIZIZ.iterator();
            while (it.hasNext()) {
                arrayBlockingQueue.add(it.next());
            }
        }
        return arrayBlockingQueue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Lazy lazy = BtmConfigFromOthersProvider.LIZ;
        if (BcmDefaultConfigProvider.LIZ() && BtmSetting.LIZLLL.LIZIZ().LIZ() == 1) {
            IBtmConfigFromBcm iBtmConfigFromBcmLIZ = BtmConfigFromOthersProvider.LIZ();
            if (iBtmConfigFromBcmLIZ != null) {
                iBtmConfigFromBcmLIZ.LJI();
                return C2303181Eyn.LIZ;
            }
            return new C1F0P() { // from class: X.1Eyz
                @Override // X.C1F0P
                public final PageInfo create() {
                    return new PageInfo();
                }
            };
        }
        return new C1F0P() { // from class: X.1Eyz
            @Override // X.C1F0P
            public final PageInfo create() {
                return new PageInfo();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBtmConfigFromBcm bcmConfigForBtmImpl;
        Lazy lazy = BtmConfigFromOthersProvider.LIZ;
        if (BcmDefaultConfigProvider.LIZ() && BtmSetting.LIZLLL.LIZIZ().LIZ() == 1) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBtmConfigFromBcm.class, false);
            if (serviceFromMap != null) {
                bcmConfigForBtmImpl = (IBtmConfigFromBcm) serviceFromMap;
            } else {
                bcmConfigForBtmImpl = new BcmConfigForBtmImpl();
            }
            BcmConfigForBtmImpl$getPageShowCallback$1 bcmConfigForBtmImpl$getPageShowCallback$1LJIIIIZZ = bcmConfigForBtmImpl.LJIIIIZZ();
            if (bcmConfigForBtmImpl$getPageShowCallback$1LJIIIIZZ != null) {
                return bcmConfigForBtmImpl$getPageShowCallback$1LJIIIIZZ;
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C2303341Ez3 c2303341Ez3 = new C2303341Ez3();
        if (BtmDefaultConfigProvider.INSTANCE.isLazyOpt() && LazyDataManager.LIZLLL("btm_sdk_config")) {
            LazyDataManager.LJ(c2303341Ez3, "btm_sdk_config");
            return c2303341Ez3;
        }
        BtmSetting.LIZLLL.getClass();
        return BtmSetting.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBtmConfigFromBcm iBtmConfigFromBcmLIZ;
        Lazy lazy = BtmConfigFromOthersProvider.LIZ;
        if (BcmDefaultConfigProvider.LIZ() && BtmSetting.LIZLLL.LIZIZ().LIZ() == 1 && (iBtmConfigFromBcmLIZ = BtmConfigFromOthersProvider.LIZ()) != null) {
            iBtmConfigFromBcmLIZ.LIZLLL();
            return BcmRecorder.LJ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        String strLIZIZ;
        C2304051F0m c2304051F0m = (C2304051F0m) VirtualNodeSetting.LIZIZ.getValue();
        if (c2304051F0m != null) {
            strLIZIZ = c2304051F0m.LIZIZ("virtual_node_setting", "");
        } else {
            strLIZIZ = null;
        }
        try {
            return (C20318514Vo) ((Gson) VirtualNodeSetting.LIZ.getValue()).fromJson(strLIZIZ, C20318514Vo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.virtual.VirtualNodeSetting$localSetting$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ArrayList<AbsLiveInitUnit> units = LiveInitExecutor.INSTANCE.getUnits();
        ArrayList arrayList = new ArrayList();
        Iterator<AbsLiveInitUnit> it = units.iterator();
        while (it.hasNext()) {
            AbsLiveInitUnit next = it.next();
            if (next.needBlock()) {
                arrayList.add(next);
            }
        }
        return new C1G98(arrayList.size());
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return CollectionsKt__CollectionsKt.arrayListOf(new I18nInitTask(), new InternalServiceInitTask(), new GeckoInitTask(), new EffectUpdateTask(), new MessageZstdInitTask(), new LynxInitTask(), new IMProxyInitTask());
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new HashSet(CollectionsKt__CollectionsKt.mutableListOf("systemLog", "reportPageTimeline", "reportDiagnosePoints", "exceptionalLineUp", "operateDownloadTask", "operateInnerDownloadTask", "onUserCaptureScreen", "onBeforeCloseReturnSync", "getBackgroundAudioContext", "loadPOIAppServiceSync", "onUserScreenRecord", "offUserScreenRecord", "reportAnalytics", "createRtcRoomContext", "removeStorage", "onGetWifiList", "offGetWifiList", "setInputKeyboardConfig", "disableScrollBounce", "reportInterFrameTime", "lineUpEnd", "sentryReport", "reportPoints", "setJoinGroupButtonVisibility", "postErrors"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return new JSONArray(new String[]{"getStorageSync", "getAppInfoSync", "getSystemInfoSync", "getAppbrandSettingsSync", "getHostInfoSync", "getPluginStorageSync", "setStorageSync", "reportDiagnosePoints", "getLaunchOptionsSync", "getPerformanceTimingSync", "reportAnalytics", "getExtConfigSync", "reportAppLog", "removeStorageSync", "innerGetStorageSync", "disableScrollBounce", "measureText", "getAudioStateSync", "sentryReport", "getSetting", "systemLog", "reportTimeline", "reportMetrics", "reportPageTimeline", "writeNovelData", "getStorage", "reportPoints"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ALogConfig.Builder builder = new ALogConfig.Builder(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
        builder.LJIIIIZZ = 4;
        ALog.LogInstance logInstanceCreateInstance = ALog.createInstance("open_platform", builder.build());
        if (logInstanceCreateInstance == null) {
            ALog.e("BdpLogServiceImpl", "create aLog instance failed");
        }
        return logInstanceCreateInstance;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        try {
            Lazy<Gson> lazy = FreeFlowToastConfig.LJ;
            return (List) C1G1J.LIZJ().fromJson(FreeMemberManager.a.LIZLLL().getString("KEY_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD", "[]"), new TypeToken<ArrayList<Long>>() { // from class: X.08A3
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.FreeFlowToast.ex.FreeFlowToastConfig$Companion$freeFlowToastShowTimestampRecord$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        try {
            Lazy<Gson> lazy = FreeFlowToastConfig.LJ;
            return (List) C1G1J.LIZJ().fromJson(FreeMemberManager.a.LIZLLL().getString("KEY_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD_NETWORK_CHANGE", "[]"), new TypeToken<ArrayList<Long>>() { // from class: X.08A4
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.FreeFlowToast.ex.FreeFlowToastConfig$Companion$networkChangeFreeFlowToastShowTimestampRecord$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        try {
            Lazy<Gson> lazy = FreeFlowToastConfig.LJ;
            return (List) C1G1J.LIZJ().fromJson(FreeMemberManager.a.LIZLLL().getString("KEY_ORDER_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD", "[]"), new TypeToken<ArrayList<Long>>() { // from class: X.08A5
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.FreeFlowToast.ex.FreeFlowToastConfig$Companion$orderFreeFlowToastShowTimestampRecord$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        try {
            Lazy<Gson> lazy = FreeFlowToastConfig.LJ;
            return (List) C1G1J.LIZJ().fromJson(FreeMemberManager.a.LIZLLL().getString("KEY_WARN_NON_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD", "[]"), new TypeToken<ArrayList<Long>>() { // from class: X.08A6
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.FreeFlowToast.ex.FreeFlowToastConfig$Companion$warnNonFreeFlowToastShowTimestampRecord$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        String itemName = EffectPlatformFactory.LIZ().getHosts().get(0).getItemName();
        Intrinsics.checkNotNullExpressionValue(itemName, "getItemName(...)");
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = true;
        c0gh8.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new CustomStickerNetInterceptor());
        return (CustomStickerApi) CreativeNetworkFactory.LIZ(itemName, CustomStickerApi.class, 1108, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ArrayList arrayList = new ArrayList();
        Lazy lazy = com.bytedance.android.bst.impl.config.SettingsManager.LIZ;
        arrayList.addAll(com.bytedance.android.bst.impl.config.SettingsManager.LJFF);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C2304431F1y) it.next()).LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        EffectManager effectManager = new EffectManager();
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(C2317371Fga.LIZ);
        EffectConfiguration.Builder builderCreateEffectConfigurationBuilder$default = IEffectPlatformFactory.DefaultImpls.createEffectConfigurationBuilder$default(iEffectPlatformFactoryLIZ, effectPlatformBuilder, false, 2, null);
        C2317371Fga.LIZLLL(true);
        AlgorithmResourceManager.Companion companion = AlgorithmResourceManager.Companion;
        if (companion.isInitialized()) {
            builderCreateEffectConfigurationBuilder$default.knEffectFetcher(companion.getInstance().LIZJ());
        }
        EffectConfiguration effectConfigurationBuild = builderCreateEffectConfigurationBuilder$default.build();
        Intrinsics.checkNotNull(effectConfigurationBuild);
        effectManager.init(effectConfigurationBuild);
        return effectManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        String itemName = EffectPlatformFactory.LIZ().getHosts().get(0).getItemName();
        Intrinsics.checkNotNull(itemName);
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = true;
        c0gh8.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new AfrIntercept());
        return (AfrApi) CreativeNetworkFactory.LIZ(itemName, AfrApi.class, 1207, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        String itemName = EffectPlatformFactory.LIZ().getHosts().get(0).getItemName();
        Intrinsics.checkNotNull(itemName);
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = true;
        CollectionsKt__CollectionsJVMKt.listOf(new AfrIntercept());
        return (AfrApi) CreativeNetworkFactory.LIZ(itemName, AfrApi.class, 1207, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z;
        Application application = BtmDefaultConfigProvider.INSTANCE.getApplication();
        IMonitor monitor = BtmSDK.INSTANCE.getService().getMonitor();
        if (application != null) {
            z = true;
        } else {
            z = false;
        }
        monitor.check(z, get$arr$(65));
        return application;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z;
        String[] appIds = BtmDefaultConfigProvider.INSTANCE.getAppIds();
        IMonitor monitor = BtmSDK.INSTANCE.getService().getMonitor();
        if (appIds.length == 0) {
            z = true;
        } else {
            z = false;
        }
        monitor.check(!z, get$arr$(68));
        return appIds;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initByJSON, length: ");
        boolean z = BcmParamsCheckerOld.LIZ;
        List<C2302961EyR> listLIZ = BcmParamsCheckerOld.LIZLLL.LIZ().LIZ();
        if (listLIZ != null) {
            numValueOf = Integer.valueOf(listLIZ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C2313281FZz c2313281FZz = new C2313281FZz();
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibRuntimeInitConfigService iCreativexLibRuntimeInitConfigService = (ICreativexLibRuntimeInitConfigService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibRuntimeInitConfigService.class));
        if (iCreativexLibRuntimeInitConfigService != null) {
            Function1<InterfaceC2313291Fa0, Unit> block = iCreativexLibRuntimeInitConfigService.getIAppLaunchHandlerBlock();
            Intrinsics.checkNotNullParameter(block, "block");
            c2313281FZz.LJII = block;
        }
        return c2313281FZz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C1FCW c1fcw = new C1FCW();
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibRuntimeInitConfigService iCreativexLibRuntimeInitConfigService = (ICreativexLibRuntimeInitConfigService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibRuntimeInitConfigService.class));
        if (iCreativexLibRuntimeInitConfigService != null) {
            Function1<InterfaceC700950RUs, Unit> block = iCreativexLibRuntimeInitConfigService.getILogLaunchHandlerBlock();
            Intrinsics.checkNotNullParameter(block, "block");
            c1fcw.LIZIZ = block;
        }
        return c1fcw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C2313301Fa1 c2313301Fa1 = new C2313301Fa1();
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibRuntimeInitConfigService iCreativexLibRuntimeInitConfigService = (ICreativexLibRuntimeInitConfigService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibRuntimeInitConfigService.class));
        if (iCreativexLibRuntimeInitConfigService != null) {
            Function1<InterfaceC2313331Fa4, Unit> block = iCreativexLibRuntimeInitConfigService.getIModelLaunchHandlerBlock();
            Intrinsics.checkNotNullParameter(block, "block");
            c2313301Fa1.LIZLLL = block;
        }
        return c2313301Fa1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C1FCY c1fcy = new C1FCY();
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ICreativexLibRuntimeInitConfigService iCreativexLibRuntimeInitConfigService = (ICreativexLibRuntimeInitConfigService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ICreativexLibRuntimeInitConfigService.class));
        if (iCreativexLibRuntimeInitConfigService != null) {
            Function1<C1FCZ, Unit> block = iCreativexLibRuntimeInitConfigService.getIStyleLaunchHandlerBlock();
            Intrinsics.checkNotNullParameter(block, "block");
            c1fcy.LIZLLL = block;
        }
        return c1fcy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z;
        IAppLogDepend appLogDepend = BtmDefaultConfigProvider.INSTANCE.getAppLogDepend();
        IMonitor monitor = BtmSDK.INSTANCE.getService().getMonitor();
        if (appLogDepend != null) {
            z = true;
        } else {
            z = false;
        }
        monitor.check(z, get$arr$(71));
        return appLogDepend;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        boolean z;
        String defaultA = BtmDefaultConfigProvider.INSTANCE.getDefaultA();
        IMonitor monitor = BtmSDK.INSTANCE.getService().getMonitor();
        if (defaultA.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        monitor.check(z, get$arr$(76));
        return defaultA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        IBtmConfigFromEcom iBtmConfigFromEcom;
        BstGroupTypeChecker bstGroupTypeCheckerLIZ;
        IBtmConfigFromBcm iBtmConfigFromBcmLIZ;
        BcmServiceImpl bcmServiceImplLIZ;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (BtmDefaultConfigProvider.INSTANCE.isLazyOpt()) {
            linkedHashSet.add(BtmLaunchImpl.LIZIZ);
        }
        Lazy lazy = BtmConfigFromOthersProvider.LIZ;
        if (BcmDefaultConfigProvider.LIZ() && BtmSetting.LIZLLL.LIZIZ().LIZ() == 1 && (iBtmConfigFromBcmLIZ = BtmConfigFromOthersProvider.LIZ()) != null && (bcmServiceImplLIZ = iBtmConfigFromBcmLIZ.LIZ()) != null) {
            linkedHashSet.add(bcmServiceImplLIZ);
        }
        Lazy lazy2 = BtmConfigFromOthersProvider.LIZIZ;
        IBtmConfigFromEcom iBtmConfigFromEcom2 = (IBtmConfigFromEcom) lazy2.getValue();
        if (iBtmConfigFromEcom2 != null && iBtmConfigFromEcom2.isLazyOpt() && (iBtmConfigFromEcom = (IBtmConfigFromEcom) lazy2.getValue()) != null && (bstGroupTypeCheckerLIZ = iBtmConfigFromEcom.LIZ()) != null) {
            linkedHashSet.add(bstGroupTypeCheckerLIZ);
        }
        return linkedHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C0OEZ c0oez = C0OEZ.LIZIZ;
        String strLJIIZILJ = Setting.LIZ.LJIILJJIL().LJIIZILJ();
        c0oez.LIZIZ("[{\"id\":\"start2\",\"btm_set\":[\"a1128.b9812\"]},{\"id\":\"start\",\"btm_set\":[\"a1128.b9768\",\"a1128.b0534\",\"a1128.b3541\",\"a1128.b6074\",\"a1128.b6041\",\"a1128.b4421\",\"a1128.b2308\",\"a1128.b25117\",\"a1.b8943\",\"a1.b82481\",\"a1.b7881\",\"a1.b5418\",\"a1128.b72867\",\"a1128.b4329\",\"a1.b00325\",\"a1128.b4038\",\"a1128.b87438\",\"a1128.b00907\",\"a1128.b94620\",\"a1.b33162\"]},{\"id\":\"视频直播混流页\",\"btm_set\":[\"a1128.b7947\"],\"pre_id_set\":[\"start\",\"start2\",\"电商带货榜\",\"个人主页客态\",\"活动页\",\"橱窗页\",\"超市频道页\"]},{\"id\":\"直播间\",\"btm_set\":[\"a1128.b3295\"],\"pre_id_set\":[\"start\",\"start2\",\"视频直播混流页\",\"活动页\",\"个人主页客态\",\"商城直播频道页\",\"店铺页\",\"店铺二级页\",\"橱窗页\",\"电商带货榜\",\"超市频道页\",\"商详页\"]},{\"id\":\"小黄车商品列表\",\"btm_set\":[\"a8344.b72616\",\"a1.b0715\"],\"pre_id_set\":[\"视频直播混流页\",\"直播间\",\"电商带货榜\",\"粉丝团入口页\",\"直播间营销弹窗\",\"小黄车商品列表\"]},{\"id\":\"商品内流页\",\"btm_set\":[\"a1.b7365\"],\"pre_id_set\":[\"视频直播混流页\",\"评论页\"]},{\"id\":\"评论页\",\"btm_set\":[\"a1128.b3565\"],\"pre_id_set\":[\"视频直播混流页\",\"start\"]},{\"id\":\"商详页\",\"btm_set\":[\"a1.b8094\",\"a1.b84216\"],\"pre_id_set\":[\"start\",\"视频直播混流页\",\"直播间\",\"商品内流页\",\"小黄车商品列表\",\"商详页\",\"联系商家页\",\"订单详情页\",\"SKU页\",\"活动页\",\"橱窗页\",\"店铺页\",\"店铺二级页\",\"讲解回放页\",\"评论页\",\"超市频道页\",\"个人主页客态\",\"个人页商品tab\",\"赠品二级页\",\"直播间搭配列表\",\"次日达分类页\",\"超市店铺页\",\"橱窗内流页\",\"直播间-店铺商品\"]},{\"id\":\"SKU页\",\"btm_set\":[\"a1.b5267\"],\"pre_id_set\":[\"视频直播混流页\",\"直播间\",\"商品内流页\",\"商详页\",\"小黄车商品列表\",\"讲解回放页\",\"联系商家页\",\"start\",\"店铺页\",\"橱窗页\",\"赠品二级页\",\"直播间搭配列表\"]},{\"id\":\"讲解回放页\",\"btm_set\":[\"a1.b3390\"],\"pre_id_set\":[\"商详页\",\"小黄车商品列表\"]},{\"id\":\"联系商家页\",\"btm_set\":[\"a9884.b0515\"],\"pre_id_set\":[\"商详页\",\"店铺页\"]},{\"id\":\"订单详情页\",\"btm_set\":[\"a1.b4943\"],\"pre_id_set\":[\"提单页\",\"start\"]},{\"id\":\"提单页\",\"btm_set\":[\"a1.b7411\"],\"pre_id_set\":[\"start\",\"SKU页\",\"商详页\",\"视频直播混流页\",\"直播间\",\"商品内流页\",\"小黄车商品列表\",\"讲解回放页\",\"联系商家页\",\"赠品二级页\",\"直播间搭配列表\",\"订单详情页\"]},{\"id\":\"活动页\",\"btm_set\":[\"a1.b6539\",\"mix\",\"a1.b0547\",\"a1.b3628\",\"a1.b9882\",\"a1.b0291\",\"a1.b1422\"],\"pre_id_set\":[\"活动页\",\"start\",\"视频直播混流页\",\"直播间\"]},{\"id\":\"店铺二级页\",\"btm_set\":[\"a1.b69171\",\"a1.b9494\",\"a1.b9729\",\"a1.b5705\",\"a1.b51469\",\"a1.b31372\",\"a1.b5122\",\"a1.b6478\",\"a1.b7057\"],\"pre_id_set\":[\"店铺页\",\"店铺二级页\"]},{\"id\":\"店铺页\",\"btm_set\":[\"a1.b6269\"],\"pre_id_set\":[\"个人主页客态\",\"start\",\"橱窗页\",\"个人页商品tab\",\"店铺页\",\"店铺二级页\",\"订单详情页\"]},{\"id\":\"橱窗页\",\"btm_set\":[\"a1.b7635\"],\"pre_id_set\":[\"个人主页客态\",\"start\",\"店铺页\"]},{\"id\":\"个人主页客态\",\"btm_set\":[\"a1128.b8274\"],\"pre_id_set\":[\"start\"]},{\"id\":\"电商带货榜\",\"btm_set\":[\"a1.b9070\"],\"pre_id_set\":[\"视频直播混流页\",\"直播间\"]},{\"id\":\"商城直播频道页\",\"btm_set\":[\"a1.b7182\"],\"pre_id_set\":[\"直播间\"]},{\"id\":\"超市频道页\",\"btm_set\":[\"a1.b5939\"],\"pre_id_set\":[\"start\"]},{\"id\":\"个人页商品tab\",\"btm_set\":[\"a1.b4656\"],\"pre_id_set\":[\"个人主页客态\"]},{\"id\":\"赠品二级页\",\"btm_set\":[\"a1.b9527\"],\"pre_id_set\":[\"小黄车商品列表\"]},{\"id\":\"粉丝团入口页\",\"btm_set\":[\"a1.b70377\"],\"pre_id_set\":[\"视频直播混流页\",\"直播间\"]},{\"id\":\"直播间搭配列表\",\"btm_set\":[\"a1.b08434\"],\"pre_id_set\":[\"直播间\",\"视频直播混流页\"]},{\"id\":\"次日达分类页\",\"btm_set\":[\"a1.b14643\"],\"pre_id_set\":[\"超市频道页\"]},{\"id\":\"超市店铺页\",\"btm_set\":[\"a1.b1726\"],\"pre_id_set\":[\"start\"]},{\"id\":\"橱窗内流页\",\"btm_set\":[\"a1.b76473\"],\"pre_id_set\":[\"橱窗页\"]},{\"id\":\"直播间营销弹窗\",\"btm_set\":[\"a1.b3913\"],\"pre_id_set\":[\"直播间\"]},{\"id\":\"直播间-店铺商品\",\"btm_set\":[\"a1.b80255\"],\"pre_id_set\":[\"店铺页\"]}]");
        c0oez.LIZIZ(strLJIIZILJ);
        C620170OEa c620170OEa = C620170OEa.LIZIZ;
        String strLIZJ = Setting.LIZ.LJ().LIZJ();
        c620170OEa.LIZIZ("[{\"id\":\"start\",\"btm_set\":[\"a1128.b3295\",\"a1128.b7947\",\"a1.b7635\",\"a1128.b0438\",\"a1128.b8477\",\"a2552.b15297\"]},{\"id\":\"商品列表\",\"btm_set\":[\"a8344.b72616\",\"a1.b0715\"],\"pre_id_set\":[\"start\",\"直播间优惠券领券\"]},{\"id\":\"评论页\",\"btm_set\":[\"a1128.b3565\"],\"pre_id_set\":[\"start\"]},{\"id\":\"商品内流页\",\"btm_set\":[\"a1.b7365\"],\"pre_id_set\":[\"start\",\"评论页\"]},{\"id\":\"商详页\",\"btm_set\":[\"a1.b8094\",\"a1.b84216\"],\"pre_id_set\":[\"start\",\"商品列表\",\"商品内流页\",\"橱窗视频内流页\",\"橱窗搜索结果页\",\"SKU页\",\"评论页\",\"个人主页客态\",\"商城页\"]},{\"id\":\"SKU页\",\"btm_set\":[\"a1.b5267\"],\"pre_id_set\":[\"start\",\"商品列表\",\"商品内流页\",\"商详页\"]},{\"id\":\"橱窗视频内流页\",\"btm_set\":[\"a1.b76473\"],\"pre_id_set\":[\"start\"]},{\"id\":\"橱窗搜索中间页\",\"btm_set\":[\"a1.b8121\"],\"pre_id_set\":[\"start\"]},{\"id\":\"橱窗搜索结果页\",\"btm_set\":[\"a1.b7881\"],\"pre_id_set\":[\"橱窗搜索中间页\",\"start\"]},{\"id\":\"提单页\",\"btm_set\":[\"a1.b7411\"],\"pre_id_set\":[\"SKU页\",\"商详页\",\"商品内流页\",\"商品列表\",\"start\"]},{\"id\":\"个人主页客态\",\"btm_set\":[\"a1128.b8274\"],\"pre_id_set\":[\"start\"]},{\"id\":\"直播间优惠券领券\",\"btm_set\":[\"a1.b3913\"],\"pre_id_set\":[\"start\"]},{\"id\":\"商城页\",\"btm_set\":[\"a1.b6388\",\"a1.b1693\",\"a1.b1923\"],\"pre_id_set\":[\"start\"]}]");
        c620170OEa.LIZIZ(strLIZJ);
        if (Setting.LIZ.LIZIZ().LIZ() == 1) {
            RequestBstMonitor.INSTANCE.updateSetting(Setting.LIZ.LIZIZ());
        }
        Lazy lazy = VirtualNodeSetting.LIZ;
        VirtualNodeSetting.LIZIZ(Setting.LIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C0OEZ.LIZIZ.LIZIZ(Setting.LIZ.LJIILJJIL().LJIIZILJ());
        C620170OEa.LIZIZ.LIZIZ(Setting.LIZ.LJ().LIZJ());
        if (Setting.LIZ.LIZIZ().LIZ() == 1) {
            RequestBstMonitor.INSTANCE.updateSetting(Setting.LIZ.LIZIZ());
        }
        Lazy lazy = VirtualNodeSetting.LIZ;
        VirtualNodeSetting.LIZIZ(Setting.LIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        return CollectionsKt__CollectionsKt.arrayListOf(new C1GJI(), new C1GJE(), new ProtoDecoderInjectTask(), new LightenInitTask(), new UplinkInitTask(), new PushSettingInitTask(), new TraceFuseInitTask(), new UnifyMessageInitTask(), new BMFInitTask(), new DynamicStrategyInitTask());
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        C1FK1[] c1fk1Arr;
        float fFloatValue;
        HomePageTabDotSizeV2ExpProxy homePageTabDotSizeV2ExpProxy = HomePageTabDotSizeV2ExpProxy.LIZ;
        Object obj = null;
        if (!((Boolean) HomePageTabDotSizeV2ExpProxy.LIZLLL.getValue()).booleanValue() || (c1fk1Arr = (C1FK1[]) HomePageTabDotSizeV2ExpProxy.LIZIZ.getValue()) == null || c1fk1Arr.length == 0) {
            return null;
        }
        List listSortedWith = ArraysKt___ArraysKt.sortedWith(c1fk1Arr, (Comparator) HomePageTabDotSizeV2ExpProxy.LIZJ.getValue());
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        Iterator it = listSortedWith.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Float fLJIIZILJ = ((C1FK1) next).LJIIZILJ();
            if (fLJIIZILJ != null) {
                fFloatValue = fLJIIZILJ.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue > currentFontScale) {
                obj = next;
                break;
            }
        }
        C1FK1 c1fk1 = (C1FK1) obj;
        if (c1fk1 == null) {
            return (C1FK1) CollectionsKt___CollectionsKt.last(listSortedWith);
        }
        return c1fk1;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC20272114Ds() { // from class: X.1G3y
            @Override // X.InterfaceC20272114Ds
            public final void init(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC20272114Ds
            public final void LJLJLLL(long j, long j2) {
                C2330441G3z c2330441G3z = (C2330441G3z) FrescoWatcherAB.LIZIZ.getValue();
                if (c2330441G3z != null && c2330441G3z.LIZJ() && c2330441G3z.LIZ() >= j && j2 >= c2330441G3z.LIZIZ()) {
                    Fresco.getImagePipeline().clearMemoryCaches();
                    C679100Qdd.LIZ.LIZIZ();
                }
            }
        });
        arrayList.add(new InterfaceC20272114Ds() { // from class: X.1G40
            @Override // X.InterfaceC20272114Ds
            public final void init(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC20272114Ds
            public final void LJLJLLL(long j, long j2) {
                C1G41 c1g41 = (C1G41) NitaWatcherAB.LIZIZ.getValue();
                if (c1g41 != null && c1g41.LIZJ() && c1g41.LIZ() >= j && j2 >= c1g41.LIZIZ()) {
                    Nita.INSTANCE.getClass();
                    Nita.LIZLLL();
                }
            }
        });
        arrayList.add(LargeObjectThresholdAction.LIZ);
        arrayList.add(LeakObjectRemoveAction.LIZ);
        arrayList.add(new InterfaceC20272114Ds() { // from class: X.1BTP
            @Override // X.InterfaceC20272114Ds
            public final void init(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC20272114Ds
            public final void LJLJLLL(long j, long j2) {
                InterfaceC972990bJm iHomeTabMemoryMonitorAbility = EzHomePage.getIHomeTabMemoryMonitorAbility();
                if (iHomeTabMemoryMonitorAbility != null) {
                    iHomeTabMemoryMonitorAbility.LJLJLLL(j, j2);
                }
                C0XRW iHomePageRecyclePitayaAbility = EzHomePage.getIHomePageRecyclePitayaAbility();
                if (iHomePageRecyclePitayaAbility != null) {
                    iHomePageRecyclePitayaAbility.LJLJLLL(j, j2);
                }
            }
        });
        arrayList.add(new InterfaceC20272114Ds() { // from class: X.1IRc
            @Override // X.InterfaceC20272114Ds
            public final void init(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC20272114Ds
            public final void LJLJLLL(long j, long j2) {
                C2387421IRd c2387421IRd = (C2387421IRd) ForestWatcherAB.LIZIZ.getValue();
                if (c2387421IRd != null && c2387421IRd.LIZJ() && c2387421IRd.LIZ() >= j && j2 >= c2387421IRd.LIZIZ()) {
                    Forest.Companion.onLowMemory();
                }
            }
        });
        arrayList.add(new InterfaceC20272114Ds() { // from class: X.0yU0
            @Override // X.InterfaceC20272114Ds
            public final void init(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC20272114Ds
            public final void LJLJLLL(long j, long j2) {
                if (IMProxy.get().getExceptionMonitorService() != null) {
                    ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                    if (ImExceptionMonitorSetting.LIZLLL()) {
                        IMModuleTag iMModuleTag = IMModuleTag.IM_EXCEPTION_MONITOR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onGcCallback freeMemory:");
                        sb.append(j);
                        sb.append(",  gcNum:");
                        sb.append(j2);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                }
            }
        });
        arrayList.add(new InterfaceC20272114Ds() { // from class: X.1G43
            public boolean LIZ;
            public boolean LIZIZ;
            public boolean LIZJ;
            public boolean LIZLLL;

            @Override // X.InterfaceC20272114Ds
            public final void init(Context context) {
                boolean z;
                Intrinsics.checkNotNullParameter(context, "context");
                RegionSpaceLiveRatioOptConfig regionSpaceLiveRatioOptConfig = (RegionSpaceLiveRatioOptConfig) RegionSpaceLiveRatioOptimizerExperiment.LIZ.getValue();
                if (regionSpaceLiveRatioOptConfig != null) {
                    if (!regionSpaceLiveRatioOptConfig.getAlwaysOpen() && regionSpaceLiveRatioOptConfig.getMemoryPercentUpperBound() > regionSpaceLiveRatioOptConfig.getMemoryPercentLowerBound()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.LIZ = z;
                }
            }

            @Override // X.InterfaceC20272114Ds
            public final void LJLJLLL(long j, long j2) {
                RegionSpaceLiveRatioOptConfig regionSpaceLiveRatioOptConfig;
                if (this.LIZ && (regionSpaceLiveRatioOptConfig = (RegionSpaceLiveRatioOptConfig) RegionSpaceLiveRatioOptimizerExperiment.LIZ.getValue()) != null) {
                    long j3 = 1024;
                    float fMaxMemory = 1 - (((j * j3) * j3) / Runtime.getRuntime().maxMemory());
                    if (fMaxMemory >= regionSpaceLiveRatioOptConfig.getMemoryPercentUpperBound() && regionSpaceLiveRatioOptConfig.getUpperRatio() > 0 && !this.LIZIZ) {
                        this.LIZIZ = true;
                        this.LIZLLL = false;
                        this.LIZJ = false;
                        RSpaceLiveRatioOpt.regionSpaceLiveRatioOpt(regionSpaceLiveRatioOptConfig.getUpperRatio(), 2);
                        return;
                    }
                    if (fMaxMemory <= regionSpaceLiveRatioOptConfig.getMemoryPercentLowerBound() && regionSpaceLiveRatioOptConfig.getLowerRatio() > 0 && !this.LIZJ) {
                        this.LIZIZ = false;
                        this.LIZLLL = false;
                        this.LIZJ = true;
                        RSpaceLiveRatioOpt.regionSpaceLiveRatioOpt(regionSpaceLiveRatioOptConfig.getLowerRatio(), 2);
                        return;
                    }
                    if (fMaxMemory >= regionSpaceLiveRatioOptConfig.getMemoryPercentUpperBound() || fMaxMemory <= regionSpaceLiveRatioOptConfig.getMemoryPercentLowerBound() || this.LIZLLL) {
                        return;
                    }
                    this.LIZIZ = false;
                    this.LIZLLL = true;
                    this.LIZJ = false;
                    RSpaceLiveRatioOpt.resetRegionSpaceLiveRatioOpt();
                }
            }
        });
        arrayList.add(new InterfaceC20272114Ds() { // from class: X.1G42
            @Override // X.InterfaceC20272114Ds
            public final void init(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC20272114Ds
            public final void LJLJLLL(long j, long j2) {
                C1IUN.LIZJ.LJLJLLL(j, j2);
            }
        });
        arrayList.add(new InterfaceC20272114Ds() { // from class: X.1IRZ
            @Override // X.InterfaceC20272114Ds
            public final void init(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x02e7  */
            @Override // X.InterfaceC20272114Ds
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJLJLLL(long r12, long r14) {
                /*
                    Method dump skipped, instructions count: 747
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1IRZ.LJLJLLL(long, long):void");
            }
        });
        arrayList.add(new InterfaceC20272114Ds() { // from class: X.1G6T
            @Override // X.InterfaceC20272114Ds
            public final void init(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC20272114Ds
            public final void LJLJLLL(long j, long j2) {
                TlabExpandConfigItem[] items;
                int[] intArray;
                int i = Build.VERSION.SDK_INT;
                if (i < 29 || i > 35 || !Process.is64Bit()) {
                    return;
                }
                long j3 = 1024;
                float fMaxMemory = 1.0f - (((j * j3) * j3) / Runtime.getRuntime().maxMemory());
                TlabExpandConfig tlabExpandConfig = (TlabExpandConfig) TlabExpandExperiment.LIZ.getValue();
                if (tlabExpandConfig != null && (items = tlabExpandConfig.getItems()) != null) {
                    for (TlabExpandConfigItem tlabExpandConfigItem : items) {
                        if (fMaxMemory >= tlabExpandConfigItem.getMemoryThresholdLower() && fMaxMemory < tlabExpandConfigItem.getMemoryThresholdUpper()) {
                            String[] threadNames = tlabExpandConfigItem.getThreadNames();
                            Integer[] threadExpandSizes = tlabExpandConfigItem.getThreadExpandSizes();
                            if (threadExpandSizes != null) {
                                intArray = ArraysKt___ArraysKt.toIntArray(threadExpandSizes);
                            } else {
                                intArray = null;
                            }
                            TlabOpt.expandTlab(threadNames, intArray, tlabExpandConfigItem.getAllThreadtlabExpandSize());
                        }
                    }
                }
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        int noUseLevelConfig;
        if (ToolsPreloadConfig.LIZLLL().getUnionConfig() > -1) {
            noUseLevelConfig = ToolsPreloadConfig.LIZLLL().getUnionConfig();
        } else {
            PortraitCenterService.LJIIJ.getClass();
            int portraitAsInt = C19929112rW.LIZ().getPortraitAsInt("shoot_label_v2", -1);
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("solariaShootHotLevel:");
            sb.append(portraitAsInt);
            ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb));
            if (portraitAsInt != 0) {
                if (portraitAsInt != 1) {
                    if (portraitAsInt != 2) {
                        if (portraitAsInt != 3) {
                            noUseLevelConfig = ToolsPreloadConfig.LIZLLL().getNoDataConfig();
                        } else {
                            noUseLevelConfig = ToolsPreloadConfig.LIZLLL().getHighLevelConfig();
                        }
                    } else {
                        noUseLevelConfig = ToolsPreloadConfig.LIZLLL().getMiddleLevelConfig();
                    }
                } else {
                    noUseLevelConfig = ToolsPreloadConfig.LIZLLL().getLowLevelConfig();
                }
            } else {
                noUseLevelConfig = ToolsPreloadConfig.LIZLLL().getNoUseLevelConfig();
            }
        }
        return Integer.valueOf(noUseLevelConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        String strValueOf = String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ());
        String str = CreativeNPInjectParams.LIZ;
        String str2 = CreativeNPInjectParams.LIZJ;
        String str3 = CreativeNPInjectParams.LIZIZ;
        String str4 = CreativeNPInjectParams.LIZLLL;
        String str5 = CreativeNPInjectParams.LJFF;
        String str6 = CreativeNPInjectParams.LJ;
        String str7 = CreativeNPInjectParams.LJI;
        String str8 = CreativeNPInjectParams.LIZ;
        return new NPInjectParams(strValueOf, str, str2, str3, str4, str5, str6, str7, (String) CreativeNPInjectParams.LJIIJ.getValue(), CreativeNPInjectParams.LJII, CreativeNPInjectParams.LJIIIIZZ, "", CreativeNPInjectParams.LJIIIZ, CreativeNPInjectParams.LJIIJJI, (String) CreativeNPInjectParams.LJIIL.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        String str = EffectPlatformAES.LIZ;
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        String strStringPlus = Intrinsics.stringPlus("initialize-->platformVersion=", str);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("EffectPlatformAES", strStringPlus);
        if (str != null) {
            String strSubstring = C1104620ek5.LIZ(C2315561Fdf.LIZ(C2315411FdQ.LIZ(Intrinsics.stringPlus(str, ":android")))).substring(8, 24);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("md5: ");
            sb.append((Object) str);
            sb.append(":android -> ");
            sb.append(strSubstring);
            C2318031Fhe.LIZ("EffectPlatformAES", StringBuilderCache.release(sb));
            return C2315411FdQ.LIZ(strSubstring);
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.1C0P] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.14Ql] */
    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        final String appVersion = ((IHostContext) com.bytedance.android.live.utility.ServiceManager.LJIIJ(IHostContext.class)).getVersionName();
        Intrinsics.checkNotNull(appVersion);
        final BrowserServiceImpl$webcastRedirect$2$1 currentTime = (BrowserServiceImpl$webcastRedirect$2$1) new Function0<Long>() { // from class: com.bytedance.android.live.browser.BrowserServiceImpl$webcastRedirect$2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                Object objCreateFailure;
                boolean z;
                long jLongValue;
                try {
                    z = false;
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK").getMethod("getServerTime", new Class[0]), null, new Object[0]);
                    Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Long");
                    jLongValue = ((Long) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).longValue();
                    if (jLongValue > 1) {
                        z = true;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.sc.im.ugsettings.TimeUtil", "getServerTime", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (z) {
                    objCreateFailure = Long.valueOf(jLongValue);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        try {
                            ALogger.e("TimeUtil", "getServerTime error: " + thM1869exceptionOrNullimpl + ", use default");
                            objCreateFailure = Long.valueOf(new Date().getTime());
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro1.sc.im.ugsettings.TimeUtil", "getServerTime", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = -1L;
                    }
                    long jLongValue2 = ((Number) objCreateFailure).longValue();
                    ALogger.i("TimeUtil", "serverTime=" + jLongValue2);
                    return Long.valueOf(jLongValue2);
                }
                String str = "timestamp " + jLongValue + " less than 1";
                str.toString();
                throw new IllegalStateException(str);
            }
        };
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(currentTime, "currentTime");
        C1F5C c1f5c = new C1F5C();
        c1f5c.LIZJ = new C1F5D() { // from class: X.0ob9
            @Override // X.C1F5D
            public final void LIZ(String eventName, JSONObject category, JSONObject metric, JSONObject extra, JSONObject common) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(metric, "metric");
                Intrinsics.checkNotNullParameter(extra, "extra");
                Intrinsics.checkNotNullParameter(common, "common");
                CustomInfo.Builder builder = new CustomInfo.Builder(eventName);
                builder.setBid("webcast_cn_container");
                builder.setCategory(category);
                builder.setMetric(metric);
                builder.setExtra(extra);
                builder.setCommon(common);
                builder.setSample(0);
                HybridMultiMonitor.getInstance().customReport(builder.build());
            }
        };
        ((HashMap) c1f5c.LIZIZ).put("sdk_version", ProfileManager.VERSION);
        C2305161F4t c2305161F4t = new C2305161F4t();
        c2305161F4t.LIZ(1, new InterfaceC938040aPP(appVersion) { // from class: X.0aPR
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(appVersion, "appVersion");
                this.LIZ = appVersion;
            }

            @Override // X.InterfaceC938040aPP
            public final AbstractC2302801EyB LIZ(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                int iOptInt = json.optInt("rule", -1);
                String strOptString = json.optString("targetValue");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                return new AbstractC2302801EyB(iOptInt, strOptString, this.LIZ) { // from class: X.0aPQ
                    public final int LIZIZ;
                    public final String LIZJ;
                    public final String LIZLLL;
                    public final int LJ;
                    public final int LJFF;
                    public final int LJI;
                    public final int LJII;

                    public static Triple LIZIZ(String version) {
                        Intrinsics.checkNotNullParameter(version, "version");
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) version, new String[]{"."}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() != 3) {
                            return new Triple(-1, -1, -1);
                        }
                        return new Triple(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(2))));
                    }

                    @Override // X.AbstractC2302801EyB
                    public final boolean LIZ(JSONObject currentState) throws JSONException {
                        Intrinsics.checkNotNullParameter(currentState, "currentState");
                        if (this.LIZIZ != -1) {
                            if (this.LIZJ.length() > 0) {
                                currentState.put("current_version", this.LIZLLL);
                                if (this.LJ == -1 || this.LJFF == -1 || this.LJI == -1) {
                                    return false;
                                }
                                Triple tripleLIZIZ = LIZIZ(this.LIZJ);
                                int iIntValue = ((Number) tripleLIZIZ.getFirst()).intValue();
                                int iIntValue2 = ((Number) tripleLIZIZ.getThird()).intValue() + (((Number) tripleLIZIZ.getSecond()).intValue() * 1000) + (iIntValue * 1000000);
                                int i = this.LIZIZ;
                                if (i != 0) {
                                    if (i != 1) {
                                        if (i != 2) {
                                            if (i != 3) {
                                                if (i != 4) {
                                                    if (i == 5 && this.LJII != iIntValue2) {
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                                if (this.LJII - iIntValue2 <= 0) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                            if (this.LJII - iIntValue2 >= 0) {
                                                return true;
                                            }
                                            return false;
                                        }
                                        if (this.LJII - iIntValue2 < 0) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    if (this.LJII - iIntValue2 > 0) {
                                        return true;
                                    }
                                    return false;
                                }
                                if (this.LJII == iIntValue2) {
                                    return true;
                                }
                                return false;
                            }
                            "targetValue not exists, please check config".toString();
                            throw new IllegalStateException("targetValue not exists, please check config");
                        }
                        "rule value not exists, please check config".toString();
                        throw new IllegalStateException("rule value not exists, please check config");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        Intrinsics.checkNotNullParameter(strOptString, "version");
                        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
                        this.LIZIZ = iOptInt;
                        this.LIZJ = strOptString;
                        this.LIZLLL = appVersion;
                        Triple tripleLIZIZ = LIZIZ(appVersion);
                        int iIntValue = ((Number) tripleLIZIZ.getFirst()).intValue();
                        int iIntValue2 = ((Number) tripleLIZIZ.getSecond()).intValue();
                        int iIntValue3 = ((Number) tripleLIZIZ.getThird()).intValue();
                        this.LJ = iIntValue;
                        this.LJFF = iIntValue2;
                        this.LJI = iIntValue3;
                        this.LJII = iIntValue3 + (iIntValue2 * 1000) + (iIntValue * 1000000);
                    }
                };
            }
        });
        final ?? r0 = new C1F5H() { // from class: X.14Ql
            @Override // X.C1F5H
            public final long LIZ() {
                return currentTime.invoke().longValue();
            }
        };
        c2305161F4t.LIZ(2, new InterfaceC938040aPP(r0) { // from class: X.1F5F
            public final C1F5H LIZ;

            {
                Intrinsics.checkNotNullParameter(r0, "timeProvider");
                this.LIZ = r0;
            }

            @Override // X.InterfaceC938040aPP
            public final AbstractC2302801EyB LIZ(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                final long jOptLong = json.optLong("startTime", 0L);
                final long jOptLong2 = json.optLong("endTime", Long.MAX_VALUE);
                final C1F5H c1f5h = this.LIZ;
                return new AbstractC2302801EyB(jOptLong, jOptLong2, c1f5h) { // from class: X.1F5G
                    public final long LIZIZ;
                    public final long LIZJ;
                    public final C1F5H LIZLLL;

                    @Override // X.AbstractC2302801EyB
                    public final boolean LIZ(JSONObject currentState) throws JSONException {
                        Intrinsics.checkNotNullParameter(currentState, "currentState");
                        long j = this.LIZIZ;
                        if (j == 0 && this.LIZJ == Long.MAX_VALUE) {
                            "startTime and endTime not exists, please check config".toString();
                            throw new IllegalStateException("startTime and endTime not exists, please check config");
                        }
                        if (j < this.LIZJ) {
                            long jLIZ = this.LIZLLL.LIZ();
                            currentState.put("current_ts", String.valueOf(jLIZ));
                            long j2 = this.LIZIZ;
                            if (jLIZ < this.LIZJ && j2 <= jLIZ) {
                                return true;
                            }
                            return false;
                        }
                        "startTime must less than endTime, please check config".toString();
                        throw new IllegalStateException("startTime must less than endTime, please check config");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        Intrinsics.checkNotNullParameter(c1f5h, "timeProvider");
                        this.LIZIZ = jOptLong;
                        this.LIZJ = jOptLong2;
                        this.LIZLLL = c1f5h;
                    }
                };
            }
        });
        c2305161F4t.LIZ(3, new InterfaceC938040aPP() { // from class: X.0aPN
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
            @Override // X.InterfaceC938040aPP
            public final AbstractC2302801EyB LIZ(JSONObject json) {
                ?? EmptyList;
                Intrinsics.checkNotNullParameter(json, "json");
                JSONArray jSONArrayOptJSONArray = json.optJSONArray("blockKeys");
                if (jSONArrayOptJSONArray != null) {
                    EmptyList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        EmptyList.add(string);
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                return new BlockStateStrategy(EmptyList);
            }
        });
        C659730PnU c659730PnU = new C659730PnU();
        GeckoCDNCacheInterceptor geckoCDNCacheInterceptor = new GeckoCDNCacheInterceptor(c659730PnU, c2305161F4t, new C1F5A() { // from class: X.1C0P
            @Override // X.C1F5A
            public final C1C0R restore() {
                Object objCreateFailure;
                boolean z = false;
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(((IMiddleWareHostContext) com.bytedance.android.live.utility.ServiceManager.LJIIJ(IMiddleWareHostContext.class)).context(), "webcast_redirect", 0);
                String string = sharedPreferences.getString("redirect_rules", "");
                if (string == null || string.length() == 0) {
                    z = true;
                }
                Object obj = null;
                if (z) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("raw");
                    String strOptString = jSONObject.optString("version");
                    Intrinsics.checkNotNull(jSONObjectOptJSONObject);
                    objCreateFailure = new C1C0R(jSONObjectOptJSONObject, strOptString);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.sc.im.ge.web72", "res7", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    sharedPreferences.edit().remove("redirect_rules").apply();
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                return (C1C0R) obj;
            }

            @Override // X.C1F5A
            public final void LIZ(C1C0R spec) throws JSONException {
                SharedPreferences.Editor editorEdit;
                SharedPreferences.Editor editorPutString;
                Intrinsics.checkNotNullParameter(spec, "spec");
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(((IMiddleWareHostContext) com.bytedance.android.live.utility.ServiceManager.LJIIJ(IMiddleWareHostContext.class)).context(), "webcast_redirect", 0);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("raw", spec.LIZ);
                String str = spec.LIZIZ;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("version", str);
                if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("redirect_rules", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) != null) {
                    editorPutString.apply();
                }
            }
        });
        if (Intrinsics.areEqual(new SSettingKey<Boolean>() { // from class: X.0OlC
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue(), Boolean.TRUE)) {
            ALogger.i("test_live_luck", "not depend");
        } else {
            ALogger.i("test_live_luck", "depend");
            c1f5c.LIZ(new C1F5L(c2305161F4t));
        }
        c1f5c.LIZ(geckoCDNCacheInterceptor);
        c1f5c.LIZ(new C1F58() { // from class: X.1F55
            @Override // X.C1F58
            public final void LIZIZ(WebcastRedirectReportInfo reportInfo, C1F5J info, Function3 fail, Function1 success) {
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(reportInfo, "reportInfo");
                Intrinsics.checkNotNullParameter(success, "success");
                Intrinsics.checkNotNullParameter(fail, "fail");
                reportInfo.LIZ("schema_source", "setting");
                Map<String, ? extends String> value = SCHEMA_ENTRY.INSTANCE.getValue();
                String str = value.get(info.LIZIZ);
                if (str != null) {
                    reportInfo.LIZ("get_type", "local");
                    success.invoke(new C1919380zwD(str));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("webcast settings has ");
                sb.append(value.size());
                sb.append(" rules");
                fail.invoke(1001, StringBuilderCache.release(sb), Boolean.FALSE);
            }
        });
        Object value = geckoCDNCacheInterceptor.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c1f5c.LIZ(new C1F59(c659730PnU, c2305161F4t, (AbstractC1633080sUR) value));
        RedirectPollHelper.LIZLLL = geckoCDNCacheInterceptor;
        c1f5c.LIZ(new C1F58() { // from class: X.1F57
            @Override // X.C1F58
            public final void LIZIZ(WebcastRedirectReportInfo reportInfo, C1F5J info, Function3 fail, Function1 success) {
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(reportInfo, "reportInfo");
                Intrinsics.checkNotNullParameter(success, "success");
                Intrinsics.checkNotNullParameter(fail, "fail");
                reportInfo.LIZ("schema_source", "default");
                String str = info.LJ;
                if (str != null) {
                    String host = Uri.parse(str).getHost();
                    if (TextUtils.equals(host, "webcast_lynxview") || TextUtils.equals(host, "webcast_webview")) {
                        reportInfo.LIZ("get_type", "default");
                        success.invoke(new C1919380zwD(str));
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("default schema ");
                sb.append(info.LJ);
                fail.invoke(1001, StringBuilderCache.release(sb), Boolean.FALSE);
            }
        });
        c1f5c.LIZ.add(new C1F58() { // from class: X.1F56
            @Override // X.C1F58
            public final void LIZIZ(WebcastRedirectReportInfo reportInfo, C1F5J info, Function3 fail, Function1 success) {
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(reportInfo, "reportInfo");
                Intrinsics.checkNotNullParameter(success, "success");
                Intrinsics.checkNotNullParameter(fail, "fail");
                reportInfo.LIZ("schema_source", "unknown");
                fail.invoke(1001, "", Boolean.TRUE);
            }
        });
        return new WebcastRedirect(c1f5c.LIZ, c1f5c.LIZJ, c1f5c.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        Context contextLIZIZ = C765500Tth.LIZIZ();
        String strValueOf = String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ());
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        String effectSDKVer = VESDK.getEffectSDKVer();
        C2268221DjV.LIZ().getApplicationService().getClass();
        NLEModelDownloaderParams nLEModelDownloaderParams = new NLEModelDownloaderParams(strValueOf, strLIZIZ, effectSDKVer, TeaAgent.getServerDeviceId(), Build.MODEL, TemplateFilesManager.LIZIZ(contextLIZIZ, TemplateFilesManager.Directory.EFFECT_MANAGER), "https://effect.snssdk.com", TemplateFilesManager.LIZIZ(contextLIZIZ, TemplateFilesManager.Directory.EFFECT_MANAGER_MODEL), "https://lv-api-hl.ulikecam.com", TemplateFilesManager.LIZIZ(contextLIZIZ, TemplateFilesManager.Directory.ARTIST_CACHE), TemplateFilesManager.LIZIZ(contextLIZIZ, TemplateFilesManager.Directory.IMUSE_CACHE), "https://creativecloud.bytedance.net/download");
        nLEModelDownloaderParams.LIZIZ(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZJ());
        nLEModelDownloaderParams.LIZJ(String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ()));
        nLEModelDownloaderParams.LIZLLL(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ());
        return nLEModelDownloaderParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$315(kotlin.jvm.internal.AFLambdaS348S0000000_50 r9) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS348S0000000_50.invoke$315(kotlin.jvm.internal.AFLambdaS348S0000000_50):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        int iIntValue10;
        int iIntValue11;
        HomePageTabDotSizeV2ExpProxy homePageTabDotSizeV2ExpProxy = HomePageTabDotSizeV2ExpProxy.LIZ;
        C1FK1[] c1fk1Arr = (C1FK1[]) HomePageTabDotSizeV2ExpProxy.LIZIZ.getValue();
        if (c1fk1Arr != null && c1fk1Arr.length != 0) {
            for (C1FK1 c1fk1 : c1fk1Arr) {
                if (!Intrinsics.areEqual(c1fk1.LJIJ(), Boolean.TRUE)) {
                    return Boolean.FALSE;
                }
                Float fLJ = c1fk1.LJ();
                if (fLJ != null) {
                    float fFloatValue = fLJ.floatValue();
                    if (fFloatValue >= 7.0f && fFloatValue <= 11.0f) {
                        Float fLJIIIZ = c1fk1.LJIIIZ();
                        if (fLJIIIZ != null) {
                            float fFloatValue2 = fLJIIIZ.floatValue();
                            if (fFloatValue2 >= 14.0f && fFloatValue2 <= 24.0f) {
                                Float fLJII = c1fk1.LJII();
                                if (fLJII != null) {
                                    float fFloatValue3 = fLJII.floatValue();
                                    if (fFloatValue3 >= 9.0f && fFloatValue3 <= 16.0f) {
                                        Float fLJIILL = c1fk1.LJIILL();
                                        if (fLJIILL != null) {
                                            float fFloatValue4 = fLJIILL.floatValue();
                                            if (fFloatValue4 >= 14.0f && fFloatValue4 <= 24.0f) {
                                                Float fLJIIJJI = c1fk1.LJIIJJI();
                                                if (fLJIIJJI != null) {
                                                    float fFloatValue5 = fLJIIJJI.floatValue();
                                                    if (fFloatValue5 >= 9.0f && fFloatValue5 <= 13.0f) {
                                                        Float fLJIIL = c1fk1.LJIIL();
                                                        if (fLJIIL != null) {
                                                            float fFloatValue6 = fLJIIL.floatValue();
                                                            if (fFloatValue6 >= 3.0f && fFloatValue6 <= 8.0f) {
                                                                Float fLJIIIIZZ = c1fk1.LJIIIIZZ();
                                                                if (fLJIIIIZZ != null) {
                                                                    float fFloatValue7 = fLJIIIIZZ.floatValue();
                                                                    if (fFloatValue7 >= 3.0f && fFloatValue7 <= 8.0f) {
                                                                        Float fLIZ = c1fk1.LIZ();
                                                                        if (fLIZ != null) {
                                                                            float fFloatValue8 = fLIZ.floatValue();
                                                                            if (fFloatValue8 >= 24.0f && fFloatValue8 <= 40.0f) {
                                                                                Integer numLIZLLL = c1fk1.LIZLLL();
                                                                                if (numLIZLLL != null) {
                                                                                    iIntValue = numLIZLLL.intValue();
                                                                                    if (iIntValue >= 0) {
                                                                                    }
                                                                                    return Boolean.FALSE;
                                                                                }
                                                                                iIntValue = 0;
                                                                                if (iIntValue <= 2) {
                                                                                    Integer numLIZJ = c1fk1.LIZJ();
                                                                                    if (numLIZJ != null && ((iIntValue11 = numLIZJ.intValue()) < 0 || iIntValue11 > 2)) {
                                                                                        return Boolean.FALSE;
                                                                                    }
                                                                                    Integer numLJI = c1fk1.LJI();
                                                                                    if (numLJI != null && (iIntValue2 = numLJI.intValue()) >= 4 && iIntValue2 <= 12) {
                                                                                        Integer numLJFF = c1fk1.LJFF();
                                                                                        if (numLJFF != null && (iIntValue3 = numLJFF.intValue()) >= 4 && iIntValue3 <= 12) {
                                                                                            Integer numLJIILJJIL = c1fk1.LJIILJJIL();
                                                                                            if (numLJIILJJIL != null && (iIntValue4 = numLJIILJJIL.intValue()) >= 22 && iIntValue4 <= 32) {
                                                                                                Integer numLJIILIIL = c1fk1.LJIILIIL();
                                                                                                if (numLJIILIIL != null && (iIntValue5 = numLJIILIIL.intValue()) >= 40 && iIntValue5 <= 60) {
                                                                                                    Float fLIZIZ = c1fk1.LIZIZ();
                                                                                                    if (fLIZIZ != null) {
                                                                                                        float fFloatValue9 = fLIZIZ.floatValue();
                                                                                                        if (fFloatValue9 >= 12.0f && fFloatValue9 <= 21.0f) {
                                                                                                            Integer numLJIJI = c1fk1.LJIJI();
                                                                                                            if (numLJIJI != null && (iIntValue6 = numLJIJI.intValue()) >= 7 && iIntValue6 <= 9) {
                                                                                                                Integer numLJIJJ = c1fk1.LJIJJ();
                                                                                                                if (numLJIJJ != null && (iIntValue7 = numLJIJJ.intValue()) >= 9 && iIntValue7 <= 12) {
                                                                                                                    Integer numLJIJJLI = c1fk1.LJIJJLI();
                                                                                                                    if (numLJIJJLI != null && (iIntValue8 = numLJIJJLI.intValue()) >= 14 && iIntValue8 <= 18) {
                                                                                                                        Integer numLJIL = c1fk1.LJIL();
                                                                                                                        if (numLJIL != null && (iIntValue9 = numLJIL.intValue()) >= 9 && iIntValue9 <= 11) {
                                                                                                                            Integer numLJJ = c1fk1.LJJ();
                                                                                                                            if (numLJJ == null || (iIntValue10 = numLJJ.intValue()) < 14 || iIntValue10 > 18) {
                                                                                                                                return Boolean.FALSE;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return Boolean.FALSE;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return Boolean.FALSE;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return Boolean.FALSE;
                                                                                                                }
                                                                                                            } else {
                                                                                                                return Boolean.FALSE;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    return Boolean.FALSE;
                                                                                                }
                                                                                                return Boolean.FALSE;
                                                                                            }
                                                                                            return Boolean.FALSE;
                                                                                        }
                                                                                        return Boolean.FALSE;
                                                                                    }
                                                                                    return Boolean.FALSE;
                                                                                }
                                                                                return Boolean.FALSE;
                                                                            }
                                                                        }
                                                                        return Boolean.FALSE;
                                                                    }
                                                                }
                                                                return Boolean.FALSE;
                                                            }
                                                        }
                                                        return Boolean.FALSE;
                                                    }
                                                }
                                                return Boolean.FALSE;
                                            }
                                        }
                                        return Boolean.FALSE;
                                    }
                                }
                                return Boolean.FALSE;
                            }
                        }
                        return Boolean.FALSE;
                    }
                }
                return Boolean.FALSE;
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) {
        final IMusicSettingConfig.Builder builder = new IMusicSettingConfig.Builder();
        AFLambdaS348S0000000_50 aFLambdaS348S0000000_502 = get$arr$(645);
        Intrinsics.checkNotNullParameter(aFLambdaS348S0000000_502, "boolean");
        builder.LJIIIIZZ = aFLambdaS348S0000000_502;
        Intrinsics.checkNotNullParameter(get$arr$(646), "enable");
        MusicExternalServiceImpl$settingConfig$2$3 enable = (MusicExternalServiceImpl$settingConfig$2$3) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl$settingConfig$2$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean zBooleanValue;
                try {
                    Boolean shieldMusicSdk = C01Z8.LIZIZ.LIZ.getShieldMusicSdk();
                    Intrinsics.checkNotNull(shieldMusicSdk);
                    zBooleanValue = shieldMusicSdk.booleanValue();
                } catch (NullValueException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.MusicExternalServiceImpl$settingConfig$2$3", "inv1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                    zBooleanValue = false;
                }
                return Boolean.valueOf(zBooleanValue);
            }
        };
        Intrinsics.checkNotNullParameter(enable, "enable");
        builder.LJI = enable;
        AFLambdaS348S0000000_50 debug = get$arr$(647);
        Intrinsics.checkNotNullParameter(debug, "debug");
        builder.LJII = debug;
        AFLambdaS323S0000000_25 strategy = AFLambdaS323S0000000_25.get$arr$(524);
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        builder.LJIIIZ = strategy;
        AFLambdaS348S0000000_50 enable2 = get$arr$(648);
        Intrinsics.checkNotNullParameter(enable2, "enable");
        builder.LJ = enable2;
        AFLambdaS348S0000000_50 enable3 = get$arr$(649);
        Intrinsics.checkNotNullParameter(enable3, "enable");
        builder.LJFF = enable3;
        Intrinsics.checkNotNullParameter(get$arr$(650), "enable");
        AFLambdaS335S0000000_37 aFLambdaS335S0000000_37 = AFLambdaS335S0000000_37.get$arr$(722);
        Intrinsics.checkNotNullParameter(aFLambdaS335S0000000_37, "boolean");
        builder.LJIIJ = aFLambdaS335S0000000_37;
        AFLambdaS348S0000000_50 aFLambdaS348S0000000_503 = get$arr$(642);
        Intrinsics.checkNotNullParameter(aFLambdaS348S0000000_503, "boolean");
        builder.LJIIL = aFLambdaS348S0000000_503;
        AFLambdaS319S0000000_21 musicFaqSchema = AFLambdaS319S0000000_21.get$arr$(583);
        Intrinsics.checkNotNullParameter(musicFaqSchema, "musicFaqSchema");
        builder.LJIIJJI = musicFaqSchema;
        MusicExternalServiceImpl$settingConfig$2$12 size = (MusicExternalServiceImpl$settingConfig$2$12) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl$settingConfig$2$12
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = 31457279;
                try {
                    intValue = SettingsManager.getInstance().getIntValue("music_preload_size_videocache", 31457279);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.set1.mus87", "gsi", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                return Integer.valueOf(intValue);
            }
        };
        Intrinsics.checkNotNullParameter(size, "size");
        builder.LIZ = size;
        Intrinsics.checkNotNullParameter(AFLambdaS323S0000000_25.get$arr$(523), "size");
        Intrinsics.checkNotNullParameter((MusicExternalServiceImpl$settingConfig$2$14) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl$settingConfig$2$14
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Boolean aiMusicBackupStrategy = C01Z8.LIZIZ.LIZ.getAiMusicBackupStrategy();
                Intrinsics.checkNotNullExpressionValue(aiMusicBackupStrategy, "getAiMusicBackupStrategy(...)");
                return aiMusicBackupStrategy;
            }
        }, "enable");
        AFLambdaS348S0000000_50 enable4 = get$arr$(643);
        Intrinsics.checkNotNullParameter(enable4, "enable");
        builder.LIZJ = enable4;
        AFLambdaS348S0000000_50 enable5 = get$arr$(644);
        Intrinsics.checkNotNullParameter(enable5, "enable");
        builder.LIZLLL = enable5;
        Intrinsics.checkNotNullParameter(AFLambdaS335S0000000_37.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W), "boolean");
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(351);
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "boolean");
        builder.LJIILIIL = aFLambdaS315S0000000_17;
        AFLambdaS335S0000000_37 aFLambdaS335S0000000_372 = AFLambdaS335S0000000_37.get$arr$(721);
        Intrinsics.checkNotNullParameter(aFLambdaS335S0000000_372, "switch");
        builder.LIZIZ = aFLambdaS335S0000000_372;
        return new IMusicSettingConfig() { // from class: X.1EvT
            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LIZJ() {
                return builder.LIZIZ.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LIZLLL() {
                return builder.LJFF.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJ() {
                return builder.LJIIIIZZ.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJFF() {
                return builder.LJIIL.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJI() {
                return builder.LJI.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final int LJII() {
                return builder.LJIIIZ.invoke().intValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJIIIIZZ() {
                return builder.LIZJ.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final String LJIIIZ() {
                return builder.LJIIJJI.invoke();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJIIJ() {
                return builder.LJ.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final int LJIIJJI() {
                return builder.LIZ.invoke().intValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJIIL() {
                return builder.LJIILIIL.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJIILIIL() {
                return builder.LIZLLL.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean isDebug() {
                return builder.LJII.invoke().booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean isNeedToSwitchToHttps() {
                return builder.LJIIJ.invoke().booleanValue();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50) throws UnsupportedEncodingException {
        Long longOrNull;
        long j;
        BigInteger bigIntegerAdd;
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = CreativeMonitorDowngradeConfig.LIZ;
        CreativeMonitorSampleModel creativeMonitorSampleModel = (CreativeMonitorSampleModel) aBManager.getValueSafely(true, "creative_monitor_sample_config", 31744, CreativeMonitorSampleModel.class, null);
        Long lValueOf = null;
        if (creativeMonitorSampleModel == null) {
            ToolsLogUtil.i(C0RK8.LIZIZ, "Null CreativeMonitorDowngradeConfig");
            return null;
        }
        C2268221DjV.LIZ().getApplicationService().getClass();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(serverDeviceId);
        } else {
            longOrNull = null;
        }
        if (longOrNull == null) {
            ToolsLogUtil.i(C0RK8.LIZIZ, "Null did");
            return null;
        }
        HashSet hashSet = new HashSet();
        Keva repo = Keva.getRepo("CREATIVE_DID_TEA_HASH_KEVA");
        String string = repo.getString("CREATIVE_DID_TEA_HASH_KEVA", null);
        if (string != null) {
            lValueOf = StringsKt__StringNumberConversionsKt.toLongOrNull(string);
        }
        if (lValueOf == null) {
            int iLIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
            StringBuilder sb = new StringBuilder();
            sb.append(iLIZ);
            sb.append(':');
            sb.append(longOrNull);
            String string2 = sb.toString();
            if (string2 == null) {
                string2 = "NULL";
            }
            C2318471FiM.LIZIZ.getClass();
            try {
                byte[] bytes = string2.getBytes("UTF-8");
                int length = bytes.length;
                long jLIZJ = -7286425919675154353L;
                if (length <= 32) {
                    if (length <= 16) {
                        int length2 = bytes.length;
                        if (length2 >= 8) {
                            long j2 = (length2 * 2) - 7286425919675154353L;
                            long jLIZIZ = C2318471FiM.LIZIZ(0, bytes) - 7286425919675154353L;
                            long jLIZIZ2 = C2318471FiM.LIZIZ(length2 - 8, bytes);
                            long jLIZLLL = (C2318471FiM.LIZLLL(37, jLIZIZ2) * j2) + jLIZIZ;
                            long jLIZLLL2 = (C2318471FiM.LIZLLL(25, jLIZIZ) + jLIZIZ2) * j2;
                            long j3 = (jLIZLLL ^ jLIZLLL2) * j2;
                            long j4 = ((j3 ^ (j3 >>> 47)) ^ jLIZLLL2) * j2;
                            jLIZJ = (j4 ^ (j4 >>> 47)) * j2;
                        } else if (length2 >= 4) {
                            long j5 = (length2 * 2) - 7286425919675154353L;
                            long jLIZ = C2318471FiM.LIZ(length2 - 4, bytes) & 4294967295L;
                            long jLIZ2 = ((length2 + ((C2318471FiM.LIZ(0, bytes) & 4294967295L) << 3)) ^ jLIZ) * j5;
                            long j6 = (jLIZ ^ (jLIZ2 ^ (jLIZ2 >>> 47))) * j5;
                            jLIZJ = (j6 ^ (j6 >>> 47)) * j5;
                        } else if (length2 > 0) {
                            int i = bytes[0] & 255;
                            int i2 = bytes[length2 >>> 1] & 255;
                            long j7 = ((length2 + ((bytes[length2 - 1] & 255) << 2)) * (-4348849565147123417L)) ^ ((i + (i2 << 8)) * (-7286425919675154353L));
                            jLIZJ = (-7286425919675154353L) * (j7 ^ (j7 >>> 47));
                        }
                    } else {
                        int length3 = bytes.length;
                        long j8 = (length3 * 2) - 7286425919675154353L;
                        long jLIZIZ3 = C2318471FiM.LIZIZ(0, bytes) * (-5435081209227447693L);
                        long jLIZIZ4 = C2318471FiM.LIZIZ(8, bytes);
                        long jLIZIZ5 = C2318471FiM.LIZIZ(length3 - 8, bytes) * j8;
                        long jLIZLLL3 = C2318471FiM.LIZLLL(43, jLIZIZ3 + jLIZIZ4) + C2318471FiM.LIZLLL(30, jLIZIZ5) + (C2318471FiM.LIZIZ(length3 - 16, bytes) * (-7286425919675154353L));
                        long jLIZLLL4 = jLIZIZ5 + jLIZIZ3 + C2318471FiM.LIZLLL(18, jLIZIZ4 - 7286425919675154353L);
                        long j9 = (jLIZLLL3 ^ jLIZLLL4) * j8;
                        long j10 = ((j9 ^ (j9 >>> 47)) ^ jLIZLLL4) * j8;
                        jLIZJ = (j10 ^ (j10 >>> 47)) * j8;
                    }
                } else if (length <= 64) {
                    int length4 = bytes.length;
                    long j11 = (length4 * 2) - 7286425919675154353L;
                    long jLIZIZ6 = C2318471FiM.LIZIZ(0, bytes) * (-7286425919675154353L);
                    long jLIZIZ7 = C2318471FiM.LIZIZ(8, bytes);
                    long jLIZIZ8 = C2318471FiM.LIZIZ(length4 - 24, bytes);
                    long jLIZIZ9 = C2318471FiM.LIZIZ(length4 - 32, bytes);
                    long jLIZIZ10 = C2318471FiM.LIZIZ(16, bytes) * (-7286425919675154353L);
                    long jLIZIZ11 = C2318471FiM.LIZIZ(24, bytes) * 9;
                    long jLIZIZ12 = C2318471FiM.LIZIZ(length4 - 8, bytes);
                    long jLIZIZ13 = C2318471FiM.LIZIZ(length4 - 16, bytes) * j11;
                    long j12 = jLIZIZ6 + jLIZIZ12;
                    long jLIZLLL5 = C2318471FiM.LIZLLL(43, j12) + ((C2318471FiM.LIZLLL(30, jLIZIZ7) + jLIZIZ8) * 9);
                    long j13 = (j12 ^ jLIZIZ9) + jLIZIZ11 + 1;
                    long jReverseBytes = Long.reverseBytes((jLIZLLL5 + j13) * j11) + jLIZIZ13;
                    long j14 = jLIZIZ10 + jLIZIZ11;
                    long jLIZLLL6 = C2318471FiM.LIZLLL(42, j14) + jLIZIZ8;
                    long j15 = j14 + jLIZIZ8;
                    long jReverseBytes2 = ((j15 + Long.reverseBytes(((jLIZLLL6 + j15) * j11) + ((Long.reverseBytes((j13 + jReverseBytes) * j11) + jLIZIZ12) * j11)) + jLIZIZ7) * j11) + jLIZIZ9 + jLIZIZ13;
                    long j16 = (jReverseBytes2 >>> 47) ^ jReverseBytes2;
                    Long.signum(j16);
                    jLIZJ = (j16 * j11) + jLIZLLL6;
                } else {
                    long jLIZIZ14 = C2318471FiM.LIZIZ(length - 40, bytes);
                    long jLIZIZ15 = C2318471FiM.LIZIZ(length - 16, bytes) + C2318471FiM.LIZIZ(length - 56, bytes);
                    long j17 = length;
                    long jLIZJ2 = C2318471FiM.LIZJ(C2318471FiM.LIZIZ(length - 48, bytes) + j17, C2318471FiM.LIZIZ(length - 24, bytes));
                    C2318491FiO c2318491FiOLJ = C2318471FiM.LJ(length - 64, j17, jLIZJ2, bytes);
                    C2318491FiO c2318491FiOLJ2 = C2318471FiM.LJ(length - 32, jLIZIZ15 - 5435081209227447693L, jLIZIZ14, bytes);
                    long jLIZIZ16 = (jLIZIZ14 * (-5435081209227447693L)) + C2318471FiM.LIZIZ(0, bytes);
                    int i3 = (length - 1) & (-64);
                    int i4 = 0;
                    while (true) {
                        long jLIZLLL7 = C2318471FiM.LIZLLL(37, jLIZIZ16 + jLIZIZ15 + c2318491FiOLJ.LIZ + C2318471FiM.LIZIZ(i4 + 8, bytes)) * (-5435081209227447693L);
                        long jLIZLLL8 = C2318471FiM.LIZLLL(42, jLIZIZ15 + c2318491FiOLJ.LIZIZ + C2318471FiM.LIZIZ(i4 + 48, bytes)) * (-5435081209227447693L);
                        j = jLIZLLL7 ^ c2318491FiOLJ2.LIZIZ;
                        jLIZIZ15 = jLIZLLL8 + c2318491FiOLJ.LIZ + C2318471FiM.LIZIZ(i4 + 40, bytes);
                        jLIZIZ16 = C2318471FiM.LIZLLL(33, jLIZJ2 + c2318491FiOLJ2.LIZ) * (-5435081209227447693L);
                        c2318491FiOLJ = C2318471FiM.LJ(i4, c2318491FiOLJ.LIZIZ * (-5435081209227447693L), c2318491FiOLJ2.LIZ + j, bytes);
                        c2318491FiOLJ2 = C2318471FiM.LJ(i4 + 32, jLIZIZ16 + c2318491FiOLJ2.LIZIZ, jLIZIZ15 + C2318471FiM.LIZIZ(i4 + 16, bytes), bytes);
                        i4 += 64;
                        i3 -= 64;
                        if (i3 == 0) {
                            break;
                        }
                        jLIZJ2 = j;
                    }
                    long jLIZJ3 = C2318471FiM.LIZJ(c2318491FiOLJ.LIZ, c2318491FiOLJ2.LIZ);
                    long j18 = jLIZIZ15 ^ (jLIZIZ15 >>> 47);
                    Long.signum(j18);
                    jLIZJ = C2318471FiM.LIZJ(jLIZJ3 + (j18 * (-5435081209227447693L)) + j, C2318471FiM.LIZJ(c2318491FiOLJ.LIZIZ, c2318491FiOLJ2.LIZIZ) + jLIZIZ16);
                }
                if (jLIZJ >= 0) {
                    bigIntegerAdd = BigInteger.valueOf(jLIZJ);
                } else {
                    bigIntegerAdd = BigInteger.valueOf(jLIZJ & Long.MAX_VALUE).add(BigInteger.valueOf(Long.MAX_VALUE)).add(BigInteger.valueOf(1L));
                }
                lValueOf = Long.valueOf(bigIntegerAdd.longValue() >>> 32);
                repo.storeLong("CREATIVE_DID_TEA_HASH_KEVA", lValueOf.longValue());
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mon.dow5.cit1", "con1str7utf8", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        Lazy lazy2 = CreativeMonitorDowngradeConfig.LIZ;
        CreativeMonitorDowngradeConfig.LIZIZ = lValueOf;
        Iterator<SampleMobs> it = creativeMonitorSampleModel.getSamples().iterator();
        while (it.hasNext()) {
            SampleMobs next = it.next();
            if (next.getSample() < 1.0f && (next.getSample() <= 0.0f || lValueOf.longValue() % ((long) (1 / next.getSample())) != 0)) {
                hashSet.addAll(next.getMobs());
            }
        }
        return hashSet;
    }
}
