package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Filter implements Serializable {

    @SerializedName("adjust_params")
    public final List<Object> adjust_params;

    @SerializedName("apply_type")
    public final int apply_type;

    @SerializedName("key")
    public final String key;

    @SerializedName("materialInfo")
    public final MaterialInfo materialInfo;

    @SerializedName("name")
    public final String name;

    @SerializedName("timerange")
    public final Timerange timerange;

    @SerializedName("value")
    public final double value;

    private Object[] getObjects() {
        return new Object[]{this.adjust_params, Integer.valueOf(this.apply_type), this.key, this.materialInfo, this.name, this.timerange, Double.valueOf(this.value)};
    }

    public final Filter copy(List<? extends Object> adjust_params, int i, String key, MaterialInfo materialInfo, String name, Timerange timerange, double d) {
        Intrinsics.checkNotNullParameter(adjust_params, "adjust_params");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(timerange, "timerange");
        return new Filter(adjust_params, i, key, materialInfo, name, timerange, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Filter) {
            return CheckNpe.checkEqual(((Filter) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Filter:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final List<Object> getAdjust_params() {
        return this.adjust_params;
    }

    public final int getApply_type() {
        return this.apply_type;
    }

    public final String getKey() {
        return this.key;
    }

    public final MaterialInfo getMaterialInfo() {
        return this.materialInfo;
    }

    public final String getName() {
        return this.name;
    }

    public final Timerange getTimerange() {
        return this.timerange;
    }

    public final double getValue() {
        return this.value;
    }

    public Filter(List<? extends Object> adjust_params, int i, String key, MaterialInfo materialInfo, String name, Timerange timerange, double d) {
        Intrinsics.checkNotNullParameter(adjust_params, "adjust_params");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(timerange, "timerange");
        this.adjust_params = adjust_params;
        this.apply_type = i;
        this.key = key;
        this.materialInfo = materialInfo;
        this.name = name;
        this.timerange = timerange;
        this.value = d;
    }
}
