package com.ss.android.ugc.aweme.inspire.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class InspireSearchSugResponse implements Serializable {

    @SerializedName("log_pb")
    public final LogPb logPb;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("sug_list")
    public final List<SearchSugDetail> sugList;

    public final InspireSearchSugResponse copy(int i, String str, List<SearchSugDetail> list, LogPb logPb) {
        return new InspireSearchSugResponse(i, str, list, logPb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InspireSearchSugResponse)) {
            return false;
        }
        InspireSearchSugResponse inspireSearchSugResponse = (InspireSearchSugResponse) obj;
        return this.statusCode == inspireSearchSugResponse.statusCode && Intrinsics.areEqual(this.statusMsg, inspireSearchSugResponse.statusMsg) && Intrinsics.areEqual(this.sugList, inspireSearchSugResponse.sugList) && Intrinsics.areEqual(this.logPb, inspireSearchSugResponse.logPb);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<SearchSugDetail> list = this.sugList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LogPb logPb = this.logPb;
        return iHashCode2 + (logPb != null ? logPb.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspireSearchSugResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", sugList=");
        sb.append(this.sugList);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogPb getLogPb() {
        return this.logPb;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final List<SearchSugDetail> getSugList() {
        return this.sugList;
    }

    public InspireSearchSugResponse() {
        this(-1, null, null, null);
    }

    public InspireSearchSugResponse(int i, String str, List<SearchSugDetail> list, LogPb logPb) {
        this.statusCode = i;
        this.statusMsg = str;
        this.sugList = list;
        this.logPb = logPb;
    }
}
