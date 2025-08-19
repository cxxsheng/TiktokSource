package com.ss.android.ugc.aweme.ml.video.channel.inner;

import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushConfig;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushExp;
import com.ss.android.ugc.aweme.ml.video.channel.inner.applog.MLVInnerAppLogFlushComponent;

/* loaded from: classes49.dex */
public final class MLVInnerComponentExtension extends DetailFeedComponentExtension<DetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        feedComponentGroup.LJJZ(new MLVInnerFeedComponent(getFeedContext()));
        if (((JingXuanAppLogForceFlushConfig) JingXuanAppLogForceFlushExp.LIZIZ.getValue()).getEnable()) {
            feedComponentGroup.LJJZ(new MLVInnerAppLogFlushComponent(getFeedContext()));
        }
        return feedComponentGroup;
    }
}
