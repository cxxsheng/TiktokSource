package com.bytedance.badger.f;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.badger.f.j;

/* loaded from: classes3.dex */
public class j implements Parcelable {
    public static final Parcelable.Creator d = new Parcelable.Creator() { // from class: X.0I6U
        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new j[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new j(parcel);
        }
    };
    public final int a;
    public final byte[] b;
    public final int c;

    public j() {
    }

    public j(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.createByteArray();
        this.c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeByteArray(this.b);
        parcel.writeInt(this.c);
    }
}
