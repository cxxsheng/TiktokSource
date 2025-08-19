package com.ss.android.ugc.aweme.feed.model.poi;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiNewsFeedResponse {

    @SerializedName("cover_avatar_url")
    public final List<UrlModel> avatarList;

    @SerializedName("status_code")
    public final int code;

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("page_view_count")
    public final String pageViewCount;

    @SerializedName("aweme_list")
    public final List<Aweme> poiAwemeList;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiNewsFeedResponse)) {
            return false;
        }
        PoiNewsFeedResponse poiNewsFeedResponse = (PoiNewsFeedResponse) obj;
        return this.code == poiNewsFeedResponse.code && this.hasMore == poiNewsFeedResponse.hasMore && this.cursor == poiNewsFeedResponse.cursor && Intrinsics.areEqual(this.pageViewCount, poiNewsFeedResponse.pageViewCount) && Intrinsics.areEqual(this.logPb, poiNewsFeedResponse.logPb) && Intrinsics.areEqual(this.avatarList, poiNewsFeedResponse.avatarList) && Intrinsics.areEqual(this.poiAwemeList, poiNewsFeedResponse.poiAwemeList);
    }

    public final int hashCode() {
        int i = ((((this.code * 31) + this.hasMore) * 31) + this.cursor) * 31;
        String str = this.pageViewCount;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        LogPbBean logPbBean = this.logPb;
        int iHashCode2 = (iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        List<UrlModel> list = this.avatarList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Aweme> list2 = this.poiAwemeList;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiNewsFeedResponse(code=");
        sb.append(this.code);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", pageViewCount=");
        sb.append(this.pageViewCount);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(", avatarList=");
        sb.append(this.avatarList);
        sb.append(", poiAwemeList=");
        sb.append(this.poiAwemeList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<UrlModel> LIZIZ() {
        return this.avatarList;
    }

    public final int LIZJ() {
        return this.cursor;
    }

    public final int LIZLLL() {
        return this.hasMore;
    }

    public final String LJ() {
        return this.pageViewCount;
    }

    public final List<Aweme> LJFF() {
        return this.poiAwemeList;
    }

    public PoiNewsFeedResponse() {
        this(0, 0, 0, "", null, new ArrayList(), new ArrayList());
    }

    public static PoiNewsFeedResponse LIZ(PoiNewsFeedResponse poiNewsFeedResponse, List list) {
        int i = poiNewsFeedResponse.code;
        int i2 = poiNewsFeedResponse.hasMore;
        int i3 = poiNewsFeedResponse.cursor;
        String str = poiNewsFeedResponse.pageViewCount;
        LogPbBean logPbBean = poiNewsFeedResponse.logPb;
        List<UrlModel> list2 = poiNewsFeedResponse.avatarList;
        poiNewsFeedResponse.getClass();
        return new PoiNewsFeedResponse(i, i2, i3, str, logPbBean, list2, list);
    }

    public PoiNewsFeedResponse(int i, int i2, int i3, String str, LogPbBean logPbBean, List<UrlModel> list, List<Aweme> list2) {
        this.code = i;
        this.hasMore = i2;
        this.cursor = i3;
        this.pageViewCount = str;
        this.logPb = logPbBean;
        this.avatarList = list;
        this.poiAwemeList = list2;
    }
}
