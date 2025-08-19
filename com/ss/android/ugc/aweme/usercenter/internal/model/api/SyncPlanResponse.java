package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes54.dex */
public final class SyncPlanResponse extends BaseResponse implements Serializable {

    @SerializedName("report_tasks")
    public List<UCDataReportTaskModel> reportTaskList;

    @SerializedName("table_metas")
    public Map<String, String> tableMetaMap;

    @SerializedName("table_names")
    public List<String> tableNames;

    public final List<UCDataReportTaskModel> getReportTaskList() {
        return this.reportTaskList;
    }

    public final Map<String, String> getTableMetaMap() {
        return this.tableMetaMap;
    }

    public final List<String> getTableNames() {
        return this.tableNames;
    }

    public final void setReportTaskList(List<UCDataReportTaskModel> list) {
        this.reportTaskList = list;
    }

    public final void setTableMetaMap(Map<String, String> map) {
        this.tableMetaMap = map;
    }

    public final void setTableNames(List<String> list) {
        this.tableNames = list;
    }
}
