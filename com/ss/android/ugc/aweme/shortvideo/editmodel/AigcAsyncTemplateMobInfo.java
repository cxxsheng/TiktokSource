package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateMobInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcAsyncTemplateMobInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcAsyncTemplateMobInfo> CREATOR = new Parcelable.Creator<AigcAsyncTemplateMobInfo>() { // from class: X.0GYG
        @Override // android.os.Parcelable.Creator
        public final AigcAsyncTemplateMobInfo[] newArray(int i) {
            return new AigcAsyncTemplateMobInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcAsyncTemplateMobInfo createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new AigcAsyncTemplateMobInfo(string, string2, boolValueOf);
        }
    };

    @SerializedName("ai_entrance")
    public String aiEntrance;

    @SerializedName("aigc_generated_mode")
    public String aigcGeneratedMode;

    @SerializedName("async")
    public Boolean asyncInCloudEdit;

    public final AigcAsyncTemplateMobInfo copy(String str, String str2, Boolean bool) {
        return new AigcAsyncTemplateMobInfo(str, str2, bool);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcAsyncTemplateMobInfo)) {
            return false;
        }
        AigcAsyncTemplateMobInfo aigcAsyncTemplateMobInfo = (AigcAsyncTemplateMobInfo) obj;
        return Intrinsics.areEqual(this.aigcGeneratedMode, aigcAsyncTemplateMobInfo.aigcGeneratedMode) && Intrinsics.areEqual(this.aiEntrance, aigcAsyncTemplateMobInfo.aiEntrance) && Intrinsics.areEqual(this.asyncInCloudEdit, aigcAsyncTemplateMobInfo.asyncInCloudEdit);
    }

    public int hashCode() {
        String str = this.aigcGeneratedMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aiEntrance;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.asyncInCloudEdit;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcAsyncTemplateMobInfo(aigcGeneratedMode=");
        sb.append(this.aigcGeneratedMode);
        sb.append(", aiEntrance=");
        sb.append(this.aiEntrance);
        sb.append(", asyncInCloudEdit=");
        sb.append(this.asyncInCloudEdit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.aigcGeneratedMode);
        dest.writeString(this.aiEntrance);
        Boolean bool = this.asyncInCloudEdit;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final String getAiEntrance() {
        return this.aiEntrance;
    }

    public final String getAigcGeneratedMode() {
        return this.aigcGeneratedMode;
    }

    public final Boolean getAsyncInCloudEdit() {
        return this.asyncInCloudEdit;
    }

    public AigcAsyncTemplateMobInfo() {
        this(null, null, Boolean.FALSE);
    }

    public final void setAiEntrance(String str) {
        this.aiEntrance = str;
    }

    public final void setAigcGeneratedMode(String str) {
        this.aigcGeneratedMode = str;
    }

    public final void setAsyncInCloudEdit(Boolean bool) {
        this.asyncInCloudEdit = bool;
    }

    public AigcAsyncTemplateMobInfo(String str, String str2, Boolean bool) {
        this.aigcGeneratedMode = str;
        this.aiEntrance = str2;
        this.asyncInCloudEdit = bool;
    }
}
