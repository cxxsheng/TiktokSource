package com.ss.android.ugc.cut_ui;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.webkit.URLUtil;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaItem> CREATOR = new Parcelable.Creator<MediaItem>() { // from class: X.0eWg
        @Override // android.os.Parcelable.Creator
        public final MediaItem[] newArray(int i) {
            return new MediaItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaItem createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string2 = parcel.readString();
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
            return new MediaItem(string, j, z, string2, z2, z3, parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readFloat(), ItemCrop.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readFloat(), parcel.readInt());
        }
    };
    public final String a;
    public final long b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final int g;
    public final String h;
    public final int i;
    public final int j;
    public final long k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final long f13791m;
    public final float n;
    public final ItemCrop o;
    public final String p;
    public final String q;
    public final long r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public final int f13792t;

    public final Object[] LIZIZ() {
        return new Object[]{this.a, Long.valueOf(this.b), Boolean.valueOf(this.c), this.d, Boolean.valueOf(this.e), Boolean.valueOf(this.f), Integer.valueOf(this.g), this.h, Integer.valueOf(this.i), Integer.valueOf(this.j), Long.valueOf(this.k), this.l, Long.valueOf(this.f13791m), Float.valueOf(this.n), this.o, this.p, this.q, Long.valueOf(this.r), Float.valueOf(this.s), Integer.valueOf(this.f13792t)};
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
            return CheckNpe.checkEqual(((MediaItem) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaItem:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.a);
        out.writeLong(this.b);
        out.writeInt(this.c ? 1 : 0);
        out.writeString(this.d);
        out.writeInt(this.e ? 1 : 0);
        out.writeInt(this.f ? 1 : 0);
        out.writeInt(this.g);
        out.writeString(this.h);
        out.writeInt(this.i);
        out.writeInt(this.j);
        out.writeLong(this.k);
        out.writeString(this.l);
        out.writeLong(this.f13791m);
        out.writeFloat(this.n);
        this.o.writeToParcel(out, i);
        out.writeString(this.p);
        out.writeString(this.q);
        out.writeLong(this.r);
        out.writeFloat(this.s);
        out.writeInt(this.f13792t);
    }

    public final Uri LIZJ() {
        if (URLUtil.isValidUrl(this.l)) {
            Uri uri = Uri.parse(this.l);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(source)");
            return uri;
        }
        File file = new File(this.l);
        if (file.exists() && file.isFile()) {
            Uri uriFromFile = Uri.fromFile(file);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(file)");
            return uriFromFile;
        }
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return EMPTY;
    }

    public static MediaItem LIZ(MediaItem mediaItem, long j, String str, String str2, long j2, ItemCrop itemCrop, String str3, String str4, int i) {
        String str5;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        long j3;
        float f;
        long j4;
        float f2;
        int i5;
        String mediaSrcPath = str4;
        String str6 = str3;
        ItemCrop itemCrop2 = itemCrop;
        long j5 = j2;
        long j6 = j;
        String source = str2;
        String gamePlayAlgorithm = str;
        String alignMode = null;
        if ((i & 1) != 0) {
            str5 = mediaItem.a;
        } else {
            str5 = null;
        }
        if ((i & 2) != 0) {
            j6 = mediaItem.b;
        }
        if ((i & 4) != 0) {
            z = mediaItem.c;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            alignMode = mediaItem.d;
        }
        if ((i & 16) != 0) {
            z2 = mediaItem.e;
        } else {
            z2 = false;
        }
        if ((i & 32) != 0) {
            z3 = mediaItem.f;
        } else {
            z3 = false;
        }
        if ((i & 64) != 0) {
            i2 = mediaItem.g;
        } else {
            i2 = 0;
        }
        if ((i & 128) != 0) {
            gamePlayAlgorithm = mediaItem.h;
        }
        if ((i & 256) != 0) {
            i3 = mediaItem.i;
        } else {
            i3 = 0;
        }
        if ((i & 512) != 0) {
            i4 = mediaItem.j;
        } else {
            i4 = 0;
        }
        if ((i & 1024) != 0) {
            j3 = mediaItem.k;
        } else {
            j3 = 0;
        }
        if ((i & 2048) != 0) {
            source = mediaItem.l;
        }
        if ((i & 4096) != 0) {
            j5 = mediaItem.f13791m;
        }
        if ((i & 8192) != 0) {
            f = mediaItem.n;
        } else {
            f = 0.0f;
        }
        if ((i & 16384) != 0) {
            itemCrop2 = mediaItem.o;
        }
        if ((32768 & i) != 0) {
            str6 = mediaItem.p;
        }
        if ((65536 & i) != 0) {
            mediaSrcPath = mediaItem.q;
        }
        if ((131072 & i) != 0) {
            j4 = mediaItem.r;
        } else {
            j4 = 0;
        }
        if ((262144 & i) != 0) {
            f2 = mediaItem.s;
        } else {
            f2 = 0.0f;
        }
        if ((i & 524288) != 0) {
            i5 = mediaItem.f13792t;
        } else {
            i5 = 0;
        }
        mediaItem.getClass();
        String materialId = str5;
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(alignMode, "alignMode");
        Intrinsics.checkNotNullParameter(gamePlayAlgorithm, "gamePlayAlgorithm");
        Intrinsics.checkNotNullParameter(source, "source");
        ItemCrop crop = itemCrop2;
        Intrinsics.checkNotNullParameter(crop, "crop");
        String type = str6;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mediaSrcPath, "mediaSrcPath");
        return new MediaItem(str5, j6, z, alignMode, z2, z3, i2, gamePlayAlgorithm, i3, i4, j3, source, j5, f, itemCrop2, str6, mediaSrcPath, j4, f2, i5);
    }

    public /* synthetic */ MediaItem(String str, long j, boolean z, String str2, boolean z2, boolean z3, int i, String str3, int i2, int i3, long j2, String str4, long j3, float f, ItemCrop itemCrop, String str5, long j4, float f2, int i4, int i5) {
        this(str, j, z, (i5 & 8) != 0 ? "" : str2, z2, z3, i, (i5 & 128) != 0 ? "" : str3, i2, i3, j2, (i5 & 2048) != 0 ? "" : str4, j3, f, itemCrop, (32768 & i5) != 0 ? "" : str5, (i5 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0 ? null : "", j4, f2, i4);
    }

    public MediaItem(String materialId, long j, boolean z, String alignMode, boolean z2, boolean z3, int i, String gamePlayAlgorithm, int i2, int i3, long j2, String source, long j3, float f, ItemCrop crop, String type, String mediaSrcPath, long j4, float f2, int i4) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(alignMode, "alignMode");
        Intrinsics.checkNotNullParameter(gamePlayAlgorithm, "gamePlayAlgorithm");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(crop, "crop");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mediaSrcPath, "mediaSrcPath");
        this.a = materialId;
        this.b = j;
        this.c = z;
        this.d = alignMode;
        this.e = z2;
        this.f = z3;
        this.g = i;
        this.h = gamePlayAlgorithm;
        this.i = i2;
        this.j = i3;
        this.k = j2;
        this.l = source;
        this.f13791m = j3;
        this.n = f;
        this.o = crop;
        this.p = type;
        this.q = mediaSrcPath;
        this.r = j4;
        this.s = f2;
        this.f13792t = i4;
    }
}
