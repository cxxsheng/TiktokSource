package com.ss.android.ugc.aweme.dsp.luna;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicCardExtensionDialogContext implements Parcelable {
    public static final Parcelable.Creator<MusicCardExtensionDialogContext> CREATOR = new Parcelable.Creator<MusicCardExtensionDialogContext>() { // from class: X.0vnK
        @Override // android.os.Parcelable.Creator
        public final MusicCardExtensionDialogContext[] newArray(int i) {
            return new MusicCardExtensionDialogContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MusicCardExtensionDialogContext createFromParcel(Parcel parcel) {
            Long lValueOf;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new MusicCardExtensionDialogContext(string, string2, string3, string4, string5, string6, string7, string8, string9, lValueOf, z, z2, parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final Long j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9595m;
    public final String n;

    /* JADX WARN: Illegal instructions before constructor call */
    public MusicCardExtensionDialogContext() {
        String str = null;
        this(str, str, str, str, str, str, str, 16383);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicCardExtensionDialogContext)) {
            return false;
        }
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = (MusicCardExtensionDialogContext) obj;
        return Intrinsics.areEqual(this.a, musicCardExtensionDialogContext.a) && Intrinsics.areEqual(this.b, musicCardExtensionDialogContext.b) && Intrinsics.areEqual(this.c, musicCardExtensionDialogContext.c) && Intrinsics.areEqual(this.d, musicCardExtensionDialogContext.d) && Intrinsics.areEqual(this.e, musicCardExtensionDialogContext.e) && Intrinsics.areEqual(this.f, musicCardExtensionDialogContext.f) && Intrinsics.areEqual(this.g, musicCardExtensionDialogContext.g) && Intrinsics.areEqual(this.h, musicCardExtensionDialogContext.h) && Intrinsics.areEqual(this.i, musicCardExtensionDialogContext.i) && Intrinsics.areEqual(this.j, musicCardExtensionDialogContext.j) && this.k == musicCardExtensionDialogContext.k && this.l == musicCardExtensionDialogContext.l && Intrinsics.areEqual(this.f9595m, musicCardExtensionDialogContext.f9595m) && Intrinsics.areEqual(this.n, musicCardExtensionDialogContext.n);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        String str = this.g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.i.hashCode()) * 31;
        Long l = this.j;
        int iHashCode4 = (((((iHashCode3 + (l == null ? 0 : l.hashCode())) * 31) + (this.k ? 1231 : 1237)) * 31) + (this.l ? 1231 : 1237)) * 31;
        String str3 = this.f9595m;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.n;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "MusicCardExtensionDialogContext(page=" + this.a + ", enterFrom=" + this.b + ", songId=" + this.c + ", groupId=" + this.d + ", authorId=" + this.e + ", playlistId=" + this.f + ", popviewTitle=" + this.g + ", popviewDefaultTitle=" + this.h + ", popviewSubTitle=" + this.i + ", trackCount=" + this.j + ", isCollect=" + this.k + ", songClickable=" + this.l + ", miniFromAction=" + this.f9595m + ", newCampaign=" + this.n + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeString(this.g);
        dest.writeString(this.h);
        dest.writeString(this.i);
        Long l = this.j;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeInt(this.k ? 1 : 0);
        dest.writeInt(this.l ? 1 : 0);
        dest.writeString(this.f9595m);
        dest.writeString(this.n);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MusicCardExtensionDialogContext(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        String str8;
        boolean z;
        String str9 = str7;
        String str10 = str6;
        String str11 = str5;
        String str12 = str4;
        String str13 = str3;
        String str14 = str2;
        String str15 = (i & 1) != 0 ? "" : str;
        str14 = (i & 2) != 0 ? "" : str14;
        str13 = (i & 4) != 0 ? "" : str13;
        str12 = (i & 8) != 0 ? "" : str12;
        str11 = (i & 16) != 0 ? "" : str11;
        if ((i & 32) != 0) {
            str8 = "";
        } else {
            str8 = null;
        }
        str10 = (i & 64) != 0 ? null : str10;
        str9 = (i & 128) != 0 ? null : str9;
        String str16 = (i & 256) == 0 ? null : "";
        if ((i & 2048) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(str15, str14, str13, str12, str11, str8, str10, str9, str16, null, false, z, null, null);
    }

    public MusicCardExtensionDialogContext(String page, String enterFrom, String songId, String groupId, String authorId, String playlistId, String str, String str2, String popviewSubTitle, Long l, boolean z, boolean z2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(songId, "songId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(popviewSubTitle, "popviewSubTitle");
        this.a = page;
        this.b = enterFrom;
        this.c = songId;
        this.d = groupId;
        this.e = authorId;
        this.f = playlistId;
        this.g = str;
        this.h = str2;
        this.i = popviewSubTitle;
        this.j = l;
        this.k = z;
        this.l = z2;
        this.f9595m = str3;
        this.n = str4;
    }
}
