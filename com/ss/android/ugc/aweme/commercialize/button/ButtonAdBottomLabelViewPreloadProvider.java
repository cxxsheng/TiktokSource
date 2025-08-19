package com.ss.android.ugc.aweme.commercialize.button;

import X.C14IO;
import X.C193E;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadStage;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdViewsPreloadAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ButtonAdBottomLabelViewPreloadProvider implements IAdPreloadViewProvider {
    public static volatile ButtonAdBottomLabelViewPreloadProvider LIZ;

    public static ButtonAdBottomLabelViewPreloadProvider LIZJ() {
        if (LIZ == null) {
            synchronized (ButtonAdBottomLabelViewPreloadProvider.class) {
                if (LIZ == null) {
                    LIZ = new ButtonAdBottomLabelViewPreloadProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final int[] LIZIZ(Aweme aweme) {
        return new int[]{R.layout.__res_0x7f0d095e};
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final String tag() {
        return "FeedAd_ButtonAdBottomLabelView";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final AdViewPreloadStage stage() {
        return AdViewPreloadStage.STAGE_BIND;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final boolean LIZ(Aweme aweme) {
        boolean zAreEqual;
        if (!EnableFeedAdViewsPreloadAB.LIZ()) {
            return false;
        }
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                zAreEqual = Intrinsics.areEqual(awemeRawAdLIZIZ.getShouldMigrateNative(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                C14IO.LIZ.getClass();
                if (C14IO.LIZ(aweme)) {
                    return false;
                }
            }
            if (aweme != null && AwemeRawAdExtensions.LJIIL(aweme)) {
                return false;
            }
        }
        if (!C193E.LIZIZ(aweme) && (aweme == null || !AwemeRawAdExtensions.LJIILLIIL(aweme))) {
            return false;
        }
        return true;
    }
}
