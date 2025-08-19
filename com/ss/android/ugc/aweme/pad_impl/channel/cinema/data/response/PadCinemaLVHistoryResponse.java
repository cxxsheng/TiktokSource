package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.bean.history.LongVideoHistory;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PadCinemaLVHistoryResponse {

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("log_pb")
    public final LogPbBean logPbBean;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("lvideo_history_list")
    public final ArrayList<LongVideoHistory> videoHistory;

    public final PadCinemaLVHistoryResponse copy(ArrayList<LongVideoHistory> arrayList, boolean z, int i, LogPbBean logPbBean, int i2) {
        return new PadCinemaLVHistoryResponse(arrayList, z, i, logPbBean, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PadCinemaLVHistoryResponse)) {
            return false;
        }
        PadCinemaLVHistoryResponse padCinemaLVHistoryResponse = (PadCinemaLVHistoryResponse) obj;
        return Intrinsics.areEqual(this.videoHistory, padCinemaLVHistoryResponse.videoHistory) && this.hasMore == padCinemaLVHistoryResponse.hasMore && this.cursor == padCinemaLVHistoryResponse.cursor && Intrinsics.areEqual(this.logPbBean, padCinemaLVHistoryResponse.logPbBean) && this.statusCode == padCinemaLVHistoryResponse.statusCode;
    }

    public int hashCode() {
        ArrayList<LongVideoHistory> arrayList = this.videoHistory;
        int iHashCode = (((((arrayList == null ? 0 : arrayList.hashCode()) * 31) + (this.hasMore ? 1231 : 1237)) * 31) + this.cursor) * 31;
        LogPbBean logPbBean = this.logPbBean;
        return ((iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0)) * 31) + this.statusCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadCinemaLVHistoryResponse(videoHistory=");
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

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final ArrayList<LongVideoHistory> getVideoHistory() {
        return this.videoHistory;
    }

    public PadCinemaLVHistoryResponse() {
        this(null, false, 0, null, 0);
    }

    public PadCinemaLVHistoryResponse(ArrayList<LongVideoHistory> arrayList, boolean z, int i, LogPbBean logPbBean, int i2) {
        this.videoHistory = arrayList;
        this.hasMore = z;
        this.cursor = i;
        this.logPbBean = logPbBean;
        this.statusCode = i2;
    }
}
