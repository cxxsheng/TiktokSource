package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEAudioNoiseFilterParam;

/* loaded from: classes19.dex */
public class VEAudioNoiseFilterParam extends VEBaseAudioFilterParam {
    public static final Parcelable.Creator<VEAudioNoiseFilterParam> CREATOR = new Parcelable.Creator<VEAudioNoiseFilterParam>() { // from class: X.0eWW
        @Override // android.os.Parcelable.Creator
        public final VEAudioNoiseFilterParam[] newArray(int i) {
            return new VEAudioNoiseFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEAudioNoiseFilterParam createFromParcel(Parcel parcel) {
            return new VEAudioNoiseFilterParam(parcel);
        }
    };
    public boolean enable;
    public String modelPath;
    public float noiseMode;

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEAudioNoiseFilterParam() {
        this.filterName = "audio noise";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioNoiseFilterParam{filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append(", noiseMode=");
        sb.append(this.noiseMode);
        sb.append(", modelPath=");
        sb.append(this.modelPath);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEAudioNoiseFilterParam(Parcel parcel) {
        super(parcel);
        this.noiseMode = parcel.readFloat();
        this.modelPath = parcel.readString();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.noiseMode);
        parcel.writeString(this.modelPath);
    }
}
