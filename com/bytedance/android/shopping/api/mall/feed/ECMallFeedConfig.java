package com.bytedance.android.shopping.api.mall.feed;

import X.C360620DyD;
import X.C361430DzW;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallFeedConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;
    public final ECMallFeedApiCacheConfig LJ;
    public final ECMallFeedImagePrefetchConfig LJFF;
    public final C361430DzW LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final C360620DyD LJIIIZ;
    public final Map<String, Object> LJIIJ;
    public final String LJIIJJI;

    public ECMallFeedConfig() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECMallFeedConfig)) {
            return false;
        }
        ECMallFeedConfig eCMallFeedConfig = (ECMallFeedConfig) obj;
        return Intrinsics.areEqual(this.LIZ, eCMallFeedConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCMallFeedConfig.LIZIZ) && this.LIZJ == eCMallFeedConfig.LIZJ && Intrinsics.areEqual(this.LIZLLL, eCMallFeedConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, eCMallFeedConfig.LJ) && Intrinsics.areEqual(this.LJFF, eCMallFeedConfig.LJFF) && Intrinsics.areEqual(this.LJI, eCMallFeedConfig.LJI) && Intrinsics.areEqual(this.LJII, eCMallFeedConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, eCMallFeedConfig.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, eCMallFeedConfig.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, eCMallFeedConfig.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, eCMallFeedConfig.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ECMallFeedApiCacheConfig eCMallFeedApiCacheConfig = this.LJ;
        int iHashCode4 = (iHashCode3 + (eCMallFeedApiCacheConfig == null ? 0 : eCMallFeedApiCacheConfig.hashCode())) * 31;
        ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig = this.LJFF;
        int iHashCode5 = (iHashCode4 + (eCMallFeedImagePrefetchConfig == null ? 0 : eCMallFeedImagePrefetchConfig.hashCode())) * 31;
        C361430DzW c361430DzW = this.LJI;
        int iHashCode6 = (iHashCode5 + (c361430DzW == null ? 0 : c361430DzW.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C360620DyD c360620DyD = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (c360620DyD == null ? 0 : c360620DyD.hashCode())) * 31;
        Map<String, Object> map = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "ECMallFeedConfig(pageName=" + this.LIZ + ", title=" + this.LIZIZ + ", initImmediately=" + this.LIZJ + ", triggerLoadMoreThreshold=" + this.LIZLLL + ", apiCacheConfig=" + this.LJ + ", imagePrefetchConfig=" + this.LJFF + ", titleUi=" + this.LJI + ", bundleConfigUrl=" + this.LJII + ", pageCardUrl=" + this.LJIIIIZZ + ", stickyConfig=" + this.LJIIIZ + ", logExtra=" + this.LJIIJ + ", fetchId=" + this.LJIIJJI + ')';
    }

    public ECMallFeedConfig(String pageName, String str, Integer num, ECMallFeedApiCacheConfig eCMallFeedApiCacheConfig, ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig, C361430DzW c361430DzW, C360620DyD c360620DyD, Map map, String str2, int i) {
        str = (i & 2) != 0 ? null : str;
        num = (i & 8) != 0 ? null : num;
        eCMallFeedApiCacheConfig = (i & 16) != 0 ? null : eCMallFeedApiCacheConfig;
        eCMallFeedImagePrefetchConfig = (i & 32) != 0 ? null : eCMallFeedImagePrefetchConfig;
        c361430DzW = (i & 64) != 0 ? null : c361430DzW;
        c360620DyD = (i & 512) != 0 ? null : c360620DyD;
        map = (i & 1024) != 0 ? null : map;
        str2 = (i & 2048) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = pageName;
        this.LIZIZ = str;
        this.LIZJ = false;
        this.LIZLLL = num;
        this.LJ = eCMallFeedApiCacheConfig;
        this.LJFF = eCMallFeedImagePrefetchConfig;
        this.LJI = c361430DzW;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = c360620DyD;
        this.LJIIJ = map;
        this.LJIIJJI = str2;
    }
}
