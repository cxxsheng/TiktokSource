package com.ss.android.ugc.aweme.recuser.core.api.resp;

import X.C407420FrV;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes33.dex */
public class RecommendList extends BaseResponse implements Serializable {

    @SerializedName("banners")
    public List<RecommendCampaignBanner> campaignBannerList;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("insert_users")
    public RecommendInsertCellStruct insertCellStruct;

    @SerializedName("item_list_params")
    public String itemListParams;

    @SerializedName("load_more_params")
    public String loadMoreParams;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("new_user_count")
    public int newUserCount;

    @SerializedName("user_extra_list")
    public List<C407420FrV> recommendFollowList;

    @SerializedName("rid")
    public String rid;

    @SerializedName("strategy_type")
    public int strategyType;

    @SerializedName("user_list")
    public List<User> userList;

    public List<RecommendCampaignBanner> getCampaignBannerList() {
        return this.campaignBannerList;
    }

    public int getCursor() {
        return this.cursor;
    }

    public RecommendInsertCellStruct getInsertCellStruct() {
        return this.insertCellStruct;
    }

    public String getItemListParams() {
        return this.itemListParams;
    }

    public String getLoadMoreParams() {
        return this.loadMoreParams;
    }

    public LogPbBean getLogPb() {
        return this.logPb;
    }

    public int getNewUserCount() {
        return this.newUserCount;
    }

    public List<C407420FrV> getRecommendFollowList() {
        return this.recommendFollowList;
    }

    public String getRid() {
        return this.rid;
    }

    public int getStrategyType() {
        return this.strategyType;
    }

    public boolean hasMore() {
        return this.hasMore;
    }

    public List<User> getUserList() {
        if (this.userList == null) {
            this.userList = new ArrayList(0);
        }
        return this.userList;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendList{userList=");
        sb.append(this.userList);
        sb.append(", recommendFollowList=");
        sb.append(this.recommendFollowList);
        sb.append(", rid='");
        sb.append(this.rid);
        sb.append('\'');
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", newUserCount=");
        sb.append(this.newUserCount);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(", strategyType=");
        sb.append(this.strategyType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public RecommendList m951clone() {
        RecommendList recommendList = new RecommendList();
        ArrayList arrayList = new ArrayList();
        if (!CollectionUtils.isEmpty(this.userList)) {
            for (User user : this.userList) {
                if (user != null) {
                    arrayList.add(user.m949clone());
                }
            }
        }
        recommendList.userList = arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (!CollectionUtils.isEmpty(this.recommendFollowList)) {
            for (C407420FrV c407420FrV : this.recommendFollowList) {
                if (c407420FrV != null) {
                    arrayList2.add(c407420FrV.clone());
                }
            }
        }
        recommendList.recommendFollowList = arrayList2;
        recommendList.rid = this.rid;
        recommendList.cursor = this.cursor;
        recommendList.hasMore = this.hasMore;
        recommendList.newUserCount = this.newUserCount;
        recommendList.extra = this.extra;
        recommendList.status_code = this.status_code;
        recommendList.status_msg = this.status_msg;
        recommendList.error_code = this.error_code;
        recommendList.logPb = this.logPb;
        recommendList.strategyType = this.strategyType;
        return recommendList;
    }

    public void setCampaignBannerList(List<RecommendCampaignBanner> list) {
        this.campaignBannerList = list;
    }

    public void setCursor(int i) {
        this.cursor = i;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setInsertCellStruct(RecommendInsertCellStruct recommendInsertCellStruct) {
        this.insertCellStruct = recommendInsertCellStruct;
    }

    public void setItemListParams(String str) {
        this.itemListParams = str;
    }

    public void setLoadMoreParams(String str) {
        this.loadMoreParams = str;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setNewUserCount(int i) {
        this.newUserCount = i;
    }

    public void setRecommendFollowList(List<C407420FrV> list) {
        this.recommendFollowList = list;
    }

    public void setRid(String str) {
        this.rid = str;
    }

    public void setStrategyType(int i) {
        this.strategyType = i;
    }

    public void setUserList(List<User> list) {
        this.userList = list;
    }
}
