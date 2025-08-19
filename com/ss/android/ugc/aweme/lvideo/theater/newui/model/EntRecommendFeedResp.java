package com.ss.android.ugc.aweme.lvideo.theater.newui.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes45.dex */
public final class EntRecommendFeedResp extends BaseResponse {

    @SerializedName("applet_offset")
    public Integer appletOffset;

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("item_list")
    public List<EntFeedItemInfo> list;

    @SerializedName("log_pb")
    public LogPbBean logPB;

    @SerializedName("offset")
    public Integer offset;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final Integer getAppletOffset() {
        return this.appletOffset;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final List<EntFeedItemInfo> getList() {
        return this.list;
    }

    public final LogPbBean getLogPB() {
        return this.logPB;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAppletOffset(Integer num) {
        this.appletOffset = num;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setList(List<EntFeedItemInfo> list) {
        this.list = list;
    }

    public final void setLogPB(LogPbBean logPbBean) {
        this.logPB = logPbBean;
    }

    public final void setOffset(Integer num) {
        this.offset = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
