package com.ss.android.ugc.aweme.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class SearchCommodityTabRequestRollBackConfig {

    @SerializedName("change_open")
    public final boolean changeOpen;

    @SerializedName("saas_change_open")
    public final boolean saasChangeOpen;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.saasChangeOpen), Boolean.valueOf(this.changeOpen)};
    }

    public final SearchCommodityTabRequestRollBackConfig copy(boolean z, boolean z2) {
        return new SearchCommodityTabRequestRollBackConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchCommodityTabRequestRollBackConfig) {
            return CheckNpe.checkEqual(((SearchCommodityTabRequestRollBackConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchCommodityTabRequestRollBackConfig:%s,%s", getObjects());
    }

    public final boolean getChangeOpen() {
        return this.changeOpen;
    }

    public final boolean getSaasChangeOpen() {
        return this.saasChangeOpen;
    }

    public SearchCommodityTabRequestRollBackConfig() {
        this(true, true);
    }

    public SearchCommodityTabRequestRollBackConfig(boolean z, boolean z2) {
        this.saasChangeOpen = z;
        this.changeOpen = z2;
    }
}
