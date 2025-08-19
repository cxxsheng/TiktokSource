package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PadCinemaSDHistoryResponse {

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("log_pb")
    public final LogPbBean logPbBean;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("series_infos")
    public final ArrayList<SeriesStructV2> videoHistory;

    public final PadCinemaSDHistoryResponse copy(ArrayList<SeriesStructV2> arrayList, int i, int i2, LogPbBean logPbBean, int i3) {
        return new PadCinemaSDHistoryResponse(arrayList, i, i2, logPbBean, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PadCinemaSDHistoryResponse)) {
            return false;
        }
        PadCinemaSDHistoryResponse padCinemaSDHistoryResponse = (PadCinemaSDHistoryResponse) obj;
        return Intrinsics.areEqual(this.videoHistory, padCinemaSDHistoryResponse.videoHistory) && this.hasMore == padCinemaSDHistoryResponse.hasMore && this.cursor == padCinemaSDHistoryResponse.cursor && Intrinsics.areEqual(this.logPbBean, padCinemaSDHistoryResponse.logPbBean) && this.statusCode == padCinemaSDHistoryResponse.statusCode;
    }

    public int hashCode() {
        ArrayList<SeriesStructV2> arrayList = this.videoHistory;
        int iHashCode = (((((arrayList == null ? 0 : arrayList.hashCode()) * 31) + this.hasMore) * 31) + this.cursor) * 31;
        LogPbBean logPbBean = this.logPbBean;
        return ((iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0)) * 31) + this.statusCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadCinemaSDHistoryResponse(videoHistory=");
        sb.append(this.videoHistory);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", logPbBean=");
        sb.append(this.logPbBean);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final ArrayList<SeriesStructV2> getVideoHistory() {
        return this.videoHistory;
    }

    public PadCinemaSDHistoryResponse() {
        this(null, 0, 0, null, 0);
    }

    public PadCinemaSDHistoryResponse(ArrayList<SeriesStructV2> arrayList, int i, int i2, LogPbBean logPbBean, int i3) {
        this.videoHistory = arrayList;
        this.hasMore = i;
        this.cursor = i2;
        this.logPbBean = logPbBean;
        this.statusCode = i3;
    }
}
