package com.ss.android.ugc.aweme.tools.infini.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.tools.infini.core.BussinessData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class BussinessData implements Parcelable {
    public static final Parcelable.Creator<BussinessData> CREATOR = new Parcelable.Creator<BussinessData>() { // from class: X.0Rzj
        @Override // android.os.Parcelable.Creator
        public final BussinessData[] newArray(int i) {
            return new BussinessData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BussinessData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BussinessData();
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
