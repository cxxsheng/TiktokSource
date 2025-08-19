package com.ss.android.ugc.aweme.qrcode.presenter;

import android.graphics.Bitmap;
import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ScanSuccessObj {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Pair<Float, Float> LJII;
    public final Bitmap LJIIIIZZ;
    public final List<PointF> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanSuccessObj)) {
            return false;
        }
        ScanSuccessObj scanSuccessObj = (ScanSuccessObj) obj;
        return this.LIZ == scanSuccessObj.LIZ && this.LIZIZ == scanSuccessObj.LIZIZ && Intrinsics.areEqual(this.LIZJ, scanSuccessObj.LIZJ) && this.LIZLLL == scanSuccessObj.LIZLLL && Intrinsics.areEqual(this.LJ, scanSuccessObj.LJ) && Intrinsics.areEqual(this.LJFF, scanSuccessObj.LJFF) && Intrinsics.areEqual(this.LJI, scanSuccessObj.LJI) && Intrinsics.areEqual(this.LJII, scanSuccessObj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, scanSuccessObj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, scanSuccessObj.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Pair<Float, Float> pair = this.LJII;
        int iHashCode5 = (iHashCode4 + (pair == null ? 0 : pair.hashCode())) * 31;
        Bitmap bitmap = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        List<PointF> list = this.LJIIIZ;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanSuccessObj(isFromAlbum=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", result=");
        sb.append(this.LIZJ);
        sb.append(", scanPageFrom=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(", enterMethod=");
        sb.append(this.LJFF);
        sb.append(", tabName=");
        sb.append(this.LJI);
        sb.append(", location=");
        sb.append(this.LJII);
        sb.append(", bitmap=");
        sb.append(this.LJIIIIZZ);
        sb.append(", coordinates=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScanSuccessObj(boolean z, int i, String result, int i2, String str, String str2, String str3, Pair<Float, Float> pair, Bitmap bitmap, List<? extends PointF> list) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = result;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = pair;
        this.LJIIIIZZ = bitmap;
        this.LJIIIZ = list;
    }
}
