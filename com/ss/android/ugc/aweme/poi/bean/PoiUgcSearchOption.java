package com.ss.android.ugc.aweme.poi.bean;

import X.C1914510zoM;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class PoiUgcSearchOption implements Serializable {
    public static final C1914510zoM Companion = new Object() { // from class: X.0zoM
    };
    public static final long serialVersionUID = 1;

    @SerializedName("filter_by")
    public int filterBy;

    @SerializedName("impression_id")
    public long impressionId;

    @SerializedName("option_type")
    public int optionType;

    @SerializedName("sort_by")
    public int sortBy;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.optionType), Integer.valueOf(this.sortBy), Integer.valueOf(this.filterBy), Long.valueOf(this.impressionId)};
    }

    public final PoiUgcSearchOption copy(int i, int i2, int i3, long j) {
        return new PoiUgcSearchOption(i, i2, i3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiUgcSearchOption) {
            return CheckNpe.checkEqual(((PoiUgcSearchOption) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiUgcSearchOption:%s,%s,%s,%s", LIZ());
    }

    public final int getFilterBy() {
        return this.filterBy;
    }

    public final long getImpressionId() {
        return this.impressionId;
    }

    public final int getOptionType() {
        return this.optionType;
    }

    public final int getSortBy() {
        return this.sortBy;
    }

    public PoiUgcSearchOption() {
        this(0, 0, 0, 0L);
    }

    public final void setFilterBy(int i) {
        this.filterBy = i;
    }

    public final void setImpressionId(long j) {
        this.impressionId = j;
    }

    public final void setOptionType(int i) {
        this.optionType = i;
    }

    public final void setSortBy(int i) {
        this.sortBy = i;
    }

    public PoiUgcSearchOption(int i, int i2, int i3, long j) {
        this.optionType = i;
        this.sortBy = i2;
        this.filterBy = i3;
        this.impressionId = j;
    }
}
