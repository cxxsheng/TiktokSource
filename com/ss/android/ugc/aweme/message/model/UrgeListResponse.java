package com.ss.android.ugc.aweme.message.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes22.dex */
public class UrgeListResponse extends BaseResponse {

    @SerializedName("has_history")
    public int hasHistory;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("cursor")
    public long timestamp;

    @SerializedName("total")
    public long total;

    @SerializedName("urge_list")
    public List<UrgeUserStruct> urgeList;

    @SerializedName("user_type")
    public int userType;

    public final int LJJLIIIJLJLI() {
        return this.hasHistory;
    }

    public final List<UrgeUserStruct> LJJLIIIJLLLLLLLZ() {
        return this.urgeList;
    }

    public final int LJJLIIJ() {
        return this.userType;
    }

    public final int LJJLJ() {
        return this.hasMore;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final long getTotal() {
        return this.total;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }
}
