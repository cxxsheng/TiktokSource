package com.ss.android.ugc.aweme.miniluna.idl.artist;

import X.C1760710voI;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.idl.artist.Artist;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class Artist implements Parcelable {
    public static final C1760710voI CREATOR = new Parcelable.Creator<Artist>() { // from class: X.0voI
        @Override // android.os.Parcelable.Creator
        public final Artist[] newArray(int i) {
            return new Artist[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Artist createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Artist(parcel);
        }
    };
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final Boolean e;
    public final UrlInfo f;
    public final String g;
    public final Boolean h;
    public final String i;
    public final String j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public Artist() {
        this.a = "";
        this.b = "";
        this.f = new UrlInfo();
        new NetMyArtistState();
        this.i = "";
        this.j = "";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name: ");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Artist) {
            return Intrinsics.areEqual(((Artist) obj).a, this.a);
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Artist(Parcel parcel) {
        boolean z;
        Boolean bool;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.a = string == null ? "" : string;
        String string2 = parcel.readString();
        this.b = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.g = string3 == null ? "" : string3;
        this.d = parcel.readInt();
        this.c = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = Boolean.valueOf(z);
        UrlInfo urlInfo = (UrlInfo) parcel.readParcelable(UrlInfo.class.getClassLoader());
        this.f = urlInfo == null ? new UrlInfo() : urlInfo;
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        if (value instanceof Boolean) {
            bool = (Boolean) value;
        } else {
            bool = null;
        }
        this.h = bool;
        String string4 = parcel.readString();
        this.i = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this.j = string5 != null ? string5 : "";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.g);
        parcel.writeInt(this.d);
        parcel.writeInt(this.c);
        parcel.writeByte(Intrinsics.areEqual(this.e, Boolean.TRUE) ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f, i);
        parcel.writeValue(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
    }
}
