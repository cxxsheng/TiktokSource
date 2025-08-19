package com.ss.android.ugc.aweme.ad.widget;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadStage;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdViewsPreloadAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import kotlin.collections.ArraysKt___ArraysKt;

/* loaded from: classes40.dex */
public final class FeedTopAdAppComplianceWidgetPreloadProvider implements IAdPreloadViewProvider {
    public static final int[] LIZ = {0, 3, 4};
    public static volatile FeedTopAdAppComplianceWidgetPreloadProvider LIZIZ;

    public static FeedTopAdAppComplianceWidgetPreloadProvider LIZJ() {
        if (LIZIZ == null) {
            synchronized (FeedTopAdAppComplianceWidgetPreloadProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedTopAdAppComplianceWidgetPreloadProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final String tag() {
        return "FeedAd_FeedTopAdAppComplianceWidget";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final AdViewPreloadStage stage() {
        return AdViewPreloadStage.STAGE_BIND;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        PkgInfos pkgInfos;
        if (!EnableFeedAdViewsPreloadAB.LIZ() || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) == null) {
            return false;
        }
        if (!ArraysKt___ArraysKt.contains(LIZ, pkgInfos.getShowType())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final int[] LIZIZ(Aweme aweme) {
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        PkgInfos pkgInfos;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null) {
            numValueOf = Integer.valueOf(pkgInfos.getShowType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 3) {
                return new int[]{R.layout.__res_0x7f0d1f87};
            }
            if (numValueOf.intValue() == 4) {
                return new int[]{R.layout.__res_0x7f0d1f88};
            }
        }
        return new int[]{R.layout.__res_0x7f0d1f72};
    }
}
