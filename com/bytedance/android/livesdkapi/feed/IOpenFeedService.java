package com.bytedance.android.livesdkapi.feed;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;

/* loaded from: classes25.dex */
public interface IOpenFeedService extends IService {
    IDislikeRepository getDislikeRepository();

    IOpenFeedRepository getFeedRepository();

    IOpenLiveListFactory getOpenLiveListFactory();
}
