package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.C1401650mTA;
import X.C2277908pS;
import X.C983003m5;
import X.InterfaceC1400760mRj;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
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
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageVideoMutePresenter extends MomentSyncPresenter {
    public ImageView n;
    public final Lazy o;

    public final void b0() {
        a0(Z());
        c0(Z());
    }

    public MomentPageVideoMutePresenter() {
        super(0);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 179));
    }

    public final boolean Z() {
        InterfaceC1400760mRj interfaceC1400760mRj = (InterfaceC1400760mRj) this.o.getValue();
        if (interfaceC1400760mRj != null) {
            return interfaceC1400760mRj.mo17isMute();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        Aweme aweme = this.d.getAweme();
        VideoMuteStruct videoMuteStruct = new VideoMuteStruct();
        videoMuteStruct.setMute(Z());
        aweme.setVideoMuteStatus(videoMuteStruct);
    }

    public final void a0(boolean z) {
        Aweme aweme = this.d.getAweme();
        VideoMuteStruct videoMuteStruct = new VideoMuteStruct();
        videoMuteStruct.setMute(z);
        aweme.setVideoMuteStatus(videoMuteStruct);
        FeedPlayerContext feedPlayerContext = this.d.mFeedContext.feedPlayerContext();
        if (z) {
            feedPlayerContext.LJIIJ().LJFF();
        } else {
            IMuteModeService.DefaultImpls.setGlobalMuteExternal$default(MuteModeService.LIZIZ, false, null, Boolean.TRUE, "click_button", 2, null);
            feedPlayerContext.LJIIJ().LJLJLJ();
        }
    }

    public final void c0(boolean z) {
        int i;
        Aweme aweme = this.d.getAweme();
        VideoMuteStruct videoMuteStruct = new VideoMuteStruct();
        videoMuteStruct.setMute(Z());
        aweme.setVideoMuteStatus(videoMuteStruct);
        ImageView imageView = this.n;
        if (imageView != null) {
            if (z) {
                i = R.drawable.__res_0x7f081d86;
            } else {
                i = R.drawable.__res_0x7f081d85;
            }
            imageView.setImageResource(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ntq);
        this.n = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS18S0200000_4(imageView, this, 100));
        }
        c0(Z());
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        C983003m5 c983003m5RO;
        C983003m5 c983003m5IsMute;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        InterfaceC1400760mRj interfaceC1400760mRj = (InterfaceC1400760mRj) this.o.getValue();
        if (interfaceC1400760mRj != null && (c983003m5IsMute = interfaceC1400760mRj.isMute()) != null) {
            c983003m5IsMute.observe(fragment, new C2277908pS(new ALambdaS913S0100000_29(this, 193)));
        }
        InterfaceC1400760mRj interfaceC1400760mRj2 = (InterfaceC1400760mRj) this.o.getValue();
        if (interfaceC1400760mRj2 != null && (c983003m5RO = interfaceC1400760mRj2.rO()) != null) {
            c983003m5RO.observe(fragment, new C2277908pS(new ALambdaS913S0100000_29(this, 195)));
        }
        this.d.mFeedContext.feedPlayerContext().observer(fragment, new FeedPlayContextObserver() { // from class: X.0mMe
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.E0 | FeedPlayContextObserver.M0 | FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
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
            public final void eN(FeedPlayingParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
                if (!Intrinsics.areEqual(param.getId(), this.a.d.getAweme().getAid())) {
                    return;
                }
                this.a.b0();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                if (!Intrinsics.areEqual(param.getId(), this.a.d.getAweme().getAid())) {
                    return;
                }
                this.a.b0();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, param);
                if (!Intrinsics.areEqual(param.getId(), this.a.d.getAweme().getAid())) {
                    return;
                }
                this.a.b0();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, param);
                if (!Intrinsics.areEqual(param.getId(), this.a.d.getAweme().getAid())) {
                    return;
                }
                this.a.b0();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null) {
            qArchLiveData.observe(fragment, new C2277908pS(new ALambdaS913S0100000_29(this, 196)));
        }
    }
}
