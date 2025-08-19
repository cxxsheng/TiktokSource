package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction;

import X.C03VX;
import X.C0B94;
import X.C0BN9;
import X.C1025120cfr;
import X.C1221130hm0;
import X.C1221150hm2;
import X.C1316770kGG;
import X.C21629419e5;
import X.C2227308hI;
import X.C818150VwQ;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import Y.ACListenerS39S0200000_26;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS164S0100000_26;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.AntiAddictionMask;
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
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionExtraViewInflateKt;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class AntiAddictionPresenter extends C818150VwQ {
    public final View a;
    public final CoverImageView b;
    public final CoverImageView c;
    public final CoverImageView d;
    public final VideoPinchViewContainer e;
    public DmtLoadingLayout f;
    public final Context g;
    public boolean h;
    public final TransmitHandler i;
    public C0BN9 j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final float f9923m;
    public final float n;
    public final float o;
    public final float p;
    public boolean q;
    public final GradientDrawable r;
    public final ArgbEvaluator s;

    /* renamed from: t, reason: collision with root package name */
    public final int f9924t;
    public final int u;
    public int v;
    public int w;
    public int x;
    public int y;

    public void X(boolean z) {
    }

    public final DmtLoadingLayout W() {
        if (this.f == null) {
            this.f = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.pw6);
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U() {
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null) {
            feedViewPagerContext.LJIILLIIL(false);
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (interfaceC2238708j8 = videoItemParams2.mOnInternalEventListener) != null) {
            interfaceC2238708j8.onInternalEvent(new C1221130hm0());
        }
    }

    @Override // X.C818150VwQ
    public void unBindSafe() {
        super.unBindSafe();
        DmtLoadingLayout dmtLoadingLayout = this.f;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setVisibility(8);
        }
        this.l = false;
        Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.q = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, null);
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
    }

    public final boolean V() {
        if (this.videoItemParams.getAweme() == null || this.videoItemParams.getAweme().getVideo() == null || this.videoItemParams.getAweme().getAntiAddictionMask() == null || !C03VX.LIZ(this.videoItemParams.getAweme())) {
            return false;
        }
        return C1316770kGG.LIZIZ.isUserMaskV2Style(this.videoItemParams.getAweme().getAntiAddictionMask().getRemindType());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1221150hm2 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        U();
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
        if (c1025120cfr != null && c1025120cfr.getActivity() != null && this.videoItemParams.getAweme() != null && this.videoItemParams.getAweme().getVideo() != null && this.videoItemParams.getAweme().getAntiAddictionMask() != null) {
            this.videoItemParams.mFeedContext.feedPlayerContext().observer(getQContext().lifecycleOwner(), new FeedPlayContextObserver() { // from class: X.0mMc
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.A0 | FeedPlayContextObserver.M0 | FeedPlayContextObserver.I0;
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
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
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
                public final void cI(FeedPlayFailedParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
                    if (!this.a.V() && Intrinsics.areEqual(param.getId(), this.a.videoItemParams.getAweme().getAid())) {
                        DmtToast.makeNeutralToast(this.a.getQContext().context(), "网络不给力").show();
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, param);
                    if (!this.a.V() && Intrinsics.areEqual(param.getId(), this.a.videoItemParams.getAweme().getAid())) {
                        this.a.b.setVisibility(8);
                        this.a.c.setVisibility(8);
                        Video video = this.a.videoItemParams.getAweme().getVideo();
                        Intrinsics.checkNotNull(video);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(video.getOriginCover()));
                        lightenImageRequestBuilderLoad.callerId("VideoViewHolder");
                        lightenImageRequestBuilderLoad.into(this.a.d);
                        lightenImageRequestBuilderLoad.display();
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                    if (!this.a.V() && Intrinsics.areEqual(param.getId(), this.a.videoItemParams.getAweme().getAid())) {
                        AntiAddictionPresenter antiAddictionPresenter = this.a;
                        antiAddictionPresenter.l = true;
                        antiAddictionPresenter.b.setVisibility(8);
                        this.a.c.setVisibility(8);
                        Video video = this.a.videoItemParams.getAweme().getVideo();
                        Intrinsics.checkNotNull(video);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(video.getOriginCover()));
                        lightenImageRequestBuilderLoad.callerId("VideoViewHolder");
                        lightenImageRequestBuilderLoad.into(this.a.d);
                        lightenImageRequestBuilderLoad.display();
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, param);
                    if (!this.a.V() && this.a.l && Intrinsics.areEqual(param.getId(), this.a.videoItemParams.getAweme().getAid())) {
                        if (param.LIZJ()) {
                            if (!NetworkUtils.isNetworkAvailable(this.a.g) || NoDoubleClickUtils.LIZ(this.a.W(), 2000L)) {
                                return;
                            }
                            DmtLoadingLayout dmtLoadingLayoutW = this.a.W();
                            if (dmtLoadingLayoutW != null) {
                                dmtLoadingLayoutW.setVisibility(0);
                            }
                        } else {
                            DmtLoadingLayout dmtLoadingLayoutW2 = this.a.W();
                            if (dmtLoadingLayoutW2 != null) {
                                dmtLoadingLayoutW2.setVisibility(8);
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onBuffering, id[");
                        sb.append(param.getId());
                        sb.append("], start[");
                        sb.append(param.LIZJ());
                        sb.append(']');
                        CrashlyticsWrapper.logExcludePoorDevice("AntiAddictionPresenter", StringBuilderCache.release(sb));
                    }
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
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            QLiveData<Boolean> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).b;
            C1025120cfr feedItemFragment2 = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            qLiveData.observe(feedItemFragment2, new AObjectS164S0100000_26(this, 62));
        }
    }

    public AntiAddictionPresenter(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.faj);
        this.c = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.fak);
        this.d = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.faq);
        this.e = (VideoPinchViewContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tko);
        Context context = rootView.getContext();
        this.g = context;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AntiAddictionPresenter_<init>_mHandler");
        this.i = transmitHandler;
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS837S0100000_6(this, 294));
        this.f9923m = UIUtils.dip2Px(context, 1.0f);
        this.n = UIUtils.dip2Px(context, 6.0f);
        this.o = UIUtils.dip2Px(context, 200.0f);
        this.p = UIUtils.dip2Px(context, 270.0f);
        this.q = true;
        this.r = new GradientDrawable();
        this.s = new ArgbEvaluator();
        this.f9924t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ffffff");
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCffffff");
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
    }

    @Override // X.C818150VwQ
    public void onBindSafe(QModel qModel) {
        AntiAddictionMask.AntiAddictionMaskType type;
        super.onBindSafe(qModel);
        if ((qModel instanceof VideoItemParams) && this.videoItemParams.getAweme() != null && this.videoItemParams.getAweme().getVideo() != null && this.videoItemParams.getAweme().getAntiAddictionMask() != null) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null && videoItemParams.getAweme().getAid() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBindSafe, aweme id[");
                sb.append(videoItemParams.getAweme().getAid());
                sb.append("], anti-addiction type[");
                AntiAddictionMask antiAddictionMask = videoItemParams.getAweme().getAntiAddictionMask();
                if (antiAddictionMask != null) {
                    type = antiAddictionMask.getType();
                } else {
                    type = null;
                }
                sb.append(type);
                sb.append(']');
                CrashlyticsWrapper.log("AntiAddictionPresenter", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.e, this.b);
                this.e.addView(this.b, new FrameLayout.LayoutParams(-1, -1));
                this.b.setVisibility(0);
                Video video = this.videoItemParams.getAweme().getVideo();
                Intrinsics.checkNotNull(video);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(video.getOriginCover()));
                lightenImageRequestBuilderLoad.callerId("VideoViewHolder");
                lightenImageRequestBuilderLoad.into(this.d);
                lightenImageRequestBuilderLoad.display();
                Video video2 = this.videoItemParams.getAweme().getVideo();
                Intrinsics.checkNotNull(video2);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(video2.getOriginCover()));
                lightenImageRequestBuilderLoad2.callerId("VideoViewHolder");
                lightenImageRequestBuilderLoad2.into(this.b);
                lightenImageRequestBuilderLoad2.display(new ImageDisplayListener() { // from class: X.0hj7
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        this.LIZIZ.c.setVisibility(8);
                    }
                });
                if (this.b.isDrawableReady()) {
                    this.c.setVisibility(8);
                } else {
                    this.c.setVisibility(0);
                }
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.h47);
                if (viewGroup.getChildCount() != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(viewGroup);
                }
                Intrinsics.checkNotNull(viewGroup);
                AntiAddictionMask antiAddictionMask2 = videoItemParams.getAweme().getAntiAddictionMask();
                Intrinsics.checkNotNullExpressionValue(antiAddictionMask2, "getAntiAddictionMask(...)");
                C0BN9 c0bn9LIZ = AntiAddictionExtraViewInflateKt.LIZ(viewGroup, antiAddictionMask2, (C0B94) this.k.getValue());
                this.j = c0bn9LIZ;
                if (c0bn9LIZ != null) {
                    c0bn9LIZ.LIZ(TuplesKt.to(0, 4));
                }
                if (videoItemParams.getAweme().getAntiAddictionMask().getType() != AntiAddictionMask.AntiAddictionMaskType.REMIND_STYLE_1 && videoItemParams.getAweme().getAntiAddictionMask().getType() != AntiAddictionMask.AntiAddictionMaskType.REMIND_STYLE_2) {
                    if (videoItemParams.getAweme().getAntiAddictionMask().getType() == AntiAddictionMask.AntiAddictionMaskType.REMIND_BLOCK) {
                        this.c.setBackground(this.g.getResources().getDrawable(R.drawable.__res_0x7f081465));
                    }
                } else {
                    this.c.setBackground(this.g.getResources().getDrawable(R.drawable.__res_0x7f0813e0));
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.a0t);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0hj5
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                int screenWidth = UIUtils.getScreenWidth(this.g);
                                float fDip2Px = UIUtils.dip2Px(this.g, 270.0f);
                                float fDip2Px2 = UIUtils.dip2Px(this.g, 266.0f);
                                final float f = (screenWidth - fDip2Px) / 2;
                                final int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop();
                                final float f2 = f + fDip2Px;
                                final float f3 = top + fDip2Px2;
                                Drawable background = this.c.getBackground();
                                Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                                final LayerDrawable layerDrawable = (LayerDrawable) background;
                                layerDrawable.getDrawable(1).setBounds((int) f, top, (int) f2, (int) f3);
                                TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.0hj4
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        layerDrawable.getDrawable(1).setBounds((int) f, top, (int) f2, (int) f3);
                                    }
                                });
                            }
                        });
                    }
                    TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.0hj6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                int screenWidth = UIUtils.getScreenWidth(this.g);
                                float fDip2Px = UIUtils.dip2Px(this.g, 270.0f);
                                float fDip2Px2 = UIUtils.dip2Px(this.g, 266.0f);
                                float f = (screenWidth - fDip2Px) / 2;
                                int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop();
                                float f2 = top + fDip2Px2;
                                Drawable background = this.c.getBackground();
                                Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                                ((LayerDrawable) background).getDrawable(1).setBounds((int) f, top, (int) (fDip2Px + f), (int) f2);
                            }
                        }
                    });
                }
                if (videoItemParams.getAweme().getAntiAddictionMask().getType() == AntiAddictionMask.AntiAddictionMaskType.REMIND_STYLE_2) {
                    this.e.setBackground(this.r);
                    VideoPinchViewContainer videoLayout = this.e;
                    Intrinsics.checkNotNullExpressionValue(videoLayout, "videoLayout");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoLayout, new ACListenerS39S0200000_26(videoLayout, this, 10));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS42S0100000_4(this, 270));
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, null);
            }
        }
    }

    public final void Y(float f, float f2, float f3, float f4, float f5, float f6) {
        VideoPinchViewContainer videoLayout = this.e;
        Intrinsics.checkNotNullExpressionValue(videoLayout, "videoLayout");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(videoLayout, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
            return;
        }
        this.e.setRadius((this.n - (this.f9923m / 2)) * f);
        UIUtils.updateLayout(this.e, (int) (this.v - (f2 * f)), (int) (this.w - (f3 * f)));
        UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, (int) (this.x - (f4 * f)), (int) (this.y - (f5 * f)));
        this.b.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius((this.n + this.f9923m) * f));
        this.e.setTranslationY((-f6) * f);
        this.r.setCornerRadius(this.n * f);
        GradientDrawable gradientDrawable = this.r;
        Object objEvaluate = this.s.evaluate(f, Integer.valueOf(this.f9924t), Integer.valueOf(this.u));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        gradientDrawable.setColor(((Integer) objEvaluate).intValue());
        VideoPinchViewContainer videoPinchViewContainer = this.e;
        float f7 = this.f9923m;
        videoPinchViewContainer.setPadding((int) (f7 * f), (int) (f7 * f), (int) (f7 * f), (int) (f7 * f));
    }
}
