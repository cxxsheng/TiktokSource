package com.ss.android.ugc.aweme.sticker.slideslip.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ImageTemplateRecommendMobConfig {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Integer LJFF;
    public final String LJI;

    public ImageTemplateRecommendMobConfig() {
        this(false, null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageTemplateRecommendMobConfig)) {
            return false;
        }
        ImageTemplateRecommendMobConfig imageTemplateRecommendMobConfig = (ImageTemplateRecommendMobConfig) obj;
        return this.LIZ == imageTemplateRecommendMobConfig.LIZ && Intrinsics.areEqual(this.LIZIZ, imageTemplateRecommendMobConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, imageTemplateRecommendMobConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, imageTemplateRecommendMobConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, imageTemplateRecommendMobConfig.LJ) && Intrinsics.areEqual(this.LJFF, imageTemplateRecommendMobConfig.LJFF) && Intrinsics.areEqual(this.LJI, imageTemplateRecommendMobConfig.LJI);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageTemplateRecommendMobConfig(success=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", recommendSize=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", totalDuration=");
        sb.append(this.LJ);
        sb.append(", errorCode=");
        sb.append(this.LJFF);
        sb.append(", errorMsg=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getDuration() {
        return this.LIZLLL;
    }

    public final Integer getErrorCode() {
        return this.LJFF;
    }

    public final String getErrorMsg() {
        return this.LJI;
    }

    public final Integer getRecommendSize() {
        return this.LIZJ;
    }

    public final boolean getSuccess() {
        return this.LIZ;
    }

    public final String getTabName() {
        return this.LIZIZ;
    }

    public final Long getTotalDuration() {
        return this.LJ;
    }

    public ImageTemplateRecommendMobConfig(boolean z, String str, Integer num, Long l, Long l2, Integer num2, String str2, int i) {
        z = (i & 1) != 0 ? false : z;
        str = (i & 2) != 0 ? null : str;
        num = (i & 4) != 0 ? null : num;
        l = (i & 8) != 0 ? null : l;
        l2 = (i & 16) != 0 ? null : l2;
        num2 = (i & 32) != 0 ? null : num2;
        str2 = (i & 64) != 0 ? null : str2;
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = l;
        this.LJ = l2;
        this.LJFF = num2;
        this.LJI = str2;
    }
}
