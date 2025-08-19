package com.ss.android.ugc.aweme.discover.utils.actionrecord;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class EcomSearchDocDuplicateEmovalConfig {

    @SerializedName("max_seconds")
    public Integer maxSecond;

    @SerializedName("show_docs")
    public Integer showDocs;

    @SerializedName("switch_count_down")
    public Integer switchCountDown;

    @SerializedName("switch_load_more")
    public Integer switchLoadMore;

    @SerializedName("switch_scroll_end")
    public Integer switchScrollEnd;

    public final Integer getMaxSecond() {
        return this.maxSecond;
    }

    public final Integer getShowDocs() {
        return this.showDocs;
    }

    public final Integer getSwitchCountDown() {
        return this.switchCountDown;
    }

    public final Integer getSwitchLoadMore() {
        return this.switchLoadMore;
    }

    public final Integer getSwitchScrollEnd() {
        return this.switchScrollEnd;
    }

    public final void setMaxSecond(Integer num) {
        this.maxSecond = num;
    }

    public final void setShowDocs(Integer num) {
        this.showDocs = num;
    }

    public final void setSwitchCountDown(Integer num) {
        this.switchCountDown = num;
    }

    public final void setSwitchLoadMore(Integer num) {
        this.switchLoadMore = num;
    }

    public final void setSwitchScrollEnd(Integer num) {
        this.switchScrollEnd = num;
    }
}
