package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEAudioSpeedFilterParam;

/* loaded from: classes19.dex */
public class VEAudioSpeedFilterParam extends VEBaseAudioFilterParam {
    public static final Parcelable.Creator<VEAudioSpeedFilterParam> CREATOR = new Parcelable.Creator<VEAudioSpeedFilterParam>() { // from class: X.0eWb
        @Override // android.os.Parcelable.Creator
        public final VEAudioSpeedFilterParam[] newArray(int i) {
            return new VEAudioSpeedFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEAudioSpeedFilterParam createFromParcel(Parcel parcel) {
            return new VEAudioSpeedFilterParam(parcel);
        }
    };
    public float a;

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VEAudioSpeedFilterParam() {
        this.filterName = "audio speed filter";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioSpeedFilterParam {speed=");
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

    public VEAudioSpeedFilterParam(Parcel parcel) {
        super(parcel);
        this.a = parcel.readFloat();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.a);
    }
}
