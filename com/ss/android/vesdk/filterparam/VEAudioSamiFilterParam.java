package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEAudioSamiFilterParam;

/* loaded from: classes19.dex */
public class VEAudioSamiFilterParam extends VEBaseAudioFilterParam {
    public static final Parcelable.Creator<VEAudioSamiFilterParam> CREATOR = new Parcelable.Creator<VEAudioSamiFilterParam>() { // from class: X.0eWY
        @Override // android.os.Parcelable.Creator
        public final VEAudioSamiFilterParam[] newArray(int i) {
            return new VEAudioSamiFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEAudioSamiFilterParam createFromParcel(Parcel parcel) {
            return new VEAudioSamiFilterParam(parcel);
        }
    };
    public boolean enable;
    public String samiModelPath;
    public String samiParam;
    public int samiType;

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEAudioSamiFilterParam() {
        this.enable = true;
        this.filterName = "audio sami filter";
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
        sb.append(", samiType=");
        sb.append(this.samiType);
        sb.append(", samiParam=");
        sb.append(this.samiParam);
        sb.append(", enable=");
        sb.append(this.enable);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEAudioSamiFilterParam(Parcel parcel) {
        super(parcel);
        this.enable = true;
        this.samiModelPath = parcel.readString();
        this.samiType = parcel.readInt();
        this.samiParam = parcel.readString();
        this.enable = parcel.readByte() != 0;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.samiModelPath);
        parcel.writeInt(this.samiType);
        parcel.writeString(this.samiParam);
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
    }
}
