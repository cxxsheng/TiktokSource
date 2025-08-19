package com.bytedance.unitm.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unitm.util.TLog;

/* loaded from: classes36.dex */
public class SimpleThermalMitigation implements IThermalMitigation {
    @Override // com.bytedance.unitm.api.IThermalMitigation
    public String getDescription() {
        return "simple mitigaton";
    }

    @Override // com.bytedance.unitm.api.IThermalMitigation
    public void handleThermalStatusDecrease(ThermalStatus thermalStatus) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("simple handleThermalStatusDecrease, status:");
        sb.append(thermalStatus);
        TLog.i(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.unitm.api.IThermalMitigation
    public void handleThermalStatusIncrease(ThermalStatus thermalStatus) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("simple handleThermalStatusIncrease, status:");
        sb.append(thermalStatus);
        TLog.i(StringBuilderCache.release(sb));
    }
}
