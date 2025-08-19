package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.MaterialConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MaterialConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<MaterialConfig> CREATOR = new Parcelable.Creator<MaterialConfig>() { // from class: X.0QQ3
        @Override // android.os.Parcelable.Creator
        public final MaterialConfig[] newArray(int i) {
            return new MaterialConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MaterialConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new MaterialConfig(numValueOf, numValueOf2);
        }
    };

    @SerializedName("slot_hint")
    public final Integer slotHint;

    @SerializedName("slot_type")
    public final Integer slotType;

    public final MaterialConfig copy(Integer num, Integer num2) {
        return new MaterialConfig(num, num2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialConfig)) {
            return false;
        }
        MaterialConfig materialConfig = (MaterialConfig) obj;
        return Intrinsics.areEqual(this.slotType, materialConfig.slotType) && Intrinsics.areEqual(this.slotHint, materialConfig.slotHint);
    }

    public int hashCode() {
        Integer num = this.slotType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.slotHint;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialConfig(slotType=");
        sb.append(this.slotType);
        sb.append(", slotHint=");
        sb.append(this.slotHint);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.slotType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.slotHint;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final Integer getSlotHint() {
        return this.slotHint;
    }

    public final Integer getSlotType() {
        return this.slotType;
    }

    public MaterialConfig() {
        this(null, null);
    }

    public MaterialConfig(Integer num, Integer num2) {
        this.slotType = num;
        this.slotHint = num2;
    }
}
