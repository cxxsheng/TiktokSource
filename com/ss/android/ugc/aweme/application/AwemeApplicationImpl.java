package com.ss.android.ugc.aweme.application;

import X.AbstractC1259290ilY;
import X.C0I23;
import X.C0I25;
import X.C0ITO;
import X.C0WE2;
import X.C1239200iF9;
import X.C1258020ijV;
import X.C1258030ijW;
import X.C1258070ija;
import X.C1258090ijc;
import X.C1258110ije;
import X.C1258160ijj;
import X.C1258200ijn;
import X.C1258210ijo;
import X.C1258300ijx;
import X.C1258350ik2;
import X.C1258440ikB;
import X.C1258720ikd;
import X.C1258740ikf;
import X.C1258750ikg;
import X.C1258760ikh;
import X.C1259390ili;
import X.C1259950imc;
import X.C1260310inC;
import X.C1260360inH;
import X.C1260560inb;
import X.C1263510isM;
import X.C1267270iyQ;
import X.C1268010izc;
import X.C1272980j7d;
import X.C1275970jCS;
import X.C440030H7e;
import X.C442330HGa;
import X.C446120HUp;
import X.C459400Ht9;
import X.C464070I1q;
import X.C467990IGs;
import X.C564210Lxo;
import X.C857680Xdz;
import X.C970003jz;
import X.C997103oM;
import X.CallableC439430H4w;
import X.ComponentCallbacksC446030HUg;
import X.InterfaceC1239690iFw;
import X.InterfaceC1258170ijk;
import X.InterfaceC1258250ijs;
import X.InterfaceC1258320ijz;
import X.InterfaceC1273120j7r;
import X.InterfaceC1277160jEN;
import X.InterfaceC439440H4x;
import X.InterfaceC824000WDz;
import X.InterfaceC833560WgB;
import X.RunnableC1239190iF8;
import X.RunnableC1258730ike;
import Y.AObjectS318S0100000_27;
import Y.ARunnableS155S0000000_27;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.hook.window.AppWindows;
import com.bytedance.android.hook.window.HookWindowHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jarvis.base.monitor.MonitorConfig;
import com.bytedance.jarvis.core.Jarvis;
import com.bytedance.jarvis.core.config.PackedMonitorConfig;
import com.bytedance.jarvis.core.scene.monitor.ANRRiskMonitorConfig;
import com.bytedance.jarvis.scene.VideoPlayMonitorConfig;
import com.bytedance.jarvis.trace.stack.SamplingMonitorConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.common.view.FloatingWindowManager;
import com.bytedance.oscar.core.SpearCollector;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.module.manager.TaskManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.bytedance.ttnet.config.AppConfig;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.experiment.EnableFrescoLazyExperiment;
import com.ss.android.ugc.aweme.experiment.OscarInitOptExp;
import com.ss.android.ugc.aweme.experiment.ResourceOptExp;
import com.ss.android.ugc.aweme.experiment.TokenResolverInitOptExp;
import com.ss.android.ugc.aweme.fastbot.FastbotActivityMonitor$reportPageInfo$1;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jarvis.settings.JarvisConfig;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.experiment.RunnableSessionExperiment;
import com.ss.android.ugc.aweme.lego.preload.LegoPreloadManager;
import com.ss.android.ugc.aweme.lego.tracer.ReportHelper;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import com.ss.android.ugc.aweme.legoImp.task.FrescoPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.PreNitaViewRunnable;
import com.ss.android.ugc.aweme.legoImp.task.TrimMemoryTask;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.ScalpelInitializer;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelAppContext;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelNetworkContext;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.nunki.FamiliarStoryTaskDegradeAB;
import com.ss.android.ugc.aweme.oscar.OscarInitLauncher;
import com.ss.android.ugc.aweme.qmi.QmiBootMessageOptV1;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.playerkit.radar.trace.TraceDumpManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class AwemeApplicationImpl extends C464070I1q {
    public static long LJIILIIL;
    public final Application LIZ;
    public final C0I25 LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final long LJ;
    public InterfaceC1239690iFw LJIIIIZZ;
    public RunnableC1239190iF8 LJIIIZ;
    public InterfaceC1258170ijk LJIIJ;
    public WeakReference<Resources> LJIIJJI;
    public final ComponentCallbacksC446030HUg LJIIL = new ComponentCallbacks() { // from class: X.0HUg
        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            this.a.LJIIJJI = null;
            InterfaceC439440H4x interfaceC439440H4x = C1275970jCS.LIZ;
            Task.callInBackground(CallableC439430H4w.a);
        }
    };
    public final long LJFF = SystemClock.uptimeMillis();
    public final long LJI = System.nanoTime();
    public final long LJII = System.currentTimeMillis();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04ad  */
    /* JADX WARN: Type inference failed for: r2v29, types: [com.bytedance.keva.Keva] */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0I2j] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.content.Context r21) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.application.AwemeApplicationImpl.LJ(android.content.Context):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x053a  */
    /* JADX WARN: Type inference failed for: r3v220, types: [X.02Eu, java.lang.Object] */
    @Override // X.C464070I1q, X.C0I22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void attachBaseContext(final android.content.Context r25) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2110
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.application.AwemeApplicationImpl.attachBaseContext(android.content.Context):void");
    }

    @Override // X.C464070I1q, X.C0I22
    public final void onCreate() {
        if (this.LIZJ || this.LIZLLL) {
            return;
        }
        RunnableSessionExperiment runnableSessionExperiment = RunnableSessionExperiment.INSTANCE;
        if (runnableSessionExperiment.getEnableAppSchedule()) {
            NimbleWorker.sessionStart("_AppSession_");
        }
        Lego lego = Lego.INSTANCE;
        lego.setStageCheckPoint(-40);
        LegoPreloadManager.handlePreload("application_oncreate");
        LJFF("AppOnCreate", this.LJIIIIZZ.onCreateTasks());
        lego.setStageCheckPoint(-20);
        LJFF("AppOnCreateAfter", this.LJIIIIZZ.onCreateAfterTasks());
        RunnableC1239190iF8 runnableC1239190iF8 = this.LJIIIZ;
        if (runnableC1239190iF8 != null) {
            runnableC1239190iF8.run();
            this.LJIIIZ = null;
        }
        lego.setStageCheckPoint(-10);
        LJFF("AppOnCreateEnd", this.LJIIIIZZ.onCreateEndTasks());
        InterfaceC439440H4x interfaceC439440H4x = C1275970jCS.LIZ;
        Task.callInBackground(CallableC439430H4w.a);
        ((Boolean) FamiliarStoryTaskDegradeAB.LIZ.getValue()).booleanValue();
        lego.setStageCheckPoint(0);
        this.LJIIJ.LIZLLL(this.LIZ);
        LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
        if (localTestApi != null) {
            localTestApi.initTweak();
        }
        if (runnableSessionExperiment.getEnableAppSchedule()) {
            NimbleWorker.sessionEnd();
        }
        ReportHelper.INSTANCE.setAppBootEnd();
    }

    @Override // X.C464070I1q, X.C0I22
    public final void LIZIZ() {
        SharedPreferences sharedPreferences;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (this.LIZJ || this.LIZLLL) {
            return;
        }
        AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(this, 1));
        this.LJIIJ.LIZ(this.LIZ);
        Lego.INSTANCE.setStageCheckPoint(-60);
        final boolean zIsMainProcess = ToolUtils.isMainProcess(this.LIZ);
        if (((Number) TokenResolverInitOptExp.LIZ.getValue()).intValue() == 1) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0ijf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1267270iyQ.LIZ(this.b.LIZ, zIsMainProcess);
                }
            });
        } else {
            C1267270iyQ.LIZ(this.LIZ, zIsMainProcess);
        }
        if (!BootMessageScheduler.LIZIZ) {
            BootMessageScheduler.LIZIZ = true;
            BootMessageScheduler.LIZJ = zIsMainProcess;
            if (zIsMainProcess) {
                if ((QmiBootMessageOptV1.LIZ() & 1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                BootMessageScheduler.LIZLLL = z;
                if ((QmiBootMessageOptV1.LIZ() & 2) == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                BootMessageScheduler.LJ = z2;
                int i = Build.VERSION.SDK_INT;
                if (i < 33 && i != 28) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                BootMessageScheduler.LJI = z3;
                if (z3) {
                    if ((QmiBootMessageOptV1.LIZ() & 4) == 4 && (QmiBootMessageOptV1.LIZ() & 8) == 8) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    BootMessageScheduler.LJFF = z5;
                } else {
                    if ((QmiBootMessageOptV1.LIZ() & 4) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    BootMessageScheduler.LJFF = z4;
                }
            }
        }
        if (EnableFrescoLazyExperiment.LIZ() != 0 && EnableFrescoLazyExperiment.LIZ() != 3 && EnableFrescoLazyExperiment.LIZ() != 4) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(C1239200iF9.LIZ());
            if (EnableFrescoLazyExperiment.LIZ() == 1) {
                arrayList.add(new FrescoPreloadTask());
            }
            arrayList.add(PreNitaViewRunnable.c);
            LJFF("AppFresco", arrayList);
        }
        if (zIsMainProcess && (((Number) OscarInitOptExp.LIZ.getValue()).intValue() != 1 || LocalTest.get().isOscarRun(this.LIZ))) {
            Application application = this.LIZ;
            C1258200ijn c1258200ijn = new C1258200ijn(this);
            String str = OscarInitLauncher.LIZ;
            Intrinsics.checkNotNullParameter(application, "application");
            Lazy lazy = OscarInitLauncher.LIZIZ;
            if (((Boolean) lazy.getValue()).booleanValue()) {
                Npth.addTag("caseai_inner_vision_automation_slardar_tag", AppContextManager.INSTANCE.getVersionName());
                DeviceRegisterManager.addOnDeviceConfigUpdateListener(OscarInitLauncher.LJIIIIZZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("privacy_policy_dialog_repo", 1).storeBoolean("disable_privacy_dialog", ((Boolean) lazy.getValue()).booleanValue());
                HookWindowHelper hookWindowHelper = HookWindowHelper.LIZ;
                AppWindows appWindowsLIZJ = HookWindowHelper.LIZJ();
                InterfaceC833560WgB interfaceC833560WgB = new InterfaceC833560WgB() { // from class: X.0Wg8
                    @Override // X.InterfaceC833560WgB
                    public final void LIZJ(Object viewRoot) {
                        Intrinsics.checkNotNullParameter(viewRoot, "viewRoot");
                        String str2 = OscarInitLauncher.LIZ;
                        com.bytedance.oscar.common.view.AppWindows.LJI.getClass();
                        com.bytedance.oscar.common.view.AppWindows.LJFF(viewRoot);
                    }

                    @Override // X.InterfaceC833560WgB
                    public final void LIZ(Object element) {
                        Intrinsics.checkNotNullParameter(element, "element");
                        String str2 = OscarInitLauncher.LIZ;
                        com.bytedance.oscar.common.view.AppWindows.LJI.getClass();
                        com.bytedance.oscar.common.view.AppWindows.LJI(element);
                        com.bytedance.oscar.common.view.AppWindows.LIZJ.remove(element);
                    }

                    @Override // X.InterfaceC833560WgB
                    public final void LIZLLL(Object element) {
                        Intrinsics.checkNotNullParameter(element, "element");
                        String str2 = OscarInitLauncher.LIZ;
                        com.bytedance.oscar.common.view.AppWindows.LJI.getClass();
                        com.bytedance.oscar.common.view.AppWindows.LIZJ.add(element);
                    }

                    @Override // X.InterfaceC833560WgB
                    public final void LIZIZ(int i2, Object element) {
                        Intrinsics.checkNotNullParameter(element, "element");
                        String str2 = OscarInitLauncher.LIZ;
                        com.bytedance.oscar.common.view.AppWindows.LJI.getClass();
                        com.bytedance.oscar.common.view.AppWindows.LIZJ.add(i2, element);
                    }
                };
                appWindowsLIZJ.getClass();
                appWindowsLIZJ.LJII = interfaceC833560WgB;
                HookWindowHelper.LJ(application);
                AtomicBoolean atomicBoolean = C857680Xdz.LIZ;
                C1268010izc c1268010izc = new C1268010izc();
                if (C440030H7e.LIZ(application)) {
                    LLog.LJIIIZ.getClass();
                    LLog.LIZ = true;
                    LLog.LIZIZ = application;
                    LLog.LJII(null, null);
                    C1258160ijj.LIZIZ.getClass();
                    C1258160ijj.LIZ = "https://caseai.bytedance.net";
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    try {
                        CmdManager.LJJI.getClass();
                        CmdManager.LJIIIIZZ = System.currentTimeMillis() / 1000.0d;
                        C857680Xdz.LJFF(application);
                        FloatingWindowManager.LIZJ.getClass();
                        Lazy lazy2 = FloatingWindowManager.LIZIZ;
                        KProperty[] kPropertyArr = FloatingWindowManager.LIZ;
                        application.registerActivityLifecycleCallbacks((C970003jz) lazy2.getValue());
                        SpearCollector.LIZLLL.getClass();
                        SpearCollector.LIZ();
                        CmdManager.LJIILJJIL = c1268010izc;
                        Lazy lazy3 = SpearCollector.LIZIZ;
                        KProperty[] kPropertyArr2 = SpearCollector.LIZ;
                        SpearCollector.LIZIZ((DirectorModuleApi) lazy3.getValue());
                        SpearCollector.LIZIZ((InterfaceC824000WDz) SpearCollector.LIZJ.getValue());
                        TaskManager.LJ.getClass();
                        TaskManager.LIZJ();
                        C857680Xdz.LIZJ(application);
                        CmdManager.LJI(c1268010izc.LJJII(), c1268010izc.LJJIIJZLJL());
                        C857680Xdz.LIZLLL(application);
                        Context context = C0WE2.LIZIZ;
                        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "oscar_sp_file", 0)) != null && sharedPreferences.getBoolean("caseaiRecord_record_kill_app", false)) {
                            C857680Xdz.LJ();
                        } else {
                            CmdManager.LJJI(application);
                        }
                        C857680Xdz.LIZ(application);
                        TreeMap<String, TreeSet<String>> treeMap = C1258440ikB.LIZ;
                        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0ikA
                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityPaused(Activity activity) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityResumed(Activity activity) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityStarted(Activity activity) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityStopped(Activity activity) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityDestroyed(Activity activity) {
                                if (activity instanceof AppCompatActivity) {
                                    FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                                    TreeMap<String, TreeSet<String>> treeMap2 = C1258440ikB.LIZ;
                                    supportFragmentManager.unregisterFragmentLifecycleCallbacks(C1258440ikB.LIZIZ);
                                } else {
                                    if (Build.VERSION.SDK_INT < 26) {
                                        return;
                                    }
                                    android.app.FragmentManager fragmentManager = activity.getFragmentManager();
                                    TreeMap<String, TreeSet<String>> treeMap3 = C1258440ikB.LIZ;
                                    fragmentManager.unregisterFragmentLifecycleCallbacks(C1258440ikB.LIZJ);
                                }
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity, Bundle bundle) {
                                if (activity instanceof AppCompatActivity) {
                                    ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(C1258440ikB.LIZIZ, true);
                                } else if (Build.VERSION.SDK_INT >= 26) {
                                    activity.getFragmentManager().registerFragmentLifecycleCallbacks(C1258440ikB.LIZJ, true);
                                }
                                TreeMap<String, TreeSet<String>> treeMap2 = C1258440ikB.LIZ;
                                String name = activity.getClass().getName();
                                Intrinsics.checkExpressionValueIsNotNull(name, "activity::class.java.name");
                                C1258440ikB.LIZ(name, null);
                            }
                        });
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.os.co.OscarInit", "st", "java/lang/Throwable", ProfileManager.VERSION);
                        LLog.LJIIIZ.getClass();
                        LLog.LJFF("OscarInit", th, "", new Object[0]);
                    }
                    LLog.LJIIIZ.getClass();
                    LLog.LJ("OscarInit", "oscar takes " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms to start monitors", new Object[0]);
                }
                KevaSpAopHook.getSharedPreferences(application, "stark_debug_settings", 0).edit().putBoolean("security_debug_tool", false).putInt("security_lynx_sign_verify_mode", 0).putInt("security_enable_lynx_jsb_auth", 0).commit();
                IPermissionKeeperBusinessService iPermissionKeeperBusinessServiceLIZ = PermissionKeeperBusinessService.LIZ();
                if (iPermissionKeeperBusinessServiceLIZ != null) {
                    LLog.LIZJ("OSCAR_OscarInitLauncher", "start to close scene location", new Object[0]);
                    iPermissionKeeperBusinessServiceLIZ.LJJIJ("scene_main");
                    iPermissionKeeperBusinessServiceLIZ.LJJIJ("scene_publish");
                    iPermissionKeeperBusinessServiceLIZ.LJJIJ("scene_shopping");
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "fe-storage", 0).storeString("visitedVideoHistory", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("b-box", 1).storeBoolean("b-box_open_state", false);
                ILocalTestDepend localTestDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getLocalTestDepend();
                if (localTestDepend != null) {
                    localTestDepend.recordMiniAppStartMode("host_process");
                }
                AppConfig.getInstance(c1258200ijn.LIZ.LIZ).setForceNotUseCronet(true);
            }
        }
        Application application2 = this.LIZ;
        Intrinsics.checkNotNullParameter(application2, "application");
        try {
            if (LocalTest.get().isFastbotRun(application2)) {
                String strLIZ = C446120HUp.LIZ(application2.getContentResolver());
                if (!TextUtils.isEmpty(strLIZ)) {
                    JSONObject jSONObject = new JSONObject(strLIZ);
                    String caseId = jSONObject.optString("bytest_case_id");
                    String caseVersion = jSONObject.optString("case_version");
                    if (!TextUtils.isEmpty(caseId) && !TextUtils.isEmpty(caseVersion)) {
                        TreeMap<String, TreeSet<String>> treeMap2 = C564210Lxo.LIZ;
                        Intrinsics.checkNotNull(caseId);
                        Intrinsics.checkNotNull(caseVersion);
                        Intrinsics.checkNotNullParameter(caseId, "caseId");
                        Intrinsics.checkNotNullParameter(caseVersion, "caseVersion");
                        C564210Lxo.LIZIZ = caseId;
                        C564210Lxo.LIZJ = caseVersion;
                        application2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0Lxn
                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                Intrinsics.checkNotNullParameter(outState, "outState");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityStarted(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityStopped(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityPaused(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                Map<Integer, Boolean> map = C564210Lxo.LIZLLL;
                                Object obj = ((LinkedHashMap) map).get(Integer.valueOf(activity.hashCode()));
                                Boolean bool = Boolean.TRUE;
                                if (!Intrinsics.areEqual(obj, bool)) {
                                    map.put(Integer.valueOf(activity.hashCode()), bool);
                                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FastbotActivityMonitor$reportPageInfo$1(null), 2, null);
                                }
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityResumed(final Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                Map<Integer, Handler> map = C564210Lxo.LJ;
                                Handler transmitHandler = (Handler) ((LinkedHashMap) map).get(Integer.valueOf(activity.hashCode()));
                                if (transmitHandler == null) {
                                    transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler, "FastbotActivityMonitor$registerActivityCallback$1_onActivityResumed_mainHandler");
                                    map.put(Integer.valueOf(activity.hashCode()), transmitHandler);
                                }
                                transmitHandler.postDelayed(new Runnable() { // from class: X.0LRg
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Map<Integer, Boolean> map2 = C564210Lxo.LIZLLL;
                                        Object obj = ((LinkedHashMap) map2).get(Integer.valueOf(activity.hashCode()));
                                        Boolean bool = Boolean.TRUE;
                                        if (!Intrinsics.areEqual(obj, bool)) {
                                            map2.put(Integer.valueOf(activity.hashCode()), bool);
                                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FastbotActivityMonitor$reportPageInfo$1(null), 2, null);
                                        }
                                    }
                                }, 30000L);
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityDestroyed(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                Map<Integer, Handler> map = C564210Lxo.LJ;
                                Handler handler = (Handler) ((LinkedHashMap) map).get(Integer.valueOf(activity.hashCode()));
                                if (handler != null) {
                                    QmiHandler.removeCallbacksAndMessages2(handler, null);
                                    map.remove(Integer.valueOf(activity.hashCode()));
                                }
                                Map<Integer, Boolean> map2 = C564210Lxo.LIZLLL;
                                if (((LinkedHashMap) map2).get(Integer.valueOf(activity.hashCode())) != null) {
                                    map2.remove(Integer.valueOf(activity.hashCode()));
                                }
                                if (activity instanceof AppCompatActivity) {
                                    ((FragmentActivity) activity).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(C564210Lxo.LJFF);
                                } else {
                                    if (Build.VERSION.SDK_INT < 26) {
                                        return;
                                    }
                                    activity.getFragmentManager().unregisterFragmentLifecycleCallbacks(C564210Lxo.LJI);
                                }
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                if (activity instanceof AppCompatActivity) {
                                    ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(C564210Lxo.LJFF, true);
                                } else if (Build.VERSION.SDK_INT >= 26) {
                                    activity.getFragmentManager().registerFragmentLifecycleCallbacks(C564210Lxo.LJI, true);
                                }
                                TreeMap<String, TreeSet<String>> treeMap3 = C564210Lxo.LIZ;
                                String name = activity.getClass().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                TreeMap<String, TreeSet<String>> treeMap4 = C564210Lxo.LIZ;
                                if (treeMap4.get(name) == null) {
                                    treeMap4.put(name, new TreeSet<>());
                                }
                            }
                        });
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fas22.fas23", "in", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJFF("AppOnCreateBefore", this.LJIIIIZZ.onCreateBeforeTasks());
    }

    public static boolean LJIIIIZZ(MonitorConfig monitorConfig) {
        if (monitorConfig != null && monitorConfig.isOpen()) {
            return true;
        }
        return false;
    }

    @Override // X.C464070I1q, X.C0I22
    public final String LIZ(String str) {
        Logger.debug();
        String curProcessName = ToolUtils.getCurProcessName(this.LIZ);
        if (!StringUtils.isEmpty(curProcessName) && !StringUtils.isEmpty(str)) {
            curProcessName.endsWith(":ad");
        }
        return str;
    }

    @Override // X.C464070I1q, X.C0I22
    public final void onTrimMemory(int i) {
        if (this.LIZJ || this.LIZLLL) {
            return;
        }
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new TrimMemoryTask(i));
        taskTransaction.commit();
    }

    public static C1258090ijc LJI(long j) {
        C1258110ije c1258110ije = new C1258110ije();
        c1258110ije.LIZJ = C459400Ht9.LJ();
        c1258110ije.LIZ = j;
        c1258110ije.LIZLLL = new C1260310inC(j);
        c1258110ije.LIZIZ = String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
        c1258110ije.LJ = new InterfaceC1258250ijs() { // from class: X.0ijr
        };
        if (C1258090ijc.LJFF == null) {
            C1258090ijc.LJFF = new C1258090ijc(c1258110ije);
        }
        return C1258090ijc.LJFF;
    }

    @Override // X.C464070I1q, X.C0I22
    public final Resources LIZJ(Resources resources) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        if (this.LIZJ || this.LIZLLL) {
            return resources;
        }
        WeakReference<Resources> weakReference = this.LJIIJJI;
        if (weakReference != null && weakReference.get() == resources) {
            return resources;
        }
        TiktokSkinHelper.supportResourceNightMode(resources);
        C1275970jCS.LIZIZ(this.LIZ, resources);
        if (((Boolean) ResourceOptExp.LIZ.getValue()).booleanValue()) {
            this.LJIIJJI = new WeakReference<>(resources);
        }
        return resources;
    }

    @Override // X.C464070I1q, X.C0I22
    public final void LIZLLL(Context context) {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZLLL("before_super_attach_base_context", false);
        if (Build.VERSION.SDK_INT <= 27) {
            context.getSystemService("clipboard");
        }
        this.LIZIZ.getClass();
        C1259390ili.LIZ = "disabled";
        AppContextManager.setHost("aweme.snssdk.com", "aweme.snssdk.com", "aweme.snssdk.com");
        this.LIZIZ.getClass();
        AppContextManager.setMainFunction("get_official_package");
        NetworkUtils.setShareCookieHost(".snssdk.com");
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        C1258020ijV.LIZ = 350501;
        Intrinsics.checkNotNull("35.5.0");
        C1258020ijV.LIZIZ = "35.5.0";
        C1258020ijV.LIZJ = false;
        C1258020ijV.LIZLLL = false;
        C1258020ijV.LJ = true;
        this.LIZIZ.getClass();
        C1258030ijW.LIZ = "";
        this.LIZIZ.getClass();
        C467990IGs c467990IGsLIZJ = C467990IGs.LIZJ(context);
        Boolean bool = Boolean.FALSE;
        Object objLIZLLL = c467990IGsLIZJ.LIZLLL("IS_MODEO");
        if (objLIZLLL instanceof Boolean) {
            bool = (Boolean) objLIZLLL;
        }
        bool.booleanValue();
        c1259950imc.LJI("before_super_attach_base_context", false);
    }

    public final void LJIIIZ(final boolean z) {
        int i;
        final JarvisConfig jarvisConfig = null;
        String string = KevaSpAopHook.getSharedPreferences(this.LIZ, "jarvis.settings.cprf", 0).getString("jarvis_perf_monitor", null);
        if (string != null) {
            try {
                JarvisConfig jarvisConfig2 = (JarvisConfig) new Gson().fromJson(string, JarvisConfig.class);
                if (jarvisConfig2 != null && jarvisConfig2.getSamplingMonitorConfig() != null && (((i = Build.VERSION.SDK_INT) == 31 || i == 32) && C442330HGa.LJIIIZ())) {
                    SamplingMonitorConfig samplingMonitorConfig = jarvisConfig2.getSamplingMonitorConfig();
                    samplingMonitorConfig.setNativeSamplingRate(0.0d);
                    samplingMonitorConfig.setNativeSamplingType(0);
                }
                jarvisConfig = jarvisConfig2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ja.set1.jar3", "gcacva", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.0ijg
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS155S0000000_27(69));
            }
        });
        if (jarvisConfig == null) {
            return;
        }
        try {
            if (new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ), "douyin.jarvis.rhea.enable").exists()) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ), "douyin.jarvis.rhea.enable"));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ja.set1.JarvisSafeMode", "disableJarvisOnNextBoot", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (jarvisConfig.isSliceMode()) {
                    AnrManager.getInstance().registerListener(new AnrListener() { // from class: X.0ijZ
                        public final TransmitHandler a;
                        public final ARunnableS155S0000000_27 b;

                        {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "AwemeApplicationImpl$2_<init>_handler");
                            this.a = transmitHandler;
                            this.b = new ARunnableS155S0000000_27(12);
                        }

                        @Override // com.bytedance.sysoptimizer.anr.AnrListener
                        public final void onAnrChange(boolean z2, int i2, AnrManager.AnrReason anrReason) throws Throwable {
                            if (z2) {
                                if (!Jarvis.LIZIZ()) {
                                    this.e.LJII(jarvisConfig, z);
                                } else {
                                    Jarvis.LJ();
                                    Npth.addTag("jarvisEnabled", "true");
                                }
                                QmiHandler.removeCallbacks2(this.a, this.b);
                                this.a.postDelayed(this.b, jarvisConfig.getSliceDurationMs());
                                return;
                            }
                            this.b.run();
                        }
                    });
                } else {
                    LJII(jarvisConfig, z);
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ja.set1.JarvisSafeMode", "isJarvisSafeInit", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJFF(String str, List list) {
        if (list != null && !list.isEmpty()) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction(str);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LegoComponent legoComponent = (LegoComponent) it.next();
                if (legoComponent == null) {
                    if ("local_test".equals(AppContextManager.INSTANCE.getChannel())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Commit LegoTask is null in ");
                        sb.append(str);
                        sb.append("!!");
                        throw new RuntimeException(StringBuilderCache.release(sb));
                    }
                } else {
                    transaction.add(legoComponent);
                }
            }
            transaction.commit();
        }
    }

    public final void LJII(JarvisConfig jarvisConfig, boolean z) {
        PackedMonitorConfig packedMonitorConfigPacked = jarvisConfig.packed();
        C1259950imc c1259950imc = C997103oM.LIZ;
        long j = c1259950imc.LJIIIIZZ;
        Npth.addTag("jarvisEnabled", "true");
        Jarvis.LIZJ(this.LIZ, packedMonitorConfigPacked, new C1260360inH(LJI(j)), ThreadPoolHelper.getDefaultExecutor(), new C1258350ik2(this, z), C1258210ijo.LIZIZ);
        Npth.addTag("jarvisInited", String.valueOf(Jarvis.LIZIZ()));
        HomepageComplexServiceImpl.LIZ().LJFF().LIZJ(new InterfaceC1277160jEN() { // from class: X.0ijq
            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }
        });
        c1259950imc.LJJII = new C1258070ija();
        if (LJIIIIZZ(packedMonitorConfigPacked.getAppStartMonitorConfig())) {
            C1258760ikh.k.LJIILL();
        }
        if (LJIIIIZZ(packedMonitorConfigPacked.getAnrMonitorConfig())) {
            C1258740ikf.j.LJIILL();
            C1272980j7d.LIZIZ(18);
        }
        if (LJIIIIZZ(packedMonitorConfigPacked.getFeedbackMonitorConfig())) {
            C1258750ikg.h.LJIILL();
        }
        if (C1260560inb.LJIIIZ.LIZ) {
            C1272980j7d.LIZIZ(2);
        }
        VideoPlayMonitorConfig videoPlayMonitorConfig = AbstractC1259290ilY.l;
        if (videoPlayMonitorConfig != null && videoPlayMonitorConfig.isOpen()) {
            boolean z2 = TraceDumpManager.LIZ;
            C1258300ijx service = new InterfaceC1258320ijz() { // from class: X.0ijx
            };
            Intrinsics.checkNotNullParameter(service, "service");
            TraceDumpManager.LIZLLL = service;
            TraceDumpManager.LIZ = true;
            C1272980j7d.LIZIZ(21);
        }
        if (LJIIIIZZ(packedMonitorConfigPacked.getJankFrameMonitorConfig())) {
            C1272980j7d.LIZIZ(22);
        }
        if (LJIIIIZZ(packedMonitorConfigPacked.getSpikeCPUTimeMonitorConfig())) {
            C1272980j7d.LIZIZ(23);
        }
        if (LJIIIIZZ(packedMonitorConfigPacked.getSpikeAllocationMonitorConfig())) {
            C1272980j7d.LIZIZ(24);
        }
        if (LJIIIIZZ(packedMonitorConfigPacked.getMainThreadSlowGCMonitorConfig())) {
            C1272980j7d.LIZIZ(25);
        }
        RunnableC1258730ike runnableC1258730ike = C1258720ikd.LIZ;
        if (LJIIIIZZ(packedMonitorConfigPacked.getAnrRiskMonitorConfig())) {
            AnrManager.getInstance().registerListener(new AnrListener() { // from class: X.0ijb
                @Override // com.bytedance.sysoptimizer.anr.AnrListener
                public final void onAnrChange(boolean z3, int i, AnrManager.AnrReason anrReason) {
                    ANRRiskMonitorConfig anrRiskMonitorConfig;
                    if (z3) {
                        RunnableC1258730ike runnableC1258730ike2 = C1258720ikd.LIZ;
                        PackedMonitorConfig packedMonitorConfig = Jarvis.LIZLLL;
                        if (packedMonitorConfig != null && (anrRiskMonitorConfig = packedMonitorConfig.getAnrRiskMonitorConfig()) != null && anrRiskMonitorConfig.getRiskLevelBegin() > 0 && i <= anrRiskMonitorConfig.getRiskLevelEnd() && i >= anrRiskMonitorConfig.getRiskLevelBegin()) {
                            if (i == anrRiskMonitorConfig.getRiskLevelEnd()) {
                                Handler handlerLIZ = C1258720ikd.LIZ();
                                RunnableC1258730ike runnableC1258730ike3 = C1258720ikd.LIZ;
                                QmiHandler.removeCallbacks2(handlerLIZ, runnableC1258730ike3);
                                C1258720ikd.LIZ().postDelayed(runnableC1258730ike3, 0);
                                return;
                            }
                            int riskLevelRaiseDelay = anrRiskMonitorConfig.getRiskLevelRaiseDelay();
                            Handler handlerLIZ2 = C1258720ikd.LIZ();
                            RunnableC1258730ike runnableC1258730ike4 = C1258720ikd.LIZ;
                            QmiHandler.removeCallbacks2(handlerLIZ2, runnableC1258730ike4);
                            C1258720ikd.LIZ().postDelayed(runnableC1258730ike4, riskLevelRaiseDelay);
                        }
                    }
                }
            });
        }
        Lazy lazy = ScalpelInitializer.LIZ;
        C1263510isM.LIZ((ScalpelAppContext) ScalpelInitializer.LIZJ.getValue(), (ScalpelNetworkContext) ScalpelInitializer.LIZLLL.getValue(), (InterfaceC1273120j7r) ScalpelInitializer.LJI.getValue());
        if (!C1272980j7d.LIZJ) {
            C1272980j7d.LIZJ = true;
            C0ITO.LIZ.LIZ().postDelayed(new ARunnableS155S0000000_27(83), 50000L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HUg] */
    public AwemeApplicationImpl(Application application, C0I23 c0i23, long j) {
        this.LIZ = application;
        this.LIZIZ = c0i23;
        this.LJ = j;
    }
}
