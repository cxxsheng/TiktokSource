package com.ss.android.ugc.aweme.search.components.absettings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes15.dex */
public final class SearchAutoPlayConfig {

    @SerializedName("should_filter_static_card")
    public final int filterStaticCard;

    @SerializedName("should_active_minheight")
    public final int minSize;

    @SerializedName("active_region_bottom")
    public final float regionBottom;

    @SerializedName("active_region_top")
    public final float regionTop;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.regionTop), Float.valueOf(this.regionBottom), Integer.valueOf(this.minSize), Integer.valueOf(this.filterStaticCard)};
    }

    public final SearchAutoPlayConfig copy(float f, float f2, int i, int i2) {
        return new SearchAutoPlayConfig(f, f2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchAutoPlayConfig) {
            return CheckNpe.checkEqual(((SearchAutoPlayConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchAutoPlayConfig:%s,%s,%s,%s", getObjects());
    }

    public final int getFilterStaticCard() {
        return this.filterStaticCard;
    }

    public final int getMinSize() {
        return this.minSize;
    }

    public final float getRegionBottom() {
        return this.regionBottom;
    }

    public final float getRegionTop() {
        return this.regionTop;
    }

    public SearchAutoPlayConfig() {
        this(0.0f, 1.0f, 150, 0);
    }

    public SearchAutoPlayConfig(float f, float f2, int i, int i2) {
        this.regionTop = f;
        this.regionBottom = f2;
        this.minSize = i;
        this.filterStaticCard = i2;
    }
}
