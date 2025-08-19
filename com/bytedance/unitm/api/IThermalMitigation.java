package com.bytedance.unitm.api;

/* loaded from: classes36.dex */
public interface IThermalMitigation {
    String getDescription();

    void handleThermalStatusDecrease(ThermalStatus thermalStatus);

    void handleThermalStatusIncrease(ThermalStatus thermalStatus);
}
