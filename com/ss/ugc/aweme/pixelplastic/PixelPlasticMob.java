package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticMob;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PixelPlasticMob implements Parcelable, Serializable {
    public static final Parcelable.Creator<PixelPlasticMob> CREATOR = new Parcelable.Creator<PixelPlasticMob>() { // from class: X.0QWm
        @Override // android.os.Parcelable.Creator
        public final PixelPlasticMob[] newArray(int i) {
            return new PixelPlasticMob[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PixelPlasticMob createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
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
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            return new PixelPlasticMob(z, z2, z3, z4, z5);
        }
    };

    @SerializedName("if_material_noface")
    public boolean ifMaterialNoface;

    @SerializedName("is_high_light")
    public boolean isHighLight;

    @SerializedName("is_high_light_oot")
    public boolean isHighLightoot;

    @SerializedName("is_image")
    public boolean isImage;

    @SerializedName("is_slot_edit")
    public boolean isSlotEdit;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isHighLight), Boolean.valueOf(this.isImage), Boolean.valueOf(this.isHighLightoot), Boolean.valueOf(this.isSlotEdit), Boolean.valueOf(this.ifMaterialNoface)};
    }

    public final PixelPlasticMob copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new PixelPlasticMob(z, z2, z3, z4, z5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PixelPlasticMob) {
            return CheckNpe.checkEqual(((PixelPlasticMob) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PixelPlasticMob:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isHighLight ? 1 : 0);
        dest.writeInt(this.isImage ? 1 : 0);
        dest.writeInt(this.isHighLightoot ? 1 : 0);
        dest.writeInt(this.isSlotEdit ? 1 : 0);
        dest.writeInt(this.ifMaterialNoface ? 1 : 0);
    }

    public final boolean getIfMaterialNoface() {
        return this.ifMaterialNoface;
    }

    public final boolean isHighLight() {
        return this.isHighLight;
    }

    public final boolean isHighLightoot() {
        return this.isHighLightoot;
    }

    public final boolean isImage() {
        return this.isImage;
    }

    public final boolean isSlotEdit() {
        return this.isSlotEdit;
    }

    public PixelPlasticMob() {
        this(false, false, false, false, false);
    }

    public final void setHighLight(boolean z) {
        this.isHighLight = z;
    }

    public final void setHighLightoot(boolean z) {
        this.isHighLightoot = z;
    }

    public final void setIfMaterialNoface(boolean z) {
        this.ifMaterialNoface = z;
    }

    public final void setImage(boolean z) {
        this.isImage = z;
    }

    public final void setSlotEdit(boolean z) {
        this.isSlotEdit = z;
    }

    public PixelPlasticMob(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.isHighLight = z;
        this.isImage = z2;
        this.isHighLightoot = z3;
        this.isSlotEdit = z4;
        this.ifMaterialNoface = z5;
    }
}
