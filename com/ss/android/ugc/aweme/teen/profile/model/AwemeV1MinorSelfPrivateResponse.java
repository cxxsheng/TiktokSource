package com.ss.android.ugc.aweme.teen.profile.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class AwemeV1MinorSelfPrivateResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public List<? extends Aweme> awemeList;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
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

    public AwemeV1MinorSelfPrivateResponse() {
        this(null, 0L, 0, null);
    }

    public final void setAwemeListRequestId() {
        String imprId;
        LogPbBean logPbBean = this.logPb;
        String str = null;
        if (logPbBean != null && (imprId = logPbBean.getImprId()) != null && imprId.length() > 0) {
            str = imprId;
        }
        List<? extends Aweme> list = this.awemeList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Aweme) it.next()).setRequestId(str);
            }
        }
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public AwemeV1MinorSelfPrivateResponse(List<? extends Aweme> list, long j, int i, LogPbBean logPbBean) {
        this.awemeList = list;
        this.cursor = j;
        this.hasMore = i;
        this.logPb = logPbBean;
    }
}
