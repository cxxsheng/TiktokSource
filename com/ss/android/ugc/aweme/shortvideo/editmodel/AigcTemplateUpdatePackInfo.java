package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateUpdatePackInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcTemplateUpdatePackInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcTemplateUpdatePackInfo> CREATOR = new Parcelable.Creator<AigcTemplateUpdatePackInfo>() { // from class: X.0GkM
        @Override // android.os.Parcelable.Creator
        public final AigcTemplateUpdatePackInfo[] newArray(int i) {
            return new AigcTemplateUpdatePackInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcTemplateUpdatePackInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcTemplateUpdatePackInfo(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("aigc_resource_file")
    public final String aigcResourceFile;

    @SerializedName("material_id")
    public final String materialId;

    @SerializedName("template_id")
    public final String templateId;

    public final AigcTemplateUpdatePackInfo copy(String str, String str2, String str3) {
        return new AigcTemplateUpdatePackInfo(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcTemplateUpdatePackInfo)) {
            return false;
        }
        AigcTemplateUpdatePackInfo aigcTemplateUpdatePackInfo = (AigcTemplateUpdatePackInfo) obj;
        return Intrinsics.areEqual(this.templateId, aigcTemplateUpdatePackInfo.templateId) && Intrinsics.areEqual(this.materialId, aigcTemplateUpdatePackInfo.materialId) && Intrinsics.areEqual(this.aigcResourceFile, aigcTemplateUpdatePackInfo.aigcResourceFile);
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.materialId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.aigcResourceFile;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcTemplateUpdatePackInfo(templateId=");
        sb.append(this.templateId);
        sb.append(", materialId=");
        sb.append(this.materialId);
        sb.append(", aigcResourceFile=");
        sb.append(this.aigcResourceFile);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        dest.writeString(this.materialId);
        dest.writeString(this.aigcResourceFile);
    }

    public final String getAigcResourceFile() {
        return this.aigcResourceFile;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public AigcTemplateUpdatePackInfo() {
        this(null, null, null);
    }

    public AigcTemplateUpdatePackInfo(String str, String str2, String str3) {
        this.templateId = str;
        this.materialId = str2;
        this.aigcResourceFile = str3;
    }
}
