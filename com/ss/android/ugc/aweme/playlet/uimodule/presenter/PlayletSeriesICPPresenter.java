package com.ss.android.ugc.aweme.playlet.uimodule.presenter;

import X.C1025120cfr;
import X.C1043940dAD;
import X.C510720Jtj;
import X.C783410UhU;
import X.C818150VwQ;
import X.C927850a8y;
import X.InterfaceC1659530tB6;
import X.ViewTreeObserverOnGlobalLayoutListenerC1672300tVh;
import Y.AObserverS251S0100000_21;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.PlayletPerfDegradeExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.uimodule.PlayletSeriesICPModule;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletSeriesICPPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import com.ss.ugc.aweme.SeriesIcpStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class PlayletSeriesICPPresenter extends C818150VwQ implements IPlayletSeriesICPPresenter {
    public TextView a;
    public boolean b;
    public SeriesIcpStruct c;
    public Job d;
    public boolean e;
    public final ViewTreeObserverOnGlobalLayoutListenerC1672300tVh f = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0tVh
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            Aweme aweme;
            Aweme aweme2;
            int top;
            double d;
            View videoView = this.a.getVideoView();
            if (videoView == null) {
                return;
            }
            VideoItemParams videoItemParams = this.a.videoItemParams;
            Aweme aweme3 = null;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
            if (!LongerVideoSizeUtils.LIZJ(aweme)) {
                VideoItemParams videoItemParams2 = this.a.videoItemParams;
                if (videoItemParams2 != null) {
                    aweme2 = videoItemParams2.getAweme();
                } else {
                    aweme2 = null;
                }
                if (LongerVideoSizeUtils.LIZ(aweme2)) {
                    PlayletSeriesICPPresenter playletSeriesICPPresenter = this.a;
                    VideoItemParams videoItemParams3 = playletSeriesICPPresenter.videoItemParams;
                    if (videoItemParams3 != null) {
                        aweme3 = videoItemParams3.getAweme();
                    }
                    View videoView2 = playletSeriesICPPresenter.getVideoView();
                    if (videoView2 == null) {
                        top = 0;
                    } else if (aweme3 == null) {
                        top = videoView2.getTop();
                    } else {
                        double height = videoView2.getHeight();
                        FakeHorizontalStruct fakeHorizontalStruct = aweme3.fakeHorizontalInfo;
                        if (fakeHorizontalStruct != null) {
                            d = fakeHorizontalStruct.top;
                        } else {
                            d = 0.0d;
                        }
                        top = videoView2.getTop() + ((int) (height * d));
                    }
                } else {
                    top = videoView.getTop();
                }
                this.a.getView().setTop(top);
            }
            this.a.getView().setPadding(0, 0, videoView.getLeft(), 0);
        }
    };

    @Override // com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter
    public final Job D() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter
    public final TextView LLI() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter
    public final void LLIIJI() {
        IPlayletSeriesICPPresenter.DefaultImpls.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter
    public final SeriesIcpStruct LLIILII() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter
    public final boolean LLJIJIL() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter
    public final void i() {
        IPlayletSeriesICPPresenter.DefaultImpls.LJ(this);
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        IPlayletSeriesICPPresenter.DefaultImpls.LIZ(this);
        T(false);
        EventBusWrapper.unregister(this);
    }

    public final View getVideoView() {
        IFeedViewHolder currentViewHolderP;
        VideoViewHolder videoViewHolder;
        C927850a8y c927850a8y;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null) {
            currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
        } else {
            currentViewHolderP = null;
        }
        if (!(currentViewHolderP instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) currentViewHolderP) == null || (c927850a8y = videoViewHolder.H3) == null) {
            return null;
        }
        return c927850a8y.getVideoView();
    }

    @Override // com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter
    public final void LLD(Job job) {
        this.d = job;
    }

    @Override // com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter
    public final void LLLF(boolean z) {
        this.b = z;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommentDialogEvent(C1043940dAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setAlpha(0.0f);
                return;
            }
            return;
        }
        TextView textView2 = this.a;
        if (textView2 == null) {
            return;
        }
        textView2.setAlpha(1.0f);
    }

    public final void T(boolean z) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        if (z) {
            if (!this.e) {
                View videoView = getVideoView();
                if (videoView != null && (viewTreeObserver2 = videoView.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, this.f);
                }
                this.e = true;
                return;
            }
            return;
        }
        if (!this.e) {
            return;
        }
        View videoView2 = getVideoView();
        if (videoView2 != null && (viewTreeObserver = videoView2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.f);
        }
        this.e = false;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVMLIZ;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).s.observe(fragment, new AObserverS251S0100000_21(this, 12));
        QContext qContext2 = getQContext();
        C1025120cfr feedItemFragment2 = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        ((FeedItemFragmentVM) qContext2.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment2)).u2.observe(fragment, new AObserverS251S0100000_21(this, 13));
        C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
        if (c1025120cfr != null && (feedItemFragmentVMLIZ = C783410UhU.LIZ(c1025120cfr)) != null && (mutableLiveDataYk1 = feedItemFragmentVMLIZ.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C510720Jtj(new ALambdaS917S0100000_33(this, 597)));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        SeriesIcpStruct seriesIcpStruct;
        Aweme aweme;
        SeriesStructV2 seriesStructV2;
        EventBusWrapper.register(this);
        T(true);
        VideoItemParams videoItemParams = this.videoItemParams;
        Aweme aweme2 = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            seriesIcpStruct = seriesStructV2.seriesIcp;
        } else {
            seriesIcpStruct = null;
        }
        this.c = seriesIcpStruct;
        TextView textView = (TextView) getQuery().find(R.id.text).viewNullable();
        this.a = textView;
        SeriesIcpStruct seriesIcpStruct2 = this.c;
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            aweme2 = videoItemParams2.getAweme();
        }
        IPlayletSeriesICPPresenter.DefaultImpls.LIZJ(this, textView, seriesIcpStruct2, LongerVideoSizeUtils.LIZJ(aweme2));
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(final QModel qModel, final QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        super.mustBind(qModel, qUIManager);
        if (PlayletPerfDegradeExp.LIZ().LIZJ() && (videoItemParams = this.videoItemParams) != null && videoItemParams.feedItemFragment != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observerForever(new FeedPlayContextObserver() { // from class: X.0mNF
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.D0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam param, String str) {
                    String aid;
                    InterfaceC1659530tB6 interfaceC1659530tB62;
                    FeedPlayerContext feedPlayerContext2;
                    Aweme aweme;
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
                    if (!this.a.hasBind()) {
                        VideoItemParams videoItemParams2 = this.a.videoItemParams;
                        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(str, aid)) {
                            QUIManager qUIManager2 = qUIManager;
                            if (qUIManager2 != null) {
                                qUIManager2.setVisibility(PlayletSeriesICPModule.class, C1672310tVi.LIZ(qModel));
                            }
                            VideoItemParams videoItemParams3 = this.a.videoItemParams;
                            if (videoItemParams3 != null && (interfaceC1659530tB62 = videoItemParams3.mFeedContext) != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                                feedPlayerContext2.removeObserverForever(this);
                            }
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
    }
}
