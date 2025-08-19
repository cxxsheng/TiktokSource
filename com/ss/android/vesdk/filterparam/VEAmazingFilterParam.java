package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEAmazingFilterParam;

/* loaded from: classes19.dex */
public class VEAmazingFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEAmazingFilterParam> CREATOR = new Parcelable.Creator<VEAmazingFilterParam>() { // from class: X.0eWQ
        @Override // android.os.Parcelable.Creator
        public final VEAmazingFilterParam[] newArray(int i) {
            return new VEAmazingFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEAmazingFilterParam createFromParcel(Parcel parcel) {
            return new VEAmazingFilterParam(parcel);
        }
    };
    public String algorithmResultDir;
    public int amazingEngineType;
    public int flag;
    public int order;
    public String param;
    public String path;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEAmazingFilterParam() {
        this.filterName = "amzing filter";
        this.filterType = 22;
        this.path = "";
        this.param = "";
        this.algorithmResultDir = "";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAmazingFilterParam{order=");
        sb.append(this.order);
        sb.append(", path='");
        sb.append(this.path);
        sb.append('\'');
        sb.append(", param='");
        sb.append(this.param);
        sb.append('\'');
        sb.append(", amazingEngineType=");
        sb.append(this.amazingEngineType);
        sb.append(", flag =");
        sb.append(this.flag);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append(", algorithmResultDir=");
        sb.append(this.algorithmResultDir);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEAmazingFilterParam(Parcel parcel) {
        super(parcel);
        this.order = parcel.readInt();
        this.path = parcel.readString();
        this.param = parcel.readString();
        this.amazingEngineType = parcel.readInt();
        this.flag = parcel.readInt();
        this.algorithmResultDir = parcel.readString();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.order);
        parcel.writeString(this.path);
        parcel.writeString(this.param);
        parcel.writeInt(this.amazingEngineType);
        parcel.writeInt(this.flag);
        parcel.writeString(this.algorithmResultDir);
    }
}
