package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvMicLabelAnimData {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Boolean LJFF;
    public final boolean LJI;
    public final String LJII;
    public final MicPosTagInfo LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvMicLabelAnimData)) {
            return false;
        }
        KtvMicLabelAnimData ktvMicLabelAnimData = (KtvMicLabelAnimData) obj;
        return this.LIZ == ktvMicLabelAnimData.LIZ && Intrinsics.areEqual(this.LIZIZ, ktvMicLabelAnimData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, ktvMicLabelAnimData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, ktvMicLabelAnimData.LIZLLL) && Intrinsics.areEqual(this.LJ, ktvMicLabelAnimData.LJ) && Intrinsics.areEqual(this.LJFF, ktvMicLabelAnimData.LJFF) && this.LJI == ktvMicLabelAnimData.LJI && Intrinsics.areEqual(this.LJII, ktvMicLabelAnimData.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, ktvMicLabelAnimData.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str3 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MicPosTagInfo micPosTagInfo = this.LJIIIIZZ;
        return iHashCode6 + (micPosTagInfo != null ? micPosTagInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvMicLabelAnimData(hasDisplayLabel=");
        sb.append(this.LIZ);
        sb.append(", labelTag=");
        sb.append(this.LIZIZ);
        sb.append(", ktvLyricsText=");
        sb.append(this.LIZJ);
        sb.append(", toUserIdString=");
        sb.append(this.LIZLLL);
        sb.append(", rank=");
        sb.append(this.LJ);
        sb.append(", ktvStageLabelShow=");
        sb.append(this.LJFF);
        sb.append(", ktvVideoLabelShow=");
        sb.append(this.LJI);
        sb.append(", highScoreSongCount=");
        sb.append(this.LJII);
        sb.append(", micPosTagInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasDisplayLabel() {
        return this.LIZ;
    }

    public final String getHighScoreSongCount() {
        return this.LJII;
    }

    public final Boolean getKtvStageLabelShow() {
        return this.LJFF;
    }

    public final String getLabelTag() {
        return this.LIZIZ;
    }

    public final String getToUserIdString() {
        return this.LIZLLL;
    }

    public KtvMicLabelAnimData() {
        this(false, null, null, null, null, null, false, null, null);
    }

    public KtvMicLabelAnimData(boolean z, String str, Integer num, String str2, Integer num2, Boolean bool, boolean z2, String str3, MicPosTagInfo micPosTagInfo) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = num2;
        this.LJFF = bool;
        this.LJI = z2;
        this.LJII = str3;
        this.LJIIIIZZ = micPosTagInfo;
    }

    public static KtvMicLabelAnimData copy$default(KtvMicLabelAnimData ktvMicLabelAnimData, boolean z, String str, Integer num, String str2, Integer num2, Boolean bool, boolean z2, String str3, MicPosTagInfo micPosTagInfo, int i, Object obj) {
        MicPosTagInfo micPosTagInfo2 = micPosTagInfo;
        String str4 = str3;
        boolean z3 = z2;
        Boolean bool2 = bool;
        Integer num3 = num2;
        String str5 = str2;
        Integer num4 = num;
        String str6 = str;
        boolean z4 = z;
        if ((i & 1) != 0) {
            z4 = ktvMicLabelAnimData.LIZ;
        }
        if ((i & 2) != 0) {
            str6 = ktvMicLabelAnimData.LIZIZ;
        }
        if ((i & 4) != 0) {
            num4 = ktvMicLabelAnimData.LIZJ;
        }
        if ((i & 8) != 0) {
            str5 = ktvMicLabelAnimData.LIZLLL;
        }
        if ((i & 16) != 0) {
            num3 = ktvMicLabelAnimData.LJ;
        }
        if ((i & 32) != 0) {
            bool2 = ktvMicLabelAnimData.LJFF;
        }
        if ((i & 64) != 0) {
            z3 = ktvMicLabelAnimData.LJI;
        }
        if ((i & 128) != 0) {
            str4 = ktvMicLabelAnimData.LJII;
        }
        if ((i & 256) != 0) {
            micPosTagInfo2 = ktvMicLabelAnimData.LJIIIIZZ;
        }
        ktvMicLabelAnimData.getClass();
        return new KtvMicLabelAnimData(z4, str6, num4, str5, num3, bool2, z3, str4, micPosTagInfo2);
    }
}
