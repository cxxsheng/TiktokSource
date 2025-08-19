package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEImageTransformFilterParam;

/* loaded from: classes19.dex */
public class VEImageTransformFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEImageTransformFilterParam> CREATOR = new Parcelable.Creator<VEImageTransformFilterParam>() { // from class: X.0eWI
        @Override // android.os.Parcelable.Creator
        public final VEImageTransformFilterParam[] newArray(int i) {
            return new VEImageTransformFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEImageTransformFilterParam createFromParcel(Parcel parcel) {
            return new VEImageTransformFilterParam(parcel);
        }
    };
    public float beginScale;
    public float endScale;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEImageTransformFilterParam() {
        this.filterName = "image transform filter";
        this.filterType = 20;
        this.beginScale = 1.0f;
        this.endScale = 1.0f;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEImageTransformFilterParam{beginScale=");
        sb.append(this.beginScale);
        sb.append(", endScale=");
        sb.append(this.endScale);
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

    public VEImageTransformFilterParam(Parcel parcel) {
        super(parcel);
        this.beginScale = parcel.readFloat();
        this.endScale = parcel.readFloat();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.beginScale);
        parcel.writeFloat(this.endScale);
    }
}
