package com.bytedance.creativex.mediaimport.repository.internal.main;

import X.C0GRD;
import X.C568020M9l;
import X.InterfaceC568000M9j;
import android.content.ContentUris;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.creativex.mediaimport.repository.api.MediaSubType;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.creativex.mediaimport.repository.internal.main.MediaItemInternal;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaItemInternal implements IMediaItem {
    public static final Parcelable.Creator<MediaItemInternal> CREATOR = new Parcelable.Creator<MediaItemInternal>() { // from class: X.0M7M
        @Override // android.os.Parcelable.Creator
        public final MediaItemInternal[] newArray(int i) {
            return new MediaItemInternal[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaItemInternal createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MediaItemInternal((C0GRD) parcel.readValue(MediaItemInternal.class.getClassLoader()), MediaType.valueOf(parcel.readString()), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt(), MediaSubType.valueOf(parcel.readString()), (Uri) parcel.readParcelable(MediaItemInternal.class.getClassLoader()));
        }
    };
    public final C0GRD a;
    public final MediaType b;
    public final long c;
    public final long d;
    public final long e;
    public final String f;
    public int g;
    public int h;
    public final long i;
    public final long j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f7475m;
    public final int n;
    public final String o;
    public final String p;
    public final int q;
    public volatile MediaSubType r;
    public final Uri s;

    /* renamed from: t, reason: collision with root package name */
    public Uri f7476t;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeValue(this.a);
        dest.writeString(this.b.name());
        dest.writeLong(this.c);
        dest.writeLong(this.d);
        dest.writeLong(this.e);
        dest.writeString(this.f);
        dest.writeInt(this.g);
        dest.writeInt(this.h);
        dest.writeLong(this.i);
        dest.writeLong(this.j);
        dest.writeString(this.k);
        dest.writeString(this.l);
        dest.writeString(this.f7475m);
        dest.writeInt(this.n);
        dest.writeString(this.o);
        dest.writeString(this.p);
        dest.writeInt(this.q);
        dest.writeString(this.r.name());
        dest.writeParcelable(this.s, i);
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
        return this.j;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IMediaItem
    public final String getFolderName() {
        return this.l;
    }

    @Override // X.InterfaceC568000M9j
    public final String getFormat() {
        return this.f7475m;
    }

    @Override // X.InterfaceC568000M9j
    public final int getHeight() {
        return this.h;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IMediaItem
    public final long getId() {
        return this.e;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IMediaItem
    public final String getName() {
        return this.o;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IMediaItem
    public final String getRelativePath() {
        return this.p;
    }

    @Override // X.InterfaceC568000M9j
    public final int getRotation() {
        return this.n;
    }

    @Override // X.InterfaceC568000M9j
    public final long getSize() {
        return this.i;
    }

    @Override // X.InterfaceC568000M9j
    public final C0GRD getSourceType() {
        return this.a;
    }

    @Override // X.InterfaceC568000M9j
    public final MediaSubType getSubType() {
        return this.r;
    }

    @Override // X.InterfaceC568000M9j
    public final MediaType getType() {
        return this.b;
    }

    @Override // X.InterfaceC568000M9j
    public final int getVersion() {
        return this.q;
    }

    @Override // X.InterfaceC568000M9j
    public final int getWidth() {
        return this.g;
    }

    public final int hashCode() {
        return getPath().hashCode();
    }

    @Override // X.InterfaceC568000M9j
    public final String getPath() {
        if (C568020M9l.LIZLLL()) {
            String string = getUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return this.f;
    }

    @Override // X.InterfaceC568000M9j
    public final Uri getUri() {
        Uri uri = this.s;
        if (uri == null) {
            Uri uri2 = this.f7476t;
            if (uri2 == null) {
                if (C568020M9l.LIZLLL()) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(this.b.getContentUri(), this.e);
                    Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                    this.f7476t = uriWithAppendedId;
                    return uriWithAppendedId;
                }
                Uri uriFromFile = Uri.fromFile(new File(this.f));
                this.f7476t = uriFromFile;
                Intrinsics.checkNotNull(uriFromFile);
                return uriFromFile;
            }
            return uri2;
        }
        return uri;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaItem(id=");
        sb.append(this.e);
        sb.append(", name=");
        sb.append(this.o);
        sb.append(", folderName=");
        sb.append(this.l);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.g);
        sb.append(", height=");
        sb.append(this.h);
        sb.append(", duration=");
        sb.append(this.j);
        sb.append(", path='");
        sb.append(getPath());
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC568000M9j
    public final void setHeight(int i) {
        this.h = i;
    }

    @Override // X.InterfaceC568000M9j
    public final void setWidth(int i) {
        this.g = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof MediaItemInternal) && Intrinsics.areEqual(getPath(), ((MediaItemInternal) obj).getPath())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC568000M9j
    public final InterfaceC568000M9j LIZ(int i) {
        C0GRD sourceType = this.a;
        MediaType type = this.b;
        long j = this.c;
        long j2 = this.d;
        long j3 = this.e;
        String pathBeforeQ = this.f;
        int i2 = this.g;
        int i3 = this.h;
        long j4 = this.i;
        long j5 = this.j;
        String str = this.k;
        String str2 = this.l;
        String str3 = this.f7475m;
        int i4 = this.n;
        String str4 = this.o;
        String str5 = this.p;
        MediaSubType subType = this.r;
        Uri uri = this.s;
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pathBeforeQ, "pathBeforeQ");
        Intrinsics.checkNotNullParameter(subType, "subType");
        return new MediaItemInternal(sourceType, type, j, j2, j3, pathBeforeQ, i2, i3, j4, j5, str, str2, str3, i4, str4, str5, i, subType, uri);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MediaItemInternal(BuiltInMaterialType builtInMaterialType, MediaType mediaType, long j, long j2, long j3, String str, int i, int i2, long j4, long j5, String str2, String str3, String str4, int i3, String str5, String str6, Uri uri, int i4) {
        int i5;
        MediaSubType mediaSubType;
        String str7 = str6;
        String str8 = str5;
        int i6 = i3;
        String str9 = str3;
        String str10 = str;
        long j6 = j4;
        String str11 = str4;
        long j7 = j3;
        String str12 = str2;
        long j8 = j2;
        long j9 = j5;
        long j10 = (i4 & 4) != 0 ? 0L : j;
        j8 = (i4 & 8) != 0 ? 0L : j8;
        j7 = (i4 & 16) != 0 ? 0L : j7;
        str10 = (i4 & 32) != 0 ? "" : str10;
        j6 = (i4 & 256) != 0 ? 0L : j6;
        j9 = (i4 & 512) != 0 ? 0L : j9;
        str12 = (i4 & 1024) != 0 ? null : str12;
        str9 = (i4 & 2048) != 0 ? null : str9;
        str11 = (i4 & 4096) != 0 ? null : str11;
        i6 = (i4 & 8192) != 0 ? 0 : i6;
        str8 = (i4 & 16384) != 0 ? null : str8;
        str7 = (32768 & i4) != 0 ? null : str7;
        if ((65536 & i4) != 0) {
            i5 = -1;
        } else {
            i5 = 0;
        }
        if ((131072 & i4) != 0) {
            mediaSubType = MediaSubType.NONE;
        } else {
            mediaSubType = null;
        }
        this(builtInMaterialType, mediaType, j10, j8, j7, str10, i, i2, j6, j9, str12, str9, str11, i6, str8, str7, i5, mediaSubType, (i4 & 262144) == 0 ? uri : null);
    }

    public MediaItemInternal(C0GRD sourceType, MediaType type, long j, long j2, long j3, String pathBeforeQ, int i, int i2, long j4, long j5, String str, String str2, String str3, int i3, String str4, String str5, int i4, MediaSubType subType, Uri uri) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pathBeforeQ, "pathBeforeQ");
        Intrinsics.checkNotNullParameter(subType, "subType");
        this.a = sourceType;
        this.b = type;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = pathBeforeQ;
        this.g = i;
        this.h = i2;
        this.i = j4;
        this.j = j5;
        this.k = str;
        this.l = str2;
        this.f7475m = str3;
        this.n = i3;
        this.o = str4;
        this.p = str5;
        this.q = i4;
        this.r = subType;
        this.s = uri;
        new ArrayList();
    }
}
