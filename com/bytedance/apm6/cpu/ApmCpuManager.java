package com.bytedance.apm6.cpu;

import X.AbstractRunnableC1267520iyp;
import X.C0HTA;
import X.C1267510iyo;
import X.C1270200j39;
import X.C1281950jM6;
import X.C1281970jM8;
import X.C1282060jMH;
import X.C1282330jMi;
import X.C1282480jMx;
import X.C1282550jN4;
import X.C1282570jN6;
import X.C1282580jN7;
import X.C1282750jNO;
import X.C1282760jNP;
import X.C1282940jNh;
import X.C199978136f;
import X.C199979136g;
import X.C437200GyR;
import X.InterfaceC1276120jCh;
import X.InterfaceC1282770jNQ;
import X.InterfaceC1282780jNR;
import X.InterfaceC1282790jNS;
import X.InterfaceC1282800jNT;
import X.InterfaceC199983136k;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.apm6.cpu.collect.CpuCacheItem;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes21.dex */
public class ApmCpuManager {
    public static boolean isEnableCpuMerge;
    public static VersionCode sVersion = VersionCode.V2;
    public static volatile ApmCpuManager singleton;
    public InterfaceC199983136k mRequest;
    public CopyOnWriteArraySet<String> mSceneSet = new CopyOnWriteArraySet<>();
    public InterfaceC1276120jCh mStat;
    public InterfaceC1282770jNQ mStatNew;

    public enum VersionCode {
        V1,
        V2
    }

    public CopyOnWriteArraySet<String> getCpuSceneSet() {
        return this.mSceneSet;
    }

    public double getCpuRate() {
        return C1282570jN6.LIZ.LIZ;
    }

    public double getCpuSpeed() {
        return C1282570jN6.LIZ.LIZIZ;
    }

    public C437200GyR getCurrentCpuRate() {
        return getCurrentCpuRateNew();
    }

    public long getLastCpuExceptionTimestamp() {
        return C1282480jMx.LIZ.LJ;
    }

    public static boolean isPowerOpt() {
        if (sVersion != VersionCode.V1) {
            return true;
        }
        return false;
    }

    public void tmpStartExceptionDetect() {
        C1282550jN4 c1282550jN4 = C1282480jMx.LIZ;
        synchronized (c1282550jN4) {
            c1282550jN4.LJFF = true;
        }
    }

    public static ApmCpuManager getInstance() {
        if (singleton == null) {
            synchronized (ApmCpuManager.class) {
                if (singleton == null) {
                    singleton = new ApmCpuManager();
                }
            }
        }
        return singleton;
    }

    public String getCpuSceneString() {
        String strLIZ = ListUtils.LIZ(this.mSceneSet.toArray());
        if (!TextUtils.isEmpty(strLIZ)) {
            return strLIZ;
        }
        return "";
    }

    public void stopExceptionDetectNoStack() {
        if (ApmContext.isInitFinish()) {
            C1282550jN4 c1282550jN4 = C1282480jMx.LIZ;
            synchronized (c1282550jN4) {
                if (c1282550jN4.LIZ && !c1282550jN4.LIZLLL) {
                    c1282550jN4.LIZ = false;
                    c1282550jN4.LIZIZ.LIZIZ();
                }
            }
        }
    }

    public Pair<Long, LinkedList<C1270200j39>> getExceptionThreadList() {
        C1282580jN7 c1282580jN7 = C1282570jN6.LIZ;
        if (((AbstractCollection) c1282580jN7.LIZLLL.second).isEmpty()) {
            return c1282580jN7.LIZLLL;
        }
        return new Pair<>(c1282580jN7.LIZLLL.first, new LinkedList((Collection) c1282580jN7.LIZLLL.second));
    }

    public Pair<Long, LinkedList<C1270200j39>> getThreadList() {
        C1282580jN7 c1282580jN7 = C1282570jN6.LIZ;
        if (((AbstractCollection) c1282580jN7.LIZJ.second).isEmpty()) {
            return c1282580jN7.LIZJ;
        }
        return new Pair<>(c1282580jN7.LIZJ.first, new LinkedList((Collection) c1282580jN7.LIZJ.second));
    }

    public void startExceptionDetectNoStack() {
        C1282330jMi c1282330jMi;
        if (ApmContext.isInitFinish()) {
            C1282550jN4 c1282550jN4 = C1282480jMx.LIZ;
            synchronized (c1282550jN4) {
                if (!c1282550jN4.LIZ && (c1282330jMi = c1282550jN4.LIZJ) != null) {
                    c1282550jN4.LIZ = true;
                    c1282550jN4.LIZLLL = false;
                    c1282550jN4.LIZIZ.LIZ(c1282330jMi);
                }
            }
        }
    }

