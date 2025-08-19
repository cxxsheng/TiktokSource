package com.ss.android.ugc.aweme.shortvideo.chapter;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ChapterLaunchConfig {
    public final List<ChapterInfo> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final Integer LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChapterLaunchConfig)) {
            return false;
        }
        ChapterLaunchConfig chapterLaunchConfig = (ChapterLaunchConfig) obj;
        return Intrinsics.areEqual(this.LIZ, chapterLaunchConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, chapterLaunchConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, chapterLaunchConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, chapterLaunchConfig.LIZLLL) && this.LJ == chapterLaunchConfig.LJ && Intrinsics.areEqual(this.LJFF, chapterLaunchConfig.LJFF) && Intrinsics.areEqual(this.LJI, chapterLaunchConfig.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Integer num = this.LJFF;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterLaunchConfig(chapterList=");
        sb.append(this.LIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", chapterAbstract=");
        sb.append(this.LIZLLL);
        sb.append(", isSmart=");
        sb.append(this.LJ);
        sb.append(", isReEdit=");
        sb.append(this.LJFF);
        sb.append(", chapterSource=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getChapterAbstract() {
        return this.LIZLLL;
    }

    public final List<ChapterInfo> getChapterList() {
        return this.LIZ;
    }

    public final String getEnterFrom() {
        return this.LIZJ;
    }

    public final String getShootWay() {
        return this.LIZIZ;
    }

    public final boolean isSmart() {
        return this.LJ;
    }

    public ChapterLaunchConfig(List<ChapterInfo> chapterList, String shootWay, String enterFrom, String str, boolean z, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(chapterList, "chapterList");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = chapterList;
        this.LIZIZ = shootWay;
        this.LIZJ = enterFrom;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = num;
        this.LJI = str2;
    }
}
