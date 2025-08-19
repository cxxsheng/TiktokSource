package com.ss.android.ugc.aweme.dsp.common.api.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.music.model.CollectDiversionReportData;

/* loaded from: classes42.dex */
public final class MusicCollectListResponse extends MDBaseResponse {

    @SerializedName("collect_diversion")
    public CollectDiversion collectDiversion;

    @SerializedName("report_data")
    public CollectDiversionReportData collectDiversionReportData;

    @SerializedName("cursor")
    public String nextCursor = "0";

    @SerializedName("total_count")
    public Long totalCount = 0L;

    public final CollectDiversion getCollectDiversion() {
        return this.collectDiversion;
    }

    public final CollectDiversionReportData getCollectDiversionReportData() {
        return this.collectDiversionReportData;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public final Long getTotalCount() {
        return this.totalCount;
    }

    public final void setCollectDiversion(CollectDiversion collectDiversion) {
        this.collectDiversion = collectDiversion;
    }

    public final void setCollectDiversionReportData(CollectDiversionReportData collectDiversionReportData) {
        this.collectDiversionReportData = collectDiversionReportData;
    }

    public final void setNextCursor(String str) {
        this.nextCursor = str;
    }

    public final void setTotalCount(Long l) {
        this.totalCount = l;
    }
}
