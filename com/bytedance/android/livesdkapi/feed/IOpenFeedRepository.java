package com.bytedance.android.livesdkapi.feed;

import X.C499940JcL;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;

/* loaded from: classes5.dex */
public interface IOpenFeedRepository {
    void config(C499940JcL c499940JcL, FeedType feedType);

    void config(C499940JcL c499940JcL, FeedType feedType, String str);

    void detach();

    IOpenFeedLogger getLogger();

    void requestFeed(boolean z, int i, FeedLoadingCallback feedLoadingCallback);
}
