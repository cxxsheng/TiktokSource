package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes42.dex */
public class CollectedMusicList extends BaseResponse {

    @SerializedName("collect_diversion")
    public CollectDiversion collectDiversion;

    @SerializedName("diversion_report")
    public CollectDiversionReportData collectDiversionReportData;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("next_cursor_new")
    public String cursorString;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("mc_list")
    public List<Music> items;

    public final String LJJLIIIJLJLI() {
        return this.cursorString;
    }

    public final CollectDiversion getCollectDiversion() {
        return this.collectDiversion;
    }

    public final CollectDiversionReportData getCollectDiversionReportData() {
        return this.collectDiversionReportData;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final List<Music> getItems() {
        return this.items;
    }

    public final boolean isHasMore() {
        if (this.hasMore == 1) {
            return true;
        }
        return false;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z ? 1 : 0;
    }

    public final void setItems(List<Music> list) {
        this.items = list;
    }
}
