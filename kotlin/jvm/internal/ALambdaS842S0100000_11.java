package kotlin.jvm.internal;

import O.O;
import X.AbstractC484120Irv;
import X.C0IUK;
import X.C0IVH;
import X.C0IVI;
import X.C0IX2;
import X.C0IXY;
import X.C0J19;
import X.C0J2A;
import X.C0J5K;
import X.C0JA2;
import X.C0JCQ;
import X.C0JFO;
import X.C0JHM;
import X.C0JJ3;
import X.C0JT5;
import X.C0JTV;
import X.C0XNL;
import X.C1244790iOA;
import X.C1807180x1F;
import X.C1898960zPH;
import X.C20166713ok;
import X.C471700IUz;
import X.C471780IVh;
import X.C471800IVj;
import X.C472780IZd;
import X.C473260IaP;
import X.C475990Ieo;
import X.C479080Ijn;
import X.C480980Imr;
import X.C481380InV;
import X.C481450Inc;
import X.C483300Iqb;
import X.C483440Iqp;
import X.C483450Iqq;
import X.C483820IrR;
import X.C484670Iso;
import X.C485420Iu1;
import X.C485550IuE;
import X.C485620IuL;
import X.C487480IxL;
import X.C488690IzI;
import X.C489610J1w;
import X.C489900J2z;
import X.C490060J3p;
import X.C490650J5w;
import X.C491230J8c;
import X.C491240J8d;
import X.C491680J9v;
import X.C492300JCf;
import X.C495330JNw;
import X.C495340JNx;
import X.C496360JRv;
import X.HandlerC473380Iab;
import X.InterfaceC1807230x1K;
import X.InterfaceC472570IYi;
import X.InterfaceC473960IbX;
import X.InterfaceC484320IsF;
import X.InterfaceC485590IuI;
import X.InterfaceC486690Iw4;
import X.InterfaceC489640J1z;
import X.InterfaceC492270JCc;
import X.InterfaceC492940JEr;
import X.InterfaceC494530JKu;
import X.InterfaceC495770JPo;
import X.RunnableC485030ItO;
import X.SharedPreferencesC490270J4k;
import X.SharedPreferencesEditorC490300J4n;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.byted.mgl.minigame.merge.interaction.InteractionGameLaunchScheduler;
import com.byted.mgl.minigame.merge.interaction.container.InteractionGameActivityProxy;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.aweme.open.kernel.ecocore.MiniAppEcoBuildConstants;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.AntiAddictionUseCase;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.CertificateUseCase;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractPerfMonitor;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.GameJsCoreService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.TMPRuntime;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.biz.ui.container.loading.InteractLoadingView;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.anniex.renderer.AnnieRenderViewLifeCycle;
import com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.BlockPageManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.business.route.NavigationBarButtonClickedType;
import com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl;
import com.bytedance.bdp.app.miniapp.business.security.SecurityPornCheck;
import com.bytedance.bdp.app.miniapp.business.security.SecuritySensitiveWordCheck;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.KernelInitFlag;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySdkDao;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.app.GamePluginConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.GamePluginManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgReader;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.app.ReusePkgManager;
import com.bytedance.bdp.app.miniapp.pkg.app.XPluginPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgAbTestHelper;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.AuthorizeDescription;
import com.bytedance.bdp.app.miniapp.pkg.config.BuiltinComponents;
import com.bytedance.bdp.app.miniapp.pkg.config.LaunchApp;
import com.bytedance.bdp.app.miniapp.pkg.config.NetworkTimeout;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.PreloadRuleItem;
import com.bytedance.bdp.app.miniapp.pkg.config.RefererPolicy;
import com.bytedance.bdp.app.miniapp.pkg.config.SubPackageItem;
import com.bytedance.bdp.app.miniapp.pkg.config.TabBar;
import com.bytedance.bdp.app.miniapp.pkg.config.Window;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.se.account.MiniAppPlatformServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarTool;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.app.miniapp.se.contextservice.live.LiveContextService;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberConstant$GetBindPhoneNumberFailType;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.account.GetIdentityInfoApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudDownloadFileApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudUploadFileApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.im.AuthorizePrivateMessageApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.live.LiveMountApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.AwemeUserRequester;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.CheckFollowAwemeStateApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.FollowAwemeUserApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.OpenAwemeUserProfileApiHandler;
import com.bytedance.bdp.app.miniapp.se.permission.JointAuthorizeServiceImpl;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.storage.IAuthStorage;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.launchcache.meta.BizCustomXconfig;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.LogOperator;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.impl.CpApiRuntime;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.history.BdpAppHistoryService;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.appbase.meta.impl.meta.BaseMetaRequester;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.meta.impl.pkgloader.ttapkgdecoder.utils.DecryptUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog2;
import com.bytedance.bdp.appbase.service.shortcut.dialog.ShortCutConfirmDialog;
import com.bytedance.bdp.appbase.settings.BdpAppSettings;
import com.bytedance.bdp.appbase.settings.IAppSettingsHandler;
import com.bytedance.bdp.appbase.settings.SettingsModel;
import com.bytedance.bdp.appbase.settings.dao.BdpSettingsDao;
import com.bytedance.bdp.appbase.settings.dao.LockObject;
import com.bytedance.bdp.appbase.settings.ipc.MainSettingsProvider;
import com.bytedance.bdp.appbase.settings.update.BdpAppSettingsUpdater;
import com.bytedance.bdp.appbase.settings.update.BdpMainSettingsUpdater;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView;
import com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.cpapi.apt.api.cpapi.builder.OnNavigationBarButtonClickedApiInvokeParamBuilder;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsInfoCensorRequester;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsJointAuthAppInfoRequester;
import com.bytedance.bdp.netapi.apt.meta.service.BatchGameMetaParams;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsSubscribeRequester;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpAnimationConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.BdpLargeScreenConfigBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.internal.db.migrate.AbsDBMigration;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.FeedLynxHandlerThreadVM;
import com.bytedance.locallife.aweme.groupon.guesslike.event.LynxHandlerThread;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.UnityGameActivity;
import com.bytedance.minigame.cloudgame.UnityCloudGameAbility;
import com.bytedance.minigame.directplay.UnityGameActivityProxyHelper;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppInstance;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventDispatcherManager;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameBaseIniter;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveConst;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.ui.GLiveGuideDialog;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveDataHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveUIHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.dialog.GLiveAudienceDialog;
import com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIBar;
import com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIContainer;
import com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper$requestGameList$1$3;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveLottieUtil;
import com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService;
import com.bytedance.minigame.merge.appbase.api.impl.BdpOpenApiUrlServiceImpl;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.ApiPermissionPreHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.LoginStatusPreHandler;
import com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BaseBridgeShareRuntimeProvider;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.service.protocol.im.ImService;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSubscribeFeedRequester;
import com.bytedance.minigame.mix.UnityMixService;
import com.bytedance.minigame.nativegame.UnityNativeGameAbility;
import com.bytedance.minigame.webglgame.UnityWebGlGameAbility;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import com.bytedance.unisus.uniservice.security.ISecurityService;
import com.bytedance.unisus.uniservice.security.UnisusSecurityMaskResult;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import com.bytedance.unisus.uniservice.security.UnisusSecurityService;
import com.bytedance.unisus.uniservice.settings.UnisusSettings;
import com.bytedance.unisus.uniservice.settings.UnisusSettings$loadModel$$inlined$also$lambda$1$1;
import com.bytedance.unisus.uniservice.settings.UnisusSettingsService;
import com.minigame.merge.interactgame.business.account.InteractPlatformServiceImpl;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.base.file.transfer.MiniGameUserDirTransferManager;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.minigame.merge.miniapp.base.storage.transfer.MiniGameStorageTransferManager;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.business.device.TmgDeviceInfoServiceImpl;
import com.minigame.merge.miniapp.business.extra.launchapp.LaunchExternalAppServiceImpl;
import com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl;
import com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.component.nativeview.camera.Camera;
import com.minigame.merge.miniapp.debugv2.MglJsRuntimeDebugger;
import com.minigame.merge.miniapp.debugv2.remote.MiniGameRemoteDebugManager;
import com.minigame.merge.miniapp.exit.popup.RetrieveGameDialog;
import com.minigame.merge.miniapp.exit.popup.RetrieveInterceptor;
import com.minigame.merge.miniapp.exit.popup.ShortCutPopupInterceptor;
import com.minigame.merge.miniapp.exit.popup.SubscribeGameDialog;
import com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper;
import com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl;
import com.minigame.merge.miniapp.fold.service.IMglFoldScreenService;
import com.minigame.merge.miniapp.game.PlayableMiniGameService;
import com.minigame.merge.miniapp.game.cloudgame.MiniGameCloudAbilityV2;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.FeedMiniGameEngineService;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl;
import com.minigame.merge.miniapp.game.live.GameLiveServiceV2Impl;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.livecast.view.CastFloatMessageDialog;
import com.minigame.merge.miniapp.log.CpLogServiceImpl;
import com.minigame.merge.miniapp.lynx.BdpGameBulletService;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.monitor.MiniGameIdleManager;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.preload.PreloadTaskHandler;
import com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.process.manager.MiniGameViewLaunchInfo;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.timeline.MpTimeLineReporterImpl;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService;
import com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog;
import com.minigame.merge.miniapp.userrecord.UserRecordContextService;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ADownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble.DelayRequestBubbleHandler;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.BatmanManagerDefaultImpl;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.XGroundMediaUploadListener;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedJingxuanCacheManager;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.tt.SafeBundle;
import com.tt.miniapp.AppPkgPreloadHandler;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.ad.FullScreenDialog;
import com.tt.miniapp.ad.SplashAdView;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.file.localcache.AppLocalCache;
import com.tt.miniapp.base.file.localcache.MiniAppCloudClear;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.base.ui.viewwindow.PkgLoadingView;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapp.business.permission.SecurityCore;
import com.tt.miniapp.business.preference.PreferenceServiceImpl;
import com.tt.miniapp.business.skeleton.SkeletonServiceImpl;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.callback.CommonCallback;
import com.tt.miniapp.component.SonicLoaderServiceImpl;
import com.tt.miniapp.component.livereservation.LiveReservationCardController;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.BaseNativeComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.container.ActivityExitHelper;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.container.MiniAppBaseContainerActivity;
import com.tt.miniapp.debug.DebugSettingHelper;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.debug.console.ConsoleService;
import com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugSocket;
import com.tt.miniapp.debug.remote.RemoteDebugStatusView;
import com.tt.miniapp.debug.remote.RemoteDebugStorage;
import com.tt.miniapp.debug.remote.RemoteMessageQueue;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.event.commercialization.PageClassifyInfoReporter;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscType;
import com.tt.miniapp.jsbridge.RouteData;
import com.tt.miniapp.jsbridge.SApiRuntime;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.kernel.SwitcherTipView;
import com.tt.miniapp.kernel.WebKernelSwitcherComponent;
import com.tt.miniapp.kernel.WebKernelSwitcherLogic;
import com.tt.miniapp.lineup.LineUpConfigModel;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.livecast.MiniAppLiveCastService;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.manager.InnerDomainPreConnect;
import com.tt.miniapp.memory.ResidentMemoryManager;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.task.FpsMonitorTask;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.net.preconnect.TTRequestPreConnect;
import com.tt.miniapp.page.AppbrandHomePageViewWindow;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandTabController;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppAnchorViewContainer;
import com.tt.miniapp.page.MiniAppLoadingView;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.page.MiniAppViewHelper;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.page.MiniAppViewService.BdpAppViewImpl;
import com.tt.miniapp.page.MiniAppViewService.TTAppbrandViewImpl;
import com.tt.miniapp.page.beforeunload.CustomContentDialog;
import com.tt.miniapp.pagecontainer.PageContainerInfo;
import com.tt.miniapp.permission.AuthorizeConfig;
import com.tt.miniapp.permission.PermissionRequester;
import com.tt.miniapp.permission.PermissionSettingActivity;
import com.tt.miniapp.permission.PermissionViewHelper;
import com.tt.miniapp.permission.contextservice.manager.MiniAppAuthManager;
import com.tt.miniapp.permission.contextservice.storage.MiniAppAuthStorage;
import com.tt.miniapp.permission.contextservice.storage.MiniAppAuthStorageImpl;
import com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity;
import com.tt.miniapp.preload.PreloadTaskHandler;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.report.analysis.RuntimeContextLogServiceImpl;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.report.usability.UsabilityReportService;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.settings.data.MiniAppSettings;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.settings.unisus.UnisusAppSettings;
import com.tt.miniapp.settings.unisus.UnisusMiniGameSettings;
import com.tt.miniapp.share.ShareExperimentHelper;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapp.signature.SignatureRequester;
import com.tt.miniapp.stability.StabilityStorageHelper;
import com.tt.miniapp.stoploss.view.StopLossViewPage;
import com.tt.miniapp.stoploss.view.StopLossWebViewJsBridge;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.titlebar.CustomNavigtionBarConfigHelper;
import com.tt.miniapp.titlemenu.BdpMenuDialogV2;
import com.tt.miniapp.titlemenu.view.contact.ContactShareLayout;
import com.tt.miniapp.trade.TradeEvaluationRequest;
import com.tt.miniapp.userecord.UsedRecordContextService;
import com.tt.miniapp.video.plugin.feature.darkwatermark.DarkWaterMarkRequester;
import com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule;
import com.tt.miniapp.video.strategy.module.impl.VideoSrStrategyModule;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.webclient.BaseBundleInfo;
import com.tt.miniapp.webbridge.async.InsertFollowAwemeUserHandler;
import com.tt.miniapp.webbridge.async.UpdateFollowAwemeUserHandler;
import com.tt.miniapp.webbridge.sync.reader.InsertNovelRenderHandler;
import com.tt.miniapp.webbridge.sync.reader.RemoveNovelRenderHandler;
import com.tt.miniapp.webbridge.sync.reader.UpdateNovelRenderHandler;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.ad.splash.SplashAdManager;
import com.tt.miniapphost.ad.splash.SplashAdViewExpand;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.cardhost.MiniAppCardHost;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.process.ProcessConstant;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS65S2100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS842S0100000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(C484670Iso c484670Iso, int i) {
        super(0);
        this.$t = i;
        this.l0 = c484670Iso;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InterfaceC485590IuI interfaceC485590IuI, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC485590IuI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(C490060J3p c490060J3p, int i) {
        super(0);
        this.$t = i;
        this.l0 = c490060J3p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(C495330JNw c495330JNw, int i) {
        super(0);
        this.$t = i;
        this.l0 = c495330JNw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(C495340JNx c495340JNx, int i) {
        super(0);
        this.$t = i;
        this.l0 = c495340JNx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InterfaceC495770JPo interfaceC495770JPo, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC495770JPo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(C0JT5 c0jt5, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0jt5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(C1244790iOA c1244790iOA, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1244790iOA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(C20166713ok c20166713ok, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20166713ok;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AnimatorSet animatorSet, int i) {
        super(0);
        this.$t = i;
        this.l0 = animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(Application application, int i) {
        super(0);
        this.$t = i;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(Looper looper, int i) {
        super(0);
        this.$t = i;
        this.l0 = looper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InteractionGameLaunchScheduler interactionGameLaunchScheduler, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactionGameLaunchScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InteractionGameActivityProxy interactionGameActivityProxy, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactionGameActivityProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GameStickerTask gameStickerTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameStickerTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(CertificateUseCase certificateUseCase, int i) {
        super(0);
        this.$t = i;
        this.l0 = certificateUseCase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InteractPerfMonitor interactPerfMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactPerfMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GameJsCoreService gameJsCoreService, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameJsCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactLaunchSchedulerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InteractGameView interactGameView, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactGameView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InnerInteractAppView innerInteractAppView, int i) {
        super(0);
        this.$t = i;
        this.l0 = innerInteractAppView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InteractGameContext interactGameContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactGameContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BlockPageManager blockPageManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = blockPageManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AppLaunchScheduler appLaunchScheduler, int i) {
        super(0);
        this.$t = i;
        this.l0 = appLaunchScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PageConsistencyCheck pageConsistencyCheck, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageConsistencyCheck;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SecurityCheckServiceImpl securityCheckServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = securityCheckServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SecurityPornCheck securityPornCheck, int i) {
        super(0);
        this.$t = i;
        this.l0 = securityPornCheck;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SecuritySensitiveWordCheck securitySensitiveWordCheck, int i) {
        super(0);
        this.$t = i;
        this.l0 = securitySensitiveWordCheck;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(FeatureCenterServiceImpl featureCenterServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = featureCenterServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(IndustrySdkDao industrySdkDao, int i) {
        super(0);
        this.$t = i;
        this.l0 = industrySdkDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GamePluginConfig gamePluginConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = gamePluginConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppFileDao miniAppFileDao, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppPkgInfo miniAppPkgInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppPkgInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppPkgReader miniAppPkgReader, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppPkgReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PkgFileData pkgFileData, int i) {
        super(0);
        this.$t = i;
        this.l0 = pkgFileData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(XPluginPkgInfo xPluginPkgInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = xPluginPkgInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PkgReader pkgReader, int i) {
        super(0);
        this.$t = i;
        this.l0 = pkgReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(TTAPkgInfo tTAPkgInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = tTAPkgInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AppConfig appConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = appConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PathConfig pathConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = pathConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PreloadRuleItem preloadRuleItem, int i) {
        super(0);
        this.$t = i;
        this.l0 = preloadRuleItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SubPackageItem subPackageItem, int i) {
        super(0);
        this.$t = i;
        this.l0 = subPackageItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(TabBar tabBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = tabBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(Window window, int i) {
        super(0);
        this.$t = i;
        this.l0 = window;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PluginMetaInfo pluginMetaInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = pluginMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PreloadTask preloadTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = preloadTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppPlatformServiceImpl miniAppPlatformServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppPlatformServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AwemeServiceImpl awemeServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(CalendarTool calendarTool, int i) {
        super(0);
        this.$t = i;
        this.l0 = calendarTool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GetIdentityInfoApiHandler getIdentityInfoApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = getIdentityInfoApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(CloudDownloadFileApiHandler cloudDownloadFileApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cloudDownloadFileApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(CloudUploadFileApiHandler cloudUploadFileApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cloudUploadFileApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = authorizePrivateMessageApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LiveMountApiHandler liveMountApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveMountApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(FollowAwemeUserApiHandler followAwemeUserApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = followAwemeUserApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = openAwemeUserProfileApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(JointAuthorizeServiceImpl jointAuthorizeServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = jointAuthorizeServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SensitiveServiceImpl sensitiveServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = sensitiveServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AuthorizationService authorizationService, int i) {
        super(0);
        this.$t = i;
        this.l0 = authorizationService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BizCustomXconfig bizCustomXconfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = bizCustomXconfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MetaInfo metaInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = metaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(TrustExtra trustExtra, int i) {
        super(0);
        this.$t = i;
        this.l0 = trustExtra;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AbsContextServiceFetcher absContextServiceFetcher, int i) {
        super(0);
        this.$t = i;
        this.l0 = absContextServiceFetcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(ExtendDataFetchListener extendDataFetchListener, ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType> extendDataFetchListener2) {
        super(0);
        this.$t = extendDataFetchListener2;
        this.l0 = extendDataFetchListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AppInfo appInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = appInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(IApiRuntime iApiRuntime, int i) {
        super(0);
        this.$t = i;
        this.l0 = iApiRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BaseMetaRequester baseMetaRequester, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseMetaRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(NetResult netResult, NetResult<C475990Ieo> netResult2) {
        super(0);
        this.$t = netResult2;
        this.l0 = netResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(RegularDeviceInfo regularDeviceInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = regularDeviceInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MicroApkConfirmDialog2 microApkConfirmDialog2, int i) {
        super(0);
        this.$t = i;
        this.l0 = microApkConfirmDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MicroApkConfirmDialog microApkConfirmDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = microApkConfirmDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(ShortCutConfirmDialog shortCutConfirmDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortCutConfirmDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BdpAppSettings bdpAppSettings, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppSettings;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BdpSettingsDao bdpSettingsDao, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpSettingsDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BdpAppSettingsUpdater bdpAppSettingsUpdater, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppSettingsUpdater;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BdpMainSettingsUpdater bdpMainSettingsUpdater, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpMainSettingsUpdater;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BdpTitleBar bdpTitleBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BasicUiService basicUiService, int i) {
        super(0);
        this.$t = i;
        this.l0 = basicUiService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(ToastManager toastManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = toastManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BdpLocalAB bdpLocalAB, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpLocalAB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SchemaInfo schemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AbsDBMigration absDBMigration, int i) {
        super(0);
        this.$t = i;
        this.l0 = absDBMigration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(FeedLynxHandlerThreadVM feedLynxHandlerThreadVM, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedLynxHandlerThreadVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LynxHandlerThread lynxHandlerThread, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxHandlerThread;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UnityGameActivity unityGameActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = unityGameActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UnityCloudGameAbility unityCloudGameAbility, int i) {
        super(0);
        this.$t = i;
        this.l0 = unityCloudGameAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UnityGameActivityProxyHelper unityGameActivityProxyHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = unityGameActivityProxyHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppInstance miniAppInstance, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppInstance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(FestivalGuideHelper festivalGuideHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = festivalGuideHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GameLiveServiceImpl gameLiveServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameLiveServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GLiveConfigHelper gLiveConfigHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = gLiveConfigHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GLiveGuideDialog gLiveGuideDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = gLiveGuideDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GLiveDataHelper gLiveDataHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = gLiveDataHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GLiveUIHelper gLiveUIHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = gLiveUIHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GLiveUIBar gLiveUIBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = gLiveUIBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GLiveUIContainer gLiveUIContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = gLiveUIContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GLiveGuideQuitHelper gLiveGuideQuitHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = gLiveGuideQuitHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(ApiPermissionPreHandler apiPermissionPreHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = apiPermissionPreHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LoginStatusPreHandler loginStatusPreHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = loginStatusPreHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(BaseBridgeShareRuntimeProvider baseBridgeShareRuntimeProvider, BaseBridgeShareRuntimeProvider<DATA, T> baseBridgeShareRuntimeProvider2) {
        super(0);
        this.$t = baseBridgeShareRuntimeProvider2;
        this.l0 = baseBridgeShareRuntimeProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PermissionService permissionService, int i) {
        super(0);
        this.$t = i;
        this.l0 = permissionService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AbsBdpTitleBar absBdpTitleBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = absBdpTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler cloudDownloadFileApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cloudDownloadFileApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler cloudUploadFileApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cloudUploadFileApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UnityMixService unityMixService, int i) {
        super(0);
        this.$t = i;
        this.l0 = unityMixService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UnityNativeGameAbility unityNativeGameAbility, int i) {
        super(0);
        this.$t = i;
        this.l0 = unityNativeGameAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UnityWebGlGameAbility unityWebGlGameAbility, int i) {
        super(0);
        this.$t = i;
        this.l0 = unityWebGlGameAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(TimonPipeline timonPipeline, int i) {
        super(0);
        this.$t = i;
        this.l0 = timonPipeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UnisusSettings unisusSettings, int i) {
        super(0);
        this.$t = i;
        this.l0 = unisusSettings;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameStorageTransferManager.TransferTask transferTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = transferTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(TmgDeviceInfoServiceImpl tmgDeviceInfoServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = tmgDeviceInfoServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LaunchExternalAppServiceImpl launchExternalAppServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = launchExternalAppServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GameGiftNewServiceImpl gameGiftNewServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameGiftNewServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SubscribeFeedServiceImpl subscribeFeedServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = subscribeFeedServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MglJsRuntimeDebugger mglJsRuntimeDebugger, int i) {
        super(0);
        this.$t = i;
        this.l0 = mglJsRuntimeDebugger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameRemoteDebugManager miniGameRemoteDebugManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameRemoteDebugManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(RetrieveGameDialog retrieveGameDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = retrieveGameDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(RetrieveInterceptor retrieveInterceptor, int i) {
        super(0);
        this.$t = i;
        this.l0 = retrieveInterceptor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(ShortCutPopupInterceptor shortCutPopupInterceptor, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortCutPopupInterceptor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SubscribeGameDialog subscribeGameDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = subscribeGameDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(FeedBackRedDotTipsHelper feedBackRedDotTipsHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedBackRedDotTipsHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PlayableMiniGameService playableMiniGameService, int i) {
        super(0);
        this.$t = i;
        this.l0 = playableMiniGameService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameCloudAbilityV2 miniGameCloudAbilityV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameCloudAbilityV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(FeedDirectPlayCardService feedDirectPlayCardService, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedDirectPlayCardService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(FeedMiniGameEngineService feedMiniGameEngineService, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedMiniGameEngineService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameView miniGameView, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameViewService.BdpAppViewImpl bdpAppViewImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppViewImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameViewService miniGameViewService, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameViewService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GameLiveServiceV2Impl gameLiveServiceV2Impl, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameLiveServiceV2Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(JscCoreService jscCoreService, int i) {
        super(0);
        this.$t = i;
        this.l0 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(TMGRuntime tMGRuntime, int i) {
        super(0);
        this.$t = i;
        this.l0 = tMGRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameLaunchScheduler miniGameLaunchScheduler, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameLaunchScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameLiveCastService miniGameLiveCastService, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameLiveCastService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameLiveCastWrapper miniGameLiveCastWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameLiveCastWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(CastFloatMessageDialog castFloatMessageDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = castFloatMessageDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(CpLogServiceImpl cpLogServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = cpLogServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameIdleManager miniGameIdleManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameIdleManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PkgSources pkgSources, int i) {
        super(0);
        this.$t = i;
        this.l0 = pkgSources;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PreloadTaskHandler preloadTaskHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = preloadTaskHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameLaunchInfo miniGameLaunchInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameLaunchInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniGameViewLaunchInfo miniGameViewLaunchInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameViewLaunchInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(GameTimeline gameTimeline, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameTimeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MpTimeLineReporterImpl mpTimeLineReporterImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = mpTimeLineReporterImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MoreMenuHelperService moreMenuHelperService, int i) {
        super(0);
        this.$t = i;
        this.l0 = moreMenuHelperService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AbsMoreMenuDialog absMoreMenuDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = absMoreMenuDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MoreMenuV1Dialog moreMenuV1Dialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = moreMenuV1Dialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MoreMenuV2Dialog moreMenuV2Dialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = moreMenuV2Dialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UserRecordContextService userRecordContextService, int i) {
        super(0);
        this.$t = i;
        this.l0 = userRecordContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(ADownloadTask aDownloadTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = aDownloadTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(DelayRequestBubbleHandler delayRequestBubbleHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = delayRequestBubbleHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LiveShelfAnchorView liveShelfAnchorView, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveShelfAnchorView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BatmanManagerDefaultImpl batmanManagerDefaultImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = batmanManagerDefaultImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(XGroundMediaUploadListener xGroundMediaUploadListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = xGroundMediaUploadListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(C2FeedJingxuanCacheManager c2FeedJingxuanCacheManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2FeedJingxuanCacheManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(CloudGameInfo cloudGameInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = cloudGameInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MultiResourcesSelector multiResourcesSelector, int i) {
        super(0);
        this.$t = i;
        this.l0 = multiResourcesSelector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppContext miniAppContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AppLocalCache appLocalCache, int i) {
        super(0);
        this.$t = i;
        this.l0 = appLocalCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PageRouteParams pageRouteParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageRouteParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PkgLoadingView pkgLoadingView, int i) {
        super(0);
        this.$t = i;
        this.l0 = pkgLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(com.tt.miniapp.business.extra.launchapp.LaunchExternalAppServiceImpl launchExternalAppServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = launchExternalAppServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PreferenceServiceImpl preferenceServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = preferenceServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SkeletonServiceImpl skeletonServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = skeletonServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(CommonCallback commonCallback, CommonCallback<Object> commonCallback2) {
        super(0);
        this.$t = commonCallback2;
        this.l0 = commonCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SonicLoaderServiceImpl sonicLoaderServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = sonicLoaderServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LiveReservationCardController liveReservationCardController, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveReservationCardController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(BaseNativeComponent baseNativeComponent, BaseNativeComponent<RENDER, CONTAINER, PAGE> baseNativeComponent2) {
        super(0);
        this.$t = baseNativeComponent2;
        this.l0 = baseNativeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LaunchData launchData, int i) {
        super(0);
        this.$t = i;
        this.l0 = launchData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppBaseContainerActivity miniAppBaseContainerActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppBaseContainerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(ConsoleService consoleService, int i) {
        super(0);
        this.$t = i;
        this.l0 = consoleService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppRemoteDebugManager miniAppRemoteDebugManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppRemoteDebugManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(RemoteDebugManager remoteDebugManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = remoteDebugManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(RemoteDebugSocket remoteDebugSocket, int i) {
        super(0);
        this.$t = i;
        this.l0 = remoteDebugSocket;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PageClassifyInfoReporter.CacheManager cacheManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = cacheManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(JsRuntime jsRuntime, int i) {
        super(0);
        this.$t = i;
        this.l0 = jsRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(com.tt.miniapp.jsbridge.JscCoreService jscCoreService, int i) {
        super(0);
        this.$t = i;
        this.l0 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(RouteData routeData, int i) {
        super(0);
        this.$t = i;
        this.l0 = routeData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(JsWorker jsWorker, int i) {
        super(0);
        this.$t = i;
        this.l0 = jsWorker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(WebKernelSwitcherComponent webKernelSwitcherComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = webKernelSwitcherComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LineUpConfigModel lineUpConfigModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = lineUpConfigModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppLiveCastWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PerfMonitor perfMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = perfMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AppbrandHomePageViewWindow appbrandHomePageViewWindow, int i) {
        super(0);
        this.$t = i;
        this.l0 = appbrandHomePageViewWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AppbrandSinglePage appbrandSinglePage, int i) {
        super(0);
        this.$t = i;
        this.l0 = appbrandSinglePage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AppbrandTabController appbrandTabController, int i) {
        super(0);
        this.$t = i;
        this.l0 = appbrandTabController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AppbrandViewWindowBase appbrandViewWindowBase, int i) {
        super(0);
        this.$t = i;
        this.l0 = appbrandViewWindowBase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppView miniAppView, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppViewHelper miniAppViewHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppViewService miniAppViewService, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppViewService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(CustomContentDialog customContentDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = customContentDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PageContainerInfo pageContainerInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageContainerInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AuthorizeConfig authorizeConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = authorizeConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PermissionSettingActivity permissionSettingActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = permissionSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppAuthManager miniAppAuthManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppAuthManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppAuthStorage miniAppAuthStorage, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppAuthStorage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BaseSubPermissionSettingActivity baseSubPermissionSettingActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseSubPermissionSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(com.tt.miniapp.preload.PreloadTaskHandler preloadTaskHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = preloadTaskHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LaunchInfo launchInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = launchInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(RuntimeContextLogServiceImpl runtimeContextLogServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = runtimeContextLogServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(PageTimeline pageTimeline, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageTimeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(com.tt.miniapp.report.timeline.MpTimeLineReporterImpl mpTimeLineReporterImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = mpTimeLineReporterImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppSettings miniAppSettings, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppSettings;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UnisusAppSettings unisusAppSettings, int i) {
        super(0);
        this.$t = i;
        this.l0 = unisusAppSettings;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UnisusMiniGameSettings unisusMiniGameSettings, int i) {
        super(0);
        this.$t = i;
        this.l0 = unisusMiniGameSettings;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SignatureContextService signatureContextService, int i) {
        super(0);
        this.$t = i;
        this.l0 = signatureContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(StabilityStorageHelper stabilityStorageHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = stabilityStorageHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(StopLossViewPage stopLossViewPage, int i) {
        super(0);
        this.$t = i;
        this.l0 = stopLossViewPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(StopLossWebViewJsBridge stopLossWebViewJsBridge, int i) {
        super(0);
        this.$t = i;
        this.l0 = stopLossWebViewJsBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BdpMenuDialogV2 bdpMenuDialogV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpMenuDialogV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UsedRecordContextService usedRecordContextService, int i) {
        super(0);
        this.$t = i;
        this.l0 = usedRecordContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(DarkWaterMarkRequester darkWaterMarkRequester, int i) {
        super(0);
        this.$t = i;
        this.l0 = darkWaterMarkRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(VideoSelectionStrategyModule videoSelectionStrategyModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoSelectionStrategyModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(VideoSrStrategyModule videoSrStrategyModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoSrStrategyModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(NativeNestWebViewLoadBase nativeNestWebViewLoadBase, int i) {
        super(0);
        this.$t = i;
        this.l0 = nativeNestWebViewLoadBase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(NestWebView nestWebView, int i) {
        super(0);
        this.$t = i;
        this.l0 = nestWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(BaseBundleInfo baseBundleInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseBundleInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InsertFollowAwemeUserHandler insertFollowAwemeUserHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = insertFollowAwemeUserHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InsertNovelRenderHandler insertNovelRenderHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = insertNovelRenderHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(RemoveNovelRenderHandler removeNovelRenderHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = removeNovelRenderHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UpdateNovelRenderHandler updateNovelRenderHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = updateNovelRenderHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SplashAdManager splashAdManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = splashAdManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(SplashAdViewExpand splashAdViewExpand, int i) {
        super(0);
        this.$t = i;
        this.l0 = splashAdViewExpand;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(MiniAppCardHost miniAppCardHost, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppCardHost;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(Object obj, int i) {
        super(0);
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(HashMap map, HashMap<String, String> map2) {
        super(0);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(List list, List<? extends BdpAppPreloadEntity> list2) {
        super(0);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(Function0 function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(Function1 function1, Function1<? super Bundle, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS842S0100000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<View> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(JSONArray jSONArray, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(LaunchInfo[] launchInfoArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = launchInfoArr;
    }

    public static void com_bytedance_bdp_app_miniapp_render_renderer_base_BaseRenderView_fork_by_sceneContext_setId$0(BaseRenderView baseRenderView, int i) {
        baseRenderView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(baseRenderView, "com.tt.miniapp.page.AppbrandSinglePage$assignRenderView$1.invoke()");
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((NetResult) aLambdaS842S0100000_11.l0).origin;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((NetResult) aLambdaS842S0100000_11.l0).origin;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return aLambdaS842S0100000_11.l0.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((NetResult) aLambdaS842S0100000_11.l0).origin;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((NetResult) aLambdaS842S0100000_11.l0).origin;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).curUniqueId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GameJsCoreService) aLambdaS842S0100000_11.l0).mStartAppLaunchPostResult.setValueIfAbsent(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return InnerDomainPreConnect.INSTANCE.sortUrls(((MiniAppPkgInfo) aLambdaS842S0100000_11.l0).getPaths());
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GameJsCoreService) aLambdaS842S0100000_11.l0).mStartAppServicePostResult.setValueIfAbsent(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((XPluginPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optJSONArray("preload_strategy");
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppFileDao) aLambdaS842S0100000_11.l0).clearPkgUnimportantCache();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new ArrayList(((PkgReader) aLambdaS842S0100000_11.l0).LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        PathConfig pathConfig = (PathConfig) aLambdaS842S0100000_11.l0;
        pathConfig.LIZ();
        pathConfig.getWindow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((InteractLaunchSchedulerServiceImpl) aLambdaS842S0100000_11.l0).startMeta();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        InterfaceC484320IsF interfaceC484320IsF = ((InteractGameView) aLambdaS842S0100000_11.l0).e;
        if (interfaceC484320IsF != null) {
            interfaceC484320IsF.onFirstPaint();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((JSONObject) aLambdaS842S0100000_11.l0).optJSONObject(UGCMonitor.TYPE_VIDEO);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((PathConfig) aLambdaS842S0100000_11.l0).LIZLLL.optString("extend");
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((PathConfig) aLambdaS842S0100000_11.l0).LIZLLL.optJSONObject("skeletonConfig");
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((SubPackageItem) aLambdaS842S0100000_11.l0).LIZ.optString("name");
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((SubPackageItem) aLambdaS842S0100000_11.l0).LIZ.optString("root");
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optJSONArray("coLayerComponents");
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optJSONObject("hideAnchorButtonConfig");
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((AppConfig) aLambdaS842S0100000_11.l0).LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((PluginMetaInfo) aLambdaS842S0100000_11.l0).LIZ.optString("md5");
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((PluginMetaInfo) aLambdaS842S0100000_11.l0).LIZ.optString("name");
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((PluginMetaInfo) aLambdaS842S0100000_11.l0).LIZ.optString("version");
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new AwemeUserRequester(((AwemeServiceImpl) aLambdaS842S0100000_11.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return TTCodeHolder.getCode(((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppFileDao) aLambdaS842S0100000_11.l0).clearPkgUnimportantCache();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new FavoriteService.AddFavoriteResult(false, ((NetResult) aLambdaS842S0100000_11.l0).origin);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        InteractLaunchInfoPool.LJ((LaunchInfo[]) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new FavoriteService.GetFavoritesResult(((NetResult) aLambdaS842S0100000_11.l0).origin);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final BdpAppContext bdpAppContext = ((JointAuthorizeServiceImpl) aLambdaS842S0100000_11.l0).bdpAppContext;
        return new AbsJointAuthAppInfoRequester(bdpAppContext) { // from class: X.0Iem
            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public final String getPlatformSessionParam() throws ReqParamError {
                String platformSession = InnerHostProcessBridge.getPlatformSession(getAppIdParam());
                if (platformSession != null) {
                    return platformSession;
                }
                throw new ReqParamError("platform session is empty");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new AbsInfoCensorRequester((BdpAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS842S0100000_11.l0;
        return new AbsSubscribeRequester(bdpAppContext) { // from class: X.0IfB
            @Override // com.bytedance.bdp.netapi.apt.miniappSe.service.AbsSubscribeRequester
            public final long getAidNumParam() throws ReqParamError {
                try {
                    return Long.parseLong(getAidParam());
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sub.sub17", "gaidnum1par", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new ReqParamError(O.C("aid (", getAidParam(), ") is not a valid number"));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(bdpAppContext);
                Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
            }

            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public final BdpResponse doRequest(String reqName, BdpRequest request) {
                Intrinsics.checkNotNullParameter(reqName, "reqName");
                Intrinsics.checkNotNullParameter(request, "request");
                int iNetworkId = ((RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class)).networkId();
                ((RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class)).startNetwork(iNetworkId, request);
                BdpResponse bdpResponseDoRequest = super.doRequest(reqName, request);
                RuntimeContextLogService runtimeContextLogService = (RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class);
                String url = request.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "request.url");
                runtimeContextLogService.finishNetwork(iNetworkId, url, bdpResponseDoRequest);
                return bdpResponseDoRequest;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new AuthorizeEventManager(((AuthorizationService) aLambdaS842S0100000_11.l0).context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        SApiRuntime sApiRuntime = new SApiRuntime(JscType.Tma.INSTANCE);
        sApiRuntime.bindAppContext((BdpAppContext) aLambdaS842S0100000_11.l0);
        return sApiRuntime;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optJSONObject("dynamic_resources_allocation");
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((TrustExtra) aLambdaS842S0100000_11.l0).LIZ.optString("level", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((C490060J3p) aLambdaS842S0100000_11.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((TrustExtra) aLambdaS842S0100000_11.l0).LIZ.optString("quotas_meet", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((TrustExtra) aLambdaS842S0100000_11.l0).LIZ.optString("quotas", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((TrustExtra) aLambdaS842S0100000_11.l0).LIZ.optString("version", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new LifecycleRegistry((BdpAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new CopyOnWriteArrayList(((BdpAppContext) aLambdaS842S0100000_11.l0).getDependAppBaseModules());
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((AbsContextServiceFetcher) aLambdaS842S0100000_11.l0).getContextServiceImplClassMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new CpApiRuntime((BdpAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new MiniProgramAppService.IdeConfig((BdpAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((BdpAppSettings) aLambdaS842S0100000_11.l0).getQueryParams();
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((BdpAppSettings) aLambdaS842S0100000_11.l0).getQueryParams();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final BdpAppSettingsUpdater bdpAppSettingsUpdater = (BdpAppSettingsUpdater) aLambdaS842S0100000_11.l0;
        return new BroadcastReceiver() { // from class: X.0JCd
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                String str;
                String stringExtra;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                String str2 = null;
                if (intent != null) {
                    str = intent.getPackage();
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, bdpAppSettingsUpdater.LIZ.getPackageName())) {
                    String str3 = bdpAppSettingsUpdater.LJ;
                    Object[] objArr = new Object[1];
                    if (intent != null) {
                        str2 = intent.getPackage();
                    }
                    objArr[0] = str2;
                    BdpLogger.e(str3, objArr);
                    return;
                }
                if (intent == null || (stringExtra = intent.getStringExtra("bdp_app_id")) == null) {
                    return;
                }
                String stringExtra2 = intent.getStringExtra("result");
                String str4 = "unknown";
                if (stringExtra2 == null) {
                    stringExtra2 = "unknown";
                }
                String stringExtra3 = intent.getStringExtra("request_from");
                if (stringExtra3 != null) {
                    str4 = stringExtra3;
                }
                if (!Intrinsics.areEqual(stringExtra, bdpAppSettingsUpdater.LIZIZ)) {
                    return;
                }
                BdpAppSettingsUpdater bdpAppSettingsUpdater2 = bdpAppSettingsUpdater;
                bdpAppSettingsUpdater2.getClass();
                BdpPool.postIOQuickly(new ALambdaS65S2100000_11(bdpAppSettingsUpdater2, stringExtra2, str4, 1));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf(DensityUtil.dip2px((Context) aLambdaS842S0100000_11.l0, 10.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf(DensityUtil.dip2px((Context) aLambdaS842S0100000_11.l0, 4.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf(DensityUtil.dip2px((Context) aLambdaS842S0100000_11.l0, 6.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf(DensityUtil.dip2px((Context) aLambdaS842S0100000_11.l0, 8.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BdpTitleBar) aLambdaS842S0100000_11.l0).setTitleBarRadius(0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BasicUiService) aLambdaS842S0100000_11.l0).getToastManager().hideToast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((Function0) aLambdaS842S0100000_11.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((SchemaInfo) aLambdaS842S0100000_11.l0).getBooleanCustomField("annie_enable_prefetch"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return SchemaChecker.techTypeToMpTypeString(((SchemaInfo) aLambdaS842S0100000_11.l0).getTechType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((SchemaInfo) aLambdaS842S0100000_11.l0).getCustomField("render_type");
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((SchemaInfo) aLambdaS842S0100000_11.l0).getCustomField("shareTicket");
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((SchemaInfo) aLambdaS842S0100000_11.l0).getCustomField("sub_scene");
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String string = ((SchemaInfo) aLambdaS842S0100000_11.l0).uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "this.uri.toString()");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UnityGameActivity) aLambdaS842S0100000_11.l0).removeLoadingLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UnityGameActivity) aLambdaS842S0100000_11.l0).onBackPressed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppFileDao) aLambdaS842S0100000_11.l0).clearPkgUnimportantCache();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UnityGameActivityProxyHelper) aLambdaS842S0100000_11.l0).removeLoadingLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UnityGameActivityProxyHelper) aLambdaS842S0100000_11.l0).onBackPressed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Application application = (Application) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        UnisusIniter.init(application);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Application application = (Application) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        UnisusIniter.init(application);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        UnisusIniter.init((Application) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new GLiveConfigHelper((GameLiveServiceImpl) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Runnable runnable = (Runnable) aLambdaS842S0100000_11.l0;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GLiveGuideDialog) aLambdaS842S0100000_11.l0).dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GLiveGuideDialog) aLambdaS842S0100000_11.l0).toStartLive();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GLiveGuideDialog) aLambdaS842S0100000_11.l0).toStartLive();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GLiveDataHelper) aLambdaS842S0100000_11.l0).getService().onJumping2Game(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new com.bytedance.minigame.merge.appbase.cpapi.impl.CpApiRuntime((BdpAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((BaseBridgeShareRuntimeProvider) aLambdaS842S0100000_11.l0).createBridgeShareRuntime();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((AbsBdpTitleBar) aLambdaS842S0100000_11.l0).setTitleBarRadius(0.0f, 0.0f, 0.0f, 0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((C485550IuE) ((InterfaceC485590IuI) aLambdaS842S0100000_11.l0)).LIZ.removeLoadingLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((Function0) aLambdaS842S0100000_11.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UnityNativeGameAbility) aLambdaS842S0100000_11.l0).startLoadNativeGameAsset();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TMDataCollector.INSTANCE.reportAppLog("timon_permission_check", (JSONObject) aLambdaS842S0100000_11.l0, true, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((TimonPipeline) aLambdaS842S0100000_11.l0).buildSystemTreeString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TMDataCollector.INSTANCE.reportAppLog("timon_silent_initial", (JSONObject) aLambdaS842S0100000_11.l0, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (LaunchScheduler) ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(LaunchScheduler.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (JsRuntimeService) ((BdpAppContext) aLambdaS842S0100000_11.l0).getService(JsRuntimeService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new LaunchAppStrategyManager(((LaunchExternalAppServiceImpl) aLambdaS842S0100000_11.l0).getMiniAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new FavoriteService.AddFavoriteResult(false, ((NetResult) aLambdaS842S0100000_11.l0).origin);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new FavoriteService.GetFavoritesResult(((NetResult) aLambdaS842S0100000_11.l0).origin);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (LaunchTaskOptService) ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(LaunchTaskOptService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new C0JHM((BdpAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final BdpAppContext appContext = ((SubscribeFeedServiceImpl) aLambdaS842S0100000_11.l0).getAppContext();
        return new AbsSubscribeFeedRequester(appContext) { // from class: X.0JD9
            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public final String getHostSessionParam() {
                String str = ((UserInfoManager) ((AbsSubscribeFeedRequester) this).appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
                if (str == null) {
                    return "";
                }
                return str;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext);
                Intrinsics.checkNotNullParameter(appContext, "appContext");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((InterfaceC495770JPo) aLambdaS842S0100000_11.l0).getClass();
        Camera.D--;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (LoadStateManager) ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(LoadStateManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((SubscribeGameDialog) aLambdaS842S0100000_11.l0).setToast("关注失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((SubscribeGameDialog) aLambdaS842S0100000_11.l0).setToast("关注失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((SubscribeGameDialog) aLambdaS842S0100000_11.l0).setToast("关注失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((SubscribeGameDialog) aLambdaS842S0100000_11.l0).setToast("关注成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((AwemeFeedWidgetServiceImpl) aLambdaS842S0100000_11.l0).checkoutSettings());
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((PlayableMiniGameService) aLambdaS842S0100000_11.l0).reportFullGameEntryEvent(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((PlayableMiniGameService) aLambdaS842S0100000_11.l0).onCountdownFinish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniGameView miniGameView = (MiniGameView) aLambdaS842S0100000_11.l0;
        miniGameView.v = false;
        miniGameView.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((MiniGameView) aLambdaS842S0100000_11.l0).o);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniGameActivityProxyHelper miniGameActivityProxyHelper = ((MiniGameViewService.BdpAppViewImpl) aLambdaS842S0100000_11.l0).a;
        if (miniGameActivityProxyHelper != null) {
            miniGameActivityProxyHelper.onResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new MiniGameViewService.BdpAppViewImpl((MiniGameViewService) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new MiniGameActivityProxyHelper(((MiniGameViewService) aLambdaS842S0100000_11.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new MiniGameView(((MiniGameViewService) aLambdaS842S0100000_11.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GameLiveServiceV2Impl) aLambdaS842S0100000_11.l0).doShowGameLiveGuidePanel(1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new C0J19((C484670Iso) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((JscCoreService) aLambdaS842S0100000_11.l0).mStartAppLaunchPostResult.setValueIfAbsent(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((JscCoreService) aLambdaS842S0100000_11.l0).mStartGameServicePostResult.setValueIfAbsent(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS842S0100000_11.l0;
        if (tMGRuntime != null) {
            tMGRuntime.release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS842S0100000_11.l0;
        if (tMGRuntime != null) {
            tMGRuntime.release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS842S0100000_11.l0;
        if (tMGRuntime != null) {
            tMGRuntime.release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS842S0100000_11.l0;
        if (tMGRuntime != null) {
            tMGRuntime.release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TTRequestPreConnect.INSTANCE.preConnect(((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler) ((MiniGameLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (LaunchTaskOptService) ((MiniGameLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(LaunchTaskOptService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((MiniGameLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((AnimatorSet) aLambdaS842S0100000_11.l0).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((CastFloatMessageDialog) aLambdaS842S0100000_11.l0).showNextCollapsedAnim();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final MiniGameIdleManager miniGameIdleManager = (MiniGameIdleManager) aLambdaS842S0100000_11.l0;
        return new InterfaceC486690Iw4() { // from class: X.0JGi
            @Override // X.InterfaceC486690Iw4
            public final void onBackgroundOverLimitTime() {
            }

            @Override // X.InterfaceC486690Iw4
            public final void onBackground() {
                miniGameIdleManager.turnOnIdle(MiniGameIdleManager.GameIdleType.IdleTypeWarm);
            }

            @Override // X.InterfaceC486690Iw4
            public final void onForeground() {
                miniGameIdleManager.turnOffIdle(MiniGameIdleManager.GameIdleType.IdleTypeWarm);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (JsRuntimeService) ((BdpAppContext) aLambdaS842S0100000_11.l0).getService(JsRuntimeService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS842S0100000_11.l0;
        return new IAuthStorage(bdpAppContext) { // from class: X.0Ixu
            public static final /* synthetic */ int LIZIZ = 0;
            public final SharedPreferences LIZ;

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final void setOpenPlatformSpecial(BdpPermission bdpPermission, boolean z) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final int getLocationAuthStatus() {
                return this.LIZ.getInt("location_auth_status", -1);
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final boolean isAuthorizedBefore(BdpPermission bdpPermission) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
                return this.LIZ.contains(LIZ(bdpPermission));
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final void setLocationAuthStatus(int i) {
                this.LIZ.edit().putInt("location_auth_status", i).apply();
            }

            public final String LIZ(BdpPermission bdpPermission) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("permission");
                sb.append(bdpPermission.getPermissionId());
                return StringBuilderCache.release(sb);
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final void removePermissionRecord(BdpPermission bdpPermission) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
                this.LIZ.edit().remove(LIZ(bdpPermission)).apply();
            }

            {
                String str;
                Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
                String appId = bdpAppContext.getAppInfo().getAppId();
                if (TextUtils.isEmpty(appId)) {
                    C0JTV.LIZJ("MiniAppAuthStorageImpl", "appId is null");
                }
                Application hostApplication = HostAppInfoUtil.getHostApplication();
                if (appId == null) {
                    str = "";
                } else {
                    str = appId;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("permission_");
                sb.append(str);
                SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(hostApplication, StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(sharedPreferencesLIZIZ, "getSharedPreferences(Hos…tSpName(appId.orEmpty()))");
                this.LIZ = sharedPreferencesLIZIZ;
                String string = sharedPreferencesLIZIZ.getString("host_user_info_sec_uid", "");
                String str2 = string != null ? string : "";
                if (TextUtils.isEmpty(str2)) {
                    C0JJ3 hostClientUserInfo = ((UserInfoManager) bdpAppContext.getService(UserInfoManager.class)).getHostClientUserInfo();
                    String str3 = hostClientUserInfo.LJII;
                    sharedPreferencesLIZIZ.edit().putString("host_user_info_sec_uid", str3 == null ? CharacterUtils.md5Hex(hostClientUserInfo.LJI) : str3).apply();
                } else {
                    C0JJ3 hostClientUserInfo2 = ((UserInfoManager) bdpAppContext.getService(UserInfoManager.class)).getHostClientUserInfo();
                    String str4 = hostClientUserInfo2.LJII;
                    if (Intrinsics.areEqual(str2, str4 == null ? CharacterUtils.md5Hex(hostClientUserInfo2.LJI) : str4) || appId == null) {
                        return;
                    }
                    C483460Iqr.LIZ(bdpAppContext.getApplicationContext(), appId);
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final boolean isGranted(BdpPermission bdpPermission, boolean z) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
                return this.LIZ.getBoolean(LIZ(bdpPermission), z);
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final void setGranted(BdpPermission bdpPermission, boolean z) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
                this.LIZ.edit().putBoolean(LIZ(bdpPermission), z).apply();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((PkgSources) aLambdaS842S0100000_11.l0).onUpdateFailed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppFileDao) aLambdaS842S0100000_11.l0).clearPkgUnimportantCache();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (AbsSCPkgSource) ((BdpAppContext) aLambdaS842S0100000_11.l0).getService(AbsSCPkgSource.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Uri.parse(((C0JT5) aLambdaS842S0100000_11.l0).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniGameLaunchInfoPool.LJIILIIL((LaunchInfo[]) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GameTimeline) aLambdaS842S0100000_11.l0).reportFPAndTTIDiagnose(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GameTimeline) aLambdaS842S0100000_11.l0).naInteractiveReady();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GameTimeline) aLambdaS842S0100000_11.l0).naInteractiveReady();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GameTimeline) aLambdaS842S0100000_11.l0).reportFPAndTTIDiagnose(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final MpTimeLineReporterImpl mpTimeLineReporterImpl = (MpTimeLineReporterImpl) aLambdaS842S0100000_11.l0;
        return new AppbrandBroadcastService.LightBroadcastReceiver() { // from class: X.0IYw
            @Override // com.tt.miniapp.broadcast.AppbrandBroadcastService.LightBroadcastReceiver
            public final void onReceive(int i, Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (i != 0) {
                    if (i == 1) {
                        mpTimeLineReporterImpl.addPoint("throw_exception_log", System.currentTimeMillis(), SystemClock.elapsedRealtime(), new Callable() { // from class: X.0IYv
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                                extraBuilder.kv(MiPushCommandMessage.KEY_REASON, 1);
                                return extraBuilder.build();
                            }
                        });
                        return;
                    }
                    return;
                }
                mpTimeLineReporterImpl.addPoint("throw_exception_log", System.currentTimeMillis(), SystemClock.elapsedRealtime(), new Callable() { // from class: X.0IYu
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                        extraBuilder.kv(MiPushCommandMessage.KEY_REASON, 2);
                        return extraBuilder.build();
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf(((AbsMoreMenuDialog) aLambdaS842S0100000_11.l0).configCancelBtnHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((AbsMoreMenuDialog) aLambdaS842S0100000_11.l0).showAwemeInfoView());
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MoreMenuV2Dialog) aLambdaS842S0100000_11.l0).notifyAdapterDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((ADownloadTask) aLambdaS842S0100000_11.l0).start$minigame_basic_release();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String string = ((JSONArray) aLambdaS842S0100000_11.l0).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((Function1) aLambdaS842S0100000_11.l0).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((CommonCallback) aLambdaS842S0100000_11.l0).onSuccess(new Object());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ActivityExitHelper.INSTANCE.exitApp((Activity) aLambdaS842S0100000_11.l0, true, false, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BatmanManagerDefaultImpl) aLambdaS842S0100000_11.l0).LJJIII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BatmanManagerDefaultImpl batmanManagerDefaultImpl = (BatmanManagerDefaultImpl) aLambdaS842S0100000_11.l0;
        ViewGroup viewGroup = batmanManagerDefaultImpl.LJII;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, batmanManagerDefaultImpl.LJIJJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        C0IUK.LIZ((Function1) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((CloudGameInfo) aLambdaS842S0100000_11.l0).LIZIZ().optString("brand_channel");
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        UnisusIniter.init((Application) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        UnisusIniter.LIZJ((Application) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        UnisusIniter.LIZJ((Application) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new AppLocalCache.LocalCacheCleanTask((AppLocalCache) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (DiversionTool) ((BdpAppContext) aLambdaS842S0100000_11.l0).getService(DiversionTool.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return AppConfigParser.getPagePath(((PageRouteParams) aLambdaS842S0100000_11.l0).url);
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return AppConfigParser.getPagePathAndQuery(((PageRouteParams) aLambdaS842S0100000_11.l0).url)[1];
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (com.tt.miniapp.jsbridge.JscCoreService) ((BdpAppContext) aLambdaS842S0100000_11.l0).getService(com.tt.miniapp.jsbridge.JscCoreService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new com.tt.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager(((com.tt.miniapp.business.extra.launchapp.LaunchExternalAppServiceImpl) aLambdaS842S0100000_11.l0).getMiniAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new SecurityCore((BdpAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new LifecycleRegistry((BaseNativeComponent) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((LaunchData) aLambdaS842S0100000_11.l0).bundleData.LIZIZ("lang");
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((LaunchData) aLambdaS842S0100000_11.l0).bundleData.getString("mp_start_mode", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new ImmersedStatusBarHelper((MiniAppBaseContainerActivity) aLambdaS842S0100000_11.l0, new ImmersedStatusBarHelper.ImmersedStatusBarConfig());
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppBaseContainerActivity) aLambdaS842S0100000_11.l0).doOnBackPressed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((ConsoleService) aLambdaS842S0100000_11.l0).onHideConsole();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppRemoteDebugManager) aLambdaS842S0100000_11.l0).connectToJsRuntime();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getRemoteDebugAppData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getRemoteDebugNetwork();
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getRemoteDebugStorage();
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) aLambdaS842S0100000_11.l0;
        remoteDebugManager.sendInspectReady(remoteDebugManager.mRenderInspectReadyId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) aLambdaS842S0100000_11.l0;
        remoteDebugManager.sendInspectReady(remoteDebugManager.mRenderInspectReadyId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new RemoteMessageQueue("IdeMessageQueue", (Looper) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((PageClassifyInfoReporter.CacheManager) aLambdaS842S0100000_11.l0).loadCacheFromSp();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((JsRuntime) aLambdaS842S0100000_11.l0).createJscLoader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS842S0100000_11.l0).mStartAppLaunchPostResult.setValueIfAbsent(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return AppConfigParser.getPagePath(((RouteData) aLambdaS842S0100000_11.l0).pageUrl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new WebKernelSwitcherLogic((MiniAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        FpsMonitorTask fpsMonitorTask = ((PerfMonitor) aLambdaS842S0100000_11.l0).mFpsMonitorTask;
        if (fpsMonitorTask != null) {
            fpsMonitorTask.stopMonitor();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        Application application = (Application) aLambdaS842S0100000_11.l0;
        miniAppBaseBundleManager.getClass();
        MiniAppBaseBundleManager.LJIIIIZZ(application);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new PkgLoadingView(((AppbrandViewWindowBase) aLambdaS842S0100000_11.l0).getMApp());
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((Function1) aLambdaS842S0100000_11.l0).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new MiniAppLoadingView(((MiniAppView) aLambdaS842S0100000_11.l0).getMAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new RemoteDebugStatusView(((MiniAppView) aLambdaS842S0100000_11.l0).getMAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppView miniAppView = (MiniAppView) aLambdaS842S0100000_11.l0;
        miniAppView.delayResetSnapShotTaskId = null;
        miniAppView.reset();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppView) aLambdaS842S0100000_11.l0).showLoadingView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppView) aLambdaS842S0100000_11.l0).getMAnchorView().update();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppView) aLambdaS842S0100000_11.l0).getMLoadingView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppView) aLambdaS842S0100000_11.l0).removeLoadingView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppViewService) aLambdaS842S0100000_11.l0).getMiniAppView().getAnchorView();
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppViewService) aLambdaS842S0100000_11.l0).new BdpAppViewImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new MiniAppViewHelper(((MiniAppViewService) aLambdaS842S0100000_11.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new MiniAppView((MiniAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppViewService) aLambdaS842S0100000_11.l0).new TTAppbrandViewImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new GridLayoutManager(((CustomContentDialog) aLambdaS842S0100000_11.l0).getContext(), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((PageContainerInfo) aLambdaS842S0100000_11.l0).getTimelineRecords();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((LaunchInfo) aLambdaS842S0100000_11.l0).forceRelease();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new PermissionViewHelper((PermissionSettingActivity) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new MiniAppAuthStorageImpl(((MiniAppAuthManager) aLambdaS842S0100000_11.l0).getContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAppContext bdpAppContext = ((BaseSubPermissionSettingActivity) aLambdaS842S0100000_11.l0).mAppContext;
        if (bdpAppContext != null) {
            return new PermissionRequester(bdpAppContext);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new PermissionViewHelper((BaseSubPermissionSettingActivity) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final PageTimeline pageTimeline = (PageTimeline) aLambdaS842S0100000_11.l0;
        return new BdpPoolUtils.BdpTaskQueueProxy() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline$eventTaskProxy$2$1
            @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils.BdpTaskQueueProxy
            public void onExecute(Runnable mainLoopTask) {
                Intrinsics.checkNotNullParameter(mainLoopTask, "mainLoopTask");
                BdpTask.Builder builderNewBuilder = pageTimeline.mTaskBuilder.newBuilder();
                builderNewBuilder.runnable(mainLoopTask);
                builderNewBuilder.start();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final com.tt.miniapp.report.timeline.MpTimeLineReporterImpl mpTimeLineReporterImpl = (com.tt.miniapp.report.timeline.MpTimeLineReporterImpl) aLambdaS842S0100000_11.l0;
        return new AppbrandBroadcastService.LightBroadcastReceiver() { // from class: com.tt.miniapp.report.timeline.MpTimeLineReporterImpl$receiver$2$1
            @Override // com.tt.miniapp.broadcast.AppbrandBroadcastService.LightBroadcastReceiver
            public void onReceive(int i, Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (i != 0) {
                    if (i == 1) {
                        mpTimeLineReporterImpl.addPoint("throw_exception_log", System.currentTimeMillis(), SystemClock.elapsedRealtime(), new Callable() { // from class: com.tt.miniapp.report.timeline.MpTimeLineReporterImpl$receiver$2$1$onReceive$2
                            @Override // java.util.concurrent.Callable
                            public final JSONObject call() {
                                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                                extraBuilder.kv(MiPushCommandMessage.KEY_REASON, 1);
                                return extraBuilder.build();
                            }
                        });
                        return;
                    }
                    return;
                }
                mpTimeLineReporterImpl.addPoint("throw_exception_log", System.currentTimeMillis(), SystemClock.elapsedRealtime(), new Callable() { // from class: com.tt.miniapp.report.timeline.MpTimeLineReporterImpl$receiver$2$1$onReceive$1
                    @Override // java.util.concurrent.Callable
                    public final JSONObject call() {
                        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                        extraBuilder.kv(MiPushCommandMessage.KEY_REASON, 2);
                        return extraBuilder.build();
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new SignatureRequester((BdpAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (StorageService) ((StabilityStorageHelper) aLambdaS842S0100000_11.l0).appContext.getService(StorageService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((StopLossWebViewJsBridge) aLambdaS842S0100000_11.l0).getPage().dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new TradeEvaluationRequest((BdpAppContext) aLambdaS842S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((IndustrySdkDao) aLambdaS842S0100000_11.l0).LJ("");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return BdpAppKVUtil.getInstance().getProcessSafeSp((Context) aLambdaS842S0100000_11.l0, "bdp_video_dark_watermark");
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((DarkWaterMarkRequester) aLambdaS842S0100000_11.l0).getCacheDataSp().edit();
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((NestWebView) aLambdaS842S0100000_11.l0).reportWebViewTimeline();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((Function1) aLambdaS842S0100000_11.l0).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        UIUtils.removeParentView(((MiniAppCardHost) aLambdaS842S0100000_11.l0).mView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppCardHost) aLambdaS842S0100000_11.l0).mView.setVisibility(4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppCardHost) aLambdaS842S0100000_11.l0).mView.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        CertificateUseCase certificateUseCase = (CertificateUseCase) aLambdaS842S0100000_11.l0;
        return new AntiAddictionUseCase(certificateUseCase.LIZ, certificateUseCase.LIZIZ, certificateUseCase.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optJSONObject("lynx_pages");
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optString("build_tag");
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optJSONObject("preview_plugin");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler) ((InteractionGameLaunchScheduler) aLambdaS842S0100000_11.l0).getMApp().getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((InteractionGameLaunchScheduler) aLambdaS842S0100000_11.l0).getMApp().getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((MiniAppPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optBoolean("independent"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((MiniAppPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optBoolean("shared_plugin"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Long.valueOf(((XPluginPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optLong("strategy_expiration_time"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optBoolean("usePrivacyCheck"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject = ((PathConfig) aLambdaS842S0100000_11.l0).LIZLLL.optJSONObject("builtinComponents");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return new BuiltinComponents(jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject = ((PathConfig) aLambdaS842S0100000_11.l0).getWindow().LIZIZ.optJSONObject("lynxComponent");
        if (jSONObjectOptJSONObject != null) {
            return JsonUtils.Companion.jsonObject2Map(jSONObjectOptJSONObject);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject = ((PathConfig) aLambdaS842S0100000_11.l0).getWindow().LIZIZ.optJSONObject("novel_lynx");
        if (jSONObjectOptJSONObject != null) {
            return JsonUtils.Companion.jsonObject2Map(jSONObjectOptJSONObject);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = (JSONObject) ((PathConfig) aLambdaS842S0100000_11.l0).LJIILIIL.getValue();
        if (jSONObject == null || !jSONObject.has("showEntranceLoading")) {
            return null;
        }
        return Boolean.valueOf(jSONObject.optBoolean("showEntranceLoading"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((SubPackageItem) aLambdaS842S0100000_11.l0).LIZ.optBoolean("independent"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        JSONObject jSONObject = ((TabBar) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("backgroundColor");
        } else {
            strOptString = null;
        }
        return Integer.valueOf(UIUtils.parseColor(UIUtils.rgbaToFullARGBStr(strOptString, "#ffffff"), "#ffffff"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        JSONObject jSONObject = ((TabBar) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("color");
        } else {
            strOptString = null;
        }
        return Integer.valueOf(UIUtils.parseColor(UIUtils.rgbaToFullARGBStr(strOptString, "#222222"), "#222222"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = ((TabBar) aLambdaS842S0100000_11.l0).LIZ;
        boolean zOptBoolean = false;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("custom", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        JSONObject jSONObject = ((TabBar) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("selectedColor");
        } else {
            strOptString = null;
        }
        return Integer.valueOf(UIUtils.parseColor(UIUtils.rgbaToFullARGBStr(strOptString, "#F85959"), "#F85959"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAppContext mAppContext = ((InnerInteractAppView) aLambdaS842S0100000_11.l0).getMAppContext();
        Intrinsics.checkNotNull(mAppContext);
        C489610J1w c489610J1w = new C489610J1w(mAppContext, (InnerInteractAppView) aLambdaS842S0100000_11.l0);
        final InnerInteractAppView innerInteractAppView = (InnerInteractAppView) aLambdaS842S0100000_11.l0;
        c489610J1w.LJ = new InterfaceC489640J1z() { // from class: X.0ItP
            @Override // X.InterfaceC489640J1z
            public final void LIZ() {
                InnerInteractAppView innerInteractAppView2 = innerInteractAppView;
                innerInteractAppView2.f = false;
                innerInteractAppView2.LIZIZ();
                innerInteractAppView.onResume();
            }

            @Override // X.InterfaceC489640J1z
            public final void LIZIZ() {
                ForeBackgroundService foreBackgroundService;
                InnerInteractAppView innerInteractAppView2 = innerInteractAppView;
                innerInteractAppView2.f = true;
                innerInteractAppView2.onPause();
                innerInteractAppView.LIZJ();
                BdpAppContext mAppContext2 = innerInteractAppView.getMAppContext();
                if (mAppContext2 != null && (foreBackgroundService = (ForeBackgroundService) mAppContext2.getService(ForeBackgroundService.class)) != null) {
                    foreBackgroundService.pauseBackgroundOverLimitTimeStrategy();
                }
            }
        };
        return c489610J1w;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("embedType")) {
            return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optString("embedType");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("hideAnchorButton")) {
            return Boolean.valueOf(((Window) aLambdaS842S0100000_11.l0).LIZIZ.optBoolean("hideAnchorButton"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("hideRecordMenuButton")) {
            return Boolean.valueOf(((Window) aLambdaS842S0100000_11.l0).LIZIZ.optBoolean("hideRecordMenuButton"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        InnerInteractAppView innerInteractAppView = (InnerInteractAppView) aLambdaS842S0100000_11.l0;
        InteractLoadingView interactLoadingView = innerInteractAppView.a;
        int i = innerInteractAppView.i;
        if (!interactLoadingView.p && interactLoadingView.h != null && !interactLoadingView.c) {
            ThreadUtil.runOnUIThread(new RunnableC485030ItO(interactLoadingView, i));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf(((PluginMetaInfo) aLambdaS842S0100000_11.l0).LIZ.optInt("type", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Long.valueOf(AppConfigParser.LIZIZ(((PluginMetaInfo) aLambdaS842S0100000_11.l0).getVersion()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((InteractLaunchSchedulerService) ((InteractGameContext) aLambdaS842S0100000_11.l0).getService(InteractLaunchSchedulerService.class)).preload();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAppContext appContext = ((MiniAppPlatformServiceImpl) aLambdaS842S0100000_11.l0).getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        new AwemeCloudRequester(appContext).LJI(AwemeCloudConstant$RefreshFromSource.OnCreate, new C1898960zPH());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((com.bytedance.bdp.app.miniapp.se.account.UserInfoManager) ((GetIdentityInfoApiHandler) aLambdaS842S0100000_11.l0).LIZ.getService(com.bytedance.bdp.app.miniapp.se.account.UserInfoManager.class)).getUserInfoRequester();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        AuthorizePrivateMessageApiHandler authorizePrivateMessageApiHandler = (AuthorizePrivateMessageApiHandler) aLambdaS842S0100000_11.l0;
        authorizePrivateMessageApiHandler.callbackData(ApiCallbackData.Builder.createFail(authorizePrivateMessageApiHandler.getApiName(), "awemeId not support", 21107, 8, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAppContext context = ((LiveMountApiHandler) aLambdaS842S0100000_11.l0).LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new C479080Ijn(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Activity currentActivity = ((LiveMountApiHandler) aLambdaS842S0100000_11.l0).LIZ.getCurrentActivity();
        final LiveMountApiHandler liveMountApiHandler = (LiveMountApiHandler) aLambdaS842S0100000_11.l0;
        return new C1807180x1F(currentActivity, new InterfaceC1807230x1K() { // from class: X.0Iyq
            @Override // X.InterfaceC1807230x1K
            public final void onHide() {
            }

            @Override // X.InterfaceC1807230x1K
            public final void onShow() {
            }

            @Override // X.InterfaceC1807230x1K
            public final void onCancel() {
                liveMountApiHandler.callbackCancel();
                Flow flow = liveMountApiHandler.LJ;
                if (flow != null) {
                    flow.cancel();
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler = (CheckFollowAwemeStateApiHandler) aLambdaS842S0100000_11.l0;
        checkFollowAwemeStateApiHandler.callbackData(ApiCallbackData.Builder.createFail(checkFollowAwemeStateApiHandler.getApiName(), "awemeId not support", 21104, 4, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        FollowAwemeUserApiHandler followAwemeUserApiHandler = (FollowAwemeUserApiHandler) aLambdaS842S0100000_11.l0;
        followAwemeUserApiHandler.callbackData(ApiCallbackData.Builder.createFail(followAwemeUserApiHandler.getApiName(), "awemeId not support", 21104, 5, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        OpenAwemeUserProfileApiHandler openAwemeUserProfileApiHandler = (OpenAwemeUserProfileApiHandler) aLambdaS842S0100000_11.l0;
        openAwemeUserProfileApiHandler.callbackData(ApiCallbackData.Builder.createFail(openAwemeUserProfileApiHandler.getApiName(), "awemeId not support", 21103, 4, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Object value = ((SensitiveServiceImpl) aLambdaS842S0100000_11.l0).a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-application>(...)");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Context) value), "bdp/security");
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject dynamicResourcesAllocation = ((MetaInfo) aLambdaS842S0100000_11.l0).getDynamicResourcesAllocation();
        boolean z = false;
        if (dynamicResourcesAllocation != null && dynamicResourcesAllocation.optInt("is_used_industry_sdk", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String string;
        JSONArray jSONArrayOptJSONArray = ((TrustExtra) aLambdaS842S0100000_11.l0).LIZ.optJSONArray("intercept_task_id");
        if (jSONArrayOptJSONArray == null || (string = jSONArrayOptJSONArray.toString()) == null) {
            return null;
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        SchemaInfo schemeInfo = ((AppInfo) aLambdaS842S0100000_11.l0).getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.getCustomField(MiPushMessage.KEY_EXTRA);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (UserPrivacyAgreementService) ((C495340JNx) aLambdaS842S0100000_11.l0).getContext().getService(UserPrivacyAgreementService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (HostInfoService) ((C495330JNw) aLambdaS842S0100000_11.l0).getContext().getService(HostInfoService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (SandboxAppService) ((C495330JNw) aLambdaS842S0100000_11.l0).getContext().getService(SandboxAppService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf(BaseMetaRequester.Companion.getMetaHostType(((BaseMetaRequester) aLambdaS842S0100000_11.l0).context));
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpPool.runOnMain(new ALambdaS536S0200000_11((MicroApkConfirmDialog) aLambdaS842S0100000_11.l0, ((MicroApkConfirmDialog) aLambdaS842S0100000_11.l0).getAboutInfo(), 34));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpPool.runOnMain(new ALambdaS536S0200000_11((MicroApkConfirmDialog2) aLambdaS842S0100000_11.l0, ((MicroApkConfirmDialog2) aLambdaS842S0100000_11.l0).getAboutInfo(), 35));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpPool.runOnMain(new ALambdaS536S0200000_11((ShortCutConfirmDialog) aLambdaS842S0100000_11.l0, ((ShortCutConfirmDialog) aLambdaS842S0100000_11.l0).getAboutInfo(), 36));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0JCb] */
    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Context mContext = ((BdpAppSettings) aLambdaS842S0100000_11.l0).mContext;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        final BdpAppSettings bdpAppSettings = (BdpAppSettings) aLambdaS842S0100000_11.l0;
        return new BdpAppSettingsUpdater(mContext, bdpAppSettings.mBdpId, bdpAppSettings.mBdpSettingsDao, new InterfaceC492270JCc() { // from class: X.0JCb
            @Override // X.InterfaceC492270JCc
            public final void LIZ(SettingsModel updatedModel) {
                Intrinsics.checkNotNullParameter(updatedModel, "updatedModel");
                SettingsModel settingsModelLoadSettingsModel = bdpAppSettings.loadSettingsModel();
                bdpAppSettings.mCacheSettingsModel = updatedModel;
                IAppSettingsHandler iAppSettingsHandler = bdpAppSettings.mAppHandler;
                if (iAppSettingsHandler != null) {
                    iAppSettingsHandler.onUpdateSettings(settingsModelLoadSettingsModel.getSettings(), updatedModel.getSettings(), updatedModel.getReqFrom(), updatedModel.getSettingsTime());
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(Intrinsics.areEqual("appLaunch", ((AnnieRenderViewLifeCycle) aLambdaS842S0100000_11.l0).c.routeType.name));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpSettingsDao bdpSettingsDao = (BdpSettingsDao) aLambdaS842S0100000_11.l0;
        return bdpSettingsDao.createSettingFile(bdpSettingsDao.getContext(), ((BdpSettingsDao) aLambdaS842S0100000_11.l0).getMBdpAppId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        C492300JCf c492300JCf = LockObject.Companion;
        File mFile = ((BdpSettingsDao) aLambdaS842S0100000_11.l0).getMFile();
        c492300JCf.getClass();
        return C492300JCf.LIZ(mFile);
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final ToastManager toastManager = (ToastManager) aLambdaS842S0100000_11.l0;
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.0Iab
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 10000) {
                        toastManager.handleTimeoutLocked(msg.arg1);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ToastManager$handler$2_invoke");
        return (HandlerC473380Iab) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((BdpLocalSettingsService) BdpManager.getInst().getService(BdpLocalSettingsService.class)).getExperimentKey(((BdpLocalAB) aLambdaS842S0100000_11.l0).name()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Long.valueOf(SchemaInfo.Companion.toSafeLong(((SchemaInfo) aLambdaS842S0100000_11.l0).getCustomField("bdp_miniapp_version")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return SchemaInfo.LaunchMode.Companion.from(((SchemaInfo) aLambdaS842S0100000_11.l0).getCustomField("launch_mode"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String startPageQueryEncodedString = ((SchemaInfo) aLambdaS842S0100000_11.l0).getStartPageQueryEncodedString();
        if (startPageQueryEncodedString != null) {
            return SchemaInfo.Companion.toParamMap(startPageQueryEncodedString);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        SchemaInfo.VersionType versionTypeFrom = SchemaInfo.VersionType.Companion.from(((SchemaInfo) aLambdaS842S0100000_11.l0).getCustomField("version_type"));
        if (versionTypeFrom == null) {
            return SchemaInfo.VersionType.current;
        }
        return versionTypeFrom;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("DBMigrationHandlerThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), (AbsDBMigration) aLambdaS842S0100000_11.l0);
        QmiHandler.setName2(transmitHandler, "AbsDBMigration$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("FeedLynxHandlerThreadVM");
        FeedLynxHandlerThreadVM feedLynxHandlerThreadVM = (FeedLynxHandlerThreadVM) aLambdaS842S0100000_11.l0;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        feedLynxHandlerThreadVM.a = true;
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "FeedLynxHandlerThreadVM$handlerThread$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("FeedLynxHandlerThreadVM");
        LynxHandlerThread lynxHandlerThread = (LynxHandlerThread) aLambdaS842S0100000_11.l0;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        lynxHandlerThread.LIZ = true;
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "LynxHandlerThread$handlerThread$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (SuffixMetaServiceInterface) ((BlockPageManager) aLambdaS842S0100000_11.l0).getAppContext().getService(SuffixMetaServiceInterface.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpPool.runOnMain(new ALambdaS842S0100000_11((UnityGameActivity) aLambdaS842S0100000_11.l0, 290));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager loadStateManager = (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((UnityGameActivity) aLambdaS842S0100000_11.l0).getAppContext().getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class);
        if (loadStateManager != null) {
            loadStateManager.resetRenderType();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        UnityGameActivity unityGameActivity = (UnityGameActivity) aLambdaS842S0100000_11.l0;
        C0J2A c0j2a = unityGameActivity.localGamePlusAbility;
        Intrinsics.checkNotNull(c0j2a);
        unityGameActivity.iGameAbility = c0j2a;
        BdpPool.postMain(100L, new ALambdaS842S0100000_11((UnityGameActivity) aLambdaS842S0100000_11.l0, 292));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager loadStateManager = (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((UnityGameActivity) aLambdaS842S0100000_11.l0).getAppContext().getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class);
        if (loadStateManager != null) {
            loadStateManager.resetRenderType();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpPool.runOnMain(new ALambdaS842S0100000_11((UnityGameActivityProxyHelper) aLambdaS842S0100000_11.l0, 298));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MoreGameManager) ((InteractionGameActivityProxy) aLambdaS842S0100000_11.l0).getMiniAppContext().getService(MoreGameManager.class)).initOnGameRendered();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager loadStateManager = (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((UnityGameActivityProxyHelper) aLambdaS842S0100000_11.l0).getAppContext().getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class);
        if (loadStateManager != null) {
            loadStateManager.resetRenderType();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        UnityGameActivityProxyHelper unityGameActivityProxyHelper = (UnityGameActivityProxyHelper) aLambdaS842S0100000_11.l0;
        C0J2A c0j2a = unityGameActivityProxyHelper.localGamePlusAbility;
        Intrinsics.checkNotNull(c0j2a);
        unityGameActivityProxyHelper.iGameAbility = c0j2a;
        BdpPool.postMain(100L, new ALambdaS842S0100000_11((UnityGameActivityProxyHelper) aLambdaS842S0100000_11.l0, 300));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager loadStateManager = (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((UnityGameActivityProxyHelper) aLambdaS842S0100000_11.l0).getAppContext().getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class);
        if (loadStateManager != null) {
            loadStateManager.resetRenderType();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAppStrategyService bdpAppStrategyService = (BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class);
        Context applicationContext = ((Application) aLambdaS842S0100000_11.l0).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
        bdpAppStrategyService.init(applicationContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return MiniGameEventDispatcherManager.INSTANCE.createMiniAppEventDispatcher(((MiniAppInstance) aLambdaS842S0100000_11.l0).getSchemeInfo().getAppId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BdpAppHistoryService) BdpManager.getInst().getService(BdpAppHistoryService.class)).addToRecentApps((AppInfo) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        GLiveLottieUtil gLiveLottieUtil = GLiveLottieUtil.INSTANCE;
        gLiveLottieUtil.loadGuideAnim((GameLiveServiceImpl) aLambdaS842S0100000_11.l0);
        gLiveLottieUtil.loadIconAnim((GameLiveServiceImpl) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        GLiveAudienceDialog gLiveAudienceDialog;
        WeakReference<GLiveAudienceDialog> mAudienceDialogRef$minigame_ext_live_stream_release = ((GLiveUIHelper) aLambdaS842S0100000_11.l0).getMAudienceDialogRef$minigame_ext_live_stream_release();
        if (mAudienceDialogRef$minigame_ext_live_stream_release != null && (gLiveAudienceDialog = mAudienceDialogRef$minigame_ext_live_stream_release.get()) != null) {
            gLiveAudienceDialog.updateDataList();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GLiveUIContainer) aLambdaS842S0100000_11.l0).getMUIPanel$minigame_ext_live_stream_release().updateInteractMessage();
        ((GLiveUIContainer) aLambdaS842S0100000_11.l0).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (HostInfoService) ((LoginStatusPreHandler) aLambdaS842S0100000_11.l0).getContext().getService(HostInfoService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (SandboxAppService) ((LoginStatusPreHandler) aLambdaS842S0100000_11.l0).getContext().getService(SandboxAppService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((CpApiService) ((BaseBridgeShareRuntimeProvider) aLambdaS842S0100000_11.l0).getAppContext().getService(CpApiService.class)).getApiRuntime();
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        float fDip2px = DensityUtil.dip2px(HostAppInfoUtil.getHostApplication(), 8.0f);
        ((AbsBdpTitleBar) aLambdaS842S0100000_11.l0).setTitleBarRadius(fDip2px, fDip2px, 0.0f, 0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpPool.runOnMain(new ALambdaS842S0100000_11((InterfaceC485590IuI) aLambdaS842S0100000_11.l0, 342));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((UnityMixService) aLambdaS842S0100000_11.l0).getAppContext().getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class)).resetRenderType();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return SettingsDAO.getListString(((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext(), Settings.BDP_FILE_SYSTEM_CONFIG, Settings.BdpFileSystemConfig.USER_DIR_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UnisusSettings) aLambdaS842S0100000_11.l0).loadNativeModel(new UnisusSettings$loadModel$$inlined$also$lambda$1$1((UnisusSettings) aLambdaS842S0100000_11.l0));
        ((UnisusSettings) aLambdaS842S0100000_11.l0).updateScheduled.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAppContext appContext = ((InteractPlatformServiceImpl) aLambdaS842S0100000_11.l0).getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        new com.minigame.merge.interactgame.cloud.AwemeCloudRequester(appContext).LIZLLL(com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshFromSource.OnCreate, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext();
        return C485420Iu1.LIZLLL(GameSettings.BDP_FILE_SYSTEM_CONFIG, GameSettings.BdpFileSystemConfig.GAME_USER_DIR_LIMIT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext();
        return C485420Iu1.LJFF(GameSettings.BDP_FILE_SYSTEM_CONFIG, GameSettings.BdpFileSystemConfig.WHITE_APP_LIST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext();
        return Integer.valueOf(C485420Iu1.LIZIZ(-1, GameSettings.BDP_FILE_SYSTEM_CONFIG, GameSettings.BdpFileSystemConfig.GLOBAL_GAME_USER_DIR_LIMIT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext();
        return Boolean.valueOf(C485420Iu1.LIZ(false, GameSettings.BDP_FILE_SYSTEM_CONFIG, GameSettings.BdpFileSystemConfig.MIX_USER_NEW_LIMIT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext();
        boolean z = false;
        if (C485420Iu1.LIZIZ(0, GameSettings.BDP_FILE_SYSTEM_CONFIG, GameSettings.BdpFileSystemConfig.USE_NEW_MAX_SIZE_SWITCH) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((IMglFoldScreenService) BdpManager.getInst().getService(IMglFoldScreenService.class)).getFoldScreenLayout(((TmgDeviceInfoServiceImpl) aLambdaS842S0100000_11.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (C0JTV.LIZIZ() || ((MglJsRuntimeDebugger) aLambdaS842S0100000_11.l0).LJ.getMIsRemoteDebug()) {
            ((MglJsRuntimeDebugger) aLambdaS842S0100000_11.l0).connect();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((MiniGameRemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().isInteractGame());
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_back_unread_msg_status_");
        sb.append(((FeedBackRedDotTipsHelper) aLambdaS842S0100000_11.l0).getUserId());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String startPagePath;
        SchemaInfo schemeInfo = ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            startPagePath = schemeInfo.getStartPagePath();
        } else {
            startPagePath = null;
        }
        return PluginFileManager.getPluginName(startPagePath);
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniGameViewService) ((FeedDirectPlayCardService) aLambdaS842S0100000_11.l0).getAppContext().getService(MiniGameViewService.class)).getMiniGameActivityProxy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniGameViewService) ((FeedMiniGameEngineService) aLambdaS842S0100000_11.l0).getAppContext().getService(MiniGameViewService.class)).getMiniGameActivityProxy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (JsRuntimeService) ((FeedMiniGameEngineService) aLambdaS842S0100000_11.l0).getAppContext().getService(JsRuntimeService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(RemoteDebugManager.class);
        if (remoteDebugManager instanceof MiniAppRemoteDebugManager) {
            MiniAppRemoteDebugManager miniAppRemoteDebugManager = (MiniAppRemoteDebugManager) remoteDebugManager;
            if (miniAppRemoteDebugManager.isTestServerTask()) {
                miniAppRemoteDebugManager.continueToReplayCommands();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new C0J5K(((MiniGameView) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniGameActivityProxyHelper miniGameActivityProxyHelper = ((MiniGameViewService.BdpAppViewImpl) aLambdaS842S0100000_11.l0).a;
        if (miniGameActivityProxyHelper != null) {
            miniGameActivityProxyHelper.onPause();
        }
        MiniGameActivityProxyHelper miniGameActivityProxyHelper2 = ((MiniGameViewService.BdpAppViewImpl) aLambdaS842S0100000_11.l0).a;
        if (miniGameActivityProxyHelper2 != null) {
            miniGameActivityProxyHelper2.onStop();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpPool.executeQuickly(new ALambdaS842S0100000_11((AppLaunchScheduler) aLambdaS842S0100000_11.l0, 40));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        int iOptInt;
        JSONObject gameLiveOptConfig = ((GameLiveServiceV2Impl) aLambdaS842S0100000_11.l0).getGameLiveOptConfig();
        if (gameLiveOptConfig != null) {
            iOptInt = gameLiveOptConfig.optInt("game_live_strategy");
        } else {
            iOptInt = 0;
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject gameLiveOptConfig = ((GameLiveServiceV2Impl) aLambdaS842S0100000_11.l0).getGameLiveOptConfig();
        boolean z = false;
        if (gameLiveOptConfig != null && gameLiveOptConfig.optBoolean("enable_game_live_opt")) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MetaInfo metaInfo = ((MiniGameLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.e.getMetaInfo();
        if (metaInfo != null) {
            MiniAppSettingsHelper.updateSettingsWithMeta(metaInfo.getOriginData().optInt("need_update_setting", 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((FeedDirectPlayCardService) ((BdpAppContext) aLambdaS842S0100000_11.l0).getService(FeedDirectPlayCardService.class)).getFeedGameEngineService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniGameLiveCastService) aLambdaS842S0100000_11.l0).createCastWidget();
        CastFloatMessageDialog castFloatMessageDialog = ((MiniGameLiveCastService) aLambdaS842S0100000_11.l0).castDialog;
        if (castFloatMessageDialog != null) {
            castFloatMessageDialog.unfold();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((JsRuntimeService) ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(JsRuntimeService.class)).loadJsRuntime().start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppStatusService) ((BdpAppContext) aLambdaS842S0100000_11.l0).getService(MiniAppStatusService.class)).getForeBackgroundManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return SettingsDAO.getJSONObject(((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext(), Settings.BDP_CP_REQUEST_CONFIG, Settings.BdpTtRequestConfig.MP_IDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Object value = ((C0JT5) aLambdaS842S0100000_11.l0).LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-uri>(...)");
        return ((Uri) value).getHost();
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Object value = ((C0JT5) aLambdaS842S0100000_11.l0).LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-uri>(...)");
        return ((Uri) value).getPath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Long.valueOf(C485420Iu1.LJI(1000L, GameSettings.BDP_PRELOAD_CONFIG, GameSettings.BdpPreloadConfig.PRELOAD_FIRST_TASK_DELAY));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return C485420Iu1.LJFF(GameSettings.BDP_PRELOAD_CONFIG, GameSettings.BdpPreloadConfig.PRELOAD_COMMANDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Long.valueOf(C485420Iu1.LJI(20L, GameSettings.BDP_PRELOAD_CONFIG, GameSettings.BdpPreloadConfig.PRELOAD_TASK_INTERVAL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((SuffixMetaServiceInterface) ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(SuffixMetaServiceInterface.class)).requestSuffixMeta();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        AwemeService awemeService = (AwemeService) ((MoreMenuHelperService) aLambdaS842S0100000_11.l0).getAppContext().getService(AwemeService.class);
        final MoreMenuHelperService moreMenuHelperService = (MoreMenuHelperService) aLambdaS842S0100000_11.l0;
        awemeService.getFollowAwemeModel(new AwemeCallback() { // from class: X.0JLL
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
            public final void onFailure(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
            public final void onSuccess(FollowAwemeModel awemeModel) {
                Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
                moreMenuHelperService.setMModel(awemeModel);
                if (moreMenuHelperService.checkAwemeModelUnavailable(awemeModel)) {
                    return;
                }
                BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                String uid = awemeModel.getUid();
                String secUid = awemeModel.getSecUid();
                final MoreMenuHelperService moreMenuHelperService2 = moreMenuHelperService;
                bdpAwemeService.getAwemeOfficialAccountInfo(uid, secUid, new BdpAwemeService.GetAwemeOfficialAccountInfoListener() { // from class: X.0JLP
                    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.GetAwemeOfficialAccountInfoListener
                    public final void onResponse(BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo) {
                        moreMenuHelperService2.setMInfo(awemeOfficialAccountInfo);
                    }
                });
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (MoreMenuHelperService) ((AbsMoreMenuDialog) aLambdaS842S0100000_11.l0).getMAppContext().getService(MoreMenuHelperService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((AbsMoreMenuDialog) aLambdaS842S0100000_11.l0).getMHelper().showGameCommunity(((AbsMoreMenuDialog) aLambdaS842S0100000_11.l0).getMAppContext()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((AbsMoreMenuDialog) aLambdaS842S0100000_11.l0).getMHelper().showOwnGame(((AbsMoreMenuDialog) aLambdaS842S0100000_11.l0).getMAppContext()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        RelativeLayout awemeInfoView = ((AbsMoreMenuDialog) aLambdaS842S0100000_11.l0).getAwemeInfoView();
        if (awemeInfoView != null) {
            awemeInfoView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MoreMenuV1Dialog moreMenuV1Dialog = (MoreMenuV1Dialog) aLambdaS842S0100000_11.l0;
        C491230J8c c491230J8c = moreMenuV1Dialog.mMenuPagerAdapter;
        if (c491230J8c != null) {
            List<BdpMenuItem<?>> viewItems = moreMenuV1Dialog.getViewItems();
            c491230J8c.d = viewItems;
            viewItems.size();
            c491230J8c.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        C491240J8d c491240J8d = ((MoreMenuV2Dialog) aLambdaS842S0100000_11.l0).contactShareLayout;
        if (c491240J8d != null) {
            c491240J8d.LJ(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppViewService) ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(MiniAppViewService.class)).getViewWindowRoot();
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) aLambdaS842S0100000_11.l0, "非调试模式，请扫码下载 debug.flag", 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UserRecordContextService) aLambdaS842S0100000_11.l0).LIZ(false);
        ((UserRecordContextService) aLambdaS842S0100000_11.l0).updateRecentlyUsedRecordTaskId = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), (C20166713ok) aLambdaS842S0100000_11.l0);
        QmiHandler.setName2(transmitHandler, "TabDotCheckManager$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), (DelayRequestBubbleHandler) aLambdaS842S0100000_11.l0);
        QmiHandler.setName2(transmitHandler, "DelayRequestBubbleHandler$mainHandler$2_invoke");
        return transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$48(kotlin.jvm.internal.ALambdaS842S0100000_11 r1) {
        /*
            java.lang.Object r0 = r1.l0
            com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck r0 = (com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck) r0
            kotlin.Lazy r0 = r0.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.bdp.appbase.strategy.StrategyManager$Strategy r0 = (com.bytedance.bdp.appbase.strategy.StrategyManager.Strategy) r0
            if (r0 == 0) goto L1a
            boolean r1 = r0.getEnable()
            r0 = 1
            if (r1 != r0) goto L1a
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1a:
            r0 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$48(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).liveMiniAppChooseDialog((HashMap) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.i("BdpDocumentServiceImpl", "plugin load fail");
        ((Function1) aLambdaS842S0100000_11.l0).invoke("plugin load fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider) C485620IuL.LJFF(com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider.class)).liveMiniAppChooseDialog((HashMap) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.e("BatmanManagerDefaultImpl", "timeOutSec back sc game");
        ((BatmanManagerDefaultImpl) aLambdaS842S0100000_11.l0).LJIILLIIL("cloud_play_time_out");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        try {
            return new JSONObject(((CloudGameInfo) aLambdaS842S0100000_11.l0).LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.xg.pl.api.CloudGameInfo$extJSONObject$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((CloudGameInfo) aLambdaS842S0100000_11.l0).LIZIZ().optString("controller_image", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf(((CloudGameInfo) aLambdaS842S0100000_11.l0).LIZIZ().optInt("least_app_version", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(((HandlerThread) ((MultiResourcesSelector) aLambdaS842S0100000_11.l0).LJ.getValue()).getLooper());
        QmiHandler.setName2(transmitHandler, "MultiResourcesSelector$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameStickerProvider-");
        sb.append(((GameStickerTask) aLambdaS842S0100000_11.l0).a);
        return new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return SettingsDAO.getListString(((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext(), Settings.BDP_FILE_SYSTEM_CONFIG, Settings.BdpFileSystemConfig.USER_DIR_CONFIG);
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.i("MiniAppCloudClear", "cloudCleanAppAndObserver notify!");
        MiniAppCloudClear.cloudCleanAppTask((Context) aLambdaS842S0100000_11.l0).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppViewService) ((BdpAppContext) aLambdaS842S0100000_11.l0).getService(MiniAppViewService.class)).getViewWindowRoot();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean enable;
        StrategyManager.Strategy strategy = (StrategyManager.Strategy) ((SecurityPornCheck) aLambdaS842S0100000_11.l0).LIZIZ.getValue();
        if (strategy != null) {
            enable = strategy.getEnable();
        } else {
            enable = false;
        }
        return Boolean.valueOf(enable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        long j;
        SafeBundle safeBundle = ((LaunchData) aLambdaS842S0100000_11.l0).bundleData;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (safeBundle) {
            j = safeBundle.a.getLong("entrance_click_timestamp", jUptimeMillis);
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((LaunchData) aLambdaS842S0100000_11.l0).bundleData.getBoolean("mp_open_activity_launch_from_history", Boolean.FALSE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((LaunchData) aLambdaS842S0100000_11.l0).bundleData.getBoolean("cloud_clean_pkg", Boolean.FALSE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((LaunchData) aLambdaS842S0100000_11.l0).bundleData.getBoolean("launch_from_feed_direct_play", Boolean.FALSE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((LaunchData) aLambdaS842S0100000_11.l0).bundleData.getBoolean("mp_open_activity_move_to_front", Boolean.FALSE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean enable;
        StrategyManager.Strategy strategy = (StrategyManager.Strategy) ((SecurityPornCheck) aLambdaS842S0100000_11.l0).LIZ.getValue();
        if (strategy != null) {
            enable = strategy.getEnable();
        } else {
            enable = false;
        }
        return Boolean.valueOf(enable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((LaunchData) aLambdaS842S0100000_11.l0).bundleData.getBoolean("relaunch_with_activity", Boolean.FALSE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        long j;
        SafeBundle safeBundle = ((LaunchData) aLambdaS842S0100000_11.l0).bundleData;
        synchronized (safeBundle) {
            j = safeBundle.a.getLong("bdp_start_activity_uptime");
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        long j;
        SafeBundle safeBundle = ((LaunchData) aLambdaS842S0100000_11.l0).bundleData;
        synchronized (safeBundle) {
            j = safeBundle.a.getLong("bdp_start_activity_timestamp");
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        long j;
        SafeBundle safeBundle = ((LaunchData) aLambdaS842S0100000_11.l0).bundleData;
        synchronized (safeBundle) {
            j = safeBundle.a.getLong("bdp_open_start_timestamp");
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        long j;
        SafeBundle safeBundle = ((LaunchData) aLambdaS842S0100000_11.l0).bundleData;
        synchronized (safeBundle) {
            j = safeBundle.a.getLong("bdp_open_start_uptime");
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_hdt_debug_info", ((MiniAppRemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext(), null, null);
        builder.kv("type", "start");
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((MpTimeLineReporterService) ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getService(MpTimeLineReporterService.class)).isJSCEnableProfile(2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((MpTimeLineReporterService) ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getService(MpTimeLineReporterService.class)).isJSCEnableProfile(1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        TransmitHandler transmitHandler = new TransmitHandler(((RemoteDebugManager) aLambdaS842S0100000_11.l0).getMHt().getLooper());
        QmiHandler.setName2(transmitHandler, "RemoteDebugManager$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(!StringsKt__StringsKt.contains$default((CharSequence) ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getRemoteDebugUrl(), (CharSequence) "ma-ws.zijieapi.com", false, 2, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(((RemoteDebugSocket) aLambdaS842S0100000_11.l0).mAppContext.getApplicationContext(), ResUtils.getString(R.string.__res_0x7f115a7c), 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return SettingsDAO.getJSONObject(((MiniAppContext) aLambdaS842S0100000_11.l0).getApplicationContext(), Settings.BDP_KERNEL_SWITCHER_CONFIG).optString("hint_other", "页面显示出错？点此重试");
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return SettingsDAO.getJSONObject(((MiniAppContext) aLambdaS842S0100000_11.l0).getApplicationContext(), Settings.BDP_KERNEL_SWITCHER_CONFIG).optString("hint_video", "页面显示出错？点此重试");
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        WebKernelSwitcherComponent webKernelSwitcherComponent = (WebKernelSwitcherComponent) aLambdaS842S0100000_11.l0;
        if (webKernelSwitcherComponent.isForeground) {
            Runnable runnable = webKernelSwitcherComponent.pendingRunnable;
            if (runnable != null) {
                runnable.run();
            }
            ((WebKernelSwitcherComponent) aLambdaS842S0100000_11.l0).pendingRunnable = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = ((LineUpConfigModel) aLambdaS842S0100000_11.l0).config;
        if (jSONObject != null) {
            return jSONObject.optJSONObject("queue");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject configDetail = ((LineUpConfigModel) aLambdaS842S0100000_11.l0).getConfigDetail();
        boolean zOptBoolean = false;
        if (configDetail != null) {
            zOptBoolean = configDetail.optBoolean("finallySwitch", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject configDetail = ((LineUpConfigModel) aLambdaS842S0100000_11.l0).getConfigDetail();
        int iOptInt = 0;
        if (configDetail != null) {
            iOptInt = configDetail.optInt("reportRatio", 0);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject configDetail = ((LineUpConfigModel) aLambdaS842S0100000_11.l0).getConfigDetail();
        boolean zOptBoolean = false;
        if (configDetail != null) {
            zOptBoolean = configDetail.optBoolean("showGlobally", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$583(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        T t2 = ((Ref.ObjectRef) aLambdaS842S0100000_11.l0).element;
        if (t2 instanceof NestWebView) {
            ((NestWebView) t2).setDetectingBlankScreen(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(!((com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService) ((AppbrandHomePageViewWindow) aLambdaS842S0100000_11.l0).getMApp().getService(com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle());
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf((int) UIUtils.dip2Px(((AppbrandHomePageViewWindow) aLambdaS842S0100000_11.l0).getContext(), 50.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((com.bytedance.bdp.appbase.service.protocol.permission.PermissionService) ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getAppContext().getService(com.bytedance.bdp.appbase.service.protocol.permission.PermissionService.class)).hasWhiteListApiPermission("hideNavigationConfig"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((BdpTitleBarService) ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getAppContext().getService(BdpTitleBarService.class)).getHasNavigationBarItemVisibilityConfig());
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ImageView tabImageView;
        AppbrandTabController appbrandTabController = (AppbrandTabController) aLambdaS842S0100000_11.l0;
        if (appbrandTabController.mTabSelected && (tabImageView = appbrandTabController.mTabView.getTabImageView()) != null) {
            tabImageView.setImageBitmap(((AppbrandTabController) aLambdaS842S0100000_11.l0).mSelectDrawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws Resources.NotFoundException {
        AppbrandViewWindowRoot mRoot = ((AppbrandViewWindowBase) aLambdaS842S0100000_11.l0).getMRoot();
        if (mRoot != null) {
            ViewWindowRoot.closeViewWindowWithAnim$default(mRoot, (AppbrandViewWindowBase) aLambdaS842S0100000_11.l0, com.tt.miniapphost.util.UIUtils.getSlideOutAnimation(), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ObjectAnimator.ofFloat(((MiniAppView) aLambdaS842S0100000_11.l0).getMLoadingView(), "alpha", 0.2f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (LaunchTaskOptService) ((MiniAppViewHelper) aLambdaS842S0100000_11.l0).getMAppContext().getService(LaunchTaskOptService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppCloudSync.INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = MiniAppCloudSync.LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            unisusCloudSyncServiceLIZLLL.monitorMpIdIfNeed(((SchemaInfo) aLambdaS842S0100000_11.l0).getAppId(), "open");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppContext mAppContext = ((MiniAppViewHelper) aLambdaS842S0100000_11.l0).getMAppContext();
        MiniAppViewHelper miniAppViewHelper = (MiniAppViewHelper) aLambdaS842S0100000_11.l0;
        InnerEventHelper.mpLaunch(mAppContext, miniAppViewHelper.mLaunchDuration, miniAppViewHelper.getPreloadProcessBootDuration());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new CustomContentDialog.ContentAdapter(((CustomContentDialog) aLambdaS842S0100000_11.l0).getContext(), new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((CustomContentDialog) aLambdaS842S0100000_11.l0).getContext()), R.layout.__res_0x7f0d24cd, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Float.valueOf(com.bytedance.common.utility.UIUtils.dip2Px(((CustomContentDialog) aLambdaS842S0100000_11.l0).getContext(), 12.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf((int) com.bytedance.common.utility.UIUtils.dip2Px(((CustomContentDialog) aLambdaS842S0100000_11.l0).getContext(), 24.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Long.valueOf((long) com.bytedance.common.utility.UIUtils.dip2Px(((CustomContentDialog) aLambdaS842S0100000_11.l0).getContext(), 8.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((CustomContentDialog) aLambdaS842S0100000_11.l0).getContentRootView(), R.id.si3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((CustomContentDialog) aLambdaS842S0100000_11.l0).getContentRootView(), R.id.content_container);
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((AuthorizationService) ((AuthorizeConfig) aLambdaS842S0100000_11.l0).bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject configJson = AuthorizeConfig.Companion.getConfigJson();
        if (configJson != null && (jSONArrayOptJSONArray = configJson.optJSONArray("bind_account_setting")) != null) {
            return ((AuthorizeConfig) aLambdaS842S0100000_11.l0).toSettingList(jSONArrayOptJSONArray);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray microApkSettingJson = ((AuthorizeConfig) aLambdaS842S0100000_11.l0).getMicroApkSettingJson();
        if (microApkSettingJson != null) {
            return ((AuthorizeConfig) aLambdaS842S0100000_11.l0).toSettingList(microApkSettingJson);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAppContext bdpAppContext = ((PermissionSettingActivity) aLambdaS842S0100000_11.l0).appContext;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            bdpAppContext = null;
        }
        return ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAppContext bdpAppContext = ((PermissionSettingActivity) aLambdaS842S0100000_11.l0).appContext;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            bdpAppContext = null;
        }
        return new PermissionRequester(bdpAppContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        PreferenceService preferenceService;
        BdpAppContext bdpAppContext = ((PermissionSettingActivity) aLambdaS842S0100000_11.l0).mAppContext;
        if (bdpAppContext != null && (preferenceService = (PreferenceService) bdpAppContext.getService(PreferenceService.class)) != null) {
            return preferenceService.getPermissionSp();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BaseSubPermissionSettingActivity) aLambdaS842S0100000_11.l0).initMainSwitch();
        ((BaseSubPermissionSettingActivity) aLambdaS842S0100000_11.l0).initPermission();
        ((BaseSubPermissionSettingActivity) aLambdaS842S0100000_11.l0).updatePermissionView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        PreferenceService preferenceService;
        BdpAppContext bdpAppContext = ((BaseSubPermissionSettingActivity) aLambdaS842S0100000_11.l0).mAppContext;
        if (bdpAppContext != null && (preferenceService = (PreferenceService) bdpAppContext.getService(PreferenceService.class)) != null) {
            return preferenceService.getPermissionSp();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppLaunchInfoPool.getOrReleaseForIdle((LaunchInfo[]) aLambdaS842S0100000_11.l0);
        MiniAppLaunchInfoPool.checkActiveAppCountLimit((LaunchInfo[]) aLambdaS842S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAppSettings bdpAppSettings = BdpAppSettings.Companion.get(((MiniAppSettings) aLambdaS842S0100000_11.l0).context, "com.bytedance.bdp.app.miniapp");
        bdpAppSettings.setAppSettingsHandler((MiniAppSettings) aLambdaS842S0100000_11.l0);
        return bdpAppSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean zOptBoolean;
        JSONObject signConfig = ((SignatureContextService) aLambdaS842S0100000_11.l0).getSignConfig();
        if (signConfig != null) {
            zOptBoolean = signConfig.optBoolean("enable");
        } else {
            zOptBoolean = true;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        int iOptInt;
        JSONObject signConfig = ((SignatureContextService) aLambdaS842S0100000_11.l0).getSignConfig();
        if (signConfig != null) {
            iOptInt = signConfig.optInt("max_query_length");
        } else {
            iOptInt = 1024;
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        long jOptLong;
        JSONObject signConfig = ((SignatureContextService) aLambdaS842S0100000_11.l0).getSignConfig();
        if (signConfig != null) {
            jOptLong = signConfig.optLong("wait_time");
        } else {
            jOptLong = 0;
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ContactShareLayout contactShareLayout = ((BdpMenuDialogV2) aLambdaS842S0100000_11.l0).mContactShareLayout;
        if (contactShareLayout != null) {
            contactShareLayout.updateData(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Event.Builder builder = Event.builder("mp_life_customer_service_btn_click", (BdpAppContext) aLambdaS842S0100000_11.l0, null, null);
        builder.kv("result_type", "success");
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Event.builder("mp_life_customer_service_btn_show", (BdpAppContext) aLambdaS842S0100000_11.l0, null, null).flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UsedRecordContextService) aLambdaS842S0100000_11.l0).updateRecentlyUsedRecordInner();
        ((UsedRecordContextService) aLambdaS842S0100000_11.l0).updateRecentlyUsedRecordTaskId = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject config = ((VideoSelectionStrategyModule) aLambdaS842S0100000_11.l0).getConfig();
        boolean z = false;
        if (config != null && config.optInt("enable_filter", 1) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject config = ((VideoSelectionStrategyModule) aLambdaS842S0100000_11.l0).getConfig();
        boolean z = false;
        if (config != null && config.optInt("enable", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject srConfig = ((VideoSrStrategyModule) aLambdaS842S0100000_11.l0).getSrConfig();
        int iOptInt = 5;
        if (srConfig != null) {
            iOptInt = srConfig.optInt("android_alg_type", 5);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject srConfig = ((VideoSrStrategyModule) aLambdaS842S0100000_11.l0).getSrConfig();
        double dOptDouble = 0.5d;
        if (srConfig != null) {
            dOptDouble = srConfig.optDouble("android_callback_delay_time", 0.5d);
        }
        return Long.valueOf((long) (dOptDouble * 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject abConfig = ((VideoSrStrategyModule) aLambdaS842S0100000_11.l0).getAbConfig();
        boolean z = false;
        if (abConfig != null && abConfig.optBoolean("enable", false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z = true;
        if (((JSONObject) ((GamePluginConfig) aLambdaS842S0100000_11.l0).LIZLLL.getValue()).optInt("all", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((MpTimeLineReporterService) ((NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0).miniAppContext.getService(MpTimeLineReporterService.class)).isWebViewEnableTrace(2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppViewService) ((NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0).miniAppContext.getService(MiniAppViewService.class)).getMiniAppView().showViewWindowPage(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((BaseBundleInfo) aLambdaS842S0100000_11.l0).getBaseBundlePath());
        sb.append("/page-frame.html");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject = ((GamePluginConfig) aLambdaS842S0100000_11.l0).LIZ.optJSONObject("app_list");
        if (jSONObjectOptJSONObject == null) {
            return new JSONObject();
        }
        return jSONObjectOptJSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((InsertFollowAwemeUserHandler) aLambdaS842S0100000_11.l0).callbackFail(21101, 14, "current miniapp does not bind aweme account", "D");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((InsertFollowAwemeUserHandler) aLambdaS842S0100000_11.l0).callbackFail(20000, 99, "params awemeId is required", "D");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((InsertFollowAwemeUserHandler) aLambdaS842S0100000_11.l0).callbackFail(21102, 23, "awemeId not exist", "D");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((InsertFollowAwemeUserHandler) aLambdaS842S0100000_11.l0).callbackFail(21103, 24, "awemeId not support", "D");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UpdateFollowAwemeUserHandler) aLambdaS842S0100000_11.l0).callbackFail(20000, 99, "params awemeId is required", "D");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UpdateFollowAwemeUserHandler) aLambdaS842S0100000_11.l0).callbackFail(21102, 23, "awemeId not exist", "D");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((UpdateFollowAwemeUserHandler) aLambdaS842S0100000_11.l0).callbackFail(21103, 24, "awemeId not support", "D");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z = true;
        if (((GamePluginConfig) aLambdaS842S0100000_11.l0).LIZ.optInt("enable", 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((ForeBackgroundService) ((SplashAdManager) aLambdaS842S0100000_11.l0).getAppContext().getService(ForeBackgroundService.class)).enterForeground();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        AdEventServiceImpl.splashAdShowSuccess(((SplashAdViewExpand) aLambdaS842S0100000_11.l0).getAppContext(), System.currentTimeMillis() - ((SplashAdViewExpand) aLambdaS842S0100000_11.l0).loadTimestamp);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Integer.valueOf(((GamePluginConfig) aLambdaS842S0100000_11.l0).LIZ.optInt("plugin_pkg_limit", 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        JSONObject jSONObject = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).appConfig;
        if (jSONObject == null || (strOptString = jSONObject.optString("entryPagePath")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Object value = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJIJJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-renderType>(...)");
        return Boolean.valueOf(Intrinsics.areEqual(value, "annie"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optJSONObject("lynx_pages");
        boolean z = false;
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = (JSONObject) ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJJJ.getValue();
        if (jSONObject != null) {
            return jSONObject.optString("pluginId");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optString("render_type", "web");
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        RequestType requestTypeValueOf;
        String it = ((JSONObject) aLambdaS842S0100000_11.l0).optString("requestType");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.length() <= 0 || (requestTypeValueOf = RequestType.valueOf(it)) == null) {
            return RequestType.normal;
        }
        return requestTypeValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (((Set) ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJJJJL.getValue()).isEmpty()) {
            return Boolean.FALSE;
        }
        PluginManager.initXPlugin();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((MiniAppPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optBoolean("biz_main"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Boolean.valueOf(((MiniAppPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optBoolean("biz_wp_main"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws ErrorCodeEvent {
        JSONArray jSONArrayOptJSONArray = ((MiniAppPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
            }
            return arrayList;
        }
        throw new ErrorCodeEvent(ErrorCode.META.PARSE_ERROR, "pathArray is empty", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String ver = ((XPluginPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optString("min_basebundle_version");
        Intrinsics.checkNotNullExpressionValue(ver, "ver");
        if (ver.length() == 0) {
            return 0L;
        }
        return Long.valueOf(AppConfigParser.LIZIZ(ver));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strPkgRoot = ((PkgReader) aLambdaS842S0100000_11.l0).pkgRoot();
        if (Intrinsics.areEqual(strPkgRoot, "__APP__")) {
            strPkgRoot = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strPkgRoot);
        sb.append("app-config.json");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strPkgRoot = ((PkgReader) aLambdaS842S0100000_11.l0).pkgRoot();
        if (Intrinsics.areEqual(strPkgRoot, "__APP__")) {
            strPkgRoot = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strPkgRoot);
        sb.append("app-service.js");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strPkgRoot = ((PkgReader) aLambdaS842S0100000_11.l0).pkgRoot();
        if (Intrinsics.areEqual(strPkgRoot, "__APP__")) {
            strPkgRoot = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strPkgRoot);
        sb.append("page-frame.js");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("page");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("extPages");
        } else {
            jSONObjectOptJSONObject = null;
        }
        JSONObject jSONObject2 = (JSONObject) AppConfigParser.LIZLLL("page", jSONObjectOptJSONObject2, "extPages", jSONObjectOptJSONObject);
        if (jSONObject2 == null) {
            return new JSONObject();
        }
        return jSONObject2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("permission");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("permission");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new AuthorizeDescription((JSONObject) AppConfigParser.LIZLLL("permission", jSONObjectOptJSONObject2, "permission", jSONObjectOptJSONObject));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("codeFortifyConfig");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("codeFortifyConfig");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return (JSONObject) AppConfigParser.LIZLLL("codeFortifyConfig", jSONObjectOptJSONObject2, "codeFortifyConfig", jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        int i = TMPRuntime.LJI;
        InteractGameContext appContext = (InteractGameContext) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        TLPoint tLPoint = new TLPoint("create_jsEngine_begin");
        TMPRuntime tMPRuntime = new TMPRuntime(appContext, ((JsRuntimeService) appContext.getService(JsRuntimeService.class)).bindBaseBundle());
        TLPoint tLPoint2 = new TLPoint("create_jsEngine_end");
        tMPRuntime.LIZLLL.addNoClearPoint(tLPoint);
        tMPRuntime.LIZLLL.addNoClearPoint(tLPoint2);
        return tMPRuntime;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("cookie");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("cookie");
        } else {
            jSONObjectOptJSONObject = null;
        }
        JSONObject jSONObject2 = (JSONObject) AppConfigParser.LIZLLL("cookie", jSONObjectOptJSONObject2, "cookie", jSONObjectOptJSONObject);
        if (jSONObject2 == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(jSONObject2.optBoolean("enableStore"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Boolean boolValueOf;
        boolean zBooleanValue;
        Boolean boolValueOf2 = Boolean.valueOf(((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optBoolean("component2"));
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            boolValueOf = Boolean.valueOf(jSONObject.optBoolean("component2"));
        } else {
            boolValueOf = null;
        }
        Boolean bool = (Boolean) AppConfigParser.LIZLLL("component2", boolValueOf2, "component2", boolValueOf);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("ttLaunchApp");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("ttLaunchApp");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new LaunchApp((JSONObject) AppConfigParser.LIZLLL("ttLaunchApp", jSONObjectOptJSONObject2, "ttLaunchApp", jSONObjectOptJSONObject));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("liveConfig");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("liveConfig");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return (JSONObject) AppConfigParser.LIZLLL("liveConfig", jSONObjectOptJSONObject2, "liveConfig", jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        String strOptString2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optString("menuButtonStyle");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("menuButtonStyle");
        } else {
            strOptString = null;
        }
        return (String) AppConfigParser.LIZLLL("menuButtonStyle", strOptString2, "menuButtonStyle", strOptString);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("networkTimeout");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("networkTimeout");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new NetworkTimeout((JSONObject) AppConfigParser.LIZLLL("networkTimeout", jSONObjectOptJSONObject2, "networkTimeout", jSONObjectOptJSONObject));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("prefetchRules");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("prefetchRules");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return (JSONObject) AppConfigParser.LIZLLL("prefetchRules", jSONObjectOptJSONObject2, "prefetchRules", jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("prefetches");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("prefetches");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return (JSONObject) AppConfigParser.LIZLLL("prefetches", jSONObjectOptJSONObject2, "prefetches", jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("referrerPolicy");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("referrerPolicy");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return new RefererPolicy((JSONObject) AppConfigParser.LIZLLL("referrerPolicy", jSONObjectOptJSONObject2, "referrerPolicy", jSONObjectOptJSONObject));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Boolean boolValueOf;
        boolean zBooleanValue;
        Boolean boolValueOf2 = Boolean.valueOf(((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optBoolean("resizable"));
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            boolValueOf = Boolean.valueOf(jSONObject.optBoolean("resizable"));
        } else {
            boolValueOf = null;
        }
        Boolean bool = (Boolean) AppConfigParser.LIZLLL("resizable", boolValueOf2, "resizable", boolValueOf);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        String strOptString2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optString("deviceOrientation");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("deviceOrientation");
        } else {
            strOptString = null;
        }
        String str = (String) AppConfigParser.LIZLLL("deviceOrientation", strOptString2, "deviceOrientation", strOptString);
        if (str == null || str.length() == 0) {
            return "portrait";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("skeletonConfig");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("skeletonConfig");
        } else {
            jSONObjectOptJSONObject = null;
        }
        return (JSONObject) AppConfigParser.LIZLLL("skeletonConfig", jSONObjectOptJSONObject2, "skeletonConfig", jSONObjectOptJSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String xPluginPath;
        String ext = ((PathConfig) aLambdaS842S0100000_11.l0).LIZLLL.optString("extend");
        MiniAppMetaInfo miniAppMetaInfo = ((PathConfig) aLambdaS842S0100000_11.l0).LIZJ;
        if (miniAppMetaInfo != null) {
            Intrinsics.checkNotNullExpressionValue(ext, "ext");
            PluginManager.PluginEntry pluginEntryLJIILJJIL = miniAppMetaInfo.LJIILJJIL(ext);
            if (pluginEntryLJIILJJIL != null && (xPluginPath = pluginEntryLJIILJJIL.getXPluginPath()) != null) {
                return xPluginPath;
            }
        }
        return ext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final InnerInteractAppView innerInteractAppView = new InnerInteractAppView(((InteractGameContext) aLambdaS842S0100000_11.l0).getApplicationContext());
        final InteractGameContext appContext = (InteractGameContext) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        innerInteractAppView.d = appContext;
        innerInteractAppView.a.n = appContext;
        ((InteractLaunchSchedulerService) appContext.getService(InteractLaunchSchedulerService.class)).registerLaunchStatusListener(new InterfaceC472570IYi() { // from class: com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView$bindAppContext$1
            @Override // X.InterfaceC472570IYi
            public final void onAppConfigReady(AppConfig appConfig) {
                Intrinsics.checkNotNullParameter(appConfig, "appConfig");
            }

            @Override // X.InterfaceC472570IYi
            public final void onAppExit(int i) {
            }

            @Override // X.InterfaceC472570IYi
            public final void onLaunchError(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC472570IYi
            public final void onLaunchSuccess() {
            }

            @Override // X.InterfaceC472570IYi
            public final void onFirstPaint() {
                BdpPool.runOnMain(new ALambdaS842S0100000_11(innerInteractAppView, 16));
            }

            @Override // X.InterfaceC472570IYi
            public final void onMetaReady(MetaInfo meta) {
                Intrinsics.checkNotNullParameter(meta, "meta");
                innerInteractAppView.a.LIZ(appContext.getAppInfo());
                innerInteractAppView.LJI((MiniAppMetaInfo) meta);
            }
        });
        return innerInteractAppView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = ((PathConfig) aLambdaS842S0100000_11.l0).LIZLLL.optJSONObject("window");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("usingNewPluginComponents")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String value = jSONArrayOptJSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(value, "value");
                PluginManager.PluginEntry pluginEntryTransferXPluginComponentToEntry = PluginManager.transferXPluginComponentToEntry(value);
                if (pluginEntryTransferXPluginComponentToEntry != null) {
                    map.put(value, pluginEntryTransferXPluginComponentToEntry.component1());
                }
            }
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray = ((PathConfig) aLambdaS842S0100000_11.l0).LIZLLL.optJSONArray("usingPluginComponents");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray = ((PreloadRuleItem) aLambdaS842S0100000_11.l0).LIZ.optJSONArray("packages");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String ss = ((PreloadRuleItem) aLambdaS842S0100000_11.l0).LIZ.optString("network");
        Intrinsics.checkNotNullExpressionValue(ss, "ss");
        boolean z = true;
        if (ss.length() != 0 && !ss.equals("wifi")) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        InteractLoadingView interactLoadingView = ((InnerInteractAppView) aLambdaS842S0100000_11.l0).a;
        if (!interactLoadingView.p && interactLoadingView.h != null && !interactLoadingView.c) {
            ThreadUtil.runOnUIThread(new RunnableC485030ItO(interactLoadingView, 100));
        }
        InnerInteractAppView innerInteractAppView = (InnerInteractAppView) aLambdaS842S0100000_11.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(innerInteractAppView, innerInteractAppView.a);
        ((InnerInteractAppView) aLambdaS842S0100000_11.l0).e = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray = ((SubPackageItem) aLambdaS842S0100000_11.l0).LIZ.optJSONArray("pages");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        JSONObject jSONObject = ((TabBar) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("borderStyle");
        } else {
            strOptString = null;
        }
        if (!Intrinsics.areEqual("white", strOptString) && !Intrinsics.areEqual("black", strOptString)) {
            return "black";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (str = (String) windowLIZIZ.LJIIL.getValue()) != null) {
            return str;
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("backgroundColor")) {
            return UIUtils.rgbaToFullARGBStr(((Window) aLambdaS842S0100000_11.l0).LIZIZ.optString("backgroundColor"), "#ffffff");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (str = (String) windowLIZIZ.LJIILIIL.getValue()) != null) {
            return str;
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("backgroundTextStyle")) {
            return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optString("backgroundTextStyle");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Boolean bool;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (bool = (Boolean) windowLIZIZ.LJIIZILJ.getValue()) != null) {
            return Boolean.valueOf(bool.booleanValue());
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("disableScroll")) {
            return Boolean.valueOf(((Window) aLambdaS842S0100000_11.l0).LIZIZ.optBoolean("disableScroll"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Boolean bool;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (bool = (Boolean) windowLIZIZ.LJIJ.getValue()) != null) {
            return Boolean.valueOf(bool.booleanValue());
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("disableSwipeBack")) {
            return Boolean.valueOf(((Window) aLambdaS842S0100000_11.l0).LIZIZ.optBoolean("disableSwipeBack"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Boolean bool;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (bool = (Boolean) windowLIZIZ.LJJI.getValue()) != null) {
            return Boolean.valueOf(bool.booleanValue());
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("enableNavAnimationDelay")) {
            return Boolean.valueOf(((Window) aLambdaS842S0100000_11.l0).LIZIZ.optBoolean("enableNavAnimationDelay"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Boolean bool;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (bool = (Boolean) windowLIZIZ.LJIIJJI.getValue()) != null) {
            return Boolean.valueOf(bool.booleanValue());
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("enablePullDownRefresh")) {
            return Boolean.valueOf(((Window) aLambdaS842S0100000_11.l0).LIZIZ.optBoolean("enablePullDownRefresh"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optJSONObject("extend");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(((Window) aLambdaS842S0100000_11.l0).LIZ)) == null) {
            return null;
        }
        return new Window(((Window) aLambdaS842S0100000_11.l0).LIZ, jSONObjectOptJSONObject, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (((InnerInteractAppView) aLambdaS842S0100000_11.l0).getMAppContext() != null) {
            C489610J1w mMenuRouter = ((InnerInteractAppView) aLambdaS842S0100000_11.l0).getMMenuRouter();
            BdpAppContext mAppContext = ((InnerInteractAppView) aLambdaS842S0100000_11.l0).getMAppContext();
            Intrinsics.checkNotNull(mAppContext);
            mMenuRouter.LIZ(new C490650J5w(mAppContext, ((InnerInteractAppView) aLambdaS842S0100000_11.l0).getMMenuRouter()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Boolean bool;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (bool = (Boolean) windowLIZIZ.LJIILLIIL.getValue()) != null) {
            return Boolean.valueOf(bool.booleanValue());
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("hideNavigationConfig")) {
            return Boolean.valueOf(((Window) aLambdaS842S0100000_11.l0).LIZIZ.optBoolean("hideNavigationConfig"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (str = (String) windowLIZIZ.LJIIJ.getValue()) != null) {
            return str;
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("navigationBarSubTitleText")) {
            return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optString("navigationBarSubTitleText");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (str = (String) windowLIZIZ.LJIIIIZZ.getValue()) != null) {
            return str;
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("navigationBarTextStyle")) {
            return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optString("navigationBarTextStyle");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (str = (String) windowLIZIZ.LJIIIZ.getValue()) != null) {
            return str;
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("navigationBarTitleText")) {
            return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optString("navigationBarTitleText");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (str = (String) windowLIZIZ.LJIILJJIL.getValue()) != null) {
            return str;
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("navigationStyle")) {
            return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optString("navigationStyle");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (str = (String) windowLIZIZ.LJIJJLI.getValue()) != null) {
            return str;
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("renderType")) {
            return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optString("renderType");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Boolean bool;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (bool = (Boolean) windowLIZIZ.LJIJI.getValue()) != null) {
            return Boolean.valueOf(bool.booleanValue());
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("showFavoriteIcon")) {
            return Boolean.valueOf(((Window) aLambdaS842S0100000_11.l0).LIZIZ.optBoolean("showFavoriteIcon"));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ != null && (str = (String) windowLIZIZ.LJIJJ.getValue()) != null) {
            return str;
        }
        if (((Window) aLambdaS842S0100000_11.l0).LIZIZ.has("transparentTitle")) {
            return ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optString("transparentTitle");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        C471800IVj c471800IVj = C471800IVj.LIZJ;
        if (!Intrinsics.areEqual("bdp_industry_sdk", ((PluginMetaInfo) aLambdaS842S0100000_11.l0).LIZIZ())) {
            C471780IVh c471780IVh = C471780IVh.LIZJ;
            if (!Intrinsics.areEqual("bdp_industry_sdk_sub", ((PluginMetaInfo) aLambdaS842S0100000_11.l0).LIZIZ())) {
                return null;
            }
            return c471780IVh;
        }
        return c471800IVj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray = ((PluginMetaInfo) aLambdaS842S0100000_11.l0).LIZ.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        if (jSONArrayOptJSONArray.length() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MetaInfo metaInfo = ((InteractionGameLaunchScheduler) aLambdaS842S0100000_11.l0).getMApp().e.getMetaInfo();
        if (metaInfo != null) {
            MiniAppSettingsHelper.updateSettingsWithMeta(metaInfo.getOriginData().optInt("need_update_setting", 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z;
        if (((PreloadTask) aLambdaS842S0100000_11.l0).schemaInfo.isGame() && PluginManager.isGamePluginEnable(((PreloadTask) aLambdaS842S0100000_11.l0).schemaInfo.getAppId()) && PluginManager.getEnablePluginPredownload()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$201(kotlin.jvm.internal.ALambdaS842S0100000_11 r0) {
        /*
            java.lang.Object r0 = r0.l0
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r0 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r0
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r0.schemaInfo
            boolean r0 = r0.isGame()
            if (r0 != 0) goto L25
            X.0IYU r0 = com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.Companion
            r0.getClass()
            kotlin.Lazy<java.lang.Boolean> r0 = com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.preloadAllSubPkgSetting$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L25
            r0 = 0
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L25:
            r0 = 1
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$201(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(((CalendarTool) aLambdaS842S0100000_11.l0).LIZIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.cal.CalendarTool$endYearMonthDay$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return "1970-01-01 00:00";
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws NumberFormatException {
        int i;
        try {
            Object value = ((CalendarTool) aLambdaS842S0100000_11.l0).LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-startYearMonthDay>(...)");
            String strSubstring = ((String) value).substring(8, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            i = Integer.parseInt(strSubstring);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.cal.CalendarTool$startDay$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws NumberFormatException {
        int i;
        try {
            Object value = ((CalendarTool) aLambdaS842S0100000_11.l0).LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-startYearMonthDay>(...)");
            String strSubstring = ((String) value).substring(5, 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            i = Integer.parseInt(strSubstring);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.cal.CalendarTool$startMonth$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(((CalendarTool) aLambdaS842S0100000_11.l0).LIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.cal.CalendarTool$startYearMonthDay$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return "1970-01-01 00:00";
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((ExtendDataFetchListener) aLambdaS842S0100000_11.l0).onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, new C487480IxL("", "", null, null, null, false, Boolean.TRUE), null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            TrustExtra trustExtra = ((BizCustomXconfig) aLambdaS842S0100000_11.l0).getTrustExtra();
            if (!trustExtra.isEmpty()) {
                jSONObject.put("trust", trustExtra.LIZ);
                return jSONObject;
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.BizCustomXconfig$jsonValue$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws ErrorCodeEvent {
        String it = ((MetaInfo) aLambdaS842S0100000_11.l0).allData.optString("encryIV");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.length() > 0) {
            return it;
        }
        throw new ErrorCodeEvent(ErrorCode.META.JSON_ERROR, "read meta encryIV is empty", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws ErrorCodeEvent {
        String it = ((MetaInfo) aLambdaS842S0100000_11.l0).allData.optString("encryKey");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.length() > 0) {
            return it;
        }
        throw new ErrorCodeEvent(ErrorCode.META.JSON_ERROR, "read meta encryKey is empty", null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws NumberFormatException {
        boolean z = 0;
        int i = 0;
        try {
            String level_origin = ((TrustExtra) aLambdaS842S0100000_11.l0).getLevel_origin();
            if (level_origin != null) {
                z = Integer.parseInt(level_origin);
                i = z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.TrustExtra$level$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((TrustExtra) aLambdaS842S0100000_11.l0).LIZIZ = z;
            i = z;
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws NumberFormatException {
        boolean z = 0;
        int i = 0;
        try {
            String quotas_origin = ((TrustExtra) aLambdaS842S0100000_11.l0).getQuotas_origin();
            if (quotas_origin != null) {
                z = Integer.parseInt(quotas_origin);
                i = z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.TrustExtra$quotas$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((TrustExtra) aLambdaS842S0100000_11.l0).LIZIZ = z;
            i = z;
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws NumberFormatException {
        boolean z = 0;
        int i = 0;
        try {
            String quotasMeet_origin = ((TrustExtra) aLambdaS842S0100000_11.l0).getQuotasMeet_origin();
            if (quotasMeet_origin != null) {
                z = Integer.parseInt(quotasMeet_origin);
                i = z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.TrustExtra$quotasMeet$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((TrustExtra) aLambdaS842S0100000_11.l0).LIZIZ = z;
            i = z;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.i(((BdpAppSettingsUpdater) aLambdaS842S0100000_11.l0).LJ, "clear mock settings");
        ((MainSettingsProvider) ((BdpAppSettingsUpdater) aLambdaS842S0100000_11.l0).LJFF.getValue()).clearMockSettings(((BdpAppSettingsUpdater) aLambdaS842S0100000_11.l0).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        ((BdpMainSettingsUpdater) aLambdaS842S0100000_11.l0).LJIIIIZZ.clear();
        if (!((BdpMainSettingsUpdater) aLambdaS842S0100000_11.l0).LJI) {
            ((BdpMainSettingsUpdater) aLambdaS842S0100000_11.l0).LJFF("clear_mock_success", BdpMainSettingsUpdater.LJ(((BdpMainSettingsUpdater) aLambdaS842S0100000_11.l0).LJII.loadSettingsModel(), ((BdpMainSettingsUpdater) aLambdaS842S0100000_11.l0).LJIIIIZZ), "mock");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
        bdpMiniAppService.reportAppStartUpInfoForSafeCheck(((SchemaInfo) aLambdaS842S0100000_11.l0).getAppId(), ((SchemaInfo) aLambdaS842S0100000_11.l0).getStartPagePath());
        JsbSafeChecker.LIZIZ = bdpMiniAppService.getJsbCheckWhiteList();
        JsbSafeChecker.LIZJ = bdpMiniAppService.getJsbCheckBlockList();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BdpTitleBar) aLambdaS842S0100000_11.l0).setTitleBarRadius(DensityUtil.dip2px(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), 8.0f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        Context context = (Context) aLambdaS842S0100000_11.l0;
        miniAppBaseBundleManager.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (!MiniAppBaseBundleManager.LJFF) {
            BdpLogger.i("MiniAppBaseBundleManager", "#checkUpdate but not init, return");
        } else {
            MiniAppBaseBundleManager.LJFF().checkUpdate(context);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Object appContextOrAppContextUniqueId = ((WindowAdapterActivity) aLambdaS842S0100000_11.l0).getAppContextOrAppContextUniqueId();
        if (appContextOrAppContextUniqueId == null) {
            return null;
        }
        BdpWindowSizeUpdateService bdpWindowSizeUpdateService = (BdpWindowSizeUpdateService) BdpManager.getInst().getService(BdpWindowSizeUpdateService.class);
        BdpLargeScreenConfigBase bdpLargeScreenConfigBase = BdpLargeScreenConfigBase.INSTANCE;
        if (!bdpLargeScreenConfigBase.enableMpIdAdapt(bdpWindowSizeUpdateService.getMpId(appContextOrAppContextUniqueId))) {
            return null;
        }
        if (bdpLargeScreenConfigBase.forceMpIdTrue(bdpWindowSizeUpdateService.getMpId(appContextOrAppContextUniqueId))) {
            return Boolean.TRUE;
        }
        return bdpWindowSizeUpdateService.isResizeable(appContextOrAppContextUniqueId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir((Application) aLambdaS842S0100000_11.l0), "mgl"));
        IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Application) aLambdaS842S0100000_11.l0), "mgl/plugincache"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir((Application) aLambdaS842S0100000_11.l0), "mgl"));
        IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Application) aLambdaS842S0100000_11.l0), "mgl/plugincache"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpPreloadTimelineUtil.lynxEnvInitStart(MiniGameBaseIniter.getBaseInitPreloadId());
        BdpGameBulletService bdpGameBulletService = (BdpGameBulletService) BdpManager.getInst().getService(BdpGameBulletService.class);
        Application application = (Application) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        bdpGameBulletService.ensureEnvInit(application);
        BdpPreloadTimelineUtil.lynxEnvInitSuc(MiniGameBaseIniter.getBaseInitPreloadId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext();
        Enum[] enumArr = {GameSettings.BDP_STORY_TELL_SOUND, GameSettings.BdpStoryTellSound.VOLUME_DOWN_RATE};
        JSONObject jSONObjectLJ = C485420Iu1.LJ(enumArr);
        double dOptDouble = 0.5d;
        if (jSONObjectLJ != null) {
            dOptDouble = jSONObjectLJ.optDouble(enumArr[1].toString(), 0.5d);
        }
        return Double.valueOf(dOptDouble);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        GLiveGuideDialog gLiveGuideDialog = (GLiveGuideDialog) aLambdaS842S0100000_11.l0;
        if (gLiveGuideDialog.mIsAsGuide) {
            gLiveGuideDialog.getService().getMSpHelper$minigame_ext_live_stream_release().updateShowGuide2Live(false);
        }
        ((GLiveGuideDialog) aLambdaS842S0100000_11.l0).getOnOpenLiveActed().invoke(Integer.valueOf(((GLiveGuideDialog) aLambdaS842S0100000_11.l0).mOpenLiveResultCode));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (!Intrinsics.areEqual(NetUtil.getNewNetType(((GLiveDataHelper) aLambdaS842S0100000_11.l0).getCtx().getApplicationContext()), "wifi")) {
            ((GLiveDataHelper) aLambdaS842S0100000_11.l0).addNotWifiMsg();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MoreGameManager) ((GLiveUIHelper) aLambdaS842S0100000_11.l0).getService().getAppContext().getService(MoreGameManager.class)).updateFixedEntrance(true);
        BdpPool.cancelRunnable(((GLiveUIHelper) aLambdaS842S0100000_11.l0).mGuideRun);
        ((GLiveUIHelper) aLambdaS842S0100000_11.l0).removeLiveUI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.d(((ApiPermissionPreHandler) aLambdaS842S0100000_11.l0).getTAG(), "init mPermissionService");
        return (PermissionService) ((ApiPermissionPreHandler) aLambdaS842S0100000_11.l0).getContext().getService(PermissionService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((PermissionService) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext();
        boolean z = false;
        if (C485420Iu1.LIZIZ(0, GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.DISABLE_JS_CONTROL) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        AppbrandSinglePage currentPage = ((MiniAppViewService) ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage().getCurrentPage();
        if (currentPage != null) {
            currentPage.updateTitleBar();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        SharedPreferences.Editor editorEdit;
        Context context = ((RetrieveGameDialog) aLambdaS842S0100000_11.l0).getContext();
        Context applicationContext = null;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        }
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(applicationContext, "mgl_exit_popup");
        if (sharedPreferencesC490270J4kLIZJ != null && (editorEdit = sharedPreferencesC490270J4kLIZJ.edit()) != null) {
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) editorEdit;
            sharedPreferencesEditorC490300J4n.putLong("not_show_start_time", System.currentTimeMillis());
            sharedPreferencesEditorC490300J4n.apply();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        View view;
        View view2;
        WeakReference<View> weakReference = ((FeedBackRedDotTipsHelper) aLambdaS842S0100000_11.l0).moreUnReadMsgDotViewWeak;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            view2.setVisibility(0);
        }
        WeakReference<View> weakReference2 = ((FeedBackRedDotTipsHelper) aLambdaS842S0100000_11.l0).feedbackUnreadDotViewWeak;
        if (weakReference2 != null && (view = weakReference2.get()) != null) {
            view.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject mShrinkSettings = ((AwemeFeedWidgetServiceImpl) aLambdaS842S0100000_11.l0).getMShrinkSettings();
        if (mShrinkSettings != null && (jSONArrayOptJSONArray = mShrinkSettings.optJSONArray("enable_launch_from")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(string, "it.getString(i)");
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniGameEventBridge.INSTANCE.dispatchEvent(((PlayableMiniGameService) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getAppId(), "on_jump_to_full_game", null);
        ((PlayableMiniGameService) aLambdaS842S0100000_11.l0).reportCommerceActionEvent("game_ad", "otherclick", "button");
        ((PlayableMiniGameService) aLambdaS842S0100000_11.l0).reportFullGameEntryEvent(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        C0JFO.LJIIJ(((MiniGameCloudAbilityV2) aLambdaS842S0100000_11.l0).LIZ.getCurrentActivity(), ((MiniGameCloudAbilityV2) aLambdaS842S0100000_11.l0).LIZ, new InterfaceC494530JKu() { // from class: X.0J2q
            @Override // X.InterfaceC494530JKu
            public final void firstFrame(String config) {
                Intrinsics.checkNotNullParameter(config, "config");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("firstFrame config = ");
                sb.append(config);
                BdpLogger.d("MiniGameCloudAbilityV2", StringBuilderCache.release(sb));
            }
        });
        ExecutorService iOExecutor = BdpPool.getIOExecutor();
        final MiniGameCloudAbilityV2 miniGameCloudAbilityV2 = (MiniGameCloudAbilityV2) aLambdaS842S0100000_11.l0;
        iOExecutor.execute(new Runnable() { // from class: com.minigame.merge.miniapp.game.cloudgame.MiniGameCloudAbilityV2$onCreate$2$2
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r2v2, types: [X.0J2e] */
            @Override // java.lang.Runnable
            public final void run() {
                IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
                if (!((HostInfoService) miniGameCloudAbilityV2.LIZ.getService(HostInfoService.class)).getHostAppUserInfo().isLogin() && iBatManMangerLIZ.LJIIJJI()) {
                    final MiniGameCloudAbilityV2 miniGameCloudAbilityV22 = miniGameCloudAbilityV2;
                    miniGameCloudAbilityV22.getClass();
                    final ?? r2 = new HostService.HostAppLoginListener() { // from class: X.0J2e
                        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                        public final void onLoginFail(String failReason) {
                            Intrinsics.checkNotNullParameter(failReason, "failReason");
                        }

                        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                        public final void onLoginUnSupport() {
                        }

                        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                        public final void onLoginWhenBackground() {
                        }

                        @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                        public final void onLoginSuccess(BdpUserInfo userInfo) {
                            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                            ((MiniGameLaunchViewService) miniGameCloudAbilityV22.LIZ.getService(MiniGameLaunchViewService.class)).resetLoadingState();
                            ((MiniGameLaunchViewService) miniGameCloudAbilityV22.LIZ.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(66);
                            miniGameCloudAbilityV22.LIZ();
                        }
                    };
                    ((MiniGameLaunchViewService) miniGameCloudAbilityV22.LIZ.getService(MiniGameLaunchViewService.class)).showGameLoadingFail("", "未登录无法进入游戏, ", "登录", new InterfaceC492940JEr() { // from class: X.0J2p
                        @Override // X.InterfaceC492940JEr
                        public final void btnClick() {
                            ((HostService) miniGameCloudAbilityV22.LIZ.getService(HostService.class)).loginHostApp(r2);
                        }
                    });
                    return;
                }
                ((PkgSources) miniGameCloudAbilityV2.LIZ.getService(PkgSources.class)).loadMiniGameFileDao().map(new ALambdaS948S0100000_11(miniGameCloudAbilityV2, 368)).start();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.i("FeedDirectPlayCardService", "initGameHealth");
        ((FeedDirectPlayCardService) aLambdaS842S0100000_11.l0).getGameActivityProxy().initGameHealth();
        ((FeedDirectPlayCardService) aLambdaS842S0100000_11.l0).hasInitGameHealth = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        C485620IuL.LIZIZ();
        C485620IuL.LJ();
        C485620IuL.LJI();
        String appId = ((FeedDirectPlayCardService) aLambdaS842S0100000_11.l0).getAppContext().e.getAppId();
        if (appId == null) {
            appId = "";
        }
        C483820IrR.LIZJ(appId);
        C485620IuL.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ThreadMethodProxy.start((Thread) ((GameStickerTask) aLambdaS842S0100000_11.l0).c.getValue());
        TransmitHandler transmitHandler = new TransmitHandler(((HandlerThread) ((GameStickerTask) aLambdaS842S0100000_11.l0).c.getValue()).getLooper(), (GameStickerTask) aLambdaS842S0100000_11.l0);
        QmiHandler.setName2(transmitHandler, "GameStickerTask$workHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Activity currentActivity = ((AwemeFollowServiceImpl) aLambdaS842S0100000_11.l0).getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return null;
        }
        return ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(currentActivity, C496360JRv.LJIIJJI(R.string.__res_0x7f115a15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        C0JA2 c0ja2 = MiniGameLiveCastService.Companion;
        Application context = ((MiniGameLiveCastWrapper) aLambdaS842S0100000_11.l0).LJ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String string = ((MiniGameLiveCastWrapper) aLambdaS842S0100000_11.l0).LJ.getString(R.string.__res_0x7f1159fb);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…app_m_live_cast_stop_tip)");
        c0ja2.getClass();
        C0JA2.LIZ(context, string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ArrayList arrayListArrayListOf;
        String lastBindAppId = ((MiniGameLaunchInfo) aLambdaS842S0100000_11.l0).getLastBindAppId();
        if (lastBindAppId != null && (arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(lastBindAppId)) != null) {
            return arrayListArrayListOf;
        }
        List listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList()");
        return listEmptyList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ArrayList arrayListArrayListOf;
        String lastBindAppId = ((MiniGameViewLaunchInfo) aLambdaS842S0100000_11.l0).getLastBindAppId();
        if (lastBindAppId != null && (arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(lastBindAppId)) != null) {
            return arrayListArrayListOf;
        }
        List listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList()");
        return listEmptyList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GameTimeline) aLambdaS842S0100000_11.l0).getAppContext().getLog().i("GameTimeline", "#forceTeaFlush");
        ((MainInnerIpcProvider) HostProcessHelper.getProvider(MainInnerIpcProvider.class)).logEventFlush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MetaInfo metaInfo = ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getAppInfo().getMetaInfo();
        if (metaInfo != null) {
            MiniAppSettingsHelper.updateSettingsWithMeta(metaInfo.getOriginData().optInt("need_update_setting", 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(((MoreMenuV2Dialog) aLambdaS842S0100000_11.l0).getMAppContext().getAppInfo().getIcon());
        bdpLoadImageOptions.into(((MoreMenuV2Dialog) aLambdaS842S0100000_11.l0).gameHeadIv);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(((MoreMenuV2Dialog) aLambdaS842S0100000_11.l0).getContext(), bdpLoadImageOptions);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((ImService) ((MoreMenuV2Dialog) aLambdaS842S0100000_11.l0).getMAppContext().getService(ImService.class)).loadRecentContact(new ALambdaS895S0100000_11((MoreMenuV2Dialog) aLambdaS842S0100000_11.l0, 80), new ALambdaS895S0100000_11((MoreMenuV2Dialog) aLambdaS842S0100000_11.l0, 81));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (ShareExperimentHelper.INSTANCE.isSpiltEnable()) {
            ((LiveContextService) ((LiveShelfAnchorView) aLambdaS842S0100000_11.l0).LIZIZ.getService(LiveContextService.class)).sendLiveMountEventToJsCore();
            InnerEventHelper.mpLiveStartTrigger(((LiveShelfAnchorView) aLambdaS842S0100000_11.l0).LIZIZ);
        } else {
            ((LiveShelfAnchorView) aLambdaS842S0100000_11.l0).LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.i("XGroundMediaUploadListener", "upload success");
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context applicationContext = ((XGroundMediaUploadListener) aLambdaS842S0100000_11.l0).LIZ.getApplicationContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        toastUtils.showToast(applicationContext, "上传成功", 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$49(kotlin.jvm.internal.ALambdaS842S0100000_11 r1) {
        /*
            java.lang.Object r0 = r1.l0
            com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck r0 = (com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck) r0
            kotlin.Lazy r0 = r0.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.bdp.appbase.strategy.StrategyManager$Strategy r0 = (com.bytedance.bdp.appbase.strategy.StrategyManager.Strategy) r0
            if (r0 == 0) goto L22
            org.json.JSONObject r1 = r0.getExtra()
            if (r1 == 0) goto L22
            java.lang.String r0 = "phone_second_detection_enable"
            boolean r1 = r1.optBoolean(r0)
            r0 = 1
            if (r1 != r0) goto L22
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L22:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$49(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.i("XGroundMediaUploadListener", "upload success");
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context applicationContext = ((XGroundMediaUploadListener) aLambdaS842S0100000_11.l0).LIZ.getApplicationContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        toastUtils.showToast(applicationContext, "上传成功", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = ((CloudGameInfo) aLambdaS842S0100000_11.l0).LIZIZ().keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        CloudGameInfo cloudGameInfo = (CloudGameInfo) aLambdaS842S0100000_11.l0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, cloudGameInfo.LIZIZ().get(next).toString());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$50(kotlin.jvm.internal.ALambdaS842S0100000_11 r1) {
        /*
            java.lang.Object r0 = r1.l0
            com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck r0 = (com.bytedance.bdp.app.miniapp.business.security.PageConsistencyCheck) r0
            kotlin.Lazy r0 = r0.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.bdp.appbase.strategy.StrategyManager$Strategy r0 = (com.bytedance.bdp.appbase.strategy.StrategyManager.Strategy) r0
            if (r0 == 0) goto L22
            org.json.JSONObject r1 = r0.getExtra()
            if (r1 == 0) goto L22
            java.lang.String r0 = "snapshot_enable"
            boolean r1 = r1.optBoolean(r0)
            r0 = 1
            if (r1 != r0) goto L22
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L22:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$50(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return new JSONObject().put("device_type", ((BdpHostInfo) ((SecurityCheckServiceImpl) aLambdaS842S0100000_11.l0).b.getValue()).getDevicePlatform()).put("device_id", ((BdpHostInfo) ((SecurityCheckServiceImpl) aLambdaS842S0100000_11.l0).b.getValue()).getDeviceId(""));
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String appId = ((PreferenceServiceImpl) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getAppId();
        if (appId != null) {
            return KVUtil.getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), MiniAppAuthStorage.Companion.getSpName(appId));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        int iOptInt;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_skeleton_host_ab");
        if (settingJson != null) {
            iOptInt = settingJson.optInt("strategy");
        } else {
            iOptInt = SettingsDAO.getInt(((SkeletonServiceImpl) aLambdaS842S0100000_11.l0).getContext().getApplicationContext(), 0, Settings.BDP_SKELETON_STRATEGY);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MetaInfo metaInfo = ((BdpAppContext) aLambdaS842S0100000_11.l0).getAppInfo().getMetaInfo();
        boolean z = true;
        if (metaInfo == null || !metaInfo.hasCustomNavigationBarPermission || !((com.bytedance.bdp.appbase.service.protocol.permission.PermissionService) ((BdpAppContext) aLambdaS842S0100000_11.l0).getService(com.bytedance.bdp.appbase.service.protocol.permission.PermissionService.class)).hasWhiteListApiPermission("navigationBarItemVisibilityConfig")) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JsRuntimeService jsRuntimeService;
        Chain<JsRuntime> chainLoadJsRuntime;
        JsRuntime orNull;
        BdpAppContext appContext = ((SonicLoaderServiceImpl) aLambdaS842S0100000_11.l0).getAppContext();
        if (appContext != null && (jsRuntimeService = (JsRuntimeService) appContext.getService(JsRuntimeService.class)) != null && (chainLoadJsRuntime = jsRuntimeService.loadJsRuntime()) != null && (orNull = chainLoadJsRuntime.getOrNull()) != null) {
            return orNull.getJscLoader();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z = false;
        if (SettingsDAO.getInt(((IApiRuntime) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext(), 0, Settings.TT_TMA_SWITCH, Settings.TmaSwitch.USE_TEXTURE_VIEW_CANVAS) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject settingJson;
        JSONObject extra;
        StrategyManager.Strategy strategy = (StrategyManager.Strategy) ((SecurityPornCheck) aLambdaS842S0100000_11.l0).LIZ.getValue();
        boolean z = true;
        if ((strategy == null || (extra = strategy.getExtra()) == null || !extra.optBoolean("qr_code_check_enable")) && ((settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_client_ai_lite_ab")) == null || !settingJson.optBoolean("qr_code_check_enable"))) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean zOptBoolean;
        JSONObject jsonObjectCustomField;
        SchemaInfo schemeInfo = ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("ide_config")) != null) {
            zOptBoolean = jsonObjectCustomField.optBoolean("performance_test");
        } else {
            zOptBoolean = false;
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("device_type", ((SecuritySensitiveWordCheck) aLambdaS842S0100000_11.l0).LIZJ.getDevicePlatform()).put("device_id", ((SecuritySensitiveWordCheck) aLambdaS842S0100000_11.l0).LIZJ.getDeviceId("")));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().put(Strateg…)\n            .toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        long j;
        if (((RemoteDebugSocket) aLambdaS842S0100000_11.l0).mIsServerSwitch) {
            j = 60000;
        } else {
            j = 1000;
        }
        OkHttpClient.Builder builderNewBuilder = NetBus.getDebugClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderNewBuilder.connectTimeout(j, timeUnit);
        builderNewBuilder.writeTimeout(j, timeUnit);
        builderNewBuilder.readTimeout(j, timeUnit);
        builderNewBuilder.retryOnConnectionFailure(true);
        return GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((JsRuntime) aLambdaS842S0100000_11.l0).logInfo("JsRuntime", "uniApp #loadCoreJs");
        UniApp uniApp = ((JsRuntime) aLambdaS842S0100000_11.l0).getUniApp();
        Intrinsics.checkNotNull(uniApp);
        uniApp.loadCoreJs(((JsRuntime) aLambdaS842S0100000_11.l0).getJsCoreFileName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean zOptBoolean;
        JSONObject extra;
        StrategyManager.Strategy strategy = (StrategyManager.Strategy) ((FeatureCenterServiceImpl) aLambdaS842S0100000_11.l0).e.getValue();
        if (strategy != null && (extra = strategy.getExtra()) != null) {
            zOptBoolean = extra.optBoolean("qr_code_vesdk_enable", false);
        } else {
            zOptBoolean = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("二维码使用VESDK: ");
        sb.append(zOptBoolean);
        BdpLogger.d("FeatureCenterService", StringBuilderCache.release(sb));
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean zIsLightBackground = ((TitleBarService) ((WebKernelSwitcherComponent) aLambdaS842S0100000_11.l0).getMiniAppContext().getService(TitleBarService.class)).isLightBackground();
        SwitcherTipView switcherTipView = (SwitcherTipView) ((WebKernelSwitcherComponent) aLambdaS842S0100000_11.l0).rootView;
        if (switcherTipView != null) {
            switcherTipView.updateProgressAndBackground(1, zIsLightBackground);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppLiveCastService.Companion companion = MiniAppLiveCastService.Companion;
        Application context = ((MiniAppLiveCastWrapper) aLambdaS842S0100000_11.l0).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String string = ((MiniAppLiveCastWrapper) aLambdaS842S0100000_11.l0).context.getString(R.string.__res_0x7f1159fb);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…app_m_live_cast_stop_tip)");
        companion.toastText(context, string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        int iOptInt = 0;
        JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext(), Settings.BDP_LIVE_PLAYER_AUDIT);
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("open", 0);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext(), Settings.BDP_LIVE_PLAYER_AUDIT);
        int iOptInt = 30;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("poll_interval", 30);
        }
        return Long.valueOf(iOptInt * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        int iOptInt = 1;
        JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpAppContext) aLambdaS842S0100000_11.l0).getApplicationContext(), Settings.BDP_LIVE_PLAYER_AUDIT);
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("retry_count", 1);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        PerfMonitor perfMonitor = (PerfMonitor) aLambdaS842S0100000_11.l0;
        FpsMonitorTask fpsMonitorTask = new FpsMonitorTask(perfMonitor.appContext, Choreographer.getInstance(), ((PerfMonitor) aLambdaS842S0100000_11.l0).getSettingConfig().fpsConfig.monitorFrameCount, ((PerfMonitor) aLambdaS842S0100000_11.l0).mPacker);
        fpsMonitorTask.setMonitorListener(((PerfMonitor) aLambdaS842S0100000_11.l0).mInnerListener);
        perfMonitor.mFpsMonitorTask = fpsMonitorTask;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BaseRenderView baseRenderView = ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).mRenderView;
        if (baseRenderView != null) {
            com_bytedance_bdp_app_miniapp_render_renderer_base_BaseRenderView_fork_by_sceneContext_setId$0(baseRenderView, R.id.np4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(((AppbrandSinglePage) aLambdaS842S0100000_11.l0).mRenderViewContainer);
        AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS842S0100000_11.l0;
        appbrandSinglePage.mRenderViewContainer.addView(appbrandSinglePage.mRenderView, new FrameLayout.LayoutParams(-1, -1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getAppContext().getService(JsRuntimeService.class);
        OnNavigationBarButtonClickedApiInvokeParamBuilder onNavigationBarButtonClickedApiInvokeParamBuilderCreate = OnNavigationBarButtonClickedApiInvokeParamBuilder.create();
        onNavigationBarButtonClickedApiInvokeParamBuilderCreate.action(NavigationBarButtonClickedType.HOME.getAction());
        jsRuntimeService.sendJsonDataToJsCore("onNavigationBarButtonClicked", onNavigationBarButtonClickedApiInvokeParamBuilderCreate.build().toJson().toJson()).start();
        ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).onClickCompany();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        String pagePath = ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getPagePath();
        C0IXY startPageVerifyResult = ((LaunchScheduler) ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getAppContext().getService(LaunchScheduler.class)).getStartPageVerifyResult();
        if (startPageVerifyResult == null || (str = startPageVerifyResult.LIZIZ) == null) {
            str = "";
        }
        return Boolean.valueOf(TextUtils.equals(pagePath, (CharSequence) CollectionsKt___CollectionsKt.getOrNull(new Regex("\\?").split(str, 0), 0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ImageView tabImageView;
        AppbrandTabController appbrandTabController = (AppbrandTabController) aLambdaS842S0100000_11.l0;
        if ((!appbrandTabController.mTabSelected || TextUtils.isEmpty(appbrandTabController.mSelectedIconPath)) && (tabImageView = ((AppbrandTabController) aLambdaS842S0100000_11.l0).mTabView.getTabImageView()) != null) {
            tabImageView.setImageBitmap(((AppbrandTabController) aLambdaS842S0100000_11.l0).mUnSelectDrawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        long longExtra = ((Intent) aLambdaS842S0100000_11.l0).getLongExtra("cloud_timestamp", Long.MAX_VALUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive cloud update broadcast, timestamp=");
        sb.append(longExtra);
        BdpLogger.i("MiniAppCloudSync", StringBuilderCache.release(sb));
        MiniAppCloudSync.INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = MiniAppCloudSync.LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            unisusCloudSyncServiceLIZLLL.updateCloudSyncCache(longExtra);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppAnchorViewContainer miniAppAnchorViewContainer = new MiniAppAnchorViewContainer(((MiniAppView) aLambdaS842S0100000_11.l0).getMAppContext());
        MiniAppView miniAppView = (MiniAppView) aLambdaS842S0100000_11.l0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(miniAppView.getContext(), 60.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) ResUtils.getDimension(R.dimen.__res_0x7f070772);
        miniAppView.addView(miniAppAnchorViewContainer, 0, layoutParams);
        return miniAppAnchorViewContainer;
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((JsRuntimeService) ((MiniAppViewHelper) aLambdaS842S0100000_11.l0).getAppContext().getService(JsRuntimeService.class)).postOnJsc("resetCoreBind", AFLambdaS364S0000000_11.get$arr$(88));
        BdpPool.runOnMain(AFLambdaS307S0000000_11.get$arr$(574));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppViewService) aLambdaS842S0100000_11.l0).getAppContext().getLog().i("MiniAppViewService", "#loadSkeletonSuccess removeLoadingViewWithAnimator");
        ((MiniAppViewService) aLambdaS842S0100000_11.l0).getMiniAppView().removeLoadingViewWithAnimator();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppCloudSync.INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = MiniAppCloudSync.LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            List list = (List) aLambdaS842S0100000_11.l0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BdpAppPreloadEntity) it.next()).getAppId());
            }
            unisusCloudSyncServiceLIZLLL.monitorMpIdsIfNeed(arrayList, "preload");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_UNION_OPENPLATFORM_AUTH_STATUS_CONFIG});
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("union_map")) != null) {
            return jSONObjectOptJSONObject.optString(((MiniAppAuthStorage) aLambdaS842S0100000_11.l0).appId);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "bdp_industry_sdk");
        jSONObject.put("version", ((IndustrySdkDao) aLambdaS842S0100000_11.l0).version);
        jSONObject.put("md5", "");
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, new JSONArray());
        return new PluginFileDao(new PluginMetaInfo(jSONObject, TriggerType.normal, (IndustrySdkDao) aLambdaS842S0100000_11.l0), ((IndustrySdkDao) aLambdaS842S0100000_11.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        long j = 40;
        long j2 = SettingsDAO.getLong(((com.tt.miniapp.preload.PreloadTaskHandler) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext(), 40L, Settings.BDP_PRELOAD_CONFIG, Settings.BdpPreloadConfig.PRELOAD_FIRST_TASK_DELAY);
        if (j2 >= 0) {
            j = j2;
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        PreloadTaskHandler.PreloadTask preloadTaskPoll;
        if (((com.tt.miniapp.preload.PreloadTaskHandler) aLambdaS842S0100000_11.l0).getAppContext().getStartUpTimeMs() == null && (preloadTaskPoll = ((com.tt.miniapp.preload.PreloadTaskHandler) aLambdaS842S0100000_11.l0).mTaskQueue.poll()) != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            preloadTaskPoll.run();
            ((com.tt.miniapp.preload.PreloadTaskHandler) aLambdaS842S0100000_11.l0).reportTaskFinish(preloadTaskPoll, jElapsedRealtime);
            com.tt.miniapp.preload.PreloadTaskHandler preloadTaskHandler = (com.tt.miniapp.preload.PreloadTaskHandler) aLambdaS842S0100000_11.l0;
            preloadTaskHandler.runSchedule(preloadTaskHandler.getTaskDelayInterval());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        return Long.valueOf(SettingsDAO.getLong(((com.tt.miniapp.preload.PreloadTaskHandler) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext(), 10L, Settings.BDP_PRELOAD_CONFIG, Settings.BdpPreloadConfig.PRELOAD_TASK_INTERVAL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((PageTimeline) aLambdaS842S0100000_11.l0).getAppContext().getLog().i("PageTimeLine", "#forceTeaFlush");
        ((com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider) HostProcessHelper.getProvider(com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider.class)).logEventFlush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws Resources.NotFoundException {
        ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
        Application applicationContext = ((MiniAppContext) aLambdaS842S0100000_11.l0).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext");
        String string = ((MiniAppContext) aLambdaS842S0100000_11.l0).getApplicationContext().getResources().getString(R.string.__res_0x7f1177cb);
        Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationCo…screenshot_success_toast)");
        globalInstance.showToast(applicationContext, string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        FrameLayout floatingCapsuleViewContainer = ((MiniAppViewService) ((StopLossViewPage) aLambdaS842S0100000_11.l0).getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getFloatingCapsuleViewContainer();
        if (floatingCapsuleViewContainer.getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(floatingCapsuleViewContainer, 0).setAlpha(0.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((StopLossViewPage) aLambdaS842S0100000_11.l0).getAppContext().getService(JsRuntimeService.class);
        OnNavigationBarButtonClickedApiInvokeParamBuilder onNavigationBarButtonClickedApiInvokeParamBuilderCreate = OnNavigationBarButtonClickedApiInvokeParamBuilder.create();
        onNavigationBarButtonClickedApiInvokeParamBuilderCreate.action(NavigationBarButtonClickedType.HOME.getAction());
        jsRuntimeService.sendJsonDataToJsCore("onNavigationBarButtonClicked", onNavigationBarButtonClickedApiInvokeParamBuilderCreate.build().toJson().toJson()).start();
        ((StopLossViewPage) aLambdaS842S0100000_11.l0).onClickCompany();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((MiniAppViewService) ((StopLossViewPage) aLambdaS842S0100000_11.l0).getAppContext().getService(MiniAppViewService.class)).getMiniAppView().removeLoadingViewWithAnimator();
        ((StopLossViewPage) aLambdaS842S0100000_11.l0).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((com.bytedance.bdp.appbase.service.protocol.im.ImService) ((BdpMenuDialogV2) aLambdaS842S0100000_11.l0).getAppContext().getService(com.bytedance.bdp.appbase.service.protocol.im.ImService.class)).loadRecentContact(new ALambdaS895S0100000_11((BdpMenuDialogV2) aLambdaS842S0100000_11.l0, 151), new ALambdaS895S0100000_11((BdpMenuDialogV2) aLambdaS842S0100000_11.l0, 152));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject config = ((VideoSelectionStrategyModule) aLambdaS842S0100000_11.l0).getConfig();
        if (config == null || (jSONArray = config.optJSONArray("priority_list")) == null) {
            jSONArray = new JSONArray();
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String key = jSONArray.optString(i);
            if (key != null && key.length() != 0) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject srConfig = ((VideoSrStrategyModule) aLambdaS842S0100000_11.l0).getSrConfig();
        JSONArray jSONArrayOptJSONArray = null;
        if (srConfig != null) {
            jSONArrayOptJSONArray = srConfig.optJSONArray("mp_id_block_list");
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Intrinsics.checkNotNull(jSONArrayOptJSONArray);
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && strOptString.length() != 0) {
                    arrayList.add(strOptString);
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject srConfig = ((VideoSrStrategyModule) aLambdaS842S0100000_11.l0).getSrConfig();
        if (srConfig != null) {
            jSONArrayOptJSONArray = srConfig.optJSONArray("unsupported_playback_rate");
        } else {
            jSONArrayOptJSONArray = null;
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Intrinsics.checkNotNull(jSONArrayOptJSONArray);
                arrayList.add(Float.valueOf((float) jSONArrayOptJSONArray.optDouble(i, 0.0d)));
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject srConfig = ((VideoSrStrategyModule) aLambdaS842S0100000_11.l0).getSrConfig();
        JSONArray jSONArrayOptJSONArray = null;
        if (srConfig != null) {
            jSONArrayOptJSONArray = srConfig.optJSONArray("scene_block_list");
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Intrinsics.checkNotNull(jSONArrayOptJSONArray);
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && strOptString.length() != 0) {
                    arrayList.add(strOptString);
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ContextService service = ((NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0).miniAppContext.getService(LineUpService.class);
        NativeNestWebViewLoadBase nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0;
        LineUpService lineUpService = (LineUpService) service;
        lineUpService.updateConfigModel();
        return Boolean.valueOf(lineUpService.isPageNeedLineUp(nativeNestWebViewLoadBase.getMPageUrl(), TextUtils.equals(nativeNestWebViewLoadBase.getMOpenType(), "appLaunch")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(((BaseBundleInfo) aLambdaS842S0100000_11.l0).baseBundle.getBaseBundleModel().getFile("").getAbsoluteFile());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        try {
            ((SplashAdManager) aLambdaS842S0100000_11.l0).getMSplashAdView().parentDialog.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.spl.SplashAdManager$dismissAndReleaseAd$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SplashAdManager", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        HashMap map = new HashMap();
        for (XPluginPkgInfo xPluginPkgInfo : ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJI()) {
            map.put(xPluginPkgInfo.LIZ().id, xPluginPkgInfo.LIZ());
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Object value = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJJJJI.getValue();
        if (value == null) {
            return (List) ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJJJIL.getValue();
        }
        ArrayList arrayList = new ArrayList((List) ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJJJIL.getValue());
        arrayList.add(value);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        HashSet hashSet = new HashSet();
        Iterator<T> it = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJI().iterator();
        while (it.hasNext()) {
            hashSet.add(((XPluginPkgInfo) it.next()).LIZ().id);
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z;
        Iterator<T> it = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJI().iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((XPluginPkgInfo) next).LIZIZ == PackageInfo.Type.Debug) {
                if (next == null) {
                    break;
                }
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        InteractPerfMonitor interactPerfMonitor = (InteractPerfMonitor) aLambdaS842S0100000_11.l0;
        FpsMonitorTask fpsMonitorTask = new FpsMonitorTask(interactPerfMonitor.LIZ, Choreographer.getInstance(), ((InteractPerfMonitor) aLambdaS842S0100000_11.l0).LIZIZ().fpsConfig.monitorFrameCount, ((InteractPerfMonitor) aLambdaS842S0100000_11.l0).LJIIIZ);
        fpsMonitorTask.setMonitorListener(((InteractPerfMonitor) aLambdaS842S0100000_11.l0).LIZLLL);
        interactPerfMonitor.LJFF = fpsMonitorTask;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        SchemaInfo.VersionType versionTypeFrom;
        String it = ((JSONObject) aLambdaS842S0100000_11.l0).optString("versionType");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.length() <= 0 || (versionTypeFrom = SchemaInfo.VersionType.Companion.from(it)) == null) {
            return SchemaInfo.VersionType.current;
        }
        return versionTypeFrom;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = ((MiniAppPkgInfo) aLambdaS842S0100000_11.l0).LIZLLL;
        if (jSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
                return arrayList;
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws ErrorCodeEvent {
        String it = ((MiniAppPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optString("md5");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.length() > 0) {
            MiniAppPkgInfo miniAppPkgInfo = (MiniAppPkgInfo) aLambdaS842S0100000_11.l0;
            if (miniAppPkgInfo.LIZIZ.length() > 0 && miniAppPkgInfo.LIZJ.length() > 0) {
                String strAESDecrypt = SafetyUtil.AESDecrypt(miniAppPkgInfo.LIZIZ, miniAppPkgInfo.LIZJ, it);
                if (strAESDecrypt != null) {
                    return strAESDecrypt;
                }
                ErrorCode.META meta = ErrorCode.META.PARSE_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("encryKey:");
                sb.append(miniAppPkgInfo.LIZIZ);
                sb.append(",encryIV:");
                sb.append(miniAppPkgInfo.LIZJ);
                sb.append(",originMd5:");
                sb.append(it);
                sb.append(",AESDecrypt md5 null");
                throw new ErrorCodeEvent(meta, StringBuilderCache.release(sb), null, null);
            }
            return it;
        }
        throw new ErrorCodeEvent(ErrorCode.META.PARSE_ERROR, "pkgInfo md5 is null", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        Uri.Builder builder = new Uri.Builder();
        if (((PkgFileData) aLambdaS842S0100000_11.l0).LIZLLL.length() == 0) {
            str = "file";
        } else {
            str = "ttplugin";
        }
        Uri.Builder builderScheme = builder.scheme(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((PkgFileData) aLambdaS842S0100000_11.l0).LIZ);
        sb.append(((PkgFileData) aLambdaS842S0100000_11.l0).LIZIZ);
        String string = builderScheme.encodedAuthority(StringBuilderCache.release(sb)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "Builder().scheme(if (xPl…eName).build().toString()");
        return new Regex("[^a-zA-Z0-9./_-]").replace(string, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String[] strArr;
        String strOptString = ((XPluginPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optString("pluginId");
        XPluginPkgInfo xPluginPkgInfo = (XPluginPkgInfo) aLambdaS842S0100000_11.l0;
        PackageInfo.Type type = xPluginPkgInfo.LIZIZ;
        String strOptString2 = xPluginPkgInfo.LIZ.optString("version");
        String strOptString3 = ((XPluginPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optString("pkg_xxhash");
        if (strOptString3.length() != 8) {
            strOptString3 = null;
        }
        JSONArray jSONArrayOptJSONArray = ((XPluginPkgInfo) aLambdaS842S0100000_11.l0).LIZ.optJSONArray("urls");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = jSONArrayOptJSONArray.optString(i);
            }
            if (PluginManager.getEnableDomainSort()) {
                InnerDomainPreConnect.INSTANCE.sortUrls(strArr);
            }
        } else {
            strArr = new String[0];
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\"pluginId\")");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(\"version\")");
        return new PackageInfo(strOptString, type, strOptString2, strArr, strOptString3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        byte[] bArr = ((TTAPkgInfo) aLambdaS842S0100000_11.l0).LIZ;
        if (bArr.length > 4) {
            int iBytesToInt = DecryptUtil.bytesToInt(bArr, 0);
            if (TextUtils.equals(DecryptUtil.bytesToString(((TTAPkgInfo) aLambdaS842S0100000_11.l0).LIZ, 4, 4), "JSON")) {
                try {
                    String strOptString = new JSONObject(DecryptUtil.bytesToString(((TTAPkgInfo) aLambdaS842S0100000_11.l0).LIZ, 8, iBytesToInt - 4)).optString("__ttks");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"__ttks\")");
                    byte[] bytes = strOptString.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    return bytes;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ba.TTAPkgInfo$keySeed$2", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("TTAPkgInfo", "getkeyseed fail", e);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.length() == 0 && (jSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).LJII) != null) {
            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("global");
            if (jSONObjectOptJSONObject3 == null || (jSONObject = jSONObjectOptJSONObject3.optJSONObject("window")) == null) {
                jSONObject = new JSONObject();
            }
        } else {
            JSONObject jSONObjectOptJSONObject4 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("global");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("window");
            } else {
                jSONObjectOptJSONObject = null;
            }
            JSONObject jSONObject3 = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
            if (jSONObject3 != null) {
                jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("window");
            } else {
                jSONObjectOptJSONObject2 = null;
            }
            jSONObject = (JSONObject) AppConfigParser.LIZLLL("window", jSONObjectOptJSONObject, "window", jSONObjectOptJSONObject2);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        }
        String hostAppName = ((AppConfig) aLambdaS842S0100000_11.l0).LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(hostAppName, "hostAppName");
        return new Window(hostAppName, jSONObject, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONArray("navigateToMiniProgramAppIdList");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("navigateToMiniProgramAppIdList");
        } else {
            jSONArrayOptJSONArray = null;
        }
        JSONArray jSONArray = (JSONArray) AppConfigParser.LIZLLL("navigateToMiniProgramAppIdList", jSONArrayOptJSONArray2, "navigateToMiniProgramAppIdList", jSONArrayOptJSONArray);
        if (jSONArray != null && jSONArray.length() != 0) {
            HashSet hashSet = new HashSet();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArray.optString(i));
            }
            return hashSet;
        }
        return Collections.emptySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONArray("pages");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        JSONArray jSONArrayOptJSONArray3 = null;
        if (jSONObject != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("pages");
        } else {
            jSONArrayOptJSONArray = null;
        }
        JSONArray jSONArray = (JSONArray) AppConfigParser.LIZLLL("pages", jSONArrayOptJSONArray2, "pages", jSONArrayOptJSONArray);
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.optString(i));
            }
        }
        JSONArray jSONArrayOptJSONArray4 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONArray("pluginPages");
        JSONObject jSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject2 != null) {
            jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("pluginPages");
        }
        JSONArray jSONArray2 = (JSONArray) AppConfigParser.LIZLLL("pluginPages", jSONArrayOptJSONArray4, "pluginPages", jSONArrayOptJSONArray3);
        if (jSONArray2 != null) {
            int length2 = jSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                arrayList.add(jSONArray2.optString(i2));
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("preloadRule");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("preloadRule");
        } else {
            jSONObjectOptJSONObject = null;
        }
        JSONObject jSONObject2 = (JSONObject) AppConfigParser.LIZLLL("preloadRule", jSONObjectOptJSONObject2, "preloadRule", jSONObjectOptJSONObject);
        if (jSONObject2 != null && jSONObject2.length() != 0) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String root = itKeys.next();
                JSONObject obj = JSONObjectProtectorUtils.getJSONObject(jSONObject2, root);
                Intrinsics.checkNotNullExpressionValue(root, "root");
                Intrinsics.checkNotNullExpressionValue(obj, "obj");
                map.put(root, new PreloadRuleItem(obj));
            }
            return map;
        }
        return Collections.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("redirection");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("redirection");
        } else {
            jSONObjectOptJSONObject = null;
        }
        JSONObject jSONObject2 = (JSONObject) AppConfigParser.LIZLLL("redirection", jSONObjectOptJSONObject2, "redirection", jSONObjectOptJSONObject);
        if (jSONObject2 == null) {
            return Collections.emptyMap();
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject(((AppConfig) aLambdaS842S0100000_11.l0).LJIIIIZZ);
        if (jSONObjectOptJSONObject3 == null) {
            return Collections.emptyMap();
        }
        if (jSONObjectOptJSONObject3.length() == 0) {
            return Collections.emptyMap();
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(key);
            if (jSONObjectOptJSONObject4 != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                map.put(key, new C0IVH(jSONObjectOptJSONObject4));
            }
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONArray("skeleton");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("skeleton");
        } else {
            jSONArrayOptJSONArray = null;
        }
        JSONArray jSONArray = (JSONArray) AppConfigParser.LIZLLL("skeleton", jSONArrayOptJSONArray2, "skeleton", jSONArrayOptJSONArray);
        if (jSONArray != null && jSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.optString(i));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONArray("subPackages");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("subPackages");
        } else {
            jSONArrayOptJSONArray = null;
        }
        JSONArray jSONArray = (JSONArray) AppConfigParser.LIZLLL("subPackages", jSONArrayOptJSONArray2, "subPackages", jSONArrayOptJSONArray);
        if (jSONArray != null && jSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new SubPackageItem(jSONObjectOptJSONObject));
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optJSONObject("whiteDomains");
        JSONObject jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("whiteDomains");
        } else {
            jSONObjectOptJSONObject = null;
        }
        JSONObject jSONObject2 = (JSONObject) AppConfigParser.LIZLLL("whiteDomains", jSONObjectOptJSONObject2, "whiteDomains", jSONObjectOptJSONObject);
        if (jSONObject2 != null && jSONObject2.length() != 0) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(key);
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "valueList.optString(i)");
                        arrayList.add(strOptString);
                    }
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, arrayList);
                }
            }
            return map;
        }
        Map mapEmptyMap = Collections.emptyMap();
        Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "emptyMap<String, List<String>>()");
        return mapEmptyMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString = ((PathConfig) aLambdaS842S0100000_11.l0).getWindow().LIZIZ.optString("overScrollMode", "");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1414557169) {
                if (iHashCode != 104712844) {
                    if (iHashCode == 2005958690 && strOptString.equals("byContent")) {
                        return 1;
                    }
                    return null;
                }
                if (strOptString.equals("never")) {
                    return 2;
                }
                return null;
            }
            if (strOptString.equals("always")) {
                return 0;
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        boolean z;
        PluginManager.PluginEntry pluginEntryMatchXPluginComponentFromIndustry;
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = ((PathConfig) aLambdaS842S0100000_11.l0).LIZLLL.optJSONObject("window");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("usingIndustryComponents")) != null) {
            PathConfig pathConfig = (PathConfig) aLambdaS842S0100000_11.l0;
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String value = jSONArrayOptJSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(value, "value");
                if (value.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    MiniAppMetaInfo miniAppMetaInfo = pathConfig.LIZJ;
                    if (miniAppMetaInfo != null) {
                        synchronized (miniAppMetaInfo.LJJJJZI) {
                            if (miniAppMetaInfo.LJJJJZI.containsKey(value)) {
                                pluginEntryMatchXPluginComponentFromIndustry = (PluginManager.PluginEntry) ((LinkedHashMap) miniAppMetaInfo.LJJJJZI).get(value);
                            } else {
                                pluginEntryMatchXPluginComponentFromIndustry = PluginManager.matchXPluginComponentFromIndustry(value, miniAppMetaInfo);
                                synchronized (miniAppMetaInfo.LJJJJZI) {
                                    miniAppMetaInfo.LJJJJZI.put(value, pluginEntryMatchXPluginComponentFromIndustry);
                                }
                            }
                        }
                    } else {
                        pluginEntryMatchXPluginComponentFromIndustry = null;
                    }
                    map.put(value, pluginEntryMatchXPluginComponentFromIndustry);
                }
            }
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        PathConfig pathConfig;
        PluginManager.PluginEntry pluginEntryLJIILJJIL;
        PathConfig pathConfig2;
        JSONObject jSONObjectOptJSONObject = ((PathConfig) aLambdaS842S0100000_11.l0).LIZLLL.optJSONObject("window");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        PathConfig pathConfig3 = (PathConfig) aLambdaS842S0100000_11.l0;
        MiniAppMetaInfo miniAppMetaInfo = pathConfig3.LIZJ;
        Window window = null;
        if (miniAppMetaInfo != null && (pluginEntryLJIILJJIL = miniAppMetaInfo.LJIILJJIL(pathConfig3.getExtend())) != null) {
            AppConfig appConfigLJ = ((PathConfig) aLambdaS842S0100000_11.l0).LIZIZ.LJ(pluginEntryLJIILJJIL.id);
            if (appConfigLJ != null && (pathConfig2 = appConfigLJ.getPathConfig(pluginEntryLJIILJJIL.getXPluginPath())) != null) {
                window = pathConfig2.getWindow();
            }
        } else {
            String pluginName = PluginFileManager.getPluginName(((PathConfig) aLambdaS842S0100000_11.l0).getExtend());
            if (pluginName != null) {
                PathConfig pathConfig4 = (PathConfig) aLambdaS842S0100000_11.l0;
                AppConfig appConfigLIZIZ = pathConfig4.LIZIZ.LIZIZ(pluginName);
                if (appConfigLIZIZ != null && (pathConfig = appConfigLIZIZ.getPathConfig(pathConfig4.getExtend())) != null) {
                    window = pathConfig.getWindow();
                }
            }
        }
        return new Window(((PathConfig) aLambdaS842S0100000_11.l0).LIZ, jSONObjectOptJSONObject, window);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Set set;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((HashMap) ((PathConfig) aLambdaS842S0100000_11.l0).LJII.getValue()).entrySet().iterator();
        while (it.hasNext()) {
            PluginManager.PluginEntry pluginEntry = (PluginManager.PluginEntry) ((Map.Entry) it.next()).getValue();
            if (pluginEntry != null) {
                linkedHashSet.add(pluginEntry.id);
            }
        }
        HashMap map = (HashMap) ((PathConfig) aLambdaS842S0100000_11.l0).LJIIIZ.getValue();
        PathConfig pathConfig = (PathConfig) aLambdaS842S0100000_11.l0;
        for (Map.Entry entry : map.entrySet()) {
            MiniAppMetaInfo miniAppMetaInfo = pathConfig.LIZJ;
            if (miniAppMetaInfo != null && (set = (Set) miniAppMetaInfo.LJJJJL.getValue()) != null && set.contains(entry.getValue())) {
                linkedHashSet.add(entry.getValue());
            }
        }
        return CollectionsKt___CollectionsKt.toList(linkedHashSet);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        JSONObject jSONObject = ((TabBar) aLambdaS842S0100000_11.l0).LIZ;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("list")) != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("pagePath")) != null && strOptString.length() != 0) {
                    String strCutHtmlSuffix = AppConfigParser.cutHtmlSuffix(strOptString);
                    String strOptString2 = jSONObjectOptJSONObject.optString("iconPath");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "tabObject.optString(\"iconPath\")");
                    String strOptString3 = jSONObjectOptJSONObject.optString("selectedIconPath");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "tabObject.optString(\"selectedIconPath\")");
                    String strOptString4 = jSONObjectOptJSONObject.optString("text");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "tabObject.optString(\"text\")");
                    arrayList.add(new TabBar.TabContent(strCutHtmlSuffix, strOptString2, strOptString3, strOptString4));
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        if (0 != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$183(kotlin.jvm.internal.ALambdaS842S0100000_11 r3) {
        /*
            java.lang.Object r0 = r3.l0
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = (com.bytedance.bdp.app.miniapp.pkg.config.Window) r0
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r0.LIZIZ()
            if (r0 == 0) goto L15
            kotlin.Lazy r0 = r0.LJII
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L15
        L14:
            return r1
        L15:
            java.lang.Object r0 = r3.l0
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = (com.bytedance.bdp.app.miniapp.pkg.config.Window) r0
            org.json.JSONObject r1 = r0.LIZIZ
            java.lang.String r0 = "navigationBarBackgroundColor"
            java.lang.String r3 = r1.optString(r0)
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            int r0 = r3.length()
            if (r0 > 0) goto L30
            r0 = 0
            r1 = 0
            if (r0 == 0) goto L14
        L30:
            int r1 = r3.length()
            r0 = 9
            if (r1 != r0) goto L48
            java.lang.String r2 = "#"
            r0 = 3
            java.lang.String r1 = r3.substring(r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r3 = O.O.C(r2, r1)
        L48:
            java.lang.String r0 = "if (it.length == 9) {\n  …g()\n            } else it"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r0 = "#000000"
            java.lang.String r1 = com.bytedance.bdp.bdpbase.util.UIUtils.rgbaToFullARGBStr(r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$183(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        HashMap map;
        Window windowLIZIZ = ((Window) aLambdaS842S0100000_11.l0).LIZIZ();
        if (windowLIZIZ == null || (map = (HashMap) windowLIZIZ.LJIILL.getValue()) == null) {
            JSONObject jSONObjectOptJSONObject = ((Window) aLambdaS842S0100000_11.l0).LIZIZ.optJSONObject("navigationBarItemVisibilityConfig");
            if (jSONObjectOptJSONObject != null) {
                map = new HashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "configs.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    String strOptString = jSONObjectOptJSONObject.optString(key);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "configs.optString(key)");
                    map.put(key, strOptString);
                }
            } else {
                return null;
            }
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = SettingsDAO.getJSONObject(((CloudDownloadFileApiHandler) aLambdaS842S0100000_11.l0).LIZ.getApplicationContext(), Settings.BDP_DOUYIN_CLOUD_CONFIG, Settings.BdpDouyinCloudConfig.DOWNLOAD);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("whiteList");
        if (jSONArrayOptJSONArray != null) {
            CloudDownloadFileApiHandler cloudDownloadFileApiHandler = (CloudDownloadFileApiHandler) aLambdaS842S0100000_11.l0;
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && CollectionsKt___CollectionsKt.contains(JsonUtils.Companion.jsonArray2List(jSONObjectOptJSONObject.optJSONArray("appId"), true), cloudDownloadFileApiHandler.LIZ.getAppInfo().getAppId())) {
                    return Integer.valueOf(jSONObjectOptJSONObject.optInt("limit", 0));
                }
            }
        }
        return Integer.valueOf(jSONObject.optInt("limit", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = SettingsDAO.getJSONObject(((CloudUploadFileApiHandler) aLambdaS842S0100000_11.l0).LIZ.getApplicationContext(), Settings.BDP_DOUYIN_CLOUD_CONFIG, Settings.BdpDouyinCloudConfig.UPLOAD);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("whiteList");
        if (jSONArrayOptJSONArray != null) {
            CloudUploadFileApiHandler cloudUploadFileApiHandler = (CloudUploadFileApiHandler) aLambdaS842S0100000_11.l0;
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && CollectionsKt___CollectionsKt.contains(JsonUtils.Companion.jsonArray2List(jSONObjectOptJSONObject.optJSONArray("appId"), true), cloudUploadFileApiHandler.LIZ.getAppInfo().getAppId())) {
                    return Integer.valueOf(jSONObjectOptJSONObject.optInt("limit", CameraPositionSearchWaitTime.DEFAULT));
                }
            }
        }
        return Integer.valueOf(jSONObject.optInt("limit", CameraPositionSearchWaitTime.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (((SensitiveServiceImpl) aLambdaS842S0100000_11.l0).isServiceEnable()) {
            try {
                IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusSecurityService.class);
                if (iUnisusService != null) {
                    return (ISecurityService) iUnisusService;
                }
                throw new RuntimeException(UnisusSecurityService.class.getName().concat(" must register service before"));
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sec.sen6.SensitiveServiceImpl$service$2", "inv1", "java/lang/RuntimeException", ProfileManager.VERSION);
                return new ISecurityService() { // from class: X.0Ikj
                    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
                    public final void degradeACTrie() {
                    }

                    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
                    public final UnisusSecurityMaskResult detectAndMaskSensitiveWords(String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        return null;
                    }

                    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
                    public final String getSHA256EncryptedString(String text, byte[] salt) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        Intrinsics.checkNotNullParameter(salt, "salt");
                        return "";
                    }

                    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
                    public final boolean init(String[] filePaths, byte[] salt, byte[] switches) {
                        Intrinsics.checkNotNullParameter(filePaths, "filePaths");
                        Intrinsics.checkNotNullParameter(salt, "salt");
                        Intrinsics.checkNotNullParameter(switches, "switches");
                        return false;
                    }

                    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
                    public final boolean isReady() {
                        return false;
                    }

                    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
                    public final void releaseACTrie() {
                    }

                    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
                    public final ArrayList<UnisusSecuritySearchResult> detectSensitiveWords(String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        return new ArrayList<>();
                    }

                    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
                    public final int patchFiles(String oldFilePath, String newFilePath, String patchFilePath, String expectMD5) {
                        Intrinsics.checkNotNullParameter(oldFilePath, "oldFilePath");
                        Intrinsics.checkNotNullParameter(newFilePath, "newFilePath");
                        Intrinsics.checkNotNullParameter(patchFilePath, "patchFilePath");
                        Intrinsics.checkNotNullParameter(expectMD5, "expectMD5");
                        BdpLogger.i("DefaultSecurityServiceImpl", "patchFiles 调到了默认实现");
                        return -5354;
                    }
                };
            }
        }
        return new ISecurityService() { // from class: X.0Ikj
            @Override // com.bytedance.unisus.uniservice.security.ISecurityService
            public final void degradeACTrie() {
            }

            @Override // com.bytedance.unisus.uniservice.security.ISecurityService
            public final UnisusSecurityMaskResult detectAndMaskSensitiveWords(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return null;
            }

            @Override // com.bytedance.unisus.uniservice.security.ISecurityService
            public final String getSHA256EncryptedString(String text, byte[] salt) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(salt, "salt");
                return "";
            }

            @Override // com.bytedance.unisus.uniservice.security.ISecurityService
            public final boolean init(String[] filePaths, byte[] salt, byte[] switches) {
                Intrinsics.checkNotNullParameter(filePaths, "filePaths");
                Intrinsics.checkNotNullParameter(salt, "salt");
                Intrinsics.checkNotNullParameter(switches, "switches");
                return false;
            }

            @Override // com.bytedance.unisus.uniservice.security.ISecurityService
            public final boolean isReady() {
                return false;
            }

            @Override // com.bytedance.unisus.uniservice.security.ISecurityService
            public final void releaseACTrie() {
            }

            @Override // com.bytedance.unisus.uniservice.security.ISecurityService
            public final ArrayList<UnisusSecuritySearchResult> detectSensitiveWords(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return new ArrayList<>();
            }

            @Override // com.bytedance.unisus.uniservice.security.ISecurityService
            public final int patchFiles(String oldFilePath, String newFilePath, String patchFilePath, String expectMD5) {
                Intrinsics.checkNotNullParameter(oldFilePath, "oldFilePath");
                Intrinsics.checkNotNullParameter(newFilePath, "newFilePath");
                Intrinsics.checkNotNullParameter(patchFilePath, "patchFilePath");
                Intrinsics.checkNotNullParameter(expectMD5, "expectMD5");
                BdpLogger.i("DefaultSecurityServiceImpl", "patchFiles 调到了默认实现");
                return -5354;
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r3 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$234(kotlin.jvm.internal.ALambdaS842S0100000_11 r5) throws com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent {
        /*
            java.lang.Object r0 = r5.l0
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = (com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo) r0
            org.json.JSONObject r1 = r0.allData
            java.lang.String r0 = "value"
            org.json.JSONObject r3 = r1.optJSONObject(r0)
            if (r3 == 0) goto L4a
            java.lang.String r2 = "error"
            boolean r0 = r3.has(r2)
            if (r0 == 0) goto L2b
            java.lang.String r1 = "data"
            boolean r0 = r3.has(r1)
            if (r0 == 0) goto L2b
            int r4 = r3.optInt(r2)
            if (r4 != 0) goto L33
            org.json.JSONObject r3 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r3, r1)
            if (r3 == 0) goto L4a
        L2b:
            java.lang.Object r0 = r5.l0
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = (com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo) r0
            r0.mergeGameMixEngineData(r3)
            return r3
        L33:
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = new com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            X.0IZR r2 = X.C0IZR.b
            java.lang.String r0 = "SERVER_ERROR"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = "local catch meta error!=0"
            r0 = 0
            r3.<init>(r2, r1, r0, r0)
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r3.setSubErrorCode(r0)
            throw r3
        L4a:
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = new com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            com.bytedance.bdp.appbase.errorcode.ErrorCode$META r2 = com.bytedance.bdp.appbase.errorcode.ErrorCode.META.META_DATA_IS_EMPTY
            java.lang.String r1 = "read meta origin data is null"
            r0 = 0
            r3.<init>(r2, r1, r0, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$234(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        int i;
        boolean z;
        String osVersion = ((RegularDeviceInfo) aLambdaS842S0100000_11.l0).getOsVersion();
        if (!TextUtils.isEmpty(osVersion)) {
            int length = osVersion.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) osVersion.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length--;
                }
            }
            String string = osVersion.subSequence(i2, length + 1).toString();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = string.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "android", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((RegularDeviceInfo) aLambdaS842S0100000_11.l0).getOsName());
                sb.append(' ');
                sb.append(string);
                return StringBuilderCache.release(sb);
            }
            return string;
        }
        return osVersion;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpPreloadTimelineUtil.lynxEnvInitStart(MiniGameBaseIniter.getBaseInitPreloadId());
        BdpGameBulletService bdpGameBulletService = (BdpGameBulletService) BdpManager.getInst().getService(BdpGameBulletService.class);
        Application application = (Application) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        bdpGameBulletService.ensureEnvInit(application);
        BdpPreloadTimelineUtil.lynxEnvInitSuc(MiniGameBaseIniter.getBaseInitPreloadId());
        BdpPreloadTimelineUtil.adDependInitStart(MiniGameBaseIniter.getBaseInitPreloadId());
        ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).initAdDepend();
        BdpPreloadTimelineUtil.adDependInitSuc(MiniGameBaseIniter.getBaseInitPreloadId());
        BdpManager.getInst().registerService(BdpOpenApiUrlService.class, new BdpOpenApiUrlServiceImpl());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String appId = ((FestivalGuideHelper) aLambdaS842S0100000_11.l0).getContext().getAppInfo().getAppId();
        if (((FestivalGuideHelper) aLambdaS842S0100000_11.l0).getContext().getCurrentActivity() != null && !TextUtils.isEmpty(appId)) {
            ((UserInfoManager) ((FestivalGuideHelper) aLambdaS842S0100000_11.l0).getContext().getService(UserInfoManager.class)).fetchOpenId(new boolean[]{true}).map(new ALambdaS230S1100000_11((FestivalGuideHelper) aLambdaS842S0100000_11.l0, HostAppInfoUtil.getInstance().getAppId(), 63)).start(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        ((GLiveConfigHelper) aLambdaS842S0100000_11.l0).service.getAppContext().getApplicationContext();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_LIVE_CONFIG);
        if (jSONObjectLIZLLL != null && jSONObjectLIZLLL.length() > 0) {
            ((GLiveConfigHelper) aLambdaS842S0100000_11.l0).mSdkCfgJson = jSONObjectLIZLLL;
            JSONArray jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray(GameSettings.BdpGameLiveConfig.CODE_LIVE_CR_ERR_AUTH.toString());
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    IBdpLiveConst iBdpLiveConst = IBdpLiveConst.INSTANCE;
                    iBdpLiveConst.getCODE_LIVE_CR_FOR_AUTH().add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i, ((Number) CollectionsKt___CollectionsKt.first(iBdpLiveConst.getCODE_LIVE_CR_FOR_AUTH())).intValue())));
                }
            }
        }
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.BDP_GAME_LIVE_CONFIG.toString());
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.length() > 0) {
            ((GLiveConfigHelper) aLambdaS842S0100000_11.l0).mHostCfgJson = jSONObjectLIZIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = SettingsDAO.getJSONObject(((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler) aLambdaS842S0100000_11.l0).getContext().getApplicationContext(), Settings.BDP_DOUYIN_CLOUD_CONFIG, Settings.BdpDouyinCloudConfig.DOWNLOAD);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("whiteList");
        if (jSONArrayOptJSONArray != null) {
            com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler cloudDownloadFileApiHandler = (com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler) aLambdaS842S0100000_11.l0;
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && CollectionsKt___CollectionsKt.contains(JsonUtils.Companion.jsonArray2List(jSONObjectOptJSONObject.optJSONArray("appId"), true), cloudDownloadFileApiHandler.getContext().getAppInfo().getAppId())) {
                    return Integer.valueOf(jSONObjectOptJSONObject.optInt("limit", 0));
                }
            }
        }
        return Integer.valueOf(jSONObject.optInt("limit", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObject = SettingsDAO.getJSONObject(((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler) aLambdaS842S0100000_11.l0).getContext().getApplicationContext(), Settings.BDP_DOUYIN_CLOUD_CONFIG, Settings.BdpDouyinCloudConfig.UPLOAD);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("whiteList");
        if (jSONArrayOptJSONArray != null) {
            com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler cloudUploadFileApiHandler = (com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler) aLambdaS842S0100000_11.l0;
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && CollectionsKt___CollectionsKt.contains(JsonUtils.Companion.jsonArray2List(jSONObjectOptJSONObject.optJSONArray("appId"), true), cloudUploadFileApiHandler.getContext().getAppInfo().getAppId())) {
                    return Integer.valueOf(jSONObjectOptJSONObject.optInt("limit", CameraPositionSearchWaitTime.DEFAULT));
                }
            }
        }
        return Integer.valueOf(jSONObject.optInt("limit", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        View view;
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "firstFrameCallback, addSnapShotView");
        View viewCreatePlaceholderView = ((UnityWebGlGameAbility) aLambdaS842S0100000_11.l0).createPlaceholderView();
        UnityWebGlGameAbility unityWebGlGameAbility = (UnityWebGlGameAbility) aLambdaS842S0100000_11.l0;
        C0J5K c0j5k = unityWebGlGameAbility.rootView;
        if (c0j5k != null) {
            c0j5k.addView(viewCreatePlaceholderView, 1);
            unityWebGlGameAbility.snapshotView = new View(c0j5k.getContext());
            JsRuntime orThrow = ((JsRuntimeService) unityWebGlGameAbility.getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrThrow();
            Intrinsics.checkNotNull(orThrow, "null cannot be cast to non-null type com.minigame.merge.miniapp.jsbridge.TMGRuntime");
            FrameLayout.LayoutParams layoutParams = ((TMGRuntime) orThrow).LJII;
            if (layoutParams != null && (view = unityWebGlGameAbility.snapshotView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            c0j5k.addView(unityWebGlGameAbility.snapshotView, 2);
            unityWebGlGameAbility.firstFrameCallback.invoke(2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0022, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$350(kotlin.jvm.internal.ALambdaS842S0100000_11 r5) {
        /*
            java.lang.Object r0 = r5.l0
            X.0iOA r0 = (X.C1244790iOA) r0
            java.util.List r1 = r0.LJIJI()
            r0 = 0
            if (r1 == 0) goto L1d
            boolean r0 = r1 instanceof java.util.Collection
            r5 = 0
            if (r0 == 0) goto L1e
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
        L1d:
            return r0
        L1e:
            java.util.Iterator r4 = r1.iterator()
        L22:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L19
            java.lang.Object r2 = r4.next()
            X.0IUw r2 = (X.C471670IUw) r2
            if (r2 == 0) goto L22
            X.0IUu r0 = r2.LIZIZ()
            if (r0 == 0) goto L22
            java.util.List r1 = r0.LIZJ()
            if (r1 == 0) goto L22
            java.lang.String r0 = "for_background_report"
            boolean r0 = r1.contains(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L22
            X.0IUu r0 = r2.LIZIZ()
            if (r0 == 0) goto L22
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L22
            java.util.Iterator r3 = r0.iterator()
        L58:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0IUv r0 = (X.C471660IUv) r0
            java.lang.String r1 = r0.LIZ()
            java.lang.String r0 = "disable_for_background"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L58
            if (r2 == 0) goto L22
            r5 = 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$350(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$356(kotlin.jvm.internal.ALambdaS842S0100000_11 r5) {
        /*
            com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo[] r3 = com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LJIIIZ
            int r2 = r3.length
            r1 = 0
        L4:
            if (r1 >= r2) goto L6b
            r4 = r3[r1]
            com.tt.miniapp.process.manager.base.ProcessMonitor r0 = r4.LIZ()
            boolean r0 = r0.isProcessExist()
            if (r0 == 0) goto L45
            com.tt.miniapp.process.manager.base.LaunchBindInfo r0 = r4.getCurBindInfo()
            if (r0 != 0) goto L45
            java.lang.Object r0 = r5.l0
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r0 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r0
            int r0 = r0.groupPriority
            com.minigame.merge.miniapp.GamePkgPreloadHandler.LIZ = r0
            com.tt.SafeBundle r3 = new com.tt.SafeBundle
            r3.<init>()
            com.tt.miniapp.process.manager.base.StartProcessKey r0 = com.tt.miniapp.process.manager.base.StartProcessKey.EntryType
            java.lang.String r1 = r0.key
            com.bytedance.bdp.bdpbase.event.PreloadEntryType$PreloadApp r0 = com.bytedance.bdp.bdpbase.event.PreloadEntryType.PreloadApp.INSTANCE
            java.lang.String r0 = r0.name
            r3.putString(r1, r0)
            com.tt.miniapp.process.manager.base.StartProcessKey r0 = com.tt.miniapp.process.manager.base.StartProcessKey.StartTime
            java.lang.String r2 = r0.key
            long r0 = java.lang.System.currentTimeMillis()
            r3.putLong(r2, r0)
            com.tt.miniapp.process.manager.base.StartProcessKey r0 = com.tt.miniapp.process.manager.base.StartProcessKey.TriggerProcessId
            java.lang.String r2 = r0.key
            int r1 = android.os.Process.myPid()
            monitor-enter(r3)
            goto L48
        L45:
            int r1 = r1 + 1
            goto L4
        L48:
            android.os.Bundle r0 = r3.a     // Catch: java.lang.Throwable -> L4e
            r0.putInt(r2, r1)     // Catch: java.lang.Throwable -> L4e
            goto L51
        L4e:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L51:
            monitor-exit(r3)
            com.tt.miniapp.process.manager.base.ProcessMonitor r0 = r4.LIZ()
            com.bytedance.bdp.bdpbase.ipc.BdpIPC r1 = r0.getBdpIpc()
            java.lang.Class<com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider> r0 = com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider.class
            com.bytedance.bdp.bdpbase.ipc.IpcInterface r1 = r1.create(r0)
            com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider r1 = (com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider) r1
            java.lang.Object r0 = r5.l0
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r0 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r0
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r0.schemaInfo
            r1.preloadPackage(r0, r3)
        L6b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$356(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String appId = ((GameGiftNewServiceImpl) aLambdaS842S0100000_11.l0).context.e.getAppId();
        if (((GameGiftNewServiceImpl) aLambdaS842S0100000_11.l0).context.getCurrentActivity() != null && !TextUtils.isEmpty(appId)) {
            ((UserInfoManager) ((GameGiftNewServiceImpl) aLambdaS842S0100000_11.l0).context.getService(UserInfoManager.class)).fetchOpenId(new boolean[]{true}).map(new ALambdaS948S0100000_11((GameGiftNewServiceImpl) aLambdaS842S0100000_11.l0, 341)).start(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        SharedPreferences.Editor editorEdit;
        BdpAppContext bdpAppContext = ((ShortCutPopupInterceptor) aLambdaS842S0100000_11.l0).LIZ;
        Integer numValueOf = null;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bdpAppContext");
            bdpAppContext = null;
        }
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(bdpAppContext.getApplicationContext(), "mgl_exit_popup");
        if (sharedPreferencesC490270J4kLIZJ != null) {
            editorEdit = sharedPreferencesC490270J4kLIZJ.edit();
        } else {
            editorEdit = null;
        }
        int iIntValue = 0;
        if (sharedPreferencesC490270J4kLIZJ != null) {
            numValueOf = Integer.valueOf(sharedPreferencesC490270J4kLIZJ.getInt("load_cnt", 0) + 1);
        }
        if (editorEdit != null) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) editorEdit;
            sharedPreferencesEditorC490300J4n.putInt("load_cnt", iIntValue);
            sharedPreferencesEditorC490300J4n.putLong("load_time", System.currentTimeMillis());
            sharedPreferencesEditorC490300J4n.apply();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.bdp);
        builder.url(((AwemeFeedWidgetServiceImpl) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getIcon());
        builder.targetFile(new File(((AwemeFeedWidgetServiceImpl) aLambdaS842S0100000_11.l0).getMFeedShrinkImagePath()));
        BdpNetworkManager.Companion.with(((AwemeFeedWidgetServiceImpl) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext()).executeDownload(builder.build(), null);
        BdpLogger.i(((AwemeFeedWidgetServiceImpl) aLambdaS842S0100000_11.l0).mTAG, "preload icon finish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.d("MiniGameCloudAbilityV2", "checkXplayPluginAndInitCloudGame runOnMain");
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        if (iBatManMangerLIZ.LJIIJJI() && !iBatManMangerLIZ.LIZIZ(((MiniGameCloudAbilityV2) aLambdaS842S0100000_11.l0).LIZ.getApplicationContext())) {
            BdpLogger.i("MiniGameCloudAbilityV2", "checkXplayPluginAndInitCloudGame checkXplayPluginIsReady false");
            BdpIPC mainBdpIPC = ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC();
            Intrinsics.checkNotNullExpressionValue(mainBdpIPC, "getInst().getService(Bdp…ass.java).getMainBdpIPC()");
            AwemeMainIpcProvider awemeMainIpcProvider = (AwemeMainIpcProvider) mainBdpIPC.create(AwemeMainIpcProvider.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imczy testHost: provider = ");
            sb.append(awemeMainIpcProvider);
            BdpLogger.i("MiniGameCloudAbilityV2", StringBuilderCache.release(sb));
            BdpPool.execute(new ALambdaS536S0200000_11(awemeMainIpcProvider, (MiniGameCloudAbilityV2) aLambdaS842S0100000_11.l0, 80));
        } else {
            ((MiniGameCloudAbilityV2) aLambdaS842S0100000_11.l0).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (!((FeedDirectPlayCardService) ((MiniGameView) aLambdaS842S0100000_11.l0).getAppContext().getService(FeedDirectPlayCardService.class)).interceptLifecycle()) {
            MiniGameActivityProxyHelper miniGameActivityProxy = ((MiniGameViewService) ((MiniGameView) aLambdaS842S0100000_11.l0).getAppContext().getService(MiniGameViewService.class)).getMiniGameActivityProxy();
            if (miniGameActivityProxy instanceof InterfaceC473960IbX) {
                BdpPool.runOnMain(new ALambdaS536S0200000_11((MiniGameView) aLambdaS842S0100000_11.l0, new BitmapDrawable(((MiniGameView) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext().getResources(), miniGameActivityProxy.getSnapshot(true)), 85));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String string;
        UserInfoManager userInfoManager = (UserInfoManager) ((CpLogServiceImpl) aLambdaS842S0100000_11.l0).getAppContext().getService(UserInfoManager.class);
        C0JJ3 hostClientUserInfo = userInfoManager.getHostClientUserInfo();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(HostAppInfoUtil.getInstance().getAppId());
        sb.append('_');
        sb.append(((CpLogServiceImpl) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getAppId());
        sb.append('_');
        sb.append(hostClientUserInfo.LJI);
        String strRelease = StringBuilderCache.release(sb);
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(((CpLogServiceImpl) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext(), "sp_open_id");
        if (sharedPreferencesC490270J4kLIZJ != null) {
            string = sharedPreferencesC490270J4kLIZJ.getString(strRelease, "");
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return userInfoManager.requestOpenId();
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Application application = ProcessManager.getApplication();
        Class<? extends Service> serviceClass = ((MiniGameLaunchInfo) aLambdaS842S0100000_11.l0).getServiceClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ProcessManager.getApplication().getPackageName());
        String[] strArr = ProcessConstant.GameIdentity;
        sb.append(strArr[((MiniGameLaunchInfo) aLambdaS842S0100000_11.l0).LIZ]);
        String strRelease = StringBuilderCache.release(sb);
        String str = strArr[((MiniGameLaunchInfo) aLambdaS842S0100000_11.l0).LIZ];
        Intrinsics.checkNotNullExpressionValue(str, "ProcessConstant.GameIdentity[index]");
        ProcessMonitor processMonitor = new ProcessMonitor(application, serviceClass, strRelease, str, ProcessType.MiniGame);
        processMonitor.setGetLastBindAppId(new ALambdaS842S0100000_11((MiniGameLaunchInfo) aLambdaS842S0100000_11.l0, 446));
        return processMonitor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniGameLaunchInfoPool.LJIILIIL((LaunchInfo[]) aLambdaS842S0100000_11.l0);
        LaunchInfo[] launchInfoArr = (LaunchInfo[]) aLambdaS842S0100000_11.l0;
        int miniGameAmountThreshold = ResidentMemoryManager.INSTANCE.getMiniGameAmountThreshold();
        if (miniGameAmountThreshold >= 1 && miniGameAmountThreshold < MiniGameLaunchInfoPool.LJIIL() - 1) {
            ArrayList arrayList = new ArrayList();
            for (LaunchInfo launchInfo : launchInfoArr) {
                LaunchBindInfo curBindInfo = launchInfo.getCurBindInfo();
                if (curBindInfo != null) {
                    arrayList.add(TuplesKt.to(launchInfo, curBindInfo));
                }
            }
            if (arrayList.size() > miniGameAmountThreshold) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.0Itl
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        Pair pair = (Pair) obj;
                        Pair pair2 = (Pair) obj2;
                        if (((LaunchBindInfo) pair.getSecond()).activeRt < ((LaunchBindInfo) pair2.getSecond()).activeRt) {
                            return -1;
                        }
                        if (((LaunchBindInfo) pair.getSecond()).activeRt > ((LaunchBindInfo) pair2.getSecond()).activeRt) {
                            return 1;
                        }
                        return 0;
                    }
                });
                int size = arrayList.size() - miniGameAmountThreshold;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (!((LaunchBindInfo) pair.getSecond()).isForeground) {
                        ((LaunchInfo) pair.getFirst()).forceRelease();
                        size--;
                        if (size <= 0) {
                            break;
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Application application = ProcessManager.getApplication();
        Class<? extends Service> serviceClass = ((MiniGameViewLaunchInfo) aLambdaS842S0100000_11.l0).getServiceClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ProcessManager.getApplication().getPackageName());
        String[] strArr = ProcessConstant.GameIdentity;
        sb.append(strArr[((MiniGameViewLaunchInfo) aLambdaS842S0100000_11.l0).LIZ - 5]);
        String strRelease = StringBuilderCache.release(sb);
        String str = strArr[((MiniGameViewLaunchInfo) aLambdaS842S0100000_11.l0).LIZ - 5];
        Intrinsics.checkNotNullExpressionValue(str, "ProcessConstant.GameIdentity[index - 5]");
        ProcessMonitor processMonitor = new ProcessMonitor(application, serviceClass, strRelease, str, ProcessType.MiniGame);
        processMonitor.setGetLastBindAppId(new ALambdaS842S0100000_11((MiniGameViewLaunchInfo) aLambdaS842S0100000_11.l0, 450));
        return processMonitor;
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Context context = (Context) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C491680J9v.LIZLLL(new File(C480980Imr.LJII(context)));
        Context context2 = (Context) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        C491680J9v.LIZLLL(new File(C480980Imr.LJIIIIZZ(context2)));
        Context context3 = (Context) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        C491680J9v.LIZLLL(new File(C480980Imr.LJIIIZ(context3)));
        Context context4 = (Context) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        C491680J9v.LIZLLL(new File(C480980Imr.LJIIJ(context4)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        try {
            C2FeedJingxuanCacheManager c2FeedJingxuanCacheManager = (C2FeedJingxuanCacheManager) aLambdaS842S0100000_11.l0;
            c2FeedJingxuanCacheManager.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2FeedJingxuanCacheManager.LIZIZ());
            sb.append(File.separator);
            sb.append("c2_feed.pb");
            File file = new File(StringBuilderCache.release(sb));
            if (!file.exists()) {
                file = null;
            }
            if (file != null) {
                z = true;
            } else {
                z = false;
            }
            C2FeedJingxuanCacheManager c2FeedJingxuanCacheManager2 = (C2FeedJingxuanCacheManager) aLambdaS842S0100000_11.l0;
            if (((Keva) c2FeedJingxuanCacheManager2.LIZJ.getValue()).getInt(c2FeedJingxuanCacheManager2.LIZIZ, -1) <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z && z2) {
                z3 = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.co.ut.C2FeedJingxuanCacheManager$hasCache$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Boolean.valueOf(z3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str = AppPkgPreloadHandler.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadLiveInteractJsc:");
        sb.append((SchemaInfo) aLambdaS842S0100000_11.l0);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        StartUpModeHelper startUpModeHelper = StartUpModeHelper.INSTANCE;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS842S0100000_11.l0;
        startUpModeHelper.getClass();
        StartModeConfig startModeConfigLIZ = StartUpModeHelper.LIZ(schemaInfo, 2);
        if (Intrinsics.areEqual("child_shared", startModeConfigLIZ.processMode)) {
            ((MiniAppInnerIpcProvider) MiniAppLaunchInfoPool.getAppXProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).preloadLiveInteractRuntime((SchemaInfo) aLambdaS842S0100000_11.l0);
        } else if (Intrinsics.areEqual("host", startModeConfigLIZ.processMode) && ProcessUtil.isMainProcess(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication())) {
            new MiniAppInnerIpcProviderImpl().preloadLiveInteractRuntime((SchemaInfo) aLambdaS842S0100000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (ProcessUtil.isMainProcess(((PreloadTask) aLambdaS842S0100000_11.l0).context)) {
            AppPkgPreloadHandler.preloadPackagePriority = ((PreloadTask) aLambdaS842S0100000_11.l0).groupPriority;
            MiniAppInnerIpcProviderImpl miniAppInnerIpcProviderImpl = new MiniAppInnerIpcProviderImpl();
            PreloadTask preloadTask = (PreloadTask) aLambdaS842S0100000_11.l0;
            if (miniAppInnerIpcProviderImpl.preloadPackage(preloadTask.schemaInfo, preloadTask.taskId, preloadTask.preloadId, preloadTask.extraParams.toBundle())) {
                PreloadRecordUtil.triggerSourcesPreload(((PreloadTask) aLambdaS842S0100000_11.l0).schemaInfo.getAppId(), PreloadRecordUtil.PreloadSources.Predefine);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z;
        BdpAppContextLogger log = ((PkgLoadingView) aLambdaS842S0100000_11.l0).getMAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpTitleBar#onClickBack callbackNotNull=");
        if (((PkgLoadingView) aLambdaS842S0100000_11.l0).getCallback() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        log.i("PkgLoadingView", StringBuilderCache.release(sb));
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((PkgLoadingView) aLambdaS842S0100000_11.l0).getMAppContext().getService(JsRuntimeService.class);
        OnNavigationBarButtonClickedApiInvokeParamBuilder onNavigationBarButtonClickedApiInvokeParamBuilderCreate = OnNavigationBarButtonClickedApiInvokeParamBuilder.create();
        onNavigationBarButtonClickedApiInvokeParamBuilderCreate.action(NavigationBarButtonClickedType.BACK.getAction());
        jsRuntimeService.sendJsonDataToJsCore("onNavigationBarButtonClicked", onNavigationBarButtonClickedApiInvokeParamBuilderCreate.build().toJson().toJson()).start();
        PkgLoadingView.Callback callback = ((PkgLoadingView) aLambdaS842S0100000_11.l0).getCallback();
        if (callback != null) {
            callback.onClickBackButton();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MetaInfo metaInfo;
        MetaInfo metaInfo2;
        Integer navigtionBarConfigBySchema = CustomNavigtionBarConfigHelper.INSTANCE.getNavigtionBarConfigBySchema(((BdpAppContext) aLambdaS842S0100000_11.l0).getAppInfo().getSchemeInfo());
        boolean z = false;
        if (navigtionBarConfigBySchema == null || (navigtionBarConfigBySchema.intValue() != -1 ? !(navigtionBarConfigBySchema.intValue() == 1 || navigtionBarConfigBySchema.intValue() == 2) : !(((metaInfo = ((BdpAppContext) aLambdaS842S0100000_11.l0).getAppInfo().getMetaInfo()) != null && !metaInfo.hasCustomNavigationBarPermission) || ((metaInfo2 = ((BdpAppContext) aLambdaS842S0100000_11.l0).getAppInfo().getMetaInfo()) != null && metaInfo2.isHideLeftContainer)))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MetaInfo metaInfo;
        MetaInfo metaInfo2;
        Integer navigtionBarConfigBySchema = CustomNavigtionBarConfigHelper.INSTANCE.getNavigtionBarConfigBySchema(((BdpAppContext) aLambdaS842S0100000_11.l0).getAppInfo().getSchemeInfo());
        boolean z = true;
        if (navigtionBarConfigBySchema != null && (navigtionBarConfigBySchema.intValue() != -1 ? navigtionBarConfigBySchema.intValue() == 3 || navigtionBarConfigBySchema.intValue() == 2 : ((metaInfo = ((BdpAppContext) aLambdaS842S0100000_11.l0).getAppInfo().getMetaInfo()) != null && !metaInfo.hasCustomNavigationBarPermission) || ((metaInfo2 = ((BdpAppContext) aLambdaS842S0100000_11.l0).getAppInfo().getMetaInfo()) != null && metaInfo2.isHideFeedbackIcon))) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        JSONObject jsonObjectCustomField;
        String remoteDebugUrl = ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getRemoteDebugUrl();
        SchemaInfo schemeInfo = ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("ide_config")) == null || (strOptString = jsonObjectCustomField.optString("local_debug")) == null) {
            strOptString = "false";
        }
        boolean zAreEqual = Intrinsics.areEqual(strOptString, "true");
        boolean z = true;
        if (remoteDebugUrl.length() <= 0 || (((!StringsKt__StringsJVMKt.startsWith$default(remoteDebugUrl, "wss:", false, 2, null) || zAreEqual) && (!StringsKt__StringsJVMKt.startsWith$default(remoteDebugUrl, "ws:", false, 2, null) || !zAreEqual)) || ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getInspectVersion() < 3)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        List<String> listOptListString;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
        List<String> listOptListString2 = null;
        if (settings != null && (jSONObjectOptJSONObject4 = settings.optJSONObject("command_rules")) != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("v8");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject != null) {
            listOptListString2 = MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject, "disable_cdp_methods");
        }
        String appId = ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getAppId();
        if (appId != null && jSONObjectOptJSONObject != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("appid_cdp_config")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(appId)) != null && (listOptListString = MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject3, "disable_cdp_methods")) != null) {
            return listOptListString;
        }
        if (listOptListString2 == null) {
            return CollectionsKt__CollectionsJVMKt.listOf("Page.navigate");
        }
        return listOptListString2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        List<String> listOptListString;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
        List<String> listOptListString2 = null;
        if (settings != null && (jSONObjectOptJSONObject4 = settings.optJSONObject("command_rules")) != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("v8");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject != null) {
            listOptListString2 = MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject, "enable_cdp_scope");
        }
        String appId = ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getAppId();
        if (appId != null && jSONObjectOptJSONObject != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("appid_cdp_config")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(appId)) != null && (listOptListString = MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject3, "enable_cdp_scope")) != null) {
            return listOptListString;
        }
        if (listOptListString2 == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Debugger", "Runtime", "Page", "Profiler", "Log", "Emulation", "Audits", "ServiceWorker", "Inspector", "Target", "DOMDebugger", "HeapProfiler"});
        }
        return listOptListString2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        List<String> listOptListString;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
        List<String> listOptListString2 = null;
        if (settings != null && (jSONObjectOptJSONObject4 = settings.optJSONObject("command_rules")) != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("webview");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject != null) {
            listOptListString2 = MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject, "disable_cdp_methods");
        }
        String appId = ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getAppId();
        if (appId != null && jSONObjectOptJSONObject != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("appid_cdp_config")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(appId)) != null && (listOptListString = MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject3, "disable_cdp_methods")) != null) {
            return listOptListString;
        }
        if (listOptListString2 == null) {
            return CollectionsKt__CollectionsJVMKt.listOf("Network.getCookies");
        }
        return listOptListString2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        List<String> listOptListString;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
        List<String> listOptListString2 = null;
        if (settings != null && (jSONObjectOptJSONObject4 = settings.optJSONObject("command_rules")) != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("webview");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject != null) {
            listOptListString2 = MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject, "enable_cdp_scope");
        }
        String appId = ((RemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getAppId();
        if (appId != null && jSONObjectOptJSONObject != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("appid_cdp_config")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(appId)) != null && (listOptListString = MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject3, "enable_cdp_scope")) != null) {
            return listOptListString;
        }
        if (listOptListString2 == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"CSS", "DOM", "Overlay", "DOMStorage", "Network", "Profiler", "HeapProfiler"});
        }
        return listOptListString2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        String protocol;
        SchemaInfo.Host host;
        JSONObject jSONObject = new JSONObject();
        RemoteDebugStorage remoteDebugStorage = (RemoteDebugStorage) aLambdaS842S0100000_11.l0;
        SchemaInfo schemeInfo = remoteDebugStorage.getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (protocol = schemeInfo.getProtocol()) == null) {
            protocol = "sslocal";
        }
        SchemaInfo schemeInfo2 = remoteDebugStorage.getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo2 == null || (host = schemeInfo2.getHost()) == null) {
            host = SchemaInfo.Host.MICROAPP;
        }
        jSONObject.put("securityOrigin", new Uri.Builder().scheme(protocol).authority(host.getValue()).build().toString());
        jSONObject.put("isLocalStorage", true);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        miniAppBaseBundleManager.getClass();
        if (!Intrinsics.areEqual(((JsWorker) aLambdaS842S0100000_11.l0).getBaseBundle().getBaseBundleModel().getVersionInfo().getUpdateVersionStr(), MiniAppBaseBundleManager.LIZJ(application, false).getBaseBundleModel().getVersionInfo().getUpdateVersionStr()) && ((JsWorker) aLambdaS842S0100000_11.l0).canReleaseWorker(true)) {
            ((JsWorker) aLambdaS842S0100000_11.l0).release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final PageRouteParams mParams;
        AppbrandSinglePage page;
        SwitcherTipView switcherTipView = (SwitcherTipView) ((WebKernelSwitcherComponent) aLambdaS842S0100000_11.l0).rootView;
        if (switcherTipView != null) {
            switcherTipView.dismiss();
        }
        WebViewManager.IRender webViewRuntime = ((WebKernelSwitcherComponent) aLambdaS842S0100000_11.l0).getWebViewRuntime();
        if (webViewRuntime != null && (page = webViewRuntime.getPage()) != null) {
            mParams = page.getMParams();
        } else {
            mParams = null;
        }
        final WebKernelSwitcherComponent webKernelSwitcherComponent = (WebKernelSwitcherComponent) aLambdaS842S0100000_11.l0;
        if (webKernelSwitcherComponent.isForeground) {
            webKernelSwitcherComponent.getLogic().restartPageOrMiniApp(((WebKernelSwitcherComponent) aLambdaS842S0100000_11.l0).getMiniAppContext(), mParams);
        } else {
            webKernelSwitcherComponent.pendingRunnable = new Runnable() { // from class: com.tt.miniapp.kernel.WebKernelSwitcherComponent$showLoadingProgress$1$onLoadSucceed$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    webKernelSwitcherComponent.getLogic().restartPageOrMiniApp(webKernelSwitcherComponent.getMiniAppContext(), mParams);
                }
            };
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject configDetail = ((LineUpConfigModel) aLambdaS842S0100000_11.l0).getConfigDetail();
        if (configDetail != null && (jSONArrayOptJSONArray = configDetail.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) != null) {
            HashSet hashSet = new HashSet();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                if (string != null && string.length() != 0) {
                    hashSet.add(string);
                }
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LineUp Config [appId: ");
                sb.append(((LineUpConfigModel) aLambdaS842S0100000_11.l0).appId);
                sb.append(", detail: ");
                sb.append(((LineUpConfigModel) aLambdaS842S0100000_11.l0).getConfigDetail());
                sb.append(']');
                BdpLogger.d("LineUpConfigModel", StringBuilderCache.release(sb));
                return hashSet;
            }
            return hashSet;
        }
        return Collections.emptySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppCloudSync.INSTANCE.getClass();
        long jLIZJ = MiniAppCloudSync.LIZJ();
        Intent intent = new Intent("miniapp_cloud_sync_update");
        intent.setPackage(((Application) aLambdaS842S0100000_11.l0).getPackageName());
        intent.putExtra("cloud_timestamp", jLIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send cloud update broadcast, stamp=");
        sb.append(jLIZJ);
        BdpLogger.i("MiniAppCloudSync", StringBuilderCache.release(sb));
        ((Application) aLambdaS842S0100000_11.l0).sendBroadcast(intent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getAppContext().getService(JsRuntimeService.class);
        OnNavigationBarButtonClickedApiInvokeParamBuilder onNavigationBarButtonClickedApiInvokeParamBuilderCreate = OnNavigationBarButtonClickedApiInvokeParamBuilder.create();
        onNavigationBarButtonClickedApiInvokeParamBuilderCreate.action(NavigationBarButtonClickedType.BACK.getAction());
        jsRuntimeService.sendJsonDataToJsCore("onNavigationBarButtonClicked", onNavigationBarButtonClickedApiInvokeParamBuilderCreate.build().toJson().toJson()).start();
        ((MiniAppViewService) ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getAppContext().getService(MiniAppViewService.class)).goBackOrFinish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String mPagePath;
        String strRelease;
        String strRelease2 = "";
        if (((AppbrandSinglePage) aLambdaS842S0100000_11.l0).isFirstPagePath()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append("firstPage");
            strRelease2 = StringBuilderCache.release(sb);
        }
        String mPagePath2 = ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getMPagePath();
        if ((mPagePath2 != null && StringsKt__StringsJVMKt.startsWith$default(mPagePath2, "bdp_industry_sdk/", false, 2, null)) || ((mPagePath = ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getMPagePath()) != null && StringsKt__StringsJVMKt.startsWith$default(mPagePath, "bdp_dynamic_plugins/", false, 2, null))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease2);
            if (TextUtils.isEmpty(strRelease2)) {
                strRelease = ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getMPagePath();
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(',');
                sb3.append(((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getMPagePath());
                strRelease = StringBuilderCache.release(sb3);
            }
            sb2.append(strRelease);
            return StringBuilderCache.release(sb2);
        }
        return strRelease2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        File fileLIZIZ = ((IndustrySdkDao) aLambdaS842S0100000_11.l0).LIZIZ("sdk-config.json");
        String string = IOUtils.readString(fileLIZIZ.getAbsolutePath(), "utf-8");
        try {
            return new JSONObject(string);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ind2.ind7", "csdconj", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSdkConfigJson fileExist:");
            sb.append(fileLIZIZ.exists());
            sb.append(" file:");
            sb.append(fileLIZIZ.getAbsolutePath());
            sb.append(" json:");
            sb.append(string);
            BdpLogger.e("IndustrySdkDao", StringBuilderCache.release(sb));
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.i(((UnisusAppSettings) aLambdaS842S0100000_11.l0).TAG, "init");
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusSettingsService.class);
        if (iUnisusService != null) {
            UnisusSettings unisusSettings = ((UnisusSettingsService) iUnisusService).get(((UnisusAppSettings) aLambdaS842S0100000_11.l0).id);
            UnisusAppSettings unisusAppSettings = (UnisusAppSettings) aLambdaS842S0100000_11.l0;
            unisusSettings.registerListener(unisusAppSettings.updateListener);
            if (ProcessUtil.isMainProcess(unisusAppSettings.context)) {
                unisusSettings.clean();
            }
            return unisusSettings;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UnisusSettingsService.class.getName());
        sb.append(" must register service before");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpLogger.i(((UnisusMiniGameSettings) aLambdaS842S0100000_11.l0).TAG, "init", Log.getStackTraceString(new Throwable()));
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusSettingsService.class);
        if (iUnisusService != null) {
            UnisusSettings unisusSettings = ((UnisusSettingsService) iUnisusService).get(((UnisusMiniGameSettings) aLambdaS842S0100000_11.l0).id);
            UnisusMiniGameSettings unisusMiniGameSettings = (UnisusMiniGameSettings) aLambdaS842S0100000_11.l0;
            unisusSettings.registerListener(unisusMiniGameSettings.updateListener);
            if (ProcessUtil.isMainProcess(unisusMiniGameSettings.context)) {
                unisusSettings.clean();
            }
            return unisusSettings;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UnisusSettingsService.class.getName());
        sb.append(" must register service before");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "bdp_industry_sdk_sub");
        jSONObject.put("version", ((IndustrySdkDao) aLambdaS842S0100000_11.l0).version);
        jSONObject.put("md5", ((IndustrySdkDao) aLambdaS842S0100000_11.l0).LJI.getValue());
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, new JSONArray().put(((IndustrySdkDao) aLambdaS842S0100000_11.l0).LJFF.getValue()));
        return new PluginFileDao(new PluginMetaInfo(jSONObject, TriggerType.normal, (IndustrySdkDao) aLambdaS842S0100000_11.l0), ((IndustrySdkDao) aLambdaS842S0100000_11.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws Exception {
        if (((NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0).mWebView.getMWebViewProfiler() == null) {
            NativeNestWebViewLoadBase nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0;
            nativeNestWebViewLoadBase.mWebView.setMWebViewProfiler(new C0JCQ(nativeNestWebViewLoadBase.miniAppContext));
            C0JCQ mWebViewProfiler = ((NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0).mWebView.getMWebViewProfiler();
            if (mWebViewProfiler != null) {
                NestWebView nestWebView = ((NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0).mWebView;
                int i = nestWebView.webviewId;
                String routeId = nestWebView.getRouteId();
                mWebViewProfiler.LIZJ = routeId;
                ((MpTimeLineReporterService) mWebViewProfiler.LIZIZ.getService(MpTimeLineReporterService.class)).bindRenderViewIdAndRouteId(i, routeId);
            }
        }
        if (((NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0).isWebViewEnableTrace()) {
            ((NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0).mWebView.startTrace();
        } else {
            C0JCQ mWebViewProfiler2 = ((NativeNestWebViewLoadBase) aLambdaS842S0100000_11.l0).mWebView.getMWebViewProfiler();
            if (mWebViewProfiler2 != null) {
                mWebViewProfiler2.LIZIZ(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Iterator<String> itKeys;
        HashMap map = new HashMap();
        JSONObject jSONObject = (JSONObject) ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJIIZILJ.getValue();
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String lynxUrl = JSONObjectProtectorUtils.getJSONObject(jSONObject, next).optString("schema");
                Intrinsics.checkNotNullExpressionValue(lynxUrl, "lynxUrl");
                map.put(next, new C0IVI(lynxUrl));
            }
        }
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS842S0100000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("meta: ");
        sb.append(System.identityHashCode(miniAppMetaInfo));
        sb.append("  keys=");
        sb.append(map.keySet());
        BdpLogger.i("MiniAppMetaInfo", StringBuilderCache.release(sb));
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject dynamicResourcesAllocation = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getDynamicResourcesAllocation();
        HashMap map = null;
        if (dynamicResourcesAllocation != null && (jSONArrayOptJSONArray = dynamicResourcesAllocation.optJSONArray("component_lists")) != null) {
            map = new HashMap();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                String pagePath = jSONObjectOptJSONObject.optString("key");
                Set set = CollectionsKt___CollectionsKt.toSet(JsonUtils.Companion.jsonArray2List(jSONObjectOptJSONObject.optJSONArray("value"), true));
                Intrinsics.checkNotNullExpressionValue(pagePath, "pagePath");
                map.put(pagePath, set);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("componentList: ");
            sb.append(map);
            BdpLogger.i("MiniAppMetaInfo", StringBuilderCache.release(sb));
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String xPluginPath;
        JSONObject jSONObjectOptJSONObject = ((JSONObject) ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJJIJIL.getValue()).optJSONObject("extension_map");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String pagePath = itKeys.next();
                String extendPath = jSONObjectOptJSONObject.optString(pagePath);
                MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS842S0100000_11.l0;
                Intrinsics.checkNotNullExpressionValue(extendPath, "extendPath");
                PluginManager.PluginEntry pluginEntryLJIILJJIL = miniAppMetaInfo.LJIILJJIL(extendPath);
                if (pluginEntryLJIILJJIL != null && (xPluginPath = pluginEntryLJIILJJIL.getXPluginPath()) != null) {
                    extendPath = xPluginPath;
                }
                if (pagePath != null && pagePath.length() != 0 && extendPath.length() != 0) {
                    Intrinsics.checkNotNullExpressionValue(pagePath, "pagePath");
                    map.put(pagePath, extendPath);
                }
            }
            return map;
        }
        return Collections.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z;
        HashMap map = new HashMap();
        try {
            String strOptString = ((JSONObject) ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJJIJIL.getValue()).optString("lynx_component_map");
            if (strOptString != null && strOptString.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                JSONObject jSONObject = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "lynxMapJSON.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, key);
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, JsonUtils.Companion.jsonArray2List(jSONArray, true));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.MiniAppMetaInfo$lynxComponentMap$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            if (DebugUtil.DEBUG) {
                BdpLogger.e("MiniAppMetaInfo", th);
            }
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        JSONObject jSONObject = (JSONObject) ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJJJ.getValue();
        String str = null;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectPut = new JSONObject().put("pluginId", jSONObject.optString("pluginId")).put("version", jSONObject.optString("version")).put("urls", new JSONArray().put(jSONObject.optString("url")));
        String strOptString = jSONObject.optString("pkg_xxhash");
        if (strOptString.length() == 8) {
            str = strOptString;
        }
        JSONObject preObj = jSONObjectPut.put("pkg_xxhash", str);
        Intrinsics.checkNotNullExpressionValue(preObj, "preObj");
        return new XPluginPkgInfo(preObj, PackageInfo.Type.Preview, ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).currentTimeStamp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        int iIntValue;
        MiniAppMetaLoader miniAppMetaLoader = MiniAppMetaLoader.LIZ;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS842S0100000_11.l0;
        miniAppMetaLoader.getClass();
        RequestType mainType = miniAppMetaInfo.triggerType.getMainType();
        if (mainType != RequestType.normal && (iIntValue = ((Number) miniAppMetaInfo.LJJII.getValue()).intValue()) > 0 && iIntValue > MiniAppCloudSync.INSTANCE.getCloudConfigVersion()) {
            UnisusCloudSyncService.RequestType requestType = UnisusCloudSyncService.RequestType.CHECK_VERSION;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("metaUpdate_");
            sb.append(mainType);
            MiniAppCloudSync.LJII(requestType, StringBuilderCache.release(sb), true, iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws ErrorCodeEvent {
        MiniAppPkgInfo miniAppPkgInfo = (MiniAppPkgInfo) aLambdaS842S0100000_11.l0;
        JSONObject jSONObject = miniAppPkgInfo.LIZLLL;
        if (jSONObject == null) {
            return miniAppPkgInfo.getMd5();
        }
        String it = jSONObject.optString("md5");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.length() > 0) {
            MiniAppPkgInfo miniAppPkgInfo2 = (MiniAppPkgInfo) aLambdaS842S0100000_11.l0;
            if (miniAppPkgInfo2.LIZIZ.length() <= 0 || miniAppPkgInfo2.LIZJ.length() <= 0) {
                return it;
            }
            String strAESDecrypt = SafetyUtil.AESDecrypt(miniAppPkgInfo2.LIZIZ, miniAppPkgInfo2.LIZJ, it);
            if (strAESDecrypt != null) {
                return strAESDecrypt;
            }
            ErrorCode.META meta = ErrorCode.META.PARSE_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encryKey:");
            sb.append(miniAppPkgInfo2.LIZIZ);
            sb.append(",encryIV:");
            sb.append(miniAppPkgInfo2.LIZJ);
            sb.append(",originMd5:");
            sb.append(it);
            sb.append(",AESDecrypt backup md5 null");
            throw new ErrorCodeEvent(meta, StringBuilderCache.release(sb), null, null);
        }
        throw new ErrorCodeEvent(ErrorCode.META.PARSE_ERROR, "pkgInfo backup md5 is null", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniAppPkgReader miniAppPkgReader = (MiniAppPkgReader) aLambdaS842S0100000_11.l0;
        boolean z = false;
        if (miniAppPkgReader.pkgInfo.LIZLLL != null) {
            String strLJIIIIZZ = miniAppPkgReader.fileDao.metaInfo.LJIIIIZZ();
            if (strLJIIIIZZ.length() <= 0) {
                strLJIIIIZZ = null;
            }
            if (PkgAbTestHelper.LIZ(strLJIIIIZZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("build_tag ");
                sb.append(strLJIIIIZZ);
                sb.append(" is blocked, appId:");
                sb.append(((MiniAppPkgReader) aLambdaS842S0100000_11.l0).fileDao.metaInfo.appId);
                sb.append(" use backup pkgInfo");
                BdpLogger.i("PkgReader", StringBuilderCache.release(sb));
                return Boolean.TRUE;
            }
            if (!KernelInitFlag.LIZ() && ((Boolean) ReusePkgManager.LIZJ.getValue()).booleanValue()) {
                return Boolean.TRUE;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((MiniAppPkgReader) aLambdaS842S0100000_11.l0).fileDao.metaInfo.appId);
            sb2.append('_');
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "sttpkg";
            }
            sb2.append(strLJIIIIZZ);
            String strRelease = StringBuilderCache.release(sb2);
            SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences(((MiniAppPkgReader) aLambdaS842S0100000_11.l0).LIZ, "bdp_sttpkg_exception");
            if (Intrinsics.areEqual(sharedPreferences.getString(strRelease, "empty"), ((MiniAppPkgReader) aLambdaS842S0100000_11.l0).fileDao.metaInfo.version)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("has decode error, appId_tag:");
                sb3.append(strRelease);
                sb3.append(" use backup pkgInfo");
                BdpLogger.i("PkgReader", StringBuilderCache.release(sb3));
                z = true;
            } else {
                sharedPreferences.edit().remove(strRelease).apply();
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        ArrayList<String> arrayList;
        JSONObject jSONObject;
        String strOptString2 = null;
        if (((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.length() == 0 && (jSONObject = ((AppConfig) aLambdaS842S0100000_11.l0).LJII) != null) {
            strOptString = jSONObject.optString("entryPagePath");
            if (strOptString == null) {
                strOptString = "";
            }
        } else {
            String strOptString3 = ((AppConfig) aLambdaS842S0100000_11.l0).appConfigJson.optString("entryPagePath");
            JSONObject jSONObject2 = ((AppConfig) aLambdaS842S0100000_11.l0).LIZ;
            if (jSONObject2 != null) {
                strOptString2 = jSONObject2.optString("entryPagePath");
            }
            strOptString = (String) AppConfigParser.LIZLLL("entryPagePath", strOptString3, "entryPagePath", strOptString2);
        }
        if (strOptString != null && strOptString.length() != 0 && (((AppConfig) aLambdaS842S0100000_11.l0).LIZ().contains(strOptString) || ((arrayList = ((AppConfig) aLambdaS842S0100000_11.l0).LJ) != null && arrayList.contains(strOptString)))) {
            return AppConfigParser.cutHtmlSuffix(strOptString);
        }
        if (((AppConfig) aLambdaS842S0100000_11.l0).LIZ().size() > 0) {
            return AppConfigParser.cutHtmlSuffix(((AppConfig) aLambdaS842S0100000_11.l0).LIZ().get(0));
        }
        BdpLogger.e("AppConfig", "app config path list is empty!");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        String str;
        Set set;
        String xPluginPath;
        JSONObject jSONObject = new JSONObject();
        Iterator<T> it = ((PathConfig) aLambdaS842S0100000_11.l0).LIZ().iterator();
        while (it.hasNext()) {
            jSONObject.put((String) it.next(), "");
        }
        for (Map.Entry entry : ((HashMap) ((PathConfig) aLambdaS842S0100000_11.l0).LJII.getValue()).entrySet()) {
            String str2 = (String) entry.getKey();
            PluginManager.PluginEntry pluginEntry = (PluginManager.PluginEntry) entry.getValue();
            if (pluginEntry == null || (xPluginPath = pluginEntry.getXPluginPath()) == null) {
                xPluginPath = "";
            }
            jSONObject.put(str2, xPluginPath);
        }
        HashMap map = (HashMap) ((PathConfig) aLambdaS842S0100000_11.l0).LJIIIZ.getValue();
        PathConfig pathConfig = (PathConfig) aLambdaS842S0100000_11.l0;
        for (Map.Entry entry2 : map.entrySet()) {
            MiniAppMetaInfo miniAppMetaInfo = pathConfig.LIZJ;
            if (miniAppMetaInfo != null && (set = (Set) miniAppMetaInfo.LJJJJL.getValue()) != null && set.contains(entry2.getValue())) {
                str = "";
            } else {
                str = "no xplugin permission";
            }
            jSONObject.put((String) entry2.getKey(), str);
        }
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String annieUpdateVersionStr;
        IBaseBundleVersionInfo versionInfo;
        AnnieContainerContextService annieContainerContextService = (AnnieContainerContextService) ((C490060J3p) aLambdaS842S0100000_11.l0).a.getService(AnnieContainerContextService.class);
        BaseBundleModel baseBundle = ((JsRuntimeService) ((C490060J3p) aLambdaS842S0100000_11.l0).a.getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle == null || (versionInfo = baseBundle.getBaseBundleModel().getVersionInfo()) == null || (annieUpdateVersionStr = versionInfo.getAnnieUpdateVersionStr()) == null) {
            annieUpdateVersionStr = "null";
        }
        ((PageTimeline) ((C490060J3p) aLambdaS842S0100000_11.l0).a.getService(PageTimeline.class)).createLynxViewEvent(((C490060J3p) aLambdaS842S0100000_11.l0).getParams().routeId, ((C490060J3p) aLambdaS842S0100000_11.l0).getCreateStartTimestamp(), ((C490060J3p) aLambdaS842S0100000_11.l0).getCreateEndTimestamp(), ((C490060J3p) aLambdaS842S0100000_11.l0).getUsePreloadModel(), ((C490060J3p) aLambdaS842S0100000_11.l0).getParams().transformedUrl, ((C490060J3p) aLambdaS842S0100000_11.l0).o, annieContainerContextService.getJsRuntimeFrom(), annieContainerContextService.getJsRuntimeCreateTime(), annieUpdateVersionStr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws NumberFormatException {
        int i;
        JSONObject jSONObjectOptJSONObject;
        boolean z = false;
        int gameTechType = 1;
        try {
            if (((SchemaInfo) aLambdaS842S0100000_11.l0).getAppId().length() == 20) {
                String strSubstring = ((SchemaInfo) aLambdaS842S0100000_11.l0).getAppId().substring(18);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                CharsKt.checkRadix(16);
                i = Integer.parseInt(strSubstring, 16);
            } else {
                SchemaInfo.Companion companion = SchemaInfo.Companion;
                if (!companion.getUC_APP_SET$bdp_base_release().contains(((SchemaInfo) aLambdaS842S0100000_11.l0).getAppId())) {
                    if (companion.getLYNX_APP_ID_SET$bdp_base_release().contains(((SchemaInfo) aLambdaS842S0100000_11.l0).getAppId())) {
                        i = 10;
                    } else {
                        String customField = ((SchemaInfo) aLambdaS842S0100000_11.l0).getCustomField("tech_type");
                        if (customField != null) {
                            i = Integer.parseInt(customField);
                        } else {
                            i = ((SchemaInfo) aLambdaS842S0100000_11.l0).defaultTechType;
                        }
                    }
                } else {
                    i = 7;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.sc.SchemaInfo$techType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("SchemaInfo", e);
            i = ((SchemaInfo) aLambdaS842S0100000_11.l0).defaultTechType;
        }
        JSONObject bdpLog = ((SchemaInfo) aLambdaS842S0100000_11.l0).getBdpLog();
        if (bdpLog != null && (jSONObjectOptJSONObject = bdpLog.optJSONObject("_key_interactive")) != null && jSONObjectOptJSONObject.optInt("use_interactive_sdk", 0) == 1) {
            z = true;
        }
        if (i == 2 && z) {
            i = 17;
        }
        if (i != 16 || !((SchemaInfo) aLambdaS842S0100000_11.l0).isLiveInteractTool()) {
            gameTechType = i;
        }
        if (gameTechType == 2 || gameTechType == 7) {
            gameTechType = ((BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)).getGameTechType(gameTechType, ((SchemaInfo) aLambdaS842S0100000_11.l0).getAppId());
        }
        return Integer.valueOf(gameTechType);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        JSONObject settingJson;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zOptBoolean;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService != null) {
            settingJson = bdpHostSettingService.getSettingJson("bdp_sensitive_detect");
        } else {
            settingJson = null;
        }
        if (!((BlockPageManager) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().isLocalTest() && SettingsDAO.getInt(((BlockPageManager) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext(), 0, Settings.TT_TMA_SWITCH, Settings.TmaSwitch.PAGE_BLOCK) == 1) {
            z = false;
        } else {
            z = true;
        }
        if ((settings != null && settings.optBoolean("enable_shield_page_optimize", false)) || (settingJson != null && settingJson.optBoolean("enable_shield_page_optimize", false))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((settings != null && settings.optBoolean("enable_shield_page_hash", false)) || (settingJson != null && settingJson.optBoolean("enable_shield_page_hash", false))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (settings != null) {
            zOptBoolean = settings.optBoolean("enable_back_activity_block", true);
        } else {
            zOptBoolean = true;
        }
        C481450Inc c481450Inc = new C481450Inc(z, z2, z3, zOptBoolean);
        BdpLogger.i("BlockPageManager", c481450Inc);
        return c481450Inc;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        BdpAnimationConfig bdpAnimationConfig;
        GLiveLottieUtil gLiveLottieUtil = GLiveLottieUtil.INSTANCE;
        Object iconAnim = gLiveLottieUtil.getIconAnim(((GLiveUIBar) aLambdaS842S0100000_11.l0).mContext);
        if (iconAnim instanceof File) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init iconAnim FILE STREAM(");
            File file = (File) iconAnim;
            sb.append(file.getAbsolutePath());
            sb.append(')');
            BdpLogger.d("GLive.client.m.living.ui.bar", StringBuilderCache.release(sb));
            bdpAnimationConfig = new BdpAnimationConfig(BdpAnimationConfig.ResMode.JSON_STREAM, new FileInputStream(file), Integer.valueOf(gLiveLottieUtil.getIconAnimImage()), false, BdpAnimationConfig.LifecycleListener.EMPTY, AFLambdaS364S0000000_11.get$arr$(26));
        } else if (iconAnim instanceof String) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init iconAnim URL(");
            sb2.append(iconAnim);
            sb2.append(')');
            BdpLogger.d("GLive.client.m.living.ui.bar", StringBuilderCache.release(sb2));
            bdpAnimationConfig = new BdpAnimationConfig(BdpAnimationConfig.ResMode.URL, iconAnim, Integer.valueOf(gLiveLottieUtil.getIconAnimImage()), false, BdpAnimationConfig.LifecycleListener.EMPTY, AFLambdaS364S0000000_11.get$arr$(26));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("init iconAnim EMPTY(");
            sb3.append(gLiveLottieUtil.getIconAnimImage());
            sb3.append(')');
            BdpLogger.d("GLive.client.m.living.ui.bar", StringBuilderCache.release(sb3));
            bdpAnimationConfig = new BdpAnimationConfig(BdpAnimationConfig.ResMode.EMPTY, "", Integer.valueOf(gLiveLottieUtil.getIconAnimImage()), false, BdpAnimationConfig.LifecycleListener.EMPTY, AFLambdaS364S0000000_11.get$arr$(26));
        }
        int i = ((GLiveUIBar) aLambdaS842S0100000_11.l0).mLivingIconSiz;
        bdpAnimationConfig.setTargetBounds(new Rect(0, 0, i, i));
        BdpPool.runOnMain(new ALambdaS536S0200000_11((GLiveUIBar) aLambdaS842S0100000_11.l0, bdpAnimationConfig, 65));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        String appId = ((AppLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.getAppInfo().getAppId();
        if (appId != null) {
            final AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS842S0100000_11.l0;
            Application applicationContext = appLaunchScheduler.LIZ.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "mApp.applicationContext");
            String string = DebugSettingHelper.getSpecificVersionSp(applicationContext).getString(appId, null);
            if (string != null && ((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode()) {
                final JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(string);
                int iOptInt = jSONObjectSafeToJsonObj.optInt("mode");
                MiniAppContext miniAppContext = appLaunchScheduler.LIZ;
                if (iOptInt == 0) {
                    str = "latest_version";
                } else {
                    str = "scan_version";
                }
                DebugSettingHelper.reportEasterEggUseInfo(miniAppContext, "easter_schema", str);
                final SchemaInfo schemeInfo = appLaunchScheduler.LIZ.getAppInfo().getSchemeInfo();
                if (schemeInfo != null && StringsKt__StringsJVMKt.equals(schemeInfo.getLaunchFrom(), "scan", true) && jSONObjectSafeToJsonObj.optString("origin_schema", null) != null) {
                    BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                    builder.setTitle(appLaunchScheduler.LIZ.getApplicationContext().getString(R.string.__res_0x7f115ad1));
                    builder.setContent(appLaunchScheduler.LIZ.getApplicationContext().getString(R.string.__res_0x7f115ad0));
                    builder.setContentSize(10);
                    builder.showCancel(true);
                    builder.setCancelColor("#00000080");
                    builder.setCancelText(appLaunchScheduler.LIZ.getApplicationContext().getString(R.string.__res_0x7f115ace));
                    builder.setConfirmColor("#000000FF");
                    builder.setConfirmText(appLaunchScheduler.LIZ.getApplicationContext().getString(R.string.__res_0x7f115acf));
                    BdpModalConfig modalConfig = builder.build();
                    BasicUiService basicUiService = (BasicUiService) appLaunchScheduler.LIZ.getService(BasicUiService.class);
                    Intrinsics.checkNotNullExpressionValue(modalConfig, "modalConfig");
                    basicUiService.showModal(modalConfig, new BdpShowModalCallback() { // from class: X.0InU
                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final /* synthetic */ void onConfirmClickWithContent(String str2) {
                            BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str2);
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final /* synthetic */ void onShow() {
                            BdpShowModalCallback.CC.$default$onShow(this);
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onConfirmClick() {
                            BdpLogger.i("AbsLaunchScheduler", "onConfirmClick");
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onCancelClick() {
                            BdpLogger.i("AbsLaunchScheduler", "onCancelClick");
                            SchemaInfo schemaInfoBuild = new SchemaInfo.Builder(jSONObjectSafeToJsonObj.optString("origin_schema")).build();
                            Application applicationContext2 = appLaunchScheduler.LIZ.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext2, "mApp.applicationContext");
                            DebugSettingHelper.getSpecificVersionSp(applicationContext2).edit().remove(schemeInfo.getAppId()).apply();
                            appLaunchScheduler.LIZ.getAppInfo().setSchemeInfo(schemaInfoBuild);
                            ((LaunchAppService) appLaunchScheduler.LIZ.getService(LaunchAppService.class)).restartApp(false, "restart after close the easter egg mode");
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        MiniGameStorageTransferManager.TransferTask transferTask = (MiniGameStorageTransferManager.TransferTask) aLambdaS842S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(HostAppInfoUtil.getHostApplication(), "getHostApplication()");
        synchronized (transferTask) {
            if (!transferTask.LIZJ.compareAndSet(0, 1)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task of appId:");
                sb.append(transferTask.LIZ);
                sb.append(" has executed, return");
                BdpLogger.i("MiniGameStorageTransferManager", StringBuilderCache.release(sb));
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                transferTask.LIZ();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                transferTask.LIZLLL.countDown();
                if (transferTask.LIZJ.compareAndSet(1, 2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("execute task of appId:");
                    sb2.append(transferTask.LIZ);
                    sb2.append(" finish, cost=");
                    sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                    sb2.append("ms");
                    BdpLogger.i("MiniGameStorageTransferManager", StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("set result of appId:");
                    sb3.append(transferTask.LIZ);
                    sb3.append(" more than once!");
                    throw new IllegalStateException(StringBuilderCache.release(sb3));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        String appId = ((MiniGameLaunchScheduler) aLambdaS842S0100000_11.l0).LIZ.e.getAppId();
        if (appId != null) {
            final MiniGameLaunchScheduler miniGameLaunchScheduler = (MiniGameLaunchScheduler) aLambdaS842S0100000_11.l0;
            Application application = miniGameLaunchScheduler.LIZ.a;
            Intrinsics.checkNotNullExpressionValue(application, "mApp.applicationContext");
            String string = C481380InV.LIZ(application).getString(appId, null);
            if (string != null && ((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode()) {
                final JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(string);
                int iOptInt = jSONObjectSafeToJsonObj.optInt("mode");
                C484670Iso c484670Iso = miniGameLaunchScheduler.LIZ;
                if (iOptInt == 0) {
                    str = "latest_version";
                } else {
                    str = "scan_version";
                }
                C481380InV.LIZIZ(c484670Iso, str);
                final SchemaInfo schemeInfo = miniGameLaunchScheduler.LIZ.e.getSchemeInfo();
                if (schemeInfo != null && StringsKt__StringsJVMKt.equals(schemeInfo.getLaunchFrom(), "scan", true) && jSONObjectSafeToJsonObj.optString("origin_schema", null) != null) {
                    BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                    builder.setTitle(com.bytedance.minigame.merge.appbase.util.ResUtils.getString(R.string.__res_0x7f115b89));
                    builder.setContent(com.bytedance.minigame.merge.appbase.util.ResUtils.getString(R.string.__res_0x7f115b88));
                    builder.setContentSize(10);
                    builder.showCancel(true);
                    builder.setCancelColor("#00000080");
                    builder.setCancelText(com.bytedance.minigame.merge.appbase.util.ResUtils.getString(R.string.__res_0x7f115b86));
                    builder.setConfirmColor("#000000FF");
                    builder.setConfirmText(com.bytedance.minigame.merge.appbase.util.ResUtils.getString(R.string.__res_0x7f115b87));
                    BdpModalConfig modalConfig = builder.build();
                    BasicUiService basicUiService = (BasicUiService) miniGameLaunchScheduler.LIZ.getService(BasicUiService.class);
                    Intrinsics.checkNotNullExpressionValue(modalConfig, "modalConfig");
                    basicUiService.showModal(modalConfig, new BdpShowModalCallback() { // from class: X.0InT
                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final /* synthetic */ void onConfirmClickWithContent(String str2) {
                            BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str2);
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final /* synthetic */ void onShow() {
                            BdpShowModalCallback.CC.$default$onShow(this);
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onConfirmClick() {
                            BdpLogger.i("GameLaunchScheduler", "onConfirmClick");
                        }

                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                        public final void onCancelClick() {
                            BdpLogger.i("GameLaunchScheduler", "onCancelClick");
                            SchemaInfo schemaInfoBuild = new SchemaInfo.Builder(jSONObjectSafeToJsonObj.optString("origin_schema")).build();
                            Application application2 = miniGameLaunchScheduler.LIZ.a;
                            Intrinsics.checkNotNullExpressionValue(application2, "mApp.applicationContext");
                            C481380InV.LIZ(application2).edit().remove(schemeInfo.getAppId()).apply();
                            miniGameLaunchScheduler.LIZ.e.setSchemeInfo(schemaInfoBuild);
                            ((LaunchAppService) miniGameLaunchScheduler.LIZ.getService(LaunchAppService.class)).restartApp(false, "restart after close the easter egg mode");
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        Object objCreateFailure;
        String simpleName;
        String message;
        String string;
        LiveShelfAnchorView liveShelfAnchorView = (LiveShelfAnchorView) aLambdaS842S0100000_11.l0;
        String strLIZJ = liveShelfAnchorView.LIZJ();
        liveShelfAnchorView.getClass();
        try {
            MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
            String appId = liveShelfAnchorView.LIZIZ.getAppInfo().getAppId();
            String str = "";
            if (appId == null) {
                appId = "";
            }
            Bundle bundle = new Bundle();
            bundle.putString("current_page", strLIZJ);
            Bundle bundleDispatchEvent = miniAppEventBridge.dispatchEvent(appId, "on_get_page_config", bundle);
            if (bundleDispatchEvent != null && (string = bundleDispatchEvent.getString("page_config")) != null) {
                str = string;
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.bd.se.an.liv176", "gcupagcon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get page config fail, error: ");
            if (thM1869exceptionOrNullimpl != null) {
                simpleName = thM1869exceptionOrNullimpl.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            sb.append(simpleName);
            sb.append(", error message: ");
            if (thM1869exceptionOrNullimpl != null) {
                message = thM1869exceptionOrNullimpl.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            sb.append('}');
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("LiveShelfAnchorView", objArr);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get page config: ");
        sb2.append(jSONObject);
        BdpLogger.i("LiveShelfAnchorView", StringBuilderCache.release(sb2));
        BdpPool.runOnMain(new ALambdaS560S0200000_35(jSONObject, (LiveShelfAnchorView) aLambdaS842S0100000_11.l0, 49));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        final View viewInflate = View.inflate(((LiveReservationCardController) aLambdaS842S0100000_11.l0).getAppContext().getApplicationContext(), R.layout.__res_0x7f0d24f4, null);
        final LiveReservationCardController liveReservationCardController = (LiveReservationCardController) aLambdaS842S0100000_11.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$showFloatingView$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_livereservation_LiveReservationCardController$showFloatingView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_livereservation_LiveReservationCardController$showFloatingView$1$1__onClick$___twin___(View view) {
                String str;
                LiveReservationCardController liveReservationCardController2 = liveReservationCardController;
                C488690IzI c488690IzI = liveReservationCardController2.bookingModel;
                if (c488690IzI != null && (str = c488690IzI.LJI) != null) {
                    liveReservationCardController2.jumpIntoAwemeSchema(str);
                    liveReservationCardController2.callBackJumpIntoReservation();
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                liveReservationCardController.callBackOnAwemeLiveBookError("open live reservation failed, bookingschema is null", 10, "F");
            }

            public static void com_tt_miniapp_component_livereservation_LiveReservationCardController$showFloatingView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveReservationCardController$showFloatingView$1$1 liveReservationCardController$showFloatingView$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_livereservation_LiveReservationCardController$showFloatingView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveReservationCardController$showFloatingView$1$1, view);
                } else {
                    OperateMonitor.onClick(view, liveReservationCardController$showFloatingView$1$1.getClass().getName());
                    com_tt_miniapp_component_livereservation_LiveReservationCardController$showFloatingView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveReservationCardController$showFloatingView$1$1, view);
                }
            }

            public static void com_tt_miniapp_component_livereservation_LiveReservationCardController$showFloatingView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveReservationCardController$showFloatingView$1$1 liveReservationCardController$showFloatingView$1$1, View view) {
                String simpleName;
                liveReservationCardController$showFloatingView$1$1.com_tt_miniapp_component_livereservation_LiveReservationCardController$showFloatingView$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(liveReservationCardController$showFloatingView$1$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.liv433.LiveReservationCardController$showFloatingView$1$1", "com_tt_miniapp_component_livereservation_LiveReservationCardController$showFloatingView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewInflate.setAlpha(0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(viewInflate, "alpha", 1.0f, 0.0f).setDuration(200L)).after(3200L).after(ObjectAnimator.ofFloat(viewInflate, "alpha", 0.0f, 1.0f).setDuration(200L));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 359, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((BasicUiService) ((LiveReservationCardController) aLambdaS842S0100000_11.l0).getAppContext().getService(BasicUiService.class)).showFloatingView(new BdpFloatingView(((LiveReservationCardController) aLambdaS842S0100000_11.l0).getAppContext().getCurrentActivity(), new BdpFloatingView.IFloatingView() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$showFloatingView$1$targetFloatingView$1
            @Override // com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView.IFloatingView
            public String getType() {
                return "liveReservation";
            }

            @Override // com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView.IFloatingView
            public View getView() {
                View targetView = viewInflate;
                Intrinsics.checkNotNullExpressionValue(targetView, "targetView");
                return targetView;
            }
        }, null, layoutParams, animatorSet, true), new FloatingViewManager.ShowFloatingViewCallback() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardController$showFloatingView$1$2
            @Override // com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager.ShowFloatingViewCallback
            public void onFailed(String str) {
            }

            @Override // com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager.ShowFloatingViewCallback
            public void onSucceed() {
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String appId = ((MiniAppRemoteDebugManager) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().getAppId();
        if (appId != null) {
            MiniAppRemoteDebugManager miniAppRemoteDebugManager = (MiniAppRemoteDebugManager) aLambdaS842S0100000_11.l0;
            String string = KVUtil.getSharedPreferences(miniAppRemoteDebugManager.getAppContext().getApplicationContext(), "AutoTestCommands").getString(appId, "");
            if (string != null && string.length() != 0) {
                BdpLogger.i("MiniAppRemoteDebugManager", "commandsString", string);
                try {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        if (jSONObject.optLong("expire_time", Long.MAX_VALUE) >= System.currentTimeMillis()) {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("method", "app_auto_test");
                            jSONObject3.put("params", jSONObject.optJSONObject("commands"));
                            jSONObject2.put("data", jSONObject3);
                            miniAppRemoteDebugManager.receivePhoneCursorMessage(jSONObject2);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.MiniAppRemoteDebugManager$continueToReplayCommands$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("MiniAppRemoteDebugManager", e);
                    }
                } finally {
                    KVUtil.getSharedPreferences(miniAppRemoteDebugManager.getAppContext().getApplicationContext(), "AutoTestCommands").edit().remove(appId).apply();
                }
            } else if (miniAppRemoteDebugManager.isTestServerTask()) {
                miniAppRemoteDebugManager.getTestCaseDataFromTestServer();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z;
        boolean z2;
        JSONObject extra;
        JSONObject extra2;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_client_ai_lite_ab");
        StrategyManager.Strategy strategy = (StrategyManager.Strategy) ((FeatureCenterServiceImpl) aLambdaS842S0100000_11.l0).e.getValue();
        if ((strategy != null && (extra2 = strategy.getExtra()) != null && extra2.optBoolean("page_hash_enable_after_lcp")) || (settingJson != null && settingJson.optBoolean("page_hash_enable_after_lcp"))) {
            z = true;
        } else {
            z = false;
        }
        StrategyManager.Strategy strategy2 = (StrategyManager.Strategy) ((FeatureCenterServiceImpl) aLambdaS842S0100000_11.l0).e.getValue();
        if ((strategy2 != null && (extra = strategy2.getExtra()) != null && extra.optBoolean("page_hash_enable_before_leave")) || (settingJson != null && settingJson.optBoolean("page_hash_enable_before_leave"))) {
            z2 = true;
        } else {
            z2 = false;
        }
        C471700IUz c471700IUz = new C471700IUz(z, z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「pageHash」配置: ");
        sb.append(c471700IUz);
        BdpLogger.d("FeatureCenterService", StringBuilderCache.release(sb));
        return c471700IUz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS842S0100000_11.l0;
        if (!appbrandSinglePage.isOnDestroyView) {
            appbrandSinglePage.initSwipeBack();
            String str = "";
            if (((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getAppContext().getAppInfo().isLiveInteractTool()) {
                AppbrandSinglePage appbrandSinglePage2 = (AppbrandSinglePage) aLambdaS842S0100000_11.l0;
                BdpTitleBar titleBar = appbrandSinglePage2.getTitleBar();
                String mPagePath = ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getMPagePath();
                if (mPagePath != null) {
                    str = mPagePath;
                }
                appbrandSinglePage2.setupTitleBarForLiveInteractTool(titleBar, str);
            } else {
                AppbrandSinglePage appbrandSinglePage3 = (AppbrandSinglePage) aLambdaS842S0100000_11.l0;
                BdpTitleBar titleBar2 = appbrandSinglePage3.getTitleBar();
                String mPagePath2 = ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getMPagePath();
                if (mPagePath2 != null) {
                    str = mPagePath2;
                }
                appbrandSinglePage3.setupTitleBar(titleBar2, str);
            }
            ((PerformanceService) ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getAppContext().getService(PerformanceService.class)).startPageRender(((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getMPageUrl());
            boolean zDisableScroll = AppbrandSinglePage.Companion.disableScroll(((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getAppContext(), ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).getMPagePath());
            ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).mRefreshLayout.setDisableScroll(zDisableScroll);
            BaseRenderView baseRenderView = ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).mRenderView;
            if (baseRenderView != null) {
                baseRenderView.setDisableScroll(zDisableScroll);
            }
            ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).initPullDownRefresh();
            ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).initPullDownRefreshHeader();
            ((AppbrandSinglePage) aLambdaS842S0100000_11.l0).initImmersiveLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        List<AuthorizeConfig.PermissionConfig> settingList;
        JSONObject configJson = AuthorizeConfig.Companion.getConfigJson();
        if (configJson != null && (jSONArrayOptJSONArray = configJson.optJSONArray("host_setting")) != null && (settingList = ((AuthorizeConfig) aLambdaS842S0100000_11.l0).toSettingList(jSONArrayOptJSONArray)) != null) {
            return settingList;
        }
        List<BdpPermission> userDefinablePermissionList = ((AuthorizeConfig) aLambdaS842S0100000_11.l0).getAuthorizeManager().getUserDefinablePermissionList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : userDefinablePermissionList) {
            String[] systemPermission = ((BdpPermission) obj).getSystemPermission();
            if (systemPermission == null || systemPermission.length == 0) {
                arrayList.add(obj);
            }
        }
        AuthorizeConfig authorizeConfig = (AuthorizeConfig) aLambdaS842S0100000_11.l0;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BdpPermission bdpPermission = (BdpPermission) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", bdpPermission.getPermissionName(authorizeConfig.bdpAppContext.getApplicationContext()));
            jSONObject.putOpt("scope", bdpPermission.getPermissionScope());
            arrayList2.add(new AuthorizeConfig.PermissionConfig(authorizeConfig, jSONObject));
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        AuthorizeConfig authorizeConfig2 = (AuthorizeConfig) aLambdaS842S0100000_11.l0;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("name", "订阅消息管理");
        jSONObject2.putOpt("scope", MiniAppPermissions.SUBSCRIBE_MESSAGE.getNameId());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.putOpt("schema", "aweme://lynxview/?channel=subscribe_message_management_douyin&bundle=pages/index/template.js&hide_nav_bar=true&should_full_screen=1&surl=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fmicro%2Fsubscribe_message_management_douyin%2Fdouyin%2Fpages%2Findex%2Ftemplate.js&scene_from=microapp&containerType=lynx_page");
        jSONObject2.putOpt("sub_page", jSONObject3);
        mutableList.add(0, new AuthorizeConfig.PermissionConfig(authorizeConfig2, jSONObject2));
        return mutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    public static /* bridge */ /* synthetic */ Object invoke$631(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        Object arrayList;
        JSONArray jSONArrayOptJSONArray;
        JSONObject configJson = AuthorizeConfig.Companion.getConfigJson();
        if (configJson == null || (jSONArrayOptJSONArray = configJson.optJSONArray("system_setting")) == null || (arrayList = ((AuthorizeConfig) aLambdaS842S0100000_11.l0).toSettingList(jSONArrayOptJSONArray)) == 0) {
            List<BdpPermission> userDefinablePermissionList = ((AuthorizeConfig) aLambdaS842S0100000_11.l0).getAuthorizeManager().getUserDefinablePermissionList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : userDefinablePermissionList) {
                String[] systemPermission = ((BdpPermission) obj).getSystemPermission();
                if (systemPermission == null || systemPermission.length == 0) {
                    arrayList2.add(obj);
                }
            }
            AuthorizeConfig authorizeConfig = (AuthorizeConfig) aLambdaS842S0100000_11.l0;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                BdpPermission bdpPermission = (BdpPermission) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("name", bdpPermission.getPermissionName(authorizeConfig.bdpAppContext.getApplicationContext()));
                jSONObject.putOpt("scope", bdpPermission.getPermissionScope());
                arrayList.add(new AuthorizeConfig.PermissionConfig(authorizeConfig, jSONObject));
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phase", "");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("list", jSONArray);
        jSONObject.put("data", jSONObject2);
        JSONObject authSetting = ((PreferenceService) ((RuntimeContextLogServiceImpl) aLambdaS842S0100000_11.l0).getAppContext().getService(PreferenceService.class)).getAuthSetting();
        Iterator<String> keys = authSetting.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys");
        while (keys.hasNext()) {
            String next = keys.next();
            if (authSetting.get(next) == Boolean.TRUE) {
                jSONArray.put(next);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(TuplesKt.to("type", "env"));
        arrayList.add(TuplesKt.to("name", "authorize"));
        arrayList.add(TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
        LogOperator operator = ((RuntimeContextLogServiceImpl) aLambdaS842S0100000_11.l0).getOperator();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
        operator.saveCollectLogs(arrayList, "info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, true);
        ((RuntimeContextLogServiceImpl) aLambdaS842S0100000_11.l0).authWritten = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (!((NestWebView) aLambdaS842S0100000_11.l0).mDestroyed) {
            ((NestWebView) aLambdaS842S0100000_11.l0).stopLoading();
            ((NestWebView) aLambdaS842S0100000_11.l0).mDestroyed = true;
            NestWebView nestWebView = (NestWebView) aLambdaS842S0100000_11.l0;
            nestWebView.logInfo(nestWebView.TAG, "NestWebView do destroy");
            UsabilityReportService usabilityReportService = ((NestWebView) aLambdaS842S0100000_11.l0).usabilityReportService;
            if (usabilityReportService == null || !usabilityReportService.isEnabled() || !((NestWebView) aLambdaS842S0100000_11.l0).isDetectingBlankScreen()) {
                super/*com.tt.miniapp.view.webcore.BaseWebView*/.destroy();
                NestWebView nestWebView2 = (NestWebView) aLambdaS842S0100000_11.l0;
                nestWebView2.logInfo(nestWebView2.TAG, "Call super.destroy directly");
            } else {
                Chain.Companion.create().map(new ALambdaS948S0100000_11((NestWebView) aLambdaS842S0100000_11.l0, 646)).map(new ALambdaS948S0100000_11((NestWebView) aLambdaS842S0100000_11.l0, 647)).certain(new ALambdaS998S0100000_11((NestWebView) aLambdaS842S0100000_11.l0, 88)).start();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        try {
            String readerId = new JSONObject(((RemoveNovelRenderHandler) aLambdaS842S0100000_11.l0).mArgs).optString("componentId", "");
            NativeComponentService nativeComponentService = (NativeComponentService) ((RemoveNovelRenderHandler) aLambdaS842S0100000_11.l0).getAppContext().getService(NativeComponentService.class);
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.READER)) {
                Intrinsics.checkNotNullExpressionValue(readerId, "readerId");
                nativeComponentService.destroyComponentASync(readerId, (RemoveNovelRenderHandler) aLambdaS842S0100000_11.l0);
            } else {
                Intrinsics.checkNotNullExpressionValue(readerId, "readerId");
                Integer numRemoveEmbedIdToViewIdMap = nativeComponentService.removeEmbedIdToViewIdMap(readerId);
                if (numRemoveEmbedIdToViewIdMap == null) {
                    ((RemoveNovelRenderHandler) aLambdaS842S0100000_11.l0).callbackFail("component view error", 2, "F");
                } else {
                    nativeComponentService.destroyComponent(numRemoveEmbedIdToViewIdMap.intValue(), (RemoveNovelRenderHandler) aLambdaS842S0100000_11.l0);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rea1.RemoveNovelRenderHandler$act$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_RemoveNovelRenderHandler", e);
            ((RemoveNovelRenderHandler) aLambdaS842S0100000_11.l0).callbackFail(92, O.C("exception is ", e.getMessage()), "F");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        try {
            JSONObject jSONObject = new JSONObject(((UpdateNovelRenderHandler) aLambdaS842S0100000_11.l0).mArgs);
            String readerId = jSONObject.optString("componentId", "");
            NativeComponentService nativeComponentService = (NativeComponentService) ((UpdateNovelRenderHandler) aLambdaS842S0100000_11.l0).getAppContext().getService(NativeComponentService.class);
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.READER)) {
                Intrinsics.checkNotNullExpressionValue(readerId, "readerId");
                nativeComponentService.updateComponentAsync(readerId, ParamsProvider.Companion.from(jSONObject), (UpdateNovelRenderHandler) aLambdaS842S0100000_11.l0);
            } else {
                Intrinsics.checkNotNullExpressionValue(readerId, "readerId");
                Integer numMapToViewId = nativeComponentService.mapToViewId(readerId);
                if (numMapToViewId == null) {
                    ((UpdateNovelRenderHandler) aLambdaS842S0100000_11.l0).callbackFail("component view error", 2, "F");
                } else if (!nativeComponentService.updateComponent(numMapToViewId.intValue(), ParamsProvider.Companion.from(jSONObject), (UpdateNovelRenderHandler) aLambdaS842S0100000_11.l0).isSuccess()) {
                    UpdateNovelRenderHandler updateNovelRenderHandler = (UpdateNovelRenderHandler) aLambdaS842S0100000_11.l0;
                    updateNovelRenderHandler.invokeHandler(updateNovelRenderHandler.makeFailMsg("component view error", 2, "F"));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rea1.UpdateNovelRenderHandler$act$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_UpdateNovelRenderHandler", e);
            UpdateNovelRenderHandler updateNovelRenderHandler2 = (UpdateNovelRenderHandler) aLambdaS842S0100000_11.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception is ");
            sb.append(e.getMessage());
            updateNovelRenderHandler2.callbackFail(92, StringBuilderCache.release(sb), "F");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        if (((SplashAdManager) aLambdaS842S0100000_11.l0).getMSplashAdView().getParent() != null) {
            ViewParent parent = ((SplashAdManager) aLambdaS842S0100000_11.l0).getMSplashAdView().getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, ((SplashAdManager) aLambdaS842S0100000_11.l0).getMSplashAdView());
        }
        Activity currentActivity = ((SplashAdManager) aLambdaS842S0100000_11.l0).getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            SplashAdManager splashAdManager = (SplashAdManager) aLambdaS842S0100000_11.l0;
            SplashAdView mSplashAdView = splashAdManager.getMSplashAdView();
            FullScreenDialog fullScreenDialog = new FullScreenDialog(currentActivity, splashAdManager.getMSplashAdView());
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(fullScreenDialog);
            android.view.Window window = fullScreenDialog.getWindow();
            if (window != null) {
                window.setLayout(-1, -1);
            }
            mSplashAdView.parentDialog = fullScreenDialog;
            if (!((ForeBackgroundService) splashAdManager.getAppContext().getService(ForeBackgroundService.class)).isBackground()) {
                ((ForeBackgroundService) splashAdManager.getAppContext().getService(ForeBackgroundService.class)).enterBackground();
                splashAdManager.setNeedEnterForeground(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optJSONArray("ma_plugin_list");
        if (jSONArrayOptJSONArray != null) {
            MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS842S0100000_11.l0;
            XPluginPkgInfo xPluginPkgInfo = (XPluginPkgInfo) miniAppMetaInfo.LJJJJI.getValue();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    XPluginPkgInfo xPluginPkgInfo2 = new XPluginPkgInfo(jSONObjectOptJSONObject, PackageInfo.Type.Meta, miniAppMetaInfo.currentTimeStamp);
                    long jLongValue = ((Number) xPluginPkgInfo2.LJI.getValue()).longValue();
                    MiniAppEcoBuildConstants.Companion.getClass();
                    int i2 = MiniAppEcoBuildConstants.BUILT_IN_BUNDLER_VERSION_INT;
                    if (jLongValue > i2) {
                        JSONObject jSONObject = miniAppMetaInfo.LJJJJ;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                            miniAppMetaInfo.LJJJJ = jSONObject;
                        }
                        jSONObject.put(xPluginPkgInfo2.LIZ().id, new JSONObject().put("min_bundle_version", ((Number) xPluginPkgInfo2.LJI.getValue()).longValue()).put("built_in_bundle_version", i2));
                    } else if (xPluginPkgInfo == null) {
                        arrayList.add(xPluginPkgInfo2);
                    } else if (!Intrinsics.areEqual(xPluginPkgInfo2.LIZ().id, xPluginPkgInfo.LIZ().id)) {
                        arrayList.add(xPluginPkgInfo2);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                String[] strArr = new String[size];
                for (int i3 = 0; i3 < size; i3++) {
                    strArr[i3] = ((XPluginPkgInfo) arrayList.get(i3)).LIZ().id;
                }
                JSONObject[] debugXPluginSync = PluginManager.getDebugXPluginSync(strArr);
                if (debugXPluginSync != null) {
                    int length2 = debugXPluginSync.length;
                    for (int i4 = 0; i4 < length2; i4++) {
                        JSONObject jSONObject2 = debugXPluginSync[i4];
                        if (jSONObject2 != null) {
                            arrayList.set(i4, new XPluginPkgInfo(jSONObject2, PackageInfo.Type.Debug, miniAppMetaInfo.currentTimeStamp));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$297(kotlin.jvm.internal.ALambdaS842S0100000_11 r10) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$297(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String str;
        StringBuilder sb = new StringBuilder(GLiveGuideQuitHelper.URL_RECOMMEND);
        StringsKt.append(sb, "?app_id=", ((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0).getCtx().getAppInfo().getAppId());
        StringsKt.append(sb, "&aid=", HostAppInfoUtil.getHostInfo().getAppId());
        StringsKt.append(sb, "&recommend_app_list=", ((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0).getService().getMGameConfigHelper$minigame_ext_live_stream_release().getCustomRecommendGames().toString());
        String[] strArr = new String[2];
        strArr[0] = "&session_id=";
        C0JJ3 userInfo$minigame_ext_live_stream_release = ((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0).getService().getMPrepareHelper$minigame_ext_live_stream_release().getUserInfo$minigame_ext_live_stream_release();
        if (userInfo$minigame_ext_live_stream_release != null) {
            str = userInfo$minigame_ext_live_stream_release.LJIIIIZZ;
        } else {
            str = null;
        }
        strArr[1] = str;
        StringsKt.append(sb, strArr);
        BdpNetworkManager bdpNetworkManagerWith = BdpNetworkManager.Companion.with(((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0).getCtx().getApplicationContext());
        BdpAppContext ctx = ((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0).getCtx();
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        JSONObject json = new SandboxJsonObject(bdpNetworkManagerWith.get(ctx, string, BdpFromSource.merge).stringBody()).toJson();
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("data");
        if (json.optInt("errcode", -1) == 0 && jSONObjectOptJSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("appIds");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                HashMap map = new HashMap();
                ((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0).mWeightMap.clear();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    map.put(jSONArrayOptJSONArray.get(i).toString(), Integer.valueOf(i));
                    Integer numValueOf = ((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0).mWeightMap.get(jSONArrayOptJSONArray.get(i).toString());
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i);
                    }
                    ((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0).mWeightMap.put(jSONArrayOptJSONArray.get(i).toString(), numValueOf);
                }
                if (map.isEmpty()) {
                    AppBrandLogger.d("GLive.client.m.suffix.guide", "recommendGameId: empty id set");
                } else {
                    JSONArray jSONArray = new JSONArray();
                    Set setKeySet = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "map.keys");
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                    String string2 = jSONArray.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "appIdsArr.toString()");
                    Chain<N> map2 = new MiniAppMetaRequester(((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0).getService().getAppContext().getApplicationContext(), TriggerType.jump_batch).requestGameAppBatchMeta(new BatchGameMetaParams("current", string2)).map(new ALambdaS948S0100000_11((GLiveGuideQuitHelper) aLambdaS842S0100000_11.l0, 280));
                    final GLiveGuideQuitHelper$requestGameList$1$3 gLiveGuideQuitHelper$requestGameList$1$3 = (GLiveGuideQuitHelper$requestGameList$1$3) new Function2<Flow, Throwable, Unit>() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper$requestGameList$1$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                            Throwable it2 = th;
                            Intrinsics.checkNotNullParameter(flow, "$this$catch");
                            Intrinsics.checkNotNullParameter(it2, "it");
                            return Unit.INSTANCE;
                        }
                    };
                    map2.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper$requestGameList$1$invoke$$inlined$catch$1
                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                        public final R call(Throwable param, Flow flow) {
                            Function2 function2 = gLiveGuideQuitHelper$requestGameList$1$3;
                            Intrinsics.checkNotNullExpressionValue(flow, "flow");
                            Intrinsics.checkNotNullExpressionValue(param, "param");
                            return (R) function2.invoke(flow, param);
                        }
                    }).start();
                }
            } else {
                AppBrandLogger.d("GLive.client.m.suffix.guide", "recommendGameId: no array");
            }
        } else {
            AppBrandLogger.d("GLive.client.m.suffix.guide", "recommendGameId: no data");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z;
        String[] list;
        BdpLogger.i("MiniGameUserDirTransferManager", "preload transfer start");
        Context context = (Context) aLambdaS842S0100000_11.l0;
        ArrayList arrayList = new ArrayList();
        File mglUserDir = PathUtil.getMglUserDir(context);
        if (mglUserDir.exists() && mglUserDir.isDirectory()) {
            File[] fileArrListFiles = mglUserDir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    if (name == null) {
                        name = "no_name";
                    }
                    if (!new File(PathUtil.getUserDir(context), name).exists() && StringsKt__StringsJVMKt.startsWith$default(name, "tt", false, 2, null) && file.isDirectory() && (list = file.list()) != null && list.length != 0) {
                        arrayList.add(file);
                    }
                }
            }
        } else {
            BdpLogger.i("MiniGameUserDirTransferManager", "mgl user dir not exist, no need to remove");
        }
        if (arrayList.isEmpty()) {
            BdpLogger.i("MiniGameUserDirTransferManager", "no app dir need to transfer, delete mgl user");
            IOUtils.delete(PathUtil.getMglUserDir((Context) aLambdaS842S0100000_11.l0));
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File file2 = (File) it.next();
                String appId = file2.getName();
                Intrinsics.checkNotNullExpressionValue(appId, "appId");
                MiniGameUserDirTransferManager.LIZIZ.putIfAbsent(appId, new C483440Iqp(appId, file2));
            }
            Context context2 = (Context) aLambdaS842S0100000_11.l0;
            ConcurrentHashMap<String, C483440Iqp> concurrentHashMap = MiniGameUserDirTransferManager.LIZIZ;
            int size = concurrentHashMap.size();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transferTask begin, count=");
            sb.append(size);
            BdpLogger.i("MiniGameUserDirTransferManager", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = 0;
            for (Map.Entry<String, C483440Iqp> entry : concurrentHashMap.entrySet()) {
                String key = entry.getKey();
                C483440Iqp value = entry.getValue();
                value.LIZ(context2);
                int i2 = value.LIZJ.get();
                if (i2 != 2) {
                    if (i2 != 3) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Task with appId:");
                        sb2.append(key);
                        sb2.append(" has incorrect status, status=");
                        sb2.append(value.LIZJ.get());
                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                    }
                } else {
                    i++;
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (i == size) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("transferTask finish:");
            sb3.append(z);
            sb3.append(", total:");
            sb3.append(size);
            sb3.append(", success:");
            sb3.append(i);
            sb3.append(", cost:");
            sb3.append(jCurrentTimeMillis2);
            BdpLogger.i("MiniGameUserDirTransferManager", StringBuilderCache.release(sb3));
            if (z) {
                BdpLogger.i("MiniGameUserDirTransferManager", "all task success, try to delete mgl user");
                IOUtils.delete(PathUtil.getMglUserDir(context2));
                MiniGameUserDirTransferManager.LIZ(context2);
            }
            C473260IaP c473260IaP = new C473260IaP("mp_fs_transfer_result", null, null, null);
            c473260IaP.LIZ.kv("_param_for_special", "micro_game");
            c473260IaP.LIZ.kv("transfer_total_count", Integer.valueOf(size));
            c473260IaP.LIZ.kv("transfer_success_count", Integer.valueOf(i));
            c473260IaP.LIZ.kv("transfer_duration", Long.valueOf(jCurrentTimeMillis2));
            c473260IaP.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        boolean z;
        Object objCreateFailure;
        BdpLogger.i("WebGLUserDirTransferManager", "preload transfer start");
        WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
        Context context = (Context) aLambdaS842S0100000_11.l0;
        webGLUserDirTransferManager.getClass();
        final HashMap map = new HashMap();
        File webGLUser = PathUtil.getWebGLUser(context);
        if (webGLUser.exists() && webGLUser.isDirectory()) {
            webGLUser.listFiles(new FilenameFilter() { // from class: X.0Imj
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String appId) {
                    String[] list;
                    Intrinsics.checkNotNullExpressionValue(appId, "appId");
                    if (!StringsKt__StringsJVMKt.startsWith$default(appId, "tt", false, 2, null)) {
                        return false;
                    }
                    WebGLUserDirTransferManager.LIZ.getClass();
                    if (!WebGLUserDirTransferManager.LIZIZ(appId)) {
                        return false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(appId);
                    sb.append("/current/user");
                    File file2 = new File(file, StringBuilderCache.release(sb));
                    HashMap<String, File> map2 = map;
                    if (!file2.exists() || !file2.isDirectory() || (list = file2.list()) == null || list.length == 0) {
                        return false;
                    }
                    map2.put(appId, file2);
                    return true;
                }
            });
        } else {
            BdpLogger.i("WebGLUserDirTransferManager", "webgl user dir not exist, no need to remove");
        }
        if (map.isEmpty()) {
            BdpLogger.i("WebGLUserDirTransferManager", "no app dir need to transfer, delete webGL user");
        } else {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                File file = (File) entry.getValue();
                WebGLUserDirTransferManager.LIZ.getClass();
                C483450Iqq c483450Iqq = new C483450Iqq(str, file);
                WebGLUserDirTransferManager.LIZJ.putIfAbsent(str, c483450Iqq);
                WebGLUserDirTransferManager.LIZLLL.addFirst(c483450Iqq);
            }
            WebGLUserDirTransferManager webGLUserDirTransferManager2 = WebGLUserDirTransferManager.LIZ;
            Context context2 = (Context) aLambdaS842S0100000_11.l0;
            webGLUserDirTransferManager2.getClass();
            int size = WebGLUserDirTransferManager.LIZLLL.size();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transferTask begin, count=");
            sb.append(size);
            BdpLogger.i("WebGLUserDirTransferManager", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                LinkedBlockingDeque<C483450Iqq> linkedBlockingDeque = WebGLUserDirTransferManager.LIZLLL;
                if (!(!linkedBlockingDeque.isEmpty())) {
                    break;
                }
                C483450Iqq c483450IqqPollFirst = linkedBlockingDeque.pollFirst();
                if (c483450IqqPollFirst == null) {
                    BdpLogger.i("WebGLUserDirTransferManager", "transferTask queue is empty, break");
                    break;
                }
                try {
                    c483450IqqPollFirst.LIZ(context2);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.mi.me.m.ba.fil.tra.WebGLUserDirTransferManager", "executeAllTransferTasks", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("transferTask of appId:");
                    sb2.append(c483450IqqPollFirst.LIZ);
                    sb2.append(" error:");
                    sb2.append(thM1869exceptionOrNullimpl.getMessage());
                    BdpLogger.e("WebGLUserDirTransferManager", StringBuilderCache.release(sb2));
                }
                int i2 = c483450IqqPollFirst.LIZJ.get();
                if (i2 != 2) {
                    if (i2 == 3) {
                        BdpLogger.i("WebGLUserDirTransferManager", "tarnsfer webgl user fail: " + c483450IqqPollFirst.LIZ + ",dir:" + c483450IqqPollFirst.LIZIZ);
                    } else {
                        throw new IllegalStateException("Task with appId:" + c483450IqqPollFirst.LIZ + " has incorrect status, status=" + c483450IqqPollFirst.LIZJ.get());
                    }
                } else {
                    i++;
                    BdpLogger.i("WebGLUserDirTransferManager", "tarnsfer webgl user success: " + c483450IqqPollFirst.LIZ + ",dir:" + c483450IqqPollFirst.LIZIZ);
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (i == size) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("transferTask finish:");
            sb3.append(z);
            sb3.append(", total:");
            sb3.append(size);
            sb3.append(", success:");
            sb3.append(i);
            sb3.append(", cost:");
            sb3.append(jCurrentTimeMillis2);
            BdpLogger.i("WebGLUserDirTransferManager", StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$379(kotlin.jvm.internal.ALambdaS842S0100000_11 r18) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$379(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0001 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$444(kotlin.jvm.internal.ALambdaS842S0100000_11 r14) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS842S0100000_11.invoke$444(kotlin.jvm.internal.ALambdaS842S0100000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = ((MpTimeLineReporterImpl) aLambdaS842S0100000_11.l0).mFEDTimeLineList.iterator();
        while (it.hasNext()) {
            JSONArray jSONArray = new JSONArray(it.next());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null && !StringsKt__StringsJVMKt.startsWith$default(strOptString, "api_invoke_", false, 2, null)) {
                    arrayList.add(TuplesKt.to(Long.valueOf(jSONObjectOptJSONObject.optLong("timestamp")), jSONObjectOptJSONObject));
                }
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Cc
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Number) pair2.getFirst()).longValue() > ((Number) pair.getFirst()).longValue()) {
                    return 1;
                }
                if (((Number) pair2.getFirst()).longValue() < ((Number) pair.getFirst()).longValue()) {
                    return -1;
                }
                return 0;
            }
        });
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            String strOptString2 = ((JSONObject) pair.getSecond()).optString("name");
            JSONObject jSONObjectOptJSONObject2 = ((JSONObject) pair.getSecond()).optJSONObject(MiPushMessage.KEY_EXTRA);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TL.FED name:");
            sb2.append(strOptString2);
            sb2.append(" offsetMs:");
            sb2.append(((Number) pair.getFirst()).longValue() - System.currentTimeMillis());
            sb2.append(" ext:");
            sb2.append(jSONObjectOptJSONObject2);
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
            sb.append("\n>> [time=");
            sb.append(new SimpleDateFormat("HH:mm:ss.SSS").format(new Date(((Number) pair.getFirst()).longValue())));
            sb.append("] name:");
            sb.append(strOptString2);
            sb.append(" ext:");
            sb.append(jSONObjectOptJSONObject2);
        }
        MpTimeLineReporterImpl mpTimeLineReporterImpl = (MpTimeLineReporterImpl) aLambdaS842S0100000_11.l0;
        mpTimeLineReporterImpl.mEnableCollectionFEDTimeline = false;
        mpTimeLineReporterImpl.mFEDTimeLineList.clear();
        BdpLogger.w("important_key_log", sb.toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        String strOptString;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = ((com.tt.miniapp.report.timeline.MpTimeLineReporterImpl) aLambdaS842S0100000_11.l0).mFEDTimeLineList.iterator();
        while (it.hasNext()) {
            JSONArray jSONArray = new JSONArray(it.next());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null && !StringsKt__StringsJVMKt.startsWith$default(strOptString, "api_invoke_", false, 2, null)) {
                    arrayList.add(new Pair(Long.valueOf(jSONObjectOptJSONObject.optLong("timestamp")), jSONObjectOptJSONObject));
                }
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.tt.miniapp.report.timeline.MpTimeLineReporterImpl$printTimeLinePoints$1$2
            @Override // java.util.Comparator
            public final int compare(Pair<Long, ? extends JSONObject> pair, Pair<Long, ? extends JSONObject> pair2) {
                if (pair2.getFirst().longValue() > pair.getFirst().longValue()) {
                    return 1;
                }
                if (pair2.getFirst().longValue() < pair.getFirst().longValue()) {
                    return -1;
                }
                return 0;
            }
        });
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            String strOptString2 = ((JSONObject) pair.getSecond()).optString("name");
            JSONObject jSONObjectOptJSONObject2 = ((JSONObject) pair.getSecond()).optJSONObject(MiPushMessage.KEY_EXTRA);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TL.FED name:");
            sb2.append(strOptString2);
            sb2.append(" offsetMs:");
            sb2.append(((Number) pair.getFirst()).longValue() - System.currentTimeMillis());
            sb2.append(" ext:");
            sb2.append(jSONObjectOptJSONObject2);
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
            sb.append("\n>> [time=");
            sb.append(new SimpleDateFormat("HH:mm:ss.SSS").format(new Date(((Number) pair.getFirst()).longValue())));
            sb.append("] name:");
            sb.append(strOptString2);
            sb.append(" ext:");
            sb.append(jSONObjectOptJSONObject2);
        }
        com.tt.miniapp.report.timeline.MpTimeLineReporterImpl mpTimeLineReporterImpl = (com.tt.miniapp.report.timeline.MpTimeLineReporterImpl) aLambdaS842S0100000_11.l0;
        mpTimeLineReporterImpl.mEnableCollectionFEDTimeline = false;
        mpTimeLineReporterImpl.mFEDTimeLineList.clear();
        BdpLogger.w("important_key_log", sb.toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(ALambdaS842S0100000_11 aLambdaS842S0100000_11) {
        try {
            ParamsProvider.JsonParamsProvider jsonParamsProviderFrom = ParamsProvider.Companion.from(new JSONObject(((InsertNovelRenderHandler) aLambdaS842S0100000_11.l0).mArgs));
            NativeComponentService nativeComponentService = (NativeComponentService) ((InsertNovelRenderHandler) aLambdaS842S0100000_11.l0).getAppContext().getService(NativeComponentService.class);
            NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.READER;
            nativeComponentService.setComponentExperiment(nativeComponent, jsonParamsProviderFrom.asJsonObj());
            String errMsg = "";
            if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reader component is experiment, componentId = ");
                sb.append(jsonParamsProviderFrom.asJsonObj().optString("componentId", ""));
                BdpLogger.i("tma_InsertNovelRenderHandler", StringBuilderCache.release(sb));
                String strOptString = jsonParamsProviderFrom.asJsonObj().optString("componentId", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "params.asJsonObj().optString(\"componentId\", \"\")");
                nativeComponentService.createComponentAsync(strOptString, ((InsertNovelRenderHandler) aLambdaS842S0100000_11.l0).mRender.getWebViewId(), nativeComponent, jsonParamsProviderFrom, (InsertNovelRenderHandler) aLambdaS842S0100000_11.l0);
            } else {
                BdpLogger.i("tma_InsertNovelRenderHandler", "reader component is not experiment");
                ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponent = nativeComponentService.createComponent(((InsertNovelRenderHandler) aLambdaS842S0100000_11.l0).mRender.getWebViewId(), "reader", jsonParamsProviderFrom, (InsertNovelRenderHandler) aLambdaS842S0100000_11.l0);
                BaseAppComponent data = extendDataFetchResultCreateComponent.getData();
                if (extendDataFetchResultCreateComponent.isSuccess() && data != null) {
                    String strOptString2 = jsonParamsProviderFrom.optString("componentId", String.valueOf(data.getComponentId()));
                    if (strOptString2 == null) {
                        strOptString2 = String.valueOf(data.getComponentId());
                    }
                    BdpLogger.i("tma_InsertNovelRenderHandler", "reader component is created");
                    nativeComponentService.addEmbedIdToViewIdMap(strOptString2, data.getComponentId());
                } else {
                    InsertNovelRenderHandler insertNovelRenderHandler = (InsertNovelRenderHandler) aLambdaS842S0100000_11.l0;
                    if (extendDataFetchResultCreateComponent.getErrMsg() != null) {
                        errMsg = extendDataFetchResultCreateComponent.getErrMsg();
                    }
                    insertNovelRenderHandler.callbackFailInternalError(errMsg);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rea1.InsertNovelRenderHandler$insertNovelRender$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_InsertNovelRenderHandler", e);
            InsertNovelRenderHandler insertNovelRenderHandler2 = (InsertNovelRenderHandler) aLambdaS842S0100000_11.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception is ");
            sb2.append(e.getMessage());
            insertNovelRenderHandler2.callbackFail(92, StringBuilderCache.release(sb2), "F");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException {
        String str;
        AppbrandSinglePage page;
        JSONObject jSONObject = new JSONObject();
        String str2 = "";
        jSONObject.put("phase", "");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("data", jSONObject2);
        RuntimeContextLogServiceImpl runtimeContextLogServiceImpl = (RuntimeContextLogServiceImpl) aLambdaS842S0100000_11.l0;
        String appId = runtimeContextLogServiceImpl.getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        jSONObject2.put("appId", appId);
        jSONObject2.put("name", runtimeContextLogServiceImpl.getAppContext().getAppInfo().getAppName());
        if (!runtimeContextLogServiceImpl.getAppContext().getAppInfo().isInteractGame()) {
            jSONObject2.put("startMode", ((LaunchScheduler) runtimeContextLogServiceImpl.getAppContext().getService(LaunchScheduler.class)).getStartMode());
        }
        for (Map.Entry<String, PluginFileDao> entry : PluginSources.getAllCachedPluginFileDao().entrySet()) {
            jSONObject2.put(entry.getKey(), entry.getValue().metaInfo.getVersion());
        }
        jSONObject2.put("aid", HostAppInfoUtil.getInstance().getAppId());
        jSONObject2.put("baseBundleVersion", ((JsRuntimeService) runtimeContextLogServiceImpl.getAppContext().getService(JsRuntimeService.class)).getBaseBundleVerString());
        jSONObject2.put("version_code", HostAppInfoUtil.getInstance().getVersionCode());
        WebViewManager.IRender render = ((WebViewManager) runtimeContextLogServiceImpl.getAppContext().getService(WebViewManager.class)).getRender(((com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService) runtimeContextLogServiceImpl.getAppContext().getService(com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService.class)).getCurrentWebViewId());
        BaseRenderView renderView = null;
        if (render != null && (page = render.getPage()) != null) {
            renderView = page.getRenderView();
            String pagePath = page.getPagePath();
            if (pagePath != null) {
                str2 = pagePath;
            }
        }
        jSONObject2.put("renderPath", str2);
        if (renderView instanceof NativeNestWebView) {
            NativeNestWebView nativeNestWebView = (NativeNestWebView) renderView;
            jSONObject2.put("isTTWebView", String.valueOf(nativeNestWebView.getWebView().isTTWebView()));
            if (nativeNestWebView.getWebView().isTTWebView()) {
                str = "TTWebView";
            } else {
                str = "SysWebView";
            }
            jSONObject2.put("renderType", str);
            jSONObject2.put("isRenderInBrowser", String.valueOf(nativeNestWebView.getWebView().isRenderInBrowserEnabled()));
            jSONObject2.put("isNativeVideoView", String.valueOf(!nativeNestWebView.getWebView().isUseWebVideo()));
            jSONObject2.put("isNativeLivePlayer", String.valueOf(!nativeNestWebView.getWebView().isUseWebLivePlayer()));
        } else {
            jSONObject2.put("renderType", "webview");
        }
        jSONObject2.put("traceBdpPool", String.valueOf(BdpTrace.ENABLE));
        jSONObject2.put("traceWebView", String.valueOf(((MpTimeLineReporterService) runtimeContextLogServiceImpl.getAppContext().getService(MpTimeLineReporterService.class)).isJsEnableTrace()));
        jSONObject2.put("ttWebViewVersion", C483300Iqb.b.getLoadSoVersionCode());
        MetaInfo metaInfo = runtimeContextLogServiceImpl.getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && metaInfo.dependIndustrySdk) {
            jSONObject2.put("industrySdkVersion", MiniAppIndustrySdkManager.getCurIndustrySdkDao().version);
        }
        MiniAppVersionHelper miniAppVersionHelper = MiniAppVersionHelper.INSTANCE;
        jSONObject2.put("tma_version", miniAppVersionHelper.getMiniAppSdkVersion());
        jSONObject2.put("plugin_version", HostAppInfoUtil.getInstance().getPluginVersion());
        jSONObject2.put("channel", HostAppInfoUtil.getInstance().getChannel());
        jSONObject2.put("device_type", Build.MODEL);
        jSONObject2.put("device_brand", Build.BRAND);
        jSONObject2.put("os_version", HostAppInfoUtil.getInstance().getOsVersion());
        jSONObject2.put("device_platform", HostAppInfoUtil.getInstance().getDevicePlatform());
        jSONObject2.put("deviceId", HostAppInfoUtil.getInstance().getDeviceId());
        jSONObject2.put("sdk_version", miniAppVersionHelper.getFullAppSdkVersion());
        if (DebugUtil.debug()) {
            jSONObject2.put("iHostVersion", "16.0.2.1");
            jSONObject2.put("littleAppVersion", "16.0.2.1");
            jSONObject2.put("adVersion", "7.2.0");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(TuplesKt.to("type", "env"));
        arrayList.add(TuplesKt.to("name", "base"));
        arrayList.add(TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
        LogOperator operator = ((RuntimeContextLogServiceImpl) aLambdaS842S0100000_11.l0).getOperator();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
        operator.saveCollectLogs(arrayList, "info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, true);
        ((RuntimeContextLogServiceImpl) aLambdaS842S0100000_11.l0).envWritten = true;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS842S0100000_11 aLambdaS842S0100000_11) throws JSONException, ErrorCodeEvent {
        int i;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject;
        if (((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).LJIIJJI()) {
            return new ArrayList();
        }
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS842S0100000_11.l0;
        JSONObject jSONObjectOptJSONObject2 = miniAppMetaInfo.getOriginData().optJSONObject("packages");
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = null;
        if (jSONObjectOptJSONObject2 != null) {
            if (jSONObjectOptJSONObject2.length() != 0) {
                JSONObject jSONObjectOptJSONObject3 = miniAppMetaInfo.getOriginData().optJSONObject("backup_packages");
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "joPackages.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject(key);
                    if (jSONObjectOptJSONObject4 != null) {
                        if (jSONObjectOptJSONObject3 != null) {
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(key);
                        } else {
                            jSONObjectOptJSONObject = null;
                        }
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        arrayList.add(new MiniAppPkgInfo(key, miniAppMetaInfo.getEncryKey(), jSONObjectOptJSONObject4, jSONObjectOptJSONObject, miniAppMetaInfo.getEncryIV()));
                    } else {
                        ErrorCode.META meta = ErrorCode.META.PARSE_ERROR_NO_PACKAGE_CONFIG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("meta packageConfig is null, key: ");
                        sb.append(key);
                        throw new ErrorCodeEvent(meta, StringBuilderCache.release(sb), null, null);
                    }
                }
            } else {
                throw new ErrorCodeEvent(ErrorCode.META.PARSE_DOWNLOAD_INFO_FAIL, "meta packages is empty", null, null);
            }
        } else {
            JSONArray jSONArrayOptJSONArray3 = miniAppMetaInfo.getOriginData().optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            String strOptString = miniAppMetaInfo.getOriginData().optString("md5");
            Intrinsics.checkNotNullExpressionValue(strOptString, "originData.optString(MD5)");
            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0 && strOptString.length() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("md5", strOptString);
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, jSONArrayOptJSONArray3);
                arrayList.add(new MiniAppPkgInfo("__APP__", miniAppMetaInfo.getEncryKey(), jSONObject2, null, miniAppMetaInfo.getEncryIV()));
            } else if (!C0IX2.LIZ(miniAppMetaInfo) && (i = miniAppMetaInfo.mixType) != 3 && i != 4) {
                ErrorCode.META meta2 = ErrorCode.META.PARSE_ERROR_NO_DOWNLOAD_INFO;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("meta download info not found, path: ");
                sb2.append(jSONArrayOptJSONArray3);
                sb2.append(", md5: ");
                sb2.append(strOptString);
                throw new ErrorCodeEvent(meta2, StringBuilderCache.release(sb2), null, null);
            }
        }
        MiniAppMetaInfo miniAppMetaInfo2 = (MiniAppMetaInfo) aLambdaS842S0100000_11.l0;
        if (miniAppMetaInfo2.type != 2) {
            return arrayList;
        }
        if (PluginManager.isGamePluginEnable(miniAppMetaInfo2.appId)) {
            JSONObject originData = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData();
            String encryKey = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getEncryKey();
            String encryIV = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getEncryIV();
            JSONArray jSONArrayOptJSONArray4 = originData.optJSONArray("biz_wp_path");
            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                String it = originData.optString("biz_wp_md5");
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (it.length() > 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, jSONArrayOptJSONArray4);
                    jSONObject3.put("md5", it);
                    jSONObject3.put("biz_wp_main", true);
                    JSONArray jSONArrayOptJSONArray5 = originData.optJSONArray("backup_biz_wp_path");
                    String backupBizWpMd5 = originData.optString("backup_biz_wp_md5");
                    if (jSONArrayOptJSONArray5 != null) {
                        Intrinsics.checkNotNullExpressionValue(backupBizWpMd5, "backupBizWpMd5");
                        if (backupBizWpMd5.length() > 0) {
                            jSONObject = new JSONObject();
                            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, jSONArrayOptJSONArray5);
                            jSONObject.put("md5", backupBizWpMd5);
                        }
                    }
                    MiniAppPkgInfo miniAppPkgInfo = new MiniAppPkgInfo("__APP__", encryKey, jSONObject3, jSONObject, encryIV);
                    CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) AFLambdaS364S0000000_11.get$arr$(10));
                    arrayList.add(0, miniAppPkgInfo);
                    return arrayList;
                }
            }
        }
        String appId = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).appId;
        Lazy lazy = GamePluginManager.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Lazy lazy2 = GamePluginManager.LIZ;
        if (!((Boolean) ((GamePluginConfig) lazy2.getValue()).LIZIZ.getValue()).booleanValue()) {
            return arrayList;
        }
        if ((!((Boolean) ((GamePluginConfig) lazy2.getValue()).LJ.getValue()).booleanValue() && ((JSONObject) ((GamePluginConfig) lazy2.getValue()).LIZLLL.getValue()).optInt(appId, 0) != 1) || (jSONArrayOptJSONArray = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optJSONArray("biz_path")) == null || jSONArrayOptJSONArray.length() <= 0) {
            return arrayList;
        }
        String it2 = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optString("biz_md5");
        Intrinsics.checkNotNullExpressionValue(it2, "it");
        if (it2.length() <= 0 || (jSONArrayOptJSONArray2 = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optJSONArray("plugins")) == null || jSONArrayOptJSONArray2.length() <= 0) {
            return arrayList;
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, jSONArrayOptJSONArray);
        jSONObject4.put("md5", it2);
        jSONObject4.put("biz_main", true);
        JSONArray jSONArrayOptJSONArray6 = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optJSONArray("backup_biz_path");
        String backupBizMd5 = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optString("backup_biz_md5");
        if (jSONArrayOptJSONArray6 != null) {
            Intrinsics.checkNotNullExpressionValue(backupBizMd5, "backupBizMd5");
            if (backupBizMd5.length() > 0) {
                jSONObject = new JSONObject();
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, jSONArrayOptJSONArray6);
                jSONObject.put("md5", backupBizMd5);
            }
        }
        MiniAppPkgInfo miniAppPkgInfo2 = new MiniAppPkgInfo("__APP__", ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getEncryKey(), jSONObject4, jSONObject, ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getEncryIV());
        CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) AFLambdaS364S0000000_11.get$arr$(11));
        arrayList.add(0, miniAppPkgInfo2);
        JSONArray jSONArrayOptJSONArray7 = ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getOriginData().optJSONArray("backup_plugins");
        int length = jSONArrayOptJSONArray2.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i2);
            if (jSONObjectOptJSONObject5 == null) {
                return arrayList;
            }
            String key2 = jSONObjectOptJSONObject5.optString("name");
            jSONObjectOptJSONObject5.put("shared_plugin", true);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (jSONArrayOptJSONArray7 != null) {
                JsonUtils.Companion.forEachJSONObject(jSONArrayOptJSONArray7, new ALambdaS130S1100000_4(key2, (String) objectRef, (Ref.ObjectRef<JSONObject>) 0));
            }
            Intrinsics.checkNotNullExpressionValue(key2, "key");
            arrayList.add(new MiniAppPkgInfo(key2, ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getEncryKey(), jSONObjectOptJSONObject5, (JSONObject) objectRef.element, ((MiniAppMetaInfo) aLambdaS842S0100000_11.l0).getEncryIV()));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AnnieRenderViewLifeCycle annieRenderViewLifeCycle, int i) {
        super(0);
        this.$t = i;
        this.l0 = annieRenderViewLifeCycle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AwemeFollowServiceImpl awemeFollowServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeFollowServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(RemoteDebugStorage remoteDebugStorage, int i) {
        super(0);
        this.$t = i;
        this.l0 = remoteDebugStorage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(InteractPlatformServiceImpl interactPlatformServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactPlatformServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = checkFollowAwemeStateApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(WindowAdapterActivity windowAdapterActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = windowAdapterActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(UpdateFollowAwemeUserHandler updateFollowAwemeUserHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = updateFollowAwemeUserHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS842S0100000_11(AwemeFeedWidgetServiceImpl awemeFeedWidgetServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeFeedWidgetServiceImpl;
    }
}
