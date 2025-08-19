package com.bytedance.unitm.api;

/* loaded from: classes36.dex */
public interface IThermalStatusDetailListener {
    String getDescription();

    void onThermalStatusChanged(ThermalStatus thermalStatus);
}
