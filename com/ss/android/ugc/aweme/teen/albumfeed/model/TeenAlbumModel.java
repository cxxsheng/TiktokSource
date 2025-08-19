package com.ss.android.ugc.aweme.teen.albumfeed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumModel extends BaseResponse {

    @SerializedName("has_more")
    public Integer hasMore;

    @SerializedName("is_collected")
    public boolean isCollected;

    @SerializedName("aweme_list")
    public List<Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("max_cursor")
    public Integer maxCursor;

    @SerializedName("min_cursor")
    public Integer minCursor;

    public final TeenAlbumModel copy(List<Aweme> list, Integer num, LogPbBean logPbBean, Integer num2, Integer num3, boolean z) {
        return new TeenAlbumModel(list, num, logPbBean, num2, num3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenAlbumModel)) {
            return false;
        }
        TeenAlbumModel teenAlbumModel = (TeenAlbumModel) obj;
        return Intrinsics.areEqual(this.items, teenAlbumModel.items) && Intrinsics.areEqual(this.hasMore, teenAlbumModel.hasMore) && Intrinsics.areEqual(this.logPb, teenAlbumModel.logPb) && Intrinsics.areEqual(this.minCursor, teenAlbumModel.minCursor) && Intrinsics.areEqual(this.maxCursor, teenAlbumModel.maxCursor) && this.isCollected == teenAlbumModel.isCollected;
    }

    public int hashCode() {
        List<Aweme> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.hasMore;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        LogPbBean logPbBean = this.logPb;
        int iHashCode3 = (iHashCode2 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        Integer num2 = this.minCursor;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.maxCursor;
        return ((iHashCode4 + (num3 != null ? num3.hashCode() : 0)) * 31) + (this.isCollected ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenAlbumModel(items=");
        sb.append(this.items);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(", minCursor=");
        sb.append(this.minCursor);
        sb.append(", maxCursor=");
        sb.append(this.maxCursor);
        sb.append(", isCollected=");
        sb.append(this.isCollected);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getHasMore() {
        return this.hasMore;
    }

    public final List<Aweme> getItems() {
        return this.items;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final Integer getMaxCursor() {
        return this.maxCursor;
    }

    public final Integer getMinCursor() {
        return this.minCursor;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public TeenAlbumModel() {
        this(null, 0, null, 0, 0, false);
    }

    public final void setCollected(boolean z) {
        this.isCollected = z;
    }

    public final void setHasMore(Integer num) {
        this.hasMore = num;
    }

    public final void setItems(List<Aweme> list) {
        this.items = list;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setMaxCursor(Integer num) {
        this.maxCursor = num;
    }

    public final void setMinCursor(Integer num) {
        this.minCursor = num;
    }

    public TeenAlbumModel(List<Aweme> list, Integer num, LogPbBean logPbBean, Integer num2, Integer num3, boolean z) {
        this.items = list;
        this.hasMore = num;
        this.logPb = logPbBean;
        this.minCursor = num2;
        this.maxCursor = num3;
        this.isCollected = z;
    }
}
