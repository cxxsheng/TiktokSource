package com.ss.android.ugc.aweme.album.repo.compat;

import X.C0GRD;
import X.InterfaceC568000M9j;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.creativex.mediaimport.repository.api.MediaSubType;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.ss.android.ugc.aweme.album.repo.compat.CompatMediaItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompatMediaItem implements IMediaItem {
    public static final Parcelable.Creator<CompatMediaItem> CREATOR = new Parcelable.Creator<CompatMediaItem>() { // from class: X.0M7N
        @Override // android.os.Parcelable.Creator
        public final CompatMediaItem[] newArray(int i) {
            return new CompatMediaItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CompatMediaItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CompatMediaItem((Uri) parcel.readParcelable(CompatMediaItem.class.getClassLoader()), (C0GRD) parcel.readValue(CompatMediaItem.class.getClassLoader()), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readInt(), MediaType.valueOf(parcel.readString()), parcel.readInt(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), MediaSubType.valueOf(parcel.readString()));
        }
    };
    public final Uri a;
    public final C0GRD b;
    public final long c;
    public final long d;
    public final long e;
    public int f;
    public int g;
    public final String h;
    public final long i;
    public final String j;
    public final int k;
    public final MediaType l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8583m;
    public final String n;
    public final long o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final List<String> f8584t;
    public final MediaSubType u;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompatMediaItem)) {
            return false;
        }
        CompatMediaItem compatMediaItem = (CompatMediaItem) obj;
        return Intrinsics.areEqual(this.a, compatMediaItem.a) && Intrinsics.areEqual(this.b, compatMediaItem.b) && this.c == compatMediaItem.c && this.d == compatMediaItem.d && this.e == compatMediaItem.e && this.f == compatMediaItem.f && this.g == compatMediaItem.g && Intrinsics.areEqual(this.h, compatMediaItem.h) && this.i == compatMediaItem.i && Intrinsics.areEqual(this.j, compatMediaItem.j) && this.k == compatMediaItem.k && this.l == compatMediaItem.l && this.f8583m == compatMediaItem.f8583m && Intrinsics.areEqual(this.n, compatMediaItem.n) && this.o == compatMediaItem.o && Intrinsics.areEqual(this.p, compatMediaItem.p) && Intrinsics.areEqual(this.q, compatMediaItem.q) && Intrinsics.areEqual(this.r, compatMediaItem.r) && Intrinsics.areEqual(this.s, compatMediaItem.s) && Intrinsics.areEqual(this.f8584t, compatMediaItem.f8584t) && this.u == compatMediaItem.u;
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        long j = this.c;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        int iHashCode2 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f) * 31) + this.g) * 31) + this.h.hashCode()) * 31;
        long j4 = this.i;
        int i3 = (iHashCode2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str = this.j;
        int iHashCode3 = (((((((((i3 + (str == null ? 0 : str.hashCode())) * 31) + this.k) * 31) + this.l.hashCode()) * 31) + this.f8583m) * 31) + this.n.hashCode()) * 31;
        long j5 = this.o;
        int i4 = (iHashCode3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        String str2 = this.p;
        int iHashCode4 = (i4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.q;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.r;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.s;
        return ((((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f8584t.hashCode()) * 31) + this.u.hashCode();
    }

    public final String toString() {
        return "CompatMediaItem(uri=" + this.a + ", sourceType=" + this.b + ", date=" + this.c + ", taken=" + this.d + ", duration=" + this.e + ", height=" + this.f + ", width=" + this.g + ", path=" + this.h + ", size=" + this.i + ", format=" + this.j + ", rotation=" + this.k + ", type=" + this.l + ", version=" + this.f8583m + ", itemName=" + this.n + ", id=" + this.o + ", folderId=" + this.p + ", folderName=" + this.q + ", relativePath=" + this.r + ", name=" + this.s + ", tags=" + this.f8584t + ", subType=" + this.u + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
        dest.writeValue(this.b);
        dest.writeLong(this.c);
        dest.writeLong(this.d);
        dest.writeLong(this.e);
        dest.writeInt(this.f);
        dest.writeInt(this.g);
        dest.writeString(this.h);
        dest.writeLong(this.i);
        dest.writeString(this.j);
        dest.writeInt(this.k);
        dest.writeString(this.l.name());
        dest.writeInt(this.f8583m);
        dest.writeString(this.n);
        dest.writeLong(this.o);
        dest.writeString(this.p);
        dest.writeString(this.q);
        dest.writeString(this.r);
        dest.writeString(this.s);
        dest.writeStringList(this.f8584t);
        dest.writeString(this.u.name());
    }

    @Override // X.InterfaceC568000M9j
    public final long LIZIZ() {
        return this.d;
    }

    @Override // X.InterfaceC568000M9j
    public final long LIZJ() {
        return this.c;
    }

    @Override // X.InterfaceC568000M9j
    public final long getDuration() {
        return this.e;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IMediaItem
    public final String getFolderName() {
        return this.q;
    }

    @Override // X.InterfaceC568000M9j
    public final String getFormat() {
        return this.j;
    }

    @Override // X.InterfaceC568000M9j
    public final int getHeight() {
        return this.f;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IMediaItem
    public final long getId() {
        return this.o;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IMediaItem
    public final String getName() {
        return this.s;
    }

    @Override // X.InterfaceC568000M9j
    public final String getPath() {
        return this.h;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IMediaItem
    public final String getRelativePath() {
        return this.r;
    }

    @Override // X.InterfaceC568000M9j
    public final int getRotation() {
        return this.k;
    }

    @Override // X.InterfaceC568000M9j
    public final long getSize() {
        return this.i;
    }

    @Override // X.InterfaceC568000M9j
    public final C0GRD getSourceType() {
        return this.b;
    }

    @Override // X.InterfaceC568000M9j
    public final MediaSubType getSubType() {
        return this.u;
    }

    @Override // X.InterfaceC568000M9j
    public final MediaType getType() {
        return this.l;
    }

    @Override // X.InterfaceC568000M9j
    public final Uri getUri() {
        return this.a;
    }

    @Override // X.InterfaceC568000M9j
    public final int getVersion() {
        return this.f8583m;
    }

    @Override // X.InterfaceC568000M9j
    public final int getWidth() {
        return this.g;
    }

    @Override // X.InterfaceC568000M9j
    public final void setHeight(int i) {
        this.f = i;
    }

    @Override // X.InterfaceC568000M9j
    public final void setWidth(int i) {
        this.g = i;
    }

    @Override // X.InterfaceC568000M9j
    public final InterfaceC568000M9j LIZ(int i) {
        Uri uri = this.a;
        C0GRD sourceType = this.b;
        long j = this.c;
        long j2 = this.d;
        long j3 = this.e;
        int i2 = this.f;
        int i3 = this.g;
        String path = this.h;
        long j4 = this.i;
        String str = this.j;
        int i4 = this.k;
        MediaType type = this.l;
        String itemName = this.n;
        long j5 = this.o;
        String str2 = this.p;
        String str3 = this.q;
        String str4 = this.r;
        String str5 = this.s;
        List<String> tags = this.f8584t;
        MediaSubType subType = this.u;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(subType, "subType");
        return new CompatMediaItem(uri, sourceType, j, j2, j3, i2, i3, path, j4, str, i4, type, i, itemName, j5, str2, str3, str4, str5, tags, subType);
    }

    public CompatMediaItem(Uri uri, C0GRD sourceType, long j, long j2, long j3, int i, int i2, String path, long j4, String str, int i3, MediaType type, int i4, String itemName, long j5, String str2, String str3, String str4, String str5, List<String> tags, MediaSubType subType) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(subType, "subType");
        this.a = uri;
        this.b = sourceType;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = i;
        this.g = i2;
        this.h = path;
        this.i = j4;
        this.j = str;
        this.k = i3;
        this.l = type;
        this.f8583m = i4;
        this.n = itemName;
        this.o = j5;
        this.p = str2;
        this.q = str3;
        this.r = str4;
        this.s = str5;
        this.f8584t = tags;
        this.u = subType;
    }
}
