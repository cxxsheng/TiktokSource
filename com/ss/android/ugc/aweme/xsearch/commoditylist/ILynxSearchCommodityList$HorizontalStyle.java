package com.ss.android.ugc.aweme.xsearch.commoditylist;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class ILynxSearchCommodityList$HorizontalStyle implements Serializable {

    @SerializedName("itemHorizontalSpace")
    public float itemHorizontalSpace;

    @SerializedName("itemVerticalSpace")
    public float itemVerticalSpace;

    @SerializedName("leftMargin")
    public float leftMargin;

    @SerializedName("rightMargin")
    public float rightMargin;

    public final float getItemHorizontalSpace() {
        return this.itemHorizontalSpace;
    }

    public final float getItemVerticalSpace() {
        return this.itemVerticalSpace;
    }

    public final float getLeftMargin() {
        return this.leftMargin;
    }

    public final float getRightMargin() {
        return this.rightMargin;
    }

    public ILynxSearchCommodityList$HorizontalStyle() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void setItemHorizontalSpace(float f) {
        this.itemHorizontalSpace = f;
    }

    public final void setItemVerticalSpace(float f) {
        this.itemVerticalSpace = f;
    }

    public final void setLeftMargin(float f) {
        this.leftMargin = f;
    }

    public final void setRightMargin(float f) {
        this.rightMargin = f;
    }

    public ILynxSearchCommodityList$HorizontalStyle(float f, float f2, float f3, float f4) {
        this.leftMargin = f;
        this.rightMargin = f2;
        this.itemHorizontalSpace = f3;
        this.itemVerticalSpace = f4;
    }
}
