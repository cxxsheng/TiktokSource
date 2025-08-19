package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VELensHdrFilterParam;

/* loaded from: classes19.dex */
public class VELensHdrFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VELensHdrFilterParam> CREATOR = new Parcelable.Creator<VELensHdrFilterParam>() { // from class: X.0eWP
        @Override // android.os.Parcelable.Creator
        public final VELensHdrFilterParam[] newArray(int i) {
            return new VELensHdrFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VELensHdrFilterParam createFromParcel(Parcel parcel) {
            return new VELensHdrFilterParam(parcel);
        }
    };
    public String filterPath;
    public float intensity;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VELensHdrFilterParam() {
        this.filterName = "lens hdr filter";
        this.filterType = 33;
        this.filterPath = "";
        this.intensity = 1.0f;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VELensHdrFilterParam{filterPath='");
        sb.append(this.filterPath);
        sb.append('\'');
        sb.append(", intensity=");
        sb.append(this.intensity);
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VELensHdrFilterParam(Parcel parcel) {
        super(parcel);
        this.filterPath = parcel.readString();
        this.intensity = parcel.readFloat();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.filterPath);
        parcel.writeFloat(this.intensity);
    }
}
