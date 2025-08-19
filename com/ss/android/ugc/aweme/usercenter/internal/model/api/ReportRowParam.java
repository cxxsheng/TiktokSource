package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class ReportRowParam implements Serializable {

    @SerializedName("report_params")
    public final String reportParams;

    @SerializedName("row_datas")
    public final List<MixRowData> rowDataList;

    @SerializedName("table_name")
    public final String tableName;

    public final String getReportParams() {
        return this.reportParams;
    }

    public final List<MixRowData> getRowDataList() {
        return this.rowDataList;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public ReportRowParam() {
        this(null, null, null);
    }

    public ReportRowParam(String str, String str2, List<MixRowData> list) {
        this.tableName = str;
        this.reportParams = str2;
        this.rowDataList = list;
    }
}
