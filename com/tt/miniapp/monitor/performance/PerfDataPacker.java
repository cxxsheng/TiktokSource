package com.tt.miniapp.monitor.performance;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.CommonEventHelper;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes4.dex */
public final class PerfDataPacker {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public BatteryInfoCache mBatteryInfoCache;
    public final LinkedList<PerformanceEntity.CpuInfo> mCpuInfoList;
    public final LinkedList<DialogShowEntity> mDialogInfoList;
    public final LinkedList<PerformanceEntity.FpsInfo> mFpsInfoList;
    public final LinkedList<PerformanceEntity.GpuInfo> mGpuInfoList;
    public final LinkedList<PerformanceEntity.MemoryInfo> mMemoryInfoList;
    public final PerfMonitor.MonitorConfig mMonitorConfig;
    public final PerformanceSettingEntity settingConfig;

    @JvmStatic
    public static final double keepTwoSignificantDigits(double d) {
        return Companion.keepTwoSignificantDigits(d);
    }

    public static final class BatteryInfoCache {
        public int count;
        public PerformanceEntity.BatteryInfo firstBatteryInfo;
        public PerformanceEntity.BatteryInfo lastBatteryInfo;
        public boolean maxBatteryLow;
        public int maxHealth;
        public int sumTemperature;
        public int sumVoltage;
        public int maxTemperature = Integer.MIN_VALUE;
        public int maxThermalStatus = -1;
        public int batteryStatus = -1;

        public final int getBatteryStatus() {
            return this.batteryStatus;
        }

        public final int getCount() {
            return this.count;
        }

        public final boolean getMaxBatteryLow() {
            return this.maxBatteryLow;
        }

        public final int getMaxHealth() {
            return this.maxHealth;
        }

        public final int getMaxTemperature() {
            return this.maxTemperature;
        }

        public final int getMaxThermalStatus() {
            return this.maxThermalStatus;
        }

        public final int getSumTemperature() {
            return this.sumTemperature;
        }

        public final int getSumVoltage() {
            return this.sumVoltage;
        }

        public final PerformanceEntity.BatteryInfo getFirstBatteryInfo() {
            PerformanceEntity.BatteryInfo batteryInfo = this.firstBatteryInfo;
            if (batteryInfo != null) {
                return batteryInfo;
            }
            Intrinsics.throwUninitializedPropertyAccessException("firstBatteryInfo");
            return null;
        }

        public final PerformanceEntity.BatteryInfo getLastBatteryInfo() {
            PerformanceEntity.BatteryInfo batteryInfo = this.lastBatteryInfo;
            if (batteryInfo != null) {
                return batteryInfo;
            }
            Intrinsics.throwUninitializedPropertyAccessException("lastBatteryInfo");
            return null;
        }

        public final void setBatteryStatus(int i) {
            this.batteryStatus = i;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setMaxBatteryLow(boolean z) {
            this.maxBatteryLow = z;
        }

        public final void setMaxHealth(int i) {
            this.maxHealth = i;
        }

        public final void setMaxTemperature(int i) {
            this.maxTemperature = i;
        }

        public final void setMaxThermalStatus(int i) {
            this.maxThermalStatus = i;
        }

        public final void setSumTemperature(int i) {
            this.sumTemperature = i;
        }

        public final void setSumVoltage(int i) {
            this.sumVoltage = i;
        }

        public final void setFirstBatteryInfo(PerformanceEntity.BatteryInfo batteryInfo) {
            Intrinsics.checkNotNullParameter(batteryInfo, "<set-?>");
            this.firstBatteryInfo = batteryInfo;
        }

        public final void setLastBatteryInfo(PerformanceEntity.BatteryInfo batteryInfo) {
            Intrinsics.checkNotNullParameter(batteryInfo, "<set-?>");
            this.lastBatteryInfo = batteryInfo;
        }
    }

    public static final class DialogShowEntity {
        public static final Companion Companion = new Companion();
        public long cpuTime;
        public String type;

        public static final class Companion {
        }

