package com.bytedance.bdp.app.interactgame.biz.debug;

import X.C0JUC;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractPerfMonitor;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.graphics.GraphicsMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.PerformanceSettingEntity;
import com.tt.miniapp.monitor.performance.task.BaseMonitorTask;
import com.tt.miniapp.monitor.performance.task.BatteryMonitorTask;
import com.tt.miniapp.monitor.performance.task.CpuMonitorTask;
import com.tt.miniapp.monitor.performance.task.FpsMonitorTask;
import com.tt.miniapp.monitor.performance.task.GpuMonitorTask;
import com.tt.miniapp.monitor.performance.task.MemoryMonitorTask;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractPerfMonitor {
    public final BdpAppContext LIZ;
    public TransmitHandler LIZIZ;
    public PerformanceEntity LIZJ;
    public C0JUC LIZLLL;
    public final List<BaseMonitorTask> LJ;
    public FpsMonitorTask LJFF;
    public PerformanceSettingEntity LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public final PerfDataPacker LJIIIZ;

    /* JADX WARN: Removed duplicated region for block: B:8:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LIZ() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.LJII     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Lb
            int r1 = r2.LJIIIIZZ     // Catch: java.lang.Throwable -> L10
            r0 = 4
            if (r1 == r0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            goto Le
        Ld:
            r0 = 1
        Le:
            monitor-exit(r2)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.biz.debug.InteractPerfMonitor.LIZ():boolean");
    }

    public final PerformanceSettingEntity LIZIZ() {
        PerformanceSettingEntity performanceSettingEntity = this.LJI;
        if (performanceSettingEntity == null) {
            JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_MONITOR_CONFIG);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            PerformanceSettingEntity performanceSettingEntityCreate = PerformanceSettingEntity.Companion.create(jSONObject);
            this.LJI = performanceSettingEntityCreate;
            return performanceSettingEntityCreate;
        }
        return performanceSettingEntity;
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.0JUC] */
    public final void LIZJ() {
        synchronized (this) {
            if (!LIZ()) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("InteractPerfMonitor", "unsatisfied state");
                }
                return;
            }
            if (this.LJIIIIZZ != 0) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("InteractPerfMonitor", "monitor has init");
                }
                return;
            }
            this.LJIIIIZZ = 1;
            if (this.LIZIZ == null) {
                TransmitHandler transmitHandler = new TransmitHandler(HandlerThreadUtil.getBackgroundHandlerThread().getLooper());
                QmiHandler.setName2(transmitHandler, "InteractPerfMonitor_initIfNeeded_mHandler");
                this.LIZIZ = transmitHandler;
            }
            if (this.LIZLLL == null) {
                this.LIZLLL = new PerfMonitor.InnerPerformanceListener() { // from class: X.0JUC
                    @Override // com.tt.miniapp.monitor.performance.PerfMonitor.InnerPerformanceListener
                    public final void onPerfData(Object obj) {
                        String string;
                        InteractPerfMonitor interactPerfMonitor = this.LIZ;
                        if (interactPerfMonitor.LIZJ == null) {
                            interactPerfMonitor.LIZJ = new PerformanceEntity();
                        }
                        new Ref.ObjectRef();
                        String str = "";
                        if (obj instanceof PerformanceEntity.MemoryInfo) {
                            PerformanceEntity performanceEntity = interactPerfMonitor.LIZJ;
                            if (performanceEntity != null) {
                                performanceEntity.memoryInfo = (PerformanceEntity.MemoryInfo) obj;
                            }
                            PerfDataPacker perfDataPacker = interactPerfMonitor.LJIIIZ;
                            if (perfDataPacker != null) {
                                perfDataPacker.offerMemoryInfo((PerformanceEntity.MemoryInfo) obj);
                            }
                        } else if (obj instanceof PerformanceEntity.CpuInfo) {
                            PerformanceEntity performanceEntity2 = interactPerfMonitor.LIZJ;
                            if (performanceEntity2 != null) {
                                performanceEntity2.cpuInfo = (PerformanceEntity.CpuInfo) obj;
                            }
                            PerfDataPacker perfDataPacker2 = interactPerfMonitor.LJIIIZ;
                            if (perfDataPacker2 != null) {
                                perfDataPacker2.offerCpuInfo((PerformanceEntity.CpuInfo) obj);
                            }
                        } else if (obj instanceof PerformanceEntity.FpsInfo) {
                            PerformanceEntity performanceEntity3 = interactPerfMonitor.LIZJ;
                            if (performanceEntity3 != null) {
                                performanceEntity3.fpsInfo = (PerformanceEntity.FpsInfo) obj;
                            }
                            PerfDataPacker perfDataPacker3 = interactPerfMonitor.LJIIIZ;
                            if (perfDataPacker3 != null) {
                                perfDataPacker3.offerFpsInfo((PerformanceEntity.FpsInfo) obj);
                            }
                        } else if (obj instanceof PerformanceEntity.RouteRenderInfo) {
                            PerformanceEntity performanceEntity4 = interactPerfMonitor.LIZJ;
                            if (performanceEntity4 != null) {
                                performanceEntity4.routerRenderInfo = (PerformanceEntity.RouteRenderInfo) obj;
                            }
                        } else if (obj instanceof PerformanceEntity.GpuInfo) {
                            PerformanceEntity performanceEntity5 = interactPerfMonitor.LIZJ;
                            if (performanceEntity5 != null) {
                                performanceEntity5.gpuInfo = (PerformanceEntity.GpuInfo) obj;
                            }
                            PerfDataPacker perfDataPacker4 = interactPerfMonitor.LJIIIZ;
                            if (perfDataPacker4 != null) {
                                perfDataPacker4.offerGpuInfo((PerformanceEntity.GpuInfo) obj);
                            }
                        } else if (obj instanceof PerformanceEntity.BatteryInfo) {
                            PerformanceEntity performanceEntity6 = interactPerfMonitor.LIZJ;
                            if (performanceEntity6 != null) {
                                performanceEntity6.batteryInfo = (PerformanceEntity.BatteryInfo) obj;
                            }
                            PerfDataPacker perfDataPacker5 = interactPerfMonitor.LJIIIZ;
                            if (perfDataPacker5 != null) {
                                perfDataPacker5.offerBatteryInfo((PerformanceEntity.BatteryInfo) obj);
                            }
                        }
                        if (DebugUtil.DEBUGLOG) {
                            Object[] objArr = new Object[2];
                            objArr[0] = "performance data:";
                            if (obj != null && (string = obj.toString()) != null) {
                                str = string;
                            }
                            objArr[1] = str;
                            BdpLogger.d("PerfMonitor", objArr);
                        }
                    }
                };
            }
            if (!GraphicsMonitor.isStart()) {
                GraphicsMonitor.init();
            }
            synchronized (this.LJ) {
                TransmitHandler transmitHandler2 = this.LIZIZ;
                if (((ArrayList) this.LJ).isEmpty() && transmitHandler2 != null) {
                    MemoryMonitorTask memoryMonitorTask = new MemoryMonitorTask(this.LIZ, transmitHandler2, LIZIZ().collectFrequency);
                    memoryMonitorTask.setMonitorListener(this.LIZLLL);
                    CpuMonitorTask cpuMonitorTask = new CpuMonitorTask(this.LIZ, transmitHandler2, LIZIZ().collectFrequency);
                    cpuMonitorTask.setMonitorListener(this.LIZLLL);
                    GpuMonitorTask gpuMonitorTask = new GpuMonitorTask(this.LIZ, transmitHandler2, LIZIZ().collectFrequency);
                    gpuMonitorTask.setMonitorListener(this.LIZLLL);
                    BatteryMonitorTask batteryMonitorTask = new BatteryMonitorTask(this.LIZ, transmitHandler2, LIZIZ().collectFrequency);
                    batteryMonitorTask.setMonitorListener(this.LIZLLL);
                    ((ArrayList) this.LJ).add(memoryMonitorTask);
                    ((ArrayList) this.LJ).add(cpuMonitorTask);
                    ((ArrayList) this.LJ).add(gpuMonitorTask);
                    ((ArrayList) this.LJ).add(batteryMonitorTask);
                }
            }
            if (this.LJFF == null) {
                BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 9));
            }
        }
    }

    public InteractPerfMonitor(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LJ = new ArrayList();
        new HashMap();
        new ConcurrentHashMap();
        double d = LIZIZ().filterRate;
        int iNextInt = new SecureRandom().nextInt(100);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filterRate:");
            sb.append(d);
            BdpLogger.d("InteractPerfMonitor", StringBuilderCache.release(sb));
        }
        boolean z = ((double) iNextInt) < d * ((double) 100);
        this.LJII = z;
        if (z) {
            PerfMonitor.MonitorConfig monitorConfig = new PerfMonitor.MonitorConfig();
            monitorConfig.setCpuCollect(true);
            monitorConfig.setGpuCollect(true);
            monitorConfig.setMemCollect(true);
            monitorConfig.setBatteryCollect(true);
            monitorConfig.setMHitSample(true);
            this.LJIIIZ = new PerfDataPacker(appContext, LIZIZ(), monitorConfig);
        }
    }
}
