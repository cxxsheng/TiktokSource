package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MediaPlayletList extends BaseResponse {

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("series_infos")
    public final List<SeriesStructV2> mixInfos;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPlayletList)) {
            return false;
        }
        MediaPlayletList mediaPlayletList = (MediaPlayletList) obj;
        return Intrinsics.areEqual(this.mixInfos, mediaPlayletList.mixInfos) && this.cursor == mediaPlayletList.cursor && this.hasMore == mediaPlayletList.hasMore && Intrinsics.areEqual(this.logPb, mediaPlayletList.logPb);
    }

    public final int hashCode() {
        List<SeriesStructV2> list = this.mixInfos;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.cursor;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.hasMore) * 31;
        LogPbBean logPbBean = this.logPb;
        return i + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaPlayletList(mixInfos=");
        sb.append(this.mixInfos);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SeriesStructV2> LJJLIIIJLJLI() {
        return this.mixInfos;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public MediaPlayletList() {
        this(null, 0L, 0, null);
    }

    public MediaPlayletList(List<SeriesStructV2> list, long j, int i, LogPbBean logPbBean) {
        this.mixInfos = list;
        this.cursor = j;
        this.hasMore = i;
        this.logPb = logPbBean;
    }
}
