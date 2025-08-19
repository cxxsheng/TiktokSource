package com.ss.android.ugc.aweme.feed.lynx.bottom;

import X.AbstractC1321470kNq;
import X.C1025120cfr;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class VideoBottomFeedPresenter extends QAsyncPresenter implements QIMust {
    public Aweme g;
    public String h;
    public VideoItemParams i;
    public boolean j;
    public boolean k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    public void LJJIJIIJIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public void LJJIJIL(QModel qModel) {
    }

    public void LJJIJL() {
    }

    public void LJJIJLIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        if (this.l) {
            this.l = false;
        }
    }

    public final void LJJIJ(QModel qModel) {
        if (qModel == null) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.i = videoItemParams;
        this.g = videoItemParams.getAweme();
        this.h = videoItemParams.getEventType();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        C1025120cfr c1025120cfr;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.i = videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null && !this.k) {
            this.k = true;
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                C1025120cfr feedItemFragment2 = videoItemParams.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
                qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.0kNc
                    @Override // X.AbstractC1321470kNq
                    public final void LIZ(Boolean bool) {
                        if (bool.booleanValue()) {
                            this.a.LJJIJL();
                        } else {
                            this.a.LJJIJLIJ();
                        }
                    }
                });
            }
            VideoItemParams videoItemParams2 = this.i;
            Intrinsics.checkNotNull(videoItemParams2);
            C1025120cfr feedItemFragment3 = videoItemParams2.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment3, "feedItemFragment");
            LJJIJIIJIL(feedItemFragment3);
        }
        LJJIJ(qModel);
        LJJIJIL(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(final QModel qModel, QUIManager qUIManager) {
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0kNd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIJ(qModel);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
        C1025120cfr c1025120cfr = ((VideoItemParams) qModel).feedItemFragment;
        if (c1025120cfr != null && c1025120cfr.getActivity() == null) {
            return;
        }
        this.l = true;
        if (!this.j) {
            this.j = true;
        }
        LJJIJ(qModel);
    }
}
