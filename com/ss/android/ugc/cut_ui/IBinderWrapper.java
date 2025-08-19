package com.ss.android.ugc.cut_ui;

import X.C1112650ex2;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.cut_ui.IBinderWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IBinderWrapper implements Parcelable {
    public static final C1112650ex2 CREATOR = new Parcelable.Creator<IBinderWrapper>() { // from class: X.0ex2
        @Override // android.os.Parcelable.Creator
        public final IBinderWrapper[] newArray(int i) {
            return new IBinderWrapper[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IBinderWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            IBinder strongBinder = parcel.readStrongBinder();
            Intrinsics.checkNotNullExpressionValue(strongBinder, "parcel.readStrongBinder()");
            return new IBinderWrapper(strongBinder);
        }
    };
    public final IBinder a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public IBinderWrapper(IBinder iBinder) {
        Intrinsics.checkNotNullParameter(iBinder, "iBinder");
        this.a = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeStrongBinder(this.a);
    }
}
