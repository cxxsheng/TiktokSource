package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes54.dex */
public final class ReportParam implements Serializable {

    @SerializedName("params")
    public final Map<String, Object> queryParams;

    @SerializedName("row_datas")
    public final List<UCRowStruct> rowDataList;

    @SerializedName("table_meta")
    public final String tableMeta;

    @SerializedName("table_name")
    public final String tableName;

    public final Map<String, Object> getQueryParams() {
        return this.queryParams;
    }

    public final List<UCRowStruct> getRowDataList() {
        return this.rowDataList;
    }

    public final String getTableMeta() {
        return this.tableMeta;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public ReportParam() {
        this(null, null, null, null);
    }

    public ReportParam(String str, String str2, List<UCRowStruct> list, Map<String, ? extends Object> map) {
        this.tableName = str;
        this.tableMeta = str2;
        this.rowDataList = list;
        this.queryParams = map;
    }
}
