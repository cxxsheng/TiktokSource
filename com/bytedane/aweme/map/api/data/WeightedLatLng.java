package com.bytedane.aweme.map.api.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class WeightedLatLng {
    public final SimpleLatLng latLng;
    public final double weight;

    private Object[] getObjects() {
        return new Object[]{this.latLng, Double.valueOf(this.weight)};
    }

    public final WeightedLatLng copy(SimpleLatLng latLng, double d) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        return new WeightedLatLng(latLng, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WeightedLatLng) {
            return CheckNpe.checkEqual(((WeightedLatLng) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("WeightedLatLng:%s,%s", getObjects());
    }

    public final SimpleLatLng getLatLng() {
        return this.latLng;
    }

    public final double getWeight() {
        return this.weight;
    }

    public WeightedLatLng(SimpleLatLng latLng, double d) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        this.latLng = latLng;
        this.weight = d;
    }
}
