package com.ss.android.ugc.aweme.feed.adapter;

import X.C21629519e6;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes28.dex */
public class ForwardFeedVideoViewHolder extends VideoViewHolder {
    public Aweme k4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final Aweme LJJJLIIL() {
        return this.mAweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.k4;
    }

    public ForwardFeedVideoViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams) {
        super(videoViewHolderProducerParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        this.k4 = aweme;
        super.bind(C21629519e6.LJII(aweme));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        this.k4 = aweme;
        super.bind(aweme, i);
    }
}
