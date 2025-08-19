package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEColorHslFilterParam;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class VEColorHslFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEColorHslFilterParam> CREATOR = new Parcelable.Creator<VEColorHslFilterParam>() { // from class: X.0eWK
        @Override // android.os.Parcelable.Creator
        public final VEColorHslFilterParam[] newArray(int i) {
            return new VEColorHslFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEColorHslFilterParam createFromParcel(Parcel parcel) {
            return new VEColorHslFilterParam(parcel);
        }
    };
    public ArrayList<HslParam> hslParamArrayList;
    public int type;
    public int version;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEColorHslFilterParam() {
        this.filterName = "color_adjust_hsl";
        this.filterType = 36;
        this.filterDurationType = 1;
        this.hslParamArrayList = new ArrayList<>();
        this.version = 1;
        this.type = 0;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEColorHslFilterParam{, version = ");
        sb.append(this.version);
        sb.append("]");
        sb.append('\'');
        sb.append(", type = ");
        sb.append(this.type);
        sb.append("]");
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEColorHslFilterParam(Parcel parcel) {
        super(parcel);
        this.version = parcel.readInt();
        this.type = parcel.readInt();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.version);
        parcel.writeInt(this.type);
    }
}
