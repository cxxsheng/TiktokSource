package com.ss.android.ugc.aweme.feed.vr;

import X.C09EF;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class VRVideoViewHolder extends VideoViewHolder {
    public Aweme k4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.k4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VRVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        String operatorClzName;
        this.k4 = aweme;
        if (C09EF.LIZIZ(this.eventType) && aweme != null && aweme.isForwardAweme()) {
            FeedParam feedParamLJ = this.U.LJ();
            if (feedParamLJ != null) {
                operatorClzName = feedParamLJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                super.bind(aweme.getForwardItem());
                return;
            }
        }
        super.bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        this.k4 = aweme;
        super.bind(aweme, i);
    }
}
