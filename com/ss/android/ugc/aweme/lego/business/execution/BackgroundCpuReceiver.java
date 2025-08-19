package com.ss.android.ugc.aweme.lego.business.execution;

import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.CpuMonitorExperiment;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;

/* loaded from: classes21.dex */
public final class BackgroundCpuReceiver implements CpuReceiver {
    public static final BackgroundCpuReceiver INSTANCE = new BackgroundCpuReceiver();

    public final void start() {
        if (ProcessUtils.isMainProcess(Lego.INSTANCE.getContext())) {
            CpuMonitorExperiment cpuMonitorExperiment = CpuMonitorExperiment.INSTANCE;
            if (cpuMonitorExperiment.getBackground().getExpiration() > 0) {
                CpuMonitor.INSTANCE.start("BackgroundCpu", this, cpuMonitorExperiment.getBackground().getExpiration());
            }
        }
    }

    public final void stop() {
        if (ProcessUtils.isMainProcess(Lego.INSTANCE.getContext()) && CpuMonitorExperiment.INSTANCE.getBackground().getExpiration() > 0) {
            CpuMonitor.INSTANCE.stop("BackgroundCpu");
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.business.execution.CpuReceiver
    public void update(float f) {
        if (f > CpuMonitorExperiment.INSTANCE.getBackground().getThreshold()) {
            Lego lego = Lego.INSTANCE;
            lego.toggleExecutionLevel(PageExecutionType.CPU_SCHEDULER_HIGH_0, 1);
            lego.toggleExecutionLevel(PageExecutionType.CPU_SCHEDULER_HIGH_1, 1);
        } else {
            Lego lego2 = Lego.INSTANCE;
            lego2.toggleExecutionLevel(PageExecutionType.CPU_SCHEDULER_HIGH_0, 0);
            lego2.toggleExecutionLevel(PageExecutionType.CPU_SCHEDULER_HIGH_1, 0);
        }
    }
}
