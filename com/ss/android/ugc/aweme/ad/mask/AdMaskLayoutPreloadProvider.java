package com.ss.android.ugc.aweme.ad.mask;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadStage;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdViewsPreloadAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* loaded from: classes40.dex */
public final class AdMaskLayoutPreloadProvider implements IAdPreloadViewProvider {
    public static volatile AdMaskLayoutPreloadProvider LIZ;

    public static AdMaskLayoutPreloadProvider LIZJ() {
        if (LIZ == null) {
            synchronized (AdMaskLayoutPreloadProvider.class) {
                if (LIZ == null) {
                    LIZ = new AdMaskLayoutPreloadProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final int[] LIZIZ(Aweme aweme) {
        return new int[]{R.layout.__res_0x7f0d1e00};
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final String tag() {
        return "FeedAd_AdMaskManager";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final AdViewPreloadStage stage() {
        return AdViewPreloadStage.STAGE_BIND;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final boolean LIZ(Aweme aweme) {
        if (!EnableFeedAdViewsPreloadAB.LIZ() || aweme == null || !aweme.isAd() || AwemeRawAdExtensions.LIZIZ(aweme) == null || aweme == null || AwemeRawAdExtensions.LJIILL(aweme)) {
            return false;
        }
        return true;
    }
}
