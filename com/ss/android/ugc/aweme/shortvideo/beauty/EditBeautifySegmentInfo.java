package com.ss.android.ugc.aweme.shortvideo.beauty;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditBeautifySegmentInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditBeautifySegmentInfo> CREATOR = new Parcelable.Creator<EditBeautifySegmentInfo>() { // from class: X.0RMM
        @Override // android.os.Parcelable.Creator
        public final EditBeautifySegmentInfo[] newArray(int i) {
            return new EditBeautifySegmentInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditBeautifySegmentInfo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new EditBeautifySegmentInfo(string, string2, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string3, string4, string5, string6, string7, string8, z);
        }
    };

    @SerializedName("edit_beautify_id_child")
    public String editBeautifyIdChild;

    @SerializedName("edit_beautify_id_parent")
    public String editBeautifyIdParent;

    @SerializedName("edit_beautify_name")
    public String editBeautifyName;

    @SerializedName("edit_beautify_name_child")
    public String editBeautifyNameChild;

    @SerializedName("edit_beautify_name_list")
    public List<String> editBeautifyNameList;

    @SerializedName("edit_beautify_name_parent")
    public String editBeautifyNameParent;

    @SerializedName("edit_beautify_style_id")
    public String editBeautifyStyleId;

    @SerializedName("edit_beautify_style_name")
    public String editBeautifyStyleName;

    @SerializedName("edit_beautify_value")
    public String editBeautifyValue;

    @SerializedName("edit_beautify_value_list")
    public List<String> editBeautifyvalueList;

    @SerializedName("is_use_edit_beautify")
    public boolean isUseEditBeautify;

    public final EditBeautifySegmentInfo copy(String str, String str2, List<String> editBeautifyNameList, List<String> editBeautifyvalueList, String str3, String str4, String str5, String str6, String str7, String str8, boolean z) {
        Intrinsics.checkNotNullParameter(editBeautifyNameList, "editBeautifyNameList");
        Intrinsics.checkNotNullParameter(editBeautifyvalueList, "editBeautifyvalueList");
        return new EditBeautifySegmentInfo(str, str2, editBeautifyNameList, editBeautifyvalueList, str3, str4, str5, str6, str7, str8, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditBeautifySegmentInfo)) {
            return false;
        }
        EditBeautifySegmentInfo editBeautifySegmentInfo = (EditBeautifySegmentInfo) obj;
        return Intrinsics.areEqual(this.editBeautifyName, editBeautifySegmentInfo.editBeautifyName) && Intrinsics.areEqual(this.editBeautifyValue, editBeautifySegmentInfo.editBeautifyValue) && Intrinsics.areEqual(this.editBeautifyNameList, editBeautifySegmentInfo.editBeautifyNameList) && Intrinsics.areEqual(this.editBeautifyvalueList, editBeautifySegmentInfo.editBeautifyvalueList) && Intrinsics.areEqual(this.editBeautifyNameParent, editBeautifySegmentInfo.editBeautifyNameParent) && Intrinsics.areEqual(this.editBeautifyIdParent, editBeautifySegmentInfo.editBeautifyIdParent) && Intrinsics.areEqual(this.editBeautifyNameChild, editBeautifySegmentInfo.editBeautifyNameChild) && Intrinsics.areEqual(this.editBeautifyIdChild, editBeautifySegmentInfo.editBeautifyIdChild) && Intrinsics.areEqual(this.editBeautifyStyleId, editBeautifySegmentInfo.editBeautifyStyleId) && Intrinsics.areEqual(this.editBeautifyStyleName, editBeautifySegmentInfo.editBeautifyStyleName) && this.isUseEditBeautify == editBeautifySegmentInfo.isUseEditBeautify;
    }

    public int hashCode() {
        String str = this.editBeautifyName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.editBeautifyValue;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.editBeautifyNameList.hashCode()) * 31) + this.editBeautifyvalueList.hashCode()) * 31;
        String str3 = this.editBeautifyNameParent;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.editBeautifyIdParent;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.editBeautifyNameChild;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.editBeautifyIdChild;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.editBeautifyStyleId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.editBeautifyStyleName;
        return ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.isUseEditBeautify ? 1231 : 1237);
    }

    public String toString() {
        return "EditBeautifySegmentInfo(editBeautifyName=" + this.editBeautifyName + ", editBeautifyValue=" + this.editBeautifyValue + ", editBeautifyNameList=" + this.editBeautifyNameList + ", editBeautifyvalueList=" + this.editBeautifyvalueList + ", editBeautifyNameParent=" + this.editBeautifyNameParent + ", editBeautifyIdParent=" + this.editBeautifyIdParent + ", editBeautifyNameChild=" + this.editBeautifyNameChild + ", editBeautifyIdChild=" + this.editBeautifyIdChild + ", editBeautifyStyleId=" + this.editBeautifyStyleId + ", editBeautifyStyleName=" + this.editBeautifyStyleName + ", isUseEditBeautify=" + this.isUseEditBeautify + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.editBeautifyName);
        dest.writeString(this.editBeautifyValue);
        dest.writeStringList(this.editBeautifyNameList);
        dest.writeStringList(this.editBeautifyvalueList);
        dest.writeString(this.editBeautifyNameParent);
        dest.writeString(this.editBeautifyIdParent);
        dest.writeString(this.editBeautifyNameChild);
        dest.writeString(this.editBeautifyIdChild);
        dest.writeString(this.editBeautifyStyleId);
        dest.writeString(this.editBeautifyStyleName);
        dest.writeInt(this.isUseEditBeautify ? 1 : 0);
    }

    public final String getEditBeautifyIdChild() {
        return this.editBeautifyIdChild;
    }

    public final String getEditBeautifyIdParent() {
        return this.editBeautifyIdParent;
    }

    public final String getEditBeautifyName() {
        return this.editBeautifyName;
    }

    public final String getEditBeautifyNameChild() {
        return this.editBeautifyNameChild;
    }

    public final List<String> getEditBeautifyNameList() {
        return this.editBeautifyNameList;
    }

    public final String getEditBeautifyNameParent() {
        return this.editBeautifyNameParent;
    }

    public final String getEditBeautifyStyleId() {
        return this.editBeautifyStyleId;
    }

    public final String getEditBeautifyStyleName() {
        return this.editBeautifyStyleName;
    }

    public final String getEditBeautifyValue() {
        return this.editBeautifyValue;
    }

    public final List<String> getEditBeautifyvalueList() {
        return this.editBeautifyvalueList;
    }

    public final boolean isUseEditBeautify() {
        return this.isUseEditBeautify;
    }

    public EditBeautifySegmentInfo() {
        this("", "", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), "", "", "", "", "", "", false);
    }

    public final Map<String, String> getBeautyParams() {
        String str;
        Pair[] pairArr = new Pair[7];
        String str2 = this.editBeautifyNameParent;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("edit_beautify_name_parent", str2);
        String str4 = this.editBeautifyIdParent;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("edit_beautify_id_parent", str4);
        String str5 = this.editBeautifyNameChild;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[2] = TuplesKt.to("edit_beautify_name_child", str5);
        String str6 = this.editBeautifyIdChild;
        if (str6 == null) {
            str6 = "";
        }
        pairArr[3] = TuplesKt.to("edit_beautify_id_child", str6);
        String str7 = this.editBeautifyStyleId;
        if (str7 == null) {
            str7 = "";
        }
        pairArr[4] = TuplesKt.to("edit_beautify_style_id", str7);
        String str8 = this.editBeautifyStyleName;
        if (str8 != null) {
            str3 = str8;
        }
        pairArr[5] = TuplesKt.to("edit_beautify_style_name", str3);
        if (this.isUseEditBeautify) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[6] = TuplesKt.to("is_use_edit_beautify", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void setEditBeautifyIdChild(String str) {
        this.editBeautifyIdChild = str;
    }

    public final void setEditBeautifyIdParent(String str) {
        this.editBeautifyIdParent = str;
    }

    public final void setEditBeautifyName(String str) {
        this.editBeautifyName = str;
    }

    public final void setEditBeautifyNameChild(String str) {
        this.editBeautifyNameChild = str;
    }

    public final void setEditBeautifyNameParent(String str) {
        this.editBeautifyNameParent = str;
    }

    public final void setEditBeautifyStyleId(String str) {
        this.editBeautifyStyleId = str;
    }

    public final void setEditBeautifyStyleName(String str) {
        this.editBeautifyStyleName = str;
    }

    public final void setEditBeautifyValue(String str) {
        this.editBeautifyValue = str;
    }

    public final void setUseEditBeautify(boolean z) {
        this.isUseEditBeautify = z;
    }

    public final void setEditBeautifyNameList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.editBeautifyNameList = list;
    }

    public final void setEditBeautifyvalueList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.editBeautifyvalueList = list;
    }

    public EditBeautifySegmentInfo(String str, String str2, List<String> editBeautifyNameList, List<String> editBeautifyvalueList, String str3, String str4, String str5, String str6, String str7, String str8, boolean z) {
        Intrinsics.checkNotNullParameter(editBeautifyNameList, "editBeautifyNameList");
        Intrinsics.checkNotNullParameter(editBeautifyvalueList, "editBeautifyvalueList");
        this.editBeautifyName = str;
        this.editBeautifyValue = str2;
        this.editBeautifyNameList = editBeautifyNameList;
        this.editBeautifyvalueList = editBeautifyvalueList;
        this.editBeautifyNameParent = str3;
        this.editBeautifyIdParent = str4;
        this.editBeautifyNameChild = str5;
        this.editBeautifyIdChild = str6;
        this.editBeautifyStyleId = str7;
        this.editBeautifyStyleName = str8;
        this.isUseEditBeautify = z;
    }
}
