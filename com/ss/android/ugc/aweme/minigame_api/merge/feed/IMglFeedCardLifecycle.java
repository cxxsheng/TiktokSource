package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes44.dex */
public interface IMglFeedCardLifecycle {
    void onAppEnterBackground(boolean z);

    void onDynamicCardDislike();

    void onDynamicCardDraw(boolean z, boolean z2);

    void onDynamicCardOpen();

    void onDynamicCardShow(boolean z);

    void onDynamicCardSkip();

    void onFeedDynamicRequestResult(MglFeedCardResult mglFeedCardResult);

    void onFeedDynamicRequestStart();

    void onFeedLoadMore(List<? extends Aweme> list);

    void onFeedRefreshed(List<? extends Aweme> list);

    void onPause();

    void onResume();

    void onStop();
}
