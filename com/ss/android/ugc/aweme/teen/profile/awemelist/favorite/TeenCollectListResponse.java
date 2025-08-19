package com.ss.android.ugc.aweme.teen.profile.awemelist.favorite;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public final class TeenCollectListResponse extends BaseResponse {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("filtered_count")
    public int filteredCount;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("aweme_list")
    public List<? extends Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    public final long getCursor() {
        return this.cursor;
    }

    public final int getFilteredCount() {
        return this.filteredCount;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final List<Aweme> getItems() {
        return this.items;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public TeenCollectListResponse() {
        this(null, null, 0, 0L, 0);
    }

    public final void setAwemeListRequestId() {
        String imprId;
        List<? extends Aweme> list;
        String imprId2;
        LogPbBean logPbBean = this.logPb;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        if (!TextUtils.isEmpty(imprId) && (list = this.items) != null) {
            for (Aweme aweme : list) {
                LogPbBean logPbBean2 = this.logPb;
                if (logPbBean2 != null) {
                    imprId2 = logPbBean2.getImprId();
                } else {
                    imprId2 = null;
                }
                aweme.setRequestId(imprId2);
            }
        }
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setFilteredCount(int i) {
        this.filteredCount = i;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setItems(List<? extends Aweme> list) {
        this.items = list;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public TeenCollectListResponse(List<? extends Aweme> list, LogPbBean logPbBean, int i, long j, int i2) {
        this.items = list;
        this.logPb = logPbBean;
        this.hasMore = i;
        this.cursor = j;
        this.filteredCount = i2;
    }
}
