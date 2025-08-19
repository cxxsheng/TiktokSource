package com.ss.android.ugc.aweme.feed.adapter;

import X.AbstractC1656950t6w;
import X.C1653130t0m;
import X.C1653400t1D;
import X.C1653650t1c;
import X.C21621719cq;
import Y.ACallableS17S1100000_27;
import Y.AObjectS338S0200000_33;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.services.superentrance.SuperEntranceEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.preload.experiment.VideoCoverPreloadExp;
import java.util.ArrayList;

/* loaded from: classes28.dex */
public class FullFeedVideoViewHolder extends VideoViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean stopSamplePlayProgressWhenPlayCompleted() {
        return this.p1.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        this.p1.onViewHolderUnSelected();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final C1653130t0m getPreparePlayConfig() {
        VideoCoverPreloadExp.LIZ.getClass();
        VideoCoverPreloadExp.LIZJ.getValue().getClass();
        return new C1653130t0m(true, (String) null, C1653650t1c.LIZ("FullFeedVideoViewHolder"));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
    }

    public FullFeedVideoViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams) {
        super(videoViewHolderProducerParams);
        QGroupPresenter qGroupPresenter = this.b1;
        final Fragment fragment = videoViewHolderProducerParams.LJ;
        qGroupPresenter.add(new AbstractC1656950t6w(fragment) { // from class: X.0t20
            @Override // X.AbstractC1656950t6w
            public final long Z() {
                return 18L;
            }

            @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // X.AbstractC1656950t6w, X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
                super.onBindSafe(qModel);
            }

            @Override // X.AbstractC1656950t6w
            public final void q0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
                if (videoItemParams.getAweme() != null) {
                    C978530bSi c978530bSi = C978530bSi.LIZ;
                    AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedPlayProgressParam, videoItemParams, 16);
                    c978530bSi.getClass();
                    C978530bSi.LIZJ(aObjectS338S0200000_33);
                }
            }

            @Override // X.AbstractC1656950t6w
            public final void u0(VideoItemParams videoItemParams, FeedFirstFrameParam feedFirstFrameParam) {
                super.u0(videoItemParams, feedFirstFrameParam);
                Fragment fragment2 = this.d;
                if (fragment2 != null && fragment2.getActivity() != null) {
                    IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
                    this.d.getActivity();
                    iHomepageServiceLJII.LJIJJ();
                }
                Task.callInBackground(new ACallableS17S1100000_27(videoItemParams.getAweme(), videoItemParams.getEventType(), 6)).continueWithTask(new Continuation() { // from class: X.0Qiv
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        try {
                            if (TextUtils.equals((CharSequence) task.getResult(), "hide")) {
                                EventBusWrapper.post(new SuperEntranceEvent(3, false));
                            } else if (TextUtils.equals((CharSequence) task.getResult(), "show")) {
                                EventBusWrapper.post(new SuperEntranceEvent(3, true));
                            }
                            return null;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.uti.vid9", "lam7sspeplu6", "java/lang/Throwable", ProfileManager.VERSION);
                            return null;
                        }
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void openCleanMode(boolean z) {
        if (!this.H2.isRevoicableDislike && TextUtils.equals(LJIILJJIL(), "homepage_follow") && !C21621719cq.LJIJJLI(getViewHolderType())) {
            z = false;
        }
        super.openCleanMode(z);
    }

    public FullFeedVideoViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams, C1653400t1D c1653400t1D) {
        super(videoViewHolderProducerParams, 0, new ArrayList(), c1653400t1D);
        QGroupPresenter qGroupPresenter = this.b1;
        final Fragment fragment = videoViewHolderProducerParams.LJ;
        qGroupPresenter.add(new AbstractC1656950t6w(fragment) { // from class: X.0t20
            @Override // X.AbstractC1656950t6w
            public final long Z() {
                return 18L;
            }

            @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // X.AbstractC1656950t6w, X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
                super.onBindSafe(qModel);
            }

            @Override // X.AbstractC1656950t6w
            public final void q0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
                if (videoItemParams.getAweme() != null) {
                    C978530bSi c978530bSi = C978530bSi.LIZ;
                    AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedPlayProgressParam, videoItemParams, 16);
                    c978530bSi.getClass();
                    C978530bSi.LIZJ(aObjectS338S0200000_33);
                }
            }

            @Override // X.AbstractC1656950t6w
            public final void u0(VideoItemParams videoItemParams, FeedFirstFrameParam feedFirstFrameParam) {
                super.u0(videoItemParams, feedFirstFrameParam);
                Fragment fragment2 = this.d;
                if (fragment2 != null && fragment2.getActivity() != null) {
                    IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
                    this.d.getActivity();
                    iHomepageServiceLJII.LJIJJ();
                }
                Task.callInBackground(new ACallableS17S1100000_27(videoItemParams.getAweme(), videoItemParams.getEventType(), 6)).continueWithTask(new Continuation() { // from class: X.0Qiv
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        try {
                            if (TextUtils.equals((CharSequence) task.getResult(), "hide")) {
                                EventBusWrapper.post(new SuperEntranceEvent(3, false));
                            } else if (TextUtils.equals((CharSequence) task.getResult(), "show")) {
                                EventBusWrapper.post(new SuperEntranceEvent(3, true));
                            }
                            return null;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.uti.vid9", "lam7sspeplu6", "java/lang/Throwable", ProfileManager.VERSION);
                            return null;
                        }
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void isCleanMode(View view, boolean z) {
        if (TextUtils.equals(LJIILJJIL(), "homepage_follow") && !C21621719cq.LJIJJLI(getViewHolderType())) {
            z = false;
        }
        super.isCleanMode(view, z);
    }
}
