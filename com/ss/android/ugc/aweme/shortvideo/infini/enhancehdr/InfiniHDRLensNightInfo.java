package com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniHDRLensNightInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniHDRLensNightInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniHDRLensNightInfo> CREATOR = new Parcelable.Creator<InfiniHDRLensNightInfo>() { // from class: X.0S8t
        @Override // android.os.Parcelable.Creator
        public final InfiniHDRLensNightInfo[] newArray(int i) {
            return new InfiniHDRLensNightInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniHDRLensNightInfo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string2 = parcel.readString();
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
            return new InfiniHDRLensNightInfo(string, z, string2, z2, z3, parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("asf_mode")
    public final int asfMode;

    @SerializedName("hdr_mode")
    public final int hdrMode;

    @SerializedName("kernel_path")
    public final String kernelPath;

    @SerializedName("model_path")
    public final String modelPath;

    @SerializedName("use_denoise")
    public final boolean useDenoise;

    @SerializedName("use_HDR_lens_night")
    public final boolean useHDRLensNight;

    @SerializedName("use_HDRV2_detect_opti")
    public final boolean useHDRV2DetectOpti;

    public final InfiniHDRLensNightInfo copy(String str, boolean z, String str2, boolean z2, boolean z3, int i, int i2) {
        return new InfiniHDRLensNightInfo(str, z, str2, z2, z3, i, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniHDRLensNightInfo)) {
            return false;
        }
        InfiniHDRLensNightInfo infiniHDRLensNightInfo = (InfiniHDRLensNightInfo) obj;
        return Intrinsics.areEqual(this.modelPath, infiniHDRLensNightInfo.modelPath) && this.useHDRLensNight == infiniHDRLensNightInfo.useHDRLensNight && Intrinsics.areEqual(this.kernelPath, infiniHDRLensNightInfo.kernelPath) && this.useDenoise == infiniHDRLensNightInfo.useDenoise && this.useHDRV2DetectOpti == infiniHDRLensNightInfo.useHDRV2DetectOpti && this.asfMode == infiniHDRLensNightInfo.asfMode && this.hdrMode == infiniHDRLensNightInfo.hdrMode;
    }

    public int hashCode() {
        String str = this.modelPath;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.useHDRLensNight ? 1231 : 1237)) * 31;
        String str2 = this.kernelPath;
        return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.useDenoise ? 1231 : 1237)) * 31) + (this.useHDRV2DetectOpti ? 1231 : 1237)) * 31) + this.asfMode) * 31) + this.hdrMode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniHDRLensNightInfo(modelPath=");
        sb.append(this.modelPath);
        sb.append(", useHDRLensNight=");
        sb.append(this.useHDRLensNight);
        sb.append(", kernelPath=");
        sb.append(this.kernelPath);
        sb.append(", useDenoise=");
        sb.append(this.useDenoise);
        sb.append(", useHDRV2DetectOpti=");
        sb.append(this.useHDRV2DetectOpti);
        sb.append(", asfMode=");
        sb.append(this.asfMode);
        sb.append(", hdrMode=");
        sb.append(this.hdrMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.modelPath);
        dest.writeInt(this.useHDRLensNight ? 1 : 0);
        dest.writeString(this.kernelPath);
        dest.writeInt(this.useDenoise ? 1 : 0);
        dest.writeInt(this.useHDRV2DetectOpti ? 1 : 0);
        dest.writeInt(this.asfMode);
        dest.writeInt(this.hdrMode);
    }

    public final int getAsfMode() {
        return this.asfMode;
    }

    public final int getHdrMode() {
        return this.hdrMode;
    }

    public final String getKernelPath() {
        return this.kernelPath;
    }

    public final String getModelPath() {
        return this.modelPath;
    }

    public final boolean getUseDenoise() {
        return this.useDenoise;
    }

    public final boolean getUseHDRLensNight() {
        return this.useHDRLensNight;
    }

    public final boolean getUseHDRV2DetectOpti() {
        return this.useHDRV2DetectOpti;
    }

    public InfiniHDRLensNightInfo() {
        this("", false, "", false, false, 0, 0);
    }

    public InfiniHDRLensNightInfo(String str, boolean z, String str2, boolean z2, boolean z3, int i, int i2) {
        this.modelPath = str;
        this.useHDRLensNight = z;
        this.kernelPath = str2;
        this.useDenoise = z2;
        this.useHDRV2DetectOpti = z3;
        this.asfMode = i;
        this.hdrMode = i2;
    }
}
