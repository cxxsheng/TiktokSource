package com.ss.android.ugc.aweme.lego.business.execution;

import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.CpuMonitorExperiment;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;

/* loaded from: classes21.dex */
public final class AppBackgroundCpuReceiver implements CpuReceiver {
    public static final AppBackgroundCpuReceiver INSTANCE = new AppBackgroundCpuReceiver();
    public static volatile boolean start;

    public final void start() {
        start = true;
        if (ProcessUtils.isMainProcess(Lego.INSTANCE.getContext())) {
            CpuMonitorExperiment cpuMonitorExperiment = CpuMonitorExperiment.INSTANCE;
            if (cpuMonitorExperiment.getAppBackground().getExpiration() > 0) {
                CpuMonitor.INSTANCE.start("AppBackgroundCpu", this, cpuMonitorExperiment.getAppBackground().getExpiration());
            }
        }
    }

    public final void stop() {
        if (start && ProcessUtils.isMainProcess(Lego.INSTANCE.getContext()) && CpuMonitorExperiment.INSTANCE.getAppBackground().getExpiration() > 0) {
            CpuMonitor.INSTANCE.stop("AppBackgroundCpu");
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.business.execution.CpuReceiver
    public void update(float f) {
        if (f > CpuMonitorExperiment.INSTANCE.getAppBackground().getThreshold()) {
            Lego.INSTANCE.toggleExecutionLevel(PageExecutionType.CPU_SCHEDULER_LOW, 1);
        } else {
            Lego.INSTANCE.toggleExecutionLevel(PageExecutionType.CPU_SCHEDULER_LOW, 0);
        }
    }
}
