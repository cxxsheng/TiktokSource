package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiAwemeTagRateCardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiAwemeTagRateCardStruct> CREATOR = new C445510HSg(PoiAwemeTagRateCardStruct.class);

    @SerializedName("bottom_bar_type")
    public final int bottomBarType;

    @SerializedName("client_config")
    public final PoiTagRateCardClientConfig clientConfig;

    @SerializedName("coupon_desc")
    public final String couponDesc;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("exp_groups")
    public final List<PoiTagRateCardExpGroupStruct> expGroups;

    @SerializedName("extend_sec_time")
    public final int extendTime;

    @SerializedName("extra_json")
    public final String extraJson;

    @SerializedName("friend_page_desc")
    public final String friendPageDesc;

    @SerializedName("poi_name")
    public final String poiName;

    @SerializedName("rate_grades")
    public final List<PoiTagRateGradeStruct> rateGrade;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName("should_show_bottom_bar")
    public final Boolean shouldShowBottomBar;

    @SerializedName("small_desc")
    public final String smallDesc;

    public PoiAwemeTagRateCardStruct(Parcel parcel) {
        Boolean boolValueOf;
        this.extendTime = parcel.readInt();
        this.desc = parcel.readString();
        this.smallDesc = parcel.readString();
        this.rateGrade = parcel.createTypedArrayList(PoiTagRateGradeStruct.CREATOR);
        this.couponDesc = parcel.readString();
        this.poiName = parcel.readString();
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.shouldShowBottomBar = boolValueOf;
        this.bottomBarType = parcel.readInt();
        this.friendPageDesc = parcel.readString();
        this.schemaUrl = parcel.readString();
        this.expGroups = parcel.createTypedArrayList(PoiTagRateCardExpGroupStruct.CREATOR);
        this.clientConfig = (PoiTagRateCardClientConfig) parcel.readParcelable(PoiTagRateCardClientConfig.class.getClassLoader());
        this.extraJson = parcel.readString();
    }

    public final PoiAwemeTagRateCardStruct copy(int i, String str, String str2, List<? extends PoiTagRateGradeStruct> list, String str3, String str4, Boolean bool, int i2, String str5, String str6, List<PoiTagRateCardExpGroupStruct> list2, PoiTagRateCardClientConfig poiTagRateCardClientConfig, String str7) {
        return new PoiAwemeTagRateCardStruct(i, str, str2, list, str3, str4, bool, i2, str5, str6, list2, poiTagRateCardClientConfig, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAwemeTagRateCardStruct)) {
            return false;
        }
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct = (PoiAwemeTagRateCardStruct) obj;
        return this.extendTime == poiAwemeTagRateCardStruct.extendTime && Intrinsics.areEqual(this.desc, poiAwemeTagRateCardStruct.desc) && Intrinsics.areEqual(this.smallDesc, poiAwemeTagRateCardStruct.smallDesc) && Intrinsics.areEqual(this.rateGrade, poiAwemeTagRateCardStruct.rateGrade) && Intrinsics.areEqual(this.couponDesc, poiAwemeTagRateCardStruct.couponDesc) && Intrinsics.areEqual(this.poiName, poiAwemeTagRateCardStruct.poiName) && Intrinsics.areEqual(this.shouldShowBottomBar, poiAwemeTagRateCardStruct.shouldShowBottomBar) && this.bottomBarType == poiAwemeTagRateCardStruct.bottomBarType && Intrinsics.areEqual(this.friendPageDesc, poiAwemeTagRateCardStruct.friendPageDesc) && Intrinsics.areEqual(this.schemaUrl, poiAwemeTagRateCardStruct.schemaUrl) && Intrinsics.areEqual(this.expGroups, poiAwemeTagRateCardStruct.expGroups) && Intrinsics.areEqual(this.clientConfig, poiAwemeTagRateCardStruct.clientConfig) && Intrinsics.areEqual(this.extraJson, poiAwemeTagRateCardStruct.extraJson);
    }

    public int hashCode() {
        int i = this.extendTime * 31;
        String str = this.desc;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.smallDesc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PoiTagRateGradeStruct> list = this.rateGrade;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.couponDesc;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.poiName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.shouldShowBottomBar;
        int iHashCode6 = (((iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31) + this.bottomBarType) * 31;
        String str5 = this.friendPageDesc;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.schemaUrl;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<PoiTagRateCardExpGroupStruct> list2 = this.expGroups;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PoiTagRateCardClientConfig poiTagRateCardClientConfig = this.clientConfig;
        int iHashCode10 = (iHashCode9 + (poiTagRateCardClientConfig == null ? 0 : poiTagRateCardClientConfig.hashCode())) * 31;
        String str7 = this.extraJson;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "PoiAwemeTagRateCardStruct(extendTime=" + this.extendTime + ", desc=" + this.desc + ", smallDesc=" + this.smallDesc + ", rateGrade=" + this.rateGrade + ", couponDesc=" + this.couponDesc + ", poiName=" + this.poiName + ", shouldShowBottomBar=" + this.shouldShowBottomBar + ", bottomBarType=" + this.bottomBarType + ", friendPageDesc=" + this.friendPageDesc + ", schemaUrl=" + this.schemaUrl + ", expGroups=" + this.expGroups + ", clientConfig=" + this.clientConfig + ", extraJson=" + this.extraJson + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeInt(this.extendTime);
        parcel.writeString(this.desc);
        parcel.writeString(this.smallDesc);
        parcel.writeTypedList(this.rateGrade);
        parcel.writeString(this.couponDesc);
        parcel.writeString(this.poiName);
        if (this.shouldShowBottomBar == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.shouldShowBottomBar.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeInt(this.bottomBarType);
        parcel.writeString(this.friendPageDesc);
        parcel.writeString(this.schemaUrl);
        parcel.writeTypedList(this.expGroups);
        parcel.writeParcelable(this.clientConfig, i);
        parcel.writeString(this.extraJson);
    }

    public final int getBottomBarType() {
        return this.bottomBarType;
    }

    public final PoiTagRateCardClientConfig getClientConfig() {
        return this.clientConfig;
    }

    public final String getCouponDesc() {
        return this.couponDesc;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final List<PoiTagRateCardExpGroupStruct> getExpGroups() {
        return this.expGroups;
    }

    public final int getExtendTime() {
        return this.extendTime;
    }

    public final String getExtraJson() {
        return this.extraJson;
    }

    public final String getFriendPageDesc() {
        return this.friendPageDesc;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final List<PoiTagRateGradeStruct> getRateGrade() {
        return this.rateGrade;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final Boolean getShouldShowBottomBar() {
        return this.shouldShowBottomBar;
    }

    public final String getSmallDesc() {
        return this.smallDesc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiAwemeTagRateCardStruct(int i, String str, String str2, List<? extends PoiTagRateGradeStruct> list, String str3, String str4, Boolean bool, int i2, String str5, String str6, List<PoiTagRateCardExpGroupStruct> list2, PoiTagRateCardClientConfig poiTagRateCardClientConfig, String str7) {
        this.extendTime = i;
        this.desc = str;
        this.smallDesc = str2;
        this.rateGrade = list;
        this.couponDesc = str3;
        this.poiName = str4;
        this.shouldShowBottomBar = bool;
        this.bottomBarType = i2;
        this.friendPageDesc = str5;
        this.schemaUrl = str6;
        this.expGroups = list2;
        this.clientConfig = poiTagRateCardClientConfig;
        this.extraJson = str7;
    }
}
