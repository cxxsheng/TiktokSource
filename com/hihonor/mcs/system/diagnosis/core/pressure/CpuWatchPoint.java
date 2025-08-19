package com.hihonor.mcs.system.diagnosis.core.pressure;

import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class CpuWatchPoint implements Serializable {
    public static final long serialVersionUID = -2209655015209555149L;
    public CpuStatus cpuStatus;

    public enum CpuStatus {
        CPU_STATUS_NONE,
        CPU_STATUS_LOW,
        CPU_STATUS_MEDIUM,
        CPU_STATUS_HIGH
    }

    public CpuWatchPoint() {
    }

    public CpuWatchPoint(CpuStatus cpuStatus) {
        this.cpuStatus = cpuStatus;
    }

    public CpuStatus getCpuStatus() {
        return this.cpuStatus;
    }

    public void setCpuStatus(CpuStatus cpuStatus) {
        this.cpuStatus = this.cpuStatus;
    }

    public String toString() {
        String string;
        StringBuilder sbA = a.a("CpuWatchPoint{cpuStatus=");
        CpuStatus cpuStatus = this.cpuStatus;
        if (cpuStatus != null) {
            string = cpuStatus.toString();
        } else {
            string = "";
        }
        sbA.append(string);
        sbA.append('}');
        return sbA.toString();
    }
}
