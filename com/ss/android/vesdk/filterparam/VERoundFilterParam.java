package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VERoundFilterParam;

/* loaded from: classes19.dex */
public class VERoundFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VERoundFilterParam> CREATOR = new Parcelable.Creator<VERoundFilterParam>() { // from class: X.0eWv
        @Override // android.os.Parcelable.Creator
        public final VERoundFilterParam[] newArray(int i) {
            return new VERoundFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VERoundFilterParam createFromParcel(Parcel parcel) {
            return new VERoundFilterParam(parcel);
        }
    };
    public float a;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    public VERoundFilterParam() {
        this.a = 0.5f;
        this.filterName = "round filter";
        this.filterType = 38;
        this.filterDurationType = 1;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBlurFilterParam{radius=");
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

    public VERoundFilterParam(Parcel parcel) {
        super(parcel);
        this.a = 0.5f;
        this.a = parcel.readFloat();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }
}
