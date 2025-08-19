package com.ss.android.ugc.asve.wrap;

import X.C1394490mHc;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ASSimpleFaceInfo implements Parcelable {
    public static final C1394490mHc CREATOR = new Parcelable.Creator<ASSimpleFaceInfo>() { // from class: X.0mHc
        @Override // android.os.Parcelable.Creator
        public final ASSimpleFaceInfo[] newArray(int i) {
            return new ASSimpleFaceInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ASSimpleFaceInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ASSimpleFaceInfo(parcel.readFloat());
        }
    };
    public final float a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ASSimpleFaceInfo(float f) {
        this.a = f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeFloat(this.a);
    }
}
