package com.bytedance.timonbase.scene;

import X.C02H4;
import X.C0H7S;
import X.C0IV6;
import X.C0IV8;
import X.C0IV9;
import X.C0IVA;
import X.C1243360iLr;
import X.C1243400iLv;
import X.C1243720iMR;
import X.C1244610iNs;
import X.C1244620iNt;
import X.C1244630iNu;
import X.C492350JCk;
import X.C832860Wf3;
import X.InterfaceC833580WgD;
import android.app.ActivityManager;
import android.app.Application;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMMetric;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScenesDetector {
    public static boolean LIZ;
    public static int LIZIZ;
    public static boolean LIZJ;
    public static Function0<Boolean> LIZLLL;
    public static Function0<Boolean> LJ;
    public static Function0<Boolean> LJFF;
    public static InterfaceC833580WgD LJI;
    public static AppSilenceReferee LJII;
    public static Function0<Boolean> LJIIIIZZ;
    public static SensesUpdateBroadcastReceiver LJIIIZ;
    public static long LJIIJJI;
    public static long LJIIL;
    public static int LJIILIIL;
    public static final ScenesDetector LJIILJJIL = new ScenesDetector();
    public static final List<C1243400iLv> LJIIJ = new CopyOnWriteArrayList();

    public static void LJIILL() {
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(366));
    }

    public static boolean LJIIIZ() {
        C1244610iNs c1244610iNs;
        if (!TMEnv.LIZIZ || (c1244610iNs = C1244620iNt.LIZ) == null || !c1244610iNs.LJII()) {
            return false;
        }
        return true;
    }

    public static long LIZ() {
        if (LJIIIZ()) {
            if (!C1244630iNu.LIZIZ(null)) {
                return 0L;
            }
            return System.currentTimeMillis() - C1244630iNu.LIZ().c;
        }
        InterfaceC833580WgD interfaceC833580WgD = LJI;
        if (interfaceC833580WgD == null || interfaceC833580WgD.LIZIZ() == 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - interfaceC833580WgD.LIZIZ();
    }

    public static long LIZJ() {
        if (TMEnv.LIZLLL) {
            if (LJII == null) {
                return 0L;
            }
        } else {
            C1244610iNs c1244610iNs = C1244620iNt.LIZ;
            if (c1244610iNs == null || !c1244610iNs.LJIIIZ()) {
                return 0L;
            }
        }
        if (LJII != null) {
            return SystemClock.elapsedRealtime() - C832860Wf3.LIZ;
        }
        C1243720iMR.LIZJ("ScenesDetector", "静默检测模块未完成初始化");
        return 0L;
    }

    public static boolean LJI() {
        Boolean boolInvoke;
        if (LJIIIZ()) {
            return Boolean.valueOf(C0IV8.LIZ).booleanValue();
        }
        Function0<Boolean> function0 = LIZLLL;
        if (function0 != null && (boolInvoke = function0.invoke()) != null) {
            return boolInvoke.booleanValue();
        }
        C1243720iMR.LIZJ("ScenesDetector", "未注册隐私协议");
        return true;
    }

    public static boolean LJII() {
        long jLIZJ;
        if (LJIIIZ()) {
            HashMap<Integer, String> map = C1244630iNu.LIZ;
            C1244610iNs c1244610iNs = C1244620iNt.LIZ;
            if (c1244610iNs != null) {
                jLIZJ = c1244610iNs.LIZJ();
            } else {
                jLIZJ = 0;
            }
            return C1244630iNu.LIZIZ(Long.valueOf(jLIZJ));
        }
        InterfaceC833580WgD interfaceC833580WgD = LJI;
        if (interfaceC833580WgD != null) {
            return interfaceC833580WgD.isAppBackground();
        }
        return false;
    }

    public static boolean LJIIIIZZ() {
        Boolean boolInvoke;
        if (LJIIIZ()) {
            return Boolean.valueOf(C0IV6.LIZ).booleanValue();
        }
        Function0<Boolean> function0 = LJ;
        if (function0 != null && (boolInvoke = function0.invoke()) != null) {
            return boolInvoke.booleanValue();
        }
        C1243720iMR.LIZJ("ScenesDetector", "未注册基础模式");
        return false;
    }

    public static boolean LJIIJ() {
        if (TMEnv.LIZLLL) {
            if (LJII == null) {
                return false;
            }
        } else {
            C1244610iNs c1244610iNs = C1244620iNt.LIZ;
            if (c1244610iNs == null || !c1244610iNs.LJIIIZ()) {
                return false;
            }
        }
        AppSilenceReferee appSilenceReferee = LJII;
        if (appSilenceReferee != null) {
            if ((SystemClock.elapsedRealtime() - C832860Wf3.LIZ) - appSilenceReferee.LIZIZ < 0) {
                return false;
            }
            return true;
        }
        C1243720iMR.LIZJ("ScenesDetector", "静默检测模块未完成初始化");
        return false;
    }

    public static boolean LJIIJJI() {
        Boolean boolInvoke;
        if (LJIIIZ()) {
            return Boolean.valueOf(C0IV9.LIZ).booleanValue();
        }
        Function0<Boolean> function0 = LJFF;
        if (function0 != null && (boolInvoke = function0.invoke()) != null) {
            return boolInvoke.booleanValue();
        }
        C1243720iMR.LIZJ("ScenesDetector", "未注册青少年模式");
        return false;
    }

    public static int LIZLLL() {
        AppSilenceReferee appSilenceReferee = LJII;
        if (appSilenceReferee == null) {
            return 0;
        }
        int i = 3;
        if (SystemClock.elapsedRealtime() - C832860Wf3.LIZ < appSilenceReferee.LIZ.get(3).longValue()) {
            i = 2;
            if (SystemClock.elapsedRealtime() - C832860Wf3.LIZ < appSilenceReferee.LIZ.get(2).longValue()) {
                if (SystemClock.elapsedRealtime() - C832860Wf3.LIZ < appSilenceReferee.LIZ.get(1).longValue()) {
                    return 0;
                }
                return 1;
            }
        }
        return i;
    }

    public static void LJIILIIL(int i) {
        LIZIZ = i;
        Iterator it = ((CopyOnWriteArrayList) LJIIJ).iterator();
        while (it.hasNext()) {
            ((C1243400iLv) it.next()).LIZIZ(i);
        }
    }

    public final void LJIIL(Application application) {
        if (LIZ) {
            return;
        }
        LIZ = true;
        LJIIJJI = SystemClock.elapsedRealtime();
        LJIILIIL(LIZIZ(this, false, false, false, false, true, 31));
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LJ(30000L, AFLambdaS325S0000000_27.get$arr$(364));
        if (LJI == null) {
            boolean z = TMEnv.LIZ;
            LJI = new C02H4(application);
        }
        InterfaceC833580WgD interfaceC833580WgD = LJI;
        if (interfaceC833580WgD != null) {
            interfaceC833580WgD.LIZ(AFLambdaS385S0000000_27.get$arr$(28));
        }
    }

    public final void LJIILJJIL(Application application) {
        long jLJIIJ;
        LJIIL(application);
        if (TMEnv.LIZLLL) {
            if (C1243360iLr.LIZ("scene_config.silent_mode", false)) {
                LJII = new AppSilenceReferee(C1243360iLr.LIZIZ());
            }
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS858S0100000_27(application, NitaOptAB.OPEN_ALL));
        } else {
            C1244610iNs c1244610iNsLIZ = C1244620iNt.LIZ();
            if (c1244610iNsLIZ != null) {
                C1244620iNt.LIZ = c1244610iNsLIZ;
            }
            C1244610iNs c1244610iNs = C1244620iNt.LIZ;
            if (c1244610iNs != null && c1244610iNs.LJIIIZ()) {
                C1244610iNs c1244610iNs2 = C1244620iNt.LIZ;
                if (c1244610iNs2 != null) {
                    jLJIIJ = c1244610iNs2.LJIIJ();
                } else {
                    jLJIIJ = 600000;
                }
                LJII = new AppSilenceReferee(jLJIIJ);
            }
        }
        Lazy lazy2 = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(application, 128));
    }

    public static void LJFF(Application application) {
        boolean zLIZLLL;
        List<ActivityManager.AppTask> appTasks;
        boolean z;
        List listLIZIZ;
        if (LJIIIZ()) {
            C1244610iNs c1244610iNs = C1244620iNt.LIZ;
            if (c1244610iNs != null) {
                zLIZLLL = c1244610iNs.LIZLLL();
            } else {
                zLIZLLL = false;
            }
            if (!C0H7S.LIZ.get()) {
                synchronized (C0H7S.LIZIZ) {
                    Object systemService = application.getSystemService("activity");
                    Object obj = null;
                    if (!(systemService instanceof ActivityManager)) {
                        systemService = null;
                    }
                    ActivityManager activityManager = (ActivityManager) systemService;
                    if (zLIZLLL) {
                        if (activityManager != null && (listLIZIZ = C0H7S.LIZIZ(activityManager)) != null) {
                            Iterator it = listLIZIZ.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                                String[] strArr = runningAppProcessInfo.pkgList;
                                Intrinsics.checkExpressionValueIsNotNull(strArr, "it.pkgList");
                                if (ArraysKt___ArraysKt.contains(strArr, application.getPackageName()) && C0H7S.LIZ(runningAppProcessInfo) <= 100) {
                                    obj = next;
                                    break;
                                }
                            }
                            if (((ActivityManager.RunningAppProcessInfo) obj) != null) {
                                z = true;
                            }
                        }
                        z = false;
                    } else {
                        if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
                            Iterator<T> it2 = appTasks.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next2 = it2.next();
                                ActivityManager.AppTask it3 = (ActivityManager.AppTask) next2;
                                Intrinsics.checkExpressionValueIsNotNull(it3, "it");
                                if (it3.getTaskInfo().baseActivity != null) {
                                    obj = next2;
                                    break;
                                }
                            }
                            if (((ActivityManager.AppTask) obj) != null) {
                                z = true;
                            }
                        }
                        z = false;
                    }
                    application.registerActivityLifecycleCallbacks(C1244630iNu.LJ);
                    C492350JCk.LIZIZ(application, z);
                    C0H7S.LIZ.set(true);
                }
            }
            LJIIIZ = new SensesUpdateBroadcastReceiver(application);
            if (application.getApplicationInfo().targetSdkVersion >= 34 && Build.VERSION.SDK_INT >= 34) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, LJIIIZ, new IntentFilter("com.bytedance.timon.base.APP_SENSE_UPDATE_ACTION"), 4);
            } else {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, LJIIIZ, new IntentFilter("com.bytedance.timon.base.APP_SENSE_UPDATE_ACTION"));
            }
            Function0<Boolean> function0 = LIZLLL;
            if (function0 != null) {
                boolean zBooleanValue = function0.invoke().booleanValue();
                C0IVA c0iva = SensesUpdateBroadcastReceiver.LIZJ;
                Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                c0iva.getClass();
                C0IVA.LIZ(0, boolValueOf);
            }
            Function0<Boolean> function02 = LJFF;
            if (function02 != null) {
                boolean zBooleanValue2 = function02.invoke().booleanValue();
                C0IVA c0iva2 = SensesUpdateBroadcastReceiver.LIZJ;
                Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
                c0iva2.getClass();
                C0IVA.LIZ(1, boolValueOf2);
            }
            Function0<Boolean> function03 = LJ;
            if (function03 != null) {
                boolean zBooleanValue3 = function03.invoke().booleanValue();
                C0IVA c0iva3 = SensesUpdateBroadcastReceiver.LIZJ;
                Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
                c0iva3.getClass();
                C0IVA.LIZ(2, boolValueOf3);
            }
            Function0<Boolean> function04 = LJIIIIZZ;
            if (function04 != null) {
                boolean zBooleanValue4 = function04.invoke().booleanValue();
                C0IVA c0iva4 = SensesUpdateBroadcastReceiver.LIZJ;
                Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
                c0iva4.getClass();
                C0IVA.LIZ(4, boolValueOf4);
            }
        }
    }

    public static void LJ(int i, String str) {
        C1244610iNs c1244610iNsLIZ = null;
        if (TMEnv.LIZLLL) {
            LJII = null;
        } else {
            C1244610iNs c1244610iNs = C1244620iNt.LIZ;
            if (c1244610iNs != null) {
                c1244610iNsLIZ = C1244610iNs.LIZ(c1244610iNs, false);
            }
            C1244620iNt.LIZ = c1244610iNsLIZ;
        }
        TMMetric.LJFF(i, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(com.bytedance.timonbase.scene.ScenesDetector r9, boolean r10, boolean r11, boolean r12, boolean r13, boolean r14, int r15) {
        /*
            r0 = r15 & 1
            r8 = 0
            r6 = 30000(0x7530, double:1.4822E-319)
            if (r0 == 0) goto La9
            r9.getClass()
            boolean r0 = LJII()
            if (r0 == 0) goto La9
            long r1 = LIZ()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 < 0) goto La9
            r5 = 1
        L19:
            r0 = r15 & 2
            if (r0 == 0) goto L24
            r9.getClass()
            boolean r10 = LJI()
        L24:
            r0 = r15 & 4
            if (r0 == 0) goto L2f
            r9.getClass()
            boolean r11 = LJIIIIZZ()
        L2f:
            r0 = r15 & 8
            if (r0 == 0) goto L45
            r9.getClass()
            boolean r0 = com.bytedance.timonbase.TMEnv.LJIJI
            if (r0 == 0) goto La4
            boolean r0 = com.bytedance.timonbase.scene.ScenesDetector.LIZJ
            if (r0 == 0) goto La2
            boolean r0 = LJIIJJI()
            if (r0 == 0) goto La2
            r12 = 1
        L45:
            r0 = r15 & 16
            if (r0 == 0) goto L60
            r9.getClass()
            long r3 = com.bytedance.timonbase.scene.ScenesDetector.LJIIL
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto La0
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r0 = com.bytedance.timonbase.scene.ScenesDetector.LJIIL
            long r2 = r2 - r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto La0
            r13 = 1
        L60:
            r0 = r15 & 32
            if (r0 == 0) goto L73
            r9.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r0 = com.bytedance.timonbase.scene.ScenesDetector.LJIIJJI
            long r2 = r2 - r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto L9e
            r14 = 1
        L73:
            r9.getClass()
            if (r5 == 0) goto L9c
            r0 = 16
        L7a:
            r1 = r0 | 1
            if (r10 == 0) goto L9a
            r0 = 0
        L7f:
            r1 = r1 | r0
            if (r11 == 0) goto L98
            r0 = 4
        L83:
            r1 = r1 | r0
            if (r12 == 0) goto L96
            r0 = 8
        L88:
            r1 = r1 | r0
            if (r13 == 0) goto L94
            r0 = 64
        L8d:
            r1 = r1 | r0
            if (r14 == 0) goto L92
            r8 = 32
        L92:
            r1 = r1 | r8
            return r1
        L94:
            r0 = 0
            goto L8d
        L96:
            r0 = 0
            goto L88
        L98:
            r0 = 0
            goto L83
        L9a:
            r0 = 2
            goto L7f
        L9c:
            r0 = 0
            goto L7a
        L9e:
            r14 = 0
            goto L73
        La0:
            r13 = 0
            goto L60
        La2:
            r12 = 0
            goto L45
        La4:
            boolean r12 = LJIIJJI()
            goto L45
        La9:
            r5 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timonbase.scene.ScenesDetector.LIZIZ(com.bytedance.timonbase.scene.ScenesDetector, boolean, boolean, boolean, boolean, boolean, int):int");
    }
}
