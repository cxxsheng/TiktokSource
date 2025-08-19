package kotlin.jvm.internal;

import X.C0IQV;
import X.C0IR2;
import X.C0IR8;
import X.C0ISL;
import X.C0IT6;
import X.C0ITB;
import X.C0ITC;
import X.C0IVE;
import X.C0IVF;
import X.C0IVG;
import X.C0IVJ;
import X.C0J6A;
import X.C0JB4;
import X.C0JHD;
import X.C0JHE;
import X.C0JHF;
import X.C0JHG;
import X.C0JHJ;
import X.C0JJZ;
import X.C1181120gjT;
import X.C1246500iQv;
import X.C1796540wk5;
import X.C2300161Etv;
import X.C2300191Ety;
import X.C470560IQp;
import X.C471510IUg;
import X.C472780IZd;
import X.C473910IbS;
import X.C474980IdB;
import X.C475210IdY;
import X.C477680IhX;
import X.C477740Ihd;
import X.C479390IkI;
import X.C483300Iqb;
import X.C484380IsL;
import X.C484420IsP;
import X.C484690Isq;
import X.C485020ItN;
import X.C485420Iu1;
import X.C486520Ivn;
import X.C486530Ivo;
import X.C489790J2o;
import X.C489900J2z;
import X.C493640JHj;
import X.C494070JJa;
import X.C494080JJb;
import X.C494090JJc;
import X.HandlerC471490IUe;
import X.HandlerC980103lc;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Telephony;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.webkit.WebView;
import androidx.collection.RenamedArraySet;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility;
import com.byted.mgl.minigame.merge.service.impl.internal.delegate.DelegateIpc;
import com.bytedance.android.interact_game.params_convert.ParamsCoverTerFactory;
import com.bytedance.bdp.app.interactgame.core.InteractGameContextCreator;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXService;
import com.bytedance.bdp.app.interactgame.process.ipc.host.InteractHostProcessProviderImpl;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.app.interactgame.util.InteractStartUpModeHelper;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppStartUpABHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.cloudsync.MainCloudSyncProvider;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextCreator;
import com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventListenerIpc;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySDKLazyLoadAB;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.GamePluginConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.PlayLetPluginAb;
import com.bytedance.bdp.app.miniapp.pkg.app.ReusePkgManager;
import com.bytedance.bdp.app.miniapp.pkg.preload.ForcePreloadManager;
import com.bytedance.bdp.app.miniapp.pkg.requester.IpcRequestUtils;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderSettingsHelper;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewConfig;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.FollowService;
import com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberService;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.CheckSessionError;
import com.bytedance.bdp.app.miniapp.se.contextservice.ui.InteractionBarService;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.account.GetIdentityInfoApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CallContainerApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudDownloadFileApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudUploadFileApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CreateCloudSocketTaskSyncApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CreateInnerGatewayRequestApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.im.AuthorizePrivateMessageApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.IndustryUniversalCallApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerCheckFollowAwemeStateApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerFollowAwemeUserApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.live.LiveMountApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.CheckFollowAwemeStateApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.FollowAwemeUserApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.OpenAwemeUserProfileApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.follow.ApiCheckFollowStateHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.RequestSchemaPaymentApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.RequestWXH5PaymentApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.security.ApiCheckSensitiveWordHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.security.ApiControlStrategyDataChangeHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.video.BdpPublishVideoConfig;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.account.AccountInfoIpcProviderImpl;
import com.bytedance.bdp.appbase.address.conetextservice.AddressService;
import com.bytedance.bdp.appbase.address.conetextservice.entity.ChooseAddressEntity;
import com.bytedance.bdp.appbase.address.conetextservice.entity.ChooseAddressError;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.abtest.BdpAbTestService;
import com.bytedance.bdp.appbase.base.bdptask.BdpEnvVarUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.event.CallHostEventImpl;
import com.bytedance.bdp.appbase.base.event.ICallHostEvent;
import com.bytedance.bdp.appbase.base.info.CallHostInfoImpl;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.base.log.diagnose.DiagnoseSettings;
import com.bytedance.bdp.appbase.base.log.diagnose.LogOperator;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.base.thread.PlatformHandlerThread;
import com.bytedance.bdp.appbase.base.utils.MemoryUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ForeBackStrategyInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.LoginStatusInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil;
import com.bytedance.bdp.appbase.cpapi.impl.common.helper.BdpAnalysisAccessFieldFilter;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.bdp.appbase.launchoption.contextservice.entity.ColdLaunchOptionEntity;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.location.contextservice.entity.OpenLocationEntity;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.preconnect.PreConnectManager;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.appbase.service.protocol.api.CpApiStateService;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.bdp.appbase.service.protocol.im.ImService;
import com.bytedance.bdp.appbase.service.protocol.permission.BdpApiPermissionService;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.bdp.appbase.settings.BdpAppSettings;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.appbase.settings.MiniAppInitAb;
import com.bytedance.bdp.appbase.settings.ipc.MainSettingsProvider;
import com.bytedance.bdp.appbase.settingservice.IBdpSettingService;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager;
import com.bytedance.bdp.appbase.ui.toast.BdpExceptionPopupDetection;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.BdpBuildConstants;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.bdp.bdpbase.core.BdpBaseHostSettingsService;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.core.BdpTopApiOptAB;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.extention.BdpIPCCenter;
import com.bytedance.bdp.bdpbase.ipc.extention.MainDefaultIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.cpapi.impl.constant.legal.NetLegalConstant$SpecificDomain;
import com.bytedance.bdp.cpapi.impl.handler.media.image.BdpChooseImageHelper;
import com.bytedance.bdp.serviceapi.defaults.log.AppCommonService;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.GroupInfoCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RateAwemeOrderCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestLynxPaymentCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.kmp.basic_ability.KmpLaunchStage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.minigame.merge.app.miniapp.business.launch.startupmode.AppStartUpModeConfig;
import com.bytedance.minigame.merge.app.miniapp.core.MiniAppIniter;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameInitMgr;
import com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventListenerIpc;
import com.bytedance.minigame.merge.app.minigame.basic.util.MinigameMemoryDialogManager;
import com.bytedance.minigame.merge.app.minigame.live.module.custom.GLiveGameConfigHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.context.service.apt.cpapi.fetcher.CpapiContextServiceFetcher;
import com.bytedance.minigame.merge.appbase.context.service.apt.interactgame.fetcher.InteractGameContextServiceFetcher;
import com.bytedance.minigame.merge.appbase.context.service.apt.miniapp.fetcher.MiniappContextServiceFetcher;
import com.bytedance.minigame.merge.appbase.context.service.apt.miniprogram.fetcher.MiniprogramContextServiceFetcher;
import com.bytedance.minigame.merge.appbase.ipc.HostProcessHelper;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.fetcher.CpapiApiHandlerFetcher;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.fetcher.InteractGameApiHandlerFetcher;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.fetcher.MiniappApiHandlerFetcher;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.fetcher.MiniprogramApiHandlerFetcher;
import com.bytedance.minigame.nativegame.handler.CheckBindAwemeApiHandler;
import com.bytedance.minigame.webglgame.event.StarkWebGLEvent;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.StarkFontApiHandler;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.StarkPayApiHandler;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud.ScCloudHasRunCloudApiHandler;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud.ScCloudSendDataToCloudApiHandler;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud.ScCloudShowClientGame;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sonic.base.utils.Library;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.report.TMReportCache;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.bytedance.timonkit.Timon;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.unisus.bridge.UniBridge;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.V8Serializer;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager;
import com.bytedance.unisus.uniservice.settings.UnisusSettingsService;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.minigame.merge.miniapp.MiniGameCloudSettings;
import com.minigame.merge.miniapp.experiment.MiniGameUIExperiment;
import com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache;
import com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.process.manager.MiniGameViewAppXLaunchInfo;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.share.ShareScreenshotDialogHelper;
import com.minigame.merge.miniapp.util.SecurityMgAdCheatCheck;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.ViewNumberReporterAB;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryBringStrong;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECUncommonImageFormatSetting;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.ClientCtrAdjustSecondsAB;
import com.ss.android.ugc.aweme.discover.absettings.AddLifeLiveTabExp;
import com.ss.android.ugc.aweme.discover.absettings.scope.SearchMixTitleWrapOptConfig;
import com.ss.android.ugc.aweme.discover.absettings.scope.SearchMixTitleWrapOptExperiment;
import com.ss.android.ugc.aweme.experiment.DetailLoadLatestSetting;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.cache.experiment.ServerChooseUnConsumedScoreConfig;
import com.ss.android.ugc.aweme.helper.SearchRequestMonitorHelper;
import com.ss.android.ugc.aweme.im.abtest.LeaveChatBlackMsgTypeSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImInnerPushBlockListSetting;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.playlet.collect_guide.SeriesCollectGuideButtonBlacklistSettings;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager;
import com.ss.android.ugc.aweme.property.FilterToastShowText;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDoubleColumnEnterAlbumDetailAB;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchCardsWithDividerSettings;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchAutoPlayEventExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.ui.SensorHandler;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.tt.miniapp.DegradeStrategyConfig;
import com.tt.miniapp.MiniAppBaseInit;
import com.tt.miniapp.MiniAppPreloadDegradeBySceneOpt;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.PreTaskDefine;
import com.tt.miniapp.PreloadDegradeStrategy;
import com.tt.miniapp.ad.SplashAdConfigHelper;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.card.MiniAppCardIpcProvider;
import com.tt.miniapp.container.TranslucentHelper;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.event.commercialization.PageClassifyInfoReporter;
import com.tt.miniapp.game.IBdpAppXMiniGameViewService;
import com.tt.miniapp.kernel.WebKernelSwitcherLogic;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.manager.InnerDomainPreConnect;
import com.tt.miniapp.manager.basebundle.prettrequest.PreLocationConfig;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchVariableUtils;
import com.tt.miniapp.memory.ResidentMemoryManager;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.net.NetBusFlavor;
import com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl;
import com.tt.miniapp.page.HomePageSlideABHelper;
import com.tt.miniapp.permission.AuthorizeConfig;
import com.tt.miniapp.process.MainInnerFlavorIpcProviderImpl;
import com.tt.miniapp.process.bdpipc.host.CommonMainIpcProviderImpl;
import com.tt.miniapp.process.bdpipc.host.MainCustomIpcProviderImpl;
import com.tt.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateDrawAD;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateFlowAD;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateInterstitialAD;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateInvalid;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegatePay;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateRewardVideoAD;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateSplashAD;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateVideo;
import com.tt.miniapp.settings.data.MiniAppSettings;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.MiniGameSettings;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.settings.unisus.UnisusAppSettings;
import com.tt.miniapp.settings.unisus.UnisusMiniGameSettings;
import com.tt.miniapp.settings.unisus.UnisusSettingsProvider;
import com.tt.miniapp.subscribe.MiniAppSubscribeMessageService;
import com.tt.miniapp.tmatest.BaseBundleHotUpdateHelper;
import com.tt.miniapp.trust.BdpTrustService;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.util.GsonUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.webcore.WebPageCache;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.ad.video.VideoAdEarnCoinsBusiness;
import com.tt.miniapphost.hostmethod.BdpHostMethodIpcProviderImpl;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsService;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AFLambdaS307S0000000_11 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(652);
    public final int $t;

    public static AFLambdaS307S0000000_11 get$arr$(int i) {
        AFLambdaS307S0000000_11 aFLambdaS307S0000000_11 = (AFLambdaS307S0000000_11) arr$.get(i);
        if (aFLambdaS307S0000000_11 != null) {
            return aFLambdaS307S0000000_11;
        }
        arr$.compareAndSet(i, null, new AFLambdaS307S0000000_11(i));
        return (AFLambdaS307S0000000_11) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS307S0000000_11(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("clean_task_interval_time", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ParamsCoverTerFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_meta_request_dye_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C494080JJb();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_ttwebview_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new IApiHandlerFetcher() { // from class: X.1Eu7
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
                return Collections.emptyMap();
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final AbsApiHandler fetchApiHandler(final IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
                String apiName = apiInvokeInfo.getApiName();
                apiName.getClass();
                switch (apiName.hashCode()) {
                    case -2000671987:
                        if (!apiName.equals("innerCheckFollowAwemeState")) {
                            return null;
                        }
                        return new InnerCheckFollowAwemeStateApiHandler(iApiRuntime, C2300271Eu6.LJJJLL);
                    case -1978676430:
                        if (!apiName.equals("cloudUploadFile")) {
                            return null;
                        }
                        return new CloudUploadFileApiHandler(iApiRuntime, C2300271Eu6.LJJLIIIJILLIZJL);
                    case -1839641016:
                        if (!apiName.equals("getExtConfigSync")) {
                            return null;
                        }
                        return new AbstractC493690JHo(iApiRuntime, C2300271Eu6.LIZIZ) { // from class: X.0JHr
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsTwinApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0JHo
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        JSONObject jSONObjectOptJSONObject;
                                        C493700JHp c493700JHp = new C493700JHp(apiInvokeInfo2);
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        C493710JHq c493710JHq = new C493710JHq();
                                        String extJson = this.LIZ.getAppInfo().getExtJson();
                                        if (extJson != null) {
                                            try {
                                                jSONObjectOptJSONObject = new JSONObject(extJson).optJSONObject("ext");
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.extconfig.GetExtConfigTwinApiHandler", "hapi", "java/lang/Exception", ProfileManager.VERSION);
                                                BdpLogger.e(apiInvokeInfo2.getApiName(), "JSON params format error.");
                                            }
                                            if (jSONObjectOptJSONObject == null) {
                                                jSONObjectOptJSONObject = new JSONObject();
                                            }
                                        } else {
                                            jSONObjectOptJSONObject = new JSONObject();
                                        }
                                        Boolean bool = c493700JHp.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withFullExtInfo");
                                        if (bool.booleanValue()) {
                                            JSONObject extInfoJson = ((MiniProgramAppService) this.LIZ.getService(MiniProgramAppService.class)).getExtInfoJson();
                                            if (extInfoJson == null) {
                                                extInfoJson = new JSONObject();
                                            }
                                            c493710JHq.LIZ.put("fullExtInfo", extInfoJson);
                                        }
                                        c493710JHq.LIZ.put("extConfig", jSONObjectOptJSONObject);
                                        return buildOkResult(c493710JHq.LIZ);
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1833200172:
                        if (!apiName.equals("checkCalendarEvent")) {
                            return null;
                        }
                        return new AbstractC1802890wuK(iApiRuntime, C2300271Eu6.LJJJI) { // from class: X.0wuQ
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1824218617:
                        if (!apiName.equals("innerAuthorizePrivacyContract")) {
                            return null;
                        }
                        return new AbstractC1800460wqP(iApiRuntime, C2300271Eu6.LJJJJJ) { // from class: X.0wqO
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((UserPrivacyAgreementService) this.LIZ.getService(UserPrivacyAgreementService.class)).userAuthorize();
                                callbackOk();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1796610084:
                        if (!apiName.equals("shareVideo")) {
                            return null;
                        }
                        return new AbstractC1807240x1L(iApiRuntime, C2300271Eu6.LJ) { // from class: X.0x1Q
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0x1L
                                    public final BdpAppContext LIZ;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
                                    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
                                    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
                                    /* JADX WARN: Removed duplicated region for block: B:53:0x010d  */
                                    /* JADX WARN: Removed duplicated region for block: B:57:0x0123 A[LOOP:0: B:55:0x011d->B:57:0x0123, LOOP_END] */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x01cc  */
                                    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
                                    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.String] */
                                    /* JADX WARN: Type inference failed for: r0v2, types: [T, org.json.JSONObject] */
                                    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
                                    /* JADX WARN: Type inference failed for: r0v34, types: [T, org.json.JSONObject] */
                                    /* JADX WARN: Type inference failed for: r0v70, types: [T, org.json.JSONObject] */
                                    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r34) throws org.json.JSONException {
                                        /*
                                            Method dump skipped, instructions count: 542
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1807240x1L.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1735342434:
                        if (!apiName.equals("getPrivacySetting")) {
                            return null;
                        }
                        return new AbstractC1800350wqE(iApiRuntime, C2300271Eu6.LJJJJIZL) { // from class: X.0wqD
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                UserPrivacyAgreementService userPrivacyAgreementService = (UserPrivacyAgreementService) this.LIZ.getService(UserPrivacyAgreementService.class);
                                C1800370wqG c1800370wqG = new C1800370wqG();
                                c1800370wqG.LIZ.put("isAuthorized", Boolean.valueOf(userPrivacyAgreementService.isUserAuthorize()));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append((char) 12298);
                                sb.append(userPrivacyAgreementService.getPrivacyAgreementName());
                                sb.append((char) 12299);
                                c1800370wqG.LIZ.put("privacyContractName", StringBuilderCache.release(sb));
                                Set<Integer> scopesInPrivacyAgreement = userPrivacyAgreementService.getScopesInPrivacyAgreement();
                                JSONArray jSONArray = new JSONArray();
                                Iterator<T> it = scopesInPrivacyAgreement.iterator();
                                while (it.hasNext()) {
                                    jSONArray.put(((Number) it.next()).intValue());
                                }
                                c1800370wqG.LIZ.put("scopes", jSONArray);
                                c1800370wqG.LIZ.put("needPrivacyCheck", Boolean.valueOf(userPrivacyAgreementService.needAuthorization()));
                                callbackOk(c1800370wqG.LIZ);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1718432514:
                        if (!apiName.equals("showInteractionBar")) {
                            return null;
                        }
                        return new AbstractC489480J1j(iApiRuntime, C2300271Eu6.LJJLIIIJL) { // from class: X.0J1h
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((InteractionBarService) this.LIZ.getService(InteractionBarService.class)).showInteractionBar(new ResultCallback() { // from class: X.0J1f
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (Intrinsics.areEqual(extraMsg, "interaction bar is not available in this scene")) {
                                            C489460J1h c489460J1h = this.LIZ;
                                            c489460J1h.callbackData(ApiCallbackData.Builder.createFail(c489460J1h.getApiName(), "interaction bar is not available in this scene", 21100, 1, "D").build());
                                        } else if (Intrinsics.areEqual(extraMsg, "interaction bar has already been shown")) {
                                            C489460J1h c489460J1h2 = this.LIZ;
                                            c489460J1h2.callbackData(ApiCallbackData.Builder.createFail(c489460J1h2.getApiName(), "interaction bar has already been shown", 21101, 2, "D").build());
                                        } else {
                                            callbackUnknownError(extraMsg);
                                        }
                                    }
                                });
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1650151807:
                        if (!apiName.equals("openAwemeUserProfile")) {
                            return null;
                        }
                        return new OpenAwemeUserProfileApiHandler(iApiRuntime, C2300271Eu6.LJI);
                    case -1646016539:
                        if (!apiName.equals("shareAppMessage")) {
                            return null;
                        }
                        return new C1807280x1P(iApiRuntime, C2300271Eu6.LIZLLL);
                    case -1634612130:
                        if (!apiName.equals("videoMount")) {
                            return null;
                        }
                        return new C1807820x2H(iApiRuntime, C2300271Eu6.LJJLIL);
                    case -1605261470:
                        if (!apiName.equals("startFacialRecognitionVerify")) {
                            return null;
                        }
                        return new C493950JIo(iApiRuntime, C2300271Eu6.LJIIJJI);
                    case -1594782195:
                        if (!apiName.equals("getExtConfig")) {
                            return null;
                        }
                        return new AbstractC493690JHo(iApiRuntime, C2300271Eu6.LIZ) { // from class: X.0JHr
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsTwinApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0JHo
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                                    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        JSONObject jSONObjectOptJSONObject;
                                        C493700JHp c493700JHp = new C493700JHp(apiInvokeInfo2);
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        C493710JHq c493710JHq = new C493710JHq();
                                        String extJson = this.LIZ.getAppInfo().getExtJson();
                                        if (extJson != null) {
                                            try {
                                                jSONObjectOptJSONObject = new JSONObject(extJson).optJSONObject("ext");
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.extconfig.GetExtConfigTwinApiHandler", "hapi", "java/lang/Exception", ProfileManager.VERSION);
                                                BdpLogger.e(apiInvokeInfo2.getApiName(), "JSON params format error.");
                                            }
                                            if (jSONObjectOptJSONObject == null) {
                                                jSONObjectOptJSONObject = new JSONObject();
                                            }
                                        } else {
                                            jSONObjectOptJSONObject = new JSONObject();
                                        }
                                        Boolean bool = c493700JHp.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withFullExtInfo");
                                        if (bool.booleanValue()) {
                                            JSONObject extInfoJson = ((MiniProgramAppService) this.LIZ.getService(MiniProgramAppService.class)).getExtInfoJson();
                                            if (extInfoJson == null) {
                                                extInfoJson = new JSONObject();
                                            }
                                            c493710JHq.LIZ.put("fullExtInfo", extInfoJson);
                                        }
                                        c493710JHq.LIZ.put("extConfig", jSONObjectOptJSONObject);
                                        return buildOkResult(c493710JHq.LIZ);
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1351071995:
                        if (!apiName.equals("getUseDuration")) {
                            return null;
                        }
                        return new C0JJJ(iApiRuntime, C2300271Eu6.LJJJJLL) { // from class: X.0JJI
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                long useDuration = ((HostRelatedService) this.LIZ.getService(HostRelatedService.class)).getUseDuration();
                                if (useDuration != -1) {
                                    try {
                                        C0JJK c0jjk = new C0JJK();
                                        c0jjk.LIZ.put("duration", Long.valueOf(useDuration));
                                        callbackOk(c0jjk.LIZ);
                                        return;
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.inn3.get109", "hapi", "org/json/JSONException", ProfileManager.VERSION);
                                        callbackInternalError(e.toString());
                                        return;
                                    }
                                }
                                callbackFeatureNotSupport();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1350795927:
                        if (!apiName.equals("reportLocalExperimentalData")) {
                            return null;
                        }
                        return new C2225751BxC(iApiRuntime, C2300271Eu6.LJJJJLI);
                    case -1337695621:
                        if (!apiName.equals("_webviewGetPhoneNumber")) {
                            return null;
                        }
                        return new C485230Iti(iApiRuntime, C2300271Eu6.LJIJJLI);
                    case -1251560920:
                        if (!apiName.equals("getUserProfile")) {
                            return null;
                        }
                        return new C0J6X(iApiRuntime, C2300271Eu6.LJIJ) { // from class: X.0J6d
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1196745559:
                        if (!apiName.equals("requestWXH5Payment")) {
                            return null;
                        }
                        return new RequestWXH5PaymentApiHandler(iApiRuntime, C2300271Eu6.LJJLJLI);
                    case -1130568992:
                        if (!apiName.equals("joinAwemeConversation")) {
                            return null;
                        }
                        return new C496890JTw(iApiRuntime, C2300271Eu6.LJJIJIIJI);
                    case -1055945373:
                        if (!apiName.equals("showDouyinOpenAuth")) {
                            return null;
                        }
                        return new AbstractC1800540wqX(iApiRuntime, C2300271Eu6.LJIIIZ) { // from class: X.0wqZ
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -944833327:
                        if (!apiName.equals("followOfficialAccount")) {
                            return null;
                        }
                        return new C0JJ7(iApiRuntime, C2300271Eu6.LJJII) { // from class: X.0JJ5
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((FollowService) this.LIZ.getService(FollowService.class)).followOfficialAccount(new InterfaceC488110IyM() { // from class: X.0JJ6
                                    @Override // X.InterfaceC488110IyM
                                    public final void LIZ() {
                                        callbackInternalError("activity is null");
                                    }

                                    @Override // X.InterfaceC488110IyM
                                    public final void onSuccess(int i, String errMsg) {
                                        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                                        C0JJ5 c0jj5 = this.LIZ;
                                        C0JJ8 c0jj8 = new C0JJ8();
                                        c0jj8.LIZ.put("errCode", Integer.valueOf(i));
                                        c0jj8.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
                                        c0jj5.callbackOk(c0jj8.LIZ);
                                    }

                                    @Override // X.InterfaceC488110IyM
                                    public final void followOfficialAccountFail(String msg, int i) {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("errCode", i);
                                            if (i == 1) {
                                                C0JJ5 c0jj5 = this.LIZ;
                                                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(jSONObject);
                                                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(c0jj5.getApiName(), String.format("%s", msg), 21101, 2, "U");
                                                builderCreateFail.responseData(sandboxJsonObject);
                                                c0jj5.callbackData(builderCreateFail.build());
                                                return;
                                            }
                                            C0JJ5 c0jj52 = this.LIZ;
                                            SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject(jSONObject);
                                            ApiCallbackData.Builder builderCreateFail2 = ApiCallbackData.Builder.createFail(c0jj52.getApiName(), String.format("%s", msg), 21101, 1, "F");
                                            builderCreateFail2.responseData(sandboxJsonObject2);
                                            c0jj52.callbackData(builderCreateFail2.build());
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.cp.ha.ope1.fo.ApiFollowOfficialAccountHandler$handleApi$1", "followOfficialAccountFail", "java/lang/Throwable", ProfileManager.VERSION);
                                            callbackNativeException(th);
                                        }
                                    }
                                });
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -919785608:
                        if (!apiName.equals("updateLxModal")) {
                            return null;
                        }
                        return new AbstractC2225851BxM(iApiRuntime, C2300271Eu6.LJJZZIII) { // from class: X.1BxO
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -825195248:
                        if (!apiName.equals("openPrivacyContract")) {
                            return null;
                        }
                        return new AbstractC1800410wqK(iApiRuntime, C2300271Eu6.LJJJJI) { // from class: X.0wqJ
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                UserPrivacyAgreementService.openAgreementActivity$default((UserPrivacyAgreementService) this.LIZ.getService(UserPrivacyAgreementService.class), this.LIZ.getCurrentActivity(), null, 2, null);
                                callbackOk();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -734965087:
                        if (!apiName.equals("hostLogin")) {
                            return null;
                        }
                        return new AbstractC1801120wrT(iApiRuntime, C2300271Eu6.LJJJLZIJ) { // from class: X.0wrS
                            public final CpApiStateService LIZIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void onCallbackData(ApiCallbackData apiCallbackData) {
                                Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
                                super.onCallbackData(apiCallbackData);
                                this.LIZIZ.changeCpApiState(getApiName(), CpApiStateService.CpApiStateType.DEFAULT);
                            }

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                CpApiStateService.CpApiStateType cpApiState = this.LIZIZ.getCpApiState(getApiName());
                                CpApiStateService.CpApiStateType cpApiStateType = CpApiStateService.CpApiStateType.EXECUTING;
                                if (cpApiState == cpApiStateType) {
                                    callbackData(ApiCallbackData.Builder.createFail(getApiName(), "login is in progress, please do not call again", 21101, 2, "D").build());
                                    this.LIZIZ.changeCpApiState(getApiName(), cpApiStateType);
                                } else {
                                    ((ExitReasonService) this.LIZ.getService(ExitReasonService.class)).setExitReason(ExitReason.API, getApiName());
                                    this.LIZIZ.changeCpApiState(getApiName(), cpApiStateType);
                                    ((HostService) this.LIZ.getService(HostService.class)).loginHostApp(new HostService.HostAppLoginListener() { // from class: X.0wrR
                                        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                                        public final void onLoginUnSupport() {
                                            callbackFeatureNotSupport();
                                        }

                                        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                                        public final void onLoginWhenBackground() {
                                            callbackAppInBackground();
                                        }

                                        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                                        public final void onLoginSuccess(BdpUserInfo userInfo) {
                                            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                                            callbackOk();
                                        }

                                        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                                        public final void onLoginFail(String failReason) {
                                            Intrinsics.checkNotNullParameter(failReason, "failReason");
                                            C1801110wrS c1801110wrS = this.LIZ;
                                            c1801110wrS.callbackData(ApiCallbackData.Builder.createFail(c1801110wrS.getApiName(), "login fail", 21100, 1, "U").build());
                                        }
                                    });
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                                this.LIZIZ = (CpApiStateService) this.LIZ.getService(CpApiStateService.class);
                            }
                        };
                    case -712882741:
                        if (!apiName.equals("joinGroupDirectly")) {
                            return null;
                        }
                        return new C0JIS(iApiRuntime, C2300271Eu6.LJJIL) { // from class: X.0JIV
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -650072649:
                        if (!apiName.equals("getLocalPhoneNumberToken")) {
                            return null;
                        }
                        return new AbstractC487620IxZ(iApiRuntime, C2300271Eu6.LJJI) { // from class: X.0IxY
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v1, types: [X.0IxX] */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                InterfaceC487260Iwz phoneNumberManager = ((PhoneNumberService) this.LIZ.getService(PhoneNumberService.class)).getPhoneNumberManager();
                                ?? r1 = new SimpleDataFetchListenerWrapper<C487210Iwu>() { // from class: X.0IxX
                                    {
                                        super(this.LIZ);
                                    }

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                                    public final void onSuccess(Object obj) {
                                        C487210Iwu data = (C487210Iwu) obj;
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        C487610IxY c487610IxY = this.LIZ;
                                        C487640Ixb c487640Ixb = new C487640Ixb();
                                        c487640Ixb.LIZ.put("verifyToken", data.LIZ);
                                        c487640Ixb.LIZ.put("from", data.LIZIZ);
                                        c487610IxY.callbackOk(c487640Ixb.LIZ);
                                    }
                                };
                                String appId = this.LIZ.getAppInfo().getAppId();
                                if (appId == null) {
                                    appId = "";
                                }
                                phoneNumberManager.LIZIZ(r1, appId);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -617633438:
                        if (!apiName.equals("getLocalPhoneNumber")) {
                            return null;
                        }
                        return new AbstractC487630Ixa(iApiRuntime, C2300271Eu6.LJJ) { // from class: X.0IxV
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v1, types: [X.0IxW] */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                InterfaceC487260Iwz phoneNumberManager = ((PhoneNumberService) this.LIZ.getService(PhoneNumberService.class)).getPhoneNumberManager();
                                ?? r1 = new SimpleDataFetchListenerWrapper<C487200Iwt>() { // from class: X.0IxW
                                    {
                                        super(this.LIZ);
                                    }

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                                    public final void onSuccess(Object obj) {
                                        C487200Iwt data = (C487200Iwt) obj;
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        C487580IxV c487580IxV = this.LIZ;
                                        C487650Ixc c487650Ixc = new C487650Ixc();
                                        c487650Ixc.LIZ.put("phoneMask", data.LIZ);
                                        c487580IxV.callbackOk(c487650Ixc.LIZ);
                                    }
                                };
                                String appId = this.LIZ.getAppInfo().getAppId();
                                if (appId == null) {
                                    appId = "";
                                }
                                phoneNumberManager.LIZ(r1, appId);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -382521324:
                        if (!apiName.equals("videoPublish")) {
                            return null;
                        }
                        return new C1807800x2F(iApiRuntime, C2300271Eu6.LJJLIIJ);
                    case -262852276:
                        if (!apiName.equals("createCloudSocketTaskSync")) {
                            return null;
                        }
                        return new CreateCloudSocketTaskSyncApiHandler(iApiRuntime, C2300271Eu6.LJJLIIIIJ);
                    case -253179333:
                        if (!apiName.equals("shareAppMessageDirectly")) {
                            return null;
                        }
                        return new AbstractC1807240x1L(iApiRuntime, C2300271Eu6.LIZJ) { // from class: X.0x1Q
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0x1L
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo v) throws JSONException {
                                        /*
                                            Method dump skipped, instructions count: 542
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1807240x1L.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -232685785:
                        if (!apiName.equals("destroyLxModal")) {
                            return null;
                        }
                        return new AbstractC2225891BxQ(iApiRuntime, C2300271Eu6.LJL) { // from class: X.1BxS
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -198427820:
                        if (!apiName.equals("navigateToVideoView")) {
                            return null;
                        }
                        return new C0JJA(iApiRuntime, C2300271Eu6.LJIIIIZZ) { // from class: X.0JJC
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0JJA
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C0JJB c0jjb = new C0JJB(apiInvokeInfo2);
                                        final C0JJC c0jjc = (C0JJC) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        ((HostRelatedService) c0jjc.LIZ.getService(HostRelatedService.class)).navigateToVideoView(c0jjb.LIZ, new InterfaceC488840IzX() { // from class: X.0JJ9
                                            @Override // X.InterfaceC488840IzX
                                            public final void hostNotSupport() {
                                                callbackFeatureNotSupport();
                                            }

                                            @Override // X.InterfaceC488840IzX
                                            public final void onSuccess() {
                                                callbackOk();
                                            }

                                            @Override // X.InterfaceC488840IzX
                                            public final void onFailure(String msg, int i) {
                                                Intrinsics.checkNotNullParameter(msg, "msg");
                                                JSONObject jSONObject = new JSONObject();
                                                try {
                                                    jSONObject.put("errCode", i);
                                                    switch (i) {
                                                        case 1006:
                                                            C0JJC c0jjc2 = c0jjc;
                                                            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(jSONObject);
                                                            ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(c0jjc2.getApiName(), "network is unavailable", 21101, 2, "U");
                                                            builderCreateFail.responseData(sandboxJsonObject);
                                                            c0jjc2.callbackData(builderCreateFail.build());
                                                            break;
                                                        case 1007:
                                                            C0JJC c0jjc3 = c0jjc;
                                                            SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject(jSONObject);
                                                            ApiCallbackData.Builder builderCreateFail2 = ApiCallbackData.Builder.createFail(c0jjc3.getApiName(), "currentActivity == null", 21100, 1, "F");
                                                            builderCreateFail2.responseData(sandboxJsonObject2);
                                                            c0jjc3.callbackData(builderCreateFail2.build());
                                                            break;
                                                        case 1008:
                                                            C0JJC c0jjc4 = c0jjc;
                                                            SandboxJsonObject sandboxJsonObject3 = new SandboxJsonObject(jSONObject);
                                                            ApiCallbackData.Builder builderCreateFail3 = ApiCallbackData.Builder.createFail(c0jjc4.getApiName(), "gid is empty!", 20000, 99, "D");
                                                            builderCreateFail3.responseData(sandboxJsonObject3);
                                                            c0jjc4.callbackData(builderCreateFail3.build());
                                                            break;
                                                        default:
                                                            C0JJC c0jjc5 = c0jjc;
                                                            c0jjc5.callbackData(ApiCallbackData.Builder.createFail(c0jjc5.getApiName(), String.format("openAwemeUserProfile:%s", msg), 21102, 3, "F").build());
                                                            break;
                                                    }
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.cp.ha.ope1.aw.NavigateToVideoViewApiHandler$handleApi$1", "ofai1", "java/lang/Throwable", ProfileManager.VERSION);
                                                    callbackNativeException(th);
                                                }
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -128762883:
                        if (!apiName.equals("joinChatGroup")) {
                            return null;
                        }
                        return new C0JJP(iApiRuntime, C2300271Eu6.LJJIIZI);
                    case -122105824:
                        if (!apiName.equals("getAnalysisInfo")) {
                            return null;
                        }
                        return new AbstractC478940IjZ(iApiRuntime, C2300271Eu6.LJIIJ) { // from class: X.0IjY
                            public final String LIZ(String str) {
                                String customField;
                                JSONObject bdpLog;
                                String strOptString;
                                SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
                                if (schemeInfo == null || (customField = schemeInfo.getCustomField(str)) == null) {
                                    customField = "";
                                }
                                if (customField.length() == 0) {
                                    if (schemeInfo == null || (bdpLog = schemeInfo.getBdpLog()) == null || (strOptString = bdpLog.optString(str)) == null) {
                                        return "";
                                    }
                                    return strOptString;
                                }
                                return customField;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:38:0x00e3  */
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r12) {
                                /*
                                    Method dump skipped, instructions count: 367
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C478930IjY.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -73734244:
                        if (!apiName.equals("uploadDouyinVideoDirectly")) {
                            return null;
                        }
                        return new C495070JMw(iApiRuntime, C2300271Eu6.LJJLIIIJLLLLLLLZ);
                    case 40254432:
                        if (!apiName.equals("requestLynxPayment")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity = C2300271Eu6.LJJLL;
                        return new AbstractC2300861Ev3(iApiRuntime, apiInfoEntity) { // from class: X.1Eu8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1Ev3
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                        C2300871Ev4 c2300871Ev4 = new C2300871Ev4(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c2300871Ev4.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C2300291Eu8 c2300291Eu8 = (C2300291Eu8) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                                        Activity currentActivity = c2300291Eu8.LIZ.getCurrentActivity();
                                        JSONObject jSONObject = c2300871Ev4.LIZIZ;
                                        if (jSONObject != null) {
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                        } else {
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                                        }
                                        Integer num = c2300871Ev4.LIZJ;
                                        Intrinsics.checkNotNullExpressionValue(num, "paramParser.service");
                                        bdpAwemeService.requestLynxPayment(currentActivity, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, num.intValue(), c2300871Ev4.LIZLLL, c2300871Ev4.LJ, c2300871Ev4.LJFF, new RequestLynxPaymentCallback() { // from class: X.1Ev5
                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestLynxPaymentCallback
                                            public final void onFailed() {
                                                C2300291Eu8 c2300291Eu82 = c2300291Eu8;
                                                c2300291Eu82.callbackData(c2300291Eu82.buildFeatureNotSupport());
                                                BdpLogger.e(getApiName(), "feature is not supported in app");
                                            }

                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestLynxPaymentCallback
                                            public final void onSuccess(int i, String str) {
                                                C2300291Eu8 c2300291Eu82 = c2300291Eu8;
                                                C2300891Ev6 c2300891Ev6 = new C2300891Ev6();
                                                c2300891Ev6.LIZ.put("code", Integer.valueOf(i));
                                                c2300891Ev6.LIZ.put("msg", str);
                                                c2300291Eu82.callbackOk(c2300891Ev6.LIZ);
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 46741753:
                        if (!apiName.equals("cloudDownloadFile")) {
                            return null;
                        }
                        return new CloudDownloadFileApiHandler(iApiRuntime, C2300271Eu6.LJJLIIIJJI);
                    case 69620612:
                        if (!apiName.equals("getMoreGamesInfo")) {
                            return null;
                        }
                        return new AbstractC488520Iz1(iApiRuntime, C2300271Eu6.LJJL) { // from class: X.0Iz8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 103149417:
                        if (!apiName.equals("login")) {
                            return null;
                        }
                        return new C492480JCx(iApiRuntime, C2300271Eu6.LJIILJJIL);
                    case 249761080:
                        if (!apiName.equals("checkFollowState")) {
                            return null;
                        }
                        return new ApiCheckFollowStateHandler(iApiRuntime, C2300271Eu6.LJJIFFI);
                    case 268596945:
                        if (!apiName.equals("getUserTotalInfo")) {
                            return null;
                        }
                        return new C0J6Z(iApiRuntime, C2300271Eu6.LJIJI) { // from class: X.0J6f
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 290394445:
                        if (!apiName.equals("authorizePrivateMessage")) {
                            return null;
                        }
                        return new AuthorizePrivateMessageApiHandler(iApiRuntime, C2300271Eu6.LJJIJLIJ);
                    case 379338455:
                        if (!apiName.equals("openLxModal")) {
                            return null;
                        }
                        return new C2225951BxW(iApiRuntime, C2300271Eu6.LJJZZI);
                    case 389068739:
                        if (!apiName.equals("checkFollowAwemeState")) {
                            return null;
                        }
                        return new CheckFollowAwemeStateApiHandler(iApiRuntime, C2300271Eu6.LJFF);
                    case 448157894:
                        if (!apiName.equals("requirePrivacyAuthorize")) {
                            return null;
                        }
                        return new AbstractC1793450wf6(iApiRuntime, C2300271Eu6.LJJJJ) { // from class: X.0wf7
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                callbackOk();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0wf6
                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 565868415:
                        if (!apiName.equals("getAwemeUid")) {
                            return null;
                        }
                        return new AbstractC1795090whk(iApiRuntime, C2300271Eu6.LJIJJ) { // from class: X.0whj
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                final AwemeService awemeService = (AwemeService) this.LIZ.getService(AwemeService.class);
                                if (!awemeService.hasAwemeDepend()) {
                                    callbackFeatureNotSupport();
                                    return;
                                }
                                AuthorizationService authorizationService = (AuthorizationService) this.LIZ.getService(AuthorizationService.class);
                                final String appId = this.LIZ.getAppInfo().getAppId();
                                if (appId == null) {
                                    appId = "";
                                }
                                authorizationService.getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.HOST_ID), null), new AppAuthorizeCallback() { // from class: X.0whi
                                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                                    public final void onDenied(AppPermissionResult result) {
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        callbackAuthDeny();
                                    }

                                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                                    public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        C1795080whj c1795080whj = this;
                                        String errMsg = result.getErrMsg();
                                        if (errMsg == null) {
                                            errMsg = "auth fail";
                                        }
                                        c1795080whj.callbackInternalError(errMsg);
                                    }

                                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                                    public final void onGranted(AppPermissionResult result) {
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        if (!awemeService.hasLogin()) {
                                            callbackHostNotLoginError();
                                            return;
                                        }
                                        String userUniqueId = AccountHelper.INSTANCE.getUserUniqueId(appId);
                                        if (TextUtils.isEmpty(userUniqueId)) {
                                            callbackInternalError("can't get aweme id");
                                            return;
                                        }
                                        C1795080whj c1795080whj = this;
                                        C1795100whl c1795100whl = new C1795100whl();
                                        c1795100whl.LIZ.put("awemeUid", userUniqueId);
                                        c1795080whj.callbackOk(c1795100whl.LIZ);
                                    }
                                });
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 596706029:
                        if (!apiName.equals("getAnonymousIdSync")) {
                            return null;
                        }
                        return new AbstractC487710Ixi(iApiRuntime, C2300271Eu6.LJIIZILJ) { // from class: X.0Ixh
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                Lazy<JSONObject> lazy = UserInfoRequester.LIZIZ;
                                String str = "";
                                String string = KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), "tmaUser").getString("anonymousId", "");
                                if (string != null) {
                                    str = string;
                                }
                                if (str.length() == 0) {
                                    ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), "have no anonymousId local cache", 21101, 1, "I").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n            buildHasNoLocalCache()\n        }");
                                    return apiCallbackDataBuild;
                                }
                                C487720Ixj c487720Ixj = new C487720Ixj();
                                c487720Ixj.LIZ.put("anonymousId", str);
                                return buildOkResult(c487720Ixj.LIZ);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsSyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0Ixi
                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 663214923:
                        if (!apiName.equals("innerFollowAwemeUser")) {
                            return null;
                        }
                        return new InnerFollowAwemeUserApiHandler(iApiRuntime, C2300271Eu6.LJJJJZ);
                    case 725240844:
                        if (!apiName.equals("requestSubscribeMessage")) {
                            return null;
                        }
                        return new AbstractC1801760wsV(iApiRuntime, C2300271Eu6.LJJIZ) { // from class: X.0wsl
                        };
                    case 775088389:
                        if (!apiName.equals("createInnerGatewayRequest")) {
                            return null;
                        }
                        return new CreateInnerGatewayRequestApiHandler(iApiRuntime, C2300271Eu6.LJJLIIIJJIZ);
                    case 791662034:
                        if (!apiName.equals("invokePlatformIMContainer")) {
                            return null;
                        }
                        return new AbstractC487790Ixq(iApiRuntime, C2300271Eu6.LJJIJL) { // from class: X.0Ixs
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 847252420:
                        if (!apiName.equals("getAwemeChatGroupInfo")) {
                            return null;
                        }
                        return new AbstractC493970JIq(iApiRuntime, C2300271Eu6.LJJIJ) { // from class: X.0JIs
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0JIq
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        BdpUserInfo bdpUserInfo;
                                        C493980JIr c493980JIr = new C493980JIr(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c493980JIr.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C493990JIs c493990JIs = (C493990JIs) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        String str = c493980JIr.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.conversation_short_id");
                                        ImService imService = (ImService) c493990JIs.LIZ.getService(ImService.class);
                                        String appId = c493990JIs.LIZ.getAppInfo().getAppId();
                                        if (appId == null || (bdpUserInfo = AccountHelper.INSTANCE.getUserInfo(appId)) == null) {
                                            bdpUserInfo = new BdpUserInfo();
                                        }
                                        if (!imService.getChatGroupInfo(str, new GroupInfoCallback() { // from class: X.0JIp
                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.GroupInfoCallback
                                            public final void onSuccess(JSONObject jSONObject) throws JSONException {
                                                Object obj;
                                                JSONObject jSONObject2 = new JSONObject();
                                                if (jSONObject != null) {
                                                    obj = jSONObject.get("data");
                                                } else {
                                                    obj = null;
                                                }
                                                jSONObject2.put("data", obj);
                                                callbackOk(new SandboxJsonObject(jSONObject2));
                                            }

                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.GroupInfoCallback
                                            public final void onFail(JSONObject jSONObject) throws JSONException {
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put("data", jSONObject);
                                                C493990JIs c493990JIs2 = c493990JIs;
                                                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(jSONObject2);
                                                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(c493990JIs2.getApiName(), "GroupChatInfo request failed", 21104, 2, "F");
                                                builderCreateFail.responseData(sandboxJsonObject);
                                                c493990JIs2.callbackData(builderCreateFail.build());
                                            }
                                        }, bdpUserInfo)) {
                                            c493990JIs.callbackData(ApiCallbackData.Builder.createFail(c493990JIs.getApiName(), "Only available in Douyin", 21105, 1, "D").build());
                                        }
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 868724289:
                        if (!apiName.equals("sendLxModalEvent")) {
                            return null;
                        }
                        return new C2225831BxK(iApiRuntime, C2300271Eu6.LJLI);
                    case 896469385:
                        if (!apiName.equals("operateCloudSocketTask")) {
                            return null;
                        }
                        return new C1C6N(iApiRuntime, C2300271Eu6.LJJLIIIJ) { // from class: X.1C6a
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 918798613:
                        if (!apiName.equals("openPaymentDesk")) {
                            return null;
                        }
                        return new AbstractC1796850wka(iApiRuntime, C2300271Eu6.LJLIIIL) { // from class: X.0wkc
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0wka
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) throws JSONException {
                                        C1796860wkb c1796860wkb = new C1796860wkb(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c1796860wkb.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C1796870wkc c1796870wkc = (C1796870wkc) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        JSONObject jSONObject = c1796860wkb.LIZIZ;
                                        if (jSONObject == null) {
                                            jSONObject = new JSONObject();
                                        }
                                        jSONObject.put("invoke_type", c1796860wkb.LIZJ);
                                        jSONObject.put("invoke_source", c1796860wkb.LIZLLL);
                                        jSONObject.put("mini_scheme", String.valueOf(c1796870wkc.LIZ.getAppInfo().getSchemeInfo()));
                                        ((BdpLynxModalService) BdpManager.getInst().getService(BdpLynxModalService.class)).openPaymentDesk(c1796870wkc.LIZ.getAppInfo().getAppId(), c1796870wkc.LIZ.getCurrentActivity(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new LynxModalCallback() { // from class: X.0wkZ
                                            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.LynxModalCallback
                                            public final void onResponse(Integer num, String str) {
                                                String string;
                                                if (num != null && num.intValue() == 0) {
                                                    callbackOk();
                                                    return;
                                                }
                                                if (num != null && num.intValue() == 1) {
                                                    C1796870wkc c1796870wkc2 = c1796870wkc;
                                                    c1796870wkc2.callbackData(ApiCallbackData.Builder.createFail(c1796870wkc2.getApiName(), "user cancel", 0, 1, "U").build());
                                                    return;
                                                }
                                                if (num != null) {
                                                    if (num.intValue() == 3) {
                                                        C1796870wkc c1796870wkc3 = c1796870wkc;
                                                        c1796870wkc3.callbackData(ApiCallbackData.Builder.createFail(c1796870wkc3.getApiName(), "payment result processing in progress", 0, 2, "D").build());
                                                        return;
                                                    } else if (num.intValue() == 10001) {
                                                        C1796870wkc c1796870wkc4 = c1796870wkc;
                                                        c1796870wkc4.callbackData(ApiCallbackData.Builder.createFail(c1796870wkc4.getApiName(), "there is already a cashier in the process of payment", 0, 3, "D").build());
                                                        return;
                                                    }
                                                }
                                                C1796870wkc c1796870wkc5 = c1796870wkc;
                                                if (str == null) {
                                                    str = "";
                                                }
                                                if (num == null || (string = num.toString()) == null) {
                                                    string = "0";
                                                }
                                                c1796870wkc5.callbackData(ApiCallbackData.Builder.createFail(c1796870wkc5.getApiName(), String.format("Internal error:pay fail, %s, code = %s", str, string), 0, 91, "F").build());
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 992235149:
                        if (!apiName.equals("liveMount")) {
                            return null;
                        }
                        return new LiveMountApiHandler(iApiRuntime, C2300271Eu6.LJLIIL);
                    case 1140159543:
                        if (!apiName.equals("_serviceGetPhoneNumber")) {
                            return null;
                        }
                        return new C485230Iti(iApiRuntime, C2300271Eu6.LJIL);
                    case 1169533057:
                        if (!apiName.equals("followAwemeUser")) {
                            return null;
                        }
                        return new FollowAwemeUserApiHandler(iApiRuntime, C2300271Eu6.LJII);
                    case 1359583149:
                        if (!apiName.equals("invokeAwemeCameraContainer")) {
                            return null;
                        }
                        return new C0JUT(iApiRuntime, C2300271Eu6.LJJIJIL);
                    case 1415447495:
                        if (!apiName.equals("rateAwemeOrder")) {
                            return null;
                        }
                        return new AbstractC1810440x6V(iApiRuntime, C2300271Eu6.LJJIIZ) { // from class: X.0x6Y
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0x6V
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        final C1810460x6X c1810460x6X = new C1810460x6X(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c1810460x6X.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C1810470x6Y c1810470x6Y = (C1810470x6Y) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        if (!((HostInfoService) c1810470x6Y.LIZ.getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
                                            c1810470x6Y.callbackHostNotLoginError();
                                        } else {
                                            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).rateAwemeOrder(c1810470x6Y.LIZ.getCurrentActivity(), c1810460x6X.LIZIZ, new RateAwemeOrderCallback() { // from class: X.0x6W
                                                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RateAwemeOrderCallback
                                                public final void onFailed() {
                                                    C1810470x6Y c1810470x6Y2 = c1810470x6Y;
                                                    c1810470x6Y2.callbackData(c1810470x6Y2.buildFeatureNotSupport());
                                                    String apiName2 = getApiName();
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("schema:");
                                                    sb.append(c1810460x6X.LIZIZ);
                                                    BdpLogger.e(apiName2, StringBuilderCache.release(sb));
                                                }

                                                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.RateAwemeOrderCallback
                                                public final void onSucceed(Boolean bool) {
                                                    boolean zBooleanValue;
                                                    C1810470x6Y c1810470x6Y2 = c1810470x6Y;
                                                    C1810480x6Z c1810480x6Z = new C1810480x6Z();
                                                    if (bool != null) {
                                                        zBooleanValue = bool.booleanValue();
                                                    } else {
                                                        zBooleanValue = false;
                                                    }
                                                    c1810480x6Z.LIZ.put("result", Boolean.valueOf(zBooleanValue));
                                                    c1810470x6Y2.callbackOk(c1810480x6Z.LIZ);
                                                }
                                            });
                                        }
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1479797439:
                        if (!apiName.equals("fireEventSync")) {
                            return null;
                        }
                        return new AbstractC491690J9w(iApiRuntime, C2300271Eu6.LJJJLIIL) { // from class: X.0J9y
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0J9w
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C491700J9x c491700J9x = new C491700J9x(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c491700J9x.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        String str = c491700J9x.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.eventName");
                                        Bundle bundle = null;
                                        if (StringsKt__StringsKt.isBlank(str)) {
                                            ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("params %s is required", "eventName"), 20000, 99, "F");
                                            builderCreateFail.responseData(null);
                                            callbackData(builderCreateFail.build());
                                            return;
                                        }
                                        if (Intrinsics.areEqual(c491700J9x.LIZIZ, "formSubmitSuccess")) {
                                            MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
                                            String appId = this.LIZ.getAppInfo().getAppId();
                                            if (appId == null) {
                                                appId = "";
                                            }
                                            JSONObject jSONObject = c491700J9x.LIZJ;
                                            if (jSONObject != null) {
                                                Bundle bundle2 = new Bundle();
                                                try {
                                                    Iterator<String> itKeys = jSONObject.keys();
                                                    while (itKeys.hasNext()) {
                                                        String next = itKeys.next();
                                                        bundle2.putString(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                                                    }
                                                    bundle = bundle2;
                                                } catch (JSONException e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.inn3.fir9", "fil1bun", "org/json/JSONException", ProfileManager.VERSION);
                                                }
                                            }
                                            miniAppEventBridge.dispatchEventAsync(appId, "on_mini_app_clue_complete", bundle);
                                        }
                                        callbackOk();
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1505447170:
                        if (!apiName.equals("getIdentityInfo")) {
                            return null;
                        }
                        return new GetIdentityInfoApiHandler(iApiRuntime, C2300271Eu6.LJIILIIL);
                    case 1572770442:
                        if (!apiName.equals("getOpenData")) {
                            return null;
                        }
                        return new AbstractC490810J6m(iApiRuntime, C2300271Eu6.LJJJZ) { // from class: X.0J6l
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getOpenDataInfo(new SimpleDataFetchListenerWrapper<C0J6U>() { // from class: X.0J6k
                                    {
                                        super(this.LIZ);
                                    }

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                                    public final void onSuccess(Object obj) {
                                        C0J6U data = (C0J6U) obj;
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        C490800J6l c490800J6l = this.LIZ;
                                        C490820J6n c490820J6n = new C490820J6n();
                                        c490820J6n.LIZ.put("openData", data.LIZ);
                                        c490800J6l.callbackOk(c490820J6n.LIZ);
                                    }
                                });
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1635014161:
                        if (!apiName.equals("deleteCalendarEvent")) {
                            return null;
                        }
                        return new AbstractC1802910wuM(iApiRuntime, C2300271Eu6.LJJJIL) { // from class: X.0wuR
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1635678218:
                        if (!apiName.equals("controlStrategyDataChange")) {
                            return null;
                        }
                        return new ApiControlStrategyDataChangeHandler(iApiRuntime, C2300271Eu6.LJJJJJL);
                    case 1652140151:
                        if (!apiName.equals("requestPayment")) {
                            return null;
                        }
                        return new C0JTF(iApiRuntime, C2300271Eu6.LJJLJ);
                    case 1690446917:
                        if (!apiName.equals("invokeIMContainer")) {
                            return null;
                        }
                        return new AbstractC478630Ij4(iApiRuntime, C2300271Eu6.LJJIJIIJIL) { // from class: X.0Ij6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1701166019:
                        if (!apiName.equals("callContainer")) {
                            return null;
                        }
                        return new CallContainerApiHandler(iApiRuntime, C2300271Eu6.LJJLI);
                    case 1744242328:
                        if (!apiName.equals("checkSensitiveWord")) {
                            return null;
                        }
                        return new ApiCheckSensitiveWordHandler(iApiRuntime, C2300271Eu6.LJJJJL);
                    case 1811096719:
                        if (!apiName.equals("getUserInfo")) {
                            return null;
                        }
                        return new C0J6S(iApiRuntime, C2300271Eu6.LJIILLIIL) { // from class: X.0J6e
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1848375988:
                        if (!apiName.equals("openUserProfile")) {
                            return null;
                        }
                        return new C488870Iza(iApiRuntime, C2300271Eu6.LJJIII);
                    case 1876058843:
                        if (!apiName.equals("addCalendarEvent")) {
                            return null;
                        }
                        return new AbstractC1802900wuL(iApiRuntime, C2300271Eu6.LJJJ) { // from class: X.0wuP
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1924332654:
                        if (!apiName.equals("checkSession")) {
                            return null;
                        }
                        return new AbstractC487530IxQ(iApiRuntime, C2300271Eu6.LJIILL) { // from class: X.0IxP
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                String appId = ((SandboxAppService) this.LIZ.getService(SandboxAppService.class)).getAppId();
                                if (!TextUtils.isEmpty(appId) && appId != null) {
                                    ((PlatformService) this.LIZ.getService(PlatformService.class)).checkSession(this.LIZ, appId, new ExtendOperateListenerWrapper<CheckSessionError>() { // from class: X.0IxO
                                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                                        public final void onSuccess() {
                                            callbackOk();
                                        }

                                        {
                                            super(this.LIZ);
                                        }

                                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                                        public final void onBusinessError(Enum r7, ExtendOperateResult operateResult) {
                                            CheckSessionError failType = (CheckSessionError) r7;
                                            Intrinsics.checkNotNullParameter(failType, "failType");
                                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                            int i = C486980IwX.LIZ[failType.ordinal()];
                                            if (i != 1) {
                                                if (i != 2) {
                                                    callbackUnknownError("onBusinessError");
                                                    return;
                                                } else {
                                                    C487520IxP c487520IxP = this.LIZ;
                                                    c487520IxP.callbackData(ApiCallbackData.Builder.createFail(c487520IxP.getApiName(), "session is expired", 21101, 2, "D").build());
                                                    return;
                                                }
                                            }
                                            C487520IxP c487520IxP2 = this.LIZ;
                                            c487520IxP2.callbackData(ApiCallbackData.Builder.createFail(c487520IxP2.getApiName(), "session is empty", 21100, 1, "D").build());
                                        }
                                    });
                                } else {
                                    callbackInternalError("empty appid");
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1933194763:
                        if (!apiName.equals("industryUniversalCall")) {
                            return null;
                        }
                        return new IndustryUniversalCallApiHandler(iApiRuntime, C2300271Eu6.LJJJJZI);
                    case 1967518339:
                        if (!apiName.equals("hideInteractionBar")) {
                            return null;
                        }
                        return new AbstractC489470J1i(iApiRuntime, C2300271Eu6.LJJLIIIJLJLI) { // from class: X.0J1g
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((InteractionBarService) this.LIZ.getService(InteractionBarService.class)).hideInteractionBar(new ResultCallback() { // from class: X.0J1e
                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onSucceed() {
                                        callbackOk();
                                    }

                                    @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                    public final void onFailed(int i, String extraMsg) {
                                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                        if (Intrinsics.areEqual(extraMsg, "interaction bar is not available in this scene")) {
                                            C489450J1g c489450J1g = this.LIZ;
                                            c489450J1g.callbackData(ApiCallbackData.Builder.createFail(c489450J1g.getApiName(), "interaction bar is not available in this scene", 21100, 1, "D").build());
                                        } else if (Intrinsics.areEqual(extraMsg, "interaction bar has already been hidden")) {
                                            C489450J1g c489450J1g2 = this.LIZ;
                                            c489450J1g2.callbackData(ApiCallbackData.Builder.createFail(c489450J1g2.getApiName(), "interaction bar has already been hidden", 21101, 2, "D").build());
                                        } else {
                                            callbackUnknownError(extraMsg);
                                        }
                                    }
                                });
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 1979902129:
                        if (!apiName.equals("sendSms")) {
                            return null;
                        }
                        return new AbstractC1800950wrC(iApiRuntime, C2300271Eu6.LJIIL) { // from class: X.0wrE
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0wrC
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        final String string;
                                        C1800960wrD c1800960wrD = new C1800960wrD(apiInvokeInfo2);
                                        final C1800970wrE c1800970wrE = (C1800970wrE) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        final Activity currentActivity = c1800970wrE.LIZ.getCurrentActivity();
                                        if (currentActivity == null) {
                                            c1800970wrE.callbackInternalError("activity not found");
                                            return;
                                        }
                                        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                                        builder.setContent(currentActivity.getString(R.string.__res_0x7f1159cc));
                                        builder.showCancel(true);
                                        builder.cancelable(true);
                                        builder.setConfirmText(currentActivity.getString(R.string.__res_0x7f110c75));
                                        builder.setCancelText(currentActivity.getString(R.string.__res_0x7f110c74));
                                        BdpModalConfig bdpModalConfigBuild = builder.build();
                                        String str = c1800960wrD.LIZIZ;
                                        if (str != null) {
                                            string = StringsKt__StringsKt.trim((CharSequence) str).toString();
                                        } else {
                                            string = null;
                                        }
                                        final String str2 = c1800960wrD.LIZ;
                                        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: X.0wrB
                                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                            public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                                                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                                            }

                                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                            public final /* synthetic */ void onShow() {
                                                BdpShowModalCallback.CC.$default$onShow(this);
                                            }

                                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                            public final void onCancelClick() {
                                                C1800970wrE c1800970wrE2 = c1800970wrE;
                                                c1800970wrE2.callbackData(ApiCallbackData.Builder.createFail(c1800970wrE2.getApiName(), "cancel", 10502, 95, "U").build());
                                            }

                                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                            public final void onConfirmClick() {
                                                try {
                                                    C1800970wrE c1800970wrE2 = c1800970wrE;
                                                    Activity activity = currentActivity;
                                                    c1800970wrE2.getClass();
                                                    Intrinsics.checkNotNullExpressionValue(Telephony.Sms.getDefaultSmsPackage(activity), "getDefaultSmsPackage(context)");
                                                    Intent intent = new Intent("android.intent.action.VIEW");
                                                    intent.setType("vnd.android-dir/mms-sms");
                                                    intent.putExtra("address", str2);
                                                    intent.putExtra("sms_body", string);
                                                    intent.setFlags(268435456);
                                                    ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "sendSms", intent);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
                                                    callbackOk();
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.ope1.sms.SendSmsApiHandler$handleApi$1", "onConfirmClick", "java/lang/Exception", ProfileManager.VERSION);
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("open send_sms activity error = ");
                                                    sb.append(e);
                                                    BdpLogger.e("SendSmsApiHandler", StringBuilderCache.release(sb));
                                                    callbackNativeException(e);
                                                }
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 2042289485:
                        if (!apiName.equals("openCustomerService")) {
                            return null;
                        }
                        return new C0JJH(iApiRuntime, C2300271Eu6.LJJIIJZLJL) { // from class: X.0JJF
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((HostRelatedService) this.LIZ.getService(HostRelatedService.class)).openCustomerService(new InterfaceC488820IzV() { // from class: X.0JJG
                                    @Override // X.InterfaceC488820IzV
                                    public final void hostNotSupport() {
                                        callbackFeatureNotSupport();
                                    }

                                    @Override // X.InterfaceC488820IzV
                                    public final void onSuccess() {
                                        callbackOk();
                                    }

                                    @Override // X.InterfaceC488820IzV
                                    public final void onLoginFail() {
                                        C0JJF c0jjf = this.LIZ;
                                        c0jjf.callbackData(ApiCallbackData.Builder.createFail(c0jjf.getApiName(), "login failed", 21101, 1, "U").build());
                                    }

                                    @Override // X.InterfaceC488820IzV
                                    public final void onLoginUnSupport() {
                                        C0JJF c0jjf = this.LIZ;
                                        c0jjf.callbackData(ApiCallbackData.Builder.createFail(c0jjf.getApiName(), "login is not supported in app", 21103, 3, "D").build());
                                    }

                                    @Override // X.InterfaceC488820IzV
                                    public final void onLoginWhenBackground() {
                                        C0JJF c0jjf = this.LIZ;
                                        c0jjf.callbackData(ApiCallbackData.Builder.createFail(c0jjf.getApiName(), "login fail background", 21302, 2, "U").build());
                                    }

                                    @Override // X.InterfaceC488820IzV
                                    public final void onFailure(int i, String msg) {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        if (i != 21105) {
                                            if (i != 21106) {
                                                C0JJF c0jjf = this.LIZ;
                                                c0jjf.callbackData(ApiCallbackData.Builder.createFail(c0jjf.getApiName(), String.format("%s", msg), 21104, 4, "F").build());
                                                return;
                                            } else {
                                                C0JJF c0jjf2 = this.LIZ;
                                                c0jjf2.callbackData(ApiCallbackData.Builder.createFail(c0jjf2.getApiName(), "host app open customer service failed", 21106, 6, "F").build());
                                                return;
                                            }
                                        }
                                        C0JJF c0jjf3 = this.LIZ;
                                        c0jjf3.callbackData(ApiCallbackData.Builder.createFail(c0jjf3.getApiName(), "service return empty url", 21105, 5, "F").build());
                                    }
                                });
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 2127055574:
                        if (!apiName.equals("requestSchemaPayment")) {
                            return null;
                        }
                        return new RequestSchemaPaymentApiHandler(iApiRuntime, C2300271Eu6.LJJZ);
                    case 2144689523:
                        if (!apiName.equals("dealUserRelation")) {
                            return null;
                        }
                        return new C0JN4(iApiRuntime, C2300271Eu6.LJJIIJ) { // from class: X.0JN7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0JN4
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C0JN6 c0jn6 = new C0JN6(apiInvokeInfo2);
                                        final C0JN7 c0jn7 = (C0JN7) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        ((HostRelatedService) c0jn7.LIZ.getService(HostRelatedService.class)).dealUserRelation(apiInvokeInfo2.getJsonParams().toJson(), c0jn6.LIZ, c0jn6.LIZIZ, new InterfaceC488830IzW() { // from class: X.0JN5
                                            @Override // X.InterfaceC488830IzW
                                            public final void hostNotSupport() {
                                                callbackFeatureNotSupport();
                                            }

                                            @Override // X.InterfaceC488830IzW
                                            public final void onSuccess() {
                                                callbackOk();
                                            }

                                            @Override // X.InterfaceC488830IzW
                                            public final void onInternalError(String msg) {
                                                Intrinsics.checkNotNullParameter(msg, "msg");
                                                callbackInternalError(msg);
                                            }

                                            @Override // X.InterfaceC488830IzW
                                            public final void onDealUserRelationFail(String msg) {
                                                Intrinsics.checkNotNullParameter(msg, "msg");
                                                int iHashCode = msg.hashCode();
                                                if (iHashCode != -1422950858) {
                                                    if (iHashCode != -836030906) {
                                                        if (iHashCode == -572277541 && msg.equals("resultFail")) {
                                                            C0JN7 c0jn72 = c0jn7;
                                                            c0jn72.callbackData(ApiCallbackData.Builder.createFail(c0jn72.getApiName(), "result fail", 21100, 1, "F").build());
                                                            return;
                                                        }
                                                    } else if (msg.equals("userId")) {
                                                        C0JN7 c0jn73 = c0jn7;
                                                        c0jn73.callbackData(ApiCallbackData.Builder.createFail(c0jn73.getApiName(), "userId is invalid", 20000, 99, "D").build());
                                                        return;
                                                    }
                                                } else if (msg.equals("action")) {
                                                    C0JN7 c0jn74 = c0jn7;
                                                    c0jn74.callbackData(ApiCallbackData.Builder.createFail(c0jn74.getApiName(), "action is invalid", 20000, 99, "D").build());
                                                    return;
                                                }
                                                callbackUnknownError(msg);
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    default:
                        return null;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C0JB4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C479390IkI() { // from class: X.0IkJ
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new BdpPoolUtils.BdpTaskQueueProxy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C0JHJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new IApiHandlerFetcher() { // from class: X.0JVY
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
                return Collections.emptyMap();
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final AbsApiHandler fetchApiHandler(final IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
                String apiName = apiInvokeInfo.getApiName();
                apiName.getClass();
                switch (apiName.hashCode()) {
                    case -1925380643:
                        if (!apiName.equals("chooseAddress")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity = C0JVZ.LJIIIIZZ;
                        return new AbstractC2300931EvA(iApiRuntime, apiInfoEntity) { // from class: X.0JVc
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.1EvA
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C2300951EvC c2300951EvC = new C2300951EvC(apiInvokeInfo2);
                                        final C497210JVc c497210JVc = (C497210JVc) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        AddressService addressService = (AddressService) c497210JVc.LIZ.getService(AddressService.class);
                                        String str = c2300951EvC.LIZ;
                                        if (str == null) {
                                            str = "";
                                        }
                                        addressService.chooseAddress(str, new ExtendDataFetchListenerWrapper<ChooseAddressEntity, ChooseAddressError>() { // from class: X.1EvG
                                            {
                                                super(this.LIZIZ);
                                            }

                                            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                                            public final void onSuccess(Object obj) {
                                                ChooseAddressEntity data = (ChooseAddressEntity) obj;
                                                Intrinsics.checkNotNullParameter(data, "data");
                                                C2300981EvF c2300981EvF = new C2300981EvF();
                                                c2300981EvF.LIZ.put("userName", data.userName);
                                                c2300981EvF.LIZ.put("postalCode", data.postalCode);
                                                c2300981EvF.LIZ.put("provinceName", data.provinceName);
                                                c2300981EvF.LIZ.put("cityName", data.cityName);
                                                c2300981EvF.LIZ.put("countyName", data.countyName);
                                                c2300981EvF.LIZ.put("detailInfo", data.detailInfo);
                                                c2300981EvF.LIZ.put("nationalCode", data.nationalCode);
                                                c2300981EvF.LIZ.put("telNumber", data.telNumber);
                                                SandboxJsonObject sandboxJsonObject = c2300981EvF.LIZ;
                                                Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().userName(data.u…r(data.telNumber).build()");
                                                callbackOk(sandboxJsonObject);
                                            }

                                            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                                            public final void onBusinessError(Enum r7, ExtendDataFetchResult operateResult) {
                                                ChooseAddressError failType = (ChooseAddressError) r7;
                                                Intrinsics.checkNotNullParameter(failType, "failType");
                                                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                                int i = C1AAH.LIZ[failType.ordinal()];
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        C497210JVc c497210JVc2 = this.LIZIZ;
                                                        c497210JVc2.callbackData(ApiCallbackData.Builder.createFail(c497210JVc2.getApiName(), "empty address info", 21101, 2, "D").build());
                                                        return;
                                                    }
                                                    return;
                                                }
                                                C497210JVc c497210JVc3 = this.LIZIZ;
                                                c497210JVc3.callbackData(ApiCallbackData.Builder.createFail(c497210JVc3.getApiName(), "host not login", 21102, 1, "D").build());
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1913642710:
                        if (!apiName.equals("showToast")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity2 = C0JVZ.LIZIZ;
                        return new AbstractC2223891BuC(iApiRuntime, apiInfoEntity2) { // from class: X.0JVi
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity2) { // from class: X.1BuC
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        int iIntValue;
                                        C2223901BuD c2223901BuD = new C2223901BuD(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c2223901BuD.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C497270JVi c497270JVi = (C497270JVi) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        Integer num = c2223901BuD.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(num, "paramParser.duration");
                                        if (num.intValue() <= 0) {
                                            iIntValue = 1500;
                                        } else {
                                            Integer num2 = c2223901BuD.LIZIZ;
                                            Intrinsics.checkNotNullExpressionValue(num2, "paramParser.duration");
                                            iIntValue = num2.intValue();
                                        }
                                        BasicUiService basicUiService = (BasicUiService) c497270JVi.LIZ.getService(BasicUiService.class);
                                        String string = apiInvokeInfo2.getJsonParams().toString();
                                        String str = c2223901BuD.LIZJ;
                                        Intrinsics.checkNotNullExpressionValue(str, "paramParser.title");
                                        String str2 = c2223901BuD.LIZLLL;
                                        String str3 = c2223901BuD.LJ;
                                        Boolean bool = c2223901BuD.LJFF;
                                        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.mask");
                                        basicUiService.showToast(string, str, iIntValue, str2, str3, bool.booleanValue(), new ResultCallback() { // from class: X.1BuB
                                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                            public final void onSucceed() {
                                                callbackOk();
                                            }

                                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                            public final void onFailed(int i, String extraMsg) {
                                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                                C497270JVi c497270JVi2 = c497270JVi;
                                                c497270JVi2.callbackData(ApiCallbackData.Builder.createFail(c497270JVi2.getApiName(), "image is invalid", 20000, 99, "D").build());
                                            }
                                        });
                                        new C12K8(c497270JVi.LIZ, BdpExceptionPopupDetection.ExceptionModelType.TOAST, c2223901BuD.LIZJ, null).LIZ();
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity2);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity2, "apiInfoEntity");
                            }
                        };
                    case -1871877439:
                        if (!apiName.equals("navigateToMiniProgram")) {
                            return null;
                        }
                        return new AbstractC487550IxS(iApiRuntime, C0JVZ.LIZ) { // from class: X.0IxU
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1650105360:
                        if (!apiName.equals("getLaunchOptionsSync")) {
                            return null;
                        }
                        return new C0J02(iApiRuntime, C0JVZ.LJIIJ) { // from class: X.0J01
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ColdLaunchOptionEntity coldLaunchOption = ((LaunchInfoService) this.LIZ.getService(LaunchInfoService.class)).getColdLaunchOption();
                                BdpAnalysisAccessFieldFilter bdpAnalysisAccessFieldFilter = BdpAnalysisAccessFieldFilter.INSTANCE;
                                MetaInfo metaInfo = this.LIZ.getAppInfo().getMetaInfo();
                                C0J03 c0j03 = new C0J03();
                                String str = coldLaunchOption.path;
                                String str2 = "";
                                if (str == null) {
                                    str = "";
                                }
                                c0j03.LIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
                                String str3 = coldLaunchOption.query;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                c0j03.LIZ.put("query", str3);
                                String str4 = coldLaunchOption.scene;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                c0j03.LIZ.put(Scene.SCENE_SERVICE, str4);
                                String str5 = coldLaunchOption.subScene;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                c0j03.LIZ.put("subScene", str5);
                                String str6 = coldLaunchOption.shareTicket;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                c0j03.LIZ.put("shareTicket", str6);
                                String str7 = coldLaunchOption.groupId;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                c0j03.LIZ.put("group_id", str7);
                                String str8 = coldLaunchOption.awemeId;
                                if (str8 != null) {
                                    str2 = str8;
                                }
                                c0j03.LIZ.put("aweme_uid", str2);
                                JSONObject jSONObject = coldLaunchOption.refererInfo;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                c0j03.LIZ.put("refererInfo", jSONObject);
                                JSONObject jSONObject2 = coldLaunchOption.refererInfo;
                                if (jSONObject2 == null) {
                                    jSONObject2 = new JSONObject();
                                }
                                c0j03.LIZ.put("referrerInfo", jSONObject2);
                                SandboxJsonObject sandboxJsonObject = c0j03.LIZ;
                                Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().path(launchOpti…                 .build()");
                                bdpAnalysisAccessFieldFilter.filterAnalysisAccessField(metaInfo, sandboxJsonObject);
                                return buildOkResult(sandboxJsonObject);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case -1474473065:
                        if (!apiName.equals("enableAlertBeforeUnload")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity3 = C0JVZ.LIZLLL;
                        return new AbstractC497240JVf(iApiRuntime, apiInfoEntity3) { // from class: X.0JVe
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity3) { // from class: X.0JVf
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C497250JVg c497250JVg = new C497250JVg(apiInvokeInfo2);
                                        final C497230JVe c497230JVe = (C497230JVe) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        BasicUiService basicUiService = (BasicUiService) c497230JVe.LIZ.getService(BasicUiService.class);
                                        BdpAppContext context = c497230JVe.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(context, "context");
                                        basicUiService.enableAlertBeforeUnload(context, c497250JVg.LIZ, c497250JVg.LIZIZ, c497250JVg.LIZJ, new ResultCallback() { // from class: X.0JHh
                                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                            public final void onSucceed() {
                                                callbackOk();
                                            }

                                            @Override // com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback
                                            public final void onFailed(int i, String extraMsg) {
                                                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                                                C497230JVe c497230JVe2 = c497230JVe;
                                                c497230JVe2.callbackData(ApiCallbackData.Builder.createFail(c497230JVe2.getApiName(), String.format("%s", extraMsg), 20000, 99, "D").build());
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity3);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity3, "apiInfoEntity");
                            }
                        };
                    case -920833350:
                        if (!apiName.equals("enableCustomDialogBeforeUnload")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity4 = C0JVZ.LJFF;
                        return new AbstractC497360JVr(iApiRuntime, apiInfoEntity4) { // from class: X.0JVh
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity4);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity4, "apiInfoEntity");
                            }
                        };
                    case -501469998:
                        if (!apiName.equals("disableAlertBeforeUnload")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity5 = C0JVZ.LJ;
                        return new AbstractC497200JVb(iApiRuntime, apiInfoEntity5) { // from class: X.0JVa
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((BasicUiService) this.LIZ.getService(BasicUiService.class)).disableAlertBeforeUnload();
                                callbackOk();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity5);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity5, "apiInfoEntity");
                            }
                        };
                    case 94388255:
                        if (!apiName.equals("openLocation")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity6 = C0JVZ.LJII;
                        return new AbstractC497630JWs(iApiRuntime, apiInfoEntity6) { // from class: X.0JVd
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity6) { // from class: X.0JWs
                                    public final BdpAppContext LIZ;

                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        boolean z;
                                        C497640JWt c497640JWt = new C497640JWt(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c497640JWt.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        C497220JVd c497220JVd = (C497220JVd) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        if (!((DeviceServiceCn) c497220JVd.LIZ.getService(DeviceServiceCn.class)).getLocationManager().isGpsProviderEnable()) {
                                            c497220JVd.callbackSystemAuthDeny();
                                            return;
                                        }
                                        Double d = c497640JWt.LIZJ;
                                        Intrinsics.checkNotNullExpressionValue(d, "paramParser.latitude");
                                        double dDoubleValue = d.doubleValue();
                                        if (dDoubleValue >= -90.0d && dDoubleValue <= 90.0d) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (!z) {
                                            c497220JVd.callbackData(ApiCallbackData.Builder.createFail(c497220JVd.getApiName(), "invalid latitude", 20000, 99, "D").build());
                                            return;
                                        }
                                        Double d2 = c497640JWt.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(d2, "paramParser.longitude");
                                        double dDoubleValue2 = d2.doubleValue();
                                        if (dDoubleValue2 >= -180.0d && dDoubleValue2 <= 180.0d) {
                                            LocationService locationService = (LocationService) c497220JVd.LIZ.getService(LocationService.class);
                                            String str = c497640JWt.LIZLLL;
                                            String str2 = "";
                                            if (str == null) {
                                                str = "";
                                            }
                                            String str3 = c497640JWt.LJ;
                                            if (str3 != null) {
                                                str2 = str3;
                                            }
                                            Integer num = c497640JWt.LJFF;
                                            Intrinsics.checkNotNullExpressionValue(num, "paramParser.scale");
                                            int iIntValue = num.intValue();
                                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(apiInvokeInfo2.getJsonParams().toJson());
                                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "apiInvokeInfo.getJsonParams().toJson().toString()");
                                            locationService.openLocation(new OpenLocationEntity(str, str2, dDoubleValue, dDoubleValue2, iIntValue, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), new SimpleOperateListenerWrapper() { // from class: X.0JTI
                                                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
                                                public final void onSuccess() {
                                                    callbackOk();
                                                }

                                                {
                                                    super(this.LIZIZ);
                                                }
                                            });
                                            return;
                                        }
                                        c497220JVd.callbackData(ApiCallbackData.Builder.createFail(c497220JVd.getApiName(), "invalid longitude", 20000, 99, "D").build());
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity6);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity6, "apiInfoEntity");
                            }
                        };
                    case 180138151:
                        if (!apiName.equals("getHostInfoSync")) {
                            return null;
                        }
                        return new C0JVW(iApiRuntime, C0JVZ.LJIIIZ) { // from class: X.0JVV
                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
                            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                HostInfoService hostInfoService = (HostInfoService) this.LIZ.getService(HostInfoService.class);
                                DeviceInfoService deviceInfoService = (DeviceInfoService) this.LIZ.getService(DeviceInfoService.class);
                                RegularHostAppInfo regularHostAppInfo = hostInfoService.getRegularHostAppInfo();
                                HostAppUserInfo cacheHostAppUserInfo = hostInfoService.getCacheHostAppUserInfo();
                                RegularDeviceInfo regularDeviceInfo = deviceInfoService.getRegularDeviceInfo();
                                RealtimeDeviceInfo realtimeDeviceInfo = deviceInfoService.getRealtimeDeviceInfo();
                                String cacheVidsInfo = hostInfoService.getCacheVidsInfo();
                                boolean zIsSaasEnv = hostInfoService.isSaasEnv();
                                C0JVX c0jvx = new C0JVX();
                                c0jvx.LIZ.put("aid", regularHostAppInfo.getAppId());
                                c0jvx.LIZ.put("channel", regularHostAppInfo.getChannel());
                                c0jvx.LIZ.put("version", regularHostAppInfo.getVersionCode());
                                c0jvx.LIZ.put("updateVersion", regularHostAppInfo.getUpdateVersionCode());
                                c0jvx.LIZ.put("uid", cacheHostAppUserInfo.getUserId());
                                c0jvx.LIZ.put("isLogin", Boolean.valueOf(cacheHostAppUserInfo.isLogin()));
                                c0jvx.LIZ.put("did", realtimeDeviceInfo.getDeviceId());
                                c0jvx.LIZ.put("osVersion", regularDeviceInfo.getOsVersion());
                                String sessionId = cacheHostAppUserInfo.getSessionId();
                                if (sessionId == null) {
                                    sessionId = "";
                                }
                                c0jvx.LIZ.put("hostSession", sessionId);
                                c0jvx.LIZ.put("devicePlatform", regularDeviceInfo.getOsName());
                                c0jvx.LIZ.put("vids", cacheVidsInfo);
                                c0jvx.LIZ.put("isSaas", Boolean.valueOf(zIsSaasEnv));
                                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                                sandboxJsonObject.put("data", c0jvx.LIZ.toJson());
                                return buildOkResult(sandboxJsonObject);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 332589195:
                        if (!apiName.equals("openSchema")) {
                            return null;
                        }
                        return new C0J9E(iApiRuntime, C0JVZ.LJIIJJI) { // from class: X.0J9G
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0J9E
                                    public final BdpAppContext LIZ;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object, java.lang.String] */
                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C0J9F c0j9f = new C0J9F(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c0j9f.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C0J9G c0j9g = (C0J9G) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        boolean zEquals = TextUtils.equals(c0j9g.getApiName(), "openInnerSchema");
                                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                        ?? r1 = c0j9f.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(r1, "paramParser.schema");
                                        objectRef.element = r1;
                                        BdpAppContext context = c0j9g.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(context, "context");
                                        String str = (String) objectRef.element;
                                        Boolean killCurrentProcess = c0j9f.LIZJ;
                                        Boolean forceColdBoot = c0j9f.LIZLLL;
                                        Integer toolbarStyle = c0j9f.LJ;
                                        Boolean inCurrentTask = c0j9f.LJFF;
                                        Boolean ignoreMultiJump = c0j9f.LJI;
                                        String apiName2 = c0j9g.getApiName();
                                        Intrinsics.checkNotNullExpressionValue(killCurrentProcess, "killCurrentProcess");
                                        boolean zBooleanValue = killCurrentProcess.booleanValue();
                                        Intrinsics.checkNotNullExpressionValue(forceColdBoot, "forceColdBoot");
                                        boolean zBooleanValue2 = forceColdBoot.booleanValue();
                                        Intrinsics.checkNotNullExpressionValue(toolbarStyle, "toolbarStyle");
                                        int iIntValue = toolbarStyle.intValue();
                                        Intrinsics.checkNotNullExpressionValue(inCurrentTask, "inCurrentTask");
                                        boolean zBooleanValue3 = inCurrentTask.booleanValue();
                                        Intrinsics.checkNotNullExpressionValue(ignoreMultiJump, "ignoreMultiJump");
                                        OpenSchemaUtil.openSchema(context, new OpenSchemaUtil.OpenSchemaParam(str, apiName2, zBooleanValue, zBooleanValue2, zBooleanValue3, iIntValue, ignoreMultiJump.booleanValue(), !zEquals), new OpenSchemaUtil.OpenSchemaCallback() { // from class: X.0J9D
                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onSucceed() {
                                                callbackOk();
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onInvalidAppId() {
                                                C0J9G c0j9g2 = c0j9g;
                                                c0j9g2.callbackData(ApiCallbackData.Builder.createFail(c0j9g2.getApiName(), String.format("not in valid appIds, schema == %s", objectRef.element), 21101, 2, "D").build());
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onInvalidSchemaHost() {
                                                C0J9G c0j9g2 = c0j9g;
                                                c0j9g2.callbackData(ApiCallbackData.Builder.createFail(c0j9g2.getApiName(), String.format("not in valid domains, schema == %s", objectRef.element), 21100, 1, "D").build());
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                                                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                                C0J9G c0j9g2 = c0j9g;
                                                c0j9g2.callbackData(c0j9g2.buildCommonError(operateResult));
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onUnknownError(String errMsg) {
                                                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                                                callbackInternalError(errMsg);
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onHostCannotOpenSchema(String str2) {
                                                C0J9G c0j9g2 = c0j9g;
                                                c0j9g2.callbackData(ApiCallbackData.Builder.createFail(c0j9g2.getApiName(), String.format("host cannot open schema failInfo: %s, schema == %s", str2, objectRef.element), 21102, 3, "F").build());
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    case 843366917:
                        if (!apiName.equals("hideToast")) {
                            return null;
                        }
                        return new AbsAsyncApiHandler(iApiRuntime, C0JVZ.LIZJ) { // from class: X.0JGu
                            public final IApiRuntime LIZ;

                            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                            public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                ((BasicUiService) this.LIZ.getAppContext().getService(BasicUiService.class)).hideToast();
                                callbackOk();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                                this.LIZ = iApiRuntime;
                            }
                        };
                    case 1698383818:
                        if (!apiName.equals("updateCustomDialogDataBeforeUnload")) {
                            return null;
                        }
                        final ApiInfoEntity apiInfoEntity7 = C0JVZ.LJI;
                        return new AbstractC497350JVq(iApiRuntime, apiInfoEntity7) { // from class: X.0JVj
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(iApiRuntime, apiInfoEntity7);
                                Intrinsics.checkNotNullParameter(iApiRuntime, "sandboxAppApiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity7, "apiInfoEntity");
                            }
                        };
                    case 1862428397:
                        if (!apiName.equals("openInnerSchema")) {
                            return null;
                        }
                        return new C0J9E(iApiRuntime, C0JVZ.LJIIL) { // from class: X.0J9G
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new AbsAsyncApiHandler(iApiRuntime, apiInfoEntity) { // from class: X.0J9E
                                    public final BdpAppContext LIZ;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object, java.lang.String] */
                                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
                                    public final void handleApi(ApiInvokeInfo apiInvokeInfo2) {
                                        C0J9F c0j9f = new C0J9F(apiInvokeInfo2);
                                        ApiCallbackData apiCallbackData = c0j9f.LIZ;
                                        if (apiCallbackData != null) {
                                            callbackData(apiCallbackData);
                                            return;
                                        }
                                        final C0J9G c0j9g = (C0J9G) this;
                                        Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                                        boolean zEquals = TextUtils.equals(c0j9g.getApiName(), "openInnerSchema");
                                        final Ref.ObjectRef<String> objectRef = new Ref.ObjectRef();
                                        ?? r1 = c0j9f.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(r1, "paramParser.schema");
                                        objectRef.element = r1;
                                        BdpAppContext context = c0j9g.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(context, "context");
                                        String str = (String) objectRef.element;
                                        Boolean killCurrentProcess = c0j9f.LIZJ;
                                        Boolean forceColdBoot = c0j9f.LIZLLL;
                                        Integer toolbarStyle = c0j9f.LJ;
                                        Boolean inCurrentTask = c0j9f.LJFF;
                                        Boolean ignoreMultiJump = c0j9f.LJI;
                                        String apiName2 = c0j9g.getApiName();
                                        Intrinsics.checkNotNullExpressionValue(killCurrentProcess, "killCurrentProcess");
                                        boolean zBooleanValue = killCurrentProcess.booleanValue();
                                        Intrinsics.checkNotNullExpressionValue(forceColdBoot, "forceColdBoot");
                                        boolean zBooleanValue2 = forceColdBoot.booleanValue();
                                        Intrinsics.checkNotNullExpressionValue(toolbarStyle, "toolbarStyle");
                                        int iIntValue = toolbarStyle.intValue();
                                        Intrinsics.checkNotNullExpressionValue(inCurrentTask, "inCurrentTask");
                                        boolean zBooleanValue3 = inCurrentTask.booleanValue();
                                        Intrinsics.checkNotNullExpressionValue(ignoreMultiJump, "ignoreMultiJump");
                                        OpenSchemaUtil.openSchema(context, new OpenSchemaUtil.OpenSchemaParam(str, apiName2, zBooleanValue, zBooleanValue2, zBooleanValue3, iIntValue, ignoreMultiJump.booleanValue(), !zEquals), new OpenSchemaUtil.OpenSchemaCallback() { // from class: X.0J9D
                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onSucceed() {
                                                callbackOk();
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onInvalidAppId() {
                                                C0J9G c0j9g2 = c0j9g;
                                                c0j9g2.callbackData(ApiCallbackData.Builder.createFail(c0j9g2.getApiName(), String.format("not in valid appIds, schema == %s", objectRef.element), 21101, 2, "D").build());
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onInvalidSchemaHost() {
                                                C0J9G c0j9g2 = c0j9g;
                                                c0j9g2.callbackData(ApiCallbackData.Builder.createFail(c0j9g2.getApiName(), String.format("not in valid domains, schema == %s", objectRef.element), 21100, 1, "D").build());
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                                                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                                C0J9G c0j9g2 = c0j9g;
                                                c0j9g2.callbackData(c0j9g2.buildCommonError(operateResult));
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onUnknownError(String errMsg) {
                                                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                                                callbackInternalError(errMsg);
                                            }

                                            @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                                            public final void onHostCannotOpenSchema(String str2) {
                                                C0J9G c0j9g2 = c0j9g;
                                                c0j9g2.callbackData(ApiCallbackData.Builder.createFail(c0j9g2.getApiName(), String.format("host cannot open schema failInfo: %s, schema == %s", str2, objectRef.element), 21102, 3, "F").build());
                                            }
                                        });
                                    }

                                    {
                                        super(iApiRuntime, apiInfoEntity);
                                        this.LIZ = iApiRuntime.getAppContext();
                                    }
                                };
                                Intrinsics.checkNotNullParameter(iApiRuntime, "apiRuntime");
                                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                            }
                        };
                    default:
                        return null;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C0JHG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C494090JJc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C0JHF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ToastManager.Companion.getGlobalInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new InteractGameContextCreator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return BdpPreloadTimelineUtil.LIZ.getSampleRateInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C485020ItN();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new IApiHandlerFetcher() { // from class: X.0IsQ
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
                return Collections.emptyMap();
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final AbsApiHandler fetchApiHandler(IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
                String apiName = apiInvokeInfo.getApiName();
                apiName.getClass();
                switch (apiName.hashCode()) {
                    case -1598835398:
                        if (!apiName.equals("showClientGame")) {
                            return null;
                        }
                        return new ScCloudShowClientGame(iApiRuntime, C484440IsR.LJ);
                    case -384737371:
                        if (!apiName.equals("requestGamePayment")) {
                            return null;
                        }
                        return new StarkPayApiHandler(iApiRuntime, C484440IsR.LIZ);
                    case 336158006:
                        if (!apiName.equals("hasRunCloudGame")) {
                            return null;
                        }
                        return new ScCloudHasRunCloudApiHandler(iApiRuntime, C484440IsR.LIZJ);
                    case 344718100:
                        if (!apiName.equals("getSystemFont")) {
                            return null;
                        }
                        return new StarkFontApiHandler(iApiRuntime, C484440IsR.LIZIZ);
                    case 882308706:
                        if (!apiName.equals("checkBindAweme")) {
                            return null;
                        }
                        return new CheckBindAwemeApiHandler(iApiRuntime, C484440IsR.LJFF);
                    case 1291368666:
                        if (!apiName.equals("sendDataToCloudGame")) {
                            return null;
                        }
                        return new ScCloudSendDataToCloudApiHandler(iApiRuntime, C484440IsR.LIZLLL);
                    default:
                        return null;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C484420IsP();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new AppStartUpModeConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new MiniappApiHandlerFetcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new MiniappContextServiceFetcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new MiniGameContextCreator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_event_log_report_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new MinigameMemoryDialogManager.MinigameMemoryDialogConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new GLiveGameConfigHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CpapiApiHandlerFetcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CpapiContextServiceFetcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C493640JHj();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new InteractGameApiHandlerFetcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new InteractGameContextServiceFetcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C484690Isq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C2300161Etv();
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C0JHD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new MiniprogramApiHandlerFetcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new MiniprogramContextServiceFetcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ConcurrentHashMap(4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(InteractLaunchInfoPool.LJIIIIZZ.length);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new GroupConfig(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return C1246500iQv.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return C1246500iQv.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new StartModeConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return PlatformHandlerThread.getDefaultHandlerThread();
    }

    public static final Object invoke$353(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new Object();
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return CharacterUtils.md5Hex("game");
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(MiniGameLaunchInfoPool.LJIIIZ.length);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new GroupConfig(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(MiniGameLaunchInfoPool.LJIIJ.length);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BlockALog.unblock();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new AbsContextServiceFetcher() { // from class: X.0IsO
            @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
            public final HashMap getContextServiceImplClassMap() {
                HashMap map = new HashMap();
                map.put(AnnieContainerContextService.class, AnnieContainerContextService.class);
                return map;
            }

            @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
            public final Class getContextServiceImplClass(String str) {
                str.getClass();
                if (!str.equals("com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService")) {
                    return null;
                }
                return AnnieContainerContextService.class;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C484380IsL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LruCache(50);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new DelegateIpc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Keva.getRepo("ab_repo_cold_boot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new SearchRequestMonitorHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new StartModeConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(Build.VERSION.SDK_INT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new StartModeConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("jx_launch_history", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ConcurrentHashMap(8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        UnisusIniter.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_event_log_report_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C494070JJa();
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        UnisusIniter.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LruCache(5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C2300191Ety();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C0JHE();
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_plugin_method_whitelist");
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new JsbSafeChecker();
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new FloatingViewManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        WebView.setWebContentsDebuggingEnabled(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return HandlerThreadUtil.getDefaultHandlerThread();
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        PageClassifyInfoReporter.cacheManager.updateCacheSp();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return PlatformHandlerThread.getDefaultHandlerThread();
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new PreConnectManager.PreConnectListener() { // from class: com.tt.miniapp.manager.InnerDomainPreConnect$preConnectCallback$2$1
            @Override // com.bytedance.bdp.appbase.network.preconnect.PreConnectManager.PreConnectListener
            public void onFailed(String url, boolean z, Throwable e) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(e, "e");
                InnerDomainPreConnect innerDomainPreConnect = InnerDomainPreConnect.INSTANCE;
                String schema = innerDomainPreConnect.getSchema(url);
                if (z) {
                    InnerDomainPreConnect.preConnectedDomainMap.put(schema, Long.MAX_VALUE);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("connectTime: 9223372036854775807, process: ");
                sb.append(innerDomainPreConnect.getProcess());
                BdpLogger.i("InnerDomainPreConnect", schema, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.appbase.network.preconnect.PreConnectManager.PreConnectListener
            public void onSuccess(String url, long j, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(url, "url");
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                InnerDomainPreConnect innerDomainPreConnect = InnerDomainPreConnect.INSTANCE;
                String schema = innerDomainPreConnect.getSchema(url);
                if (z && !z2) {
                    InnerDomainPreConnect.preConnectedDomainMap.put(schema, Long.valueOf(jElapsedRealtime));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("connectTime: ");
                sb.append(jElapsedRealtime);
                sb.append(", process: ");
                sb.append(innerDomainPreConnect.getProcess());
                BdpLogger.i("InnerDomainPreConnect", schema, StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ComponentCallbacks2() { // from class: com.tt.miniapp.monitor.MemoryMonitor$mCallbacks2$2$1
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int i) {
                MemoryMonitor.INSTANCE.onTrimMemory(i);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JatoController.resetCoreBind();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new IBulletLifecycleListener() { // from class: com.tt.miniapp.permission.PermissionSettingActivity$openBulletListener$2$1
            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onOpen() {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("PermissionSettingActivity", "open bullet container success");
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onClose(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bullet container:");
                    sb.append(containerId);
                    sb.append(" close");
                    BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadFailed(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bullet container load fail, errMsg:");
                sb.append(msg);
                BdpLogger.e("PermissionSettingActivity", StringBuilderCache.release(sb));
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadSuccess(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bullet container:");
                    sb.append(containerId);
                    sb.append(" load success");
                    BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bullet container load fail, errMsg:");
                sb.append(throwable.getMessage());
                BdpLogger.e("PermissionSettingActivity", StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ExtendOperateListener<OpenSchemaError>() { // from class: com.tt.miniapp.permission.PermissionSettingActivity$openSchemaListener$2$1
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public void onSuccess() {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("PermissionSettingActivity", "open schema success");
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open schema fail, failType,");
                    sb.append(operateResult.getFailType());
                    sb.append(", errMsg:");
                    sb.append(operateResult.getErrMsg());
                    BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                onBusinessError((OpenSchemaError) r1, (ExtendOperateResult<OpenSchemaError>) extendOperateResult);
            }

            public void onBusinessError(OpenSchemaError failType, ExtendOperateResult<OpenSchemaError> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open schema fail, failType,");
                    sb.append(operateResult.getFailType());
                    sb.append(", errMsg:");
                    sb.append(operateResult.getErrMsg());
                    BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppLaunchInfoPool.getLastBindAppIds(ProcessType.MiniAppX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new GroupConfig(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LogOperator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CTCollectorDelegateRewardVideoAD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CTCollectorDelegateInterstitialAD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CTCollectorDelegateDrawAD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new LruCache(5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CTCollectorDelegateSplashAD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CTCollectorDelegateFlowAD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CTCollectorDelegatePay();
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CTCollectorDelegateVideo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new CTCollectorDelegateInvalid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BlockALog.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BlockALog.unblock();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_share_sig_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_trade_comment_list_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new RenamedArraySet(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return StrategyManager.getStrategy("poi_page_consistency_text", false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new RenamedArraySet(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C0JJZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("tt_tma_ad_switch");
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return StrategyManager.getStrategy("miniapp_premium_detect_combo", false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new MiniAppContextCreator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_ttwebview_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C0J6A();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "YataThreadExtKt$yataMainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.INNER_REFERRER_POLICY});
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveMixedAudioCheckerV2$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (FeatureCenterService) BdpManager.getInst().getService(FeatureCenterService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ReplayCollector$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpNpthService) BdpManager.getInst().getService(BdpNpthService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XQContext$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BlockALog.LIZ().flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpLogService) BdpManager.getInst().getService(BdpLogService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpBpeaService) BdpManager.getInst().getService(BdpBpeaService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpVersionInfoService) BdpManager.getInst().getService(BdpVersionInfoService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return BdpBuildConstants.Companion.loadPropertiesFromAssets("miniapp-eco-core.properties", "EMBED_PLUGIN_LIST");
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpApiPermissionService) BdpManager.getInst().getService(BdpApiPermissionService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (IBdpSettingService) BdpManager.getInst().getService(IBdpSettingService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (Boolean) ((Pair) BdpPreloadTimelineUtil.LIZIZ.getValue()).getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (Integer) ((Pair) BdpPreloadTimelineUtil.LIZIZ.getValue()).getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(BdpTopApiOptAB.getAppInfoSyncOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        final C1796540wk5 c1796540wk5 = new C1796540wk5();
        return new IApiHandlerFetcher() { // from class: X.0Ita
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase apiRuntime) {
                Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
                c1796540wk5.getClass();
                Map<String, AbsApiHandler> mapEmptyMap = Collections.emptyMap();
                Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "fetcher.getAllBaseApiHandler(apiRuntime)");
                return mapEmptyMap;
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
            public final AbsApiHandler fetchApiHandler(final IApiRuntime apiRuntime, ApiInvokeInfo apiInvokeInfo) {
                Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                Set<String> set = C0JD8.LIZ;
                if (C0JD8.LIZ.contains(apiInvokeInfo.getApiName())) {
                    BdpLogger.w("ApiFilter", "ban API:", apiInvokeInfo.getApiName());
                    final ApiInfoEntity apiInfoEntity = new ApiInfoEntity("forbidden", SyncSampleEntry.TYPE, PermissionInfoEntity.DEFAULT, ForeBackStrategyInfoEntity.DEFAULT, LoginStatusInfoEntity.DEFAULT);
                    return new AbsApiHandler(apiRuntime, apiInfoEntity) { // from class: X.0Itb
                        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
                        public final void setApiInvokeInfo(ApiInvokeInfo apiInvokeInfo2) {
                            Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                        }

                        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
                        public final ApiInvokeResult handleApiInvoke(ApiInvokeInfo apiInvokeInfo2) {
                            Intrinsics.checkNotNullParameter(apiInvokeInfo2, "apiInvokeInfo");
                            return ApiInvokeResult.NOT_HANDLE;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(apiRuntime, apiInfoEntity);
                            Intrinsics.checkNotNullParameter(apiRuntime, "currentApiRuntime");
                            Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                        }
                    };
                }
                BdpLogger.i("InteractGameModule", "api", apiInvokeInfo.getApiName());
                return c1796540wk5.fetchApiHandler(apiRuntime, apiInvokeInfo);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonUtilsKt$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreloadMessageTask$sTimeoutHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MobHelper$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonUtilsKt$commonHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadPool$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        AppStartUpModeConfig appStartUpModeConfig = new AppStartUpModeConfig();
        appStartUpModeConfig.processMode = "child_single";
        appStartUpModeConfig.preload = false;
        return appStartUpModeConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        HostAppInfoUtil.getHostApplication();
        return C485420Iu1.LIZLLL(GameSettings.TMA_STARTUP_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_inner_request_config", "miniapp");
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Long.valueOf(MemoryUtil.getDeviceMemorySizeMb());
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpLogger.i(UnityWebGLResLoader.TAG, "preload js core called");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        StarkWebGLEvent.INSTANCE.reportDownloadStartEvent(null, "preload", GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScxPool$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadPool$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Library.load("sonic_audio");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Library.load("sonic_base");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Library.load("sonic_vmworker");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zLIZJ;
        Application application = TMEnv.LJ;
        if (application != null) {
            zLIZJ = C1246500iQv.LIZJ(application);
        } else {
            zLIZJ = false;
        }
        return Boolean.valueOf(zLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("tm_handler_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TMThreadUtils$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UiComponent$Companion$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#13C15A"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE3824"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#13C15A"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE3824"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MainInnerIpcProvider) HostProcessHelper.getProvider(MainInnerIpcProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return C472780IZd.LIZIZ(GameSettings.BDP_SIDEBAR_REVISIT_GUIDE.toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return C472780IZd.LIZIZ(GameSettings.MGL_CP_LOG_CONFIG.toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_REQUEST_COOKIE_CONFIG});
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.TT_TMA_PROXY_LIST});
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(((MiniGameViewAppXLaunchInfo[]) MiniGameLaunchInfoPool.LJIIL.getValue()).length);
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C474980IdB(0L, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(Process.myPid());
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new C0IR8(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiamondDebugToast$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NearbyGeneralBubbleShortChainManager$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Platform$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TerminalTeenageManagerNew$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScreenAdjustSetting$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NewCleanManagerPresenter$Companion$sHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UnslidableTaskExecutor$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FollowRedPointHelper$mainThreadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExtKt$mainThreadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new Regex("(\\d+)\\.(\\d+)\\.(\\d+).*").replace("16.0.2.1", "$1.$2.$3");
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DialogMonitorDataManager$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_voip_push_enter_chat_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((C0ISL) LeaveChatBlackMsgTypeSettings.LIZIZ.getValue()).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RipsFragmentCreator$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FramePerfCollector$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImExceptionMonitor$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IMSongGroupLiveHintManager$mQueryHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveLeakOpt$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(AppMonitor.INSTANCE.isAppBackground());
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(AppMonitor.INSTANCE.isAppBackground());
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ListenAwemeAlarm$mMainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        C489900J2z.LIZ().muteAudio(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        C489900J2z.LIZ().muteAudio(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        MiniGameInitMgr.INSTANCE.sdkInitFromOuter("mini_app_process");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PageMonitor$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(Process.myPid());
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AwemeCollectEventManager$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return SettingsManager.getInstance().getStringValue("series_collect_guide_blacklist", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ABManager.getInstance().getStringValue(true, "filter_toast_show_text", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DynamicTool$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchCommonTools$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AVPerformanceMonitor$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("record_sensor_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new VideoInfoFetcher(ApplicationHolder.getApplication(), null, "teen_cast");
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "KeyboardHeightProvider$Companion$MAIN_HANDLER$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ActivitySettingsColdLaunchManager$retryHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AwemeUtils$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PolarisUtilsKt$mainThreadHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ToolsServiceHelper$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BigAwardTaskManger$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BigAwardTaskManger$timerHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayletTabCountDownManager$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
            return ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("bdp_inner_request_config", "miniapp");
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new JSONObject("{\"tt95aee3130ae1cbe911\":{\"min_version\":\"1.0.20\",\"apis\":{\"addToEcCart\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"applyEcCoupon\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"batchAddToEcCart\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"checkShopMember\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"getShopMemberInfo\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"getShopMemberReferralResult\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"getShopRecordToken\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"joinEcShopMember\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"jumpToWindow\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openDouyinOrderList\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcCart\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcGood\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcIm\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcMemberCenter\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcOrder\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcOrderDetail\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcPage\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcShop\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcShopCustom\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openEcSingleShopCart\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"registerExclusivePriceActivity\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"requestEc\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"submitEcCustomGoods\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"uAccountDelete\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"updateShopMemberPoints\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"umember-join\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}},\"shop-follow-card\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}},\"coupon-card\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}},\"product-follow-button\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}},\"sku-button\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}},\"member-button\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}}},\"components\":[\"umember-join\",\"shop-follow-card\",\"coupon-card\",\"product-follow-button\",\"sku-button\",\"member-button\"],\"path_list\":[\"umember-join\",\"shop-follow-card\",\"coupon-card\",\"product-follow-button\",\"sku-button\",\"member-button\"],\"sub_path_list\":[]},\"ttf57583c86a3aace011\":{\"min_version\":\"0.0.29\",\"apis\":{\"preloadResourceVideo\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"getPlayletManager\":{\"async\":false,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"PlayletExtension\":{\"async\":false,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"video-player\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\",\"bindgetsource\":\"3.60.0.0\",\"resourceId\":\"3.60.0.0\",\"seqId\":\"3.60.0.0\",\"cloudType\":\"3.60.0.0\",\"threePartyCloud\":\"3.60.0.0\"}},\"playlet-plugin\":{\"is_component\":true,\"type\":\"page\",\"caniuse\":{\"version\":\"3.60.0.0\",\"setPlayStatus\":\"3.60.0.0\",\"setRecommendConfig\":\"3.60.0.0\",\"onAddShortCut\":\"3.60.0.0\",\"setUnlockPreview\":\"3.60.0.0\",\"onPreviewChange\":\"3.60.0.0\",\"onUnlockPreviewButtonClick\":\"3.60.0.0\",\"onPreviewEnd\":\"3.60.0.0\",\"setUnlockPreviewButton\":\"3.60.0.0\"}}},\"pages\":[\"playlet-plugin\"],\"components\":[\"video-player\"],\"path_list\":[\"playlet-plugin\",\"video-player\"]},\"tta5a3d31e3aecfb9b11\":{\"min_version\":\"0.0.19\",\"apis\":{\"applyRefundLife\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"continueToPay\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"booking\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\",\"object\":{\"scene\":\"3.60.0.0\",\"callbackData\":\"3.60.0.0\"}}},\"computePromotion\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\",\"object\":{\"industrySDK\":\"3.60.0.0\"}}},\"createOrder\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\",\"object\":{\"callbackUrl\":\"3.60.0.0\",\"goodsList\":{\"goodsBookInfo\":{\"advancedCancelHours\":\"3.60.0.0\"}},\"skuList\":{\"version\":\"3.60.0.0\",\"discountInfo\":{\"type\":\"3.60.0.0\",\"detail\":{\"deductInfo\":\"3.60.0.0\",\"deductInfoList\":\"3.60.0.0\"}},\"associateInfo\":{\"version\":\"3.60.0.0\",\"subcard\":\"3.60.0.0\"}},\"bookInfo\":{\"itemBookInfoList\":{\"poiId\":\"3.60.0.0\",\"shopName\":\"3.60.0.0\",\"outShopId\":\"3.60.0.0\",\"goodsId\":\"3.60.0.0\",\"bookStartTime\":\"3.60.0.0\",\"bookEndTime\":\"3.60.0.0\",\"reservationInfoList\":\"3.60.0.0\",\"skuId\":\"3.60.0.0\"}},\"payScene\":\"3.60.0.0\",\"deliveryInfo\":\"3.60.0.0\",\"addressInfo\":{\"version\":\"3.60.0.0\",\"lode\":\"3.60.0.0\",\"lade\":\"3.60.0.0\"},\"fulfillType\":\"3.60.0.0\",\"couponInfo\":\"3.60.0.0\",\"discountInfo\":{\"detail\":{\"goodsDiscount\":{\"skuId\":\"3.60.0.0\",\"marketingInfo\":{\"code\":\"3.60.0.0\",\"creatorType\":\"3.60.0.0\"}}},\"useMergedMarketingApi\":\"3.60.0.0\"},\"payment\":{\"limitPay\":\"3.60.0.0\"}}}},\"createMerchantOrder\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"continueToPayLife\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"lifePay\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"applyRefund\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\",\"object\":{\"skuList\":\"3.60.0.0\",\"refundInfo\":{\"feeDetailsList\":\"3.60.0.0\"},\"itemOrderList\":{\"couponRefundAmount\":\"3.60.0.0\",\"deductFeeAmount\":\"3.60.0.0\",\"refundRelatedItemType\":\"3.60.0.0\"},\"isRefundRelatedOrderOnly\":\"3.60.0.0\",\"refundRelatedOrderList\":\"3.60.0.0\"}}},\"getGoodsPromotion\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"openTradeOrderDetail\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"confirmReceipt\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"verifyCertificates\":{\"async\":false,\"caniuse\":{\"version\":\"3.60.0.0\",\"object\":{\"orderList\":{\"object\":{\"certificateBookInfoList\":\"3.60.0.0\",\"lockKey\":\"3.60.0.0\"}},\"orderEntrySchema\":{\"version\":\"3.60.0.0\"}}}},\"pay-button\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}},\"reservation\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}},\"pay-button-life\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}},\"trade-order-detail\":{\"is_component\":true,\"type\":\"page\",\"caniuse\":{\"version\":\"3.60.0.0\"}}},\"pages\":[\"refund-apply\",\"order-confirm\",\"refund-detail\",\"info-protection\",\"purchase-tips\",\"order\",\"trade-order-detail\"],\"components\":[\"pay-button\",\"reservation\",\"pay-button-life\"],\"path_list\":[\"refund-apply\",\"order-confirm\",\"refund-detail\",\"info-protection\",\"purchase-tips\",\"order\",\"trade-order-detail\"]},\"tte21b94a67d54bb1f11\":{\"min_version\":\"0.0.3\",\"apis\":{\"quitMember\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"join-member\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}}},\"pages\":[],\"components\":[\"join-member\"],\"path_list\":[]},\"ttd206a4bb4d498b0511\":{\"min_version\":\"0.0.3\",\"apis\":{\"openRiskModal\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"getDeliveryAddress\":{\"async\":true,\"caniuse\":{\"version\":\"3.60.0.0\"}},\"address-area\":{\"is_component\":true,\"type\":\"component\",\"caniuse\":{\"version\":\"3.60.0.0\"}}},\"pages\":[],\"components\":[\"address-area\"],\"path_list\":[]},\"ttf537838a6a78ab4211\":{\"min_version\":\"0.0.2\",\"apis\":{\"reportCommercialSync\":{\"async\":false,\"caniuse\":{\"version\":\"3.60.0.0\",\"object\":{\"merchantHomePage\":\"3.60.0.0\"}}}},\"pages\":[],\"components\":[],\"path_list\":[]}}");
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        C483300Iqb.b.setTTWebDebuggingEnabled(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings("breaking_change_config_v1", "native");
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        long j;
        if (Build.VERSION.SDK_INT >= 29) {
            j = 200;
        } else {
            j = 500;
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 29) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_REQUEST_COOKIE_CONFIG});
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider) com.bytedance.bdp.appbase.ipc.HostProcessHelper.getProvider(com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return SettingsDAO.getJSONObject(CpRequestHelper.LJ, Settings.BDP_CP_REQUEST_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject ttpkgDownloadConfigAB = InnerDomainPreConnect.INSTANCE.getTtpkgDownloadConfigAB();
        if (ttpkgDownloadConfigAB == null) {
            return null;
        }
        return ttpkgDownloadConfigAB.optString("host_tag", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.TT_TMA_PROXY_LIST});
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpTrustService) BdpManager.getInst().getService(BdpTrustService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_AUTHORIZE_CONFIG});
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(MiniAppLaunchInfoPool.getMiniAppAppXLaunchInfo().length);
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        String string = Settings.BDP_RTC_CONFIG.toString();
        Intrinsics.checkNotNullExpressionValue(string, "BDP_RTC_CONFIG.toString()");
        return MiniAppSettingsHelper.getSettings(string);
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpLocalTestDevToolService) BdpManager.getInst().getService(BdpLocalTestDevToolService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new String[]{"polyfills.js?from=ttjssdk", "events.js?from=ttjssdk", "byted-yaw.js?from=ttjssdk", "webview.js?from=ttjssdk", "/page-frame.js?__tt_codecache__=1"};
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new String[]{"polyfills.js", "events.js", "byted-yaw.js", "webview.js", "page-frame.js"};
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_SPLASH_AD_CONFIG});
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpLogger.d("SplashAdViewExpand", "onRenderStart countDown finish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (BdpNpthService) BdpManager.getInst().getService(BdpNpthService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SchemaUtils$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new Regex("(\\d+)\\.(\\d+)\\.(\\d+).*").replace("16.0.2.1", "$1.$2.$3");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "storage_clean_task_interval_time_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = false;
        if (BdpAnnieConfig.LIZIZ().optInt("enable_urgent_setup", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = true;
        if (BdpAnnieConfig.LIZIZ().optInt("opt_lynx_app_service", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = true;
        if (BdpAnnieConfig.LIZIZ().optInt("lynx_model_opt", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = true;
        if (BdpAnnieConfig.LIZIZ().optInt("opt_lynx_preload", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = true;
        if (BdpAnnieConfig.LIZIZ().optInt("opt_update_activity_gp", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings("mgl_plugin_pkg_config");
        if (settings == null) {
            settings = new JSONObject();
        }
        return new GamePluginConfig(settings);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) ReusePkgManager.LIZ.getValue();
        boolean zOptBoolean = true;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("backup_pkg_enable", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) ReusePkgManager.LIZ.getValue();
        boolean zOptBoolean = true;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("reuse_enable", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        List<String> listOptListString;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_TTPKG_CONFIG});
        if (settings != null && (listOptListString = MiniAppSettingsHelper.optListString(settings, "compile_ab_block_list")) != null) {
            return listOptListString;
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("mg_sdk_network_timeout");
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        ForcePreloadManager.INSTANCE.getClass();
        return SettingsDAO.getListString((Context) ForcePreloadManager.LIZ.getValue(), Settings.BDP_TTPKG_CONFIG, Settings.BdpTtPkgConfig.FORCE_PRELOAD_LOCATIONS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (IpcRequestUtils.IHostRequest) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(IpcRequestUtils.IHostRequest.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("mg_sdk_network_timeout");
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        boolean zOptBoolean = true;
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("write_novel_data")) != null) {
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("enable_async_check", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        boolean zOptBoolean = false;
        if (settings != null) {
            zOptBoolean = settings.optBoolean("enable_performance_track", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        boolean zOptBoolean = false;
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("write_novel_data")) != null) {
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("enable_words_detect", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        int iOptInt = 10;
        if (settings != null) {
            iOptInt = settings.optInt("local_layout_cache_capcity", 10);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        long jOptLong = 31457280;
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("sdk_storage_config")) != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("per_book_limit", 31457280L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        long jOptLong = 62914560;
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("sdk_storage_config")) != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("total_limit", 62914560L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("enable_custom_info", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        boolean zOptBoolean = true;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("enable_hot_reload", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        boolean zOptBoolean = true;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("main_process_hot_reload", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("none_embed_download", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("old_fallback_async", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        boolean zOptBoolean = true;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("plugin_enable", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        int iOptInt = 2;
        if (jSONObjectLIZLLL != null) {
            iOptInt = jSONObjectLIZLLL.optInt("preload_try_times", 2);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("bdp_safe_enable", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        if (jSONObjectLIZLLL != null && (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("skip_report_components")) != null) {
            jSONArray = jSONArrayOptJSONArray;
        }
        return CollectionsKt___CollectionsKt.toSet(JsonUtils.Companion.jsonArray2List(jSONArray, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("use_component_config", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z;
        if (WebKernelSwitcherLogic.Companion.getExperimentGroup() != WebKernelSwitcherLogic.ExperimentGroup.NONE) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_api_frequency_limit_config");
        if (settings != null) {
            return settings.optJSONObject("followAwemeUser");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean = true;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_DOUYIN_CLOUD_CONFIG});
        if (settings != null) {
            zOptBoolean = settings.optBoolean(Settings.BdpDouyinCloudConfig.USE_META_TIMESTAMP.toString(), true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        String strOptString;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_TMG_JSSDK_CONFIGS});
        if (settings == null || (strOptString = settings.optString(Settings.BdpTmgJssdkConfig.BASE_DOMAIN.toString(), null)) == null) {
            return "developer.toutiao.com";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean = false;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_PUBLISH_VIDEO_CONFIG});
        if (settings != null) {
            zOptBoolean = settings.optBoolean("customStickerImagePath", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean = false;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_PUBLISH_VIDEO_CONFIG});
        if (settings != null) {
            zOptBoolean = settings.optBoolean("videoPath", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean = false;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_PUBLISH_VIDEO_CONFIG});
        if (settings != null) {
            zOptBoolean = settings.optBoolean("videoIdWithoutAnchor", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        Lazy lazy = BdpPublishVideoConfig.LIZ;
        sb.append((String) BdpPublishVideoConfig.LIZLLL.getValue());
        sb.append("/api/apps/game/bridge/get_video_id");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (ICallHostEvent) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(ICallHostEvent.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject jSONObject = (JSONObject) BdpEnvVarUtils.LIZ.getValue();
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("inject_opt");
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject jSONObject = (JSONObject) BdpEnvVarUtils.LIZ.getValue();
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("sp_to_file");
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) BlockALog.LIZ.getValue();
        long jOptLong = 5000;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("block_alog_duration_ms", 5000L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) BlockALog.LIZ.getValue();
        long jOptLong = 5000;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("block_event_duration_ms", 5000L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) BlockALog.LIZ.getValue();
        boolean zOptBoolean = true;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("event_ipc_sync", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) BlockALog.LIZ.getValue();
        boolean zOptBoolean = true;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("exist_unblock", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        DiagnoseSettings.LIZ.getClass();
        JSONObject jSONObject = (JSONObject) DiagnoseSettings.LIZIZ.getValue();
        boolean zOptBoolean = true;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("enable", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        DiagnoseSettings.LIZ.getClass();
        JSONObject jSONObject = (JSONObject) DiagnoseSettings.LIZIZ.getValue();
        int iOptInt = 3600;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("effective_duration", 3600);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        DiagnoseSettings.LIZ.getClass();
        JSONObject jSONObject = (JSONObject) DiagnoseSettings.LIZIZ.getValue();
        int iOptInt = 4194304;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("max_log_size", 4194304);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((AppCommonService) BdpManager.getInst().getService(AppCommonService.class)).getSettings("tt_debug_log_analyze");
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(ProcessUtil.isMainProcess(BdpBaseApp.getApplication().getApplicationContext()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject bpeaReportConfig = AbsApiHandler.Companion.getBpeaReportConfig();
        if (bpeaReportConfig != null) {
            zOptBoolean = bpeaReportConfig.optBoolean("enable");
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        List<String> listOptListString;
        JSONObject bpeaReportConfig = AbsApiHandler.Companion.getBpeaReportConfig();
        if (bpeaReportConfig == null || (listOptListString = BdpRequestHelper.optListString(bpeaReportConfig, "ignored_jsb_list")) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listOptListString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("tmg_feed_game_config");
        boolean zOptBoolean = true;
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean("restart_enable", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject libraConfig = MiniAppInitAb.getLibraConfig();
        boolean zOptBoolean = true;
        if (libraConfig != null) {
            zOptBoolean = libraConfig.optBoolean("async_init_ad", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MainSettingsProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainSettingsProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MainSettingsProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainSettingsProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson;
        BdpBaseHostSettingsService bdpBaseHostSettingsService = (BdpBaseHostSettingsService) BdpManager.getInst().getService(BdpBaseHostSettingsService.class);
        if (bdpBaseHostSettingsService == null || (settingJson = bdpBaseHostSettingsService.getSettingJson("bdp_api_opt_ab")) == null) {
            return new JSONObject();
        }
        return settingJson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z;
        if (BdpApiOptAb.INSTANCE.getApiOptJo().optInt("pre_ctx_service") == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = true;
        if (BdpApiOptAb.INSTANCE.getApiOptJo().optInt("pre_ctx_service") != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpApiOptAb bdpApiOptAb = BdpApiOptAb.INSTANCE;
        JSONArray jSONArrayOptJSONArray = bdpApiOptAb.getApiOptJo().optJSONArray("no_callback_set");
        if (jSONArrayOptJSONArray == null) {
            return bdpApiOptAb.getDEF_NO_CB_SET();
        }
        return JsonUtils.Companion.jsonArrayToSet(jSONArrayOptJSONArray);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpApiOptAb bdpApiOptAb = BdpApiOptAb.INSTANCE;
        JSONArray jSONArrayOptJSONArray = bdpApiOptAb.getApiOptJo().optJSONArray("no_pre_handle_set");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = bdpApiOptAb.getDEF_NO_PRE_HANDLE_SET();
        }
        return JsonUtils.Companion.jsonArrayToSet(jSONArrayOptJSONArray);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson;
        BdpBaseHostSettingsService bdpBaseHostSettingsService = (BdpBaseHostSettingsService) BdpManager.getInst().getService(BdpBaseHostSettingsService.class);
        if (bdpBaseHostSettingsService == null || (settingJson = bdpBaseHostSettingsService.getSettingJson("bdp_net_opt_ab")) == null) {
            return new JSONObject();
        }
        return settingJson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson;
        BdpBaseHostSettingsService bdpBaseHostSettingsService = (BdpBaseHostSettingsService) BdpManager.getInst().getService(BdpBaseHostSettingsService.class);
        if (bdpBaseHostSettingsService != null && (settingJson = bdpBaseHostSettingsService.getSettingJson("bdp_top_api_opt")) != null) {
            return settingJson;
        }
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_location_authorize");
        boolean zOptBoolean = true;
        if (settings != null) {
            zOptBoolean = settings.optBoolean("disable_repeat_request", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_location_authorize");
        boolean zOptBoolean = true;
        if (settings != null) {
            zOptBoolean = settings.optBoolean("disable_repeat_request", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_location_authorize");
        boolean zOptBoolean = true;
        if (settings != null) {
            zOptBoolean = settings.optBoolean("disable_repeat_request", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_CHOOSE_IMAGE_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) BdpChooseImageHelper.LIZIZ.getValue();
        int iOptInt = 60;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("default", 60);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Lazy lazy = BdpChooseImageHelper.LIZ;
        JSONObject jSONObject = (JSONObject) BdpChooseImageHelper.LIZ.getValue();
        if (jSONObject != null) {
            return jSONObject.optJSONObject("maxCount");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Template_loader_handler_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "TemplateLoader$loaderHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zUseKryptonInUnityGame;
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        if (iBdpScGameService != null) {
            zUseKryptonInUnityGame = iBdpScGameService.useKryptonInUnityGame();
        } else {
            zUseKryptonInUnityGame = false;
        }
        return Boolean.valueOf(zUseKryptonInUnityGame);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        HostAppInfoUtil.getHostApplication();
        return Boolean.valueOf(C485420Iu1.LIZ(true, GameSettings.MG_ENGINE_CONFIG, GameSettings.MgEngineConfig.UNITY_WEBGL2_USE_KRYPTON_IN_LYNX));
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).useEngineFirstFrameCallback());
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        AppStartUpModeConfig appStartUpModeConfig = new AppStartUpModeConfig();
        appStartUpModeConfig.processMode = "host";
        appStartUpModeConfig.launchMode = SchemaInfo.LaunchMode.HOST_STACK;
        appStartUpModeConfig.preload = false;
        return appStartUpModeConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject mpStartModeConfig = StartUpModeHelper.INSTANCE.getMpStartModeConfig();
        if (mpStartModeConfig != null) {
            return mpStartModeConfig.optJSONObject("default");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject mpStartModeConfig = StartUpModeHelper.INSTANCE.getMpStartModeConfig();
        if (mpStartModeConfig != null) {
            return mpStartModeConfig.optJSONObject("mpIds");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject mpStartModeConfig = StartUpModeHelper.INSTANCE.getMpStartModeConfig();
        if (mpStartModeConfig != null) {
            return mpStartModeConfig.optJSONObject("mpScenes");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        long jElapsedRealtime;
        Long fistInitTimestamp = MiniAppIniter.INSTANCE.getFistInitTimestamp();
        if (fistInitTimestamp != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - fistInitTimestamp.longValue();
        } else {
            jElapsedRealtime = -1;
        }
        return Long.valueOf(jElapsedRealtime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MiniAppStatusListenerIpc) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(MiniAppStatusListenerIpc.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MiniGameEventListenerIpc) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MiniGameEventListenerIpc.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(BdpBaseApp.getApplication()), "bdp/interactLaunchInfo/appX");
        file.mkdirs();
        return file;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(!((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).canPreloadUnityPackage());
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(TMThreadUtils.LIZIZ().getLooper());
        QmiHandler.setName2(transmitHandler, "DouyinReadPhoneStateFuseSystem$NetworkTypeProxy$asyncHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(TMThreadUtils.LIZIZ().getLooper());
        QmiHandler.setName2(transmitHandler, "TimonLogLifecycleService$Companion$sLogHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        final Looper looper = TMThreadUtils.LIZIZ().getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.03lc
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    Object obj = message.obj;
                    if (!TypeIntrinsics.isMutableList(obj)) {
                        obj = null;
                    }
                    List list = (List) obj;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((Function0) it.next()).invoke();
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "DelayActionSystem$Companion$sAsyncHandler$2_invoke");
        return (HandlerC980103lc) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(TMThreadUtils.LIZIZ().getLooper());
        QmiHandler.setName2(transmitHandler, "FeatInitialReporter$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        final Looper looper = TMThreadUtils.LIZIZ().getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "TMThreadUtils.handlerThread.looper");
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0IUe
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v0 */
            /* JADX WARN: Type inference failed for: r6v2, types: [boolean] */
            public static void LJI(Message message) throws JSONException {
                int iLIZJ;
                int i = message.what;
                if (i != 1) {
                    if (i != 1000) {
                        if (i == 1001) {
                            CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList = C471510IUg.LIZ;
                            if (copyOnWriteArrayList.size() > 0) {
                                Iterator<Function0<Unit>> it = copyOnWriteArrayList.iterator();
                                while (it.hasNext()) {
                                    it.next().invoke();
                                }
                                C471510IUg.LIZ.clear();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Map<Integer, C471500IUf> map = TMReportCache.LIZIZ;
                    if (!map.isEmpty()) {
                        Iterator it2 = ((LinkedHashMap) map).values().iterator();
                        int i2 = 0;
                        while (it2.hasNext()) {
                            i2 += ((C471500IUf) it2.next()).LIZIZ;
                        }
                        for (Map.Entry entry : ((LinkedHashMap) TMReportCache.LIZIZ).entrySet()) {
                            C471500IUf c471500IUf = (C471500IUf) entry.getValue();
                            Application application = TMEnv.LJ;
                            if (application != null) {
                                iLIZJ = C1246500iQv.LIZJ(application);
                            } else {
                                iLIZJ = 0;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("api_id", ((Number) entry.getKey()).intValue());
                            jSONObject.put("main_process", iLIZJ);
                            jSONObject.put("count", c471500IUf.LIZIZ);
                            jSONObject.put("sum_count", i2);
                            jSONObject.put("helios_setup", c471500IUf.LIZLLL);
                            jSONObject.put("ruler_setup", c471500IUf.LIZJ);
                            jSONObject.put("ruler_ready", c471500IUf.LJ);
                            jSONObject.put("main_thread", c471500IUf.LJFF);
                            jSONObject.put("cost", Float.valueOf(c471500IUf.LJII));
                            jSONObject.put("basicModeEnable", TMEnv.LIZ() ? 1 : 0);
                            jSONObject.put("is_intercept", c471500IUf.LJIIIIZZ);
                            jSONObject.put("hit_report", c471500IUf.LJIIIZ);
                            TMDataCollector.INSTANCE.reportAppLog("timon_api_call", jSONObject, false, null);
                        }
                        ((LinkedHashMap) TMReportCache.LIZIZ).clear();
                        return;
                    }
                    return;
                }
                Lazy lazy = TMReportCache.LIZ;
                Object obj = message.obj;
                if (obj != null) {
                    C471380ITt c471380ITt = (C471380ITt) obj;
                    if (c471380ITt.LIZJ && c471380ITt.LIZIZ) {
                        TMReportCache.LIZJ = false;
                    }
                    Map<Integer, C471500IUf> map2 = TMReportCache.LIZIZ;
                    if (!map2.containsKey(Integer.valueOf(c471380ITt.LIZ))) {
                        map2.put(Integer.valueOf(c471380ITt.LIZ), new C471500IUf(c471380ITt.LIZ));
                    }
                    C471500IUf c471500IUf2 = (C471500IUf) ((LinkedHashMap) map2).get(Integer.valueOf(c471380ITt.LIZ));
                    if (c471500IUf2 != null) {
                        Long l = c471380ITt.LJI;
                        if (l != null) {
                            l.longValue();
                            if (c471500IUf2.LIZIZ > 0) {
                                c471500IUf2.LJII = (c471500IUf2.LJII * (r1 / (r1 + 1))) + (c471380ITt.LJI.longValue() * (1 / (c471500IUf2.LIZIZ + 1)));
                            } else {
                                c471500IUf2.LJII = c471380ITt.LJI.longValue();
                            }
                        }
                        if (c471380ITt.LIZJ) {
                            c471500IUf2.LIZLLL++;
                        }
                        if (c471380ITt.LIZIZ) {
                            c471500IUf2.LIZJ++;
                        }
                        if (c471380ITt.LIZLLL) {
                            c471500IUf2.LJ++;
                        }
                        if (c471380ITt.LJ) {
                            c471500IUf2.LJFF++;
                        }
                        if (c471380ITt.LJFF) {
                            c471500IUf2.LJI++;
                        }
                        c471500IUf2.LIZIZ++;
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timonbase.report.TMReportCache.ApiCallEvent");
            }
        };
        QmiHandler.setName2(transmitHandler, "TMReportCache$reportHandler$2_invoke");
        return (HandlerC471490IUe) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(TMThreadUtils.LIZIZ().getLooper());
        QmiHandler.setName2(transmitHandler, "TimonCombineLog$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(TMThreadUtils.LIZIZ().getLooper());
        QmiHandler.setName2(transmitHandler, "TMTimer$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        try {
            return C472780IZd.LIZIZ("hg_single_xplay_game");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.MiniGameCloudSettings$Companion$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.BDP_FILE_SYSTEM_CONFIG.toString());
        boolean zOptBoolean = false;
        if (jSONObjectLIZIZ != null) {
            zOptBoolean = jSONObjectLIZIZ.optBoolean(GameSettings.BdpFileSystemConfig.GAME_USE_USER_DIR_CHECK_OPTMIZATION.toString(), false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.BDP_FILE_SYSTEM_CONFIG.toString());
        boolean zOptBoolean = false;
        if (jSONObjectLIZIZ != null) {
            zOptBoolean = jSONObjectLIZIZ.optBoolean(GameSettings.BdpFileSystemConfig.DISABLE_PATH_CROSS.toString(), false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject value = MiniGameCloudSettings.LIZ.getValue();
        int iOptInt = 90;
        if (value != null) {
            iOptInt = value.optInt("network_dialog_frequency_s", 90);
        }
        return Integer.valueOf(iOptInt * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_HLG_CONFIG.toString());
        if (jSONObjectLIZLLL == null) {
            return new JSONObject();
        }
        return jSONObjectLIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) InteractStartUpModeHelper.LIZIZ.getValue();
        if (jSONObject != null) {
            return jSONObject.optJSONObject("default");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_PREDEFINE_CONFIG.toString());
        int iOptInt = 2;
        if (jSONObjectLIZLLL != null && (jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("android")) != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("limitJscCount", 2);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        NormalGameRuntimeCache normalGameRuntimeCache = NormalGameRuntimeCache.LIZ;
        JSONObject jSONObject = (JSONObject) NormalGameRuntimeCache.LJIIIZ.getValue();
        int iOptInt = CameraPositionSearchWaitTime.DEFAULT;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("limitFileCount", CameraPositionSearchWaitTime.DEFAULT);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        NormalGameRuntimeCache normalGameRuntimeCache = NormalGameRuntimeCache.LIZ;
        JSONObject jSONObject = (JSONObject) NormalGameRuntimeCache.LJIIIZ.getValue();
        long jOptLong = 4194304;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("limitJsFile", 4194304L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        NormalGameRuntimeCache normalGameRuntimeCache = NormalGameRuntimeCache.LIZ;
        JSONObject jSONObject = (JSONObject) NormalGameRuntimeCache.LJIIIZ.getValue();
        long jOptLong = 4194304;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("limitTotalFile", 4194304L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MG_PREDEFINE_CONFIG.toString());
        if (jSONObjectLIZIZ != null && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectLIZIZ, "android")) != null) {
            return JSONObjectProtectorUtils.getJSONObject(jSONObject, LiveAudienceAvatarConfig.DEFAULT);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        UnityGameRuntimeCache unityGameRuntimeCache = UnityGameRuntimeCache.LIZ;
        JSONObject jSONObject = (JSONObject) UnityGameRuntimeCache.LJIIIIZZ.getValue();
        long jOptLong = 31457280;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("limitDataFile", 31457280L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) InteractStartUpModeHelper.LIZIZ.getValue();
        if (jSONObject != null) {
            return jSONObject.optJSONObject("mpIds");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        UnityGameRuntimeCache unityGameRuntimeCache = UnityGameRuntimeCache.LIZ;
        JSONObject jSONObject = (JSONObject) UnityGameRuntimeCache.LJIIIIZZ.getValue();
        int iOptInt = 3;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("limitFileCount", 3);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        UnityGameRuntimeCache unityGameRuntimeCache = UnityGameRuntimeCache.LIZ;
        JSONObject jSONObject = (JSONObject) UnityGameRuntimeCache.LJIIIIZZ.getValue();
        long jOptLong = 4194304;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("limitJsFile", 4194304L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        UnityGameRuntimeCache unityGameRuntimeCache = UnityGameRuntimeCache.LIZ;
        JSONObject jSONObject = (JSONObject) UnityGameRuntimeCache.LJIIIIZZ.getValue();
        long jOptLong = 67108864;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("limitTotalFile", 67108864L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        UnityGameRuntimeCache unityGameRuntimeCache = UnityGameRuntimeCache.LIZ;
        JSONObject jSONObject = (JSONObject) UnityGameRuntimeCache.LJIIIIZZ.getValue();
        long jOptLong = 31457280;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("limitWasmFile", 31457280L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MG_PREDEFINE_CONFIG.toString());
        if (jSONObjectLIZIZ != null && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectLIZIZ, "android")) != null) {
            return JSONObjectProtectorUtils.getJSONObject(jSONObject, "unity");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean = true;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_CP_REQUEST_CONFIG});
        if (settings != null) {
            zOptBoolean = settings.optBoolean(Settings.BdpCpRequestConfig.ENABLE_MINIGAME_NETWORK_LOGIC_ALIGN.toString(), true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        List<String> innerDomainList = NetBusFlavor.getInnerDomainList();
        if (innerDomainList != null && !innerDomainList.isEmpty()) {
            Intrinsics.checkNotNullExpressionValue(innerDomainList, "{\n            list\n        }");
            return innerDomainList;
        }
        return NetLegalConstant$SpecificDomain.INNER_DOMAIN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ProcessManager.getApplication()), "bdp/miniGameLaunchInfo/appX");
        file.mkdirs();
        return file;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((IBdpAppXMiniGameViewService) BdpManager.getInst().getService(IBdpAppXMiniGameViewService.class)).getMiniAppXLaunchInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.TMA_STARTUP_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_TIMELINE_REPORT_CONFIG.toString());
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("lasted_draw_call_fetch_disable", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_TIMELINE_REPORT_CONFIG.toString());
        long jOptLong = 15;
        if (jSONObjectLIZLLL != null) {
            jOptLong = jSONObjectLIZLLL.optLong("fp_timeout_time", 15L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_LAUNCH_ERROR_CONFIG.toString());
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("collect_disable", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_TIMELINE_REPORT_CONFIG.toString());
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("time_out_diagnosis_disable", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_TIMELINE_REPORT_CONFIG.toString());
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("tti_no_arrive_diagnosis_disable", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_TIMELINE_REPORT_CONFIG.toString());
        long jOptLong = 15;
        if (jSONObjectLIZLLL != null) {
            jOptLong = jSONObjectLIZLLL.optLong("tti_timeout_time", 15L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Dialog dialog;
        WeakReference<Dialog> weakReference = ShareScreenshotDialogHelper.LIZ;
        if (weakReference != null && (dialog = weakReference.get()) != null) {
            dialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z;
        if ((((Number) ViewNumberReporterAB.LIZ.getValue()).intValue() & Integer.MIN_VALUE) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(((Number) ViewNumberReporterAB.LIZ.getValue()).intValue() & UserPublishActiveness.INVALID_VALUE & 65535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(((((Number) ViewNumberReporterAB.LIZ.getValue()).intValue() & UserPublishActiveness.INVALID_VALUE) >> 16) & 65535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "view_number_reporter", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        ABManager aBManager = ABManager.getInstance();
        C470560IQp c470560IQp = C2EntryBringStrong.LIZ;
        C470560IQp c470560IQp2 = (C470560IQp) aBManager.getValueSafely(true, "c2_entry_bring_strong", 31744, C470560IQp.class, c470560IQp);
        if (c470560IQp2 != null) {
            return c470560IQp2;
        }
        return c470560IQp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_homepage_right_icon_fix_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = ECUncommonImageFormatSetting.LIZ;
        List list = (List) settingsManager.getValueSafely("ec_comment_uncommon_image_formats", ArrayList.class, arrayList);
        if (list == null) {
            ArrayList<String> arrayList2 = ECUncommonImageFormatSetting.LIZ;
            return arrayList;
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z;
        if (((Number) AddLifeLiveTabExp.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        SearchMixTitleWrapOptConfig searchMixTitleWrapOptConfig = SearchMixTitleWrapOptExperiment.LIZ;
        ABManager aBManager = ABManager.getInstance();
        SearchMixTitleWrapOptConfig searchMixTitleWrapOptConfig2 = SearchMixTitleWrapOptExperiment.LIZ;
        SearchMixTitleWrapOptConfig searchMixTitleWrapOptConfig3 = (SearchMixTitleWrapOptConfig) aBManager.getValueSafely(true, "general_search_title_wrap_optimized_ab", 31744, SearchMixTitleWrapOptConfig.class, searchMixTitleWrapOptConfig2);
        if (searchMixTitleWrapOptConfig3 != null) {
            return searchMixTitleWrapOptConfig3;
        }
        return searchMixTitleWrapOptConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "collect_expose_ui_size_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(Keva.getRepo("ab_repo_cold_boot").getInt("looper_monitor_opt_v4", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        ABManager aBManager = ABManager.getInstance();
        C0IQV c0iqv = ServerChooseUnConsumedScoreConfig.LIZ;
        C0IQV c0iqv2 = (C0IQV) aBManager.getValueSafely(true, "server_choose_unconsumed_score_config", 31744, C0IQV.class, c0iqv);
        if (c0iqv2 == null) {
            C0IQV c0iqv3 = ServerChooseUnConsumedScoreConfig.LIZ;
            return c0iqv;
        }
        return c0iqv2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0ISL c0isl = LeaveChatBlackMsgTypeSettings.LIZ;
        C0ISL c0isl2 = (C0ISL) settingsManager.getValueSafely("im_leave_chat_config", C0ISL.class, c0isl);
        if (c0isl2 == null) {
            C0ISL c0isl3 = LeaveChatBlackMsgTypeSettings.LIZ;
            return c0isl;
        }
        return c0isl2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(((C0ISL) LeaveChatBlackMsgTypeSettings.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_mango_share_panel_group_check_count", 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper.INSTANCE.getClass();
        JSONObject jSONObject = (JSONObject) com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper.LIZIZ.getValue();
        if (jSONObject != null) {
            return jSONObject.optJSONObject("default");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Template_loader_handler_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "TemplateLoader$loaderHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper.INSTANCE.getClass();
        JSONObject jSONObject = (JSONObject) com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper.LIZIZ.getValue();
        if (jSONObject != null) {
            return jSONObject.optJSONObject("mpIds");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpAppSettings.Companion companion = BdpAppSettings.Companion;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
        return companion.get(hostApplication, "com.bytedance.bdp.app.minigame").getSettings("bdp_game_engine_change_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Lazy lazy = SeriesCollectGuideButtonBlacklistSettings.LIZ;
        return CollectionsKt___CollectionsKt.toList(StringsKt__StringsKt.split$default((CharSequence) SeriesCollectGuideButtonBlacklistSettings.LIZ.getValue(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = SearchCardsWithDividerSettings.LIZ;
        ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("search_cards_with_divider", ArrayList.class, arrayList);
        if (arrayList2 != null) {
            return arrayList2;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.TMA_STARTUP_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(((HandlerThread) SensorHandler.LIZ.getValue()).getLooper());
        QmiHandler.setName2(transmitHandler, "SensorHandler$sensorHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_device_scores");
        if (settings != null) {
            return Double.valueOf(settings.optDouble("overall"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject bdpHostProcessAb = MiniAppPreloadDegradeBySceneOpt.INSTANCE.getBdpHostProcessAb();
        if (bdpHostProcessAb != null) {
            zOptBoolean = bdpHostProcessAb.optBoolean("opt");
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject sdkConfig = MiniAppCloudSync.getSdkConfig("plugin_sdk");
        if (sdkConfig != null) {
            return sdkConfig.optJSONObject("industry_sdk_plugin_map");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject libra = PluginManager.getLibra();
        boolean zOptBoolean = true;
        if (libra != null) {
            zOptBoolean = libra.optBoolean("curing_config_enable", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject gameEnginePluginSettings = PluginManager.getGameEnginePluginSettings();
        if (gameEnginePluginSettings != null) {
            zOptBoolean = gameEnginePluginSettings.optBoolean("enable_predownload");
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpAppSettings.Companion companion = BdpAppSettings.Companion;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        return companion.get(hostApplication, "com.bytedance.bdp.app.minigame").getSettings("mg_engine_plugin");
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject libra = PluginManager.getLibra();
        boolean zOptBoolean = false;
        if (libra != null) {
            zOptBoolean = libra.optBoolean("pre_download_cloud_plugins", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject libra = PluginManager.getLibra();
        boolean zOptBoolean = true;
        if (libra != null) {
            zOptBoolean = libra.optBoolean("pre_download_if_needed", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject libra = PluginManager.getLibra();
        boolean zOptBoolean = true;
        if (libra != null) {
            zOptBoolean = libra.optBoolean("preload_depend_plugins", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject;
        JSONObject libra = PreloadDegradeStrategy.getLibra();
        if (libra == null || (jSONObject = libra.optJSONObject("_common_strategy_")) == null) {
            jSONObject = new JSONObject();
        }
        return new DegradeStrategyConfig(jSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject libra = PreloadDegradeStrategy.getLibra();
        boolean zOptBoolean = false;
        if (libra != null) {
            zOptBoolean = libra.optBoolean("degrade_unisus_init", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z;
        if (PreloadDegradeStrategy.getStrategyService().getActiveUser() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject hostSettings = SplashAdConfigHelper.INSTANCE.getHostSettings();
        boolean zOptBoolean = false;
        if (hostSettings != null) {
            zOptBoolean = hostSettings.optBoolean("open", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject hostSettings = SplashAdConfigHelper.INSTANCE.getHostSettings();
        long jOptLong = 2000;
        if (hostSettings != null) {
            jOptLong = hostSettings.optLong("time_out_for_render", 2000L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject hostSettings = SplashAdConfigHelper.INSTANCE.getHostSettings();
        long jOptLong = 1000;
        if (hostSettings != null) {
            jOptLong = hostSettings.optLong("time_out_for_view", 1000L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_INDUSTRY_APP_OFFLINE_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean = false;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_FILE_SYSTEM_CONFIG});
        if (settings != null) {
            zOptBoolean = settings.optBoolean(Settings.BdpFileSystemConfig.ENABLE_SUPER_DIR_PATH.toString());
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MiniAppCardIpcProvider) MiniAppLaunchInfoPool.getAppXProcessMonitor().getBdpIpc().create(MiniAppCardIpcProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BREAKING_CHANGE_CONFIG, Settings.BreakingChangeConfig.JS});
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BREAKING_CHANGE_CONFIG, Settings.BreakingChangeConfig.NATIVE});
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return SettingsDAO.getJSONObject(BdpBaseApp.getApplication(), Settings.BDP_CPU_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
        if (settings != null) {
            zOptBoolean = settings.optBoolean("enable_auto_test_replay");
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new HashSet(SettingsDAO.getListString(BdpBaseApp.getApplication(), Settings.BDP_INVOKE_EVENT_SETTINGS, Settings.BdpInvokeEvent.HIGH_SAMPLING_RATE_APIS));
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new HashSet(SettingsDAO.getListString(BdpBaseApp.getApplication(), Settings.BDP_INVOKE_EVENT_SETTINGS, Settings.BdpInvokeEvent.IGNORE_APIS));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        List<String> innerDomainList = NetBusFlavor.getInnerDomainList();
        if (innerDomainList != null && !innerDomainList.isEmpty()) {
            Intrinsics.checkNotNullExpressionValue(innerDomainList, "{\n            list\n        }");
            return innerDomainList;
        }
        return NetLegalConstant$SpecificDomain.INNER_DOMAIN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_hot_reload_config");
        if (settingJson == null) {
            return new JSONObject();
        }
        return settingJson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Long.valueOf(WebKernelSwitcherLogic.Companion.getConfig().optLong("max_waiting_time", -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(WebKernelSwitcherLogic.Companion.getConfig().optBoolean("open_loading_page_optimize", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(WebKernelSwitcherLogic.Companion.getConfig().optInt("predict_decide_percent", 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Long.valueOf(WebKernelSwitcherLogic.Companion.getConfig().optLong("predict_decide_time", PageSessionHandleDelay.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean = false;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_STABILITY_CONFIG});
        if (settings != null) {
            zOptBoolean = settings.optBoolean("use_origin_line_up");
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return PrefetchVariableUtils.INSTANCE.formatKeys(SetsKt__SetsKt.setOf((Object[]) new String[]{"BDP_WGS84_LATITUDE", "BDP_WGS84_LONGITUDE", "BDP_GCJ02_LATITUDE", "BDP_GCJ02_LONGITUDE"}));
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int iOptInt;
        JSONObject configJo = ResidentMemoryManager.INSTANCE.getConfigJo();
        if (configJo != null) {
            iOptInt = configJo.optInt("miniapp_kill_time_min");
        } else {
            iOptInt = 5;
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject configJo = ResidentMemoryManager.INSTANCE.getConfigJo();
        if (configJo != null) {
            return configJo.optJSONArray("revisit_opt_ja");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_android_on_memory_warning_callback_async");
        if (settings != null) {
            zOptBoolean = settings.optBoolean("on_memory_warning_callback_async");
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MainStrategyProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainStrategyProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        if (!HomePageSlideABHelper.INSTANCE.getEnableHomePageSlide()) {
            return Boolean.FALSE;
        }
        if (TranslucentHelper.INSTANCE.getUseTransparentConvert()) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(SettingsDAO.getBoolean(BdpBaseApp.getApplication(), true, Settings.BDP_ONRESUME_MINIAPP_START_BLOCK));
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        SensitiveService sensitiveService = (SensitiveService) BdpManager.getInst().getService(SensitiveService.class);
        if (sensitiveService != null && sensitiveService.isServiceEnable()) {
            sensitiveService.preloadService();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONObject configJson = AuthorizeConfig.Companion.getConfigJson();
        if (configJson == null || (jSONObjectOptJSONObject = configJson.optJSONObject("access_record_settings")) == null || (strOptString = jSONObjectOptJSONObject.optString("schema", "aweme://lynxview?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fmicro%2Fminiprogram_authorization_douyin%2Fdouyin%2Fpages%2Findex%2Ftemplate.js&popup_enter_type=right&title=使用记录")) == null) {
            return "aweme://lynxview?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fmicro%2Fminiprogram_authorization_douyin%2Fdouyin%2Fpages%2Findex%2Ftemplate.js&popup_enter_type=right&title=使用记录";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONObject configJson = AuthorizeConfig.Companion.getConfigJson();
        if (configJson == null || (jSONObjectOptJSONObject = configJson.optJSONObject("phone_number_settings")) == null || (strOptString = jSONObjectOptJSONObject.optString("add_phone_number_schema", "sslocal://lynxview?enable_prefetch=1&page=mobileList&channel=phone_number_manage_douyin&bundle=pages/mobile_add/template.js&hide_nav_bar=true&should_full_screen=1&container_bg_color=ffffff&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fopen%2Fability%2Fmicro%2Fphone_number_manage_douyin%2Fdouyin%2Fpages%2Fmobile_add%2Ftemplate.js")) == null) {
            return "sslocal://lynxview?enable_prefetch=1&page=mobileList&channel=phone_number_manage_douyin&bundle=pages/mobile_add/template.js&hide_nav_bar=true&should_full_screen=1&container_bg_color=ffffff&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fopen%2Fability%2Fmicro%2Fphone_number_manage_douyin%2Fdouyin%2Fpages%2Fmobile_add%2Ftemplate.js";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JsonUtils.Companion companion = JsonUtils.Companion;
        JSONObject configJson = AuthorizeConfig.Companion.getConfigJson();
        JSONArray jSONArrayOptJSONArray = null;
        if (configJson != null && (jSONObjectOptJSONObject = configJson.optJSONObject("phone_number_settings")) != null) {
            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("check_usable_list");
        }
        return companion.jsonArray2List(jSONArrayOptJSONArray, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONObject configJson = AuthorizeConfig.Companion.getConfigJson();
        if (configJson == null || (jSONObjectOptJSONObject = configJson.optJSONObject("phone_number_settings")) == null || (strOptString = jSONObjectOptJSONObject.optString("manage_phone_number_schema", "sslocal://lynxview?enable_prefetch=1&page=mobileList&channel=phone_number_manage_douyin&bundle=pages/mobile_list/template.js&hide_nav_bar=true&should_full_screen=1&container_bg_color=ffffff&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fopen%2Fability%2Fmicro%2Fphone_number_manage_douyin%2Fdouyin%2Fpages%2Fmobile_list%2Ftemplate.js")) == null) {
            return "sslocal://lynxview?enable_prefetch=1&page=mobileList&channel=phone_number_manage_douyin&bundle=pages/mobile_list/template.js&hide_nav_bar=true&should_full_screen=1&container_bg_color=ffffff&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fopen%2Fability%2Fmicro%2Fphone_number_manage_douyin%2Fdouyin%2Fpages%2Fmobile_list%2Ftemplate.js";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject configJson = AuthorizeConfig.Companion.getConfigJson();
        if (configJson != null) {
            return configJson.optJSONArray("micro_apk_setting");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ProcessManager.getApplication()), "bdp/miniAppLaunchInfo/appX");
        file.mkdirs();
        return file;
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application application = ProcessManager.getApplication();
        String packageName = ProcessManager.getApplication().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "application.packageName");
        return new ProcessMonitor(application, MainDefaultIpcService.class, packageName, "hostProcess", ProcessType.Host);
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_MONITOR_CONFIG});
        if (settings == null) {
            settings = new JSONObject();
        }
        return Boolean.valueOf(settings.optBoolean("enable_page_collector", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new UnisusMiniGameSettings(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (UnisusSettingsProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(UnisusSettingsProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (UnisusSettingsProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(UnisusSettingsProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean = false;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_STABILITY_CONFIG});
        if (settings != null) {
            zOptBoolean = settings.optBoolean("use_origin_line_up");
        }
        return Boolean.valueOf(true ^ zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject subscribeSetting = MiniAppSubscribeMessageService.Companion.getSubscribeSetting();
        if (subscribeSetting != null) {
            zOptBoolean = subscribeSetting.optBoolean(Settings.BdpSubscribeMessageConfig.LCP_PRELOAD.toString());
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(Settings.BDP_SUBSCRIBE_MESSAGE_CONFIG.toString());
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_CUSTOM_NAVIGATIONBAR_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(BaseBundleHotUpdateHelper.mHandlerThread.getLooper());
        QmiHandler.setName2(transmitHandler, "BaseBundleHotUpdateHelper$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(\n  …        ).hostApplication");
        return KVUtil.getSharedPreferences(hostApplication, "tt_video_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Long.valueOf(MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_VIDEO_PLAYER_SETTINGS}).optLong("preload_timeout_duration", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_VIDEO_PLAYER_SETTINGS}).optString("m3u8_format_decoder", "hls");
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_VIDEO_PLAYER_SETTINGS}).optString("mp4_format_decoder", "mp4");
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_VIDEO_PLAYER_SETTINGS}).optBoolean("enable_engine_file_format", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_VIDEO_PLAYER_SETTINGS}).optJSONObject("sr_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject ttTmaAdSwitch = VideoAdEarnCoinsBusiness.Companion.getTtTmaAdSwitch();
        int iOptInt = 1;
        if (ttTmaAdSwitch != null) {
            iOptInt = ttTmaAdSwitch.optInt("adUnitIdType", 1);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        String strOptString;
        JSONObject ttTmaAdSwitch = VideoAdEarnCoinsBusiness.Companion.getTtTmaAdSwitch();
        if (ttTmaAdSwitch == null || (strOptString = ttTmaAdSwitch.optString("adUnitIdType1")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MainStrategyProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainStrategyProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AnnieXJSWorkerManager", 0);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "AnnieXJSWorkerManager$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (UnisusSettingsProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(UnisusSettingsProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MainCloudSyncProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainCloudSyncProvider.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        long jElapsedRealtime;
        Long hostBaseInitRealtime = MiniAppBaseInit.getHostBaseInitRealtime();
        if (hostBaseInitRealtime != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - hostBaseInitRealtime.longValue();
        } else {
            jElapsedRealtime = -1;
        }
        return Long.valueOf(jElapsedRealtime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        MiniAppTTWebLoadStateManager.LIZ.getClass();
        JSONObject jSONObject = (JSONObject) MiniAppTTWebLoadStateManager.LJIIJ.getValue();
        boolean z = true;
        if (jSONObject != null && jSONObject.optInt("enable_try_download", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        MiniAppTTWebLoadStateManager.LIZ.getClass();
        JSONObject jSONObject = (JSONObject) MiniAppTTWebLoadStateManager.LJIIJ.getValue();
        boolean z = false;
        if (jSONObject != null && jSONObject.optInt("ignore_pull_settings_fail", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        MiniAppTTWebLoadStateManager.LIZ.getClass();
        JSONObject jSONObject = (JSONObject) MiniAppTTWebLoadStateManager.LJIIJ.getValue();
        int iOptInt = 3;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("pull_settings_timeout_sec", 3);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_unisus_config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return (MiniAppEventListenerIpc) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MiniAppEventListenerIpc.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject jSONObject = (JSONObject) IndustrySDKLazyLoadAB.LIZLLL.getValue();
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("ignore_meta_access", true);
        } else {
            zOptBoolean = true;
        }
        return Boolean.valueOf(!zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) IndustrySDKLazyLoadAB.LIZLLL.getValue();
        boolean zOptBoolean = false;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("enable", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) IndustrySDKLazyLoadAB.LIZLLL.getValue();
        int iOptInt = UserPublishActiveness.INVALID_VALUE;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("min_js_sdk_version", UserPublishActiveness.INVALID_VALUE);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJsonNoLog = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJsonNoLog("bdp_industry_sdk_lazy_load");
        if (settingJsonNoLog != null && settingJsonNoLog.has("enable")) {
            return settingJsonNoLog;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) IndustrySDKLazyLoadAB.LIZ.getValue();
        boolean zOptBoolean = true;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("enable", true);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_merge_runtime_ab");
        if (settingJson == null) {
            return new JSONObject();
        }
        return settingJson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = false;
        if (BdpAnnieConfig.LIZIZ().optInt("enable_preload_lynx_view", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = false;
        if (BdpAnnieConfig.LIZIZ().optInt("enable_preload_jsc_by_type", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = false;
        if (BdpAnnieConfig.LIZIZ().optInt("enable_urgent_lynx_view", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(JsonUtils.Companion.jsonArray2List(BdpAnnieConfig.LIZIZ().optJSONArray("has_annie_appId_list"), true));
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasAnnieAppIds: ");
            sb.append(hashSet);
            BdpLogger.i("BdpAnnieConfig", StringBuilderCache.release(sb));
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JsonUtils.Companion companion = JsonUtils.Companion;
        Lazy lazy = BdpAnnieConfig.LIZ;
        HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(companion.jsonArray2List(((JSONObject) BdpAnnieConfig.LIZIZ.getValue()).optJSONArray("appIds"), true));
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mergeLynxRuntimeAppIds: ");
            sb.append(hashSet);
            BdpLogger.i("BdpAnnieConfig", StringBuilderCache.release(sb));
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(JsonUtils.Companion.jsonArray2List(BdpAnnieConfig.LIZIZ().optJSONArray("merge_runtime_list"), true));
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("merge_runtime_list: ");
            sb.append(hashSet);
            BdpLogger.i("BdpAnnieConfig", StringBuilderCache.release(sb));
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_anniex_config");
        if (settings == null) {
            settings = new JSONObject();
        }
        String applist = settings.optString("path_check_list", "tta38cd5313ca659de,tt5daf2b12c2857910,ttb75ec1e32866e51501,tt2a365c8bb51cb329");
        Intrinsics.checkNotNullExpressionValue(applist, "applist");
        return StringsKt__StringsKt.split$default((CharSequence) applist, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(Math.max(5, SettingsDAO.getInt(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 10, Settings.BDP_TTPKG_CONFIG, Settings.BdpTtPkgConfig.SUBPKG_CACHE_COUNT)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) PlayLetPluginAb.LIZ.getValue();
        boolean z = false;
        if (jSONObject != null && jSONObject.optBoolean("delay_cp_page_frame") && ((Boolean) PlayLetPluginAb.LIZIZ.getValue()).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = (JSONObject) PlayLetPluginAb.LIZ.getValue();
        boolean z = false;
        if (jSONObject != null && jSONObject.optBoolean("preload_extend_path_frame") && ((Boolean) PlayLetPluginAb.LIZIZ.getValue()).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_pkg_reuse");
        if (settingJson != null && settingJson.has("reuse_enable")) {
            return settingJson;
        }
        if (DebugUtil.DEBUG && BdpLocalAB.BdpPkgReuse.getValue()) {
            return new JSONObject().put("reuse_enable", true).put("backup_pkg_enable", true);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        C0IT6 c0it6 = C0IT6.LIZ;
        if (C0IT6.LIZIZ == null) {
            synchronized (c0it6) {
                if (C0IT6.LIZIZ == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AnimWorkThread");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "AnimExecutor_work_workHandler");
                    C0IT6.LIZIZ = transmitHandler;
                }
            }
        }
        TransmitHandler transmitHandler2 = C0IT6.LIZIZ;
        Intrinsics.checkNotNull(transmitHandler2);
        return transmitHandler2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        ForcePreloadManager.INSTANCE.getClass();
        List<String> listString = SettingsDAO.getListString((Context) ForcePreloadManager.LIZ.getValue(), Settings.BDP_TTPKG_CONFIG, Settings.BdpTtPkgConfig.FORCE_PRELOAD_LAUNCH_FROMS);
        if (!listString.contains("ad")) {
            listString.add("ad");
        }
        return listString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(SettingsDAO.getBoolean(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), false, Settings.BDP_TTPKG_CONFIG, Settings.BdpTtPkgConfig.SUBPKG_PRELOAD_ALL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONArray jSONArrayOptJSONArray;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        if (settings != null && (jSONArrayOptJSONArray = settings.optJSONArray("block_characters_android")) != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && (!StringsKt__StringsKt.isBlank(strOptString))) {
                    arrayList.add(strOptString);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settingJson = bdpHostSettingService.getSettingJson("bdp_flow_ad_preload");
        boolean zOptBoolean = false;
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean("disable_preload", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settingJson = bdpHostSettingService.getSettingJson("bdp_flow_ad_optimize");
        boolean zOptBoolean = false;
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean("enable_play_when_display", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_ad_enable_config");
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("flow_ad")) != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("timeout");
        } else {
            iOptInt = 10;
        }
        return Long.valueOf(iOptInt * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settingJson = bdpHostSettingService.getSettingJson("bdp_flow_ad_preload");
        int iOptInt = 0;
        if (settingJson != null) {
            iOptInt = settingJson.optInt("preload_limit_time", 0);
        }
        return Long.valueOf(iOptInt * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settingJson = bdpHostSettingService.getSettingJson("bdp_flow_ad_preload");
        boolean zOptBoolean = false;
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean("preload_optimization", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        long jOptLong = 5242880;
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("user_storage_config")) != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("total_limit", 5242880L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        if (jSONObjectLIZLLL != null && (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("preload_components")) != null) {
            jSONArray = jSONArrayOptJSONArray;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadComponents: ");
        sb.append(jSONArray);
        BdpLogger.i("TTWebviewConfig", StringBuilderCache.release(sb));
        return CollectionsKt___CollectionsKt.toSet(JsonUtils.Companion.jsonArray2List(jSONArray, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        return new JSONObject().put("static", new JSONObject().put("device_id", hostInfo.getDeviceId("")).put("device_type", hostInfo.getDevicePlatform()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        String strOptString;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(Settings.BDP_SUBSCRIBE_MESSAGE_CONFIG.toString());
        if (settingJson == null || (strOptString = settingJson.optString(Settings.BdpSubscribeMessageConfig.AUTH_DIALOG_SCHEMA.toString())) == null) {
            return "aweme://lynxview_popup/?surl=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fmicro%2Fsubscribe_message_management_douyin%2Fdouyin%2Fpages%2Fauth_dialog%2Ftemplate.js&channel=subscribe_message_management_douyin&bundle=pages/auth_dialog/template.js&hide_nav_bar=1&should_full_screen=1&scene_from=microapp&block_back_press=1";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Boolean boolIsMiniAppPluginFreeLaunch = ((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).isMiniAppPluginFreeLaunch();
        Intrinsics.checkNotNullExpressionValue(boolIsMiniAppPluginFreeLaunch, "getInst().getService(Bdp…isMiniAppPluginFreeLaunch");
        if (boolIsMiniAppPluginFreeLaunch.booleanValue()) {
            return "[]";
        }
        return BdpBuildConstants.Companion.loadPropertiesFromAssets("miniapp-eco-core.properties", "BUILT_IN_PLUGIN_INFO");
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject bdpSettings = ((BdpAbTestService) BdpManager.getInst().getService(BdpAbTestService.class)).getBdpSettings("bdp_device_scores");
        if (bdpSettings != null) {
            return Double.valueOf(bdpSettings.optDouble("overall"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_restart_config");
        boolean z = false;
        if (settingJson != null && settingJson.optInt("restart_type") == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_restart_game_config");
        boolean z = false;
        if (settingJson != null && (jSONObjectOptJSONObject = settingJson.optJSONObject("unity_native_game")) != null && jSONObjectOptJSONObject.optInt("restart_type") == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpAppSettings.Companion companion = BdpAppSettings.Companion;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        BdpAppSettings bdpAppSettings = companion.get(context, "com.bytedance.bdp.appbase");
        bdpAppSettings.setAppSettingsHandler(BdpInnerSettingsHelper.INSTANCE);
        return bdpAppSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application application = ProcessManager.getApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ProcessManager.getApplication().getPackageName());
        sb.append(":miniappX");
        return new ProcessMonitor(application, InteractProcessXService.class, StringBuilderCache.release(sb), ":miniappX", ProcessType.MiniAppX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) throws IllegalAccessException, IllegalArgumentException {
        try {
            Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.timon.log.codec.ParamsMapCodecV1").getDeclaredField("INSTANCE").get(null);
            if (obj != null) {
                return (C0IVE) obj;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon.log.codec.ParamsCodec");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.log.cod1.archive.ApiCallCodecV1$paramsCodec$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return new C0IVE() { // from class: X.0IVD
                @Override // X.C0IVE
                public final Map<String, String> decode(String str) {
                    boolean z = TMEnv.LIZ;
                    if (!TMEnv.LIZ) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                    throw new IllegalStateException("please check params codec");
                }
            };
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Lazy lazy = TMReportCache.LIZ;
        Message.obtain((Handler) lazy.getValue(), 1000).sendToTarget();
        Message.obtain((Handler) lazy.getValue(), 1001).sendToTarget();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        if (!TMEnv.LJIJI) {
            C471510IUg.LIZIZ();
        }
        boolean z = Timon.LIZ;
        C0ITB c0itb = new C0ITB(get$arr$(312));
        ((Handler) c0itb.LIZ.getValue()).postDelayed(new C0ITC(c0itb), 60000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        try {
            C489790J2o c489790J2o = (C489790J2o) GsonProtectorUtils.fromJson(new Gson(), String.valueOf(C472780IZd.LIZIZ(GameSettings.MG_STRUCT_UI_V2.toString())), C489790J2o.class);
            if (c489790J2o == null) {
                C489790J2o c489790J2o2 = MiniGameUIExperiment.LIZ;
                return MiniGameUIExperiment.LIZ;
            }
            return c489790J2o;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ex.MiniGameUIExperiment$value$2", "inv1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            BdpLogger.e("MiniGameUIExperiment", e);
            C489790J2o c489790J2o3 = MiniGameUIExperiment.LIZ;
            return MiniGameUIExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.BDP_FEEDBACK_REPORT.toString());
        long j = 86400000;
        if (jSONObjectLIZIZ != null) {
            long jOptLong = jSONObjectLIZIZ.optLong("newest_reply_effective_time", 0L);
            if (jOptLong > 0) {
                j = jOptLong * 1000;
            }
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.BDP_FEEDBACK_REPORT.toString());
        long j = 604800000;
        if (jSONObjectLIZIZ != null) {
            long jOptLong = jSONObjectLIZIZ.optLong("red_dot_effective_time", 0L);
            if (jOptLong > 0) {
                j = jOptLong * 1000;
            }
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_PREDEFINE_CONFIG.toString());
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null && (jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("android")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(LiveAudienceAvatarConfig.DEFAULT)) != null) {
            zOptBoolean = jSONObjectOptJSONObject2.optBoolean("enableMixUnity", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        return Boolean.valueOf(SettingsDAO.getBoolean(hostApplication, true, Settings.BDP_TRACE_CONFIG, Settings.BdpTraceConfig.colseJsFileReport));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$348(kotlin.jvm.internal.AFLambdaS307S0000000_11 r3) {
        /*
            com.minigame.merge.miniapp.settings.keys.GameSettings r0 = com.minigame.merge.miniapp.settings.keys.GameSettings.MGL_HOST_AB_CONFIG
            java.lang.String r0 = r0.toString()
            org.json.JSONObject r1 = X.C472780IZd.LIZ(r0)
            if (r1 == 0) goto L2b
            java.lang.String r0 = "game_idle_config"
            org.json.JSONObject r3 = r1.optJSONObject(r0)
            r2 = 1
            r1 = 0
            if (r3 == 0) goto L2b
            java.lang.String r0 = "open"
            int r0 = r3.optInt(r0, r1)
            if (r0 != r2) goto L2b
            java.lang.String r0 = "cv_open"
            int r0 = r3.optInt(r0, r1)
            if (r0 != r2) goto L2b
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L2b:
            r2 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS307S0000000_11.invoke$348(kotlin.jvm.internal.AFLambdaS307S0000000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_scene_startmode_config_ab");
        if (settingJson == null) {
            JSONObject jSONObject = (JSONObject) InteractStartUpModeHelper.LIZIZ.getValue();
            if (jSONObject != null) {
                return jSONObject.optJSONObject("mpScenes");
            }
            return null;
        }
        return settingJson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Lazy lazy = MiniGameLaunchInfoPool.LJIIJJI;
        MiniGameViewAppXLaunchInfo miniGameViewAppXLaunchInfo = new MiniGameViewAppXLaunchInfo(((LaunchInfo) lazy.getValue()).getLaunchActivity().activityClz, ((LaunchInfo) lazy.getValue()).getServiceClass(), ((LaunchInfo) lazy.getValue()).getProcessType(), ((LaunchInfo) lazy.getValue()).getProcessMonitor());
        miniGameViewAppXLaunchInfo.LJ.addStatusListener(MiniGameLaunchInfoPool.LJII);
        return new MiniGameViewAppXLaunchInfo[]{miniGameViewAppXLaunchInfo};
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZ;
        JSONObject extra;
        StrategyManager.Strategy strategyLIZJ = SecurityMgAdCheatCheck.LIZJ();
        boolean z = false;
        if ((strategyLIZJ != null && (extra = strategyLIZJ.getExtra()) != null && extra.optBoolean("create_video_enable", false)) || ((jSONObjectLIZ = C472780IZd.LIZ(GameSettings.MGL_HOST_AB_CONFIG.toString())) != null && jSONObjectLIZ.optBoolean("create_video_enable", false))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        StrategyManager.Strategy strategy = StrategyManager.getStrategy("mg_ad_video_cheat", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「小游戏广告反作弊」获取 strategy = ");
        sb.append(strategy);
        BdpLogger.i("SecurityMgAdCheatCheck", StringBuilderCache.release(sb));
        return strategy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectLIZ;
        JSONObject extra;
        StrategyManager.Strategy strategyLIZJ = SecurityMgAdCheatCheck.LIZJ();
        boolean z = false;
        if ((strategyLIZJ != null && (extra = strategyLIZJ.getExtra()) != null && extra.optBoolean("operate_video_enable", false)) || ((jSONObjectLIZ = C472780IZd.LIZ(GameSettings.MGL_HOST_AB_CONFIG.toString())) != null && jSONObjectLIZ.optBoolean("operate_video_enable", false))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$379(kotlin.jvm.internal.AFLambdaS307S0000000_11 r2) {
        /*
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.ab.ViewNumberReporterAB.LIZIZ
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L2b
            kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 1
            r2.<init>(r1, r0)
            kotlin.random.Random$Default r0 = kotlin.random.Random.Default
            int r0 = kotlin.ranges.RangesKt.random(r2, r0)
            if (r0 != r1) goto L2b
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L2b:
            r1 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS307S0000000_11.invoke$379(kotlin.jvm.internal.AFLambdaS307S0000000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int intValue = 0;
        try {
            try {
                intValue = ABManager.getInstance().getIntValue(true, "mall_close_by_step", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.MallCloseByStepConfig", "getCloseStepEventConfig", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.js.ECBackViewMethod$Companion$closeByStepConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C0IR2 c0ir2 = ClientCtrAdjustSecondsAB.LIZ;
            C0IR2 c0ir22 = (C0IR2) aBManager.getValueSafely(true, "client_ctr_adjust_seconds_config", 31744, C0IR2.class, c0ir2);
            if (c0ir22 == null) {
                C0IR2 c0ir23 = ClientCtrAdjustSecondsAB.LIZ;
                return c0ir2;
            }
            return c0ir22;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.ab.ClientCtrAdjustSecondsAB$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C0IR2 c0ir24 = ClientCtrAdjustSecondsAB.LIZ;
            return ClientCtrAdjustSecondsAB.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int intValue;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "life_service_search_live_tab_strategy", 31744, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.AddLifeLiveTabExp$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = AddLifeLiveTabExp.LIZ;
            intValue = 0;
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ArrayList<String> arrayList = DetailLoadLatestSetting.LIZIZ;
            ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("detail_load_latest_whitelist", ArrayList.class, arrayList);
            if (arrayList2 == null) {
                ArrayList<String> arrayList3 = DetailLoadLatestSetting.LIZ;
                return arrayList;
            }
            return arrayList2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.DetailLoadLatestSetting$list$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ArrayList<String> arrayList4 = DetailLoadLatestSetting.LIZ;
            return DetailLoadLatestSetting.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        MiniAppStartUpABHelper.INSTANCE.getClass();
        KVUtil.getSharedPreferences((Context) MiniAppStartUpABHelper.LIZJ.getValue(), "oat_verify_sp").edit().clear().apply();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ArrayList<String> arrayList = ImInnerPushBlockListSetting.LIZ;
            List list = (List) settingsManager.getValueSafely("im_inner_push_black_list_setting", ArrayList.class, arrayList);
            if (list != null) {
                return list;
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.ImInnerPushBlockListSetting$blackList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        String strLIZJ = CastSettingsManager.LIZJ();
        if (strLIZJ == null) {
            return new JSONObject();
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(strLIZJ).optJSONObject("aweme_business_config");
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject;
            }
            return new JSONObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.CastSettingsManager$businessSettings$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_scene_startmode_config_ab");
        if (settingJson == null) {
            com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper.INSTANCE.getClass();
            JSONObject jSONObject = (JSONObject) com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper.LIZIZ.getValue();
            if (jSONObject != null) {
                return jSONObject.optJSONObject("mpScenes");
            }
            return null;
        }
        return settingJson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "jato_search_optimize", 31744, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.JatoSearchExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1181120gjT.LIZLLL("JatoSearchExperiment", "JatoSearchExperiment : " + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        try {
            ABManager aBManager = ABManager.getInstance();
            List<String> list = SearchDoubleColumnEnterAlbumDetailAB.LIZIZ;
            List list2 = (List) aBManager.getValueSafely(true, "search_dual_column_card_enter_album_detail_optimize", 31744, List.class, list);
            if (list2 == null) {
                List<String> list3 = SearchDoubleColumnEnterAlbumDetailAB.LIZ;
                return list;
            }
            return list2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.SearchDoubleColumnEnterAlbumDetailAB$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            List<String> list4 = SearchDoubleColumnEnterAlbumDetailAB.LIZ;
            return SearchDoubleColumnEnterAlbumDetailAB.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "search_dynamic_map_opt", 31744, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.SearchDynamicMapOpt$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1181120gjT.LIZLLL("SearchDynamicMapOpt", "SearchDynamicMapOpt : " + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "jato_search_ai_optimize", 31744, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.ab.JatoSearchAIExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1181120gjT.LIZLLL("JatoSearchAIExperiment", "JatoSearchAIExperiment : " + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "monitor_search_auto_play_event", 31744, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.abs1.MonitorSearchAutoPlayEventExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = MonitorSearchAutoPlayEventExperiment.LIZ;
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Lazy lazy = FilterToastShowText.LIZ;
        String str = (String) lazy.getValue();
        if (str != null && str.length() != 0) {
            String str2 = (String) lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(str2, "<get-text>(...)");
            return StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Function0<Unit> function0 = MiniAppBaseBundleManager.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusBaseBundleManager.class);
        if (iUnisusService != null) {
            UnisusBaseBundleManager unisusBaseBundleManager = (UnisusBaseBundleManager) iUnisusService;
            MiniAppBaseBundleManager.INSTANCE.getClass();
            MiniAppBaseBundleManager.LIZ(unisusBaseBundleManager);
            return unisusBaseBundleManager;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UnisusBaseBundleManager.class.getName());
        sb.append(" must register service before");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_basebundle_version_config");
        if (settingJson != null) {
            int iOptInt = settingJson.optInt("fix_type", 0);
            if (iOptInt != 1) {
                if (iOptInt == 2) {
                    return MiniAppBaseBundleManager.OptType.MULTI_VERSION;
                }
            } else {
                return MiniAppBaseBundleManager.OptType.FIX_VERSION_AFTER_START;
            }
        }
        return MiniAppBaseBundleManager.OptType.FIX_VERSION;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(SettingsDAO.getBoolean(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), true, Settings.BDP_PRELOAD_CONFIG, Settings.BdpPreloadConfig.ENABLE_CACHE_PKG));
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(Settings.BDP_PRELOAD_CONFIG.toString());
        if (settingJson != null && settingJson.has("ENABLE_CACHE_PKG")) {
            return settingJson;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(SettingsDAO.getBoolean(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), true, Settings.BDP_PRELOAD_CONFIG, Settings.BdpPreloadConfig.MAIN_PROCESS_ENABLE_CACHE_PKG));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_basebundle_v2");
        if (DebugUtil.DEBUG && BdpLocalAB.BaseBundleV2Enable.getValue()) {
            return new JSONObject().put("use_v2", 1).put("use_v2_preset", 1);
        }
        return settingJson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject libra;
        boolean z = true;
        if ((!DebugUtil.isLocalTest() || !BdpLocalAB.PluginDownloadDomainSort.getValue()) && ((libra = PluginManager.getLibra()) == null || !libra.optBoolean("domain_sort"))) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_plugin_sdk_experiment_ab_v2");
        if (DebugUtil.DEBUG && BdpLocalAB.XPluginExtendEnable.getValue()) {
            return new JSONObject().put("min_basebundle_version_v2", 1L).put("preload_depend_plugins", true).put("pre_download_cloud_plugins", true).put("pre_download_if_needed", true);
        }
        return settingJson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.TT_INDUSTRY_SCHEMA);
        if (jSONObject != null) {
            return jSONObject.optString("course", "");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i >= 24 && i != 26 && (settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_slide_config")) != null && settingJson.optInt("convert", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = false;
        if (DebugUtil.DEBUG) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            if (ProcessUtils.isMainProcess() && KevaSpAopHook.getSharedPreferences(hostApplication, "stark_debug_settings", 0).getBoolean("debug.stark.enable", false)) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) throws JSONException {
        JSONObject extra;
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        StrategyManager.Strategy strategy = PageClassifyInfoReporter.INSTANCE.getStrategy();
        if (strategy != null && (extra = strategy.getExtra()) != null && (jSONArrayOptJSONArray = extra.optJSONArray("mp_id_list")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArrayOptJSONArray.get(i);
                if (!(obj instanceof String) || obj == null) {
                    obj = "";
                }
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("strategies")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("mp_screen_classify_detect_text")) != null && (strOptString = jSONObjectOptJSONObject2.optString("name")) != null) {
            return new StrategyManager.Strategy(strOptString, jSONObjectOptJSONObject2.optBoolean("enable", false), jSONObjectOptJSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(64);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(64)");
        V8Serializer v8Serializer = new V8Serializer(byteBufferAllocateDirect, 1);
        v8Serializer.value((Function1<? super ObjectSerializer, Unit>) AFLambdaS364S0000000_11.get$arr$(81));
        return v8Serializer.crop();
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(SettingsDAO.getBoolean(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), true, Settings.BDP_STABILITY_CONFIG, Settings.BdpStabilityConfig.JSC_MEMORY_LOW_HANDLE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = false;
        if (DebugUtil.DEBUG) {
            z = KevaSpAopHook.getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "com.tt.miniapp.shared_prefs_prefix_new_appbrand_sp_common", 4).getBoolean("SP_KEY_MANUAL_LOAD_JS_FILE", false);
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(Math.min(10, Math.max(0, SettingsDAO.getInt(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 5, Settings.BDP_PRELOAD_CONFIG, Settings.BdpPreloadConfig.PRELOAD_PREDEFINE_COUNT))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = true;
        if (DebugUtil.DEBUG) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            if (!KevaSpAopHook.getSharedPreferences(hostApplication, "com.tt.miniapp.shared_prefs_prefix_new_appbrand_sp_common", 4).getBoolean("SP_KEY_IS_PRELOAD_ENABLE", true) || (ProcessUtils.isMainProcess() && KevaSpAopHook.getSharedPreferences(hostApplication, "stark_debug_settings", 0).getBoolean("debug.stark.enable", false))) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Boolean.valueOf(SettingsDAO.getBoolean(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), true, Settings.BDP_STABILITY_CONFIG, Settings.BdpStabilityConfig.FAIL_RELEASE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        if (ChannelUtil.isLocalTest() && BdpLocalAB.NativeBridge.getValue()) {
            return 1L;
        }
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_unisus_ab");
        long jOptLong = 0;
        if (settingJson != null) {
            jOptLong = settingJson.optLong("native_bridge", 0L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z = false;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.TT_TMA_SWITCH, Settings.TmaSwitch.NATIVE_MESSAGE_PORT});
        if (settings != null) {
            if (settings.optInt("enable", 1) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        return Boolean.valueOf(SettingsDAO.getBoolean(hostApplication, true, Settings.BDP_TRACE_CONFIG, Settings.BdpTraceConfig.colseJsFileReport));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson;
        BdpBaseHostSettingsService bdpBaseHostSettingsService = (BdpBaseHostSettingsService) BdpManager.getInst().getService(BdpBaseHostSettingsService.class);
        boolean zOptBoolean = false;
        if (bdpBaseHostSettingsService != null && (settingJson = bdpBaseHostSettingsService.getSettingJson("bdp_ttnet_okhttp_config")) != null) {
            zOptBoolean = settingJson.optBoolean("useTTNetOkHttp", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (ProcessUtil.isMiniAppProcess(hostApplication)) {
            return "miniapp";
        }
        if (ProcessUtil.isMainProcess(hostApplication)) {
            return "main";
        }
        return "minigame";
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(SettingsDAO.getInt(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 4, Settings.PRE_CONNECT_INFO, Settings.PreConnectInfo.COUNT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            GsonUtil gsonUtil = GsonUtil.INSTANCE;
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_before_unload_config");
            if (settings != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(settings);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            AlertBeforeUnloadConfigServiceImpl.BeforeUnloadConfig beforeUnloadConfig = (AlertBeforeUnloadConfigServiceImpl.BeforeUnloadConfig) gsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, AlertBeforeUnloadConfigServiceImpl.BeforeUnloadConfig.class);
            if (beforeUnloadConfig == null) {
                return new AlertBeforeUnloadConfigServiceImpl.BeforeUnloadConfig(1, "all", null, 4320L);
            }
            return beforeUnloadConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pag.AlertBeforeUnloadConfigServiceImpl$beforeUnloadConfigSettings$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return new AlertBeforeUnloadConfigServiceImpl.BeforeUnloadConfig(1, "all", null, 4320L);
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_lineup_bugfix_config");
        if (settings != null) {
            zOptBoolean = settings.optBoolean("tabBar");
        } else {
            zOptBoolean = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
        boolean zBooleanValue = boolValueOf.booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdp_lineup_bugfix_config ");
        sb.append(zBooleanValue);
        BdpLogger.w("AppbrandHomePageViewWindow", StringBuilderCache.release(sb));
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mp_load_domready:");
        sb.append(BdpTrace.getTraceString());
        BdpLogger.w("important_key_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        JSONObject configJson = AuthorizeConfig.Companion.getConfigJson();
        if (configJson != null && (jSONObjectOptJSONObject = configJson.optJSONObject("access_record_settings")) != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("valid_duration") / 86400000;
        } else {
            iOptInt = 7;
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(Settings.BDP_SUBSCRIBE_MESSAGE_CONFIG.toString());
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean(Settings.BdpSubscribeMessageConfig.SUBSCRIBE_REQUEST_NEW.toString());
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        HashMap map = new HashMap();
        map.put(MiniAppPermissions.PHONE_NUMBER.getNameId(), "openplatform.local.mobile_alert");
        map.put(MiniAppPermissions.LOCATION.getNameId(), "openplatform.local.location");
        map.put(MiniAppPermissions.CACHE_LOCATION.getNameId(), "openplatform.local.location");
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        String strOptString;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(Settings.BDP_SUBSCRIBE_MESSAGE_CONFIG.toString());
        if (settingJson == null || (strOptString = settingJson.optString(Settings.BdpSubscribeMessageConfig.AUTH_DIALOG_SCHEMA.toString())) == null) {
            return "aweme://lynxview_popup/?surl=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fmicro%2Fsubscribe_message_management_douyin%2Fdouyin%2Fpages%2Fauth_dialog%2Ftemplate.js&channel=subscribe_message_management_douyin&bundle=pages/auth_dialog/template.js&hide_nav_bar=1&should_full_screen=1&scene_from=microapp&block_back_press=1";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application application = ProcessManager.getApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ProcessManager.getApplication().getPackageName());
        sb.append(":miniappX");
        ProcessMonitor processMonitor = new ProcessMonitor(application, MiniAppChildProcessMultiInsService.class, StringBuilderCache.release(sb), ":miniappX", ProcessType.MiniAppX);
        processMonitor.setGetLastBindAppId(get$arr$(589));
        return processMonitor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(BdpTask.Companion.produceGroup(1));
        builder.nonCancel();
        builder.runnable(get$arr$(595));
        return builder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        List<String> listOptListString;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_regulus_ab");
        if (settingJson == null) {
            settingJson = MiniAppSettingsHelper.getSettings("bdp_regulus_config");
        }
        boolean z = false;
        if (settingJson != null && settingJson.optBoolean("enable", false)) {
            z = true;
        }
        List<String> listOptListString2 = null;
        if (settingJson != null) {
            listOptListString = MiniAppSettingsHelper.optListString(settingJson, "keep");
            listOptListString2 = MiniAppSettingsHelper.optListString(settingJson, "disableModel");
        } else {
            listOptListString = null;
        }
        return new C477740Ihd(z, listOptListString, listOptListString2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpAppSettings.Companion companion = BdpAppSettings.Companion;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        BdpAppSettings bdpAppSettings = companion.get(context, "com.bytedance.bdp.app.minigame");
        bdpAppSettings.setAppSettingsHandler(MiniGameSettings.INSTANCE);
        return bdpAppSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_evidence_config");
        if (settings != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config ");
            sb.append(settings);
            BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb));
            return settings;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waitPathFrameReady:");
            sb.append(BdpTrace.getTraceString());
            BdpLogger.d("important_key_log", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return Integer.valueOf(Math.min(8, Math.max(0, SettingsDAO.getInt(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 3, Settings.BDP_PRELOAD_CONFIG, Settings.BdpPreloadConfig.PRELOAD_APP_WEB_PAGE_COUNT))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        String strOptString;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
        String str = "AJDNHSYBVGSPWSAD";
        if (settings != null && (strOptString = settings.optString("rule_key", "AJDNHSYBVGSPWSAD")) != null) {
            str = strOptString;
        }
        if (str.length() < 16) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(StringsKt__StringsJVMKt.repeat("0", 16 - str.length()));
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        StrategyManager.Strategy strategy = StrategyManager.getStrategy("device_pics_check", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「色情检测」获取 strategy = ");
        sb.append(strategy);
        BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb));
        return strategy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        StrategyManager.Strategy strategy = StrategyManager.getStrategy("policy_check", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「图片涉政」获取 strategy = ");
        sb.append(strategy);
        BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb));
        return strategy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        StrategyManager.Strategy strategy = StrategyManager.getStrategy("device_pics_check", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取 strategy = ");
        sb.append(strategy);
        BdpLogger.i("FeatureCenterService", StringBuilderCache.release(sb));
        return strategy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONArray jSONArrayOptJSONArray;
        HashSet hashSet = new HashSet();
        JSONObject jSONObject = (JSONObject) IndustrySDKLazyLoadAB.LIZ.getValue();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("exclude")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && strOptString.length() > 0) {
                    hashSet.add(strOptString);
                }
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONArray jSONArrayOptJSONArray;
        HashSet hashSet = new HashSet();
        JSONObject jSONObject = (JSONObject) IndustrySDKLazyLoadAB.LIZLLL.getValue();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("exclude")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && strOptString.length() > 0) {
                    hashSet.add(strOptString);
                }
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_anniex_config");
        if (settings == null) {
            settings = new JSONObject();
        }
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config: ");
            sb.append(settings);
            BdpLogger.d("BdpAnnieConfig", StringBuilderCache.release(sb));
        }
        return settings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean z;
        if (BdpAnnieConfig.LIZIZ().optInt("enable_preload_bg_runtime", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableBgRuntimeOnPreload; ");
            sb.append(zBooleanValue);
            BdpLogger.i("BdpAnnieConfig", StringBuilderCache.release(sb));
        }
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_playlet_plugin_ab");
        if (settingJson != null && settingJson.has("common_plugin_exclude")) {
            return settingJson;
        }
        if (DebugUtil.DEBUG && BdpLocalAB.BdpPlayLetPluginEnable.getValue()) {
            return new JSONObject().put("common_plugin_exclude", true).put("preload_extend_path_frame", true).put("delay_cp_page_frame", true).put("base_bundle_min_version_int", 3410000).put("industry_sdk_min_version_int", 1730006);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int iOptInt;
        boolean z;
        Lazy lazy = PlayLetPluginAb.LIZ;
        JSONObject jSONObject = (JSONObject) lazy.getValue();
        int iOptInt2 = 99999999;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("base_bundle_min_version_int", 99999999);
        } else {
            iOptInt = 99999999;
        }
        JSONObject jSONObject2 = (JSONObject) lazy.getValue();
        if (jSONObject2 != null) {
            iOptInt2 = jSONObject2.optInt("industry_sdk_min_version_int", 99999999);
        }
        if (MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt() >= iOptInt && MiniAppIndustrySdkManager.getCurIndustrySdkDao().LIZJ >= iOptInt2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("write_novel_data")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("words_detect_app_black_list")) != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && (!StringsKt__StringsKt.isBlank(strOptString))) {
                    arrayList.add(strOptString);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("write_novel_data")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("words_detect_app_white_list")) != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && (!StringsKt__StringsKt.isBlank(strOptString))) {
                    arrayList.add(strOptString);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("write_novel_data")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("words_detect_book_black_list")) != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && (!StringsKt__StringsKt.isBlank(strOptString))) {
                    arrayList.add(strOptString);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        Lazy lazy = ReaderSettingsHelper.LIZ;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_novel_component_config");
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("write_novel_data")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("words_detect_book_white_list")) != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && (!StringsKt__StringsKt.isBlank(strOptString))) {
                    arrayList.add(strOptString);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        int iOptInt2 = 10000;
        if (jSONObjectLIZLLL != null && (jSONObjectOptJSONObject3 = jSONObjectLIZLLL.optJSONObject("hot_reload_fallback")) != null) {
            iOptInt2 = jSONObjectOptJSONObject3.optInt("timeout", 10000);
        }
        JSONObject jSONObjectLIZLLL2 = TTWebViewConfig.LIZLLL();
        int iOptInt3 = 1;
        if (jSONObjectLIZLLL2 != null && (jSONObjectOptJSONObject2 = jSONObjectLIZLLL2.optJSONObject("hot_reload_fallback")) != null) {
            iOptInt = jSONObjectOptJSONObject2.optInt("max_try_times", 1);
        } else {
            iOptInt = 1;
        }
        JSONObject jSONObjectLIZLLL3 = TTWebViewConfig.LIZLLL();
        if (jSONObjectLIZLLL3 != null && (jSONObjectOptJSONObject = jSONObjectLIZLLL3.optJSONObject("hot_reload_fallback")) != null) {
            iOptInt3 = jSONObjectOptJSONObject.optInt("max_total_try_times", 1);
        }
        return new C0IVJ(iOptInt2, iOptInt, iOptInt3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayPut = new JSONArray().put(UGCMonitor.TYPE_VIDEO).put("lynx-view").put("rtc-room");
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        if (jSONObjectLIZLLL != null && (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("force_components")) != null) {
            jSONArrayPut = jSONArrayOptJSONArray;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("force component: ");
        sb.append(jSONArrayPut);
        BdpLogger.i("TTWebviewConfig", StringBuilderCache.release(sb));
        return CollectionsKt___CollectionsKt.toSet(JsonUtils.Companion.jsonArray2List(jSONArrayPut, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectLIZLLL = TTWebViewConfig.LIZLLL();
        int iOptInt = 20000;
        if (jSONObjectLIZLLL != null && (jSONObjectOptJSONObject3 = jSONObjectLIZLLL.optJSONObject("hot_reload_force")) != null) {
            iOptInt = jSONObjectOptJSONObject3.optInt("timeout", 20000);
        }
        JSONObject jSONObjectLIZLLL2 = TTWebViewConfig.LIZLLL();
        int iOptInt2 = 2;
        if (jSONObjectLIZLLL2 != null && (jSONObjectOptJSONObject2 = jSONObjectLIZLLL2.optJSONObject("hot_reload_force")) != null) {
            iOptInt2 = jSONObjectOptJSONObject2.optInt("max_try_times", 2);
        }
        JSONObject jSONObjectLIZLLL3 = TTWebViewConfig.LIZLLL();
        int iOptInt3 = 4;
        if (jSONObjectLIZLLL3 != null && (jSONObjectOptJSONObject = jSONObjectLIZLLL3.optJSONObject("hot_reload_force")) != null) {
            iOptInt3 = jSONObjectOptJSONObject.optInt("max_total_try_times", 4);
        }
        return new C0IVJ(iOptInt, iOptInt2, iOptInt3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJsonNoLog = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJsonNoLog("bdp_block_alog");
        if (settingJsonNoLog != null && settingJsonNoLog.has("block_alog_duration_ms")) {
            return settingJsonNoLog;
        }
        if (DebugUtil.DEBUG && BdpLocalAB.BdpBlockALogOptEnable.getValue()) {
            return new JSONObject().put("block_alog_duration_ms", 7000).put("block_event_duration_ms", 7000).put("exist_unblock", true).put("white_event", new JSONArray().put("mp_launch").put("mp_page_timeline")).put("event_ipc_sync", true);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONArray jSONArrayPut;
        JSONObject jSONObject = (JSONObject) BlockALog.LIZ.getValue();
        if (((jSONObject != null && (jSONArrayPut = jSONObject.optJSONArray("white_event")) != null) || (jSONArrayPut = new JSONArray().put("mp_page_timeline").put("mp_launch")) != null) && jSONArrayPut.length() != 0) {
            HashSet hashSet = new HashSet();
            int length = jSONArrayPut.length();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArrayPut.optString(i));
            }
            return hashSet;
        }
        return Collections.emptySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJsonNoLog = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJsonNoLog("bdp_new_init_config");
        if (settingJsonNoLog != null && settingJsonNoLog.has("enable")) {
            return settingJsonNoLog;
        }
        if (DebugUtil.DEBUG && BdpLocalAB.BdpNewInitEnable.getValue()) {
            return new JSONObject().put("enable", true).put("async_init_lynx", true).put("async_init_ad", true);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BlankViewUtil.DetectorConfig detectorConfig = new BlankViewUtil.DetectorConfig(new BlankViewUtil.DetectionMode("full_blank", true, false, null, null), new BlankViewUtil.DetectionMode("partial_blank", false, true, null, null), new BlankViewUtil.DetectionMode("close", true, false, null, null), new BlankViewUtil.DetectionMode("disappear", false, false, null, null), false, false, false, false, false, false, false, 5, false);
        detectorConfig.update(MiniAppSettingsHelper.getSettings("bdp_blank_config"));
        detectorConfig.getModePartialBlank().setEnable(false);
        return detectorConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        return new Method[]{UniBridge.class.getDeclaredMethod("loadFile", String.class), UniBridge.class.getDeclaredMethod("loadFileAsync", String.class, Long.TYPE), UniBridge.class.getDeclaredMethod("onSample", ByteBuffer.class), UniBridge.class.getDeclaredMethod("publish", Integer.TYPE, String.class, String.class), UniBridge.class.getDeclaredMethod("readFile", String.class), UniBridge.class.getDeclaredMethod("access", String.class)};
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONArray jSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_PREDEFINE_CONFIG.toString());
        if (jSONObjectLIZLLL != null && (jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("android")) != null) {
            jSONArray = jSONObjectOptJSONObject.optJSONArray("block_mp_list");
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                String element = JSONArrayProtectorUtils.getString(jSONArray, i);
                Intrinsics.checkNotNullExpressionValue(element, "element");
                arrayList.add(element);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.GamePkgPreloadHandler$blockPredefineMpList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJson;
        JSONObject settingJson2;
        boolean zOptBoolean = false;
        if (DebugUtil.DEBUG) {
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            if (bdpHostSettingService != null && (settingJson2 = bdpHostSettingService.getSettingJson("mgl_preload_enable_ab")) != null && settingJson2.length() > 0) {
                return Boolean.valueOf(settingJson2.optBoolean("value", false));
            }
            return Boolean.valueOf(KevaSpAopHook.getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "com.tt.miniapp.shared_prefs_prefix_new_appbrand_sp_common", 4).getBoolean("SP_KEY_IS_PRELOAD_ENABLE", true));
        }
        BdpHostSettingService bdpHostSettingService2 = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService2 != null && (settingJson = bdpHostSettingService2.getSettingJson("mgl_preload_enable_ab")) != null) {
            zOptBoolean = settingJson.optBoolean("value", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) throws JSONException {
        JSONObject extra;
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        StrategyManager.Strategy strategyLIZJ = SecurityMgAdCheatCheck.LIZJ();
        if (strategyLIZJ != null && (extra = strategyLIZJ.getExtra()) != null && (jSONArrayOptJSONArray = extra.optJSONArray("check_list")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArrayOptJSONArray.get(i);
                if (!(obj instanceof String) || obj == null) {
                    obj = "";
                }
                arrayList.add(obj);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("「小游戏视频广告反作弊」checkList = ");
            sb.append(arrayList);
            BdpLogger.i("SecurityMgAdCheatCheck", StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        List list = (List) C0IVF.LIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C0IVG) obj).LIZ() == KmpLaunchStage.BOOT_FINISH) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C0IVG) it.next()).run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) throws JSONException {
        JSONObject jSONObject;
        if (!PluginManager.getLibraAbEnable() || (jSONObject = PluginManager.getLibra()) == null) {
            jSONObject = new JSONObject();
        }
        if (PluginManager.getCuringEnable()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("industry_sdk_plugin_map");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObject.put("industry_sdk_plugin_map", jSONObjectOptJSONObject);
            }
            Iterator<String> curringKeys = PluginManager.getCuringConfig().keys();
            Intrinsics.checkNotNullExpressionValue(curringKeys, "curringKeys");
            while (curringKeys.hasNext()) {
                String next = curringKeys.next();
                if (!jSONObjectOptJSONObject.has(next)) {
                    jSONObjectOptJSONObject.put(next, PluginManager.getCuringConfig().optJSONObject(next));
                }
            }
        }
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        long jOptLong;
        boolean z;
        JSONObject libra = PluginManager.getLibra();
        if (libra != null) {
            jOptLong = libra.optLong("min_basebundle_version_v2", 2L);
        } else {
            jOptLong = 1;
        }
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        miniAppBaseBundleManager.getClass();
        PluginManager.setCheckBaseBundleVersion(MiniAppBaseBundleManager.LIZJ(application, false).getBaseBundleModel().getVersionInfo().getUpdateVersionInt());
        if (jOptLong > 10 && PluginManager.getCheckBaseBundleVersion() >= jOptLong) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONArray jSONArrayOptJSONArray;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject = SettingsDAO.getJSONObject(BdpBaseApp.getApplication(), Settings.BDP_PRE_LOCATION);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, key);
            if (jSONObject2 != null && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("paths")) != null) {
                double dOptDouble = jSONObject2.optDouble("errorRange", 5.0E-4d);
                PreLocationConfig preLocationConfig = new PreLocationConfig();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    preLocationConfig.getPaths().add(jSONArrayOptJSONArray.optString(i));
                }
                preLocationConfig.setErrorRange(dOptDouble);
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, preLocationConfig);
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BlankViewUtil.DetectorConfig detectorConfig = new BlankViewUtil.DetectorConfig(new BlankViewUtil.DetectionMode("full_blank", true, false, null, null), new BlankViewUtil.DetectionMode("partial_blank", false, true, null, null), new BlankViewUtil.DetectionMode("close", true, false, null, null), new BlankViewUtil.DetectionMode("disappear", false, false, null, null), false, false, false, false, false, false, false, 5, false);
        detectorConfig.update(MiniAppSettingsHelper.getSettings("bdp_blank_config"));
        return detectorConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        C477680IhX c477680IhX = RegulusManager.LIZ;
        File file = new File((File) RegulusManager.LJII.getValue(), "common");
        if (!file.exists() && !file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("目录 ");
            sb.append(file.getAbsolutePath());
            sb.append(" 创建失败");
            BdpLogger.e("RegulusManager", StringBuilderCache.release(sb));
        }
        return file;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Object value = RegulusManager.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-application>(...)");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Context) value), "bdp/regulus");
        if (!file.exists() && !file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("目录 ");
            sb.append(file.getAbsolutePath());
            sb.append(" 创建失败");
            BdpLogger.e("RegulusManager", StringBuilderCache.release(sb));
        }
        return file;
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        boolean zOptBoolean;
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_unisus_config");
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean("settings_switch");
        } else {
            zOptBoolean = false;
        }
        if (zOptBoolean) {
            IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusSettingsService.class);
            if ((iUnisusService instanceof Object) && iUnisusService != null) {
                Intrinsics.checkNotNullExpressionValue(context, "context");
                return new UnisusAppSettings(context);
            }
            BdpLogger.i("MiniAppSettingsHelper", "failed to get UnisusSettingsService, use MiniAppSettings", Log.getStackTraceString(new Throwable()));
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return new MiniAppSettings(context);
        }
        BdpLogger.i("MiniAppSettingsHelper", "not enable UnisusSettingsService, use MiniAppSettings");
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new MiniAppSettings(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        Object value = RegulusManager.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-application>(...)");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir((Context) value), "bdp/regulus_tmp");
        if (!file.exists() && !file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("目录 ");
            sb.append(file.getAbsolutePath());
            sb.append(" 创建失败");
            BdpLogger.e("RegulusManager", StringBuilderCache.release(sb));
        }
        return file;
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        WebPageCache.allowAllAuditorDelayTaskId = null;
        synchronized (WebPageCache.mAuditorMapLock) {
            if (!(!WebPageCache.foregroundWebIdSet.isEmpty())) {
                WebPageCache.INSTANCE.logInfo("#checkAllowAllAuditor suc", null);
                int size = WebPageCache.webPageAuditorMap.size();
                for (int i = 0; i < size; i++) {
                    WebPageCache.webPageAuditorMap.valueAt(i).setValueIfAbsent(Boolean.TRUE);
                }
                WebPageCache.preloadIdleWeb("", new PreloadEntryType() { // from class: X.0IZV
                }, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        HashMap map = new HashMap();
        try {
            JSONObject ttTmaAdSwitch = VideoAdEarnCoinsBusiness.Companion.getTtTmaAdSwitch();
            if (ttTmaAdSwitch != null && (jSONObjectOptJSONObject = ttTmaAdSwitch.optJSONObject("adUnitIdType2")) != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    String string = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, key);
                    Intrinsics.checkNotNullExpressionValue(string, "it.getString(key)");
                    map.put(key, string);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.vi.VideoAdEarnCoinsBusiness$Companion$adUnitIdType2$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adUnitIdTyp2:");
            sb.append(e.getMessage());
            BdpLogger.e("VideoAdEarnCoinsBusiness", StringBuilderCache.release(sb));
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject ttTmaAdSwitch = VideoAdEarnCoinsBusiness.Companion.getTtTmaAdSwitch();
            if (ttTmaAdSwitch != null && (jSONArrayOptJSONArray = ttTmaAdSwitch.optJSONArray("earnCSJLaunchFroms")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArrayOptJSONArray.get(i);
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    arrayList.add(str);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.vi.VideoAdEarnCoinsBusiness$Companion$earnCSJLaunchFroms$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("earnCSJLaunchFroms:");
            sb.append(e.getMessage());
            BdpLogger.e("VideoAdEarnCoinsBusiness", StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject ttTmaAdSwitch = VideoAdEarnCoinsBusiness.Companion.getTtTmaAdSwitch();
            if (ttTmaAdSwitch != null && (jSONArrayOptJSONArray = ttTmaAdSwitch.optJSONArray("earnCoinsLaunchFroms")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArrayOptJSONArray.get(i);
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    arrayList.add(str);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.vi.VideoAdEarnCoinsBusiness$Companion$earnCoinsLaunchFroms$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("earnCoinsLaunchFroms:");
            sb.append(e.getMessage());
            BdpLogger.e("VideoAdEarnCoinsBusiness", StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        BlankViewUtil.DetectorConfig detectorConfig = new BlankViewUtil.DetectorConfig(new BlankViewUtil.DetectionMode("full_blank", true, false, null, null), new BlankViewUtil.DetectionMode("partial_blank", false, true, null, null), new BlankViewUtil.DetectionMode("close", true, false, null, null), new BlankViewUtil.DetectionMode("disappear", false, false, null, null), false, false, false, false, false, false, false, 5, false);
        detectorConfig.update(MiniAppSettingsHelper.getSettings("bdp_blank_config"));
        return detectorConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject settingJsonNoLog = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJsonNoLog("bdp_industry_sdk_service_lazy_load");
        if (settingJsonNoLog != null && settingJsonNoLog.has("enable")) {
            return settingJsonNoLog;
        }
        if (DebugUtil.DEBUG && BdpLocalAB.IndustrySdkServiceLazyLoad.getValue()) {
            return new JSONObject().put("enable", true).put("exclude", new JSONArray()).put("ignore_meta_access", true).put("min_js_sdk_version", 3750000);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) throws JSONException {
        BdpAppSettings.Companion companion = BdpAppSettings.Companion;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        BdpAppSettings bdpAppSettings = companion.get(hostApplication, "com.bytedance.bdp.app.minigame");
        String string = GameSettings.MG_KRYPTON_FEATURE_FLAG_CONFIG.toString();
        Intrinsics.checkNotNullExpressionValue(string, "MG_KRYPTON_FEATURE_FLAG_CONFIG.toString()");
        JSONObject settings = bdpAppSettings.getSettings(string);
        if (settings == null) {
            settings = new JSONObject();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("featureFlag settings: ");
        sb.append(settings);
        BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb));
        for (Map.Entry<String, Boolean> entry : LynxKryptonEngineAbility.presetConfig.entrySet()) {
            String key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            if (settings.isNull(key)) {
                settings.put(key, zBooleanValue);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("finally featureFlag: ");
        sb2.append(settings);
        BdpLogger.i("KryptonEngineAbility", StringBuilderCache.release(sb2));
        return settings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("all = \nInteractHostProcessProviderImpl \nCommonMainIpcProviderImpl \nAccountInfoIpcProviderImpl \nCallHostInfoImpl \nCallHostEventImpl \nBdpHostMethodIpcProviderImpl \n");
        arrayList.add(new InteractHostProcessProviderImpl());
        arrayList.add(new CommonMainIpcProviderImpl());
        arrayList.add(new AccountInfoIpcProviderImpl());
        arrayList.add(new CallHostInfoImpl());
        arrayList.add(new CallHostEventImpl());
        arrayList.add(new BdpHostMethodIpcProviderImpl());
        Object objLIZ = C486530Ivo.LIZ("com.tt.miniapphost.ad.ipc.AdIpcProviderImpl");
        if (objLIZ instanceof IpcInterface) {
            arrayList.add(objLIZ);
            sb.append("adIpcProviderImpl \n");
        }
        Object objLIZ2 = C486530Ivo.LIZ("com.bytedance.bdp.download.api.ipc.DownloadIpcProviderImpl");
        if (objLIZ2 instanceof IpcInterface) {
            arrayList.add(objLIZ2);
            sb.append("downloadIpcProviderImpl \n");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("advance register ipcProvider list ");
        sb2.append((Object) sb);
        sb2.append(" actualSize = ");
        sb2.append(arrayList.size());
        BdpLogger.i("InteractGameIpc", StringBuilderCache.release(sb2));
        BdpIPCCenter.getInst().registerToHolder(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        ArrayList arrayList = null;
        C473910IbS c473910IbS = new C473910IbS(null);
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.BDP_BLANK_CONFIG.toString());
        if (jSONObjectLIZLLL != null) {
            c473910IbS.LIZ = jSONObjectLIZLLL.optInt("mgl_pure_color_image_upload_enable", 0);
            c473910IbS.LIZIZ = jSONObjectLIZLLL.optInt("mgl_abnormal_render_image_upload_enable", 0);
            JSONArray jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("mgl_pure_color_image_upload_mpids");
            if (jSONArrayOptJSONArray != null) {
                arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "jsonArray.optString(i)");
                    arrayList.add(strOptString);
                }
            }
            c473910IbS.LIZJ = arrayList;
            Intrinsics.checkNotNullExpressionValue(jSONObjectLIZLLL.optString("image_upload_host"), "config.optString(\"image_upload_host\")");
            c473910IbS.LIZLLL = jSONObjectLIZLLL.optString("image_upload_auth_url");
            JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("detect_mode");
            if (jSONObjectOptJSONObject != null) {
                c473910IbS.LJ = jSONObjectOptJSONObject.optInt("mgl_pure_color");
                c473910IbS.LJFF = jSONObjectOptJSONObject.optInt("mgl_abnormal_render", 0);
                c473910IbS.LJI = jSONObjectOptJSONObject.optInt("mgl_abnormal_render_scene_detection_enable", 0);
                c473910IbS.LJII = jSONObjectOptJSONObject.optInt("mgl_detect_disable_use_cache", 0);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("settings: ");
        sb.append(c473910IbS);
        BdpLogger.i("BlankScreenUtil", StringBuilderCache.release(sb));
        return c473910IbS;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        if (!PluginManager.getPreDownloadCloudPlugins()) {
            return Collections.emptySet();
        }
        JSONObject libra = PluginManager.getLibra();
        JSONObject jSONObjectOptJSONObject2 = null;
        if (libra != null) {
            jSONObjectOptJSONObject = libra.optJSONObject("plugin_info");
        } else {
            jSONObjectOptJSONObject = null;
        }
        JSONObject sdkConfig = MiniAppCloudSync.getSdkConfig("plugin_sdk");
        if (sdkConfig != null) {
            jSONObjectOptJSONObject2 = sdkConfig.optJSONObject("plugin_info");
        }
        if (jSONObjectOptJSONObject == null && jSONObjectOptJSONObject2 == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "cloudPluginInfo.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject3.optBoolean("is_predownload")) {
                    hashSet.add(next);
                }
            }
        }
        if (jSONObjectOptJSONObject == null) {
            return hashSet;
        }
        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys2, "libraPluginInfo.keys()");
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(next2);
            if (jSONObjectOptJSONObject4 != null && jSONObjectOptJSONObject4.optBoolean("is_predownload")) {
                hashSet.add(next2);
            }
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) throws JSONException {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_preload_degrade_strategy");
        if (settingJson != null && settingJson.has("_common_strategy_")) {
            return settingJson;
        }
        if (DebugUtil.DEBUG && BdpLocalAB.BdpPreloadDegradeEnable.getValue()) {
            JSONObject jSONObjectPut = new JSONObject().put("level", 5).put("tasks", new JSONArray().put(PreTaskDefine.CHILD_JSC.INSTANCE.name).put(PreTaskDefine.CHILD_WEB.INSTANCE.name)).put("excludes", new JSONArray().put(PreTaskDefine.MAIN_JSC.INSTANCE.name).put(PreTaskDefine.MAIN_WEB.INSTANCE.name).put(PreTaskDefine.MAIN_ASYNC_INIT.INSTANCE.name)).put("positiveStrategy", new JSONObject().put("highActiveInfer", true)).put("negativeStrategy", new JSONObject().put("avgLoadInfer", true).put("pythiaInfer", true));
            return new JSONObject().put("_common_strategy_", jSONObjectPut).put("test_degrade_strategy", jSONObjectPut).put("degrade_unisus_init", true);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        JSONObject jSONObjectOptJSONObject;
        int iOptInt;
        int iOptInt2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_sensitive_detect");
        JSONObject settingJson = null;
        if (settings != null) {
            jSONObjectOptJSONObject = settings.optJSONObject("new_power");
        } else {
            jSONObjectOptJSONObject = null;
        }
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService != null) {
            settingJson = bdpHostSettingService.getSettingJson("bdp_sensitive_detect");
        }
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("max_image_detect_per_page", 3);
        } else {
            iOptInt = 3;
        }
        if (settingJson != null) {
            iOptInt = settingJson.optInt("max_image_detect_per_page", 3);
        }
        if (jSONObjectOptJSONObject != null) {
            iOptInt2 = jSONObjectOptJSONObject.optInt("max_collect_size", 100);
        } else {
            iOptInt2 = 100;
        }
        if (settingJson != null) {
            iOptInt2 = settingJson.optInt("max_collect_size", 100);
        }
        if ((jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("enable_url_collect", false)) || (settingJson != null && settingJson.optBoolean("enable_url_collect", false))) {
            z = true;
        } else {
            z = false;
        }
        if ((jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("enable_image_collect", false)) || (settingJson != null && settingJson.optBoolean("enable_image_collect", false))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("enable_image_detect", false)) || (settingJson != null && settingJson.optBoolean("enable_image_detect", false))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("enable_image_upload", false)) || (settingJson != null && settingJson.optBoolean("enable_image_upload", false))) {
            z4 = true;
        } else {
            z4 = false;
        }
        return new C475210IdY(iOptInt2, iOptInt, z, z2, z3, z4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS307S0000000_11 aFLambdaS307S0000000_11) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("all = \nMainInnerFlavorIpcProviderImpl \nMainInnerIpcProviderImpl \nMainCustomIpcProviderImpl \nCommonMainIpcProviderImpl \nAccountInfoIpcProviderImpl \nCallHostInfoImpl \nCallHostEventImpl \nBdpHostMethodIpcProviderImpl \n");
        arrayList.add(new MainInnerFlavorIpcProviderImpl());
        arrayList.add(new MainInnerIpcProviderImpl());
        arrayList.add(new MainCustomIpcProviderImpl());
        arrayList.add(new CommonMainIpcProviderImpl());
        arrayList.add(new AccountInfoIpcProviderImpl());
        arrayList.add(new CallHostInfoImpl());
        arrayList.add(new CallHostEventImpl());
        arrayList.add(new BdpHostMethodIpcProviderImpl());
        Object objLIZ = C486520Ivn.LIZ("com.tt.miniapphost.ad.ipc.AdIpcProviderImpl");
        if (objLIZ instanceof IpcInterface) {
            arrayList.add(objLIZ);
            sb.append("adIpcProviderImpl \n");
        }
        Object objLIZ2 = C486520Ivn.LIZ("com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcProviderImpl");
        if (objLIZ2 instanceof IpcInterface) {
            arrayList.add(objLIZ2);
            sb.append("downloadIpcProviderImpl \n");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("advance register ipcProvider list ");
        sb2.append((Object) sb);
        sb2.append(" actualSize = ");
        sb2.append(arrayList.size());
        BdpLogger.i("MiniAppIpc", StringBuilderCache.release(sb2));
        BdpIPCCenter.getInst().registerToHolder(arrayList);
        return Unit.INSTANCE;
    }
}
