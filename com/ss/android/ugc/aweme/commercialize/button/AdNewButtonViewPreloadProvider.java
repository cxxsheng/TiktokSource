package com.ss.android.ugc.aweme.commercialize.button;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadStage;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdViewsPreloadAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes40.dex */
public final class AdNewButtonViewPreloadProvider implements IAdPreloadViewProvider {
    public static volatile AdNewButtonViewPreloadProvider LIZ;

    public static AdNewButtonViewPreloadProvider LIZJ() {
        if (LIZ == null) {
            synchronized (AdNewButtonViewPreloadProvider.class) {
                if (LIZ == null) {
                    LIZ = new AdNewButtonViewPreloadProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final int[] LIZIZ(Aweme aweme) {
        return new int[]{R.layout.__res_0x7f0d1eca};
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final String tag() {
        return "FeedAd_AdNewButton";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final AdViewPreloadStage stage() {
        return AdViewPreloadStage.STAGE_BIND;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final boolean LIZ(Aweme aweme) {
        if (!EnableFeedAdViewsPreloadAB.LIZ()) {
            return false;
        }
        return AdDataUtilsServiceImpl.LJJ().LJFF(aweme);
    }
}
