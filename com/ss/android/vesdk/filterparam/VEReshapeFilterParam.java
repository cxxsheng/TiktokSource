package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEReshapeFilterParam;

/* loaded from: classes19.dex */
public class VEReshapeFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEReshapeFilterParam> CREATOR = new Parcelable.Creator<VEReshapeFilterParam>() { // from class: X.0eWz
        @Override // android.os.Parcelable.Creator
        public final VEReshapeFilterParam[] newArray(int i) {
            return new VEReshapeFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEReshapeFilterParam createFromParcel(Parcel parcel) {
            return new VEReshapeFilterParam(parcel);
        }
    };
    public float cheekIntensity;
    public float eyeIntensity;
    public String resPath;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEReshapeFilterParam() {
        this.filterName = "reshape filter";
        this.filterType = 13;
        this.filterDurationType = 1;
        this.resPath = "";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEReshapeFilterParam{resPath='");
        sb.append(this.resPath);
        sb.append('\'');
        sb.append(", eyeIntensity=");
        sb.append(this.eyeIntensity);
        sb.append(", cheekIntensity=");
        sb.append(this.cheekIntensity);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEReshapeFilterParam(Parcel parcel) {
        super(parcel);
        this.resPath = parcel.readString();
        this.eyeIntensity = parcel.readFloat();
        this.cheekIntensity = parcel.readFloat();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.resPath);
        parcel.writeFloat(this.eyeIntensity);
        parcel.writeFloat(this.cheekIntensity);
    }
}
