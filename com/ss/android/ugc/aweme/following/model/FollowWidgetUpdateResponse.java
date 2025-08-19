package com.ss.android.ugc.aweme.following.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes19.dex */
public final class FollowWidgetUpdateResponse implements Serializable {

    @SerializedName("item_id_list")
    public final List<String> itemIdList;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("user_list")
    public final List<WidgetUserInfo> userList;

    @SerializedName("video_update_count")
    public final int videoUpdateCount;

    public final List<String> getItemIdList() {
        return this.itemIdList;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final List<WidgetUserInfo> getUserList() {
        return this.userList;
    }

    public final int getVideoUpdateCount() {
        return this.videoUpdateCount;
    }
}
