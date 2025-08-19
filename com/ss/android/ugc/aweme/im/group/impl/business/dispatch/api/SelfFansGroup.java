package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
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
    public final String LJIIIZ = "";
    public final String LJIIJ = "";

    public final String LIZ() {
        return this.LJI;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type ");
        sb.append(0);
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
        Long l = this.LIZ;
        int iHashCode7 = 0;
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
        int iHashCode8 = (((((i6 + iHashCode5) * 31 * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31;
        Boolean bool = this.LJII;
        if (bool != null) {
            iHashCode6 = bool.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (iHashCode8 + iHashCode6) * 31;
        String str4 = this.LJIIIIZZ;
        if (str4 != null) {
            iHashCode7 = str4.hashCode();
        }
        return i7 + iHashCode7;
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
