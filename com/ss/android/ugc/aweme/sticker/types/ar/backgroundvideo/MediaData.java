package com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MediaData {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaData)) {
            return false;
        }
        MediaData mediaData = (MediaData) obj;
        return Intrinsics.areEqual(this.LIZ, mediaData.LIZ) && this.LIZIZ == mediaData.LIZIZ && this.LIZJ == mediaData.LIZJ && Intrinsics.areEqual(this.LIZLLL, mediaData.LIZLLL) && Intrinsics.areEqual(this.LJ, mediaData.LJ) && Intrinsics.areEqual(this.LJFF, mediaData.LJFF) && Intrinsics.areEqual(this.LJI, mediaData.LJI) && this.LJII == mediaData.LJII && this.LJIIIIZZ == mediaData.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int iHashCode2 = (((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        return ((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaData(filePath=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZJ);
        sb.append(", mediaId=");
        sb.append(this.LIZLLL);
        sb.append(", userName=");
        sb.append(this.LJ);
        sb.append(", source=");
        sb.append(this.LJFF);
        sb.append(", mimeType=");
        sb.append(this.LJI);
        sb.append(", width=");
        sb.append(this.LJII);
        sb.append(", height=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public MediaData(int i, int i2, long j, int i3, String filePath, String mediaId, String userName, String source, String str) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = filePath;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = mediaId;
        this.LJ = userName;
        this.LJFF = source;
        this.LJI = str;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = "";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MediaData(int i, int i2, long j, int i3, String str, String str2, String str3, String str4, String str5, int i4) {
        int i5 = i3;
        int i6 = i2;
        String str6 = str2;
        String str7 = str5;
        int i7 = i;
        String str8 = str4;
        long j2 = (i4 & 2) != 0 ? 0L : j;
        this((i4 & 4) != 0 ? 1 : i7, (i4 & 128) != 0 ? 0 : i6, j2, (i4 & 256) != 0 ? 0 : i5, str, (i4 & 8) != 0 ? "" : str6, (i4 & 16) == 0 ? str3 : "", (i4 & 32) != 0 ? "unknown" : str8, (i4 & 64) != 0 ? null : str7);
    }
}
