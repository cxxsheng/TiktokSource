package com.bytedane.aweme.map.api.strategy.heatmap;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class HeatMapBridgeConfig {
    public final float threshold;
    public final float time;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.time), Float.valueOf(this.threshold)};
    }

    public final HeatMapBridgeConfig copy(float f, float f2) {
        return new HeatMapBridgeConfig(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HeatMapBridgeConfig) {
            return CheckNpe.checkEqual(((HeatMapBridgeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HeatMapBridgeConfig:%s,%s", getObjects());
    }

    public final float getThreshold() {
        return this.threshold;
    }

    public final float getTime() {
        return this.time;
    }

    public HeatMapBridgeConfig(float f, float f2) {
        this.time = f;
        this.threshold = f2;
    }
}
