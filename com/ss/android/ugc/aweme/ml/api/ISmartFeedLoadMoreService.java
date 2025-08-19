package com.ss.android.ugc.aweme.ml.api;

import X.InterfaceC1232230i3u;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;

/* loaded from: classes21.dex */
public interface ISmartFeedLoadMoreService {
    void checkAndInit();

    PreloadStrategyConfig getLoadMorePreloadStrategyConfig();

    int getLoadmoreBlockTimeResult();

    boolean isSmartFeedLoadMoreScene(String str);

    boolean loadMoreCheckOpt();

    boolean needCheckLoadMore(int i, int i2, Aweme aweme);

    void setLoadMoreWhenPreloadFinishedCallback(InterfaceC1232230i3u interfaceC1232230i3u);

    void startSmartFeedLoadMoreJudge(Aweme aweme, String str, InterfaceC1232230i3u interfaceC1232230i3u);
}
