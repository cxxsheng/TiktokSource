package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class UCDataReportTaskModel implements Serializable {

    @SerializedName("report_at")
    public long reportAt;

    @SerializedName("table_name")
    public String tableName;

    public final long getReportAt() {
        return this.reportAt;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final void setReportAt(long j) {
        this.reportAt = j;
    }

    public final void setTableName(String str) {
        this.tableName = str;
    }
}
