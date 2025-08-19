package com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr;

import X.C720760S8x;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAutoEnhanceInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniHDRLensNightInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniAutoEnhanceInfo implements Parcelable, Serializable {

    @SerializedName("hdr_lens_night_info")
    public InfiniHDRLensNightInfo hdrLensNightInfo;

    @SerializedName("is_on")
    public boolean isOn;

    @SerializedName("is_preview")
    public boolean isPreview;

    @SerializedName("lens_model_path")
    public String lensModelPath;

    @SerializedName("type")
    public int type;
    public static final C720760S8x Companion = new Object() { // from class: X.0S8x
    };
    public static final Parcelable.Creator<InfiniAutoEnhanceInfo> CREATOR = new Parcelable.Creator<InfiniAutoEnhanceInfo>() { // from class: X.0S8s
        @Override // android.os.Parcelable.Creator
        public final InfiniAutoEnhanceInfo[] newArray(int i) {
            return new InfiniAutoEnhanceInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniAutoEnhanceInfo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            InfiniHDRLensNightInfo infiniHDRLensNightInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                infiniHDRLensNightInfoCreateFromParcel = null;
            } else {
                infiniHDRLensNightInfoCreateFromParcel = InfiniHDRLensNightInfo.CREATOR.createFromParcel(parcel);
            }
            return new InfiniAutoEnhanceInfo(z, i, z2, string, infiniHDRLensNightInfoCreateFromParcel);
        }
    };

    public final InfiniAutoEnhanceInfo copy(boolean z, int i, boolean z2, String str, InfiniHDRLensNightInfo infiniHDRLensNightInfo) {
        return new InfiniAutoEnhanceInfo(z, i, z2, str, infiniHDRLensNightInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniAutoEnhanceInfo)) {
            return false;
        }
        InfiniAutoEnhanceInfo infiniAutoEnhanceInfo = (InfiniAutoEnhanceInfo) obj;
        return this.isOn == infiniAutoEnhanceInfo.isOn && this.type == infiniAutoEnhanceInfo.type && this.isPreview == infiniAutoEnhanceInfo.isPreview && Intrinsics.areEqual(this.lensModelPath, infiniAutoEnhanceInfo.lensModelPath) && Intrinsics.areEqual(this.hdrLensNightInfo, infiniAutoEnhanceInfo.hdrLensNightInfo);
    }

    public int hashCode() {
        int i = (((((this.isOn ? 1231 : 1237) * 31) + this.type) * 31) + (this.isPreview ? 1231 : 1237)) * 31;
        String str = this.lensModelPath;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        InfiniHDRLensNightInfo infiniHDRLensNightInfo = this.hdrLensNightInfo;
        return iHashCode + (infiniHDRLensNightInfo != null ? infiniHDRLensNightInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAutoEnhanceInfo(isOn=");
        sb.append(this.isOn);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", isPreview=");
        sb.append(this.isPreview);
        sb.append(", lensModelPath=");
        sb.append(this.lensModelPath);
        sb.append(", hdrLensNightInfo=");
        sb.append(this.hdrLensNightInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isOn ? 1 : 0);
        dest.writeInt(this.type);
        dest.writeInt(this.isPreview ? 1 : 0);
        dest.writeString(this.lensModelPath);
        InfiniHDRLensNightInfo infiniHDRLensNightInfo = this.hdrLensNightInfo;
        if (infiniHDRLensNightInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infiniHDRLensNightInfo.writeToParcel(dest, i);
        }
    }

    public final InfiniHDRLensNightInfo getHdrLensNightInfo() {
        return this.hdrLensNightInfo;
    }

    public final String getLensModelPath() {
        return this.lensModelPath;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isOn() {
        return this.isOn;
    }

    public final boolean isPreview() {
        return this.isPreview;
    }

    public InfiniAutoEnhanceInfo() {
        this(false, 0, true, "", new InfiniHDRLensNightInfo("", false, "", false, false, 0, 0));
    }

    public final void setHdrLensNightInfo(InfiniHDRLensNightInfo infiniHDRLensNightInfo) {
        this.hdrLensNightInfo = infiniHDRLensNightInfo;
    }

    public final void setLensModelPath(String str) {
        this.lensModelPath = str;
    }

    public final void setOn(boolean z) {
        this.isOn = z;
    }

    public final void setPreview(boolean z) {
        this.isPreview = z;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void update(InfiniAutoEnhanceInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.isOn = info.isOn;
        this.type = info.type;
        this.isPreview = info.isPreview;
        this.lensModelPath = info.lensModelPath;
        this.hdrLensNightInfo = info.hdrLensNightInfo;
    }

    public InfiniAutoEnhanceInfo(boolean z, int i, boolean z2, String str, InfiniHDRLensNightInfo infiniHDRLensNightInfo) {
        this.isOn = z;
        this.type = i;
        this.isPreview = z2;
        this.lensModelPath = str;
        this.hdrLensNightInfo = infiniHDRLensNightInfo;
    }
}
