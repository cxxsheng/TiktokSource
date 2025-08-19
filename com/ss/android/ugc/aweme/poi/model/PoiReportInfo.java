package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiReportInfo implements Serializable {

    @SerializedName("btn_text")
    public final String btnText;

    @SerializedName("report_schema")
    public final String reportSchema;

    @SerializedName("user_type")
    public final int userType;

    public final PoiReportInfo copy(String str, String str2, int i) {
        return new PoiReportInfo(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiReportInfo)) {
            return false;
        }
        PoiReportInfo poiReportInfo = (PoiReportInfo) obj;
        return Intrinsics.areEqual(this.btnText, poiReportInfo.btnText) && Intrinsics.areEqual(this.reportSchema, poiReportInfo.reportSchema) && this.userType == poiReportInfo.userType;
    }

    public int hashCode() {
        String str = this.btnText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.reportSchema;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.userType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiReportInfo(btnText=");
        sb.append(this.btnText);
        sb.append(", reportSchema=");
        sb.append(this.reportSchema);
        sb.append(", userType=");
        sb.append(this.userType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final String getReportSchema() {
        return this.reportSchema;
    }

    public final int getUserType() {
        return this.userType;
    }

    public PoiReportInfo() {
        this(null, null, 2);
    }

    public PoiReportInfo(String str, String str2, int i) {
        this.btnText = str;
        this.reportSchema = str2;
        this.userType = i;
    }
}
