package com.ss.android.ugc.aweme.longvideoplus.feed.presenter;

import X.C1025120cfr;
import X.C1695730u7U;
import X.C818150VwQ;
import Y.AObjectS141S0100000_1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedLVideoHighlightPresenter extends C818150VwQ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 336));
    public final AObjectS141S0100000_1 b = new AObjectS141S0100000_1(this, 58);

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<PlayerEvent> qLiveData;
        super.onUnBind();
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.a.getValue();
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.p1) != null) {
            qLiveData.removeObserver(this.b);
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        QLiveData<PlayerEvent> qLiveData;
        Aweme aweme;
        Aweme aweme2;
        QLiveData<PlayerEvent> qLiveData2;
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && aweme.isCopyRightLongVideo()) {
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null) {
                aweme2 = videoItemParams2.getAweme();
            } else {
                aweme2 = null;
            }
            if (C1695730u7U.LJJIII(aweme2)) {
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.a.getValue();
                if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.p1) != null) {
                    C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                    qLiveData2.observe(feedItemFragment, this.b);
                    return;
                }
                return;
            }
        }
        FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) this.a.getValue();
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.p1) != null) {
            qLiveData.removeObserver(this.b);
        }
    }
}
