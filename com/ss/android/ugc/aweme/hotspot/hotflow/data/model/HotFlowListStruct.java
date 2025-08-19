package com.ss.android.ugc.aweme.hotspot.hotflow.data.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class HotFlowListStruct implements Serializable {

    @SerializedName("additional_info")
    public AdditionalInfoStruct additionalInfo;

    @SerializedName("card_list")
    public ArrayList<HotFlowCardItem> cardList;

    @SerializedName("bottom_bar_desc")
    public String discussBarDesc;

    @SerializedName("extend_desc")
    public String extendDesc;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("separate_desc")
    public String separateDesc;

    @SerializedName("status_code")
    public Integer statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("llm_viewpoint_list")
    public ArrayList<HotViewPointItem> viewpointList;

    @SerializedName("offset")
    public Long offset = 0L;

    @SerializedName("has_more")
    public Boolean hasMore = Boolean.TRUE;

    @SerializedName("cursor")
    public Long cursor = 0L;

    public final AdditionalInfoStruct getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final ArrayList<HotFlowCardItem> getCardList() {
        return this.cardList;
    }

    public final Long getCursor() {
        return this.cursor;
    }

    public final String getDiscussBarDesc() {
        return this.discussBarDesc;
    }

    public final String getExtendDesc() {
        return this.extendDesc;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final Long getOffset() {
        return this.offset;
    }

    public final String getSeparateDesc() {
        return this.separateDesc;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final ArrayList<HotViewPointItem> getViewpointList() {
        return this.viewpointList;
    }

    public final void setAdditionalInfo(AdditionalInfoStruct additionalInfoStruct) {
        this.additionalInfo = additionalInfoStruct;
    }

    public final void setCardList(ArrayList<HotFlowCardItem> arrayList) {
        this.cardList = arrayList;
    }

    public final void setCursor(Long l) {
        this.cursor = l;
    }

    public final void setDiscussBarDesc(String str) {
        this.discussBarDesc = str;
    }

    public final void setExtendDesc(String str) {
        this.extendDesc = str;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setOffset(Long l) {
        this.offset = l;
    }

    public final void setSeparateDesc(String str) {
        this.separateDesc = str;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setViewpointList(ArrayList<HotViewPointItem> arrayList) {
        this.viewpointList = arrayList;
    }
}
