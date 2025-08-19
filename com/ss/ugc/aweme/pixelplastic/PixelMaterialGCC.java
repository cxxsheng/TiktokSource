package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.pixelplastic.PixelMaterialGCC;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PixelMaterialGCC implements Parcelable, Serializable {
    public static final Parcelable.Creator<PixelMaterialGCC> CREATOR = new Parcelable.Creator<PixelMaterialGCC>() { // from class: X.0GpE
        @Override // android.os.Parcelable.Creator
        public final PixelMaterialGCC[] newArray(int i) {
            return new PixelMaterialGCC[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PixelMaterialGCC createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new PixelMaterialGCC(string, string2, z);
        }
    };

    @SerializedName("need_prepare")
    public final boolean needPrepare;

    @SerializedName("origin_path")
    public final String originPath;

    @SerializedName("prepare_path")
    public final String preparePath;

    public final Object[] LIZ() {
        return new Object[]{this.originPath, this.preparePath, Boolean.valueOf(this.needPrepare)};
    }

    public final PixelMaterialGCC copy(String originPath, String preparePath, boolean z) {
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(preparePath, "preparePath");
        return new PixelMaterialGCC(originPath, preparePath, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PixelMaterialGCC) {
            return CheckNpe.checkEqual(((PixelMaterialGCC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PixelMaterialGCC:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.originPath);
        dest.writeString(this.preparePath);
        dest.writeInt(this.needPrepare ? 1 : 0);
    }

    public final boolean getNeedPrepare() {
        return this.needPrepare;
    }

    public final String getOriginPath() {
        return this.originPath;
    }

    public final String getPreparePath() {
        return this.preparePath;
    }

    public PixelMaterialGCC(String originPath, String preparePath, boolean z) {
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(preparePath, "preparePath");
        this.originPath = originPath;
        this.preparePath = preparePath;
        this.needPrepare = z;
    }
}
