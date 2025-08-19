package com.hihonor.mcs.system.diagnosis.core.powerthermal;

import com.hihonor.mcs.system.diagnosis.core.BasePayload;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public class PowerThermalPayload extends BasePayload {
    public static final long serialVersionUID = -5621112259542744996L;
    public List<PowerThermalMetric> powerThermalMetrics = new ArrayList();

    public List<PowerThermalMetric> getPowerThermalMetrics() {
        return this.powerThermalMetrics;
    }

    public void setPowerThermalMetrics(List<PowerThermalMetric> list) {
        this.powerThermalMetrics = list;
    }
}
