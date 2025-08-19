package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.filterparam.VEExposureFilterParam;

/* loaded from: classes19.dex */
public class VEExposureFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEExposureFilterParam> CREATOR = new Parcelable.Creator<VEExposureFilterParam>() { // from class: X.0eWw
        @Override // android.os.Parcelable.Creator
        public final VEExposureFilterParam[] newArray(int i) {
            return new VEExposureFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEExposureFilterParam createFromParcel(Parcel parcel) {
            return new VEExposureFilterParam(parcel);
        }
    };
    public float a;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    public VEExposureFilterParam() {
        this.filterName = "exposure filter";
        this.filterType = 39;
        this.filterDurationType = 1;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setFloat("exposure", this.a);
        return bundle;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEExposureFilterParam{exposure=");
        sb.append(this.a);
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

    public VEExposureFilterParam(Parcel parcel) {
        super(parcel);
        this.a = parcel.readFloat();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }
}
