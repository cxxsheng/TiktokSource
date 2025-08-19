package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.FragmentPropInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class FragmentPropInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<FragmentPropInfo> CREATOR = new Parcelable.Creator<FragmentPropInfo>() { // from class: X.0TR6
        @Override // android.os.Parcelable.Creator
        public final FragmentPropInfo[] newArray(int i) {
            return new FragmentPropInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FragmentPropInfo createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new FragmentPropInfo(string, string2, numValueOf, numValueOf2, string3, z, parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("grade_key")
    public String gradeKey;

    @SerializedName("is_auto_use_prop")
    public boolean isAutoUseProp;

    @SerializedName("mention_prop_info_list")
    public List<String> mentionPropInfoList;

    @SerializedName("prop_impr_position")
    public Integer propImprPosition;

    @SerializedName("prop_provider")
    public String propProvider;

    @SerializedName("prop_source")
    public String propSource;

    @SerializedName("prop_tab_order")
    public Integer propTabOrder;

    @SerializedName("prop_zip_size")
    public String propZipSize;

    @SerializedName("rec_id")
    public String recId;

    @SerializedName("search_params")
    public String searchParams;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.recId);
        dest.writeString(this.gradeKey);
        Integer num = this.propTabOrder;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.propImprPosition;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.propSource);
        dest.writeInt(this.isAutoUseProp ? 1 : 0);
        dest.writeStringList(this.mentionPropInfoList);
        dest.writeString(this.searchParams);
        dest.writeString(this.propProvider);
        dest.writeString(this.propZipSize);
    }

    public final String getGradeKey() {
        return this.gradeKey;
    }

    public final List<String> getMentionPropInfoList() {
        return this.mentionPropInfoList;
    }

    public final Integer getPropImprPosition() {
        return this.propImprPosition;
    }

    public final String getPropProvider() {
        return this.propProvider;
    }

    public final String getPropSource() {
        return this.propSource;
    }

    public final Integer getPropTabOrder() {
        return this.propTabOrder;
    }

    public final String getPropZipSize() {
        return this.propZipSize;
    }

    public final String getRecId() {
        return this.recId;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final boolean isAutoUseProp() {
        return this.isAutoUseProp;
    }

    public FragmentPropInfo() {
        this(null, null, null, null, null, false, new ArrayList(), null, null, null);
    }

    public final void setAutoUseProp(boolean z) {
        this.isAutoUseProp = z;
    }

    public final void setGradeKey(String str) {
        this.gradeKey = str;
    }

    public final void setPropImprPosition(Integer num) {
        this.propImprPosition = num;
    }

    public final void setPropProvider(String str) {
        this.propProvider = str;
    }

    public final void setPropSource(String str) {
        this.propSource = str;
    }

    public final void setPropTabOrder(Integer num) {
        this.propTabOrder = num;
    }

    public final void setPropZipSize(String str) {
        this.propZipSize = str;
    }

    public final void setRecId(String str) {
        this.recId = str;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public final void setMentionPropInfoList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mentionPropInfoList = list;
    }

    public FragmentPropInfo(String str, String str2, Integer num, Integer num2, String str3, boolean z, List<String> mentionPropInfoList, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(mentionPropInfoList, "mentionPropInfoList");
        this.recId = str;
        this.gradeKey = str2;
        this.propTabOrder = num;
        this.propImprPosition = num2;
        this.propSource = str3;
        this.isAutoUseProp = z;
        this.mentionPropInfoList = mentionPropInfoList;
        this.searchParams = str4;
        this.propProvider = str5;
        this.propZipSize = str6;
    }
}
