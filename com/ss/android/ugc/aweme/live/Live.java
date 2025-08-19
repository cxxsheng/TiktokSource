package com.ss.android.ugc.aweme.live;

import X.C01DP;
import X.C0ZUQ;
import X.C10W6;
import X.C1252150ia2;
import X.C1271630j5S;
import X.C1295120jhL;
import X.C1295130jhM;
import X.C1486150ofS;
import X.C14OE;
import X.C14OF;
import X.C14OG;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C19826212av;
import X.C1EQF;
import X.C1EWD;
import X.C1G13;
import X.C1G91;
import X.C1G92;
import X.C1G94;
import X.C1G95;
import X.C1G96;
import X.C1G97;
import X.C20297414Nl;
import X.C20459014un;
import X.C20721115vy;
import X.C20721415w1;
import X.C21254417zn;
import X.C2257221DGj;
import X.C2269481DlX;
import X.C2283901EKz;
import X.C2320561Flj;
import X.C2329561G0p;
import X.C2331681G8t;
import X.C2331701G8v;
import X.C2331741G8z;
import X.C2399611Ipw;
import X.C274580Aij;
import X.C278930Apk;
import X.C302300za;
import X.C372501Qa;
import X.C442650HHg;
import X.C468020IGv;
import X.C624702Pa;
import X.C858630XfW;
import X.C908170ZdE;
import X.C912940Zkv;
import X.C917670ZsY;
import X.C928880aAd;
import X.C937420aOP;
import X.C939240aRL;
import X.C939470aRi;
import X.C978530bSi;
import X.InterfaceC1238460iDx;
import X.InterfaceC1239440iFX;
import X.InterfaceC1295030jhC;
import X.InterfaceC1303000ju3;
import X.InterfaceC1420540mxd;
import X.InterfaceC1486080ofL;
import X.InterfaceC1879030yt8;
import X.InterfaceC20305814Qr;
import X.InterfaceC302240BmF;
import X.InterfaceC819180Vy5;
import X.InterfaceC904650ZUe;
import X.InterfaceC925600a5L;
import X.InterfaceC937520aOZ;
import X.InterfaceC939460aRh;
import Y.ACallableS229S0000000_50;
import Y.AConsumerS197S0000000_50;
import Y.AObjectS180S0300000_50;
import Y.AObjectS52S0000000_50;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.LiveSdkInitHelper;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService;
import com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.init.LiveInitLoggerConfig;
import com.bytedance.android.livesdkapi.model.FlyingStarBroadcastConfig;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.livesdk.preinit.LiveInitMonitorExperiment;
import com.bytedance.livesdk.preinit.LiveInitOptNewABProxy;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveAdHostLiteService;
import com.ss.android.ugc.aweme.live.init.LiveHostInitExecutor;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.proxy.service.LiveSDKService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.LiveParams;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class Live {
    public static final BehaviorSubject<Boolean> initObservable = BehaviorSubject.create();
    public static boolean sInited = false;
    public static volatile InitializeStatus initializeStatus = InitializeStatus.IDLE;
    public static volatile boolean sInitedLiveSDK = false;
    public static volatile boolean isIniting = false;
    public static volatile boolean sNeedDelayInited = false;
    public static volatile boolean sDelayInitLaunched = false;
    public static InterfaceC1239440iFX initPeriodListener = null;
    public static InterfaceC1238460iDx initMonitor = null;
    public static volatile boolean expConfigInited = false;
    public static final C1G97 sdkInitListener = new C1G97() { // from class: X.1G90
    };
    public static boolean serviceInitComplete = false;
    public static Object serviceInitLock = new Object();
    public static boolean preInited = false;
    public static final Object configLock = new Object();
    public static volatile boolean bootFinishCalled = false;
    public static volatile boolean needPostBootFinish = false;
    public static volatile boolean decouplingInit = false;

    /* loaded from: classes13.dex */
    public enum InitializeStatus {
        IDLE,
        RUNNING,
        FINISHED
    }

    public static String getLiveDomain() {
        return "webcast.amemv.com";
    }

    public static /* synthetic */ void lambda$jumpToLive$7(Throwable th) {
    }

    public static InterfaceC1486080ofL getHostService() {
        return C1606010rmm.LIZIZ;
    }

    public static void initTTLiveSDKContext() {
        C1EQF.LIZIZ(C2331681G8t.LIZ());
    }

    public static boolean openLiveRecord() {
        return openLiveRecord(null, null);
    }

    public static void ensureBootFinish() {
        needPostBootFinish = true;
        C1EWD.LIZJ(4, "ttlive_init", "ensureBootFinish");
    }

    public static BehaviorSubject<Boolean> getMInitObservable() {
        if (C01DP.LIZ) {
            return LiveHostInitExecutor.INSTANCE.getInitObservable();
        }
        return initObservable;
    }

    public static ILiveService getService() {
        Lazy lazy = ServiceCache.LIZ;
        return ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
    }

    public static ILiveService getServiceWithoutInit() {
        Lazy lazy = ServiceCache.LIZ;
        return ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
    }

    public static /* synthetic */ Unit lambda$initLiveService$0() {
        initObservable.onNext(Boolean.TRUE);
        return null;
    }

    public static Boolean lambda$postDelayInit$1() throws JSONException {
        C1EWD.LIZJ(4, "ttlive_init", "postDelayInitDone");
        delayInit();
        return Boolean.TRUE;
    }

    public static Boolean lambda$postOnBootFinish$2() {
        C1EWD.LIZJ(4, "ttlive_init", "postOnBootFinish");
        onBootFinish();
        return Boolean.TRUE;
    }

    public static void setEnsureDelayInit() {
        sNeedDelayInited = true;
        C1EWD.LIZJ(4, "ttlive_init", "needDelayInit");
    }

    public static void setLiveInitAction() {
        if (C01DP.LIZ) {
            LiveHostInitExecutor.INSTANCE.setLiveInitAction();
        }
    }

    public static Boolean getLiveInitStatus() {
        if (C01DP.LIZ) {
            return Boolean.valueOf(LiveHostInitExecutor.INSTANCE.isLiveInited());
        }
        return Boolean.valueOf(sInitedLiveSDK);
    }

    public static Boolean isLiveIniting() {
        if (C01DP.LIZ) {
            return Boolean.valueOf(LiveHostInitExecutor.INSTANCE.isLiveIniting());
        }
        return Boolean.valueOf(isIniting);
    }

    public static void postDelayInit() {
        if (AppContextManager.INSTANCE.isDouyinLite() && sNeedDelayInited && !sDelayInitLaunched) {
            sNeedDelayInited = false;
            Task.callInBackground(new ACallableS229S0000000_50(4));
        }
    }

    public static void postOnBootFinish() {
        if (AppContextManager.INSTANCE.isDouyinLite() && needPostBootFinish && !bootFinishCalled) {
            needPostBootFinish = false;
            Task.callInBackground(new ACallableS229S0000000_50(3));
        }
    }

    public static void initLiveInitConfig() {
        if (C01DP.LIZ) {
            C2331681G8t.LIZJ();
            return;
        }
        if (!expConfigInited) {
            if (C302300za.LIZ) {
                synchronized (configLock) {
                    initLiveInitConfigWithoutLock();
                }
            } else {
                synchronized (Live.class) {
                    initLiveInitConfigWithoutLock();
                }
            }
        }
    }

    public static void initOnce() {
        if (!sInited) {
            synchronized (Live.class) {
                if (sInited) {
                    return;
                }
                if (!LiveSdkInitHelper.isEnableLauncherOpt()) {
                    delayInit();
                }
                C2331681G8t.LJ();
                C2331681G8t.LIZLLL();
                sInited = true;
            }
        }
    }

    public static boolean supportJumpToBroadcast() {
        try {
            Lazy lazy = ServiceCache.LIZ;
            InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
            if (interfaceC925600a5L != null) {
                FlyingStarBroadcastConfig flyingStarBroadcastConfig = (FlyingStarBroadcastConfig) interfaceC925600a5L.getLiveSettingValue("flyingstar_broadcast_config", new FlyingStarBroadcastConfig());
                if (!flyingStarBroadcastConfig.enableBroadcast) {
                    C858630XfW.LIZIZ(flyingStarBroadcastConfig.disableToast);
                    return false;
                }
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv38", "supjutbro1", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public static void initDecouplingService() {
        if (C01DP.LIZ) {
            if (!C2331681G8t.LIZIZ) {
                LiveMiddleLayerInit.LIZ();
                LivePlayer.playerService().inject(new C908170ZdE(), false);
                C2331681G8t.LIZIZ = true;
                return;
            }
            return;
        }
        C1EWD.LIZJ(4, "Live:initDecouplingService", "call");
        if (!decouplingInit && !sInitedLiveSDK) {
            decouplingInit = true;
            LiveMiddleLayerInit.LIZ();
            LivePlayer.playerService().inject(new C908170ZdE(), false);
            C1EWD.LIZJ(4, "Live:initDecouplingService", "succeed");
        }
    }

    public static void initLiveInitConfigWithoutLock() {
        if (!expConfigInited) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (appContextManager.getApplicationContext() instanceof Application) {
                C442650HHg.LIZ = (Application) appContextManager.getApplicationContext();
            }
            C1621630sBy.LIZ = LiveInitOptNewABProxy.LIZ().LIZIZ();
            C1486150ofS.LIZ = LiveInitOptNewABProxy.LIZ().LIZ();
            C21254417zn c21254417zn = new C21254417zn();
            c21254417zn.LIZ = C372501Qa.LIZIZ.LJII();
            c21254417zn.LIZIZ = C01DP.LIZ;
            LiveInitAssistant.INSTANCE.LIZLLL(LiveInitOptNewABProxy.LIZ(), (LiveInitLoggerConfig) LiveInitMonitorExperiment.LIZIZ.getValue(), c21254417zn);
            LiveInitAssistant.LJIIIIZZ = new InterfaceC1879030yt8() { // from class: X.0yt7
                @Override // X.InterfaceC1879030yt8
                public final void LIZ(Exception exc, String str, Map<String, String> map) {
                    Ensure.ensureNotReachHere(exc, str, map);
                }
            };
            expConfigInited = true;
        }
    }

    public static void onBootFinish() {
        if (!bootFinishCalled && C2329561G0p.LIZ.hasPluginInstalled()) {
            Lazy lazy = ServiceCache.LIZ;
            ServiceCache.LIZJ(ILiveSDKService.class, false);
            if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).isLiveValid()) {
                bootFinishCalled = true;
                C1EWD.LIZJ(4, "ttlive_init", "onBootFinish");
                synchronized (C1EQF.class) {
                    if (!C1EQF.LJFF) {
                        C624702Pa.LIZJ("com.bytedance.android.livesdk.TTLiveSDKContext", "onBootFinish", new Object[0]);
                        C1EQF.LJFF = true;
                    }
                }
            }
        }
    }

    public static void initService() {
        if (LiveInitOptNewAB.LIZLLL()) {
            if (!serviceInitComplete) {
                synchronized (serviceInitLock) {
                    if (serviceInitComplete) {
                        return;
                    }
                    C937420aOP.LIZ(ILiveInnerService.class, new LiveInnerService());
                    C937420aOP.LIZ(InterfaceC1295030jhC.class, C1295130jhM.LIZIZ());
                    C937420aOP.LIZ(InterfaceC1420540mxd.class, C2269481DlX.LIZIZ());
                    C937420aOP.LIZ(InterfaceC1303000ju3.class, C2283901EKz.LIZIZ());
                    C937420aOP.LIZ(C1G95.class, C1G92.LIZIZ());
                    C937420aOP.LIZ(InterfaceC939460aRh.class, C939470aRi.LIZIZ());
                    C937420aOP.LIZ(InterfaceC20305814Qr.class, C14OF.LIZIZ());
                    C937420aOP.LIZ(InterfaceC904650ZUe.class, C0ZUQ.LIZIZ());
                    C937420aOP.LIZ(C1G96.class, C2331741G8z.LIZIZ());
                    C937420aOP.LIZ(C1G91.class, C1295120jhL.LIZIZ());
                    C937420aOP.LIZ(InterfaceC819180Vy5.class, C14OG.LIZIZ());
                    serviceInitComplete = true;
                    return;
                }
            }
            return;
        }
        C937420aOP.LIZ(ILiveInnerService.class, new LiveInnerService());
        C937420aOP.LIZ(InterfaceC1295030jhC.class, C1295130jhM.LIZIZ());
        C937420aOP.LIZ(InterfaceC1420540mxd.class, C2269481DlX.LIZIZ());
        C937420aOP.LIZ(InterfaceC1303000ju3.class, C2283901EKz.LIZIZ());
        C937420aOP.LIZ(C1G95.class, C1G92.LIZIZ());
        C937420aOP.LIZ(InterfaceC939460aRh.class, C939470aRi.LIZIZ());
        C937420aOP.LIZ(InterfaceC20305814Qr.class, C14OF.LIZIZ());
        C937420aOP.LIZ(InterfaceC904650ZUe.class, C0ZUQ.LIZIZ());
        C937420aOP.LIZ(C1G96.class, C2331741G8z.LIZIZ());
        C937420aOP.LIZ(C1G91.class, C1295120jhL.LIZIZ());
        C937420aOP.LIZ(InterfaceC819180Vy5.class, C14OG.LIZIZ());
    }

    public static void delayInit() throws JSONException {
        LiveStateManagerV2 liveStateManagerV2LLLIILIL;
        if (sDelayInitLaunched) {
            return;
        }
        initLiveInitConfig();
        if (C2329561G0p.LIZ.hasPluginInstalled()) {
            Lazy lazy = ServiceCache.LIZ;
            ServiceCache.LIZJ(ILiveSDKService.class, false);
            if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).isLiveValid()) {
                sDelayInitLaunched = true;
                C1EWD.LIZJ(4, "ttlive_init", "invokeDelayInit");
                synchronized (C1EQF.class) {
                    C1EQF.LIZ();
                }
                LiveInvalidFilterRecord.LIZ.getClass();
                if (!LiveInvalidFilterRecord.LIZ().isEmpty() && ABManager.getInstance().getBooleanValue(true, "live_report_live_invalid_room", 31744, false)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("channel_id", 0);
                        jSONObject.put("req_from", "aweme_video_feed");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv609", "runr", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it = LiveInvalidFilterRecord.LIZ().values().iterator();
                    while (it.hasNext()) {
                        linkedHashSet.addAll((List) it.next());
                    }
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (liveStateManagerV2LLLIILIL = iLiveOuterServiceLLLLLLIL.LLLIILIL()) != null) {
                        liveStateManagerV2LLLIILIL.LJIIL(CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                    Set<Map.Entry> setEntrySet = LiveInvalidFilterRecord.LIZ().entrySet();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
                    for (Map.Entry entry : setEntrySet) {
                        Pair pair = TuplesKt.to(entry.getKey(), String.valueOf(((List) entry.getValue()).size()));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_invalid_unread_room_info", linkedHashMap, "com.ss.android.ugc.aweme.live.LiveInvalidFilterRecord", "com.ss.android.ugc.aweme.live.LiveInvalidFilterRecord", "reportUnread", "()V", "0");
                    LiveInvalidFilterRecord.LIZ().clear();
                }
            }
        }
    }

    public static void setInitMonitor(InterfaceC1238460iDx interfaceC1238460iDx) {
        initMonitor = interfaceC1238460iDx;
    }

    public static void setInitPeriodListener(InterfaceC1239440iFX interfaceC1239440iFX) {
        initPeriodListener = interfaceC1239440iFX;
    }

    public static boolean isQuickStartPlay(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean openLiveRecordBySchema(String str) {
        return openLiveRecordBySchema(str, null);
    }

    public static Activity getCurrentActivity(Activity activity) {
        if (activity != null) {
            return activity;
        }
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    public static boolean isPrivateAccount(User user) {
        if (user != null && user.isSecret()) {
            return true;
        }
        return false;
    }

    public static void setStartLivePageSize2Camera(int i) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            iExternalService.setStartLivePageSize2Camera(i);
        }
    }

    public static void addStartTimeParams(Bundle bundle) {
        if (bundle != null && bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L) < 0) {
            bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
            bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_no_feed");
        }
    }

    public static boolean hasFollowed(User user) {
        if (user != null) {
            if (user.getFollowStatus() == 1 || user.getFollowStatus() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void putCommonParams(Map<String, String> map) {
        map.put("webcast_sdk_version", String.valueOf(C468020IGv.LIZ));
        map.put("webcast_locale", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale.toString());
    }

    public static boolean showLive(User user) {
        if (user != null && user.isLive() && C939240aRL.LIZ()) {
            if (isPrivateAccount(user)) {
                return hasFollowed(user);
            }
            return true;
        }
        return false;
    }

    public static boolean openLiveRecordByJSB(JSONObject jSONObject) {
        String strOptString;
        if (jSONObject == null) {
            return openLiveRecord(null, null);
        }
        boolean zOptBoolean = false;
        try {
            strOptString = jSONObject.optString("source_params");
        } catch (Exception e) {
            e = e;
            strOptString = null;
        }
        try {
            zOptBoolean = jSONObject.optBoolean("record_tab_only", false);
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv38", "oplivrecbjsb", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return openLiveRecord(new LiveParams(strOptString, Boolean.valueOf(zOptBoolean), null, "jsb"), null);
        }
        return openLiveRecord(new LiveParams(strOptString, Boolean.valueOf(zOptBoolean), null, "jsb"), null);
    }

    public static boolean initLive(C917670ZsY c917670ZsY) {
        String str;
        if (C01DP.LIZ) {
            return LiveHostInitExecutor.INSTANCE.initCompleteLive(c917670ZsY);
        }
        if (C2399611Ipw.LIZ.LJ() && getLiveInitStatus().booleanValue()) {
            C1EWD.LIZJ(4, "Live:initLive", "call_return_fast");
            return true;
        }
        C1EWD.LIZJ(4, "Live:initLive", "call");
        InterfaceC1238460iDx interfaceC1238460iDx = initMonitor;
        if (interfaceC1238460iDx != null) {
            boolean z = sInitedLiveSDK;
            if (c917670ZsY != null) {
                str = c917670ZsY.LIZIZ;
            } else {
                str = null;
            }
            interfaceC1238460iDx.LIZ(str, z);
        }
        initDecouplingService();
        if (!C2329561G0p.LIZ.LIZJ()) {
            C1EWD.LIZJ(6, "Live$getService", "InitPlugin fail");
            return false;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!ToolUtils.isMainProcess(appContextManager.getApplicationContext())) {
            String curProcessName = ToolUtils.getCurProcessName(appContextManager.getApplicationContext());
            HashMap map = new HashMap();
            map.put("curr_process_name", curProcessName);
            map.put("error_msg", Log.getStackTraceString(new Throwable("")));
            C19826212av.LIZ.LIZLLL(map);
            C1EWD.LIZJ(6, "Live$getService", "isMainProcess fail");
            return false;
        }
        initLiveInitConfig();
        initLiveService(c917670ZsY);
        initOnce();
        postDelayInit();
        postOnBootFinish();
        C1EWD.LIZJ(4, "Live:initLive", "init_success");
        return true;
    }

    public static boolean preInitLiveInBoot(String str) {
        if (C01DP.LIZ) {
            return LiveHostInitExecutor.INSTANCE.preInitLive();
        }
        if (!C2329561G0p.LIZ.LIZJ()) {
            C1EWD.LIZJ(6, "Live$preInitLiveInBoot", "InitPlugin fail");
            return false;
        }
        if (sInitedLiveSDK || preInited) {
            return true;
        }
        synchronized (Live.class) {
            if (sInitedLiveSDK || preInited) {
                return true;
            }
            C2320561Flj.LIZ();
            initLiveInitConfig();
            LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
            liveInitAssistant.getClass();
            LiveInitAssistant.LJIIL = true;
            ServiceManager.LIZJ = (C20459014un) LiveInitAssistant.LJIILL.getValue();
            liveInitAssistant.markInfo("pre_init_thread", ThreadMethodProxy.currentThread().getName());
            liveInitAssistant.markInfo("pre_init_trigger_scene", str);
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                LiveInitAssistant.LIZIZ("pre_init_thread_error");
            }
            liveInitAssistant.markTimeStart("pre_init_duration");
            LiveMiddleLayerInit.LIZ();
            initService();
            C1EQF.LIZIZ(C2331681G8t.LIZ());
            C624702Pa.LIZJ("com.bytedance.android.livesdk.TTLiveSDKContext", "preInitialize", C1606010rmm.LIZIZ);
            ((ILiveFeedOuterService) C937420aOP.LIZIZ(ILiveFeedOuterService.class)).init();
            liveInitAssistant.markTimeEnd("pre_init_duration");
            preInited = true;
            return true;
        }
    }

    public static void initLiveService(C917670ZsY c917670ZsY) {
        boolean z;
        String str;
        String str2;
        C1EWD.LIZJ(4, "Live#initLiveService", "call");
        if (!sInitedLiveSDK) {
            InitializeStatus initializeStatus2 = initializeStatus;
            InitializeStatus initializeStatus3 = InitializeStatus.RUNNING;
            if (initializeStatus2 == initializeStatus3 && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LiveInitAssistant.INSTANCE.getClass();
                LiveInitAssistant.LIZIZ("main_thread_wait_lock_error");
            }
            synchronized (Live.class) {
                if (sInitedLiveSDK) {
                    C1EWD.LIZJ(4, "Live#initLiveService", "initLiveService has already called");
                    return;
                }
                isIniting = true;
                LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
                liveInitAssistant.getClass();
                ServiceManager.LIZJ = (C20459014un) LiveInitAssistant.LJIILL.getValue();
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (applicationContext != null) {
                    C1252150ia2.LIZ(applicationContext);
                    if (C1252150ia2.LIZ) {
                        LiveInitAssistant.LJIIIZ = true;
                    }
                }
                if (preInited) {
                    str = "true";
                } else {
                    str = "false";
                }
                liveInitAssistant.markInfo("has_pre_init", str);
                liveInitAssistant.markInfo("init_thread", ThreadMethodProxy.currentThread().getName());
                liveInitAssistant.markInfo("init_trigger_from", c917670ZsY.LIZIZ);
                if (Lego.INSTANCE.isBootFinish()) {
                    str2 = "boot_finish";
                } else {
                    str2 = "boot";
                }
                liveInitAssistant.markInfo("init_execute_phase", str2);
                String str3 = c917670ZsY.LIZIZ;
                if (str3 != null && str3.equals("SCENES_WITH_INIT")) {
                    LiveInitAssistant.LIZIZ("init_trigger_error");
                }
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    LiveInitAssistant.LIZIZ("init_thread_expect");
                }
                liveInitAssistant.markTimeStart("init_duration");
                C2257221DGj.LIZIZ();
                LiveMiddleLayerInit.LIZ();
                if (LiveInitOptNewAB.LIZLLL()) {
                    C624702Pa.LIZJ("com.bytedance.android.livesdk.TTLiveSDKContext", "setSDKInitListener", sdkInitListener);
                }
                initializeStatus = initializeStatus3;
                C1G94.LIZ = System.currentTimeMillis();
                initService();
                Lazy lazy = ServiceCache.LIZ;
                ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).registerService(ILiveDouPlusService.class, new C20721415w1());
                ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).registerService(ILiveRenQiBaoService.class, new C20721115vy());
                ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).registerService(InterfaceC302240BmF.class, new C1G13());
                C928880aAd.LIZ.LIZ = new LiveAdHostLiteService();
                C1G94.LIZIZ = System.currentTimeMillis();
                C2320561Flj.LIZ();
                C1EQF.LIZJ(C2331681G8t.LIZ());
                ((C1G91) C937420aOP.LIZIZ(C1G91.class)).LJLI();
                C20297414Nl.LIZ.getClass();
                C20297414Nl.LIZ();
                C1G94.LJFF = System.currentTimeMillis();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SDKInitTracer_reportInitDuration_handler");
                transmitHandler.postDelayed(new Runnable() { // from class: X.1G93
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        HashMap map = new HashMap();
                        map.put("duration", String.valueOf(C1G94.LJFF - C1G94.LIZ));
                        map.put("prepare_duration", String.valueOf(C1G94.LIZIZ - C1G94.LIZ));
                        map.put("init_host_service_duration", String.valueOf(C1G94.LIZJ - C1G94.LIZIZ));
                        map.put("init_components_duration", String.valueOf(C1G94.LIZLLL - C1G94.LIZJ));
                        map.put("init_sdk_launcher_duration", String.valueOf(C1G94.LJ - C1G94.LIZLLL));
                        map.put("other_duration", String.valueOf(C1G94.LJFF - C1G94.LJ));
                        boolean zIsEnableSettingOpt = LiveSdkInitHelper.isEnableSettingOpt();
                        boolean z2 = zIsEnableSettingOpt;
                        if (LiveSdkInitHelper.isEnableLauncherOpt()) {
                            z2 = (zIsEnableSettingOpt ? 1 : 0) | 2;
                        }
                        boolean z3 = z2;
                        if (LiveSdkInitHelper.isEnableServiceOpt()) {
                            z3 = (z2 ? 1 : 0) | 4;
                        }
                        int i = z3;
                        if (LiveSdkInitHelper.isEnableFeedOpt()) {
                            i = (z3 ? 1 : 0) | 8;
                        }
                        map.put("init_opt_type", String.valueOf(i));
                        map.put("init_commerce_duration", String.valueOf(C1G94.LJII - C1G94.LJI));
                        C1606010rmm.LIZIZ.log().logV3("livesdk_live_init_duration", map);
                    }
                }, 2000L);
                initializeStatus = InitializeStatus.FINISHED;
                InterfaceC1239440iFX interfaceC1239440iFX = initPeriodListener;
                if (interfaceC1239440iFX != null) {
                    interfaceC1239440iFX.LIZ(1.0f);
                }
                IndependentTaskManager.LIZ();
                C2257221DGj.LIZ();
                liveInitAssistant.markTimeEnd("init_duration");
                LiveInitAssistant.LJIILJJIL = true;
                LiveInitAssistant.LIZJ();
                C1EWD.LIZJ(4, "Live#initLiveService", "succeed");
                sInitedLiveSDK = true;
                LiveSDKService.Companion.getClass();
                LiveSDKService.isLiveInitSuccess = true;
                C978530bSi c978530bSi = C978530bSi.LIZ;
                AObjectS52S0000000_50 aObjectS52S0000000_50 = new AObjectS52S0000000_50(20);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aObjectS52S0000000_50);
                isIniting = false;
            }
        }
    }

    public static void addConvergeStartTime(Map<String, String> map, long j) {
        if (map != null && !map.containsKey("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME")) {
            map.put("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", String.valueOf(j));
            map.put("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_with_feed");
        }
    }

    public static boolean openLiveRecord(LiveParams liveParams, Activity activity) {
        Context applicationContext;
        if (!supportJumpToBroadcast()) {
            return false;
        }
        Activity currentActivity = getCurrentActivity(activity);
        if (currentActivity == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = currentActivity;
        }
        if (XRtcUtils.LIZ()) {
            return false;
        }
        if (C10W6.LJIIIZ()) {
            C1271630j5S.monitorCommonLog("aweme_child_mode_live", "", null);
        }
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS180S0300000_50(applicationContext, currentActivity, liveParams, 1))).booleanValue()) {
            return true;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(applicationContext);
        asyncServiceAsyncSpi.withDialog(applicationContext);
        asyncServiceAsyncSpi.execute(new AObjectS180S0300000_50(applicationContext, currentActivity, liveParams, 0));
        return true;
    }

    public static void enterLiveConverge(Context context, Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        int i;
        Lazy lazy = ServiceCache.LIZ;
        ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true);
        if (!iLiveSDKService.isLiveValid()) {
            return;
        }
        if (C912940Zkv.LIZJ() != null) {
            InterfaceC937520aOZ vBootHelper = C912940Zkv.LIZJ().getVBootHelper();
            vBootHelper.startVBoost(vBootHelper.LIZ());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C14OE.a.init();
        HashMap map = new HashMap();
        addConvergeStartTime(map, jCurrentTimeMillis);
        map.put("intercept", "new_style");
        if (bundle != null && bundle.getBoolean("enter_from_live_square", false)) {
            map.put("enter_from_live_square", "live_square");
        }
        if (bundle != null) {
            string = bundle.getString("enter_from_merge");
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            map.put("enter_from_merge", string);
        }
        if (bundle != null) {
            string2 = bundle.getString("enter_method");
        } else {
            string2 = null;
        }
        if (!TextUtils.isEmpty(string2)) {
            map.put("enter_method", string2);
        }
        if (bundle != null) {
            string3 = bundle.getString("enter_from");
        } else {
            string3 = null;
        }
        if (!TextUtils.isEmpty(string3)) {
            map.put("enter_from", string3);
        }
        if (bundle != null && (i = bundle.getInt("is_slide", -1)) != -1) {
            map.put("is_slide", String.valueOf(i));
        }
        if (bundle != null) {
            string4 = bundle.getString("req_param");
        } else {
            string4 = null;
        }
        if (!TextUtils.isEmpty(string4)) {
            map.put("req_param", string4);
        }
        if (bundle != null) {
            int i2 = bundle.getInt("is_cache_minimize", 0);
            if (i2 != 0) {
                map.put("is_cache_minimize", String.valueOf(i2));
            }
            if (bundle != null && bundle.getBoolean("live.intent.extra.FROM_NEW_STYLE", false) && iLiveSDKService.getLiveService() != null && iLiveSDKService.getLiveService().getStartLiveRoomIntercepter(context) != null && ((C278930Apk) iLiveSDKService.getLiveService().getStartLiveRoomIntercepter(context)).LIZ(map)) {
                return;
            }
        }
        LiveFeedActivity.X3(context, null);
    }

    public static boolean openLiveRecordBySchema(String str, Activity activity) {
        String queryParameter;
        boolean z;
        boolean booleanQueryParameter;
        Boolean bool = null;
        if (TextUtils.isEmpty(str)) {
            return openLiveRecord(null, null);
        }
        boolean z2 = false;
        try {
            queryParameter = Uri.parse(str).getQueryParameter("source_params");
        } catch (Exception e) {
            e = e;
            queryParameter = null;
        }
        try {
            booleanQueryParameter = Uri.parse(str).getBooleanQueryParameter("record_tab_only", false);
            try {
                if (Uri.parse(str).getBooleanQueryParameter("ban_show_clear_dialog", false)) {
                    bool = Boolean.FALSE;
                }
                Lazy lazy = ServiceCache.LIZ;
                InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
                if (interfaceC925600a5L != null) {
                    Boolean bool2 = Boolean.FALSE;
                    Boolean bool3 = (Boolean) interfaceC925600a5L.getLiveSettingValue("live_use_start_live_all_in_one", bool2);
                    Boolean bool4 = (Boolean) interfaceC925600a5L.getLiveSettingValue("live_use_quick_start_live_mode", bool2);
                    Boolean bool5 = (Boolean) interfaceC925600a5L.getLiveSettingValue("live_use_quick_start_live_mode_close_allinone", bool2);
                    if (bool3.booleanValue() && !TextUtils.isEmpty(queryParameter)) {
                        JSONObject jSONObject = new JSONObject(queryParameter);
                        String strOptString = jSONObject.optString("enter_from");
                        String strOptString2 = jSONObject.optString("quick_live_source");
                        if (bool4.booleanValue() && isQuickStartPlay(strOptString2)) {
                            booleanQueryParameter = !bool5.booleanValue();
                            z2 = true;
                        }
                        if ("anchor_center_golive".equals(strOptString)) {
                            booleanQueryParameter = true;
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
                z = z2;
                z2 = booleanQueryParameter;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv38", "oplivrecbsc", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                booleanQueryParameter = z2;
                z2 = z;
                return openLiveRecord(new LiveParams(queryParameter, Boolean.valueOf(booleanQueryParameter), bool, "scheme", Boolean.valueOf(z2)), activity);
            }
        } catch (Exception e3) {
            e = e3;
            z = false;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv38", "oplivrecbsc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            booleanQueryParameter = z2;
            z2 = z;
            return openLiveRecord(new LiveParams(queryParameter, Boolean.valueOf(booleanQueryParameter), bool, "scheme", Boolean.valueOf(z2)), activity);
        }
        return openLiveRecord(new LiveParams(queryParameter, Boolean.valueOf(booleanQueryParameter), bool, "scheme", Boolean.valueOf(z2)), activity);
    }

    public static /* synthetic */ void lambda$jumpToLive$6(AsyncAVService asyncAVService, Activity activity, RecordConfig recordConfig) {
        asyncAVService.uiService().recordService().startRecord(activity, recordConfig);
    }

    public static /* synthetic */ Boolean lambda$openLiveRecord$3(Context context, Activity activity, LiveParams liveParams) {
        Hive.INSTANCE.loadService(IExternalService.class).addOnSuccess(new C2331701G8v(context, activity, liveParams)).addOnFail(new PluginLoadFailCallback() { // from class: X.1Fn6
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                C1EWD.LIZJ(6, "Live", "tools plugin install failed");
            }
        }).requireByUser("live_scheme");
        return Boolean.TRUE;
    }

    public static void jumpToLive(final Activity activity, final LiveParams liveParams, final AsyncAVService asyncAVService) {
        if (!supportJumpToBroadcast()) {
            return;
        }
        if (C01DP.LIZ) {
            LiveInitExecutorProxy.INSTANCE.ensureLazy("Live.jumpToLive");
        }
        if (!LiveFlavorUtils.LIZIZ && !LiveFlavorUtils.LIZJ) {
            boolean zIsAppHot = AppMonitor.INSTANCE.isAppHot();
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.shootWay("direct_shoot");
            builder.translationType(3);
            builder.defaultTab(2);
            builder.liveParams(liveParams);
            builder.reshootConfig(new ReshootConfig(true, Boolean.TRUE));
            if (liveParams != null && liveParams.getClearDialogShowNeed() != null) {
                builder.clearDialogShowNeeded(liveParams.getClearDialogShowNeed());
            }
            RecordConfig recordConfigBuild = builder.build();
            if (zIsAppHot) {
                asyncAVService.uiService().recordService().startRecord(activity, recordConfigBuild);
                return;
            } else {
                Single.just(recordConfigBuild).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.1Fo4
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        Live.lambda$jumpToLive$6(asyncAVService, activity, (RecordConfig) obj);
                    }
                }, new AConsumerS197S0000000_50(1));
                return;
            }
        }
        PluginLoadTask pluginLoadTaskAddOnFail = Hive.INSTANCE.getPlugin("com.ss.android.live.broadcast").addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.0keH
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) {
                boolean zIsAppHot2 = AppMonitor.INSTANCE.isAppHot();
                RecordConfig.Builder builder2 = new RecordConfig.Builder();
                builder2.shootWay("direct_shoot");
                builder2.translationType(3);
                builder2.defaultTab(2);
                builder2.liveParams(liveParams);
                builder2.reshootConfig(new ReshootConfig(true, Boolean.TRUE));
                LiveParams liveParams2 = liveParams;
                if (liveParams2 != null && liveParams2.getClearDialogShowNeed() != null) {
                    builder2.clearDialogShowNeeded(liveParams.getClearDialogShowNeed());
                }
                RecordConfig recordConfigBuild2 = builder2.build();
                if (zIsAppHot2) {
                    asyncAVService.uiService().recordService().startRecord(activity, recordConfigBuild2);
                    return;
                }
                Single singleSubscribeOn = Single.just(recordConfigBuild2).subscribeOn(AndroidSchedulers.mainThread());
                final AsyncAVService asyncAVService2 = asyncAVService;
                final Activity activity2 = activity;
                singleSubscribeOn.subscribe(new Consumer() { // from class: X.0dpe
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        asyncAVService2.uiService().recordService().startRecord(activity2, (RecordConfig) obj);
                    }
                }, new C694602gf());
            }
        }).addOnFail(new PluginLoadFailCallback() { // from class: X.1Fn5
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                C858630XfW.LIZIZ("开播插件加载失败");
            }
        });
        pluginLoadTaskAddOnFail.LIZIZ(true);
        pluginLoadTaskAddOnFail.requireByUser("live_scheme");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.bytedance.android.livesdkapi.depend.model.live.episode.Episode] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void prepareStreamData(long r14, java.lang.String r16, android.os.Bundle r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.Live.prepareStreamData(long, java.lang.String, android.os.Bundle):void");
    }

    public static /* synthetic */ CallResult lambda$openLiveRecord$5(final Context context, final Activity activity, final LiveParams liveParams, CallScope callScope) {
        callScope.on(6, new Function0() { // from class: X.1G8y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Live.lambda$openLiveRecord$3(context, activity, liveParams);
            }
        });
        return callScope.onDefault(new AObjectS52S0000000_50(21));
    }

    public static void watchLive(Context context, long j, String str, Bundle bundle, String str2) throws JSONException {
        watchLive(context, j, str, bundle, str2, null);
    }

    public static void watchLive(Context context, long j, String str, Bundle bundle, String str2, List<Long> list) throws JSONException {
        addStartTimeParams(bundle);
        Lazy lazy = ServiceCache.LIZ;
        if (!((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).isLiveValid()) {
            return;
        }
        if (C10W6.LJIIIZ()) {
            C1271630j5S.monitorCommonLog("aweme_child_mode_live", "", null);
        }
        prepareStreamData(j, str, bundle);
        C274580Aij.LIZ(str2, list, bundle);
        LivePlayActivity.L4(j, bundle, context);
    }
}
