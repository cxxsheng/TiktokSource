package com.ss.ugc.android.editor.components.album.data.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import com.ss.ugc.android.editor.components.album.data.model.MediaType;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaItem> CREATOR = new Parcelable.Creator<MediaItem>() { // from class: X.0MCg
        @Override // android.os.Parcelable.Creator
        public final MediaItem[] newArray(int i) {
            return new MediaItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MediaItem(MediaType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), (Uri) parcel.readParcelable(MediaItem.class.getClassLoader()), parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    };
    public final MediaType a;
    public final String b;
    public final String c;
    public final Uri d;
    public final long e;
    public final String f;
    public final long g;
    public final int h;
    public final int i;
    public final long j;
    public final long k;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, this.d, Long.valueOf(this.e), this.f, Long.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i), Long.valueOf(this.j), Long.valueOf(this.k)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaItem) {
            return CheckNpe.checkEqual(((MediaItem) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaItem:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a.name());
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeParcelable(this.d, i);
        dest.writeLong(this.e);
        dest.writeString(this.f);
        dest.writeLong(this.g);
        dest.writeInt(this.h);
        dest.writeInt(this.i);
        dest.writeLong(this.j);
        dest.writeLong(this.k);
    }

    public MediaItem(MediaType type, String mimeType, String path, Uri uri, long j, String displayName, long j2, int i, int i2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.a = type;
        this.b = mimeType;
        this.c = path;
        this.d = uri;
        this.e = j;
        this.f = displayName;
        this.g = j2;
        this.h = i;
        this.i = i2;
        this.j = j3;
        this.k = j4;
    }
}
