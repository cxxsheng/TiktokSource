package com.ss.android.ugc.aweme.ad.feed.bottombar;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.IAdQuickModuleViewProvider;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdBottomSearchBarOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* loaded from: classes36.dex */
public final class FeedBottomBarModuleViewProvider implements IAdQuickModuleViewProvider {
    public static volatile FeedBottomBarModuleViewProvider LIZ;

    public static FeedBottomBarModuleViewProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedBottomBarModuleViewProvider.class) {
                if (LIZ == null) {
                    LIZ = new FeedBottomBarModuleViewProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdQuickModuleViewProvider
    public final int layoutId() {
        return R.layout.__res_0x7f0d07c2;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdQuickModuleViewProvider
    public final boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (((Number) EnableFeedAdBottomSearchBarOpt.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        if (!CommonAdDataBaseUtils.LJLIL(aweme) && (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getSearchAfterPushingEnable() != 1)) {
            return false;
        }
        return true;
    }
}
