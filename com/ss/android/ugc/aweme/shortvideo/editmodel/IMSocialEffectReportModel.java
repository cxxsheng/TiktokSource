package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.IMSocialEffectReportModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class IMSocialEffectReportModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<IMSocialEffectReportModel> CREATOR = new Parcelable.Creator<IMSocialEffectReportModel>() { // from class: X.0bIa
        @Override // android.os.Parcelable.Creator
        public final IMSocialEffectReportModel[] newArray(int i) {
            return new IMSocialEffectReportModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IMSocialEffectReportModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new IMSocialEffectReportModel(string, i, numValueOf, numValueOf2, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("duet_layout")
    public Integer duetLayout;

    @SerializedName("duet_role")
    public Integer duetRole;

    @SerializedName("duet_type")
    public int duetType;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("effect_category")
    public String effectLabel;

    @SerializedName("effect_extra_info")
    public String extraInfo;

    public final IMSocialEffectReportModel copy(String str, int i, Integer num, Integer num2, String str2, String str3) {
        return new IMSocialEffectReportModel(str, i, num, num2, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMSocialEffectReportModel)) {
            return false;
        }
        IMSocialEffectReportModel iMSocialEffectReportModel = (IMSocialEffectReportModel) obj;
        return Intrinsics.areEqual(this.effectId, iMSocialEffectReportModel.effectId) && this.duetType == iMSocialEffectReportModel.duetType && Intrinsics.areEqual(this.duetLayout, iMSocialEffectReportModel.duetLayout) && Intrinsics.areEqual(this.duetRole, iMSocialEffectReportModel.duetRole) && Intrinsics.areEqual(this.effectLabel, iMSocialEffectReportModel.effectLabel) && Intrinsics.areEqual(this.extraInfo, iMSocialEffectReportModel.extraInfo);
    }

    public int hashCode() {
        String str = this.effectId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.duetType) * 31;
        Integer num = this.duetLayout;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.duetRole;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.effectLabel;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extraInfo;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSocialEffectReportModel(effectId=");
        sb.append(this.effectId);
        sb.append(", duetType=");
        sb.append(this.duetType);
        sb.append(", duetLayout=");
        sb.append(this.duetLayout);
        sb.append(", duetRole=");
        sb.append(this.duetRole);
        sb.append(", effectLabel=");
        sb.append(this.effectLabel);
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
        dest.writeInt(this.duetType);
        Integer num = this.duetLayout;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.duetRole;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.effectLabel);
        dest.writeString(this.extraInfo);
    }

    public final Integer getDuetLayout() {
        return this.duetLayout;
    }

    public final Integer getDuetRole() {
        return this.duetRole;
    }

    public final int getDuetType() {
        return this.duetType;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectLabel() {
        return this.effectLabel;
    }

    public final String getExtraInfo() {
        return this.extraInfo;
    }

    public final boolean isDuetType() {
        if (this.duetType == 1) {
            return true;
        }
        return false;
    }

    public IMSocialEffectReportModel() {
        this(null, 0, null, null, null, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int getEffectCategoryType() {
        String str = this.effectLabel;
        if (str != null) {
            switch (str.hashCode()) {
                case 1628665:
                    if (str.equals("5251")) {
                        return 0;
                    }
                    break;
                case 1628666:
                    if (str.equals("5252")) {
                        return 1;
                    }
                    break;
                case 1628667:
                    str.equals("5253");
                    return 2;
            }
        }
        return 2;
    }

    public final void setDuetLayout(Integer num) {
        this.duetLayout = num;
    }

    public final void setDuetRole(Integer num) {
        this.duetRole = num;
    }

    public final void setDuetType(int i) {
        this.duetType = i;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectLabel(String str) {
        this.effectLabel = str;
    }

    public final void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public IMSocialEffectReportModel(String str, int i, Integer num, Integer num2, String str2, String str3) {
        this.effectId = str;
        this.duetType = i;
        this.duetLayout = num;
        this.duetRole = num2;
        this.effectLabel = str2;
        this.extraInfo = str3;
    }
}
