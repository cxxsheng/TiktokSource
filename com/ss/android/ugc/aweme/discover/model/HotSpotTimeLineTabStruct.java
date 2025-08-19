package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class HotSpotTimeLineTabStruct implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("name")
    public final String name;

    @SerializedName("next_time_line_id")
    public final String nextTimeLineId;

    @SerializedName("contents")
    public final List<HotSpotTimeLineItem> timeLineList;

    @SerializedName("total_count")
    public final int totalCount;

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNextTimeLineId() {
        return this.nextTimeLineId;
    }

    public final List<HotSpotTimeLineItem> getTimeLineList() {
        return this.timeLineList;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }
}
