package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.component;

import X.C1001030c30;
import X.C1002310c54;
import X.C1007540cDV;
import X.C1010000cHT;
import X.C1010040cHX;
import X.C1010070cHa;
import X.C1010090cHc;
import X.C1397530mMW;
import X.C14HE;
import X.C851403Ef;
import X.C920003bv;
import X.C982170bYa;
import X.C992520bpH;
import X.C995080btP;
import X.C999260c09;
import X.C999310c0E;
import X.InterfaceC1010030cHW;
import X.InterfaceC1659530tB6;
import X.InterfaceC999480c0V;
import X.InterpolatorC836940Wld;
import X.ViewTreeObserverOnGlobalLayoutListenerC1010080cHb;
import Y.AObjectS161S0100000_23;
import Y.AUListenerS208S0100000_23;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.component.NearbyDiamondAnimationComponent;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.experiment.NearbyDiamondAnimationExperiment;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.NearbySkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.NearbySkylightMaskLayout;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.container.full.NearbyFullThemeManager;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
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
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyDiamondAnimationComponent extends AbsFeedComponent implements WeakHandler.IHandler, InterfaceC1010030cHW {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f8758O = 0;
    public boolean A;
    public final WeakHandler B;
    public boolean C;
    public AnimatorSet D;
    public final C1010000cHT E;
    public boolean F;
    public float G;
    public final C1397530mMW H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f8759J;
    public boolean K;
    public boolean L;
    public final C1010040cHX M;
    public final ViewTreeObserverOnGlobalLayoutListenerC1010080cHb N;
    public Context j;
    public ViewGroup k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public NearbySkylightMaskLayout f8760m;
    public FrameLayout n;
    public View o;
    public View p;
    public View q;
    public NearbySkyLightTouchEventFrameLayout r;
    public SmartImageView s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f8761t;
    public ViewGroup u;
    public View v;
    public NearbyFullScreenFragmentPanel w;
    public InterfaceC999480c0V x;
    public C999310c0E y;
    public IPinchViewModel z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "NearbyDiamondAnimationComponent";
    }

    public final int LJJZ() {
        int height;
        View view = this.p;
        if (view != null && (height = view.getHeight()) > 0) {
            return height;
        }
        return C14HE.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        ViewGroup viewGroup = this.l;
        if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.N);
        }
        if (C982170bYa.LIZ()) {
            this.w = null;
        }
    }

    public final float LJL() throws Resources.NotFoundException {
        int height;
        int iDp2px;
        int statusBarHeight;
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            height = viewGroup.getHeight();
        } else {
            height = 0;
        }
        if (BaseMainPageExperimentHelper.LIZJ()) {
            iDp2px = UnitUtils.dp2px(42.0d);
            statusBarHeight = ScreenUtils.getStatusBarHeight();
        } else {
            iDp2px = UnitUtils.dp2px(59.0d);
            statusBarHeight = ScreenUtils.getStatusBarHeight();
        }
        float fLJJZ = (height + (iDp2px + statusBarHeight)) - LJJZ();
        this.G = fLJJZ;
        return fLJJZ;
    }

    public final void LJLIL() {
        Boolean bool;
        C999310c0E c999310c0E;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C1001030c30> mutableLiveData2;
        View view = this.p;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = this.r;
        if (nearbySkyLightTouchEventFrameLayout != null) {
            nearbySkyLightTouchEventFrameLayout.setClipToOutline(false);
        }
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        SmartImageView smartImageView = this.s;
        if (smartImageView != null) {
            smartImageView.setVisibility(4);
        }
        SmartImageView smartImageView2 = this.s;
        if (smartImageView2 != null) {
            smartImageView2.setAlpha(1.0f);
        }
        C999310c0E c999310c0E2 = this.y;
        if (c999310c0E2 != null && (mutableLiveData2 = c999310c0E2.A) != null) {
            mutableLiveData2.setValue(new C1001030c30(3));
        }
        C1007540cDV c1007540cDVLIZ = C1007540cDV.LIZ();
        if (!c1007540cDVLIZ.LIZ) {
            bool = Boolean.FALSE;
        } else {
            c1007540cDVLIZ.LIZ = false;
            bool = Boolean.TRUE;
        }
        if (bool.booleanValue() && (c999310c0E = this.y) != null && (mutableLiveData = c999310c0E.v1) != null) {
            mutableLiveData.setValue(Boolean.valueOf(C1007540cDV.LIZ().LIZ));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        this.K = false;
    }

    @Override // X.InterfaceC1010030cHW
    public final void LJJJZ(C1010090cHc state) {
        Intrinsics.checkNotNullParameter(state, "state");
        NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = this.r;
        if (nearbySkyLightTouchEventFrameLayout == null) {
            return;
        }
        nearbySkyLightTouchEventFrameLayout.setTranslationY(state.LIZ);
        SmartImageView smartImageView = this.s;
        if (smartImageView != null) {
            smartImageView.setAlpha(state.LIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        View view = this.v;
        if (view != null) {
            view.setVisibility(8);
        }
        this.K = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0mMW] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0cHX] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0cHb] */
    public NearbyDiamondAnimationComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "NearbyDiamondAnimationComponent_<init>_mHandler");
        this.B = weakHandler;
        this.C = true;
        this.E = new C1010000cHT(this);
        this.H = new FeedPlayContextObserver() { // from class: X.0mMW
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
            public final void j9(FeedFirstFrameParam param) {
                C999260c09 value;
                MutableLiveData<C999260c09> mutableLiveData;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent = this.a;
                if (nearbyDiamondAnimationComponent.K && QmiHandler.hasMessages2(nearbyDiamondAnimationComponent.B, 1001)) {
                    Message messageObtain = Message.obtain();
                    C999310c0E c999310c0E = this.a.y;
                    if (c999310c0E != null && (mutableLiveData = c999310c0E.P0) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    messageObtain.obj = value;
                    messageObtain.what = 1001;
                    this.a.B.sendMessage(messageObtain);
                }
                if (!C21629519e6.LJJJIL(this.a.getCurrentAweme())) {
                    this.a.getClass();
                }
                this.a.K = false;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
        this.M = new Animator.AnimatorListener() { // from class: X.0cHX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJLL(true);
            }
        };
        this.N = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0cHb
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LJLJL(true);
            }
        };
    }

    @Override // X.InterfaceC1010030cHW
    public final void LJJLIIIJILLIZJL(final C1010070cHa state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ViewGroup viewGroup = this.l;
        if (viewGroup != null && this.r != null) {
            viewGroup.setTranslationY(state.LIZ);
            ViewGroup viewGroup2 = this.l;
            if (viewGroup2 != null) {
                viewGroup2.setAlpha(state.LIZIZ);
            }
            if (state.LJ) {
                NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = this.r;
                if (nearbySkyLightTouchEventFrameLayout != null) {
                    nearbySkyLightTouchEventFrameLayout.setClipToOutline(true);
                }
                NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout2 = this.r;
                if (nearbySkyLightTouchEventFrameLayout2 != null) {
                    nearbySkyLightTouchEventFrameLayout2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0cHV
                        @Override // android.view.ViewOutlineProvider
                        public final void getOutline(View view, Outline outline) {
                            if (view != null) {
                                NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent = this.LIZ;
                                C1010070cHa c1010070cHa = state;
                                if (outline != null) {
                                    outline.setRoundRect(0, nearbyDiamondAnimationComponent.LJJZ(), view.getWidth(), view.getHeight(), c1010070cHa.LIZJ);
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public final void LJLJL(boolean z) {
        C999310c0E c999310c0E;
        MutableLiveData<C1001030c30> mutableLiveData;
        C1001030c30 value;
        AnimatorSet animatorSet;
        ArrayList<Animator.AnimatorListener> listeners;
        if (this.G != LJL() && (c999310c0E = this.y) != null && (mutableLiveData = c999310c0E.A) != null && (value = mutableLiveData.getValue()) != null && value.LIZ()) {
            if (!this.A && !this.L) {
                LJLL(z);
                return;
            }
            AnimatorSet animatorSet2 = this.D;
            if ((animatorSet2 != null && (listeners = animatorSet2.getListeners()) != null && listeners.contains(this.M)) || (animatorSet = this.D) == null) {
                return;
            }
            TimonTransmit.android_animation_Animator_addListener(animatorSet, this.M);
        }
    }

    public final void LJLL(boolean z) {
        float translationY;
        NearbySettingResponse value;
        NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout;
        MutableLiveData<NearbySettingResponse> mutableLiveData;
        if (this.r != null && !this.L) {
            this.L = true;
            AnimatorSet animatorSet = this.D;
            if (animatorSet != null) {
                TimonTransmit.android_animation_Animator_removeListener(animatorSet, this.M);
            }
            LJLJJLL(this.D, z);
            this.D = new AnimatorSet();
            NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout2 = this.r;
            if (nearbySkyLightTouchEventFrameLayout2 != null) {
                translationY = nearbySkyLightTouchEventFrameLayout2.getTranslationY();
            } else {
                translationY = 0.0f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(translationY, LJL());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0100000_23(this, 10));
            AnimatorSet animatorSet2 = this.D;
            if (animatorSet2 != null && animatorSet2.play(valueAnimatorOfFloat) != null) {
                if (((Number) NearbyDiamondAnimationExperiment.LIZ.getValue()).intValue() == 1) {
                    C999310c0E c999310c0E = this.y;
                    if (c999310c0E != null && (mutableLiveData = c999310c0E.f) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    if (!C995080btP.LIZ(value) && (nearbySkyLightTouchEventFrameLayout = this.r) != null) {
                        nearbySkyLightTouchEventFrameLayout.setClipToOutline(false);
                    }
                }
                AnimatorSet animatorSet3 = this.D;
                if (animatorSet3 != null) {
                    animatorSet3.setInterpolator(new DecelerateInterpolator());
                }
                AnimatorSet animatorSet4 = this.D;
                if (animatorSet4 != null) {
                    TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.0cHZ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.L = false;
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.L = false;
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.L = true;
                        }
                    });
                }
                AnimatorSet animatorSet5 = this.D;
                if (animatorSet5 != null) {
                    animatorSet5.start();
                }
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (!(obj instanceof C999260c09)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMsg: ");
        if (message != null) {
            numValueOf = Integer.valueOf(message.what);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (message != null) {
            numValueOf2 = Integer.valueOf(message.what);
        }
        final boolean z = true;
        if (numValueOf2 != null && numValueOf2.intValue() == 1001) {
            final C999260c09 event = (C999260c09) obj;
            Intrinsics.checkNotNullParameter(event, "event");
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "NearbyDiamondAnimationComponent_showSkylightAnimation");
            transmitHandler.post(new Runnable() { // from class: X.0cHQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Boolean bool;
                    C999310c0E c999310c0E;
                    MutableLiveData<Boolean> mutableLiveData;
                    AnimatorSet.Builder builderPlay;
                    MutableLiveData<C999260c09> mutableLiveData2;
                    C999260c09 value;
                    MutableLiveData<Integer> mutableLiveData3;
                    MutableLiveData<C1001030c30> mutableLiveData4;
                    MutableLiveData<C1001030c30> mutableLiveData5;
                    C1001030c30 value2;
                    final NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent = this.a;
                    final C999260c09 event2 = event;
                    boolean z2 = z;
                    nearbyDiamondAnimationComponent.getClass();
                    Intrinsics.checkNotNullParameter(event2, "event");
                    if (nearbyDiamondAnimationComponent.l != null && nearbyDiamondAnimationComponent.r != null) {
                        C999310c0E c999310c0E2 = nearbyDiamondAnimationComponent.y;
                        if (c999310c0E2 != null && (mutableLiveData5 = c999310c0E2.A) != null && (value2 = mutableLiveData5.getValue()) != null && value2.LIZ()) {
                            return;
                        }
                        nearbyDiamondAnimationComponent.LJLJJLL(nearbyDiamondAnimationComponent.D, z2);
                        View view = nearbyDiamondAnimationComponent.p;
                        if (view != null) {
                            view.setAlpha(0.0f);
                        }
                        ViewGroup viewGroup = nearbyDiamondAnimationComponent.l;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(0);
                        }
                        NearbySkylightMaskLayout nearbySkylightMaskLayout = nearbyDiamondAnimationComponent.f8760m;
                        if (nearbySkylightMaskLayout != null) {
                            nearbySkylightMaskLayout.setVisibility(0);
                        }
                        SmartImageView smartImageView = nearbyDiamondAnimationComponent.s;
                        if (smartImageView != null) {
                            smartImageView.setVisibility(0);
                        }
                        C999310c0E c999310c0E3 = nearbyDiamondAnimationComponent.y;
                        if (c999310c0E3 != null) {
                            c999310c0E3.U = true;
                        }
                        NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = nearbyDiamondAnimationComponent.r;
                        if (nearbySkyLightTouchEventFrameLayout != null) {
                            nearbySkyLightTouchEventFrameLayout.setNeedIntercept(true);
                        }
                        C999310c0E c999310c0E4 = nearbyDiamondAnimationComponent.y;
                        if (c999310c0E4 != null && (mutableLiveData4 = c999310c0E4.A) != null) {
                            mutableLiveData4.setValue(new C1001030c30(0));
                        }
                        C999310c0E c999310c0E5 = nearbyDiamondAnimationComponent.y;
                        if (c999310c0E5 != null && c999310c0E5.f2780Y && (mutableLiveData3 = c999310c0E5.b1) != null) {
                            mutableLiveData3.setValue(4);
                        }
                        C999310c0E c999310c0E6 = nearbyDiamondAnimationComponent.y;
                        if (c999310c0E6 == null || (mutableLiveData2 = c999310c0E6.P0) == null || (value = mutableLiveData2.getValue()) == null || value.LIZIZ != 5) {
                            C1007540cDV c1007540cDVLIZ = C1007540cDV.LIZ();
                            if (c1007540cDVLIZ.LIZ) {
                                bool = Boolean.FALSE;
                            } else {
                                c1007540cDVLIZ.LIZ = true;
                                bool = Boolean.TRUE;
                            }
                            if (bool.booleanValue() && (c999310c0E = nearbyDiamondAnimationComponent.y) != null && (mutableLiveData = c999310c0E.v1) != null) {
                                mutableLiveData.setValue(Boolean.valueOf(C1007540cDV.LIZ().LIZ));
                            }
                        }
                        nearbyDiamondAnimationComponent.D = new AnimatorSet();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        AnimatorSet animatorSet = nearbyDiamondAnimationComponent.D;
                        if (animatorSet == null || (builderPlay = animatorSet.play(valueAnimatorOfFloat)) == null) {
                            return;
                        }
                        nearbyDiamondAnimationComponent.E.LIZ(event2, builderPlay, true);
                        AnimatorSet animatorSet2 = nearbyDiamondAnimationComponent.D;
                        if (animatorSet2 != null) {
                            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0cHR
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                    nearbyDiamondAnimationComponent2.A = false;
                                    ViewGroup viewGroup2 = nearbyDiamondAnimationComponent2.l;
                                    if (viewGroup2 != null) {
                                        viewGroup2.setAlpha(1.0f);
                                    }
                                    ViewGroup viewGroup3 = nearbyDiamondAnimationComponent.l;
                                    if (viewGroup3 != null) {
                                        viewGroup3.setTranslationY(0.0f);
                                    }
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                    nearbyDiamondAnimationComponent2.A = true;
                                    ViewGroup viewGroup2 = nearbyDiamondAnimationComponent2.l;
                                    if (viewGroup2 != null) {
                                        viewGroup2.setAlpha(1.0f);
                                    }
                                    ViewGroup viewGroup3 = nearbyDiamondAnimationComponent.l;
                                    if (viewGroup3 != null) {
                                        viewGroup3.setTranslationY(0.0f);
                                    }
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    C999310c0E c999310c0E7;
                                    MutableLiveData<Integer> mutableLiveData6;
                                    MutableLiveData<Integer> mutableLiveData7;
                                    Integer value3;
                                    MutableLiveData<Integer> mutableLiveData8;
                                    Integer value4;
                                    MutableLiveData<C1001030c30> mutableLiveData9;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                    nearbyDiamondAnimationComponent2.A = false;
                                    C999260c09 c999260c09 = event2;
                                    SmartImageView smartImageView2 = nearbyDiamondAnimationComponent2.s;
                                    if (smartImageView2 != null) {
                                        smartImageView2.setAlpha(1.0f);
                                    }
                                    C999310c0E c999310c0E8 = nearbyDiamondAnimationComponent2.y;
                                    if (c999310c0E8 != null && (mutableLiveData9 = c999310c0E8.A) != null) {
                                        mutableLiveData9.setValue(new C1001030c30(1));
                                    }
                                    C999310c0E c999310c0E9 = nearbyDiamondAnimationComponent2.y;
                                    if (c999310c0E9 != null && (mutableLiveData8 = c999310c0E9.u1) != null && (value4 = mutableLiveData8.getValue()) != null && value4.intValue() == 1) {
                                        return;
                                    }
                                    C999310c0E c999310c0E10 = nearbyDiamondAnimationComponent2.y;
                                    if (c999310c0E10 != null && (mutableLiveData7 = c999310c0E10.u1) != null && (value3 = mutableLiveData7.getValue()) != null && value3.intValue() == 3) {
                                        return;
                                    }
                                    if ((c999260c09 != null && c999260c09.LIZIZ == -1) || (c999310c0E7 = nearbyDiamondAnimationComponent2.y) == null || (mutableLiveData6 = c999310c0E7.u1) == null) {
                                        return;
                                    }
                                    mutableLiveData6.setValue(1);
                                }
                            });
                        }
                        AnimatorSet animatorSet3 = nearbyDiamondAnimationComponent.D;
                        if (animatorSet3 == null) {
                            return;
                        }
                        animatorSet3.start();
                    }
                }
            });
        } else if (numValueOf2 != null) {
            if (numValueOf2.intValue() == 1003) {
                final C999260c09 event2 = (C999260c09) obj;
                Intrinsics.checkNotNullParameter(event2, "event");
                TransmitHandler transmitHandler2 = new TransmitHandler();
                QmiHandler.setName2(transmitHandler2, "NearbyDiamondAnimationComponent_hideSkylightAnimation");
                transmitHandler2.post(new Runnable() { // from class: X.0cHP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnimatorSet.Builder builderPlay;
                        ViewGroup viewGroup;
                        MutableLiveData<Integer> mutableLiveData;
                        MutableLiveData<C1001030c30> mutableLiveData2;
                        C1001030c30 value;
                        int i;
                        final NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent = this.a;
                        C999260c09 event3 = event2;
                        boolean z2 = z;
                        nearbyDiamondAnimationComponent.getClass();
                        Intrinsics.checkNotNullParameter(event3, "event");
                        if (nearbyDiamondAnimationComponent.l != null && nearbyDiamondAnimationComponent.r != null) {
                            C999310c0E c999310c0E = nearbyDiamondAnimationComponent.y;
                            if ((c999310c0E != null && (mutableLiveData2 = c999310c0E.A) != null && (value = mutableLiveData2.getValue()) != null && ((i = value.LIZ) == 2 || i == 3 || i == -1)) || !(!GrouponTabMovingReminder.LJIIJ)) {
                                return;
                            }
                            nearbyDiamondAnimationComponent.LJLJJLL(nearbyDiamondAnimationComponent.D, z2);
                            NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = nearbyDiamondAnimationComponent.r;
                            if (nearbySkyLightTouchEventFrameLayout != null) {
                                nearbySkyLightTouchEventFrameLayout.setNeedIntercept(false);
                            }
                            C999310c0E c999310c0E2 = nearbyDiamondAnimationComponent.y;
                            if (c999310c0E2 != null) {
                                c999310c0E2.U = false;
                                MutableLiveData<C1001030c30> mutableLiveData3 = c999310c0E2.A;
                                if (mutableLiveData3 != null) {
                                    mutableLiveData3.setValue(new C1001030c30(2));
                                }
                            }
                            C999310c0E c999310c0E3 = nearbyDiamondAnimationComponent.y;
                            if (c999310c0E3 != null && (mutableLiveData = c999310c0E3.u1) != null) {
                                mutableLiveData.setValue(2);
                            }
                            if (!NearbyFullThemeManager.LIZ() && (viewGroup = nearbyDiamondAnimationComponent.k) != null) {
                                viewGroup.setBackgroundResource(R.color.BGReverse);
                            }
                            nearbyDiamondAnimationComponent.D = new AnimatorSet();
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            AnimatorSet animatorSet = nearbyDiamondAnimationComponent.D;
                            if (animatorSet == null || (builderPlay = animatorSet.play(valueAnimatorOfFloat)) == null) {
                                return;
                            }
                            nearbyDiamondAnimationComponent.E.LIZ(event3, builderPlay, false);
                            AnimatorSet animatorSet2 = nearbyDiamondAnimationComponent.D;
                            if (animatorSet2 != null) {
                                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0cHS
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        nearbyDiamondAnimationComponent.A = true;
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                        nearbyDiamondAnimationComponent2.A = false;
                                        View view = nearbyDiamondAnimationComponent2.p;
                                        if (view != null) {
                                            view.setAlpha(1.0f);
                                        }
                                        ViewGroup viewGroup2 = nearbyDiamondAnimationComponent.l;
                                        if (viewGroup2 != null) {
                                            viewGroup2.setAlpha(1.0f);
                                        }
                                        ViewGroup viewGroup3 = nearbyDiamondAnimationComponent.l;
                                        if (viewGroup3 != null) {
                                            viewGroup3.setTranslationY(0.0f);
                                        }
                                        NearbySkylightMaskLayout nearbySkylightMaskLayout = nearbyDiamondAnimationComponent.f8760m;
                                        if (nearbySkylightMaskLayout != null) {
                                            nearbySkylightMaskLayout.setVisibility(4);
                                        }
                                        ViewGroup viewGroup4 = nearbyDiamondAnimationComponent.l;
                                        if (viewGroup4 != null) {
                                            viewGroup4.setPadding(0, 0, 0, 0);
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                        nearbyDiamondAnimationComponent2.A = false;
                                        View view = nearbyDiamondAnimationComponent2.p;
                                        if (view != null) {
                                            view.setAlpha(1.0f);
                                        }
                                        ViewGroup viewGroup2 = nearbyDiamondAnimationComponent.l;
                                        if (viewGroup2 != null) {
                                            viewGroup2.setAlpha(1.0f);
                                        }
                                        ViewGroup viewGroup3 = nearbyDiamondAnimationComponent.l;
                                        if (viewGroup3 != null) {
                                            viewGroup3.setTranslationY(0.0f);
                                        }
                                        NearbySkylightMaskLayout nearbySkylightMaskLayout = nearbyDiamondAnimationComponent.f8760m;
                                        if (nearbySkylightMaskLayout != null) {
                                            nearbySkylightMaskLayout.setVisibility(4);
                                        }
                                        ViewGroup viewGroup4 = nearbyDiamondAnimationComponent.l;
                                        if (viewGroup4 != null) {
                                            viewGroup4.setPadding(0, 0, 0, 0);
                                        }
                                    }
                                });
                            }
                            AnimatorSet animatorSet3 = nearbyDiamondAnimationComponent.D;
                            if (animatorSet3 == null) {
                                return;
                            }
                            animatorSet3.start();
                        }
                    }
                });
            } else {
                final boolean z2 = false;
                if (numValueOf2 != null) {
                    if (numValueOf2.intValue() == 1002) {
                        final C999260c09 event3 = (C999260c09) obj;
                        Intrinsics.checkNotNullParameter(event3, "event");
                        TransmitHandler transmitHandler3 = new TransmitHandler();
                        QmiHandler.setName2(transmitHandler3, "NearbyDiamondAnimationComponent_showSkylightAnimation");
                        transmitHandler3.post(new Runnable() { // from class: X.0cHQ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Boolean bool;
                                C999310c0E c999310c0E;
                                MutableLiveData<Boolean> mutableLiveData;
                                AnimatorSet.Builder builderPlay;
                                MutableLiveData<C999260c09> mutableLiveData2;
                                C999260c09 value;
                                MutableLiveData<Integer> mutableLiveData3;
                                MutableLiveData<C1001030c30> mutableLiveData4;
                                MutableLiveData<C1001030c30> mutableLiveData5;
                                C1001030c30 value2;
                                final NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent = this.a;
                                final C999260c09 event22 = event3;
                                boolean z22 = z2;
                                nearbyDiamondAnimationComponent.getClass();
                                Intrinsics.checkNotNullParameter(event22, "event");
                                if (nearbyDiamondAnimationComponent.l != null && nearbyDiamondAnimationComponent.r != null) {
                                    C999310c0E c999310c0E2 = nearbyDiamondAnimationComponent.y;
                                    if (c999310c0E2 != null && (mutableLiveData5 = c999310c0E2.A) != null && (value2 = mutableLiveData5.getValue()) != null && value2.LIZ()) {
                                        return;
                                    }
                                    nearbyDiamondAnimationComponent.LJLJJLL(nearbyDiamondAnimationComponent.D, z22);
                                    View view = nearbyDiamondAnimationComponent.p;
                                    if (view != null) {
                                        view.setAlpha(0.0f);
                                    }
                                    ViewGroup viewGroup = nearbyDiamondAnimationComponent.l;
                                    if (viewGroup != null) {
                                        viewGroup.setVisibility(0);
                                    }
                                    NearbySkylightMaskLayout nearbySkylightMaskLayout = nearbyDiamondAnimationComponent.f8760m;
                                    if (nearbySkylightMaskLayout != null) {
                                        nearbySkylightMaskLayout.setVisibility(0);
                                    }
                                    SmartImageView smartImageView = nearbyDiamondAnimationComponent.s;
                                    if (smartImageView != null) {
                                        smartImageView.setVisibility(0);
                                    }
                                    C999310c0E c999310c0E3 = nearbyDiamondAnimationComponent.y;
                                    if (c999310c0E3 != null) {
                                        c999310c0E3.U = true;
                                    }
                                    NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = nearbyDiamondAnimationComponent.r;
                                    if (nearbySkyLightTouchEventFrameLayout != null) {
                                        nearbySkyLightTouchEventFrameLayout.setNeedIntercept(true);
                                    }
                                    C999310c0E c999310c0E4 = nearbyDiamondAnimationComponent.y;
                                    if (c999310c0E4 != null && (mutableLiveData4 = c999310c0E4.A) != null) {
                                        mutableLiveData4.setValue(new C1001030c30(0));
                                    }
                                    C999310c0E c999310c0E5 = nearbyDiamondAnimationComponent.y;
                                    if (c999310c0E5 != null && c999310c0E5.f2780Y && (mutableLiveData3 = c999310c0E5.b1) != null) {
                                        mutableLiveData3.setValue(4);
                                    }
                                    C999310c0E c999310c0E6 = nearbyDiamondAnimationComponent.y;
                                    if (c999310c0E6 == null || (mutableLiveData2 = c999310c0E6.P0) == null || (value = mutableLiveData2.getValue()) == null || value.LIZIZ != 5) {
                                        C1007540cDV c1007540cDVLIZ = C1007540cDV.LIZ();
                                        if (c1007540cDVLIZ.LIZ) {
                                            bool = Boolean.FALSE;
                                        } else {
                                            c1007540cDVLIZ.LIZ = true;
                                            bool = Boolean.TRUE;
                                        }
                                        if (bool.booleanValue() && (c999310c0E = nearbyDiamondAnimationComponent.y) != null && (mutableLiveData = c999310c0E.v1) != null) {
                                            mutableLiveData.setValue(Boolean.valueOf(C1007540cDV.LIZ().LIZ));
                                        }
                                    }
                                    nearbyDiamondAnimationComponent.D = new AnimatorSet();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    AnimatorSet animatorSet = nearbyDiamondAnimationComponent.D;
                                    if (animatorSet == null || (builderPlay = animatorSet.play(valueAnimatorOfFloat)) == null) {
                                        return;
                                    }
                                    nearbyDiamondAnimationComponent.E.LIZ(event22, builderPlay, true);
                                    AnimatorSet animatorSet2 = nearbyDiamondAnimationComponent.D;
                                    if (animatorSet2 != null) {
                                        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0cHR
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationRepeat(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationCancel(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                                nearbyDiamondAnimationComponent2.A = false;
                                                ViewGroup viewGroup2 = nearbyDiamondAnimationComponent2.l;
                                                if (viewGroup2 != null) {
                                                    viewGroup2.setAlpha(1.0f);
                                                }
                                                ViewGroup viewGroup3 = nearbyDiamondAnimationComponent.l;
                                                if (viewGroup3 != null) {
                                                    viewGroup3.setTranslationY(0.0f);
                                                }
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                                nearbyDiamondAnimationComponent2.A = true;
                                                ViewGroup viewGroup2 = nearbyDiamondAnimationComponent2.l;
                                                if (viewGroup2 != null) {
                                                    viewGroup2.setAlpha(1.0f);
                                                }
                                                ViewGroup viewGroup3 = nearbyDiamondAnimationComponent.l;
                                                if (viewGroup3 != null) {
                                                    viewGroup3.setTranslationY(0.0f);
                                                }
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animation) {
                                                C999310c0E c999310c0E7;
                                                MutableLiveData<Integer> mutableLiveData6;
                                                MutableLiveData<Integer> mutableLiveData7;
                                                Integer value3;
                                                MutableLiveData<Integer> mutableLiveData8;
                                                Integer value4;
                                                MutableLiveData<C1001030c30> mutableLiveData9;
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                                nearbyDiamondAnimationComponent2.A = false;
                                                C999260c09 c999260c09 = event22;
                                                SmartImageView smartImageView2 = nearbyDiamondAnimationComponent2.s;
                                                if (smartImageView2 != null) {
                                                    smartImageView2.setAlpha(1.0f);
                                                }
                                                C999310c0E c999310c0E8 = nearbyDiamondAnimationComponent2.y;
                                                if (c999310c0E8 != null && (mutableLiveData9 = c999310c0E8.A) != null) {
                                                    mutableLiveData9.setValue(new C1001030c30(1));
                                                }
                                                C999310c0E c999310c0E9 = nearbyDiamondAnimationComponent2.y;
                                                if (c999310c0E9 != null && (mutableLiveData8 = c999310c0E9.u1) != null && (value4 = mutableLiveData8.getValue()) != null && value4.intValue() == 1) {
                                                    return;
                                                }
                                                C999310c0E c999310c0E10 = nearbyDiamondAnimationComponent2.y;
                                                if (c999310c0E10 != null && (mutableLiveData7 = c999310c0E10.u1) != null && (value3 = mutableLiveData7.getValue()) != null && value3.intValue() == 3) {
                                                    return;
                                                }
                                                if ((c999260c09 != null && c999260c09.LIZIZ == -1) || (c999310c0E7 = nearbyDiamondAnimationComponent2.y) == null || (mutableLiveData6 = c999310c0E7.u1) == null) {
                                                    return;
                                                }
                                                mutableLiveData6.setValue(1);
                                            }
                                        });
                                    }
                                    AnimatorSet animatorSet3 = nearbyDiamondAnimationComponent.D;
                                    if (animatorSet3 == null) {
                                        return;
                                    }
                                    animatorSet3.start();
                                }
                            }
                        });
                    } else if (numValueOf2.intValue() == 1004) {
                        final C999260c09 event4 = (C999260c09) obj;
                        Intrinsics.checkNotNullParameter(event4, "event");
                        TransmitHandler transmitHandler4 = new TransmitHandler();
                        QmiHandler.setName2(transmitHandler4, "NearbyDiamondAnimationComponent_hideSkylightAnimation");
                        transmitHandler4.post(new Runnable() { // from class: X.0cHP
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnimatorSet.Builder builderPlay;
                                ViewGroup viewGroup;
                                MutableLiveData<Integer> mutableLiveData;
                                MutableLiveData<C1001030c30> mutableLiveData2;
                                C1001030c30 value;
                                int i;
                                final NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent = this.a;
                                C999260c09 event32 = event4;
                                boolean z22 = z2;
                                nearbyDiamondAnimationComponent.getClass();
                                Intrinsics.checkNotNullParameter(event32, "event");
                                if (nearbyDiamondAnimationComponent.l != null && nearbyDiamondAnimationComponent.r != null) {
                                    C999310c0E c999310c0E = nearbyDiamondAnimationComponent.y;
                                    if ((c999310c0E != null && (mutableLiveData2 = c999310c0E.A) != null && (value = mutableLiveData2.getValue()) != null && ((i = value.LIZ) == 2 || i == 3 || i == -1)) || !(!GrouponTabMovingReminder.LJIIJ)) {
                                        return;
                                    }
                                    nearbyDiamondAnimationComponent.LJLJJLL(nearbyDiamondAnimationComponent.D, z22);
                                    NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = nearbyDiamondAnimationComponent.r;
                                    if (nearbySkyLightTouchEventFrameLayout != null) {
                                        nearbySkyLightTouchEventFrameLayout.setNeedIntercept(false);
                                    }
                                    C999310c0E c999310c0E2 = nearbyDiamondAnimationComponent.y;
                                    if (c999310c0E2 != null) {
                                        c999310c0E2.U = false;
                                        MutableLiveData<C1001030c30> mutableLiveData3 = c999310c0E2.A;
                                        if (mutableLiveData3 != null) {
                                            mutableLiveData3.setValue(new C1001030c30(2));
                                        }
                                    }
                                    C999310c0E c999310c0E3 = nearbyDiamondAnimationComponent.y;
                                    if (c999310c0E3 != null && (mutableLiveData = c999310c0E3.u1) != null) {
                                        mutableLiveData.setValue(2);
                                    }
                                    if (!NearbyFullThemeManager.LIZ() && (viewGroup = nearbyDiamondAnimationComponent.k) != null) {
                                        viewGroup.setBackgroundResource(R.color.BGReverse);
                                    }
                                    nearbyDiamondAnimationComponent.D = new AnimatorSet();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                                    AnimatorSet animatorSet = nearbyDiamondAnimationComponent.D;
                                    if (animatorSet == null || (builderPlay = animatorSet.play(valueAnimatorOfFloat)) == null) {
                                        return;
                                    }
                                    nearbyDiamondAnimationComponent.E.LIZ(event32, builderPlay, false);
                                    AnimatorSet animatorSet2 = nearbyDiamondAnimationComponent.D;
                                    if (animatorSet2 != null) {
                                        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0cHS
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationRepeat(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                nearbyDiamondAnimationComponent.A = true;
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationCancel(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                                nearbyDiamondAnimationComponent2.A = false;
                                                View view = nearbyDiamondAnimationComponent2.p;
                                                if (view != null) {
                                                    view.setAlpha(1.0f);
                                                }
                                                ViewGroup viewGroup2 = nearbyDiamondAnimationComponent.l;
                                                if (viewGroup2 != null) {
                                                    viewGroup2.setAlpha(1.0f);
                                                }
                                                ViewGroup viewGroup3 = nearbyDiamondAnimationComponent.l;
                                                if (viewGroup3 != null) {
                                                    viewGroup3.setTranslationY(0.0f);
                                                }
                                                NearbySkylightMaskLayout nearbySkylightMaskLayout = nearbyDiamondAnimationComponent.f8760m;
                                                if (nearbySkylightMaskLayout != null) {
                                                    nearbySkylightMaskLayout.setVisibility(4);
                                                }
                                                ViewGroup viewGroup4 = nearbyDiamondAnimationComponent.l;
                                                if (viewGroup4 != null) {
                                                    viewGroup4.setPadding(0, 0, 0, 0);
                                                }
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent2 = nearbyDiamondAnimationComponent;
                                                nearbyDiamondAnimationComponent2.A = false;
                                                View view = nearbyDiamondAnimationComponent2.p;
                                                if (view != null) {
                                                    view.setAlpha(1.0f);
                                                }
                                                ViewGroup viewGroup2 = nearbyDiamondAnimationComponent.l;
                                                if (viewGroup2 != null) {
                                                    viewGroup2.setAlpha(1.0f);
                                                }
                                                ViewGroup viewGroup3 = nearbyDiamondAnimationComponent.l;
                                                if (viewGroup3 != null) {
                                                    viewGroup3.setTranslationY(0.0f);
                                                }
                                                NearbySkylightMaskLayout nearbySkylightMaskLayout = nearbyDiamondAnimationComponent.f8760m;
                                                if (nearbySkylightMaskLayout != null) {
                                                    nearbySkylightMaskLayout.setVisibility(4);
                                                }
                                                ViewGroup viewGroup4 = nearbyDiamondAnimationComponent.l;
                                                if (viewGroup4 != null) {
                                                    viewGroup4.setPadding(0, 0, 0, 0);
                                                }
                                            }
                                        });
                                    }
                                    AnimatorSet animatorSet3 = nearbyDiamondAnimationComponent.D;
                                    if (animatorSet3 == null) {
                                        return;
                                    }
                                    animatorSet3.start();
                                }
                            }
                        });
                    }
                }
            }
        }
        if (message != null) {
            QmiHandler.removeMessages2(this.B, message.what);
        }
    }

    public final void LJLJJLL(AnimatorSet animatorSet, boolean z) {
        MutableLiveData<C1001030c30> mutableLiveData;
        C1001030c30 value;
        C999310c0E c999310c0E = this.y;
        if (c999310c0E != null && (mutableLiveData = c999310c0E.A) != null && (value = mutableLiveData.getValue()) != null && value.LIZ()) {
            C1002310c54.LIZJ("nearby_opening_animation_analyze", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", "2")));
        }
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
        }
        this.C = z;
    }

    @Override // X.InterfaceC1010030cHW
    public final void LJJIJIIJIL(AnimatorSet.Builder builder, boolean z) {
        NearbySettingResponse value;
        MutableLiveData<NearbySettingResponse> mutableLiveData;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.l != null && z) {
            C999310c0E c999310c0E = this.y;
            if (c999310c0E != null && (mutableLiveData = c999310c0E.f) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            boolean zLIZ = C995080btP.LIZ(value);
            Animator animatorLIZIZ = this.E.LIZIZ(new C1010070cHa(-this.f8759J, 0.0f, 0.0f, false, zLIZ), new C1010070cHa(0.0f, 1.0f, this.I, false, zLIZ), null);
            animatorLIZIZ.setInterpolator(new InterpolatorC836940Wld(0.6f, 0.0f, 0.4f, 1.0f));
            LJLJI(this, builder, animatorLIZIZ);
        }
    }

    @Override // X.InterfaceC1010030cHW
    public final void LJJLIIIJLLLLLLLZ(AnimatorSet.Builder builder, boolean z) throws Resources.NotFoundException {
        float translationY;
        SmartImageView smartImageView;
        ObjectAnimator objectAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.r != null) {
            if (NearbyFullThemeManager.LIZ() && (smartImageView = this.s) != null) {
                if (z) {
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView, "alpha", 0.0f, 1.0f);
                } else {
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView, "alpha", 1.0f, 0.0f);
                }
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                LJLJI(this, builder, objectAnimatorOfFloat);
            }
            if (z) {
                LJLJI(this, builder, this.E.LIZIZ(new C1010090cHc(0.0f, 0.0f), new C1010090cHc(LJL(), 1.0f), new ALambdaS907S0100000_23(this, 289)));
                return;
            }
            NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = this.r;
            if (nearbySkyLightTouchEventFrameLayout != null) {
                translationY = nearbySkyLightTouchEventFrameLayout.getTranslationY();
            } else {
                translationY = 0.0f;
            }
            Animator animatorLIZIZ = this.E.LIZIZ(new C1010090cHc(translationY, 1.0f), new C1010090cHc(0.0f, 0.0f), new ALambdaS907S0100000_23(this, 288));
            TimonTransmit.android_animation_Animator_addListener(animatorLIZIZ, new Animator.AnimatorListener() { // from class: X.0cHY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJLIL();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJLIL();
                }
            });
            LJLJI(this, builder, animatorLIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        NearbySkylightMaskLayout nearbySkylightMaskLayout;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        FrameLayout frameLayout;
        NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SmartImageView smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel;
        MutableLiveData<Float> mutableLiveData;
        MutableLiveData<NearbySettingResponse> mutableLiveData2;
        MutableLiveData<C999260c09> mutableLiveData3;
        ViewTreeObserver viewTreeObserver;
        this.j = this.a.getContextP();
        InterfaceC999480c0V interfaceC999480c0V = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
        } else {
            viewGroup = null;
        }
        this.k = viewGroup;
        if (view != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2n);
        } else {
            viewGroup2 = null;
        }
        this.l = viewGroup2;
        if (viewGroup2 != null && (viewTreeObserver = viewGroup2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.N);
        }
        if (view != null) {
            nearbySkylightMaskLayout = (NearbySkylightMaskLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2o);
        } else {
            nearbySkylightMaskLayout = null;
        }
        this.f8760m = nearbySkylightMaskLayout;
        if (view != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0u);
        } else {
            viewGroup3 = null;
        }
        this.f8761t = viewGroup3;
        if (view != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0h);
        } else {
            viewGroup4 = null;
        }
        this.u = viewGroup4;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2g);
        } else {
            frameLayout = null;
        }
        this.n = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.r2b);
        }
        if (view != null) {
            nearbySkyLightTouchEventFrameLayout = (NearbySkyLightTouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0k);
        } else {
            nearbySkyLightTouchEventFrameLayout = null;
        }
        this.r = nearbySkyLightTouchEventFrameLayout;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r1f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r1g);
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2a);
        } else {
            smartImageView = null;
        }
        this.s = smartImageView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h6n);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.I = UIUtils.dip2Px(this.j, 12.0f);
        UIUtils.dip2Px(this.j, 12.0f);
        this.f8759J = UIUtils.dip2Px(this.j, 50.0f);
        Context context = this.j;
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity nullableActivity = getNullableActivity();
        c14he.getClass();
        UIUtils.dip2Px(context, C14HE.LJ(nullableActivity));
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if (interfaceC1659530tB6 instanceof NearbyFullScreenFragmentPanel) {
            nearbyFullScreenFragmentPanel = (NearbyFullScreenFragmentPanel) interfaceC1659530tB6;
        } else {
            nearbyFullScreenFragmentPanel = null;
        }
        this.w = nearbyFullScreenFragmentPanel;
        if (interfaceC1659530tB6 instanceof InterfaceC999480c0V) {
            interfaceC999480c0V = (InterfaceC999480c0V) interfaceC1659530tB6;
        }
        this.x = interfaceC999480c0V;
        View view2 = this.o;
        if (view2 != null) {
            IMExtKt.setHeight(view2, C14HE.LJ(getNullableActivity()));
        }
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            this.y = C992520bpH.LIZ(fragmentP);
            this.a.feedPlayerContext().observer(fragmentP, this.H);
            C999310c0E c999310c0E = this.y;
            if (c999310c0E != null && (mutableLiveData3 = c999310c0E.P0) != null) {
                mutableLiveData3.observe(fragmentP, new AObjectS161S0100000_23(this, 36));
            }
            C999310c0E c999310c0E2 = this.y;
            if (c999310c0E2 != null && (mutableLiveData2 = c999310c0E2.f) != null) {
                mutableLiveData2.observe(fragmentP, new AObjectS161S0100000_23(this, 37));
            }
            C999310c0E c999310c0E3 = this.y;
            if (c999310c0E3 != null && (mutableLiveData = c999310c0E3.V0) != null) {
                mutableLiveData.observe(fragmentP, new C851403Ef(new ALambdaS907S0100000_23(this, 290)));
            }
        }
        Activity activityP = this.a.getActivityP();
        if (activityP != null) {
            IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel((FragmentActivity) activityP, getEventType());
            this.z = pinchViewModel;
            if (pinchViewModel != null) {
                pinchViewModel.Da0(getFragment(), new AObjectS161S0100000_23(this, 38));
            }
        }
    }

    public static void LJLJI(NearbyDiamondAnimationComponent nearbyDiamondAnimationComponent, AnimatorSet.Builder builder, Animator animator) {
        if (!nearbyDiamondAnimationComponent.C) {
            animator.setDuration(30L);
            animator.setStartDelay(0L);
        } else {
            animator.setDuration(300L);
        }
        Intrinsics.checkNotNullExpressionValue(builder.with(animator), "with(...)");
    }
}
