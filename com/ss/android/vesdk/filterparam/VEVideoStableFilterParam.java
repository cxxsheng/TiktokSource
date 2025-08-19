package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEVideoStableFilterParam;

/* loaded from: classes19.dex */
public class VEVideoStableFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEVideoStableFilterParam> CREATOR = new Parcelable.Creator<VEVideoStableFilterParam>() { // from class: X.0eWS
        @Override // android.os.Parcelable.Creator
        public final VEVideoStableFilterParam[] newArray(int i) {
            return new VEVideoStableFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEVideoStableFilterParam createFromParcel(Parcel parcel) {
            return new VEVideoStableFilterParam(parcel);
        }
    };
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VEVideoStableFilterParam() {
        this.filterName = "video stable filter";
        this.filterType = 27;
        this.filterDurationType = 1;
        this.a = "";
        this.b = "";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEVideoStableFilterParam{ptsMatrix=");
        sb.append(this.a);
        sb.append(", videoStabMatrix='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append('\'');
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append('\'');
        sb.append(", width=");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", height=");
        sb.append(this.d);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEVideoStableFilterParam(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }
}
