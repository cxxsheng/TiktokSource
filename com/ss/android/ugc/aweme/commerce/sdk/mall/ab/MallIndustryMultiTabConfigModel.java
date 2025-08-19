package com.ss.android.ugc.aweme.commerce.sdk.mall.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MallIndustryMultiTabConfigModel {

    @SerializedName("clear_industry_follow_filters_while_refresh")
    public final boolean clearIndustryFollowFiltersWhileRefresh;

    @SerializedName("disable_industry_follow_common_impression")
    public final boolean disableIndustryFollowCommonImpression;

    @SerializedName("request_page_count_of_follow_tab")
    public final int requestPageCountOfFollowTab;

    @SerializedName("mall_industry_sub_tab_skylight_refresh_ts")
    public final long subTabSkylightRefreshTs;

    @SerializedName("mall_industry_sub_tab_total_refresh_ts")
    public final long subTabTotalRefreshTs;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.subTabSkylightRefreshTs), Long.valueOf(this.subTabTotalRefreshTs), Boolean.valueOf(this.disableIndustryFollowCommonImpression), Boolean.valueOf(this.clearIndustryFollowFiltersWhileRefresh), Integer.valueOf(this.requestPageCountOfFollowTab)};
    }

    public final MallIndustryMultiTabConfigModel copy(long j, long j2, boolean z, boolean z2, int i) {
        return new MallIndustryMultiTabConfigModel(j, j2, z, z2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MallIndustryMultiTabConfigModel) {
            return CheckNpe.checkEqual(((MallIndustryMultiTabConfigModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MallIndustryMultiTabConfigModel:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getClearIndustryFollowFiltersWhileRefresh() {
        return this.clearIndustryFollowFiltersWhileRefresh;
    }

    public final boolean getDisableIndustryFollowCommonImpression() {
        return this.disableIndustryFollowCommonImpression;
    }

    public final int getRequestPageCountOfFollowTab() {
        return this.requestPageCountOfFollowTab;
    }

    public final long getSubTabSkylightRefreshTs() {
        return this.subTabSkylightRefreshTs;
    }

    public final long getSubTabTotalRefreshTs() {
        return this.subTabTotalRefreshTs;
    }

    public MallIndustryMultiTabConfigModel() {
        this(300L, 300L, true, false, 10);
    }

    public MallIndustryMultiTabConfigModel(long j, long j2, boolean z, boolean z2, int i) {
        this.subTabSkylightRefreshTs = j;
        this.subTabTotalRefreshTs = j2;
        this.disableIndustryFollowCommonImpression = z;
        this.clearIndustryFollowFiltersWhileRefresh = z2;
        this.requestPageCountOfFollowTab = i;
    }
}
