package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class ReportResponse extends BaseResponse implements Serializable {

    @SerializedName("report_task")
    public final UCDataReportTaskModel reportTask;

    @SerializedName("table_meta")
    public final String tableMeta;

    public final UCDataReportTaskModel getReportTask() {
        return this.reportTask;
    }

    public final String getTableMeta() {
        return this.tableMeta;
    }
}
