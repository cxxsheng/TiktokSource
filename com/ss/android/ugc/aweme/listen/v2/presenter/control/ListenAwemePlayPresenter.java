package com.ss.android.ugc.aweme.listen.v2.presenter.control;

import X.C0YTF;
import X.C20140813kZ;
import X.InterfaceC1324110kS6;
import X.InterpolatorC699100RNp;
import Y.ACListenerS58S0100000_21;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.JingxuanAllScenePlayExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemePlayPresenter;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class ListenAwemePlayPresenter extends ListenAwemeBasePresenter {
    public static final Lazy<InterpolatorC699100RNp> n;
    public static final Lazy<InterpolatorC699100RNp> o;
    public static final Lazy<SpringInterpolator> p;
    public ImageView i;
    public ValueAnimator j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C0YTF f10987m;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void b0() {
        ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
        if (listenAwemeNewPlayerX != null) {
            listenAwemeNewPlayerX.LIZ(this.f10987m);
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void c0() {
        ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
        if (listenAwemeNewPlayerX != null) {
            listenAwemeNewPlayerX.LJIIJ(this.f10987m);
        }
        e0();
    }

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        n = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(626));
        o = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(624));
        p = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(625));
    }

    public final void e0() {
        Drawable drawable;
        Drawable drawableFindDrawableByLayerId;
        Drawable drawableFindDrawableByLayerId2;
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        f0(false);
        ImageView imageView = this.i;
        if (imageView != null && (drawable = imageView.getDrawable()) != null) {
            Drawable drawable2 = null;
            if (!(drawable instanceof LayerDrawable)) {
                drawable = null;
            }
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            if (layerDrawable != null && (drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.n4z)) != null) {
                if (!(drawableFindDrawableByLayerId instanceof ScaleDrawable)) {
                    drawableFindDrawableByLayerId = null;
                }
                DrawableWrapper drawableWrapper = (DrawableWrapper) drawableFindDrawableByLayerId;
                if (drawableWrapper != null && (drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.n40)) != null) {
                    if (drawableFindDrawableByLayerId2 instanceof ScaleDrawable) {
                        drawable2 = drawableFindDrawableByLayerId2;
                    }
                    DrawableWrapper drawableWrapper2 = (DrawableWrapper) drawable2;
                    if (drawableWrapper2 != null) {
                        Drawable drawableMutate = drawableWrapper.mutate();
                        drawableMutate.setAlpha(0);
                        drawableMutate.setLevel(0);
                        Drawable drawableMutate2 = drawableWrapper2.mutate();
                        drawableMutate2.setAlpha(255);
                        drawableMutate2.setLevel(10000);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YTF] */
    public ListenAwemePlayPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f10987m = new InterfaceC1324110kS6() { // from class: X.0YTF
            @Override // X.InterfaceC1324110kS6
            public final void Ii(C20140813kZ c20140813kZ, C20140813kZ c20140813kZ2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1324110kS6
            public final void jo(String str, PlayerFirstFrameEvent playerFirstFrameEvent, boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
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

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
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
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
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
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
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
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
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

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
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

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                ListenAwemeNewPlayer listenAwemeNewPlayerX;
                Aweme aweme;
                String aid = null;
                if (str == null) {
                    str = null;
                }
                C20140813kZ c20140813kZ = this.a.b;
                if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                if (Intrinsics.areEqual(str, aid) && (listenAwemeNewPlayerX = this.a.X()) != null && listenAwemeNewPlayerX.LJI()) {
                    this.a.d0(true);
                }
            }

            @Override // X.InterfaceC1324110kS6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                Aweme aweme;
                if (JingxuanAllScenePlayExp.LIZ() || ContinuePlayConditionOpt.LIZ()) {
                    C20140813kZ c20140813kZ = this.a.b;
                    if (c20140813kZ != null) {
                        aweme = c20140813kZ.getAweme();
                    } else {
                        aweme = null;
                    }
                    C1693360u3f.LJIIJ("listen_aweme", aweme, null, 0L);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                Aweme aweme;
                String aid = null;
                if (str == null) {
                    str = null;
                }
                C20140813kZ c20140813kZ = this.a.b;
                if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                if (Intrinsics.areEqual(str, aid)) {
                    this.a.d0(false);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                Aweme aweme;
                String aid = null;
                if (str == null) {
                    str = null;
                }
                C20140813kZ c20140813kZ = this.a.b;
                if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                if (Intrinsics.areEqual(str, aid)) {
                    this.a.d0(false);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                Aweme aweme;
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                if (JingxuanAllScenePlayExp.LIZ() || ContinuePlayConditionOpt.LIZ()) {
                    C20140813kZ c20140813kZ = this.a.b;
                    if (c20140813kZ != null) {
                        aweme = c20140813kZ.getAweme();
                    } else {
                        aweme = null;
                    }
                    C1693360u3f.LJIIJ("listen_aweme", aweme, null, j);
                }
            }
        };
    }

    public final void f0(boolean z) {
        Fragment fragment;
        String string;
        Fragment fragment2;
        this.l = z;
        ImageView imageView = this.i;
        if (imageView != null) {
            if (!z ? (fragment = getFragment()) == null || (string = fragment.getString(R.string.__res_0x7f115124)) == null : (fragment2 = getFragment()) == null || (string = fragment2.getString(R.string.__res_0x7f115125)) == null) {
                string = "";
            }
            imageView.setContentDescription(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        ImageView imageView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View view = getView();
        ViewGroup.LayoutParams layoutParams2 = null;
        t = 0;
        T t2 = 0;
        if (view instanceof ImageView) {
            imageView = (ImageView) view;
        } else {
            imageView = null;
        }
        this.i = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS58S0100000_21(this, 63));
        }
        if (ListenAwemeLargeFontExperiment.LIZ()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                ImageView imageView2 = this.i;
                if (imageView2 != null) {
                    layoutParams = imageView2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.setMargins(0, 0, 0, 0);
                    t2 = Unit.INSTANCE;
                }
                callResult.value = t2;
            }
            callScope.getCallResult();
        } else {
            ImageView imageView3 = this.i;
            if (imageView3 != null) {
                layoutParams2 = imageView3.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.setMargins(0, 0, 0, 0);
            }
        }
        e0();
    }

    public final void d0(boolean z) {
        final float f;
        Drawable drawable;
        Drawable drawableFindDrawableByLayerId;
        Drawable drawableFindDrawableByLayerId2;
        DrawableWrapper drawableWrapper;
        if (this.l == z) {
            return;
        }
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        f0(z);
        float f2 = this.k;
        if (z) {
            f = 0.9f;
        } else {
            f = 0.0f;
        }
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
        valueAnimatorOfFloat.setDuration((long) (900 * Math.abs((f2 - f) / 0.9d)));
        ImageView imageView = this.i;
        if (imageView != null && (drawable = imageView.getDrawable()) != null) {
            Drawable drawable2 = null;
            if (!(drawable instanceof LayerDrawable)) {
                drawable = null;
            }
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            if (layerDrawable != null && (drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.n4z)) != null) {
                if (!(drawableFindDrawableByLayerId instanceof ScaleDrawable)) {
                    drawableFindDrawableByLayerId = null;
                }
                DrawableWrapper drawableWrapper2 = (DrawableWrapper) drawableFindDrawableByLayerId;
                if (drawableWrapper2 != null && (drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.n40)) != null) {
                    if (drawableFindDrawableByLayerId2 instanceof ScaleDrawable) {
                        drawable2 = drawableFindDrawableByLayerId2;
                    }
                    DrawableWrapper drawableWrapper3 = (DrawableWrapper) drawable2;
                    if (drawableWrapper3 != null) {
                        if (z) {
                            drawableWrapper = drawableWrapper3;
                        } else {
                            drawableWrapper = drawableWrapper2;
                        }
                        final Drawable drawableMutate = drawableWrapper.mutate();
                        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                        if (!z) {
                            drawableWrapper2 = drawableWrapper3;
                        }
                        final Drawable drawableMutate2 = drawableWrapper2.mutate();
                        Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.13w5
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it) {
                                Float f3;
                                float fMin;
                                float fMax;
                                float fMax2;
                                Intrinsics.checkNotNullParameter(it, "it");
                                Object animatedValue = it.getAnimatedValue();
                                if ((animatedValue instanceof Float) && (f3 = (Float) animatedValue) != null) {
                                    float fFloatValue = f3.floatValue();
                                    this.a.k = fFloatValue;
                                    if (f > 0.0f) {
                                        fMin = Math.min(fFloatValue / 0.2f, 1.0f);
                                        float f4 = fFloatValue - 0.1f;
                                        fMax = Math.max(f4 / 0.8f, 0.0f);
                                        fMax2 = Math.max(f4 / 0.2f, 0.0f);
                                    } else {
                                        fMin = Math.min((0.9f - fFloatValue) / 0.2f, 1.0f);
                                        float f5 = 0.8f - fFloatValue;
                                        fMax = Math.max(f5 / 0.8f, 0.0f);
                                        fMax2 = Math.max(f5 / 0.2f, 0.0f);
                                    }
                                    float f6 = 1800;
                                    drawableMutate.setLevel(10000 - ((int) (ListenAwemePlayPresenter.n.getValue().getInterpolation(fMin) * f6)));
                                    Drawable drawable3 = drawableMutate;
                                    float f7 = 255;
                                    Lazy<InterpolatorC699100RNp> lazy = ListenAwemePlayPresenter.o;
                                    drawable3.setAlpha(255 - ((int) (lazy.getValue().getInterpolation(fMin) * f7)));
                                    drawableMutate2.setLevel(((int) (f6 * ListenAwemePlayPresenter.p.getValue().getInterpolation(fMax))) + 8200);
                                    drawableMutate2.setAlpha((int) (f7 * lazy.getValue().getInterpolation(fMax2)));
                                    ValueAnimator valueAnimator2 = valueAnimatorOfFloat;
                                    final ListenAwemePlayPresenter listenAwemePlayPresenter = this.a;
                                    TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.13w6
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
                                            listenAwemePlayPresenter.j = null;
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            listenAwemePlayPresenter.j = null;
                                        }
                                    });
                                }
                            }
                        });
                        valueAnimatorOfFloat.start();
                        this.j = valueAnimatorOfFloat;
                    }
                }
            }
        }
    }
}
