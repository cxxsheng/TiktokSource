package com.ss.android.ugc.aweme.closefriends.moment3.item.holder;

import X.C1025120cfr;
import X.C1301480jrb;
import X.C1401650mTA;
import X.C1653130t0m;
import X.C1653710t1i;
import X.InterfaceC1652860t0L;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class MomentPageVideoViewHolder extends MomentPagePhotosViewHolder {
    public C1401650mTA C;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPagePhotosViewHolder
    public final boolean LJJIJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentPagePhotosViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public C1653130t0m getPreparePlayConfig() {
        C1653130t0m c1653130t0m = this.B;
        c1653130t0m.LIZ = true;
        c1653130t0m.LIZIZ = null;
        return c1653130t0m;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        QArchLiveData<Boolean> qArchLiveData;
        C1401650mTA c1401650mTA = this.C;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.g) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            return null;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        C1025120cfr c1025120cfr;
        super.bind(aweme, i);
        VideoItemParams videoItemParams = this.w;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            this.C = (C1401650mTA) ViewModelProviders.of(c1025120cfr).get(C1401650mTA.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPageVideoViewHolder(VideoViewHolderProducerParams params, C1653710t1i provider, InterfaceC1652860t0L moduleProvider) {
        super(params, provider, moduleProvider);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(moduleProvider, "moduleProvider");
        C1301480jrb.LIZ(params.LJ);
    }
}
