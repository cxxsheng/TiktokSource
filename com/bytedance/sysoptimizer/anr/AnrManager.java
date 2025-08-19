package com.bytedance.sysoptimizer.anr;

import X.C2336501GRh;
import X.C2336511GRi;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.SysOptimizer;
import com.bytedance.sysoptimizer.anr.utils.ActivityLeakCollect;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes48.dex */
public class AnrManager {
    public static volatile AnrManager instance = null;
    public static int sLooperWaitMs = 1000;
    public static int sProxyTimeMs = 8000;
    public Context mContext;
    public final CopyOnWriteArrayList<AnrListener> mAnrListeners = new CopyOnWriteArrayList<>();
    public C2336501GRh mProcessCpuTracer = new C2336501GRh();
    public boolean mEnableAnrReason = true;
    public float mCpuHighThreshold = 20.0f;
    public float mJavaMemHighThreshold = 50.0f;
    public float mIoHighThreshold = 20.0f;
    public float mMajFltHighThreshold = 100.0f;
    public int mLowMemThreshold = 800;
    public int mTotalPssThreshold = 2048;
    public int mblockGCTimeForSecondThreshold = CameraPositionSearchWaitTime.DEFAULT;
    public int mblockGCCountFor10SecondThreshold = 100;
    public int mFreedMBForSecondThreshold = 30;
    public ResourceUsage mLastUsage = new ResourceUsage();
    public GcUsage mLastGcUsage = new GcUsage();

    public class AnrReason {
        public Map<String, Integer> mActivityLeakMap = new HashMap();
        public int mAvailMemMB;
        public int mAverageMajFltForSecond;
        public float mBlockGCCountFor10Second;
        public float mBlockGCTimeForSecond;
        public float mCpuUsage;
        public float mFreedMBForSecond;
        public float mJavaMemUsage;
        public int mReason;
        public int mTotalMemMB;
        public int mTotalPss;
        public int mUsageJavaHeapKb;

        public String getReasonDescription(int i) {
            switch (i) {
                case 1:
                    return "REASON_JAVA_HEAP_HIGHT";
                case 2:
                    return "REASON_PSS_HIGHT";
                case 3:
                    return "REASON_CPU_HIGHT";
                case 4:
                    return "REASON_IO_HIGHT";
                case 5:
                    return "REASON_GC_HIGHT";
                case 6:
                    return "REASON_MAIN_THREAD_SLOW";
                case 7:
                    return "REASON_MAJFLT_HIGHT";
                case 8:
                    return "REASON_LOW_MEMORY";
                default:
                    return "REASON_UNKONW";
            }
        }

        public Map<String, Integer> getActivityLeakMap() {
            return this.mActivityLeakMap;
        }

        public int getAvailMemMB() {
            return this.mAvailMemMB;
        }

        public int getAverageMajFltForSecond() {
            return this.mAverageMajFltForSecond;
        }

        public float getBlockGCCountFor10Second() {
            return this.mBlockGCCountFor10Second;
        }

        public float getBlockGCTimeForSecond() {
            return this.mBlockGCTimeForSecond;
        }

        public float getCpuUsage() {
            return this.mCpuUsage;
        }

        public float getFreedMBForSecond() {
            return this.mFreedMBForSecond;
        }

        public float getJavaMemUsage() {
            return this.mJavaMemUsage;
        }

        public int getReason() {
            return this.mReason;
        }

        public int getTotalMemMB() {
            return this.mTotalMemMB;
        }

        public int getTotalPss() {
            return this.mTotalPss;
        }

