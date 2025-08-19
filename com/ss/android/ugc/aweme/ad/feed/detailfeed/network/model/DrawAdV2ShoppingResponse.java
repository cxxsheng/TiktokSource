package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draw.model.DrawTaskData;
import java.util.Map;

/* loaded from: classes40.dex */
public final class DrawAdV2ShoppingResponse extends DrawAdBaseResponse {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("task_info_map")
    public Map<String, DrawTaskData> taskInfoMap;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final Map<String, DrawTaskData> getTaskInfoMap() {
        return this.taskInfoMap;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setTaskInfoMap(Map<String, DrawTaskData> map) {
        this.taskInfoMap = map;
    }
}