    public void stopWatsonCpuMonitor() {
        if (isEnableCpuMerge && this.mStatNew != null && this.mRequest != null) {
            C199978136f c199978136fLIZJ = C199978136f.LIZJ(ApmContext.getContext().getApplicationContext());
            InterfaceC199983136k interfaceC199983136k = this.mRequest;
            synchronized (c199978136fLIZJ) {
                if (interfaceC199983136k != null) {
                    if (((HashMap) c199978136fLIZJ.LIZIZ).containsKey(interfaceC199983136k)) {
                        ((HashMap) c199978136fLIZJ.LIZIZ).remove(interfaceC199983136k);
                        c199978136fLIZJ.LJI();
                    }
                }
            }
        }
    }

    public C437200GyR getCurrentCpuRateNew() throws InterruptedException {
        double d;
        C437200GyR c437200GyR = new C437200GyR();
        try {
            int cpuCoreNum = CommonMonitorUtil.getCpuCoreNum();
            if (cpuCoreNum <= 0) {
                return c437200GyR;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jDumpAppCPUTime = PerfMonitorManager.getInstance().dumpAppCPUTime();
            long jDumpTotalCPUTimeByTimeInStat = PerfMonitorManager.getInstance().dumpTotalCPUTimeByTimeInStat(cpuCoreNum);
            try {
                Thread.sleep(360L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.cpu5.ApmCpuManager", "getCurrentCpuRateNew", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
            long jDumpAppCPUTime2 = PerfMonitorManager.getInstance().dumpAppCPUTime();
            long jDumpTotalCPUTimeByTimeInStat2 = PerfMonitorManager.getInstance().dumpTotalCPUTimeByTimeInStat(cpuCoreNum) - jDumpTotalCPUTimeByTimeInStat;
            if (jDumpTotalCPUTimeByTimeInStat2 > 0) {
                d = (jDumpAppCPUTime2 - jDumpAppCPUTime) / jDumpTotalCPUTimeByTimeInStat2;
            } else {
                d = -1.0d;
            }
            c437200GyR.LIZ = d;
            c437200GyR.LIZIZ = (((jDumpAppCPUTime2 - jDumpAppCPUTime) * 1000.0d) / (System.currentTimeMillis() - jCurrentTimeMillis)) / CommonMonitorUtil.getScClkTck(100L);
            return c437200GyR;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm6.cpu5.ApmCpuManager", "getCurrentCpuRateNew", "java/lang/Exception", ProfileManager.VERSION);
            return c437200GyR;
        }
    }

    public C437200GyR getCurrentWatsonCpuRate() {
        double dLJIIIZ;
        double dLJIIL;
        C199979136g result;
        C437200GyR c437200GyR = new C437200GyR();
        C199979136g c199979136g = null;
        if (isEnableCpuMerge) {
            InterfaceC1282770jNQ interfaceC1282770jNQ = this.mStatNew;
            if (interfaceC1282770jNQ == null || this.mStat == null || (result = interfaceC1282770jNQ.getResult()) == null) {
                return null;
            }
            c437200GyR.LIZIZ = toFixedDecimals(result.LIZLLL);
            c437200GyR.LIZ = toFixedDecimals(result.LIZJ);
            c199979136g = result;
            dLJIIIZ = c199979136g.LIZLLL;
        } else {
            InterfaceC1276120jCh interfaceC1276120jCh = this.mStat;
            if (interfaceC1276120jCh == null) {
                return null;
            }
            interfaceC1276120jCh.LJIIJJI();
            c437200GyR.LIZIZ = this.mStat.LJIIIZ();
            c437200GyR.LIZ = this.mStat.LJIIL();
            dLJIIIZ = this.mStat.LJIIIZ();
        }
        c437200GyR.LIZIZ = toFixedDecimals(dLJIIIZ);
        if (c199979136g == null) {
            dLJIIL = this.mStat.LJIIL();
        } else {
            dLJIIL = c199979136g.LIZJ;
        }
        c437200GyR.LIZ = toFixedDecimals(dLJIIL);
        return c437200GyR;
    }

    public static void setCpuMergeOpt(boolean z) {
        isEnableCpuMerge = z;
    }

    public static void setVersion(VersionCode versionCode) {
        sVersion = versionCode;
    }

    public void setCpuDataListener(InterfaceC1282780jNR interfaceC1282780jNR) {
        C1282940jNh.LIZ.LJFF = interfaceC1282780jNR;
    }

    public void setCpuExceptionFilter(InterfaceC1282790jNS interfaceC1282790jNS) {
        C1282480jMx.LIZ.getClass();
    }

    public void setExceptionListener(InterfaceC1282800jNT interfaceC1282800jNT) {
        C1282480jMx.LIZ.getClass();
    }

    private double toFixedDecimals(double d) {
        return Math.round(d * 1000.0d) / 1000.0d;
    }

    public void startScene(String str) {
        this.mSceneSet.add(str);
        C0HTA.LIZ().LIZ.add(str);
    }

    public void stopScene(String str) {
        this.mSceneSet.remove(str);
        C0HTA.LIZ().LIZ.remove(str);
    }

    public void startUsageDetect(String str) {
        synchronized (C1282750jNO.class) {
            C1282760jNP c1282760jNP = new C1282760jNP();
            c1282760jNP.LIZ = System.currentTimeMillis();
            c1282760jNP.LIZIZ = PerfMonitorManager.getInstance().dumpAppCPUTime();
            c1282760jNP.LIZJ = PerfMonitorManager.getInstance().dumpTotalCPUTimeByTimeInStat(CommonMonitorUtil.getCpuCoreNum());
            ((HashMap) C1282750jNO.LIZ).put(str, c1282760jNP);
        }
    }

    public void startWatsonCpuMonitor(final int i) {
        if (isEnableCpuMerge) {
            if (this.mStatNew == null) {
                C1281950jM6 c1281950jM6LIZ = C1282060jMH.LIZ(ApmContext.getContext().getApplicationContext());
                c1281950jM6LIZ.start();
                this.mStat = c1281950jM6LIZ;
                this.mRequest = new InterfaceC199983136k() { // from class: X.136b
                    @Override // X.InterfaceC199983136k
                    public final void LIZ(C199979136g c199979136g) {
                    }

                    @Override // X.InterfaceC199983136k
                    public final C199975136c getConfig() {
                        C136X c136x = new C136X(i * 1000, false);
                        c136x.LIZJ = true;
                        c136x.LIZLLL = true;
                        return c136x.LIZ();
                    }
                };
            }
            this.mStatNew = C199978136f.LIZJ(ApmContext.getContext().getApplicationContext()).LIZ(this.mRequest);
            return;
        }
        InterfaceC1276120jCh interfaceC1276120jCh = this.mStat;
        if (interfaceC1276120jCh == null) {
            C1281970jM8 c1281970jM8 = new C1281970jM8();
            c1281970jM8.LIZJ = true;
            C1281950jM6 c1281950jM6LIZIZ = C1282060jMH.LIZIZ(ApmContext.getContext().getApplicationContext(), c1281970jM8);
            c1281950jM6LIZIZ.start();
            this.mStat = c1281950jM6LIZIZ;
            return;
        }
        interfaceC1276120jCh.LJIIJJI();
    }

    public void stopUsageDetect(final String str, final boolean z) {
        final double d;
        synchronized (C1282750jNO.class) {
            Map<String, C1282760jNP> map = C1282750jNO.LIZ;
            C1282760jNP c1282760jNP = (C1282760jNP) ((HashMap) map).get(str);
            if (c1282760jNP == null) {
                return;
            }
            if (c1282760jNP.LIZIZ < 0 && c1282760jNP.LIZJ < 0) {
                return;
            }
            long jDumpAppCPUTime = PerfMonitorManager.getInstance().dumpAppCPUTime();
            long jDumpTotalCPUTimeByTimeInStat = PerfMonitorManager.getInstance().dumpTotalCPUTimeByTimeInStat(CommonMonitorUtil.getCpuCoreNum()) - c1282760jNP.LIZJ;
            if (jDumpTotalCPUTimeByTimeInStat > 0) {
                d = (jDumpAppCPUTime - c1282760jNP.LIZIZ) / jDumpTotalCPUTimeByTimeInStat;
            } else {
                d = -1.0d;
            }
            final double dCurrentTimeMillis = (((jDumpAppCPUTime - c1282760jNP.LIZIZ) * 1000.0d) / (System.currentTimeMillis() - c1282760jNP.LIZ)) / CommonMonitorUtil.getScClkTck(100L);
            ((HashMap) map).remove(str);
            C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LJ(new AbstractRunnableC1267520iyp() { // from class: X.0jNa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CpuCacheItem.CpuDataType cpuDataType;
                    if (!z) {
                        cpuDataType = CpuCacheItem.CpuDataType.FRONT;
                    } else {
                        cpuDataType = CpuCacheItem.CpuDataType.BACK;
                    }
                    C1282860jNZ c1282860jNZ = new C1282860jNZ(cpuDataType, str, d, 0.0d, dCurrentTimeMillis, 0.0d, null);
                    c1282860jNZ.LJIIIIZZ = C20161313ns.LIZJ(ApmContext.getContext());
                    c1282860jNZ.LJIIIZ = false;
                    if (C1282750jNO.LIZJ) {
                        C1283930jPI.LIZ(c1282860jNZ);
                    } else {
                        ((LinkedList) C1282750jNO.LIZIZ).add(c1282860jNZ);
                    }
                }
            });
        }
    }
}
