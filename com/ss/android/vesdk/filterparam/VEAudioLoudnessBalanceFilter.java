package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEAudioLoudnessBalanceFilter;

/* loaded from: classes19.dex */
public class VEAudioLoudnessBalanceFilter extends VEBaseAudioFilterParam {
    public static final Parcelable.Creator<VEAudioLoudnessBalanceFilter> CREATOR = new Parcelable.Creator<VEAudioLoudnessBalanceFilter>() { // from class: X.0eWZ
        @Override // android.os.Parcelable.Creator
        public final VEAudioLoudnessBalanceFilter[] newArray(int i) {
            return new VEAudioLoudnessBalanceFilter[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEAudioLoudnessBalanceFilter createFromParcel(Parcel parcel) {
            return new VEAudioLoudnessBalanceFilter(parcel);
        }
    };
    public double avgLoudness;
    public boolean enable;
    public boolean isBGM;
    public boolean isOnLine;
    public double peakLoudness;
    public double targetLoudness;

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEAudioLoudnessBalanceFilter() {
        this.isOnLine = true;
        this.filterName = "loudness balance";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioLoudnessBalanceFilter{avgLoudness: ");
        sb.append(this.avgLoudness);
        sb.append(", peakLoudness: ");
        sb.append(this.peakLoudness);
        sb.append(", targetLoudness: '");
        sb.append(this.targetLoudness);
        sb.append(", filterName: '");
        sb.append(this.filterName);
        sb.append(", filterType: '");
        sb.append(this.filterType);
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEAudioLoudnessBalanceFilter(Parcel parcel) {
        super(parcel);
        this.isOnLine = true;
        this.avgLoudness = parcel.readDouble();
        this.peakLoudness = parcel.readDouble();
        this.targetLoudness = parcel.readDouble();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeDouble(this.avgLoudness);
        parcel.writeDouble(this.peakLoudness);
        parcel.writeDouble(this.targetLoudness);
    }
}
