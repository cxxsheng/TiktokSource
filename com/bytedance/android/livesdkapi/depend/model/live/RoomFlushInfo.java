package com.bytedance.android.livesdkapi.depend.model.live;

import X.C279380AqT;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFlushInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RoomFlushInfo implements Parcelable {
    public static final C279380AqT CREATOR = new Parcelable.Creator<RoomFlushInfo>() { // from class: X.0AqT
        @Override // android.os.Parcelable.Creator
        public final RoomFlushInfo[] newArray(int i) {
            return new RoomFlushInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RoomFlushInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RoomFlushInfo(parcel.readInt(), parcel.readInt());
        }
    };
    public final int a;
    public final int b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public RoomFlushInfo(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
    }
}
