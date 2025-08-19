package com.ss.android.ugc.aweme.watchlater.network.model.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.lvideo.DiversionInfo;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes6.dex */
public final class WatchLaterStruct implements Serializable {

    @SerializedName("diversion_info")
    public DiversionInfo diversionInfo;

    @SerializedName("invalid_item_ids")
    public List<String> invalidItems;

    @SerializedName("items")
    public List<? extends Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPB;

    @SerializedName("status_code")
    public int statusCode = -1;

    @SerializedName("status_msg")
    public String statusMsg = "";

    @SerializedName("has_more")
    public Boolean hasMore = Boolean.FALSE;

    @SerializedName("offset")
    public Long offset = 0L;

    @SerializedName("removed_num")
    public Long removeNum = 0L;

    @SerializedName("list_num")
    public Long listNum = 0L;

    public final DiversionInfo getDiversionInfo() {
        return this.diversionInfo;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final List<String> getInvalidItems() {
        return this.invalidItems;
    }

    public final List<Aweme> getItems() {
        return this.items;
    }

    public final Long getListNum() {
        return this.listNum;
    }

    public final LogPbBean getLogPB() {
        return this.logPB;
    }

    public final Long getOffset() {
        return this.offset;
    }

    public final Long getRemoveNum() {
        return this.removeNum;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setDiversionInfo(DiversionInfo diversionInfo) {
        this.diversionInfo = diversionInfo;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setInvalidItems(List<String> list) {
        this.invalidItems = list;
    }

    public final void setItems(List<? extends Aweme> list) {
        this.items = list;
    }

    public final void setListNum(Long l) {
        this.listNum = l;
    }

    public final void setLogPB(LogPbBean logPbBean) {
        this.logPB = logPbBean;
    }

    public final void setOffset(Long l) {
        this.offset = l;
    }

    public final void setRemoveNum(Long l) {
        this.removeNum = l;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
