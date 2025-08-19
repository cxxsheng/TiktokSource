package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class IPExtraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<IPExtraInfo> CREATOR = new C445510HSg(IPExtraInfo.class);

    @SerializedName("ip_category")
    public final Integer IPCategory;

    @SerializedName("alias_list")
    public final List<String> aliasList;

    @SerializedName("area")
    public final String area;

    @SerializedName("category_name")
    public final String categoryName;

    @SerializedName("duration")
    public final Integer duration;

    @SerializedName("related_staff_list")
    public final List<String> relatedStaffList;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("video_title_list")
    public final List<String> videoTitleList;

    @SerializedName("year")
    public final String year;

    public final IPExtraInfo copy(@AlbumIPCategory Integer num, String str, String str2, String str3, Integer num2, Integer num3, List<String> list, List<String> list2, List<String> list3) {
        return new IPExtraInfo(num, str, str2, str3, num2, num3, list, list2, list3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPExtraInfo)) {
            return false;
        }
        IPExtraInfo iPExtraInfo = (IPExtraInfo) obj;
        return Intrinsics.areEqual(this.IPCategory, iPExtraInfo.IPCategory) && Intrinsics.areEqual(this.categoryName, iPExtraInfo.categoryName) && Intrinsics.areEqual(this.area, iPExtraInfo.area) && Intrinsics.areEqual(this.year, iPExtraInfo.year) && Intrinsics.areEqual(this.status, iPExtraInfo.status) && Intrinsics.areEqual(this.duration, iPExtraInfo.duration) && Intrinsics.areEqual(this.aliasList, iPExtraInfo.aliasList) && Intrinsics.areEqual(this.relatedStaffList, iPExtraInfo.relatedStaffList) && Intrinsics.areEqual(this.videoTitleList, iPExtraInfo.videoTitleList);
    }

    public int hashCode() {
        Integer num = this.IPCategory;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.categoryName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.area;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.year;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.status;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.duration;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<String> list = this.aliasList;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.relatedStaffList;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.videoTitleList;
        return iHashCode8 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IPExtraInfo(IPCategory=");
        sb.append(this.IPCategory);
        sb.append(", categoryName=");
        sb.append(this.categoryName);
        sb.append(", area=");
        sb.append(this.area);
        sb.append(", year=");
        sb.append(this.year);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", aliasList=");
        sb.append(this.aliasList);
        sb.append(", relatedStaffList=");
        sb.append(this.relatedStaffList);
        sb.append(", videoTitleList=");
        sb.append(this.videoTitleList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.IPCategory == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.IPCategory.intValue());
        }
        parcel.writeString(this.categoryName);
        parcel.writeString(this.area);
        parcel.writeString(this.year);
        if (this.status == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.status.intValue());
        }
        if (this.duration == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.duration.intValue());
        }
        parcel.writeStringList(this.aliasList);
        parcel.writeStringList(this.relatedStaffList);
        parcel.writeStringList(this.videoTitleList);
    }

    public final List<String> getAliasList() {
        return this.aliasList;
    }

    public final String getArea() {
        return this.area;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Integer getIPCategory() {
        return this.IPCategory;
    }

    public final List<String> getRelatedStaffList() {
        return this.relatedStaffList;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final List<String> getVideoTitleList() {
        return this.videoTitleList;
    }

    public final String getYear() {
        return this.year;
    }

    public IPExtraInfo() {
        this(null, "", "", "", null, null, null, null, null);
    }

    public IPExtraInfo(Parcel parcel) {
        this(null, "", "", "", null, null, null, null, null);
        if (parcel.readByte() == 0) {
            this.IPCategory = null;
        } else {
            this.IPCategory = Integer.valueOf(parcel.readInt());
        }
        this.categoryName = parcel.readString();
        this.area = parcel.readString();
        this.year = parcel.readString();
        if (parcel.readByte() == 0) {
            this.status = null;
        } else {
            this.status = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.duration = null;
        } else {
            this.duration = Integer.valueOf(parcel.readInt());
        }
        this.aliasList = parcel.createStringArrayList();
        this.relatedStaffList = parcel.createStringArrayList();
        this.videoTitleList = parcel.createStringArrayList();
    }

    public IPExtraInfo(@AlbumIPCategory Integer num, String str, String str2, String str3, Integer num2, Integer num3, List<String> list, List<String> list2, List<String> list3) {
        this.IPCategory = num;
        this.categoryName = str;
        this.area = str2;
        this.year = str3;
        this.status = num2;
        this.duration = num3;
        this.aliasList = list;
        this.relatedStaffList = list2;
        this.videoTitleList = list3;
    }
}
