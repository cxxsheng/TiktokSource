package com.bytedance.ies.nle.ui_base;

import X.C1141240fh9;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.nle.ui_base.IBinderWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IBinderWrapper implements Parcelable {
    public static final C1141240fh9 CREATOR = new Parcelable.Creator<IBinderWrapper>() { // from class: X.0fh9
        @Override // android.os.Parcelable.Creator
        public final IBinderWrapper[] newArray(int i) {
            return new IBinderWrapper[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IBinderWrapper createFromParcel(Parcel parcel) {
            return new IBinderWrapper(parcel);
        }
    };
    public final IBinder a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public IBinderWrapper(Parcel parcel) {
        IBinder strongBinder = parcel.readStrongBinder();
        Intrinsics.checkExpressionValueIsNotNull(strongBinder, "parcel.readStrongBinder()");
        this.a = strongBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.a);
    }
}
