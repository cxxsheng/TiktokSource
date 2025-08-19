package com.ss.android.ugc.aweme.feed.adapter;

/* loaded from: classes13.dex */
public interface SimpleViewHolderConfig {
    IFeedViewHolder createViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams);

    boolean enableLongPress();

    int getType();

    boolean needLeftModule();

    boolean needRightModule();

    boolean shouldShow(TypeParams typeParams);
}
