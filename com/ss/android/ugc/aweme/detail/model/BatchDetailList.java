package com.ss.android.ugc.aweme.detail.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public class BatchDetailList extends BaseResponse {

    @SerializedName("filter_list")
    public List<FilterList> filterList;

    @SerializedName(alternate = {"aweme_list"}, value = "aweme_details")
    public List<Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPbBean;

    @SerializedName("rid")
    public String requestId;

    @SerializedName("verification_filter_list")
    public List<VerificationFilter> verificationFilterList;

    public List<FilterList> getFilterList() {
        return this.filterList;
    }

    public List<Aweme> getItems() {
        return this.items;
    }

    public LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public List<VerificationFilter> getVerificationFilterList() {
        return this.verificationFilterList;
    }

    public void setFilterList(List<FilterList> list) {
        this.filterList = list;
    }

    public void setItems(List<Aweme> list) {
        this.items = list;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setVerificationFilterList(List<VerificationFilter> list) {
        this.verificationFilterList = list;
    }
}
