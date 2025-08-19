package com.bytedane.aweme.map.api.data;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HeatMapConfig {
    public final int[] colorArray;
    public final List<WeightedLatLng> data;
    public final int radius;
    public final float[] stepArray;
    public final int zIndex;

    public final int[] getColorArray() {
        return this.colorArray;
    }

    public final List<WeightedLatLng> getData() {
        return this.data;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final float[] getStepArray() {
        return this.stepArray;
    }

    public final int getZIndex() {
        return this.zIndex;
    }

    public HeatMapConfig(List<WeightedLatLng> data, int i, int i2, int[] colorArray, float[] stepArray) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(colorArray, "colorArray");
        Intrinsics.checkNotNullParameter(stepArray, "stepArray");
        this.data = data;
        this.radius = i;
        this.zIndex = i2;
        this.colorArray = colorArray;
        this.stepArray = stepArray;
    }
}
