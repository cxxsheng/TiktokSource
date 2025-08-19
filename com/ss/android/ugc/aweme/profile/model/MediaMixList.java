package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MediaMixList extends BaseResponse {

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("mix_infos")
    public final List<MixStruct> mixInfos;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaMixList)) {
            return false;
        }
        MediaMixList mediaMixList = (MediaMixList) obj;
        return Intrinsics.areEqual(this.mixInfos, mediaMixList.mixInfos) && this.cursor == mediaMixList.cursor && this.hasMore == mediaMixList.hasMore && Intrinsics.areEqual(this.logPb, mediaMixList.logPb);
    }

    public final int hashCode() {
        List<MixStruct> list = this.mixInfos;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.cursor;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.hasMore) * 31;
        LogPbBean logPbBean = this.logPb;
        return i + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaMixList(mixInfos=");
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

    public final List<MixStruct> LJJLIIIJLJLI() {
        return this.mixInfos;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public MediaMixList() {
        this(null, 0L, 0, null);
    }

    public MediaMixList(List<MixStruct> list, long j, int i, LogPbBean logPbBean) {
        this.mixInfos = list;
        this.cursor = j;
        this.hasMore = i;
        this.logPb = logPbBean;
    }
}
