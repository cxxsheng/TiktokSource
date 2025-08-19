package com.ss.android.ugc.aweme.teen.commonfeed.api.speed;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.teen.base.constants.TeenPanelType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenVideoSpeedPlayModel {
    public final String LIZ;
    public final String LIZIZ;
    public final Float LIZJ;
    public final Integer LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenVideoSpeedPlayModel)) {
            return false;
        }
        TeenVideoSpeedPlayModel teenVideoSpeedPlayModel = (TeenVideoSpeedPlayModel) obj;
        return Intrinsics.areEqual(this.LIZ, teenVideoSpeedPlayModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, teenVideoSpeedPlayModel.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) teenVideoSpeedPlayModel.LIZJ) && Intrinsics.areEqual(this.LIZLLL, teenVideoSpeedPlayModel.LIZLLL) && Intrinsics.areEqual(this.LJ, teenVideoSpeedPlayModel.LJ) && Intrinsics.areEqual(this.LJFF, teenVideoSpeedPlayModel.LJFF) && Intrinsics.areEqual(this.LJI, teenVideoSpeedPlayModel.LJI) && Intrinsics.areEqual(this.LJII, teenVideoSpeedPlayModel.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, teenVideoSpeedPlayModel.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenVideoSpeedPlayModel(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", speed=");
        sb.append(this.LIZJ);
        sb.append(", panelType=");
        sb.append(this.LIZLLL);
        sb.append(", curPageVis=");
        sb.append(this.LJ);
        sb.append(", isFinishing=");
        sb.append(this.LJFF);
        sb.append(", albumId=");
        sb.append(this.LJI);
        sb.append(", hasInit=");
        sb.append(this.LJII);
        sb.append(", pageHashCode=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAid() {
        return this.LIZIZ;
    }

    public final String getAlbumId() {
        return this.LJI;
    }

    public final String getEnterFrom() {
        return this.LIZ;
    }

    public final Boolean getHasInit() {
        return this.LJII;
    }

    public final Integer getPageHashCode() {
        return this.LJIIIIZZ;
    }

    public final Integer getPanelType() {
        return this.LIZLLL;
    }

    public final Float getSpeed() {
        return this.LIZJ;
    }

    public TeenVideoSpeedPlayModel(String str, String str2, Float f, @TeenPanelType Integer num, Boolean bool, Boolean bool2, String str3, Boolean bool3, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = f;
        this.LIZLLL = num;
        this.LJ = bool;
        this.LJFF = bool2;
        this.LJI = str3;
        this.LJII = bool3;
        this.LJIIIIZZ = num2;
    }

    public static TeenVideoSpeedPlayModel copy$default(TeenVideoSpeedPlayModel teenVideoSpeedPlayModel, String str, String str2, Float f, Integer num, Boolean bool, Boolean bool2, String str3, Boolean bool3, Integer num2, int i, Object obj) {
        Integer num3 = num2;
        Boolean bool4 = bool3;
        String str4 = str3;
        Boolean bool5 = bool2;
        Boolean bool6 = bool;
        Integer num4 = num;
        Float f2 = f;
        String str5 = str2;
        String str6 = str;
        if ((i & 1) != 0) {
            str6 = teenVideoSpeedPlayModel.LIZ;
        }
        if ((i & 2) != 0) {
            str5 = teenVideoSpeedPlayModel.LIZIZ;
        }
        if ((i & 4) != 0) {
            f2 = teenVideoSpeedPlayModel.LIZJ;
        }
        if ((i & 8) != 0) {
            num4 = teenVideoSpeedPlayModel.LIZLLL;
        }
        if ((i & 16) != 0) {
            bool6 = teenVideoSpeedPlayModel.LJ;
        }
        if ((i & 32) != 0) {
            bool5 = teenVideoSpeedPlayModel.LJFF;
        }
        if ((i & 64) != 0) {
            str4 = teenVideoSpeedPlayModel.LJI;
        }
        if ((i & 128) != 0) {
            bool4 = teenVideoSpeedPlayModel.LJII;
        }
        if ((i & 256) != 0) {
            num3 = teenVideoSpeedPlayModel.LJIIIIZZ;
        }
        teenVideoSpeedPlayModel.getClass();
        return new TeenVideoSpeedPlayModel(str6, str5, f2, num4, bool6, bool5, str4, bool4, num3);
    }
}
