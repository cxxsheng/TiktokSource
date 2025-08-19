package com.ss.android.ugc.aweme.playlet.recreation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ReCreationReportResponse extends BaseResponse {

    @SerializedName("episode")
    public final long episode;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("series_id")
    public final String seriesId;

    @SerializedName("watched_progress")
    public final long wacthedProgress;

    public final ReCreationReportResponse copy(String str, String str2, long j, long j2) {
        return new ReCreationReportResponse(str, str2, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReCreationReportResponse)) {
            return false;
        }
        ReCreationReportResponse reCreationReportResponse = (ReCreationReportResponse) obj;
        return Intrinsics.areEqual(this.seriesId, reCreationReportResponse.seriesId) && Intrinsics.areEqual(this.itemId, reCreationReportResponse.itemId) && this.episode == reCreationReportResponse.episode && this.wacthedProgress == reCreationReportResponse.wacthedProgress;
    }

    public int hashCode() {
        String str = this.seriesId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.episode;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.wacthedProgress;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReCreationReportResponse(seriesId=");
        sb.append(this.seriesId);
        sb.append(", itemId=");
        sb.append(this.itemId);
        sb.append(", episode=");
        sb.append(this.episode);
        sb.append(", wacthedProgress=");
        sb.append(this.wacthedProgress);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getEpisode() {
        return this.episode;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getSeriesId() {
        return this.seriesId;
    }

    public final long getWacthedProgress() {
        return this.wacthedProgress;
    }

    public ReCreationReportResponse() {
        this(null, null, 0L, 0L);
    }

    public ReCreationReportResponse(String str, String str2, long j, long j2) {
        this.seriesId = str;
        this.itemId = str2;
        this.episode = j;
        this.wacthedProgress = j2;
    }
}
