package com.bytedance.keva.ext.fast;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes21.dex */
public class StubParcelable implements Parcelable {
    public static final Parcelable.Creator<StubParcelable> CREATOR = new Parcelable.Creator<StubParcelable>() { // from class: com.bytedance.keva.ext.fast.StubParcelable.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StubParcelable[] newArray(int i) {
            return new StubParcelable[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StubParcelable createFromParcel(Parcel parcel) {
            return new StubParcelable(parcel.readStrongBinder());
        }
    };
    public final IBinder binder;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StubParcelable(IBinder iBinder) {
        this.binder = iBinder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.binder);
    }
}
