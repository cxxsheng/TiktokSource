package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes54.dex */
public final class UCSyncMsgsRequestParam implements Serializable {

    @SerializedName("params")
    public Map<String, ? extends Object> queryParams;

    @SerializedName("report_params")
    public String reportParam;

    @SerializedName("request_source")
    public int requestSource;

    @SerializedName("sync_params")
    public String syncParams;

    @SerializedName("table_names")
    public List<String> tableNames;

    public final Map<String, Object> getQueryParams() {
        return this.queryParams;
    }

    public final String getReportParam() {
        return this.reportParam;
    }

    public final int getRequestSource() {
        return this.requestSource;
    }

    public final String getSyncParams() {
        return this.syncParams;
    }

    public final List<String> getTableNames() {
        return this.tableNames;
    }

    public final void setQueryParams(Map<String, ? extends Object> map) {
        this.queryParams = map;
    }

    public final void setReportParam(String str) {
        this.reportParam = str;
    }

    public final void setRequestSource(int i) {
        this.requestSource = i;
    }

    public final void setSyncParams(String str) {
        this.syncParams = str;
    }

    public final void setTableNames(List<String> list) {
        this.tableNames = list;
    }
}
