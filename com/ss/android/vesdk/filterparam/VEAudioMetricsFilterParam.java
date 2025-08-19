package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEAudioMetricsFilterParam;

/* loaded from: classes19.dex */
public class VEAudioMetricsFilterParam extends VEBaseAudioFilterParam {
    public static final Parcelable.Creator<VEAudioMetricsFilterParam> CREATOR = new Parcelable.Creator<VEAudioMetricsFilterParam>() { // from class: X.0eWX
        @Override // android.os.Parcelable.Creator
        public final VEAudioMetricsFilterParam[] newArray(int i) {
            return new VEAudioMetricsFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEAudioMetricsFilterParam createFromParcel(Parcel parcel) {
            return new VEAudioMetricsFilterParam(parcel);
        }
    };
    public String samiModelPath;
    public String samiParam;

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEAudioMetricsFilterParam() {
        this.filterName = "audio metrics filter";
        this.samiModelPath = "";
        this.samiParam = "";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioSamiFilterParam{filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append(", samiModelPath=");
        sb.append(this.samiModelPath);
        sb.append(", samiParam=");
        sb.append(this.samiParam);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEAudioMetricsFilterParam(Parcel parcel) {
        super(parcel);
        this.samiModelPath = parcel.readString();
        this.samiParam = parcel.readString();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.samiModelPath);
        parcel.writeString(this.samiParam);
    }
}
