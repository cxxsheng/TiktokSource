package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcProcessResponse implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcProcessResponse> CREATOR = new Parcelable.Creator<AigcProcessResponse>() { // from class: X.0GFL
        @Override // android.os.Parcelable.Creator
        public final AigcProcessResponse[] newArray(int i) {
            return new AigcProcessResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcProcessResponse createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            LinkedHashMap linkedHashMap2;
            AigcRetryDetail aigcRetryDetailCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            AigcTaskCodeInfo aigcTaskCodeInfoCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i2 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    String string4 = parcel.readString();
                    int i4 = parcel.readInt();
                    ArrayList arrayList = new ArrayList(i4);
                    for (int i5 = 0; i5 != i4; i5++) {
                        arrayList.add(AigcResource.CREATOR.createFromParcel(parcel));
                    }
                    linkedHashMap.put(string4, arrayList);
                }
            }
            if (parcel.readInt() == 0) {
                linkedHashMap2 = null;
            } else {
                int i6 = parcel.readInt();
                linkedHashMap2 = new LinkedHashMap(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    linkedHashMap2.put(parcel.readString(), Double.valueOf(parcel.readDouble()));
                }
            }
            if (parcel.readInt() == 0) {
                aigcRetryDetailCreateFromParcel = null;
            } else {
                aigcRetryDetailCreateFromParcel = AigcRetryDetail.CREATOR.createFromParcel(parcel);
            }
            AigcRetryDetail aigcRetryDetail = aigcRetryDetailCreateFromParcel;
            if (parcel.readInt() != 0) {
                aigcTaskCodeInfoCreateFromParcel = AigcTaskCodeInfo.CREATOR.createFromParcel(parcel);
            }
            return new AigcProcessResponse(i, string, string2, string3, linkedHashMap, linkedHashMap2, aigcRetryDetail, aigcTaskCodeInfoCreateFromParcel);
        }
    };

    @SerializedName("code_info")
    public final AigcTaskCodeInfo codeInfo;

    @SerializedName("resource_map")
    public final Map<String, List<AigcResource>> resourceMap;

    @SerializedName("resp_json")
    public final String respJson;

    @SerializedName("retry_detail")
    public final AigcRetryDetail retryDetail;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("time_statistics")
    public final Map<String, Double> timeStatistics;

    public final AigcProcessResponse copy(int i, String str, String str2, String str3, Map<String, ? extends List<AigcResource>> map, Map<String, Double> map2, AigcRetryDetail aigcRetryDetail, AigcTaskCodeInfo aigcTaskCodeInfo) {
        return new AigcProcessResponse(i, str, str2, str3, map, map2, aigcRetryDetail, aigcTaskCodeInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcProcessResponse)) {
            return false;
        }
        AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) obj;
        return this.statusCode == aigcProcessResponse.statusCode && Intrinsics.areEqual(this.statusMsg, aigcProcessResponse.statusMsg) && Intrinsics.areEqual(this.taskId, aigcProcessResponse.taskId) && Intrinsics.areEqual(this.respJson, aigcProcessResponse.respJson) && Intrinsics.areEqual(this.resourceMap, aigcProcessResponse.resourceMap) && Intrinsics.areEqual(this.timeStatistics, aigcProcessResponse.timeStatistics) && Intrinsics.areEqual(this.retryDetail, aigcProcessResponse.retryDetail) && Intrinsics.areEqual(this.codeInfo, aigcProcessResponse.codeInfo);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respJson;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, List<AigcResource>> map = this.resourceMap;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Double> map2 = this.timeStatistics;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        AigcRetryDetail aigcRetryDetail = this.retryDetail;
        int iHashCode6 = (iHashCode5 + (aigcRetryDetail == null ? 0 : aigcRetryDetail.hashCode())) * 31;
        AigcTaskCodeInfo aigcTaskCodeInfo = this.codeInfo;
        return iHashCode6 + (aigcTaskCodeInfo != null ? aigcTaskCodeInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcProcessResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", respJson=");
        sb.append(this.respJson);
        sb.append(", resourceMap=");
        sb.append(this.resourceMap);
        sb.append(", timeStatistics=");
        sb.append(this.timeStatistics);
        sb.append(", retryDetail=");
        sb.append(this.retryDetail);
        sb.append(", codeInfo=");
        sb.append(this.codeInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.statusCode);
        dest.writeString(this.statusMsg);
        dest.writeString(this.taskId);
        dest.writeString(this.respJson);
        Map<String, List<AigcResource>> map = this.resourceMap;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, List<AigcResource>> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                List<AigcResource> value = entry.getValue();
                dest.writeInt(value.size());
                Iterator<AigcResource> it = value.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(dest, i);
                }
            }
        }
        Map<String, Double> map2 = this.timeStatistics;
        if (map2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map2.size());
            for (Map.Entry<String, Double> entry2 : map2.entrySet()) {
                dest.writeString(entry2.getKey());
                dest.writeDouble(entry2.getValue().doubleValue());
            }
        }
        AigcRetryDetail aigcRetryDetail = this.retryDetail;
        if (aigcRetryDetail == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcRetryDetail.writeToParcel(dest, i);
        }
        AigcTaskCodeInfo aigcTaskCodeInfo = this.codeInfo;
        if (aigcTaskCodeInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcTaskCodeInfo.writeToParcel(dest, i);
        }
    }

    public final AigcTaskCodeInfo getCodeInfo() {
        return this.codeInfo;
    }

    public final AigcTaskCodeInfo getCodeInfoImpl() {
        return this.codeInfo;
    }

    public final Map<String, List<AigcResource>> getResourceMap() {
        return this.resourceMap;
    }

    public final Map<String, List<AigcResource>> getResourceMapImpl() {
        return this.resourceMap;
    }

    public final String getRespJson() {
        return this.respJson;
    }

    public final String getRespJsonImpl() {
        return this.respJson;
    }

    public final AigcRetryDetail getRetryDetail() {
        return this.retryDetail;
    }

    public final AigcRetryDetail getRetryDetailImpl() {
        return this.retryDetail;
    }

    public final int getStatusCodeImpl() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getStatusMsgImpl() {
        return this.statusMsg;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskIdImpl() {
        return this.taskId;
    }

    public final Map<String, Double> getTimeStatistics() {
        return this.timeStatistics;
    }

    public final Map<String, Double> getTimeStatisticsImpl() {
        return this.timeStatistics;
    }

    public final Integer getStatusCode() {
        return Integer.valueOf(this.statusCode);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AigcProcessResponse(Integer num, String str, String str2, String str3, Map<String, ? extends List<AigcResource>> map, Map<String, Double> map2, AigcRetryDetail aigcRetryDetail, AigcTaskCodeInfo aigcTaskCodeInfo) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this(iIntValue, str, str2, str3, map, map2, aigcRetryDetail, aigcTaskCodeInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AigcProcessResponse(int i, String str, String str2, String str3, Map<String, ? extends List<AigcResource>> map, Map<String, Double> map2, AigcRetryDetail aigcRetryDetail, AigcTaskCodeInfo aigcTaskCodeInfo) {
        this.statusCode = i;
        this.statusMsg = str;
        this.taskId = str2;
        this.respJson = str3;
        this.resourceMap = map;
        this.timeStatistics = map2;
        this.retryDetail = aigcRetryDetail;
        this.codeInfo = aigcTaskCodeInfo;
    }
}
