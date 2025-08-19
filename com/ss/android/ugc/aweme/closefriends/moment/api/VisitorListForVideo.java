package com.ss.android.ugc.aweme.closefriends.moment.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes24.dex */
public final class VisitorListForVideo implements Serializable {

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("expire_time")
    public long expireTime;

    @SerializedName("play_uv_count")
    public long playUvCount;

    @SerializedName("visitor_list")
    public List<BrowseItem> visitorList;

    public final String getAid() {
        return this.aid;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final long getPlayUvCount() {
        return this.playUvCount;
    }

    public final List<BrowseItem> getVisitorList() {
        return this.visitorList;
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setPlayUvCount(long j) {
        this.playUvCount = j;
    }

    public final void setVisitorList(List<BrowseItem> list) {
        this.visitorList = list;
    }
}
