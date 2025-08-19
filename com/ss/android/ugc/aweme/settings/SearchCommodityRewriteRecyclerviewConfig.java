package com.ss.android.ugc.aweme.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class SearchCommodityRewriteRecyclerviewConfig {

    @SerializedName("search_commodity_card_rewrite_recyclerview_enable")
    public final boolean enable;

    @SerializedName("enable_add_notify_protection")
    public final boolean enableAddNotifyProtection;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.enableAddNotifyProtection)};
    }

    public final SearchCommodityRewriteRecyclerviewConfig copy(boolean z, boolean z2) {
        return new SearchCommodityRewriteRecyclerviewConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchCommodityRewriteRecyclerviewConfig) {
            return CheckNpe.checkEqual(((SearchCommodityRewriteRecyclerviewConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchCommodityRewriteRecyclerviewConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableAddNotifyProtection() {
        return this.enableAddNotifyProtection;
    }

    public SearchCommodityRewriteRecyclerviewConfig() {
        this(true, true);
    }

    public SearchCommodityRewriteRecyclerviewConfig(boolean z, boolean z2) {
        this.enable = z;
        this.enableAddNotifyProtection = z2;
    }
}
