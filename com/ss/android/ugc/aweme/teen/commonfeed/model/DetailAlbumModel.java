package com.ss.android.ugc.aweme.teen.commonfeed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DetailAlbumModel extends BaseResponse {

    @SerializedName("has_more")
    public Integer hasMore;

    @SerializedName("aweme_list")
    public List<Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("max_cursor")
    public Integer maxCursor;

    @SerializedName("min_cursor")
    public Integer minCursor;

    @SerializedName("next_page_token")
    public String nextPageToken;

    public final DetailAlbumModel copy(List<Aweme> list, Integer num, LogPbBean logPbBean, Integer num2, Integer num3, String str) {
        return new DetailAlbumModel(list, num, logPbBean, num2, num3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailAlbumModel)) {
            return false;
        }
        DetailAlbumModel detailAlbumModel = (DetailAlbumModel) obj;
        return Intrinsics.areEqual(this.items, detailAlbumModel.items) && Intrinsics.areEqual(this.hasMore, detailAlbumModel.hasMore) && Intrinsics.areEqual(this.logPb, detailAlbumModel.logPb) && Intrinsics.areEqual(this.minCursor, detailAlbumModel.minCursor) && Intrinsics.areEqual(this.maxCursor, detailAlbumModel.maxCursor) && Intrinsics.areEqual(this.nextPageToken, detailAlbumModel.nextPageToken);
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
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.nextPageToken;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailAlbumModel(items=");
        sb.append(this.items);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(", minCursor=");
        sb.append(this.minCursor);
        sb.append(", maxCursor=");
        sb.append(this.maxCursor);
        sb.append(", nextPageToken=");
        sb.append(this.nextPageToken);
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

    public final String getNextPageToken() {
        return this.nextPageToken;
    }

    public DetailAlbumModel() {
        this(null, 0, null, 0, 0, null);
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

    public final void setNextPageToken(String str) {
        this.nextPageToken = str;
    }

    public DetailAlbumModel(List<Aweme> list, Integer num, LogPbBean logPbBean, Integer num2, Integer num3, String str) {
        this.items = list;
        this.hasMore = num;
        this.logPb = logPbBean;
        this.minCursor = num2;
        this.maxCursor = num3;
        this.nextPageToken = str;
    }
}
