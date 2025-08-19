package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEAudioDspFilterParam;

/* loaded from: classes19.dex */
public class VEAudioDspFilterParam extends VEBaseAudioFilterParam {
    public static final Parcelable.Creator<VEAudioDspFilterParam> CREATOR = new Parcelable.Creator<VEAudioDspFilterParam>() { // from class: X.0eWV
        @Override // android.os.Parcelable.Creator
        public final VEAudioDspFilterParam[] newArray(int i) {
            return new VEAudioDspFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEAudioDspFilterParam createFromParcel(Parcel parcel) {
            return new VEAudioDspFilterParam(parcel);
        }
    };
    public String jsonDir;

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    public VEAudioDspFilterParam() {
        this.filterName = "audio dsp filter";
        this.jsonDir = "audio dsp use inbuilt json";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioDspFilterParam{jsonPath='");
        sb.append(this.jsonDir);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEAudioDspFilterParam(Parcel parcel) {
        super(parcel);
        this.jsonDir = parcel.readString();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.jsonDir);
    }
}
