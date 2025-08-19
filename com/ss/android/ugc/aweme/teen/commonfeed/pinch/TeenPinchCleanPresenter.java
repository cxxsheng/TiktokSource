package com.ss.android.ugc.aweme.teen.commonfeed.pinch;

import X.AbstractC1306010jyu;
import X.AbstractC1330370kcC;
import X.C1298460jmj;
import X.C1304300jw9;
import X.C1304650jwi;
import X.C1305840jyd;
import X.C1318760kJT;
import X.C2305008tp;
import X.C2377609Df;
import X.C870120Xy3;
import X.InterfaceC1306000jyt;
import X.InterfaceC1308480k2t;
import Y.ATListenerS634S0100000_28;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.pinch.TeenPinchCleanPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TeenPinchCleanPresenter extends C2377609Df {
    public Aweme A;
    public InterfaceC1306000jyt e;
    public View f;
    public View g;
    public ScaleGestureDetector h;
    public GestureDetector i;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f12932m;
    public float n;
    public float o;
    public float p;
    public Float q;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12933t;
    public boolean u;
    public WidgetManager x;
    public WidgetManager y;
    public boolean z;
    public final Lazy a = TeenQuickExtKt.LIZ(this, TeenFeedStatusVM.class);
    public final Lazy b = TeenQuickExtKt.LIZIZ(this, C1305840jyd.class);
    public final Lazy c = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 741));
    public boolean d = true;
    public boolean j = true;
    public int r = -1;
    public int s = -1;
    public float v = 1.0f;
    public float w = 1.0f;
    public final Lazy B = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(559));
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 743));
    public final C870120Xy3 D = new OnUIPlayListener() { // from class: X.0Xy3
        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
            return OnUIPlayListener.CC.$default$getWrapperedListener(this);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
            OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
            OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str, int i) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPause(String str) {
            OnUIPlayListener.CC.$default$onPlayPause(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepared(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(float f) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayRelease(String str) {
            OnUIPlayListener.CC.$default$onPlayRelease(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, boolean z) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str) {
            OnUIPlayListener.CC.$default$onPlaying(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreRenderSessionMissed(String str) {
            OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
            OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekEnd(String str, boolean z) {
            OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekStart(String str, int i, float f) {
            OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSpeedChanged(String str, float f) {
            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayPrepare(String str) {
            this.a.j = false;
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            MutableLiveData<Boolean> mutableLiveData;
            C1304650jwi c1304650jwi = (C1304650jwi) this.a.c.getValue();
            if (c1304650jwi != null && (mutableLiveData = c1304650jwi.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                return;
            }
            this.a.j = true;
        }
    };

    public final TeenFeedStatusVM X() {
        return (TeenFeedStatusVM) this.a.getValue();
    }

    public final TeenBaseFeedPanel U() {
        AbstractC1306010jyu abstractC1306010jyu;
        Fragment fragment = QPresenterKt.getFragment(this);
        if (!(fragment instanceof AbstractC1306010jyu) || (abstractC1306010jyu = (AbstractC1306010jyu) fragment) == null) {
            return null;
        }
        return abstractC1306010jyu.HV();
    }

    public final Aweme W() {
        MutableLiveData<Aweme> mutableLiveData;
        C1305840jyd c1305840jyd = (C1305840jyd) this.b.getValue();
        if (c1305840jyd != null && (mutableLiveData = c1305840jyd.d) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    public final void Z() {
        View view;
        ViewParent parent;
        if (this.k) {
            return;
        }
        boolean zIsInCleanMode = TeenFeedStatusVMKt.isInCleanMode(X());
        this.f12933t = zIsInCleanMode;
        Integer numValueOf = null;
        if (!zIsInCleanMode) {
            TeenFeedStatusVM teenFeedStatusVMX = X();
            if (teenFeedStatusVMX != null) {
                TeenBaseFeedPanel teenBaseFeedPanelU = U();
                if (teenBaseFeedPanelU != null) {
                    numValueOf = Integer.valueOf(teenBaseFeedPanelU.b);
                }
                teenFeedStatusVMX.setCleanMode(numValueOf, true);
            }
        } else {
            TeenFeedStatusVM teenFeedStatusVMX2 = X();
            if (teenFeedStatusVMX2 != null) {
                TeenBaseFeedPanel teenBaseFeedPanelU2 = U();
                if (teenBaseFeedPanelU2 != null) {
                    numValueOf = Integer.valueOf(teenBaseFeedPanelU2.b);
                }
                teenFeedStatusVMX2.setCleanModeControlVis(numValueOf, false);
            }
        }
        View view2 = this.f;
        if (view2 != null && (parent = view2.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        this.k = true;
        this.w = 1.0f;
        this.v = 1.0f;
        this.u = false;
        if (!this.f12933t && (view = this.f) != null) {
            UiExtKt.LJIJJ(view);
        }
    }

    public final void Y() {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (this.f12933t) {
            if (this.u) {
                TeenFeedStatusVM teenFeedStatusVMX = X();
                if (teenFeedStatusVMX != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU = U();
                    if (teenBaseFeedPanelU != null) {
                        numValueOf = Integer.valueOf(teenBaseFeedPanelU.b);
                    } else {
                        numValueOf = null;
                    }
                    teenFeedStatusVMX.setCleanMode(numValueOf, false);
                }
                TeenFeedStatusVM teenFeedStatusVMX2 = X();
                if (teenFeedStatusVMX2 != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU2 = U();
                    if (teenBaseFeedPanelU2 != null) {
                        numValueOf2 = Integer.valueOf(teenBaseFeedPanelU2.b);
                    }
                    teenFeedStatusVMX2.mobCleanModeExit(numValueOf2);
                    return;
                }
                return;
            }
            TeenFeedStatusVM teenFeedStatusVMX3 = X();
            if (teenFeedStatusVMX3 == null) {
                return;
            }
            TeenBaseFeedPanel teenBaseFeedPanelU3 = U();
            if (teenBaseFeedPanelU3 != null) {
                numValueOf2 = Integer.valueOf(teenBaseFeedPanelU3.b);
            }
            teenFeedStatusVMX3.setCleanModeControlVis(numValueOf2, true);
            return;
        }
        TeenFeedStatusVM teenFeedStatusVMX4 = X();
        if (teenFeedStatusVMX4 != null) {
            TeenBaseFeedPanel teenBaseFeedPanelU4 = U();
            if (teenBaseFeedPanelU4 != null) {
                numValueOf2 = Integer.valueOf(teenBaseFeedPanelU4.b);
            }
            teenFeedStatusVMX4.setCleanModeControlVis(numValueOf2, true);
        }
        this.A = W();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Map<String, String> mapBuilder = V(W()).builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("pinch_zoom", mapBuilder);
    }

    public final void b0() {
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL;
        View videoView;
        View coverView;
        float translationX;
        View rootView;
        C1318760kJT dataCenter;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Fragment fragment;
        FragmentManager childFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        TeenBaseFeedPanel teenBaseFeedPanelU = U();
        Integer numValueOf5 = null;
        if (teenBaseFeedPanelU != null) {
            interfaceC1306000jytLLIIIL = teenBaseFeedPanelU.LLIIIL();
        } else {
            interfaceC1306000jytLLIIIL = null;
        }
        this.e = interfaceC1306000jytLLIIIL;
        if (interfaceC1306000jytLLIIIL != null) {
            videoView = interfaceC1306000jytLLIIIL.getVideoView();
        } else {
            videoView = null;
        }
        InterfaceC1306000jyt interfaceC1306000jyt = this.e;
        if (interfaceC1306000jyt != null) {
            coverView = interfaceC1306000jyt.getCoverView();
        } else {
            coverView = null;
        }
        this.f = videoView;
        this.g = coverView;
        float translationY = 0.0f;
        if (videoView != null) {
            translationX = videoView.getTranslationX();
        } else {
            translationX = 0.0f;
        }
        this.o = translationX;
        View view = this.f;
        if (view != null) {
            translationY = view.getTranslationY();
        }
        this.p = translationY;
        this.f12932m = this.o;
        this.n = translationY;
        this.q = Float.valueOf(translationY);
        this.r = -1;
        this.s = -1;
        WidgetManager widgetManager = this.y;
        if (widgetManager != null && (fragment = QPresenterKt.getFragment(this)) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(widgetManager);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.y = this.x;
        Fragment fragment2 = QPresenterKt.getFragment(this);
        InterfaceC1306000jyt interfaceC1306000jyt2 = this.e;
        if (interfaceC1306000jyt2 != null) {
            rootView = interfaceC1306000jyt2.getRootView();
        } else {
            rootView = null;
        }
        WidgetManager widgetManagerOf = WidgetManager.of(fragment2, rootView);
        InterfaceC1306000jyt interfaceC1306000jyt3 = this.e;
        if (interfaceC1306000jyt3 != null) {
            dataCenter = interfaceC1306000jyt3.getDataCenter();
        } else {
            dataCenter = null;
        }
        widgetManagerOf.setDataCenter(dataCenter);
        this.x = widgetManagerOf;
        if (TeenFeedStatusVMKt.isInCleanMode(X())) {
            TeenBaseFeedPanel teenBaseFeedPanelU2 = U();
            if (teenBaseFeedPanelU2 != null && teenBaseFeedPanelU2.b == 2) {
                WidgetManager widgetManager2 = this.y;
                if (widgetManager2 != null) {
                    widgetManager2.unload((AbstractC1330370kcC) this.B.getValue());
                }
                TeenFeedStatusVM teenFeedStatusVMX = X();
                if (teenFeedStatusVMX != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU3 = U();
                    if (teenBaseFeedPanelU3 != null) {
                        numValueOf4 = Integer.valueOf(teenBaseFeedPanelU3.b);
                    } else {
                        numValueOf4 = null;
                    }
                    teenFeedStatusVMX.setCleanMode(numValueOf4, true);
                }
                TeenFeedStatusVM teenFeedStatusVMX2 = X();
                if (teenFeedStatusVMX2 != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU4 = U();
                    if (teenBaseFeedPanelU4 != null) {
                        numValueOf5 = Integer.valueOf(teenBaseFeedPanelU4.b);
                    }
                    teenFeedStatusVMX2.setCleanModeControlVis(numValueOf5, true);
                }
            } else {
                TeenFeedStatusVM teenFeedStatusVMX3 = X();
                if (teenFeedStatusVMX3 != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU5 = U();
                    if (teenBaseFeedPanelU5 != null) {
                        numValueOf3 = Integer.valueOf(teenBaseFeedPanelU5.b);
                    } else {
                        numValueOf3 = null;
                    }
                    teenFeedStatusVMX3.setCleanMode(numValueOf3, false);
                }
                TeenFeedStatusVM teenFeedStatusVMX4 = X();
                if (teenFeedStatusVMX4 != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU6 = U();
                    if (teenBaseFeedPanelU6 != null) {
                        numValueOf2 = Integer.valueOf(teenBaseFeedPanelU6.b);
                    } else {
                        numValueOf2 = null;
                    }
                    teenFeedStatusVMX4.setCleanModeControlVis(numValueOf2, false);
                }
                TeenFeedStatusVM teenFeedStatusVMX5 = X();
                if (teenFeedStatusVMX5 != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU7 = U();
                    if (teenBaseFeedPanelU7 != null) {
                        numValueOf5 = Integer.valueOf(teenBaseFeedPanelU7.b);
                    }
                    teenFeedStatusVMX5.mobCleanModeExit(numValueOf5);
                }
            }
        } else {
            TeenFeedStatusVM teenFeedStatusVMX6 = X();
            if (teenFeedStatusVMX6 != null) {
                TeenBaseFeedPanel teenBaseFeedPanelU8 = U();
                if (teenBaseFeedPanelU8 != null) {
                    numValueOf = Integer.valueOf(teenBaseFeedPanelU8.b);
                } else {
                    numValueOf = null;
                }
                teenFeedStatusVMX6.setCleanMode(numValueOf, false);
            }
            TeenFeedStatusVM teenFeedStatusVMX7 = X();
            if (teenFeedStatusVMX7 != null) {
                TeenBaseFeedPanel teenBaseFeedPanelU9 = U();
                if (teenBaseFeedPanelU9 != null) {
                    numValueOf5 = Integer.valueOf(teenBaseFeedPanelU9.b);
                }
                teenFeedStatusVMX7.setCleanModeControlVis(numValueOf5, false);
            }
        }
        InterfaceC1306000jyt interfaceC1306000jyt4 = this.e;
        if (interfaceC1306000jyt4 != null) {
            interfaceC1306000jyt4.LJI(new ATListenerS634S0100000_28(this, 8));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        InterfaceC1308480k2t interfaceC1308480k2t;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        EventBusWrapper.unregister(this);
        C1305840jyd c1305840jyd = (C1305840jyd) this.b.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.LJIIL(this.D);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdatePinchView(C1304300jw9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TeenBaseFeedPanel teenBaseFeedPanelU = U();
        if (teenBaseFeedPanelU != null && event.LIZ == teenBaseFeedPanelU.b) {
            this.z = true;
            b0();
        }
    }

    public final EventMapBuilder V(Aweme aweme) {
        String aid;
        String authorUid;
        MobParams mobParams;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String enterFrom = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        TeenBaseFeedPanel teenBaseFeedPanelU = U();
        if (teenBaseFeedPanelU != null && (mobParams = teenBaseFeedPanelU.a) != null) {
            enterFrom = mobParams.getEnterFrom();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL;
        MutableLiveData<Boolean> mutableLiveData;
        LifecycleOwner lifecycleOwnerLIZLLL;
        InterfaceC1308480k2t interfaceC1308480k2t;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        EventBusWrapper.register(this);
        C1305840jyd c1305840jyd = (C1305840jyd) this.b.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.LIZ(this.D);
        }
        this.i = new GestureDetector(QPresenterKt.getContext(this), new SimpleOnGestureListenerProxy() { // from class: X.0k84
            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Integer numValueOf;
                Integer numValueOf2;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                TeenPinchCleanPresenter teenPinchCleanPresenter = this.a;
                if (teenPinchCleanPresenter.k || !TeenFeedStatusVMKt.isInCleanMode(teenPinchCleanPresenter.X())) {
                    return false;
                }
                TeenFeedStatusVM teenFeedStatusVMX = this.a.X();
                Integer numValueOf3 = null;
                if (teenFeedStatusVMX != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU = this.a.U();
                    if (teenBaseFeedPanelU != null) {
                        numValueOf2 = Integer.valueOf(teenBaseFeedPanelU.b);
                    } else {
                        numValueOf2 = null;
                    }
                    teenFeedStatusVMX.setCleanMode(numValueOf2, false);
                }
                TeenFeedStatusVM teenFeedStatusVMX2 = this.a.X();
                if (teenFeedStatusVMX2 != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU2 = this.a.U();
                    if (teenBaseFeedPanelU2 != null) {
                        numValueOf = Integer.valueOf(teenBaseFeedPanelU2.b);
                    } else {
                        numValueOf = null;
                    }
                    teenFeedStatusVMX2.setCleanModeControlVis(numValueOf, false);
                }
                TeenFeedStatusVM teenFeedStatusVMX3 = this.a.X();
                if (teenFeedStatusVMX3 != null) {
                    TeenBaseFeedPanel teenBaseFeedPanelU3 = this.a.U();
                    if (teenBaseFeedPanelU3 != null) {
                        numValueOf3 = Integer.valueOf(teenBaseFeedPanelU3.b);
                    }
                    teenFeedStatusVMX3.mobCleanModeExit(numValueOf3);
                    return true;
                }
                return true;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                float translationX;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (!this.a.k && e2.getPointerCount() == 2) {
                    this.a.Z();
                }
                if (!this.a.k || e2.getPointerCount() > 2 || Math.abs(f) > 400.0f || Math.abs(f2) > 400.0f) {
                    return false;
                }
                TeenPinchCleanPresenter teenPinchCleanPresenter = this.a;
                teenPinchCleanPresenter.o -= f;
                teenPinchCleanPresenter.p -= f2;
                View view = teenPinchCleanPresenter.f;
                float translationY = 0.0f;
                if (view != null) {
                    translationX = view.getTranslationX();
                } else {
                    translationX = 0.0f;
                }
                View view2 = this.a.f;
                if (view2 != null) {
                    translationY = view2.getTranslationY();
                }
                if (Math.abs(this.a.o - translationX) < 4.0f && Math.abs(this.a.p - translationY) < 4.0f) {
                    return false;
                }
                TeenPinchCleanPresenter teenPinchCleanPresenter2 = this.a;
                View view3 = teenPinchCleanPresenter2.f;
                if (UiExtKt.LJIIZILJ(view3) && view3 != null) {
                    view3.setTranslationX(teenPinchCleanPresenter2.o);
                    view3.setTranslationY(teenPinchCleanPresenter2.p);
                }
                View view4 = teenPinchCleanPresenter2.g;
                if (UiExtKt.LJIIZILJ(view4) && view4 != null) {
                    view4.setTranslationX(teenPinchCleanPresenter2.o);
                    view4.setTranslationY(teenPinchCleanPresenter2.p);
                }
                return true;
            }
        });
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(QPresenterKt.getContext(this), new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.0k86
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                this.a.Z();
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                TeenPinchCleanPresenter teenPinchCleanPresenter = this.a;
                if (teenPinchCleanPresenter.f != null) {
                    float scaleFactor = teenPinchCleanPresenter.w * detector.getScaleFactor();
                    teenPinchCleanPresenter.w = scaleFactor;
                    if (teenPinchCleanPresenter.v < 1.0f) {
                        teenPinchCleanPresenter.u = true;
                    }
                    if (scaleFactor < 0.5f) {
                        scaleFactor = (scaleFactor * scaleFactor * 0.5f) + (scaleFactor * 0.15f) + 0.3f;
                    }
                    teenPinchCleanPresenter.v = scaleFactor;
                    float fMin = Math.min(scaleFactor, 999.0f);
                    teenPinchCleanPresenter.v = fMin;
                    teenPinchCleanPresenter.v = Math.max(fMin, 0.3f);
                    float focusX = detector.getFocusX();
                    float focusY = detector.getFocusY();
                    teenPinchCleanPresenter.a0(focusX, focusY, teenPinchCleanPresenter.f);
                    teenPinchCleanPresenter.a0(focusX, focusY, teenPinchCleanPresenter.g);
                }
                return true;
            }
        });
        scaleGestureDetector.setQuickScaleEnabled(false);
        this.h = scaleGestureDetector;
        TeenFeedStatusVM teenFeedStatusVMX = X();
        if (teenFeedStatusVMX != null && (lifecycleOwnerLIZLLL = TeenQuickExtKt.LIZLLL(this)) != null) {
            teenFeedStatusVMX.getCleanModeEvent().observe(lifecycleOwnerLIZLLL, new C2305008tp(new ALambdaS912S0100000_28(this, 429)));
            teenFeedStatusVMX.getCleanModeControlVis().observe(lifecycleOwnerLIZLLL, new C2305008tp(new ALambdaS912S0100000_28(this, 430)));
            teenFeedStatusVMX.getCleanModeExitMob().observe(lifecycleOwnerLIZLLL, new C2305008tp(new ALambdaS912S0100000_28(this, 431)));
        }
        C1304650jwi c1304650jwi = (C1304650jwi) this.c.getValue();
        if (c1304650jwi != null && (mutableLiveData = c1304650jwi.b) != null) {
            mutableLiveData.observe(lifecycleOwner, new C2305008tp(new ALambdaS912S0100000_28(this, 432)));
        }
        TeenBaseFeedPanel teenBaseFeedPanelU = U();
        if (teenBaseFeedPanelU != null) {
            teenBaseFeedPanelU.LLI(new ViewPager.OnPageChangeListener() { // from class: X.0k8A
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    this.a.b0();
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    if (this.a.d && f == 0.0f && i2 == 0) {
                        onPageSelected(i);
                        this.a.d = false;
                    }
                }
            });
        }
        Fragment fragment = QPresenterKt.getFragment(this);
        if (fragment != null) {
            UiExtKt.LIZ(fragment, new ALambdaS859S0100000_28(this, 742));
        }
        TeenBaseFeedPanel teenBaseFeedPanelU2 = U();
        if (teenBaseFeedPanelU2 != null && (interfaceC1306000jytLLIIIL = teenBaseFeedPanelU2.LLIIIL()) != null && interfaceC1306000jytLLIIIL.LJII()) {
            b0();
        }
    }

    public final void a0(float f, float f2, View view) {
        if (UiExtKt.LJIIZILJ(view) && view != null) {
            view.setScaleX(this.v);
            view.setScaleY(this.v);
            view.setPivotX(((f - view.getTranslationX()) + this.f12932m) - view.getLeft());
            view.setPivotY(((f2 - view.getTranslationY()) + this.n) - view.getTop());
        }
    }

    public static Animator T(View view, float f, float f2, int i, int i2) {
        PropertyValuesHolder[] propertyValuesHolderArr = {PropertyValuesHolder.ofFloat("translationX", view.getTranslationX(), f), PropertyValuesHolder.ofFloat("translationY", view.getTranslationY(), f2), PropertyValuesHolder.ofFloat("scaleX", view.getScaleX(), 1.0f), PropertyValuesHolder.ofFloat("scaleY", view.getScaleY(), 1.0f), PropertyValuesHolder.ofFloat("pivotX", view.getPivotX(), view.getWidth() / 2.0f), PropertyValuesHolder.ofFloat("pivotY", view.getPivotY(), view.getHeight() / 2.0f)};
        if (i > 0 && i2 > 0) {
            PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("width", view.getWidth(), i);
            PropertyValuesHolder propertyValuesHolderOfInt2 = PropertyValuesHolder.ofInt("height", view.getHeight(), i2);
            AnimationViewWrapper animationViewWrapper = new AnimationViewWrapper(view);
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.addSpread(propertyValuesHolderArr);
            spreadBuilder.add(propertyValuesHolderOfInt);
            spreadBuilder.add(propertyValuesHolderOfInt2);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(animationViewWrapper, (PropertyValuesHolder[]) spreadBuilder.toArray(new PropertyValuesHolder[spreadBuilder.size()]));
            Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
            return objectAnimatorOfPropertyValuesHolder;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, (PropertyValuesHolder[]) Arrays.copyOf(propertyValuesHolderArr, 6));
        Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder2);
        return objectAnimatorOfPropertyValuesHolder2;
    }
}
