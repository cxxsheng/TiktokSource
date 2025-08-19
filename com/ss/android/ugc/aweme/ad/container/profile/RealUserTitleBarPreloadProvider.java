package com.ss.android.ugc.aweme.ad.container.profile;

import X.InterfaceC2264051Dcm;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadStage;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdViewsPreloadAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.service.ProfileDependentComponentImpl;

/* loaded from: classes40.dex */
public final class RealUserTitleBarPreloadProvider implements IAdPreloadViewProvider {
    public static volatile RealUserTitleBarPreloadProvider LIZ;

    public static RealUserTitleBarPreloadProvider LIZJ() {
        if (LIZ == null) {
            synchronized (RealUserTitleBarPreloadProvider.class) {
                if (LIZ == null) {
                    LIZ = new RealUserTitleBarPreloadProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final int[] LIZIZ(Aweme aweme) {
        return new int[]{R.layout.__res_0x7f0d2c3a};
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final String tag() {
        return "FeedAd_RealUserTitleBar";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final AdViewPreloadStage stage() {
        return AdViewPreloadStage.STAGE_BIND;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final boolean LIZ(Aweme aweme) {
        InterfaceC2264051Dcm interfaceC2264051DcmLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        if (!EnableFeedAdViewsPreloadAB.LIZ() || (interfaceC2264051DcmLIZIZ = ProfileDependentComponentImpl.LJIJ().LIZIZ()) == null || !interfaceC2264051DcmLIZIZ.LIZ(aweme) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getRealUserProfileAdType() <= 0) {
            return false;
        }
        return true;
    }
}
