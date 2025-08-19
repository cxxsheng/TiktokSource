package com.minigame.merge.miniapp.monitor.timeline;

import X.C403870Flm;
import X.C473860IbN;
import X.C473870IbO;
import X.C496710JTe;
import X.C496720JTf;
import X.C496730JTg;
import X.C496740JTh;
import X.C496750JTi;
import X.C496760JTj;
import X.C496770JTk;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.monitor.MemoryMonitor;
import com.tt.miniapp.monitor.performance.PerfMonitorListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GamePerfCollector extends ContextService<BdpAppContext> implements MemoryMonitor.OnMemoryChangeListener, PerfMonitorListener {
    public static final C496770JTk Companion = new Object() { // from class: X.0JTk
    };
    public final ConcurrentHashMap<String, C496710JTe> a;
    public final Lazy b;
    public boolean c;
    public long d;

    public final boolean enableReport() {
        if (getEnable() && !this.c) {
            return true;
        }
        return false;
    }

    public final boolean getEnable() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        if (getEnable()) {
            MemoryMonitor.INSTANCE.unregister(this);
            ((PerformanceService) getAppContext().getService(PerformanceService.class)).removePerformanceMonitorListener(this);
        }
    }

    public final C496710JTe LIZ() {
        String curRouteId = ((GameTimeline) getAppContext().getService(GameTimeline.class)).getCurRouteId();
        synchronized (this.a) {
            C496710JTe c496710JTe = this.a.get(curRouteId);
            if (c496710JTe != null) {
                return c496710JTe;
            }
            C496710JTe c496710JTe2 = new C496710JTe();
            this.a.put(curRouteId, c496710JTe2);
            return c496710JTe2;
        }
    }

    public final void setUseCloseAppStatus(boolean z) {
        this.c = z;
    }

    public final void onPageResume(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        setUseCloseAppStatus(false);
    }

    public final void onPagePause(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ((GameTimeline) getAppContext().getService(GameTimeline.class)).runtimePerfEvent(routeId, "pause");
    }

    public final void recordDrawCallInfo(C403870Flm info) {
        Intrinsics.checkNotNullParameter(info, "info");
        C496760JTj c496760JTj = LIZ().LJ;
        c496760JTj.getClass();
        int i = c496760JTj.LIZ;
        if (i != 1) {
            c496760JTj.LIZIZ = info.LIZ;
            c496760JTj.LIZ = i + 1;
        }
    }

    public final void recordRenderInfo(C473860IbN info) {
        Intrinsics.checkNotNullParameter(info, "info");
        C473870IbO c473870IbO = LIZ().LJFF;
        c473870IbO.getClass();
        c473870IbO.LIZ = info.LIZ;
        c473870IbO.LIZIZ = info.LIZIZ;
        c473870IbO.LIZJ = info.LIZJ;
        c473870IbO.LIZLLL = info.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePerfCollector(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new ConcurrentHashMap<>();
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(145));
        if (getEnable()) {
            MemoryMonitor.INSTANCE.register(this);
            ((PerformanceService) appContext.getService(PerformanceService.class)).addPerformanceMonitorListener(this);
        }
    }

    @Override // com.tt.miniapp.monitor.MemoryMonitor.OnMemoryChangeListener
    public void onTrimMemory(int i) {
        if (getEnable()) {
            C496730JTg c496730JTg = LIZ().LIZ;
            synchronized (c496730JTg) {
                if (i == 15) {
                    c496730JTg.LIZJ++;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c496730JTg.LIZ != 0) {
                        c496730JTg.LIZ = jCurrentTimeMillis;
                    }
                    c496730JTg.LIZIZ = jCurrentTimeMillis;
                }
            }
        }
    }

    public final void LIZIZ(PerformanceEntity.FpsInfo info) {
        JSONObject jSONObject;
        C496740JTh c496740JTh = LIZ().LIZLLL;
        synchronized (c496740JTh) {
            Intrinsics.checkNotNullParameter(info, "info");
            if (info.canGameUse && (jSONObject = info.gameExtra) != null) {
                double dOptDouble = jSONObject.optDouble("avg_fps");
                double dOptDouble2 = jSONObject.optDouble("min_fps");
                double dOptDouble3 = jSONObject.optDouble("max_fps");
                double dOptDouble4 = jSONObject.optDouble("avg_game_jank");
                double dOptDouble5 = jSONObject.optDouble("game_stutter");
                c496740JTh.LIZIZ = RangesKt___RangesKt.coerceAtMost(c496740JTh.LIZIZ, dOptDouble2);
                c496740JTh.LIZ = RangesKt___RangesKt.coerceAtLeast(c496740JTh.LIZ, dOptDouble3);
                int i = c496740JTh.LIZLLL;
                int i2 = i + 1;
                if (dOptDouble4 > 0.0d) {
                    c496740JTh.LJFF = ((c496740JTh.LJFF * i) + dOptDouble4) / i2;
                }
                if (dOptDouble5 > 0.0d) {
                    c496740JTh.LJ = ((c496740JTh.LJ * i) + dOptDouble5) / i2;
                }
                if (dOptDouble > 0.0d) {
                    c496740JTh.LIZJ = ((c496740JTh.LIZJ * i) + dOptDouble) / i2;
                }
                c496740JTh.LIZLLL = i2;
            }
        }
    }

    public final void recordMemInfo(PerformanceEntity.MemoryInfo info) {
        C496730JTg c496730JTg = LIZ().LIZ;
        synchronized (c496730JTg) {
            Intrinsics.checkNotNullParameter(info, "info");
            c496730JTg.LJ = RangesKt___RangesKt.coerceAtMost(c496730JTg.LJ, info.totalPss);
            c496730JTg.LIZLLL = RangesKt___RangesKt.coerceAtLeast(c496730JTg.LIZLLL, info.totalPss);
            c496730JTg.LJFF = ((c496730JTg.LJFF * c496730JTg.LJIIIIZZ) + info.totalPss) / (r2 + 1);
            c496730JTg.LJI = RangesKt___RangesKt.coerceAtLeast(c496730JTg.LJI, info.memoryUsedRate());
            float fMemoryUsedRate = (c496730JTg.LJII * c496730JTg.LJIIIIZZ) + info.memoryUsedRate();
            int i = c496730JTg.LJIIIIZZ + 1;
            c496730JTg.LJII = fMemoryUsedRate / i;
            c496730JTg.LJIIIIZZ = i;
        }
    }

    @Override // com.tt.miniapp.monitor.performance.PerfMonitorListener
    public void onPerformanceMonitor(PerformanceEntity data, String type) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -331239923:
                if (!type.equals("battery")) {
                    return;
                }
                PerformanceEntity.BatteryInfo batteryInfo = data.batteryInfo;
                Intrinsics.checkNotNullExpressionValue(batteryInfo, "data.batteryInfo");
                C496750JTi c496750JTi = LIZ().LIZJ;
                c496750JTi.getClass();
                float f = batteryInfo.temperature;
                c496750JTi.LIZIZ = RangesKt___RangesKt.coerceAtMost(c496750JTi.LIZIZ, f);
                if (f >= c496750JTi.LIZ) {
                    c496750JTi.LIZ = f;
                }
                float f2 = c496750JTi.LIZJ;
                int i = c496750JTi.LIZLLL;
                int i2 = i + 1;
                c496750JTi.LIZLLL = i2;
                c496750JTi.LIZJ = ((f2 * i) + f) / i2;
                return;
            case 98728:
                if (!type.equals("cpu")) {
                    return;
                }
                PerformanceEntity.CpuInfo cpuInfo = data.cpuInfo;
                Intrinsics.checkNotNullExpressionValue(cpuInfo, "data.cpuInfo");
                C496720JTf c496720JTf = LIZ().LIZIZ;
                synchronized (c496720JTf) {
                    c496720JTf.LIZ = cpuInfo;
                    float f3 = (float) cpuInfo.cpuRate;
                    c496720JTf.LIZJ = RangesKt___RangesKt.coerceAtMost(c496720JTf.LIZJ, f3);
                    if (f3 >= c496720JTf.LIZIZ) {
                        c496720JTf.LIZIZ = f3;
                        c496720JTf.LJFF = cpuInfo.timestamp;
                    }
                    float f4 = c496720JTf.LIZLLL;
                    int i3 = c496720JTf.LJ;
                    int i4 = i3 + 1;
                    c496720JTf.LJ = i4;
                    c496720JTf.LIZLLL = ((f4 * i3) + f3) / i4;
                }
                return;
            case 101609:
                if (!type.equals("fps")) {
                    return;
                }
                PerformanceEntity.FpsInfo fpsInfo = data.fpsInfo;
                Intrinsics.checkNotNullExpressionValue(fpsInfo, "data.fpsInfo");
                LIZIZ(fpsInfo);
                return;
            case 107989:
                if (!type.equals("mem")) {
                    return;
                }
                PerformanceEntity.MemoryInfo memoryInfo = data.memoryInfo;
                Intrinsics.checkNotNullExpressionValue(memoryInfo, "data.memoryInfo");
                recordMemInfo(memoryInfo);
                return;
            default:
                return;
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
            C496710JTe c496710JTe = this.a.get(routeId);
            if (c496710JTe != null) {
                if (Intrinsics.areEqual(reason, "close")) {
                    if (this.d == 0) {
                        this.d = j;
                    }
                    params.put("first_user_close_app_ts", this.d);
                }
                c496710JTe.LIZ(reason, params);
            }
            params.put(MiPushCommandMessage.KEY_REASON, reason);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.mon.ti.gam109", "col1per2d", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("GamePerfCollector", th);
        }
    }
}
