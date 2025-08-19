package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCMobData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCMobData> CREATOR = new Parcelable.Creator<AIGCMobData>() { // from class: X.0GMQ
        @Override // android.os.Parcelable.Creator
        public final AIGCMobData[] newArray(int i) {
            return new AIGCMobData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCMobData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIGCMobData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("ai_create_page")
    public final String aiCreatePage;

    @SerializedName("ai_role_enter_method")
    public final String aiRoleEnterMethod;

    @SerializedName("aigc_generated_mode")
    public final String aigcGeneratedMode;

    @SerializedName("agic_prop_from")
    public final String aigcPropFrom;

    @SerializedName("plus_icon_type")
    public final String plusIconType;

    public final AIGCMobData copy(String str, String str2, String str3, String str4, String str5) {
        return new AIGCMobData(str, str2, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCMobData)) {
            return false;
        }
        AIGCMobData aIGCMobData = (AIGCMobData) obj;
        return Intrinsics.areEqual(this.plusIconType, aIGCMobData.plusIconType) && Intrinsics.areEqual(this.aigcPropFrom, aIGCMobData.aigcPropFrom) && Intrinsics.areEqual(this.aigcGeneratedMode, aIGCMobData.aigcGeneratedMode) && Intrinsics.areEqual(this.aiCreatePage, aIGCMobData.aiCreatePage) && Intrinsics.areEqual(this.aiRoleEnterMethod, aIGCMobData.aiRoleEnterMethod);
    }

    public int hashCode() {
        String str = this.plusIconType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aigcPropFrom;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.aigcGeneratedMode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.aiCreatePage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.aiRoleEnterMethod;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCMobData(plusIconType=");
        sb.append(this.plusIconType);
        sb.append(", aigcPropFrom=");
        sb.append(this.aigcPropFrom);
        sb.append(", aigcGeneratedMode=");
        sb.append(this.aigcGeneratedMode);
        sb.append(", aiCreatePage=");
        sb.append(this.aiCreatePage);
        sb.append(", aiRoleEnterMethod=");
        sb.append(this.aiRoleEnterMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.plusIconType);
        dest.writeString(this.aigcPropFrom);
        dest.writeString(this.aigcGeneratedMode);
        dest.writeString(this.aiCreatePage);
        dest.writeString(this.aiRoleEnterMethod);
    }

    public final String getAiCreatePage() {
        return this.aiCreatePage;
    }

    public final String getAiRoleEnterMethod() {
        return this.aiRoleEnterMethod;
    }

    public final String getAigcGeneratedMode() {
        return this.aigcGeneratedMode;
    }

    public final String getAigcPropFrom() {
        return this.aigcPropFrom;
    }

    public final String getPlusIconType() {
        return this.plusIconType;
    }

    public AIGCMobData() {
        this(null, null, null, "inspiration", null);
    }

    public AIGCMobData(String str) {
        this(str, null, null, "inspiration", null);
    }

    public AIGCMobData(String str, String str2) {
        this(str, str2, null, "inspiration", null);
    }

    public AIGCMobData(String str, String str2, String str3) {
        this(str, str2, str3, "inspiration", null);
    }

    public AIGCMobData(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, null);
    }

    public AIGCMobData(String str, String str2, String str3, String str4, String str5) {
        this.plusIconType = str;
        this.aigcPropFrom = str2;
        this.aigcGeneratedMode = str3;
        this.aiCreatePage = str4;
        this.aiRoleEnterMethod = str5;
    }
}
