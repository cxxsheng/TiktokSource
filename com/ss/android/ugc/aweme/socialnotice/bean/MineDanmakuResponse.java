package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C14G8;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes36.dex */
public final class MineDanmakuResponse extends BaseResponse implements C14G8 {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("danmaku_notice_list")
    public List<BaseNotice> items;

    @SerializedName("log_pb")
    public LogPbBean mLogPbBean;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<BaseNotice> getItems() {
        return this.items;
    }

    public LogPbBean getLogPbBean() {
        return this.mLogPbBean;
    }

    public final LogPbBean getMLogPbBean() {
        return this.mLogPbBean;
    }

    @Override // X.C14G8
    public List<BaseNotice> getNoticeItems() {
        return this.items;
    }

    @Override // X.C14G8
    public boolean isNoticeHasMore() {
        return this.hasMore;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setItems(List<BaseNotice> list) {
        this.items = list;
    }

    public final void setMLogPbBean(LogPbBean logPbBean) {
        this.mLogPbBean = logPbBean;
    }

    @Override // X.C14G8
    public void setNoticeItems(List<BaseNotice> list) {
        this.items = list;
    }
}
