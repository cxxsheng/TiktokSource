package com.ss.android.ugc.aweme.im.sdk.detail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public final class GroupPasswordInfo implements Serializable {

    @SerializedName("expire_time")
    public Long expireTime = 0L;

    @SerializedName("share_data")
    public List<GroupPasswordDetail> groupPasswordDetailList;

    @SerializedName("last_item_id")
    public Long lastItemid;

    @SerializedName("type")
    public int type;

    public final Long getExpireTime() {
        return this.expireTime;
    }

    public final List<GroupPasswordDetail> getGroupPasswordDetailList() {
        return this.groupPasswordDetailList;
    }

    public final Long getLastItemid() {
        return this.lastItemid;
    }

    public final int getType() {
        return this.type;
    }

    public final void setExpireTime(Long l) {
        this.expireTime = l;
    }

    public final void setGroupPasswordDetailList(List<GroupPasswordDetail> list) {
        this.groupPasswordDetailList = list;
    }

    public final void setLastItemid(Long l) {
        this.lastItemid = l;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
