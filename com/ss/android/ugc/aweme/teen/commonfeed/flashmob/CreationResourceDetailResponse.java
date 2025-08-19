package com.ss.android.ugc.aweme.teen.commonfeed.flashmob;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CreationResourceDetailResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public final List<Aweme> awemeList;

    @SerializedName("has_more")
    public final Integer hasMore;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("next_page_token")
    public final String nextPageToken;
    public String requestId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final CreationResourceDetailResponse copy(String str, List<? extends Aweme> list, Integer num, String str2, LogPbBean logPbBean) {
        return new CreationResourceDetailResponse(str, list, num, str2, logPbBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreationResourceDetailResponse)) {
            return false;
        }
        CreationResourceDetailResponse creationResourceDetailResponse = (CreationResourceDetailResponse) obj;
        return Intrinsics.areEqual(this.title, creationResourceDetailResponse.title) && Intrinsics.areEqual(this.awemeList, creationResourceDetailResponse.awemeList) && Intrinsics.areEqual(this.hasMore, creationResourceDetailResponse.hasMore) && Intrinsics.areEqual(this.nextPageToken, creationResourceDetailResponse.nextPageToken) && Intrinsics.areEqual(this.logPb, creationResourceDetailResponse.logPb);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Aweme> list = this.awemeList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.hasMore;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.nextPageToken;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LogPbBean logPbBean = this.logPb;
        return iHashCode4 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreationResourceDetailResponse(title=");
        sb.append(this.title);
        sb.append(", awemeList=");
        sb.append(this.awemeList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", nextPageToken=");
        sb.append(this.nextPageToken);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final Integer getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final String getNextPageToken() {
        return this.nextPageToken;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getTitle() {
        return this.title;
    }

    public CreationResourceDetailResponse() {
        this("", null, 0, "", null);
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
        List<Aweme> list = this.awemeList;
        if (list != null) {
            Iterator<Aweme> it = list.iterator();
            while (it.hasNext()) {
                it.next().setRequestId(this.requestId);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreationResourceDetailResponse(String str, List<? extends Aweme> list, Integer num, String str2, LogPbBean logPbBean) {
        this.title = str;
        this.awemeList = list;
        this.hasMore = num;
        this.nextPageToken = str2;
        this.logPb = logPbBean;
    }
}
