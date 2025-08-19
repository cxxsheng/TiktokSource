package com.bytedance.ies.ugc.aweme.hangout.feed.bean;

import X.InterfaceC1331780keT;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HangoutFeedListResponse extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("aweme_list")
    public List<Aweme> feedList;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("local_time")
    public long localTime;

    @SerializedName("log_pb")
    public final LogPbBean logPb;
    public transient HangoutFeedRequestParam reqParam;
    public transient String requestId;

    @SerializedName("source_type")
    public int sourceType;

    @SerializedName("top_resource")
    public final TopResource topResource;

    public final HangoutFeedListResponse copy(List<Aweme> list, int i, LogPbBean logPbBean, TopResource topResource, int i2, long j) {
        return new HangoutFeedListResponse(list, i, logPbBean, topResource, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HangoutFeedListResponse)) {
            return false;
        }
        HangoutFeedListResponse hangoutFeedListResponse = (HangoutFeedListResponse) obj;
        return Intrinsics.areEqual(this.feedList, hangoutFeedListResponse.feedList) && this.hasMore == hangoutFeedListResponse.hasMore && Intrinsics.areEqual(this.logPb, hangoutFeedListResponse.logPb) && Intrinsics.areEqual(this.topResource, hangoutFeedListResponse.topResource) && this.sourceType == hangoutFeedListResponse.sourceType && this.localTime == hangoutFeedListResponse.localTime;
    }

    public int hashCode() {
        List<Aweme> list = this.feedList;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.hasMore) * 31;
        LogPbBean logPbBean = this.logPb;
        int iHashCode2 = (iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        TopResource topResource = this.topResource;
        int iHashCode3 = (((iHashCode2 + (topResource != null ? topResource.hashCode() : 0)) * 31) + this.sourceType) * 31;
        long j = this.localTime;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HangoutFeedListResponse(feedList=");
        sb.append(this.feedList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(", topResource=");
        sb.append(this.topResource);
        sb.append(", sourceType=");
        sb.append(this.sourceType);
        sb.append(", localTime=");
        sb.append(this.localTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getFeedList() {
        return this.feedList;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final long getLocalTime() {
        return this.localTime;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final HangoutFeedRequestParam getReqParam() {
        return this.reqParam;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public final TopResource getTopResource() {
        return this.topResource;
    }

    public final boolean isHasMore() {
        if (this.hasMore == 1) {
            return true;
        }
        return false;
    }

    public HangoutFeedListResponse() {
        this(new ArrayList(), 0, null, null, 0, 0L);
    }

    public final int getCount() {
        List<Aweme> list = this.feedList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        String imprId;
        if (this.requestId.length() == 0) {
            LogPbBean logPbBean = this.logPb;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            setRequestId(imprId);
        }
        return this.requestId;
    }

    public final void setFeedList(List<Aweme> list) {
        this.feedList = list;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setLocalTime(long j) {
        this.localTime = j;
    }

    public final void setReqParam(HangoutFeedRequestParam hangoutFeedRequestParam) {
        this.reqParam = hangoutFeedRequestParam;
    }

    public final void setSourceType(int i) {
        this.sourceType = i;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        if (str == null) {
            str = "";
        }
        this.requestId = str;
    }

    public HangoutFeedListResponse(List<Aweme> list, int i, LogPbBean logPbBean, TopResource topResource, int i2, long j) {
        this.feedList = list;
        this.hasMore = i;
        this.logPb = logPbBean;
        this.topResource = topResource;
        this.sourceType = i2;
        this.localTime = j;
        this.requestId = "";
    }
}
