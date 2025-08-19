package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEVideoEffectOutSizeFilterParam;

/* loaded from: classes19.dex */
public class VEVideoEffectOutSizeFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEVideoEffectOutSizeFilterParam> CREATOR = new Parcelable.Creator<VEVideoEffectOutSizeFilterParam>() { // from class: X.0eWj
        @Override // android.os.Parcelable.Creator
        public final VEVideoEffectOutSizeFilterParam[] newArray(int i) {
            return new VEVideoEffectOutSizeFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEVideoEffectOutSizeFilterParam createFromParcel(Parcel parcel) {
            return new VEVideoEffectOutSizeFilterParam(parcel);
        }
    };
    public final int a;
    public final int b;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VEVideoEffectOutSizeFilterParam() {
        this.filterName = "effect output size";
        this.filterType = 30;
        this.filterDurationType = 1;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEVideoEffectOutSizeFilterParam{width=");
        sb.append(this.a);
        sb.append(", height=");
        sb.append(this.b);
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

    public VEVideoEffectOutSizeFilterParam(Parcel parcel) {
        super(parcel);
        this.a = parcel.readInt();
        this.b = parcel.readInt();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
    }
}
