package com.ss.android.ugc.aweme.lego.business.execution;

import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.CpuMonitorExperiment;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;

/* loaded from: classes21.dex */
public final class BootFinishCpuReceiver implements CpuReceiver {
    public static final BootFinishCpuReceiver INSTANCE = new BootFinishCpuReceiver();

    public final void start() {
        if (ProcessUtils.isMainProcess(Lego.INSTANCE.getContext())) {
            CpuMonitorExperiment cpuMonitorExperiment = CpuMonitorExperiment.INSTANCE;
            if (cpuMonitorExperiment.getBootFinish().getExpiration() > 0) {
                CpuMonitor.INSTANCE.start("BootFinishCpu", this, cpuMonitorExperiment.getBootFinish().getExpiration());
            }
        }
    }

    public final void stop() {
        if (ProcessUtils.isMainProcess(Lego.INSTANCE.getContext()) && CpuMonitorExperiment.INSTANCE.getBootFinish().getExpiration() > 0) {
            CpuMonitor.INSTANCE.stop("BootFinishCpu");
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.business.execution.CpuReceiver
    public void update(float f) {
        if (f > CpuMonitorExperiment.INSTANCE.getBootFinish().getThreshold()) {
            Lego.INSTANCE.toggleExecutionLevel(PageExecutionType.CPU_SCHEDULER_NORMAL, 1);
        } else {
            Lego.INSTANCE.toggleExecutionLevel(PageExecutionType.CPU_SCHEDULER_NORMAL, 0);
        }
    }
}
