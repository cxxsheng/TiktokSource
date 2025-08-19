package com.ss.android.ugc.aweme.teen.profile.awemelist.favorite;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes22.dex */
public final class TeenFavoriteListResponse extends BaseResponse {

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("is_hiding_invalid_item")
    public int hidingInvalidItem;

    @SerializedName("invalid_item_count")
    public int invalidItemCount;

    @SerializedName("invalid_item_text")
    public String invalidItemText;

    @SerializedName("aweme_list")
    public List<? extends Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName(alternate = {"max_time"}, value = "max_cursor")
    public long maxCursor;

    @SerializedName(alternate = {"min_time"}, value = "min_cursor")
    public long minCursor;

    public final int getHasMore() {
        return this.hasMore;
    }

    public final int getHidingInvalidItem() {
        return this.hidingInvalidItem;
    }

    public final int getInvalidItemCount() {
        return this.invalidItemCount;
    }

    public final String getInvalidItemText() {
        return this.invalidItemText;
    }

    public final List<Aweme> getItems() {
        return this.items;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final long getMaxCursor() {
        return this.maxCursor;
    }

    public final long getMinCursor() {
        return this.minCursor;
    }

    public TeenFavoriteListResponse() {
        this(0L, 0L, 0, null, null, 0, 0, null);
    }

    public final void setAwemeListRequestId() {
        String imprId;
        LogPbBean logPbBean = this.logPb;
        String imprId2 = null;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        if (TextUtils.isEmpty(imprId)) {
            return;
        }
        LogPbBean logPbBean2 = this.logPb;
        if (logPbBean2 != null) {
            imprId2 = logPbBean2.getImprId();
        }
        List<? extends Aweme> list = this.items;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Aweme) it.next()).setRequestId(imprId2);
            }
        }
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setHidingInvalidItem(int i) {
        this.hidingInvalidItem = i;
    }

    public final void setInvalidItemCount(int i) {
        this.invalidItemCount = i;
    }

    public final void setInvalidItemText(String str) {
        this.invalidItemText = str;
    }

    public final void setItems(List<? extends Aweme> list) {
        this.items = list;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setMaxCursor(long j) {
        this.maxCursor = j;
    }

    public final void setMinCursor(long j) {
        this.minCursor = j;
    }

    public TeenFavoriteListResponse(long j, long j2, int i, List<? extends Aweme> list, LogPbBean logPbBean, int i2, int i3, String str) {
        this.minCursor = j;
        this.maxCursor = j2;
        this.hasMore = i;
        this.items = list;
        this.logPb = logPbBean;
        this.invalidItemCount = i2;
        this.hidingInvalidItem = i3;
        this.invalidItemText = str;
    }
}
