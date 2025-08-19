package com.ss.android.ugc.aweme.ad.container.bottomsheet;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadStage;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdViewsPreloadAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* loaded from: classes40.dex */
public final class QponPopUpViewPreloadProvider implements IAdPreloadViewProvider {
    public static volatile QponPopUpViewPreloadProvider LIZ;

    public static QponPopUpViewPreloadProvider LIZJ() {
        if (LIZ == null) {
            synchronized (QponPopUpViewPreloadProvider.class) {
                if (LIZ == null) {
                    LIZ = new QponPopUpViewPreloadProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final String tag() {
        return "FeedAd_QponPopUpView";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final AdViewPreloadStage stage() {
        return AdViewPreloadStage.STAGE_BIND;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final int[] LIZIZ(Aweme aweme) {
        return new int[]{R.layout.__res_0x7f0d2c2d, R.layout.__res_0x7f0d2c2c};
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String qponLightUrl;
        if (!EnableFeedAdViewsPreloadAB.LIZ() || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        String qponLandingLightUrl = awemeRawAdLIZIZ.getQponLandingLightUrl();
        if ((qponLandingLightUrl == null || qponLandingLightUrl.length() <= 0) && ((qponLightUrl = awemeRawAdLIZIZ.getQponLightUrl()) == null || qponLightUrl.length() <= 0)) {
            return false;
        }
        return true;
    }
}
