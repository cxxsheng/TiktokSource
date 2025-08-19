package kotlin.jvm.internal;

import X.C0IY6;
import X.C0JJ3;
import X.C472290IXg;
import X.C474850Icy;
import X.C482270Iow;
import X.C482310Ip0;
import X.C483960Irf;
import X.C491680J9v;
import X.InterfaceC487070Iwg;
import android.content.Context;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.webkit.ValueCallback;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime;
import com.bytedance.bdp.app.interactgame.biz.externalaccess.ExternalAccessService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.GameJsCoreService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.TMPRuntime;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.preload.MiniAppPreloadManager;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.UnityGameActivity;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.UnityGameLaunchServiceImpl;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg.CreateLoadSubPkgTaskHandlerSync;
import com.bytedance.minigame.preload.UnityGamePreloadManager;
import com.bytedance.minigame.preload.UnityGamePreloadTask;
import com.bytedance.minigame.webglgame.event.UnityWebGLErrorEvent;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLPrePackageLoadLauncher;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader;
import com.bytedance.minigame.webglgame.loader.StarkLoader;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastController;
import com.minigame.merge.miniapp.livecast.core.caster.GameEnginePushStreamCaster;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.livecast.core.caster.WindowCaptureCaster;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.ad.SplashAdView;
import com.tt.miniapp.ad.TimeOutType;
import com.tt.miniapp.component.livereservation.LiveReservationCardController;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.EnumJsType;
import com.tt.miniapp.jsbridge.JsFileExeTs;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper;
import com.tt.miniapp.livecast.core.MediaProjectorLiveCaster;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.report.pagetimeline.JsLoadStatus;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.settings.unisus.UnisusAppSettings;
import com.tt.miniapp.settings.unisus.UnisusMiniGameSettings;
import com.tt.miniapp.tmatest.TmaTestActivity;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import com.tt.miniapp.view.webcore.WebPageCache;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS998S0100000_11 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(InterfaceC487070Iwg interfaceC487070Iwg, int i) {
        super(3);
        this.$t = i;
        this.l0 = interfaceC487070Iwg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(TMIRuntime tMIRuntime, int i) {
        super(3);
        this.$t = i;
        this.l0 = tMIRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(GameJsCoreService gameJsCoreService, int i) {
        super(3);
        this.$t = i;
        this.l0 = gameJsCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(TMPRuntime tMPRuntime, int i) {
        super(3);
        this.$t = i;
        this.l0 = tMPRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(RegulusManager.Timing timing, int i) {
        super(3);
        this.$t = i;
        this.l0 = timing;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(3);
        this.$t = i;
        this.l0 = miniAppPkgSourcesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS998S0100000_11(AbsentValue absentValue, AbsentValue<N> absentValue2) {
        super(3);
        this.$t = absentValue2;
        this.l0 = absentValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS998S0100000_11(ICertainCall iCertainCall, ICertainCall<R, N> iCertainCall2) {
        super(3);
        this.$t = iCertainCall2;
        this.l0 = iCertainCall;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS998S0100000_11(IpcBaseCallback ipcBaseCallback, IpcBaseCallback<JSONObject> ipcBaseCallback2) {
        super(3);
        this.$t = ipcBaseCallback2;
        this.l0 = ipcBaseCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(UnityGameActivity unityGameActivity, int i) {
        super(3);
        this.$t = i;
        this.l0 = unityGameActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(ScGamePkgSourceImpl scGamePkgSourceImpl, int i) {
        super(3);
        this.$t = i;
        this.l0 = scGamePkgSourceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(UnityGameLaunchServiceImpl unityGameLaunchServiceImpl, int i) {
        super(3);
        this.$t = i;
        this.l0 = unityGameLaunchServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(CreateLoadSubPkgTaskHandlerSync createLoadSubPkgTaskHandlerSync, int i) {
        super(3);
        this.$t = i;
        this.l0 = createLoadSubPkgTaskHandlerSync;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(UnityGameWebGLPrePackageLoadLauncher unityGameWebGLPrePackageLoadLauncher, int i) {
        super(3);
        this.$t = i;
        this.l0 = unityGameWebGLPrePackageLoadLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(BaseBundleModel baseBundleModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = baseBundleModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(TMGRuntime tMGRuntime, int i) {
        super(3);
        this.$t = i;
        this.l0 = tMGRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(GameEnginePushStreamCaster gameEnginePushStreamCaster, int i) {
        super(3);
        this.$t = i;
        this.l0 = gameEnginePushStreamCaster;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(MiniGameLiveCastWrapper miniGameLiveCastWrapper, int i) {
        super(3);
        this.$t = i;
        this.l0 = miniGameLiveCastWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(WindowCaptureCaster windowCaptureCaster, int i) {
        super(3);
        this.$t = i;
        this.l0 = windowCaptureCaster;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(PkgSources pkgSources, int i) {
        super(3);
        this.$t = i;
        this.l0 = pkgSources;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(LiveReservationCardController liveReservationCardController, int i) {
        super(3);
        this.$t = i;
        this.l0 = liveReservationCardController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(JsRuntime jsRuntime, int i) {
        super(3);
        this.$t = i;
        this.l0 = jsRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(JscCoreService jscCoreService, int i) {
        super(3);
        this.$t = i;
        this.l0 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(TMARuntime tMARuntime, int i) {
        super(3);
        this.$t = i;
        this.l0 = tMARuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(JsWorker jsWorker, int i) {
        super(3);
        this.$t = i;
        this.l0 = jsWorker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(MediaProjectorLiveCaster mediaProjectorLiveCaster, int i) {
        super(3);
        this.$t = i;
        this.l0 = mediaProjectorLiveCaster;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, int i) {
        super(3);
        this.$t = i;
        this.l0 = miniAppLiveCastWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(com.tt.miniapp.livecast.core.WindowCaptureCaster windowCaptureCaster, int i) {
        super(3);
        this.$t = i;
        this.l0 = windowCaptureCaster;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(NativeNestWebViewLoadBase nativeNestWebViewLoadBase, int i) {
        super(3);
        this.$t = i;
        this.l0 = nativeNestWebViewLoadBase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(NestWebView nestWebView, int i) {
        super(3);
        this.$t = i;
        this.l0 = nestWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(WebJsFileResult webJsFileResult, int i) {
        super(3);
        this.$t = i;
        this.l0 = webJsFileResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS998S0100000_11(Function0 function0, Function0<Unit> function02) {
        super(3);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS998S0100000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<C474850Icy> objectRef2) {
        super(3);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    public static void com_tt_miniapp_livecast_core_MediaProjectorLiveCaster$releaseLiveCast$2_1568605139_android_media_projection_MediaProjection_stop$0(MediaProjection mediaProjection) {
        if (HeliosOptimize.shouldSkip(102102, mediaProjection)) {
            mediaProjection.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102102, mediaProjection, objArr)) {
            mediaProjection.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1568605139);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102102, "android/media/projection/MediaProjection", "stop", mediaProjection, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mediaProjection.stop();
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            case 20:
                return invoke$20(this, obj, obj2, obj3);
            case 21:
                return invoke$21(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2, obj3);
            case 24:
                return invoke$24(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2, obj3);
            case 26:
                return invoke$26(this, obj, obj2, obj3);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2, obj3);
            case 28:
                return invoke$28(this, obj, obj2, obj3);
            case 29:
                return invoke$29(this, obj, obj2, obj3);
            case 30:
                return invoke$30(this, obj, obj2, obj3);
            case 31:
                return invoke$31(this, obj, obj2, obj3);
            case 32:
                return invoke$32(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2, obj3);
            case 40:
                return invoke$40(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2, obj3);
            case 48:
                return invoke$48(this, obj, obj2, obj3);
            case 49:
                return invoke$49(this, obj, obj2, obj3);
            case 50:
                return invoke$50(this, obj, obj2, obj3);
            case 51:
                return invoke$51(this, obj, obj2, obj3);
            case 52:
                return invoke$52(this, obj, obj2, obj3);
            case 53:
                return invoke$53(this, obj, obj2, obj3);
            case 54:
                return invoke$54(this, obj, obj2, obj3);
            case 55:
                return invoke$55(this, obj, obj2, obj3);
            case 56:
                return invoke$56(this, obj, obj2, obj3);
            case 57:
                return invoke$57(this, obj, obj2, obj3);
            case 58:
                return invoke$58(this, obj, obj2, obj3);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2, obj3);
            case 60:
                return invoke$60(this, obj, obj2, obj3);
            case 61:
                return invoke$61(this, obj, obj2, obj3);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2, obj3);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2, obj3);
            case 64:
                return invoke$64(this, obj, obj2, obj3);
            case 65:
                return invoke$65(this, obj, obj2, obj3);
            case 66:
                return invoke$66(this, obj, obj2, obj3);
            case 67:
                return invoke$67(this, obj, obj2, obj3);
            case 68:
                return invoke$68(this, obj, obj2, obj3);
            case 69:
                return invoke$69(this, obj, obj2, obj3);
            case 70:
                return invoke$70(this, obj, obj2, obj3);
            case 71:
                return invoke$71(this, obj, obj2, obj3);
            case 72:
                return invoke$72(this, obj, obj2, obj3);
            case 73:
                return invoke$73(this, obj, obj2, obj3);
            case 74:
                return invoke$74(this, obj, obj2, obj3);
            case 75:
                return invoke$75(this, obj, obj2, obj3);
            case 76:
                return invoke$76(this, obj, obj2, obj3);
            case 77:
                return invoke$77(this, obj, obj2, obj3);
            case 78:
                return invoke$78(this, obj, obj2, obj3);
            case 79:
                return invoke$79(this, obj, obj2, obj3);
            case 80:
                return invoke$80(this, obj, obj2, obj3);
            case 81:
                return invoke$81(this, obj, obj2, obj3);
            case 82:
                return invoke$82(this, obj, obj2, obj3);
            case 83:
                return invoke$83(this, obj, obj2, obj3);
            case 84:
                return invoke$84(this, obj, obj2, obj3);
            case 85:
                return invoke$85(this, obj, obj2, obj3);
            case 86:
                return invoke$86(this, obj, obj2, obj3);
            case 87:
                return invoke$87(this, obj, obj2, obj3);
            case 88:
                return invoke$88(this, obj, obj2, obj3);
            case 89:
                return invoke$89(this, obj, obj2, obj3);
            case 90:
                return invoke$90(this, obj, obj2, obj3);
            case 91:
                return invoke$91(this, obj, obj2, obj3);
            case 92:
                return invoke$92(this, obj, obj2, obj3);
            case 93:
                return invoke$93(this, obj, obj2, obj3);
            case 94:
                return invoke$94(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(MiniAppView miniAppView, int i) {
        super(3);
        this.$t = i;
        this.l0 = miniAppView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS998S0100000_11(List list, List<Pair<MiniAppFileDao, String>> list2) {
        super(3);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(Context context, int i) {
        super(3);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(UnisusMiniGameSettings unisusMiniGameSettings, int i) {
        super(3);
        this.$t = i;
        this.l0 = unisusMiniGameSettings;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService, int i) {
        super(3);
        this.$t = i;
        this.l0 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(PluginManager.PluginEntry pluginEntry, int i) {
        super(3);
        this.$t = i;
        this.l0 = pluginEntry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(UnityGameWebGLLauncher unityGameWebGLLauncher, int i) {
        super(3);
        this.$t = i;
        this.l0 = unityGameWebGLLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS998S0100000_11(UnisusAppSettings unisusAppSettings, int i) {
        super(3);
        this.$t = i;
        this.l0 = unisusAppSettings;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        return ((ICertainCall) aLambdaS998S0100000_11.l0).call(obj2, (Throwable) obj3, certain);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th instanceof ErrorCodeEvent) {
            ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) th;
            ((UnityGameActivity) aLambdaS998S0100000_11.l0).requestAppInfoFail(errorCodeEvent.errorCode, errorCodeEvent.detailMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            Intrinsics.checkNotNull(miniAppFileDao);
            return miniAppFileDao;
        }
        ((UnityGameLaunchServiceImpl) aLambdaS998S0100000_11.l0).unityGameLaunchResult.setError(th);
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        Object obj4 = (Void) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (obj4 != null) {
            th = (Throwable) obj4;
        }
        if (th != null && !(th instanceof CancelEvent)) {
            throw th;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        Object obj4 = (Void) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (obj4 != null) {
            th = (Throwable) obj4;
        }
        if (th != null && !(th instanceof CancelEvent)) {
            throw th;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((LiveReservationCardController) aLambdaS998S0100000_11.l0).isBookBtnClick.set(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((LiveReservationCardController) aLambdaS998S0100000_11.l0).isBookBtnClick.set(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        return (C474850Icy) ((Ref.ObjectRef) aLambdaS998S0100000_11.l0).element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        return ((TMARuntime) aLambdaS998S0100000_11.l0).mJsWorkerValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            ((JsWorker) aLambdaS998S0100000_11.l0).logError("JsWorker", "#callbackJsonToJsc error", th);
            return th;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            ((JsWorker) aLambdaS998S0100000_11.l0).logError("JsWorker", "#callbackStringToJsc error", th);
            return th;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null && !(th instanceof CancelEvent)) {
            throw th;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        Object obj4 = (Void) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (obj4 != null) {
            th = (Throwable) obj4;
        }
        if (th != null && !(th instanceof CancelEvent)) {
            throw th;
        }
        return th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((CountDownLatch) ((Ref.ObjectRef) aLambdaS998S0100000_11.l0).element).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        ((GameJsCoreService) aLambdaS998S0100000_11.l0).mStartAppLaunchPostResult.setValueIfAbsent(th);
        if (th == null) {
            GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS998S0100000_11.l0;
            gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "#startLoadAppLaunch (success)");
            return th;
        }
        GameJsCoreService gameJsCoreService2 = (GameJsCoreService) aLambdaS998S0100000_11.l0;
        gameJsCoreService2.mJsc.logError(gameJsCoreService2.getTAG(), "#startLoadAppLaunch (error)", th);
        return th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ArrayList<PreloadTask> arrayList = MiniAppPreloadManager.LIZJ;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS998S0100000_11.l0;
        synchronized (arrayList) {
            arrayList.remove(objectRef.element);
        }
        if (((PreloadTask) ((Ref.ObjectRef) aLambdaS998S0100000_11.l0).element).isTaskPause()) {
            MiniAppPreloadManager.LIZ((PreloadTask) ((Ref.ObjectRef) aLambdaS998S0100000_11.l0).element);
        } else {
            MiniAppPreloadManager.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Object v;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            ((AbsentValue) aLambdaS998S0100000_11.l0).setError(th);
            Throwable error = ((AbsentValue) aLambdaS998S0100000_11.l0).getError();
            if (error != null) {
                throw error;
            }
            throw th;
        }
        ((AbsentValue) aLambdaS998S0100000_11.l0).setValueIfAbsent(obj2);
        AbsentValue.Value value = ((AbsentValue) aLambdaS998S0100000_11.l0).getValue();
        if (value != null && (v = value.getV()) != null) {
            return v;
        }
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (miniAppFileDao == null) {
            if (!(th instanceof ErrorCodeEvent)) {
                throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "loadMiniAppFileDao err", th, null);
            }
            throw th;
        }
        ((ScGamePkgSourceImpl) aLambdaS998S0100000_11.l0).mGameEngineInfo = C472290IXg.LIZIZ(miniAppFileDao);
        return miniAppFileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        ApiCallbackData apiCallbackDataBuildOkResult$default;
        Flow certain = (Flow) obj;
        Object obj4 = (Exception) obj2;
        Object obj5 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (obj4 == null) {
            obj4 = obj5;
        }
        if (obj4 != null) {
            apiCallbackDataBuildOkResult$default = ((CreateLoadSubPkgTaskHandlerSync) aLambdaS998S0100000_11.l0).buildPkgNotFound();
        } else {
            apiCallbackDataBuildOkResult$default = AbsSyncApiHandler.buildOkResult$default((CreateLoadSubPkgTaskHandlerSync) aLambdaS998S0100000_11.l0, null, 1, null);
        }
        certain.put("result", apiCallbackDataBuildOkResult$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ArrayList<PreloadTask> arrayList = UnityGamePreloadManager.mRunningTasks;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS998S0100000_11.l0;
        synchronized (arrayList) {
            arrayList.remove(objectRef.element);
        }
        if (((PreloadTask) ((Ref.ObjectRef) aLambdaS998S0100000_11.l0).element).isTaskPause()) {
            UnityGamePreloadManager.putTaskToQueue((UnityGamePreloadTask) ((Ref.ObjectRef) aLambdaS998S0100000_11.l0).element);
        } else {
            UnityGamePreloadManager.tryScheduleTask();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        UnityWebGLErrorEvent unityWebGLErrorEvent;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        C491680J9v.LIZLLL(new File(((UnityGameWebGLLauncher) aLambdaS998S0100000_11.l0).getDownloadOutputDir()));
        if (!(th instanceof UnityWebGLErrorEvent) || (unityWebGLErrorEvent = (UnityWebGLErrorEvent) th) == null) {
            return null;
        }
        ((UnityGameWebGLLauncher) aLambdaS998S0100000_11.l0).onError(unityWebGLErrorEvent.getErrMsg(), unityWebGLErrorEvent.getResult());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        ((GameJsCoreService) aLambdaS998S0100000_11.l0).mStartAppServicePostResult.setValueIfAbsent(th);
        if (th == null) {
            GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS998S0100000_11.l0;
            gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "#startLoadAppServiceJs (success)");
            return th;
        }
        GameJsCoreService gameJsCoreService2 = (GameJsCoreService) aLambdaS998S0100000_11.l0;
        gameJsCoreService2.mJsc.logError(gameJsCoreService2.getTAG(), "#startLoadAppServiceJs (error)", th);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th == null) {
            BdpLogger.i(UnityWebGLResLoader.TAG, "registerSCPreloadSwitch close call");
            return StarkLoader.INSTANCE.registerSCPreloadSwitch((TMGRuntime) aLambdaS998S0100000_11.l0, false).start();
        }
        BdpLogger.i(UnityWebGLResLoader.TAG, "loadUnityGameScript has error, release jsRuntime");
        UnityGameRuntimeCache.LIZ.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "audioInterruptionBegin err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "audioInterruptionBegin success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "audioInterruptionEnd err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "audioInterruptionEnd success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        ((com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0).mStartAppLaunchPostResult.setValueIfAbsent(th);
        if (th == null) {
            com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch (success)");
            return th;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService2 = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        jscCoreService2.mJsc.logError(jscCoreService2.getTAG(), "#startLoadAppLaunch (error)", th);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        ((com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0).mStartGameServicePostResult.setValueIfAbsent(th);
        BdpLogger.i(((com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0).getTAG(), "unity----- load game end");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendAppEnterBackground err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendAppEnterBackground success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendAppEnterForeground err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendAppEnterForeground success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendAppOnPressBackButton err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendAppOnPressBackButton success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            gameJsCoreService.mJsc.logError(gameJsCoreService.getTAG(), "sendAppEnterForeground err:", th);
            return th;
        }
        gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "sendAppEnterForeground success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendGeneralConfig err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendGeneralConfig success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "#sendHotAppLaunchTask (error)", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#sendHotAppLaunchTask (success)");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendOnBeforeExit err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendOnBeforeExit success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendOnWindowResize err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendOnWindowResize success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService = (com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendVConsole err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendVConsole success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (ErrorCodeEvent) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((LaunchScheduler) ((com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0).getAppContext().getService(LaunchScheduler.class)).miniAppDownloadInstallProgress(60);
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            if (th instanceof ErrorCodeEvent) {
                return (Event) th;
            }
            return new ErrorCodeEvent(ErrorCode.JSCORE.TMG_SETUP_ENGINE_ERROR, "setupEngine 2", th2, null);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            ((TMGRuntime) aLambdaS998S0100000_11.l0).logError("NormalGameRuntimeCache", "#createRuntime (catch error)", th);
        } else {
            ((TMGRuntime) aLambdaS998S0100000_11.l0).logInfo("NormalGameRuntimeCache", "createRuntime (success)");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            ((TMGRuntime) aLambdaS998S0100000_11.l0).logError("UnityGameRuntimeCache", "#createRuntime (catch error)", th);
        } else {
            ((TMGRuntime) aLambdaS998S0100000_11.l0).logInfo("UnityGameRuntimeCache", "createRuntime (success)");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            gameJsCoreService.mJsc.logError(gameJsCoreService.getTAG(), "sendAppEnterForeground err:", th);
            return th;
        }
        gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "sendAppEnterForeground success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            BdpLogger.e("live_cast_importance_key", "stopLiveCast error when onCastStopReceived", th.getMessage());
        }
        MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
        return MiniGameLiveCastController.LIZIZ.remove(((MiniGameLiveCastWrapper) aLambdaS998S0100000_11.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        Object[] objArr = new Object[2];
        objArr[0] = "MiniGameLiveCaster pauseScreencast finish error:";
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        objArr[1] = message;
        BdpLogger.i("live_cast_importance_key", objArr);
        Function0 function0 = (Function0) aLambdaS998S0100000_11.l0;
        if (function0 == null) {
            return null;
        }
        return (Unit) function0.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        Object[] objArr = new Object[2];
        objArr[0] = "MiniGameLiveCaster stopScreencast certain";
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        objArr[1] = message;
        BdpLogger.i("live_cast_importance_key", objArr);
        synchronized (((MiniGameLiveCastWrapper) aLambdaS998S0100000_11.l0).LIZIZ.LIZLLL) {
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        C0JJ3 c0jj3 = (C0JJ3) obj2;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (c0jj3 == null) {
            InterfaceC487070Iwg interfaceC487070Iwg = (InterfaceC487070Iwg) aLambdaS998S0100000_11.l0;
            C0JJ3 EMPTY = C0JJ3.LJIIJJI;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            interfaceC487070Iwg.onFetched(EMPTY);
        } else {
            ((InterfaceC487070Iwg) aLambdaS998S0100000_11.l0).onFetched(c0jj3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (miniAppFileDao == null) {
            BdpLogger.e(((PkgSources) aLambdaS998S0100000_11.l0).TAG, "mini_game_meta_log loadMiniAppFileDao err", th);
            if (!(th instanceof ErrorCodeEvent)) {
                throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "loadMiniAppFileDao err", th, null);
            }
            throw th;
        }
        return miniAppFileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws JSONException {
        Integer num = (Integer) obj;
        String str = (String) obj2;
        String str2 = (String) obj3;
        IpcBaseCallback ipcBaseCallback = (IpcBaseCallback) aLambdaS998S0100000_11.l0;
        if (ipcBaseCallback != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("err_code", num);
            jSONObject.put("err_msg", str);
            jSONObject.put("schema", str2);
            ipcBaseCallback.onResponse(100, null, jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        C483960Irf c483960Irf = (C483960Irf) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (c483960Irf == null) {
            if (th != null) {
                PluginManager.PluginEntry pluginEntry = (PluginManager.PluginEntry) aLambdaS998S0100000_11.l0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("XPlugin:");
                sb.append(pluginEntry.id);
                sb.append(" is not exist!");
                return new C483960Irf(1010, StringBuilderCache.release(sb));
            }
            return null;
        }
        return c483960Irf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            ((TMARuntime) aLambdaS998S0100000_11.l0).logError("JsRuntimeCache", "#createDebugRuntime (error)", th);
        } else {
            ((TMARuntime) aLambdaS998S0100000_11.l0).logInfo("JsRuntimeCache", "#createDebugRuntime (success)");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            ((TMARuntime) aLambdaS998S0100000_11.l0).logError("JsRuntimeCache", "#takeJsRuntime (catch error)", th);
        } else {
            ((TMARuntime) aLambdaS998S0100000_11.l0).logInfo("JsRuntimeCache", "takeJsRuntime (success)");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        ((JscCoreService) aLambdaS998S0100000_11.l0).mStartAppLaunchPostResult.setValueIfAbsent(th);
        if (th == null) {
            JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch (success)");
            return th;
        }
        JscCoreService jscCoreService2 = (JscCoreService) aLambdaS998S0100000_11.l0;
        jscCoreService2.mJsc.logError(jscCoreService2.getTAG(), "#startLoadAppLaunch (error)", th);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th == null) {
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendAppEnterBackground success");
        } else if (th instanceof CancelEvent) {
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendAppEnterBackground cancel");
        } else {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendAppEnterBackground err:", th);
        }
        jscCoreService.setMAppEnterBackgroundFlow(null);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th == null) {
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendAppEnterForeground success");
        } else if (th instanceof CancelEvent) {
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendAppEnterForeground cancel");
        } else {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendAppEnterForeground err:", th);
        }
        jscCoreService.setMAppEnterForegroundFlow(null);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerTime: ");
            sb.append((RegulusManager.Timing) aLambdaS998S0100000_11.l0);
            sb.append(", tr: ");
            sb.append(th);
            BdpLogger.e("RegulusManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendAppOnPressBackButton err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendAppOnPressBackButton success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendGeneralConfig err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendGeneralConfig success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "#sendHotAppLaunchTask (error)", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#sendHotAppLaunchTask (success)");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendOnBeforeExit err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendOnBeforeExit success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendOnPageEvent err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendOnPageEvent success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendPageOnReSize err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendPageOnReSize success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendOnWindowResize err:", th);
        } else {
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendOnWindowResize success");
        }
        jscCoreService.mSendOnWindowResizeFlow = null;
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendPageAnimationFinish err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendPageAnimationFinish success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
        if (th != null) {
            jscCoreService.mJsc.logError(jscCoreService.getTAG(), "sendVConsole err:", th);
            return th;
        }
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "sendVConsole success");
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            BdpLogger.e("live_cast_importance_key", "stopLiveCast error when onCastStopReceived", th.getMessage());
        }
        return LiveCastController.INSTANCE.getMLiveCasterMap().remove(((MiniAppLiveCastWrapper) aLambdaS998S0100000_11.l0).appId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        Object[] objArr = new Object[2];
        objArr[0] = "MiniAppLiveCaster pauseScreencast finish error:";
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        objArr[1] = message;
        BdpLogger.i("live_cast_importance_key", objArr);
        Function0 function0 = (Function0) aLambdaS998S0100000_11.l0;
        if (function0 == null) {
            return null;
        }
        return (Unit) function0.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        Object[] objArr = new Object[2];
        objArr[0] = "MiniAppLiveCaster stopScreencast certain";
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        objArr[1] = message;
        BdpLogger.i("live_cast_importance_key", objArr);
        ((MiniAppLiveCastWrapper) aLambdaS998S0100000_11.l0).liveCaster.removeOnLiveCastErrorListener();
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        AbsentValue<SplashAdView>.Value<SplashAdView> value = ((MiniAppView) aLambdaS998S0100000_11.l0).mSplashView.getValue();
        if (value == null || value.getV() == null) {
            ((MiniAppView) aLambdaS998S0100000_11.l0).getCanShowSplashView().set(-1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Boolean bool = (Boolean) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            TmaTestActivity.Companion.showToast((Context) aLambdaS998S0100000_11.l0, "更新成功，重启生效");
        } else {
            TmaTestActivity.Companion.showToast((Context) aLambdaS998S0100000_11.l0, "更新失败，请重试!");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        NestWebView nestWebView = (NestWebView) aLambdaS998S0100000_11.l0;
        synchronized (nestWebView.mPreloadFlow) {
            nestWebView.mPreloadFlow.remove(certain);
        }
        Object mLock = ((NestWebView) aLambdaS998S0100000_11.l0).getMLock();
        NestWebView nestWebView2 = (NestWebView) aLambdaS998S0100000_11.l0;
        synchronized (mLock) {
            if (nestWebView2.getMAppContext() == null) {
                nestWebView2.onPause();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        NestWebView nestWebView = (NestWebView) aLambdaS998S0100000_11.l0;
        String str = nestWebView.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Delayed destroy error: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        nestWebView.logError(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (miniAppFileDao == null) {
            if (!(th instanceof ErrorCodeEvent)) {
                throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "loadMiniAppFileDao err", th, null);
            }
            throw th;
        }
        ((RuntimeContextLogService) ((MiniAppPkgSourcesImpl) aLambdaS998S0100000_11.l0).getAppContext().getService(RuntimeContextLogService.class)).metaEnv(miniAppFileDao.metaInfo.allData);
        return miniAppFileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        NestWebView nestWebView = (NestWebView) aLambdaS998S0100000_11.l0;
        synchronized (nestWebView.mPreloadFlow) {
            nestWebView.mPreloadFlow.remove(certain);
        }
        if (th != null) {
            NestWebView nestWebView2 = (NestWebView) aLambdaS998S0100000_11.l0;
            String str = nestWebView2.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindMiniAppFileDao err:");
            sb.append(Log.getStackTraceString(th));
            nestWebView2.logInfo(str, StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        NestWebView nestWebView = (NestWebView) aLambdaS998S0100000_11.l0;
        synchronized (nestWebView.mPreloadFlow) {
            nestWebView.mPreloadFlow.remove(certain);
        }
        if (th != null) {
            NestWebView nestWebView2 = (NestWebView) aLambdaS998S0100000_11.l0;
            String str = nestWebView2.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindMiniAppFileDao err:");
            sb.append(Log.getStackTraceString(th));
            nestWebView2.logInfo(str, StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        ErrorCodeEvent errorCodeEvent;
        Flow certain = (Flow) obj;
        ErrorCodeEvent errorCodeEvent2 = (ErrorCodeEvent) obj2;
        ?? r7 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (errorCodeEvent2 != null || (errorCodeEvent2 = r7) != null) {
            if (!(errorCodeEvent2 instanceof ErrorCodeEvent)) {
                errorCodeEvent = new ErrorCodeEvent(ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR, "waitHtmlReady error", errorCodeEvent2, null);
            } else {
                errorCodeEvent = errorCodeEvent2;
            }
            ((WebJsFileResult) aLambdaS998S0100000_11.l0).finishResult.setValueIfAbsent(errorCodeEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Boolean bool = (Boolean) obj2;
        Throwable exc = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (bool != null) {
            return ((AbsentValue) aLambdaS998S0100000_11.l0).setValueIfAbsent(bool);
        }
        AbsentValue absentValue = (AbsentValue) aLambdaS998S0100000_11.l0;
        if (exc == null) {
            exc = new Exception("never throw this exception");
        }
        absentValue.setError(exc);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Looper looper;
        Flow certain = (Flow) obj;
        Event event = (Event) obj2;
        ?? r6 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (event == null) {
            event = r6;
        }
        if (event == null) {
            Handler jsHandler = ((TMIRuntime) aLambdaS998S0100000_11.l0).getJsHandler();
            if (jsHandler != null && (looper = jsHandler.getLooper()) != null) {
                ThreadMonitor.addLooper(((TMIRuntime) aLambdaS998S0100000_11.l0).mAppContext, "JSC", looper);
            }
            TMIRuntime tMIRuntime = (TMIRuntime) aLambdaS998S0100000_11.l0;
            C482310Ip0.LJIL(tMIRuntime.mAppContext, "success", tMIRuntime.getJsCoreLoadDuration(), "");
        } else {
            TMIRuntime tMIRuntime2 = (TMIRuntime) aLambdaS998S0100000_11.l0;
            C482310Ip0.LJIL(tMIRuntime2.mAppContext, "fail", tMIRuntime2.getJsCoreLoadDuration(), Log.getStackTraceString(event));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        int i;
        Flow certain = (Flow) obj;
        Throwable errorCodeEvent = (Throwable) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (errorCodeEvent == null) {
            errorCodeEvent = th;
        }
        if (errorCodeEvent != null) {
            if (!(errorCodeEvent instanceof ErrorCodeEvent)) {
                errorCodeEvent = new ErrorCodeEvent(ErrorCode.JSCORE.JS_LOAD_SCRIPT_ERROR, "loadStartGameServiceTask err", th, null);
            }
        } else {
            errorCodeEvent = null;
        }
        ((com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0).mStartGameServicePostResult.setValueIfAbsent(errorCodeEvent);
        LaunchScheduler launchScheduler = (LaunchScheduler) ((com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0).getAppContext().getService(LaunchScheduler.class);
        if (errorCodeEvent == null) {
            i = 95;
        } else {
            i = 90;
        }
        launchScheduler.miniAppDownloadInstallProgress(i);
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Event event;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((LaunchScheduler) ((com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0).getAppContext().getService(LaunchScheduler.class)).miniAppDownloadInstallProgress(70);
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            if (th instanceof ErrorCodeEvent) {
                event = (Event) th;
                if (event == null) {
                }
                return event;
            }
            return new ErrorCodeEvent(ErrorCode.JSCORE.TMG_SETUP_ENGINE_ERROR, "metaReady error", th2, null);
        }
        event = null;
        ((GameTimeline) ((com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS998S0100000_11.l0).getAppContext().getService(GameTimeline.class)).metaReady();
        return event;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Looper looper;
        Flow certain = (Flow) obj;
        Event event = (Event) obj2;
        ?? r6 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (event == null) {
            event = r6;
        }
        if (event == null) {
            Handler jsHandler = ((TMGRuntime) aLambdaS998S0100000_11.l0).getJsHandler();
            if (jsHandler != null && (looper = jsHandler.getLooper()) != null) {
                ThreadMonitor.addLooper(((TMGRuntime) aLambdaS998S0100000_11.l0).LJIIIZ, "JSC", looper);
            }
            TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS998S0100000_11.l0;
            C482310Ip0.LJIL(tMGRuntime.LJIIIZ, "success", tMGRuntime.getJsCoreLoadDuration(), "");
        } else {
            TMGRuntime tMGRuntime2 = (TMGRuntime) aLambdaS998S0100000_11.l0;
            C482310Ip0.LJIL(tMGRuntime2.LJIIIZ, "fail", tMGRuntime2.getJsCoreLoadDuration(), Log.getStackTraceString(event));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null || th2 != null) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseLiveCast input:");
            String message2 = null;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            sb.append(" tr:");
            if (th2 != null) {
                message2 = th2.getMessage();
            }
            sb.append(message2);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.e("live_cast_importance_key", objArr);
        }
        ((GameEnginePushStreamCaster) aLambdaS998S0100000_11.l0).LIZJ.release();
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null || th2 != null) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseLiveCast input:");
            String message2 = null;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            sb.append(" tr:");
            if (th2 != null) {
                message2 = th2.getMessage();
            }
            sb.append(message2);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.e("WindowCaptureCaster", objArr);
        }
        ((WindowCaptureCaster) aLambdaS998S0100000_11.l0).LIZJ.release();
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        StackTraceElement[] stackTrace;
        Flow certain = (Flow) obj;
        Boolean bool = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (bool == null) {
            Thread mJsThread = ((JsRuntime) aLambdaS998S0100000_11.l0).getMJsThread();
            String strDumpJsStack = null;
            if (mJsThread != null && (stackTrace = mJsThread.getStackTrace()) != null) {
                StringBuilder sb = new StringBuilder();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("\nat ");
                    sb2.append(stackTraceElement);
                    sb.append(StringBuilderCache.release(sb2));
                }
                UniApp uniApp = ((JsRuntime) aLambdaS998S0100000_11.l0).getUniApp();
                if (uniApp != null) {
                    strDumpJsStack = uniApp.dumpJsStack(50, 2000L);
                }
                JsRuntime jsRuntime = (JsRuntime) aLambdaS998S0100000_11.l0;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("javaStack:");
                sb3.append((Object) sb);
                sb3.append(" \njsStack:\n");
                sb3.append(strDumpJsStack);
                jsRuntime.sendJscRunError(StringBuilderCache.release(sb3), "QUIT_JSC_STACK", 1, 1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [C, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow foldJoin = (Flow) obj;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(acc, "acc");
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) ((Pair) ((List) aLambdaS998S0100000_11.l0).get(((Number) acc.acc).intValue())).getFirst();
        String str = (String) ((Pair) ((List) aLambdaS998S0100000_11.l0).get(((Number) acc.acc).intValue())).getSecond();
        acc.acc = Integer.valueOf(((Number) acc.acc).intValue() + 1);
        if (((List) aLambdaS998S0100000_11.l0).size() > ((Number) acc.acc).intValue()) {
            acc.fold();
        }
        PreloadEntryType.PendingJsc pendingJsc = PreloadEntryType.PendingJsc.INSTANCE;
        String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(pendingJsc);
        BdpPreloadTimelineUtil.preStartPendingJsc(strCreatePreloadId, miniAppFileDao.metaInfo.appId);
        return JsRuntimeCache.preloadPdf(str, miniAppFileDao, strCreatePreloadId, pendingJsc, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler launchScheduler;
        Looper looper;
        Flow certain = (Flow) obj;
        Event event = (Event) obj2;
        ?? r6 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (event == null) {
            event = r6;
        }
        if (event == null) {
            Handler jsHandler = ((TMARuntime) aLambdaS998S0100000_11.l0).getJsHandler();
            if (jsHandler != null && (looper = jsHandler.getLooper()) != null) {
                ThreadMonitor.addLooper(((TMARuntime) aLambdaS998S0100000_11.l0).mAppContext, "JSC", looper);
            }
            BdpAppContext bdpAppContext = ((TMARuntime) aLambdaS998S0100000_11.l0).mAppContext;
            if (bdpAppContext != null && (launchScheduler = (com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler) bdpAppContext.getService(com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler.class)) != null) {
                launchScheduler.onJsSdkLoaded(1);
            }
            TMARuntime tMARuntime = (TMARuntime) aLambdaS998S0100000_11.l0;
            InnerEventHelper.mpJsLoadResult(tMARuntime.mAppContext, "success", tMARuntime.getJsCoreLoadDuration(), "");
        } else {
            TMARuntime tMARuntime2 = (TMARuntime) aLambdaS998S0100000_11.l0;
            InnerEventHelper.mpJsLoadResult(tMARuntime2.mAppContext, "fail", tMARuntime2.getJsCoreLoadDuration(), Log.getStackTraceString(event));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        String message;
        String message2;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null || th2 != null) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseLiveCast input:");
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            sb.append(" tr:");
            if (th2 != null) {
                message2 = th2.getMessage();
            } else {
                message2 = null;
            }
            sb.append(message2);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.e("MediaProjectorLiveCaster", objArr);
        }
        ((MediaProjectorLiveCaster) aLambdaS998S0100000_11.l0).getFrameReader().release();
        Object mLock = ((MediaProjectorLiveCaster) aLambdaS998S0100000_11.l0).getMLock();
        MediaProjectorLiveCaster mediaProjectorLiveCaster = (MediaProjectorLiveCaster) aLambdaS998S0100000_11.l0;
        synchronized (mLock) {
            MediaProjection mediaProjection = mediaProjectorLiveCaster.mMediaProjection;
            if (mediaProjection != null) {
                com_tt_miniapp_livecast_core_MediaProjectorLiveCaster$releaseLiveCast$2_1568605139_android_media_projection_MediaProjection_stop$0(mediaProjection);
            }
            mediaProjectorLiveCaster.mMediaProjection = null;
            LiveCastForegroundServiceHelper.INSTANCE.stopForegroundService(mediaProjectorLiveCaster.getContext(), mediaProjectorLiveCaster.getAppId());
        }
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null || th2 != null) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseLiveCast input:");
            String message2 = null;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            sb.append(" tr:");
            if (th2 != null) {
                message2 = th2.getMessage();
            }
            sb.append(message2);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.e("WindowCaptureCaster", objArr);
        }
        ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS998S0100000_11.l0).getFrameReader().release();
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        final MiniAppFileDao miniAppFileDao = (MiniAppFileDao) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (miniAppFileDao == null) {
            if (th instanceof MetaInvalidEvent) {
                ((PageTimeline) ((MiniAppPkgSourcesImpl) aLambdaS998S0100000_11.l0).getAppContext().getService(PageTimeline.class)).metaLoadEnd(((MetaInvalidEvent) th).metaInfo);
            }
            if (th == null) {
                throw new Event("unknown");
            }
            throw th;
        }
        BdpPool.execute(new ALambdaS536S0200000_11(miniAppFileDao, (MiniAppPkgSourcesImpl) aLambdaS998S0100000_11.l0, 22));
        miniAppFileDao.attachedContextId = ((MiniAppPkgSourcesImpl) aLambdaS998S0100000_11.l0).getAppContext().getUniqueId();
        ((MiniAppPkgSourcesImpl) aLambdaS998S0100000_11.l0).getAppContext().addLifeObserver(new ILifecycleObserver() { // from class: com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$loadMiniAppFileDao$3$1$2
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    MiniAppFileDao miniAppFileDao2 = miniAppFileDao;
                    miniAppFileDao2.attachedContextId = null;
                    BdpPool.execute(new ALambdaS842S0100000_11(miniAppFileDao2, 111));
                }
            }
        });
        return miniAppFileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        AbsentValue<SplashAdView>.Value<SplashAdView> value;
        SplashAdView v;
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        AbsentValue<Boolean>.Value<Boolean> value2 = ((MiniAppView) aLambdaS998S0100000_11.l0).mSplashViewRenderSuccess.getValue();
        if ((value2 == null || value2.getV() == null) && ((MiniAppView) aLambdaS998S0100000_11.l0).getCanShowSplashView().get() == 2 && (value = ((MiniAppView) aLambdaS998S0100000_11.l0).mSplashView.getValue()) != null && (v = value.getV()) != null) {
            v.onRenderTimeout(TimeOutType.TIME2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue;
        Flow certain = (Flow) obj;
        Boolean bool = (Boolean) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        String str = ((UnisusAppSettings) aLambdaS998S0100000_11.l0).TAG;
        Object[] objArr = new Object[2];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadSettingInPeriod success:");
        boolean zBooleanValue2 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        sb.append(zBooleanValue);
        sb.append(" tr:");
        objArr[0] = StringBuilderCache.release(sb);
        objArr[1] = th;
        BdpLogger.i(str, objArr);
        if (bool != null) {
            zBooleanValue2 = bool.booleanValue();
        }
        return Boolean.valueOf(zBooleanValue2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue;
        Flow certain = (Flow) obj;
        Boolean bool = (Boolean) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        String str = ((UnisusMiniGameSettings) aLambdaS998S0100000_11.l0).TAG;
        Object[] objArr = new Object[2];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadSettingInPeriod success:");
        boolean zBooleanValue2 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        sb.append(zBooleanValue);
        sb.append(" tr:");
        objArr[0] = StringBuilderCache.release(sb);
        objArr[1] = th;
        BdpLogger.i(str, objArr);
        if (bool != null) {
            zBooleanValue2 = bool.booleanValue();
        }
        return Boolean.valueOf(zBooleanValue2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$86(kotlin.jvm.internal.ALambdaS998S0100000_11 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r5 = (com.bytedance.bdp.appbase.chain.Flow) r5
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r6 = (com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent) r6
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.String r0 = "$this$certain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 != 0) goto Le
            r6 = r7
        Le:
            boolean r0 = r6 instanceof com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            if (r0 == 0) goto L4f
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r6 = (com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent) r6
            if (r6 == 0) goto L5f
        L16:
            java.lang.Object r0 = r4.l0
            com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase r0 = (com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase) r0
            com.tt.miniapp.view.webcore.NestWebView r2 = r0.mWebView
            java.lang.String r1 = "NativeNestWebViewLoadBase"
            java.lang.String r0 = "#initBase (catch error)"
            r2.logError(r1, r0, r6)
            java.lang.Object r1 = r4.l0
            com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase r1 = (com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase) r1
            boolean r0 = r1.isDestroyed
            if (r0 != 0) goto L30
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r1.mApp
            com.tt.miniapp.dialog.LoadHelper.handleMiniProcessFail(r0, r6)
        L30:
            java.lang.Object r1 = r4.l0
            com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase r1 = (com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase) r1
            boolean r0 = r1.isResumed
            if (r0 == 0) goto L3f
            com.tt.miniapp.view.webcore.NestWebView r0 = r1.mWebView
            int r0 = r0.webviewId
            com.tt.miniapp.view.webcore.WebPageCache.disablePendingPreloadWebPage(r0)
        L3f:
            java.lang.Object r0 = r4.l0
            com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase r0 = (com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase) r0
            com.tt.miniapp.view.webcore.NestWebView r2 = r0.mWebView
            com.tt.miniapp.base.MiniAppContext r1 = r0.miniAppContext
            java.lang.String r0 = r0.getMPageUrl()
            r2.reportPageResult(r1, r0)
            return r6
        L4f:
            if (r6 == 0) goto L5e
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = new com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            com.bytedance.bdp.appbase.errorcode.ErrorCode$WEBVIEW r2 = com.bytedance.bdp.appbase.errorcode.ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR
            java.lang.String r1 = "webview open error"
            r0 = 0
            r3.<init>(r2, r1, r6, r0)
            r6 = r3
            goto L16
        L5e:
            r6 = 0
        L5f:
            java.lang.Object r0 = r4.l0
            com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase r0 = (com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase) r0
            r0.onWebviewReady()
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS998S0100000_11.invoke$86(kotlin.jvm.internal.ALambdaS998S0100000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow foldJoin = (Flow) obj;
        ArrayList input = (ArrayList) obj2;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(acc, "acc");
        if (((Number) acc.acc).intValue() >= input.size()) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Object obj4 = input.get(((Number) acc.acc).intValue());
        Intrinsics.checkNotNullExpressionValue(obj4, "input[acc.acc]");
        WebPageCache.PendingPreload pendingPreload = (WebPageCache.PendingPreload) obj4;
        PreloadEntryType.PendingWeb pendingWeb = PreloadEntryType.PendingWeb.INSTANCE;
        String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(pendingWeb);
        BdpPreloadTimelineUtil.preStartPendingWeb(strCreatePreloadId, pendingPreload.fileDao.metaInfo.appId);
        return WebPageCache.preloadAppWeb(pendingPreload.path, pendingPreload.fileDao, strCreatePreloadId, pendingWeb, pendingPreload.isSubWeb, (BaseBundleModel) aLambdaS998S0100000_11.l0).map(new ALambdaS587S0200000_11(acc, (Accumulate<Integer>) input, (ArrayList<WebPageCache.PendingPreload>) 270));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        ErrorCodeEvent errorCodeEvent;
        Flow certain = (Flow) obj;
        ErrorCodeEvent errorCodeEvent2 = (ErrorCodeEvent) obj2;
        ?? r6 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (errorCodeEvent2 == null && (errorCodeEvent2 = r6) == null) {
            errorCodeEvent = null;
        } else {
            UnityGameWebGLPrePackageLoadLauncher unityGameWebGLPrePackageLoadLauncher = (UnityGameWebGLPrePackageLoadLauncher) aLambdaS998S0100000_11.l0;
            if (errorCodeEvent2 instanceof ErrorCodeEvent) {
                TMGRuntime tMGRuntime = unityGameWebGLPrePackageLoadLauncher.jsRuntime;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("predefine error[");
                errorCodeEvent = errorCodeEvent2;
                sb.append(errorCodeEvent.errorCode);
                sb.append("]: ");
                sb.append(errorCodeEvent.detailMsg);
                tMGRuntime.LJJI = StringBuilderCache.release(sb);
            } else {
                if (!(errorCodeEvent2 instanceof CancelEvent)) {
                    TMGRuntime tMGRuntime2 = unityGameWebGLPrePackageLoadLauncher.jsRuntime;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("predefine throw: ");
                    sb2.append(errorCodeEvent2.getMessage());
                    tMGRuntime2.LJJI = StringBuilderCache.release(sb2);
                }
                errorCodeEvent = new ErrorCodeEvent(ErrorCode.MAIN.UNITY_WEBGL_PRELOAD_BUNDLE_ERROR, "unity predefine stop", errorCodeEvent2, null);
            }
        }
        if (errorCodeEvent == null) {
            BdpLogger.i("UnityGameWebGLPrePackageLoadLauncher", "preload webgl bundle data end");
            return errorCodeEvent;
        }
        BdpLogger.e("UnityGameWebGLPrePackageLoadLauncher", "preload webgl bundle data failed or canceled", errorCodeEvent);
        return errorCodeEvent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Event event = (Event) obj2;
        ?? r1 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (event == null) {
            event = r1;
        }
        final String str = "success";
        final String str2 = "fail";
        if (event == null) {
            TMPRuntime tMPRuntime = (TMPRuntime) aLambdaS998S0100000_11.l0;
            BdpAppContext bdpAppContext = tMPRuntime.LIZ;
            final long jStop = TimeMeter.stop(tMPRuntime.LJFF);
            EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_js_load_result", bdpAppContext, null, null, C482270Iow.LIZ);
            final String str3 = "";
            builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IY2
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                public final void lazyParams() {
                    kv("result_type", str);
                    kv("duration", Long.valueOf(jStop));
                    kv("error_msg", str3);
                }
            });
            builder.flush();
        } else {
            TMPRuntime tMPRuntime2 = (TMPRuntime) aLambdaS998S0100000_11.l0;
            BdpAppContext bdpAppContext2 = tMPRuntime2.LIZ;
            final long jStop2 = TimeMeter.stop(tMPRuntime2.LJFF);
            final String stackTraceString = Log.getStackTraceString(event);
            EcoCoreEvent.Builder builder2 = EcoCoreEvent.Companion.builder("mp_js_load_result", bdpAppContext2, null, null, C482270Iow.LIZ);
            builder2.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IY2
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                public final void lazyParams() {
                    kv("result_type", str2);
                    kv("duration", Long.valueOf(jStop2));
                    kv("error_msg", stackTraceString);
                }
            });
            builder2.flush();
        }
        ExternalAccessService externalAccessService = (ExternalAccessService) ((TMPRuntime) aLambdaS998S0100000_11.l0).LIZ.getService(ExternalAccessService.class);
        if (event != null) {
            str = "fail";
        }
        externalAccessService.dispatchCustomEvent("onGameKeyPhase", C0IY6.LIZ(TimeMeter.stop(((TMPRuntime) aLambdaS998S0100000_11.l0).LJFF), "tmg-core.js", str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        ((JscCoreService) aLambdaS998S0100000_11.l0).mStartAppServicePostResult.setValueIfAbsent(th);
        ((PageTimeline) ((JscCoreService) aLambdaS998S0100000_11.l0).getAppContext().getService(PageTimeline.class)).setStartUpAppServiceStatus(JsLoadStatus.EndEval.INSTANCE);
        if (th == null) {
            Long l = (Long) certain.get("startTimeMillis");
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            Long l2 = (Long) certain.get("startTime");
            if (l2 != null) {
                jElapsedRealtime = l2.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            ((PageTimeline) ((JscCoreService) aLambdaS998S0100000_11.l0).getAppContext().getService(PageTimeline.class)).appServiceReady(SystemClock.elapsedRealtime() - jElapsedRealtime, (JsFileExeTs) certain.get(EnumJsType.PrepareEnv.INSTANCE.toSrcString()), (JsFileExeTs) certain.get(EnumJsType.IndustrySdkService.INSTANCE.toSrcString()));
            PerformanceService.PerformanceTimingObj orCreateTimingObj = ((PerformanceService) ((JscCoreService) aLambdaS998S0100000_11.l0).getAppContext().getService(PerformanceService.class)).getOrCreateTimingObj("appService");
            orCreateTimingObj.setStartTime(jCurrentTimeMillis);
            orCreateTimingObj.setEndTime(System.currentTimeMillis());
            orCreateTimingObj.setPackageName((String) certain.get("__packageName__"));
            JscCoreService jscCoreService = (JscCoreService) aLambdaS998S0100000_11.l0;
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppServiceJs (success)");
            return th;
        }
        JscCoreService jscCoreService2 = (JscCoreService) aLambdaS998S0100000_11.l0;
        jscCoreService2.mJsc.logError(jscCoreService2.getTAG(), "#startLoadAppServiceJs (error)", th);
        return th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS998S0100000_11 aLambdaS998S0100000_11, Object obj, Object obj2, Object obj3) {
        Flow foldJoin = (Flow) obj;
        ArrayList list = (ArrayList) obj2;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(acc, "acc");
        if (list.size() > ((Number) acc.acc).intValue()) {
            Object obj4 = list.get(((Number) acc.acc).intValue());
            Intrinsics.checkNotNullExpressionValue(obj4, "list[acc.acc]");
            PkgFileData pkgFileData = (PkgFileData) obj4;
            final String str = pkgFileData.LIZIZ;
            StringBuilder sb = new StringBuilder(1024);
            sb.append(((NestWebView) aLambdaS998S0100000_11.l0).concatJsFileName((String) pkgFileData.LJ.getValue()));
            sb.append(new String(pkgFileData.LIZJ, Charsets.UTF_8));
            ((NestWebView) aLambdaS998S0100000_11.l0).addNewJsFile(str);
            NestWebView nestWebView = (NestWebView) aLambdaS998S0100000_11.l0;
            String str2 = nestWebView.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" loadScriptAsync eval:");
            sb2.append(str);
            nestWebView.logInfo(str2, StringBuilderCache.release(sb2));
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "jsSb.toString()");
            NestWebView nestWebView2 = (NestWebView) aLambdaS998S0100000_11.l0;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("pageFrame:");
            sb3.append(str);
            String strRelease = StringBuilderCache.release(sb3);
            final NestWebView nestWebView3 = (NestWebView) aLambdaS998S0100000_11.l0;
            return nestWebView2.evalJavascript(strRelease, string, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$loadScriptAsync$1$2$1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str3) {
                    NestWebView nestWebView4 = nestWebView3;
                    String str4 = nestWebView4.TAG;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("loadScriptAsync callback:");
                    sb4.append(str);
                    nestWebView4.logInfo(str4, StringBuilderCache.release(sb4));
                }
            }).map(new ALambdaS587S0200000_11(list, (ArrayList<PkgFileData>) acc, (Accumulate<Integer>) 260));
        }
        return Chain.Companion.simple(null);
    }
}
