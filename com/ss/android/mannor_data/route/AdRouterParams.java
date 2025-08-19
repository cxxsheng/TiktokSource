package com.ss.android.mannor_data.route;

import X.C0US2;
import X.C0US3;
import X.C0UTV;
import X.C1554590qRq;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdRouterParams {
    public final CommonData LIZ;
    public final WebUrlData LIZIZ;
    public final C0US2 LIZJ;
    public final DownloadData LIZLLL;
    public final LynxData LJ;
    public final Map<String, Object> LJFF;

    public AdRouterParams() {
        this(null);
    }

    public static final class CommonData {
        public long LIZ;
        public long LIZIZ;
        public String LIZJ;
        public final long LIZLLL;
        public String LJ;
        public final int LJFF;
        public final int LJI;
        public final boolean LJII;
        public final String LJIIIIZZ;
        public final boolean LJIIIZ;
        public final int LJIIJ;
        public final int LJIIJJI;

        public CommonData() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CommonData)) {
                return false;
            }
            CommonData commonData = (CommonData) obj;
            return this.LIZ == commonData.LIZ && this.LIZIZ == commonData.LIZIZ && Intrinsics.areEqual(this.LIZJ, commonData.LIZJ) && this.LIZLLL == commonData.LIZLLL && Intrinsics.areEqual(this.LJ, commonData.LJ) && this.LJFF == commonData.LJFF && this.LJI == commonData.LJI && this.LJII == commonData.LJII && Intrinsics.areEqual(this.LJIIIIZZ, commonData.LJIIIIZZ) && this.LJIIIZ == commonData.LJIIIZ && this.LJIIJ == commonData.LJIIJ && this.LJIIJJI == commonData.LJIIJJI;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int hashCode() {
            long j = this.LIZ;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            long j2 = this.LIZIZ;
            int iHashCode = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
            long j3 = this.LIZLLL;
            int iHashCode2 = (((((((iHashCode + ((int) ((j3 >>> 32) ^ j3))) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31;
            boolean z = this.LJII;
            int i2 = z;
            if (z != 0) {
                i2 = 1;
            }
            int i3 = (iHashCode2 + i2) * 31;
            String str = this.LJIIIIZZ;
            return ((((((i3 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJIIIZ ? 1 : 0)) * 31) + this.LJIIJ) * 31) + this.LJIIJJI;
        }

        public final String toString() {
            return "CommonData(creativeId=" + this.LIZ + ", adId=" + this.LIZIZ + ", logExtra=" + this.LIZJ + ", groupId=" + this.LIZLLL + ", adType=" + this.LJ + ", adSystemOrigin=" + this.LJFF + ", clickFrom=" + this.LJI + ", feedClickToProfile=" + this.LJII + ", enterMethod=" + ((Object) this.LJIIIIZZ) + ", smoothScroll=" + this.LJIIIZ + ", splashSlideAnimType=" + this.LJIIJ + ", outAnimType=" + this.LJIIJJI + ')';
        }

        public final long getAdId() {
            return this.LIZIZ;
        }

        public final String getAdType() {
            return this.LJ;
        }

        public final long getCreativeId() {
            return this.LIZ;
        }

        public final String getLogExtra() {
            return this.LIZJ;
        }

        public final int getOutAnimType() {
            return this.LJIIJJI;
        }

        public final int getSplashSlideAnimType() {
            return this.LJIIJ;
        }

        public CommonData(int i) {
            this.LIZ = 0L;
            this.LIZIZ = 0L;
            this.LIZJ = "";
            this.LIZLLL = 0L;
            this.LJ = "";
            this.LJFF = 0;
            this.LJI = 0;
            this.LJII = false;
            this.LJIIIIZZ = null;
            this.LJIIIZ = true;
            this.LJIIJ = 0;
            this.LJIIJJI = 0;
        }
    }

    public static final class DownloadData {
        public String LIZ;
        public String LIZIZ;
        public final String LIZJ;
        public final boolean LIZLLL;
        public final boolean LJ;
        public String LJFF;
        public String LJI;
        public int LJII;
        public final int LJIIIIZZ;
        public final boolean LJIIIZ;
        public final String LJIIJ;
        public final String LJIIJJI;
        public final String LJIIL;
        public final String LJIILIIL;
        public final String LJIILJJIL;
        public final String LJIILL;
        public final String LJIILLIIL;

        public DownloadData() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadData)) {
                return false;
            }
            DownloadData downloadData = (DownloadData) obj;
            return Intrinsics.areEqual(this.LIZ, downloadData.LIZ) && Intrinsics.areEqual(this.LIZIZ, downloadData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, downloadData.LIZJ) && this.LIZLLL == downloadData.LIZLLL && this.LJ == downloadData.LJ && Intrinsics.areEqual(this.LJFF, downloadData.LJFF) && Intrinsics.areEqual(this.LJI, downloadData.LJI) && this.LJII == downloadData.LJII && this.LJIIIIZZ == downloadData.LJIIIIZZ && this.LJIIIZ == downloadData.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, downloadData.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, downloadData.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, downloadData.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, downloadData.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, downloadData.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, downloadData.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, downloadData.LJIILLIIL);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int hashCode() {
            int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
            boolean z = this.LIZLLL;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (iHashCode + i) * 31;
            boolean z2 = this.LJ;
            int i3 = z2;
            if (z2 != 0) {
                i3 = 1;
            }
            int iHashCode2 = (((((((((((((((((i2 + i3) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1 : 0)) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31;
            String str = this.LJIILIIL;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.LJIILJJIL;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.LJIILL;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.LJIILLIIL;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        public final String toString() {
            return "DownloadData(downloadUrl=" + this.LIZ + ", packageName=" + this.LIZIZ + ", quickAppUrl=" + this.LIZJ + ", disableDownloadingDialog=" + this.LIZLLL + ", isFromAppAd=" + this.LJ + ", appName=" + this.LJFF + ", appIcon=" + this.LJI + ", downloadMode=" + this.LJII + ", linkMode=" + this.LJIIIIZZ + ", isSupportMultiple=" + this.LJIIIZ + ", webUrl=" + this.LJIIJ + ", webTitle=" + this.LJIIJJI + ", openUrl=" + this.LJIIL + ", complianceData=" + ((Object) this.LJIILIIL) + ", nonAdDownloadUrl=" + ((Object) this.LJIILJJIL) + ", bizId=" + ((Object) this.LJIILL) + ", appAdEventTag=" + ((Object) this.LJIILLIIL) + ')';
        }

        public final String getAppAdEventTag() {
            return this.LJIILLIIL;
        }

        public final String getAppIcon() {
            return this.LJI;
        }

        public final String getAppName() {
            return this.LJFF;
        }

        public final String getDownloadUrl() {
            return this.LIZ;
        }

        public final String getPackageName() {
            return this.LIZIZ;
        }

        public DownloadData(int i) {
            this.LIZ = "";
            this.LIZIZ = "";
            this.LIZJ = "";
            this.LIZLLL = false;
            this.LJ = false;
            this.LJFF = "";
            this.LJI = "";
            this.LJII = 0;
            this.LJIIIIZZ = 0;
            this.LJIIIZ = false;
            this.LJIIJ = "";
            this.LJIIJJI = "";
            this.LJIIL = "";
            this.LJIILIIL = null;
            this.LJIILJJIL = null;
            this.LJIILL = null;
            this.LJIILLIIL = null;
        }
    }

    public static final class LynxData {
        public final boolean LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public final List<String> LJFF;

        public LynxData() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LynxData)) {
                return false;
            }
            LynxData lynxData = (LynxData) obj;
            return this.LIZ == lynxData.LIZ && Intrinsics.areEqual(this.LIZIZ, lynxData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, lynxData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, lynxData.LIZLLL) && Intrinsics.areEqual(this.LJ, lynxData.LJ) && Intrinsics.areEqual(this.LJFF, lynxData.LJFF);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v19 */
        /* JADX WARN: Type inference failed for: r0v20 */
        public final int hashCode() {
            boolean z = this.LIZ;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            String str = this.LIZIZ;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.LIZJ;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.LIZLLL;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.LJ;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<String> list = this.LJFF;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxData(forbiddenOpenLynx=");
            sb.append(this.LIZ);
            sb.append(", lynxSchema=");
            sb.append((Object) this.LIZIZ);
            sb.append(", nativeSiteAdInfo=");
            sb.append((Object) this.LIZJ);
            sb.append(", siteId=");
            sb.append((Object) this.LIZLLL);
            sb.append(", appData=");
            sb.append((Object) this.LJ);
            sb.append(", geckoChannel=");
            sb.append(this.LJFF);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAppData() {
            return this.LJ;
        }

        public final List<String> getGeckoChannel() {
            return this.LJFF;
        }

        public final String getLynxSchema() {
            return this.LIZIZ;
        }

        public final String getNativeSiteAdInfo() {
            return this.LIZJ;
        }

        public final String getSiteId() {
            return this.LIZLLL;
        }

        public LynxData(int i) {
            this.LIZ = false;
            this.LIZIZ = null;
            this.LIZJ = null;
            this.LIZLLL = null;
            this.LJ = null;
            this.LJFF = null;
        }
    }

    public static final class WebUrlData {
        public String LIZ;
        public String LIZIZ;
        public final boolean LIZJ;
        public final Map<String, String> LIZLLL;
        public final boolean LJ;
        public final boolean LJFF;
        public final Integer LJI;
        public final boolean LJII;
        public final int LJIIIIZZ;
        public final int LJIIIZ;
        public final int LJIIJ;
        public final int LJIIJJI;
        public final boolean LJIIL;
        public final boolean LJIILIIL;
        public final String LJIILJJIL;
        public final long LJIILL;
        public final boolean LJIILLIIL;
        public final String LJIIZILJ;

        public WebUrlData() {
            this(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WebUrlData)) {
                return false;
            }
            WebUrlData webUrlData = (WebUrlData) obj;
            return Intrinsics.areEqual(this.LIZ, webUrlData.LIZ) && Intrinsics.areEqual(this.LIZIZ, webUrlData.LIZIZ) && this.LIZJ == webUrlData.LIZJ && Intrinsics.areEqual(this.LIZLLL, webUrlData.LIZLLL) && this.LJ == webUrlData.LJ && this.LJFF == webUrlData.LJFF && Intrinsics.areEqual(this.LJI, webUrlData.LJI) && this.LJII == webUrlData.LJII && this.LJIIIIZZ == webUrlData.LJIIIIZZ && this.LJIIIZ == webUrlData.LJIIIZ && this.LJIIJ == webUrlData.LJIIJ && this.LJIIJJI == webUrlData.LJIIJJI && this.LJIIL == webUrlData.LJIIL && this.LJIILIIL == webUrlData.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, webUrlData.LJIILJJIL) && this.LJIILL == webUrlData.LJIILL && this.LJIILLIIL == webUrlData.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, webUrlData.LJIIZILJ);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int hashCode() {
            int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
            boolean z = this.LIZJ;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int iHashCode2 = (((iHashCode + i) * 31) + this.LIZLLL.hashCode()) * 31;
            boolean z2 = this.LJ;
            int i2 = z2;
            if (z2 != 0) {
                i2 = 1;
            }
            int i3 = (iHashCode2 + i2) * 31;
            boolean z3 = this.LJFF;
            int i4 = z3;
            if (z3 != 0) {
                i4 = 1;
            }
            int i5 = (i3 + i4) * 31;
            Integer num = this.LJI;
            int iHashCode3 = (i5 + (num == null ? 0 : num.hashCode())) * 31;
            boolean z4 = this.LJII;
            int i6 = z4;
            if (z4 != 0) {
                i6 = 1;
            }
            int i7 = (((((((((iHashCode3 + i6) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
            boolean z5 = this.LJIIL;
            int i8 = z5;
            if (z5 != 0) {
                i8 = 1;
            }
            int i9 = (i7 + i8) * 31;
            boolean z6 = this.LJIILIIL;
            int i10 = z6;
            if (z6 != 0) {
                i10 = 1;
            }
            int i11 = (i9 + i10) * 31;
            String str = this.LJIILJJIL;
            int iHashCode4 = str == null ? 0 : str.hashCode();
            long j = this.LJIILL;
            int i12 = (((((i11 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJIILLIIL ? 1 : 0)) * 31;
            String str2 = this.LJIIZILJ;
            return i12 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            return "WebUrlData(webUrl=" + this.LIZ + ", webTitle=" + this.LIZIZ + ", hideNavBar=" + this.LIZJ + ", queryParams=" + this.LIZLLL + ", useOrdinaryWeb=" + this.LJ + ", showReport=" + this.LJFF + ", backgroundColor=" + this.LJI + ", forbiddenJump=" + this.LJII + ", preloadWeb=" + this.LJIIIIZZ + ", useWebUrl=" + this.LJIIIZ + ", webType=" + this.LJIIJ + ", appAdFrom=" + this.LJIIJJI + ", customLandPage=" + this.LJIIL + ", shouldHandleAsWebTypeAd=" + this.LJIILIIL + ", profileClickFrom=" + ((Object) this.LJIILJJIL) + ", userClickTime=" + this.LJIILL + ", isFromLynxLandPage=" + this.LJIILLIIL + ", secondPagePreloadChannelName=" + ((Object) this.LJIIZILJ) + ')';
        }

        public final String getWebTitle() {
            return this.LIZIZ;
        }

        public final String getWebUrl() {
            return this.LIZ;
        }

        public WebUrlData(Object obj) {
            Map<String, String> queryParams = MapsKt__MapsKt.emptyMap();
            Intrinsics.checkNotNullParameter(queryParams, "queryParams");
            this.LIZ = "";
            this.LIZIZ = "";
            this.LIZJ = false;
            this.LIZLLL = queryParams;
            this.LJ = true;
            this.LJFF = false;
            this.LJI = null;
            this.LJII = true;
            this.LJIIIIZZ = 0;
            this.LJIIIZ = 0;
            this.LJIIJ = 0;
            this.LJIIJJI = 0;
            this.LJIIL = false;
            this.LJIILIIL = false;
            this.LJIILJJIL = null;
            this.LJIILL = 0L;
            this.LJIILLIIL = false;
            this.LJIIZILJ = null;
        }
    }

    public final CommonData getCommonData() {
        return this.LIZ;
    }

    public final DownloadData getDownloadData() {
        return this.LIZLLL;
    }

    public final LynxData getLynxData() {
        return this.LJ;
    }

    public final WebUrlData getWebUrlData() {
        return this.LIZIZ;
    }

    public AdRouterParams(Object obj) {
        CommonData commonData = new CommonData(0);
        WebUrlData webUrlData = new WebUrlData(null);
        C0US2 c0us2 = new C0US2(0);
        new C0UTV(0);
        new C0US3(0);
        DownloadData downloadData = new DownloadData(0);
        new C1554590qRq(0);
        LynxData lynxData = new LynxData(0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = commonData;
        this.LIZIZ = webUrlData;
        this.LIZJ = c0us2;
        this.LIZLLL = downloadData;
        this.LJ = lynxData;
        this.LJFF = linkedHashMap;
    }
}
