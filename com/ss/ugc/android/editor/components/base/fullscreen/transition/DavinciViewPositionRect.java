package com.ss.ugc.android.editor.components.base.fullscreen.transition;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciViewPositionRect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DavinciViewPositionRect implements Parcelable {
    public static final Parcelable.Creator<DavinciViewPositionRect> CREATOR = new Parcelable.Creator<DavinciViewPositionRect>() { // from class: X.0zOG
        @Override // android.os.Parcelable.Creator
        public final DavinciViewPositionRect[] newArray(int i) {
            return new DavinciViewPositionRect[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DavinciViewPositionRect createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DavinciViewPositionRect(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readFloat());
        }
    };
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeInt(this.d);
        dest.writeFloat(this.e);
    }

    public DavinciViewPositionRect(int i, int i2, int i3, int i4, float f) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = f;
    }
}
