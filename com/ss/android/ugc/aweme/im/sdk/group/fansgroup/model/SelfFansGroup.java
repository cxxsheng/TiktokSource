package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C1437305dA;
import X.C1438205dJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerConf;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SelfFansGroup {

    @SerializedName("group_id")
    public Long LIZ;

    @SerializedName("group_name")
    public String LIZIZ;

    @SerializedName("group_icon")
    public String LIZJ;

    @SerializedName("group_member_count")
    public Integer LIZLLL;

    @SerializedName("show_status")
    public Integer LJ;

    @SerializedName("create_time")
    public Long LJFF;

    @SerializedName("entry_limit")
    public String LJI;

    @SerializedName("allow_show")
    public Boolean LJII;

    @SerializedName("group_desc")
    public String LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ = "";
    public String LJIIJJI = "";
    public C1437305dA LJIIL;
    public FansGroupOperationBannerConf LJIILIIL;
    public String LJIILJJIL;

    public final Boolean LIZIZ() {
        return this.LJII;
    }

    public final Long LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJIIIIZZ;
    }

    public final Long LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final Integer LJIIIZ() {
        return this.LJ;
    }

    public final SelfFansGroup LIZ() {
        C1437305dA c1437305dALIZ;
        SelfFansGroup selfFansGroup = new SelfFansGroup();
        selfFansGroup.LIZ = this.LIZ;
        selfFansGroup.LIZIZ = this.LIZIZ;
        selfFansGroup.LIZJ = this.LIZJ;
        selfFansGroup.LIZLLL = this.LIZLLL;
        selfFansGroup.LJ = this.LJ;
        selfFansGroup.LJFF = this.LJFF;
        selfFansGroup.LJI = this.LJI;
        selfFansGroup.LJIIIZ = this.LJIIIZ;
        selfFansGroup.LJIIJ = this.LJIIJ;
        selfFansGroup.LJIIJJI = this.LJIIJJI;
        selfFansGroup.LJII = this.LJII;
        C1437305dA c1437305dA = this.LJIIL;
        if (c1437305dA != null) {
            c1437305dALIZ = c1437305dA.LIZ();
        } else {
            c1437305dALIZ = null;
        }
        selfFansGroup.LJIIL = c1437305dALIZ;
        selfFansGroup.LJIILIIL = this.LJIILIIL;
        selfFansGroup.LJIIIIZZ = this.LJIIIIZZ;
        return selfFansGroup;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFake ");
        sb.append(C1438205dJ.LIZ(this));
        sb.append(" \n type ");
        sb.append(this.LJIIIZ);
        sb.append(" showStatus ");
        sb.append(this.LJ);
        sb.append(" groupId ");
        sb.append(this.LIZ);
        sb.append(" createTime ");
        sb.append(this.LJFF);
        sb.append(" numberCount ");
        sb.append(this.LIZLLL);
        sb.append(" entryLimit ");
        sb.append(this.LJI);
        sb.append(" name: ");
        sb.append(this.LIZIZ);
        sb.append(" groupDes: ");
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iIntValue;
        int iIntValue2;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        Long l = this.LIZ;
        int iHashCode8 = 0;
        if (l != null) {
            iHashCode = l.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Integer num = this.LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i4 = (i3 + iIntValue) * 31;
        Integer num2 = this.LJ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i5 = (i4 + iIntValue2) * 31;
        Long l2 = this.LJFF;
        if (l2 != null) {
            iHashCode4 = l2.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i6 = (i5 + iHashCode4) * 31;
        String str3 = this.LJI;
        if (str3 != null) {
            iHashCode5 = str3.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int iHashCode9 = (((((((i6 + iHashCode5) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31;
        Boolean bool = this.LJII;
        if (bool != null) {
            iHashCode6 = bool.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (iHashCode9 + iHashCode6) * 31;
        C1437305dA c1437305dA = this.LJIIL;
        if (c1437305dA != null) {
            iHashCode7 = c1437305dA.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i8 = (i7 + iHashCode7) * 31;
        String str4 = this.LJIIIIZZ;
        if (str4 != null) {
            iHashCode8 = str4.hashCode();
        }
        return i8 + iHashCode8;
    }

    public final void LJIIJ(Integer num) {
        this.LJ = num;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return super.equals(obj);
        }
        if (obj instanceof SelfFansGroup) {
            return Intrinsics.areEqual(((SelfFansGroup) obj).LIZ, this.LIZ);
        }
        return false;
    }
}
