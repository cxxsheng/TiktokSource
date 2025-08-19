package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class RelatedVideoHotSpotTimeLineStruct implements Serializable {

    @SerializedName("page_id")
    public final String pageId;

    @SerializedName("sentence_id")
    public final String sentenceId;

    @SerializedName("tab_list")
    public final List<HotSpotTimeLineTabStruct> tabList;

    @SerializedName("timeline_id")
    public final String timelineId;

    public final String getPageId() {
        return this.pageId;
    }

    public final String getSentenceId() {
        return this.sentenceId;
    }

    public final List<HotSpotTimeLineTabStruct> getTabList() {
        return this.tabList;
    }

    public final String getTimelineId() {
        return this.timelineId;
    }
}
