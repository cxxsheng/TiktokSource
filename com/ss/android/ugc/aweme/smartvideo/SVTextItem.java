package com.ss.android.ugc.aweme.smartvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.smartvideo.SVTextItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SVTextItem implements Parcelable {
    public static final Parcelable.Creator<SVTextItem> CREATOR = new Parcelable.Creator<SVTextItem>() { // from class: X.0Fl4
        @Override // android.os.Parcelable.Creator
        public final SVTextItem[] newArray(int i) {
            return new SVTextItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SVTextItem createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SVTextItem(j, z, parcel.readString(), parcel.readDouble(), parcel.readLong(), parcel.readString());
        }
    };
    public final long a;
    public final boolean b;
    public final String c;
    public final double d;
    public final long e;
    public final String f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.a);
        dest.writeInt(this.b ? 1 : 0);
        dest.writeString(this.c);
        dest.writeDouble(this.d);
        dest.writeLong(this.e);
        dest.writeString(this.f);
    }

    public SVTextItem() {
        this(0L, false, "", 0.0d, 0L, "");
    }

    public SVTextItem(long j, boolean z, String materialId, double d, long j2, String text) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.a = j;
        this.b = z;
        this.c = materialId;
        this.d = d;
        this.e = j2;
        this.f = text;
    }
}
