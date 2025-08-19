package com.ss.android.ugc.aweme.im.monitor;

import O.O;
import X.C14TF;
import X.C14TG;
import X.C14TH;
import X.C1750190vXK;
import X.C1866710yZG;
import X.C20313214Tn;
import X.C20313714Ts;
import X.C20313914Tu;
import X.C20314014Tv;
import X.InterfaceC1276120jCh;
import X.InterfaceC788040Uox;
import X.RunnableC20312914Tk;
import X.RunnableC20313514Tq;
import android.os.SystemClock;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.im.abtest.IMCpuConfig;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorExp;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorSetting;
import com.ss.android.ugc.aweme.im.abtest.ImHighlyActiveUsersTagExp;
import com.ss.android.ugc.aweme.im.abtest.MonitorConfig;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class ImExceptionMonitor implements InterfaceC788040Uox {
    public static final LruCache<Long, Long> LIZIZ;
    public static final long LIZJ;
    public static final LruCache<Long, Long> LIZLLL;
    public static final long LJ;
    public static volatile long LJIIIZ;
    public static final String LJIIJ;
    public static final long LJIIJJI;
    public static volatile int LJIIL;
    public static final Lazy LJIILIIL;
    public static final Lazy LJIILJJIL;
    public static final Lazy LJIILL;
    public static volatile C14TH LJIILLIIL;
    public static volatile boolean LJIIZILJ;
    public static int LJIJ;
    public static final Lazy LJIJI;
    public static final Lazy LJIJJ;
    public static boolean LJIJJLI;
    public static final ImExceptionMonitor LIZ = new ImExceptionMonitor();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(363));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(364));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(419));
    public static volatile boolean LJIIIIZZ = true;

    @Override // X.InterfaceC788040Uox
    public final LruCache<Long, Long> LIZ() {
        return LIZLLL;
    }

    @Override // X.InterfaceC788040Uox
    public final LruCache<Long, Long> LIZLLL() {
        return LIZIZ;
    }

    @Override // X.InterfaceC788040Uox
    public final void LIZJ() {
        LJII(RunnableC20312914Tk.a);
    }

    @Override // X.InterfaceC788040Uox
    public final boolean LJFF() {
        return ImExceptionMonitorSetting.LJ();
    }

    @Override // X.InterfaceC788040Uox
    public final boolean LJI() {
        return ImExceptionMonitorSetting.LJFF();
    }

    public static InterfaceC1276120jCh LJIIJ() {
        return (InterfaceC1276120jCh) LJIJJ.getValue();
    }

    public static ImHandler LJIILLIIL() {
        return (ImHandler) LJI.getValue();
    }

    @Override // X.InterfaceC788040Uox
    public final List<String> LJIIIIZZ() {
        return ImExceptionMonitorSetting.LIZIZ().getPathList();
    }

    public static HashMap LJIIL() {
        HashMap map = new HashMap();
        map.put("im_user_tag", ImHighlyActiveUsersTagExp.LIZ.getValue());
        return map;
    }

    @Override // X.InterfaceC788040Uox
    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("im_user_tag", ImHighlyActiveUsersTagExp.LIZ.getValue());
        return jSONObject;
    }

    public static void LJIJI() {
        String str = (String) ImHighlyActiveUsersTagExp.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            HashMap map = new HashMap();
            map.putAll(LJIIL());
            map.put("session_id", LJIIJ);
            C1866710yZG.LJFF("im_app_launch", map);
        }
    }

    public static void LJIJJLI() {
        Lazy lazy = ImHighlyActiveUsersTagExp.LIZ;
        String str = (String) lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            String str2 = (String) lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(str2, "<get-value>(...)");
            Npth.addTag("im_user_tag", str2);
            IMModuleTag iMModuleTag = IMModuleTag.IM_EXCEPTION_MONITOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCrashImUserTag add tag key:im_user_tag, value:");
            sb.append(str2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        Npth.removeTag("im_user_tag");
        IMLog2.LJIIJ(IMModuleTag.IM_EXCEPTION_MONITOR, "updateCrashImUserTag remove tag key:im_user_tag", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C14TH LJIIJJI() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor.LJIIJJI():X.14TH");
    }

    public static C14TF LJIILIIL() {
        boolean z;
        long jLongValue;
        if (!ImExceptionMonitorSetting.LJFF()) {
            return new C14TF(0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long netTotalInternal = ImExceptionMonitorSetting.LIZIZ().getNetTotalInternal();
        long netTotalLimit = ImExceptionMonitorSetting.LIZIZ().getNetTotalLimit();
        long netQpsInternal = ImExceptionMonitorSetting.LIZIZ().getNetQpsInternal();
        long netQpsLimit = ImExceptionMonitorSetting.LIZIZ().getNetQpsLimit();
        long netQpsLevel = ImExceptionMonitorSetting.LIZIZ().getNetQpsLevel();
        long j = 0;
        long j2 = 0;
        for (Long l : LIZLLL.snapshot().keySet()) {
            LruCache<Long, Long> lruCache = LIZLLL;
            Long l2 = lruCache.get(l);
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            Intrinsics.checkNotNull(l);
            if (jCurrentTimeMillis - l.longValue() <= netTotalInternal) {
                j += jLongValue;
            }
            if (jCurrentTimeMillis - l.longValue() <= netQpsInternal && jLongValue >= netQpsLevel) {
                j2++;
            }
            if (jCurrentTimeMillis - l.longValue() > LJ) {
                lruCache.remove(l);
            }
        }
        if (j < netTotalLimit && j2 < netQpsLimit) {
            z = false;
        } else {
            z = true;
        }
        return new C14TF(z, j, j2);
    }

    public static C14TG LJIILL() {
        boolean z;
        long jLongValue;
        if (!ImExceptionMonitorSetting.LJ()) {
            return new C14TG(0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long msgTotalInternal = ImExceptionMonitorSetting.LIZ().getMsgTotalInternal();
        long msgTotalLimit = ImExceptionMonitorSetting.LIZ().getMsgTotalLimit();
        long msgQpsInternal = ImExceptionMonitorSetting.LIZ().getMsgQpsInternal();
        long msgQpsLimit = ImExceptionMonitorSetting.LIZ().getMsgQpsLimit();
        long msgQpsLevel = ImExceptionMonitorSetting.LIZ().getMsgQpsLevel();
        long j = 0;
        long j2 = 0;
        for (Long l : LIZIZ.snapshot().keySet()) {
            LruCache<Long, Long> lruCache = LIZIZ;
            Long l2 = lruCache.get(l);
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            Intrinsics.checkNotNull(l);
            if (jCurrentTimeMillis - l.longValue() <= msgTotalInternal) {
                j += jLongValue;
            }
            if (jCurrentTimeMillis - l.longValue() <= msgQpsInternal && jLongValue >= msgQpsLevel) {
                j2++;
            }
            if (jCurrentTimeMillis - l.longValue() > LIZJ) {
                lruCache.remove(l);
            }
        }
        if (j < msgTotalLimit && j2 < msgQpsLimit) {
            z = false;
        } else {
            z = true;
        }
        return new C14TG(z, j, j2);
    }

    public final void LJIJ() {
        if (!ImExceptionMonitorSetting.LIZLLL()) {
            return;
        }
        if (ImExceptionMonitorExp.LIZ() && (ImExceptionMonitorSetting.LIZJ().getEnable() & 1) == 1) {
            if (ImExceptionMonitorExp.LIZ() && (ImExceptionMonitorSetting.LIZJ().getEnable() & 1) == 1) {
                IMKevaConfig.Companion.getClass();
                CrashInfo imExceptionMonitorCrashInfo = C1750190vXK.LIZ().getImExceptionMonitorCrashInfo();
                if (imExceptionMonitorCrashInfo != null && imExceptionMonitorCrashInfo.getType() != null) {
                    HashMap map = new HashMap();
                    String type = imExceptionMonitorCrashInfo.getType();
                    String str = "";
                    if (type == null) {
                        type = "";
                    }
                    map.put("crash_type", type);
                    String imActiveState = imExceptionMonitorCrashInfo.getImActiveState();
                    if (imActiveState == null) {
                        imActiveState = "0";
                    }
                    map.put("im_active_state", imActiveState);
                    String pageScene = imExceptionMonitorCrashInfo.getPageScene();
                    if (pageScene == null) {
                        pageScene = "";
                    }
                    map.put("page_scene", pageScene);
                    String imUserTag = imExceptionMonitorCrashInfo.getImUserTag();
                    if (imUserTag != null) {
                        str = imUserTag;
                    }
                    map.put("im_user_tag", str);
                    LJII(new RunnableC20313514Tq(map, 1));
                    C1750190vXK.LIZ().eraseImExceptionMonitorCrashInfo();
                }
            }
            Npth.registerCrashCallback((C20313914Tu) LJIILIIL.getValue(), CrashType.ALL);
            Npth.registerOOMCallback((C20313714Ts) LJIILJJIL.getValue());
        }
        if (ImExceptionMonitorExp.LIZ() && (ImExceptionMonitorSetting.LIZJ().getEnable() & 2) == 2) {
            AnrManager.getInstance().registerListener((C20313214Tn) LJIILL.getValue());
        }
        LJIJI();
        LJIJJLI();
        LJII(new Runnable() { // from class: X.14Tt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                ImExceptionMonitor.LJIIJ().start();
            }
        });
        C20314014Tv.LIZ = true;
    }

    static {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LJIIJ = string;
        LJIIJJI = SystemClock.uptimeMillis();
        LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(361));
        LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(362));
        LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(360));
        if (ImExceptionMonitorSetting.LJ()) {
            long jMax = Math.max(ImExceptionMonitorSetting.LIZ().getMsgTotalInternal(), ImExceptionMonitorSetting.LIZ().getMsgQpsInternal());
            LIZJ = jMax;
            LIZIZ = new LruCache<>((int) Math.min(jMax, 3600L));
        } else {
            LIZJ = 1L;
            LIZIZ = new LruCache<>(1);
        }
        if (ImExceptionMonitorSetting.LJFF()) {
            long jMax2 = Math.max(ImExceptionMonitorSetting.LIZIZ().getNetTotalInternal(), ImExceptionMonitorSetting.LIZIZ().getNetQpsInternal());
            LJ = jMax2;
            LIZLLL = new LruCache<>((int) Math.min(jMax2, 3600L));
        } else {
            LJ = 1L;
            LIZLLL = new LruCache<>(1);
        }
        LJIILLIIL = new C14TH(0);
        LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(558));
        LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(559));
        LJIJJLI = true;
    }

    @Override // X.InterfaceC788040Uox
    public final void LJII(Runnable run) {
        Intrinsics.checkNotNullParameter(run, "run");
        if (Intrinsics.areEqual(LJFF.getValue(), ThreadMethodProxy.currentThread())) {
            run.run();
        } else {
            LJIILLIIL().post(run);
        }
    }

    public static void LJIIZILJ(CrashType crashType) {
        int iIntValue;
        if (LJIIZILJ) {
            return;
        }
        LJIIZILJ = true;
        if (LJIILLIIL.LIZ > 0) {
            Integer numValueOf = Integer.valueOf(LJIILLIIL.LIZ);
            CrashInfo crashInfo = new CrashInfo();
            crashInfo.setType(crashType.getName());
            crashInfo.setImActiveState(String.valueOf(numValueOf));
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            crashInfo.setPageScene(LJIILJJIL(iIntValue));
            String str = (String) ImHighlyActiveUsersTagExp.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
            crashInfo.setImUserTag(str);
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setImExceptionMonitorCrashInfo(crashInfo);
            IMModuleTag iMModuleTag = IMModuleTag.IM_EXCEPTION_MONITOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCrash type:");
            sb.append(crashType);
            sb.append(", currentImActiveState:");
            sb.append(LJIILLIIL);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
    }

    @Override // X.InterfaceC788040Uox
    public final String LJ(String str) {
        boolean z;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        try {
            int length = str.length();
            while (i < length && str.charAt(i) == '/') {
                i++;
            }
            return str.subSequence(i, length).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.mon.ImExceptionMonitor", "grea1pat", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.IM_EXCEPTION_MONITOR, O.C("getRealPath e:", e.getMessage()));
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIILJJIL(int r8) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor.LJIILJJIL(int):java.lang.String");
    }

    public final void LJIIIZ(String str) {
        IMCpuConfig imCpuConfig;
        double dDoubleValue;
        Map<String, Double> cpuUsagePageConfig;
        Double d;
        IMCpuConfig imCpuConfig2;
        double dDoubleValue2;
        Map<String, Double> cpuSpeedPageConfig;
        Double d2;
        Map<String, Double> cpuSpeedPageConfig2;
        Map<String, Double> cpuUsagePageConfig2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJIIJ().LJIIJJI();
        double dLJIIL = LJIIJ().LJIIL();
        double dLJIIIZ = LJIIJ().LJIIIZ();
        String pageScene = LJIIJJI().LIZJ;
        MonitorConfig monitorConfig = ImExceptionMonitorSetting.LIZ;
        Intrinsics.checkNotNullParameter(pageScene, "pageScene");
        IMCpuConfig imCpuConfig3 = ImExceptionMonitorSetting.LIZJ().getImCpuConfig();
        if ((imCpuConfig3 != null && (cpuUsagePageConfig2 = imCpuConfig3.getCpuUsagePageConfig()) != null && (d = cpuUsagePageConfig2.get(pageScene)) != null) || ((imCpuConfig = ImExceptionMonitorSetting.LIZJ().getImCpuConfig()) != null && (cpuUsagePageConfig = imCpuConfig.getCpuUsagePageConfig()) != null && (d = cpuUsagePageConfig.get("default")) != null)) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.26d;
        }
        IMCpuConfig imCpuConfig4 = ImExceptionMonitorSetting.LIZJ().getImCpuConfig();
        if ((imCpuConfig4 != null && (cpuSpeedPageConfig2 = imCpuConfig4.getCpuSpeedPageConfig()) != null && (d2 = cpuSpeedPageConfig2.get(pageScene)) != null) || ((imCpuConfig2 = ImExceptionMonitorSetting.LIZJ().getImCpuConfig()) != null && (cpuSpeedPageConfig = imCpuConfig2.getCpuSpeedPageConfig()) != null && (d2 = cpuSpeedPageConfig.get("default")) != null)) {
            dDoubleValue2 = d2.doubleValue();
        } else {
            dDoubleValue2 = 2.03d;
        }
        if (dLJIIL <= dDoubleValue && dLJIIIZ <= dDoubleValue2) {
            LJIJJLI = true;
        } else if (LJIJJLI) {
            HashMap map = new HashMap();
            map.put("cpu_usage", String.valueOf(dLJIIL));
            map.put("cpu_speed", String.valueOf(dLJIIIZ));
            LJII(new RunnableC20313514Tq(map, 4));
            LJIJJLI = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_EXCEPTION_MONITOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectCpuUsage cpuUsage:");
        sb.append(dLJIIL);
        sb.append(", cpuSpeed:");
        sb.append(dLJIIIZ);
        sb.append(", pageScene:");
        sb.append(pageScene);
        sb.append(", cost time:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(", scene:");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LJIJJ(final int i, final boolean z) {
        if (!ImExceptionMonitorSetting.LIZLLL()) {
            return;
        }
        LJII(new Runnable() { // from class: X.14TK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    ImExceptionMonitor.LJIILLIIL.LIZIZ = i;
                    C14TH c14th = ImExceptionMonitor.LJIILLIIL;
                    ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                    String strLJIILJJIL = ImExceptionMonitor.LJIILJJIL(i);
                    c14th.getClass();
                    Intrinsics.checkNotNullParameter(strLJIILJJIL, "<set-?>");
                    c14th.LIZJ = strLJIILJJIL;
                } else {
                    int i2 = ImExceptionMonitor.LJIILLIIL.LIZIZ;
                    int i3 = i;
                    if ((i2 & i3) == i3) {
                        ImExceptionMonitor.LJIILLIIL.LIZIZ -= i;
                    }
                }
                ImExceptionMonitor.LIZ.LJII(C14TJ.a);
            }
        });
    }
}
