package com.ss.android.ugc.aweme.commercialize.views;

import X.C1340550ksc;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadStage;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdViewsPreloadAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;

/* loaded from: classes40.dex */
public final class AnchorLightWebPageViewPreloadProvider implements IAdPreloadViewProvider {
    public static volatile AnchorLightWebPageViewPreloadProvider LIZ;

    public static AnchorLightWebPageViewPreloadProvider LIZJ() {
        if (LIZ == null) {
            synchronized (AnchorLightWebPageViewPreloadProvider.class) {
                if (LIZ == null) {
                    LIZ = new AnchorLightWebPageViewPreloadProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final int[] LIZIZ(Aweme aweme) {
        return new int[]{R.layout.__res_0x7f0d1d96};
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final String tag() {
        return "FeedAd_AnchorLightWebPageView";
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
        C1340550ksc.LIZ.getClass();
        String strLJFF = C1340550ksc.LJFF(aweme);
        if (strLJFF == null || !StringUtilsKt.isNonNullOrEmpty(strLJFF)) {
            return false;
        }
        return true;
    }
}
