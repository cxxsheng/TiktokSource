package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEAudioEffectBean;
import com.ss.android.vesdk.filterparam.VEAudioEffectFilterParam;

/* loaded from: classes19.dex */
public class VEAudioEffectFilterParam extends VEBaseAudioFilterParam {
    public static final Parcelable.Creator<VEAudioEffectFilterParam> CREATOR = new Parcelable.Creator<VEAudioEffectFilterParam>() { // from class: X.0eWc
        @Override // android.os.Parcelable.Creator
        public final VEAudioEffectFilterParam[] newArray(int i) {
            return new VEAudioEffectFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEAudioEffectFilterParam createFromParcel(Parcel parcel) {
            return new VEAudioEffectFilterParam(parcel);
        }
    };
    public VEAudioEffectBean audioEffectBean;

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEAudioEffectFilterParam() {
        this.filterName = "audio effect";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioEffectFilterParam{audioEffectBean=");
        sb.append(this.audioEffectBean);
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

    public VEAudioEffectFilterParam(Parcel parcel) {
        this.audioEffectBean = (VEAudioEffectBean) parcel.readParcelable(VEAudioEffectBean.class.getClassLoader());
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.audioEffectBean, i);
    }
}
