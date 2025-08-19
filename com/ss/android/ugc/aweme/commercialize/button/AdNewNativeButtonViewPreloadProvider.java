package com.ss.android.ugc.aweme.commercialize.button;

import X.C14IO;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadStage;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdViewsPreloadAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdNewNativeButtonViewPreloadProvider implements IAdPreloadViewProvider {
    public static volatile AdNewNativeButtonViewPreloadProvider LIZ;

    public static AdNewNativeButtonViewPreloadProvider LIZJ() {
        if (LIZ == null) {
            synchronized (AdNewNativeButtonViewPreloadProvider.class) {
                if (LIZ == null) {
                    LIZ = new AdNewNativeButtonViewPreloadProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final int[] LIZIZ(Aweme aweme) {
        return new int[]{R.layout.__res_0x7f0d01c1};
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final String tag() {
        return "FeedAd_NativeNewButton";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final AdViewPreloadStage stage() {
        return AdViewPreloadStage.STAGE_BIND;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider
    public final boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!EnableFeedAdViewsPreloadAB.LIZ() || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !Intrinsics.areEqual(awemeRawAdLIZIZ.getShouldMigrateNative(), Boolean.TRUE)) {
            return false;
        }
        C14IO.LIZ.getClass();
        if (!C14IO.LIZ(aweme)) {
            return false;
        }
        return true;
    }
}
