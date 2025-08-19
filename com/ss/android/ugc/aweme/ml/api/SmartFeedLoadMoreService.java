package com.ss.android.ugc.aweme.ml.api;

import X.C136C;
import X.C136F;
import X.InterfaceC1232230i3u;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class SmartFeedLoadMoreService implements ISmartFeedLoadMoreService {
    public static final C136F Companion = new Object() { // from class: X.136F
    };
    public static final boolean debug = MLConstants.debug;

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public abstract /* synthetic */ void checkAndInit();

    public abstract /* synthetic */ boolean enable();

    public abstract /* synthetic */ void ensureEvaluatorAvailable();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public abstract /* synthetic */ PreloadStrategyConfig getLoadMorePreloadStrategyConfig();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public abstract /* synthetic */ int getLoadmoreBlockTimeResult();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public abstract /* synthetic */ boolean isSmartFeedLoadMoreScene(String str);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public abstract /* synthetic */ boolean loadMoreCheckOpt();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public abstract /* synthetic */ boolean needCheckLoadMore(int i, int i2, Aweme aweme);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public abstract /* synthetic */ void setLoadMoreWhenPreloadFinishedCallback(InterfaceC1232230i3u interfaceC1232230i3u);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedLoadMoreService
    public abstract /* synthetic */ void startSmartFeedLoadMoreJudge(Aweme aweme, String str, InterfaceC1232230i3u interfaceC1232230i3u);

    public static final boolean getDebug() {
        Companion.getClass();
        return debug;
    }

    @JvmStatic
    public static final ISmartFeedLoadMoreService instance() {
        Companion.getClass();
        C136C.LIZ.getClass();
        return C136C.LIZIZ;
    }
}
