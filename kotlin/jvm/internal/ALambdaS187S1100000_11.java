package kotlin.jvm.internal;

import O.O;
import X.C0IZA;
import X.C0IZJ;
import X.C0JFO;
import X.C473250IaO;
import X.C473260IaP;
import X.C482860Ipt;
import X.C486520Ivn;
import X.C491680J9v;
import X.RunnableC481520Inj;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchAppServiceImpl;
import com.bytedance.bdp.app.interactgame.process.ipc.host.HostProcessBridge;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextCreator;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.ReusePkgManager;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.requester.IpcRequestUtils;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.LogOperator;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.mime.JsonRequestBody;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.BdpPerfToolsUtils;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.UnityGameManagerServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIBar;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGlRealLauncher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.cloudminigame.base.XPlayState;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.launchschedule.UnityGameLaunchService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.livecast.view.CastFloatMessageDialog;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.userrecord.UserRecordContextService;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.BatmanManagerDefaultImpl;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayManagerInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayViewInterface;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.JsRuntimeDebugger;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager;
import com.tt.miniapp.business.launch.LaunchAppServiceImpl;
import com.tt.miniapp.debug.remote.DebugEventHelper;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.dialog.LoadHelper;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.kernel.WebKernelSwitcherComponent;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.page.AppbrandTabController;
import com.tt.miniapp.process.bdpipc.host.CommonHostProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.report.analysis.RuntimeContextLogServiceImpl;
import com.tt.miniapp.report.pagetimeline.CollectEndType;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import com.tt.miniapp.userecord.UsedRecordContextService;
import com.tt.miniapp.util.ToolUtils;
import com.tt.miniapp.video.base.PreloadVideoMgr;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.optimize.TTVideoOptimizeLogic;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.webbridge.WebBridge;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS187S1100000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(WebView webView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = webView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(TMIRuntime tMIRuntime, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = tMIRuntime;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(BdpAppContext bdpAppContext, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(UnityGameWebGlRealLauncher unityGameWebGlRealLauncher, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = unityGameWebGlRealLauncher;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(TMGRuntime tMGRuntime, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = tMGRuntime;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(GameTimeline gameTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = gameTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(BatmanManagerDefaultImpl batmanManagerDefaultImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = batmanManagerDefaultImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(JsRuntimeDebugger jsRuntimeDebugger, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = jsRuntimeDebugger;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(LaunchAppServiceImpl launchAppServiceImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = launchAppServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(RemoteDebugManager remoteDebugManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = remoteDebugManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(TMARuntime tMARuntime, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = tMARuntime;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(AppbrandTabController appbrandTabController, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = appbrandTabController;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(BaseWebView baseWebView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseWebView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(String str, Application application, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(String str, Context context, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(String str, View view, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(String str, SchemaInfo schemaInfo, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(String str, UnityGameManagerServiceImpl unityGameManagerServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = unityGameManagerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(String str, RuntimeContextLogServiceImpl runtimeContextLogServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = runtimeContextLogServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(String str, UsedRecordContextService usedRecordContextService, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = usedRecordContextService;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        CastFloatMessageDialog castFloatMessageDialog = ((MiniGameLiveCastService) aLambdaS187S1100000_11.l1).castDialog;
        if (castFloatMessageDialog != null) {
            castFloatMessageDialog.updateAudienceMessage(aLambdaS187S1100000_11.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((BaseWebView) aLambdaS187S1100000_11.l1).evaluateJavascript(aLambdaS187S1100000_11.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((WebView) aLambdaS187S1100000_11.l1).evaluateJavascript(aLambdaS187S1100000_11.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((PageTimeline) aLambdaS187S1100000_11.l1).collectEnd(aLambdaS187S1100000_11.s0, CollectEndType.Timeout.INSTANCE, "collect lcp timeout");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((PageTimeline) aLambdaS187S1100000_11.l1).startPerfWaterLevelTask(aLambdaS187S1100000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((PageTimeline) aLambdaS187S1100000_11.l1).xPluginLoadResult(aLambdaS187S1100000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((WebBridge.WebBridgeAsyncApiCallbackExecutor) aLambdaS187S1100000_11.l1).webView.evaluateJavascript(aLambdaS187S1100000_11.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        WebBridge.DocumentReadyCallback documentReadyCallback = ((WebBridge) aLambdaS187S1100000_11.l1).mDocReadyCallback;
        if (documentReadyCallback != null) {
            documentReadyCallback.onReady(aLambdaS187S1100000_11.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((WebBridge) aLambdaS187S1100000_11.l1).baseWebView.evaluateJavascript(aLambdaS187S1100000_11.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((GameTimeline) aLambdaS187S1100000_11.l1).reportFPAndTTIDiagnose(true);
        ((GameTimeline) aLambdaS187S1100000_11.l1).collectEnd(aLambdaS187S1100000_11.s0, new C0IZJ() { // from class: X.0IZK
        }, "collect fp timeout");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        BdpPreloadTimelineUtil.lynxEnvInitStart(aLambdaS187S1100000_11.s0);
        ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).ensureEnvInit((Application) aLambdaS187S1100000_11.l1);
        BdpPreloadTimelineUtil.lynxEnvInitSuc(aLambdaS187S1100000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((PageTimeline) ((LaunchAppServiceImpl) aLambdaS187S1100000_11.l1).getAppContext().getService(PageTimeline.class)).willRestart(null, aLambdaS187S1100000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((PageTimeline) ((LaunchAppServiceImpl) aLambdaS187S1100000_11.l1).getAppContext().getService(PageTimeline.class)).willRestart(null, aLambdaS187S1100000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        BdpAppContext appContext = ((RemoteDebugManager) aLambdaS187S1100000_11.l1).getAppContext();
        String method = aLambdaS187S1100000_11.s0;
        Intrinsics.checkNotNullExpressionValue(method, "method");
        DebugEventHelper.mpRemoteDebugCommonMonitor(appContext, "v8", method);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        BdpAppContext appContext = ((RemoteDebugManager) aLambdaS187S1100000_11.l1).getAppContext();
        String method = aLambdaS187S1100000_11.s0;
        Intrinsics.checkNotNullExpressionValue(method, "method");
        DebugEventHelper.mpRemoteDebugCommonMonitor(appContext, "webview", method);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((BasicUiService) ((RemoteDebugManager) aLambdaS187S1100000_11.l1).getAppContext().getService(BasicUiService.class)).showToast(aLambdaS187S1100000_11.s0, 1L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        ((PageTimeline) aLambdaS187S1100000_11.l1).loadFailed(aLambdaS187S1100000_11.s0, new ErrorCodeEvent(ErrorCode.JSCORE.NOT_READY_IN_TIME, "doubleReady timeout", null, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        Event.Builder builder = Event.builder("mp_write_review_btn_show", (BdpAppContext) aLambdaS187S1100000_11.l1, null, null);
        builder.kv("order_id", aLambdaS187S1100000_11.s0);
        builder.kv("button_location", "review_prompt");
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        PreloadVideoMgr.preloadTTVideoEngine = TTBaseVideoController.createVideoEngineCommon((Context) aLambdaS187S1100000_11.l1, aLambdaS187S1100000_11.s0);
        TTVideoOptimizeLogic.INSTANCE.getCodecCount();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        String str;
        TextView textView = ((GLiveUIBar) aLambdaS187S1100000_11.l1).mAudienceNum;
        if (TextUtils.isEmpty(aLambdaS187S1100000_11.s0)) {
            str = "0";
        } else {
            str = aLambdaS187S1100000_11.s0;
        }
        textView.setText(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        String str;
        TextView textView = ((GLiveUIBar) aLambdaS187S1100000_11.l1).mPraiseNum;
        if (TextUtils.isEmpty(aLambdaS187S1100000_11.s0)) {
            str = "0";
        } else {
            str = aLambdaS187S1100000_11.s0;
        }
        textView.setText(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("----bindView----btm:");
        sb.append(aLambdaS187S1100000_11.s0);
        sb.append("----viewInst:");
        sb.append(System.identityHashCode((View) aLambdaS187S1100000_11.l1));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        int iIntValue;
        GameTimeline gameTimeline = (GameTimeline) aLambdaS187S1100000_11.l1;
        String str = aLambdaS187S1100000_11.s0;
        LoadFailedType.ReadyTimeout readyTimeout = LoadFailedType.ReadyTimeout.INSTANCE;
        String code = ErrorCode.JSCORE.TMG_GAME_JS_READY_TIMEOUT.getCode();
        Intrinsics.checkNotNullExpressionValue(code, "TMG_GAME_JS_READY_TIMEOUT.code");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(code);
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 5113;
        }
        gameTimeline.loadFailed(str, readyTimeout, "gameJsReady timeout", iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        BdpNetworkManager bdpNetworkManagerWith = BdpNetworkManager.Companion.with(((UserRecordContextService) aLambdaS187S1100000_11.l1).getAppContext().getApplicationContext());
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(((UserRecordContextService) aLambdaS187S1100000_11.l1).getAppContext(), aLambdaS187S1100000_11.s0, BdpFromSource.merge);
        builder.addBdpCommonParams(true);
        builder.addHostCommonParams(true);
        builder.get();
        bdpNetworkManagerWith.queueRequest(builder.build(), new BdpRequestCallback() { // from class: X.0JN0
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onCancel(int i, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onStart(int i) {
                BdpLogger.d("UsedRecordContextService", "upload_using_info start");
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("upload_using_info finish: ");
                sb.append(response);
                BdpLogger.d("UsedRecordContextService", StringBuilderCache.release(sb));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS187S1100000_11 aLambdaS187S1100000_11) throws JSONException {
        RemoteDebugManager remoteDebugManager = ((JsRuntimeDebugger) aLambdaS187S1100000_11.l1).mRemoteDebugManager;
        if (remoteDebugManager != null) {
            remoteDebugManager.sendToV8DevTool(new JSONObject(aLambdaS187S1100000_11.s0));
        }
        BdpAppContext appContext = ((JsRuntimeDebugger) aLambdaS187S1100000_11.l1).jsRuntime.getAppContext();
        if (appContext != null) {
            CommonHostProcessBridge.sendToRemoteDevTool(appContext.getUniqueId(), aLambdaS187S1100000_11.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        try {
            BdpLogger.i("MiniAppBaseInit", "finish all miniapp by ", aLambdaS187S1100000_11.s0);
            MiniAppLaunchInfoPool.finishAllApp();
            MiniAppLocalCacheManager.cleanAllMiniAppStorage((Application) aLambdaS187S1100000_11.l1, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.MiniAppBaseInit$finishAllMiniApp$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppBaseInit", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        BdpPreloadTimelineUtil.lynxEnvInitStart(aLambdaS187S1100000_11.s0);
        ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).ensureEnvInit((Application) aLambdaS187S1100000_11.l1);
        BdpPreloadTimelineUtil.lynxEnvInitSuc(aLambdaS187S1100000_11.s0);
        BdpPreloadTimelineUtil.adDependInitStart(aLambdaS187S1100000_11.s0);
        ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).initAdDepend();
        BdpPreloadTimelineUtil.adDependInitSuc(aLambdaS187S1100000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        Application applicationContext = ((InteractLaunchAppServiceImpl) aLambdaS187S1100000_11.l1).getAppContext().getApplicationContext();
        String appId = ((InteractLaunchAppServiceImpl) aLambdaS187S1100000_11.l1).getAppContext().getAppInfo().getAppId();
        Intrinsics.checkNotNull(appId);
        SchemaInfo schemeInfo = ((InteractLaunchAppServiceImpl) aLambdaS187S1100000_11.l1).getAppContext().getAppInfo().getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        HostProcessBridge.LIZLLL(applicationContext, appId, schemeInfo.toSchema(), aLambdaS187S1100000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        Activity currentActivity;
        if (!((TMARuntime) aLambdaS187S1100000_11.l1).isBackground()) {
            BdpAppContext bdpAppContext = ((TMARuntime) aLambdaS187S1100000_11.l1).mAppContext;
            if (bdpAppContext != null && (currentActivity = bdpAppContext.getCurrentActivity()) != null) {
                final TMARuntime tMARuntime = (TMARuntime) aLambdaS187S1100000_11.l1;
                final String str = aLambdaS187S1100000_11.s0;
                if (!currentActivity.isFinishing()) {
                    LoadHelper.showJscMemoryLowDialog(currentActivity, new Runnable() { // from class: com.tt.miniapp.jsbridge.TMARuntime$jscFatal$1$1$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            tMARuntime.finishProcessOrMiniApp(str);
                        }
                    });
                }
            }
        } else {
            ((TMARuntime) aLambdaS187S1100000_11.l1).finishProcessOrMiniApp(aLambdaS187S1100000_11.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        byte[] bArrSyncLoadMainPkgFileDao = ((AbsPkgSource) ((AppbrandTabController) aLambdaS187S1100000_11.l1).mAppContext.getService(AbsPkgSource.class)).syncLoadMainPkgFileDao(aLambdaS187S1100000_11.s0);
        if (bArrSyncLoadMainPkgFileDao != null && bArrSyncLoadMainPkgFileDao.length != 0) {
            ((AppbrandTabController) aLambdaS187S1100000_11.l1).mSelectDrawable = ToolUtils.decodeByteArray(bArrSyncLoadMainPkgFileDao);
            BdpPool.runOnMain(new ALambdaS842S0100000_11((AppbrandTabController) aLambdaS187S1100000_11.l1, 596));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        byte[] bArrSyncLoadMainPkgFileDao = ((AbsPkgSource) ((AppbrandTabController) aLambdaS187S1100000_11.l1).mAppContext.getService(AbsPkgSource.class)).syncLoadMainPkgFileDao(aLambdaS187S1100000_11.s0);
        if (bArrSyncLoadMainPkgFileDao != null && bArrSyncLoadMainPkgFileDao.length != 0) {
            ((AppbrandTabController) aLambdaS187S1100000_11.l1).mUnSelectDrawable = ToolUtils.decodeByteArray(bArrSyncLoadMainPkgFileDao);
            BdpPool.runOnMain(new ALambdaS842S0100000_11((AppbrandTabController) aLambdaS187S1100000_11.l1, 597));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        Activity currentActivity;
        if (!((TMIRuntime) aLambdaS187S1100000_11.l1).isBackground()) {
            BdpAppContext bdpAppContext = ((TMIRuntime) aLambdaS187S1100000_11.l1).mAppContext;
            if (bdpAppContext != null && (currentActivity = bdpAppContext.getCurrentActivity()) != null) {
                final TMIRuntime tMIRuntime = (TMIRuntime) aLambdaS187S1100000_11.l1;
                final String str = aLambdaS187S1100000_11.s0;
                if (!currentActivity.isFinishing()) {
                    BdpPool.runOnMain(new RunnableC481520Inj(ResUtils.getString(R.string.__res_0x7f1159db), currentActivity, new Runnable() { // from class: com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime$jscFatal$1$1$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            tMIRuntime.finishGame(str);
                        }
                    }));
                }
            }
        } else {
            ((TMIRuntime) aLambdaS187S1100000_11.l1).finishGame(aLambdaS187S1100000_11.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS187S1100000_11 aLambdaS187S1100000_11) throws JSONException {
        String schema;
        BdpNetworkManager bdpNetworkManagerWith = BdpNetworkManager.Companion.with(((UserRecordContextService) aLambdaS187S1100000_11.l1).getAppContext().getApplicationContext());
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(((UserRecordContextService) aLambdaS187S1100000_11.l1).getAppContext(), aLambdaS187S1100000_11.s0, BdpFromSource.merge);
        builder.addBdpCommonParams(true);
        builder.addHostCommonParams(true);
        JSONObject jSONObject = new JSONObject();
        SchemaInfo schemeInfo = ((UserRecordContextService) aLambdaS187S1100000_11.l1).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
            schema = "";
        }
        jSONObject.put("schema", schema);
        builder.post(new JsonRequestBody(jSONObject));
        BdpNetRequest bdpNetRequestBuild = builder.build();
        final UserRecordContextService userRecordContextService = (UserRecordContextService) aLambdaS187S1100000_11.l1;
        bdpNetworkManagerWith.queueRequest(bdpNetRequestBuild, new BdpRequestCallback() { // from class: X.0JMy
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onCancel(int i, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onStart(int i) {
                BdpLogger.d("UsedRecordContextService", "record/update start");
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("record/update finish: ");
                sb.append(response);
                BdpLogger.d("UsedRecordContextService", StringBuilderCache.release(sb));
                userRecordContextService.hasUpdateRecentlyUsedRecord = true;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        String appId;
        if (Intrinsics.areEqual(aLambdaS187S1100000_11.s0, "child_shared")) {
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            C486520Ivn.LIZIZ(application);
            ExtraParams extraParamsCreate = ExtraParams.Companion.create((Map<String, String>) null);
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS187S1100000_11.l1;
            if (schemaInfo == null || (appId = schemaInfo.getAppId()) == null) {
                appId = "";
            }
            extraParamsCreate.setAppID(appId);
            Application application2 = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application2, "getApplication()");
            MiniAppLaunchInfoPool.preloadChildProcess(application2, PreloadEntryType.Launch.INSTANCE, "", extraParamsCreate);
        } else {
            SchemaInfo schemaInfo2 = (SchemaInfo) aLambdaS187S1100000_11.l1;
            if (schemaInfo2 == null || !schemaInfo2.isLiveInteractTool()) {
                Lazy<MiniAppContextCreator> lazy = MiniAppContextCreator.LIZ;
                AppContextManager.preloadContext(C482860Ipt.LIZ(), "", PreloadEntryType.Launch.INSTANCE.name, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS187S1100000_11 aLambdaS187S1100000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phase", "");
        try {
            jSONObject.put("data", new JSONObject(aLambdaS187S1100000_11.s0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.rep1.ana1.RuntimeContextLogServiceImpl$routeExtra$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(TuplesKt.to("type", MiPushMessage.KEY_EXTRA));
        arrayList.add(TuplesKt.to("name", "route"));
        arrayList.add(TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
        LogOperator operator = ((RuntimeContextLogServiceImpl) aLambdaS187S1100000_11.l1).getOperator();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
        operator.saveCollectLogs(arrayList, "info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        RouteIdData routeIdDataRemove;
        BdpAppContextLogger log = ((PageTimeline) aLambdaS187S1100000_11.l1).getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#releaseRouteId routeId=");
        sb.append(aLambdaS187S1100000_11.s0);
        log.i("PageTimeLine", StringBuilderCache.release(sb));
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = PageTimeline.mPointsMap;
        String str = aLambdaS187S1100000_11.s0;
        synchronized (concurrentHashMap) {
            routeIdDataRemove = concurrentHashMap.remove(str);
        }
        if (routeIdDataRemove != null) {
            routeIdDataRemove.getCollectEvent().clear();
            routeIdDataRemove.routeToPageMap.clear();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.tt.miniapp.userecord.UsedRecordContextService$updateRecentlyUsedRecordInner$1$2] */
    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS187S1100000_11 aLambdaS187S1100000_11) throws JSONException {
        String schema;
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod("POST");
        bdpRequest.setUrl(aLambdaS187S1100000_11.s0);
        bdpRequest.setFromSource(BdpRequest.FromSource.merge);
        bdpRequest.setNeedAddCommonParam(true);
        bdpRequest.setHeaders(BdpRequestHelper.INSTANCE.getBdpCommonParams(((UsedRecordContextService) aLambdaS187S1100000_11.l1).getAppContext().getAppInfo()));
        JSONObject jSONObject = new JSONObject();
        SchemaInfo schemeInfo = ((UsedRecordContextService) aLambdaS187S1100000_11.l1).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
            schema = "";
        }
        jSONObject.put("schema", schema);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …\n            }.toString()");
        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        bdpRequest.setData(bytes);
        Lazy lazy = IpcRequestUtils.LIZ;
        final UsedRecordContextService usedRecordContextService = (UsedRecordContextService) aLambdaS187S1100000_11.l1;
        IpcRequestUtils.LIZ(bdpRequest, new BdpResponseListener() { // from class: com.tt.miniapp.userecord.UsedRecordContextService$updateRecentlyUsedRecordInner$1$2
            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public void onResponse(BdpResponse bdpResponse) {
                usedRecordContextService.hasUpdateRecentlyUsedRecord = true;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        File[] fileArrListFiles;
        File file = new File(((IBdpWebGLService) BdpManager.getInst().getService(IBdpWebGLService.class)).getWebGLAppIdDir(aLambdaS187S1100000_11.s0, ((UnityGameManagerServiceImpl) aLambdaS187S1100000_11.l1).getAppContext().getAppInfo().getVersionType().name()));
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            C491680J9v.LIZLLL(file);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clean old webgl root: ");
            sb.append(file.getAbsolutePath());
            BdpLogger.i("UnityGameManagerServiceImpl", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        final Activity currentActivity = ((UnityGameWebGlRealLauncher) aLambdaS187S1100000_11.l1).appContext.getCurrentActivity();
        if (currentActivity != null) {
            String str = aLambdaS187S1100000_11.s0;
            final UnityGameWebGlRealLauncher unityGameWebGlRealLauncher = (UnityGameWebGlRealLauncher) aLambdaS187S1100000_11.l1;
            BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
            BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
            builder.setParams(null);
            builder.setTitle("启动失败");
            builder.setContent(str);
            builder.setCancelText("退出");
            builder.showCancel(true);
            builder.setConfirmText("重启");
            builder.setConfirmColor(null);
            bdpHostBaseUIService.showModal(currentActivity, builder.build(), new BdpShowModalCallback() { // from class: com.bytedance.minigame.webglgame.launch.UnityGameWebGlRealLauncher$onError$1$1$1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str2) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str2);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onCancelClick() {
                    currentActivity.finishAndRemoveTask();
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClick() {
                    UnityGameLaunchService unityGameLaunchService = (UnityGameLaunchService) unityGameWebGlRealLauncher.appContext.getService(UnityGameLaunchService.class);
                    UnityGameWebGlRealLauncher unityGameWebGlRealLauncher2 = unityGameWebGlRealLauncher;
                    unityGameLaunchService.startLaunch(unityGameWebGlRealLauncher2.appContext, unityGameWebGlRealLauncher2.launchData).start();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        Activity currentActivity;
        ForeBackgroundService foreBackgroundService;
        BdpAppContext bdpAppContext = ((TMGRuntime) aLambdaS187S1100000_11.l1).LJIIIZ;
        if (bdpAppContext != null && (foreBackgroundService = (ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)) != null && foreBackgroundService.isBackground()) {
            ((TMGRuntime) aLambdaS187S1100000_11.l1).finishProcessOrMiniApp(aLambdaS187S1100000_11.s0);
        } else {
            BdpAppContext bdpAppContext2 = ((TMGRuntime) aLambdaS187S1100000_11.l1).LJIIIZ;
            if (bdpAppContext2 != null && (currentActivity = bdpAppContext2.getCurrentActivity()) != null) {
                final TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS187S1100000_11.l1;
                final String str = aLambdaS187S1100000_11.s0;
                if (!currentActivity.isFinishing()) {
                    BdpPool.runOnMain(new RunnableC481520Inj(ResUtils.getString(R.string.__res_0x7f1159db), currentActivity, new Runnable() { // from class: X.0IY0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            tMGRuntime.finishProcessOrMiniApp(str);
                        }
                    }));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        try {
            BdpAppContext bdpAppContext = ((BatmanManagerDefaultImpl) aLambdaS187S1100000_11.l1).LJIIIZ;
            Intrinsics.checkNotNull(bdpAppContext);
            C0JFO.LIZIZ(bdpAppContext).removeCallbackInternal();
            XplayViewInterface xplayViewInterface = ((BatmanManagerDefaultImpl) aLambdaS187S1100000_11.l1).LJFF;
            if (xplayViewInterface != null) {
                xplayViewInterface.stop();
            }
            XplayManagerInterface xplayManagerInterfaceCreateXplayManager = XGroundPlayerService.Companion.get().createXplayManager();
            if (xplayManagerInterfaceCreateXplayManager != null) {
                xplayManagerInterfaceCreateXplayManager.release();
            }
            BatmanManagerDefaultImpl batmanManagerDefaultImpl = (BatmanManagerDefaultImpl) aLambdaS187S1100000_11.l1;
            ViewGroup viewGroup = batmanManagerDefaultImpl.LJII;
            Intrinsics.checkNotNull(viewGroup);
            batmanManagerDefaultImpl.LJIIL(viewGroup);
            BatmanManagerDefaultImpl batmanManagerDefaultImpl2 = (BatmanManagerDefaultImpl) aLambdaS187S1100000_11.l1;
            batmanManagerDefaultImpl2.LJ = XPlayState.STOP;
            batmanManagerDefaultImpl2.muteAudio(false);
            BdpAppContext appContext = ((BatmanManagerDefaultImpl) aLambdaS187S1100000_11.l1).LJIIIZ;
            Intrinsics.checkNotNull(appContext);
            String stopFrom = aLambdaS187S1100000_11.s0;
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(stopFrom, "stopFrom");
            C473260IaP c473260IaP = new C473260IaP("mp_stop_cloud_game_show_client", appContext, null, null);
            c473260IaP.LIZIZ(Long.valueOf(System.currentTimeMillis() - C473250IaO.LIZ), "cloud_during");
            c473260IaP.LIZIZ(stopFrom, "stop_from");
            c473260IaP.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.clo1.BatmanManagerDefaultImpl$stopCloudGame$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BatmanManagerDefaultImpl", "stopCloudGame errr ", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        FragmentActivity currentNotFinishedActivity = ((WebKernelSwitcherComponent) aLambdaS187S1100000_11.l1).getMiniAppContext().getCurrentNotFinishedActivity();
        if (currentNotFinishedActivity != null) {
            WebKernelSwitcherComponent webKernelSwitcherComponent = (WebKernelSwitcherComponent) aLambdaS187S1100000_11.l1;
            String str = aLambdaS187S1100000_11.s0;
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(currentNotFinishedActivity);
            duxAlertDialogBuilder.title(webKernelSwitcherComponent.getMiniAppContext().getApplicationContext().getString(R.string.__res_0x7f115af6));
            duxAlertDialogBuilder.message(webKernelSwitcherComponent.getMiniAppContext().getApplicationContext().getString(R.string.__res_0x7f115af5));
            String string = webKernelSwitcherComponent.getMiniAppContext().getApplicationContext().getString(R.string.__res_0x7f115af3);
            Intrinsics.checkNotNullExpressionValue(string, "miniAppContext.applicati…m_switcher_dialog_cancel)");
            duxAlertDialogBuilder.negativeButton(string, new ALambdaS230S1100000_11(webKernelSwitcherComponent, str, 104));
            String string2 = webKernelSwitcherComponent.getMiniAppContext().getApplicationContext().getString(R.string.__res_0x7f115af4);
            Intrinsics.checkNotNullExpressionValue(string2, "miniAppContext.applicati…_switcher_dialog_confirm)");
            duxAlertDialogBuilder.positiveButton(string2, new ALambdaS230S1100000_11(webKernelSwitcherComponent, str, 105));
            duxAlertDialogBuilder.cancelable(false);
            duxAlertDialogBuilder.show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS187S1100000_11 aLambdaS187S1100000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phase", "");
            String it = new JSONObject(aLambdaS187S1100000_11.s0).optString("x-tt-logid");
            Intrinsics.checkNotNullExpressionValue(it, "it");
            if (it.length() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("logId", it);
                jSONObject.put("data", jSONObject2);
                ArrayList arrayList = new ArrayList();
                arrayList.add(TuplesKt.to("type", "env"));
                arrayList.add(TuplesKt.to("name", "suffix_meta"));
                arrayList.add(TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
                LogOperator operator = ((RuntimeContextLogServiceImpl) aLambdaS187S1100000_11.l1).getOperator();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
                operator.saveCollectLogs(arrayList, "info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.rep1.ana1.RuntimeContextLogServiceImpl$suffixMetaEnv$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS187S1100000_11 aLambdaS187S1100000_11) throws JSONException {
        Object objValueOf;
        ConcurrentHashMap<String, com.minigame.merge.miniapp.report.gametimeline.RouteIdData> concurrentHashMap = GameTimeline.mPointsMap;
        String str = aLambdaS187S1100000_11.s0;
        synchronized (concurrentHashMap) {
            com.minigame.merge.miniapp.report.gametimeline.RouteIdData routeIdData = concurrentHashMap.get(str);
            if (routeIdData != null) {
                JSONArray jSONArray = routeIdData.LJ;
                routeIdData.LJ = new JSONArray();
                for (Map.Entry entry : ((HashMap) routeIdData.LJIJI.getValue()).entrySet()) {
                    if (((C0IZA) entry.getValue()).LIZIZ) {
                        ((C0IZA) entry.getValue()).LIZIZ = false;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", entry.getKey());
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject.put("params", jSONObject2);
                        if (Intrinsics.areEqual(entry.getKey(), "diagnose_point")) {
                            routeIdData.LJIJ = true;
                        }
                        jSONObject2.put("points", ((C0IZA) entry.getValue()).LIZ);
                        if (((C0IZA) entry.getValue()).LIZJ.length() > 0) {
                            jSONObject.put("common", ((C0IZA) entry.getValue()).LIZJ);
                        }
                        jSONArray.put(jSONObject);
                    }
                }
                if (jSONArray.length() != 0) {
                    String string = jSONArray.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
                    ((GameTimeline) aLambdaS187S1100000_11.l1).getAppContext().getLog().i("GameTimeline", O.C("#flushEvent routeId=", aLambdaS187S1100000_11.s0, " hasCollectDiagnose=", Boolean.valueOf(routeIdData.LJIJ), " points=", string));
                    C473260IaP c473260IaP = new C473260IaP("mp_page_timeline", null, null, null);
                    c473260IaP.LIZ.kv("route_id", aLambdaS187S1100000_11.s0);
                    c473260IaP.LIZ.kv("points", string);
                    c473260IaP.LIZ.kv("_param_for_special", "micro_game");
                    c473260IaP.LIZ.kv("tech_type", ((GameTimeline) aLambdaS187S1100000_11.l1).getAppContext().getAppInfo().getTechType());
                    MetaInfo metaInfo = ((GameTimeline) aLambdaS187S1100000_11.l1).getAppContext().getAppInfo().getMetaInfo();
                    if (metaInfo != null) {
                        objValueOf = Integer.valueOf(metaInfo.mixType);
                    } else {
                        objValueOf = "0";
                    }
                    c473260IaP.LIZ.kv("mix_type", objValueOf);
                    c473260IaP.LIZ();
                    ((GameTimeline) aLambdaS187S1100000_11.l1).forceTeaFlush();
                    if (BdpPerfToolsUtils.IS_SAVE_PAGE_TIMELINE) {
                        BdpPerfToolsUtils.savePageTimeLine(((GameTimeline) aLambdaS187S1100000_11.l1).getAppContext().getApplicationContext(), aLambdaS187S1100000_11.s0, jSONArray);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS187S1100000_11 aLambdaS187S1100000_11) {
        boolean zOptBoolean;
        String[] list;
        JSONObject settingJson;
        JSONObject settingJson2;
        if (!ProcessManager.isAppXProcessExist() && !ProcessManager.hasGameProcessExist() && !ProcessManager.hasUnityGameProcessExist()) {
            MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
            SystemClock.elapsedRealtime();
            Context context = (Context) aLambdaS187S1100000_11.l1;
            String[] list2 = MiniAppFileManager.getAppBaseDir(context).list();
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (String str : list2) {
                    if (StringsKt__StringsJVMKt.endsWith$default(str, ".lock", false, 2, null)) {
                        arrayList.add(str);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default((String) it.next(), ".lock", "", false, 4, (Object) null);
                    if (!MiniAppFileManager.getAppDir(context, strReplace$default).exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(MiniAppFileManager.getLockFile(context, strReplace$default));
                    }
                }
            }
            HashSet<String> hashSetLIZ = MiniAppFileManager.LIZ((Context) aLambdaS187S1100000_11.l1);
            Iterator<String> it2 = hashSetLIZ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    String appId = it2.next();
                    if (ProcessManager.getBindLaunchInfo(appId) != null) {
                        break;
                    }
                    Context context2 = (Context) aLambdaS187S1100000_11.l1;
                    Intrinsics.checkNotNullExpressionValue(appId, "appId");
                    MiniAppPkgCleaner.LJFF(context2, appId, MiniAppPkgCleaner.TriggerFrom.SDK_INIT);
                } else {
                    MiniAppPkgCleaner.LIZ.getClass();
                    BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
                    if (bdpHostSettingService != null && (settingJson2 = bdpHostSettingService.getSettingJson("bdp_unity_webgl_clean_bugfix")) != null) {
                        zOptBoolean = settingJson2.optBoolean("enable", false);
                    } else {
                        zOptBoolean = false;
                    }
                    if (zOptBoolean) {
                        try {
                            Set<String> setMinus = SetsKt___SetsKt.minus(CollectionsKt___CollectionsKt.toSet(((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).getAllWebGLAppIds()), (Iterable) hashSetLIZ);
                            if (!setMinus.isEmpty()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("#checkNeedAfreshCleanFailedPkg delete last delete failed webgl ");
                                sb.append(setMinus);
                                BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
                                for (String str2 : setMinus) {
                                    if (ProcessManager.getBindLaunchInfo(str2) == null) {
                                        ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).afreshCleanFailedWebGL(str2);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.lau2.min54", "chneeafrcle1faipk", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkNeedAfreshCleanFailedPkg, error:");
                            sb2.append(th.getMessage());
                            BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb2));
                        }
                    }
                    MiniAppPkgCleaner.LIZ.getClass();
                    BdpHostSettingService bdpHostSettingService2 = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
                    if (bdpHostSettingService2 != null && (settingJson = bdpHostSettingService2.getSettingJson("bdp_unity_native_clean_bugfix")) != null && settingJson.optBoolean("enable", false)) {
                        try {
                            Set<String> setMinus2 = SetsKt___SetsKt.minus(CollectionsKt___CollectionsKt.toSet(((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).getAllUnityNativeAppIds()), (Iterable) hashSetLIZ);
                            if (!setMinus2.isEmpty()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("#checkNeedAfreshCleanFailedUnityNative delete last delete failed unity native ");
                                sb3.append(setMinus2);
                                BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb3));
                                for (String str3 : setMinus2) {
                                    if (ProcessManager.getBindLaunchInfo(str3) == null) {
                                        ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).afreshCleanFailedUnityNative(str3);
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.lau2.min54", "chneeafrcle1faiuni1nat", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("checkNeedAfreshCleanFailedUnityNative, error:");
                            sb4.append(th2.getMessage());
                            BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb4));
                        }
                    }
                    MiniAppPkgCleaner miniAppPkgCleaner2 = MiniAppPkgCleaner.LIZ;
                    SystemClock.elapsedRealtime();
                    Context context3 = (Context) aLambdaS187S1100000_11.l1;
                    Lazy lazy = ReusePkgManager.LIZ;
                    Intrinsics.checkNotNullParameter(context3, "context");
                    if (((Boolean) ReusePkgManager.LIZIZ.getValue()).booleanValue() && (list = new File(MiniAppFileManager.getAppBaseDir(context3), "reuse_packages").list()) != null && list.length != 0) {
                        HashSet<String> hashSetLIZ2 = MiniAppFileManager.LIZ(context3);
                        HashSet hashSet = new HashSet();
                        Iterator<String> it3 = hashSetLIZ2.iterator();
                        while (it3.hasNext()) {
                            String id = it3.next();
                            Intrinsics.checkNotNullExpressionValue(id, "id");
                            String[] list3 = MiniAppFileManager.getAppVerDir(context3, id, MiniAppFileManager.LIZLLL(context3, id), RequestType.normal).list();
                            if (list3 != null) {
                                for (String it4 : list3) {
                                    Intrinsics.checkNotNullExpressionValue(it4, "it");
                                    if (StringsKt__StringsJVMKt.endsWith$default(it4, ".pkglink", false, 2, null)) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        String strSubstring = it4.substring(0, it4.length() - 8);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        sb5.append(strSubstring);
                                        sb5.append(".pkg");
                                        hashSet.add(StringBuilderCache.release(sb5));
                                    }
                                }
                            }
                        }
                        File[] fileArrListFiles = new File(MiniAppFileManager.getAppBaseDir(context3), "reuse_packages").listFiles();
                        if (fileArrListFiles != null) {
                            for (File file : fileArrListFiles) {
                                String name = file.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                                if (StringsKt__StringsJVMKt.endsWith$default(name, ".pkg", false, 2, null) && !hashSet.contains(file.getName())) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(WebKernelSwitcherComponent webKernelSwitcherComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = webKernelSwitcherComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(PageTimeline pageTimeline, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageTimeline;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(MiniGameLiveCastService miniGameLiveCastService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameLiveCastService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(WebBridge.WebBridgeAsyncApiCallbackExecutor webBridgeAsyncApiCallbackExecutor, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = webBridgeAsyncApiCallbackExecutor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(GLiveUIBar gLiveUIBar, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = gLiveUIBar;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(InteractLaunchAppServiceImpl interactLaunchAppServiceImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactLaunchAppServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(UserRecordContextService userRecordContextService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = userRecordContextService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1100000_11(WebBridge webBridge, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = webBridge;
        this.s0 = str;
    }
}
