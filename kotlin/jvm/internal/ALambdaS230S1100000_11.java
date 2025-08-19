package kotlin.jvm.internal;

import X.C0IXY;
import X.C0JA2;
import X.C0JA4;
import X.C0JAE;
import X.C0JOR;
import X.C471900IVt;
import X.C472670IYs;
import X.C472820IZh;
import X.C475340Idl;
import X.C475360Idn;
import X.C479210Ik0;
import X.C479220Ik1;
import X.C479640Ikh;
import X.C479650Iki;
import X.C480300Ill;
import X.C480310Ilm;
import X.C480870Img;
import X.C480980Imr;
import X.C483450Iqq;
import X.C483960Irf;
import X.C490470J5e;
import X.C491450J8y;
import X.C491680J9v;
import X.InterfaceC471810IVk;
import X.InterfaceC494520JKt;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.security.SecurityImageTaskManager;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import com.bytedance.bdp.app.miniapp.business.security.Status;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.app.XPluginPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$loadPageDependAllAppService$1$1$1;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$loadPageDependAllAppService$1$3;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$pageOpenDependAllPkgUsable$2$1$1;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.PreloadRuleItem;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveTextFrom;
import com.bytedance.bdp.appbase.strategy.sensitive.TextToDetect;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsSecurityRequester;
import com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.CleanShareObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.CleanShareParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberParams;
import com.bytedance.minigame.webglgame.event.UnityWebGLErrorEvent;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResComm;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader;
import com.bytedance.minigame.webglgame.loader.StarkJsLoader;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.unicorn.Unicorn;
import com.bytedance.unisus.uniservice.plugin.PluginGroup;
import com.he.jsbinding.JsEngine;
import com.minigame.merge.miniapp.base.file.transfer.MiniGameUserDirTransferManager;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastController;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.manager.UserInfoRequester;
import com.minigame.merge.miniapp.manager.netapi.impl.SchemaCheckerRequester;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.PluginContext;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.base.route.RouteServiceImpl;
import com.tt.miniapp.base.storage.StorageEventHelper;
import com.tt.miniapp.component.nativeview.webview.WebViewAuthProcess;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.EnumJsType;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.JscLoader;
import com.tt.miniapp.kernel.SwitcherReporter;
import com.tt.miniapp.kernel.WebKernelSwitcherComponent;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.lineup.LineUpWaiter;
import com.tt.miniapp.livecast.core.LiveCastStatus;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.livecast.core.WindowCaptureCaster;
import com.tt.miniapp.manager.NetStateManager;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.offlinezip.OfflineZipUpdateManager;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.report.pagetimeline.JsLoadStatus;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapp.stability.IndicatorsManager;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import com.tt.miniapp.view.webcore.NestWebView;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS230S1100000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(InterfaceC471810IVk interfaceC471810IVk, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = interfaceC471810IVk;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(Application application, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = application;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(PayDiamondsServiceImpl payDiamondsServiceImpl, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = payDiamondsServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(LiveInteractButton liveInteractButton, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = liveInteractButton;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(AnnieContainerContextService annieContainerContextService, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = annieContainerContextService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(AppLaunchScheduler appLaunchScheduler, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = appLaunchScheduler;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(SecurityImageTaskManager securityImageTaskManager, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = securityImageTaskManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppPkgSourcesImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(PluginFileDao pluginFileDao, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = pluginFileDao;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(SensitiveServiceImpl sensitiveServiceImpl, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = sensitiveServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(ShareRequester shareRequester, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = shareRequester;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(BdpAppContext bdpAppContext, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(FestivalGuideHelper festivalGuideHelper, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = festivalGuideHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(MiniGameLaunchScheduler miniGameLaunchScheduler, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniGameLaunchScheduler;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(MiniGameLiveCastService miniGameLiveCastService, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniGameLiveCastService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(MiniGameLiveCastWrapper miniGameLiveCastWrapper, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniGameLiveCastWrapper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester shareRequester, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = shareRequester;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(RouteServiceImpl routeServiceImpl, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = routeServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(WebViewAuthProcess webViewAuthProcess, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = webViewAuthProcess;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(JsLoaderBase jsLoaderBase, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = jsLoaderBase;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(JsRuntimeService jsRuntimeService, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = jsRuntimeService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(JscCoreService jscCoreService, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = jscCoreService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(WebKernelSwitcherComponent webKernelSwitcherComponent, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = webKernelSwitcherComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(LineUpWaiter lineUpWaiter, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = lineUpWaiter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppLiveCastWrapper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(AppbrandViewWindowBase appbrandViewWindowBase, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = appbrandViewWindowBase;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(PageTimeline pageTimeline, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = pageTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(SignatureContextService signatureContextService, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = signatureContextService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(NativeNestWebViewLoadBase nativeNestWebViewLoadBase, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = nativeNestWebViewLoadBase;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(NestWebView nestWebView, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = nestWebView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, InterfaceC494520JKt interfaceC494520JKt, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = interfaceC494520JKt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, Context context, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = miniAppPkgSourcesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, AppConfig appConfig, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = appConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, PluginFileDao pluginFileDao, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = pluginFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, SensitiveServiceImpl sensitiveServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = sensitiveServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, PreloadEntryType.StartNextContext startNextContext, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = startNextContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, StarkJsLoader starkJsLoader, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = starkJsLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, JsEngine.ScopeCallback scopeCallback, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = scopeCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, TMGRuntime tMGRuntime, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = tMGRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, UserInfoRequester userInfoRequester, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = userInfoRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, MiniAppContext miniAppContext, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = miniAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, JsRuntime.JsFileResult jsFileResult, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = jsFileResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, JscCoreService jscCoreService, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, Long l, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S1100000_11(String str, String str2, ArrayList<PkgReader> arrayList) {
        super(2);
        this.$t = arrayList;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S1100000_11(String str, String str2, Ref.ObjectRef<String> objectRef) {
        super(2);
        this.$t = objectRef;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(String str, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S1100000_11(List list, List<UnityWebGLResComm.DownloadFileTask> list2, String str) {
        super(2);
        this.$t = str;
        this.l1 = list;
        this.s0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S1100000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<JSONObject> objectRef2, String str) {
        super(2);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            case 112:
                return invoke$112(this, obj, obj2);
            case 113:
                return invoke$113(this, obj, obj2);
            case 114:
                return invoke$114(this, obj, obj2);
            case 115:
                return invoke$115(this, obj, obj2);
            case 116:
                return invoke$116(this, obj, obj2);
            case 117:
                return invoke$117(this, obj, obj2);
            case 118:
                return invoke$118(this, obj, obj2);
            case 119:
                return invoke$119(this, obj, obj2);
            case 120:
                return invoke$120(this, obj, obj2);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj, obj2);
            case 122:
                return invoke$122(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(SchemaInfo schemaInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(ScGamePkgSourceImpl scGamePkgSourceImpl, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = scGamePkgSourceImpl;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        return jsc.sendJsonDataToJsCore(aLambdaS230S1100000_11.s0, (JSONObject) aLambdaS230S1100000_11.l1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((MiniAppLiveCastWrapper) aLambdaS230S1100000_11.l1).stopLiveCast(true, aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((AbsPkgSource) ((AppbrandViewWindowBase) aLambdaS230S1100000_11.l1).getMApp().getService(AbsPkgSource.class)).pageOpenDependAllPkgUsable(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((AbsPkgSource) ((AppbrandViewWindowBase) aLambdaS230S1100000_11.l1).getMApp().getService(AbsPkgSource.class)).loadAppConfig(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((AbsPkgSource) ((BdpAppContext) aLambdaS230S1100000_11.l1).getService(AbsPkgSource.class)).loadFrameJs(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((MiniAppFileDao) aLambdaS230S1100000_11.l1).loadAppConfig(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return MiniAppSources.LIZ((MiniAppFileDao) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((PkgReader) aLambdaS230S1100000_11.l1).getPkgInfo();
        return aLambdaS230S1100000_11.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((PkgReader) aLambdaS230S1100000_11.l1).getPkgInfo();
        return aLambdaS230S1100000_11.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((PkgReader) aLambdaS230S1100000_11.l1).getPkgInfo();
        return aLambdaS230S1100000_11.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((PkgReader) aLambdaS230S1100000_11.l1).getPkgInfo();
        return aLambdaS230S1100000_11.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).loadPageDependAllPkgReader(aLambdaS230S1100000_11.s0).map(AFLambdaS424S0000000_11.get$arr$(49));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((PkgReader) aLambdaS230S1100000_11.l1).getFileData(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return PluginSources.LIZ((PluginFileDao) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return PluginSources.LIZIZ((PluginFileDao) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        OfflineZipManager.INSTANCE.init((Application) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((MiniGameLiveCastWrapper) aLambdaS230S1100000_11.l1).LJI(true, aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return OfflineZipUpdateManager.INSTANCE.getInitTask((Application) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C483960Irf c483960Irf = (C483960Irf) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (c483960Irf != null) {
            return Chain.Companion.simple(c483960Irf);
        }
        return ((RouteServiceImpl) aLambdaS230S1100000_11.l1).handleStopLoss(aLambdaS230S1100000_11.s0, StopLossService.TriggerType.ROUTE_NAVIGATE_TO);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C483960Irf c483960Irf = (C483960Irf) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (c483960Irf != null) {
            return Chain.Companion.simple(c483960Irf);
        }
        return ((RouteServiceImpl) aLambdaS230S1100000_11.l1).handleStopLoss(aLambdaS230S1100000_11.s0, StopLossService.TriggerType.ROUTE_OTHER);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C483960Irf c483960Irf = (C483960Irf) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (c483960Irf != null) {
            return Chain.Companion.simple(c483960Irf);
        }
        return ((RouteServiceImpl) aLambdaS230S1100000_11.l1).handleStopLoss(aLambdaS230S1100000_11.s0, StopLossService.TriggerType.ROUTE_OTHER);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C483960Irf c483960Irf = (C483960Irf) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (c483960Irf != null) {
            return Chain.Companion.simple(c483960Irf);
        }
        return ((RouteServiceImpl) aLambdaS230S1100000_11.l1).handleStopLoss(aLambdaS230S1100000_11.s0, StopLossService.TriggerType.ROUTE_OTHER);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return MiniAppFileManager.syncExtractFile(((JsLoaderBase) aLambdaS230S1100000_11.l1).getMiniFileDao(), aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        map.put(aLambdaS230S1100000_11.s0, ((JsRuntime.JsFileResult) aLambdaS230S1100000_11.l1).jsExeTs);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        return jsc.exeInJsc(aLambdaS230S1100000_11.s0, (JsEngine.ScopeCallback) aLambdaS230S1100000_11.l1, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        return jsc.postJsFileIfNot(aLambdaS230S1100000_11.s0, (Long) aLambdaS230S1100000_11.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        jsc.postOnJsc(aLambdaS230S1100000_11.s0, (JsEngine.ScopeCallback) aLambdaS230S1100000_11.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(MiniAppFileDao miniAppFileDao, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppFileDao;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        JscLoader jscLoader;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        JsRuntime orNull = ((JsRuntimeService) ((LiveInteractButton) aLambdaS230S1100000_11.l1).LIZ.getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        if (orNull != null && (jscLoader = orNull.getJscLoader()) != null) {
            return jscLoader.loadMedia(aLambdaS230S1100000_11.s0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        SwitcherReporter.INSTANCE.reportPopupClick(((WebKernelSwitcherComponent) aLambdaS230S1100000_11.l1).getMiniAppContext(), "cancel", aLambdaS230S1100000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS230S1100000_11.l1;
        synchronized (miniAppLiveCastWrapper.mLock) {
            miniAppLiveCastWrapper.mStatus = LiveCastStatus.STOPPED;
        }
        ((MiniAppLiveCastWrapper) aLambdaS230S1100000_11.l1).disposeAppContext();
        ((MiniAppLiveCastWrapper) aLambdaS230S1100000_11.l1).dispatchToAll(new ALambdaS62S1000000_11(aLambdaS230S1100000_11.s0, 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS230S1100000_11.l1;
            if (miniAppLiveCastWrapper.liveCaster instanceof WindowCaptureCaster) {
                BdpPool.runOnMain(new ALambdaS842S0100000_11(miniAppLiveCastWrapper, 579));
            }
            return ((MiniAppLiveCastWrapper) aLambdaS230S1100000_11.l1).liveCaster.releaseLiveCast().map(new ALambdaS230S1100000_11((MiniAppLiveCastWrapper) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0, 108));
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        ErrorCodeEvent errorCodeEvent;
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            ((PageTimeline) aLambdaS230S1100000_11.l1).lcpTimeoutFlush(aLambdaS230S1100000_11.s0);
        } else {
            if (th instanceof ErrorCodeEvent) {
                errorCodeEvent = (ErrorCodeEvent) th;
            } else {
                errorCodeEvent = new ErrorCodeEvent(ErrorCode.JSCORE.JS_LOAD_SCRIPT_ERROR, "loadStartAppServiceTask", th, null);
            }
            ((PageTimeline) aLambdaS230S1100000_11.l1).loadFailed(aLambdaS230S1100000_11.s0, errorCodeEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        NativeNestWebViewLoadBase nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1;
        if (nativeNestWebViewLoadBase.isDestroyed) {
            return Chain.Companion.simple(Boolean.FALSE);
        }
        return nativeNestWebViewLoadBase.mWebView.evalJavascript("foregroundEvalJs", aLambdaS230S1100000_11.s0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String jsString = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsString, "jsString");
        NestWebView nestWebView = (NestWebView) aLambdaS230S1100000_11.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadScript:");
        sb.append(aLambdaS230S1100000_11.s0);
        String strRelease = StringBuilderCache.release(sb);
        final NestWebView nestWebView2 = (NestWebView) aLambdaS230S1100000_11.l1;
        return nestWebView.evalJavascript(strRelease, jsString, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$loadScript$2$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str) {
                NestWebView nestWebView3 = nestWebView2;
                String str2 = nestWebView3.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadScript eval finish:");
                sb2.append(str);
                nestWebView3.logInfo(str2, StringBuilderCache.release(sb2));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        NestWebView nestWebView = (NestWebView) aLambdaS230S1100000_11.l1;
        String str = nestWebView.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadScript file:");
        sb.append(aLambdaS230S1100000_11.s0);
        sb.append(" error:");
        nestWebView.logError(str, StringBuilderCache.release(sb), it);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        final List<MiniAppPkgInfo> pkgInfoDependByPageUrl = MiniAppSources.getPkgInfoDependByPageUrl(aLambdaS230S1100000_11.s0, (MiniAppFileDao) aLambdaS230S1100000_11.l1);
        return Chain.Companion.create().asList(new Function2<Flow, Object, List<? extends MiniAppPkgInfo>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$loadPageFrameJsList$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends MiniAppPkgInfo> invoke(Flow flow, Object obj3) {
                Flow asList = flow;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                return pkgInfoDependByPageUrl;
            }
        }).eachJoin(new ALambdaS230S1100000_11((MiniAppFileDao) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0, 12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        String extend;
        PluginManager.PluginEntry pluginEntryLJIILJJIL;
        Flow append = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(append, "$this$append");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        PathConfig pathConfig = appConfig.getPathConfig(aLambdaS230S1100000_11.s0);
        if (pathConfig == null || (extend = pathConfig.getExtend()) == null || extend.length() == 0 || (pluginEntryLJIILJJIL = ((MiniAppFileDao) aLambdaS230S1100000_11.l1).metaInfo.LJIILJJIL(extend)) == null) {
            return null;
        }
        return pluginEntryLJIILJJIL.id;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return ((AbsPkgSource) aLambdaS230S1100000_11.l1).loadAppConfig(aLambdaS230S1100000_11.s0).map(new ALambdaS948S0100000_11(fileDao, 105));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        PluginFileDao pluginFileDao = (PluginFileDao) it.getFirst();
        PathConfig pathConfig = ((AppConfig) it.getSecond()).getPathConfig(aLambdaS230S1100000_11.s0);
        if (pathConfig != null) {
            pathConfig.getWindow();
        }
        ((ArrayList) aLambdaS230S1100000_11.l1).add(pluginFileDao.getPkgReaderAndCached());
        return (ArrayList) aLambdaS230S1100000_11.l1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((AppConfig) it.getSecond()).hasAddedPluginConfig(aLambdaS230S1100000_11.s0)) {
            ((AppConfig) it.getSecond()).addPluginConfig((AppConfig) aLambdaS230S1100000_11.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        String extend;
        Flow J2 = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(J2, "$this$J");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        PathConfig pathConfig = appConfig.getPathConfig(aLambdaS230S1100000_11.s0);
        if (pathConfig != null && (extend = pathConfig.getExtend()) != null && extend.length() != 0) {
            return ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).loadPageDependAllAppService(extend);
        }
        Chain.Companion companion = Chain.Companion;
        List listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList<String>()");
        return companion.simple(listEmptyList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        PluginFileDao pluginFileDao = (PluginFileDao) it.getFirst();
        PathConfig pathConfig = ((AppConfig) it.getSecond()).getPathConfig(aLambdaS230S1100000_11.s0);
        if (pathConfig != null) {
            pathConfig.getWindow();
        }
        ((ArrayList) aLambdaS230S1100000_11.l1).add(pluginFileDao.getPkgReaderAndCached());
        return (ArrayList) aLambdaS230S1100000_11.l1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        String str = aLambdaS230S1100000_11.s0;
        if (str == null) {
            return Chain.Companion.simple(null);
        }
        return ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).loadPluginFileDao(str).map(AFLambdaS424S0000000_11.get$arr$(45));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Throwable err = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(err, "err");
        BdpAppContextLogger log = ((AnnieContainerContextService) aLambdaS230S1100000_11.l1).getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMsgToLynxTmaCore event=");
        sb.append(aLambdaS230S1100000_11.s0);
        log.e("AnnieContainerContextService", StringBuilderCache.release(sb), err);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((PluginContext) aLambdaS230S1100000_11.l1).waitServiceFileReady(aLambdaS230S1100000_11.s0).map(new ALambdaS230S1100000_11((PluginContext) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0, 31));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fd = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fd, "fd");
        return MiniAppSources.LIZIZ(fd, aLambdaS230S1100000_11.s0).asList((MiniAppPkgSourcesImpl$pageOpenDependAllPkgUsable$2$1$1) new Function2<Flow, List<? extends String>, List<? extends String>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$pageOpenDependAllPkgUsable$2$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, List<? extends String> list) {
                Flow asList = flow;
                List<? extends String> it = list;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        }).eachJoin(new ALambdaS587S0200000_11((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1, fd, 49));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).loadMiniAppFileDao().join(new ALambdaS230S1100000_11(aLambdaS230S1100000_11.s0, (MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1, 34));
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Context context = (Context) aLambdaS230S1100000_11.l1;
        String str = aLambdaS230S1100000_11.s0;
        TriggerType triggerType = TriggerType.normal;
        PluginFileManager pluginFileManager = PluginFileManager.LIZ;
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.map(new ALambdaS180S1200000_11(context, str, triggerType, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        final String[] list;
        Flow map = (Flow) obj;
        final PluginFileDao pluginFileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (pluginFileDao != null && (list = PluginFileManager.LJ((Context) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0).list()) != null) {
            final Context context = (Context) aLambdaS230S1100000_11.l1;
            final String str = aLambdaS230S1100000_11.s0;
            pluginFileDao.LJFF(new Runnable() { // from class: X.0IVo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (ProcessManager.isAppXProcessExist()) {
                        return;
                    }
                    for (String str2 : list) {
                        MatchResult matchResultMatchEntire = PluginFileManager.LIZJ.matchEntire(str2);
                        if (matchResultMatchEntire != null) {
                            try {
                                long j = Long.parseLong(matchResultMatchEntire.getGroupValues().get(1));
                                if (j <= pluginFileDao.metaInfo.LIZJ()) {
                                    RequestType requestTypeValueOf = RequestType.valueOf(matchResultMatchEntire.getGroupValues().get(2));
                                    if (j != pluginFileDao.metaInfo.LIZJ() || RequestType.normal != requestTypeValueOf) {
                                        IOUtils.delete(PluginFileManager.LJFF(context, pluginFileDao.metaInfo.LIZIZ(), j, requestTypeValueOf));
                                        if (BdpTrace.ENABLE) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("clear dir plugin:");
                                            sb.append(str);
                                            sb.append(" ver:");
                                            sb.append(j);
                                            sb.append(" type:");
                                            sb.append(requestTypeValueOf);
                                            sb.append(" success");
                                            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.plu.PluginFileManager$deleteLowVerPluginOfUsable$2$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                if (BdpTrace.ENABLE) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("clear old plugin version dir error:");
                                    sb2.append(Log.getStackTraceString(th));
                                    BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
                                }
                            }
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        PluginMetaInfo pluginMetaInfoLIZJ = PluginFileManager.LIZJ(aLambdaS230S1100000_11.s0);
        if (pluginMetaInfoLIZJ == null) {
            return Chain.Companion.simple(null);
        }
        return PluginFileManager.LIZ(pluginMetaInfoLIZJ, (Context) aLambdaS230S1100000_11.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        C475360Idn c475360Idn;
        ErrorCodeEvent event = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(event, "event");
        BdpLogger.e("SecurityImageTaskManager", event);
        ErrorCode errorCode = event.errorCode;
        List list = null;
        if (!(errorCode instanceof C475360Idn) || (c475360Idn = (C475360Idn) errorCode) == null) {
            return null;
        }
        return ((SecurityImageTaskManager) aLambdaS230S1100000_11.l1).LIZJ.put(aLambdaS230S1100000_11.s0, new C475340Idl(list, c475360Idn, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        C472820IZh c472820IZh = TTWebViewService.Companion;
        String str = aLambdaS230S1100000_11.s0;
        String str2 = ((MiniAppFileDao) aLambdaS230S1100000_11.l1).metaInfo.appId;
        c472820IZh.getClass();
        C472820IZh.LJ(1, str, str2);
        return Chain.Companion.create().waitIfAbsent(TTWebViewService.preloadTTWebViewTaskResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C479220Ik1 c479220Ik1 = new C479220Ik1(((ShareRequester) aLambdaS230S1100000_11.l1).LJII(), aLambdaS230S1100000_11.s0);
        c479220Ik1.LIZJ = ((ShareRequester) aLambdaS230S1100000_11.l1).LJIIIIZZ();
        return new C479210Ik0(c479220Ik1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((AppConfig) it.getSecond()).hasAddedPluginConfig(aLambdaS230S1100000_11.s0)) {
            ((AppConfig) it.getSecond()).addPluginConfig((AppConfig) aLambdaS230S1100000_11.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        new SchemaCheckerRequester().LIZ((Context) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0, StackUtil.getStackInfoFromThrowable(new Throwable(), 0, 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.data == 0 && param.origin == null) {
            String str = aLambdaS230S1100000_11.s0;
            if (str == null) {
                str = "";
            }
            PhoneNumberParams phoneNumberParams = new PhoneNumberParams("", str);
            phoneNumberParams.hostUrl = "https://microapp.bytedance.com";
            return ((UserInfoRequester) aLambdaS230S1100000_11.l1).requestPhoneNumber(phoneNumberParams);
        }
        return Chain.Companion.simple(param);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Context context = (Context) aLambdaS230S1100000_11.l1;
        MiniAppIndustrySdkManager miniAppIndustrySdkManager = MiniAppIndustrySdkManager.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "industrysdk/bundle.zip");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        return Boolean.valueOf(MiniAppIndustrySdkManager.LJI(file, aLambdaS230S1100000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        join.put("_file_dao_", it);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadPackage (load fileDao finish) schema=");
        sb.append((SchemaInfo) aLambdaS230S1100000_11.l1);
        BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb));
        return it.loadAppConfig(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        ((MiniGameLaunchScheduler) aLambdaS230S1100000_11.l1).LIZ.getLog().i("GameLaunchScheduler", "#requestMiniGameMetaPkg (5. startLoadPkgAndConfig)");
        return ((PkgSources) ((MiniGameLaunchScheduler) aLambdaS230S1100000_11.l1).LIZ.getService(PkgSources.class)).loadMiniGameFileDaoAndConfig(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS230S1100000_11.l1;
        synchronized (miniGameLiveCastWrapper.LJIIIZ) {
            miniGameLiveCastWrapper.LJIIIIZZ = com.minigame.merge.miniapp.livecast.core.LiveCastStatus.STOPPED;
        }
        ((MiniGameLiveCastWrapper) aLambdaS230S1100000_11.l1).LIZIZ();
        ((MiniGameLiveCastWrapper) aLambdaS230S1100000_11.l1).LIZ(new ALambdaS62S1000000_11(aLambdaS230S1100000_11.s0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            BdpPool.runOnMain(new ALambdaS842S0100000_11((MiniGameLiveCastWrapper) aLambdaS230S1100000_11.l1, 427));
            return ((MiniGameLiveCastWrapper) aLambdaS230S1100000_11.l1).LIZIZ.LIZ().map(new ALambdaS230S1100000_11((MiniGameLiveCastWrapper) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0, 74));
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        CleanShareObj cleanShareObj = new CleanShareObj(((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS230S1100000_11.l1).LJFF(), aLambdaS230S1100000_11.s0);
        cleanShareObj.session = ((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS230S1100000_11.l1).LJI();
        return new CleanShareParams(cleanShareObj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        BaseOperateResult result = (BaseOperateResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!aLambdaS230S1100000_11.s0.equals("customize")) {
            if (result.isSuccess()) {
                ((InterfaceC494520JKt) aLambdaS230S1100000_11.l1).onSuccess();
            } else {
                InterfaceC494520JKt interfaceC494520JKt = (InterfaceC494520JKt) aLambdaS230S1100000_11.l1;
                String errMsg = result.getErrMsg();
                if (errMsg == null) {
                    errMsg = "unknown error";
                }
                interfaceC494520JKt.onFail(errMsg);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th != null) {
            return Chain.Companion.simple(new C483960Irf(1006, th.toString()));
        }
        return ((RouteServiceImpl) aLambdaS230S1100000_11.l1).pluginPathCheck(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th != null) {
            return Chain.Companion.simple(new C483960Irf(1006, th.toString()));
        }
        return ((RouteServiceImpl) aLambdaS230S1100000_11.l1).pluginPathCheck(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th != null) {
            return Chain.Companion.simple(new C483960Irf(1006, th.toString()));
        }
        return ((RouteServiceImpl) aLambdaS230S1100000_11.l1).pluginPathCheck(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th != null) {
            return Chain.Companion.simple(new C483960Irf(1006, th.toString()));
        }
        return ((RouteServiceImpl) aLambdaS230S1100000_11.l1).pluginPathCheck(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((PageTimeline) ((WebViewAuthProcess) aLambdaS230S1100000_11.l1).appContext.getService(PageTimeline.class)).addWebRewriteApiRecord(((WebViewAuthProcess) aLambdaS230S1100000_11.l1).routeId, true, str);
        InnerEventHelper.mpInvokeWebViewComponentUnSafeApi(((WebViewAuthProcess) aLambdaS230S1100000_11.l1).appContext, aLambdaS230S1100000_11.s0, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniAppPkgInfo pkgInfoDependByFilePath = ((JsLoaderBase) aLambdaS230S1100000_11.l1).getMiniFileDao().getPkgInfoDependByFilePath(aLambdaS230S1100000_11.s0);
        if (pkgInfoDependByFilePath.isSharedPlugin()) {
            return ((JsLoaderBase) aLambdaS230S1100000_11.l1).getMiniFileDao().getPkgReaderAndCached(pkgInfoDependByFilePath);
        }
        return ((JsLoaderBase) aLambdaS230S1100000_11.l1).getMiniFileDao().getCachedPkgReader(pkgInfoDependByFilePath.root);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        byte[] bArr = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bArr != null) {
            return new JsLoaderBase.JsData(bArr, "success", (String) ((Ref.ObjectRef) aLambdaS230S1100000_11.l1).element, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("no file:");
        sb.append(aLambdaS230S1100000_11.s0);
        return new JsLoaderBase.JsData(null, StringBuilderCache.release(sb), null, JsLoaderBase.LoadScriptErrorCode.FILE_NOT_FOUNT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((JsLoaderBase) aLambdaS230S1100000_11.l1).getMiniFileDao().getPkgReaderAndCached(((JsLoaderBase) aLambdaS230S1100000_11.l1).getMiniFileDao().getPkgInfoDependByFilePath(aLambdaS230S1100000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        JsRuntimeService jsRuntimeService = (JsRuntimeService) aLambdaS230S1100000_11.l1;
        String tag = jsRuntimeService.getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#postOnJsc (catch error) trace=");
        sb.append(aLambdaS230S1100000_11.s0);
        jsRuntimeService.logError(tag, StringBuilderCache.release(sb), e);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(Context context, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws JSONException {
        String str;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i("PayGameDiamonds-Service", "open middle page");
        BdpAppContext appContext = ((PayDiamondsServiceImpl) aLambdaS230S1100000_11.l1).getAppContext();
        JSONObject jSONObject = new JSONObject();
        PayDiamondsServiceImpl payDiamondsServiceImpl = (PayDiamondsServiceImpl) aLambdaS230S1100000_11.l1;
        String str2 = aLambdaS230S1100000_11.s0;
        MetaInfo metaInfo = payDiamondsServiceImpl.getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo == null || (str = metaInfo.appId) == null) {
            str = "";
        }
        jSONObject.put("from_app_id", str);
        jSONObject.put("is_landscape", C472670IYs.LIZIZ(payDiamondsServiceImpl.getAppContext().getAppInfo().getMetaInfo()));
        jSONObject.put("extra_info", str2);
        C480870Img.LIZ(appContext, 4, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String string = IOUtils.readString(MiniAppFileManager.LJFF((Context) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0).getAbsolutePath(), "utf-8");
            if (string == null || string.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return new JSONObject(string);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ap.MiniAppFileManager$getExtraJsonTaskSync$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppFileManager", "#getExtraJsonTask error", e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        JscCoreService jscCoreService = (JscCoreService) aLambdaS230S1100000_11.l1;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "_appLaunchData 1");
        String currentPageUrl = aLambdaS230S1100000_11.s0;
        if ((currentPageUrl.length() == 0 || !PageUtil.isPageValidate(appConfig, currentPageUrl)) && ((currentPageUrl = ((MiniAppViewService) ((JscCoreService) aLambdaS230S1100000_11.l1).getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPageUrl()) == null || currentPageUrl.length() == 0)) {
            currentPageUrl = appConfig.getEntryPath();
        }
        if (currentPageUrl.length() == 0) {
            return TuplesKt.to("", "");
        }
        String[] pagePathAndQuery = AppConfigParser.getPagePathAndQuery(AppConfigParser.LIZJ(appConfig, currentPageUrl).LIZIZ);
        return TuplesKt.to(pagePathAndQuery[0], pagePathAndQuery[1]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        AppConfig it = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        C0IXY c0ixyLIZJ = AppConfigParser.LIZJ(it, aLambdaS230S1100000_11.s0);
        ((PageTimeline) ((JscCoreService) aLambdaS230S1100000_11.l1).getAppContext().getService(PageTimeline.class)).coldStartupLineUpStart();
        ((LineUpService) ((JscCoreService) aLambdaS230S1100000_11.l1).getAppContext().getService(LineUpService.class)).isLaunchLiningUp = true;
        return ((LineUpService) ((JscCoreService) aLambdaS230S1100000_11.l1).getAppContext().getService(LineUpService.class)).waitIfPageNeedLineUp(c0ixyLIZJ.LIZIZ, true).map(new ALambdaS948S0100000_11((JscCoreService) aLambdaS230S1100000_11.l1, 539));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object it) throws Event {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof Integer) && !StopLossService.Companion.isDefaultOrStopLossSuccess(((Number) it).intValue())) {
            throw new Event("line up failed, disallowed loading app-service.js");
        }
        ((PageTimeline) ((JscCoreService) aLambdaS230S1100000_11.l1).getAppContext().getService(PageTimeline.class)).setStartUpAppServiceStatus(JsLoadStatus.BeginLoad.INSTANCE);
        return ((AbsPkgSource) ((JscCoreService) aLambdaS230S1100000_11.l1).getAppContext().getService(AbsPkgSource.class)).loadStartAppServicePath(aLambdaS230S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        PageRouteParams mParams;
        AppbrandSinglePage page;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        SwitcherReporter.INSTANCE.reportPopupClick(((WebKernelSwitcherComponent) aLambdaS230S1100000_11.l1).getMiniAppContext(), "retry", aLambdaS230S1100000_11.s0);
        WebViewManager.IRender webViewRuntime = ((WebKernelSwitcherComponent) aLambdaS230S1100000_11.l1).getWebViewRuntime();
        if (webViewRuntime != null && (page = webViewRuntime.getPage()) != null) {
            mParams = page.getMParams();
        } else {
            mParams = null;
        }
        ((WebKernelSwitcherComponent) aLambdaS230S1100000_11.l1).getLogic().restartPageOrMiniApp(((WebKernelSwitcherComponent) aLambdaS230S1100000_11.l1).getMiniAppContext(), mParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Boolean bool = ((LineUpWaiter) aLambdaS230S1100000_11.l1).inWait;
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return Boolean.TRUE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page wait line up pageUrl:");
        sb.append(aLambdaS230S1100000_11.s0);
        PuppetValue<Boolean> puppetValueSuspendChain = map.suspendChain(StringBuilderCache.release(sb));
        LineUpWaiter lineUpWaiter = (LineUpWaiter) aLambdaS230S1100000_11.l1;
        synchronized (lineUpWaiter) {
            if (Intrinsics.areEqual(lineUpWaiter.inWait, bool2)) {
                return Boolean.TRUE;
            }
            lineUpWaiter.suspend = puppetValueSuspendChain;
            lineUpWaiter.inWait = Boolean.TRUE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("waitIfPageNeedLineUp suspend pageUrl: ");
            sb2.append(aLambdaS230S1100000_11.s0);
            BdpLogger.i("LineUpConfigService", StringBuilderCache.release(sb2));
            return puppetValueSuspendChain.suspend();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        C480310Ilm c480310Ilm;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request validate schema sign success: ");
        sb.append(it);
        String strRelease = StringBuilderCache.release(sb);
        boolean z = false;
        BdpLogger.i("SignatureContextService", strRelease);
        C480300Ill c480300Ill = (C480300Ill) it.data;
        if (c480300Ill != null && (c480310Ilm = c480300Ill.LIZ) != null) {
            z = c480310Ilm.LIZ;
        }
        ((SignatureContextService) aLambdaS230S1100000_11.l1).signToValid.put(aLambdaS230S1100000_11.s0, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        int i;
        Flow map = (Flow) obj;
        BlankViewUtil.DetectResult result = (BlankViewUtil.DetectResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isFullBlank() || result.isPartialBlank()) {
            if (result.isFullBlank()) {
                i = 1;
            } else {
                i = 2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doRenderExceptionCheck: isFullBlank:");
            sb.append(result.isFullBlank());
            sb.append("  isPartialBlank:");
            sb.append(result.isPartialBlank());
            sb.append(' ');
            BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb));
            Bitmap bitmap = result.getBitmap();
            if (bitmap != null) {
                IndicatorsManager.INSTANCE.requestStabilityAuthorizeQuota((MiniAppContext) aLambdaS230S1100000_11.l1, bitmap, new IBdpScreenshotFeedbackService.VoucherParams(aLambdaS230S1100000_11.s0, i, null, null, null, null, null));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        String extend;
        Flow map = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        PathConfig pathConfig = appConfig.getPathConfig(aLambdaS230S1100000_11.s0);
        if (pathConfig != null) {
            extend = pathConfig.getExtend();
        } else {
            extend = null;
        }
        boolean zBooleanValue = false;
        if (extend != null && extend.length() != 0 && ((MiniAppFileDao) aLambdaS230S1100000_11.l1).metaInfo.LJIILJJIL(extend) == null && MiniAppIndustrySdkManager.LJIILL(extend)) {
            return Boolean.TRUE;
        }
        PathConfig pathConfig2 = appConfig.getPathConfig(aLambdaS230S1100000_11.s0);
        if (pathConfig2 != null) {
            zBooleanValue = ((Boolean) pathConfig2.LJIIIIZZ.getValue()).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        MiniAppPkgInfo pkgInfo = (MiniAppPkgInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        String strRelease = "page-frame.js";
        if (!pkgInfo.isMain) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pkgInfo.root);
            sb.append("page-frame.js");
            strRelease = StringBuilderCache.release(sb);
        }
        PkgReader pkgReaderAndCached = ((MiniAppFileDao) aLambdaS230S1100000_11.l1).getPkgReaderAndCached(pkgInfo);
        if (BdpTrace.ENABLE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read path:");
            sb2.append(aLambdaS230S1100000_11.s0);
            sb2.append(" pageFrame:");
            sb2.append(strRelease);
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
        }
        return pkgReaderAndCached.loadFileData(strRelease).map(new ALambdaS85S2100000_11(aLambdaS230S1100000_11.s0, strRelease, (MiniAppFileDao) aLambdaS230S1100000_11.l1, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        byte[] bArr = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bArr == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#loadPageFrameJsList (load failed: data is null) pageFrameName=");
            sb.append(aLambdaS230S1100000_11.s0);
            BdpLogger.e("MiniAppSources", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/plugin/");
        sb2.append(((PluginFileDao) aLambdaS230S1100000_11.l1).metaInfo.getVersion());
        sb2.append('/');
        String strRelease = StringBuilderCache.release(sb2);
        String str = aLambdaS230S1100000_11.s0;
        if (bArr == null) {
            bArr = new byte[0];
        }
        return new PkgFileData(strRelease, str, bArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS230S1100000_11(aLambdaS230S1100000_11.s0, (MiniAppFileDao) aLambdaS230S1100000_11.l1, 13)).appendJoin(new ALambdaS180S1200000_11(aLambdaS230S1100000_11.s0, appConfig, (MiniAppFileDao) aLambdaS230S1100000_11.l1, 13)).appendJoin(new ALambdaS180S1200000_11(aLambdaS230S1100000_11.s0, appConfig, (MiniAppFileDao) aLambdaS230S1100000_11.l1, 14)).appendJoin(new ALambdaS180S1200000_11(aLambdaS230S1100000_11.s0, (MiniAppFileDao) aLambdaS230S1100000_11.l1, appConfig, 15)).combine(AFLambdaS424S0000000_11.get$arr$(37));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        String str = aLambdaS230S1100000_11.s0;
        if (str != null && str.length() != 0) {
            String str2 = aLambdaS230S1100000_11.s0;
            MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS230S1100000_11.l1;
            MiniAppSources miniAppSources = MiniAppSources.INSTANCE;
            String pagePath = AppConfigParser.getPagePath(str2);
            Chain<AppConfig> chainLoadAppConfig = miniAppFileDao.loadAppConfig(pagePath);
            chainLoadAppConfig.trace("mini app source loadPathFrameJsList");
            return chainLoadAppConfig.join(new ALambdaS36S1110000_11(false, pagePath, miniAppFileDao, 0)).map(AFLambdaS424S0000000_11.get$arr$(39));
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            PackageInfo packageInfo = ((PluginContext) aLambdaS230S1100000_11.l1).allPluginIds.get(aLambdaS230S1100000_11.s0);
            if (packageInfo != null) {
                return new EnumJsType.XPluginService(packageInfo.id, packageInfo.version).toSrcString();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not found xPlugin:");
            sb.append(aLambdaS230S1100000_11.s0);
            sb.append(" in allPluginIds");
            throw new Event(StringBuilderCache.release(sb));
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        String str;
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppLaunchScheduler) aLambdaS230S1100000_11.l1).LIZ.getLog().i("AbsLaunchScheduler", "#requestMiniAppMetaPkg (5. startLoadPkgAndConfig)");
        AbsPkgSource absPkgSource = (AbsPkgSource) ((AppLaunchScheduler) aLambdaS230S1100000_11.l1).LIZ.getService(AbsPkgSource.class);
        if (((AppLaunchScheduler) aLambdaS230S1100000_11.l1).LJ() != null) {
            str = "";
        } else {
            str = aLambdaS230S1100000_11.s0;
        }
        return absPkgSource.loadMiniAppFileDaoAndConfig(str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        byte[] bArr = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bArr == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PluginSource:");
            sb.append(((PluginFileDao) aLambdaS230S1100000_11.l1).metaInfo.LIZIZ());
            sb.append(" read page-frame:");
            sb.append(aLambdaS230S1100000_11.s0);
            sb.append(" data is null");
            BdpLogger.e("important_key_log", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/plugin/");
        sb2.append(((PluginFileDao) aLambdaS230S1100000_11.l1).metaInfo.getVersion());
        sb2.append('/');
        String strRelease = StringBuilderCache.release(sb2);
        String str = aLambdaS230S1100000_11.s0;
        if (bArr == null) {
            bArr = new byte[0];
        }
        return new PkgFileData(strRelease, str, bArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        byte[] bArr = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bArr == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PluginSources loadPageFrameJsList:");
            sb.append(((PluginFileDao) aLambdaS230S1100000_11.l1).metaInfo.LIZIZ());
            sb.append(" read page-frame:");
            sb.append(aLambdaS230S1100000_11.s0);
            sb.append(" data is null");
            BdpLogger.e("important_key_log", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/plugin/");
        sb2.append(((PluginFileDao) aLambdaS230S1100000_11.l1).metaInfo.getVersion());
        sb2.append('/');
        String strRelease = StringBuilderCache.release(sb2);
        String str = aLambdaS230S1100000_11.s0;
        if (bArr == null) {
            bArr = new byte[0];
        }
        return new PkgFileData(strRelease, str, bArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11((PluginFileDao) aLambdaS230S1100000_11.l1, 125)).appendJoin(new ALambdaS180S1200000_11(AppConfigParser.getPagePath(aLambdaS230S1100000_11.s0), appConfig, (PluginFileDao) aLambdaS230S1100000_11.l1, 24)).combine(AFLambdaS424S0000000_11.get$arr$(57));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        byte[] bArr = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bArr != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/plugin/");
            sb.append(((PluginFileDao) aLambdaS230S1100000_11.l1).metaInfo.getVersion());
            sb.append('/');
            return new PkgFileData(StringBuilderCache.release(sb), aLambdaS230S1100000_11.s0, bArr);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PluginSource:");
        sb2.append(((PluginFileDao) aLambdaS230S1100000_11.l1).metaInfo.LIZIZ());
        sb2.append(" not found pathFrame:");
        sb2.append(aLambdaS230S1100000_11.s0);
        sb2.append(" from pkg pluginName:");
        sb2.append(((PluginFileDao) aLambdaS230S1100000_11.l1).metaInfo.LIZIZ());
        throw new Exception(StringBuilderCache.release(sb2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        String pagePath = AppConfigParser.getPagePath(aLambdaS230S1100000_11.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pagePath);
        sb.append("-frame.js");
        String strRelease = StringBuilderCache.release(sb);
        if (BdpTrace.ENABLE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("plugin get path-frame js name:");
            sb2.append(strRelease);
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
        }
        return ((PluginFileDao) aLambdaS230S1100000_11.l1).getPkgReaderAndCached().loadFileData(strRelease).map(new ALambdaS230S1100000_11((PluginFileDao) aLambdaS230S1100000_11.l1, strRelease, 43));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Exception exc = (Exception) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (exc == null) {
            return (PluginFileDao) aLambdaS230S1100000_11.l1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshPkg plugin:");
        sb.append(aLambdaS230S1100000_11.s0);
        sb.append(" error:");
        sb.append(Log.getStackTraceString(exc));
        String strRelease = StringBuilderCache.release(sb);
        BdpLogger.e("important_key_log", strRelease);
        throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, strRelease, exc, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        PluginMetaInfo pluginMetaInfoLIZJ = PluginFileManager.LIZJ(aLambdaS230S1100000_11.s0);
        if (pluginMetaInfoLIZJ != null) {
            Context context = (Context) aLambdaS230S1100000_11.l1;
            if (pluginMetaInfoLIZJ.LIZJ() >= fileDao.metaInfo.LIZJ()) {
                return PluginFileManager.LIZ(pluginMetaInfoLIZJ, context);
            }
        }
        return new C471900IVt(fileDao).waitDecoderFinish().map(new ALambdaS230S1100000_11(aLambdaS230S1100000_11.s0, fileDao, 47));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshPkg error:");
        sb.append(Log.getStackTraceString(it));
        BdpLogger.e("important_key_log", StringBuilderCache.release(sb));
        InterfaceC471810IVk interfaceC471810IVk = (InterfaceC471810IVk) aLambdaS230S1100000_11.l1;
        if (interfaceC471810IVk != null) {
            String str = aLambdaS230S1100000_11.s0;
            String message = it.getMessage();
            if (message == null) {
                message = "";
            }
            interfaceC471810IVk.onRefreshError(str, message);
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).LIZIZ(Status.DESTROYED)) {
            BdpLogger.w("SensitiveManager", "Status is DESTROYED! Throw cancel in task:", aLambdaS230S1100000_11.s0);
            map.canceled();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS230S1100000_11.s0);
        sb.append(": start");
        BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb));
        String[] strArrLJII = ((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).LJII();
        if (strArrLJII != null && strArrLJII.length != 0) {
            SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS230S1100000_11.l1;
            if (sensitiveServiceImpl.LJIIJJI(sensitiveServiceImpl.LJI().LIZLLL)) {
                return strArrLJII;
            }
        }
        C0JOR c0jorLJI = ((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).LJI();
        c0jorLJI.LJ = "";
        c0jorLJI.LIZLLL = "";
        ((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).LJIILL();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        ArrayList arrayList = new ArrayList();
        String str = aLambdaS230S1100000_11.s0;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            arrayList.add(new TextToDetect(SensitiveTextFrom.PAGE, aLambdaS230S1100000_11.s0));
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (true ^ arrayList.isEmpty()) {
            return ((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).loadServiceIfNeed().map(new ALambdaS331S0300000_11(arrayList, (ArrayList<TextToDetect>) aLambdaS230S1100000_11.l1, (SensitiveServiceImpl) booleanRef, (Ref.BooleanRef) 21));
        }
        return Chain.Companion.simple(Boolean.valueOf(booleanRef.element));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).LIZIZ(Status.DESTROYED) || ((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).LJIIIIZZ().isReady()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Status is ");
            sb.append(((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).h);
            sb.append(". Throw cancel in task: ");
            sb.append(aLambdaS230S1100000_11.s0);
            BdpLogger.w("SensitiveManager", StringBuilderCache.release(sb));
            map.canceled();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS230S1100000_11.s0);
        sb.append(": start");
        BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb));
        SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS230S1100000_11.l1;
        AbsSecurityRequester absSecurityRequester = sensitiveServiceImpl.c;
        Object value = sensitiveServiceImpl.f7427m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-deviceInfo>(...)");
        return absSecurityRequester.LIZ(new C479650Iki(new C479640Ikh((JSONObject) value, ((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).getWordFileInfo())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).LIZIZ(Status.DESTROYED)) {
            BdpLogger.w("SensitiveManager", "Status is DESTROYED! Throw cancel in task:", aLambdaS230S1100000_11.s0);
            map.canceled();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS230S1100000_11.s0);
        sb.append(": start");
        BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb));
        return ((SensitiveServiceImpl) aLambdaS230S1100000_11.l1).LJI().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        JscLoader jscLoader;
        Chain<JsLoaderBase.AsyncLoadData> chainAsyncLoadPkgFile;
        JsLoaderBase.AsyncLoadData orNull;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        PuppetValue puppetValueSuspendChain = join.suspendChain();
        if (((ScGamePkgSourceImpl) aLambdaS230S1100000_11.l1).isWebGLEngine()) {
            JsRuntime orNull2 = ((JsRuntimeService) ((ScGamePkgSourceImpl) aLambdaS230S1100000_11.l1).getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
            if (orNull2 != null && (jscLoader = orNull2.getJscLoader()) != null && (chainAsyncLoadPkgFile = jscLoader.asyncLoadPkgFile(aLambdaS230S1100000_11.s0)) != null && (orNull = chainAsyncLoadPkgFile.getOrNull()) != null) {
                puppetValueSuspendChain.resume(orNull);
            }
        } else {
            puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(null, null, new IOException("native type can not use asyncLoadPkgFile")));
        }
        return Chain.Companion.simple(puppetValueSuspendChain.suspend(30L, TimeUnit.SECONDS));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        JscLoader jscLoader;
        Chain<JsLoaderBase.AsyncLoadData> chainAsyncLoadUrl;
        JsLoaderBase.AsyncLoadData orNull;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        PuppetValue puppetValueSuspendChain = join.suspendChain();
        if (((ScGamePkgSourceImpl) aLambdaS230S1100000_11.l1).isWebGLEngine()) {
            JsRuntime orNull2 = ((JsRuntimeService) ((ScGamePkgSourceImpl) aLambdaS230S1100000_11.l1).getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
            if (orNull2 != null && (jscLoader = orNull2.getJscLoader()) != null && (chainAsyncLoadUrl = jscLoader.asyncLoadUrl(aLambdaS230S1100000_11.s0)) != null && (orNull = chainAsyncLoadUrl.getOrNull()) != null) {
                puppetValueSuspendChain.resume(orNull);
            }
        } else {
            puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(null, null, new IOException("native type can not use")));
        }
        return Chain.Companion.simple(puppetValueSuspendChain.suspend());
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        BdpPreloadTimelineUtil.preStartNextContext(aLambdaS230S1100000_11.s0);
        MiniGamePreload.preloadApplySettings();
        MiniGamePreload.preloadChildProcess(null, null, (PreloadEntryType.StartNextContext) aLambdaS230S1100000_11.l1, true, aLambdaS230S1100000_11.s0);
        BdpLogger.i("MiniGamePreload", "miniapp startActivity with preload process...");
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        MiniGameUserDirTransferManager.LIZJ(hostApplication);
        WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
        Application hostApplication2 = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication2, "getHostApplication()");
        webGLUserDirTransferManager.getClass();
        WebGLUserDirTransferManager.LJ(hostApplication2);
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        BdpLogger.i(UnityWebGLResLoader.TAG, "preload js core call");
        return ((BdpUnityGameSdkService) BdpManager.getInst().getService(BdpUnityGameSdkService.class)).loadUnityGameScript(C480980Imr.LIZIZ(StarkWebGLPaths.INSTANCE.getJsCoreDir(), aLambdaS230S1100000_11.s0), (TMGRuntime) aLambdaS230S1100000_11.l1, AFLambdaS307S0000000_11.get$arr$(285));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws UnityWebGLErrorEvent {
        Flow join = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strDownloadFiles = UnityWebGLResLoader.downloadFiles(UnityWebGLResLoader.INSTANCE, (List) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0, AFLambdaS307S0000000_11.get$arr$(286), null, AFLambdaS473S0000000_11.get$arr$(12));
        String str = UnityWebGLResLoader.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download over: ");
        sb.append(strDownloadFiles);
        sb.append(",ts: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(strDownloadFiles)) {
            return Chain.Companion.simple(it);
        }
        Intrinsics.checkNotNull(strDownloadFiles);
        throw new UnityWebGLErrorEvent(strDownloadFiles, LaunchSchedulerListener.UCResult.WebGLPackageDownloadFailed);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (UnityWebGLResComm.DownloadFileTask downloadFileTask : (List) aLambdaS230S1100000_11.l1) {
            linkedHashMap.put(downloadFileTask.getFileInfo().getFilename(), downloadFileTask.getFileInfo().getMd5());
        }
        UnityWebGLResComm unityWebGLResComm = UnityWebGLResComm.INSTANCE;
        unityWebGLResComm.writeDownloadCacheInfo(unityWebGLResComm.newJsCoreCacheHashPath(), linkedHashMap);
        C491680J9v.LIZLLL(new File(aLambdaS230S1100000_11.s0));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        JSONObject jSONObject = (JSONObject) ((Ref.ObjectRef) aLambdaS230S1100000_11.l1).element;
        if (jSONObject == null) {
            return Boolean.FALSE;
        }
        PackageInfo[] packageInfoArr = {new XPluginPkgInfo(jSONObject, PackageInfo.Type.Debug, System.currentTimeMillis()).LIZ()};
        PuppetValue puppetValueSuspendChain = map.suspendChain();
        PluginGroup pluginGroup = new PluginGroup("", packageInfoArr);
        String str = aLambdaS230S1100000_11.s0;
        pluginGroup.prefetchPlugins(new String[]{str}, new ALambdaS136S1100000_11(str, (String) puppetValueSuspendChain, (PuppetValue<Boolean>) 2));
        return (Boolean) puppetValueSuspendChain.suspend(30L, TimeUnit.SECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String string = IOUtils.readString(MiniAppFileManager.LJFF((Context) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0).getAbsolutePath(), "utf-8");
            if (string == null || string.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return new JSONObject(string);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ap.MiniAppFileManager$getExtraJsonTask$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppFileManager", "#getExtraJsonTask error", e);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(MiniAppContext miniAppContext, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppContext;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (errorCodeEvent == null) {
            NativeNestWebViewLoadBase nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#updateArgument (loadWebPortReady success) bridgeOptAb=true openType=");
            sb.append(aLambdaS230S1100000_11.s0);
            sb.append(" pageUrl=");
            sb.append(((NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1).getMPageUrl());
            nativeNestWebViewLoadBase.logInfo(StringBuilderCache.release(sb));
            long nativeMessagePort = ((NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1).mWebView.getNativeMessagePort();
            if (((NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1).getDebugger().LIZJ()) {
                if (nativeMessagePort != 0) {
                    Unicorn.ReleaseNativePort(nativeMessagePort);
                }
                nativeMessagePort = 0;
            }
            JsRuntimeService jsRuntimeService = (JsRuntimeService) ((NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1).miniAppContext.getService(JsRuntimeService.class);
            int webViewId = ((NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1).getWebViewId();
            ByteBuffer byteBuffer = ((NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1).mWebView.stat;
            Intrinsics.checkNotNullExpressionValue(byteBuffer, "mWebView.stat");
            jsRuntimeService.notifyPageReady(webViewId, byteBuffer, nativeMessagePort);
            return errorCodeEvent;
        }
        NativeNestWebViewLoadBase nativeNestWebViewLoadBase2 = (NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#updateArgument (loadWebPortReady error) bridgeOptAb=true openType=");
        sb2.append(aLambdaS230S1100000_11.s0);
        sb2.append(" pageUrl=");
        sb2.append(((NativeNestWebViewLoadBase) aLambdaS230S1100000_11.l1).getMPageUrl());
        nativeNestWebViewLoadBase2.logError(StringBuilderCache.release(sb2), errorCodeEvent);
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws Event {
        String str;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (((NestWebView) aLambdaS230S1100000_11.l1).getMAppContext() != null) {
            NestWebView nestWebView = (NestWebView) aLambdaS230S1100000_11.l1;
            MiniAppFileDao miniAppFileDao = nestWebView.mBindFileDao;
            PageRouteParams pageRouteParams = nestWebView.routeParams;
            if (pageRouteParams != null) {
                str = pageRouteParams.url;
            } else {
                str = null;
            }
            if (miniAppFileDao != null && str != null) {
                String pluginName = PluginFileManager.getPluginName(MiniAppSources.regularPath(str));
                if (pluginName != null && pluginName.length() != 0) {
                    String strRegularPath = MiniAppSources.regularPath(aLambdaS230S1100000_11.s0);
                    byte[] fileData = miniAppFileDao.getPkgReaderAndCached(miniAppFileDao.getPkgInfoDependByFilePath(strRegularPath)).getFileData(strRegularPath);
                    if (fileData != null) {
                        return ((NestWebView) aLambdaS230S1100000_11.l1).waitPathFrameReady().map(new ALambdaS180S1200000_11((NestWebView) aLambdaS230S1100000_11.l1, strRegularPath, fileData, 54));
                    }
                    throw new Event("can not found file.");
                }
                throw new Event("only plugin web page can use loadScript!");
            }
            throw new Event("you must bind fileDao and pagePath first!");
        }
        throw new Event("you must bind appContext!");
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow map = (Flow) obj;
        Pair fileDaoAndConfig = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDaoAndConfig, "fileDaoAndConfig");
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) fileDaoAndConfig.getFirst();
        AppConfig appConfig = (AppConfig) fileDaoAndConfig.getSecond();
        String cleanPath = PageUtil.getCleanPath(aLambdaS230S1100000_11.s0);
        Object value = appConfig.LJIILJJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-preloadRuleMap>(...)");
        PreloadRuleItem preloadRuleItem = (PreloadRuleItem) ((Map) value).get(cleanPath);
        if (preloadRuleItem != null) {
            Object value2 = preloadRuleItem.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "<get-packages>(...)");
            List list = (List) value2;
            if (((Boolean) preloadRuleItem.LIZIZ.getValue()).booleanValue() && NetStateManager.getLatestNetworkType(((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).getAppContext().getApplicationContext()) != NetStateManager.NetworkType.WIFI) {
                String str = ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appId:");
                sb.append(((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).getAppContext().getAppInfo().getAppId());
                sb.append(" cp_preload_block, not wifi");
                BdpLogger.i(str, StringBuilderCache.release(sb), cleanPath);
                throw new CancelEvent("Canceled");
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strMatchRoot = ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).matchRoot(appConfig, (String) it.next());
                if (strMatchRoot != null) {
                    for (MiniAppPkgInfo miniAppPkgInfo : miniAppFileDao.getPkgInfoDependByPageUrl(strMatchRoot)) {
                        arrayList.add(miniAppPkgInfo);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(miniAppFileDao.getPkgReaderAndCached((MiniAppPkgInfo) it2.next()));
            }
            return arrayList2;
        }
        throw new CancelEvent("Canceled");
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fd = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fd, "fd");
        PluginManager.PluginEntry pluginEntryLJIILJJIL = fd.metaInfo.LJIILJJIL(aLambdaS230S1100000_11.s0);
        if (pluginEntryLJIILJJIL != null) {
            return ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).loadXPluginServicePath(fd.metaInfo.LJIIIZ(), pluginEntryLJIILJJIL.component1()).map((MiniAppPkgSourcesImpl$loadPageDependAllAppService$1$1$1) new Function2<Flow, String, List<? extends String>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$loadPageDependAllAppService$1$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, String str) {
                    Flow map = flow;
                    String it = str;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return CollectionsKt__CollectionsJVMKt.listOf(it);
                }
            });
        }
        String pluginName = PluginFileManager.getPluginName(aLambdaS230S1100000_11.s0);
        if (pluginName != null) {
            return ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).loadPluginFileDao(pluginName).join(AFLambdaS424S0000000_11.get$arr$(43)).map((MiniAppPkgSourcesImpl$loadPageDependAllAppService$1$3) new Function2<Flow, String, List<? extends String>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$loadPageDependAllAppService$1$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, String str) {
                    Flow map = flow;
                    String it = str;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return CollectionsKt__CollectionsKt.arrayListOf(it);
                }
            });
        }
        String pagePath = AppConfigParser.getPagePath(aLambdaS230S1100000_11.s0);
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS180S1200000_11(fd, aLambdaS230S1100000_11.s0, (MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1, 19)).appendJoin(new ALambdaS51S2200000_11(fd, aLambdaS230S1100000_11.s0, pagePath, (MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1, 3)).appendJoin(new ALambdaS51S2200000_11(fd, aLambdaS230S1100000_11.s0, pagePath, (MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1, 4)).combine(AFLambdaS424S0000000_11.get$arr$(44));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        String str;
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        PluginManager.PluginEntry pluginEntryLJIILJJIL = fileDao.metaInfo.LJIILJJIL(aLambdaS230S1100000_11.s0);
        if (pluginEntryLJIILJJIL != null && ((Map) fileDao.metaInfo.LJJJJJ.getValue()).get(pluginEntryLJIILJJIL.id) != null) {
            return ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).loadXPluginServicePath(fileDao.metaInfo.LJIIIZ(), pluginEntryLJIILJJIL.id);
        }
        String pluginName = PluginFileManager.getPluginName(aLambdaS230S1100000_11.s0);
        if (pluginName != null) {
            MiniAppPkgSourcesImpl miniAppPkgSourcesImpl = (MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1;
            return miniAppPkgSourcesImpl.loadPluginFileDao(pluginName).join(new ALambdaS948S0100000_11(miniAppPkgSourcesImpl, 112));
        }
        MiniAppPkgInfo miniAppPkgInfo = fileDao.getPkgInfoDependByPageUrl(aLambdaS230S1100000_11.s0)[0];
        PkgReader pkgReaderAndCached = fileDao.getPkgReaderAndCached(miniAppPkgInfo);
        ((MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1).notifyV8LoadPkg(pkgReaderAndCached);
        String strRelease = "app-service.js";
        if (!miniAppPkgInfo.isMain) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(miniAppPkgInfo.root);
            sb.append("app-service.js");
            strRelease = StringBuilderCache.release(sb);
        }
        MiniAppPkgSourcesImpl miniAppPkgSourcesImpl2 = (MiniAppPkgSourcesImpl) aLambdaS230S1100000_11.l1;
        if (miniAppPkgInfo.isMain) {
            str = "__APP__";
        } else {
            str = miniAppPkgInfo.root;
        }
        miniAppPkgSourcesImpl2.savePackageNameToFlow(join, str);
        if (pkgReaderAndCached.LJII != null) {
            return Chain.Companion.simple(strRelease);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        if (Intrinsics.areEqual(pkgReaderAndCached.getSourceType(), PkgSourceType.Local.INSTANCE)) {
            chainCreate.postOnCPU();
        } else {
            chainCreate.postOnIO();
        }
        return chainCreate.map(new ALambdaS230S1100000_11(pkgReaderAndCached, strRelease, 29));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(aLambdaS230S1100000_11.s0, BdpFromSource.security);
        builder.dyeTagType(Boolean.FALSE);
        builder.requestLibType(BdpRequestType.PURETTNET);
        builder.get();
        BdpNetRequest bdpNetRequestBuild = builder.build();
        BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
        Application applicationContext = ((MiniAppContext) aLambdaS230S1100000_11.l1).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext");
        BdpNetResponse bdpNetResponseExecute = companion.with(applicationContext).newCall(bdpNetRequestBuild).execute();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("图片下载 ");
        sb.append(bdpNetResponseExecute.isSuccessful());
        sb.append(' ');
        BdpLogger.i("SecurityImageTaskManager", StringBuilderCache.release(sb));
        if (bdpNetResponseExecute.isSuccessful()) {
            byte[] bArrBytes = bdpNetResponseExecute.bytes();
            if (bArrBytes == null || bArrBytes.length == 0) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrBytes, 0, bArrBytes.length);
        }
        C475360Idn c475360Idn = new C475360Idn(SensitiveErrorCode.IMG_DOWNLOAD_ERROR, bdpNetResponseExecute.getMessage(), null);
        String str = c475360Idn.b;
        Intrinsics.checkNotNull(str);
        throw new ErrorCodeEvent(c475360Idn, str, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        String str = (String) param.data;
        Uri.Builder builderBuildUpon = Uri.parse(((FestivalGuideHelper) aLambdaS230S1100000_11.l1).getCenterLink()).buildUpon();
        builderBuildUpon.appendQueryParameter("open_id", str);
        builderBuildUpon.appendQueryParameter("host_id", aLambdaS230S1100000_11.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
        sb.append("://webview?url=");
        sb.append(Uri.encode(builderBuildUpon.build().toString()));
        String strRelease = StringBuilderCache.release(sb);
        C490470J5e c490470J5e = new C490470J5e();
        c490470J5e.LIZLLL = 0;
        if (((FestivalGuideHelper) aLambdaS230S1100000_11.l1).getContext().getCurrentActivity() != null) {
            FestivalGuideHelper festivalGuideHelper = (FestivalGuideHelper) aLambdaS230S1100000_11.l1;
            BdpAppContext context = festivalGuideHelper.getContext();
            Activity currentActivity = festivalGuideHelper.getContext().getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            C491450J8y.LJIIIZ(context, currentActivity, strRelease, c490470J5e);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        String strRelease;
        byte[] bArr;
        String strLIZIZ;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(aLambdaS230S1100000_11.s0, "/", false, 2, null)) {
                strLIZIZ = aLambdaS230S1100000_11.s0;
            } else {
                strLIZIZ = C480980Imr.LIZIZ(StarkWebGLPaths.INSTANCE.getPackageDir(((StarkJsLoader) aLambdaS230S1100000_11.l1).getAppId(), ((StarkJsLoader) aLambdaS230S1100000_11.l1).getVersionType(), ((StarkJsLoader) aLambdaS230S1100000_11.l1).getVersion()), aLambdaS230S1100000_11.s0);
            }
            File file = new File(strLIZIZ);
            BdpLogger.d(StarkJsLoader.TAG, "loadFile from file ", strLIZIZ);
            if (file.exists() && file.isFile()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                bArr = new byte[(int) randomAccessFile.length()];
                randomAccessFile.readFully(bArr);
                randomAccessFile.close();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("read file ");
                sb.append(aLambdaS230S1100000_11.s0);
                sb.append(" success");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cannot read file ");
                sb2.append(aLambdaS230S1100000_11.s0);
                strRelease = StringBuilderCache.release(sb2);
                BdpLogger.e(StarkJsLoader.TAG, strRelease);
                bArr = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.web4.loa.StarkJsLoader$loadSync$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(StarkJsLoader.TAG, Log.getStackTraceString(th));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("raed file ");
            sb3.append(aLambdaS230S1100000_11.s0);
            sb3.append(" has exception ");
            sb3.append(th.getMessage());
            strRelease = StringBuilderCache.release(sb3);
            bArr = null;
        }
        return Chain.Companion.simple(new JsLoaderBase.JsData(bArr, strRelease, null, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        IAppInfo appInfo;
        String appId;
        Activity currentActivity;
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th != null) {
            if (th instanceof MiniGameLiveCastController.UnsupportedOsVersionException) {
                Application applicationContext = ((MiniGameLiveCastService) aLambdaS230S1100000_11.l1).getAppContext().getApplicationContext();
                C0JA2 c0ja2 = MiniGameLiveCastService.Companion;
                String string = applicationContext.getString(R.string.__res_0x7f115ac5);
                Intrinsics.checkNotNullExpressionValue(string, "applicationContext.getSt…t_unsupported_os_version)");
                c0ja2.getClass();
                C0JA2.LIZ(applicationContext, string);
            }
            BdpLogger.e("MiniGameLiveCastService", "投屏失败", th.getMessage());
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live cast success, appid = ");
            sb.append(aLambdaS230S1100000_11.s0);
            BdpLogger.i("MiniGameLiveCastService", StringBuilderCache.release(sb));
            if (!((MiniGameLiveCastService) aLambdaS230S1100000_11.l1).enableCameraPreview() && (currentActivity = ((MiniGameLiveCastService) aLambdaS230S1100000_11.l1).getAppContext().getCurrentActivity()) != null) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                String string2 = currentActivity.getString(R.string.__res_0x7f1159fc);
                Intrinsics.checkNotNullExpressionValue(string2, "it.getString(R.string.mi…oapp_m_live_cast_success)");
                duxToastV2.LJFF(currentActivity, new DuxToastContent.DuxToastTextContent(string2), null, new DuxToastCenterLocation(0, 0), 8000, false, false, false);
            }
            ((MiniGameLiveCastService) aLambdaS230S1100000_11.l1).createCastWidget();
            if (((MiniGameLiveCastService) aLambdaS230S1100000_11.l1).getAppContext() != null) {
                System.currentTimeMillis();
                C0JAE.LIZ = 0L;
            }
            BdpAppContext appContext = ((MiniGameLiveCastService) aLambdaS230S1100000_11.l1).getAppContext();
            if (appContext != null && (appInfo = appContext.getAppInfo()) != null && (appId = appInfo.getAppId()) != null) {
                C0JAE.LIZIZ = appId;
                BdpLogger.i("MiniGameLiveCastStateManager", "try listen live cast state");
                MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
                String appId2 = C0JAE.LIZIZ;
                C0JA4 c0ja4 = new C0JA4() { // from class: X.0JAD
                    @Override // X.C0JA4
                    public final void onLiveCastPause() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("appId = ");
                        sb2.append(C0JAE.LIZIZ);
                        sb2.append(", onLiveCastPause");
                        BdpLogger.d("MiniGameLiveCastStateManager", StringBuilderCache.release(sb2));
                        C0JAE.LIZ = System.currentTimeMillis();
                        System.currentTimeMillis();
                        MiniGameEventBridge.INSTANCE.dispatchEvent(C0JAE.LIZIZ, "on_live_biz_pause_cast", null);
                    }

                    @Override // X.C0JA4
                    public final void onLiveCastStart() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("appId = ");
                        sb2.append(C0JAE.LIZIZ);
                        sb2.append(", onLiveCastStart");
                        BdpLogger.d("MiniGameLiveCastStateManager", StringBuilderCache.release(sb2));
                    }

                    @Override // X.C0JA4
                    public final void onLiveCastResume() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("appId = ");
                        sb2.append(C0JAE.LIZIZ);
                        sb2.append(", onLiveCastResume");
                        BdpLogger.d("MiniGameLiveCastStateManager", StringBuilderCache.release(sb2));
                        MiniGameEventBridge.INSTANCE.dispatchEvent(C0JAE.LIZIZ, "on_live_biz_resume_cast", null);
                        BdpPool.postMain(50L, new Runnable() { // from class: X.0JAF
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                            }
                        });
                        System.currentTimeMillis();
                        if (C0JAE.LIZ > 0) {
                            System.currentTimeMillis();
                        }
                    }

                    @Override // X.C0JA4
                    public final void onLiveCastException(String errMsg) {
                        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("appId = ");
                        sb2.append(C0JAE.LIZIZ);
                        sb2.append(", onLiveCastException, errMsg = ");
                        sb2.append(errMsg);
                        BdpLogger.d("MiniGameLiveCastStateManager", StringBuilderCache.release(sb2));
                    }

                    @Override // X.C0JA4
                    public final void onLiveCastStop(String str) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("appId = ");
                        sb2.append(C0JAE.LIZIZ);
                        sb2.append(", onLiveCastStop, stopReason = ");
                        sb2.append(str);
                        BdpLogger.d("MiniGameLiveCastStateManager", StringBuilderCache.release(sb2));
                        MiniGameLiveCastController miniGameLiveCastController2 = MiniGameLiveCastController.LIZ;
                        String appId3 = C0JAE.LIZIZ;
                        synchronized (miniGameLiveCastController2) {
                            Intrinsics.checkNotNullParameter(appId3, "appId");
                            Intrinsics.checkNotNullParameter(this, "listener");
                            MiniGameLiveCastWrapper miniGameLiveCastWrapper = MiniGameLiveCastController.LIZIZ.get(appId3);
                            if (miniGameLiveCastWrapper != null) {
                                miniGameLiveCastWrapper.LJII.remove(this);
                            }
                        }
                    }
                };
                synchronized (miniGameLiveCastController) {
                    Intrinsics.checkNotNullParameter(appId2, "appId");
                    MiniGameLiveCastWrapper miniGameLiveCastWrapper = MiniGameLiveCastController.LIZIZ.get(appId2);
                    if (miniGameLiveCastWrapper != null) {
                        miniGameLiveCastWrapper.LJII.addIfAbsent(c0ja4);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Object next;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        AppConfig appConfig = ((MiniAppFileDao) aLambdaS230S1100000_11.l1).LIZIZ;
        if (appConfig == null) {
            Iterator<T> it = MiniAppSources.getPkgInfoDependByPageUrl(MiniAppSources.regularPath(aLambdaS230S1100000_11.s0), (MiniAppFileDao) aLambdaS230S1100000_11.l1).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    MiniAppPkgInfo miniAppPkgInfo = (MiniAppPkgInfo) next;
                    if (miniAppPkgInfo.isMain || miniAppPkgInfo.isIndependent()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MiniAppPkgInfo miniAppPkgInfo2 = (MiniAppPkgInfo) next;
            if (miniAppPkgInfo2 != null) {
                String strRelease = "app-config.json";
                if (miniAppPkgInfo2.isIndependent()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(miniAppPkgInfo2.root);
                    sb.append("app-config.json");
                    strRelease = StringBuilderCache.release(sb);
                }
                byte[] fileData = ((MiniAppFileDao) aLambdaS230S1100000_11.l1).getPkgReaderAndCached(miniAppPkgInfo2).getFileData(strRelease);
                if (fileData != null) {
                    map.put("PARSE_JSON_BEGIN_TS", Long.valueOf(System.currentTimeMillis()));
                    map.put("PARSE_JSON_BEGIN_CPU_TIME", Long.valueOf(SystemClock.elapsedRealtime()));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AppConfig appConfigLJFF = AppConfigParser.LJFF(new String(fileData, Charsets.UTF_8), ((MiniAppFileDao) aLambdaS230S1100000_11.l1).metaInfo);
                    appConfigLJFF.LIZJ = jCurrentTimeMillis;
                    appConfigLJFF.LIZLLL = System.currentTimeMillis();
                    map.put("PARSE_JSON_END_TS", Long.valueOf(System.currentTimeMillis()));
                    map.put("PARSE_JSON_END_CPU_TIME", Long.valueOf(SystemClock.elapsedRealtime()));
                    BdpPool.execute(new ALambdaS536S0200000_11(appConfigLJFF, (MiniAppFileDao) aLambdaS230S1100000_11.l1, 19));
                    ((MiniAppFileDao) aLambdaS230S1100000_11.l1).LIZIZ = appConfigLJFF;
                    return appConfigLJFF;
                }
                throw new ErrorCodeEvent(ErrorCode.MAIN.CAN_NOT_FOUND_MINI_APP_CONFIG, "can not found mini app config data", null, null);
            }
            throw new ErrorCodeEvent(ErrorCode.MAIN.CAN_NOT_FOUND_MINI_APP_CONFIG, "can not found mini app config pkgInfo", null, null);
        }
        return appConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsLoaderBase.JsData jsData = (JsLoaderBase.JsData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(jsData, "jsData");
        byte[] bArr = jsData.data;
        if (bArr != null) {
            return new JsLoaderBase.AsyncLoadData(bArr, null, null);
        }
        PkgReader orNull = ((JsLoaderBase) aLambdaS230S1100000_11.l1).loadPkgReader(aLambdaS230S1100000_11.s0).getOrNull();
        if (orNull != null && orNull.findFileSync(aLambdaS230S1100000_11.s0) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to read file: ");
            sb.append(aLambdaS230S1100000_11.s0);
            return new JsLoaderBase.AsyncLoadData(null, null, new IOException(StringBuilderCache.release(sb)));
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("JsLoaderBase", "loadFile from file ", aLambdaS230S1100000_11.s0);
        }
        File file = new File(PathUtil.toRealPath(((JsLoaderBase) aLambdaS230S1100000_11.l1).getContext(), ((JsLoaderBase) aLambdaS230S1100000_11.l1).getMiniFileDao().metaInfo, aLambdaS230S1100000_11.s0));
        if (file.exists() && file.isFile()) {
            return new JsLoaderBase.AsyncLoadData(null, file, null);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("File not exist: ");
        sb2.append(aLambdaS230S1100000_11.s0);
        return new JsLoaderBase.AsyncLoadData(null, null, new IOException(StringBuilderCache.release(sb2)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(AbsPkgSource absPkgSource, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = absPkgSource;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JSONObject jSONObject = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        long jLastModified = -1;
        if (jSONObject != null) {
            long jOptLong = jSONObject.optLong("last_startup_time", -1L);
            if (jOptLong > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get startUpTime of ");
                sb.append(aLambdaS230S1100000_11.s0);
                sb.append(" startUpTime = ");
                sb.append(jOptLong);
                BdpLogger.i("MiniAppFileManager", StringBuilderCache.release(sb));
                return Long.valueOf(jOptLong);
            }
            long jOptLong2 = jSONObject.optLong("pkg_update_time", -1L);
            if (jOptLong2 > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get pkgUpdateTime of ");
                sb2.append(aLambdaS230S1100000_11.s0);
                BdpLogger.i("MiniAppFileManager", StringBuilderCache.release(sb2));
                return Long.valueOf(jOptLong2);
            }
            if (((BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)).getGameTechType(SchemaChecker.getTechTypeFromAppId(aLambdaS230S1100000_11.s0), aLambdaS230S1100000_11.s0) != 7) {
                long jLIZLLL = MiniAppFileManager.LIZLLL((Context) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0);
                if (jLIZLLL > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("maxVersionCode of ");
                    sb3.append(aLambdaS230S1100000_11.s0);
                    sb3.append(" is ");
                    sb3.append(jLIZLLL);
                    BdpLogger.i("MiniAppFileManager", StringBuilderCache.release(sb3));
                    File[] fileArrListFiles = MiniAppFileManager.getAppVerDir((Context) aLambdaS230S1100000_11.l1, aLambdaS230S1100000_11.s0, jLIZLLL, RequestType.normal).listFiles();
                    if (fileArrListFiles != null) {
                        ArrayList arrayList = new ArrayList();
                        for (File file : fileArrListFiles) {
                            String name = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "it.name");
                            if (StringsKt__StringsJVMKt.endsWith$default(name, ".pkg", false, 2, null)) {
                                arrayList.add(file);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            File file2 = (File) it.next();
                            if (file2.lastModified() > jLastModified) {
                                jLastModified = file2.lastModified();
                            }
                        }
                    }
                    return Long.valueOf(jLastModified);
                }
            } else {
                return Long.valueOf(((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).getLatestPkgUpdateTime(aLambdaS230S1100000_11.s0));
            }
        }
        return -1L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws InterruptedException {
        boolean z;
        Object objCreateFailure;
        boolean z2;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
        String str = aLambdaS230S1100000_11.s0;
        webGLUserDirTransferManager.getClass();
        LinkedBlockingDeque<C483450Iqq> linkedBlockingDeque = WebGLUserDirTransferManager.LIZLLL;
        if ((linkedBlockingDeque instanceof Collection) && linkedBlockingDeque.isEmpty()) {
            z = false;
        } else {
            Iterator<C483450Iqq> it = linkedBlockingDeque.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZ, str)) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (z) {
            ConcurrentHashMap<String, C483450Iqq> concurrentHashMap = WebGLUserDirTransferManager.LIZJ;
            C483450Iqq c483450Iqq = concurrentHashMap.get(aLambdaS230S1100000_11.s0);
            if (c483450Iqq != null && c483450Iqq.LIZJ.get() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appId ");
                sb.append(aLambdaS230S1100000_11.s0);
                sb.append(" wait for complete");
                BdpLogger.i("WebGLUserDirTransferManager", StringBuilderCache.release(sb));
            } else {
                LinkedBlockingDeque<C483450Iqq> linkedBlockingDeque2 = WebGLUserDirTransferManager.LIZLLL;
                linkedBlockingDeque2.remove(concurrentHashMap.get(aLambdaS230S1100000_11.s0));
                linkedBlockingDeque2.addFirst(concurrentHashMap.get(aLambdaS230S1100000_11.s0));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("appId ");
                sb2.append(aLambdaS230S1100000_11.s0);
                sb2.append(" is already in queue, move to first");
                BdpLogger.i("WebGLUserDirTransferManager", StringBuilderCache.release(sb2));
            }
            C483450Iqq c483450Iqq2 = concurrentHashMap.get(aLambdaS230S1100000_11.s0);
            if (c483450Iqq2 != null) {
                try {
                    c483450Iqq2.LIZLLL.await();
                    c483450Iqq2.LIZJ.get();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.tra.WebGLUserDirTransferManager$TransferTask", "waitForTransferComplete", "java/lang/InterruptedException", ProfileManager.VERSION);
                    BdpLogger.e("WebGLUserDirTransferManager", "waitForTransferComplete interrupted", e);
                }
            }
        } else {
            String str2 = aLambdaS230S1100000_11.s0;
            C483450Iqq c483450Iqq3 = new C483450Iqq(str2, PathUtil.getWebGLUserForAppId((Context) aLambdaS230S1100000_11.l1, str2));
            WebGLUserDirTransferManager.LIZJ.putIfAbsent(aLambdaS230S1100000_11.s0, c483450Iqq3);
            try {
                c483450Iqq3.LIZ((Context) aLambdaS230S1100000_11.l1);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.ba.fil.tra.WebGLUserDirTransferManager$createTaskAndExecute$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("createTaskAndExecute error:");
                sb3.append(thM1869exceptionOrNullimpl.getMessage());
                BdpLogger.e("WebGLUserDirTransferManager", StringBuilderCache.release(sb3));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(PluginContext pluginContext, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = pluginContext;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS230S1100000_11 aLambdaS230S1100000_11, Object obj, Object obj2) throws JSONException {
        long fileSize;
        Object obj3;
        File[] fileArrListFiles;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        StorageEventHelper storageEventHelper = StorageEventHelper.INSTANCE;
        long j = storageEventHelper.getLastDiskReportTime((Application) aLambdaS230S1100000_11.l1).getLong("mini_app_last_report_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j > 86400000) {
            storageEventHelper.getLastDiskReportTime((Application) aLambdaS230S1100000_11.l1).edit().putLong("mini_app_last_report_time", jCurrentTimeMillis).apply();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                long fileSize2 = IOUtils.getFileSize(AppbrandConstant.getMiniAppRootDir((Application) aLambdaS230S1100000_11.l1));
                long fileSize3 = IOUtils.getFileSize(MiniAppIndustrySdkManager.LJIJJ((Application) aLambdaS230S1100000_11.l1));
                long fileSize4 = IOUtils.getFileSize(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Application) aLambdaS230S1100000_11.l1), "unisus"));
                long fileSize5 = IOUtils.getFileSize(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Application) aLambdaS230S1100000_11.l1), "bdp/settings"));
                try {
                    long fileSize6 = IOUtils.getFileSize(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Application) aLambdaS230S1100000_11.l1), "bdp/security"));
                    try {
                        long fileSize7 = IOUtils.getFileSize(MiniAppFileManager.getSharedPluginBaseDir((Application) aLambdaS230S1100000_11.l1));
                        long j2 = fileSize2 + fileSize3 + fileSize4 + fileSize5;
                        StorageEventHelper.PkgCacheInfo pkgCacheInfo = storageEventHelper.getPkgCacheInfo((Application) aLambdaS230S1100000_11.l1);
                        int appCount = pkgCacheInfo.getAppCount();
                        long appSize = pkgCacheInfo.getAppSize();
                        int gameCount = pkgCacheInfo.getGameCount();
                        long gameSize = pkgCacheInfo.getGameSize();
                        int unityGameCount = pkgCacheInfo.getUnityGameCount();
                        long unityGameSize = pkgCacheInfo.getUnityGameSize();
                        int i = appCount + gameCount + unityGameCount;
                        long j3 = appSize + gameSize + unityGameSize;
                        long userSize = storageEventHelper.getUserSize((Application) aLambdaS230S1100000_11.l1);
                        long tempSize = storageEventHelper.getTempSize((Application) aLambdaS230S1100000_11.l1);
                        long fileSize8 = IOUtils.getFileSize(PathUtil.getCookieDir((Application) aLambdaS230S1100000_11.l1));
                        long fileSize9 = IOUtils.getFileSize(PluginFileManager.getPluginBaseDir((Application) aLambdaS230S1100000_11.l1));
                        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Application) aLambdaS230S1100000_11.l1), "/keva/repo");
                        if (file.exists() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.tt.miniapp.base.storage.StorageEventHelper$getReportDiskOccupyTask$1$1
                            @Override // java.io.FileFilter
                            public final boolean accept(File file2) {
                                if (TextUtils.isEmpty(file2.getName())) {
                                    return false;
                                }
                                String name = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                                if (!StringsKt__StringsJVMKt.startsWith$default(name, "com.tt.miniapp.shared_prefs_prefix_new_tma_storage_", false, 2, null)) {
                                    return false;
                                }
                                return true;
                            }
                        })) != null) {
                            fileSize = 0;
                            for (File file2 : fileArrListFiles) {
                                fileSize += IOUtils.getFileSize(file2);
                            }
                        } else {
                            fileSize = 0;
                        }
                        long j4 = j2 + j3 + fileSize + userSize + tempSize + fileSize8 + fileSize9 + fileSize6 + fileSize7;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        final JSONObject jSONObject = new JSONObject();
                        jSONObject.put("from", aLambdaS230S1100000_11.s0);
                        jSONObject.put("static_size", j2);
                        jSONObject.put("pkg_size", j3);
                        jSONObject.put("pkg_size_app", appSize);
                        jSONObject.put("pkg_size_game", gameSize);
                        jSONObject.put("pkg_size_unity_game", unityGameSize);
                        jSONObject.put("pkg_count", i);
                        jSONObject.put("pkg_count_app", appCount);
                        jSONObject.put("pkg_count_app_predownload", pkgCacheInfo.getAppPreDownloadCount());
                        jSONObject.put("pkg_count_app_launch", pkgCacheInfo.getAppLaunchCount());
                        jSONObject.put("pkg_count_game", gameCount);
                        jSONObject.put("pkg_count_game_predownload", pkgCacheInfo.getGamePreDownloadCount());
                        jSONObject.put("pkg_count_game_launch", pkgCacheInfo.getGameLaunchCount());
                        jSONObject.put("pkg_count_unity_game", unityGameCount);
                        jSONObject.put("pkg_count_unity_game_predownload", pkgCacheInfo.getUnityGamePreDownloadCount());
                        jSONObject.put("pkg_count_unity_game_launch", pkgCacheInfo.getUnityGameLaunchCount());
                        String str = "0";
                        if (!pkgCacheInfo.isPreDownloadPkgLimit()) {
                            obj3 = "0";
                        } else {
                            obj3 = ProfileManager.VERSION;
                        }
                        jSONObject.put("is_pkg_predownload_limit", obj3);
                        if (pkgCacheInfo.isLaunchPkgLimit()) {
                            str = ProfileManager.VERSION;
                        }
                        jSONObject.put("is_pkg_launch_limit", str);
                        jSONObject.put("storage_size", fileSize);
                        jSONObject.put("user_size", userSize);
                        jSONObject.put("calculate_time", jElapsedRealtime2);
                        jSONObject.put("temp_size", tempSize);
                        jSONObject.put("cookie_size", fileSize8);
                        jSONObject.put("poi_plugin_size", fileSize9);
                        jSONObject.put("client_ai_size", fileSize6);
                        jSONObject.put("shared_plugin_size", fileSize7);
                        jSONObject.put("unused_7_ratio", Float.valueOf(pkgCacheInfo.getUnusedRatio7Days()));
                        jSONObject.put("unused_14_ratio", Float.valueOf(pkgCacheInfo.getUnusedRatio14Days()));
                        jSONObject.put("unused_7_ratio_app", Float.valueOf(pkgCacheInfo.getUnusedRatio7DaysApp()));
                        jSONObject.put("unused_14_ratio_app", Float.valueOf(pkgCacheInfo.getUnusedRatio14DaysApp()));
                        jSONObject.put("unused_7_ratio_game", Float.valueOf(pkgCacheInfo.getUnusedRatio7DaysGame()));
                        jSONObject.put("unused_14_ratio_game", Float.valueOf(pkgCacheInfo.getUnusedRatio14DaysGame()));
                        jSONObject.put("unused_7_ratio_unity_game", Float.valueOf(pkgCacheInfo.getUnusedRatio7DaysUnityGame()));
                        jSONObject.put("unused_14_ratio_unity_game", Float.valueOf(pkgCacheInfo.getUnusedRatio14DaysUnityGame()));
                        jSONObject.put("unstart_7_ratio", Float.valueOf(pkgCacheInfo.getUnStartRatio7Days()));
                        jSONObject.put("unstart_14_ratio", Float.valueOf(pkgCacheInfo.getUnStartRatio14Days()));
                        jSONObject.put("unstart_7_ratio_app", Float.valueOf(pkgCacheInfo.getUnStartRatio7DaysApp()));
                        jSONObject.put("unstart_14_ratio_app", Float.valueOf(pkgCacheInfo.getUnStartRatio14DaysApp()));
                        jSONObject.put("unstart_7_ratio_game", Float.valueOf(pkgCacheInfo.getUnStartRatio7DaysGame()));
                        jSONObject.put("unstart_14_ratio_game", Float.valueOf(pkgCacheInfo.getUnStartRatio14DaysGame()));
                        jSONObject.put("unstart_7_ratio_unity_game", Float.valueOf(pkgCacheInfo.getUnStartRatio7DaysUnityGame()));
                        jSONObject.put("unstart_14_ratio_unity_game", Float.valueOf(pkgCacheInfo.getUnStartRatio14DaysUnityGame()));
                        jSONObject.put("total_size", j4);
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("StorageEventHelper", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                        BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_storage_occupy", null, null);
                        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.base.storage.StorageEventHelper$getReportDiskOccupyTask$1$3
                            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                            public void lazyParams() {
                                addKVJsonObject(jSONObject);
                                kv("lib_version", MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr());
                                kv("miniapp_sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
                            }
                        });
                        builder.flush();
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.tt.m.ba.sto1.StorageEventHelper$getReportDiskOccupyTask$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("StorageEventHelper", e);
                        return Unit.INSTANCE;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S1100000_11(PkgReader pkgReader, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = pkgReader;
        this.s0 = str;
    }
}
