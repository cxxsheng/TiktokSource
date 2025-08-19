package com.ss.android.ugc.aweme.friends.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes24.dex */
public class SummonFriendList extends BaseResponse {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("user_list")
    public List<SummonFriendItem> items;

    @SerializedName("input_keyword")
    public String keyword;

    @SerializedName("log_pb")
    public LogPbBean logPbBean;

    @SerializedName("recently_at_user_list")
    public List<SummonFriendItem> recentlyAtItems = new ArrayList();

    @SerializedName("rid")
    public String requestId;
    public SugMonitorBean sugMonitorBean;

    public long getCursor() {
        return this.cursor;
    }

    public List<SummonFriendItem> getItems() {
        return this.items;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public List<SummonFriendItem> getRecentlyAtItems() {
        return this.recentlyAtItems;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public void setCursor(long j) {
        this.cursor = j;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setItems(List<SummonFriendItem> list) {
        this.items = list;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setLogPbBean(LogPbBean logPbBean) {
        this.logPbBean = logPbBean;
    }

    public void setRecentlyAtItems(List<SummonFriendItem> list) {
        this.recentlyAtItems = list;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public SummonFriendList appendOtherSummonFriendList(SummonFriendList summonFriendList) {
        this.items.addAll(summonFriendList.items);
        this.cursor = summonFriendList.cursor;
        this.hasMore = summonFriendList.hasMore;
        this.keyword = summonFriendList.keyword;
        return this;
    }

    public SummonFriendList(List<SummonFriendItem> list, long j, boolean z, String str) {
        this.items = list;
        this.cursor = j;
        this.hasMore = z;
        this.keyword = str;
    }
}
