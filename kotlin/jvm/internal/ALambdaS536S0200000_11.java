package kotlin.jvm.internal;

import X.C0IXD;
import X.C0IXE;
import X.C0IYG;
import X.C0IYJ;
import X.C0IYQ;
import X.C0J5K;
import X.C0JI2;
import X.C0JNH;
import X.C0JNK;
import X.C0JNM;
import X.C0JPQ;
import X.C0JQ4;
import X.C0JRY;
import X.C1516520pSR;
import X.C1783250wOe;
import X.C2228681C4p;
import X.C457000HpH;
import X.C472010IWe;
import X.C472070IWk;
import X.C472780IZd;
import X.C472830IZi;
import X.C473930IbU;
import X.C481380InV;
import X.C481550Inm;
import X.C482810Ipo;
import X.C483300Iqb;
import X.C484630Isk;
import X.C484670Iso;
import X.C485420Iu1;
import X.C488370Iym;
import X.C491230J8c;
import X.C491240J8d;
import X.C491450J8y;
import X.C491500J9d;
import X.C492890JEm;
import X.C496440JSd;
import X.C948700agb;
import X.InterfaceC471990IWc;
import X.InterfaceC474070Ibi;
import X.InterfaceC484260Is9;
import X.InterfaceC484320IsF;
import X.InterfaceC490160J3z;
import Y.ACallableS12S1300000_11;
import Y.ACallableS3S1000000_11;
import Y.ACallableS49S0300000_11;
import Y.ACallableS9S0001000_11;
import Y.ACallableS9S0102000_11;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.CertificateUseCase;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.InteractIndependentStartUseCase;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractVConsoleService;
import com.bytedance.bdp.app.interactgame.biz.ime.ImeServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.anniex.lynxViewComponent.LynxViewComponent;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgReader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.AsyncUpdateMetaCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.requester.IpcRequestUtils;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.LogOperator;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.dns.BdpDnsManager;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog2;
import com.bytedance.bdp.appbase.service.shortcut.dialog.ShortCutConfirmDialog;
import com.bytedance.bdp.appbase.settings.expose.BdpABExposer;
import com.bytedance.bdp.appbase.settings.ipc.MainSettingsProvider;
import com.bytedance.bdp.appbase.strategy.ipc.TaskResultIpcWrapper;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpAnimationConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.game.UnityGameMetaRequestHandler;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl$reportMetaTimeline$1$WhenMappings;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProvider;
import com.bytedance.minigame.merge.app.minigame.live.module.custom.GLiveGameCustomHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveGuideIntoHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveSpHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveDataHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveUIHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIBar;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLivePrepareHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.DeviceOrientationService;
import com.bytedance.minigame.webglgame.StarkWebGLFontMgr;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.unisus.proto.Serializable;
import com.bytedance.unisus.proto.Serializer;
import com.bytedance.unisus.ttpkg.Compression;
import com.bytedance.unisus.ttpkg.Format;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleModel;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import com.coremedia.iso.boxes.MetaBox;
import com.he.jsbinding.JsScopedContext;
import com.lynx.jsbridge.JSModule;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.LynxContext;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.business.media.AudioServiceImpl;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.debug.DebugManager;
import com.minigame.merge.miniapp.debugv2.remote.MiniGameRemoteDebugManager;
import com.minigame.merge.miniapp.document.AppbrandOpenDocumentActivity;
import com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper;
import com.minigame.merge.miniapp.game.cloudgame.MiniGameCloudAbilityV2;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.FeedMiniGameEngineService;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.jsbridge.MiniGameJsRuntimeService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.launch.LaunchScreenService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.livecast.core.LiveCastStatus;
import com.minigame.merge.miniapp.livecast.view.CastFloatMessageDialog;
import com.minigame.merge.miniapp.mix.UnityPluginLoadingService;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameViewAppXLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameViewLaunchInfo;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.SCAdFree;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorSharePlugin;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.BatmanManagerDefaultImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.about.AboutInfo;
import com.tt.miniapp.about.MicroAppSubjectInfoView;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.business.ime.KeyboardDialog;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.webcomponent.WebComponentService;
import com.tt.miniapp.container.TranslucentHelper;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.debug.autotest.RemoteDebugAutoTest;
import com.tt.miniapp.debug.console.ConsoleLayout;
import com.tt.miniapp.debug.console.ConsoleService;
import com.tt.miniapp.debug.console.SimpleLifecycleCallback;
import com.tt.miniapp.debug.console.StrokedTextView;
import com.tt.miniapp.debug.remote.MiniAppRemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.inner.InnerServiceImpl;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JsThreadCallback;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.RouteData;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.kernel.SwitcherTipView;
import com.tt.miniapp.kernel.WebKernelSwitcherComponent;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.livecast.MiniAppLiveCastService;
import com.tt.miniapp.livecast.core.ipc.InnerLiveCastIpcProvider;
import com.tt.miniapp.livecast.core.reader.ProducerProcessFrameReader;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.PerfMonitorListener;
import com.tt.miniapp.monitor.performance.task.FpsMonitorTask;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.page.MiniAppViewHelper;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.page.beforeunload.CustomContentDialog;
import com.tt.miniapp.permission.AuthorizeConfig;
import com.tt.miniapp.permission.AuthorizeConfig.SubPermissionConfig;
import com.tt.miniapp.permission.PermissionSettingActivity;
import com.tt.miniapp.permission.PermissionViewHelper;
import com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager;
import com.tt.miniapp.permission.contextservice.manager.MiniAppAuthManager;
import com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity;
import com.tt.miniapp.permission.ui.view.CheckItemView;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapp.report.analysis.RuntimeContextLogServiceImpl;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.titlemenu.BdpMenuDialogV2;
import com.tt.miniapp.titlemenu.view.contact.ContactShareLayout;
import com.tt.miniapp.trust.BdpTrustHelperService;
import com.tt.miniapp.trust.TrustEventHelper;
import com.tt.miniapp.util.JsErrorEventSender;
import com.tt.miniapp.util.JsRuntimeErrorReporter;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.webbridge.async.InsertFollowAwemeUserHandler;
import com.tt.miniapp.webbridge.async.RemoveFollowAwemeUserHandler;
import com.tt.miniapp.webbridge.async.UpdateFollowAwemeUserHandler;
import com.tt.miniapp.webbridge.async.livereservation.InsertLiveReservationHandler;
import com.tt.miniapp.webbridge.async.livereservation.RemoveLiveReservationHandler;
import com.tt.miniapp.webbridge.async.livereservation.UpdateLiveReservationHandler;
import com.tt.miniapp.webbridge.sync.input.InsertInputHandler;
import com.tt.miniapp.webbridge.sync.input.RemoveInputHandler;
import com.tt.miniapp.webbridge.sync.lynxView.InsertLynxViewHandler;
import com.tt.miniapp.webbridge.sync.lynxView.RemoveLynxViewHandler;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.ad.splash.SplashAdViewExpand;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS33S1101000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ALambdaS536S0200000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Activity activity, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Activity activity, TranslucentHelper.TranslucentListener translucentListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = translucentListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Application application, MicroApkSettingActivity microApkSettingActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = application;
        this.l1 = microApkSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Context context, MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Context context, BdpTitleBar bdpTitleBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = bdpTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Context context, AbsBdpTitleBar absBdpTitleBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = absBdpTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Intent intent, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = intent;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(View view, AppbrandSinglePage appbrandSinglePage, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = appbrandSinglePage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(View view, SplashAdViewExpand splashAdViewExpand, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = splashAdViewExpand;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(ImageView imageView, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l0 = imageView;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(TextView textView, BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = textView;
        this.l1 = awemeOfficialAccountInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(FragmentActivity fragmentActivity, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InteractVConsoleService interactVConsoleService, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactVConsoleService;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(ImeServiceImpl imeServiceImpl, ResultCallback resultCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = imeServiceImpl;
        this.l0 = resultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InteractViewServiceImpl interactViewServiceImpl, InteractGameContext interactGameContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactViewServiceImpl;
        this.l0 = interactGameContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InnerInteractAppView innerInteractAppView, InteractGameView interactGameView, int i) {
        super(0);
        this.$t = i;
        this.l1 = innerInteractAppView;
        this.l0 = interactGameView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InteractGameContext interactGameContext, InteractViewServiceImpl interactViewServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactGameContext;
        this.l1 = interactViewServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InteractPkgSourceImpl interactPkgSourceImpl, MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactPkgSourceImpl;
        this.l0 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AnnieContainerContextService annieContainerContextService, BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = annieContainerContextService;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AppLaunchScheduler appLaunchScheduler, AsyncUpdateMetaCallback asyncUpdateMetaCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = appLaunchScheduler;
        this.l0 = asyncUpdateMetaCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AppLaunchScheduler appLaunchScheduler, SchemaInfo schemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = appLaunchScheduler;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniAppFileDao miniAppFileDao, InteractPkgSourceImpl interactPkgSourceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppFileDao;
        this.l1 = interactPkgSourceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniAppFileDao miniAppFileDao, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppFileDao;
        this.l1 = miniAppPkgSourcesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniAppFileDao miniAppFileDao, ScGamePkgSourceImpl scGamePkgSourceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppFileDao;
        this.l1 = scGamePkgSourceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniAppMetaInfo miniAppMetaInfo, MiniAppFileDao miniAppFileDao, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniAppMetaInfo;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniAppPkgSourcesImpl;
        this.l0 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(PkgReader pkgReader, InteractPkgSourceImpl interactPkgSourceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = pkgReader;
        this.l1 = interactPkgSourceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(PkgReader pkgReader, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = pkgReader;
        this.l1 = miniAppPkgSourcesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(PkgReader pkgReader, PkgReader.PkgReuseResult pkgReuseResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = pkgReader;
        this.l0 = pkgReuseResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(PkgReader pkgReader, ScGamePkgSourceImpl scGamePkgSourceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = pkgReader;
        this.l1 = scGamePkgSourceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AppConfig appConfig, MiniAppFileDao miniAppFileDao, int i) {
        super(0);
        this.$t = i;
        this.l0 = appConfig;
        this.l1 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(TTWebViewService tTWebViewService, C472830IZi c472830IZi, int i) {
        super(0);
        this.$t = i;
        this.l0 = tTWebViewService;
        this.l1 = c472830IZi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AppPermissionResult appPermissionResult, MiniAppAuthManager miniAppAuthManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = appPermissionResult;
        this.l1 = miniAppAuthManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Flow flow, JscCoreService jscCoreService, int i) {
        super(0);
        this.$t = i;
        this.l0 = flow;
        this.l1 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, Lifecycle.Event event, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.l0 = event;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, InteractControlServiceImpl interactControlServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = interactControlServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, UnityGameMetaRequestHandler unityGameMetaRequestHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = unityGameMetaRequestHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, DeviceOrientationService deviceOrientationService, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = deviceOrientationService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, FeedBackRedDotTipsHelper feedBackRedDotTipsHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = feedBackRedDotTipsHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, LiveCastStatus liveCastStatus, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = liveCastStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, BdpPopupService bdpPopupService, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = bdpPopupService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, MiniAppRemoteDebugManager miniAppRemoteDebugManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = miniAppRemoteDebugManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, com.tt.miniapp.livecast.core.LiveCastStatus liveCastStatus, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = liveCastStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, CheckItemView checkItemView, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = checkItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, com.tt.miniapp.popup.BdpPopupService bdpPopupService, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = bdpPopupService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AppInfo appInfo, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = appInfo;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MicroApkConfirmDialog2 microApkConfirmDialog2, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = microApkConfirmDialog2;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(ShortCutConfirmDialog shortCutConfirmDialog, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = shortCutConfirmDialog;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpABExposer bdpABExposer, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpABExposer;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(TaskResultIpcWrapper taskResultIpcWrapper, C473930IbU c473930IbU, int i) {
        super(0);
        this.$t = i;
        this.l1 = taskResultIpcWrapper;
        this.l0 = c473930IbU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpTitleBar bdpTitleBar, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpTitleBar;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpTitleBar bdpTitleBar, AppbrandSinglePage appbrandSinglePage, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpTitleBar;
        this.l1 = appbrandSinglePage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BasicUiService basicUiService, BdpToast bdpToast, int i) {
        super(0);
        this.$t = i;
        this.l1 = basicUiService;
        this.l0 = bdpToast;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpRequest bdpRequest, BdpResponseListener bdpResponseListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpRequest;
        this.l0 = bdpResponseListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(ScGamePkgSourceImpl scGamePkgSourceImpl, MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = scGamePkgSourceImpl;
        this.l0 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(UnityJsEngine unityJsEngine, UnityJsModel unityJsModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = unityJsEngine;
        this.l0 = unityJsModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(GameLiveServiceImpl gameLiveServiceImpl, BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = gameLiveServiceImpl;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(MainGameIpcProvider mainGameIpcProvider, MainGameIpcProvider mainGameIpcProvider2, IpcBaseCallback<Integer> ipcBaseCallback) {
        super(0);
        this.$t = ipcBaseCallback;
        this.l1 = mainGameIpcProvider;
        this.l0 = mainGameIpcProvider2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(GLiveUIBar gLiveUIBar, BdpAnimationConfig bdpAnimationConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = gLiveUIBar;
        this.l0 = bdpAnimationConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(StarkWebGLFontMgr.LoadFontListener loadFontListener, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = loadFontListener;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Serializer serializer, Serializable serializable, int i) {
        super(0);
        this.$t = i;
        this.l1 = serializer;
        this.l0 = serializable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Serializer serializer, Map.Entry entry, int i) {
        super(0);
        this.$t = i;
        this.l1 = serializer;
        this.l0 = entry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AwemeMainIpcProvider awemeMainIpcProvider, MiniGameCloudAbilityV2 miniGameCloudAbilityV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeMainIpcProvider;
        this.l1 = miniGameCloudAbilityV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AudioServiceImpl audioServiceImpl, BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = audioServiceImpl;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(IBatManManger iBatManManger, MiniGameCloudAbilityV2 miniGameCloudAbilityV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = iBatManManger;
        this.l1 = miniGameCloudAbilityV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniGameRemoteDebugManager miniGameRemoteDebugManager, InterfaceC474070Ibi interfaceC474070Ibi, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameRemoteDebugManager;
        this.l0 = interfaceC474070Ibi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l1 = appbrandOpenDocumentActivity;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(FeedDirectPlayCardService feedDirectPlayCardService, C484670Iso c484670Iso, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedDirectPlayCardService;
        this.l0 = c484670Iso;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniGameView miniGameView, BitmapDrawable bitmapDrawable, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameView;
        this.l0 = bitmapDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniGameView miniGameView, MiniGameLaunchViewService miniGameLaunchViewService, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameView;
        this.l0 = miniGameLaunchViewService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniGameJsRuntimeService miniGameJsRuntimeService, TMGRuntime tMGRuntime, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameJsRuntimeService;
        this.l0 = tMGRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(LaunchScreenService launchScreenService, C0JI2 c0ji2, int i) {
        super(0);
        this.$t = i;
        this.l1 = launchScreenService;
        this.l0 = c0ji2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(UnityPluginLoadingService unityPluginLoadingService, C1783250wOe c1783250wOe, int i) {
        super(0);
        this.$t = i;
        this.l1 = unityPluginLoadingService;
        this.l0 = c1783250wOe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniGameLaunchInfo miniGameLaunchInfo, SchemaInfo schemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameLaunchInfo;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniGameViewAppXLaunchInfo miniGameViewAppXLaunchInfo, SchemaInfo schemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameViewAppXLaunchInfo;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MoreMenuV2Dialog moreMenuV2Dialog, BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = moreMenuV2Dialog;
        this.l0 = awemeOfficialAccountInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(MoreMenuV2Dialog moreMenuV2Dialog, MoreMenuV2Dialog moreMenuV2Dialog2, List<? extends BdpMenuItem<?>> list) {
        super(0);
        this.$t = list;
        this.l1 = moreMenuV2Dialog;
        this.l0 = moreMenuV2Dialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(SCAdFree sCAdFree, C0JNM c0jnm, int i) {
        super(0);
        this.$t = i;
        this.l1 = sCAdFree;
        this.l0 = c0jnm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(LiveAnchorSharePlugin liveAnchorSharePlugin, LiveAnchorSharePlugin liveAnchorSharePlugin2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = liveAnchorSharePlugin;
        this.l0 = liveAnchorSharePlugin2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BatmanManagerDefaultImpl batmanManagerDefaultImpl, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = batmanManagerDefaultImpl;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(WebViewManager.IRender iRender, WebComponentService webComponentService, int i) {
        super(0);
        this.$t = i;
        this.l0 = iRender;
        this.l1 = webComponentService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniAppContext miniAppContext, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppContext;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity appbrandOpenDocumentActivity, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l1 = appbrandOpenDocumentActivity;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(com.tt.miniapp.business.ime.ImeServiceImpl imeServiceImpl, ResultCallback resultCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = imeServiceImpl;
        this.l0 = resultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BaseAppComponent baseAppComponent, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseAppComponent;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(RemoteDebugAutoTest remoteDebugAutoTest, RemoteDebugAutoTest remoteDebugAutoTest2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = remoteDebugAutoTest;
        this.l0 = remoteDebugAutoTest2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(ConsoleService consoleService, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l1 = consoleService;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(RemoteDebugManager remoteDebugManager, RemoteDebugManager remoteDebugManager2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = remoteDebugManager;
        this.l0 = remoteDebugManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InnerServiceImpl innerServiceImpl, InnerService.JsRuntimeError jsRuntimeError, int i) {
        super(0);
        this.$t = i;
        this.l1 = innerServiceImpl;
        this.l0 = jsRuntimeError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(JscCoreService jscCoreService, RouteData routeData, int i) {
        super(0);
        this.$t = i;
        this.l1 = jscCoreService;
        this.l0 = routeData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(JsWorker jsWorker, JsScopedContext jsScopedContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = jsWorker;
        this.l0 = jsScopedContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(WebKernelSwitcherComponent webKernelSwitcherComponent, WebKernelSwitcherComponent.AnonymousClass1 anonymousClass1, int i) {
        super(0);
        this.$t = i;
        this.l0 = webKernelSwitcherComponent;
        this.l1 = anonymousClass1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InnerLiveCastIpcProvider innerLiveCastIpcProvider, ProducerProcessFrameReader producerProcessFrameReader, int i) {
        super(0);
        this.$t = i;
        this.l0 = innerLiveCastIpcProvider;
        this.l1 = producerProcessFrameReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(PerfMonitor perfMonitor, PerfMonitor.MonitorScene monitorScene, int i) {
        super(0);
        this.$t = i;
        this.l1 = perfMonitor;
        this.l0 = monitorScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(PerfMonitor perfMonitor, PerfMonitor perfMonitor2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = perfMonitor;
        this.l0 = perfMonitor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AppbrandViewWindowRoot appbrandViewWindowRoot, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = appbrandViewWindowRoot;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniAppView miniAppView, MiniAppTTWebLoadStateManager.State state, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniAppView;
        this.l0 = state;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniAppViewService miniAppViewService, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniAppViewService;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(CustomContentDialog customContentDialog, CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = customContentDialog;
        this.l0 = customDialogBeforeUnloadConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(AuthorizeConfig.SubPagePermissionConfig subPagePermissionConfig, AuthorizeConfig authorizeConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = subPagePermissionConfig;
        this.l1 = authorizeConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BaseAuthUIManager baseAuthUIManager, String[] strArr, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseAuthUIManager;
        this.l0 = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpMenuDialogV2 bdpMenuDialogV2, AboutInfo aboutInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpMenuDialogV2;
        this.l0 = aboutInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(BdpMenuDialogV2 bdpMenuDialogV2, BdpMenuDialogV2 bdpMenuDialogV22, List<? extends Object> list) {
        super(0);
        this.$t = list;
        this.l1 = bdpMenuDialogV2;
        this.l0 = bdpMenuDialogV22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InsertFollowAwemeUserHandler insertFollowAwemeUserHandler, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = insertFollowAwemeUserHandler;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(RemoveFollowAwemeUserHandler removeFollowAwemeUserHandler, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = removeFollowAwemeUserHandler;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(RemoveLiveReservationHandler removeLiveReservationHandler, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = removeLiveReservationHandler;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(UpdateLiveReservationHandler updateLiveReservationHandler, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = updateLiveReservationHandler;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(RemoveInputHandler removeInputHandler, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = removeInputHandler;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InsertLynxViewHandler insertLynxViewHandler, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = insertLynxViewHandler;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(Runnable runnable, MiniAppViewHelper miniAppViewHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = runnable;
        this.l1 = miniAppViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(List list, List<PermissionSettingActivity.Companion.PermissionData> list2, PermissionSettingActivity permissionSettingActivity) {
        super(0);
        this.$t = permissionSettingActivity;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(Function0 function0, Function0<Integer> function02, Function0<String> function03) {
        super(0);
        this.$t = function03;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(Function2 function2, Function2<? super Integer, ? super Boolean, Unit> function22, GLiveGameCustomHelper gLiveGameCustomHelper) {
        super(0);
        this.$t = gLiveGameCustomHelper;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(JSONObject jSONObject, LynxViewComponent lynxViewComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = lynxViewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(JSONObject jSONObject, RuntimeContextLogServiceImpl runtimeContextLogServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = runtimeContextLogServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(JSONObject jSONObject, UpdateFollowAwemeUserHandler updateFollowAwemeUserHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = updateFollowAwemeUserHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(JSONObject jSONObject, InsertLiveReservationHandler insertLiveReservationHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = insertLiveReservationHandler;
    }

    public static void android_widget_ImageView_fork_by_sceneContext_setId$0(ImageView imageView, int i) {
        imageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar$homeIcon$2.invoke()");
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((AppbrandViewWindowRoot) aLambdaS536S0200000_11.l1).showBulletContainer((View) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        TTWebViewService tTWebViewService = (TTWebViewService) aLambdaS536S0200000_11.l0;
        C472830IZi c472830IZi = (C472830IZi) aLambdaS536S0200000_11.l1;
        tTWebViewService.checkNewWebViewAndShowTips(c472830IZi.LIZIZ, c472830IZi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((MicroApkConfirmDialog) aLambdaS536S0200000_11.l1).setDynamicContent((JSONObject) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((MicroApkConfirmDialog2) aLambdaS536S0200000_11.l1).setDynamicContent((JSONObject) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((ShortCutConfirmDialog) aLambdaS536S0200000_11.l1).setDynamicContent((JSONObject) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return new GLiveDataHelper((GameLiveServiceImpl) aLambdaS536S0200000_11.l1, (BdpAppContext) aLambdaS536S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return new GLiveGameCustomHelper((GameLiveServiceImpl) aLambdaS536S0200000_11.l1, (BdpAppContext) aLambdaS536S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return new GLiveGuideIntoHelper((GameLiveServiceImpl) aLambdaS536S0200000_11.l1, (BdpAppContext) aLambdaS536S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return new GLiveGuideQuitHelper((GameLiveServiceImpl) aLambdaS536S0200000_11.l1, (BdpAppContext) aLambdaS536S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return new GLivePrepareHelper((GameLiveServiceImpl) aLambdaS536S0200000_11.l1, (BdpAppContext) aLambdaS536S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return new GLiveSpHelper((GameLiveServiceImpl) aLambdaS536S0200000_11.l1, (BdpAppContext) aLambdaS536S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return new GLiveUIHelper((GameLiveServiceImpl) aLambdaS536S0200000_11.l1, (BdpAppContext) aLambdaS536S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return new GLiveVerifyHelper((GameLiveServiceImpl) aLambdaS536S0200000_11.l1, (BdpAppContext) aLambdaS536S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((MainGameIpcProvider) aLambdaS536S0200000_11.l1).canStartLive((IpcBaseCallback) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((MainGameIpcProvider) aLambdaS536S0200000_11.l1).initHostEnv((IpcBaseCallback) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        C491450J8y.LJIIJ((FragmentActivity) aLambdaS536S0200000_11.l0, 0, (Intent) aLambdaS536S0200000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return new DeviceOrientationHandler((BdpAppContext) aLambdaS536S0200000_11.l0, (DeviceOrientationService) aLambdaS536S0200000_11.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((InnerInteractAppView) aLambdaS536S0200000_11.l1).addView((InteractGameView) aLambdaS536S0200000_11.l0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((Serializable) aLambdaS536S0200000_11.l0)._serialize((Serializer) aLambdaS536S0200000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((InnerInteractAppView) aLambdaS536S0200000_11.l1, (InteractGameView) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((LaunchScreenService) aLambdaS536S0200000_11.l1).launchScreen((C0JI2) aLambdaS536S0200000_11.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS536S0200000_11.l0;
        InteractControlServiceImpl interactControlServiceImpl = (InteractControlServiceImpl) aLambdaS536S0200000_11.l1;
        return new CertificateUseCase(bdpAppContext, interactControlServiceImpl, interactControlServiceImpl.getViewManager(), ((InteractControlServiceImpl) aLambdaS536S0200000_11.l1).getIndependentStartUseCase());
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        C491240J8d c491240J8d = ((MoreMenuV2Dialog) aLambdaS536S0200000_11.l1).contactShareLayout;
        if (c491240J8d != null) {
            c491240J8d.LJ((List) aLambdaS536S0200000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS536S0200000_11.l0, (Intent) aLambdaS536S0200000_11.l1);
        C491450J8y.LIZ((Activity) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS536S0200000_11.l0, (Intent) aLambdaS536S0200000_11.l1);
        C491450J8y.LIZ((Activity) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        KeyboardDialog keyboardDialog = ((com.tt.miniapp.business.ime.ImeServiceImpl) aLambdaS536S0200000_11.l1).getKeyboardDialog();
        final ResultCallback resultCallback = (ResultCallback) aLambdaS536S0200000_11.l0;
        keyboardDialog.hideKeyboard(new KeyboardDialog.ActionCallback() { // from class: com.tt.miniapp.business.ime.ImeServiceImpl$hideGameIme$1$1
            @Override // com.tt.miniapp.business.ime.KeyboardDialog.ActionCallback
            public void onSucceed() {
                resultCallback.onSucceed();
            }

            @Override // com.tt.miniapp.business.ime.KeyboardDialog.ActionCallback
            public void onFailure(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                resultCallback.onFailed(msg);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        InputMethodUtil.showSoftKeyboard(((WebViewManager.IRender) aLambdaS536S0200000_11.l0).getWebView(), ((WebComponentService) aLambdaS536S0200000_11.l1).getAppContext().getApplicationContext());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        Application applicationContext = ((ConsoleService) aLambdaS536S0200000_11.l1).getMiniAppContext().getApplicationContext();
        final ConsoleService consoleService = (ConsoleService) aLambdaS536S0200000_11.l1;
        final Object obj = aLambdaS536S0200000_11.l0;
        applicationContext.registerActivityLifecycleCallbacks(new SimpleLifecycleCallback() { // from class: com.tt.miniapp.debug.console.ConsoleService$onShowConsole$1$1
            @Override // com.tt.miniapp.debug.console.SimpleLifecycleCallback, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                consoleService.getMiniAppContext().getApplicationContext().unregisterActivityLifecycleCallbacks(this);
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.onMain();
                builder.delayed(350L, TimeUnit.MILLISECONDS);
                builder.runnable(new ALambdaS536S0200000_11(consoleService, obj, 116));
                builder.start();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((RemoteDebugManager) aLambdaS536S0200000_11.l1).connectToJsRuntime();
        ((RemoteDebugManager) aLambdaS536S0200000_11.l1).connectToRenderView();
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) aLambdaS536S0200000_11.l1;
        remoteDebugManager.connectToIde(remoteDebugManager.getDebugUrl(), (Function0) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((InnerLiveCastIpcProvider) aLambdaS536S0200000_11.l0).release(((ProducerProcessFrameReader) aLambdaS536S0200000_11.l1).getAppId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        FpsMonitorTask fpsMonitorTask = ((PerfMonitor) aLambdaS536S0200000_11.l1).mFpsMonitorTask;
        if (fpsMonitorTask != null) {
            fpsMonitorTask.startMonitor((PerfMonitor.MonitorScene) aLambdaS536S0200000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (((View) aLambdaS536S0200000_11.l0).getParent() == null) {
            ((AppbrandSinglePage) aLambdaS536S0200000_11.l1).addView((View) aLambdaS536S0200000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((KeyBoardHeightService) ((MiniAppViewService) aLambdaS536S0200000_11.l1).getAppContext().getService(KeyBoardHeightService.class)).bind((FragmentActivity) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        Activity currentActivity = ((BaseAuthUIManager) aLambdaS536S0200000_11.l1).getCurrentActivity();
        if (currentActivity != null) {
            ((BaseAuthUIManager) aLambdaS536S0200000_11.l1).handleSystemNeverShowPermissionDialog(currentActivity, (String[]) aLambdaS536S0200000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ContactShareLayout contactShareLayout = ((BdpMenuDialogV2) aLambdaS536S0200000_11.l1).mContactShareLayout;
        if (contactShareLayout != null) {
            contactShareLayout.updateData((List) aLambdaS536S0200000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).operateLynxViewComponent((BaseAppComponent) aLambdaS536S0200000_11.l0, (JSONObject) aLambdaS536S0200000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS536S0200000_11.l0;
        InteractControlServiceImpl interactControlServiceImpl = (InteractControlServiceImpl) aLambdaS536S0200000_11.l1;
        return new InteractIndependentStartUseCase(bdpAppContext, interactControlServiceImpl, interactControlServiceImpl.getViewManager());
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((BdpTrustHelperService) BdpManager.getInst().getService(BdpTrustHelperService.class)).recordBizCustomXConfigInfo((Context) aLambdaS536S0200000_11.l0, (MiniAppMetaInfo) aLambdaS536S0200000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        boolean z;
        PkgReader pkgReader = (PkgReader) aLambdaS536S0200000_11.l1;
        if (((PkgReader.PkgReuseResult) aLambdaS536S0200000_11.l0) == PkgReader.PkgReuseResult.REUSE_SUCCESS) {
            z = true;
        } else {
            z = false;
        }
        pkgReader.LJIIL(pkgReader.LJIILL, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        Lazy lazy = IpcRequestUtils.LIZ;
        BdpResponse bdpResponseLIZIZ = IpcRequestUtils.LIZIZ((BdpRequest) aLambdaS536S0200000_11.l1);
        BdpResponseListener bdpResponseListener = (BdpResponseListener) aLambdaS536S0200000_11.l0;
        if (bdpResponseListener != null) {
            bdpResponseListener.onResponse(bdpResponseLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((MiniAppView) aLambdaS536S0200000_11.l1).showTTWebViewTips();
        ((MiniAppView) aLambdaS536S0200000_11.l1).updateProcessOnTTwebTips(((MiniAppTTWebLoadStateManager.State) aLambdaS536S0200000_11.l0).b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((InteractVConsoleService) aLambdaS536S0200000_11.l1).initDebugWebView((ViewGroup) aLambdaS536S0200000_11.l0);
        ((InteractVConsoleService) aLambdaS536S0200000_11.l1).initVConsoleBtn((ViewGroup) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpPool.postMain(new ALambdaS135S1200000_4((ImageView) aLambdaS536S0200000_11.l0, (TextView) aLambdaS536S0200000_11.l1, HostProcessBridge.getLoginCookie(), 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((BdpAppContext) aLambdaS536S0200000_11.l1).getLifecycle().addObserver((LifecycleObserver) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((BdpAppContext) aLambdaS536S0200000_11.l1).getLifecycle().removeObserver((LifecycleObserver) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_page_consistency_detection", (AppInfo) aLambdaS536S0200000_11.l0);
        builder.addKVJsonObject((JSONObject) aLambdaS536S0200000_11.l1);
        builder.build().flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_strategy_inference_result", (AppInfo) aLambdaS536S0200000_11.l0);
        builder.addKVJsonObject((JSONObject) aLambdaS536S0200000_11.l1);
        builder.build().flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((ImeServiceImpl) aLambdaS536S0200000_11.l1).getKeyboardDialog().LIZ(new C496440JSd((ResultCallback) aLambdaS536S0200000_11.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((BasicUiService) aLambdaS536S0200000_11.l1).getToastManager().showToast(((BasicUiService) aLambdaS536S0200000_11.l1).getAppContext().getCurrentActivity(), (BdpToast) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (!C482810Ipo.LJ()) {
            return ((UnityJsEngine) aLambdaS536S0200000_11.l1).loadWebGLBundlesScript((UnityJsModel) aLambdaS536S0200000_11.l0);
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        InteractGameView interactGameView = new InteractGameView((InteractGameContext) aLambdaS536S0200000_11.l0, true);
        final InteractViewServiceImpl interactViewServiceImpl = (InteractViewServiceImpl) aLambdaS536S0200000_11.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interactGameView, new ViewGroup.LayoutParams(-1, -1));
        interactGameView.setFirstPaintListener(new InterfaceC484320IsF() { // from class: X.0ItL
            @Override // X.InterfaceC484320IsF
            public final void onFirstPaint() {
                interactViewServiceImpl.dispatchFirstPaint();
            }
        });
        return interactGameView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((Function2) aLambdaS536S0200000_11.l0).invoke(0, Boolean.valueOf(((GLiveGameCustomHelper) aLambdaS536S0200000_11.l1).getService().isLiving()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        return C0JRY.LIZIZ(((BdpAppContext) aLambdaS536S0200000_11.l0).getApplicationContext(), ((FeedBackRedDotTipsHelper) aLambdaS536S0200000_11.l1).getFeedBackUnreadMsgStatus());
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        AwemeMainIpcProvider awemeMainIpcProvider = (AwemeMainIpcProvider) aLambdaS536S0200000_11.l0;
        final MiniGameCloudAbilityV2 miniGameCloudAbilityV2 = (MiniGameCloudAbilityV2) aLambdaS536S0200000_11.l1;
        awemeMainIpcProvider.installPlugin("com.ss.android.ugc.aweme.plugin.xground.player", new IpcBaseCallback<Bundle>() { // from class: com.minigame.merge.miniapp.game.cloudgame.MiniGameCloudAbilityV2$doCheckXplayPluginAndInitCloudGame$1$1$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Bundle bundle) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("installPlugin callback with: statusCode = ");
                sb.append(i);
                sb.append(", message = ");
                sb.append(str);
                sb.append(", result = ");
                sb.append(bundle);
                BdpLogger.i("MiniGameCloudAbilityV2", StringBuilderCache.release(sb));
                BdpPool.runOnMain(new ALambdaS33S1101000_11(i, miniGameCloudAbilityV2, str, 0));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService) ((MiniGameViewService) aLambdaS536S0200000_11.l1).getAppContext().getService(com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService.class)).bind((FragmentActivity) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        DebugManager debugManager = (DebugManager) ((MiniGameJsRuntimeService) aLambdaS536S0200000_11.l1).getAppContext().getService(DebugManager.class);
        final TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS536S0200000_11.l0;
        debugManager.openRemoteDebugIfNeed(new InterfaceC474070Ibi() { // from class: X.0Ibf
            @Override // X.InterfaceC474070Ibi
            public final void LIZ(boolean z) {
                tMGRuntime.LJIJ.setValueIfAbsent(Boolean.valueOf(z));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        CastFloatMessageDialog castFloatMessageDialog = ((MiniGameLiveCastService) aLambdaS536S0200000_11.l1).castDialog;
        if (castFloatMessageDialog != null) {
            castFloatMessageDialog.updateMessage((List) aLambdaS536S0200000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        MoreMenuV1Dialog moreMenuV1Dialog = (MoreMenuV1Dialog) aLambdaS536S0200000_11.l1;
        C491230J8c c491230J8c = moreMenuV1Dialog.mMenuPagerAdapter;
        if (c491230J8c != null) {
            moreMenuV1Dialog.setMSourceMenuList((List) aLambdaS536S0200000_11.l0);
            List<BdpMenuItem<?>> viewItems = moreMenuV1Dialog.getViewItems();
            c491230J8c.d = viewItems;
            viewItems.size();
            c491230J8c.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (((MoreMenuV2Dialog) aLambdaS536S0200000_11.l1).notifyAdapterDataSetChanged()) {
            ((MoreMenuV2Dialog) aLambdaS536S0200000_11.l1).setMSourceMenuList((List) aLambdaS536S0200000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C948700agb.LIZ(((Number) ((Function0) aLambdaS536S0200000_11.l0).invoke()).intValue(), 1L));
        sb.append((char) 20010);
        sb.append((String) ((Function0) aLambdaS536S0200000_11.l1).invoke());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        String schema;
        MainHostIpcProvider mainHostIpcProvider = (MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class);
        SchemaInfo schemeInfo = ((LiveAnchorSharePlugin) aLambdaS536S0200000_11.l1).LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            schema = schemeInfo.toSchema();
        } else {
            schema = null;
        }
        mainHostIpcProvider.reportLiveAnchorShareEvent("mp_live_share_page_click", schema, (Map) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        String schema;
        MainHostIpcProvider mainHostIpcProvider = (MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class);
        SchemaInfo schemeInfo = ((LiveAnchorSharePlugin) aLambdaS536S0200000_11.l1).LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            schema = schemeInfo.toSchema();
        } else {
            schema = null;
        }
        mainHostIpcProvider.reportLiveAnchorShareEvent("mp_live_share_page_show", schema, (Map) aLambdaS536S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (!((AuthorizationService) ((RemoteDebugAutoTest) aLambdaS536S0200000_11.l1).getAppContext().getService(AuthorizationService.class)).getAuthorizeUIManager().clickAuthViewAllowButton()) {
            ((Ref.ObjectRef) aLambdaS536S0200000_11.l0).element = "authorizeAllow fail， errMessage = AuthView is null";
            BdpLogger.e("RemoteDebugAutoTest", "authorizeAllow fail， errMessage = AuthView is null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (!((AuthorizationService) ((RemoteDebugAutoTest) aLambdaS536S0200000_11.l1).getAppContext().getService(AuthorizationService.class)).getAuthorizeUIManager().clickAuthViewCancelButton()) {
            ((Ref.ObjectRef) aLambdaS536S0200000_11.l0).element = "authorizeCancel fail， errMessage = AuthView is null";
            BdpLogger.e("RemoteDebugAutoTest", "authorizeCancel fail， errMessage = AuthView is null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS536S0200000_11.l0;
        Looper looper = ((MiniAppRemoteDebugManager) aLambdaS536S0200000_11.l1).getMHt().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mHt.looper");
        return new RemoteDebugAutoTest(bdpAppContext, looper, ((MiniAppRemoteDebugManager) aLambdaS536S0200000_11.l1).isTestServerTask());
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        AppInfo appInfo = ((MiniAppContext) aLambdaS536S0200000_11.l0).getAppInfo();
        Intrinsics.checkNotNullExpressionValue(appInfo, "appContext.appInfo");
        Event.Builder builder = Event.builder("mp_screen_classify_detect", (MiniAppContext) aLambdaS536S0200000_11.l0, appInfo.getSchemeInfo(), appInfo.getMetaInfo());
        builder.addKVJsonObject((JSONObject) aLambdaS536S0200000_11.l1);
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((Flow) aLambdaS536S0200000_11.l0).put("startTimeMillis", Long.valueOf(System.currentTimeMillis()));
        ((Flow) aLambdaS536S0200000_11.l0).put("startTime", Long.valueOf(SystemClock.elapsedRealtime()));
        ((JscCoreService) aLambdaS536S0200000_11.l1).mStartAppServicePostResult.setValueIfAbsent(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((JscCoreService) aLambdaS536S0200000_11.l1).sendOnAppRouteEventToBullet((RouteData) aLambdaS536S0200000_11.l0);
        if (((MiniAppLiveCastService) ((JscCoreService) aLambdaS536S0200000_11.l1).getAppContext().getService(MiniAppLiveCastService.class)).isAuthorCasting()) {
            ((MiniAppLiveCastService) ((JscCoreService) aLambdaS536S0200000_11.l1).getAppContext().getService(MiniAppLiveCastService.class)).sendOnAppRoute(((RouteData) aLambdaS536S0200000_11.l0).pageUrl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS536S0200000_11 aLambdaS536S0200000_11) throws ErrnoException {
        String jsCoreFileName = ((JsWorker) aLambdaS536S0200000_11.l1).getJsCoreFileName();
        File file = ((JsWorker) aLambdaS536S0200000_11.l1).getBaseBundle().getBaseBundleModel().getFile(jsCoreFileName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jsCoreFileName);
        sb.append("?from=ttjssdk");
        ((JsScopedContext) aLambdaS536S0200000_11.l0).loadJs(file.getAbsolutePath(), StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        boolean zIsLightBackground = ((TitleBarService) ((WebKernelSwitcherComponent) aLambdaS536S0200000_11.l0).getMiniAppContext().getService(TitleBarService.class)).isLightBackground();
        SwitcherTipView switcherTipView = (SwitcherTipView) ((WebKernelSwitcherComponent) aLambdaS536S0200000_11.l0).rootView;
        if (switcherTipView != null) {
            switcherTipView.updateProgressAndBackground(((WebKernelSwitcherComponent.AnonymousClass1) aLambdaS536S0200000_11.l1).currentProgress, zIsLightBackground);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        Application applicationContext = ((BdpAppContext) aLambdaS536S0200000_11.l0).getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("正在投屏中");
        sb.append(((com.tt.miniapp.livecast.core.LiveCastStatus) aLambdaS536S0200000_11.l1).getValue());
        sb.append(" 请稍等");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, StringBuilderCache.release(sb), 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpHostSupportService bdpHostSupportService = (BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class);
        String appId = ((BdpAppContext) aLambdaS536S0200000_11.l0).getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        bdpHostSupportService.logLiveCastDialogAction(appId, "cancel_cast_btn_click", ((CheckItemView) aLambdaS536S0200000_11.l1).isChecked(), ((BdpAppContext) aLambdaS536S0200000_11.l0).getAppInfo().getAppName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpHostSupportService bdpHostSupportService = (BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class);
        String appId = ((BdpAppContext) aLambdaS536S0200000_11.l0).getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        bdpHostSupportService.logLiveCastDialogAction(appId, "start_cast_btn_click", ((CheckItemView) aLambdaS536S0200000_11.l1).isChecked(), ((BdpAppContext) aLambdaS536S0200000_11.l0).getAppInfo().getAppName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpHostSupportService bdpHostSupportService = (BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class);
        String appId = ((BdpAppContext) aLambdaS536S0200000_11.l0).getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        bdpHostSupportService.logLiveCastDialogAction(appId, "start_cast_btn_click", ((CheckItemView) aLambdaS536S0200000_11.l1).isChecked(), ((BdpAppContext) aLambdaS536S0200000_11.l0).getAppInfo().getAppName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpHostSupportService bdpHostSupportService = (BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class);
        String appId = ((BdpAppContext) aLambdaS536S0200000_11.l0).getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        bdpHostSupportService.logLiveCastDialogAction(appId, "cancel_cast_btn_click", ((CheckItemView) aLambdaS536S0200000_11.l1).isChecked(), ((BdpAppContext) aLambdaS536S0200000_11.l0).getAppInfo().getAppName());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        PerfMonitor perfMonitor = (PerfMonitor) aLambdaS536S0200000_11.l1;
        CopyOnWriteArrayList<PerfMonitorListener> copyOnWriteArrayList = perfMonitor.mListeners;
        if (copyOnWriteArrayList != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS536S0200000_11.l0;
            Iterator<PerfMonitorListener> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                PerfMonitorListener next = it.next();
                PerformanceEntity performanceEntity = perfMonitor.mPerformanceEntity;
                if (performanceEntity != null) {
                    next.onPerformanceMonitor(performanceEntity, (String) objectRef.element);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((CustomContentDialog) aLambdaS536S0200000_11.l1).isDataLoading = false;
        BdpLogger.d("CustomContentDialog", "onContentDataChange");
        CustomContentDialog customContentDialog = (CustomContentDialog) aLambdaS536S0200000_11.l1;
        View contentRootView = customContentDialog.getContentRootView();
        Intrinsics.checkNotNullExpressionValue(contentRootView, "contentRootView");
        customContentDialog.updateBottomView(contentRootView, ((CustomDialogBeforeUnloadConfig) aLambdaS536S0200000_11.l0).getHasMore());
        ((CustomContentDialog) aLambdaS536S0200000_11.l1).updateContentData((CustomDialogBeforeUnloadConfig) aLambdaS536S0200000_11.l0);
        ((CustomContentDialog) aLambdaS536S0200000_11.l1).stopLoadingAnimation();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        JSONArray jSONArrayOptJSONArray = ((AuthorizeConfig.SubPagePermissionConfig) aLambdaS536S0200000_11.l0).subPageConfigJson.optJSONArray("sub_permission");
        if (jSONArrayOptJSONArray != null) {
            AuthorizeConfig authorizeConfig = (AuthorizeConfig) aLambdaS536S0200000_11.l1;
            ArrayList arrayList = new ArrayList();
            jSONArrayOptJSONArray.length();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(authorizeConfig.new SubPermissionConfig(jSONArrayOptJSONArray.optJSONObject(i)));
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList);
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        List<AppPermissionResult.ResultEntity> list = ((AppPermissionResult) aLambdaS536S0200000_11.l0).authResult;
        MiniAppAuthManager miniAppAuthManager = (MiniAppAuthManager) aLambdaS536S0200000_11.l1;
        for (AppPermissionResult.ResultEntity resultEntity : list) {
            if (resultEntity.isGranted() && MiniAppPermissions.getInnerRecordAccessPermissions().contains(resultEntity.permission)) {
                miniAppAuthManager.getMStorage().saveAccessRecord(resultEntity.permission.getPermissionId());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showToast((Application) aLambdaS536S0200000_11.l0, ((MicroApkSettingActivity) aLambdaS536S0200000_11.l1).getString(R.string.__res_0x7f115af1), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((MiniAppViewService) ((BdpMenuDialogV2) aLambdaS536S0200000_11.l1).getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().navigateToMenuItemView(new MicroAppSubjectInfoView(((BdpMenuDialogV2) aLambdaS536S0200000_11.l1).getAppContext(), (AboutInfo) aLambdaS536S0200000_11.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((AbsPkgSource) ((AppLaunchScheduler) aLambdaS536S0200000_11.l1).LIZ.getService(AbsPkgSource.class)).loadMiniAppFileDao().map(new ALambdaS587S0200000_11((AppLaunchScheduler) aLambdaS536S0200000_11.l1, (AsyncUpdateMetaCallback) aLambdaS536S0200000_11.l0, 21)).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        NativeComponentService nativeComponentService = (NativeComponentService) ((InsertLynxViewHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
        String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("embedId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(Appbran…t.Component.KEY_EMBED_ID)");
        nativeComponentService.createComponentAsync(strOptString, ((InsertLynxViewHandler) aLambdaS536S0200000_11.l1).mRender.getWebViewId(), NativeComponentService.NativeComponent.LYNX_VIEW, ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0), (InsertLynxViewHandler) aLambdaS536S0200000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        NativeComponentService nativeComponentService = (NativeComponentService) ((RemoveLynxViewHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
        String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("embedId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(App…t.Component.KEY_EMBED_ID)");
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponentV1 = nativeComponentService.destroyComponentV1(strOptString);
        RemoveLynxViewHandler removeLynxViewHandler = (RemoveLynxViewHandler) aLambdaS536S0200000_11.l1;
        if (extendOperateResultDestroyComponentV1.isSuccess()) {
            removeLynxViewHandler.callbackOk();
        } else {
            removeLynxViewHandler.invokeHandler(removeLynxViewHandler.buildInternalError(extendOperateResultDestroyComponentV1.getErrMsg()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((AppConfig) aLambdaS536S0200000_11.l0).LJI();
        String str = ((MiniAppFileDao) aLambdaS536S0200000_11.l1).metaInfo.appId;
        ArrayList<String> arrayList = ((AppConfig) aLambdaS536S0200000_11.l0).getAllWhiteDomains().get("request");
        if (arrayList != null) {
            BdpDnsManager.INSTANCE.preResolve(str, arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((AppConfig) aLambdaS536S0200000_11.l0).LJI();
        String str = ((MiniAppFileDao) aLambdaS536S0200000_11.l1).metaInfo.appId;
        ArrayList<String> arrayList = ((AppConfig) aLambdaS536S0200000_11.l0).getAllWhiteDomains().get("request");
        if (arrayList != null) {
            BdpDnsManager.INSTANCE.preResolve(str, arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        LifecycleRegistry lifecycleRegistry;
        if (((BdpAppContext) aLambdaS536S0200000_11.l1).getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            Lifecycle lifecycle = ((BdpAppContext) aLambdaS536S0200000_11.l1).getLifecycle();
            if ((lifecycle instanceof LifecycleRegistry) && (lifecycleRegistry = (LifecycleRegistry) lifecycle) != null) {
                lifecycleRegistry.handleLifecycleEvent((Lifecycle.Event) aLambdaS536S0200000_11.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS536S0200000_11 aLambdaS536S0200000_11) throws Resources.NotFoundException {
        float dimension;
        if (!((BdpTitleBar) aLambdaS536S0200000_11.l1).d) {
            dimension = ((Context) aLambdaS536S0200000_11.l0).getResources().getDimension(R.dimen.__res_0x7f07077d);
        } else {
            dimension = ((Context) aLambdaS536S0200000_11.l0).getResources().getDimension(R.dimen.__res_0x7f07077e);
        }
        return Float.valueOf(dimension);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS536S0200000_11 aLambdaS536S0200000_11) throws Resources.NotFoundException {
        float dimension;
        if (!((BdpTitleBar) aLambdaS536S0200000_11.l1).d) {
            dimension = ((Context) aLambdaS536S0200000_11.l0).getResources().getDimension(R.dimen.__res_0x7f070780);
        } else {
            dimension = ((Context) aLambdaS536S0200000_11.l0).getResources().getDimension(R.dimen.__res_0x7f070781);
        }
        return Float.valueOf(dimension);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS536S0200000_11 aLambdaS536S0200000_11) throws Resources.NotFoundException {
        float dimension;
        if (!((BdpTitleBar) aLambdaS536S0200000_11.l1).d) {
            dimension = ((Context) aLambdaS536S0200000_11.l0).getResources().getDimension(R.dimen.__res_0x7f07078f);
        } else {
            dimension = ((Context) aLambdaS536S0200000_11.l0).getResources().getDimension(R.dimen.__res_0x7f070790);
        }
        return Float.valueOf(dimension);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS536S0200000_11 aLambdaS536S0200000_11) throws Resources.NotFoundException {
        float dimension;
        if (!((BdpTitleBar) aLambdaS536S0200000_11.l1).d) {
            dimension = ((Context) aLambdaS536S0200000_11.l0).getResources().getDimension(R.dimen.__res_0x7f0707c5);
        } else {
            dimension = ((Context) aLambdaS536S0200000_11.l0).getResources().getDimension(R.dimen.__res_0x7f0707c6);
        }
        return Integer.valueOf((int) dimension);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((MiniAppFileDao) aLambdaS536S0200000_11.l0).updateLastStartupTime(System.currentTimeMillis());
        if (Intrinsics.areEqual(((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo.source, MetaSource.Net.INSTANCE)) {
            ((ScGamePkgSourceImpl) aLambdaS536S0200000_11.l1).reportMetaTimeline(((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (((InteractViewServiceImpl) aLambdaS536S0200000_11.l1).hasSubView()) {
            InteractGameView interactGameView = new InteractGameView((InteractGameContext) aLambdaS536S0200000_11.l0, false);
            final InteractViewServiceImpl interactViewServiceImpl = (InteractViewServiceImpl) aLambdaS536S0200000_11.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interactGameView, new ViewGroup.LayoutParams(-1, -1));
            interactGameView.setFirstPaintListener(new InterfaceC484320IsF() { // from class: X.0ItK
                @Override // X.InterfaceC484320IsF
                public final void onFirstPaint() {
                    interactViewServiceImpl.dispatchFlowViewFirstPaint();
                }
            });
            return interactGameView;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        BdpAnimationView bdpAnimationViewCreateBdpAnimationView = ((BdpAnimationService) BdpManager.getInst().getService(BdpAnimationService.class)).createBdpAnimationView(((GLiveUIBar) aLambdaS536S0200000_11.l1).mContext, (BdpAnimationConfig) aLambdaS536S0200000_11.l0);
        bdpAnimationViewCreateBdpAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ((GLiveUIBar) aLambdaS536S0200000_11.l1).mLivingIcon.addView(bdpAnimationViewCreateBdpAnimationView, new FrameLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(bdpAnimationViewCreateBdpAnimationView, ((GLiveUIBar) aLambdaS536S0200000_11.l1).mContainer);
        bdpAnimationViewCreateBdpAnimationView.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((Serializer) aLambdaS536S0200000_11.l1).invoke(1, (String) ((Map.Entry) aLambdaS536S0200000_11.l0).getKey());
        Serializer serializer = (Serializer) aLambdaS536S0200000_11.l1;
        serializer.invoke(2, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, (Serializable) ((Map.Entry) aLambdaS536S0200000_11.l0).getValue(), 70));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((Serializer) aLambdaS536S0200000_11.l1).invoke(1, (String) ((Map.Entry) aLambdaS536S0200000_11.l0).getKey());
        Serializer serializer = (Serializer) aLambdaS536S0200000_11.l1;
        double dDoubleValue = ((Number) ((Map.Entry) aLambdaS536S0200000_11.l0).getValue()).doubleValue();
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 17);
        serializer.getBuffer().putDouble(dDoubleValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((Serializer) aLambdaS536S0200000_11.l1).invoke(1, (String) ((Map.Entry) aLambdaS536S0200000_11.l0).getKey());
        ((Serializer) aLambdaS536S0200000_11.l1).invoke(2, (String) ((Map.Entry) aLambdaS536S0200000_11.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((Serializer) aLambdaS536S0200000_11.l1).invoke(1, (String) ((Map.Entry) aLambdaS536S0200000_11.l0).getKey());
        ((Serializer) aLambdaS536S0200000_11.l1).invoke(2, (String) ((Map.Entry) aLambdaS536S0200000_11.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((Serializer) aLambdaS536S0200000_11.l1).invoke(1, (String) ((Map.Entry) aLambdaS536S0200000_11.l0).getKey());
        ((Serializer) aLambdaS536S0200000_11.l1).invoke(2, (String) ((Map.Entry) aLambdaS536S0200000_11.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (((AudioServiceImpl) aLambdaS536S0200000_11.l1).getAppContext().getAppInfo().isSCGame()) {
            return ((IUnityGameManagerService) ((BdpAppContext) aLambdaS536S0200000_11.l0).getService(IUnityGameManagerService.class)).createUnityEngineProxyHelper();
        }
        return (InterfaceC484260Is9) ((AudioServiceImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(FeedMiniGameEngineService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (!((MiniGameRemoteDebugManager) aLambdaS536S0200000_11.l1).getMIsRemoteDebug()) {
            ((InterfaceC474070Ibi) aLambdaS536S0200000_11.l0).LIZ(false);
        } else {
            InterfaceC474070Ibi interfaceC474070Ibi = (InterfaceC474070Ibi) aLambdaS536S0200000_11.l0;
            ((MiniGameRemoteDebugManager) aLambdaS536S0200000_11.l1).getDebugUrl();
            interfaceC474070Ibi.LIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        IBatManManger iBatManManger = (IBatManManger) aLambdaS536S0200000_11.l0;
        C0J5K c0j5k = ((MiniGameCloudAbilityV2) aLambdaS536S0200000_11.l1).LIZLLL;
        if (c0j5k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            c0j5k = null;
        }
        iBatManManger.LJIIL(c0j5k);
        ((IBatManManger) aLambdaS536S0200000_11.l0).LIZ();
        ((LoadStateManager) ((MiniGameCloudAbilityV2) aLambdaS536S0200000_11.l1).LIZ.getService(LoadStateManager.class)).resetRenderType();
        C481550Inm.LIZJ(((MiniGameCloudAbilityV2) aLambdaS536S0200000_11.l1).LIZ, GeckoXAdapter.INVALID_BUCKET_ID, "xplay init fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        IBatManManger iBatManManger = (IBatManManger) aLambdaS536S0200000_11.l0;
        C0J5K c0j5k = ((MiniGameCloudAbilityV2) aLambdaS536S0200000_11.l1).LIZLLL;
        if (c0j5k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            c0j5k = null;
        }
        iBatManManger.LJIIL(c0j5k);
        ((IBatManManger) aLambdaS536S0200000_11.l0).LIZ();
        ((LoadStateManager) ((MiniGameCloudAbilityV2) aLambdaS536S0200000_11.l1).LIZ.getService(LoadStateManager.class)).resetRenderType();
        C481550Inm.LIZJ(((MiniGameCloudAbilityV2) aLambdaS536S0200000_11.l1).LIZ, "-2", "xplay play fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (((FeedDirectPlayCardService) aLambdaS536S0200000_11.l1).getAppContext().e.isSCGame()) {
            return ((IUnityGameManagerService) ((C484670Iso) aLambdaS536S0200000_11.l0).getService(IUnityGameManagerService.class)).createUnityEngineProxyHelper();
        }
        return (InterfaceC484260Is9) ((FeedDirectPlayCardService) aLambdaS536S0200000_11.l1).getAppContext().getService(FeedMiniGameEngineService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        C492890JEm c492890JEmLIZ = C457000HpH.LIZ(((MiniGameView) aLambdaS536S0200000_11.l1).getAppContext());
        if (((MiniGameView) aLambdaS536S0200000_11.l1).n && c492890JEmLIZ != null) {
            MiniGameLaunchViewService miniGameLaunchViewService = (MiniGameLaunchViewService) aLambdaS536S0200000_11.l0;
            Context context = ((MiniGameView) aLambdaS536S0200000_11.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            miniGameLaunchViewService.showRightAgeImgTips(context, c492890JEmLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        View view;
        MiniGameView miniGameView = (MiniGameView) aLambdaS536S0200000_11.l1;
        if (miniGameView.f8304m && ((view = miniGameView.d) == null || view.getVisibility() != 0)) {
            View view2 = ((MiniGameView) aLambdaS536S0200000_11.l1).d;
            if (view2 != null) {
                view2.setBackground((BitmapDrawable) aLambdaS536S0200000_11.l0);
            }
            View view3 = ((MiniGameView) aLambdaS536S0200000_11.l1).d;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        Application applicationContext = ((BdpAppContext) aLambdaS536S0200000_11.l0).getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("正在投屏中");
        sb.append(((LiveCastStatus) aLambdaS536S0200000_11.l1).getValue());
        sb.append(" 请稍等");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, StringBuilderCache.release(sb), 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((MiniAppFileDao) aLambdaS536S0200000_11.l0).updateLastStartupTime(System.currentTimeMillis());
        if (Intrinsics.areEqual(((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo.source, MetaSource.Net.INSTANCE)) {
            ((InteractPkgSourceImpl) aLambdaS536S0200000_11.l1).reportMetaTimeline(((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ArrayList arrayListArrayListOf;
        String lastBindAppId = ((MiniGameLaunchInfo) aLambdaS536S0200000_11.l1).getLastBindAppId();
        if (lastBindAppId != null && (arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(lastBindAppId)) != null) {
            return arrayListArrayListOf;
        }
        return CollectionsKt__CollectionsKt.arrayListOf(((SchemaInfo) aLambdaS536S0200000_11.l0).getAppId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ArrayList arrayListArrayListOf;
        String lastBindAppId = ((MiniGameViewAppXLaunchInfo) aLambdaS536S0200000_11.l1).getLastBindAppId();
        if (lastBindAppId != null && (arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(lastBindAppId)) != null) {
            return arrayListArrayListOf;
        }
        return CollectionsKt__CollectionsKt.arrayListOf(((SchemaInfo) aLambdaS536S0200000_11.l0).getAppId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ArrayList arrayListArrayListOf;
        String lastBindAppId = ((MiniGameViewLaunchInfo) aLambdaS536S0200000_11.l1).getLastBindAppId();
        if (lastBindAppId != null && (arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(lastBindAppId)) != null) {
            return arrayListArrayListOf;
        }
        return CollectionsKt__CollectionsKt.arrayListOf(((SchemaInfo) aLambdaS536S0200000_11.l0).getAppId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        if (((TextView) aLambdaS536S0200000_11.l0).getVisibility() != 0) {
            ((TextView) aLambdaS536S0200000_11.l0).setVisibility(0);
            TextView textView = (TextView) aLambdaS536S0200000_11.l0;
            String str = ((BdpAwemeService.AwemeOfficialAccountInfo) aLambdaS536S0200000_11.l1).mName;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        String appId = ((SCAdFree) aLambdaS536S0200000_11.l1).getAppContext().e.getAppId();
        C0JNK c0jnk = new C0JNK();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://minigame.zijieapi.com/pop/api/v2/no_ad/user_check?mpid=");
        sb.append(appId);
        c0jnk.LIZ(StringBuilderCache.release(sb));
        c0jnk.LIZIZ = "GET";
        c0jnk.LJ = true;
        c0jnk.LJIIJ = 1000L;
        C484670Iso appContext = ((SCAdFree) aLambdaS536S0200000_11.l1).getAppContext();
        final C0JNM c0jnm = (C0JNM) aLambdaS536S0200000_11.l0;
        final SCAdFree sCAdFree = (SCAdFree) aLambdaS536S0200000_11.l1;
        C2228681C4p.LIZIZ(appContext, c0jnk, new C0JNH() { // from class: X.0JNL
            @Override // X.C0JNH
            public final void onResult(C0JNI requestResult) throws JSONException {
                int iOptInt;
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                JSONObject jSONObjectLIZ = requestResult.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestAdFree,result -->");
                sb2.append(jSONObjectLIZ);
                BdpLogger.d("SCAdFree", StringBuilderCache.release(sb2));
                JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("base_resp");
                if (jSONObjectOptJSONObject != null) {
                    iOptInt = jSONObjectOptJSONObject.optInt("status_code", -1);
                } else {
                    iOptInt = -1;
                }
                String strOptString = requestResult.LIZ.optString("state");
                Intrinsics.checkNotNullExpressionValue(strOptString, "build().optString(\"state\")");
                if (Intrinsics.areEqual(strOptString, "success") && iOptInt == 0) {
                    c0jnm.LIZ(true, jSONObjectLIZ.optBoolean("no_ad_enabled"));
                    sCAdFree.reportAdRequestResult(0);
                } else {
                    sCAdFree.reportAdRequestResult(-1);
                    c0jnm.LIZ(false, false);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        File fileLJIIIZ = C491500J9d.LJIIIZ((Activity) aLambdaS536S0200000_11.l0, C491500J9d.LIZIZ(C491500J9d.LJ((Activity) aLambdaS536S0200000_11.l0)));
        if (fileLJIIIZ != null) {
            ((Intent) aLambdaS536S0200000_11.l1).putExtra("snapshot_file_path", fileLJIIIZ.getAbsolutePath());
        }
        ((Intent) aLambdaS536S0200000_11.l1).putExtra("is_from_game", true);
        BdpPool.runOnMain(new ALambdaS536S0200000_11((Activity) aLambdaS536S0200000_11.l0, (Intent) aLambdaS536S0200000_11.l1, 105));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        File fileLJIIIZ = C491500J9d.LJIIIZ((Activity) aLambdaS536S0200000_11.l0, C491500J9d.LIZIZ(C491500J9d.LJI((Activity) aLambdaS536S0200000_11.l0)));
        if (fileLJIIIZ != null) {
            ((Intent) aLambdaS536S0200000_11.l1).putExtra("snapshot_file_path", fileLJIIIZ.getAbsolutePath());
        }
        ((Intent) aLambdaS536S0200000_11.l1).putExtra("is_from_game", true);
        BdpPool.runOnMain(new ALambdaS536S0200000_11((Activity) aLambdaS536S0200000_11.l0, (Intent) aLambdaS536S0200000_11.l1, 107));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        TextView textView;
        BatmanManagerDefaultImpl batmanManagerDefaultImpl = (BatmanManagerDefaultImpl) aLambdaS536S0200000_11.l1;
        BdpAppContext bdpAppContext = batmanManagerDefaultImpl.LJIIIZ;
        Intrinsics.checkNotNull(bdpAppContext);
        batmanManagerDefaultImpl.LJIJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(bdpAppContext.getCurrentActivity()), R.layout.__res_0x7f0d253a, (ViewGroup) aLambdaS536S0200000_11.l0, false);
        BatmanManagerDefaultImpl batmanManagerDefaultImpl2 = (BatmanManagerDefaultImpl) aLambdaS536S0200000_11.l1;
        View view = batmanManagerDefaultImpl2.LJIJJ;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._10s_res_0x7f0ab5f7);
        } else {
            textView = null;
        }
        batmanManagerDefaultImpl2.LJIJI = textView;
        ((ViewGroup) aLambdaS536S0200000_11.l0).addView(((BatmanManagerDefaultImpl) aLambdaS536S0200000_11.l1).LJIJJ, new ViewGroup.LayoutParams(-1, -1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS536S0200000_11 aLambdaS536S0200000_11) throws FileNotFoundException {
        ContentResolver contentResolver = ((com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity) aLambdaS536S0200000_11.l1).getContentResolver();
        Uri data = ((Intent) aLambdaS536S0200000_11.l0).getData();
        Intrinsics.checkNotNull(data);
        IOUtils.copy(new FileInputStream(((com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity) aLambdaS536S0200000_11.l1).filePath), contentResolver.openOutputStream(data));
        ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
        Context applicationContext = ((com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity) aLambdaS536S0200000_11.l1).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        String string = ((com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity) aLambdaS536S0200000_11.l1).getString(R.string.__res_0x7f115a3f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_od_save_succeed)");
        globalInstance.showToast(applicationContext, string, 1L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            TranslucentHelper translucentHelper = TranslucentHelper.INSTANCE;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(translucentHelper.getActivityMethodByReflect("convertFromTranslucent", new Class[0]), (Activity) aLambdaS536S0200000_11.l0, new Object[0]);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convertActivityFromTranslucent cost ");
            sb.append(translucentHelper.duration(jCurrentTimeMillis2, jCurrentTimeMillis));
            sb.append("ms");
            BdpLogger.i("TranslucentHelper", StringBuilderCache.release(sb));
            ((TranslucentHelper.TranslucentListener) aLambdaS536S0200000_11.l1).onConvertFromTranslucent(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.con.TranslucentHelper$onConvertFromTranslucent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("TranslucentHelper", "convertActivityFromTranslucent catch throwable", th);
            ((TranslucentHelper.TranslucentListener) aLambdaS536S0200000_11.l1).onConvertFromTranslucent(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        JsRuntimeErrorReporter.getInstance().report(((InnerServiceImpl) aLambdaS536S0200000_11.l1).getAppContext(), (InnerService.JsRuntimeError) aLambdaS536S0200000_11.l0);
        JsErrorEventSender.sendJSErrorEvent(((InnerServiceImpl) aLambdaS536S0200000_11.l1).getAppContext(), ((InnerService.JsRuntimeError) aLambdaS536S0200000_11.l0).getMessage(), ((InnerService.JsRuntimeError) aLambdaS536S0200000_11.l0).getErrorType(), ((InnerService.JsRuntimeError) aLambdaS536S0200000_11.l0).getSource(), 1, ((InnerServiceImpl) aLambdaS536S0200000_11.l1).buildExtraParam());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        final BdpTitleBar bdpTitleBar = (BdpTitleBar) aLambdaS536S0200000_11.l0;
        bdpTitleBar.setFeedbackHasContact(true);
        ObjectAnimator duration = ObjectAnimator.ofFloat(bdpTitleBar.H, "alpha", 1.0f, 0.0f).setDuration(120L);
        Intrinsics.checkNotNullExpressionValue(duration, "ofFloat(feedbackIcon, \"a… 1f, 0f).setDuration(120)");
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0J7O
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ImageView feedbackIcon = bdpTitleBar.getFeedbackIcon();
                BdpTitleBar bdpTitleBar2 = bdpTitleBar;
                int capsuleHeight = (int) bdpTitleBar2.getCapsuleHeight();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(capsuleHeight, capsuleHeight);
                feedbackIcon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                layoutParams.addRule(15);
                layoutParams.addRule(0, bdpTitleBar2.getCapsuleContainer().getId());
                layoutParams.setMarginEnd(bdpTitleBar2.getDp6());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(feedbackIcon, layoutParams);
                feedbackIcon.setContentDescription(ResUtils.getString(R.string.__res_0x7f110ce8));
                Drawable drawable = feedbackIcon.getContext().getDrawable(R.drawable.__res_0x7f084701);
                if (drawable != null) {
                    feedbackIcon.setImageDrawable(drawable);
                    bdpTitleBar2.getDrawableStyle().LIZIZ(drawable);
                }
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(bdpTitleBar.getFeedbackIcon(), "alpha", 0.0f, 1.0f).setDuration(210L);
                Intrinsics.checkNotNullExpressionValue(duration2, "ofFloat(feedbackIcon, \"a… 0f, 1f).setDuration(210)");
                final BdpTitleBar bdpTitleBar3 = bdpTitleBar;
                TimonTransmit.android_animation_Animator_addListener(duration2, new Animator.AnimatorListener() { // from class: X.0BMA
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                        bdpTitleBar3.getFeedbackIcon().setAlpha(1.0f);
                    }
                });
                duration2.start();
            }
        });
        duration.start();
        if (((AppbrandSinglePage) aLambdaS536S0200000_11.l1).getState() == 0 && ((BdpTitleBar) aLambdaS536S0200000_11.l0).getRightViewFeedbackVisibility()) {
            TrustEventHelper.INSTANCE.mpLifeCustomerServiceBtnShow(((AppbrandSinglePage) aLambdaS536S0200000_11.l1).getAppContext());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((Runnable) aLambdaS536S0200000_11.l0).run();
        ((com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager) ((MiniAppViewHelper) aLambdaS536S0200000_11.l1).getMAppContext().getService(com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager.class)).reportPreloadResult("success");
        MiniAppContext mAppContext = ((MiniAppViewHelper) aLambdaS536S0200000_11.l1).getMAppContext();
        long jStop = TimeMeter.stop(((MiniAppViewHelper) aLambdaS536S0200000_11.l1).mLoadStartTime);
        long time = ((MiniAppViewHelper) aLambdaS536S0200000_11.l1).mLaunchProfileTime.getTime();
        long jStop2 = TimeMeter.stop(((MiniAppViewHelper) aLambdaS536S0200000_11.l1).mEntranceClickTimeMeter);
        MiniAppViewHelper miniAppViewHelper = (MiniAppViewHelper) aLambdaS536S0200000_11.l1;
        InnerEventHelper.mpLoadResultSuccess(mAppContext, jStop, time, jStop2, miniAppViewHelper.mHasActivityStoped, miniAppViewHelper.mIsActivityRecreate);
        BdpPool.executeQuickly(new ALambdaS842S0100000_11((MiniAppViewHelper) aLambdaS536S0200000_11.l1, 611));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        long longExtra = ((Intent) aLambdaS536S0200000_11.l1).getLongExtra("cloud_timestamp", Long.MAX_VALUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive cloud update broadcast, timestamp=");
        sb.append(longExtra);
        BdpLogger.i("MiniAppBaseBundleManager", StringBuilderCache.release(sb));
        MiniAppCloudSync.INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = MiniAppCloudSync.LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            unisusCloudSyncServiceLIZLLL.updateCloudSyncCache(longExtra);
        }
        Iterator<C0IYQ> it = MiniAppBaseBundleManager.LJIIIZ.iterator();
        while (it.hasNext()) {
            C0IYQ next = it.next();
            MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
            Context context = (Context) aLambdaS536S0200000_11.l0;
            miniAppBaseBundleManager.getClass();
            next.onBaseBundleUpdated(MiniAppBaseBundleManager.LJ(context));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        boolean z;
        if (SettingsDAO.getInt(((BdpAppContext) aLambdaS536S0200000_11.l0).getApplicationContext(), 1, Settings.BDP_GAME_LIVE_CONFIG, Settings.BdpGameLiveConfig.DIALOG_QUEUE_SWITCH) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchOn?");
            sb.append(z);
            sb.append(",mSwitchOn?");
            sb.append(((com.tt.miniapp.popup.BdpPopupService) aLambdaS536S0200000_11.l1).mSwitchOn);
            BdpLogger.d("bdp.popup.service", StringBuilderCache.release(sb));
        }
        if (((com.tt.miniapp.popup.BdpPopupService) aLambdaS536S0200000_11.l1).mSwitchOn == null) {
            ((com.tt.miniapp.popup.BdpPopupService) aLambdaS536S0200000_11.l1).mSwitchOn = Boolean.valueOf(z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS536S0200000_11 aLambdaS536S0200000_11) throws JSONException {
        String it = JSONObjectProtectorUtils.getJSONObject((JSONObject) aLambdaS536S0200000_11.l0, "value").optString("x-tt-logid");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.length() > 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phase", "");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("logId", it);
            jSONObject.put("data", jSONObject2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(TuplesKt.to("type", "env"));
            arrayList.add(TuplesKt.to("name", MetaBox.TYPE));
            arrayList.add(TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
            LogOperator operator = ((RuntimeContextLogServiceImpl) aLambdaS536S0200000_11.l1).getOperator();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
            operator.saveCollectLogs(arrayList, "info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponentNew;
        NativeComponentService nativeComponentService = (NativeComponentService) ((RemoveFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.FOLLOW_AWEME_USER)) {
            String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"componentId\")");
            extendOperateResultDestroyComponentNew = nativeComponentService.destroyComponentV1(strOptString);
        } else {
            String strOptString2 = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"componentId\")");
            extendOperateResultDestroyComponentNew = nativeComponentService.destroyComponentNew(strOptString2, null);
        }
        if (extendOperateResultDestroyComponentNew.isSuccess()) {
            ((RemoveFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).callbackOk();
        } else {
            ((RemoveFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).callbackFail(extendOperateResultDestroyComponentNew.getErrMsg());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponentNew;
        NativeComponentService nativeComponentService = (NativeComponentService) ((RemoveLiveReservationHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.AWEME_LIVE_BOOK)) {
            String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"componentId\")");
            extendOperateResultDestroyComponentNew = nativeComponentService.destroyComponentV1(strOptString);
        } else {
            String strOptString2 = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"componentId\")");
            extendOperateResultDestroyComponentNew = nativeComponentService.destroyComponentNew(strOptString2, null);
        }
        if (extendOperateResultDestroyComponentNew.isSuccess()) {
            ((RemoveLiveReservationHandler) aLambdaS536S0200000_11.l1).callbackOk();
        } else {
            ((RemoveLiveReservationHandler) aLambdaS536S0200000_11.l1).callbackFail(extendOperateResultDestroyComponentNew.getErrMsg());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponentNew;
        NativeComponentService nativeComponentService = (NativeComponentService) ((RemoveInputHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.INPUT)) {
            String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("inputId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"inputId\")");
            extendOperateResultDestroyComponentNew = nativeComponentService.destroyComponentV1(strOptString);
        } else {
            String strOptString2 = ((JSONObject) aLambdaS536S0200000_11.l0).optString("inputId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"inputId\")");
            extendOperateResultDestroyComponentNew = nativeComponentService.destroyComponentNew(strOptString2, (RemoveInputHandler) aLambdaS536S0200000_11.l1);
        }
        RemoveInputHandler removeInputHandler = (RemoveInputHandler) aLambdaS536S0200000_11.l1;
        if (extendOperateResultDestroyComponentNew.isSuccess()) {
            removeInputHandler.callbackOk();
        } else {
            removeInputHandler.invokeHandler(removeInputHandler.buildInternalError(extendOperateResultDestroyComponentNew.getErrMsg()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS536S0200000_11.l1;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS536S0200000_11.l0;
        appLaunchScheduler.LIZ.getLog().i("AbsLaunchScheduler", "#executeLynxApp");
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.nonCancel();
        builder.onOWN();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.postOnTask(builder);
        chainCreate.trace("ensureAnniePageRouteParams");
        Chain chainJoin = chainCreate.join(new ALambdaS587S0200000_11(appLaunchScheduler, schemaInfo, 22)).join(new ALambdaS948S0100000_11(appLaunchScheduler, 78));
        chainJoin.trace("loadAnnieAppConfig");
        Chain chainJoin2 = chainJoin.join(AFLambdaS424S0000000_11.get$arr$(21)).join(new ALambdaS948S0100000_11(appLaunchScheduler, 79));
        final ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11(appLaunchScheduler, schemaInfo, 23);
        chainJoin2.catchJava(Throwable.class, new ICnCall() { // from class: X.0Ho0
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS587S0200000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ViewParent parent = ((View) aLambdaS536S0200000_11.l0).getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, (View) aLambdaS536S0200000_11.l0);
        }
        ((SplashAdViewExpand) aLambdaS536S0200000_11.l1).addView((View) aLambdaS536S0200000_11.l0, -1, -1);
        ((SplashAdViewExpand) aLambdaS536S0200000_11.l1).addView(((SplashAdViewExpand) aLambdaS536S0200000_11.l1).initTitleBar().getRootView());
        MiniAppView miniAppView = ((MiniAppViewService) ((SplashAdViewExpand) aLambdaS536S0200000_11.l1).getMAppContext().getService(MiniAppViewService.class)).getMiniAppView();
        SplashAdViewExpand splashAdViewExpand = (SplashAdViewExpand) aLambdaS536S0200000_11.l1;
        miniAppView.setSplashView(splashAdViewExpand, new ALambdaS842S0100000_11(splashAdViewExpand, 703), new ALambdaS895S0100000_11((SplashAdViewExpand) aLambdaS536S0200000_11.l1, 161));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS536S0200000_11.l1;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS536S0200000_11.l0;
        appLaunchScheduler.LIZ.getLog().i("AbsLaunchScheduler", "#executeAppServiceAndRoute");
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.nonCancel();
        builder.onOWN();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.postOnTask(builder);
        chainCreate.trace("ensurePageRouteParamsAndAppConfig");
        Chain chainJoin = chainCreate.join(new ALambdaS587S0200000_11(appLaunchScheduler, schemaInfo, 25)).join(new ALambdaS587S0200000_11(appLaunchScheduler, schemaInfo, 26));
        final ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11(appLaunchScheduler, schemaInfo, 27);
        chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0Ho1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS587S0200000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ((MiniAppMetaInfo) aLambdaS536S0200000_11.l1).preParse();
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS536S0200000_11.l1;
        miniAppMetaInfo.getPkgList();
        Intrinsics.checkNotNullExpressionValue(miniAppMetaInfo.LJJIL.getValue(), "<get-lcpImagePathMap>(...)");
        miniAppMetaInfo.LJJIZ.getValue();
        miniAppMetaInfo.LJI();
        MiniAppSources miniAppSources = MiniAppSources.INSTANCE;
        MiniAppMetaInfo miniAppMetaInfo2 = ((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo;
        miniAppSources.getClass();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(miniAppMetaInfo2.domains()).optJSONArray("request");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && 1 != 0) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String it = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    if (it.length() > 0) {
                        arrayList.add(it);
                    }
                }
                BdpDnsManager.INSTANCE.preResolve(miniAppMetaInfo2.appId, arrayList);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.min87", "res5met1domdn", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        List<String> innerDomains = CpRequestHelper.INSTANCE.getInnerDomains();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(innerDomains, 10));
        for (String str : innerDomains) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": ");
            sb.append(HostProcessBridge.getDomainCookie(str));
            arrayList.add(StringBuilderCache.release(sb));
        }
        BdpPool.postMain(new ALambdaS276S0300000_1((ImageView) aLambdaS536S0200000_11.l0, (ImageView) aLambdaS536S0200000_11.l1, (TextView) arrayList, (List<String>) 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        try {
            ((MainSettingsProvider) ((BdpABExposer) aLambdaS536S0200000_11.l1).LIZJ.getValue()).markExpose(((BdpABExposer) aLambdaS536S0200000_11.l1).LIZ, ((Long) aLambdaS536S0200000_11.l0).toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.exp14.BdpABExposer$markExposeIfNeed$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(((BdpABExposer) aLambdaS536S0200000_11.l1).LIZIZ, "markExposeIfNeed", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS536S0200000_11 aLambdaS536S0200000_11) throws Resources.NotFoundException {
        float dimension;
        ImageView imageView = new ImageView((Context) aLambdaS536S0200000_11.l0);
        BdpTitleBar bdpTitleBar = (BdpTitleBar) aLambdaS536S0200000_11.l1;
        Context context = (Context) aLambdaS536S0200000_11.l0;
        imageView.setId(R.id.awo);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.bytedance.bdp.appbase.titlebar.BdpTitleBar$backIcon$2.invoke()");
        if (!bdpTitleBar.d) {
            dimension = context.getResources().getDimension(R.dimen.__res_0x7f07077b);
        } else {
            dimension = context.getResources().getDimension(R.dimen.__res_0x7f07077c);
        }
        int i = (int) dimension;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.setMarginStart(bdpTitleBar.getDp8());
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setContentDescription(ResUtils.getString(R.string.__res_0x7f110ce5));
        return imageView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        RoundedImageView roundedImageView = new RoundedImageView((Context) aLambdaS536S0200000_11.l0);
        Context context = (Context) aLambdaS536S0200000_11.l0;
        BdpTitleBar bdpTitleBar = (BdpTitleBar) aLambdaS536S0200000_11.l1;
        roundedImageView.setId(R.id.bty);
        SceneContextHookUtil.setViewInvokePoint(roundedImageView, "com.bytedance.bdp.appbase.titlebar.BdpTitleBar$companyIcon$2.invoke()");
        int dimension = (int) ResUtils.getDimension(R.dimen.__res_0x7f070786);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension, dimension);
        layoutParams.setMarginStart(bdpTitleBar.getDp8());
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedImageView, layoutParams);
        roundedImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        roundedImageView.setContentDescription(context.getResources().getString(R.string.__res_0x7f110ce7));
        roundedImageView.setIsOval(true);
        roundedImageView.setIsInnerStrokes(true);
        roundedImageView.setBorderWidth(ResUtils.getDimension(R.dimen.__res_0x7f07077f));
        roundedImageView.setBorderColor(ResUtils.getColor(R.color.__res_0x7f06130a));
        return roundedImageView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        int i;
        BdpTitleBarHelper.INSTANCE.getClass();
        if (!((Boolean) BdpTitleBarHelper.LIZIZ.getValue()).booleanValue()) {
            return null;
        }
        ImageView imageView = new ImageView((Context) aLambdaS536S0200000_11.l0);
        BdpTitleBar bdpTitleBar = (BdpTitleBar) aLambdaS536S0200000_11.l1;
        Context context = (Context) aLambdaS536S0200000_11.l0;
        imageView.setId(R.id.bt9);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.bytedance.bdp.appbase.titlebar.BdpTitleBar$dragIcon$2.invoke()");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(bdpTitleBar.getDp8() * 4, bdpTitleBar.getDp4());
        bdpTitleBar.setGravity(49);
        layoutParams.topMargin = bdpTitleBar.getDp6();
        layoutParams.addRule(14);
        layoutParams.addRule(10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        if (bdpTitleBar.isLightBackground()) {
            i = R.drawable.__res_0x7f084702;
        } else {
            i = R.drawable.__res_0x7f084703;
        }
        imageView.setImageDrawable(context.getDrawable(i));
        imageView.setAlpha(0.0f);
        return imageView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        String str;
        String appId = ((BdpAppContext) aLambdaS536S0200000_11.l0).getAppInfo().getAppId();
        if (appId != null) {
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS536S0200000_11.l0;
            UnityGameMetaRequestHandler unityGameMetaRequestHandler = (UnityGameMetaRequestHandler) aLambdaS536S0200000_11.l1;
            String string = C481380InV.LIZ(bdpAppContext.getApplicationContext()).getString(appId, null);
            if (string != null && ((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode()) {
                JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(string);
                if (jSONObjectSafeToJsonObj.optInt("mode") == 0) {
                    str = "latest_version";
                } else {
                    str = "scan_version";
                }
                C481380InV.LIZIZ(bdpAppContext, str);
                unityGameMetaRequestHandler.showEasterEggModalDialog(bdpAppContext, jSONObjectSafeToJsonObj);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        UnityJsEngine unityJsEngine = (UnityJsEngine) aLambdaS536S0200000_11.l1;
        if (unityJsEngine.jsRuntime == null) {
            JsRuntime orThrow = ((JsRuntimeService) unityJsEngine.appContext.getService(JsRuntimeService.class)).loadJsRuntime().getOrThrow();
            Intrinsics.checkNotNull(orThrow, "null cannot be cast to non-null type com.minigame.merge.miniapp.jsbridge.TMGRuntime");
            unityJsEngine.jsRuntime = (TMGRuntime) orThrow;
        }
        ((UnityJsEngine) aLambdaS536S0200000_11.l1).loadingView.updateGameLoadProgress(WebGlGameLoadingState.BIND_JS_RUNTIME_SUCCESS.getProgress());
        UnityJsEngine unityJsEngine2 = (UnityJsEngine) aLambdaS536S0200000_11.l1;
        MiniAppFileDao miniAppFileDao = unityJsEngine2.fileDao;
        UnityJsModel unityJsModel = (UnityJsModel) aLambdaS536S0200000_11.l0;
        TMGRuntime tMGRuntime = unityJsEngine2.jsRuntime;
        Intrinsics.checkNotNull(tMGRuntime);
        return unityJsEngine2.rebindGameEngine(miniAppFileDao, unityJsModel, tMGRuntime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ImageView imageView = new ImageView((Context) aLambdaS536S0200000_11.l0);
        AbsBdpTitleBar absBdpTitleBar = (AbsBdpTitleBar) aLambdaS536S0200000_11.l1;
        Context context = (Context) aLambdaS536S0200000_11.l0;
        android_widget_ImageView_fork_by_sceneContext_setId$0(imageView, R.id.awt);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(absBdpTitleBar.getSingleButtonWidth(), absBdpTitleBar.getSingleButtonHeight());
        layoutParams.setMarginStart(DensityUtil.dip2px(context, 8.0f));
        layoutParams.setMarginEnd(DensityUtil.dip2px(context, 8.0f));
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        return imageView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS536S0200000_11 aLambdaS536S0200000_11) throws FileNotFoundException {
        ContentResolver contentResolver = ((AppbrandOpenDocumentActivity) aLambdaS536S0200000_11.l1).getContentResolver();
        Uri data = ((Intent) aLambdaS536S0200000_11.l0).getData();
        Intrinsics.checkNotNull(data);
        IOUtils.copy(new FileInputStream(((AppbrandOpenDocumentActivity) aLambdaS536S0200000_11.l1).f), contentResolver.openOutputStream(data));
        ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
        Context applicationContext = ((AppbrandOpenDocumentActivity) aLambdaS536S0200000_11.l1).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        String string = ((AppbrandOpenDocumentActivity) aLambdaS536S0200000_11.l1).getString(R.string.__res_0x7f115a3f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_od_save_succeed)");
        globalInstance.showToast(applicationContext, string, 1L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ViewGroup viewGroup;
        MiniGameView miniGameView = ((MiniGameViewService) ((UnityPluginLoadingService) aLambdaS536S0200000_11.l1).getAppContext().getService(MiniGameViewService.class)).getMiniGameView();
        C1783250wOe rootView = (C1783250wOe) aLambdaS536S0200000_11.l0;
        miniGameView.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (rootView.getParent() != null) {
            rootView.setVisibility(8);
            ViewParent parent = rootView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, rootView);
            }
        }
        ((UnityPluginLoadingService) aLambdaS536S0200000_11.l1).loadingView = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        boolean z;
        ((BdpAppContext) aLambdaS536S0200000_11.l0).getApplicationContext();
        if (C485420Iu1.LIZIZ(1, GameSettings.BDP_GAME_LIVE_CONFIG, GameSettings.BdpGameLiveConfig.DIALOG_QUEUE_SWITCH) != 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchOn?");
        sb.append(z);
        sb.append(",mSwitchOn?");
        sb.append(((BdpPopupService) aLambdaS536S0200000_11.l1).mSwitchOn);
        AppBrandLogger.d("bdp.popup.service", StringBuilderCache.release(sb));
        if (((BdpPopupService) aLambdaS536S0200000_11.l1).mSwitchOn == null) {
            ((BdpPopupService) aLambdaS536S0200000_11.l1).mSwitchOn = Boolean.valueOf(z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        int i;
        Application applicationContext = ((InteractPkgSourceImpl) aLambdaS536S0200000_11.l1).getAppContext().getApplicationContext();
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((InteractPkgSourceImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(MpTimeLineReporterService.class);
        int i2 = -1;
        if (ProcessUtils.isMainProcess(applicationContext.getApplicationContext())) {
            i = 0;
        } else if (ProcessUtils.isMiniAppProcess()) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = C0IXD.LIZ[((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).triggerType.getMainType().ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                i2 = 1;
            }
        } else {
            i2 = 0;
        }
        mpTimeLineReporterService.addPoint("request_meta_begin", ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStartTimeStamp(), ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStartCpuTime(), new ACallableS9S0102000_11((MiniAppMetaInfo) aLambdaS536S0200000_11.l0, i, i2, 0));
        mpTimeLineReporterService.addPoint("request_meta_end", ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStopTimeStamp(), ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStopCpuTime(), new ACallableS9S0001000_11(i, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result = \nresult.success = ");
        sb.append(((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getSuccess());
        sb.append("\nresult.error = ");
        sb.append(((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getError());
        sb.append("\nresult.outputData = ");
        sb.append(((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getOutputData());
        sb.append("\nresult.extraParams = ");
        sb.append(((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getExtraParams());
        sb.append("\nresult.packageInfo = ");
        sb.append(((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getPackageInfo());
        sb.append('\n');
        BdpLogger.i("BlankScreenUtil", StringBuilderCache.release(sb));
        ((C473930IbU) aLambdaS536S0200000_11.l0).onResult(((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getSuccess(), ((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getError(), ((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getOutputData(), ((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getExtraParams(), ((TaskResultIpcWrapper) aLambdaS536S0200000_11.l1).getPackageInfo());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        PkgReader pkgReader = (PkgReader) aLambdaS536S0200000_11.l0;
        if (pkgReader instanceof MiniAppPkgReader) {
            booleanRef.element = Intrinsics.areEqual(pkgReader.getSourceType(), PkgSourceType.Local.INSTANCE);
            PkgReader pkgReader2 = (PkgReader) aLambdaS536S0200000_11.l0;
            MiniAppPkgInfo miniAppPkgInfo = ((MiniAppPkgReader) pkgReader2).pkgInfo;
            MiniAppFileDao miniAppFileDao = ((MiniAppPkgReader) pkgReader2).fileDao;
            String urlIfNetSource = pkgReader2.getUrlIfNetSource();
            T t2 = str;
            if (urlIfNetSource != null) {
                t2 = urlIfNetSource;
            }
            objectRef.element = t2;
            MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((InteractPkgSourceImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(MpTimeLineReporterService.class);
            String str2 = miniAppPkgInfo.root;
            if (Intrinsics.areEqual(((PkgReader) aLambdaS536S0200000_11.l0).getSourceType(), PkgSourceType.Net.INSTANCE)) {
                mpTimeLineReporterService.addPoint("request_ttpkg_begin", ((PkgReader) aLambdaS536S0200000_11.l0).getStartTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getStartCpuTime(), new ACallableS12S1300000_11(objectRef, str2, booleanRef, miniAppFileDao, 1));
                mpTimeLineReporterService.addPoint("request_ttpkg_end", ((PkgReader) aLambdaS536S0200000_11.l0).getEndTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getEndCpuTime(), new ACallableS3S1000000_11(str2, 0));
            }
            mpTimeLineReporterService.addPoint("parse_ttpkg_header_begin", ((PkgReader) aLambdaS536S0200000_11.l0).getStartTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getStartCpuTime(), new ACallableS49S0300000_11(miniAppPkgInfo, booleanRef, miniAppFileDao, 0));
            mpTimeLineReporterService.addPoint("parse_ttpkg_header_end", ((PkgReader) aLambdaS536S0200000_11.l0).getHeaderTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getHeaderCpuTime(), new ACallableS3S1000000_11(str2, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        UnisusBaseBundleModel baseBundleModel;
        C0IYG c0iygLIZ;
        InterfaceC490160J3z interfaceC490160J3z;
        ((AnnieContainerContextService) aLambdaS536S0200000_11.l1).hasBackgroundRuntime = true;
        if (((AnnieContainerContextService) aLambdaS536S0200000_11.l1).getUseMergeRuntime()) {
            JsThreadCallback jsThreadCallback = (JsRuntime) ((JsRuntimeService) ((BdpAppContext) aLambdaS536S0200000_11.l0).getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
            if ((jsThreadCallback instanceof InterfaceC490160J3z) && (interfaceC490160J3z = (InterfaceC490160J3z) jsThreadCallback) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get runtime From JsRuntimeService: ");
                sb.append(interfaceC490160J3z);
                BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb));
                return interfaceC490160J3z;
            }
        }
        BaseBundleModel baseBundle = ((JsRuntimeService) ((BdpAppContext) aLambdaS536S0200000_11.l0).getService(JsRuntimeService.class)).getBaseBundle();
        Application application = C0IYJ.LIZ;
        if (baseBundle != null) {
            baseBundleModel = baseBundle.getBaseBundleModel();
        } else {
            baseBundleModel = null;
        }
        BdpLogger.i("LynxJsRuntimeCache", "getLynxJsRuntime");
        synchronized (C0IYJ.LIZJ) {
            c0iygLIZ = C0IYJ.LIZIZ;
            if (c0iygLIZ != null) {
                if (baseBundleModel != null && baseBundleModel.getVersionInfo().getUpdateVersionInt() != c0iygLIZ.LIZJ) {
                    C0IYJ.LIZIZ = null;
                    c0iygLIZ.destroy();
                    c0iygLIZ = C0IYJ.LIZ("get_specific_basebundle", baseBundleModel);
                } else {
                    C0IYJ.LIZIZ = null;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getLynxJsRuntime from ");
                    sb2.append(c0iygLIZ.LJ);
                    BdpLogger.i("LynxJsRuntimeCache", StringBuilderCache.release(sb2));
                }
            } else {
                c0iygLIZ = C0IYJ.LIZ(LiveAudienceAvatarConfig.DEFAULT, null);
            }
        }
        AnnieContainerContextService annieContainerContextService = (AnnieContainerContextService) aLambdaS536S0200000_11.l1;
        annieContainerContextService.setJsRuntimeFrom(c0iygLIZ.LJ);
        annieContainerContextService.setJsRuntimeCreateTime(c0iygLIZ.LJFF);
        return c0iygLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        LynxContext lynxContext;
        if (Intrinsics.areEqual(((JSONObject) aLambdaS536S0200000_11.l0).optString("type"), "sendMessage")) {
            JSONObject jSONObjectOptJSONObject = ((JSONObject) aLambdaS536S0200000_11.l0).optJSONObject("params");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            C0JPQ c0jpq = ((LynxViewComponent) aLambdaS536S0200000_11.l1).a;
            if (c0jpq != null && (lynxContext = c0jpq.getLynxContext()) != null) {
                try {
                    JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                    javaOnlyArray.pushString("onLynxViewMessage");
                    JavaOnlyMap javaOnlyMapLIZIZ = C1516520pSR.LIZIZ(jSONObjectOptJSONObject);
                    JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                    javaOnlyArray2.pushMap(javaOnlyMapLIZIZ);
                    javaOnlyArray.pushArray(javaOnlyArray2);
                    JSModule jSModule = lynxContext.getJSModule("BDLynxAPIModule");
                    if (jSModule != null) {
                        jSModule.fire("emit", javaOnlyArray);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#sendMsgToLynxTmaCoreSync finish ");
                    sb.append("onLynxViewMessage");
                    BdpLogger.i("LynxModuleUtils", StringBuilderCache.release(sb));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ann1.lyn38.lyn39", "senmstlytmcorsy", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sendMsgToLynxTmaCoreSync event=");
                    sb2.append("onLynxViewMessage");
                    sb2.append(' ');
                    sb2.append(th);
                    BdpLogger.e("LynxModuleUtils", StringBuilderCache.release(sb2));
                }
            } else {
                BdpLogger.e("LynxViewComponent", "lynxContext is null");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showMicroApkGroup microApkList=");
        sb.append((List) aLambdaS536S0200000_11.l0);
        BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
        PermissionViewHelper viewHelper = ((PermissionSettingActivity) aLambdaS536S0200000_11.l1).getViewHelper();
        LinearLayout linearLayout = ((PermissionSettingActivity) aLambdaS536S0200000_11.l1).permissionRoot;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
            linearLayout = null;
        }
        PermissionSettingActivity permissionSettingActivity = (PermissionSettingActivity) aLambdaS536S0200000_11.l1;
        LinearLayout linearLayoutCreateGroupView = viewHelper.createGroupView(linearLayout, permissionSettingActivity.getString(R.string.__res_0x7f115956, permissionSettingActivity.getIntent().getStringExtra("extra_brand_name")));
        List list = (List) aLambdaS536S0200000_11.l0;
        PermissionSettingActivity permissionSettingActivity2 = (PermissionSettingActivity) aLambdaS536S0200000_11.l1;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PermissionSettingActivity.Companion.PermissionData permissionData = (PermissionSettingActivity.Companion.PermissionData) obj;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bindAccountList scope=");
            sb2.append(permissionData.getPermissionScope());
            sb2.append(" index=");
            sb2.append(i);
            BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb2));
            View viewCreatePermissionView = permissionSettingActivity2.createPermissionView(linearLayoutCreateGroupView, permissionData);
            if (viewCreatePermissionView != null) {
                permissionSettingActivity2.mHasMicroApkConfig = true;
                permissionSettingActivity2.addPermissionViewWithPriority(linearLayoutCreateGroupView, viewCreatePermissionView, i);
            }
            i = i2;
        }
        PermissionSettingActivity permissionSettingActivity3 = (PermissionSettingActivity) aLambdaS536S0200000_11.l1;
        if (permissionSettingActivity3.mHasMicroApkConfig) {
            LinearLayout linearLayout3 = permissionSettingActivity3.permissionRoot;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.addView(linearLayoutCreateGroupView);
        }
        ((PermissionSettingActivity) aLambdaS536S0200000_11.l1).updatePermissionView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponentNew;
        NativeComponentService nativeComponentService = (NativeComponentService) ((InsertFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
        NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.FOLLOW_AWEME_USER;
        nativeComponentService.setComponentExperiment(nativeComponent, (JSONObject) aLambdaS536S0200000_11.l0);
        if (nativeComponentService.isComponentExperiment(nativeComponent)) {
            NativeComponentService nativeComponentService2 = (NativeComponentService) ((InsertFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
            String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"componentId\")");
            extendDataFetchResultCreateComponentNew = nativeComponentService2.createComponentV1(strOptString, ((InsertFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).mRender.getWebViewId(), nativeComponent, NativeComponentService.RenderType.COVER, ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0));
        } else {
            extendDataFetchResultCreateComponentNew = ((NativeComponentService) ((InsertFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class)).createComponentNew(((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId"), ((InsertFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).mRender.getWebViewId(), "followAwemeUser", ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0), null);
        }
        if (extendDataFetchResultCreateComponentNew.isSuccess()) {
            ((InsertFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).callbackOk();
        } else {
            ((InsertFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).callbackFail(extendDataFetchResultCreateComponentNew.getErrMsg());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultUpdateComponentNew;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params: ");
        sb.append((JSONObject) aLambdaS536S0200000_11.l0);
        BdpLogger.i("UpdateFollowAwemeUserHandler", StringBuilderCache.release(sb));
        if (((NativeComponentService) ((UpdateFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class)).isComponentExperiment(NativeComponentService.NativeComponent.FOLLOW_AWEME_USER)) {
            NativeComponentService nativeComponentService = (NativeComponentService) ((UpdateFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
            String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"componentId\")");
            extendOperateResultUpdateComponentNew = nativeComponentService.updateComponentV1(strOptString, ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0));
        } else {
            NativeComponentService nativeComponentService2 = (NativeComponentService) ((UpdateFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
            String strOptString2 = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"componentId\")");
            extendOperateResultUpdateComponentNew = nativeComponentService2.updateComponentNew(strOptString2, ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0), null);
        }
        if (extendOperateResultUpdateComponentNew.isSuccess()) {
            ((UpdateFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).callbackOk();
        } else {
            ((UpdateFollowAwemeUserHandler) aLambdaS536S0200000_11.l1).callbackFail(extendOperateResultUpdateComponentNew.getErrMsg());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponentNew;
        if (TextUtils.isEmpty(((JSONObject) aLambdaS536S0200000_11.l0).optString("bookingId"))) {
            ((InsertLiveReservationHandler) aLambdaS536S0200000_11.l1).callbackFail("params bookingId is required", 99, "D");
        } else {
            NativeComponentService nativeComponentService = (NativeComponentService) ((InsertLiveReservationHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
            NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.AWEME_LIVE_BOOK;
            nativeComponentService.setComponentExperiment(nativeComponent, (JSONObject) aLambdaS536S0200000_11.l0);
            if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
                Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"componentId\")");
                extendDataFetchResultCreateComponentNew = nativeComponentService.createComponentV1(strOptString, ((InsertLiveReservationHandler) aLambdaS536S0200000_11.l1).mRender.getWebViewId(), nativeComponent, NativeComponentService.RenderType.COVER, ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0));
            } else {
                extendDataFetchResultCreateComponentNew = nativeComponentService.createComponentNew(((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId"), ((InsertLiveReservationHandler) aLambdaS536S0200000_11.l1).mRender.getWebViewId(), "aweme-live-book", ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0), null);
            }
            if (extendDataFetchResultCreateComponentNew.isSuccess()) {
                ((InsertLiveReservationHandler) aLambdaS536S0200000_11.l1).callbackOk();
            } else {
                ((InsertLiveReservationHandler) aLambdaS536S0200000_11.l1).callbackFail(extendDataFetchResultCreateComponentNew.getErrMsg());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultUpdateComponentNew;
        if (((NativeComponentService) ((UpdateLiveReservationHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class)).isComponentExperiment(NativeComponentService.NativeComponent.AWEME_LIVE_BOOK)) {
            NativeComponentService nativeComponentService = (NativeComponentService) ((UpdateLiveReservationHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
            String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"componentId\")");
            extendOperateResultUpdateComponentNew = nativeComponentService.updateComponentV1(strOptString, ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0));
        } else {
            NativeComponentService nativeComponentService2 = (NativeComponentService) ((UpdateLiveReservationHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
            String strOptString2 = ((JSONObject) aLambdaS536S0200000_11.l0).optString("componentId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"componentId\")");
            extendOperateResultUpdateComponentNew = nativeComponentService2.updateComponentNew(strOptString2, ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0), null);
        }
        if (extendOperateResultUpdateComponentNew.isSuccess()) {
            ((UpdateLiveReservationHandler) aLambdaS536S0200000_11.l1).callbackOk();
        } else {
            ((UpdateLiveReservationHandler) aLambdaS536S0200000_11.l1).callbackFail(extendOperateResultUpdateComponentNew.getErrMsg());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponentNew;
        NativeComponentService nativeComponentService = (NativeComponentService) ((InsertInputHandler) aLambdaS536S0200000_11.l1).getAppContext().getService(NativeComponentService.class);
        NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.INPUT;
        nativeComponentService.setComponentExperiment(nativeComponent, (JSONObject) aLambdaS536S0200000_11.l0);
        if (nativeComponentService.isComponentExperiment(nativeComponent)) {
            String strOptString = ((JSONObject) aLambdaS536S0200000_11.l0).optString("inputId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(\"inputId\")");
            extendDataFetchResultCreateComponentNew = nativeComponentService.createComponentV1(strOptString, ((InsertInputHandler) aLambdaS536S0200000_11.l1).mRender.getWebViewId(), nativeComponent, ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0));
        } else {
            extendDataFetchResultCreateComponentNew = nativeComponentService.createComponentNew(((JSONObject) aLambdaS536S0200000_11.l0).optString("inputId"), ((InsertInputHandler) aLambdaS536S0200000_11.l1).mRender.getWebViewId(), "input", ParamsProvider.Companion.from((JSONObject) aLambdaS536S0200000_11.l0), (InsertInputHandler) aLambdaS536S0200000_11.l1);
        }
        InsertInputHandler insertInputHandler = (InsertInputHandler) aLambdaS536S0200000_11.l1;
        if (extendDataFetchResultCreateComponentNew.isSuccess()) {
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            String apiName = insertInputHandler.getApiName();
            Intrinsics.checkNotNullExpressionValue(apiName, "apiName");
            insertInputHandler.invokeHandler(companion.createOk(apiName).build().toString());
        } else {
            String apiName2 = insertInputHandler.getApiName();
            String errMsg = extendDataFetchResultCreateComponentNew.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            insertInputHandler.invokeHandler(C0JQ4.buildInternalError(apiName2, errMsg));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        String startPagePath;
        String startPage;
        MiniAppMetaInfo miniAppMetaInfo = ((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo;
        SchemaInfo schemeInfo = ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            startPagePath = schemeInfo.getStartPagePath();
        } else {
            startPagePath = null;
        }
        WebImageCachePool.requestLcpImageWithMeta(miniAppMetaInfo, false, startPagePath);
        ((MiniAppFileDao) aLambdaS536S0200000_11.l0).updateLastStartupTime(System.currentTimeMillis());
        ((PageTimeline) ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(PageTimeline.class)).metaLoadEnd(((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo);
        if (!((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo.LJIIJJI()) {
            PageTimeline pageTimeline = (PageTimeline) ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(PageTimeline.class);
            MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS536S0200000_11.l0;
            SchemaInfo schemeInfo2 = ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo2 == null || (startPage = schemeInfo2.getStartPage()) == null) {
                startPage = "";
            }
            pageTimeline.codePkgLoadEvent(miniAppFileDao, startPage);
        }
        ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).reportAppConfigEvent();
        if (Intrinsics.areEqual(((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo.source, MetaSource.Net.INSTANCE)) {
            ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).reportMetaTimeline(((MiniAppFileDao) aLambdaS536S0200000_11.l0).metaInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        int i;
        Application applicationContext = ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).getAppContext().getApplicationContext();
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(MpTimeLineReporterService.class);
        int i2 = -1;
        if (ProcessUtils.isMainProcess(applicationContext.getApplicationContext())) {
            i = 0;
        } else if (ProcessUtils.isMiniAppProcess()) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = C0IXE.LIZ[((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).triggerType.getMainType().ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                i2 = 1;
            }
        } else {
            i2 = 0;
        }
        mpTimeLineReporterService.addPoint("request_meta_begin", ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStartTimeStamp(), ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStartCpuTime(), new ACallableS9S0102000_11((MiniAppMetaInfo) aLambdaS536S0200000_11.l0, i, i2, 1));
        mpTimeLineReporterService.addPoint("request_meta_end", ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStopTimeStamp(), ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStopCpuTime(), new ACallableS9S0001000_11(i, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        final int i;
        Application applicationContext = ((ScGamePkgSourceImpl) aLambdaS536S0200000_11.l1).getAppContext().getApplicationContext();
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((ScGamePkgSourceImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(MpTimeLineReporterService.class);
        final int i2 = -1;
        if (ProcessUtils.isMainProcess(applicationContext.getApplicationContext())) {
            i = 0;
        } else if (ProcessUtils.isMiniAppProcess()) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = ScGamePkgSourceImpl$reportMetaTimeline$1$WhenMappings.$EnumSwitchMapping$0[((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).triggerType.getMainType().ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                i2 = 1;
            }
        } else {
            i2 = 0;
        }
        long startTimeStamp = ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStartTimeStamp();
        long startCpuTime = ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStartCpuTime();
        final MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS536S0200000_11.l0;
        mpTimeLineReporterService.addPoint("request_meta_begin", startTimeStamp, startCpuTime, new Callable() { // from class: com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl$reportMetaTimeline$1$1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("pre_generate_ttcode", 0);
                extraBuilder.kv("url", miniAppMetaInfo.getRequestUrl());
                extraBuilder.kv("from_process", Integer.valueOf(i));
                extraBuilder.kv("request_type", Integer.valueOf(i2));
                return extraBuilder.build();
            }
        });
        mpTimeLineReporterService.addPoint("request_meta_end", ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStopTimeStamp(), ((MiniAppMetaInfo) aLambdaS536S0200000_11.l0).getStopCpuTime(), new Callable() { // from class: com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl$reportMetaTimeline$1$2
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("from_process", Integer.valueOf(i));
                return extraBuilder.build();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        PkgReader pkgReader = (PkgReader) aLambdaS536S0200000_11.l0;
        if (pkgReader instanceof MiniAppPkgReader) {
            booleanRef.element = Intrinsics.areEqual(pkgReader.getSourceType(), PkgSourceType.Local.INSTANCE);
            PkgReader pkgReader2 = (PkgReader) aLambdaS536S0200000_11.l0;
            final MiniAppPkgInfo miniAppPkgInfo = ((MiniAppPkgReader) pkgReader2).pkgInfo;
            final MiniAppFileDao miniAppFileDao = ((MiniAppPkgReader) pkgReader2).fileDao;
            String urlIfNetSource = pkgReader2.getUrlIfNetSource();
            T t2 = str;
            if (urlIfNetSource != null) {
                t2 = urlIfNetSource;
            }
            objectRef.element = t2;
            MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((ScGamePkgSourceImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(MpTimeLineReporterService.class);
            final String str2 = miniAppPkgInfo.root;
            if (Intrinsics.areEqual(((PkgReader) aLambdaS536S0200000_11.l0).getSourceType(), PkgSourceType.Net.INSTANCE)) {
                mpTimeLineReporterService.addPoint("request_ttpkg_begin", ((PkgReader) aLambdaS536S0200000_11.l0).getStartTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getStartCpuTime(), new Callable() { // from class: com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl$reportMiniAppPkgTimeline$1$1
                    @Override // java.util.concurrent.Callable
                    public final JSONObject call() {
                        int i;
                        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                        extraBuilder.kv("root", str2);
                        if (booleanRef.element) {
                            i = 2;
                        } else {
                            i = 0;
                        }
                        extraBuilder.kv("pkg_type", Integer.valueOf(i));
                        extraBuilder.kv("meta_type", Integer.valueOf(miniAppFileDao.metaInfo.fromType));
                        extraBuilder.kv("request_type", 0);
                        extraBuilder.kv("url", objectRef.element);
                        extraBuilder.kv("pkg_compress_type", 1);
                        return extraBuilder.build();
                    }
                });
                mpTimeLineReporterService.addPoint("request_ttpkg_end", ((PkgReader) aLambdaS536S0200000_11.l0).getEndTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getEndCpuTime(), new Callable() { // from class: com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl$reportMiniAppPkgTimeline$1$2
                    @Override // java.util.concurrent.Callable
                    public final JSONObject call() {
                        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                        extraBuilder.kv("name", str2);
                        return extraBuilder.build();
                    }
                });
            }
            mpTimeLineReporterService.addPoint("parse_ttpkg_header_begin", ((PkgReader) aLambdaS536S0200000_11.l0).getStartTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getStartCpuTime(), new Callable() { // from class: com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl$reportMiniAppPkgTimeline$1$3
                @Override // java.util.concurrent.Callable
                public final JSONObject call() {
                    int i;
                    MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                    extraBuilder.kv("root", miniAppPkgInfo.root);
                    if (booleanRef.element) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                    extraBuilder.kv("pkg_type", Integer.valueOf(i));
                    extraBuilder.kv("meta_type", Integer.valueOf(miniAppFileDao.metaInfo.fromType));
                    return extraBuilder.build();
                }
            });
            mpTimeLineReporterService.addPoint("parse_ttpkg_header_end", ((PkgReader) aLambdaS536S0200000_11.l0).getHeaderTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getHeaderCpuTime(), new Callable() { // from class: com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl$reportMiniAppPkgTimeline$1$4
                @Override // java.util.concurrent.Callable
                public final JSONObject call() {
                    MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                    extraBuilder.kv("name", str2);
                    return extraBuilder.build();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("sc_system_font");
        if (jSONObjectLIZLLL == null) {
            ((StarkWebGLFontMgr.LoadFontListener) aLambdaS536S0200000_11.l1).onFailed("get settings config `sc_system_font` is null");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fontJson-->");
            sb.append(jSONObjectLIZLLL);
            BdpLogger.i("StarkWebGLFontMgr", StringBuilderCache.release(sb));
            final String fontUrl = jSONObjectLIZLLL.optString("fontUrl", "");
            final String md5 = jSONObjectLIZLLL.optString("md5", "");
            final String fontName = jSONObjectLIZLLL.optString("fontName", "");
            if (!TextUtils.isEmpty(fontUrl) && !TextUtils.isEmpty(md5)) {
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Context) aLambdaS536S0200000_11.l0).getAbsolutePath(), "/StarkContainer/WebGL/fonts");
                if (!file.exists()) {
                    file.mkdir();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(md5);
                sb2.append('_');
                sb2.append(fontName);
                String strRelease = StringBuilderCache.release(sb2);
                final File file2 = new File(file.getAbsolutePath(), strRelease);
                if (file2.exists()) {
                    Intrinsics.checkNotNullExpressionValue(fontUrl, "fontUrl");
                    Intrinsics.checkNotNullExpressionValue(fontName, "fontName");
                    Intrinsics.checkNotNullExpressionValue(md5, "md5");
                    ((StarkWebGLFontMgr.LoadFontListener) aLambdaS536S0200000_11.l1).onSuccess(new StarkWebGLFontMgr.FontData(fontUrl, fontName, md5, file2), true);
                } else {
                    BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.unity_font);
                    Intrinsics.checkNotNullExpressionValue(fontUrl, "fontUrl");
                    builder.url(fontUrl);
                    builder.requestLibType(BdpRequestType.OK);
                    builder.targetFile(new File(file.getAbsolutePath(), strRelease));
                    builder.enableHttp2(false);
                    builder.httpDns(false);
                    builder.progressInterval(500L);
                    BdpDownloadRequest bdpDownloadRequestBuild = builder.build();
                    BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
                    Application application = BdpBaseApp.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
                    BdpNetworkManager bdpNetworkManagerWith = companion.with(application);
                    final StarkWebGLFontMgr.LoadFontListener loadFontListener = (StarkWebGLFontMgr.LoadFontListener) aLambdaS536S0200000_11.l1;
                    bdpNetworkManagerWith.executeDownload(bdpDownloadRequestBuild, new BdpDownloadCallback() { // from class: com.bytedance.minigame.webglgame.StarkWebGLFontMgr$loadFont$1$1
                        @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                        public void onStart(int i) {
                            BdpLogger.i("StarkWebGLFontMgr", "onDownloadStart");
                        }

                        @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                        public void onCancel(int i, BdpDownloadRequest request) {
                            Intrinsics.checkNotNullParameter(request, "request");
                            BdpLogger.d("StarkWebGLFontMgr", "onDownloadCanceled");
                            loadFontListener.onFailed("download onCancel");
                        }

                        @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                        public void onProgress(int i, long j, long j2) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onDownloadProgress-->");
                            sb3.append(j);
                            sb3.append("--");
                            sb3.append(j2);
                            BdpLogger.d("StarkWebGLFontMgr", StringBuilderCache.release(sb3));
                        }

                        @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                        public void onFinish(int i, BdpDownloadRequest request, BdpDownloadResponse response) {
                            String message;
                            Intrinsics.checkNotNullParameter(request, "request");
                            Intrinsics.checkNotNullParameter(response, "response");
                            if (response.isSuccessful()) {
                                BdpLogger.i("StarkWebGLFontMgr", "onDownloadSuccess");
                                String fontUrl2 = fontUrl;
                                Intrinsics.checkNotNullExpressionValue(fontUrl2, "fontUrl");
                                String fontName2 = fontName;
                                Intrinsics.checkNotNullExpressionValue(fontName2, "fontName");
                                String md52 = md5;
                                Intrinsics.checkNotNullExpressionValue(md52, "md5");
                                loadFontListener.onSuccess(new StarkWebGLFontMgr.FontData(fontUrl2, fontName2, md52, file2), false);
                                return;
                            }
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onDownloadFailed-->");
                            Throwable throwable = response.getThrowable();
                            String message2 = null;
                            if (throwable != null) {
                                message = throwable.getMessage();
                            } else {
                                message = null;
                            }
                            sb3.append(message);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.e("StarkWebGLFontMgr", objArr);
                            StarkWebGLFontMgr.LoadFontListener loadFontListener2 = loadFontListener;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("download Failed: ");
                            Throwable throwable2 = response.getThrowable();
                            if (throwable2 != null) {
                                message2 = throwable2.getMessage();
                            }
                            sb4.append(message2);
                            loadFontListener2.onFailed(StringBuilderCache.release(sb4));
                        }
                    });
                }
            } else {
                ((StarkWebGLFontMgr.LoadFontListener) aLambdaS536S0200000_11.l1).onFailed("fontUrl or MD5 is empty");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        ImageView imageView = ((MoreMenuV2Dialog) aLambdaS536S0200000_11.l1).landscapeCloseIv;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = ((MoreMenuV2Dialog) aLambdaS536S0200000_11.l1).gameNameTv;
        if (textView != null) {
            textView.setText(((BdpAwemeService.AwemeOfficialAccountInfo) aLambdaS536S0200000_11.l0).mName);
        }
        com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView roundedImageView = ((MoreMenuV2Dialog) aLambdaS536S0200000_11.l1).douyinIv;
        if (roundedImageView != null) {
            roundedImageView.setVisibility(0);
        }
        MoreMenuV2Dialog moreMenuV2Dialog = (MoreMenuV2Dialog) aLambdaS536S0200000_11.l1;
        com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView roundedImageView2 = moreMenuV2Dialog.gameHeadIv;
        if (roundedImageView2 != null) {
            BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo = (BdpAwemeService.AwemeOfficialAccountInfo) aLambdaS536S0200000_11.l0;
            moreMenuV2Dialog.setClickToOpenAwemeUserProfile(roundedImageView2, new ALambdaS895S0100000_11(moreMenuV2Dialog, 76));
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(awemeOfficialAccountInfo.mAvatar);
            bdpLoadImageOptions.into(roundedImageView2);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(moreMenuV2Dialog.getMAppContext().getCurrentActivity(), bdpLoadImageOptions);
        }
        MoreMenuV2Dialog moreMenuV2Dialog2 = (MoreMenuV2Dialog) aLambdaS536S0200000_11.l1;
        TextView textView2 = moreMenuV2Dialog2.gameNameTv;
        if (textView2 != null) {
            moreMenuV2Dialog2.setClickToOpenAwemeUserProfile(textView2, new ALambdaS895S0100000_11(moreMenuV2Dialog2, 77));
        }
        MoreMenuV2Dialog moreMenuV2Dialog3 = (MoreMenuV2Dialog) aLambdaS536S0200000_11.l1;
        TextView textView3 = moreMenuV2Dialog3.companyNameTv;
        if (textView3 != null) {
            moreMenuV2Dialog3.setClickToOpenAwemeUserProfile(textView3, new ALambdaS895S0100000_11(moreMenuV2Dialog3, 78));
        }
        MoreMenuV2Dialog moreMenuV2Dialog4 = (MoreMenuV2Dialog) aLambdaS536S0200000_11.l1;
        moreMenuV2Dialog4.fillFollowView(moreMenuV2Dialog4.followViewButton, ((BdpAwemeService.AwemeOfficialAccountInfo) aLambdaS536S0200000_11.l0).mHasFollowed, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        AppbrandSinglePage currentPage;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) ((ConsoleService) aLambdaS536S0200000_11.l1).getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        Integer numValueOf = null;
        if (topNormalViewWindow != null) {
            currentPage = topNormalViewWindow.getCurrentPage();
        } else {
            currentPage = null;
        }
        NativeNestWebView nativeNestWebViewLIZ = C484630Isk.LIZ(currentPage);
        if (nativeNestWebViewLIZ != null) {
            numValueOf = Integer.valueOf(nativeNestWebViewLIZ.getWebViewId());
        }
        if (numValueOf == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onShowConsole: webViewId is null, topView=");
            sb.append(topNormalViewWindow);
            sb.append(", page=");
            sb.append(currentPage);
            sb.append(", renderView=");
            sb.append(nativeNestWebViewLIZ);
            BdpLogger.e("ConsoleService", StringBuilderCache.release(sb));
            Object obj = aLambdaS536S0200000_11.l0;
            synchronized (obj) {
                obj.notify();
            }
        } else {
            NativeComponentService nativeComponentService = (NativeComponentService) ((ConsoleService) aLambdaS536S0200000_11.l1).getMiniAppContext().getService(NativeComponentService.class);
            ConsoleLayout consoleLayout = nativeComponentService.getConsoleLayout(numValueOf.intValue());
            if (consoleLayout == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onShowConsole: consoleLayout is null, webViewId=");
                sb2.append(numValueOf);
                BdpLogger.e("ConsoleService", StringBuilderCache.release(sb2));
                Object obj2 = aLambdaS536S0200000_11.l0;
                synchronized (obj2) {
                    obj2.notify();
                }
            } else {
                StrokedTextView strokedTextView = new StrokedTextView(nativeNestWebViewLIZ.getContext());
                C483300Iqb c483300Iqb = C483300Iqb.b;
                String loadSoVersionCode = c483300Iqb.getLoadSoVersionCode();
                boolean zIsTTWebView = nativeNestWebViewLIZ.isTTWebView();
                String lastDeleteReason = c483300Iqb.getLastDeleteReason();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("截图已添加调试信息 ttwebview: ");
                sb3.append(zIsTTWebView);
                sb3.append(' ');
                sb3.append(loadSoVersionCode);
                sb3.append(' ');
                sb3.append(lastDeleteReason);
                strokedTextView.setText(StringBuilderCache.release(sb3));
                strokedTextView.setTextColor(-1);
                strokedTextView.setTextSize(12.0f);
                strokedTextView.setPadding(5, 5, 5, 5);
                consoleLayout.addView(strokedTextView);
                ArrayList<ConsoleService.ConsoleInfo> consoleInfoList = nativeComponentService.getConsoleInfoList();
                ConsoleService consoleService = (ConsoleService) aLambdaS536S0200000_11.l1;
                Iterator<ConsoleService.ConsoleInfo> it = consoleInfoList.iterator();
                while (it.hasNext()) {
                    ConsoleService.ConsoleInfo next = it.next();
                    StrokedTextView strokedTextView2 = new StrokedTextView(nativeNestWebViewLIZ.getContext());
                    strokedTextView2.setText(next.getMsg());
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(next.getWidth(), next.getHeight());
                    Application applicationContext = consoleService.getMiniAppContext().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "miniAppContext.applicationContext");
                    if (next.getWidth() < DensityUtil.dip2px(applicationContext, 200.0f) || next.getHeight() < DensityUtil.dip2px(applicationContext, 200.0f)) {
                        layoutParams.width = DensityUtil.dip2px(applicationContext, 200.0f);
                        layoutParams.height = DensityUtil.dip2px(applicationContext, 400.0f);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(strokedTextView2, layoutParams);
                    strokedTextView2.setX(next.getX() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    strokedTextView2.setY(next.getY());
                    strokedTextView2.setMaxLines(100);
                    strokedTextView2.setTextColor(-1);
                    strokedTextView2.setTextSize(12.0f);
                    strokedTextView2.setPadding(5, 5, 5, 5);
                    consoleLayout.addView(strokedTextView2);
                }
                final Object obj3 = aLambdaS536S0200000_11.l0;
                TimonTransmit.android_view_View_post(consoleLayout, new Runnable() { // from class: com.tt.miniapp.debug.console.ConsoleService$onShowConsole$1$1$onActivityResumed$1$4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object obj4 = obj3;
                        synchronized (obj4) {
                            obj4.notify();
                        }
                    }
                });
                ((ConsoleService) aLambdaS536S0200000_11.l1).weakConsoleLayout = new WeakReference<>(consoleLayout);
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.onMain();
                builder.delayed(3L, TimeUnit.SECONDS);
                builder.runnable(new ALambdaS842S0100000_11((ConsoleService) aLambdaS536S0200000_11.l1, 538));
                builder.start();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS536S0200000_11 aLambdaS536S0200000_11) {
        long length;
        C472010IWe c472010IWe;
        InterfaceC471990IWc interfaceC471990IWc;
        C472010IWe c472010IWe2;
        Format formatLIZ;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final int i = 1;
        booleanRef.element = true;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        PkgReader pkgReader = (PkgReader) aLambdaS536S0200000_11.l0;
        if (pkgReader instanceof MiniAppPkgReader) {
            booleanRef.element = Intrinsics.areEqual(pkgReader.getSourceType(), PkgSourceType.Local.INSTANCE);
            PkgReader pkgReader2 = (PkgReader) aLambdaS536S0200000_11.l0;
            MiniAppPkgReader miniAppPkgReader = (MiniAppPkgReader) pkgReader2;
            MiniAppPkgInfo miniAppPkgInfo = miniAppPkgReader.pkgInfo;
            final MiniAppFileDao miniAppFileDao = miniAppPkgReader.fileDao;
            String urlIfNetSource = pkgReader2.getUrlIfNetSource();
            T t2 = str;
            if (urlIfNetSource != null) {
                t2 = urlIfNetSource;
            }
            objectRef.element = t2;
            MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(MpTimeLineReporterService.class);
            final String str2 = miniAppPkgInfo.root;
            if (Intrinsics.areEqual(((PkgReader) aLambdaS536S0200000_11.l0).getSourceType(), PkgSourceType.Net.INSTANCE)) {
                long startTimeStamp = ((PkgReader) aLambdaS536S0200000_11.l0).getStartTimeStamp();
                long startCpuTime = ((PkgReader) aLambdaS536S0200000_11.l0).getStartCpuTime();
                C472070IWk c472070IWk = ((PkgReader) aLambdaS536S0200000_11.l0).LJIJ;
                Compression compression = null;
                if (c472070IWk != null && (c472010IWe2 = c472070IWk.LIZ) != null && (formatLIZ = c472010IWe2.LIZ()) != null) {
                    compression = formatLIZ.getCompression();
                }
                if (compression == Compression.Zstd) {
                    i = 3;
                }
                mpTimeLineReporterService.addPoint("request_ttpkg_begin", startTimeStamp, startCpuTime, new Callable() { // from class: X.0IXj
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i2;
                        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                        extraBuilder.kv("root", str2);
                        if (booleanRef.element) {
                            i2 = 2;
                        } else {
                            i2 = 0;
                        }
                        extraBuilder.kv("pkg_type", Integer.valueOf(i2));
                        extraBuilder.kv("meta_type", Integer.valueOf(miniAppFileDao.metaInfo.fromType));
                        extraBuilder.kv("request_type", 0);
                        extraBuilder.kv("url", objectRef.element);
                        extraBuilder.kv("pkg_compress_type", Integer.valueOf(i));
                        return extraBuilder.build();
                    }
                });
                long endTimeStamp = ((PkgReader) aLambdaS536S0200000_11.l0).getEndTimeStamp();
                mpTimeLineReporterService = mpTimeLineReporterService;
                mpTimeLineReporterService.addPoint("request_ttpkg_end", endTimeStamp, ((PkgReader) aLambdaS536S0200000_11.l0).getEndCpuTime(), new ACallableS3S1000000_11(str2, 4));
                C472070IWk c472070IWk2 = ((PkgReader) aLambdaS536S0200000_11.l0).LJIJ;
                if (c472070IWk2 != null && (c472010IWe = c472070IWk2.LIZ) != null && (interfaceC471990IWc = c472010IWe.LIZ) != null) {
                    length = interfaceC471990IWc.getLength();
                } else {
                    length = 0;
                }
                PerformanceService.PerformanceTimingObj orCreateTimingObj = ((PerformanceService) ((MiniAppPkgSourcesImpl) aLambdaS536S0200000_11.l1).getAppContext().getService(PerformanceService.class)).getOrCreateTimingObj("downloadPackage");
                orCreateTimingObj.setStartTime(startTimeStamp);
                orCreateTimingObj.setEndTime(endTimeStamp);
                orCreateTimingObj.setPackageName(str2);
                orCreateTimingObj.setPackageSize(length);
            }
            mpTimeLineReporterService.addPoint("parse_ttpkg_header_begin", ((PkgReader) aLambdaS536S0200000_11.l0).getStartTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getStartCpuTime(), new ACallableS49S0300000_11(miniAppPkgInfo, booleanRef, miniAppFileDao, 1));
            mpTimeLineReporterService.addPoint("parse_ttpkg_header_end", ((PkgReader) aLambdaS536S0200000_11.l0).getHeaderTimeStamp(), ((PkgReader) aLambdaS536S0200000_11.l0).getHeaderCpuTime(), new ACallableS3S1000000_11(str2, 5));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniGameViewService miniGameViewService, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameViewService;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(BdpAppContext bdpAppContext, LifecycleObserver lifecycleObserver, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.l0 = lifecycleObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(RemoveLynxViewHandler removeLynxViewHandler, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = removeLynxViewHandler;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(InsertInputHandler insertInputHandler, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = insertInputHandler;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MicroApkConfirmDialog microApkConfirmDialog, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = microApkConfirmDialog;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(MiniGameLiveCastService miniGameLiveCastService, MiniGameLiveCastService miniGameLiveCastService2, List<C488370Iym> list) {
        super(0);
        this.$t = list;
        this.l1 = miniGameLiveCastService;
        this.l0 = miniGameLiveCastService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS536S0200000_11(MoreMenuV1Dialog moreMenuV1Dialog, MoreMenuV1Dialog moreMenuV1Dialog2, List<? extends BdpMenuItem<?>> list) {
        super(0);
        this.$t = list;
        this.l1 = moreMenuV1Dialog;
        this.l0 = moreMenuV1Dialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS536S0200000_11(MiniGameViewLaunchInfo miniGameViewLaunchInfo, SchemaInfo schemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameViewLaunchInfo;
        this.l0 = schemaInfo;
    }
}
