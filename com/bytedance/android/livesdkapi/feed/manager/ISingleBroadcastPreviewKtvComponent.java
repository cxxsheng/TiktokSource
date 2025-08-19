package com.bytedance.android.livesdkapi.feed.manager;

import android.view.View;

/* loaded from: classes8.dex */
public interface ISingleBroadcastPreviewKtvComponent {
    View getFeedView();

    void registerFeedViewListener(IInteractFeedViewListener iInteractFeedViewListener);

    void unregisterFeedViewListener(IInteractFeedViewListener iInteractFeedViewListener);
}
