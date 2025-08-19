package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TabAvatarIconFilterModel {

    @SerializedName("filters")
    public List<String> filters;

    @SerializedName("follow_shop_filters")
    public List<String> followShopFilters;

    public final TabAvatarIconFilterModel copy(List<String> list, List<String> list2) {
        return new TabAvatarIconFilterModel(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabAvatarIconFilterModel)) {
            return false;
        }
        TabAvatarIconFilterModel tabAvatarIconFilterModel = (TabAvatarIconFilterModel) obj;
        return Intrinsics.areEqual(this.filters, tabAvatarIconFilterModel.filters) && Intrinsics.areEqual(this.followShopFilters, tabAvatarIconFilterModel.followShopFilters);
    }

    public int hashCode() {
        List<String> list = this.filters;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.followShopFilters;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabAvatarIconFilterModel(filters=");
        sb.append(this.filters);
        sb.append(", followShopFilters=");
        sb.append(this.followShopFilters);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getFilters() {
        return this.filters;
    }

    public final List<String> getFollowShopFilters() {
        return this.followShopFilters;
    }

    public TabAvatarIconFilterModel() {
        this(null, null);
    }

    public final void setFilters(List<String> list) {
        this.filters = list;
    }

    public final void setFollowShopFilters(List<String> list) {
        this.followShopFilters = list;
    }

    public TabAvatarIconFilterModel(List<String> list, List<String> list2) {
        this.filters = list;
        this.followShopFilters = list2;
    }
}
