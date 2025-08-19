package com.ss.android.ugc.aweme.mix.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes6.dex */
public final class MixCollectedUserResponse implements Serializable {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("user_list")
    public List<MixCollectedUserStruct> userList;

    @SerializedName("status_code")
    public int statusCode = -1;

    @SerializedName("status_msg")
    public String statusMsg = "";

    @SerializedName("notice_id")
    public String noticeId = "";

    public final long getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNoticeId() {
        return this.noticeId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final List<MixCollectedUserStruct> getUserList() {
        return this.userList;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setNoticeId(String str) {
        this.noticeId = str;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setUserList(List<MixCollectedUserStruct> list) {
        this.userList = list;
    }
}
