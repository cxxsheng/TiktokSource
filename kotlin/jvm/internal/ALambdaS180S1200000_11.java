package kotlin.jvm.internal;

import X.C0IXM;
import X.C0IXR;
import X.C12IK;
import X.C471770IVg;
import X.C471900IVt;
import X.C475340Idl;
import X.C475350Idm;
import X.C475360Idn;
import X.C482860Ipt;
import X.C483820IrR;
import X.C484670Iso;
import X.InterfaceC471810IVk;
import X.SharedPreferencesC490270J4k;
import X.SharedPreferencesEditorC490300J4n;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import android.webkit.URLUtil;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.ext.engine.sonic.loader.SonicLoader;
import com.byted.mgl.merge.service.api.platform.IGamePrefetchService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.GameJsCoreService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService;
import com.bytedance.bdp.app.miniapp.business.security.SecurityImageTaskManager;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextCreator;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$loadPageFrameJsList$2$3$3;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.app.PlayLetPluginAb;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.AsyncUpdateMetaCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgAbTestHelper;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.impl.common.helper.BdpAnalysisAccessFieldFilter;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.DefCallerErrorCode;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.strategy.StrategyPictureUtil;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePreload;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.OpenIdModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sonic.base.service.io.ISonicResolver;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.unicorn.V8Serializer;
import com.google.gson.Gson;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.business.route.MiniAppAppRouterServiceImpl;
import com.minigame.merge.miniapp.launchschedule.UnityGameLaunchService;
import com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.MiniAppPreload;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.jsbridge.DataBufferUtils;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.PreLaunchJsStatus;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.livecast.LiveCastStateManager;
import com.tt.miniapp.livecast.MiniAppLiveCastService;
import com.tt.miniapp.navigate2.Nav2Util;
import com.tt.miniapp.net.AppbrandCallback;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.preload.ChainPreloader;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.service.netconfig.AppbrandNetConfigService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import com.tt.miniapp.view.webcore.WebJsLoadedTimes;
import com.tt.miniapp.view.webcore.WebPageCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS62S1000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS180S1200000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(InterfaceC471810IVk interfaceC471810IVk, String str, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = interfaceC471810IVk;
        this.s0 = str;
        this.l2 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS180S1200000_11(SharedPreferencesC490270J4k sharedPreferencesC490270J4k, SharedPreferencesC490270J4k sharedPreferencesC490270J4k2, SimpleDataFetchListener<AccountService.ServerUserInfo> simpleDataFetchListener, String str) {
        super(2);
        this.$t = str;
        this.l1 = sharedPreferencesC490270J4k;
        this.l2 = sharedPreferencesC490270J4k2;
        this.s0 = simpleDataFetchListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(Application application, PreloadEntryType preloadEntryType, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = application;
        this.l2 = preloadEntryType;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(Dialog dialog, String str, Runnable runnable, int i) {
        super(2);
        this.$t = i;
        this.l1 = dialog;
        this.s0 = str;
        this.l2 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(Context context, SchemaInfo schemaInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.l2 = schemaInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(Context context, String str, MiniAppPkgCleaner.TriggerFrom triggerFrom, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = triggerFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(Context context, String str, TriggerType triggerType, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = triggerType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS180S1200000_11(Context context, Context context2, String str, Function1<? super JSONObject, ? extends JSONObject> function1) {
        super(2);
        this.$t = function1;
        this.l2 = context;
        this.s0 = context2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(AppLaunchScheduler appLaunchScheduler, SchemaInfo schemaInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = appLaunchScheduler;
        this.l1 = schemaInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(SecurityImageTaskManager securityImageTaskManager, String str, MiniAppContext miniAppContext, int i) {
        super(2);
        this.$t = i;
        this.l2 = securityImageTaskManager;
        this.s0 = str;
        this.l1 = miniAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS180S1200000_11(SecurityImageTaskManager securityImageTaskManager, SecurityImageTaskManager securityImageTaskManager2, Ref.ObjectRef<Bitmap> objectRef, String str) {
        super(2);
        this.$t = str;
        this.l2 = securityImageTaskManager;
        this.l1 = securityImageTaskManager2;
        this.s0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(MiniAppFileDao miniAppFileDao, MiniAppPkgInfo miniAppPkgInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppFileDao;
        this.l2 = miniAppPkgInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(MiniAppFileDao miniAppFileDao, String str, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppFileDao;
        this.s0 = str;
        this.l2 = miniAppPkgSourcesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(MiniAppFileDao miniAppFileDao, String str, MiniGameLaunchScheduler miniGameLaunchScheduler, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppFileDao;
        this.s0 = str;
        this.l2 = miniGameLaunchScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(BdpAppContext bdpAppContext, NestWebView nestWebView, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.l2 = nestWebView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(SchemaInfo schemaInfo, GameJsCoreService gameJsCoreService, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaInfo;
        this.l2 = gameJsCoreService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(SchemaInfo schemaInfo, JscCoreService jscCoreService, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaInfo;
        this.l2 = jscCoreService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(ISonicResolver iSonicResolver, SonicLoader sonicLoader, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = iSonicResolver;
        this.l2 = sonicLoader;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(MiniGameLaunchScheduler miniGameLaunchScheduler, SchemaInfo schemaInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = miniGameLaunchScheduler;
        this.l1 = schemaInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(UserInfoManager userInfoManager, SharedPreferencesC490270J4k sharedPreferencesC490270J4k, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = userInfoManager;
        this.l1 = sharedPreferencesC490270J4k;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(JsLoaderBase jsLoaderBase, String str, Request request, int i) {
        super(2);
        this.$t = i;
        this.l2 = jsLoaderBase;
        this.s0 = str;
        this.l1 = request;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(TMARuntime tMARuntime, MiniAppFileDao miniAppFileDao, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = tMARuntime;
        this.l1 = miniAppFileDao;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(JsWorker jsWorker, String str, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l2 = jsWorker;
        this.s0 = str;
        this.l1 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(JsWorker jsWorker, String str, JsEngine.ScopeCallback scopeCallback, int i) {
        super(2);
        this.$t = i;
        this.l2 = jsWorker;
        this.s0 = str;
        this.l1 = scopeCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(JsWorker jsWorker, String str, PreLaunchJsStatus preLaunchJsStatus, int i) {
        super(2);
        this.$t = i;
        this.l2 = jsWorker;
        this.s0 = str;
        this.l1 = preLaunchJsStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(MiniAppLiveCastService miniAppLiveCastService, String str, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l2 = miniAppLiveCastService;
        this.s0 = str;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(AppbrandViewWindowBase appbrandViewWindowBase, String str, AppbrandViewWindowBase.PkgLoadCallback pkgLoadCallback, int i) {
        super(2);
        this.$t = i;
        this.l2 = appbrandViewWindowBase;
        this.s0 = str;
        this.l1 = pkgLoadCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(ProcessType processType, SchemaInfo schemaInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = processType;
        this.l2 = schemaInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(BlankViewUtil.DetectResult detectResult, Bitmap bitmap, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = detectResult;
        this.l1 = bitmap;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(BlankViewUtil.DetectorConfig detectorConfig, String str, BlankViewUtil.DetectResult detectResult, int i) {
        super(2);
        this.$t = i;
        this.l2 = detectorConfig;
        this.s0 = str;
        this.l1 = detectResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(NestWebView nestWebView, String str, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l2 = nestWebView;
        this.s0 = str;
        this.l1 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(NestWebView nestWebView, String str, byte[] bArr, int i) {
        super(2);
        this.$t = i;
        this.l2 = nestWebView;
        this.s0 = str;
        this.l1 = bArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(WebJsFileResult webJsFileResult, NestWebView nestWebView, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = webJsFileResult;
        this.l2 = nestWebView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(String str, MiniAppFileDao miniAppFileDao, AppConfig appConfig, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = miniAppFileDao;
        this.l1 = appConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(String str, PreloadEntryType preloadEntryType, Application application, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = preloadEntryType;
        this.l1 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(String str, PluginManager.PluginEntry pluginEntry, C471770IVg[] c471770IVgArr, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = pluginEntry;
        this.l1 = c471770IVgArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(Ref.LongRef longRef, Ref.LongRef longRef2, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = longRef;
        this.l1 = longRef2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS180S1200000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<Bitmap> objectRef2, SecurityImageTaskManager securityImageTaskManager, String str) {
        super(2);
        this.$t = str;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.s0 = securityImageTaskManager;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return MiniAppMetaLoader.LIZ((Context) aLambdaS180S1200000_11.l1, aLambdaS180S1200000_11.s0, (TriggerType) aLambdaS180S1200000_11.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        return jsc.sendJsonDataToJsCore(aLambdaS180S1200000_11.s0, (JSONObject) aLambdaS180S1200000_11.l1, (Function0) aLambdaS180S1200000_11.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((NestWebView) aLambdaS180S1200000_11.l2).loadPageFrame(aLambdaS180S1200000_11.s0, (MiniAppFileDao) aLambdaS180S1200000_11.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final Context context = (Context) aLambdaS180S1200000_11.l1;
        final String str = aLambdaS180S1200000_11.s0;
        final MiniAppPkgCleaner.TriggerFrom triggerFrom = (MiniAppPkgCleaner.TriggerFrom) aLambdaS180S1200000_11.l2;
        MiniAppFileManager.lockRun(context, str, new Runnable() { // from class: X.0IW4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zLIZ;
                MiniAppMetaInfo miniAppMetaInfoLIZ = MiniAppMetaLoader.LIZ(context, str, TriggerType.normal);
                if (miniAppMetaInfoLIZ == null) {
                    IOUtils.delete(MiniAppFileManager.getAppDir(context, str));
                    return;
                }
                String[] list = MiniAppFileManager.getAppDir(context, str).list();
                if (list == null) {
                    return;
                }
                MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
                MiniAppPkgCleaner.TriggerFrom triggerFrom2 = triggerFrom;
                miniAppPkgCleaner.getClass();
                if (triggerFrom2 != MiniAppPkgCleaner.TriggerFrom.SDK_INIT) {
                    zLIZ = false;
                } else {
                    Lazy lazy = PkgAbTestHelper.LIZ;
                    zLIZ = PkgAbTestHelper.LIZ(miniAppMetaInfoLIZ.LJIIIIZZ());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appId=");
                    sb.append(miniAppMetaInfoLIZ.appId);
                    sb.append(", matchCleanPkg=");
                    sb.append(zLIZ);
                    BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
                }
                for (String str2 : list) {
                    MatchResult matchResultMatchEntire = MiniAppFileManager.getAPP_VERSION_DIR_REGEX().matchEntire(str2);
                    if (matchResultMatchEntire != null) {
                        try {
                            long j = Long.parseLong(matchResultMatchEntire.getGroupValues().get(1));
                            RequestType requestTypeValueOf = RequestType.valueOf(matchResultMatchEntire.getGroupValues().get(2));
                            if (requestTypeValueOf != RequestType.normal) {
                                IOUtils.delete(MiniAppFileManager.getAppVerDir(context, str, j, requestTypeValueOf));
                            } else if (!MiniAppFileManager.getMetaFile(context, str, j, requestTypeValueOf).exists()) {
                                IOUtils.delete(MiniAppFileManager.getAppVerDir(context, str, j, requestTypeValueOf));
                            } else if (j != miniAppMetaInfoLIZ.versionCode) {
                                IOUtils.delete(MiniAppFileManager.getAppVerDir(context, str, j, requestTypeValueOf));
                            } else if (zLIZ) {
                                IOUtils.delete(MiniAppFileManager.getAppVerDir(context, str, j, requestTypeValueOf));
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.lau2.MiniAppPkgCleaner$deleteLowVerMiniApp$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#deleteLowVerMiniApp (delete error) fileName=");
                            sb2.append(str2);
                            BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb2), th);
                        }
                    }
                }
                if (((BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)).getGameTechType(SchemaChecker.getTechTypeFromAppId(str), str) != 7) {
                    return;
                }
                ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).deleteLowVerPkg(str, miniAppMetaInfoLIZ.version);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Context context = (Context) aLambdaS180S1200000_11.l2;
        final String str = aLambdaS180S1200000_11.s0;
        final Function1 function1 = (Function1) aLambdaS180S1200000_11.l1;
        MiniAppFileManager.lockRun(context, str, new Runnable() { // from class: X.0IW1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObject;
                File fileLJFF = MiniAppFileManager.LJFF(context, str);
                try {
                    String string = IOUtils.readString(fileLJFF.getAbsolutePath(), "utf-8");
                    if (string != null && string.length() != 0) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    IOUtils.writeStringToFile(MiniAppFileManager.LJFF(context, str).getAbsolutePath(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(function1.invoke(jSONObject)), "utf-8");
                    booleanRef.element = true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ap.MiniAppFileManager$updateExtraJsonTask$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#saveExtraJsonTask (write failed) appId=");
                    sb.append(str);
                    BdpLogger.e("MiniAppFileManager", StringBuilderCache.release(sb), e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLJFF);
                    booleanRef.element = false;
                }
            }
        });
        return Boolean.valueOf(booleanRef.element);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo metaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        MiniAppFileDao miniAppFileDao = new MiniAppFileDao((Context) aLambdaS180S1200000_11.l1, metaInfo);
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS180S1200000_11.l2;
        String str = aLambdaS180S1200000_11.s0;
        miniAppFileDao.schema = schemaInfo;
        LinkedHashMap<String, MiniAppFileDao> linkedHashMap = MiniAppSources.LIZJ;
        synchronized (linkedHashMap) {
            linkedHashMap.put(str, miniAppFileDao);
            MiniAppSources.LJII();
        }
        BdpPool.execute(new ALambdaS536S0200000_11(metaInfo, miniAppFileDao, 21));
        return miniAppFileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        PkgReader pkgReaderAndCached = ((MiniAppFileDao) aLambdaS180S1200000_11.l1).getPkgReaderAndCached((MiniAppPkgInfo) aLambdaS180S1200000_11.l2);
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read skeletonJs:");
            sb.append(aLambdaS180S1200000_11.s0);
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        Chain<byte[]> chainLoadFileData = pkgReaderAndCached.loadFileData(aLambdaS180S1200000_11.s0);
        final String str = aLambdaS180S1200000_11.s0;
        return chainLoadFileData.map(new Function2<Flow, byte[], Pair<? extends String, ? extends byte[]>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$loadSkeletonJs$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends byte[]> invoke(Flow flow, byte[] bArr) {
                Flow map = flow;
                byte[] bArr2 = bArr;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                if (bArr2 != null) {
                    return TuplesKt.to(str, bArr2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#loadSkeletonJs (error: data is null) jsName=");
                sb2.append(str);
                BdpLogger.e("MiniAppSources", StringBuilderCache.release(sb2));
                return null;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ((Ref.LongRef) aLambdaS180S1200000_11.l2).element = System.currentTimeMillis();
        ((Ref.LongRef) aLambdaS180S1200000_11.l1).element = SystemClock.elapsedRealtime();
        return MiniAppSources.LIZLLL(fileDao, aLambdaS180S1200000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        Chain<N> map = PluginMetaLoader.LIZ((Context) aLambdaS180S1200000_11.l1, aLambdaS180S1200000_11.s0, (TriggerType) aLambdaS180S1200000_11.l2).map(new ALambdaS948S0100000_11((Context) aLambdaS180S1200000_11.l1, 124));
        map.trace("to cached request from net fileDao");
        return map.map(new ALambdaS142S1000000_11(aLambdaS180S1200000_11.s0, 18));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginFileDao pluginFileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (pluginFileDao != null) {
            InterfaceC471810IVk interfaceC471810IVk = (InterfaceC471810IVk) aLambdaS180S1200000_11.l1;
            String str = aLambdaS180S1200000_11.s0;
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS180S1200000_11.l2;
            if (interfaceC471810IVk != null) {
                PluginFileManager pluginFileManager = PluginFileManager.LIZ;
                interfaceC471810IVk.onRefreshFinish(str, pluginFileDao, schemaInfo, new C471900IVt(pluginFileDao));
            }
        }
        return pluginFileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).init((Application) aLambdaS180S1200000_11.l1);
        MiniGamePreload.preloadApplySettings();
        return Boolean.valueOf(MiniGamePreload.preloadChildProcess(null, null, (PreloadEntryType) aLambdaS180S1200000_11.l2, true, aLambdaS180S1200000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final MiniGameLaunchScheduler miniGameLaunchScheduler = (MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2;
        map.put("__PkgLoadProcessCallback", new PkgLoadProcessCallback() { // from class: X.0IWw
            @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback
            public final void progress(long j, long j2, PkgInfo pkgInfo) {
                Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
                miniGameLaunchScheduler.LIZ().miniAppDownloadInstallProgress((int) (Math.max(0, (int) Math.min(100.0f, (j2 / j) * 100)) * 0.7d));
            }
        });
        return ((MiniAppFileDao) aLambdaS180S1200000_11.l1).getPkgReaderAndCached(((MiniAppFileDao) aLambdaS180S1200000_11.l1).getPkgInfoDependByFilePath(aLambdaS180S1200000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        BdpPreloadTimelineUtil.preStartNextContext(aLambdaS180S1200000_11.s0);
        if (MiniAppPreload.sdkPreloadInited.compareAndSet(false, true)) {
            return MiniAppPreload.getSdkInitPreloadTask((PreloadEntryType.StartNextContext) aLambdaS180S1200000_11.l1, aLambdaS180S1200000_11.s0, null, (SchemaInfo) aLambdaS180S1200000_11.l2);
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        Intrinsics.checkNotNullParameter(it, "it");
        JsWorker jsWorkerTakeJsWorker = JsRuntimeCache.takeJsWorker(((TMARuntime) aLambdaS180S1200000_11.l2).getCreateInfo().getPreloadId(), ((TMARuntime) aLambdaS180S1200000_11.l2).baseBundle);
        return jsWorkerTakeJsWorker.injectPreLaunchJs((MiniAppFileDao) aLambdaS180S1200000_11.l1, aLambdaS180S1200000_11.s0).map(new ALambdaS948S0100000_11(jsWorkerTakeJsWorker, 569));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        final JsWorker jsWorker = (JsWorker) aLambdaS180S1200000_11.l2;
        final String str = aLambdaS180S1200000_11.s0;
        return jsWorker.exeInJsc("releasePrefetch", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker$releasePrefetch$1$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) throws ErrorCodeEvent {
                try {
                    JsWorker jsWorker2 = jsWorker;
                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                    ALambdaS62S1000000_11 aLambdaS62S1000000_11 = new ALambdaS62S1000000_11(str, 8);
                    ByteBuffer byteBufferAlloc = BufferPool.alloc();
                    try {
                        V8Serializer v8Serializer = new V8Serializer(byteBufferAlloc, 1);
                        v8Serializer.value((Function1<? super ObjectSerializer, Unit>) aLambdaS62S1000000_11);
                        ByteBuffer byteBufferCrop = v8Serializer.crop();
                        if (jsWorker2.enableNativBridge) {
                            UniApp uniApp = jsWorker2.uniApp;
                            Intrinsics.checkNotNull(uniApp);
                            uniApp.sendToJSC("releasePrefetch", byteBufferCrop);
                        } else {
                            ctx.push("releasePrefetch");
                            ctx.pushSerialized(byteBufferCrop);
                            ctx.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
                        }
                    } finally {
                        BufferPool.release(byteBufferAlloc);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.jsw.JsWorker$releasePrefetch$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    throw new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CONFIG_EXECUTE_ERROR, "releasePrefetch error:", e, null);
                }
            }
        }).map(new ALambdaS587S0200000_11((PreLaunchJsStatus) aLambdaS180S1200000_11.l1, (JsWorker) aLambdaS180S1200000_11.l2, ReportExperiment.MASK_REPORT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        String startPagePath;
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        SchemaInfo schemeInfo = ((BdpAppContext) aLambdaS180S1200000_11.l1).getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (startPagePath = schemeInfo.getStartPagePath()) == null) {
            startPagePath = "";
        }
        return WebPageCache.preloadAppWeb(startPagePath, fileDao, aLambdaS180S1200000_11.s0, (PreloadEntryType) aLambdaS180S1200000_11.l2, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((Ref.ObjectRef) aLambdaS180S1200000_11.l1).element = ((SecurityImageTaskManager) aLambdaS180S1200000_11.l2).LIZ.get(aLambdaS180S1200000_11.s0);
        return (Bitmap) ((Ref.ObjectRef) aLambdaS180S1200000_11.l1).element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!((NestWebView) aLambdaS180S1200000_11.l2).hasLoadJsFile(aLambdaS180S1200000_11.s0)) {
            ((NestWebView) aLambdaS180S1200000_11.l2).addNewJsFile(aLambdaS180S1200000_11.s0);
            return new String((byte[]) aLambdaS180S1200000_11.l1, Charsets.UTF_8);
        }
        throw new Event("loadScript hasLoadJsFile");
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List<PkgFileData> list = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            NestWebView nestWebView = (NestWebView) aLambdaS180S1200000_11.l2;
            nestWebView.logInfo(nestWebView.TAG, " triggerPageFrameReady not found page frame");
        }
        ArrayList<PkgFileData> arrayListFilterCpPageFrame = ((NestWebView) aLambdaS180S1200000_11.l2).filterCpPageFrame(aLambdaS180S1200000_11.s0, (MiniAppFileDao) aLambdaS180S1200000_11.l1, list);
        if (arrayListFilterCpPageFrame.isEmpty()) {
            NestWebView nestWebView2 = (NestWebView) aLambdaS180S1200000_11.l2;
            nestWebView2.logInfo(nestWebView2.TAG, " triggerPageFrameReady eval list is empty");
        }
        return arrayListFilterCpPageFrame;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((WebJsFileResult) aLambdaS180S1200000_11.l1).fileEvalTimeMillis = System.currentTimeMillis();
        WebJsFileResult webJsFileResult = (WebJsFileResult) aLambdaS180S1200000_11.l1;
        webJsFileResult.runJsTimeMillis = webJsFileResult.fileEvalTimeMillis;
        if (Intrinsics.areEqual(((NestWebView) aLambdaS180S1200000_11.l2).getOriginalUrl(), aLambdaS180S1200000_11.s0)) {
            ((NestWebView) aLambdaS180S1200000_11.l2).reload();
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl((NestWebView) aLambdaS180S1200000_11.l2, aLambdaS180S1200000_11.s0);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        SecurityImageTaskManager securityImageTaskManager = (SecurityImageTaskManager) aLambdaS180S1200000_11.l2;
        String str = aLambdaS180S1200000_11.s0;
        MiniAppContext miniAppContext = (MiniAppContext) aLambdaS180S1200000_11.l1;
        securityImageTaskManager.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS230S1100000_11(str, miniAppContext, 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, android.graphics.Bitmap, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        ?? r4 = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (r4 != 0) {
            ((Ref.ObjectRef) aLambdaS180S1200000_11.l1).element = r4;
            ((SecurityImageTaskManager) aLambdaS180S1200000_11.l2).LIZ.put(aLambdaS180S1200000_11.s0, r4);
            return Unit.INSTANCE;
        }
        C475360Idn c475360Idn = new C475360Idn(SensitiveErrorCode.IMG_DOWNLOAD_ERROR, "图片为空", null);
        String str = c475360Idn.b;
        Intrinsics.checkNotNull(str);
        throw new ErrorCodeEvent(c475360Idn, str, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData asyncData = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(asyncData, "asyncData");
        byte[] bArr = asyncData.data;
        if (bArr != null) {
            ISonicResolver iSonicResolver = (ISonicResolver) aLambdaS180S1200000_11.l1;
            Intrinsics.checkNotNull(bArr);
            byte[] bArr2 = asyncData.data;
            Intrinsics.checkNotNull(bArr2);
            iSonicResolver.resolve(bArr, 0, bArr2.length);
        } else {
            File file = asyncData.file;
            if (file != null) {
                ISonicResolver iSonicResolver2 = (ISonicResolver) aLambdaS180S1200000_11.l1;
                Intrinsics.checkNotNull(file);
                iSonicResolver2.resolve(file);
            } else {
                IOException iOException = asyncData.err;
                if (iOException == null) {
                    iOException = new IOException("Impossible, need to check code.");
                }
                String str = ((SonicLoader) aLambdaS180S1200000_11.l2).TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load error path:");
                sb.append(aLambdaS180S1200000_11.s0);
                BdpLogger.e(str, StringBuilderCache.release(sb), iOException);
                ((ISonicResolver) aLambdaS180S1200000_11.l1).reject(iOException);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData asyncData = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(asyncData, "asyncData");
        byte[] bArr = asyncData.data;
        if (bArr != null) {
            ISonicResolver iSonicResolver = (ISonicResolver) aLambdaS180S1200000_11.l1;
            Intrinsics.checkNotNull(bArr);
            byte[] bArr2 = asyncData.data;
            Intrinsics.checkNotNull(bArr2);
            iSonicResolver.resolve(bArr, 0, bArr2.length);
        } else {
            File file = asyncData.file;
            if (file != null) {
                ISonicResolver iSonicResolver2 = (ISonicResolver) aLambdaS180S1200000_11.l1;
                Intrinsics.checkNotNull(file);
                iSonicResolver2.resolve(file);
            } else {
                IOException iOException = asyncData.err;
                if (iOException == null) {
                    iOException = new IOException("Impossible, need to check code.");
                }
                String str = ((SonicLoader) aLambdaS180S1200000_11.l2).TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadUrl error url:");
                sb.append(aLambdaS180S1200000_11.s0);
                BdpLogger.e(str, StringBuilderCache.release(sb), iOException);
                ISonicResolver iSonicResolver3 = (ISonicResolver) aLambdaS180S1200000_11.l1;
                IOException iOException2 = asyncData.err;
                if (iOException2 == null) {
                    iOException2 = new IOException("Impossible, need to check code.");
                }
                iSonicResolver3.reject(iOException2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        boolean z;
        final List list;
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        String str = aLambdaS180S1200000_11.s0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Chain.Companion companion = Chain.Companion;
            List listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList<PkgFileData>()");
            return companion.simple(listEmptyList);
        }
        PathConfig pathConfig = ((AppConfig) aLambdaS180S1200000_11.l1).getPathConfig(aLambdaS180S1200000_11.s0);
        if (pathConfig != null && (list = (List) pathConfig.LJIIJ.getValue()) != null && !list.isEmpty()) {
            return Chain.Companion.create().asList(new Function2<Flow, Object, List<? extends String>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$loadPageFrameJsList$2$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, Object obj3) {
                    Flow asList = flow;
                    Intrinsics.checkNotNullParameter(asList, "$this$asList");
                    return list;
                }
            }).eachJoin(new ALambdaS948S0100000_11((MiniAppFileDao) aLambdaS180S1200000_11.l2, 103)).map((MiniAppSources$loadPageFrameJsList$2$3$3) new Function2<Flow, List<? extends List<? extends PkgFileData>>, List<? extends PkgFileData>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$loadPageFrameJsList$2$3$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ List<? extends PkgFileData> invoke(Flow flow, List<? extends List<? extends PkgFileData>> list2) {
                    Flow map = flow;
                    List<? extends List<? extends PkgFileData>> list3 = list2;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    Intrinsics.checkNotNullParameter(list3, "list");
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((List) it.next()).iterator();
                        while (it2.hasNext()) {
                            arrayList.add(it2.next());
                        }
                    }
                    return arrayList;
                }
            });
        }
        Chain.Companion companion2 = Chain.Companion;
        List listEmptyList2 = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList2, "emptyList<PkgFileData>()");
        return companion2.simple(listEmptyList2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        List pathFrameList = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(pathFrameList, "pathFrameList");
        if (pathFrameList.size() == 1) {
            return (PkgFileData) pathFrameList.get(0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadXPlugin extend:");
        sb.append(aLambdaS180S1200000_11.s0);
        sb.append(" pluginId:");
        sb.append(((PluginManager.PluginEntry) aLambdaS180S1200000_11.l2).id);
        sb.append(" path-frame:");
        sb.append((C471770IVg[]) aLambdaS180S1200000_11.l1);
        sb.append(" errSize:");
        sb.append(pathFrameList.size());
        throw new Event(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        MiniAppFileDao fileDao = (MiniAppFileDao) aLambdaS180S1200000_11.l1;
        String startPageUrl = aLambdaS180S1200000_11.s0;
        MiniAppSources miniAppSources = MiniAppSources.INSTANCE;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(startPageUrl, "startPageUrl");
        final List<MiniAppPkgInfo> pkgInfoDependByPageUrl = MiniAppSources.getPkgInfoDependByPageUrl(MiniAppSources.regularPath(startPageUrl), fileDao);
        Iterator<T> it = pkgInfoDependByPageUrl.iterator();
        while (it.hasNext()) {
            fileDao.getPkgReaderAndCached((MiniAppPkgInfo) it.next());
        }
        if (!pkgInfoDependByPageUrl.isEmpty()) {
            return Chain.Companion.create().asList(new Function2<Flow, Object, List<? extends MiniAppPkgInfo>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$loadPageDependAllAppService$1$4$1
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
            }).eachJoin(new ALambdaS587S0200000_11((MiniAppFileDao) aLambdaS180S1200000_11.l1, (MiniAppPkgSourcesImpl) aLambdaS180S1200000_11.l2, 46));
        }
        ErrorCode.JSCORE jscore = ErrorCode.JSCORE.APP_SERVICE_READ_FAILED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page:");
        sb.append(aLambdaS180S1200000_11.s0);
        sb.append(" can not get app-service path");
        throw new ErrorCodeEvent(jscore, StringBuilderCache.release(sb), null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        AppContextManager.preloadContext(MiniGameContextCreator.Companion.getInstance(), aLambdaS180S1200000_11.s0, ((PreloadEntryType) aLambdaS180S1200000_11.l2).name, null);
        BdpPool.preStartPoolThreads();
        if (!SettingsDAO.getBoolean((Application) aLambdaS180S1200000_11.l1, true, Settings.BDP_THREAD_CONFIG, Settings.BdpThreadConfig.ENABLE_URGENT_INSERT)) {
            BdpPool.disableTriggerMainTask();
        }
        ChainPreloader.preload();
        BdpAppMonitor.setDeviceId(BdpAppInfoUtil.getInstance().getDeviceId(""));
        C12IK.LIZ((Application) aLambdaS180S1200000_11.l1);
        C483820IrR.LIZIZ().initMiniProcessMonitor(ProcessUtils.getCurProcessName((Application) aLambdaS180S1200000_11.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(aLambdaS180S1200000_11.s0);
        builder.versionType((SchemaInfo.VersionType) aLambdaS180S1200000_11.l1);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return new MiniAppMetaRequester(((MiniAppAppRouterServiceImpl) aLambdaS180S1200000_11.l2).getAppContext().getApplicationContext(), TriggerType.jump_single).requestAnyMeta(schemaInfoBuild).map(new ALambdaS948S0100000_11((MiniAppAppRouterServiceImpl) aLambdaS180S1200000_11.l2, 352));
        }
        throw new ErrorCodeEvent(ErrorCode.META.INVALID_APP_ID, "SchemaInfo is null", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ((AppLaunchScheduler) aLambdaS180S1200000_11.l2).LIZ.getLog().i("AbsLaunchScheduler", "#requestMiniAppMetaPkg (2. load fileDao success)");
        ((AppLaunchScheduler) aLambdaS180S1200000_11.l2).LIZ.getAppInfo().setMetaInfo(fileDao.metaInfo);
        ((SchemaInfo) aLambdaS180S1200000_11.l1).setFirstPageIsAnnie(Boolean.valueOf(fileDao.metaInfo.LJIIL(aLambdaS180S1200000_11.s0)));
        return fileDao;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        String string;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        OpenIdModel openIdModel = (OpenIdModel) param.data;
        if (openIdModel != null) {
            ((UserInfoManager) aLambdaS180S1200000_11.l2).setSOpenId(openIdModel.openid);
            SharedPreferencesC490270J4k sharedPreferencesC490270J4k = (SharedPreferencesC490270J4k) aLambdaS180S1200000_11.l1;
            if (sharedPreferencesC490270J4k != null) {
                String str = aLambdaS180S1200000_11.s0;
                SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4k.edit();
                sharedPreferencesEditorC490300J4n.LIZIZ(openIdModel.openid, str);
                sharedPreferencesEditorC490300J4n.apply();
            }
            return new NetResult(openIdModel.data.openid, param.headers, param.errInfo);
        }
        SharedPreferencesC490270J4k sharedPreferencesC490270J4k2 = (SharedPreferencesC490270J4k) aLambdaS180S1200000_11.l1;
        if (sharedPreferencesC490270J4k2 != null && (string = sharedPreferencesC490270J4k2.getString(aLambdaS180S1200000_11.s0, null)) != null) {
            HashMap map2 = new HashMap();
            com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
            return new NetResult(string, map2, new ErrorInfo(errorCode.code, errorCode.msg));
        }
        return new NetResult(null, param.headers, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(aLambdaS180S1200000_11.s0);
        builder.versionType((SchemaInfo.VersionType) aLambdaS180S1200000_11.l1);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return new MiniAppMetaRequester(((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS180S1200000_11.l2).getAppContext().getApplicationContext(), TriggerType.jump_single).requestAnyMeta(schemaInfoBuild).map(new ALambdaS948S0100000_11((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS180S1200000_11.l2, 516));
        }
        throw new ErrorCodeEvent(ErrorCode.META.INVALID_APP_ID, "SchemaInfo is null", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws Event {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((TMARuntime) aLambdaS180S1200000_11.l2).getBindFileDao() == null) {
            if (PluginManager.getPreloadDependPlugins()) {
                return MiniAppSources.LIZIZ((MiniAppFileDao) aLambdaS180S1200000_11.l1, aLambdaS180S1200000_11.s0).asList(new ALambdaS948S0100000_11((MiniAppFileDao) aLambdaS180S1200000_11.l1, 534)).eachJoin(new ALambdaS587S0200000_11((TMARuntime) aLambdaS180S1200000_11.l2, (MiniAppFileDao) aLambdaS180S1200000_11.l1, 213));
            }
            throw new Event("#preloadXPlugin is disable!");
        }
        throw new Event("#preloadXPlugin is canceled, fileDao not null");
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (((SchemaInfo) aLambdaS180S1200000_11.l1).getTechType() != 16 && ((SchemaInfo) aLambdaS180S1200000_11.l1).getTechType() != 2) {
            JscCoreService jscCoreService = (JscCoreService) aLambdaS180S1200000_11.l2;
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "_appLaunchData start");
            Chain<AppConfig> chainLoadAppConfig = ((AbsPkgSource) ((JscCoreService) aLambdaS180S1200000_11.l2).getAppContext().getService(AbsPkgSource.class)).loadAppConfig(aLambdaS180S1200000_11.s0);
            chainLoadAppConfig.trace("prepare app launch path and query");
            return chainLoadAppConfig.map(new ALambdaS230S1100000_11((JscCoreService) aLambdaS180S1200000_11.l2, aLambdaS180S1200000_11.s0, 101));
        }
        Chain.Companion companion = Chain.Companion;
        JSONObject query = ((SchemaInfo) aLambdaS180S1200000_11.l1).getQuery();
        if (query == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(query)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        return companion.simple(TuplesKt.to("", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        PreLaunchJsStatus preLaunchJsStatus = ((JsWorker) aLambdaS180S1200000_11.l2).getPreLaunchJsStatus(aLambdaS180S1200000_11.s0);
        if (preLaunchJsStatus != null && preLaunchJsStatus.getStatus().compareTo(PreLaunchJsStatus.Status.Create.INSTANCE) > 0) {
            return Chain.Companion.simple(preLaunchJsStatus.getInjectError());
        }
        PreLaunchJsStatus preLaunchJsStatus2 = new PreLaunchJsStatus((MiniAppFileDao) aLambdaS180S1200000_11.l1);
        return Chain.Companion.create().join(new ALambdaS109S1300000_11((MiniAppFileDao) aLambdaS180S1200000_11.l1, aLambdaS180S1200000_11.s0, (JsWorker) aLambdaS180S1200000_11.l2, preLaunchJsStatus2, 12)).certain(new ALambdaS632S0200000_11(preLaunchJsStatus2, (JsWorker) aLambdaS180S1200000_11.l2, 10)).join(new ALambdaS948S0100000_11((JsWorker) aLambdaS180S1200000_11.l2, 571));
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th != null) {
            BdpLogger.e("LiveCast_Service", "结束投屏失败", th.getMessage());
            Dialog dialog = (Dialog) aLambdaS180S1200000_11.l1;
            if (dialog != null) {
                dialog.dismiss();
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("real stop cast, stop reason: ");
            sb.append(aLambdaS180S1200000_11.s0);
            BdpLogger.i("LiveCast_Service", StringBuilderCache.release(sb));
            Dialog dialog2 = (Dialog) aLambdaS180S1200000_11.l1;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
        }
        Runnable runnable = (Runnable) aLambdaS180S1200000_11.l2;
        if (runnable != null) {
            runnable.run();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        map.put(AppbrandViewWindowBase.PAGE_TASK_STATUS, 2);
        BdpAppContextLogger log = ((AppbrandViewWindowBase) aLambdaS180S1200000_11.l2).getMApp().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#loadPageTasks success routeId=");
        sb.append(aLambdaS180S1200000_11.s0);
        log.i("AppbrandViewWindowBase", StringBuilderCache.release(sb));
        ((AppbrandViewWindowBase.PkgLoadCallback) aLambdaS180S1200000_11.l1).onLoadPkgSuccess();
        ((AppbrandViewWindowBase) aLambdaS180S1200000_11.l2).hidePageLoadingView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        boolean z;
        Flow join = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!((BlankViewUtil.DetectorConfig) aLambdaS180S1200000_11.l2).getInteractiveBlankUploadEnabled() && !((BlankViewUtil.DetectorConfig) aLambdaS180S1200000_11.l2).getInteractivePartialUploadEnabled()) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("存在异常问题，是否需要上传截图文件: ");
        sb.append(z);
        BdpLogger.i("BlankUtil", StringBuilderCache.release(sb));
        if (z) {
            return BlankViewUtil.INSTANCE.uploadImageByImageX(aLambdaS180S1200000_11.s0, bitmap, (BlankViewUtil.DetectResult) aLambdaS180S1200000_11.l1);
        }
        return Chain.Companion.simple((BlankViewUtil.DetectResult) aLambdaS180S1200000_11.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        List<PkgFileData> list = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(list, "list");
        if (((NestWebView) aLambdaS180S1200000_11.l2).getMAppContext() == null) {
            if (list.isEmpty()) {
                NestWebView nestWebView = (NestWebView) aLambdaS180S1200000_11.l2;
                nestWebView.logInfo(nestWebView.TAG, " appendPageFrame not found page frame");
            }
            ArrayList<PkgFileData> arrayListFilterCpPageFrame = ((NestWebView) aLambdaS180S1200000_11.l2).filterCpPageFrame(aLambdaS180S1200000_11.s0, (MiniAppFileDao) aLambdaS180S1200000_11.l1, list);
            if (arrayListFilterCpPageFrame.isEmpty()) {
                NestWebView nestWebView2 = (NestWebView) aLambdaS180S1200000_11.l2;
                nestWebView2.logInfo(nestWebView2.TAG, " appendPageFrame eval list is empty");
            }
            return arrayListFilterCpPageFrame;
        }
        throw new ErrorCodeEvent(ErrorCode.WEBVIEW.APPEND_PAGE_FRAME, "appContext != null", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        PageTimeline pageTimeline = (PageTimeline) ((BdpAppContext) aLambdaS180S1200000_11.l1).getService(PageTimeline.class);
        String routeId = ((NestWebView) aLambdaS180S1200000_11.l2).getRouteId();
        NestWebView nestWebView = (NestWebView) aLambdaS180S1200000_11.l2;
        WebJsLoadedTimes webJsLoadedTimes = nestWebView.mLoadJsTimes;
        boolean zIsPreloadHtml = nestWebView.isPreloadHtml();
        boolean zIsPreloadFrame = ((NestWebView) aLambdaS180S1200000_11.l2).isPreloadFrame();
        boolean zIsPreloadIndustrySdk = ((NestWebView) aLambdaS180S1200000_11.l2).isPreloadIndustrySdk();
        NestWebView nestWebView2 = (NestWebView) aLambdaS180S1200000_11.l2;
        PreloadEntryType preloadEntryType = nestWebView2.entryType;
        ConcurrentHashMap<String, Long> loadScriptJsMap = nestWebView2.getLoadScriptJsMap();
        NestWebView nestWebView3 = (NestWebView) aLambdaS180S1200000_11.l2;
        pageTimeline.pageResult(routeId, webJsLoadedTimes, zIsPreloadHtml, zIsPreloadFrame, zIsPreloadIndustrySdk, preloadEntryType, loadScriptJsMap, nestWebView3.mHasLoadJsFile, aLambdaS180S1200000_11.s0, nestWebView3.isTTWebView(), ((NestWebView) aLambdaS180S1200000_11.l2).getPreloadXPluginSet());
        if (errorCodeEvent != null) {
            ((PageTimeline) ((BdpAppContext) aLambdaS180S1200000_11.l1).getService(PageTimeline.class)).loadFailed(((NestWebView) aLambdaS180S1200000_11.l2).getRouteId(), errorCodeEvent);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        final List results = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(results, "results");
        if (((SecurityImageTaskManager) aLambdaS180S1200000_11.l2).LIZ().LJ && (!(results instanceof Collection) || !results.isEmpty())) {
            Iterator it = results.iterator();
            while (it.hasNext()) {
                if (((C475350Idm) it.next()).LJFF) {
                    final PuppetValue puppetValueSuspendChain = map.suspendChain();
                    SecurityCheckService securityCheckService = (SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class);
                    Bitmap bitmap = (Bitmap) ((Ref.ObjectRef) aLambdaS180S1200000_11.l1).element;
                    final SecurityImageTaskManager securityImageTaskManager = (SecurityImageTaskManager) aLambdaS180S1200000_11.l2;
                    final String str = aLambdaS180S1200000_11.s0;
                    securityCheckService.uploadImage(bitmap, new BdpHostImageXUploadListener() { // from class: X.0Idk
                        @Override // com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener
                        public final void onResult(boolean z, String str2, String str3, Map<String, ? extends Object> map2) {
                            C475360Idn c475360Idn = null;
                            if (!z || str2 == null || StringsKt__StringsKt.isBlank(str2)) {
                                c475360Idn = new C475360Idn(SensitiveErrorCode.IMG_UPLOAD_ERROR, str3, null);
                            }
                            securityImageTaskManager.LIZJ.put(str, new C475340Idl(results, str2, c475360Idn));
                            puppetValueSuspendChain.resume(0);
                        }
                    });
                    return puppetValueSuspendChain.suspend(5L, TimeUnit.SECONDS);
                }
            }
        }
        return ((SecurityImageTaskManager) aLambdaS180S1200000_11.l2).LIZJ.put(aLambdaS180S1200000_11.s0, new C475340Idl(results, (C475360Idn) null, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        boolean z;
        List<String> listLIZ;
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        String str = aLambdaS180S1200000_11.s0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Chain.Companion companion = Chain.Companion;
            List listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList<PkgFileData>()");
            return companion.simple(listEmptyList);
        }
        PathConfig pathConfig = ((AppConfig) aLambdaS180S1200000_11.l1).getPathConfig(aLambdaS180S1200000_11.s0);
        if (pathConfig != null && (listLIZ = pathConfig.LIZ()) != null) {
            final ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                String pluginName = PluginFileManager.getPluginName(MiniAppSources.regularPath((String) it.next()));
                if (pluginName != null && pluginName.length() != 0) {
                    arrayList.add(pluginName);
                }
            }
            return Chain.Companion.create().asList(new Function2<Flow, Object, List<? extends String>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$loadPageFrameJsList$2$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, Object obj3) {
                    Flow asList = flow;
                    Intrinsics.checkNotNullParameter(asList, "$this$asList");
                    return arrayList;
                }
            }).eachJoin(new ALambdaS948S0100000_11((MiniAppFileDao) aLambdaS180S1200000_11.l2, 102));
        }
        Chain.Companion companion2 = Chain.Companion;
        List listEmptyList2 = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList2, "emptyList<PkgFileData>()");
        return companion2.simple(listEmptyList2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        PathConfig pathConfig;
        String extend;
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        String str = aLambdaS180S1200000_11.s0;
        if (str != null && (pathConfig = ((AppConfig) aLambdaS180S1200000_11.l1).getPathConfig(str)) != null && (extend = pathConfig.getExtend()) != null && extend.length() > 0) {
            PluginManager.PluginEntry pluginEntryLJIILJJIL = ((MiniAppFileDao) aLambdaS180S1200000_11.l2).metaInfo.LJIILJJIL(extend);
            if (pluginEntryLJIILJJIL != null) {
                Object value = ((MiniAppFileDao) aLambdaS180S1200000_11.l2).metaInfo.LJJIJLIJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-extensionMap>(...)");
                if (((Map) value).containsKey(aLambdaS180S1200000_11.s0) && ((Boolean) PlayLetPluginAb.LIZJ.getValue()).booleanValue()) {
                    MiniAppFileDao fileDao = (MiniAppFileDao) aLambdaS180S1200000_11.l2;
                    MiniAppSources miniAppSources = MiniAppSources.INSTANCE;
                    Intrinsics.checkNotNullParameter(fileDao, "fileDao");
                    return Chain.Companion.create().join(new ALambdaS587S0200000_11(pluginEntryLJIILJJIL, fileDao, 40));
                }
                MiniAppFileDao fileDao2 = (MiniAppFileDao) aLambdaS180S1200000_11.l2;
                MiniAppSources miniAppSources2 = MiniAppSources.INSTANCE;
                Intrinsics.checkNotNullParameter(fileDao2, "fileDao");
                return Chain.Companion.create().join(new ALambdaS587S0200000_11(pluginEntryLJIILJJIL, fileDao2, 41));
            }
            String pluginName = PluginFileManager.getPluginName(extend);
            if (pluginName != null && pluginName.length() != 0) {
                return PluginSources.loadFileDaoAndCached(((MiniAppFileDao) aLambdaS180S1200000_11.l2).LIZ, pluginName, TriggerType.normal).join(new ALambdaS85S2100000_11((MiniAppFileDao) aLambdaS180S1200000_11.l2, aLambdaS180S1200000_11.s0, extend, 2));
            }
            final List<MiniAppPkgInfo> pkgInfoDependByPageUrl = MiniAppSources.getPkgInfoDependByPageUrl(extend, (MiniAppFileDao) aLambdaS180S1200000_11.l2);
            return Chain.Companion.create().asList(new Function2<Flow, Object, List<? extends MiniAppPkgInfo>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$loadPageFrameJsList$2$4$2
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
            }).eachJoin(new ALambdaS85S2100000_11((MiniAppFileDao) aLambdaS180S1200000_11.l2, aLambdaS180S1200000_11.s0, extend, 4));
        }
        Chain.Companion companion = Chain.Companion;
        List listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList<PkgFileData>()");
        return companion.simple(listEmptyList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        Object first = it.getFirst();
        Object second = it.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "it.second");
        C0IXM c0ixm = new C0IXM();
        c0ixm.LIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, first);
        c0ixm.LIZ.put("query", second);
        c0ixm.LIZ.put(Scene.SCENE_SERVICE, ((SchemaInfo) aLambdaS180S1200000_11.l1).getScene());
        String subScene = ((SchemaInfo) aLambdaS180S1200000_11.l1).getSubScene();
        String str = "";
        if (subScene == null) {
            subScene = "";
        }
        c0ixm.LIZ.put("subScene", subScene);
        String shareTicket = ((SchemaInfo) aLambdaS180S1200000_11.l1).getShareTicket();
        if (shareTicket == null) {
            shareTicket = "";
        }
        c0ixm.LIZ.put("shareTicket", shareTicket);
        String realtimeGroupId = ((DiversionTool) ((GameJsCoreService) aLambdaS180S1200000_11.l2).getAppContext().getService(DiversionTool.class)).getRealtimeGroupId();
        if (realtimeGroupId == null) {
            realtimeGroupId = "";
        }
        c0ixm.LIZ.put("group_id", realtimeGroupId);
        String awemeId = ((DiversionTool) ((GameJsCoreService) aLambdaS180S1200000_11.l2).getAppContext().getService(DiversionTool.class)).getAwemeId();
        if (awemeId != null) {
            str = awemeId;
        }
        c0ixm.LIZ.put("aweme_uid", str);
        c0ixm.LIZ.put("refererInfo", Nav2Util.getReferer((SchemaInfo) aLambdaS180S1200000_11.l1));
        c0ixm.LIZ.put("originStartPage", aLambdaS180S1200000_11.s0);
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS180S1200000_11.l2;
        gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "_appLaunchData 2");
        return DataBufferUtils.eventAndParamToByteArray("onAppLaunch", new BdpCpApiInvokeParam(c0ixm.LIZ).toJson().toJson());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS180S1200000_11 r7, java.lang.Object r8, java.lang.Object r9) throws org.json.JSONException, com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent {
        /*
            com.bytedance.bdp.appbase.chain.Flow r8 = (com.bytedance.bdp.appbase.chain.Flow) r8
            com.bytedance.bdp.appbase.netapi.base.NetResult r9 = (com.bytedance.bdp.appbase.netapi.base.NetResult) r9
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "metaResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            T r5 = r9.data
            X.0IcF r5 = (X.C474400IcF) r5
            r4 = 0
            if (r5 == 0) goto L9b
            java.lang.Object r1 = r7.l1
            android.content.Context r1 = (android.content.Context) r1
            org.json.JSONObject r6 = r5.LIZ
            java.lang.String r3 = r7.s0
            java.lang.String r0 = "name"
            java.lang.String r2 = r6.optString(r0)
            java.lang.String r0 = r6.optString(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L66
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "meta result name:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " is not request name:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L45:
            if (r2 == 0) goto L83
            boolean r0 = com.bytedance.bdp.appbase.base.bdptask.BdpTrace.ENABLE
            if (r0 == 0) goto L5e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preHandleNetMeta parse error:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.bdp.appbase.base.bdptask.BdpTrace.appendTrace(r0, r4)
        L5e:
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r1 = new com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            com.bytedance.bdp.appbase.errorcode.ErrorCode$META r0 = com.bytedance.bdp.appbase.errorcode.ErrorCode.META.PARSE_ERROR
            r1.<init>(r0, r2, r4, r4)
            throw r1
        L66:
            com.bytedance.bdp.bdpbase.util.TTCode r0 = com.bytedance.bdp.bdpbase.util.TTCodeHolder.getCode(r1)
            java.lang.String r3 = r0.i
            java.lang.String r1 = r0.v
            java.lang.String r2 = "md5"
            java.lang.String r0 = r6.optString(r2)
            java.lang.String r1 = com.bytedance.bdp.bdpbase.util.SafetyUtil.AESDecrypt(r3, r1, r0)
            if (r1 == 0) goto L98
            int r0 = r1.length()
            if (r0 == 0) goto L98
            r6.put(r2, r1)
        L83:
            boolean r0 = com.bytedance.bdp.appbase.base.bdptask.BdpTrace.ENABLE
            if (r0 == 0) goto L8c
            java.lang.String r0 = "preHandleNetMeta success"
            com.bytedance.bdp.appbase.base.bdptask.BdpTrace.appendTrace(r0, r4)
        L8c:
            com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo r2 = new com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo
            org.json.JSONObject r1 = r5.LIZ
            java.lang.Object r0 = r7.l2
            com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType r0 = (com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType) r0
            r2.<init>(r1, r0, r4)
            return r2
        L98:
            java.lang.String r2 = "meta result md5 decode failed"
            goto L45
        L9b:
            boolean r0 = com.bytedance.bdp.appbase.base.bdptask.BdpTrace.ENABLE
            if (r0 == 0) goto Lb6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preHandleNetMeta net error:"
            r1.append(r0)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.String r0 = r0.msg
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.bdp.appbase.base.bdptask.BdpTrace.appendTrace(r0, r4)
        Lb6:
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = new com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            com.bytedance.bdp.appbase.errorcode.ErrorCode$META r2 = com.bytedance.bdp.appbase.errorcode.ErrorCode.META.NULL
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.String r1 = r0.msg
            java.lang.Throwable r0 = r0.tr
            r3.<init>(r2, r1, r0, r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS180S1200000_11.invoke$21(kotlin.jvm.internal.ALambdaS180S1200000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Object value;
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        if (Intrinsics.areEqual("bdp_industry_sdk", aLambdaS180S1200000_11.s0)) {
            value = MiniAppIndustrySdkManager.getCurIndustrySdkDao().LJII.getValue();
        } else {
            if (Intrinsics.areEqual("bdp_industry_sdk_sub", aLambdaS180S1200000_11.s0)) {
                value = MiniAppIndustrySdkManager.getCurIndustrySdkDao().LJIIIIZZ.getValue();
            }
            Context context = (Context) aLambdaS180S1200000_11.l1;
            String pluginId = aLambdaS180S1200000_11.s0;
            TriggerType triggerType = (TriggerType) aLambdaS180S1200000_11.l2;
            PluginFileManager pluginFileManager = PluginFileManager.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pluginId, "pluginId");
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnAsync();
            Chain chainNullJoin = chainCreate.map(new ALambdaS180S1200000_11(context, pluginId, triggerType, 20)).nullJoin(new ALambdaS230S1100000_11(pluginId, context, 39));
            chainNullJoin.trace("to cached local usable fileDao");
            return chainNullJoin.map(new ALambdaS142S1000000_11(aLambdaS180S1200000_11.s0, 17));
        }
        if (value != null) {
            PluginSources.LIZJ.put(aLambdaS180S1200000_11.s0, value);
            return Chain.Companion.simple(value);
        }
        Context context2 = (Context) aLambdaS180S1200000_11.l1;
        String pluginId2 = aLambdaS180S1200000_11.s0;
        TriggerType triggerType2 = (TriggerType) aLambdaS180S1200000_11.l2;
        PluginFileManager pluginFileManager2 = PluginFileManager.LIZ;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(pluginId2, "pluginId");
        Intrinsics.checkNotNullParameter(triggerType2, "triggerType");
        Chain<Object> chainCreate2 = Chain.Companion.create();
        chainCreate2.runOnAsync();
        Chain chainNullJoin2 = chainCreate2.map(new ALambdaS180S1200000_11(context2, pluginId2, triggerType2, 20)).nullJoin(new ALambdaS230S1100000_11(pluginId2, context2, 39));
        chainNullJoin2.trace("to cached local usable fileDao");
        return chainNullJoin2.map(new ALambdaS142S1000000_11(aLambdaS180S1200000_11.s0, 17));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        boolean z;
        List<String> listLIZ;
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        if (aLambdaS180S1200000_11.s0.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Chain.Companion companion = Chain.Companion;
            List listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList<PkgFileData>()");
            return companion.simple(listEmptyList);
        }
        PathConfig pathConfig = ((AppConfig) aLambdaS180S1200000_11.l1).getPathConfig(aLambdaS180S1200000_11.s0);
        if (pathConfig != null && (listLIZ = pathConfig.LIZ()) != null) {
            final ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                String pluginName = PluginFileManager.getPluginName(MiniAppSources.regularPath((String) it.next()));
                if (pluginName != null && pluginName.length() != 0) {
                    arrayList.add(pluginName);
                }
            }
            return Chain.Companion.create().asList(new Function2<Flow, Object, List<? extends String>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources$loadPageFrameJsList$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, Object obj3) {
                    Flow asList = flow;
                    Intrinsics.checkNotNullParameter(asList, "$this$asList");
                    return arrayList;
                }
            }).eachJoin(new ALambdaS948S0100000_11((PluginFileDao) aLambdaS180S1200000_11.l2, NitaOptAB.OPEN_ALL));
        }
        Chain.Companion companion2 = Chain.Companion;
        List listEmptyList2 = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList2, "emptyList<PkgFileData>()");
        return companion2.simple(listEmptyList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        String string;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        T t2 = param.data;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            UserInfoModel.DataModel dataModel = ((UserInfoModel) t2).data;
            UserInfoModel.DataModel.C0107UserInfoModel c0107UserInfoModel = dataModel.userInfo;
            AccountService.ServerUserInfo serverUserInfo = new AccountService.ServerUserInfo(c0107UserInfoModel._rawJson_, dataModel.rawData, dataModel.encryptedData, dataModel.iv, dataModel.signature, c0107UserInfoModel.realNameAuthenticationStatus, dataModel.cloudId, null, null);
            SharedPreferencesC490270J4k sharedPreferencesC490270J4k = (SharedPreferencesC490270J4k) aLambdaS180S1200000_11.l1;
            if (sharedPreferencesC490270J4k != null) {
                String str = aLambdaS180S1200000_11.s0;
                SharedPreferences.Editor editorEdit = sharedPreferencesC490270J4k.edit();
                String json = GsonProtectorUtils.toJson(new Gson(), serverUserInfo);
                json.toString();
                SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) editorEdit;
                sharedPreferencesEditorC490300J4n.LIZIZ(json, str);
                sharedPreferencesEditorC490300J4n.apply();
            }
            ((SimpleDataFetchListener) aLambdaS180S1200000_11.l2).onCompleted(DataFetchResult.Companion.createOK(serverUserInfo));
        } else {
            int i = param.errInfo.errCode;
            if (i == DefCallerErrorCode.notSupportError.code) {
                ((SimpleDataFetchListener) aLambdaS180S1200000_11.l2).onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null, null));
            } else if (i == DefCallerErrorCode.notLoginError.code) {
                ((SimpleDataFetchListener) aLambdaS180S1200000_11.l2).onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_HOST_NOT_LOGIN, "user not login", null));
            } else if (i == DefCallerErrorCode.userAuthDenyError.code) {
                ((SimpleDataFetchListener) aLambdaS180S1200000_11.l2).onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null, null));
            } else {
                SharedPreferencesC490270J4k sharedPreferencesC490270J4k2 = (SharedPreferencesC490270J4k) aLambdaS180S1200000_11.l1;
                if (sharedPreferencesC490270J4k2 != null && (string = sharedPreferencesC490270J4k2.getString(aLambdaS180S1200000_11.s0, null)) != null) {
                    SimpleDataFetchListener simpleDataFetchListener = (SimpleDataFetchListener) aLambdaS180S1200000_11.l2;
                    DataFetchResult.Companion companion = DataFetchResult.Companion;
                    Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), string, (Class<Object>) AccountService.ServerUserInfo.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(cacheUse…rverUserInfo::class.java)");
                    simpleDataFetchListener.onCompleted(companion.createOK(objFromJson));
                } else {
                    ((SimpleDataFetchListener) aLambdaS180S1200000_11.l2).onCompleted(NetResultHelper.convertDataServerError(param.errInfo));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((ProcessType) aLambdaS180S1200000_11.l1) == ProcessType.Host && ProcessUtils.isMainProcess()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("afterFirstLaunchPreload context in ");
            sb.append(ProcessUtils.getCurSimpleProcessIdentify());
            BdpLogger.i("MiniAppPreload", StringBuilderCache.release(sb));
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS180S1200000_11.l2;
            if (schemaInfo == null || !schemaInfo.isLiveInteractTool()) {
                Lazy<MiniAppContextCreator> lazy = MiniAppContextCreator.LIZ;
                AppContextManager.preloadContext(C482860Ipt.LIZ(), aLambdaS180S1200000_11.s0, PreloadEntryType.StartNextContext.INSTANCE.name, null);
            }
        } else if (((ProcessType) aLambdaS180S1200000_11.l1) == ProcessType.MiniAppX && ProcessUtils.isMiniAppProcess()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("afterFirstLaunchPreload context in ");
            sb2.append(ProcessUtils.getCurSimpleProcessIdentify());
            BdpLogger.i("MiniAppPreload", StringBuilderCache.release(sb2));
            Lazy<MiniAppContextCreator> lazy2 = MiniAppContextCreator.LIZ;
            AppContextManager.preloadContext(C482860Ipt.LIZ(), aLambdaS180S1200000_11.s0, PreloadEntryType.StartNextContext.INSTANCE.name, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        boolean z;
        MiniAppMetaInfo miniAppMetaInfo;
        String str;
        byte[] bArrTryPrefetchResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        MiniAppFileDao miniAppFileDao = ((JsLoaderBase) aLambdaS180S1200000_11.l2).mMiniFileDao;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null && (str = miniAppMetaInfo.appId) != null && (bArrTryPrefetchResult = ((IGamePrefetchService) BdpManager.getInst().getService(IGamePrefetchService.class)).tryPrefetchResult(str, aLambdaS180S1200000_11.s0)) != null) {
            puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(bArrTryPrefetchResult, null, null));
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prefetch result ");
            sb.append(aLambdaS180S1200000_11.s0);
            BdpLogger.d("JsLoaderBase", StringBuilderCache.release(sb));
        } else if (Intrinsics.areEqual("ttnet", ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getEngineRequestType(((JsLoaderBase) aLambdaS180S1200000_11.l2).getContext(), ((JsLoaderBase) aLambdaS180S1200000_11.l2).getMiniFileDao().metaInfo.appId))) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("JsLoaderBase", "LoadUrl use ttnet.");
            }
            ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(((JsLoaderBase) aLambdaS180S1200000_11.l2).getContext(), aLambdaS180S1200000_11.s0, (Map<String, String>) null, new BdpResponseListener() { // from class: com.tt.miniapp.jsbridge.JsLoaderBase$asyncLoadUrl$1$2
                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
                public final void onResponse(BdpResponse bdpResponse) {
                    if (bdpResponse.isSuccessful()) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("JsLoaderBase", "TTNet loadUrl succeeded.");
                        }
                        byte[] rawData = bdpResponse.getRawData();
                        if (rawData != null) {
                            puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(rawData, null, null));
                            return;
                        } else {
                            BdpLogger.e("JsLoaderBase", "response.getRawData() == null");
                            puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(null, null, new IOException("TTNet response body is null.")));
                            return;
                        }
                    }
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("JsLoaderBase", "TTNet loadUrl failed.");
                    }
                    Throwable throwable = bdpResponse.getThrowable();
                    BdpLogger.e("JsLoaderBase", Log.getStackTraceString(throwable));
                    if (throwable instanceof IOException) {
                        puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(null, null, (IOException) throwable));
                    } else {
                        puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(null, null, new IOException("TTNet request failed.")));
                    }
                }
            }, BdpRequest.FromSource.loader, (SchemaInfo) null);
        } else {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("JsLoaderBase", "LoadUrl use okhttp");
            }
            JsLoaderBase.okhttpClient.newCall((Request) aLambdaS180S1200000_11.l1).enqueue(new AppbrandCallback() { // from class: com.tt.miniapp.jsbridge.JsLoaderBase$asyncLoadUrl$1$3
                @Override // com.tt.miniapp.net.AppbrandCallback
                public String callbackFrom() {
                    return "4004";
                }

                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    BdpLogger.e("JsLoaderBase", Log.getStackTraceString(e));
                    puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(null, null, e));
                }

                @Override // com.tt.miniapp.net.AppbrandCallback
                public void onSuccess(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.body() != null) {
                        ResponseBody responseBodyBody = response.body();
                        Intrinsics.checkNotNull(responseBodyBody);
                        puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(responseBodyBody.bytes(), null, null));
                    } else {
                        puppetValueSuspendChain.resume(new JsLoaderBase.AsyncLoadData(null, null, new IOException("OkHttp response body is null.")));
                        BdpLogger.e("JsLoaderBase", "response.body() == null");
                    }
                }
            });
        }
        return (JsLoaderBase.AsyncLoadData) puppetValueSuspendChain.suspend(30L, TimeUnit.SECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null) {
            if (((JsWorker) aLambdaS180S1200000_11.l2).isReleased.get()) {
                return new Exception("Worker isReleased");
            }
            BdpHandler bdpHandler = ((JsWorker) aLambdaS180S1200000_11.l2).mJsThreadHandler;
            if (bdpHandler == null) {
                return new Exception("jsHandler is null, impossible!");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exeInJsc wait js running finish trace:");
            sb.append(aLambdaS180S1200000_11.s0);
            final PuppetValue<Throwable> puppetValueSuspendChain = map.suspendChain(StringBuilderCache.release(sb));
            final JsWorker jsWorker = (JsWorker) aLambdaS180S1200000_11.l2;
            final String str = aLambdaS180S1200000_11.s0;
            final JsEngine.ScopeCallback scopeCallback = (JsEngine.ScopeCallback) aLambdaS180S1200000_11.l1;
            Runnable runnable = new Runnable() { // from class: com.tt.miniapp.jsworker.JsWorker$exeInJsc$1$runnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (DebugUtil.DEBUG) {
                        JsWorker jsWorker2 = jsWorker;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("#exeInJsc trace:");
                        sb2.append(str);
                        jsWorker2.logInfo("JsWorker", StringBuilderCache.release(sb2));
                    }
                    JsWorker jsWorker3 = jsWorker;
                    HashSet<PuppetValue<Throwable>> hashSet = jsWorker3.mExeJsSuspendTask;
                    PuppetValue<Throwable> puppetValue = puppetValueSuspendChain;
                    synchronized (hashSet) {
                        jsWorker3.mExeJsSuspendTask.remove(puppetValue);
                    }
                    JsEngine jsEngine = jsWorker.mJsEngine;
                    if (jsEngine == null) {
                        puppetValueSuspendChain.resume(new Exception("exeInJsc jsContext is null, impossibility!"));
                        return;
                    }
                    try {
                        jsEngine.run(scopeCallback);
                        puppetValueSuspendChain.resume(null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.jsw.JsWorker$exeInJsc$1$runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        JsWorker jsWorker4 = jsWorker;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("#exeInJsc (jsc run error) trace:");
                        sb3.append(str);
                        sb3.append(" error:");
                        jsWorker4.logError("JsWorker", StringBuilderCache.release(sb3), e);
                        ErrorCode.JSCORE jscore = ErrorCode.JSCORE.JS_LOAD_SCRIPT_ERROR;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("exeInJsc:");
                        sb4.append(str);
                        sb4.append(" error");
                        puppetValueSuspendChain.resume(new ErrorCodeEvent(jscore, StringBuilderCache.release(sb4), e, null));
                    }
                }
            };
            JsWorker jsWorker2 = (JsWorker) aLambdaS180S1200000_11.l2;
            synchronized (jsWorker2.mExeJsSuspendTask) {
                jsWorker2.mExeJsSuspendTask.add(puppetValueSuspendChain);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("JscTask:");
            sb2.append(aLambdaS180S1200000_11.s0);
            if (bdpHandler.post(StringBuilderCache.release(sb2), runnable)) {
                return puppetValueSuspendChain.suspend();
            }
            JsWorker jsWorker3 = (JsWorker) aLambdaS180S1200000_11.l2;
            synchronized (jsWorker3.mExeJsSuspendTask) {
                jsWorker3.mExeJsSuspendTask.remove(puppetValueSuspendChain);
            }
            return new Exception("jscHandler is exiting");
        }
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th != null) {
            if (th instanceof LiveCastController.UnsupportedOsVersionException) {
                Application applicationContext = ((MiniAppLiveCastService) aLambdaS180S1200000_11.l2).getAppContext().getApplicationContext();
                MiniAppLiveCastService.Companion companion = MiniAppLiveCastService.Companion;
                String string = applicationContext.getString(R.string.__res_0x7f115ac5);
                Intrinsics.checkNotNullExpressionValue(string, "applicationContext.getSt…t_unsupported_os_version)");
                companion.toastText(applicationContext, string);
            }
            BdpLogger.e("LiveCast_Service", "投屏失败", th.getMessage());
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live cast success, appid = ");
        sb.append(aLambdaS180S1200000_11.s0);
        BdpLogger.i("LiveCast_Service", StringBuilderCache.release(sb));
        MiniAppLiveCastService.Companion.toastText(((MiniAppLiveCastService) aLambdaS180S1200000_11.l2).getAppContext(), R.string.__res_0x7f1159fc);
        LiveCastStateManager liveCastStateManager = LiveCastStateManager.INSTANCE;
        liveCastStateManager.dealWithCastStartBusiness(((MiniAppLiveCastService) aLambdaS180S1200000_11.l2).getAppContext(), true);
        liveCastStateManager.tryListenLiveCastState(((MiniAppLiveCastService) aLambdaS180S1200000_11.l2).getAppContext());
        if (((MiniAppLiveCastService) aLambdaS180S1200000_11.l2).isFirstLiveCasting((Activity) aLambdaS180S1200000_11.l1)) {
            ((MiniAppLiveCastService) aLambdaS180S1200000_11.l2).showReturnToLiveGuideTip();
        }
        final MiniAppLiveCastService miniAppLiveCastService = (MiniAppLiveCastService) aLambdaS180S1200000_11.l2;
        return Integer.valueOf(BdpPool.postLogic(new Runnable() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService$realStartCast$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String curPage = ((MiniAppStatusService) miniAppLiveCastService.getAppContext().getService(MiniAppStatusService.class)).getCurPage();
                if (curPage == null) {
                    return;
                }
                miniAppLiveCastService.sendOnAppRoute(curPage);
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws BlankViewUtil.StopEvent {
        String str;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        BdpLogger.d("BlankUtil", "uploadImageByImageX");
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (((BlankViewUtil.DetectResult) aLambdaS180S1200000_11.l2).isPartialBlank()) {
            str = "partialblank";
        } else {
            str = "blank";
        }
        StrategyPictureUtil strategyPictureUtil = StrategyPictureUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Bitmap bitmap = (Bitmap) aLambdaS180S1200000_11.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android_");
        sb.append(str);
        sb.append('_');
        sb.append(aLambdaS180S1200000_11.s0);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        sb.append('_');
        sb.append(UUID.randomUUID());
        File pic$default = StrategyPictureUtil.formatPic$default(strategyPictureUtil, context, bitmap, true, StringBuilderCache.release(sb), 0L, 16, null);
        if (pic$default != null) {
            return BlankViewUtil.INSTANCE.uploadScreenshot(TTCodeHolder.getCode(context), pic$default, (BlankViewUtil.DetectResult) aLambdaS180S1200000_11.l2, true);
        }
        BlankViewUtil.DetectResult detectResult = (BlankViewUtil.DetectResult) aLambdaS180S1200000_11.l2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(detectResult.getErrMsg());
        sb2.append("Failed to generate screenshot file!");
        detectResult.setErrMsg(StringBuilderCache.release(sb2));
        throw new BlankViewUtil.StopEvent((BlankViewUtil.DetectResult) aLambdaS180S1200000_11.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (((NestWebView) aLambdaS180S1200000_11.l2).getMAppContext() == null) {
            if (!((NestWebView) aLambdaS180S1200000_11.l2).preloadLoadPageFramePaths.contains(aLambdaS180S1200000_11.s0)) {
                NestWebView nestWebView = (NestWebView) aLambdaS180S1200000_11.l2;
                String str = nestWebView.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" appendPageFrame start path:");
                sb.append(aLambdaS180S1200000_11.s0);
                nestWebView.logInfo(str, StringBuilderCache.release(sb));
                return ((NestWebView) aLambdaS180S1200000_11.l2).checkNeedLoadIndustrySdk(aLambdaS180S1200000_11.s0, (MiniAppFileDao) aLambdaS180S1200000_11.l1).join(new ALambdaS948S0100000_11((NestWebView) aLambdaS180S1200000_11.l2, 645)).join(new ALambdaS180S1200000_11((NestWebView) aLambdaS180S1200000_11.l2, aLambdaS180S1200000_11.s0, (MiniAppFileDao) aLambdaS180S1200000_11.l1, 51)).map(new ALambdaS180S1200000_11((NestWebView) aLambdaS180S1200000_11.l2, aLambdaS180S1200000_11.s0, (MiniAppFileDao) aLambdaS180S1200000_11.l1, 52)).foldJoin(0, new ALambdaS632S0200000_11((NestWebView) aLambdaS180S1200000_11.l2, (MiniAppFileDao) aLambdaS180S1200000_11.l1, 13));
            }
            ErrorCode.WEBVIEW webview = ErrorCode.WEBVIEW.APPEND_PAGE_FRAME;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("recheck has loaded:");
            sb2.append(aLambdaS180S1200000_11.s0);
            throw new ErrorCodeEvent(webview, StringBuilderCache.release(sb2), null, null);
        }
        throw new ErrorCodeEvent(ErrorCode.WEBVIEW.APPEND_PAGE_FRAME, "triggerPageFramePath == null || appContext != null", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        PluginFileDao pluginFileDao;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String[] list = PluginFileManager.LJ((Context) aLambdaS180S1200000_11.l1, aLambdaS180S1200000_11.s0).list();
        PluginMetaInfo pluginMetaInfoLIZJ = PluginFileManager.LIZJ(aLambdaS180S1200000_11.s0);
        if (pluginMetaInfoLIZJ != null) {
            pluginFileDao = new PluginFileDao(pluginMetaInfoLIZJ, (Context) aLambdaS180S1200000_11.l1);
        } else {
            pluginFileDao = null;
        }
        if (list != null) {
            Iterator it = ArrayIteratorKt.iterator(list);
            PluginFileDao pluginFileDao2 = null;
            PluginFileDao pluginFileDao3 = null;
            while (it.hasNext()) {
                MatchResult matchResultMatchEntire = PluginFileManager.LIZJ.matchEntire((String) it.next());
                if (matchResultMatchEntire != null) {
                    try {
                        long j = Long.parseLong(matchResultMatchEntire.getGroupValues().get(1));
                        if (pluginFileDao2 == null || pluginFileDao2.metaInfo.LIZJ() < j) {
                            RequestType requestType = RequestType.valueOf(matchResultMatchEntire.getGroupValues().get(2));
                            if (requestType == RequestType.normal) {
                                Context context = (Context) aLambdaS180S1200000_11.l1;
                                String pluginId = aLambdaS180S1200000_11.s0;
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(pluginId, "pluginId");
                                Intrinsics.checkNotNullParameter(requestType, "requestType");
                                File file = new File(PluginFileManager.LJFF(context, pluginId, j, requestType), "_.meta");
                                if (file.exists()) {
                                    try {
                                        PluginFileDao pluginFileDao4 = new PluginFileDao(new PluginMetaInfo(new JSONObject(IOUtils.readString(file.getAbsolutePath(), "utf-8")), (TriggerType) aLambdaS180S1200000_11.l2, null), (Context) aLambdaS180S1200000_11.l1);
                                        if (!pluginFileDao4.LIZJ().exists()) {
                                            Object value = pluginFileDao4.metaInfo.LJIIIIZZ.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value, "<get-paths>(...)");
                                            List list2 = (List) value;
                                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                Iterator it2 = list2.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        break;
                                                    }
                                                    if (URLUtil.isNetworkUrl((String) it2.next())) {
                                                        if (pluginFileDao3 == null || pluginFileDao3.metaInfo.LIZJ() < j) {
                                                            if (pluginFileDao == null || pluginFileDao4.metaInfo.LIZJ() >= pluginFileDao.metaInfo.LIZJ()) {
                                                                pluginFileDao3 = pluginFileDao4;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (pluginFileDao == null || pluginFileDao4.metaInfo.LIZJ() >= pluginFileDao.metaInfo.LIZJ()) {
                                            pluginFileDao2 = pluginFileDao4;
                                        }
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.plu.PluginFileManager$getPluginUsableFileDao$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.plu.PluginFileManager$getPluginUsableFileDao$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        if (BdpTrace.ENABLE) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("loadPluginUsablePkg e:");
                            sb.append(Log.getStackTraceString(th));
                            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
                        }
                    }
                }
            }
            if (pluginFileDao2 != null) {
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace("getPluginUsableFileDao: return maxVerPluginFileDao", null);
                }
                return pluginFileDao2;
            }
            if (pluginFileDao3 != null) {
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace("getPluginUsableFileDao: return maxMetaVerPluginFileDao", null);
                }
                return pluginFileDao3;
            }
        }
        if (BdpTrace.ENABLE) {
            BdpTrace.appendTrace("getPluginUsableFileDao: return null, no usable package", null);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS180S1200000_11 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS180S1200000_11.invoke$4(kotlin.jvm.internal.ALambdaS180S1200000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        Object first = it.getFirst();
        Object second = it.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "it.second");
        C0IXR c0ixr = new C0IXR();
        c0ixr.LIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, first);
        c0ixr.LIZ.put("query", second);
        c0ixr.LIZ.put(Scene.SCENE_SERVICE, ((SchemaInfo) aLambdaS180S1200000_11.l1).getScene());
        String subScene = ((SchemaInfo) aLambdaS180S1200000_11.l1).getSubScene();
        String str = "";
        if (subScene == null) {
            subScene = "";
        }
        c0ixr.LIZ.put("subScene", subScene);
        String shareTicket = ((SchemaInfo) aLambdaS180S1200000_11.l1).getShareTicket();
        if (shareTicket == null) {
            shareTicket = "";
        }
        c0ixr.LIZ.put("shareTicket", shareTicket);
        String realtimeGroupId = ((DiversionTool) ((JscCoreService) aLambdaS180S1200000_11.l2).getAppContext().getService(DiversionTool.class)).getRealtimeGroupId();
        if (realtimeGroupId == null) {
            realtimeGroupId = "";
        }
        c0ixr.LIZ.put("group_id", realtimeGroupId);
        String awemeId = ((DiversionTool) ((JscCoreService) aLambdaS180S1200000_11.l2).getAppContext().getService(DiversionTool.class)).getAwemeId();
        if (awemeId != null) {
            str = awemeId;
        }
        c0ixr.LIZ.put("aweme_uid", str);
        c0ixr.LIZ.put("refererInfo", Nav2Util.getReferer((SchemaInfo) aLambdaS180S1200000_11.l1));
        c0ixr.LIZ.put("originStartPage", aLambdaS180S1200000_11.s0);
        if (((JscCoreService) aLambdaS180S1200000_11.l2).getAppContext() instanceof MiniAppContext) {
            c0ixr.LIZ.put("appStartTime", String.valueOf(((PageTimeline) ((JscCoreService) aLambdaS180S1200000_11.l2).getAppContext().getService(PageTimeline.class)).appStartTime));
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS180S1200000_11.l2;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "_appLaunchData 2");
        BdpAnalysisAccessFieldFilter bdpAnalysisAccessFieldFilter = BdpAnalysisAccessFieldFilter.INSTANCE;
        MetaInfo metaInfo = ((JscCoreService) aLambdaS180S1200000_11.l2).getAppContext().getAppInfo().getMetaInfo();
        SandboxJsonObject json = new BdpCpApiInvokeParam(c0ixr.LIZ).toJson();
        bdpAnalysisAccessFieldFilter.filterAnalysisAccessField(metaInfo, json);
        JSONObject json2 = json.toJson();
        ((JscCoreService) aLambdaS180S1200000_11.l2).setCacheAppLaunchData(json2);
        return DataBufferUtils.eventAndParamToByteArray("onAppLaunch", json2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS180S1200000_11 aLambdaS180S1200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        BdpAppContextLogger log = ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZ.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#requestMiniGameMetaPkg (3. onRemoteDebugFinish), isSc:");
        sb.append(fileDao.metaInfo.isScGame);
        log.i("GameLaunchScheduler", StringBuilderCache.release(sb));
        ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZIZ().setLoadState("pkg_downloading");
        if (!fileDao.metaInfo.isScGame) {
            MiniGameLaunchScheduler miniGameLaunchScheduler = (MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2;
            Chain chainJoin = ((PkgSources) miniGameLaunchScheduler.LIZ.getService(PkgSources.class)).loadMiniGameFileDaoAndConfig("").map(new ALambdaS948S0100000_11(miniGameLaunchScheduler, 441)).join(new ALambdaS948S0100000_11(miniGameLaunchScheduler, 442));
            chainJoin.postOnCPU();
            Chain map2 = chainJoin.map(new ALambdaS948S0100000_11(miniGameLaunchScheduler, 443));
            final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(miniGameLaunchScheduler, 444);
            map2.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hp4
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object param, Flow flow) {
                    Function2 function2 = aLambdaS948S0100000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return function2.invoke(flow, param);
                }
            }).start();
        } else {
            ((UnityGameLaunchService) ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZ.getService(UnityGameLaunchService.class)).startLoadUnityGamePkg(fileDao);
        }
        MiniGameLaunchScheduler miniGameLaunchScheduler2 = (MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2;
        miniGameLaunchScheduler2.getClass();
        BdpAppHistoryService bdpAppHistoryService = (BdpAppHistoryService) BdpManager.getInst().getService(BdpAppHistoryService.class);
        C484670Iso c484670Iso = miniGameLaunchScheduler2.LIZ;
        bdpAppHistoryService.addToRecentApps(c484670Iso.e, c484670Iso);
        ((SuffixMetaServiceInterface) miniGameLaunchScheduler2.LIZ.getService(SuffixMetaServiceInterface.class)).requestSuffixMeta();
        MetaInfo metaInfo = miniGameLaunchScheduler2.LIZ.e.getMetaInfo();
        if (metaInfo != null && metaInfo.isAdSite) {
            miniGameLaunchScheduler2.LIZ().showNotSupportView();
        }
        ((JsRuntimeService) ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZ.getService(JsRuntimeService.class)).loadJsRuntime().join(new ALambdaS948S0100000_11((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2, 437)).start();
        if (PluginManager.isGamePluginEnable(fileDao.metaInfo.appId)) {
            Chain.Companion.create().map(new ALambdaS948S0100000_11(fileDao, 438)).start();
        }
        MiniGameLaunchScheduler miniGameLaunchScheduler3 = (MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2;
        Chain<MiniAppFileDao> chainLoadMiniGameFileDao = ((PkgSources) miniGameLaunchScheduler3.LIZ.getService(PkgSources.class)).loadMiniGameFileDao();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.delayedMillis(5000L);
        chainLoadMiniGameFileDao.postOnTask(builder);
        chainLoadMiniGameFileDao.map(new ALambdaS587S0200000_11(miniGameLaunchScheduler3, (AsyncUpdateMetaCallback) null, 186)).start();
        if (!InteractionSdkKt.openGameUseInteractionSdk((SchemaInfo) aLambdaS180S1200000_11.l1)) {
            ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZIZ().pkgConfigCount = fileDao.metaInfo.getPkgList().size();
            List<MiniAppPkgInfo> pkgInfoDependByPageUrl = MiniAppSources.getPkgInfoDependByPageUrl(aLambdaS180S1200000_11.s0, fileDao);
            ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZIZ().startUpSubPkgCount = pkgInfoDependByPageUrl.size();
            if (!pkgInfoDependByPageUrl.isEmpty()) {
                ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZIZ().isIndependentPkg = pkgInfoDependByPageUrl.get(0).isIndependent();
                ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZIZ().isLocalBasePkg = Intrinsics.areEqual(fileDao.getPkgReaderAndCached(pkgInfoDependByPageUrl.get(0)).getSourceType(), PkgSourceType.Local.INSTANCE);
            }
            if (pkgInfoDependByPageUrl.size() > 1) {
                ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZIZ().isLocalSubPkg = Intrinsics.areEqual(fileDao.getPkgReaderAndCached(pkgInfoDependByPageUrl.get(1)).getSourceType(), PkgSourceType.Local.INSTANCE);
            }
        }
        BdpAppContextLogger log2 = ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZ.getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#requestMiniGameMetaPkg (4. updateRequestMetaSuccess) isLocalBasePkg=");
        sb2.append(((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZIZ().isLocalBasePkg);
        sb2.append(" isLocalSubPkg=");
        sb2.append(((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZIZ().isLocalSubPkg);
        sb2.append(" pkgListSize=");
        sb2.append(((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZIZ().pkgConfigCount);
        log2.i("GameLaunchScheduler", StringBuilderCache.release(sb2));
        final MiniGameLaunchScheduler miniGameLaunchScheduler4 = (MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2;
        GameAppInfo gameAppInfo = miniGameLaunchScheduler4.LIZ.e;
        Intrinsics.checkNotNullExpressionValue(gameAppInfo, "mApp.appInfo");
        final MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
        boolean zAreEqual = Intrinsics.areEqual(miniAppMetaInfo.source, MetaSource.Local.INSTANCE);
        miniGameLaunchScheduler4.LIZIZ().isLocalMeta = zAreEqual;
        gameAppInfo.setMetaInfo(miniAppMetaInfo);
        BdpAppContextLogger log3 = miniGameLaunchScheduler4.LIZ.getLog();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("#updateRequestMetaSuccess metaType=");
        sb3.append(miniAppMetaInfo.type);
        sb3.append(" isLocalMeta=");
        sb3.append(zAreEqual);
        log3.i("GameLaunchScheduler", StringBuilderCache.release(sb3));
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IWz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = miniAppMetaInfo.appId;
                String uniqueId = miniGameLaunchScheduler4.LIZ.getUniqueId();
                MiniAppMetaInfo miniAppMetaInfo2 = miniAppMetaInfo;
                C483820IrR.LJII(str, uniqueId, false, miniAppMetaInfo2.isGame, miniAppMetaInfo2.isSpecial);
            }
        });
        miniGameLaunchScheduler4.LIZ().requestAppInfoSuccess(gameAppInfo);
        fileDao.markLaunchVersionCode();
        BdpTask.Builder builder2 = new BdpTask.Builder();
        builder2.delayedMillis(5000L);
        builder2.runnable(new ALambdaS842S0100000_11(miniGameLaunchScheduler4, 424));
        builder2.start();
        ((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZ().miniAppDownloadInstallProgress(10);
        if (!((MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2).LIZ.e.isCloudNormalGame()) {
            MiniGameLaunchScheduler miniGameLaunchScheduler5 = (MiniGameLaunchScheduler) aLambdaS180S1200000_11.l2;
            String str = aLambdaS180S1200000_11.s0;
            miniGameLaunchScheduler5.getClass();
            Chain.Companion.create().map(new ALambdaS180S1200000_11(fileDao, str, miniGameLaunchScheduler5, 30)).join(AFLambdaS424S0000000_11.get$arr$(158)).start();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(String str, PreloadEntryType.StartNextContext startNextContext, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = startNextContext;
        this.l2 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(String str, AppConfig appConfig, PluginFileDao pluginFileDao, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = appConfig;
        this.l2 = pluginFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(String str, SchemaInfo.VersionType versionType, com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = versionType;
        this.l2 = miniAppAppRouterServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(String str, SchemaInfo.VersionType versionType, MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = versionType;
        this.l2 = miniAppAppRouterServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS180S1200000_11(String str, String str2, JSONObject jSONObject, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(String str, Context context, TriggerType triggerType, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
        this.l2 = triggerType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(String str, AppConfig appConfig, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = appConfig;
        this.l2 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S1200000_11(BdpAppContext bdpAppContext, String str, PreloadEntryType preloadEntryType, int i) {
        super(2);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.l2 = preloadEntryType;
    }
}
