package com.hihonor.mcs.system.diagnosis.core.pressure;

import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class TemperatureWatchPoint implements Serializable {
    public static final long serialVersionUID = 6248896927332289762L;
    public TemperatureStatus temperatureStatus;

    public enum TemperatureStatus {
        THERMAL_STATUS_NONE,
        THERMAL_STATUS_LIGHT,
        THERMAL_STATUS_MODERATE,
        THERMAL_STATUS_SEVERE,
        THERMAL_STATUS_CRITICAL
    }

    public TemperatureWatchPoint() {
    }

    public TemperatureWatchPoint(TemperatureStatus temperatureStatus) {
        this.temperatureStatus = temperatureStatus;
    }

    public TemperatureStatus getTemperatureStatus() {
        return this.temperatureStatus;
    }

    public void setTemperatureStatus(TemperatureStatus temperatureStatus) {
        this.temperatureStatus = this.temperatureStatus;
    }

    public String toString() {
        String string;
        StringBuilder sbA = a.a("TemperatureWatchPoint{temperatureStatus=");
        TemperatureStatus temperatureStatus = this.temperatureStatus;
        if (temperatureStatus != null) {
            string = temperatureStatus.toString();
        } else {
            string = "";
        }
        sbA.append(string);
        sbA.append('}');
        return sbA.toString();
    }
}
