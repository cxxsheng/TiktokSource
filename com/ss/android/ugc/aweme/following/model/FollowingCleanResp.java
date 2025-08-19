package com.ss.android.ugc.aweme.following.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes33.dex */
public class FollowingCleanResp implements Serializable {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("hotsoon_filtered_count")
    public int hotSoonFilteredCount;

    @SerializedName("hotsoon_has_more")
    public int hotSoonHasMore;

    @SerializedName("index")
    public int index;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public int statusMsg;

    @SerializedName("total")
    public int total;

    @SerializedName("clean_following_list")
    public List<User> userList = new ArrayList();

    @SerializedName("hotsoon_text")
    public String hotSoonText = "";

    public int getHotSoonFilteredCount() {
        return this.hotSoonFilteredCount;
    }

    public int getHotSoonHasMore() {
        return this.hotSoonHasMore;
    }

    public String getHotSoonText() {
        return this.hotSoonText;
    }

    public int getIndex() {
        return this.index;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public int getStatusMsg() {
        return this.statusMsg;
    }

    public int getTotal() {
        return this.total;
    }

    public List<User> getUserList() {
        return this.userList;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }
}
