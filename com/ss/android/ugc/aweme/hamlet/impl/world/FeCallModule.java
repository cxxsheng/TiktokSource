package com.ss.android.ugc.aweme.hamlet.impl.world;

import X.C0OED;
import X.C1223300hpV;
import X.C12DM;
import X.C12QM;
import X.C12QP;
import X.C12QU;
import X.C12QW;
import X.C12QZ;
import X.C12R8;
import X.C12RG;
import X.C12RJ;
import X.C12SY;
import X.C12TL;
import X.C1723450uqC;
import X.C19793912Pu;
import X.C19796212Qr;
import X.C19797212Rb;
import X.C19800512Si;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C405550FoU;
import X.C435710Gw2;
import X.C437800GzP;
import X.InterfaceC1301440jrX;
import X.InterfaceC19796612Qv;
import X.InterfaceC789150Uqk;
import X.RunnableC19794812Qd;
import X.RunnableC829450WYy;
import X.RunnableC829460WYz;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXEventName;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.hamlet.api.WorldEngineType;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.message.PetIncubateDataSource;
import com.ss.android.ugc.aweme.hamlet.impl.message.PetIncubateDataSource$conversationListObserver$1;
import com.ss.android.ugc.aweme.hamlet.impl.model.NotificationInfo;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData;
import com.ss.android.ugc.aweme.hamlet.impl.model.XplayExtraInfo;
import com.ss.android.ugc.aweme.hamlet.impl.rtc.HamletWorldRtcMgr;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam;
import com.ss.android.ugc.aweme.hamlet.impl.view.GameShellView;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.hamlet.impl.world.proxy.CloudWorldProxy;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IResolutionInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayViewInterface;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class FeCallModule implements IVBridgeModule {
    public static final C12SY Companion = new Object() { // from class: X.12SY
    };

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule
    public String getBridgeTunnel() {
        String TUNNEL_FE = VBridgeManager.TUNNEL_FE;
        Intrinsics.checkNotNullExpressionValue(TUNNEL_FE, "TUNNEL_FE");
        return TUNNEL_FE;
    }

    private final String getNetworkType() {
        if (NetworkStateManager.getInstance().LIZJ()) {
            return "wifi";
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            return "none";
        }
        return "cellular";
    }

    @VBridgeMethod(callName = "xplayJoinQueue")
    public final void xplayJoinQueue() {
        final C12DM c12dm;
        ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
        if ((iSCXGameProxyLIZIZ instanceof C12DM) && (c12dm = (C12DM) iSCXGameProxyLIZIZ) != null) {
            HamletPool.LIZJ(new Runnable() { // from class: X.12DS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IQueueToken iQueueTokenJoinQueue;
                    C12DM c12dm2 = c12dm;
                    XplayViewInterface xplayViewInterface = c12dm2.LJFF;
                    if (xplayViewInterface != null) {
                        iQueueTokenJoinQueue = xplayViewInterface.joinQueue();
                    } else {
                        iQueueTokenJoinQueue = null;
                    }
                    c12dm2.LJIIJJI = iQueueTokenJoinQueue;
                    c12dm2.LIZIZ(SCXEventName.XPLAY_QUEUE_START, c12dm2.LJIIZILJ);
                    C405550FoU.LJ("xplay_queue", null);
                }
            });
        }
    }

    @VBridgeMethod(callName = "stopPerfMonitor")
    public final void stopPerfMonitor(@VBridgeParam("report") boolean z) {
        C12RG.LIZJ(z);
    }

    @VBridgeMethod(callName = "setPetUseSuccess")
    public final void setPetUseSuccess(@VBridgeParam("data") Map<String, ? extends Object> map) {
        C12QP.LIZ.LIZ(map);
    }

    @VBridgeMethod(callName = "changeRoomRequestSuccess")
    public final void changeRoomRequestSuccess(@VBridgeParam("data") Map<String, ? extends Object> map) {
        C12QP c12qp = C12QP.LIZ;
        c12qp.LIZLLL();
        c12qp.LIZ(map);
    }

    @VBridgeMethod(callName = "onEnterRoomRequestSuccess")
    public final void onEnterRoomRequestSuccess(@VBridgeParam("data") Map<String, ? extends Object> map) {
        LogUtil.LIZ("FeCallModule", "onEnterRoomRequestSuccess");
        C12R8.LJ = true;
        C12QP.LIZ.LIZ(map);
    }

    @VBridgeMethod(callName = "quitRoomSuccess")
    public final void quitRoomSuccess(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C12QP.LIZ.LIZLLL();
        C12R8.LJFF = false;
    }

    @VBridgeMethod(callName = "checkUnityInitEnd")
    public final void checkUnityInitEnd(@VBridgeParam VBridgeContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", C12R8.LIZLLL);
        context.callBackResult(jSONObject);
    }

    @VBridgeMethod(callName = "closeAboveDialog")
    public final void clearAboveDialog(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("FeCallModule", "closeAboveDialog");
        WorldActivity worldActivity = C12R8.LIZJ;
        if (worldActivity != null) {
            HamletPool.LIZJ(new RunnableC829450WYy(worldActivity));
        }
    }

    @VBridgeMethod(callName = "closeAbovePage")
    public final void clearAbovePage(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("FeCallModule", "closeAbovePage");
        WorldActivity worldActivity = C12R8.LIZJ;
        if (worldActivity != null) {
            HamletPool.LIZJ(new RunnableC829460WYz(worldActivity));
        }
    }

    @VBridgeMethod(callName = "clickEventCapture")
    public final void clickEventCapture(@VBridgeParam("enable") final boolean z) {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickEventCapture:");
        sb.append(z);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        HamletPool.LIZJ(new Runnable() { // from class: X.0WUI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WorldActivity worldActivity = C12R8.LIZJ;
                if (worldActivity != null) {
                    boolean z2 = z;
                    GameShellView gameShellView = worldActivity.b;
                    if (gameShellView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gameViewContainer");
                        gameShellView = null;
                    }
                    gameShellView.setClickEventCapture(z2);
                }
            }
        });
    }

    @VBridgeMethod(callName = "getSCApkInfo")
    public final void getSCApkInfo(@VBridgeParam VBridgeContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("info", C12QW.LIZJ("sc_apk_info"));
        context.callBackResult(jSONObject);
    }

    @VBridgeMethod(callName = "loadHamletPlugin")
    public final void loadHamletPlugin(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("FeCallModule", "loadHamletPlugin");
        HamletWorldRtcMgr.LJIILIIL(new ALambdaS870S0100000_39(context, 501));
    }

    @VBridgeMethod(callName = "monitorApiRequest")
    public final void monitorApiRequest(@VBridgeParam("url") String url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        WorldTechMonitor.reportNetApi(0, "req", 0L, C435710Gw2.LIZ(url), url, null);
    }

    @VBridgeMethod(callName = "onEnterRoomSuccess")
    public final void onEnterRoomSuccess(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("FeCallModule", "onEnterRoomSuccess");
        C405550FoU.LIZJ("enter_room", null);
        C405550FoU.LIZJ("launch_world", null);
        HamletPool.LIZJ(new Runnable() { // from class: X.12Qu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject param = context.getBridgeMsg().getParam();
                WorldActivity worldActivity = WorldActivityManager.LJIIJJI;
                if (worldActivity != null && !worldActivity.isFinishing()) {
                    WorldActivity worldActivity2 = WorldActivityManager.LJIIJJI;
                    if (worldActivity2 != null) {
                        worldActivity2.X3();
                    }
                    C12RH c12rhLIZ = C12RG.LIZ("memory_main");
                    AFLambdaS397S0000000_39 callback = AFLambdaS397S0000000_39.get$arr$(219);
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    c12rhLIZ.LJII = callback;
                    c12rhLIZ.LIZLLL(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    C12RG.LIZ("fps").LIZ(0.0f);
                    C12QU c12qu = WorldActivityManager.LIZJ;
                    if (c12qu != null) {
                        c12qu.LJII(param);
                        return;
                    }
                    return;
                }
                LogUtil.LIZIZ("WorldActivity", "onEnterRoomSuccess, activity is null or finishing");
            }
        });
    }

    @VBridgeMethod(callName = "pauseEngine")
    public final void pauseEngine(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("FeCallModule", "pauseEngine");
        ISCXGameProxy iSCXGameProxyLIZIZ = WorldActivityManager.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            iSCXGameProxyLIZIZ.LJIILJJIL();
        }
    }

    @VBridgeMethod(callName = "resetWorldState")
    public final void resetWorldState(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (C0OED.LIZ) {
            LogUtil.LIZ("WorldState", "resetWorldState");
            C0OED.LIZIZ = new LinkedHashMap();
        }
    }

    @VBridgeMethod(callName = "resumeEngine")
    public final void resumeEngine(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("FeCallModule", "resumeEngine");
        ISCXGameProxy iSCXGameProxyLIZIZ = WorldActivityManager.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            iSCXGameProxyLIZIZ.LJIJ();
        }
    }

    @VBridgeMethod(callName = "syncLynxWorldState")
    public final void syncLynxWorldState(@VBridgeParam("state") Map<String, ? extends Object> map) {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncLynxWorldState:");
        sb.append(map);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        C0OED.LIZ.LIZ(map);
    }

    @VBridgeMethod(callName = "updateEnterType")
    public final void updateEnterType(@VBridgeParam("enter_type") String enterType) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C12QP.LIZ.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_type", enterType)));
    }

    @VBridgeMethod(callName = "closeAbovePageAndDialog")
    public final void closeAbovePageAndDialog(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("FeCallModule", "closeAbovePageAndDialog");
        WorldActivity worldActivity = C12R8.LIZJ;
        if (worldActivity != null) {
            HamletPool.LIZJ(new RunnableC829450WYy(worldActivity));
            HamletPool.LIZJ(new RunnableC829460WYz(worldActivity));
        }
    }

    @VBridgeMethod(callName = "determineEngineType")
    public final void determineEngineType(@VBridgeParam VBridgeContext context) throws JSONException {
        WorldEngineType worldEngineType;
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        if (C19796212Qr.LIZ()) {
            worldEngineType = WorldEngineType.CLOUD_GAME;
        } else {
            worldEngineType = WorldEngineType.NATIVE;
        }
        jSONObject.put("engine_type", worldEngineType.getValue());
        context.callBackResult(jSONObject);
    }

    @VBridgeMethod(callName = "getStateAndCommonParams")
    public final void getStateAndCommonParams(@VBridgeParam VBridgeContext context) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(context, "context");
        Pair[] pairArr = new Pair[2];
        synchronized (C0OED.LIZ) {
            map = C0OED.LIZIZ;
        }
        pairArr[0] = TuplesKt.to("state", map);
        pairArr[1] = TuplesKt.to("commonParams", C12QP.LIZ.LIZIZ());
        context.callBackResult(MapsKt__MapsKt.mapOf(pairArr));
    }

    @VBridgeMethod(callName = "isHamletPluginLoaded")
    public final void isHamletPluginLoaded(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJIIJ = HamletWorldRtcMgr.LJIIJ();
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHamletPluginLoaded > ");
        sb.append(zLJIIJ);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        context.callBackResult(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("loaded", Boolean.valueOf(zLJIIJ))));
    }

    @VBridgeMethod(callName = "isSupportScreenOrientation")
    public final void isSupportScreenOrientation(@VBridgeParam VBridgeContext context) {
        boolean zLJIIJJI;
        Intrinsics.checkNotNullParameter(context, "context");
        ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            zLJIIJJI = iSCXGameProxyLIZIZ.LJIIJJI();
        } else {
            zLJIIJJI = false;
        }
        context.callBackResult(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("support", Boolean.valueOf(zLJIIJJI))));
    }

    @VBridgeMethod(callName = "setDecorFitsSystemWindows")
    public final void setDecorFitsSystemWindows(@VBridgeParam("fit") final boolean z) {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSoftInputMode: ");
        sb.append(z);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        if (Build.VERSION.SDK_INT >= 30) {
            HamletPool.LIZJ(new Runnable() { // from class: X.0WXA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    WorldActivity worldActivity = C12R8.LIZJ;
                    if (worldActivity != null && (window = worldActivity.getWindow()) != null) {
                        window.setDecorFitsSystemWindows(z);
                    }
                }
            });
        }
    }

    @VBridgeMethod(callName = "xplayExtra2Server")
    public final void xplayExtra2Server(@VBridgeParam VBridgeContext context) {
        C12DM c12dm;
        Intrinsics.checkNotNullParameter(context, "context");
        ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
        if ((iSCXGameProxyLIZIZ instanceof C12DM) && (c12dm = (C12DM) iSCXGameProxyLIZIZ) != null) {
            try {
                context.callBackResult(new JSONObject(c12dm.LIZLLL.getExtra2Sever()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.scx.eng.xpl.XplayGameEngineProxy", "getExtra2Server", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @VBridgeMethod(callName = "batteryStatus")
    public final void getBatteryStatus(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C437800GzP c437800GzP = C437800GzP.LIZ;
        c437800GzP.getClass();
        c437800GzP.getClass();
        context.callBackResult(MapsKt__MapsKt.mapOf(TuplesKt.to("level", Integer.valueOf(C437800GzP.LIZIZ)), TuplesKt.to("is_charging", Boolean.valueOf(C437800GzP.LIZJ)), TuplesKt.to("__VB_PARAM_HF__", 1)));
    }

    @VBridgeMethod(callName = "getDefaultMetaData")
    public final void getDefaultMetaData(@VBridgeParam VBridgeContext context) {
        JSONObject jSONObject;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            WorldMetaData worldMetaData = new WorldMetaData();
            worldMetaData.setApkVersion("1.0.0");
            worldMetaData.setApkUrl(C19797212Rb.LIZ());
            worldMetaData.setApkMd5("");
            if (DebugHelper.LIZ() && C12QW.LIZIZ("use_qa_apk")) {
                str = "com.bytedance.hamlet###104_test_4";
            } else {
                str = "com.bytedance.hamlet###104_test_2";
            }
            worldMetaData.setCloudGameId(str);
            worldMetaData.setCloudGameAccelerate(true);
            jSONObject = new JSONObject(C19800512Si.LIZLLL(worldMetaData));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.FeCallModule", "getDefaultMetaData", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("FeCallModule", "getDefaultMetaData", th);
            jSONObject = null;
        }
        context.callBackResult(jSONObject);
    }

    @VBridgeMethod(callName = "networkStatus")
    public final void getNetworkStatus(@VBridgeParam VBridgeContext context) {
        long jLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("type", getNetworkType());
        C12QU c12qu = WorldActivityManager.LIZJ;
        long j = 0;
        if (c12qu != null) {
            jLIZJ = c12qu.LIZJ();
        } else {
            jLIZJ = 0;
        }
        pairArr[1] = TuplesKt.to("rtt", Long.valueOf(jLIZJ));
        C12QU c12qu2 = WorldActivityManager.LIZJ;
        if (c12qu2 != null && (c12qu2 instanceof CloudWorldProxy)) {
            Intrinsics.checkNotNull(c12qu2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hamlet.impl.world.proxy.CloudWorldProxy");
            j = ((CloudWorldProxy) c12qu2).LJII;
        }
        pairArr[2] = TuplesKt.to("bitrate", Long.valueOf(j));
        pairArr[3] = TuplesKt.to("__VB_PARAM_HF__", 1);
        context.callBackResult(MapsKt__MapsKt.mapOf(pairArr));
    }

    @VBridgeMethod(callName = "getScreenOrientation")
    public final void getScreenOrientation(@VBridgeParam VBridgeContext context) {
        Integer numValueOf;
        Resources resources;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        WorldActivity worldActivity = C12R8.LIZJ;
        if (worldActivity != null && (resources = worldActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            numValueOf = Integer.valueOf(configuration.orientation);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            context.callBackResult(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("orientation", "landscape")));
        } else {
            context.callBackResult(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("orientation", "portrait")));
        }
    }

    @VBridgeMethod(callName = "isHamletPluginInstalled")
    public final void isHamletPluginInstalled(@VBridgeParam VBridgeContext context) {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = true;
        if (!HamletWorldRtcMgr.LJIIIZ() && ((iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false)) == null || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.plugin.hamlet.marsv1"))) {
            z = false;
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHamletPluginInstalled > ");
        sb.append(z);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        context.callBackResult(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("installed", Boolean.valueOf(z))));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod(callName = "queryNativeState")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void queryNativeState(@com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext r6) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            boolean r1 = X.C12TL.LIZ()
            java.lang.String r0 = "is_im_oncall"
            r3.put(r0, r1)
            com.ss.android.ugc.aweme.hamlet.api.WorldEngineType r0 = X.C12R8.LIZLLL()
            java.lang.String r1 = r0.getValue()
            java.lang.String r0 = "engine_type"
            r3.put(r0, r1)
            X.12QU r0 = com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager.LIZJ
            r4 = 0
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData r0 = r0.LIZIZ
            if (r0 == 0) goto L71
            java.lang.String r1 = r0.getApkVersion()
        L2d:
            java.lang.String r0 = "engine_version"
            r3.put(r0, r1)
            boolean r1 = com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager.LJIIIZ
            java.lang.String r0 = "is_background"
            r3.put(r0, r1)
            boolean r1 = com.ss.android.ugc.aweme.hamlet.impl.rtc.HamletWorldRtcMgr.LJIIIZ()
            java.lang.String r0 = "is_rtc_inner"
            r3.put(r0, r1)
            com.bytedance.scx.core.ISCXGameProxy r0 = X.C12R8.LIZIZ()
            if (r0 == 0) goto L6e
            org.json.JSONObject r2 = r0.LJ()
            if (r2 == 0) goto L6f
            java.lang.String r0 = "core"
            java.lang.String r1 = r2.optString(r0)
        L54:
            java.lang.String r0 = "xplay_core"
            r3.put(r0, r1)
            if (r2 == 0) goto L65
            java.lang.String r0 = "supplierSdkType"
            int r0 = r2.optInt(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L65:
            java.lang.String r0 = "xplay_supplier_sdk_type"
            r3.put(r0, r4)
            r6.callBackResult(r3)
            return
        L6e:
            r2 = r4
        L6f:
            r1 = r4
            goto L54
        L71:
            r1 = r4
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hamlet.impl.world.FeCallModule.queryNativeState(com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext):void");
    }

    @VBridgeMethod(callName = "tryRestoreMenuIfNeed")
    public final void tryRestoreMenuIfNeed(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C12TL.LIZJ()) {
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryRestoreMenuIfNeed > [need_restore]:");
            sb.append(WorldActivityManager.LJIIIIZZ());
            sb.append(",state_data:");
            sb.append(WorldActivityManager.LJI);
            sb.append(",RECOVERY_OPEN:true");
            LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        }
        context.callBackResult(MapsKt__MapsKt.mapOf(TuplesKt.to("need_restore", Boolean.valueOf(WorldActivityManager.LJIIIIZZ())), TuplesKt.to("state_data", WorldActivityManager.LJI)));
        WorldActivityManager.LJII = false;
        WorldActivityManager.LJI = null;
    }

    @VBridgeMethod(callName = "xplayCurrentResolution")
    public final void xplayCurrentResolution(@VBridgeParam VBridgeContext context) throws JSONException {
        C12DM c12dm;
        XplayViewInterface xplayViewInterface;
        IResolutionInfo currentResolutionInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
        if ((iSCXGameProxyLIZIZ instanceof C12DM) && (c12dm = (C12DM) iSCXGameProxyLIZIZ) != null && (xplayViewInterface = c12dm.LJFF) != null && (currentResolutionInfo = xplayViewInterface.getCurrentResolutionInfo()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", currentResolutionInfo.getId());
            jSONObject.put("name", currentResolutionInfo.getName());
            jSONObject.put("bit_rate", currentResolutionInfo.getBitRate());
            jSONObject.put("frame_rate", currentResolutionInfo.getFrameRate());
            jSONObject.put("is_default_choice", currentResolutionInfo.isDefaultChoice());
            jSONObject.put("is_enable", currentResolutionInfo.isEnable());
            jSONObject.put("peak_bit_rate", currentResolutionInfo.getPeakBitRate());
            jSONObject.put("resolution", currentResolutionInfo.getResolution());
            context.callBackResult(jSONObject);
        }
    }

    @VBridgeMethod(callName = "getKeyboardRightSpace")
    public final void getKeyboardRightSpace(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WorldActivity worldActivity = C12R8.LIZJ;
        int i = 0;
        if (worldActivity == null) {
            LogUtil.LIZIZ("FeCallModule", "getKeyboardRightSpace, activity is null");
            context.callBackResult(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", 0)));
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        try {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(worldActivity.getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            WindowInsets rootWindowInsets = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootWindowInsets();
            if (rootWindowInsets != null) {
                if (i2 >= 30) {
                    Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.ime());
                    Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
                    Insets insets2 = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars());
                    Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
                    i = insets2.right - insets.right;
                    Lazy lazy = LogUtil.LIZ;
                    LogUtil.LIZ("getKeyboardRightSpace", "imeInsets:" + insets + ", navInsets:" + insets2 + ", result:" + i);
                } else {
                    int stableInsetRight = rootWindowInsets.getStableInsetRight();
                    int systemWindowInsetRight = rootWindowInsets.getSystemWindowInsetRight();
                    i = systemWindowInsetRight - stableInsetRight;
                    Lazy lazy2 = LogUtil.LIZ;
                    LogUtil.LIZ("getKeyboardRightSpace", "stableInsetRight:" + stableInsetRight + ", systemWindowInsetRight:" + systemWindowInsetRight + ", result:" + i);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldActivity", "getKeyboardRightSpace", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy3 = LogUtil.LIZ;
            LogUtil.LIZIZ("getKeyboardRightSpace", "error:" + th.getMessage());
        }
        context.callBackResult(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", Integer.valueOf(i))));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        if (r4.equals("ADJUST_UNSPECIFIED") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if (r4.equals("STATE_UNSPECIFIED") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0096, code lost:
    
        r1 = 0;
     */
    @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod(callName = "setSoftInputMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSoftInputMode(@com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam("mode") java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setSoftInputMode: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "FeCallModule"
            com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ(r1, r0)
            int r0 = r4.hashCode()
            switch(r0) {
                case -2123285584: goto L3c;
                case -1993773428: goto L46;
                case -1832243251: goto L50;
                case -1701908860: goto L5b;
                case -664352153: goto L65;
                case 441848676: goto L6e;
                case 652218680: goto L79;
                case 1435050893: goto L83;
                case 1544497225: goto L8d;
                case 1844528893: goto L98;
                default: goto L23;
            }
        L23:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setSoftInputMode, mode:"
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = " is not supported"
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZIZ(r1, r0)
            return
        L3c:
            java.lang.String r0 = "STATE_ALWAYS_VISIBLE"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            r1 = 5
            goto La2
        L46:
            java.lang.String r0 = "STATE_ALWAYS_HIDDEN"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            r1 = 3
            goto La2
        L50:
            java.lang.String r0 = "ADJUST_PAN"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            r1 = 32
            goto La2
        L5b:
            java.lang.String r0 = "STATE_VISIBLE"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            r1 = 4
            goto La2
        L65:
            java.lang.String r0 = "ADJUST_UNSPECIFIED"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L96
            goto L23
        L6e:
            java.lang.String r0 = "ADJUST_RESIZE"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            r1 = 16
            goto La2
        L79:
            java.lang.String r0 = "STATE_HIDDEN"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            r1 = 2
            goto La2
        L83:
            java.lang.String r0 = "STATE_UNCHANGED"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            r1 = 1
            goto La2
        L8d:
            java.lang.String r0 = "STATE_UNSPECIFIED"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L96
            goto L23
        L96:
            r1 = 0
            goto La2
        L98:
            java.lang.String r0 = "ADJUST_NOTHING"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L23
            r1 = 48
        La2:
            X.0WUK r0 = new X.0WUK
            r0.<init>()
            com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool.LIZJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hamlet.impl.world.FeCallModule.setSoftInputMode(java.lang.String):void");
    }

    @VBridgeMethod(callName = "closeWorld")
    public final void closeWorld(@VBridgeParam("finish") final boolean z, @VBridgeParam(optional = true, value = MiPushCommandMessage.KEY_REASON) final String str) {
        HamletPool.LIZJ(new Runnable() { // from class: X.0vi7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C12R8.LIZ(z, str);
            }
        });
    }

    @VBridgeMethod(callName = "attachDataToNpth")
    public final void attachDataToNpth(@VBridgeParam VBridgeContext context, @VBridgeParam("data") JSONObject jSONObject) {
        ISCXGameProxy iSCXGameProxyLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (jSONObject != null && (iSCXGameProxyLIZIZ = C12R8.LIZIZ()) != null) {
            iSCXGameProxyLIZIZ.LIZ(jSONObject);
        }
        context.callBackResult(MapsKt__MapsKt.emptyMap());
    }

    @VBridgeMethod(callName = "monitorApiError")
    public final void monitorApiError(@VBridgeParam("url") String str, @VBridgeParam(optional = true, value = "message") String str2) throws JSONException {
        if (str != null) {
            WorldTechMonitor.reportNetApi(-1, "rsp", 0L, C435710Gw2.LIZ(str), str2, null);
        }
    }

    @VBridgeMethod(callName = "setSCApkInfo")
    public final void setSCApkInfo(@VBridgeParam VBridgeContext context, @VBridgeParam("info") String info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        C12QW.LJ().storeString("sc_apk_info", info);
    }

    @VBridgeMethod(callName = "fileExist")
    public final void fileExist(@VBridgeParam VBridgeContext context, @VBridgeParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String path) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        JSONObject jSONObject = new JSONObject();
        if (file.exists()) {
            i = 0;
        } else {
            i = -1;
        }
        jSONObject.put("result", i);
        context.callBackResult(jSONObject);
    }

    @VBridgeMethod(callName = "getIncubateState")
    public final void getIncubateState(@VBridgeParam VBridgeContext context, @VBridgeParam("conversationId") String conversationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getIncubateState conversationId= ");
        sb.append(conversationId);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        PetIncubateDataSource.LIZ(C1723450uqC.LIZ().LJIILJJIL(Long.parseLong(conversationId)), new ALambdaS923S0100000_39(context, 475));
    }

    @VBridgeMethod(callName = "setGameMute")
    public final void setGameMute(@VBridgeParam VBridgeContext context, @VBridgeParam("mute") final boolean z) {
        WorldActivity worldActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setGameMute: ");
        sb.append(z);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        if (!z && (worldActivity = C12R8.LIZJ) != null && !worldActivity.k) {
            LogUtil.LIZ("FeCallModule", "setGameMute: Activity not visible, ignore");
        } else {
            HamletPool.LIZJ(new Runnable() { // from class: X.12Rr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
                    if (iSCXGameProxyLIZIZ != null) {
                        iSCXGameProxyLIZIZ.LJIJJLI(!z);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod(callName = "showToast")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showToast(@com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam("message") java.lang.String r5, @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam("location") java.lang.Integer r6) {
        /*
            r4 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity r3 = X.C12R8.LIZJ
            if (r3 == 0) goto L1d
            r2 = 0
            if (r6 == 0) goto L2b
            int r1 = r6.intValue()
            r0 = 1
            if (r1 != r0) goto L1e
            com.bytedance.dux.toast.DuxToastTopLocation r1 = new com.bytedance.dux.toast.DuxToastTopLocation
            r0 = 3
            r1.<init>(r2, r0, r2)
        L19:
            r0 = 2
            com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity.n4(r3, r5, r2, r1, r0)
        L1d:
            return
        L1e:
            int r1 = r6.intValue()
            r0 = -1
            if (r1 != r0) goto L2b
            X.12dA r1 = new X.12dA
            r1.<init>()
            goto L19
        L2b:
            com.bytedance.dux.toast.DuxToastCenterLocation r1 = new com.bytedance.dux.toast.DuxToastCenterLocation
            r1.<init>(r2, r2)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hamlet.impl.world.FeCallModule.showToast(java.lang.String, java.lang.Integer):void");
    }

    @VBridgeMethod(callName = "installHamletPlugin")
    public final void installHamletPlugin(@VBridgeParam VBridgeContext context, @VBridgeParam(optional = true, value = "is_silent") boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("FeCallModule", "installHamletPlugin");
        final ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(context, 476);
        if (HamletWorldRtcMgr.LJIIJ()) {
            aLambdaS923S0100000_39.invoke(Boolean.TRUE);
            return;
        }
        LogUtil.LIZ("HamletWorldRtcImpl", "start installPlugin");
        C405550FoU.LJ("hamlet_plugin_install", null);
        WorldTechMonitor.containerFlow(0L, "StartInstallHamletPlugin", null, null);
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZ = AppContextManager.INSTANCE.getApplicationContext();
        c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.plugin.hamlet.marsv1";
        c2219431Bn0.LIZJ = z;
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.12E2
            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str, boolean z2, int i) {
                C789140Uqj.LIZ(this, str, z2, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z2) {
                C789140Uqj.LIZIZ(this, str, z2);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z2) {
                aLambdaS923S0100000_39.invoke(Boolean.FALSE);
                C405550FoU.LIZIZ("hamlet_plugin_install");
                WorldTechMonitor.containerFlow(0L, "InstallHamletPlugin", "Failed", null);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str, boolean z2) {
                aLambdaS923S0100000_39.invoke(Boolean.TRUE);
                C405550FoU.LIZJ("hamlet_plugin_install", null);
                WorldTechMonitor.containerFlow(0L, "InstallHamletPlugin", "Success", null);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z2, int i) {
                aLambdaS923S0100000_39.invoke(Boolean.FALSE);
                C405550FoU.LIZIZ("hamlet_plugin_install");
                WorldTechMonitor.containerFlow(0L, "InstallHamletPlugin", "Failed", null);
            }
        };
        c2219431Bn0.LJIIIZ = new InterfaceC1301440jrX() { // from class: X.12Se
            @Override // X.InterfaceC1301440jrX
            public final void onDownloadProgressUpdate(int i) {
            }
        };
        C2219421Bmz c2219421Bmz = new C2219421Bmz(c2219431Bn0);
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin == null) {
            return;
        }
        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(c2219421Bmz);
    }

    @VBridgeMethod(callName = "observeConversation")
    public final void observeConversation(@VBridgeParam("conversationId") String conversationId, @VBridgeParam("action") int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observerConversation conversationId=");
        sb.append(conversationId);
        sb.append(" , action=");
        sb.append(i);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        PetIncubateDataSource$conversationListObserver$1 petIncubateDataSource$conversationListObserver$1 = PetIncubateDataSource.LIZLLL;
        if (i != 0) {
            if (i == 1) {
                PetIncubateDataSource.LIZ = conversationId;
                C1723450uqC.LIZ().LIZ(petIncubateDataSource$conversationListObserver$1);
                return;
            }
            return;
        }
        LogUtil.LIZ("PetIncubateDataSource", "reset");
        PetIncubateDataSource.LIZ = "";
        PetIncubateDataSource.LIZIZ = null;
        PetIncubateDataSource.LIZJ = null;
        C1723450uqC.LIZ().LJJI(petIncubateDataSource$conversationListObserver$1);
    }

    @VBridgeMethod(callName = "queryConversationInfo")
    public final void queryConversationInfo(@VBridgeParam("conversationShortId") String str, @VBridgeParam VBridgeContext context) {
        String uid;
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = null;
        if (str != null) {
            try {
                Long lValueOf = Long.valueOf(Long.parseLong(str));
                if (lValueOf != null && lValueOf.longValue() != 0) {
                    User userLIZJ = C1223300hpV.LIZJ();
                    if (userLIZJ != null && (uid = userLIZJ.getUid()) != null) {
                        Conversation conversationLJIILJJIL = C1723450uqC.LIZ().LJIILJJIL(lValueOf.longValue());
                        if (conversationLJIILJJIL == null) {
                            context.callBackResult(MapsKt__MapsKt.emptyMap());
                            return;
                        }
                        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("conversationId", conversationLJIILJJIL.getConversationId()));
                        List<Member> singleChatMembers = conversationLJIILJJIL.getSingleChatMembers();
                        if (singleChatMembers != null) {
                            Iterator<T> it = singleChatMembers.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (!Intrinsics.areEqual(String.valueOf(((Member) next).getUid()), uid)) {
                                    obj = next;
                                    break;
                                }
                            }
                            Member member = (Member) obj;
                            if (member != null) {
                                mapMutableMapOf.put("uid", Long.valueOf(member.getUid()));
                                mapMutableMapOf.put("secUid", member.getSecUid());
                            }
                        }
                        context.callBackResult(mapMutableMapOf);
                        return;
                    }
                    context.callBackResult(MapsKt__MapsKt.emptyMap());
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.FeCallModule", "queryConversationInfo", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("FeCallModule", "queryConversationInfo", th);
                context.callBackResult(MapsKt__MapsKt.emptyMap());
                return;
            }
        }
        context.callBackResult(MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0071  */
    @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod(callName = "setScreenOrientationMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setScreenOrientationMode(@com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext r12, @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam("orientation") java.lang.String r13) {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "orientation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setScreenOrientation "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r10 = "FeCallModule"
            com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ(r10, r0)
            java.lang.String r9 = "landscape"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r9)
            java.lang.String r2 = "message"
            java.lang.String r3 = "code"
            r1 = 2
            java.lang.String r8 = "landscape_sensor"
            java.lang.String r7 = "full_sensor"
            java.lang.String r6 = "portrait"
            r5 = 0
            r4 = 1
            if (r0 != 0) goto L6a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r6)
            if (r0 != 0) goto L6a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r8)
            if (r0 != 0) goto L6a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r7)
            if (r0 != 0) goto L6a
            java.lang.String r0 = "setScreenOrientation params error"
            com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZIZ(r10, r0)
            kotlin.Pair[] r1 = new kotlin.Pair[r1]
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            r1[r5] = r0
            java.lang.String r0 = "params error"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            r1[r4] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r1)
            r12.callBackResult(r0)
            return
        L6a:
            int r0 = r13.hashCode()
            switch(r0) {
                case -1006764182: goto L91;
                case 729267099: goto L9a;
                case 1282532798: goto L9e;
                case 1430647483: goto La7;
                default: goto L71;
            }
        L71:
            r0 = 1
        L72:
            X.C0WUJ.LIZ(r0, r13)
            kotlin.Pair[] r1 = new kotlin.Pair[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            r1[r5] = r0
            java.lang.String r0 = "success"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            r1[r4] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r1)
            r12.callBackResult(r0)
            return
        L91:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L71
            r0 = 10
            goto L72
        L9a:
            r13.equals(r6)
            goto L71
        L9e:
            boolean r0 = r13.equals(r8)
            if (r0 == 0) goto L71
            r0 = 11
            goto L72
        La7:
            boolean r0 = r13.equals(r9)
            if (r0 == 0) goto L71
            r0 = 0
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hamlet.impl.world.FeCallModule.setScreenOrientationMode(com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext, java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.12Qf] */
    @VBridgeMethod(callName = "clearApkCache")
    public final void clearApkCache(@VBridgeParam final VBridgeContext context, @VBridgeParam(optional = true, value = "apk_version") String str, @VBridgeParam(optional = true, value = "apk_md5") String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r1 = new InterfaceC19796612Qv() { // from class: X.12Qf
            @Override // X.InterfaceC19796612Qv
            public final void LIZ(List<String> dirs) throws JSONException {
                Intrinsics.checkNotNullParameter(dirs, "dirs");
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dirs", dirs);
                vBridgeContext.callBackResult(jSONObject);
            }
        };
        HamletCacheManager.LJI();
        HamletPool.LIZ(new RunnableC19794812Qd(str, r1));
    }

    @VBridgeMethod(callName = "logPrint")
    public final void logPrint(@VBridgeParam("level") int i, @VBridgeParam("tag") String tag, @VBridgeParam("msg") String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(": ");
        sb.append(str);
        LogUtil.LJ(i, "[hamlet_fe]", StringBuilderCache.release(sb));
    }

    @VBridgeMethod(callName = "FeCallToUnity")
    public final void feCallToUnity(@VBridgeParam("funcName") String funcName, @VBridgeParam(optional = true, value = "param") JSONObject jSONObject, @VBridgeParam final VBridgeContext context) {
        Map mapLJI;
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = VBridgeManager.TUNNEL_UNITY;
        VBridgeCallback vBridgeCallback = null;
        if (jSONObject == null) {
            mapLJI = null;
        } else {
            mapLJI = C19800512Si.LJI(jSONObject);
        }
        if (context.needCallback()) {
            vBridgeCallback = new VBridgeCallback() { // from class: X.12Rs
                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                public final void onTimeout() {
                }

                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                public final void onSuccess(JSONObject jSONObject2) {
                    context.callBackResult(jSONObject2);
                }

                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                public final void onFailed(int i, String str2) {
                    context.callBackFailed(i, str2);
                }
            };
        }
        VBridgeManager.call(str, funcName, mapLJI, vBridgeCallback);
    }

    @VBridgeMethod(callName = "shareImage")
    public final void shareImage(@VBridgeParam("imagePath") final String imagePath, @VBridgeParam(optional = true, value = "anchorSceneName") final String anchorSceneName, @VBridgeParam(optional = true, value = "orientation") String orientation) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(anchorSceneName, "anchorSceneName");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareImage: ");
        sb.append(imagePath);
        sb.append(", ");
        sb.append(anchorSceneName);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        final WorldActivity worldActivity = C12R8.LIZJ;
        if (worldActivity != null) {
            HamletPool.LIZJ(new Runnable() { // from class: X.12TF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (StringExtKt.isNotNullOrEmpty(anchorSceneName)) {
                        C12TI.LIZIZ(worldActivity, imagePath, anchorSceneName, true, null);
                        return;
                    }
                    if (C12TL.LIZJ()) {
                        C12TL.LJ(worldActivity, "【仅内测显示】获取锚点信息空，图片分享不带锚点", new DuxToastCenterLocation(0, 0));
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("mp_share_image_path", imagePath);
                    C12TI.LIZ(worldActivity, bundle, true);
                }
            });
        }
    }

    @VBridgeMethod(callName = "monitorEnterRoomFlow")
    public final void monitorEnterRoomFlow(@VBridgeParam(Scene.SCENE_SERVICE) String scene, @VBridgeParam(optional = true, value = "status") Integer num, @VBridgeParam(optional = true, value = "message") String str) {
        WorldActivity worldActivity;
        WorldActivity worldActivity2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        WorldTechMonitor.enterRoomFlow(num, scene, str);
        if (Intrinsics.areEqual("game_status_dy", scene)) {
            WorldActivity worldActivity3 = WorldActivityManager.LJIIJJI;
            if (worldActivity3 != null && !worldActivity3.isFinishing()) {
                if (num != null) {
                    if (num.intValue() == 4 && (worldActivity2 = WorldActivityManager.LJIIJJI) != null) {
                        worldActivity2.X3();
                    }
                    if (num.intValue() == 3 && C12QM.LIZ().LIZ() && (worldActivity = WorldActivityManager.LJIIJJI) != null) {
                        worldActivity.X3();
                        return;
                    }
                    return;
                }
                return;
            }
            LogUtil.LIZIZ("WorldActivity", "onGameStatus, activity is null or finishing");
        }
    }

    @VBridgeMethod(callName = "shareWorld")
    public final void shareWorld(@VBridgeParam("image") final String image, @VBridgeParam("imExtra") final String imExtra, @VBridgeParam(optional = true, value = "orientation") String orientation) {
        Resources resources;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(imExtra, "imExtra");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareWorld: ");
        sb.append(image);
        sb.append("; imExtra: ");
        sb.append(imExtra);
        sb.append("; orientation:");
        sb.append(orientation);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        final boolean zAreEqual = true;
        if (orientation.length() == 0) {
            WorldActivity worldActivity = C12R8.LIZJ;
            if (worldActivity == null || (resources = worldActivity.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) {
                zAreEqual = false;
            }
        } else {
            zAreEqual = Intrinsics.areEqual(orientation, "landscape");
        }
        final WorldActivity worldActivity2 = C12R8.LIZJ;
        if (worldActivity2 != null) {
            HamletPool.LIZJ(new Runnable() { // from class: X.0ePV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1091840ePT.LIZ(worldActivity2, image, imExtra, zAreEqual);
                }
            });
        }
    }

    @VBridgeMethod(callName = "monitorContainerFlow")
    public final void monitorContainerFlow(@VBridgeParam("action") String scene, @VBridgeParam(optional = true, value = "message") String str, @VBridgeParam(optional = true, value = MiPushMessage.KEY_EXTRA) String str2, @VBridgeParam(optional = true, value = "duration") long j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        WorldTechMonitor.containerFlow(j, scene, str, str2);
    }

    @VBridgeMethod(callName = "isScApkCacheExist")
    public final void isScApkCacheExist(@VBridgeParam VBridgeContext context, @VBridgeParam(optional = true, value = "apk_version") String str, @VBridgeParam(optional = true, value = "apk_md5") String str2, @VBridgeParam(optional = true, value = "apk_url") String str3) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        File fileLIZ = C12QZ.LIZ(str, str2);
        if (fileLIZ != null && fileLIZ.exists()) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("has_cache", z);
        context.callBackResult(jSONObject);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.12Q0] */
    @VBridgeMethod(callName = "apkPreDownload")
    public final void apkPreDownload(@VBridgeParam VBridgeContext context, @VBridgeParam(optional = true, value = "apk_version") final String str, @VBridgeParam(optional = true, value = "apk_md5") final String str2, @VBridgeParam(optional = true, value = "apk_url") final String apkUrl) throws JSONException {
        String absolutePath;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
        File fileLIZ = C12QZ.LIZ(str, str2);
        if (fileLIZ == null) {
            context.callBackFailed(-1, "apkFile is null");
            return;
        }
        Pair[] pairArr = new Pair[4];
        if (fileLIZ.exists()) {
            absolutePath = fileLIZ.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        pairArr[0] = TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, absolutePath);
        pairArr[1] = TuplesKt.to("res_md5", str2);
        pairArr[2] = TuplesKt.to("res_url", apkUrl);
        pairArr[3] = TuplesKt.to("res_type", "apk");
        context.callBackResult(MapsKt__MapsKt.mapOf(pairArr));
        if (!fileLIZ.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("md5:");
            sb.append(str2);
            WorldTechMonitor.monitorResCacheHit("apkPreDownload", apkUrl, StringBuilderCache.release(sb), false);
            final ?? r4 = new IDownloadListener() { // from class: X.12Q0
                public final /* synthetic */ String a = "apk";

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstStart(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstSuccess(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPause(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPrepare(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onStart(DownloadInfo downloadInfo) {
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[PHI: r1
                  0x0028: PHI (r1v4 float) = (r1v3 float), (r1v6 float) binds: [B:8:0x0020, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onProgress(com.ss.android.socialbase.downloader.model.DownloadInfo r8) {
                    /*
                        r7 = this;
                        if (r8 != 0) goto L3
                        return
                    L3:
                        long r3 = r8.getTotalBytes()
                        r1 = 0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 > 0) goto Le
                        return
                    Le:
                        r0 = 100
                        float r3 = (float) r0
                        long r1 = r8.getCurBytes()
                        float r0 = (float) r1
                        float r3 = r3 * r0
                        long r1 = r8.getTotalBytes()
                        float r0 = (float) r1
                        float r3 = r3 / r0
                        r1 = 0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L28
                        r1 = 1120403456(0x42c80000, float:100.0)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L29
                    L28:
                        r3 = r1
                    L29:
                        java.lang.String r0 = r7.a
                        java.lang.String r1 = r2
                        java.lang.String r2 = r3
                        r4 = 0
                        r5 = 0
                        r6 = r5
                        X.C12Q9.LIZ(r0, r1, r2, r3, r4, r5, r6)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C12Q0.onProgress(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    final String targetFilePath;
                    if (downloadInfo != null) {
                        targetFilePath = downloadInfo.getTargetFilePath();
                    } else {
                        targetFilePath = null;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        Lazy lazy = HamletPool.LIZ;
                        final String str3 = str2;
                        final String str4 = str;
                        final String str5 = this.a;
                        final String str6 = apkUrl;
                        HamletPool.LIZ(new Runnable() { // from class: X.12Pz
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C405550FoU.LJ("apkMd5", null);
                                String strLIZIZ = C0HG0.LIZIZ(targetFilePath);
                                C405550FoU.LIZJ("apkMd5", null);
                                if (Intrinsics.areEqual(strLIZIZ, str3)) {
                                    LogUtil.LIZ("PreDownloadWrapper", "preDownloadApk success, apkMd5 matches");
                                    C12QZ.LJI(str4, str3);
                                    C12Q9.LIZ(str5, str3, str6, 100.0f, targetFilePath, 1, 0);
                                    return;
                                }
                                Lazy lazy2 = LogUtil.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("preDownloadApk, apk md5 not match, url:");
                                sb2.append(str6);
                                sb2.append(",md5:");
                                sb2.append(strLIZIZ);
                                sb2.append(",expect md5:");
                                sb2.append(str3);
                                LogUtil.LIZIZ("PreDownloadWrapper", StringBuilderCache.release(sb2));
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("url:");
                                sb3.append(str6);
                                sb3.append(",md5:");
                                sb3.append(strLIZIZ);
                                sb3.append(",expect md5:");
                                sb3.append(str3);
                                WorldTechMonitor.monitorException("apk_md5_not_match", StringBuilderCache.release(sb3));
                                C12Q9.LIZ(str5, str3, str6, 100.0f, targetFilePath, -1, 0);
                                C12QZ.LJ(str4);
                            }
                        });
                        return;
                    }
                    LogUtil.LIZ("PreDownloadWrapper", "preDownloadApk success, apkMd5 empty");
                    C12Q9.LIZ(this.a, str2, apkUrl, 100.0f, targetFilePath, 1, 0);
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    int errorCode;
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preDownloadApk failed, url:");
                    sb2.append(apkUrl);
                    LogUtil.LIZJ("PreDownloadWrapper", StringBuilderCache.release(sb2), baseException);
                    WorldTechMonitor.monitorException("preDownloadApk_fail", baseException);
                    String str3 = this.a;
                    String str4 = str2;
                    String str5 = apkUrl;
                    if (baseException != null) {
                        errorCode = baseException.getErrorCode();
                    } else {
                        errorCode = 0;
                    }
                    C12Q9.LIZ(str3, str4, str5, 0.0f, null, -1, errorCode);
                }
            };
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preDownloadApk, apkVersion:");
            sb2.append(str);
            sb2.append(", apkMd5:");
            sb2.append(str2);
            sb2.append(", apkUrl:");
            sb2.append(apkUrl);
            LogUtil.LIZ("SCEngineLoader", StringBuilderCache.release(sb2));
            File fileLIZ2 = C12QZ.LIZ(str, str2);
            if (fileLIZ2 == null) {
                LogUtil.LIZIZ("SCEngineLoader", "preDownloadApk, getApkFile null");
                return;
            }
            if (fileLIZ2.exists()) {
                C12RJ.LIZ("preDownloadApk, apk file already exists.", "SCEngineLoader", true, false);
                return;
            }
            if (TextUtils.isEmpty(apkUrl)) {
                LogUtil.LIZIZ("SCEngineLoader", "preDownloadApk, apkUrl empty");
                return;
            }
            Pair[] pairArr2 = new Pair[3];
            String str3 = "";
            pairArr2[0] = TuplesKt.to("apk_url", apkUrl);
            if (str2 == null) {
                str2 = "";
            }
            pairArr2[1] = TuplesKt.to("apk_md5", str2);
            if (str != null) {
                str3 = str;
            }
            pairArr2[2] = TuplesKt.to("apk_version", str3);
            C405550FoU.LJ("prepareSCApk_pre", MapsKt__MapsKt.mutableMapOf(pairArr2));
            C12QZ.LJFF(str);
            C12RJ.LIZ("preDownloadApk, start download apk file.", "SCEngineLoader", true, false);
            int i = C19793912Pu.LIZ;
            Intrinsics.checkNotNull(apkUrl);
            C19793912Pu.LIZ(apkUrl);
            DownloadTask downloadTaskWith = BaseDownloader.with(C1223300hpV.LIZ());
            downloadTaskWith.url(apkUrl);
            downloadTaskWith.savePath(fileLIZ2.getParent());
            downloadTaskWith.name(fileLIZ2.getName());
            downloadTaskWith.retryCount(3);
            downloadTaskWith.monitorScene("hamlet_pre_download_apk");
            downloadTaskWith.setCacheLifeTimeMax(31536000L);
            downloadTaskWith.mainThreadListener(new IDownloadListener() { // from class: X.12Pp
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstStart(DownloadInfo downloadInfo) {
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onFirstStart(downloadInfo);
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstSuccess(DownloadInfo downloadInfo) {
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onFirstSuccess(downloadInfo);
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onCanceled(downloadInfo);
                    }
                    C19793912Pu.LIZIZ();
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPause(DownloadInfo downloadInfo) {
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onPause(downloadInfo);
                    }
                    C19793912Pu.LIZIZ();
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPrepare(DownloadInfo downloadInfo) {
                    C405550FoU.LIZ("prepareSCApk_pre", "download_prepare", null);
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onPrepare(downloadInfo);
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onStart(DownloadInfo downloadInfo) {
                    Integer numValueOf;
                    long startOffset;
                    int i2 = C19793912Pu.LIZ;
                    if (downloadInfo != null) {
                        numValueOf = Integer.valueOf(downloadInfo.getId());
                    } else {
                        numValueOf = null;
                    }
                    C19793912Pu.LJIILL = numValueOf;
                    Pair[] pairArr3 = new Pair[1];
                    if (downloadInfo != null) {
                        startOffset = downloadInfo.getStartOffset();
                    } else {
                        startOffset = 0;
                    }
                    pairArr3[0] = TuplesKt.to("start_offset", Long.valueOf(startOffset));
                    C405550FoU.LIZ("prepareSCApk_pre", "download_start", MapsKt__MapsKt.mutableMapOf(pairArr3));
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onStart(downloadInfo);
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    if (downloadInfo != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("preDownloadApk, download progress:%");
                        sb3.append(downloadInfo.getDownloadProcess());
                        C12RJ.LIZ(StringBuilderCache.release(sb3), "SCEngineLoader", true, false);
                        int i2 = C19793912Pu.LIZ;
                        long curBytes = downloadInfo.getCurBytes();
                        if (C19793912Pu.LJIIJJI == 0) {
                            C19793912Pu.LJIIJJI = curBytes;
                            C19793912Pu.LJIIL = System.currentTimeMillis();
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long j = ((curBytes - C19793912Pu.LJIIJJI) * 1000) / (jCurrentTimeMillis - C19793912Pu.LJIIL);
                            C19793912Pu.LJIIJJI = curBytes;
                            C19793912Pu.LJIIL = jCurrentTimeMillis;
                            Lazy lazy2 = LogUtil.LIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[apk]curSpeed:");
                            sb4.append(j / 1024);
                            sb4.append("KB/s");
                            LogUtil.LIZ("PreDownloadManager", StringBuilderCache.release(sb4));
                            float f = j / 1048576;
                            C19793912Pu.LJIJ = f;
                            C0WUW c0wuw = C19793912Pu.LJIJI;
                            if (c0wuw != null) {
                                c0wuw.LIZ(C19793912Pu.LJIIZILJ + f);
                            }
                        }
                    }
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onProgress(downloadInfo);
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
                    String targetFilePath;
                    String targetFilePath2;
                    float f;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("preDownloadApk, download success:");
                    if (downloadInfo != null) {
                        targetFilePath = downloadInfo.getTargetFilePath();
                    } else {
                        targetFilePath = null;
                    }
                    sb3.append(targetFilePath);
                    C12RJ.LIZ(StringBuilderCache.release(sb3), "SCEngineLoader", true, false);
                    if (downloadInfo != null && (targetFilePath2 = downloadInfo.getTargetFilePath()) != null) {
                        File file = new File(targetFilePath2);
                        HashMap map = new HashMap();
                        if (file.exists()) {
                            map.put("apk_size", Long.valueOf(file.length()));
                            map.put("scene_state", new C405570FoW("download"));
                        }
                        C405550FoU.LIZJ("prepareSCApk_pre", map);
                        IDownloadListener iDownloadListener = r4;
                        if (iDownloadListener != null) {
                            iDownloadListener.onSuccessed(downloadInfo);
                        }
                        C19793912Pu.LIZIZ();
                        String str4 = apkUrl;
                        float totalBytes = downloadInfo.getTotalBytes() / Config.DEFAULT_MAX_FILE_LENGTH;
                        float downloadTime = downloadInfo.getDownloadTime() / 1000.0f;
                        if (totalBytes > 0.0f && downloadTime > 0.0f) {
                            f = totalBytes / downloadTime;
                        } else {
                            f = 0.0f;
                        }
                        long downloadTime2 = downloadInfo.getDownloadTime();
                        long realDownloadTime = downloadInfo.getRealDownloadTime();
                        long totalBytes2 = downloadInfo.getTotalBytes();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("file_size", downloadInfo.getTotalBytes());
                        jSONObject.put("download_time", downloadInfo.getDownloadTime());
                        jSONObject.put("realDownloadTime", downloadInfo.getRealDownloadTime());
                        jSONObject.put("rawRealDownloadTime", downloadInfo.getRawRealDownloadTime());
                        WorldTechMonitor.monitorResCache("preDownloadApk", 1, null, str4, f, downloadTime2, realDownloadTime, totalBytes2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onRetry(downloadInfo, baseException);
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onRetryDelay(downloadInfo, baseException);
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
                    String string;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("preDownloadApk, download onFailed:");
                    sb3.append(baseException);
                    C12RJ.LIZ(StringBuilderCache.release(sb3), "SCEngineLoader", true, false);
                    WorldTechMonitor.monitorException("pre_download_apk_failed", baseException);
                    IDownloadListener iDownloadListener = r4;
                    if (iDownloadListener != null) {
                        iDownloadListener.onFailed(downloadInfo, baseException);
                    }
                    C19793912Pu.LIZIZ();
                    String string2 = null;
                    if (baseException != null) {
                        string = baseException.toString();
                    } else {
                        string = null;
                    }
                    String str4 = apkUrl;
                    if (baseException != null) {
                        string2 = Integer.valueOf(baseException.getErrorCode()).toString();
                    }
                    WorldTechMonitor.monitorResCache("preDownloadApk", 0, string, str4, 0.0f, 0L, 0L, 0L, string2);
                }
            });
            int iDownload = downloadTaskWith.download();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preDownloadApk, start download apk file, downloadId:");
            sb3.append(iDownload);
            LogUtil.LIZ("SCEngineLoader", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("md5:");
        sb4.append(str2);
        WorldTechMonitor.monitorResCacheHit("apkPreDownload", apkUrl, StringBuilderCache.release(sb4), true);
    }

    @VBridgeMethod(callName = "monitorApiResponse")
    public final void monitorApiResponse(@VBridgeParam(optional = true, value = "url") String str, @VBridgeParam(optional = true, value = "logId") String str2, @VBridgeParam(optional = true, value = "code") Integer num, @VBridgeParam(optional = true, value = MiPushMessage.KEY_EXTRA) String str3, @VBridgeParam("duration") long j) throws JSONException {
        int iIntValue;
        if (str != null) {
            String strLIZ = C435710Gw2.LIZ(str);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logId=");
            sb.append(str2);
            WorldTechMonitor.reportNetApi(iIntValue, "rsp", j, strLIZ, StringBuilderCache.release(sb), str3);
        }
    }

    @VBridgeMethod(callName = "launchEngine")
    public final void launchEngine(@VBridgeParam(optional = true, value = "engineType") final String str, @VBridgeParam(optional = true, value = "metaDataStr") String str2, @VBridgeParam(optional = true, value = "notificationStr") String str3, @VBridgeParam(optional = true, value = "skipCheckPermission") final Boolean bool, @VBridgeParam(optional = true, value = "xplayExtraInfoStr") String str4) {
        boolean z;
        final WorldMetaData worldMetaData;
        final NotificationInfo notificationInfo;
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchEngine, engineType:");
        sb.append(str);
        sb.append(", metaDataStr:");
        sb.append(str2);
        sb.append(", notificationStr:");
        sb.append(str3);
        sb.append(", skipCheckPermission:");
        sb.append(bool);
        sb.append(", xplayExtraInfoStr:");
        sb.append(str4);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        final XplayExtraInfo xplayExtraInfo = null;
        if (z) {
            worldMetaData = null;
        } else {
            worldMetaData = (WorldMetaData) C19800512Si.LIZJ(WorldMetaData.class, str2);
        }
        if (str3 != null && str3.length() != 0) {
            notificationInfo = (NotificationInfo) C19800512Si.LIZJ(NotificationInfo.class, str3);
        } else {
            notificationInfo = null;
        }
        if (str4 != null && str4.length() != 0) {
            xplayExtraInfo = (XplayExtraInfo) C19800512Si.LIZJ(XplayExtraInfo.class, str4);
        }
        HamletPool.LIZJ(new Runnable() { // from class: X.12Rf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str5 = str;
                WorldMetaData worldMetaData2 = worldMetaData;
                NotificationInfo notificationInfo2 = notificationInfo;
                Boolean bool2 = bool;
                XplayExtraInfo xplayExtraInfo2 = xplayExtraInfo;
                if (WorldActivityManager.LIZIZ() == null) {
                    WorldActivityManager.LIZLLL(str5, worldMetaData2, notificationInfo2, bool2, xplayExtraInfo2);
                } else {
                    WorldActivityManager.LJI(str5, worldMetaData2, notificationInfo2, bool2, xplayExtraInfo2);
                }
            }
        });
    }

    @VBridgeMethod(callName = "restartGame")
    public final void restartGame(@VBridgeParam(optional = true, value = "engineType") final String str, @VBridgeParam(optional = true, value = "metaDataStr") String str2, @VBridgeParam(optional = true, value = "notificationStr") String str3, @VBridgeParam(optional = true, value = "skipCheckPermission") final Boolean bool, @VBridgeParam(optional = true, value = "xplayExtraInfoStr") String str4) {
        boolean z;
        final WorldMetaData worldMetaData;
        final NotificationInfo notificationInfo;
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restartGame, engineType:");
        sb.append(str);
        sb.append(", metaDataStr:");
        sb.append(str2);
        sb.append(", notificationStr:");
        sb.append(str3);
        sb.append(", skipCheckPermission:");
        sb.append(bool);
        sb.append(", xplayExtraInfoStr:");
        sb.append(str4);
        LogUtil.LIZ("FeCallModule", StringBuilderCache.release(sb));
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        final XplayExtraInfo xplayExtraInfo = null;
        if (z) {
            worldMetaData = null;
        } else {
            worldMetaData = (WorldMetaData) C19800512Si.LIZJ(WorldMetaData.class, str2);
        }
        if (str3 != null && str3.length() != 0) {
            notificationInfo = (NotificationInfo) C19800512Si.LIZJ(NotificationInfo.class, str3);
        } else {
            notificationInfo = null;
        }
        if (str4 != null && str4.length() != 0) {
            xplayExtraInfo = (XplayExtraInfo) C19800512Si.LIZJ(XplayExtraInfo.class, str4);
        }
        HamletPool.LIZJ(new Runnable() { // from class: X.12Rq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WorldActivityManager.LJI(str, worldMetaData, notificationInfo, bool, xplayExtraInfo);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0029  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.12Q7] */
    @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod(callName = "resPreDownload")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resPreDownload(@com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext r16, @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam("res_url") final java.lang.String r17, @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam(optional = true, value = "res_md5") final java.lang.String r18, @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam("extension") final java.lang.String r19, @com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam(optional = true, value = "resType") java.lang.String r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hamlet.impl.world.FeCallModule.resPreDownload(com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @VBridgeMethod(callName = "showConfirmDialog")
    public final void showConfirmDialog(@VBridgeParam(MiPushMessage.KEY_TITLE) final String title, @VBridgeParam("msg") final String msg, @VBridgeParam(optional = true, value = "leftBtnText") final String str, @VBridgeParam(optional = true, value = "rightBtnText") final String str2, @VBridgeParam("cancelable") final Boolean bool, @VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: com.ss.android.ugc.aweme.hamlet.impl.world.FeCallModule.showConfirmDialog.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zBooleanValue;
                WorldActivity worldActivity = C12R8.LIZJ;
                if (worldActivity != null) {
                    String str3 = title;
                    String str4 = msg;
                    String str5 = str;
                    if (str5 == null) {
                        str5 = "取消";
                    }
                    ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(context, 340);
                    String str6 = str2;
                    if (str6 == null) {
                        str6 = "确认";
                    }
                    ALambdaS868S0100000_37 aLambdaS868S0100000_372 = new ALambdaS868S0100000_37(context, 341);
                    Boolean bool2 = bool;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    worldActivity.d4(str3, str4, str5, aLambdaS868S0100000_37, str6, aLambdaS868S0100000_372, zBooleanValue);
                }
            }
        });
    }
}
