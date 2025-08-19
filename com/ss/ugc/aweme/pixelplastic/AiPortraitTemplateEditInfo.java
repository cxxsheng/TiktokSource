package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.AiPortraitTemplateEditInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiPortraitTemplateEditInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiPortraitTemplateEditInfo> CREATOR = new Parcelable.Creator<AiPortraitTemplateEditInfo>() { // from class: X.0GbQ
        @Override // android.os.Parcelable.Creator
        public final AiPortraitTemplateEditInfo[] newArray(int i) {
            return new AiPortraitTemplateEditInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiPortraitTemplateEditInfo createFromParcel(Parcel parcel) {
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
            return new AiPortraitTemplateEditInfo(string, string2, boolValueOf);
        }
    };

    @SerializedName("finished_model")
    public Boolean isFinishedModel;

    @SerializedName("model_id")
    public String modelId;

    @SerializedName("local_cover")
    public String modelLocalCover;

    public final AiPortraitTemplateEditInfo copy(String str, String str2, Boolean bool) {
        return new AiPortraitTemplateEditInfo(str, str2, bool);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiPortraitTemplateEditInfo)) {
            return false;
        }
        AiPortraitTemplateEditInfo aiPortraitTemplateEditInfo = (AiPortraitTemplateEditInfo) obj;
        return Intrinsics.areEqual(this.modelId, aiPortraitTemplateEditInfo.modelId) && Intrinsics.areEqual(this.modelLocalCover, aiPortraitTemplateEditInfo.modelLocalCover) && Intrinsics.areEqual(this.isFinishedModel, aiPortraitTemplateEditInfo.isFinishedModel);
    }

    public int hashCode() {
        String str = this.modelId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.modelLocalCover;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isFinishedModel;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiPortraitTemplateEditInfo(modelId=");
        sb.append(this.modelId);
        sb.append(", modelLocalCover=");
        sb.append(this.modelLocalCover);
        sb.append(", isFinishedModel=");
        sb.append(this.isFinishedModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.modelId);
        dest.writeString(this.modelLocalCover);
        Boolean bool = this.isFinishedModel;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getModelLocalCover() {
        return this.modelLocalCover;
    }

    public final Boolean isFinishedModel() {
        return this.isFinishedModel;
    }

    public AiPortraitTemplateEditInfo() {
        this(null, null, null);
    }

    public final void setFinishedModel(Boolean bool) {
        this.isFinishedModel = bool;
    }

    public final void setModelId(String str) {
        this.modelId = str;
    }

    public final void setModelLocalCover(String str) {
        this.modelLocalCover = str;
    }

    public AiPortraitTemplateEditInfo(String str, String str2, Boolean bool) {
        this.modelId = str;
        this.modelLocalCover = str2;
        this.isFinishedModel = bool;
    }
}
