package com.ss.android.vesdk.filterparam;

import X.InterfaceC1763570vsu;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;

/* loaded from: classes19.dex */
public class VEBaseFilterParam implements Parcelable {
    public static final Parcelable.Creator<VEBaseFilterParam> CREATOR = new Parcelable.Creator<VEBaseFilterParam>() { // from class: X.0eWy
        @Override // android.os.Parcelable.Creator
        public final VEBaseFilterParam[] newArray(int i) {
            return new VEBaseFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEBaseFilterParam createFromParcel(Parcel parcel) {
            return new VEBaseFilterParam(parcel);
        }
    };
    public InterfaceC1763570vsu callback;
    public int filterDurationType;
    public String filterName;
    public int filterType;
    public int renderType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEBaseFilterParam() {
    }

    public TEBundle getBundle() {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setString("FilterName", this.filterName);
        tEBundleObtain.setInt("FilterType", this.filterType);
        tEBundleObtain.setInt("FilterDurType", this.filterDurationType);
        return tEBundleObtain;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBaseFilterParam{filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append(", filterEngineType = ");
        sb.append(this.renderType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEBaseFilterParam(Parcel parcel) {
        this.filterType = parcel.readInt();
        this.filterName = parcel.readString();
        this.filterDurationType = parcel.readInt();
        this.renderType = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.filterType);
        parcel.writeString(this.filterName);
        parcel.writeInt(this.filterDurationType);
        parcel.writeInt(this.renderType);
    }
}
