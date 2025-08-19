package com.ss.android.ugc.aweme.commercialize.service.preload;

import X.C19522411Jj;
import Y.AContinuationS295S0200000_1;
import android.app.Activity;
import android.content.Context;
import bolts.Task;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadState;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdComponentDependsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdComponentDependsService;
import com.ss.android.ugc.aweme.commercialize.service.RifleAdPreloadServiceImpl;
import com.ss.android.ugc.aweme.experiment.RifleServicePreloadDelayAB;
import com.ss.android.ugc.aweme.experiment.RifleServicePreloadTypeAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAdComponentServicePreloadProvider implements IFeedAdComponentPreloadProvider {
    public static volatile FeedAdComponentServicePreloadProvider LIZJ;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public FeedAdComponentPreloadState LIZIZ = FeedAdComponentPreloadState.IDLE;

    public static FeedAdComponentServicePreloadProvider LIZLLL() {
        if (LIZJ == null) {
            synchronized (FeedAdComponentServicePreloadProvider.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedAdComponentServicePreloadProvider();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final FeedAdComponentPreloadState state() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final long LIZJ() {
        return FeedAdComponentPreloadDelay.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final C19522411Jj condition() {
        return FeedAdComponentPreloadProviderAB.LIZ(((Number) FeedAdComponentPreloadProviderAB.LIZIZ.getValue()).intValue() & 15);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZIZ(FeedAdComponentPreloadState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZIZ = state;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void release(Context context) {
        RifleAdPreloadServiceImpl.LJ().unbind();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZ(Context context, Aweme aweme, boolean z) {
        IFeedAdComponentDependsService iFeedAdComponentDependsServiceLIZIZ;
        Activity activity;
        if (!this.LIZ.get() && aweme != null && aweme.isAd()) {
            Lazy lazy = RifleServicePreloadTypeAB.LIZ;
            if ((((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) && (context instanceof Activity) && (activity = (Activity) context) != null) {
                Task.delay(((Number) RifleServicePreloadDelayAB.LIZ.getValue()).longValue()).continueWith(new AContinuationS295S0200000_1(this, activity, 0));
            }
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdComponentDependsService.class, false);
        if (serviceFromMap != null) {
            iFeedAdComponentDependsServiceLIZIZ = (IFeedAdComponentDependsService) serviceFromMap;
        } else {
            iFeedAdComponentDependsServiceLIZIZ = FeedAdComponentDependsServiceImpl.LIZIZ();
        }
        iFeedAdComponentDependsServiceLIZIZ.LIZ(context, aweme);
    }
}
