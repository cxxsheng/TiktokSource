package com.ss.android.ugc.aweme.commercialize.feed;

import X.C19522411Jj;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes35.dex */
public interface IFeedAdComponentPreloadProvider {
    void LIZ(Context context, Aweme aweme, boolean z);

    void LIZIZ(FeedAdComponentPreloadState feedAdComponentPreloadState);

    long LIZJ();

    C19522411Jj condition();

    void release(Context context);

    FeedAdComponentPreloadState state();
}