        public int getUsageJavaHeapKb() {
            return this.mUsageJavaHeapKb;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnrReason{javaMemUsage=");
            sb.append(this.mJavaMemUsage);
            sb.append("%, mUsageJavaHeapKb=");
            sb.append(this.mUsageJavaHeapKb);
            sb.append("KB, averageMajFltForSecond=");
            sb.append(this.mAverageMajFltForSecond);
            sb.append(", availMem=");
            sb.append(this.mAvailMemMB);
            sb.append("MB, totalMem=");
            sb.append(this.mTotalMemMB);
            sb.append("MB, totalPss=");
            sb.append(this.mTotalPss);
            sb.append("MB, cpuUsage=");
            sb.append(this.mCpuUsage);
            sb.append("%, blockGCCountFor10Second=");
            sb.append(this.mBlockGCCountFor10Second);
            sb.append(", blockGCTimeForSecond=");
            sb.append(this.mBlockGCTimeForSecond);
            sb.append(", bytesFreedMBForSecond=");
            sb.append(this.mFreedMBForSecond);
            sb.append("MB, mReason=");
            sb.append(getReasonDescription(this.mReason));
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public void setActivityLeakMap(Map<String, Integer> map) {
            this.mActivityLeakMap = map;
        }

        public void setAvailMemMB(int i) {
            this.mAvailMemMB = i;
        }

        public void setAverageMajFltForSecond(int i) {
            this.mAverageMajFltForSecond = i;
        }

        public void setBlockGCCountFor10Second(float f) {
            this.mBlockGCCountFor10Second = f;
        }

        public void setBlockGCTimeForSecond(float f) {
            this.mBlockGCTimeForSecond = f;
        }

        public void setCpuUsage(float f) {
            this.mCpuUsage = f;
        }

        public void setFreedMBForSecond(float f) {
            this.mFreedMBForSecond = f;
        }

        public void setJavaMemUsage(float f) {
            this.mJavaMemUsage = f;
        }

        public void setReason(int i) {
            this.mReason = i;
        }

        public void setTotalMemMB(int i) {
            this.mTotalMemMB = i;
        }

        public void setTotalPss(int i) {
            this.mTotalPss = i;
        }

        public void setUsageJavaHeapKb(int i) {
            this.mUsageJavaHeapKb = i;
        }

        public AnrReason() {
        }
    }

    public static AnrManager getInstance() {
        if (instance == null) {
            synchronized (AnrMonitor.class) {
                if (instance == null) {
                    instance = new AnrManager();
                }
            }
        }
        return instance;
    }

    public AnrManager() {
        try {
            PerfMonitorManager.loadLibrary(null);
            this.mProcessCpuTracer.LIZJ();
            SysOptimizer.loadOptimizerLibrary(null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.anr1.AnrManager", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void setBlockGCCountFor10SecondThreshold(int i) {
        this.mblockGCCountFor10SecondThreshold = i;
    }

    public void setBlockGCTimeForSecondThreshold(int i) {
        this.mblockGCTimeForSecondThreshold = i;
    }

    public void setCpuHighThreshold(float f) {
        this.mCpuHighThreshold = f;
    }

    public void setEnableAnrReason(boolean z) {
        this.mEnableAnrReason = z;
    }

    public void setFreedMBForSecondThreshold(int i) {
        this.mFreedMBForSecondThreshold = i;
    }

    public void setIoHighThreshold(float f) {
        this.mIoHighThreshold = f;
    }

    public void setJavaMemHighThreshold(float f) {
        this.mJavaMemHighThreshold = f;
    }

    public void setLooperWaitMs(int i) {
        sLooperWaitMs = i;
    }

    public void setMajFltHighThreshold(float f) {
        this.mMajFltHighThreshold = f;
    }

    public void setProxyTimeMs(int i) {
        sProxyTimeMs = i;
    }

    public void setTotalPssThreshold(int i) {
        this.mTotalPssThreshold = i;
    }

    public void init(Application application) {
        this.mContext = application;
        ActivityLeakCollect.registerActivity(application);
    }

    private float getMemoryUseRate(AnrReason anrReason) {
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory();
        long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
        anrReason.setUsageJavaHeapKb((int) (jFreeMemory / 1024));
        return (jFreeMemory * 100.0f) / jMaxMemory;
    }

    private void readCpuData(AnrReason anrReason) {
        float fLIZIZ = this.mProcessCpuTracer.LIZIZ();
        anrReason.setCpuUsage(fLIZIZ);
        if (fLIZIZ > this.mCpuHighThreshold) {
            anrReason.setReason(3);
        }
    }

    public void unRegisterListener(AnrListener anrListener) {
        this.mAnrListeners.remove(anrListener);
        if (this.mAnrListeners.size() == 0) {
            AnrMonitor.getInstance().pauseThread();
        }
    }

    public static long getPssMemory(Context context) {
        if (context != null) {
            try {
                Debug.MemoryInfo memoryInfo = ((ActivityManager) context.getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0];
                return memoryInfo.dalvikPss + memoryInfo.nativePss + memoryInfo.otherPss + memoryInfo.getTotalSwappablePss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.anr1.AnrManager", "gpsmem2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return 0L;
            }
        }
        return 0L;
    }

    public void registerListener(AnrListener anrListener) {
        if (this.mAnrListeners.size() == 0) {
            AnrMonitor.getInstance().anrOptStart(sProxyTimeMs, sLooperWaitMs);
        }
        if (anrListener != null && !this.mAnrListeners.contains(anrListener)) {
            this.mAnrListeners.add(anrListener);
        }
    }

    private void readGcData(AnrReason anrReason) {
        GcUsage gcUsage = new GcUsage();
        Map<String, String> runtimeStats = Debug.getRuntimeStats();
        gcUsage.blockingGcCountTotal = readRunTimeStats(runtimeStats, "art.gc.blocking-gc-count");
        gcUsage.blockingGcTimeTotal = readRunTimeStats(runtimeStats, "art.gc.blocking-gc-time");
        gcUsage.gcCountTotal = readRunTimeStats(runtimeStats, "art.gc.gc-count");
        gcUsage.gcTimeTotal = readRunTimeStats(runtimeStats, "art.gc.gc-time");
        gcUsage.bytesAllocatedTotal = readRunTimeStats(runtimeStats, "art.gc.bytes-allocated");
        gcUsage.bytesFreedTotal = readRunTimeStats(runtimeStats, "art.gc.bytes-freed");
        gcUsage.blockingGcCountRateHistogram = readRunTimeStatsRateHistogram(runtimeStats, "art.gc.blocking-gc-count-rate-histogram");
        gcUsage.gcCountRateHistogram = readRunTimeStatsRateHistogram(runtimeStats, "art.gc.gc-count-rate-histogram");
        gcUsage.recordTimestamp = System.currentTimeMillis();
        anrReason.setBlockGCCountFor10Second(gcUsage.blockingGcCountRateHistogram);
        if (gcUsage.blockingGcCountRateHistogram > this.mblockGCCountFor10SecondThreshold) {
            anrReason.setReason(5);
        }
        long j = gcUsage.recordTimestamp;
        GcUsage gcUsage2 = this.mLastGcUsage;
        float f = (j - gcUsage2.recordTimestamp) / 1000.0f;
        float f2 = (((gcUsage.bytesFreedTotal - gcUsage2.bytesFreedTotal) / 1024) / 1024) / f;
        if (f2 >= 0.0f && f2 <= 512.0f) {
            anrReason.setFreedMBForSecond(f2);
        }
        anrReason.setBlockGCTimeForSecond((gcUsage.blockingGcTimeTotal - this.mLastGcUsage.blockingGcTimeTotal) / f);
        if (anrReason.getBlockGCTimeForSecond() > this.mblockGCTimeForSecondThreshold) {
            anrReason.setReason(5);
        }
        this.mLastGcUsage = gcUsage;
    }

    private void readMemData(AnrReason anrReason) {
        int i;
        float memoryUseRate = getMemoryUseRate(anrReason);
        anrReason.setJavaMemUsage(memoryUseRate);
        if (memoryUseRate > this.mJavaMemHighThreshold) {
            anrReason.setReason(1);
        }
        ResourceUsage resourceUsage = new ResourceUsage();
        resourceUsage.maxPss = getPssMemory(this.mContext);
        C2336511GRi c2336511GRi = this.mProcessCpuTracer.LJ;
        int i2 = -1;
        if (c2336511GRi == null) {
            i = -1;
        } else {
            i = c2336511GRi.LJIIJJI;
        }
        resourceUsage.minFlt = i;
        if (c2336511GRi != null) {
            i2 = c2336511GRi.LJIIL;
        }
        resourceUsage.majFlt = i2;
        resourceUsage.recordTimestamp = System.currentTimeMillis();
        int i3 = (int) (resourceUsage.maxPss / 1024);
        anrReason.setTotalPss(i3);
        if (i3 > this.mTotalPssThreshold) {
            anrReason.setReason(2);
        }
        getAvailablePhysicalMemory(this.mContext, anrReason);
        if (anrReason.getAvailMemMB() <= this.mLowMemThreshold) {
            anrReason.setReason(8);
        }
        long j = resourceUsage.recordTimestamp;
        int i4 = (int) ((resourceUsage.majFlt - this.mLastUsage.majFlt) / ((j - j) / 1000.0f));
        anrReason.setAverageMajFltForSecond(i4);
        if (i4 > this.mMajFltHighThreshold) {
            anrReason.setReason(7);
        }
        anrReason.setActivityLeakMap(ActivityLeakCollect.getLeaksGreaterThanOne());
        this.mLastUsage = resourceUsage;
    }

    private long readRunTimeStats(Map<String, String> map, String str) {
        if (map.containsKey(str)) {
            try {
                return Long.parseLong(map.get(str));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.anr1.AnrManager", "readRunTimeStats", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return 0L;
            }
        }
        return 0L;
    }

    public static void getAvailablePhysicalMemory(Context context, AnrReason anrReason) {
        if (context == null) {
            return;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        anrReason.setAvailMemMB((int) ((memoryInfo.availMem / 1024) / 1024));
        anrReason.setTotalMemMB((int) ((memoryInfo.totalMem / 1024) / 1024));
    }

    private int readRunTimeStatsRateHistogram(Map<String, String> map, String str) {
        if (!map.containsKey(str)) {
            return 0;
        }
        int i = 0;
        for (String str2 : map.get(str).split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String[] strArrSplit = str2.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length == 2) {
                try {
                    i += Integer.parseInt(strArrSplit[0]) * Integer.parseInt(strArrSplit[1]);
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.anr1.AnrManager", "readRunTimeStatsRateHistogram", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            }
        }
        return i;
    }

    public void onAnrChange(boolean z, int i) {
        AnrReason anrReason = new AnrReason();
        if (this.mEnableAnrReason) {
            try {
                this.mProcessCpuTracer.LIZLLL();
                readMemData(anrReason);
                readCpuData(anrReason);
                readGcData(anrReason);
                if (anrReason.getReason() == 0) {
                    anrReason.setReason(6);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.anr1.AnrManager", "onAnrChange", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        Iterator<AnrListener> it = this.mAnrListeners.iterator();
        while (it.hasNext()) {
            AnrListener next = it.next();
            if (next != null) {
                next.onAnrChange(z, i, anrReason);
            }
        }
    }
}
