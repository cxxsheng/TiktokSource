package com.ss.android.ugc.aweme.inspire.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspireListResponse implements Serializable {

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("log_pb")
    public final LogPb logPb;

    @SerializedName("micro_cursor")
    public final long longCursor;

    @SerializedName("info_list")
    public final List<MaterialDetail> material;

    @SerializedName("search_attached_info")
    public final String searchAttachedInfo;

    @SerializedName("search_id")
    public final String searchId;

    @SerializedName("search_list")
    public final List<MaterialDetail> searchList;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final InspireListResponse copy(int i, String str, List<MaterialDetail> list, List<MaterialDetail> list2, int i2, long j, boolean z, String str2, String str3, Extra extra, LogPb logPb) {
        return new InspireListResponse(i, str, list, list2, i2, j, z, str2, str3, extra, logPb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InspireListResponse)) {
            return false;
        }
        InspireListResponse inspireListResponse = (InspireListResponse) obj;
        return this.statusCode == inspireListResponse.statusCode && Intrinsics.areEqual(this.statusMsg, inspireListResponse.statusMsg) && Intrinsics.areEqual(this.material, inspireListResponse.material) && Intrinsics.areEqual(this.searchList, inspireListResponse.searchList) && this.cursor == inspireListResponse.cursor && this.longCursor == inspireListResponse.longCursor && this.hasMore == inspireListResponse.hasMore && Intrinsics.areEqual(this.searchId, inspireListResponse.searchId) && Intrinsics.areEqual(this.searchAttachedInfo, inspireListResponse.searchAttachedInfo) && Intrinsics.areEqual(this.extra, inspireListResponse.extra) && Intrinsics.areEqual(this.logPb, inspireListResponse.logPb);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<MaterialDetail> list = this.material;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<MaterialDetail> list2 = this.searchList;
        int iHashCode3 = (((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.cursor) * 31;
        long j = this.longCursor;
        int i2 = (((iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31) + (this.hasMore ? 1231 : 1237)) * 31;
        String str2 = this.searchId;
        int iHashCode4 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.searchAttachedInfo;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Extra extra = this.extra;
        int iHashCode6 = (iHashCode5 + (extra == null ? 0 : extra.hashCode())) * 31;
        LogPb logPb = this.logPb;
        return iHashCode6 + (logPb != null ? logPb.hashCode() : 0);
    }

    public String toString() {
        return "InspireListResponse(statusCode=" + this.statusCode + ", statusMsg=" + this.statusMsg + ", material=" + this.material + ", searchList=" + this.searchList + ", cursor=" + this.cursor + ", longCursor=" + this.longCursor + ", hasMore=" + this.hasMore + ", searchId=" + this.searchId + ", searchAttachedInfo=" + this.searchAttachedInfo + ", extra=" + this.extra + ", logPb=" + this.logPb + ')';
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final LogPb getLogPb() {
        return this.logPb;
    }

    public final long getLongCursor() {
        return this.longCursor;
    }

    public final List<MaterialDetail> getMaterial() {
        return this.material;
    }

    public final String getSearchAttachedInfo() {
        return this.searchAttachedInfo;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final List<MaterialDetail> getSearchList() {
        return this.searchList;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public InspireListResponse() {
        this(-1, null, null, null, -1, -1L, false, null, null, null, null);
    }

    public InspireListResponse(int i, String str, List<MaterialDetail> list, List<MaterialDetail> list2, int i2, long j, boolean z, String str2, String str3, Extra extra, LogPb logPb) {
        this.statusCode = i;
        this.statusMsg = str;
        this.material = list;
        this.searchList = list2;
        this.cursor = i2;
        this.longCursor = j;
        this.hasMore = z;
        this.searchId = str2;
        this.searchAttachedInfo = str3;
        this.extra = extra;
        this.logPb = logPb;
    }
}
