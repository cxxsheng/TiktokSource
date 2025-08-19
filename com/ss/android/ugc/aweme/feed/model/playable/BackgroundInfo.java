package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BackgroundInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<BackgroundInfo> CREATOR = new C445510HSg(BackgroundInfo.class);

    @SerializedName("abnormal_end_info")
    public final SuccessEndInfo abnormalEndInfo;

    @SerializedName("section_info")
    public final List<SectionInfo> sectionInfos;

    @SerializedName("success_end_info")
    public final SuccessEndInfo successEndInfo;

    public final BackgroundInfo copy(List<SectionInfo> list, SuccessEndInfo successEndInfo, SuccessEndInfo successEndInfo2) {
        return new BackgroundInfo(list, successEndInfo, successEndInfo2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackgroundInfo)) {
            return false;
        }
        BackgroundInfo backgroundInfo = (BackgroundInfo) obj;
        return Intrinsics.areEqual(this.sectionInfos, backgroundInfo.sectionInfos) && Intrinsics.areEqual(this.successEndInfo, backgroundInfo.successEndInfo) && Intrinsics.areEqual(this.abnormalEndInfo, backgroundInfo.abnormalEndInfo);
    }

    public int hashCode() {
        List<SectionInfo> list = this.sectionInfos;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        SuccessEndInfo successEndInfo = this.successEndInfo;
        int iHashCode2 = (iHashCode + (successEndInfo == null ? 0 : successEndInfo.hashCode())) * 31;
        SuccessEndInfo successEndInfo2 = this.abnormalEndInfo;
        return iHashCode2 + (successEndInfo2 != null ? successEndInfo2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundInfo(sectionInfos=");
        sb.append(this.sectionInfos);
        sb.append(", successEndInfo=");
        sb.append(this.successEndInfo);
        sb.append(", abnormalEndInfo=");
        sb.append(this.abnormalEndInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.sectionInfos);
        parcel.writeParcelable(this.successEndInfo, i);
        parcel.writeParcelable(this.abnormalEndInfo, i);
    }

    public final SuccessEndInfo getAbnormalEndInfo() {
        return this.abnormalEndInfo;
    }

    public final List<SectionInfo> getSectionInfos() {
        return this.sectionInfos;
    }

    public final SuccessEndInfo getSuccessEndInfo() {
        return this.successEndInfo;
    }

    public BackgroundInfo() {
        this(null, null, null);
    }

    public BackgroundInfo(Parcel parcel) {
        this(null, null, null);
        this.sectionInfos = parcel.createTypedArrayList(SectionInfo.CREATOR);
        this.successEndInfo = (SuccessEndInfo) parcel.readParcelable(SuccessEndInfo.class.getClassLoader());
        this.abnormalEndInfo = (SuccessEndInfo) parcel.readParcelable(SuccessEndInfo.class.getClassLoader());
    }

    public BackgroundInfo(List<SectionInfo> list, SuccessEndInfo successEndInfo, SuccessEndInfo successEndInfo2) {
        this.sectionInfos = list;
        this.successEndInfo = successEndInfo;
        this.abnormalEndInfo = successEndInfo2;
    }
}
