package com.bytedance.creativex.litecam.effect;

import X.C1762460vr7;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.litecam.effect.LiteCamSimpleFaceInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LiteCamSimpleFaceInfo implements Parcelable {
    public static final C1762460vr7 CREATOR = new Parcelable.Creator<LiteCamSimpleFaceInfo>() { // from class: X.0vr7
        @Override // android.os.Parcelable.Creator
        public final LiteCamSimpleFaceInfo[] newArray(int i) {
            return new LiteCamSimpleFaceInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiteCamSimpleFaceInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LiteCamSimpleFaceInfo(parcel.readFloat());
        }
    };
    public final float a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public LiteCamSimpleFaceInfo(float f) {
        this.a = f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeFloat(this.a);
    }
}
