package com.tt.miniapp.report.pagetimeline;

import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.monitor.MemoryMonitor;
import com.tt.miniapp.monitor.performance.PerfMonitorListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PerfCollector extends ContextService<BdpAppContext> implements MemoryMonitor.OnMemoryChangeListener, PerfMonitorListener {
    public static final Companion Companion = new Companion();
    public final Lazy enable$delegate;
    public final ConcurrentHashMap<String, Collectors> mRouteIdMap;
    public boolean userCloseAppStatus;
    public long userFirstCloseAppTs;

    public static final class Companion {
    }

    public static final class Collectors {
        public int reportTimes;
        public final MemPerfCollector memPerfCollector = new MemPerfCollector();
        public final CPUPerfCollector cpuPerfCollector = new CPUPerfCollector();

        public final CPUPerfCollector getCpuPerfCollector() {
            return this.cpuPerfCollector;
        }

        public final MemPerfCollector getMemPerfCollector() {
            return this.memPerfCollector;
        }

        public final int getReportTimes() {
            return this.reportTimes;
        }

        public final void setReportTimes(int i) {
            this.reportTimes = i;
        }
    }

    private final boolean getEnable() {
        return ((Boolean) this.enable$delegate.getValue()).booleanValue();
    }

    private final Collectors getCurCollectors() {
        return getCollectors(((PageTimeline) getAppContext().getService(PageTimeline.class)).getCurRouteId());
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        if (getEnable()) {
            MemoryMonitor.INSTANCE.unregister(this);
            ((PerformanceService) getAppContext().getService(PerformanceService.class)).removePerformanceMonitorListener(this);
        }
    }

    private final void recordCpuInfo(PerformanceEntity.CpuInfo cpuInfo) {
        getCurCollectors().getCpuPerfCollector().recordCpuInfo(cpuInfo);
    }

    private final void recordMemInfo(PerformanceEntity.MemoryInfo memoryInfo) {
        getCurCollectors().getMemPerfCollector().recordMemInfo(memoryInfo);
    }

    public final void onPageResume(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.userCloseAppStatus = false;
    }

    private final Collectors getCollectors(String str) {
        synchronized (this.mRouteIdMap) {
            Collectors collectors = this.mRouteIdMap.get(str);
            if (collectors != null) {
                return collectors;
            }
            Collectors collectors2 = new Collectors();
            this.mRouteIdMap.put(str, collectors2);
            return collectors2;
        }
    }

    public final boolean enableReport(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        if (getEnable() && !this.userCloseAppStatus) {
            return true;
        }
        return false;
    }

    public final void onPagePause(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ((PageTimeline) getAppContext().getService(PageTimeline.class)).runtimePerfEvent(routeId, "viewPause");
    }

    @Override // com.tt.miniapp.monitor.MemoryMonitor.OnMemoryChangeListener
    public void onTrimMemory(int i) {
        if (getEnable()) {
            getCurCollectors().getMemPerfCollector().recordTrimMem(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerfCollector(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mRouteIdMap = new ConcurrentHashMap<>();
        this.enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(608));
        if (getEnable()) {
            MemoryMonitor.INSTANCE.register(this);
            ((PerformanceService) appContext.getService(PerformanceService.class)).addPerformanceMonitorListener(this);
        }
    }

    @Override // com.tt.miniapp.monitor.performance.PerfMonitorListener
    public void onPerformanceMonitor(PerformanceEntity data, String type) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "cpu")) {
            PerformanceEntity.CpuInfo cpuInfo = data.cpuInfo;
            Intrinsics.checkNotNullExpressionValue(cpuInfo, "data.cpuInfo");
            recordCpuInfo(cpuInfo);
        } else {
            if (!Intrinsics.areEqual(type, "mem")) {
                return;
            }
            PerformanceEntity.MemoryInfo memoryInfo = data.memoryInfo;
            Intrinsics.checkNotNullExpressionValue(memoryInfo, "data.memoryInfo");
            recordMemInfo(memoryInfo);
        }
    }

    public final void collectPerfData(String routeId, JSONObject params, long j, String reason) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!getEnable()) {
            return;
        }
        try {
            Collectors collectors = this.mRouteIdMap.get(routeId);
            if (collectors != null) {
                if (Intrinsics.areEqual(reason, "closeApp")) {
                    this.userCloseAppStatus = true;
                    if (this.userFirstCloseAppTs == 0) {
                        this.userFirstCloseAppTs = j;
                    }
                    params.put("first_user_close_app_ts", this.userFirstCloseAppTs);
                }
                JSONObject memInfo = collectors.getMemPerfCollector().getMemInfo();
                Iterator<String> itKeys = memInfo.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    params.put(next, memInfo.get(next));
                }
                JSONObject cPUInfo = collectors.getCpuPerfCollector().getCPUInfo();
                Iterator<String> itKeys2 = cPUInfo.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "this.keys()");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    params.put(next2, cPUInfo.get(next2));
                }
                collectors.setReportTimes(collectors.getReportTimes() + 1);
                params.put("collector_times", collectors.getReportTimes());
                params.put(MiPushCommandMessage.KEY_REASON, reason);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.rep1.pag22.per66", "col1per2d", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("PerfCollector", th);
        }
    }
}
