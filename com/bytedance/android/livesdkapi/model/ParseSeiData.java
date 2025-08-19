package com.bytedance.android.livesdkapi.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class ParseSeiData {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final JSONObject LIZLLL;
    public int LJ;
    public final boolean LJFF;
    public final Integer LJI;
    public final int LJII;

    public ParseSeiData() {
        this(0, 0, 0, null, 0, false, null, 0, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParseSeiData)) {
            return false;
        }
        ParseSeiData parseSeiData = (ParseSeiData) obj;
        return this.LIZ == parseSeiData.LIZ && this.LIZIZ == parseSeiData.LIZIZ && this.LIZJ == parseSeiData.LIZJ && Intrinsics.areEqual(this.LIZLLL, parseSeiData.LIZLLL) && this.LJ == parseSeiData.LJ && this.LJFF == parseSeiData.LJFF && Intrinsics.areEqual(this.LJI, parseSeiData.LJI) && this.LJII == parseSeiData.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Integer num = this.LJI;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParseSeiData(seiVersion=");
        sb.append(this.LIZ);
        sb.append(", seiSubScene=");
        sb.append(this.LIZIZ);
        sb.append(", seiUiLayout=");
        sb.append(this.LIZJ);
        sb.append(", canvas=");
        sb.append(this.LIZLLL);
        sb.append(", positionStashStatus=");
        sb.append(this.LJ);
        sb.append(", isShowPlayerInAudioRoom=");
        sb.append(this.LJFF);
        sb.append(", subUILayout=");
        sb.append(this.LJI);
        sb.append(", seiStyle=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getSeiUiLayout() {
        return this.LIZJ;
    }

    public ParseSeiData(int i, int i2, int i3, JSONObject canvas, int i4, boolean z, Integer num, int i5, int i6) {
        i = (i6 & 1) != 0 ? 0 : i;
        i2 = (i6 & 2) != 0 ? 0 : i2;
        i3 = (i6 & 4) != 0 ? 0 : i3;
        canvas = (i6 & 8) != 0 ? new JSONObject() : canvas;
        i4 = (i6 & 16) != 0 ? 0 : i4;
        z = (i6 & 32) != 0 ? false : z;
        num = (i6 & 64) != 0 ? null : num;
        i5 = (i6 & 128) != 0 ? 0 : i5;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = canvas;
        this.LJ = i4;
        this.LJFF = z;
        this.LJI = num;
        this.LJII = i5;
    }
}
