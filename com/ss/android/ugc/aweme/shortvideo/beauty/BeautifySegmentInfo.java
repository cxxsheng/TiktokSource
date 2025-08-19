package com.ss.android.ugc.aweme.shortvideo.beauty;

import O.O;
import X.C0TM8;
import X.InterfaceC701290RWa;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import java.io.Serializable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class BeautifySegmentInfo implements Parcelable, Serializable {

    @SerializedName("beauty_loaded")
    public boolean beautyLoaded;

    @SerializedName("beauty_switch")
    public boolean beautySwitch;

    @SerializedName("is_beautify")
    public boolean isBeautify;

    @SerializedName("beauty_manual_changed")
    public boolean mobBeautyManualChanged;

    @SerializedName("shoot_beautify_category")
    public String mobShootBeautifyCategory;

    @SerializedName("shoot_beautify_name")
    public String mobShootBeautifyName;

    @SerializedName("shoot_beautify_style_id")
    public String mobShootBeautifyStyleId;

    @SerializedName("shoot_beautify_style_name")
    public String mobShootBeautifyStyleName;

    @SerializedName("shoot_beautify_value")
    public String mobShootBeautifyValue;

    @SerializedName("shoot_body_shape_name_list")
    public String mobShootBodyShapeNameList;

    @SerializedName("shoot_body_shape_value_list")
    public String mobShootBodyShapeValueList;

    @SerializedName("shoot_makeup_name")
    public String mobShootMakeupName;

    @SerializedName("shoot_makeup_value")
    public String mobShootMakeupValue;
    public static final C0TM8 Companion = new Object() { // from class: X.0TM8
    };
    public static final Parcelable.Creator<BeautifySegmentInfo> CREATOR = new Parcelable.Creator<BeautifySegmentInfo>() { // from class: X.0TM7
        @Override // android.os.Parcelable.Creator
        public final BeautifySegmentInfo[] newArray(int i) {
            return new BeautifySegmentInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BeautifySegmentInfo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new BeautifySegmentInfo(string, string2, string3, string4, string5, string6, string7, z, z2, z3, z4, parcel.readString(), parcel.readString());
        }
    };

    public final BeautifySegmentInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, boolean z4, String str8, String str9) {
        return new BeautifySegmentInfo(str, str2, str3, str4, str5, str6, str7, z, z2, z3, z4, str8, str9);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BeautifySegmentInfo)) {
            return false;
        }
        BeautifySegmentInfo beautifySegmentInfo = (BeautifySegmentInfo) obj;
        return Intrinsics.areEqual(this.mobShootBeautifyName, beautifySegmentInfo.mobShootBeautifyName) && Intrinsics.areEqual(this.mobShootBeautifyValue, beautifySegmentInfo.mobShootBeautifyValue) && Intrinsics.areEqual(this.mobShootBeautifyCategory, beautifySegmentInfo.mobShootBeautifyCategory) && Intrinsics.areEqual(this.mobShootMakeupName, beautifySegmentInfo.mobShootMakeupName) && Intrinsics.areEqual(this.mobShootMakeupValue, beautifySegmentInfo.mobShootMakeupValue) && Intrinsics.areEqual(this.mobShootBodyShapeNameList, beautifySegmentInfo.mobShootBodyShapeNameList) && Intrinsics.areEqual(this.mobShootBodyShapeValueList, beautifySegmentInfo.mobShootBodyShapeValueList) && this.isBeautify == beautifySegmentInfo.isBeautify && this.beautyLoaded == beautifySegmentInfo.beautyLoaded && this.beautySwitch == beautifySegmentInfo.beautySwitch && this.mobBeautyManualChanged == beautifySegmentInfo.mobBeautyManualChanged && Intrinsics.areEqual(this.mobShootBeautifyStyleId, beautifySegmentInfo.mobShootBeautifyStyleId) && Intrinsics.areEqual(this.mobShootBeautifyStyleName, beautifySegmentInfo.mobShootBeautifyStyleName);
    }

    public int hashCode() {
        String str = this.mobShootBeautifyName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mobShootBeautifyValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mobShootBeautifyCategory;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mobShootMakeupName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mobShootMakeupValue;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mobShootBodyShapeNameList;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mobShootBodyShapeValueList;
        int iHashCode7 = (((((((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.isBeautify ? 1231 : 1237)) * 31) + (this.beautyLoaded ? 1231 : 1237)) * 31) + (this.beautySwitch ? 1231 : 1237)) * 31) + (this.mobBeautyManualChanged ? 1231 : 1237)) * 31;
        String str8 = this.mobShootBeautifyStyleId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mobShootBeautifyStyleName;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return O.C("BeautifySegmentInfo(mobShootBeautifyName=", this.mobShootBeautifyName, ", mobShootBeautifyValue=", this.mobShootBeautifyValue, ", mobShootBeautifyCategory=", this.mobShootBeautifyCategory, ", mobShootMakeupName=", this.mobShootMakeupName, ", mobShootMakeupValue=", this.mobShootMakeupValue, ", mobShootBodyShapeNameList=", this.mobShootBodyShapeNameList, ", mobShootBodyShapeValueList=", this.mobShootBodyShapeValueList, ", isBeautify=", Boolean.valueOf(this.isBeautify), ", beautyLoaded=", Boolean.valueOf(this.beautyLoaded), ", beautySwitch=", Boolean.valueOf(this.beautySwitch), ", mobBeautyManualChanged=", Boolean.valueOf(this.mobBeautyManualChanged), ", mobShootBeautifyStyleId=", this.mobShootBeautifyStyleId, ", mobShootBeautifyStyleName=", this.mobShootBeautifyStyleName, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.mobShootBeautifyName);
        dest.writeString(this.mobShootBeautifyValue);
        dest.writeString(this.mobShootBeautifyCategory);
        dest.writeString(this.mobShootMakeupName);
        dest.writeString(this.mobShootMakeupValue);
        dest.writeString(this.mobShootBodyShapeNameList);
        dest.writeString(this.mobShootBodyShapeValueList);
        dest.writeInt(this.isBeautify ? 1 : 0);
        dest.writeInt(this.beautyLoaded ? 1 : 0);
        dest.writeInt(this.beautySwitch ? 1 : 0);
        dest.writeInt(this.mobBeautyManualChanged ? 1 : 0);
        dest.writeString(this.mobShootBeautifyStyleId);
        dest.writeString(this.mobShootBeautifyStyleName);
    }

    public final boolean getBeautyLoaded() {
        return this.beautyLoaded;
    }

    public final boolean getBeautySwitch() {
        return this.beautySwitch;
    }

    public final boolean getMobBeautyManualChanged() {
        return this.mobBeautyManualChanged;
    }

    public final String getMobShootBeautifyCategory() {
        return this.mobShootBeautifyCategory;
    }

    public final String getMobShootBeautifyName() {
        return this.mobShootBeautifyName;
    }

    public final String getMobShootBeautifyStyleId() {
        return this.mobShootBeautifyStyleId;
    }

    public final String getMobShootBeautifyStyleName() {
        return this.mobShootBeautifyStyleName;
    }

    public final String getMobShootBeautifyValue() {
        return this.mobShootBeautifyValue;
    }

    public final String getMobShootBodyShapeNameList() {
        return this.mobShootBodyShapeNameList;
    }

    public final String getMobShootBodyShapeValueList() {
        return this.mobShootBodyShapeValueList;
    }

    public final String getMobShootMakeupName() {
        return this.mobShootMakeupName;
    }

    public final String getMobShootMakeupValue() {
        return this.mobShootMakeupValue;
    }

    public final boolean isBeautify() {
        return this.isBeautify;
    }

    public BeautifySegmentInfo() {
        this("", "", "", "", "", "", "", false, false, false, false, "", "");
    }

    public final Map<String, String> getBeautyParams() {
        Object obj;
        String str;
        Pair[] pairArr = new Pair[9];
        String str2 = this.mobShootBeautifyCategory;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("shoot_beautify_name", str2);
        String str4 = this.mobShootBeautifyName;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("shoot_beautify_name_list", str4);
        String str5 = this.mobShootMakeupName;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[2] = TuplesKt.to("shoot_makeup_name", str5);
        String str6 = this.mobShootBodyShapeNameList;
        if (str6 == null) {
            str6 = "";
        }
        pairArr[3] = TuplesKt.to("shoot_bodyshape_name_list", str6);
        boolean z = this.isBeautify;
        String str7 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("is_beautify", obj);
        if (!this.beautyLoaded) {
            str7 = "0";
        }
        pairArr[5] = TuplesKt.to("shoot_beautify_loaded", str7);
        if (this.beautySwitch) {
            str = "on";
        } else {
            str = "off";
        }
        pairArr[6] = TuplesKt.to("beauty_switch", str);
        String str8 = this.mobShootBeautifyStyleId;
        if (str8 == null) {
            str8 = "";
        }
        pairArr[7] = TuplesKt.to("shoot_beautify_style_id", str8);
        String str9 = this.mobShootBeautifyStyleName;
        if (str9 != null) {
            str3 = str9;
        }
        pairArr[8] = TuplesKt.to("shoot_beautify_style_name", str3);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void setBeautify(boolean z) {
        this.isBeautify = z;
    }

    public final void setBeautyLoaded(boolean z) {
        this.beautyLoaded = z;
    }

    public final void setBeautySwitch(boolean z) {
        this.beautySwitch = z;
    }

    public final void setMobBeautyManualChanged(boolean z) {
        this.mobBeautyManualChanged = z;
    }

    public final void setMobShootBeautifyCategory(String str) {
        this.mobShootBeautifyCategory = str;
    }

    public final void setMobShootBeautifyName(String str) {
        this.mobShootBeautifyName = str;
    }

    public final void setMobShootBeautifyStyleId(String str) {
        this.mobShootBeautifyStyleId = str;
    }

    public final void setMobShootBeautifyStyleName(String str) {
        this.mobShootBeautifyStyleName = str;
    }

    public final void setMobShootBeautifyValue(String str) {
        this.mobShootBeautifyValue = str;
    }

    public final void setMobShootBodyShapeNameList(String str) {
        this.mobShootBodyShapeNameList = str;
    }

    public final void setMobShootBodyShapeValueList(String str) {
        this.mobShootBodyShapeValueList = str;
    }

    public final void setMobShootMakeupName(String str) {
        this.mobShootMakeupName = str;
    }

    public final void setMobShootMakeupValue(String str) {
        this.mobShootMakeupValue = str;
    }

    @JvmStatic
    public static final void register(InterfaceC701290RWa mapping) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        mapping.LIZ(BeautifySegmentInfo.class, "beauty_segment_info");
    }

    public BeautifySegmentInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, boolean z4, String str8, String str9) {
        this.mobShootBeautifyName = str;
        this.mobShootBeautifyValue = str2;
        this.mobShootBeautifyCategory = str3;
        this.mobShootMakeupName = str4;
        this.mobShootMakeupValue = str5;
        this.mobShootBodyShapeNameList = str6;
        this.mobShootBodyShapeValueList = str7;
        this.isBeautify = z;
        this.beautyLoaded = z2;
        this.beautySwitch = z3;
        this.mobBeautyManualChanged = z4;
        this.mobShootBeautifyStyleId = str8;
        this.mobShootBeautifyStyleName = str9;
    }
}
