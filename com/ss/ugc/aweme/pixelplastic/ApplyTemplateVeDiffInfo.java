package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.pixelplastic.ApplyTemplateVeDiffInfo;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ApplyTemplateVeDiffInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<ApplyTemplateVeDiffInfo> CREATOR = new Parcelable.Creator<ApplyTemplateVeDiffInfo>() { // from class: X.0Sgp
        @Override // android.os.Parcelable.Creator
        public final ApplyTemplateVeDiffInfo[] newArray(int i) {
            return new ApplyTemplateVeDiffInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ApplyTemplateVeDiffInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ApplyTemplateVeDiffInfo(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("binding_biz_type")
    public final String bindingBizType;

    @SerializedName("slot_id")
    public final String slotId;

    public final Object[] LIZ() {
        return new Object[]{this.slotId, this.bindingBizType};
    }

    public final ApplyTemplateVeDiffInfo copy(String slotId, String bindingBizType) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(bindingBizType, "bindingBizType");
        return new ApplyTemplateVeDiffInfo(slotId, bindingBizType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ApplyTemplateVeDiffInfo) {
            return CheckNpe.checkEqual(((ApplyTemplateVeDiffInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ApplyTemplateVeDiffInfo:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.slotId);
        dest.writeString(this.bindingBizType);
    }

    public final String getBindingBizType() {
        return this.bindingBizType;
    }

    public final String getSlotId() {
        return this.slotId;
    }

    public ApplyTemplateVeDiffInfo(String slotId, String bindingBizType) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(bindingBizType, "bindingBizType");
        this.slotId = slotId;
        this.bindingBizType = bindingBizType;
    }
}
