package com.bytedance.unitm.api;

import android.util.Pair;
import java.util.List;

/* loaded from: classes36.dex */
public interface IThermalStatusManager {
    void addThermalStatusDetailListener(IThermalStatusDetailListener iThermalStatusDetailListener);

    void addThermalStatusListener(IThermalStatusListener iThermalStatusListener);

    void addThermalSurgeListener(IThermalSurgeListener iThermalSurgeListener, float f, long j);

    float getCurrentBatteryTemp();

    ThermalStatusConfig getCurrentConfig();

    int getCurrentThermalStatus();

    ThermalStatus getCurrentThermalStatusDetail();

    void removeThermalStatusDetailListener(IThermalStatusDetailListener iThermalStatusDetailListener);

    void removeThermalStatusListener(IThermalStatusListener iThermalStatusListener);

    void removeThermalSurgeListener(IThermalSurgeListener iThermalSurgeListener);

    void setBatteryThermalThresholdList(List<Pair<Float, Float>> list);

    void setDebugTemp(float f);

    void updateConfig(ThermalStatusConfig thermalStatusConfig);
}
