package com.bytedane.aweme.map.api.strategy.tile;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class TileConfig {
    public final float minZoomLevel;
    public final int preloadRadiusX;
    public final int preloadRadiusY;
    public final float zoomStep;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.zoomStep), Float.valueOf(this.minZoomLevel), Integer.valueOf(this.preloadRadiusX), Integer.valueOf(this.preloadRadiusY)};
    }

    public final TileConfig copy(float f, float f2, int i, int i2) {
        return new TileConfig(f, f2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TileConfig) {
            return CheckNpe.checkEqual(((TileConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TileConfig:%s,%s,%s,%s", getObjects());
    }

    public final float getMinZoomLevel() {
        return this.minZoomLevel;
    }

    public final int getPreloadRadiusX() {
        return this.preloadRadiusX;
    }

    public final int getPreloadRadiusY() {
        return this.preloadRadiusY;
    }

    public final float getZoomStep() {
        return this.zoomStep;
    }

    public TileConfig(float f, float f2, int i, int i2) {
        this.zoomStep = f;
        this.minZoomLevel = f2;
        this.preloadRadiusX = i;
        this.preloadRadiusY = i2;
    }
}
