package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.filterparam.VEColorFilterParam;

/* loaded from: classes30.dex */
public class VEColorFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEColorFilterParam> CREATOR = new Parcelable.Creator<VEColorFilterParam>() { // from class: X.0vh3
        @Override // android.os.Parcelable.Creator
        public final VEColorFilterParam[] newArray(int i) {
            return new VEColorFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEColorFilterParam createFromParcel(Parcel parcel) {
            return new VEColorFilterParam(parcel);
        }
    };
    public float intensity;
    public String leftFilterPath;
    public float position;
    public String rightFilterPath;
    public float rightIntensity;
    public boolean useFilterResIntensity;
    public boolean useFilterV3;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEColorFilterParam() {
        this.filterName = "color filter";
        this.filterType = 7;
        this.filterDurationType = 1;
        this.leftFilterPath = "";
        this.rightFilterPath = "";
        this.position = 1.0f;
        this.intensity = 1.0f;
        this.rightIntensity = 1.0f;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setString("left filter", this.leftFilterPath);
        bundle.setString("right filter", this.rightFilterPath);
        bundle.setFloat("left filter intensity", this.intensity);
        bundle.setFloat("right filter intensity", this.rightIntensity);
        bundle.setBool("use filter res intensity", this.useFilterResIntensity);
        bundle.setBool("filter use v3", this.useFilterV3);
        bundle.setFloat("filter position", this.position);
        return bundle;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEColorFilterParam{leftFilterPath='");
        sb.append(this.leftFilterPath);
        sb.append('\'');
        sb.append(", rightFilterPath='");
        sb.append(this.rightFilterPath);
        sb.append('\'');
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", intensity=");
        sb.append(this.intensity);
        sb.append(", rightIntensity=");
        sb.append(this.rightIntensity);
        sb.append(", useFilterResIntensity=");
        sb.append(this.useFilterResIntensity);
        sb.append(", useFilterV3=");
        sb.append(this.useFilterV3);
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

    public VEColorFilterParam(Parcel parcel) {
        boolean z;
        super(parcel);
        this.leftFilterPath = parcel.readString();
        this.rightFilterPath = parcel.readString();
        this.position = parcel.readFloat();
        this.intensity = parcel.readFloat();
        this.rightIntensity = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.useFilterResIntensity = z;
        this.useFilterV3 = parcel.readByte() != 0;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.leftFilterPath);
        parcel.writeString(this.rightFilterPath);
        parcel.writeFloat(this.position);
        parcel.writeFloat(this.intensity);
        parcel.writeFloat(this.rightIntensity);
        parcel.writeByte(this.useFilterResIntensity ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.useFilterV3 ? (byte) 1 : (byte) 0);
    }
}
