package com.bytedance.scalpel.simplelaunch;

import X.C0ITO;
import X.C1273260j85;
import X.C1273890j96;
import X.C1273910j98;
import X.C1274590jAE;
import X.C1274600jAF;
import X.InterfaceC1273030j7i;
import X.InterfaceC1274610jAG;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS363S0100000_27;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.protos.LaunchStepInfo;
import com.bytedance.scalpel.protos.TimeInfo;
import java.io.File;
import java.io.FileWriter;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class SimpleLaunchMonitor implements InterfaceC1273030j7i {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static InterfaceC1274610jAG LJI;
    public static LaunchPerfCollector LJIIIIZZ;
    public static final Function0<Unit> LJIIJJI;
    public static final SimpleLaunchMonitor LIZ = new SimpleLaunchMonitor();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(250));
    public static final Function0<Unit> LJIIIZ = AFLambdaS325S0000000_27.get$arr$(248);
    public static final Function0<Unit> LJIIJ = AFLambdaS325S0000000_27.get$arr$(246);

    public static C1274590jAE LJI() {
        return (C1274590jAE) LJII.getValue();
    }

    @Override // X.InterfaceC1273030j7i
    public final void LIZ() {
        if (!LIZIZ) {
            return;
        }
        LIZLLL = true;
        QmiHandler.removeCallbacks2(C0ITO.LIZ.LIZ(), new ARunnableS363S0100000_27(LJIIJ, 19));
    }

    @Override // X.InterfaceC1273030j7i
    public final void LIZIZ() {
        if (!LIZIZ) {
            return;
        }
        C0ITO.LIZ.LIZ().post(new ARunnableS155S0000000_27(4));
    }

    @Override // X.InterfaceC1273030j7i
    public final void LIZLLL() {
        if (!LIZIZ) {
            return;
        }
        LIZJ = true;
        QmiHandler.removeCallbacks2(C0ITO.LIZ.LIZ(), new ARunnableS363S0100000_27(LJIIIZ, 17));
    }

    static {
        AFLambdaS325S0000000_27.get$arr$(247);
        LJIIJJI = AFLambdaS325S0000000_27.get$arr$(249);
    }

    @Override // X.InterfaceC1273030j7i
    public final void LJFF() {
        LaunchPerfCollector launchPerfCollector;
        if (!LIZIZ) {
            return;
        }
        C0ITO.LIZ.LIZ().post(new ARunnableS155S0000000_27(3));
        if (LJFF && (launchPerfCollector = LJIIIIZZ) != null) {
            launchPerfCollector.LIZ().LIZ = Long.valueOf(SystemClock.uptimeMillis());
        }
    }

    @Override // X.InterfaceC1273030j7i
    public final void LJ(String name) {
        LaunchPerfCollector launchPerfCollector;
        Intrinsics.checkNotNullParameter(name, "name");
        if (LJFF && LIZIZ && (launchPerfCollector = LJIIIIZZ) != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            LaunchStepInfo launchStepInfo = launchPerfCollector.LIZ().LIZLLL.LIZ().get(name);
            if (launchStepInfo != null) {
                launchStepInfo.timeInfo.endWallTime = Long.valueOf(jUptimeMillis);
                launchStepInfo.timeInfo.endCpuTime = Long.valueOf(jCurrentThreadTimeMillis);
            }
        }
    }

    @Override // X.InterfaceC1273030j7i
    public final void LIZJ(String name) {
        LaunchPerfCollector launchPerfCollector;
        Intrinsics.checkNotNullParameter(name, "name");
        if (LJFF && LIZIZ && (launchPerfCollector = LJIIIIZZ) != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            ConcurrentHashMap<String, LaunchStepInfo> concurrentHashMapLIZ = launchPerfCollector.LIZ().LIZLLL.LIZ();
            LaunchStepInfo.Builder builder = new LaunchStepInfo.Builder();
            builder.name = name;
            TimeInfo.Builder builder2 = new TimeInfo.Builder();
            builder2.start_wall_time = Long.valueOf(jUptimeMillis);
            builder2.start_cpu_time = Long.valueOf(jCurrentThreadTimeMillis);
            builder.time_info = builder2.build();
            LaunchStepInfo launchStepInfoBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(launchStepInfoBuild, "Builder().also { _launchStepBuilder ->\n                _launchStepBuilder.name = name\n                _launchStepBuilder.time_info = TimeInfo.Builder().also { _timeBuilder ->\n                    _timeBuilder.start_wall_time = upTime\n                    _timeBuilder.start_cpu_time = cpuTime\n                }.build()\n            }.build()");
            concurrentHashMapLIZ.put(name, launchStepInfoBuild);
        }
    }

    public static void LJII(boolean z) {
        int iIntValue;
        Integer numValueOf;
        File[] fileArrListFiles;
        if (LJ) {
            return;
        }
        InterfaceC1274610jAG interfaceC1274610jAG = LJI;
        if (interfaceC1274610jAG != null && interfaceC1274610jAG.LJIIIIZZ()) {
            LJI().getClass();
            C1274590jAE.LIZIZ();
            return;
        }
        LJI().getClass();
        if (C1274590jAE.LIZLLL()) {
            return;
        }
        LJ = true;
        SAppContext sAppContext = SAppContext.LIZ;
        sAppContext.isDebug();
        if (z) {
            InterfaceC1274610jAG interfaceC1274610jAG2 = LJI;
            if (interfaceC1274610jAG2 != null && interfaceC1274610jAG2.LIZIZ() && 1 != 0) {
                LJFF = true;
                LaunchPerfCollector launchPerfCollector = new LaunchPerfCollector();
                LJIIIIZZ = launchPerfCollector;
                PerfDataManager.LIZ(launchPerfCollector.LIZ);
                C1273890j96.LIZ.LIZ();
                C1273910j98 c1273910j98 = C1273890j96.LIZIZ;
                if (c1273910j98 != null) {
                    c1273910j98.LIZLLL(launchPerfCollector.LIZLLL);
                }
                PerfDataManager.LIZJ((C1274600jAF) launchPerfCollector.LJIIJ.getValue());
                C0ITO c0ito = C0ITO.LIZ;
                c0ito.LIZ().post((Runnable) launchPerfCollector.LJIIL.getValue());
                LaunchPerfCollector launchPerfCollector2 = LJIIIIZZ;
                if (launchPerfCollector2 != null) {
                    launchPerfCollector2.LJFF = 100L;
                    launchPerfCollector2.LJI = 3;
                    c0ito.LIZ().postDelayed((Runnable) launchPerfCollector2.LJII.getValue(), 0L);
                }
            }
            InterfaceC1274610jAG interfaceC1274610jAG3 = LJI;
            if (interfaceC1274610jAG3 != null && interfaceC1274610jAG3.LJI()) {
                C1274590jAE c1274590jAELJI = LJI();
                c1274590jAELJI.getClass();
                if (C1274590jAE.LIZLLL()) {
                    long jLaunchTime = sAppContext.launchTime();
                    String strLIZ = C1273260j85.LIZ();
                    if (strLIZ != null) {
                        File file = new File(strLIZ);
                        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                String path = file2.getPath();
                                Intrinsics.checkNotNullExpressionValue(path, "it.path");
                                if (!StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) String.valueOf(jLaunchTime), false, 2, (Object) null)) {
                                    C1274590jAE.LIZIZ();
                                    return;
                                }
                            }
                        }
                    }
                }
                C1274590jAE.LJ();
                try {
                    File fileLIZJ = C1274590jAE.LIZJ(true);
                    if (fileLIZJ != null) {
                        File file3 = new File(fileLIZJ, "scalpel_launch_status.txt");
                        boolean zExists = file3.exists();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append('\n');
                        String string = sb.toString();
                        FileWriter fileWriter = new FileWriter(file3, zExists);
                        try {
                            fileWriter.write(string);
                            CloseableKt.closeFinally(fileWriter, null);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.sca8.simplelaunch.SlowLauncherAutoStartManager", "recordErrorLaunchState", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                    CloseableKt.closeFinally(fileWriter, th);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                th = null;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sca8.simplelaunch.SlowLauncherAutoStartManager", "recordErrorLaunchState", "java/lang/Exception", ProfileManager.VERSION);
                    Intrinsics.stringPlus("recordErrorLaunchState ", e);
                    C1274590jAE.LJ();
                }
                C1274590jAE.LJ();
                try {
                    File fileLIZJ2 = C1274590jAE.LIZJ(true);
                    if (fileLIZJ2 == null) {
                        return;
                    }
                    int size = FilesKt__FileReadWriteKt.readLines$default(new File(fileLIZJ2, "scalpel_launch_status.txt"), null, 1, null).size();
                    InterfaceC1274610jAG interfaceC1274610jAG4 = c1274590jAELJI.LIZ;
                    if (interfaceC1274610jAG4 != null && (numValueOf = Integer.valueOf(interfaceC1274610jAG4.LIZJ())) != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 3;
                    }
                    if (size < iIntValue) {
                        return;
                    }
                    File file4 = new File(fileLIZJ2, "scalpel_launch_auto_open");
                    if (!file4.exists()) {
                        file4.createNewFile();
                    }
                    File file5 = new File(fileLIZJ2, "Jarvis_launch_auto_open");
                    if (!file5.exists()) {
                        file5.createNewFile();
                    }
                    C1274590jAE.LIZ();
                    C1274590jAE.LJ();
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sca8.simplelaunch.SlowLauncherAutoStartManager", "tryAutoStartLaunchProbe", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        LJI().getClass();
        C1274590jAE.LIZ();
    }
}
