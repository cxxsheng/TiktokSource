package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model;

import X.C405901bC;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draw.model.DrawTaskData;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes40.dex */
public final class DrawAdV2Response extends DrawAdBaseResponse {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("ignore_limit")
    public boolean ignoreLimit;

    @SerializedName("is_fallback_ad")
    public boolean isFallbackAd;

    @SerializedName("schema_map")
    public Map<String, C405901bC> schemaMap;

    @SerializedName("task_info_map")
    public Map<String, DrawTaskData> taskInfoMap;

    @SerializedName("task_list")
    public ArrayList<DrawTaskData> taskList;

    @SerializedName("when_to_load_more")
    public int whenToLoadMore = 3;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getIgnoreLimit() {
        return this.ignoreLimit;
    }

    public final Map<String, C405901bC> getSchemaMap() {
        return this.schemaMap;
    }

    public final Map<String, DrawTaskData> getTaskInfoMap() {
        return this.taskInfoMap;
    }

    public final ArrayList<DrawTaskData> getTaskList() {
        return this.taskList;
    }

    public final int getWhenToLoadMore() {
        return this.whenToLoadMore;
    }

    public final boolean isFallbackAd() {
        return this.isFallbackAd;
    }

    public final void setFallbackAd(boolean z) {
        this.isFallbackAd = z;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setIgnoreLimit(boolean z) {
        this.ignoreLimit = z;
    }

    public final void setSchemaMap(Map<String, C405901bC> map) {
        this.schemaMap = map;
    }

    public final void setTaskInfoMap(Map<String, DrawTaskData> map) {
        this.taskInfoMap = map;
    }

    public final void setTaskList(ArrayList<DrawTaskData> arrayList) {
        this.taskList = arrayList;
    }

    public final void setWhenToLoadMore(int i) {
        this.whenToLoadMore = i;
    }
}
