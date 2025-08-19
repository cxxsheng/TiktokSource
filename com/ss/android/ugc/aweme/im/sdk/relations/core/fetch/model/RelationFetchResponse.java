package com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model;

import X.C084O;
import X.C0AD1;
import X.C1082780eAr;
import X.C1842020xvR;
import X.C1845030y0I;
import X.C1845040y0J;
import X.C1849700y7p;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;

/* loaded from: classes31.dex */
public class RelationFetchResponse extends BaseResponse {

    @SerializedName("abnormal_sorted")
    public int abnormalSorted = -1;

    @SerializedName("today_not_consecutive_chat_info")
    public List<C1845030y0I> consecutiveChatInfos;

    @SerializedName("followings")
    public List<IMUser> followings;

    @SerializedName("group_recent_share_day_sort")
    public List<C1845040y0J> groupRecentShareDayList;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("hotsoon_hide_text")
    public String hotSoonNotice;

    @SerializedName("hotsoon_hide_en_text")
    public String hotSoonNoticeEn;

    @SerializedName("max_time")
    public long maxTime;

    @SerializedName("min_time")
    public long minTime;

    @SerializedName("mix_recent_share_abnormal")
    public boolean mixRecentShareAbnormal;

    @SerializedName("mix_recent_share_day_sort")
    public List<C1845040y0J> mixRecentShareDayList;

    @SerializedName("mix_recent_share_permenent")
    public Boolean mixRecentSharePermenet;

    @SerializedName("mix_recent_share_users")
    public List<C1845030y0I> mixRecentShareUsers;

    @SerializedName("next_req_count")
    public int nextReqCount;

    @SerializedName("not_show_user")
    public ReduceRecommendInfo notShowUser;

    @SerializedName("not_show_user_v2")
    public ReduceRecommendInfo notShowUserV2;

    @SerializedName("owner_sec_uid")
    public String ownerSecUid;

    @SerializedName("real_network")
    public C1849700y7p realNetwork;

    @SerializedName("recent_share_users")
    public C084O recentShareBody;

    @SerializedName("recent_share_groups")
    public List<C1845030y0I> recentShareGroupsInfo;

    @SerializedName("remove_share_panel_info")
    public List<C1082780eAr> removeSharePanelInfo;

    @SerializedName("single_recent_share_users")
    public List<C1845030y0I> singleRecentShareUsers;

    @SerializedName("sort_intimacy_groups")
    public List<C1842020xvR> sortIntimacyGroupChatInfos;

    @SerializedName("sorted_info")
    public List<C1842020xvR> sortedInfo;

    @SerializedName("sorted_social_network_info")
    public C0AD1 sortedSocialNetworkInfo;

    @SerializedName("update_active_timestamp")
    public long updateActiveTimeStamp;

    @SerializedName("update_remove_share_panel")
    public Boolean updateRemoveSharePanel;

    @SerializedName("with_recent_share_day")
    public Boolean withRecentShareDay;

    public int getAbnormalSorted() {
        return this.abnormalSorted;
    }

    public List<C1845030y0I> getConsecutiveChatInfos() {
        return this.consecutiveChatInfos;
    }

    public List<IMUser> getFollowings() {
        return this.followings;
    }

    public List<C1845040y0J> getGroupRecentShareDayList() {
        return this.groupRecentShareDayList;
    }

    public int getHasMore() {
        return this.hasMore;
    }

    public String getHotSoonNotice() {
        return this.hotSoonNotice;
    }

    public String getHotSoonNoticeEn() {
        return this.hotSoonNoticeEn;
    }

    public long getMaxTime() {
        return this.maxTime;
    }

    public long getMinTime() {
        return this.minTime;
    }

    public boolean getMixRecentShareAbnormal() {
        return this.mixRecentShareAbnormal;
    }

    public List<C1845040y0J> getMixRecentShareDayList() {
        return this.mixRecentShareDayList;
    }

    public Boolean getMixRecentSharePermenet() {
        return this.mixRecentSharePermenet;
    }

    public List<C1845030y0I> getMixRecentShareUsers() {
        return this.mixRecentShareUsers;
    }

    public int getNextReqCount() {
        return this.nextReqCount;
    }

    public ReduceRecommendInfo getNotShowUser() {
        return this.notShowUser;
    }

    public ReduceRecommendInfo getNotShowUserV2() {
        return this.notShowUserV2;
    }

    public String getOwnerSecUid() {
        return this.ownerSecUid;
    }

    public C1849700y7p getRealNetwork() {
        return this.realNetwork;
    }

    public C084O getRecentShareBody() {
        return this.recentShareBody;
    }

    public List<C1845030y0I> getRecentShareGroupsInfo() {
        return this.recentShareGroupsInfo;
    }

    public List<C1082780eAr> getRemoveSharePanelInfo() {
        return this.removeSharePanelInfo;
    }

    public List<C1845030y0I> getSingleRecentShareUsers() {
        return this.singleRecentShareUsers;
    }

    public List<C1842020xvR> getSortIntimacyGroupChatInfos() {
        return this.sortIntimacyGroupChatInfos;
    }

    public List<C1842020xvR> getSortedInfo() {
        return this.sortedInfo;
    }

    public C0AD1 getSortedSocialNetworkInfo() {
        return this.sortedSocialNetworkInfo;
    }

    public long getUpdateActiveTimeStamp() {
        return this.updateActiveTimeStamp;
    }

    public Boolean getWithRecentShareDay() {
        return this.withRecentShareDay;
    }

    public Boolean shouldUpdateRemoveSharePanel() {
        return this.updateRemoveSharePanel;
    }

    public RelationFetchResponse() {
        Boolean bool = Boolean.FALSE;
        this.mixRecentSharePermenet = bool;
        this.withRecentShareDay = bool;
        this.ownerSecUid = null;
    }

    public void setFollowings(List<IMUser> list) {
        this.followings = list;
    }

    public void setHasMore(int i) {
        this.hasMore = i;
    }

    public void setHotSoonNotice(String str) {
        this.hotSoonNotice = str;
    }

    public void setHotSoonNoticeEn(String str) {
        this.hotSoonNoticeEn = str;
    }

    public void setMaxTime(long j) {
        this.maxTime = j;
    }

    public void setMinTime(long j) {
        this.minTime = j;
    }

    public void setNextReqCount(int i) {
        this.nextReqCount = i;
    }

    public void setOwnerSecUid(String str) {
        this.ownerSecUid = str;
    }

    public void setRealNetwork(C1849700y7p c1849700y7p) {
        this.realNetwork = c1849700y7p;
    }

    public void setUpdateActiveTimeStamp(long j) {
        this.updateActiveTimeStamp = j;
    }
}
