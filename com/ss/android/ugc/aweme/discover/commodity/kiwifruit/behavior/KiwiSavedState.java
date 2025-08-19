package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiSavedState;

/* loaded from: classes20.dex */
public class KiwiSavedState extends AbsSavedState {
    public static final Parcelable.Creator<KiwiSavedState> CREATOR = new Parcelable.ClassLoaderCreator<KiwiSavedState>() { // from class: X.0hvt
        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new KiwiSavedState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new KiwiSavedState(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final KiwiSavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new KiwiSavedState(parcel, classLoader);
        }
    };
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        if (Build.VERSION.SDK_INT >= 29) {
            parcel.writeBoolean(this.c);
            parcel.writeBoolean(this.d);
            parcel.writeBoolean(this.e);
            parcel.writeBoolean(this.f);
            return;
        }
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.d ? 1 : 0);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeInt(this.f ? 1 : 0);
    }

    public KiwiSavedState(Parcel parcel, ClassLoader classLoader) {
        boolean z;
        boolean z2;
        boolean z3;
        super(parcel, classLoader);
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        if (Build.VERSION.SDK_INT >= 29) {
            this.c = parcel.readBoolean();
            this.d = parcel.readBoolean();
            this.e = parcel.readBoolean();
            this.f = parcel.readBoolean();
            return;
        }
        if (parcel.readInt() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (parcel.readInt() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d = z2;
        if (parcel.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.e = z3;
        this.f = parcel.readInt() != 0;
    }

    public KiwiSavedState(Parcelable parcelable, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        super(parcelable);
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
    }
}
