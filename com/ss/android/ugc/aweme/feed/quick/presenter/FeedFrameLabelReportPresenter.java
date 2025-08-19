package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C03EP;
import X.C1025120cfr;
import X.C818150VwQ;
import Y.AObserverS382S0200000_1;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedFrameLabelReportPresenter extends C818150VwQ {
    public boolean a;
    public boolean b;

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null) {
            return;
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        QLiveData<Pair<Integer, Integer>> qLiveData = feedItemFragmentVM.N5;
        C1025120cfr feedItemFragment2 = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData.observe(feedItemFragment2, new AObserverS382S0200000_1(this, videoItemParams, 3));
        feedItemFragmentVM.Q5.observe(videoItemParams.feedItemFragment, new C03EP(new ALambdaS885S0100000_1(this, 168)));
        QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.b;
        C1025120cfr feedItemFragment3 = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment3, "feedItemFragment");
        qLiveData2.observe(feedItemFragment3, new AObserverS382S0200000_1(this, videoItemParams, 4));
    }
}
