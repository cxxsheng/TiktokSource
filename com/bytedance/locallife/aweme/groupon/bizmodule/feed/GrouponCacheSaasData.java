package com.bytedance.locallife.aweme.groupon.bizmodule.feed;

import X.C975320bNX;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponCacheSaasData {

    @SerializedName("diamondCacheList")
    public final List<NearbyC2CardData> diamondCacheList;

    @SerializedName("feedTabConfig")
    public final FeedTabConfig feedTabConfig;

    @SerializedName("saasFeedData")
    public final C975320bNX saasFeedData;

    @SerializedName("searchStyleConfig")
    public final NearbyC2SearchStyleConfig searchStyleConfig;

    @SerializedName("tabActivityBackground")
    public final TabActivityBgStruct tabActivityBg;

    public final GrouponCacheSaasData copy(C975320bNX c975320bNX, List<? extends NearbyC2CardData> list, FeedTabConfig feedTabConfig, TabActivityBgStruct tabActivityBgStruct, NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig) {
        return new GrouponCacheSaasData(c975320bNX, list, feedTabConfig, tabActivityBgStruct, nearbyC2SearchStyleConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponCacheSaasData)) {
            return false;
        }
        GrouponCacheSaasData grouponCacheSaasData = (GrouponCacheSaasData) obj;
        return Intrinsics.areEqual(this.saasFeedData, grouponCacheSaasData.saasFeedData) && Intrinsics.areEqual(this.diamondCacheList, grouponCacheSaasData.diamondCacheList) && Intrinsics.areEqual(this.feedTabConfig, grouponCacheSaasData.feedTabConfig) && Intrinsics.areEqual(this.tabActivityBg, grouponCacheSaasData.tabActivityBg) && Intrinsics.areEqual(this.searchStyleConfig, grouponCacheSaasData.searchStyleConfig);
    }

    public int hashCode() {
        C975320bNX c975320bNX = this.saasFeedData;
        int iHashCode = (c975320bNX == null ? 0 : c975320bNX.hashCode()) * 31;
        List<NearbyC2CardData> list = this.diamondCacheList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        FeedTabConfig feedTabConfig = this.feedTabConfig;
        int iHashCode3 = (iHashCode2 + (feedTabConfig == null ? 0 : feedTabConfig.hashCode())) * 31;
        TabActivityBgStruct tabActivityBgStruct = this.tabActivityBg;
        int iHashCode4 = (iHashCode3 + (tabActivityBgStruct == null ? 0 : tabActivityBgStruct.hashCode())) * 31;
        NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig = this.searchStyleConfig;
        return iHashCode4 + (nearbyC2SearchStyleConfig != null ? nearbyC2SearchStyleConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponCacheSaasData(saasFeedData=");
        sb.append(this.saasFeedData);
        sb.append(", diamondCacheList=");
        sb.append(this.diamondCacheList);
        sb.append(", feedTabConfig=");
        sb.append(this.feedTabConfig);
        sb.append(", tabActivityBg=");
        sb.append(this.tabActivityBg);
        sb.append(", searchStyleConfig=");
        sb.append(this.searchStyleConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NearbyC2CardData> getDiamondCacheList() {
        return this.diamondCacheList;
    }

    public final FeedTabConfig getFeedTabConfig() {
        return this.feedTabConfig;
    }

    public final C975320bNX getSaasFeedData() {
        return this.saasFeedData;
    }

    public final NearbyC2SearchStyleConfig getSearchStyleConfig() {
        return this.searchStyleConfig;
    }

    public final TabActivityBgStruct getTabActivityBg() {
        return this.tabActivityBg;
    }

    public GrouponCacheSaasData() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GrouponCacheSaasData(C975320bNX c975320bNX, List<? extends NearbyC2CardData> list, FeedTabConfig feedTabConfig, TabActivityBgStruct tabActivityBgStruct, NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig) {
        this.saasFeedData = c975320bNX;
        this.diamondCacheList = list;
        this.feedTabConfig = feedTabConfig;
        this.tabActivityBg = tabActivityBgStruct;
        this.searchStyleConfig = nearbyC2SearchStyleConfig;
    }
}
