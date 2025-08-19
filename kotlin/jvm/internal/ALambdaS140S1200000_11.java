package kotlin.jvm.internal;

import X.AbstractC484120Irv;
import X.ActivityC489520J1n;
import X.C472450IXw;
import X.C473250IaO;
import X.C484670Iso;
import X.C486640Ivz;
import X.C491500J9d;
import X.InterfaceC489530J1o;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.externalaccess.BdpInteractGameInstance;
import com.bytedance.bdp.app.interactgame.core.EventDispatchOwner;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.LogOperator;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.constant.CpApiConstant;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICallManager;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.bdp.appbase.settings.ipc.MainSettingsProvider;
import com.bytedance.bdp.appbase.settings.update.BdpAppSettingsUpdater;
import com.bytedance.bdp.appbase.settings.update.BdpMainSettingsUpdater;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.cloudgame.UnityCloudGameAbility;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.custom.GLiveGameCustomHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveMenuItem;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveStartLiveUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveStreamHelper;
import com.bytedance.minigame.merge.appbase.base.utils.PhoneCallHelper;
import com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.business.launch.LaunchAppServiceImpl;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.gametimeline.RouteIdData;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorPlugin;
import com.tt.SafeBundle;
import com.tt.miniapp.business.ime.ImeServiceImpl;
import com.tt.miniapp.business.ime.KeyboardDialog;
import com.tt.miniapp.container.RouteIdCreator;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.monitor.performance.web.TTWebPerfBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.report.analysis.RuntimeContextLogServiceImpl;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate;
import com.tt.miniapp.report.pagetimeline.compoment.ComponentTimelineCollector;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS140S1200000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(Bitmap bitmap, String str, FeedDirectPlayCardService feedDirectPlayCardService, int i) {
        super(0);
        this.$t = i;
        this.l1 = bitmap;
        this.s0 = str;
        this.l2 = feedDirectPlayCardService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(SecurityCheckServiceImpl securityCheckServiceImpl, BdpAppEvent.Builder builder, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = securityCheckServiceImpl;
        this.l1 = builder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(Flow flow, JscCoreService jscCoreService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = flow;
        this.l2 = jscCoreService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S1200000_11(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, String str, ExtendOperateListener<ICallManager.CallPhoneError> extendOperateListener) {
        super(0);
        this.$t = extendOperateListener;
        this.l1 = bdpAppContext;
        this.s0 = bdpAppContext2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(BdpAppContext bdpAppContext, String str, SimpleOperateListener simpleOperateListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.l2 = simpleOperateListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(BdpAppContext bdpAppContext, String str, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.l2 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(BdpAppContext bdpAppContext, Throwable th, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.l2 = th;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(FollowAwemeCallback followAwemeCallback, AwemeServiceImpl awemeServiceImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = followAwemeCallback;
        this.l2 = awemeServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S1200000_11(GameLiveServiceImpl gameLiveServiceImpl, GameLiveServiceImpl gameLiveServiceImpl2, Function0<Unit> function0, String str) {
        super(0);
        this.$t = str;
        this.l2 = gameLiveServiceImpl;
        this.l1 = gameLiveServiceImpl2;
        this.s0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(IBatManManger iBatManManger, UnityCloudGameAbility unityCloudGameAbility, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = iBatManManger;
        this.l2 = unityCloudGameAbility;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(GameTimeline gameTimeline, RouteIdData routeIdData, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = gameTimeline;
        this.l1 = routeIdData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(ImeServiceImpl imeServiceImpl, String str, ResultCallback resultCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = imeServiceImpl;
        this.s0 = str;
        this.l1 = resultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(JsRuntime.JsFileResult jsFileResult, JsRuntime jsRuntime, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = jsFileResult;
        this.l2 = jsRuntime;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S1200000_11(RuntimeContextLogServiceImpl runtimeContextLogServiceImpl, RuntimeContextLogServiceImpl runtimeContextLogServiceImpl2, String str, Function1<? super String, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = runtimeContextLogServiceImpl;
        this.s0 = runtimeContextLogServiceImpl2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(PageTimeline pageTimeline, String str, com.tt.miniapp.report.pagetimeline.RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.l2 = pageTimeline;
        this.s0 = str;
        this.l1 = routeIdData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(String str, BdpAppContext bdpAppContext, TTWebPerfBridge tTWebPerfBridge, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bdpAppContext;
        this.l2 = tTWebPerfBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(Throwable th, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = th;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S1200000_11(Function1 function1, Function1<? super String, Unit> function12, String str, LiveAnchorPlugin liveAnchorPlugin) {
        super(0);
        this.$t = liveAnchorPlugin;
        this.l1 = function1;
        this.s0 = function12;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(JSONObject jSONObject, BdpMainSettingsUpdater bdpMainSettingsUpdater, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = bdpMainSettingsUpdater;
        this.s0 = str;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        ((MultiPackageFileDownloadManager) aLambdaS140S1200000_11.l2).startDownloadInner(aLambdaS140S1200000_11.s0, (MultiPackageFileDownloadManager.MultiFileDownloadListener) aLambdaS140S1200000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        ((SecurityCheckServiceImpl) aLambdaS140S1200000_11.l2).LIZJ((BdpAppEvent.Builder) aLambdaS140S1200000_11.l1, aLambdaS140S1200000_11.s0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        KeyboardDialog keyboardDialog = ((ImeServiceImpl) aLambdaS140S1200000_11.l2).getKeyboardDialog();
        String str = aLambdaS140S1200000_11.s0;
        final ResultCallback resultCallback = (ResultCallback) aLambdaS140S1200000_11.l1;
        keyboardDialog.updateKeyboardValue(str, new KeyboardDialog.ActionCallback() { // from class: com.tt.miniapp.business.ime.ImeServiceImpl$updateGameKeyboardValue$1$1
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

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        ((PerformanceService) ((BdpAppContext) aLambdaS140S1200000_11.l1).getService(PerformanceService.class)).onReceiveWebPerfEntity(((TTWebPerfBridge) aLambdaS140S1200000_11.l2).webView, new JSONObject(aLambdaS140S1200000_11.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        ((RuntimeContextLogServiceImpl) aLambdaS140S1200000_11.l2).getOperator().uploadFile(aLambdaS140S1200000_11.s0, (Function1) aLambdaS140S1200000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        EventDispatchOwner<String, BdpAppInstanceEventListener> eventDispatchOwner = ((BdpInteractGameInstance) aLambdaS140S1200000_11.l2).LIZIZ;
        String str = aLambdaS140S1200000_11.s0;
        ALambdaS136S1100000_11 aLambdaS136S1100000_11 = new ALambdaS136S1100000_11(str, (Bundle) aLambdaS140S1200000_11.l1, 0);
        eventDispatchOwner.getClass();
        if (str != null && (copyOnWriteArrayList = (CopyOnWriteArrayList) ((ConcurrentHashMap) eventDispatchOwner.LIZ.getValue()).get(str)) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                aLambdaS136S1100000_11.invoke(it.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        try {
            PhoneCallHelper.markPhoneCall(((BdpAppContext) aLambdaS140S1200000_11.l1).getApplicationContext(), aLambdaS140S1200000_11.s0);
            ((SimpleOperateListener) aLambdaS140S1200000_11.l2).onCompleted(BaseOperateResult.Companion.createOK());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.se.pro12.dev.DeviceServiceCn$mCallManager$1$jumpPhoneCallPage$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((SimpleOperateListener) aLambdaS140S1200000_11.l2).onCompleted(BaseOperateResult.Companion.createNativeException(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        IAppInfo appInfo = ((BdpAppContext) aLambdaS140S1200000_11.l1).getAppInfo();
        String str = CpApiConstant.CustomException.API_INVOKE_EXCEPTION;
        Throwable th = (Throwable) aLambdaS140S1200000_11.l2;
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("api", aLambdaS140S1200000_11.s0);
        BdpExceptionMonitor.reportCustomException(appInfo, str, th, sandboxJsonObject.toJson(), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        Function1 function1 = (Function1) aLambdaS140S1200000_11.l1;
        String str = aLambdaS140S1200000_11.s0;
        if (str == null) {
            str = "";
        }
        function1.invoke(str);
        LiveAnchorPlugin liveAnchorPlugin = (LiveAnchorPlugin) aLambdaS140S1200000_11.l2;
        liveAnchorPlugin.getClass();
        BdpPool.runOnMain(new ALambdaS124S0110000_11(liveAnchorPlugin, true, 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        ((BdpMiniAppModuleService) BdpManager.getInst().getService(BdpMiniAppModuleService.class)).checkSchema((Context) aLambdaS140S1200000_11.l1, aLambdaS140S1200000_11.s0, StackUtil.getStackInfoFromThrowable((Throwable) aLambdaS140S1200000_11.l2, 6, 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        BdpLogger.d("AwemServiceImpl", "query info fail, user not exist");
        FollowAwemeCallback followAwemeCallback = (FollowAwemeCallback) aLambdaS140S1200000_11.l1;
        if (followAwemeCallback != null) {
            followAwemeCallback.onFailure(-5, "user not found");
        }
        InnerEventHelper.mpAwemeFollowResult(((AwemeServiceImpl) aLambdaS140S1200000_11.l2).getAppContext(), null, null, aLambdaS140S1200000_11.s0, Boolean.FALSE, null, "get_follow_status_fail", "cp_function_api");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        try {
            com.tt.miniapp.util.phonecall.PhoneCallHelper.makePhoneCall((BdpAppContext) aLambdaS140S1200000_11.l1, aLambdaS140S1200000_11.s0, false, (ExtendOperateListener) aLambdaS140S1200000_11.l2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.dev.DeviceServiceCnImpl$mCallManager$1$jumpPhoneCallPage$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((ExtendOperateListener) aLambdaS140S1200000_11.l2).onCompleted(ExtendOperateResult.Companion.createNativeException(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        ((JsRuntime.JsFileResult) aLambdaS140S1200000_11.l1).jsExeTs.postTs = System.currentTimeMillis();
        ((JsRuntime.JsFileResult) aLambdaS140S1200000_11.l1).postResult.setValueIfAbsent(null);
        JsRuntime jsRuntime = (JsRuntime) aLambdaS140S1200000_11.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#exeJsFileIfNot postSuccess src:");
        sb.append(aLambdaS140S1200000_11.s0);
        jsRuntime.logInfo("JsRuntime", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        Iterator<ComponentTimelineCollector<? extends BaseCompTimelineCollectorDelegate>> it = ((PageTimeline) aLambdaS140S1200000_11.l2).mCompTimelineCollectors.values().iterator();
        while (it.hasNext()) {
            JSONObject timelineInfos = it.next().getTimelineInfos(aLambdaS140S1200000_11.s0);
            if (timelineInfos != null) {
                ((com.tt.miniapp.report.pagetimeline.RouteIdData) aLambdaS140S1200000_11.l1).data.put(timelineInfos);
            }
        }
        ((PageTimeline) aLambdaS140S1200000_11.l2).flushEvent(aLambdaS140S1200000_11.s0, 500L, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS140S1200000_11 aLambdaS140S1200000_11) throws JSONException {
        JSONObject jSONObject = (JSONObject) aLambdaS140S1200000_11.l2;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("event", aLambdaS140S1200000_11.s0);
        C486640Ivz.LIZ((BdpAppContext) aLambdaS140S1200000_11.l1, null, "mp_live_event_occur", jSONObject, new JSONObject(), new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS140S1200000_11 aLambdaS140S1200000_11) throws JSONException {
        long j;
        Object objValueOf;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "na_interactive_ready_render");
            C472450IXw c472450IXw = ((GameTimeline) aLambdaS140S1200000_11.l2).mEngineInteractiveData;
            if (c472450IXw != null) {
                j = c472450IXw.LIZJ;
            } else {
                j = 0;
            }
            jSONObject.put("timestamp", j);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("params", jSONObject2);
            C472450IXw c472450IXw2 = ((GameTimeline) aLambdaS140S1200000_11.l2).mEngineInteractiveData;
            if (c472450IXw2 != null) {
                objValueOf = Float.valueOf(c472450IXw2.LIZLLL);
            } else {
                objValueOf = 0;
            }
            jSONObject2.put("change_multiplier", objValueOf);
            ((RouteIdData) aLambdaS140S1200000_11.l1).LJ.put(jSONObject);
            ((GameTimeline) aLambdaS140S1200000_11.l2).flushEvent(aLambdaS140S1200000_11.s0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.gam53.GameTimeline$engineInteractiveReady$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GameTimeline", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        String appId;
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        boolean zPreloadChildProcess = MiniAppLaunchInfoPool.preloadChildProcess(application, PreloadEntryType.PreloadApp.INSTANCE, aLambdaS140S1200000_11.s0, (ExtraParams) aLambdaS140S1200000_11.l2);
        BdpAppPreloadEntity bdpAppPreloadEntity = (BdpAppPreloadEntity) aLambdaS140S1200000_11.l1;
        if (bdpAppPreloadEntity == null || (appId = bdpAppPreloadEntity.getAppId()) == null) {
            appId = "";
        }
        if (zPreloadChildProcess && appId.length() > 0) {
            PreloadRecordUtil.triggerSourcesPreload(appId, PreloadRecordUtil.PreloadSources.MiniXCreate);
            MiniAppLaunchInfoPool.getAppXProcessMonitor().waitBindInfo().map(new ALambdaS142S1000000_11(appId, 42)).start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((Flow) aLambdaS140S1200000_11.l1).put("startTimeMillis", Long.valueOf(jCurrentTimeMillis));
        ((Flow) aLambdaS140S1200000_11.l1).put("startTime", Long.valueOf(SystemClock.elapsedRealtime()));
        PageTimeline.AppServiceInfo startAppServiceInfo = ((PageTimeline) ((JscCoreService) aLambdaS140S1200000_11.l2).getAppContext().getService(PageTimeline.class)).getStartAppServiceInfo();
        startAppServiceInfo.setPath(aLambdaS140S1200000_11.s0);
        startAppServiceInfo.setMStartAppServicePostTs(jCurrentTimeMillis);
        ((JscCoreService) aLambdaS140S1200000_11.l2).mStartAppServicePostResult.setValueIfAbsent(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        int level;
        TrustExtra trustExtra;
        TrustExtra trustExtra2;
        String version = null;
        Event.Builder builder = Event.builder("mp_disclaimer_close_click", (BdpAppContext) aLambdaS140S1200000_11.l1, null, null);
        MetaInfo metaInfo = ((BdpAppContext) aLambdaS140S1200000_11.l1).getAppInfo().getMetaInfo();
        if (metaInfo != null && (trustExtra2 = metaInfo.trustExtra()) != null) {
            level = trustExtra2.getLevel();
        } else {
            level = 0;
        }
        builder.kv("mp_trust_level", Integer.valueOf(level));
        builder.kv("page_template", aLambdaS140S1200000_11.s0);
        builder.kv("is_v3", Integer.valueOf(Intrinsics.areEqual((Boolean) aLambdaS140S1200000_11.l2, Boolean.TRUE) ? 1 : 0));
        MetaInfo metaInfo2 = ((BdpAppContext) aLambdaS140S1200000_11.l1).getAppInfo().getMetaInfo();
        if (metaInfo2 != null && (trustExtra = metaInfo2.trustExtra()) != null) {
            version = trustExtra.getVersion();
        }
        builder.kv("version", version);
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        int level;
        TrustExtra trustExtra;
        TrustExtra trustExtra2;
        String version = null;
        Event.Builder builder = Event.builder("mp_disclaimer_toast_show", (BdpAppContext) aLambdaS140S1200000_11.l1, null, null);
        MetaInfo metaInfo = ((BdpAppContext) aLambdaS140S1200000_11.l1).getAppInfo().getMetaInfo();
        if (metaInfo != null && (trustExtra2 = metaInfo.trustExtra()) != null) {
            level = trustExtra2.getLevel();
        } else {
            level = 0;
        }
        builder.kv("mp_trust_level", Integer.valueOf(level));
        builder.kv("page_template", aLambdaS140S1200000_11.s0);
        builder.kv("is_v3", Integer.valueOf(Intrinsics.areEqual((Boolean) aLambdaS140S1200000_11.l2, Boolean.TRUE) ? 1 : 0));
        MetaInfo metaInfo2 = ((BdpAppContext) aLambdaS140S1200000_11.l1).getAppInfo().getMetaInfo();
        if (metaInfo2 != null && (trustExtra = metaInfo2.trustExtra()) != null) {
            version = trustExtra.getVersion();
        }
        builder.kv("version", version);
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        String str = ((BdpAppSettingsUpdater) aLambdaS140S1200000_11.l2).LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mock ");
        sb.append(aLambdaS140S1200000_11.s0);
        sb.append(" = ");
        sb.append((JSONObject) aLambdaS140S1200000_11.l1);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        ((MainSettingsProvider) ((BdpAppSettingsUpdater) aLambdaS140S1200000_11.l2).LJFF.getValue()).setMockSettings(((BdpAppSettingsUpdater) aLambdaS140S1200000_11.l2).LIZIZ, aLambdaS140S1200000_11.s0, (JSONObject) aLambdaS140S1200000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS140S1200000_11 aLambdaS140S1200000_11) throws JSONException {
        JSONObject jSONObject = (JSONObject) aLambdaS140S1200000_11.l1;
        if (jSONObject == null) {
            ((BdpMainSettingsUpdater) aLambdaS140S1200000_11.l2).LJIIIIZZ.remove(aLambdaS140S1200000_11.s0);
        } else {
            ((BdpMainSettingsUpdater) aLambdaS140S1200000_11.l2).LJIIIIZZ.put(aLambdaS140S1200000_11.s0, jSONObject);
        }
        if (!((BdpMainSettingsUpdater) aLambdaS140S1200000_11.l2).LJI) {
            ((BdpMainSettingsUpdater) aLambdaS140S1200000_11.l2).LJFF("mock_success", BdpMainSettingsUpdater.LJ(((BdpMainSettingsUpdater) aLambdaS140S1200000_11.l2).LJII.loadSettingsModel(), ((BdpMainSettingsUpdater) aLambdaS140S1200000_11.l2).LJIIIIZZ), "mock");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        ((IBatManManger) aLambdaS140S1200000_11.l1).LJIIL(((UnityCloudGameAbility) aLambdaS140S1200000_11.l2).LJ);
        BdpAppContext bdpAppContext = ((UnityCloudGameAbility) aLambdaS140S1200000_11.l2).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init_fail_");
        sb.append(aLambdaS140S1200000_11.s0);
        C473250IaO.LIZIZ(bdpAppContext, false, StringBuilderCache.release(sb), ((UnityCloudGameAbility) aLambdaS140S1200000_11.l2).LJIIIIZZ);
        ((IBatManManger) aLambdaS140S1200000_11.l1).LJIJJLI(false);
        UnityCloudGameAbility unityCloudGameAbility = (UnityCloudGameAbility) aLambdaS140S1200000_11.l2;
        unityCloudGameAbility.getClass();
        unityCloudGameAbility.LJIIIIZZ = "";
        ((UnityCloudGameAbility) aLambdaS140S1200000_11.l2).LJII.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        ((IBatManManger) aLambdaS140S1200000_11.l1).LJIJJLI(false);
        ((IBatManManger) aLambdaS140S1200000_11.l1).LJIIL(((UnityCloudGameAbility) aLambdaS140S1200000_11.l2).LJ);
        StringBuilder sb = StringBuilderCache.get();
        AbstractC484120Irv.Companion.getClass();
        sb.append(AbstractC484120Irv.TAG);
        sb.append("xplay");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("xplay play fail ");
        sb2.append(aLambdaS140S1200000_11.s0);
        BdpLogger.d(strRelease, StringBuilderCache.release(sb2));
        BdpAppContext bdpAppContext = ((UnityCloudGameAbility) aLambdaS140S1200000_11.l2).LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("play_fail_");
        sb3.append(aLambdaS140S1200000_11.s0);
        C473250IaO.LIZIZ(bdpAppContext, false, StringBuilderCache.release(sb3), ((UnityCloudGameAbility) aLambdaS140S1200000_11.l2).LJIIIIZZ);
        ((UnityCloudGameAbility) aLambdaS140S1200000_11.l2).LJII.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS140S1200000_11 aLambdaS140S1200000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phase", "");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("data", jSONObject2);
        String[] pagePathAndQuery = AppConfigParser.getPagePathAndQuery(aLambdaS140S1200000_11.s0);
        String str = pagePathAndQuery[0];
        String str2 = pagePathAndQuery[1];
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS140S1200000_11.l1;
        jSONObject2.put("schema", schemaInfo.toUri());
        jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        jSONObject2.put("query", str2);
        jSONObject2.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
        ArrayList arrayList = new ArrayList();
        arrayList.add(TuplesKt.to("type", "env"));
        arrayList.add(TuplesKt.to("name", "launch"));
        arrayList.add(TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
        LogOperator operator = ((RuntimeContextLogServiceImpl) aLambdaS140S1200000_11.l2).getOperator();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
        operator.saveCollectLogs(arrayList, "info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        long jStop;
        if (!((GameLiveServiceImpl) aLambdaS140S1200000_11.l2).isLiving()) {
            ((Function0) aLambdaS140S1200000_11.l1).invoke();
        } else {
            GameLiveServiceImpl gameLiveServiceImpl = (GameLiveServiceImpl) aLambdaS140S1200000_11.l2;
            Function0 function0 = (Function0) aLambdaS140S1200000_11.l1;
            String str = aLambdaS140S1200000_11.s0;
            synchronized (gameLiveServiceImpl) {
                if (!gameLiveServiceImpl.isLiving()) {
                    function0.invoke();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stopLive:");
                    sb.append(str);
                    BdpLogger.i("GLive.client.service", StringBuilderCache.release(sb));
                    GLiveEventUtil gLiveEventUtil = GLiveEventUtil.INSTANCE;
                    BdpAppContext appContext = gameLiveServiceImpl.getAppContext();
                    String str2 = gameLiveServiceImpl.mLiveStartType;
                    TimeMeter timeMeter = gameLiveServiceImpl.mLiveStartTs;
                    if (timeMeter != null) {
                        jStop = timeMeter.stop();
                    } else {
                        jStop = 0;
                    }
                    gLiveEventUtil.mpLiveEnd(appContext, str2, str, jStop);
                    gameLiveServiceImpl.mLiveStartTs = null;
                    gameLiveServiceImpl.mTriggerAutoLived = false;
                    if (Intrinsics.areEqual(str, "leave_live")) {
                        gameLiveServiceImpl.getMSpHelper$minigame_ext_live_stream_release().updateAutoShowLive(false);
                    }
                    gameLiveServiceImpl.getMDataHelper$minigame_ext_live_stream_release().onLiveStopped();
                    GLiveStreamHelper mStreamHelper$minigame_ext_live_stream_release = gameLiveServiceImpl.getMStreamHelper$minigame_ext_live_stream_release();
                    if (mStreamHelper$minigame_ext_live_stream_release != null) {
                        mStreamHelper$minigame_ext_live_stream_release.onLiveStopped();
                    }
                    gameLiveServiceImpl.getMUIHelper$minigame_ext_live_stream_release().onLiveStopped();
                    GLiveMenuItem mMenuItem$minigame_ext_live_stream_release = gameLiveServiceImpl.getMMenuItem$minigame_ext_live_stream_release();
                    if (mMenuItem$minigame_ext_live_stream_release != null) {
                        mMenuItem$minigame_ext_live_stream_release.updateMenuStatus(false);
                    }
                    gameLiveServiceImpl.getMGameCustomHelper$minigame_ext_live_stream_release().onLiveStopped();
                    function0.invoke();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        if (!((GLiveGameCustomHelper) aLambdaS140S1200000_11.l2).getService().isLiving()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("API start live(");
            sb.append(aLambdaS140S1200000_11.s0);
            sb.append(')');
            BdpLogger.i("GLive.client.m.custom.api", StringBuilderCache.release(sb));
            GLiveStartLiveUtil.INSTANCE.tryOpenLive(((GLiveGameCustomHelper) aLambdaS140S1200000_11.l2).getService(), "game_trigger", false, null, new ALambdaS484S0200000_11((Function2) aLambdaS140S1200000_11.l1, (Function2<? super Integer, ? super Boolean, Unit>) aLambdaS140S1200000_11.l2, (GLiveGameCustomHelper) 8));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("API stop live(");
            sb2.append(aLambdaS140S1200000_11.s0);
            sb2.append(')');
            BdpLogger.d("GLive.client.m.custom.api", StringBuilderCache.release(sb2));
            ((GLiveGameCustomHelper) aLambdaS140S1200000_11.l2).getService().getMGuideQuitHelper$minigame_ext_live_stream_release().handleLiveQuit(new ALambdaS484S0200000_11((Function2) aLambdaS140S1200000_11.l1, (Function2<? super Integer, ? super Boolean, Unit>) aLambdaS140S1200000_11.l2, (GLiveGameCustomHelper) 9));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS140S1200000_11 aLambdaS140S1200000_11) throws Exception {
        LaunchInfo launchInfoLJIIIIZZ;
        LaunchInfo launchInfoLJIIIIZZ2;
        LaunchScheduler launchScheduler = (LaunchScheduler) ((LaunchAppServiceImpl) aLambdaS140S1200000_11.l2).getAppContext().getService(LaunchScheduler.class);
        SafeBundle launchBundleData = launchScheduler.getLaunchBundleData();
        launchScheduler.tryFinishApp(4, ExitReason.RESTART, aLambdaS140S1200000_11.s0);
        Activity currentActivity = ((LaunchAppServiceImpl) aLambdaS140S1200000_11.l2).getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type com.minigame.merge.miniapphost.MiniGameContainerActivity");
        ActivityC489520J1n activityC489520J1n = (ActivityC489520J1n) currentActivity;
        C484670Iso c484670Iso = activityC489520J1n.e;
        if (c484670Iso != null) {
            ((MiniAppStatusService) c484670Iso.getService(MiniAppStatusService.class)).setCurrentActivity(null);
            ((KeyBoardHeightService) c484670Iso.getService(KeyBoardHeightService.class)).unBind();
            ((LaunchScheduler) c484670Iso.getService(LaunchScheduler.class)).unbind();
            ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).destroyLiveWindowView();
            String appId = c484670Iso.e.getAppId();
            if (appId != null && (launchInfoLJIIIIZZ2 = MiniGameLaunchInfoPool.LJIIIIZZ(appId)) != null) {
                launchInfoLJIIIIZZ2.bindActivity(null);
            }
        }
        activityC489520J1n.e = null;
        InterfaceC489530J1o interfaceC489530J1o = activityC489520J1n.c;
        if (interfaceC489530J1o != null) {
            interfaceC489530J1o.onDestroy();
            activityC489520J1n.c = null;
        }
        AppContextManager.finishAppContext(((LaunchAppServiceImpl) aLambdaS140S1200000_11.l2).getAppContext(), 4);
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(((LaunchAppServiceImpl) aLambdaS140S1200000_11.l2).getAutoRecordRestartSchemaInfo(aLambdaS140S1200000_11.s0, (SchemaInfo) aLambdaS140S1200000_11.l1));
        String strCreateRouteId = RouteIdCreator.createRouteId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jUptimeMillis = SystemClock.uptimeMillis();
        launchBundleData.putLong("bdp_open_start_timestamp", jCurrentTimeMillis);
        launchBundleData.putLong("bdp_open_start_uptime", jUptimeMillis);
        launchBundleData.putLong("bdp_start_activity_timestamp", jCurrentTimeMillis);
        launchBundleData.putLong("bdp_start_activity_uptime", jUptimeMillis);
        launchBundleData.putString("bdp_open_route_id", strCreateRouteId);
        launchBundleData.putBoolean("relaunch_with_activity", true);
        C484670Iso c484670Iso2 = (C484670Iso) AppContextManager.bindAppContext(schemaInfo, MiniGameContextCreator.getInstance(), activityC489520J1n.getClass());
        if (c484670Iso2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#restartAppNew bindAppContext failed routeId=");
            sb.append(strCreateRouteId);
            sb.append(" schema=");
            sb.append(schemaInfo);
            BdpLogger.e("MiniGameContainerActivity", StringBuilderCache.release(sb));
            activityC489520J1n.finish();
        } else {
            ((GameTimeline) c484670Iso2.getService(GameTimeline.class)).setRouteId(strCreateRouteId, schemaInfo.getAppId());
            activityC489520J1n.W3(null, c484670Iso2, schemaInfo, launchBundleData, true);
            C491500J9d.LIZ();
            InterfaceC489530J1o interfaceC489530J1o2 = activityC489520J1n.c;
            if (interfaceC489530J1o2 != null) {
                interfaceC489530J1o2.onStart();
            }
            InterfaceC489530J1o interfaceC489530J1o3 = activityC489520J1n.c;
            if (interfaceC489530J1o3 != null) {
                interfaceC489530J1o3.onResume();
            }
            if (ProcessUtils.isMainProcess(activityC489520J1n) && (launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(schemaInfo.getAppId())) != null) {
                launchInfoLJIIIIZZ.updateRestartLaunchConfig(strCreateRouteId, jCurrentTimeMillis, jUptimeMillis);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS140S1200000_11 aLambdaS140S1200000_11) {
        Bundle bundle = new Bundle();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Bitmap bitmap = (Bitmap) aLambdaS140S1200000_11.l1;
            if (bitmap != null) {
                FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) aLambdaS140S1200000_11.l2;
                File ctxCacheDir = MglStorageUtils.getCtxCacheDir(feedDirectPlayCardService.getAppContext().a, "mgl-snapshot");
                if (!ctxCacheDir.exists()) {
                    ctxCacheDir.mkdirs();
                }
                if (bitmap.getWidth() > bitmap.getHeight()) {
                    byte[] bArrLIZIZ = C491500J9d.LIZIZ(bitmap);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(System.currentTimeMillis());
                    sb.append(".all");
                    File file = new File(ctxCacheDir, StringBuilderCache.release(sb));
                    IOUtils.writeBytesToFile(file.getAbsolutePath(), bArrLIZIZ);
                    bundle.putString("all_screenshot_path", file.getAbsolutePath());
                } else {
                    int screenWidth = DevicesUtil.getScreenWidth(feedDirectPlayCardService.getAppContext().a);
                    double screenHeight = DevicesUtil.getScreenHeight(feedDirectPlayCardService.getAppContext().a);
                    int i = (int) (0.1d * screenHeight);
                    Rect rect = new Rect(0, i, screenWidth, i + 115);
                    int i2 = (int) (screenHeight * 0.7d);
                    Rect rect2 = new Rect(0, i2, screenWidth, i2 + 115);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(bitmap, top…idth(), topRect.height())");
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, rect2.left, rect2.top, rect2.width(), rect2.height());
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(bitmap, bot…h(), bottomRect.height())");
                    byte[] bArrLIZIZ2 = C491500J9d.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    byte[] bArrLIZIZ3 = C491500J9d.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(System.currentTimeMillis());
                    sb2.append(".top");
                    File file2 = new File(ctxCacheDir, StringBuilderCache.release(sb2));
                    IOUtils.writeBytesToFile(file2.getAbsolutePath(), bArrLIZIZ2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(System.currentTimeMillis());
                    sb3.append(".bottom");
                    File file3 = new File(ctxCacheDir, StringBuilderCache.release(sb3));
                    IOUtils.writeBytesToFile(file3.getAbsolutePath(), bArrLIZIZ3);
                    String absolutePath = file2.getAbsolutePath();
                    String absolutePath2 = file3.getAbsolutePath();
                    bundle.putString("top_screenshot_path", absolutePath);
                    bundle.putString("bottom_screenshot_path", absolutePath2);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.FeedDirectPlayCardService$notifyUpdateGradientColor$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getScreenshot exception = ");
            sb4.append(e.getMessage());
            BdpLogger.e("FeedDirectPlayCardService", StringBuilderCache.release(sb4));
        }
        MiniGameEventBridge.INSTANCE.dispatchEvent(aLambdaS140S1200000_11.s0, "on_update_game_screenshot", bundle);
        BdpLogger.d("FeedDirectPlayCardService", "getScreenshotForFeedGame duration:", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(String str, RuntimeContextLogServiceImpl runtimeContextLogServiceImpl, SchemaInfo schemaInfo, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = runtimeContextLogServiceImpl;
        this.l1 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(String str, ExtraParams extraParams, BdpAppPreloadEntity bdpAppPreloadEntity, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = extraParams;
        this.l1 = bdpAppPreloadEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(BdpAppSettingsUpdater bdpAppSettingsUpdater, String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = bdpAppSettingsUpdater;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(BdpInteractGameInstance bdpInteractGameInstance, String str, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = bdpInteractGameInstance;
        this.s0 = str;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(JSONObject jSONObject, String str, BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l2 = jSONObject;
        this.s0 = str;
        this.l1 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(LaunchAppServiceImpl launchAppServiceImpl, String str, SchemaInfo schemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = launchAppServiceImpl;
        this.s0 = str;
        this.l1 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S1200000_11(GLiveGameCustomHelper gLiveGameCustomHelper, GLiveGameCustomHelper gLiveGameCustomHelper2, String str, Function2<? super Integer, ? super Boolean, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l2 = gLiveGameCustomHelper;
        this.s0 = gLiveGameCustomHelper2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S1200000_11(MultiPackageFileDownloadManager multiPackageFileDownloadManager, String str, MultiPackageFileDownloadManager.MultiFileDownloadListener multiFileDownloadListener, int i) {
        super(0);
        this.$t = i;
        this.l2 = multiPackageFileDownloadManager;
        this.s0 = str;
        this.l1 = multiFileDownloadListener;
    }
}
