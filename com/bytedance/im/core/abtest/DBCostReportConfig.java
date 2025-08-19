package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class DBCostReportConfig {

    @SerializedName("sql_cost_report_threshold")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DBCostReportConfig) {
            return CheckNpe.checkEqual(((DBCostReportConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DBCostReportConfig:%s", LIZ());
    }

    public DBCostReportConfig() {
        this(3000);
    }

    public DBCostReportConfig(int i) {
        this.LIZ = i;
    }
}
