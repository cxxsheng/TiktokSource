package com.ss.android.ugc.aweme.inspire.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class InspireCategoryResponse implements Serializable {

    @SerializedName("category_list")
    public final List<InspireCategory> categoryList;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;

    @SerializedName("log_pb")
    public final LogPb logPb;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final InspireCategoryResponse copy(int i, String str, List<InspireCategory> list, Extra extra, LogPb logPb) {
        return new InspireCategoryResponse(i, str, list, extra, logPb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InspireCategoryResponse)) {
            return false;
        }
        InspireCategoryResponse inspireCategoryResponse = (InspireCategoryResponse) obj;
        return this.statusCode == inspireCategoryResponse.statusCode && Intrinsics.areEqual(this.statusMsg, inspireCategoryResponse.statusMsg) && Intrinsics.areEqual(this.categoryList, inspireCategoryResponse.categoryList) && Intrinsics.areEqual(this.extra, inspireCategoryResponse.extra) && Intrinsics.areEqual(this.logPb, inspireCategoryResponse.logPb);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<InspireCategory> list = this.categoryList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Extra extra = this.extra;
        int iHashCode3 = (iHashCode2 + (extra == null ? 0 : extra.hashCode())) * 31;
        LogPb logPb = this.logPb;
        return iHashCode3 + (logPb != null ? logPb.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspireCategoryResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", categoryList=");
        sb.append(this.categoryList);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<InspireCategory> getCategoryList() {
        return this.categoryList;
    }

    public final Extra getExtra() {
        return this.extra;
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

    public InspireCategoryResponse() {
        this(-1, null, null, null, null);
    }

    public InspireCategoryResponse(int i, String str, List<InspireCategory> list, Extra extra, LogPb logPb) {
        this.statusCode = i;
        this.statusMsg = str;
        this.categoryList = list;
        this.extra = extra;
        this.logPb = logPb;
    }
}
