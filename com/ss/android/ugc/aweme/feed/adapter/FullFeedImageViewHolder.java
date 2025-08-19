package com.ss.android.ugc.aweme.feed.adapter;

import android.text.TextUtils;

/* loaded from: classes28.dex */
public class FullFeedImageViewHolder extends FeedImageViewHolder {
    public FullFeedImageViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams) {
        super(videoViewHolderProducerParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void openCleanMode(boolean z) {
        if (!this.K.isRevoicableDislike && TextUtils.equals(this.C, "homepage_follow")) {
            z = false;
        }
        super.openCleanMode(z);
    }
}
