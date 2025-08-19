package com.ss.android.ugc.aweme.album.ilasdk;

import X.C1776050wD2;
import X.C1868270ybm;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Scan;
import com.bytedance.ilasdk.jni.Search;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.settings.AlbumOptiScan;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class ILAScanRepo {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(81));

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static Integer LIZ() {
        if (LIZIZ().contains("key_all_asset_size")) {
            int i = LIZIZ().getInt("key_all_asset_size", -1);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getAllAssetCounts] count: ");
            sb.append(i);
            c1868270ybm.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb));
            return Integer.valueOf(i);
        }
        return null;
    }

    public static boolean LJFF() {
        boolean z = LIZIZ().getBoolean("key_album_search_bar_show", false);
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAlbumSearchBarShow] value: ");
        sb.append(z);
        c1868270ybm.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb));
        return z;
    }

    public static double LIZLLL() {
        if (LIZIZ().contains("key_scan_coverage")) {
            double d = LIZIZ().getDouble("key_scan_coverage", 0.0d);
            if (!Double.isNaN(d) && !Double.isInfinite(d)) {
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[getScanCoverage] coverage:");
                sb.append(d);
                c1868270ybm.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb));
                return d;
            }
        }
        ILASDKInitializer.LIZ.getClass();
        if (ILASDKInitializer.LIZIZ) {
            ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
            iLASDKImpl.getClass();
            double dLJIIJ = iLASDKImpl.LJIIJ();
            if (!Double.isNaN(dLJIIJ) && !Double.isInfinite(dLJIIJ)) {
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[getScanCoverage] from ilasdk coverage:");
                sb2.append(dLJIIJ);
                c1868270ybm2.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb2));
                LIZIZ().storeDouble("key_scan_coverage", dLJIIJ);
                return dLJIIJ;
            }
        }
        C1868270ybm.LIZJ.LJIIJJI("ila_scan_repo", "[getScanCoverage] from fallback coverage 0!");
        return 0.0d;
    }

    public static int LJ() {
        if (LIZIZ().contains("key_search_scan_count")) {
            int i = LIZIZ().getInt("key_search_scan_count", 0);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[querySearchScanCount] from keva scan count: ");
            sb.append(i);
            c1868270ybm.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb));
            return i;
        }
        ILASDKInitializer.LIZ.getClass();
        if (ILASDKInitializer.LIZIZ) {
            C1776050wD2.LIZ.getClass();
            Search search = ILASDKImpl.LJIIIZ;
            if (search != null) {
                int iQueryScanCount = search.QueryScanCount();
                if (iQueryScanCount > 0) {
                    LIZIZ().storeInt("key_search_scan_count", iQueryScanCount);
                }
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[querySearchScanCount] from api scan count: ");
                sb2.append(iQueryScanCount);
                c1868270ybm2.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb2));
                return iQueryScanCount;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        C1868270ybm.LIZJ.LJIIJJI("ila_scan_repo", "[querySearchScanCount] from fallback scan count: 0!");
        return 0;
    }

    public static void LJI() {
        boolean z;
        if (AlbumSearchConfig.LIZ().LJ() <= 0 && !AlbumOptiScan.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[StoreScanAssetCounts] can't query scan count ");
            sb.append(AlbumSearchConfig.LIZ().LJ());
            sb.append(" <= 0 !");
            c1868270ybm.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb));
            return;
        }
        C1776050wD2.LIZ.getClass();
        Scan scan = ILASDKImpl.LJIIIIZZ;
        if (scan != null) {
            int iQueryScanAssetsNum = scan.QueryScanAssetsNum();
            C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[StoreScanAssetCounts] scan count: ");
            sb2.append(iQueryScanAssetsNum);
            c1868270ybm2.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb2));
            if (iQueryScanAssetsNum > 0) {
                LIZIZ().storeInt("key_scan_asset_count", iQueryScanAssetsNum);
                return;
            }
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static void LJIIIIZZ() {
        ILASDKInitializer.LIZ.getClass();
        if (ILASDKInitializer.LIZIZ) {
            C1776050wD2.LIZ.getClass();
            Search search = ILASDKImpl.LJIIIZ;
            if (search != null) {
                int iQueryScanCount = search.QueryScanCount();
                if (iQueryScanCount > 0) {
                    LIZIZ().storeInt("key_search_scan_count", iQueryScanCount);
                }
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[StoreSearchScanCount] scan count: ");
                sb.append(iQueryScanCount);
                c1868270ybm.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb));
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
    }

    public static int LIZJ() {
        if (LIZIZ().contains("key_scan_asset_count")) {
            int i = LIZIZ().getInt("key_scan_asset_count", 0);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getScanAssetCounts] scan count: ");
            sb.append(i);
            c1868270ybm.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb));
            return i;
        }
        ILASDKInitializer.LIZ.getClass();
        if (ILASDKInitializer.LIZIZ && (AlbumSearchConfig.LIZ().LJ() > 0 || AlbumOptiScan.LIZ())) {
            C1776050wD2.LIZ.getClass();
            Scan scan = ILASDKImpl.LJIIIIZZ;
            if (scan != null) {
                int iQueryScanAssetsNum = scan.QueryScanAssetsNum();
                if (iQueryScanAssetsNum > 0) {
                    LIZIZ().storeInt("key_scan_asset_count", iQueryScanAssetsNum);
                }
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[getScanAssetCounts] scan count: ");
                sb2.append(iQueryScanAssetsNum);
                c1868270ybm2.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb2));
                return iQueryScanAssetsNum;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        C1868270ybm.LIZJ.LJIIJJI("ila_scan_repo", "[getScanAssetCounts] from fallback scan count: 0!");
        return 0;
    }

    public static void LJII(double d) {
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[storeScanCoverage] coverage:");
        sb.append(d);
        c1868270ybm.LJIIJJI("ila_scan_repo", StringBuilderCache.release(sb));
        if (!Double.isNaN(d) && !Double.isInfinite(d) && d > 0.0d) {
            LIZIZ().storeDouble("key_scan_coverage", d);
        }
    }
}
