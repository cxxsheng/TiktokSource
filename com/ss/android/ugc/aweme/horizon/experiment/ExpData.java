package com.ss.android.ugc.aweme.horizon.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes28.dex */
public final class ExpData {

    @SerializedName("search_commodity_enable")
    public final boolean searchCommodityEnable;

    @SerializedName("search_enable")
    public final boolean searchEnable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.searchCommodityEnable), Boolean.valueOf(this.searchEnable)};
    }

    public final ExpData copy(boolean z, boolean z2) {
        return new ExpData(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExpData) {
            return CheckNpe.checkEqual(((ExpData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ExpData:%s,%s", getObjects());
    }

    public final boolean getSearchCommodityEnable() {
        return this.searchCommodityEnable;
    }

    public final boolean getSearchEnable() {
        return this.searchEnable;
    }

    public ExpData() {
        this(false, false);
    }

    public ExpData(boolean z, boolean z2) {
        this.searchCommodityEnable = z;
        this.searchEnable = z2;
    }
}
