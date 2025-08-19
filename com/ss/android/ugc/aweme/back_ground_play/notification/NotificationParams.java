package com.ss.android.ugc.aweme.back_ground_play.notification;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.back_ground_play.notification.NotificationParams;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes42.dex */
public final class NotificationParams implements Parcelable {
    public static final Parcelable.Creator<NotificationParams> CREATOR = new Parcelable.Creator<NotificationParams>() { // from class: X.0eXA
        @Override // android.os.Parcelable.Creator
        public final NotificationParams[] newArray(int i) {
            return new NotificationParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NotificationParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Bitmap bitmap = (Bitmap) parcel.readParcelable(NotificationParams.class.getClassLoader());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            return new NotificationParams(string, bitmap, string2, string3, z, z2, z3, z4, z5, z6, parcel.readInt());
        }
    };
    public String a;
    public Bitmap b;
    public String c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final int k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationParams)) {
            return false;
        }
        NotificationParams notificationParams = (NotificationParams) obj;
        return Intrinsics.areEqual(this.a, notificationParams.a) && Intrinsics.areEqual(this.b, notificationParams.b) && Intrinsics.areEqual(this.c, notificationParams.c) && Intrinsics.areEqual(this.d, notificationParams.d) && this.e == notificationParams.e && this.f == notificationParams.f && this.g == notificationParams.g && this.h == notificationParams.h && this.i == notificationParams.i && this.j == notificationParams.j && this.k == notificationParams.k;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Bitmap bitmap = this.b;
        return ((((((((((((((((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + (this.e ? 1231 : 1237)) * 31) + (this.f ? 1231 : 1237)) * 31) + (this.g ? 1231 : 1237)) * 31) + (this.h ? 1231 : 1237)) * 31) + (this.i ? 1231 : 1237)) * 31) + (this.j ? 1231 : 1237)) * 31) + this.k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeParcelable(this.b, i);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeInt(this.e ? 1 : 0);
        dest.writeInt(this.f ? 1 : 0);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeInt(this.h ? 1 : 0);
        dest.writeInt(this.i ? 1 : 0);
        dest.writeInt(this.j ? 1 : 0);
        dest.writeInt(this.k);
    }

    public final String toString() {
        return StringsKt__IndentKt.trimIndent("\n            NotificationParams(" + hashCode() + ") {\n                coverBitmap=" + this.b + ",\n                description=" + this.c + ",\n                authorName=" + this.d + ",\n                canSkipVideo=" + this.e + ",\n                canPlayPrev=" + this.f + ",\n                canPlayNext=" + this.g + ",\n                canPlayPrevious = " + this.h + ",\n                canPlayNext = " + this.g + ",\n                isPlaying=" + this.j + ",\n                progress=" + this.k + "\n            }\n        ");
    }

    public NotificationParams(String aid, Bitmap bitmap, String description, String authorName, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(authorName, "authorName");
        this.a = aid;
        this.b = bitmap;
        this.c = description;
        this.d = authorName;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = z6;
        this.k = i;
    }
}
