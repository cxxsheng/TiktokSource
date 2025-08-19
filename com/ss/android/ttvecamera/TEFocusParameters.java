package com.ss.android.ttvecamera;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFocusParameters;

/* loaded from: classes30.dex */
public class TEFocusParameters implements Parcelable {
    public static final Parcelable.Creator<TEFocusParameters> CREATOR = new Parcelable.Creator<TEFocusParameters>() { // from class: X.0w28
        @Override // android.os.Parcelable.Creator
        public final TEFocusParameters[] newArray(int i) {
            return new TEFocusParameters[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TEFocusParameters createFromParcel(Parcel parcel) {
            return new TEFocusParameters(parcel);
        }
    };
    public Rect a;
    public Rect b;
    public int c;
    public int d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public TEFocusParameters() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("active size is:");
        sb.append(this.a.toString());
        sb.append(" crop size is: ");
        sb.append(this.b.toString());
        sb.append("  max AF regions is: ");
        sb.append(this.c);
        sb.append("  max AE regions is: ");
        sb.append(this.d);
        return StringBuilderCache.release(sb);
    }

    public TEFocusParameters(Parcel parcel) {
        this.a = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.b = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeParcelable(this.b, i);
    }
}
