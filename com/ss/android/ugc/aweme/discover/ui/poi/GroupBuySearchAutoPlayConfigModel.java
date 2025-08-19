package com.ss.android.ugc.aweme.discover.ui.poi;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes15.dex */
public final class GroupBuySearchAutoPlayConfigModel {

    @SerializedName("card_active_ratio")
    public final float cardActiveRatio;

    @SerializedName("should_filter_static_card")
    public final int filterStaticCard;

    @SerializedName("should_active_minheight")
    public final int minSize;

    @SerializedName("active_region_bottom")
    public final float regionBottom;

    @SerializedName("active_region_top")
    public final float regionTop;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.regionTop), Float.valueOf(this.regionBottom), Integer.valueOf(this.minSize), Integer.valueOf(this.filterStaticCard), Float.valueOf(this.cardActiveRatio)};
    }

    public final GroupBuySearchAutoPlayConfigModel copy(float f, float f2, int i, int i2, float f3) {
        return new GroupBuySearchAutoPlayConfigModel(f, f2, i, i2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GroupBuySearchAutoPlayConfigModel) {
            return CheckNpe.checkEqual(((GroupBuySearchAutoPlayConfigModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GroupBuySearchAutoPlayConfigModel:%s,%s,%s,%s,%s", getObjects());
    }

    public final float getCardActiveRatio() {
        return this.cardActiveRatio;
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

    public GroupBuySearchAutoPlayConfigModel() {
        this(0.0f, 1.0f, 150, 1, 0.3f);
    }

    public GroupBuySearchAutoPlayConfigModel(float f, float f2, int i, int i2, float f3) {
        this.regionTop = f;
        this.regionBottom = f2;
        this.minSize = i;
        this.filterStaticCard = i2;
        this.cardActiveRatio = f3;
    }
}
