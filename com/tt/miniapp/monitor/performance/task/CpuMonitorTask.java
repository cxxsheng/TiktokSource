package com.tt.miniapp.monitor.performance.task;

import android.os.Handler;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.CpuUsageUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.task.CpuUsageHelper;
import com.tt.miniapp.monitor.performance.until.ProcessHelper;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class CpuMonitorTask extends BaseMonitorTask {
    public boolean enableReportMainProcess;
    public boolean enableReportNew;
    public boolean isMiniGameProcess;
    public int mainProcessId;

    private void collectCpuInfoAsync() {
        final CpuUsageHelper.InstantCpuTimes instantCpuTimes;
        int i;
        final CpuUsageUtil.InstantCpuTimes instantCpuTimes2 = CpuUsageUtil.getInstantCpuTimes();
        if (this.enableReportMainProcess && (i = this.mainProcessId) > 0) {
            instantCpuTimes = CpuUsageHelper.getInstantCpuTimes(i);
        } else {
            instantCpuTimes = null;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.monitor.performance.task.CpuMonitorTask.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                double cpuRate;
                double cpuRate2 = CpuUsageUtil.getCpuRate(instantCpuTimes2, CpuUsageUtil.getInstantCpuTimes(), false);
                CpuMonitorTask cpuMonitorTask = CpuMonitorTask.this;
                if (cpuMonitorTask.enableReportMainProcess) {
                    cpuRate = CpuUsageHelper.getCpuRate(instantCpuTimes, CpuUsageHelper.getInstantCpuTimes(cpuMonitorTask.mainProcessId), false);
                } else {
                    cpuRate = 0.0d;
                }
                CpuMonitorTask cpuMonitorTask2 = CpuMonitorTask.this;
                PerfMonitor.InnerPerformanceListener innerPerformanceListener = cpuMonitorTask2.mListener;
                if (!cpuMonitorTask2.mStopped && innerPerformanceListener != null) {
                    PerformanceEntity.CpuInfo cpuInfo = new PerformanceEntity.CpuInfo();
                    cpuInfo.cpuRate = cpuRate2;
                    cpuInfo.timestamp = System.currentTimeMillis();
                    innerPerformanceListener.onPerfData(cpuInfo);
                    CpuMonitorTask cpuMonitorTask3 = CpuMonitorTask.this;
                    if (cpuMonitorTask3.enableReportMainProcess && cpuMonitorTask3.mainProcessId > 0) {
                        PerformanceEntity.CpuInfo cpuInfo2 = new PerformanceEntity.CpuInfo();
                        cpuInfo2.cpuRate = cpuRate;
                        cpuInfo2.timestamp = System.currentTimeMillis();
                        cpuInfo2.LIZ = true;
                        innerPerformanceListener.onPerfData(cpuInfo2);
                    }
                }
            }
        }, 360L);
    }

    private void collectCpuInfoAsyncNew() {
        final CpuUsageHelper.InstantCpuTimes instantCpuTimes;
        int i;
        final CpuUsageHelper.InstantCpuTimes instantCpuTimes2 = CpuUsageHelper.getInstantCpuTimes();
        if (this.enableReportMainProcess && (i = this.mainProcessId) > 0) {
            instantCpuTimes = CpuUsageHelper.getInstantCpuTimes(i);
        } else {
            instantCpuTimes = null;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.monitor.performance.task.CpuMonitorTask.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                double cpuRate;
                double cpuRate2 = CpuUsageHelper.getCpuRate(instantCpuTimes2, CpuUsageHelper.getInstantCpuTimes(), false);
                CpuMonitorTask cpuMonitorTask = CpuMonitorTask.this;
                if (cpuMonitorTask.enableReportMainProcess) {
                    cpuRate = CpuUsageHelper.getCpuRate(instantCpuTimes, CpuUsageHelper.getInstantCpuTimes(cpuMonitorTask.mainProcessId), false);
                } else {
                    cpuRate = 0.0d;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mainCpuRate=");
                sb.append(cpuRate);
                sb.append(" cpuRate=");
                sb.append(cpuRate2);
                BdpLogger.d("CpuMonitorTask", StringBuilderCache.release(sb));
                CpuMonitorTask cpuMonitorTask2 = CpuMonitorTask.this;
                PerfMonitor.InnerPerformanceListener innerPerformanceListener = cpuMonitorTask2.mListener;
                if (!cpuMonitorTask2.mStopped && innerPerformanceListener != null) {
                    PerformanceEntity.CpuInfo cpuInfo = new PerformanceEntity.CpuInfo();
                    cpuInfo.cpuRate = cpuRate2;
                    cpuInfo.timestamp = System.currentTimeMillis();
                    innerPerformanceListener.onPerfData(cpuInfo);
                    CpuMonitorTask cpuMonitorTask3 = CpuMonitorTask.this;
                    if (cpuMonitorTask3.enableReportMainProcess && cpuMonitorTask3.mainProcessId > 0) {
                        PerformanceEntity.CpuInfo cpuInfo2 = new PerformanceEntity.CpuInfo();
                        cpuInfo2.cpuRate = cpuRate;
                        cpuInfo2.timestamp = System.currentTimeMillis();
                        cpuInfo2.LIZ = true;
                        innerPerformanceListener.onPerfData(cpuInfo2);
                    }
                }
            }
        }, 360L);
    }

    @Override // com.tt.miniapp.monitor.performance.task.BaseMonitorTask
    public void collect(final PerfMonitor.MonitorScene monitorScene) {
        if (checkPollingState()) {
            if (this.enableReportNew && this.isMiniGameProcess) {
                collectCpuInfoAsyncNew();
            } else {
                collectCpuInfoAsync();
            }
            this.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.monitor.performance.task.CpuMonitorTask.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CpuMonitorTask.this.collect(monitorScene);
                }
            }, getTimeInterval());
        }
    }

    public CpuMonitorTask(BdpAppContext bdpAppContext, Handler handler, int[] iArr) {
        super(bdpAppContext);
        this.mainProcessId = -1;
        this.mHandler = handler;
        this.mIntervalConfig = iArr;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cpu_report_main_process");
        if (settingJson != null) {
            try {
                this.enableReportMainProcess = settingJson.optBoolean("enable", false);
                this.enableReportNew = settingJson.optBoolean("enable_new_method", false);
                this.isMiniGameProcess = ProcessUtil.isMiniGameProcess(bdpAppContext.getApplicationContext());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isMinigameProcess: ");
                sb.append(this.isMiniGameProcess);
                sb.append(" enableNew: ");
                sb.append(this.enableReportNew);
                sb.append(" enableMain: ");
                sb.append(this.enableReportMainProcess);
                BdpLogger.d("CpuMonitorTask", StringBuilderCache.release(sb));
                if (this.enableReportMainProcess) {
                    this.mainProcessId = ProcessHelper.getMainProcessPid(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.mon.pe.ta.cpu10", "<i", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enable main error: ");
                sb2.append(e.getMessage());
                BdpLogger.e("CpuMonitorTask", StringBuilderCache.release(sb2));
            }
        }
    }
}
