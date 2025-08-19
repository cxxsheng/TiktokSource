package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FeedBoxBannerSceneInfo implements Serializable {

    @SerializedName("banner_scene_type")
    public final Integer bannerSceneType;

    @SerializedName("head_img_product_id")
    public final String headImgProductId;

    @SerializedName("search_force_insert_info")
    public final String searchForceInsertInfo;

    @SerializedName("switch_sort_params")
    public final SelectItemStatus switchSortParams;

    @SerializedName("switch_tab_info")
    public final TabFeedModel switchTabInfo;

    public final FeedBoxBannerSceneInfo copy(Integer num, String str, String str2, TabFeedModel tabFeedModel, SelectItemStatus selectItemStatus) {
        return new FeedBoxBannerSceneInfo(num, str, str2, tabFeedModel, selectItemStatus);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedBoxBannerSceneInfo)) {
            return false;
        }
        FeedBoxBannerSceneInfo feedBoxBannerSceneInfo = (FeedBoxBannerSceneInfo) obj;
        return Intrinsics.areEqual(this.bannerSceneType, feedBoxBannerSceneInfo.bannerSceneType) && Intrinsics.areEqual(this.headImgProductId, feedBoxBannerSceneInfo.headImgProductId) && Intrinsics.areEqual(this.searchForceInsertInfo, feedBoxBannerSceneInfo.searchForceInsertInfo) && Intrinsics.areEqual(this.switchTabInfo, feedBoxBannerSceneInfo.switchTabInfo) && Intrinsics.areEqual(this.switchSortParams, feedBoxBannerSceneInfo.switchSortParams);
    }

    public int hashCode() {
        Integer num = this.bannerSceneType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.headImgProductId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.searchForceInsertInfo;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TabFeedModel tabFeedModel = this.switchTabInfo;
        int iHashCode4 = (iHashCode3 + (tabFeedModel == null ? 0 : tabFeedModel.hashCode())) * 31;
        SelectItemStatus selectItemStatus = this.switchSortParams;
        return iHashCode4 + (selectItemStatus != null ? selectItemStatus.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedBoxBannerSceneInfo(bannerSceneType=");
        sb.append(this.bannerSceneType);
        sb.append(", headImgProductId=");
        sb.append(this.headImgProductId);
        sb.append(", searchForceInsertInfo=");
        sb.append(this.searchForceInsertInfo);
        sb.append(", switchTabInfo=");
        sb.append(this.switchTabInfo);
        sb.append(", switchSortParams=");
        sb.append(this.switchSortParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBannerSceneType() {
        return this.bannerSceneType;
    }

    public final String getHeadImgProductId() {
        return this.headImgProductId;
    }

    public final String getSearchForceInsertInfo() {
        return this.searchForceInsertInfo;
    }

    public final SelectItemStatus getSwitchSortParams() {
        return this.switchSortParams;
    }

    public final TabFeedModel getSwitchTabInfo() {
        return this.switchTabInfo;
    }

    public FeedBoxBannerSceneInfo() {
        this(null, null, null, null, null);
    }

    public FeedBoxBannerSceneInfo(Integer num, String str, String str2, TabFeedModel tabFeedModel, SelectItemStatus selectItemStatus) {
        this.bannerSceneType = num;
        this.headImgProductId = str;
        this.searchForceInsertInfo = str2;
        this.switchTabInfo = tabFeedModel;
        this.switchSortParams = selectItemStatus;
    }
}
