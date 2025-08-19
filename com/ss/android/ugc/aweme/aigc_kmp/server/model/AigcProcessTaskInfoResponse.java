package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcProcessTaskInfoResponse implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcProcessTaskInfoResponse> CREATOR = new Parcelable.Creator<AigcProcessTaskInfoResponse>() { // from class: X.0GFM
        @Override // android.os.Parcelable.Creator
        public final AigcProcessTaskInfoResponse[] newArray(int i) {
            return new AigcProcessTaskInfoResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcProcessTaskInfoResponse createFromParcel(Parcel parcel) {
            Integer numValueOf;
            LinkedHashMap linkedHashMap;
            boolean z;
            AigcRetryDetail aigcRetryDetailCreateFromParcel;
            AigcRetryInfo aigcRetryInfoCreateFromParcel;
            AigcTaskCodeInfo aigcTaskCodeInfoCreateFromParcel;
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i3 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    String string3 = parcel.readString();
                    int i5 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i5);
                    for (int i6 = 0; i6 != i5; i6++) {
                        arrayList2.add(AigcResource.CREATOR.createFromParcel(parcel));
                    }
                    linkedHashMap.put(string3, arrayList2);
                }
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                aigcRetryDetailCreateFromParcel = null;
            } else {
                aigcRetryDetailCreateFromParcel = AigcRetryDetail.CREATOR.createFromParcel(parcel);
            }
            AigcRetryDetail aigcRetryDetail = aigcRetryDetailCreateFromParcel;
            if (parcel.readInt() == 0) {
                aigcRetryInfoCreateFromParcel = null;
            } else {
                aigcRetryInfoCreateFromParcel = AigcRetryInfo.CREATOR.createFromParcel(parcel);
            }
            AigcRetryInfo aigcRetryInfo = aigcRetryInfoCreateFromParcel;
            if (parcel.readInt() == 0) {
                aigcTaskCodeInfoCreateFromParcel = null;
            } else {
                aigcTaskCodeInfoCreateFromParcel = AigcTaskCodeInfo.CREATOR.createFromParcel(parcel);
            }
            AigcTaskCodeInfo aigcTaskCodeInfo = aigcTaskCodeInfoCreateFromParcel;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(AigcResource.CREATOR.createFromParcel(parcel));
                }
            }
            return new AigcProcessTaskInfoResponse(string, i, i2, numValueOf, string2, linkedHashMap, string4, string5, string6, z, aigcRetryDetail, aigcRetryInfo, aigcTaskCodeInfo, lValueOf, arrayList);
        }
    };

    @SerializedName("code_info")
    public final AigcTaskCodeInfo codeInfo;

    @SerializedName("create_time")
    public final Long createTime;

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("raw_resource_list")
    public final List<AigcResource> rawResourceList;

    @SerializedName("resource_map")
    public final Map<String, List<AigcResource>> resourceMap;

    @SerializedName("resp_json")
    public final String respJson;

    @SerializedName("retry_detail")
    public final AigcRetryDetail retryDetail;

    @SerializedName("retry_info")
    public final AigcRetryInfo retryInfo;

    @SerializedName("in_progress")
    public final boolean serverKeyNodeWithInProgress;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("task_status")
    public final int taskStatus;

    @SerializedName("ugc_effect_id")
    public final String ugcEffectId;

    @SerializedName("update_time")
    public final int updateTime;

    @SerializedName("wait_minutes")
    public final Integer waitMinutes;

    @SerializedName("wait_time_tip")
    public final String waitTimeTip;

    public final AigcProcessTaskInfoResponse copy(String str, int i, int i2, Integer num, String str2, Map<String, ? extends List<AigcResource>> map, String str3, String str4, String str5, boolean z, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo, Long l, List<AigcResource> list) {
        return new AigcProcessTaskInfoResponse(str, i, i2, num, str2, map, str3, str4, str5, z, aigcRetryDetail, aigcRetryInfo, aigcTaskCodeInfo, l, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcProcessTaskInfoResponse)) {
            return false;
        }
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) obj;
        return Intrinsics.areEqual(this.taskId, aigcProcessTaskInfoResponse.taskId) && this.taskStatus == aigcProcessTaskInfoResponse.taskStatus && this.updateTime == aigcProcessTaskInfoResponse.updateTime && Intrinsics.areEqual(this.waitMinutes, aigcProcessTaskInfoResponse.waitMinutes) && Intrinsics.areEqual(this.waitTimeTip, aigcProcessTaskInfoResponse.waitTimeTip) && Intrinsics.areEqual(this.resourceMap, aigcProcessTaskInfoResponse.resourceMap) && Intrinsics.areEqual(this.respJson, aigcProcessTaskInfoResponse.respJson) && Intrinsics.areEqual(this.effectId, aigcProcessTaskInfoResponse.effectId) && Intrinsics.areEqual(this.ugcEffectId, aigcProcessTaskInfoResponse.ugcEffectId) && this.serverKeyNodeWithInProgress == aigcProcessTaskInfoResponse.serverKeyNodeWithInProgress && Intrinsics.areEqual(this.retryDetail, aigcProcessTaskInfoResponse.retryDetail) && Intrinsics.areEqual(this.retryInfo, aigcProcessTaskInfoResponse.retryInfo) && Intrinsics.areEqual(this.codeInfo, aigcProcessTaskInfoResponse.codeInfo) && Intrinsics.areEqual(this.createTime, aigcProcessTaskInfoResponse.createTime) && Intrinsics.areEqual(this.rawResourceList, aigcProcessTaskInfoResponse.rawResourceList);
    }

    public final Boolean getHasSubTask() {
        return null;
    }

    public final Boolean getInProgress() {
        return null;
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.taskStatus) * 31) + this.updateTime) * 31;
        Integer num = this.waitMinutes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.waitTimeTip;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, List<AigcResource>> map = this.resourceMap;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.respJson;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.effectId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ugcEffectId;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.serverKeyNodeWithInProgress ? 1231 : 1237)) * 31;
        AigcRetryDetail aigcRetryDetail = this.retryDetail;
        int iHashCode8 = (iHashCode7 + (aigcRetryDetail == null ? 0 : aigcRetryDetail.hashCode())) * 31;
        AigcRetryInfo aigcRetryInfo = this.retryInfo;
        int iHashCode9 = (iHashCode8 + (aigcRetryInfo == null ? 0 : aigcRetryInfo.hashCode())) * 31;
        AigcTaskCodeInfo aigcTaskCodeInfo = this.codeInfo;
        int iHashCode10 = (iHashCode9 + (aigcTaskCodeInfo == null ? 0 : aigcTaskCodeInfo.hashCode())) * 31;
        Long l = this.createTime;
        int iHashCode11 = (iHashCode10 + (l == null ? 0 : l.hashCode())) * 31;
        List<AigcResource> list = this.rawResourceList;
        return iHashCode11 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AigcProcessTaskInfoResponse(taskId=" + this.taskId + ", taskStatus=" + this.taskStatus + ", updateTime=" + this.updateTime + ", waitMinutes=" + this.waitMinutes + ", waitTimeTip=" + this.waitTimeTip + ", resourceMap=" + this.resourceMap + ", respJson=" + this.respJson + ", effectId=" + this.effectId + ", ugcEffectId=" + this.ugcEffectId + ", serverKeyNodeWithInProgress=" + this.serverKeyNodeWithInProgress + ", retryDetail=" + this.retryDetail + ", retryInfo=" + this.retryInfo + ", codeInfo=" + this.codeInfo + ", createTime=" + this.createTime + ", rawResourceList=" + this.rawResourceList + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.taskId);
        dest.writeInt(this.taskStatus);
        dest.writeInt(this.updateTime);
        Integer num = this.waitMinutes;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.waitTimeTip);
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
        dest.writeString(this.respJson);
        dest.writeString(this.effectId);
        dest.writeString(this.ugcEffectId);
        dest.writeInt(this.serverKeyNodeWithInProgress ? 1 : 0);
        AigcRetryDetail aigcRetryDetail = this.retryDetail;
        if (aigcRetryDetail == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcRetryDetail.writeToParcel(dest, i);
        }
        AigcRetryInfo aigcRetryInfo = this.retryInfo;
        if (aigcRetryInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcRetryInfo.writeToParcel(dest, i);
        }
        AigcTaskCodeInfo aigcTaskCodeInfo = this.codeInfo;
        if (aigcTaskCodeInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcTaskCodeInfo.writeToParcel(dest, i);
        }
        Long l = this.createTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        List<AigcResource> list = this.rawResourceList;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<AigcResource> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, i);
        }
    }

    public final AigcTaskCodeInfo getCodeInfo() {
        return this.codeInfo;
    }

    public final AigcTaskCodeInfo getCodeInfoImpl() {
        return this.codeInfo;
    }

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final Long getCreateTimeImpl() {
        return this.createTime;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectIdImpl() {
        return this.effectId;
    }

    public final boolean getInProgressImpl() {
        return this.serverKeyNodeWithInProgress;
    }

    public final List<AigcResource> getRawResourceListImpl() {
        return this.rawResourceList;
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

    public final AigcRetryInfo getRetryInfo() {
        return this.retryInfo;
    }

    public final AigcRetryInfo getRetryInfoImpl() {
        return this.retryInfo;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskIdImpl() {
        return this.taskId;
    }

    public final int getTaskStatusImpl() {
        return this.taskStatus;
    }

    public final String getUgcEffectId() {
        return this.ugcEffectId;
    }

    public final String getUgcEffectIdImpl() {
        return this.ugcEffectId;
    }

    public final int getUpdateTimeImpl() {
        return this.updateTime;
    }

    public final Integer getWaitMinutesImpl() {
        return this.waitMinutes;
    }

    public final String getWaitTimeTip() {
        return this.waitTimeTip;
    }

    public final String getWaitTimeTipImpl() {
        return this.waitTimeTip;
    }

    public final Integer getTaskStatus() {
        return Integer.valueOf(this.taskStatus);
    }

    public final Long getUpdateTime() {
        return Long.valueOf(this.updateTime);
    }

    public final Long getWaitMinutes() {
        if (this.waitMinutes != null) {
            return Long.valueOf(r0.intValue());
        }
        return null;
    }

    public final List<String> getFirstRawResourceUrlList() {
        UrlStruct urlImpl;
        List<AigcResource> list = this.rawResourceList;
        if (list != null && list.size() == 1) {
            AigcResource aigcResource = (AigcResource) CollectionsKt___CollectionsKt.firstOrNull((List) this.rawResourceList);
            if (aigcResource != null && (urlImpl = aigcResource.getUrlImpl()) != null) {
                return urlImpl.getUrlListImpl();
            }
            return null;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AigcProcessTaskInfoResponse(String str, int i, int i2, Integer num, String str2, Map<String, ? extends List<AigcResource>> map, String str3, String str4, String str5, boolean z, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo, Long l, List<AigcResource> list) {
        this.taskId = str;
        this.taskStatus = i;
        this.updateTime = i2;
        this.waitMinutes = num;
        this.waitTimeTip = str2;
        this.resourceMap = map;
        this.respJson = str3;
        this.effectId = str4;
        this.ugcEffectId = str5;
        this.serverKeyNodeWithInProgress = z;
        this.retryDetail = aigcRetryDetail;
        this.retryInfo = aigcRetryInfo;
        this.codeInfo = aigcTaskCodeInfo;
        this.createTime = l;
        this.rawResourceList = list;
    }
}
