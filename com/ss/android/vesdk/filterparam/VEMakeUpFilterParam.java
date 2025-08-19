package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEMakeUpFilterParam;

/* loaded from: classes19.dex */
public class VEMakeUpFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEMakeUpFilterParam> CREATOR = new Parcelable.Creator<VEMakeUpFilterParam>() { // from class: X.0eWx
        @Override // android.os.Parcelable.Creator
        public final VEMakeUpFilterParam[] newArray(int i) {
            return new VEMakeUpFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEMakeUpFilterParam createFromParcel(Parcel parcel) {
            return new VEMakeUpFilterParam(parcel);
        }
    };
    public String a;
    public float b;
    public float c;
    public boolean d;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VEMakeUpFilterParam() {
        this.filterName = "makeup filter";
        this.filterType = 26;
        this.filterDurationType = 1;
        this.a = "";
        this.b = -1.0f;
        this.c = -1.0f;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEMakeUpFilterParam{resPath='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", lipIntensity=");
        sb.append(this.b);
        sb.append(", blusherIntensity=");
        sb.append(this.c);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append(", maleMakeupState=");
        sb.append(this.d);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEMakeUpFilterParam(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
        this.b = parcel.readFloat();
        this.c = parcel.readFloat();
        this.d = 1 == parcel.readInt();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
        parcel.writeInt(this.d ? 1 : 0);
    }
}
