package com.ss.android.ugc.aweme.aggregation.viewholder;

import X.C1025120cfr;
import X.C1653180t0r;
import X.C1653740t1l;
import X.C1654400t2p;
import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.slides.uimodule.CommonHorizonRootModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class AggregatedItemSlidesViewHolder extends BaseAggregatedItemViewHolder {
    public QUIManager C;
    public IFeedSlidesPhotosVM D;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedSlidesPhotosVM getFeedSlidesPhotosVM() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.aggregation.viewholder.BaseAggregatedItemViewHolder, com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder
    public final void LJJIIJZLJL() {
        super.LJJIIJZLJL();
        QUIManager qUIManager = this.C;
        if (qUIManager != null) {
            qUIManager.bind(CommonHorizonRootModule.class, this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.aggregation.viewholder.BaseAggregatedItemViewHolder, com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder
    public final void LJJIIZI() throws JSONException {
        super.LJJIIZI();
        QUIManager qUIManager = this.C;
        if (qUIManager != null) {
            qUIManager.unbind(CommonHorizonRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePageResume() {
        QLiveData<Integer> qLiveData;
        IFeedViewHolder.CC.$default$handlePageResume(this);
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.A) != null) {
            qLiveData.postValue(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        super.bind(aweme, i);
        C1025120cfr c1025120cfr = this.c;
        if (c1025120cfr != null && c1025120cfr.getActivity() != null && c1025120cfr.isAdded()) {
            this.D = PhotosService.LIZIZ.getFeedSlidesPhotosVM(c1025120cfr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregatedItemSlidesViewHolder(VideoViewHolderProducerParams params, C1653740t1l mFeedPlayerAbilityProvider) {
        super(params, mFeedPlayerAbilityProvider);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mFeedPlayerAbilityProvider, "mFeedPlayerAbilityProvider");
        if (this.C == null) {
            this.C = new QUIManager();
        }
        QUIManager qUIManager = this.C;
        if (qUIManager != null) {
            VideoViewHolderProducerParams videoViewHolderProducerParams = this.q;
            View view = videoViewHolderProducerParams.LIZ;
            C1653180t0r c1653180t0r = videoViewHolderProducerParams.LJIIJJI;
            qUIManager.init(new CommonHorizonRootModule(view, new C1654400t2p(c1653180t0r.LIZJ, c1653180t0r.LJ, Intrinsics.areEqual(videoViewHolderProducerParams.LJIIIIZZ, "inside_flashback"), 24)), getContext());
        }
    }
}
