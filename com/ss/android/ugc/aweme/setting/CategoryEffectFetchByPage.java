package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class CategoryEffectFetchByPage {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("fetch_next_page_row")
    public final int fetchNextPageRow;

    @SerializedName("first_fetch_count")
    public final int firstFetchCount;

    @SerializedName("next_fetch_count")
    public final int nextFetchCount;

    @SerializedName("panel_info_request_merge")
    public final boolean panelInfoRequestMerge;

    @SerializedName("slide_slip_fetch_next_page_count")
    public final int slideSlipFetchNextPageCount;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.firstFetchCount), Integer.valueOf(this.nextFetchCount), Integer.valueOf(this.fetchNextPageRow), Integer.valueOf(this.slideSlipFetchNextPageCount), Boolean.valueOf(this.panelInfoRequestMerge)};
    }

    public final CategoryEffectFetchByPage copy(boolean z, int i, int i2, int i3, int i4, boolean z2) {
        return new CategoryEffectFetchByPage(z, i, i2, i3, i4, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CategoryEffectFetchByPage) {
            return CheckNpe.checkEqual(((CategoryEffectFetchByPage) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CategoryEffectFetchByPage:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getFetchNextPageRow() {
        return this.fetchNextPageRow;
    }

    public final int getFirstFetchCount() {
        return this.firstFetchCount;
    }

    public final int getNextFetchCount() {
        return this.nextFetchCount;
    }

    public final boolean getPanelInfoRequestMerge() {
        return this.panelInfoRequestMerge;
    }

    public final int getSlideSlipFetchNextPageCount() {
        return this.slideSlipFetchNextPageCount;
    }

    public CategoryEffectFetchByPage() {
        this(false, 30, 15, 2, 5, false);
    }

    public CategoryEffectFetchByPage(boolean z, int i, int i2, int i3, int i4, boolean z2) {
        this.enable = z;
        this.firstFetchCount = i;
        this.nextFetchCount = i2;
        this.fetchNextPageRow = i3;
        this.slideSlipFetchNextPageCount = i4;
        this.panelInfoRequestMerge = z2;
    }
}
