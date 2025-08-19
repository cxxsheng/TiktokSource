package com.ss.android.ugc.aweme.images;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageFilterInfo implements Serializable {

    @SerializedName("compareKey")
    public String compareKey;

    @SerializedName("filterId")
    public String filterId;

    @SerializedName("filterIntensityRatio")
    public float filterIntensityRatio;

    @SerializedName("filterLabel")
    public String filterLabel;
    public String filterName;

    @SerializedName("filterResId")
    public String filterResId;

    public final String getCompareKey() {
        return this.compareKey;
    }

    public final String getFilterId() {
        return this.filterId;
    }

    public final float getFilterIntensityRatio() {
        return this.filterIntensityRatio;
    }

    public final String getFilterLabel() {
        return this.filterLabel;
    }

    public final String getFilterName() {
        return this.filterName;
    }

    public final String getFilterResId() {
        return this.filterResId;
    }

    public final void setCompareKey(String str) {
        this.compareKey = str;
    }

    public final void setFilterIntensityRatio(float f) {
        this.filterIntensityRatio = f;
    }

    public final void setFilterLabel(String str) {
        this.filterLabel = str;
    }

    public final void setFilterName(String str) {
        this.filterName = str;
    }

    public final void setFilterId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filterId = str;
    }

    public final void setFilterResId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filterResId = str;
    }

    public ImageFilterInfo(String filterId, String str, String filterResId, float f, String str2, String str3) {
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        Intrinsics.checkNotNullParameter(filterResId, "filterResId");
        this.filterId = filterId;
        this.filterLabel = str;
        this.filterResId = filterResId;
        this.filterIntensityRatio = f;
        this.compareKey = str2;
        this.filterName = str3;
    }
}
