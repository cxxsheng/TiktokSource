package com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes6.dex */
public final class StoryFeedAnimExtension extends DetailFeedAnimExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() {
        getActivity().overridePendingTransition(R.anim.slide_in_bottom, R.anim.slide_out_top);
        return true;
    }
}
