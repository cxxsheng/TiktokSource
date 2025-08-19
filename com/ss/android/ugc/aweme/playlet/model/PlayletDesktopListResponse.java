package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes19.dex */
public final class PlayletDesktopListResponse extends BaseResponse implements Serializable {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("desktop_series_list")
    public List<PlayletDesktopSeries> desktopSeriesList;

    @SerializedName("ug_task_info")
    public List<PlayletDesktopUgTaskInfo> ugTaskInfo;

    public final long getCursor() {
        return this.cursor;
    }

    public final List<PlayletDesktopSeries> getDesktopSeriesList() {
        return this.desktopSeriesList;
    }

    public final List<PlayletDesktopUgTaskInfo> getUgTaskInfo() {
        return this.ugTaskInfo;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setDesktopSeriesList(List<PlayletDesktopSeries> list) {
        this.desktopSeriesList = list;
    }

    public final void setUgTaskInfo(List<PlayletDesktopUgTaskInfo> list) {
        this.ugTaskInfo = list;
    }
}
