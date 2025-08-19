package com.ss.android.ugc.awemepushlib.interaction;

import X.C0IJF;
import X.C0XJ9;
import X.C1253220ibl;
import X.C21676819lj;
import X.C443540HKr;
import X.C447300HZd;
import X.C447460HZt;
import X.C447700HaH;
import X.C447790HaQ;
import X.C447960Hah;
import X.C451910Hh4;
import X.C454010HkS;
import X.C454300Hkv;
import X.InterfaceC447470HZu;
import X.InterfaceC454260Hkr;
import X.InterfaceC454330Hky;
import Y.AConsumerS178S0000000_10;
import Y.AConsumerS92S0100000_4;
import Y.ARunnableS147S0000000_10;
import Y.ARunnableS149S0200000_10;
import Y.ARunnableS346S0100000_10;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingCallbackBlock;
import com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback;
import com.bytedance.ies.ugc.statisticlogger.config.ConfigUpdateEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.push.PushImpl;
import com.bytedance.push.proxy.ActivityTaskManagerHooker;
import com.bytedance.push.settings.AliveOnlineSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.MultiProcessSharedProvider;
import com.ss.android.push.window.oppo.ScreenReceiver;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.push.IPushOptService;
import com.ss.android.ugc.aweme.push.PushOptService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.ActivityTaskManagerHookerForPushGifPermissionPage;
import com.ss.android.ugc.awemepushlib.interaction.PushInitializer;
import com.ss.android.ugc.awemepushlib.interaction.PushSettingManagerService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class PushInitializer {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static C443540HKr LIZLLL;
    public static ScreenReceiver LJ;
    public static final ExecutorService LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1);
    public static volatile int LJFF = 0;
    public static volatile int LJI = 0;
    public static final Deque<Runnable> LJII = new LinkedList();

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0HKr] */
    public static void LIZJ() {
        if (LJ == null) {
            LJ = new ScreenReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(AppContextManager.INSTANCE.getApplicationContext(), LJ, intentFilter);
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (LIZLLL == null) {
            LIZLLL = new InterfaceC454330Hky() { // from class: X.0HKr
                @Override // X.InterfaceC454330Hky
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC454330Hky
                public final String LIZ(Context context) {
                    return MultiProcessSharedProvider.getMultiprocessShared(context).LIZ("pop_window_message_cache_list", "");
                }

                @Override // X.InterfaceC454330Hky
                public void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
                    C19818512Zg.onEvent(context, str, str2, str3, j, j2, jSONObject);
                }
            };
        }
        C443540HKr c443540HKr = LIZLLL;
        synchronized (C454300Hkv.class) {
            C454300Hkv.LJI = c443540HKr;
            C454300Hkv.LIZIZ(applicationContext);
        }
    }

    public static void LJ() {
        if (LIZ || LJI == 0) {
            return;
        }
        while (true) {
            Deque<Runnable> deque = LJII;
            if (((LinkedList) deque).size() > 0) {
                ((Runnable) ((LinkedList) deque).pop()).run();
            } else {
                LIZ = true;
                return;
            }
        }
    }

    public static void LJFF() {
        try {
            Reflect reflectCall = Reflect.on((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread")).call("currentActivityThread");
            if (reflectCall != null) {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread$H");
                Reflect reflectOn = Reflect.on((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread$H"));
                final int iIntValue = ((Integer) reflectOn.field("SCHEDULE_CRASH", new Class[0]).get()).intValue();
                final int iIntValue2 = ((Integer) reflectOn.field("RECEIVER", new Class[0]).get()).intValue();
                final int iIntValue3 = ((Integer) reflectOn.field("CREATE_SERVICE", new Class[0]).get()).intValue();
                final int iIntValue4 = ((Integer) reflectOn.field("BIND_SERVICE", new Class[0]).get()).intValue();
                final int iIntValue5 = ((Integer) reflectOn.field("SERVICE_ARGS", new Class[0]).get()).intValue();
                Handler handler = (Handler) reflectCall.field("mH", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName).get();
                if (handler != null) {
                    Reflect reflectOn2 = Reflect.on(handler);
                    final Handler.Callback callback = (Handler.Callback) reflectOn2.field("mCallback", Handler.Callback.class).get();
                    reflectOn2.set("mCallback", new Handler.Callback() { // from class: X.0Hkn
                        @Override // android.os.Handler.Callback
                        public final boolean handleMessage(Message message) {
                            int i;
                            int i2 = iIntValue;
                            int i3 = iIntValue2;
                            int i4 = iIntValue3;
                            int i5 = iIntValue4;
                            int i6 = iIntValue5;
                            Handler.Callback callback2 = callback;
                            if (message == null) {
                                return false;
                            }
                            int i7 = message.what;
                            Object obj = message.obj;
                            if (i7 == i2 && Build.VERSION.SDK_INT < 28 && (obj instanceof String)) {
                                String str = (String) obj;
                                if (str.contains("Bad notification posted from package")) {
                                    EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                                    eventJsonBuilderNewBuilder.addValuePair("message", str);
                                    TerminalMonitor.monitorCommonLog("type_badnotification_error", eventJsonBuilderNewBuilder.build());
                                    return true;
                                }
                            }
                            if (!PushInitializer.LIZ && ((i = message.what) == i3 || i == i4 || i == i6 || i == i5)) {
                                try {
                                    String string = message.toString();
                                    if (string.contains("com.xiaomi") || string.contains("com.taobao") || string.contains("org.android.agoo") || string.contains("com.aliyun") || string.contains("com.alibaba") || string.contains("com.umeng.message") || string.contains("com.huawei") || string.contains("com.coloros.mcssdk") || string.contains("com.vivo") || string.contains("com.ss.android.newmedia.message") || string.contains("com.amazon") || string.contains("com.fcm") || string.contains("com.adm")) {
                                        PushInitializer.LIZLLL(3);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus8", "ifneestpusimm2", "java/lang/Exception", ProfileManager.VERSION);
                                    PushInitializer.LIZLLL(3);
                                }
                            }
                            if (callback2 == null) {
                                return false;
                            }
                            return callback2.handleMessage(message);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.pus8", "per1hoacthfopus", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJI(Runnable runnable) {
        LIZJ.execute(new ARunnableS346S0100000_10(runnable, 13));
    }

    public static void LIZLLL(int i) {
        LJI = i;
        if (i != 2 && i != 3) {
            if (i == 4) {
                LJ();
                return;
            }
            return;
        }
        LIZJ.execute(new ARunnableS147S0000000_10(8));
    }

    public static void LIZ(final Context context, boolean z) throws JSONException {
        if (LIZIZ) {
            return;
        }
        try {
            PushImpl pushImpl = C447300HZd.LIZ;
            C447790HaQ c447790HaQLIZJ = C447960Hah.LIZJ();
            pushImpl.getClass();
            C447790HaQ.LJJJJIZL = c447790HaQLIZJ;
            pushImpl.LIZJ();
            LIZJ();
            if (z) {
                LIZJ.execute(new Runnable() { // from class: X.0HZn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z2;
                        C447450HZs c447450HZsLIZ = C447450HZs.LIZ();
                        C447700HaH c447700HaHLIZLLL = C447700HaH.LIZLLL();
                        boolean z3 = false;
                        if (c447700HaHLIZLLL.LIZ(context) && c447700HaHLIZLLL.LJIILL <= 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        c447450HZsLIZ.getClass();
                        C0HZB c0hzbLIZIZ = C0HZB.LIZIZ();
                        c0hzbLIZIZ.getClass();
                        C0HD7.LIZ(new RunnableC447440HZr(c0hzbLIZIZ, z2));
                        if (Build.VERSION.SDK_INT >= 24 || !ABManager.getInstance().getBooleanValue(true, "enable_push_daemon", 31744, true)) {
                            try {
                                C0HAY.LIZ((Application) context.getApplicationContext());
                                C0HZB.LIZIZ().getClass();
                                ((AliveOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, AliveOnlineSettings.class)).LJJJJIZL();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.PushInitializer$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        if (ActivityTaskManagerHookerForPushGifPermissionPage.c == null) {
                            synchronized (ActivityTaskManagerHookerForPushGifPermissionPage.class) {
                                if (ActivityTaskManagerHookerForPushGifPermissionPage.c == null) {
                                    ActivityTaskManagerHookerForPushGifPermissionPage.c = new ActivityTaskManagerHookerForPushGifPermissionPage();
                                }
                            }
                        }
                        ActivityTaskManagerHookerForPushGifPermissionPage activityTaskManagerHookerForPushGifPermissionPage = ActivityTaskManagerHookerForPushGifPermissionPage.c;
                        Context context2 = context;
                        activityTaskManagerHookerForPushGifPermissionPage.getClass();
                        C447430HZq c447430HZq = (C447430HZq) ABManager.getInstance().getValueSafely(true, "push_gif_permission_page_config", 31744, C447430HZq.class, C447420HZp.LIZ);
                        C447390HZm c447390HZmLIZ = C447410HZo.LIZ();
                        activityTaskManagerHookerForPushGifPermissionPage.b = c447390HZmLIZ;
                        if (c447390HZmLIZ == null) {
                            activityTaskManagerHookerForPushGifPermissionPage.b = new C447390HZm();
                        }
                        if (c447430HZq != null && c447430HZq.LIZ()) {
                            C447300HZd.LIZ.getClass();
                            if (PushServiceManager.get().getIPermissionBootExternalService().shouldOpenSysPushSettingsByPushSdk(context2)) {
                                z3 = true;
                            }
                        }
                        activityTaskManagerHookerForPushGifPermissionPage.a = z3;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[init]enableHookAtmForPushGifPermissionPage:");
                        sb.append(activityTaskManagerHookerForPushGifPermissionPage.a);
                        C0HZA.LIZIZ("ActivityTaskManagerHookerForPushGifPermissionPage", StringBuilderCache.release(sb));
                        if (c447430HZq != null) {
                            if (activityTaskManagerHookerForPushGifPermissionPage.a || activityTaskManagerHookerForPushGifPermissionPage.b.LIZJ()) {
                                ActivityTaskManagerHooker.getInstance().addMethodInvokeProxy(activityTaskManagerHookerForPushGifPermissionPage);
                            }
                        }
                    }
                });
            }
            LIZIZ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.pus8", "doinoapp2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("location", "constructInitPush");
                jSONObject.put("errorDesc", th.getMessage());
                TerminalMonitor.monitorCommonLog("aweme_nofatal_track", jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus8", "doinoapp2", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJII(final Context context, final boolean z, final InterfaceC447470HZu interfaceC447470HZu, final boolean z2) throws JSONException {
        LIZ(context, z);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            LIZJ.execute(new Runnable() { // from class: X.0Hks
                @Override // java.lang.Runnable
                public final void run() {
                    PushInitializer.LIZIZ(context, z, interfaceC447470HZu, z2);
                }
            });
        } else {
            LIZIZ(context, z, interfaceC447470HZu, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.15EU] */
    public static void LIZIZ(final Context context, boolean z, InterfaceC447470HZu interfaceC447470HZu, final boolean z2) {
        synchronized (C447460HZt.class) {
            if (interfaceC447470HZu != null) {
                C447460HZt c447460HZt = C447460HZt.LIZIZ;
                if (c447460HZt == null) {
                    C447460HZt.LIZIZ = new C447460HZt(interfaceC447470HZu);
                } else {
                    c447460HZt.LIZ = interfaceC447470HZu;
                }
            } else {
                throw new IllegalArgumentException("Please use MainInterfaceForPush instance initialization");
            }
        }
        if (z) {
            C454010HkS c454010HkS = C454010HkS.LIZ;
            CrashlyticsWrapper.log(4, "EnterForegroundRecorder", "init() called");
            c454010HkS.LIZ();
            C1253220ibl c1253220ibl = C1253220ibl.g;
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            c1253220ibl.LJIJ(application);
            C1253220ibl.c.LIZ(C454010HkS.LIZJ);
            if (C1253220ibl.LJIIZILJ()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Keva keva = C454010HkS.LIZIZ;
                if (keva != null) {
                    keva.storeLong("KEY_LAST_ENTER_FOREGROUND_TIMESTAMP", jCurrentTimeMillis);
                }
            }
        }
        if (z) {
            C447700HaH.LIZLLL().LIZJ(context);
            C447700HaH.LIZLLL().LIZJ = C0IJF.LJIIL().LIZIZ(context, "is_allow_oppo_push", true);
            C451910Hh4 c451910Hh4 = C451910Hh4.c;
            c451910Hh4.getClass();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AwemeRedBadgerManager_registerObserver");
            transmitHandler.post(new ARunnableS346S0100000_10(c451910Hh4, 21));
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            appMonitor.getActivityResumedOb().subscribe(new AConsumerS178S0000000_10(1));
            appMonitor.getActivityPausedOb().subscribe(new AConsumerS178S0000000_10(2));
            TTSettingDataManager.INSTANCE.registerTTSettingDataJSONObjectCallback(new TTSettingJSONObjectCallback() { // from class: X.0Hh7
                @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
                public final void onSuccess(JSONObject jSONObject) {
                    PushInitializer.LJI(new ARunnableS149S0200000_10(context, jSONObject, 4));
                }
            });
            BehaviorSubject<ConfigUpdateEvent> behaviorSubject = C21676819lj.LIZ;
            C447700HaH.LIZLLL().getClass();
            behaviorSubject.filter(new Predicate<ConfigUpdateEvent>() { // from class: X.0IEM
                @Override // io.reactivex.functions.Predicate
                public final boolean test(ConfigUpdateEvent configUpdateEvent) {
                    if (AppContextManager.INSTANCE.isDouyinLite()) {
                        return true;
                    }
                    return ConfigUpdateEvent.Local.equals(configUpdateEvent);
                }
            }).subscribe(new AConsumerS92S0100000_4(context, 54));
            AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener(context) { // from class: X.0Hkq
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "PushInitializer";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z3, int i2, User user) {
                    C451910Hh4.c.getClass();
                }
            });
            ExecutorService executorService = PushPermissionDialogManager.LIZ;
            TimingManagerServiceImpl.LJI().LIZLLL(new TimingCallbackBlock() { // from class: X.15EU
                @Override // com.bytedance.android.ug.legacy.api.timingmanager.TimingCallbackBlock
                public final void callback(C15G2 event) throws JSONException {
                    String strOptString;
                    String scene;
                    String strOptString2;
                    Object objOpt;
                    Object objOpt2;
                    Object objOpt3;
                    Object objOpt4;
                    String strOptString3;
                    JSONObject jSONObject;
                    String strOptString4;
                    String strOptString5;
                    String strOptString6;
                    JSONObject jSONObject2;
                    String strOptString7;
                    Intrinsics.checkNotNullParameter(event, "event");
                    JSONObject jSONObject3 = event.LIZLLL;
                    Long lValueOf = null;
                    if (jSONObject3 != null) {
                        strOptString = jSONObject3.optString("event_type");
                    } else {
                        strOptString = null;
                    }
                    PermissionScene permissionScene = PermissionScene.SCENE_DYNAMIC_CONTAINER;
                    if (strOptString == null) {
                        scene = permissionScene.getScene();
                    } else {
                        scene = strOptString;
                    }
                    permissionScene.setScene(scene);
                    JSONObject jSONObject4 = event.LIZLLL;
                    if (jSONObject4 != null) {
                        strOptString2 = jSONObject4.optString("event_name");
                    } else {
                        strOptString2 = null;
                    }
                    boolean zIsEmpty = TextUtils.isEmpty(strOptString2);
                    ExecutorService executorService2 = PushPermissionDialogManager.LIZ;
                    JSONObject jSONObject5 = event.LIZLLL;
                    JSONObject jSONObject6 = new JSONObject();
                    if (jSONObject5 == null) {
                        objOpt = null;
                    } else {
                        try {
                            objOpt = jSONObject5.opt("event_type");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pus32", "createTriggerDataForDynamic", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    jSONObject6.put("event_type", objOpt);
                    if (jSONObject5 == null) {
                        objOpt2 = null;
                    } else {
                        objOpt2 = jSONObject5.opt("toast_enable");
                    }
                    jSONObject6.put("toast_enable", objOpt2);
                    if (jSONObject5 == null) {
                        objOpt3 = null;
                    } else {
                        objOpt3 = jSONObject5.opt("single_scene");
                    }
                    jSONObject6.put("single_scene", objOpt3);
                    if (jSONObject5 == null) {
                        objOpt4 = null;
                    } else {
                        objOpt4 = jSONObject5.opt("single_scene_list");
                    }
                    jSONObject6.put("single_scene_list", objOpt4);
                    if (jSONObject5 == null || (strOptString3 = jSONObject5.optString("string_features", "")) == null) {
                        strOptString3 = "";
                    }
                    if (TextUtils.isEmpty(strOptString3)) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(strOptString3);
                    }
                    if (jSONObject5 != null) {
                        strOptString4 = jSONObject5.optString("event_author_name");
                    } else {
                        strOptString4 = null;
                    }
                    if (jSONObject5 == null) {
                        strOptString5 = null;
                    } else {
                        strOptString5 = jSONObject5.optString("event_author_id");
                    }
                    if (!TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5)) {
                        jSONObject.put("event_author_name", strOptString4);
                        jSONObject.put("event_author_id", strOptString5);
                    }
                    if (zIsEmpty) {
                        jSONObject.put("enable_skip_permission_fc", ProfileManager.VERSION);
                    }
                    if (jSONObject.length() > 0) {
                        jSONObject6.put("string_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                    if (jSONObject5 == null || (strOptString6 = jSONObject5.optString("int64_features", "")) == null) {
                        strOptString6 = "";
                    }
                    if (TextUtils.isEmpty(strOptString6)) {
                        jSONObject2 = new JSONObject();
                    } else {
                        jSONObject2 = new JSONObject(strOptString6);
                    }
                    if (jSONObject5 == null) {
                        strOptString7 = null;
                    } else {
                        strOptString7 = jSONObject5.optString("event_author_id");
                    }
                    if (!TextUtils.isEmpty(strOptString7)) {
                        if (strOptString7 != null) {
                            lValueOf = Long.valueOf(Long.parseLong(strOptString7));
                        }
                        jSONObject2.put("event_author_id", lValueOf);
                    }
                    if (jSONObject2.length() > 0) {
                        jSONObject6.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    }
                    if (zIsEmpty) {
                        ExecutorService executorService3 = PushPermissionDialogManager.LIZ;
                        PermissionType permissionType = PermissionType.PERMISSION_TYPE_CUSTOMIZED;
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        PushPermissionDialogManager.LIZLLL(permissionScene, permissionType, new C15DP(strOptString), jSONObject6);
                        return;
                    }
                    ExecutorService executorService4 = PushPermissionDialogManager.LIZ;
                    PermissionScene permissionScene2 = PermissionScene.SCENE_DYNAMIC_CONTAINER;
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    PushPermissionDialogManager.LIZJ(permissionScene2, new C15DP(strOptString));
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("single_scene", jSONObject6.opt("single_scene"));
                    jSONObject7.put("single_scene_list", jSONObject6.opt("single_scene_list"));
                    jSONObject7.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6));
                    jSONObject7.put("is_pitaya_ready", PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).isReady());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(strOptString2, jSONObject7, "com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager", "com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager$registerDynamicPushGuideListener$1", "callback", "(Lcom/bytedance/android/ug/legacy/api/timingmanager/SignalEvent;)V", "0");
                }
            });
            LJI(new ARunnableS346S0100000_10(context, 12));
            LJI(new ARunnableS147S0000000_10(9));
            LJI(new Runnable() { // from class: X.0HuD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    Object obj;
                    int iLIZJ = C0IJF.LJIIL().LIZJ(context, "push_initialize_notification_status_record_is_set");
                    if (C0HDD.LIZJ(context)) {
                        i = 1;
                    } else {
                        i = -1;
                    }
                    if (i != iLIZJ) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("label", "system_notification_permission");
                            String str = "off";
                            if (iLIZJ == 1) {
                                obj = "on";
                            } else if (iLIZJ == -1) {
                                obj = "off";
                            } else {
                                obj = "unknown";
                            }
                            jSONObject.put("from_status", obj);
                            if (i == 1) {
                                str = "on";
                            } else if (i != -1) {
                                str = "unknown";
                            }
                            jSONObject.put("to_status", str);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", jSONObject, "com.ss.android.ugc.awemepushlib.interaction.PushInitializer", "com.ss.android.ugc.awemepushlib.interaction.PushInitializer$4", "run", "()V", "0");
                            C0IJF.LJIIL().LJIIIIZZ(context, "push_initialize_notification_status_record_is_set", i);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.PushInitializer$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            });
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(AppContextManager.INSTANCE.getApplicationContext(), new BroadcastReceiver() { // from class: X.0H0t
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        ThreadPlus.submitRunnable(new ARunnableS147S0000000_10(7));
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            }, intentFilter);
            boolean zCanShowRedDot = PushSettingManagerService.LIZLLL().canShowRedDot();
            final InterfaceC454260Hkr sideBarSettingManager = HomeSideBarServiceProxy.INSTANCE.getSideBarSettingManager();
            if (zCanShowRedDot && sideBarSettingManager != null) {
                sideBarSettingManager.LIZ("push_setting_red_dot", new C0XJ9() { // from class: X.0Hko
                    @Override // X.C0XJ9
                    public final void LIZ(int i) {
                    }

                    @Override // X.C0XJ9
                    public final void LIZJ(String str) {
                    }

                    @Override // X.C0XJ9
                    public final void LIZLLL(String str) {
                    }

                    @Override // X.C0XJ9
                    public final void onDestroy() {
                        sideBarSettingManager.LIZJ("push_setting_red_dot");
                    }

                    @Override // X.C0XJ9
                    public final void LIZIZ(String str) {
                        if (!PushSettingManagerService.LIZLLL().canShowRedDot()) {
                            return;
                        }
                        sideBarSettingManager.LIZIZ("push_setting_red_dot", true, new C0XJB() { // from class: X.0Hkp
                            @Override // X.C0XJB
                            public final void onResult(int i) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("res = ");
                                sb.append(i);
                                CrashlyticsWrapper.log(4, "PushInitializer", StringBuilderCache.release(sb));
                            }
                        });
                    }
                });
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "bad_notification_optimize_switch", 31744, true) || Build.VERSION.SDK_INT <= 27) {
            LJFF();
        }
        if (z) {
            LIZJ.execute(new Runnable() { // from class: X.02eS
                @Override // java.lang.Runnable
                public final void run() {
                    final IPushOptService iPushOptServiceLIZLLL;
                    boolean z3 = z2;
                    int iIntValue = C01Z8.LIZIZ.LIZ.getPushdelayinitSwitch().intValue();
                    if (z3) {
                        iIntValue = 0;
                    }
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushOptService.class, false);
                    if (serviceFromMap != null) {
                        iPushOptServiceLIZLLL = (IPushOptService) serviceFromMap;
                    } else {
                        iPushOptServiceLIZLLL = PushOptService.LIZLLL();
                    }
                    if (iPushOptServiceLIZLLL.LIZJ()) {
                        ThreadUtils.LIZJ(iPushOptServiceLIZLLL.LIZIZ(), new Runnable() { // from class: X.02eT
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v0, types: [X.02eV] */
                            @Override // java.lang.Runnable
                            public final void run() {
                                iPushOptServiceLIZLLL.LIZ(new Runnable() { // from class: X.02eV
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PushInitializer.LIZLLL(2);
                                    }
                                });
                            }
                        });
                    } else {
                        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler2, "PushInitializer_lambda$doSetup$12");
                        transmitHandler2.postDelayed(new Runnable() { // from class: X.02eU
                            @Override // java.lang.Runnable
                            public final void run() {
                                PushInitializer.LIZLLL(2);
                            }
                        }, iIntValue);
                    }
                }
            });
        } else {
            LIZLLL(4);
        }
    }
}
