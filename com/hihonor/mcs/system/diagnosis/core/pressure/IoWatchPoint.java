package com.hihonor.mcs.system.diagnosis.core.pressure;

import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class IoWatchPoint implements Serializable {
    public static final long serialVersionUID = -6350019757070553167L;
    public IoStatus ioStatus;

    public enum IoStatus {
        IO_STATUS_NONE,
        IO_STATUS_LOW,
        IO_STATUS_MEDIUM,
        IO_STATUS_HIGH
    }

    public IoWatchPoint() {
    }

    public IoWatchPoint(IoStatus ioStatus) {
        this.ioStatus = ioStatus;
    }

    public IoStatus getIoStatus() {
        return this.ioStatus;
    }

    public void setIoStatus(IoStatus ioStatus) {
        this.ioStatus = ioStatus;
    }

    public String toString() {
        String string;
        StringBuilder sbA = a.a("IoWatchPoint{ioStatus=");
        IoStatus ioStatus = this.ioStatus;
        if (ioStatus != null) {
            string = ioStatus.toString();
        } else {
            string = "";
        }
        sbA.append(string);
        sbA.append('}');
        return sbA.toString();
    }
}