        public final long getCpuTime() {
            return this.cpuTime;
        }

        public final String getType() {
            return this.type;
        }

        public final void setCpuTime(long j) {
            this.cpuTime = j;
        }

        public final void setType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }

        public DialogShowEntity(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.cpuTime = SystemClock.elapsedRealtime();
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final void flushAll() {
        flushCpuMonitor();
        flushMemoryMonitor(0L);
        flushDialogMonitor();
        flushGpuMonitor();
        flushBatteryMonitor();
    }

    public final double getLastCpuRate() {
        if (this.mCpuInfoList.isEmpty()) {
            return 0.0d;
        }
        return Companion.keepTwoSignificantDigits(this.mCpuInfoList.getLast().cpuRate * 100);
    }

    public final long getLastMemoryPss() {
        if (this.mMemoryInfoList.isEmpty()) {
            return 0L;
        }
        return this.mMemoryInfoList.getLast().totalPss;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.tt.miniapp.monitor.performance.PerfDataPacker$BatteryInfoCache] */
    private final void flushBatteryMonitor() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.mBatteryInfoCache) {
            if (this.mBatteryInfoCache.getCount() <= 1) {
                return;
            }
            objectRef.element = this.mBatteryInfoCache;
            this.mBatteryInfoCache = new BatteryInfoCache();
            if (!this.mMonitorConfig.getMHitSample()) {
                return;
            }
            BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.monitor.performance.PerfDataPacker.flushBatteryMonitor.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final long j = objectRef.element.getLastBatteryInfo().timestamp - objectRef.element.getFirstBatteryInfo().timestamp;
                    Companion companion = PerfDataPacker.Companion;
                    final double dKeepTwoSignificantDigits = companion.keepTwoSignificantDigits(objectRef.element.getMaxTemperature() / 10.0d);
                    final double dKeepTwoSignificantDigits2 = companion.keepTwoSignificantDigits((objectRef.element.getSumTemperature() / 10.0d) / objectRef.element.getCount());
                    double d = j;
                    final double dKeepTwoSignificantDigits3 = companion.keepTwoSignificantDigits((((objectRef.element.getFirstBatteryInfo().energy - objectRef.element.getLastBatteryInfo().energy) * 3600000.0d) / 1.0E9d) / d);
                    final double dKeepTwoSignificantDigits4 = companion.keepTwoSignificantDigits(((objectRef.element.getFirstBatteryInfo().capacity - objectRef.element.getLastBatteryInfo().capacity) * 1000.0d) / d);
                    final double dKeepTwoSignificantDigits5 = companion.keepTwoSignificantDigits((objectRef.element.getSumVoltage() / 1000.0d) / objectRef.element.getCount());
                    EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_battery_monitor", this.getAppContext(), null, null);
                    final Ref.ObjectRef<BatteryInfoCache> objectRef2 = objectRef;
                    builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.monitor.performance.PerfDataPacker.flushBatteryMonitor.2.1
                        @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                        public void lazyParams() {
                            kv("health", Integer.valueOf(objectRef2.element.getMaxHealth()));
                            kv("present", Integer.valueOf(objectRef2.element.getLastBatteryInfo().present ? 1 : 0));
                            if (objectRef2.element.getLastBatteryInfo().technology != null) {
                                kv("technology", objectRef2.element.getLastBatteryInfo().technology);
                            }
                            kv("avg_temperature", Double.valueOf(dKeepTwoSignificantDigits2));
                            kv("max_temperature", Double.valueOf(dKeepTwoSignificantDigits));
                            kv("power", Double.valueOf(dKeepTwoSignificantDigits3));
                            kv("thermal_status", Integer.valueOf(objectRef2.element.getMaxThermalStatus()));
                            kv("capacity_delta", Double.valueOf(dKeepTwoSignificantDigits4));
                            kv("sampling_duration", Double.valueOf((j * 1.0d) / 1000.0d));
                            kv("avg_voltage", Double.valueOf(dKeepTwoSignificantDigits5));
                            kv("battery_status", Integer.valueOf(objectRef2.element.getBatteryStatus()));
                            kv("battery_low", Integer.valueOf(objectRef2.element.getMaxBatteryLow() ? 1 : 0));
                            kv("collect_count", Integer.valueOf(objectRef2.element.getCount()));
                        }
                    });
                    builder.flush();
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.LinkedList] */
    private final void flushCpuMonitor() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.mCpuInfoList) {
            if (this.mCpuInfoList.isEmpty()) {
                return;
            }
            objectRef.element = new LinkedList(this.mCpuInfoList);
            this.mCpuInfoList.clear();
            if (!this.mMonitorConfig.getMHitSample()) {
                return;
            }
            BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.monitor.performance.PerfDataPacker.flushCpuMonitor.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinkedList<PerformanceEntity.CpuInfo> linkedList = objectRef.element;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : linkedList) {
                        if (true ^ ((PerformanceEntity.CpuInfo) obj).LIZ) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    double dMax = -1.0d;
                    double dMin = -1.0d;
                    double d = 0.0d;
                    while (it.hasNext()) {
                        double d2 = ((PerformanceEntity.CpuInfo) it.next()).cpuRate * 100;
                        if (dMin == -1.0d) {
                            dMin = d2;
                        } else {
                            dMin = Math.min(d2, dMin);
                        }
                        dMax = Math.max(d2, dMax);
                        d += d2;
                    }
                    Companion companion = PerfDataPacker.Companion;
                    double dKeepTwoSignificantDigits = companion.keepTwoSignificantDigits(dMax);
                    double dKeepTwoSignificantDigits2 = companion.keepTwoSignificantDigits(dMin);
                    double dKeepTwoSignificantDigits3 = companion.keepTwoSignificantDigits(d / arrayList.size());
                    LinkedList<PerformanceEntity.CpuInfo> linkedList2 = objectRef.element;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : linkedList2) {
                        if (((PerformanceEntity.CpuInfo) obj2).LIZ) {
                            arrayList2.add(obj2);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    double dMax2 = -1.0d;
                    double dMin2 = -1.0d;
                    double d3 = 0.0d;
                    while (it2.hasNext()) {
                        double d4 = ((PerformanceEntity.CpuInfo) it2.next()).cpuRate * 100;
                        if (dMin2 == -1.0d) {
                            dMin2 = d4;
                        } else {
                            dMin2 = Math.min(d4, dMin2);
                        }
                        dMax2 = Math.max(d4, dMax2);
                        d3 += d4;
                    }
                    Companion companion2 = PerfDataPacker.Companion;
                    CommonEventHelper.mpCpuMonitor(this.getAppContext(), dKeepTwoSignificantDigits, dKeepTwoSignificantDigits2, dKeepTwoSignificantDigits3, arrayList.size(), companion2.keepTwoSignificantDigits(dMax2), companion2.keepTwoSignificantDigits(dMin2), companion2.keepTwoSignificantDigits(d3 / arrayList2.size()), arrayList2.size());
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.LinkedList] */
    private final void flushDialogMonitor() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.mDialogInfoList) {
            if (this.mDialogInfoList.isEmpty()) {
                return;
            }
            objectRef.element = new LinkedList(this.mDialogInfoList);
            this.mDialogInfoList.clear();
            BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.monitor.performance.PerfDataPacker.flushDialogMonitor.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    LinkedList<DialogShowEntity> linkedList = objectRef.element;
                    if (linkedList != null) {
                        PerfDataPacker perfDataPacker = this;
                        int size = linkedList.size();
                        LinkedList linkedList2 = new LinkedList();
                        LinkedList linkedList3 = new LinkedList();
                        Iterator<DialogShowEntity> it = linkedList.iterator();
                        long j = 0;
                        long j2 = 0;
                        while (it.hasNext()) {
                            DialogShowEntity next = it.next();
                            long cpuTime = next.getCpuTime();
                            if (j2 == j) {
                                j2 = cpuTime;
                            } else {
                                if (cpuTime - j2 < perfDataPacker.settingConfig.alertIntervalThreshold * 1000) {
                                    linkedList2.add(next.getType());
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!linkedList2.isEmpty()) {
                                    if (linkedList2.size() > linkedList3.size()) {
                                        linkedList3.clear();
                                        linkedList3.addAll(linkedList2);
                                    }
                                    if (z) {
                                        linkedList2.clear();
                                    }
                                }
                                j = 0;
                            }
                        }
                        BdpAppContext appContext = perfDataPacker.getAppContext();
                        int size2 = linkedList3.size();
                        String string = linkedList3.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "maxList.toString()");
                        CommonEventHelper.mpAlertMonitor(appContext, size, size2, string);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.LinkedList] */
    private final void flushGpuMonitor() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.mGpuInfoList) {
            if (this.mGpuInfoList.isEmpty()) {
                return;
            }
            objectRef.element = new LinkedList(this.mGpuInfoList);
            this.mGpuInfoList.clear();
            if (!this.mMonitorConfig.getMHitSample()) {
                return;
            }
            BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.monitor.performance.PerfDataPacker.flushGpuMonitor.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<PerformanceEntity.GpuInfo> it = objectRef.element.iterator();
                    double dMax = -1.0d;
                    double d = 0.0d;
                    double d2 = 0.0d;
                    double dMax2 = -1.0d;
                    while (it.hasNext()) {
                        PerformanceEntity.GpuInfo next = it.next();
                        double d3 = next.gpuUsage * 100;
                        dMax = Math.max(d3, dMax);
                        d += d3;
                        double d4 = next.gpuLoad;
                        dMax2 = Math.max(d4, dMax2);
                        d2 += d4;
                    }
                    Companion companion = PerfDataPacker.Companion;
                    final double dKeepTwoSignificantDigits = companion.keepTwoSignificantDigits(dMax);
                    final double dKeepTwoSignificantDigits2 = companion.keepTwoSignificantDigits(d / objectRef.element.size());
                    final double dKeepTwoSignificantDigits3 = companion.keepTwoSignificantDigits(dMax2);
                    final double dKeepTwoSignificantDigits4 = companion.keepTwoSignificantDigits(d2 / objectRef.element.size());
                    EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_gpu_monitor", this.getAppContext(), null, null);
                    final Ref.ObjectRef<LinkedList<PerformanceEntity.GpuInfo>> objectRef2 = objectRef;
                    builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.monitor.performance.PerfDataPacker.flushGpuMonitor.2.1
                        @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                        public void lazyParams() {
                            double d5 = dKeepTwoSignificantDigits;
                            if (d5 > 0.0d && dKeepTwoSignificantDigits2 > 0.0d) {
                                kv("max_gpu_usage", Double.valueOf(d5));
                                kv("avg_gpu_usage", Double.valueOf(dKeepTwoSignificantDigits2));
                            }
                            kv("max_gpu_load", Double.valueOf(dKeepTwoSignificantDigits3));
                            kv("avg_gpu_load", Double.valueOf(dKeepTwoSignificantDigits4));
                            kv("collect_count", Integer.valueOf(objectRef2.element.size()));
                        }
                    });
                    builder.flush();
                }
            });
        }
    }

    public final void manualFlushMemoryMonitor(long j) {
        flushMemoryMonitor(j);
    }

    public static final class Companion {
        @JvmStatic
        public final double keepTwoSignificantDigits(double d) {
            if (!Double.isNaN(d) && !Double.isInfinite(d)) {
                return new BigDecimal(d).setScale(2, RoundingMode.HALF_UP).doubleValue();
            }
            return 0.0d;
        }
    }

    public final void offerDialogInfo(DialogShowEntity dialogInfo) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
        if (!this.settingConfig.enableCollectAlert) {
            return;
        }
        synchronized (this.mDialogInfoList) {
            this.mDialogInfoList.add(dialogInfo);
        }
    }

    private final void flushMemoryMonitor(final long j) {
        synchronized (this.mMemoryInfoList) {
            if (this.mMemoryInfoList.isEmpty()) {
                return;
            }
            final LinkedList linkedList = new LinkedList(this.mMemoryInfoList);
            this.mMemoryInfoList.clear();
            if (!this.mMonitorConfig.getMHitSample()) {
                return;
            }
            BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.monitor.performance.PerfDataPacker.flushMemoryMonitor.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList arrayList = new ArrayList();
                    Iterator<PerformanceEntity.MemoryInfo> it = linkedList.iterator();
                    float f = 0.0f;
                    long j2 = 0;
                    float fCoerceAtLeast = 0.0f;
                    long j3 = 0;
                    long j4 = 0;
                    while (it.hasNext()) {
                        PerformanceEntity.MemoryInfo next = it.next();
                        float fMemoryUsedRate = next.memoryUsedRate() * 100;
                        f += fMemoryUsedRate;
                        j2 += next.dalvikPss;
                        j3 += next.nativePss;
                        j4 += next.totalPss;
                        fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fMemoryUsedRate, fCoerceAtLeast);
                        arrayList.add(Float.valueOf(fMemoryUsedRate));
                    }
                    int size = linkedList.size();
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("PerfDataPacker", "sumMemoryUsedRate", Float.valueOf(f), "size", Integer.valueOf(size));
                    }
                    long j5 = size;
                    CommonEventHelper.mpMemoryMonitor(this.getAppContext(), PerfDataPacker.Companion.keepTwoSignificantDigits(f / size), fCoerceAtLeast, size, j2 / j5, j3 / j5, j4 / j5, arrayList.toString(), j);
                }
            });
        }
    }

    public final void flushFpsMonitor(final PerfMonitor.MonitorScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        synchronized (this.mFpsInfoList) {
            if (this.mFpsInfoList.isEmpty()) {
                return;
            }
            final LinkedList linkedList = new LinkedList(this.mFpsInfoList);
            this.mFpsInfoList.clear();
            if (!this.mMonitorConfig.getMHitSample()) {
                return;
            }
            BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.monitor.performance.PerfDataPacker.flushFpsMonitor.2
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:39:0x0139  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 316
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.monitor.performance.PerfDataPacker.RunnableC2436262.run():void");
                }
            });
        }
    }

    public final void offerCpuInfo(PerformanceEntity.CpuInfo cpuInfo) {
        Intrinsics.checkNotNullParameter(cpuInfo, "cpuInfo");
        if (!this.mMonitorConfig.getCpuCollect()) {
            return;
        }
        synchronized (this.mCpuInfoList) {
            this.mCpuInfoList.offer(cpuInfo);
            if (this.mCpuInfoList.size() >= this.settingConfig.collectCountThreshold) {
                flushCpuMonitor();
            }
        }
    }

    public final void offerFpsInfo(PerformanceEntity.FpsInfo fpsInfo) {
        Intrinsics.checkNotNullParameter(fpsInfo, "fpsInfo");
        if (!this.mMonitorConfig.getFpsCollect() || fpsInfo.canGameUse) {
            return;
        }
        synchronized (this.mFpsInfoList) {
            if (this.mFpsInfoList.size() >= this.settingConfig.fpsConfig.collectCountThreshold) {
                this.mFpsInfoList.pollFirst();
            }
            this.mFpsInfoList.offer(fpsInfo);
        }
    }

    public final void offerGpuInfo(PerformanceEntity.GpuInfo gpuInfo) {
        Intrinsics.checkNotNullParameter(gpuInfo, "gpuInfo");
        if (!this.mMonitorConfig.getGpuCollect()) {
            return;
        }
        synchronized (this.mGpuInfoList) {
            this.mGpuInfoList.offer(gpuInfo);
            if (this.mGpuInfoList.size() >= this.settingConfig.collectCountThreshold) {
                flushGpuMonitor();
            }
        }
    }

    public final void offerMemoryInfo(PerformanceEntity.MemoryInfo memoryInfo) {
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        if (!this.mMonitorConfig.getMemCollect()) {
            return;
        }
        synchronized (this.mMemoryInfoList) {
            this.mMemoryInfoList.offer(memoryInfo);
            if (this.mMemoryInfoList.size() >= this.settingConfig.collectCountThreshold) {
                flushMemoryMonitor(0L);
            }
        }
    }

    public final void offerBatteryInfo(PerformanceEntity.BatteryInfo batteryInfo) {
        Intrinsics.checkNotNullParameter(batteryInfo, "batteryInfo");
        if (!this.mMonitorConfig.getBatteryCollect()) {
            return;
        }
        synchronized (this.mBatteryInfoCache) {
            if (batteryInfo.temperature != Integer.MIN_VALUE && batteryInfo.voltage != -1) {
                if (this.mBatteryInfoCache.getCount() == 0) {
                    this.mBatteryInfoCache.setFirstBatteryInfo(batteryInfo);
                }
                this.mBatteryInfoCache.setLastBatteryInfo(batteryInfo);
                if (batteryInfo.batteryLow) {
                    this.mBatteryInfoCache.setMaxBatteryLow(true);
                }
                if (batteryInfo.batteryStatus > this.mBatteryInfoCache.getBatteryStatus()) {
                    this.mBatteryInfoCache.setBatteryStatus(batteryInfo.batteryStatus);
                }
                if (batteryInfo.health > this.mBatteryInfoCache.getMaxHealth()) {
                    this.mBatteryInfoCache.setMaxHealth(batteryInfo.health);
                }
                if (batteryInfo.thermalStatus > this.mBatteryInfoCache.getMaxThermalStatus()) {
                    this.mBatteryInfoCache.setMaxThermalStatus(batteryInfo.thermalStatus);
                }
                if (batteryInfo.temperature > this.mBatteryInfoCache.getMaxTemperature()) {
                    this.mBatteryInfoCache.setMaxTemperature(batteryInfo.temperature);
                }
                BatteryInfoCache batteryInfoCache = this.mBatteryInfoCache;
                batteryInfoCache.setSumTemperature(batteryInfoCache.getSumTemperature() + batteryInfo.temperature);
                BatteryInfoCache batteryInfoCache2 = this.mBatteryInfoCache;
                batteryInfoCache2.setSumVoltage(batteryInfoCache2.getSumVoltage() + batteryInfo.voltage);
                BatteryInfoCache batteryInfoCache3 = this.mBatteryInfoCache;
                batteryInfoCache3.setCount(batteryInfoCache3.getCount() + 1);
            }
        }
    }

    private final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> compactMaxByOrNull(Map<? extends K, ? extends V> map, Function1<? super Map.Entry<? extends K, ? extends V>, ? extends R> function1) {
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry<? extends K, ? extends V> next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = function1.invoke(next);
        do {
            Map.Entry<? extends K, ? extends V> next2 = it.next();
            R rInvoke2 = function1.invoke(next2);
            if (rInvoke.compareTo(rInvoke2) < 0) {
                next = (Map.Entry<K, V>) next2;
                rInvoke = rInvoke2;
            }
        } while (it.hasNext());
        return next;
    }

    public PerfDataPacker(BdpAppContext appContext, PerformanceSettingEntity settingConfig, PerfMonitor.MonitorConfig mMonitorConfig) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
        Intrinsics.checkNotNullParameter(mMonitorConfig, "mMonitorConfig");
        this.appContext = appContext;
        this.settingConfig = settingConfig;
        this.mMonitorConfig = mMonitorConfig;
        this.mMemoryInfoList = new LinkedList<>();
        this.mCpuInfoList = new LinkedList<>();
        this.mFpsInfoList = new LinkedList<>();
        this.mDialogInfoList = new LinkedList<>();
        this.mGpuInfoList = new LinkedList<>();
        this.mBatteryInfoCache = new BatteryInfoCache();
    }
}
