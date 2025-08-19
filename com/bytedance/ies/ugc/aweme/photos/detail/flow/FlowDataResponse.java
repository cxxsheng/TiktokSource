package com.bytedance.ies.ugc.aweme.photos.detail.flow;

import X.InterfaceC1331780keT;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FlowDataResponse extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("aweme_list")
    public List<Aweme> feedList;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("log_pb")
    public LogPbBean logPb;
    public transient String requestId;

    public final FlowDataResponse copy(List<Aweme> list, int i, LogPbBean logPbBean) {
        return new FlowDataResponse(list, i, logPbBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlowDataResponse)) {
            return false;
        }
        FlowDataResponse flowDataResponse = (FlowDataResponse) obj;
        return Intrinsics.areEqual(this.feedList, flowDataResponse.feedList) && this.hasMore == flowDataResponse.hasMore && Intrinsics.areEqual(this.logPb, flowDataResponse.logPb);
    }

    public int hashCode() {
        List<Aweme> list = this.feedList;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.hasMore) * 31;
        LogPbBean logPbBean = this.logPb;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlowDataResponse(feedList=");
        sb.append(this.feedList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getFeedList() {
        return this.feedList;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final boolean isHasMore() {
        if (this.hasMore == 1) {
            return true;
        }
        return false;
    }

    public FlowDataResponse() {
        this(new ArrayList(), 0, null);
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

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        if (str == null) {
            str = "";
        }
        this.requestId = str;
    }

    public FlowDataResponse(List<Aweme> list, int i, LogPbBean logPbBean) {
        this.feedList = list;
        this.hasMore = i;
        this.logPb = logPbBean;
        this.requestId = "";
    }
}
