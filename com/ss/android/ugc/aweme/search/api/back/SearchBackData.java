package com.ss.android.ugc.aweme.search.api.back;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SearchBackData {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchBackData)) {
            return false;
        }
        SearchBackData searchBackData = (SearchBackData) obj;
        return this.LIZ == searchBackData.LIZ && this.LIZIZ == searchBackData.LIZIZ && this.LIZJ == searchBackData.LIZJ && Intrinsics.areEqual(this.LIZLLL, searchBackData.LIZLLL) && Intrinsics.areEqual(this.LJ, searchBackData.LJ) && Intrinsics.areEqual(this.LJFF, searchBackData.LJFF) && Intrinsics.areEqual(this.LJI, searchBackData.LJI) && Intrinsics.areEqual(this.LJII, searchBackData.LJII) && this.LJIIIIZZ == searchBackData.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchBackData(enableBackView=");
        sb.append(this.LIZ);
        sb.append(", enableBackDialog=");
        sb.append(this.LIZIZ);
        sb.append(", enableBackPress=");
        sb.append(this.LIZJ);
        sb.append(", backUrl=");
        sb.append(this.LIZLLL);
        sb.append(", btnName=");
        sb.append(this.LJ);
        sb.append(", dialogTitle=");
        sb.append(this.LJFF);
        sb.append(", dialogStayName=");
        sb.append(this.LJI);
        sb.append(", dialogBackName=");
        sb.append(this.LJII);
        sb.append(", enableFinishActivity=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackUrl() {
        return this.LIZLLL;
    }

    public final String getBtnName() {
        return this.LJ;
    }

    public final String getDialogBackName() {
        return this.LJII;
    }

    public final String getDialogStayName() {
        return this.LJI;
    }

    public final String getDialogTitle() {
        return this.LJFF;
    }

    public final boolean getEnableBackDialog() {
        return this.LIZIZ;
    }

    public final boolean getEnableBackPress() {
        return this.LIZJ;
    }

    public SearchBackData(String backUrl, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(backUrl, "backUrl");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = backUrl;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = z4;
    }
}
