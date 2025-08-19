package com.bytedance.ies.ugc.aweme.photos.mob;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class EndMultiPhotoConsumeEvent$Params {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndMultiPhotoConsumeEvent$Params)) {
            return false;
        }
        EndMultiPhotoConsumeEvent$Params endMultiPhotoConsumeEvent$Params = (EndMultiPhotoConsumeEvent$Params) obj;
        return Intrinsics.areEqual(this.LIZ, endMultiPhotoConsumeEvent$Params.LIZ) && Intrinsics.areEqual(this.LIZIZ, endMultiPhotoConsumeEvent$Params.LIZIZ) && this.LIZJ == endMultiPhotoConsumeEvent$Params.LIZJ && this.LIZLLL == endMultiPhotoConsumeEvent$Params.LIZLLL && this.LJ == endMultiPhotoConsumeEvent$Params.LJ && this.LJFF == endMultiPhotoConsumeEvent$Params.LJFF && Intrinsics.areEqual(this.LJI, endMultiPhotoConsumeEvent$Params.LJI) && Intrinsics.areEqual(this.LJII, endMultiPhotoConsumeEvent$Params.LJII) && this.LJIIIIZZ == endMultiPhotoConsumeEvent$Params.LJIIIIZZ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJII;
        return ((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(aweme=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", readPicCnt=");
        sb.append(this.LIZJ);
        sb.append(", leavePicLocation=");
        sb.append(this.LIZLLL);
        sb.append(", isSpreadTitle=");
        sb.append(this.LJ);
        sb.append(", isFoldTitle=");
        sb.append(this.LJFF);
        sb.append(", fromPage=");
        sb.append(this.LJI);
        sb.append(", hasSpread=");
        sb.append(this.LJII);
        sb.append(", readCmtCnt=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public EndMultiPhotoConsumeEvent$Params(Aweme aweme, String str, int i, int i2, boolean z, boolean z2, String str2, int i3, int i4) {
        z2 = (i4 & 32) != 0 ? false : z2;
        str2 = (i4 & 64) != 0 ? null : str2;
        i3 = (i4 & 256) != 0 ? 0 : i3;
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = str2;
        this.LJII = null;
        this.LJIIIIZZ = i3;
    }
}
