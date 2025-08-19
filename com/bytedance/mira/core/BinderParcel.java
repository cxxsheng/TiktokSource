package com.bytedance.mira.core;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.mira.core.BinderParcel;

/* loaded from: classes3.dex */
public class BinderParcel implements Parcelable {
    public static final Parcelable.Creator<BinderParcel> CREATOR = new Parcelable.Creator<BinderParcel>() { // from class: X.0HHO
        @Override // android.os.Parcelable.Creator
        public final BinderParcel[] newArray(int i) {
            return new BinderParcel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BinderParcel createFromParcel(Parcel parcel) {
            return new BinderParcel(parcel);
        }
    };
    public final IBinder a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public BinderParcel(IBinder iBinder) {
        this.a = iBinder;
    }

    public BinderParcel(Parcel parcel) {
        this.a = parcel.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.a);
    }
}
