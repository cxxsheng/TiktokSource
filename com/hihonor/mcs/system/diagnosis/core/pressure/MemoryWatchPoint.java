package com.hihonor.mcs.system.diagnosis.core.pressure;

import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class MemoryWatchPoint implements Serializable {
    public static final long serialVersionUID = -1355030469364415036L;
    public MemoryStatus memoryStatus;

    public enum MemoryStatus {
        MEMORY_STATUS_NONE,
        MEMORY_STATUS_LOW,
        MEMORY_STATUS_MEDIUM,
        MEMORY_STATUS_HIGH
    }

    public MemoryWatchPoint() {
    }

    public MemoryWatchPoint(MemoryStatus memoryStatus) {
        this.memoryStatus = memoryStatus;
    }

    public MemoryStatus getMemoryStatus() {
        return this.memoryStatus;
    }

    public void setMemoryStatus(MemoryStatus memoryStatus) {
        this.memoryStatus = memoryStatus;
    }

    public String toString() {
        String string;
        StringBuilder sbA = a.a("MemoryWatchPoint{memoryStatus=");
        MemoryStatus memoryStatus = this.memoryStatus;
        if (memoryStatus != null) {
            string = memoryStatus.toString();
        } else {
            string = "";
        }
        sbA.append(string);
        sbA.append('}');
        return sbA.toString();
    }
}
