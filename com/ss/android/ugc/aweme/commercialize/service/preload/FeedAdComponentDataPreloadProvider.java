package com.ss.android.ugc.aweme.commercialize.service.preload;

import X.C14SA;
import X.C1550810qLk;
import X.C19522411Jj;
import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.downloadlib.addownload.compliance.OriginUrlCache;
import com.ss.android.ugc.aweme.commercialize.ab.EnableLokiRegionCacheAB;
import com.ss.android.ugc.aweme.commercialize.ab.FeedAdLynxRenderStrategyAB;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadState;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.FeedAdHybridDataPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.experiment.EnableAdViewsPreloadAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedAdComponentDataPreloadProvider implements IFeedAdComponentPreloadProvider {
    public static volatile FeedAdComponentDataPreloadProvider LIZIZ;
    public FeedAdComponentPreloadState LIZ = FeedAdComponentPreloadState.IDLE;

    public static FeedAdComponentDataPreloadProvider LIZLLL() {
        if (LIZIZ == null) {
            synchronized (FeedAdComponentDataPreloadProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdComponentDataPreloadProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final FeedAdComponentPreloadState state() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final long LIZJ() {
        return FeedAdComponentPreloadDelay.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final C19522411Jj condition() {
        return FeedAdComponentPreloadProviderAB.LIZ((((Number) FeedAdComponentPreloadProviderAB.LIZIZ.getValue()).intValue() >>> 8) & 15);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZIZ(FeedAdComponentPreloadState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void release(Context context) {
        FeedAdHybridDataPreloadServiceImpl.LJIILIIL().release();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZ(Context context, Aweme aweme, boolean z) {
        C1550810qLk.LIZ("", FeedAdLynxOptScene.AD_BUTTON);
        FeedAdLynxRenderStrategyAB.LIZ(18, 4);
        C14SA.LIZ();
        Keva.getRepo("ad_share_panel_dislike");
        CommercializeFeedServiceImpl.LJJJJZI().LJII(context);
        OriginUrlCache.getInstance().getNewUrl("");
        ((Number) EnableAdViewsPreloadAB.LIZ.getValue()).intValue();
        EnableLokiRegionCacheAB.LIZ(AFLambdaS342S0000000_44.get$arr$(337));
        if (aweme != null) {
            IFeedAdHybridDataPreloadService iFeedAdHybridDataPreloadServiceLJIILIIL = FeedAdHybridDataPreloadServiceImpl.LJIILIIL();
            iFeedAdHybridDataPreloadServiceLJIILIIL.LJIIJ(aweme);
            iFeedAdHybridDataPreloadServiceLJIILIIL.LJ(context, aweme);
            iFeedAdHybridDataPreloadServiceLJIILIIL.LIZJ(aweme);
            iFeedAdHybridDataPreloadServiceLJIILIIL.LIZ(context, aweme);
            iFeedAdHybridDataPreloadServiceLJIILIIL.LIZLLL(aweme);
            iFeedAdHybridDataPreloadServiceLJIILIIL.LJIIIIZZ(context, aweme);
            iFeedAdHybridDataPreloadServiceLJIILIIL.LJFF(aweme);
            iFeedAdHybridDataPreloadServiceLJIILIIL.LJIIIZ(context, aweme);
        }
    }
}
