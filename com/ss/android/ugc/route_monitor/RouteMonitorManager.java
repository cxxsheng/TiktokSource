package com.ss.android.ugc.route_monitor;

import X.AbstractC1252760ib1;
import X.C0HB9;
import X.C1250890iY0;
import X.C1250900iY1;
import X.C1250930iY4;
import X.C1250950iY6;
import X.C1251120iYN;
import X.C1251150iYQ;
import X.C1252660iar;
import X.C1252670ias;
import X.C1252690iau;
import X.C1252790ib4;
import X.C1252820ib7;
import X.C1252910ibG;
import X.C1253220ibl;
import X.C1253330ibw;
import X.C1253420ic5;
import X.C1253460ic9;
import X.C1253500icD;
import X.C1253560icJ;
import X.C1253790icg;
import X.C1254020id3;
import X.C1255330ifA;
import X.C305600Brf;
import X.C440000H7b;
import X.C958940ax7;
import X.InterfaceC1251260iYb;
import X.InterfaceC1253200ibj;
import X.InterfaceC1253410ic4;
import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.api.RouteResult;
import com.ss.android.ugc.route_monitor.impl.RouteInstrumentation;
import com.ss.android.ugc.route_monitor.impl.biz_event.BizEventDataRecorder;
import com.ss.android.ugc.route_monitor.impl.route_in.config.RouteInMonitorConfigManager;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RouteMonitorManager {
    public static final /* synthetic */ KProperty[] LIZJ;
    public static final AtomicBoolean LIZLLL;
    public static final long LJ;
    public static final C1255330ifA LJFF;
    public static final C1255330ifA LJI;
    public static final Lazy LJII;
    public static final C1255330ifA LJIIIIZZ;
    public static final C1253420ic5 LJIIIZ;
    public static final C1255330ifA LJIIJ;
    public static final RouteMonitorManager LJIIJJI;
    public final /* synthetic */ C1252670ias LIZ = C1252670ias.f3109m;
    public final /* synthetic */ RouteInMonitorConfigManager LIZIZ = RouteInMonitorConfigManager.LIZJ;

    public final Application LIZLLL() {
        return (Application) LJFF.getValue(this, LIZJ[0]);
    }

    public final AbstractC1252760ib1 LJ() {
        return (AbstractC1252760ib1) LJI.getValue(this, LIZJ[1]);
    }

    public final String LJFF() {
        return (String) LJIIJ.getValue(this, LIZJ[3]);
    }

    public final C1252790ib4 LJI() {
        return (C1252790ib4) LJIIIIZZ.getValue(this, LIZJ[2]);
    }

    public static boolean LJIILL() {
        return LIZLLL.get();
    }

    public final boolean LJIIJ() {
        if (!C1253790icg.LIZIZ.LIZIZ() && Build.VERSION.SDK_INT >= 28) {
            LJ().getClass();
        }
        if (!((Boolean) LJII.getValue()).booleanValue()) {
            LJ().getClass();
        } else {
            LJ().getClass();
            C1252790ib4 c1252790ib4 = new C1252790ib4();
            C1255330ifA c1255330ifA = LJIIIIZZ;
            KProperty[] kPropertyArr = LIZJ;
            c1255330ifA.b = c1252790ib4;
        }
        RouteInstrumentation routeInstrumentation = new RouteInstrumentation(LJI());
        LJIIIZ.LIZ = routeInstrumentation;
        if (!routeInstrumentation.hook$route_monitor_release(LIZLLL())) {
            return false;
        }
        return true;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(RouteMonitorManager.class), "app", "getApp$route_monitor_release()Landroid/app/Application;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(RouteMonitorManager.class), "hostInfo", "getHostInfo()Lcom/ss/android/ugc/route_monitor/api/IHostAbility;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(RouteMonitorManager.class), "routeInMonitor", "getRouteInMonitor()Lcom/ss/android/ugc/route_monitor/impl/route_in/RouteInMonitor;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(RouteMonitorManager.class), "processName", "getProcessName()Ljava/lang/String;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        LIZJ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4};
        LJIIJJI = new RouteMonitorManager();
        LIZLLL = new AtomicBoolean();
        LJ = SystemClock.uptimeMillis();
        LJFF = new C1255330ifA(AFLambdaS325S0000000_27.get$arr$(1431));
        LJI = new C1255330ifA(AFLambdaS325S0000000_27.get$arr$(1432));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1433));
        LJIIIIZZ = new C1255330ifA(AFLambdaS325S0000000_27.get$arr$(1435));
        LJIIIZ = new C1253420ic5();
        LJIIJ = new C1255330ifA(AFLambdaS325S0000000_27.get$arr$(1434));
    }

    public final void LJIIL() throws JSONException {
        String strLJFF = LJFF();
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        String name = threadCurrentThread.getName();
        JSONObject initEnvInfo = new JSONObject().put("process_name", strLJFF).put("thread_name", name).put("is_main_thread", Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("route_monitor_sdk_init_env_info");
        sb.append(":\n");
        sb.append(initEnvInfo);
        logger.i("RouteMonitorManager", StringBuilderCache.release(sb));
        AbstractC1252760ib1 abstractC1252760ib1LJ = LJ();
        Intrinsics.checkExpressionValueIsNotNull(initEnvInfo, "initEnvInfo");
        abstractC1252760ib1LJ.LJJIII("route_monitor_sdk_init_env_info", initEnvInfo);
        Application applicationLIZLLL = LIZLLL();
        if (Intrinsics.areEqual(applicationLIZLLL.getPackageName(), LJFF())) {
            C1252910ibG.LJ.LJI(LIZLLL());
        }
        C1253560icJ.LJ.LJI(LIZLLL());
        final Application applicationLIZLLL2 = LIZLLL();
        C1253460ic9 c1253460ic9 = C1253460ic9.b;
        C1253330ibw c1253330ibw = C1253330ibw.LJ;
        c1253330ibw.LIZLLL.execute(new Runnable() { // from class: X.0ibv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context = applicationLIZLLL2;
                InterfaceC1253430ic6 interfaceC1253430ic6LJIIIZ = C1250900iY1.LIZ().LJIIIZ();
                if (interfaceC1253430ic6LJIIIZ != null) {
                    String str = interfaceC1253430ic6LJIIIZ.read(C1253460ic9.LIZLLL());
                    if (str == null) {
                        str = "{}";
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkExpressionValueIsNotNull(itKeys, "reportDataJson.keys()");
                        while (itKeys.hasNext()) {
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
                                if (jSONObjectOptJSONObject != null) {
                                    C1250900iY1.LIZ().LJJIII("route_out_monitor_combine_biz_result", jSONObjectOptJSONObject);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.RouteOutCombineBizEventManager", "initReport", "java/lang/Throwable", ProfileManager.VERSION);
                                Logger.LIZJ.LIZ(th);
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.route_monitor.im.route_out.RouteOutCombineBizEventManager", "initReport", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger.LIZJ.LIZ(th2);
                    }
                    interfaceC1253430ic6LJIIIZ.remove(C1253460ic9.LIZLLL());
                    return;
                }
                C1253330ibw.LJ.LJI(context);
            }
        });
        BizEventDataRecorder.LJ.LIZ(c1253460ic9);
        c1253330ibw.LIZLLL.execute(new Runnable() { // from class: X.0iYV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    boolean zLJIL = C1250900iY1.LIZ().LJIL();
                    Logger.LIZJ.i("RouteOutMonitor", "init() called with: app = " + applicationLIZLLL2 + ", needMonitLaunchBackgroundComponent = " + zLJIL);
                    if (zLJIL) {
                        C02V3.LIZ();
                        C1251210iYW.LIZ(new InterfaceC1251240iYZ() { // from class: X.0iYT
                            @Override // X.InterfaceC1251240iYZ
                            public final void LJIIJ() {
                            }

                            @Override // X.InterfaceC1251240iYZ
                            public final List<String> LJIIIZ() {
                                return CollectionsKt__CollectionsKt.mutableListOf("broadcastIntent", "broadcastIntentWithFeature");
                            }

                            @Override // X.InterfaceC1251240iYZ
                            public final void LJI(Object[] objArr) throws JSONException {
                                if (objArr != null) {
                                    for (Object obj : objArr) {
                                        if (obj instanceof Intent) {
                                            C1253670icU.LJIIJ(RouteMonitorManager.LJIIJJI.LIZLLL(), (Intent) obj, ComponentType.RECEIVER);
                                            return;
                                        }
                                    }
                                }
                            }
                        });
                        C1251210iYW.LIZ(new InterfaceC1251240iYZ() { // from class: X.0iYU
                            @Override // X.InterfaceC1251240iYZ
                            public final void LJIIJ() {
                            }

                            @Override // X.InterfaceC1251240iYZ
                            public final List<String> LJIIIZ() {
                                return CollectionsKt__CollectionsKt.mutableListOf("startService", "bindService");
                            }

                            @Override // X.InterfaceC1251240iYZ
                            public final void LJI(Object[] objArr) throws JSONException {
                                if (objArr != null) {
                                    for (Object obj : objArr) {
                                        if (obj instanceof Intent) {
                                            C1253670icU.LJIIJ(RouteMonitorManager.LJIIJJI.LIZLLL(), (Intent) obj, ComponentType.SERVICE);
                                            return;
                                        }
                                    }
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.RouteOutMonitor$init$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.LIZJ.LIZ(th);
                }
            }
        });
        C1253220ibl.d.LIZ(new InterfaceC1253200ibj() { // from class: X.0ibu
            @Override // X.InterfaceC1253200ibj
            public final void enterBackground() {
                Runnable runnable = C1253670icU.LJI;
                if (runnable != null) {
                    QmiHandler.removeCallbacks2(C305600Brf.LIZ, runnable);
                    C1253670icU.LJI = null;
                }
            }
        });
        Application application = C1254020id3.LIZ;
        final Application applicationLIZLLL3 = LIZLLL();
        C1254020id3.LJIIJ = C1250900iY1.LIZ().LJIILL().LJ;
        C1254020id3.LIZ = applicationLIZLLL3;
        C305600Brf.LIZ.post(new Runnable() { // from class: X.0id4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ;
                Logger logger2 = Logger.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init() called with: context = ");
                sb2.append(applicationLIZLLL3);
                sb2.append(", enableRouteOutControl = ");
                Application application2 = C1254020id3.LIZ;
                sb2.append(C1254020id3.LJIIJ);
                logger2.i("RouteOutControlManagerTag", StringBuilderCache.release(sb2));
                if (C1254020id3.LIZIZ != null) {
                    return;
                }
                C1254020id3.LIZIZ = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationLIZLLL3), "route_out_control_rule_data"), "route_out_control_rule_data.json");
                if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LJIIIZ) {
                    Application application3 = applicationLIZLLL3;
                    C1254020id3.LIZLLL = new C1254160idH();
                    C1254020id3.LIZJ = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application3), "route_out_control_rule_data"), "route_out_control_config.json");
                    File file = C1254020id3.LIZJ;
                    if (file != null && (strLIZ = C0HL2.LIZ(file)) != null) {
                        try {
                            C1254160idH c1254160idH = new C1254160idH();
                            JSONObject jSONObject = new JSONObject(strLIZ);
                            c1254160idH.LIZ = jSONObject.optInt("rule_agreement_version", 1);
                            String strOptString = jSONObject.optString("sdk_version_when_tfe_config_update", "");
                            Intrinsics.checkExpressionValueIsNotNull(strOptString, "optString(\"sdk_version_w…n_tfe_config_update\", \"\")");
                            c1254160idH.LIZIZ = strOptString;
                            C1254020id3.LIZLLL = c1254160idH;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.ControlConfig$Companion", "parseFromJsonString$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
                            Logger.LIZJ.LIZ(th);
                        }
                        Logger logger3 = Logger.LIZJ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("readLocalConfig success,controlConfig = ");
                        sb3.append(strLIZ);
                        logger3.i("RouteOutControlManagerTag", StringBuilderCache.release(sb3));
                    }
                }
                C1254020id3.LJFF.execute(new Runnable() { // from class: X.0idC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLIZ2;
                        C1254490ido c1254490idoLIZ;
                        Application application4 = C1254020id3.LIZ;
                        File file2 = C1254020id3.LIZIZ;
                        if (file2 != null && (strLIZ2 = C0HL2.LIZ(file2)) != null) {
                            C1254490ido.LJI.getClass();
                            try {
                                c1254490idoLIZ = C1254520idr.LIZ(new JSONObject(strLIZ2));
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.route_monitor.im.route_out.con7.be.ControlRuleResponseData$Companion", "parseFromJson$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
                                Logger.LIZJ.LIZ(th2);
                                c1254490idoLIZ = null;
                            }
                            Logger logger4 = Logger.LIZJ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("loadLocalData() called, localControlRuleResponseData = ");
                            sb4.append(c1254490idoLIZ);
                            logger4.i("RouteOutControlManagerTag", StringBuilderCache.release(sb4));
                            if (c1254490idoLIZ != null) {
                                C1254020id3.LJ.LIZ(c1254490idoLIZ);
                            }
                        }
                        Application application5 = C1254020id3.LIZ;
                        C1254020id3.LJIIZILJ("cold_start");
                    }
                });
                applicationLIZLLL3.registerActivityLifecycleCallbacks(C1254090idA.b);
            }
        });
    }

    public final void LJIIJJI() throws JSONException {
        C1253220ibl.g.LJIJ(LIZLLL());
        C1252670ias c1252670ias = C1252670ias.f3109m;
        Application applicationLIZLLL = LIZLLL();
        synchronized (c1252670ias) {
            if (C1252670ias.l) {
                Logger logger = Logger.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("double call init() with: app = ");
                sb.append(applicationLIZLLL);
                logger.i("BizLaunchModeInfoHandler", StringBuilderCache.release(sb));
            } else {
                C1252670ias.l = true;
                Logger logger2 = Logger.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init() called with: app = ");
                sb2.append(applicationLIZLLL);
                logger2.i("BizLaunchModeInfoHandler", StringBuilderCache.release(sb2));
                if (!C1253790icg.LIZIZ.LIZIZ() && LJIIJJI.LJ().LJIILL().LIZ) {
                    C1252670ias.LJIIZILJ(C1252690iau.LIZ);
                }
                C1250950iY6 c1250950iY6 = C1250950iY6.b;
                ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
                if (activityThreadCurrentActivityThread == null) {
                    logger2.e("ActivityThreadHHook", "got activityThread instance is null!");
                } else {
                    try {
                        Handler handler = (Handler) C1250930iY4.LIZIZ(activityThreadCurrentActivityThread, "mH");
                        if (handler == null) {
                            logger2.e("ActivityThreadHHook", "got activityThread.H instance is null!");
                        } else {
                            Field fieldLIZ = C1250930iY4.LIZ(handler.getClass(), "mCallback");
                            if (fieldLIZ == null) {
                                logger2.e("ActivityThreadHHook", "got activityThread.H.mCallback Field is null!");
                            } else {
                                fieldLIZ.setAccessible(true);
                                C1250950iY6.a = (Handler.Callback) fieldLIZ.get(handler);
                                fieldLIZ.set(handler, c1250950iY6);
                                logger2.i("ActivityThreadHHook", "success replace ActivityThread#H#mCallback");
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.launch_info.ActivityThreadHHook", "hookH", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger.LIZJ.e("ActivityThreadHHook", "error when replace ActivityThread#H#mCallback ", th);
                    }
                }
                applicationLIZLLL.registerActivityLifecycleCallbacks(c1252670ias);
                AbstractC1252760ib1 abstractC1252760ib1LIZ = C1250900iY1.LIZ();
                JSONObject jSONObject = new JSONObject();
                C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
                if (c1251120iYN != null) {
                    jSONObject.put("launch_component_class_name", c1251120iYN.LJII);
                    jSONObject.put("launch_component_type", c1251120iYN.LJIIIIZZ);
                    jSONObject.put("launch_mode", c1251120iYN.LIZ.LIZ);
                    jSONObject.put("referrer", c1251120iYN.LIZIZ);
                    jSONObject.put("open_url", c1251120iYN.LJ);
                    jSONObject.put("launch_info", c1251120iYN);
                }
                abstractC1252760ib1LIZ.LJJIII("biz_launch_mode_info_handler_init", jSONObject);
                TransmitHandler transmitHandler = C305600Brf.LIZ;
                C305600Brf.LIZ(new Runnable() { // from class: X.0iY7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<InterfaceC1252730iay> list = C1252670ias.a;
                        C1252670ias.i = false;
                    }
                }, 8000L);
            }
        }
        if (C1250900iY1.LIZ().LJIILL().LIZIZ) {
            C0HB9.LJI.LIZ(LIZLLL(), C1250900iY1.LIZ().LJIILL().LIZJ, C1250900iY1.LIZ().LJIILL().LJIIIIZZ);
        }
    }

    public final boolean LJIILJJIL(String str) {
        return LJ().LJFF().contains(str);
    }

    public final C1252820ib7 LJII(Activity activity) {
        String strLJ;
        C1252790ib4 c1252790ib4LJI = LJI();
        if (c1252790ib4LJI != null) {
            strLJ = c1252790ib4LJI.LIZJ(activity);
        } else {
            strLJ = C1250890iY0.LJ(activity.getIntent());
        }
        return C1252660iar.LIZJ(strLJ);
    }

    public final boolean LJIILIIL(Activity activity) {
        String name = activity.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "activity::class.java.name");
        return LJIILJJIL(name);
    }

    public final C1252820ib7 LJIIIIZZ(Intent intent) {
        C1252790ib4 c1252790ib4LJI = LJI();
        if (c1252790ib4LJI != null && c1252790ib4LJI.LJFF) {
            Logger logger = Logger.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRoutePageStack() called with: intent = ");
            sb.append(intent);
            sb.append(", route session not in intent when open subThread mode, use getRoutePageStack(activity: Activity) instead");
            logger.w("RouteMonitorManager", StringBuilderCache.release(sb), new Throwable());
        }
        return C1252660iar.LIZJ(C1250890iY0.LJ(intent));
    }

    public final String LJIIIZ(Intent intent) {
        C1252790ib4 c1252790ib4LJI = LJI();
        if (c1252790ib4LJI != null && c1252790ib4LJI.LJFF) {
            Logger logger = Logger.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRouteSession() called with: intent = ");
            sb.append(intent);
            sb.append(", route session not in intent when open subThread mode, use getRouteSession(activity: Activity) instead");
            logger.w("RouteMonitorManager", StringBuilderCache.release(sb), new Throwable());
        }
        return C1250890iY0.LJ(intent);
    }

    public final void LJIJ(final String str) {
        C1252790ib4 c1252790ib4LJI;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeSucceedEnd() called with: routeSession = ");
        sb.append(str);
        sb.append(", inited=");
        sb.append(LIZLLL);
        logger.i("RouteMonitorManager", StringBuilderCache.release(sb));
        if (LJIILL() && (c1252790ib4LJI = LJI()) != null) {
            c1252790ib4LJI.LIZIZ(new Runnable() { // from class: X.0ibh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(str);
                    if (c1252820ib7LIZJ != null) {
                        c1252820ib7LIZJ.LJFF();
                    }
                }
            });
        }
    }

    public static void LIZJ(Application application, HostAbilityImpl hostAbilityImpl) {
        Logger.LIZJ.getClass();
        C1255330ifA c1255330ifA = Logger.LIZIZ;
        KProperty[] kPropertyArr = Logger.LIZ;
        c1255330ifA.b = Boolean.FALSE;
        RouteMonitorManager routeMonitorManager = LJIIJJI;
        routeMonitorManager.getClass();
        C1255330ifA c1255330ifA2 = LJFF;
        KProperty[] kPropertyArr2 = LIZJ;
        c1255330ifA2.b = application;
        LJI.b = hostAbilityImpl;
        String strLIZ = C440000H7b.LIZ(routeMonitorManager.LIZLLL());
        if (strLIZ == null) {
            strLIZ = "";
        }
        LJIIJ.b = strLIZ;
    }

    public final void LIZ(final String str, final C958940ax7 c958940ax7) {
        C1252790ib4 c1252790ib4LJI;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addCustomStage() called with: routeSession = ");
        sb.append(str);
        sb.append(", stageData = ");
        sb.append(c958940ax7);
        sb.append(", inited=");
        sb.append(LIZLLL);
        logger.i("RouteMonitorManager", StringBuilderCache.release(sb));
        if (LJIILL() && (c1252790ib4LJI = LJI()) != null) {
            c1252790ib4LJI.LIZIZ(new Runnable() { // from class: X.0ibg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(str);
                    if (c1252820ib7LIZJ != null) {
                        c1252820ib7LIZJ.LIZ(c958940ax7);
                    }
                }
            });
        }
    }

    public final void LIZIZ(final String str, final Map<String, ? extends Object> map) {
        C1252790ib4 c1252790ib4LJI;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addRouteExtraData() called with: routeSession = ");
        sb.append(str);
        sb.append(", extraData = ");
        sb.append(map);
        sb.append(", inited=");
        sb.append(LIZLLL);
        logger.i("RouteMonitorManager", StringBuilderCache.release(sb));
        if (LJIILL() && (c1252790ib4LJI = LJI()) != null) {
            c1252790ib4LJI.LIZIZ(new Runnable() { // from class: X.0iYl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(str);
                    if (c1252820ib7LIZJ != null) {
                        c1252820ib7LIZJ.LJI(map);
                    }
                }
            });
        }
    }

    public static void LJIILLIIL(RouteMonitorManager routeMonitorManager, String str, JSONObject jSONObject) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        routeMonitorManager.getClass();
        BizEventDataRecorder bizEventDataRecorder = BizEventDataRecorder.LJ;
        final C1253500icD c1253500icD = new C1253500icD(str, jSONObject, jCurrentTimeMillis);
        if (bizEventDataRecorder.LIZLLL().LIZ) {
            if (bizEventDataRecorder.LIZLLL().LJ.get(c1253500icD.LIZ) != null) {
                LinkedList<C1253500icD> linkedList = BizEventDataRecorder.LIZLLL;
                synchronized (linkedList) {
                    if (!linkedList.isEmpty() && linkedList.size() >= bizEventDataRecorder.LIZLLL().LIZIZ) {
                        linkedList.removeLast();
                    }
                    linkedList.addFirst(c1253500icD);
                }
                bizEventDataRecorder.LIZIZ(new InterfaceC1251260iYb<InterfaceC1253410ic4>() { // from class: X.0ic3
                    @Override // X.InterfaceC1251260iYb
                    public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                        ((InterfaceC1253410ic4) interfaceC454280Hkt).LJIILIIL(c1253500icD);
                    }
                });
            }
        }
    }

    public final void LJIIZILJ(final int i, final String str, final String str2) {
        C1252790ib4 c1252790ib4LJI;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeErrorEnd() called with: routeSession = ");
        sb.append(str);
        sb.append(", errorCode = ");
        sb.append(i);
        sb.append(", errorMsg = ");
        sb.append(str2);
        sb.append(", inited=");
        sb.append(LIZLLL);
        logger.i("RouteMonitorManager", StringBuilderCache.release(sb));
        if (LJIILL() && (c1252790ib4LJI = LJI()) != null) {
            c1252790ib4LJI.LIZIZ(new Runnable() { // from class: X.0ibK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(str);
                    if (c1252820ib7LIZJ != null) {
                        int i2 = i;
                        String str3 = str2;
                        c1252820ib7LIZJ.LJIIIIZZ = i2;
                        c1252820ib7LIZJ.LJIIIZ = str3;
                        c1252820ib7LIZJ.LJIL(RouteResult.FAIL_BUSINESS_ERROR);
                        c1252820ib7LIZJ.LJIJJ(true);
                    }
                }
            });
        }
    }
}
