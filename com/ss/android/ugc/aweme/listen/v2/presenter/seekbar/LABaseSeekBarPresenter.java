package com.ss.android.ugc.aweme.listen.v2.presenter.seekbar;

import X.C0YTC;
import X.C1355390lGY;
import X.C1400400mR9;
import X.C20140813kZ;
import X.C20204113um;
import X.C20204213un;
import X.C21590019Up;
import X.C509810JsG;
import X.InterfaceC1324110kS6;
import X.InterfaceC846570X2u;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.widget.SeekBar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.ListenAwemeSeekBar;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class LABaseSeekBarPresenter extends ListenAwemeBasePresenter {
    public static final /* synthetic */ int A = 0;
    public DuxTextView i;
    public DuxTextView j;
    public DuxTextView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f10990m;
    public View n;
    public View o;
    public DuxTextView p;
    public ListenAwemeSeekBar q;
    public Long r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f10991t;
    public List<? extends ChapterInfo> u;
    public ValueAnimator v;
    public final Lazy w;
    public final C0YTC x;
    public final C20204113um y;
    public final C20204213un z;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void b0() {
        ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
        if (listenAwemeNewPlayerX != null) {
            listenAwemeNewPlayerX.LIZ(this.x);
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void c0() {
        ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
        if (listenAwemeNewPlayerX != null) {
            listenAwemeNewPlayerX.LJIIJ(this.x);
        }
        n0(null);
        this.s = 0.0f;
        ListenAwemeSeekBar listenAwemeSeekBar = this.q;
        if (listenAwemeSeekBar != null) {
            Drawable thumb = listenAwemeSeekBar.getThumb();
            if ((thumb instanceof GradientDrawable) && thumb != null) {
                d0(this.s);
            }
        }
        reset();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int f0() {
        /*
            r4 = this;
            X.13kZ r0 = r4.b
            r3 = 0
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
            if (r2 == 0) goto L23
            com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
            if (r0 == 0) goto L24
            int r0 = r0.getDuration()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L24
        L1f:
            int r3 = r1.intValue()
        L23:
            return r3
        L24:
            com.ss.android.ugc.aweme.music.model.Music r0 = r2.getMusic()
            if (r0 == 0) goto L23
            int r0 = r0.getDuration()
            int r0 = r0 * 1000
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L23
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter.f0():int");
    }

    public final void k0() {
        MutableLiveData<Boolean> mutableLiveData;
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            C1355390lGY c1355390lGYV = V();
            if (c1355390lGYV != null && (mutableLiveData = c1355390lGYV.b) != null) {
                mutableLiveData.postValue(Boolean.FALSE);
            }
            ValueAnimator valueAnimator2 = this.v;
            if (valueAnimator2 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.13uq
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.o0(false, true);
                    }
                });
                return;
            }
            return;
        }
        o0(false, true);
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        if (getFragment() != null) {
            C1355390lGY c1355390lGYV = V();
            if (c1355390lGYV != null && (mutableLiveData = c1355390lGYV.b) != null) {
                mutableLiveData.removeObserver((Observer) this.w.getValue());
            }
            ListenAwemeSeekBar listenAwemeSeekBar = this.q;
            if (listenAwemeSeekBar != null) {
                C20204113um listener = this.y;
                Intrinsics.checkNotNullParameter(listener, "listener");
                listenAwemeSeekBar.p.remove(listener);
            }
        }
    }

    public final void reset() {
        this.r = null;
        m0(0);
        DuxTextView duxTextView = this.i;
        if (duxTextView != null) {
            duxTextView.setText(i0(this, 0));
        }
        DuxTextView duxTextView2 = this.f10990m;
        if (duxTextView2 != null) {
            duxTextView2.setText(i0(this, f0() / 1000));
        }
    }

    public final void n0(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.v;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            valueAnimator2.cancel();
        }
        this.v = valueAnimator;
    }

    public final String e0(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0YTC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.13um] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.13un] */
    public LABaseSeekBarPresenter(Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 176));
        this.x = new InterfaceC1324110kS6() { // from class: X.0YTC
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
            public final void LJLLJ(float f2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f2, int i) {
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
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC1324110kS6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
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
            public final /* synthetic */ void onPlayProgressChange(float f2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f2);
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
            public final void onPlaying(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str, PlayerEvent playerEvent) {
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
            public final /* synthetic */ void onSeekStart(String str, int i, float f2) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f2) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f2);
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
            public final void onPlayProgressChange(String str, long j, long j2) {
                Aweme aweme;
                MutableLiveData<Boolean> mutableLiveData;
                C1400400mR9 c1400400mR9Y = this.a.Y();
                boolean z = false;
                if ((c1400400mR9Y != null && (mutableLiveData = c1400400mR9Y.c) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) || j < 0) {
                    return;
                }
                Long lValueOf = Long.valueOf(j);
                if (lValueOf.longValue() < j2) {
                    z = true;
                }
                String aid = null;
                if (z) {
                    j2 = lValueOf.longValue();
                }
                Long l = this.a.r;
                if (l != null) {
                    if (SystemClock.elapsedRealtime() - l.longValue() > 400) {
                        this.a.r = null;
                    } else {
                        return;
                    }
                }
                if (str == null) {
                    str = "";
                }
                C20140813kZ c20140813kZ = this.a.b;
                if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                if (Intrinsics.areEqual(str, aid)) {
                    this.a.m0((int) j2);
                    LABaseSeekBarPresenter lABaseSeekBarPresenter = this.a;
                    DuxTextView duxTextView = lABaseSeekBarPresenter.i;
                    if (duxTextView != null) {
                        duxTextView.setText(LABaseSeekBarPresenter.i0(lABaseSeekBarPresenter, (int) (j2 / 1000)));
                    }
                }
            }
        };
        this.y = new SeekBar.OnSeekBarChangeListener() { // from class: X.13um
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                int progress;
                MutableLiveData<Boolean> mutableLiveData;
                LABaseSeekBarPresenter lABaseSeekBarPresenter = this.a;
                if (seekBar != null) {
                    progress = seekBar.getProgress();
                } else {
                    progress = 0;
                }
                lABaseSeekBarPresenter.f10991t = progress;
                C1400400mR9 c1400400mR9Y = this.a.Y();
                if (c1400400mR9Y != null && (mutableLiveData = c1400400mR9Y.c) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
                this.a.o0(true, true);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                MutableLiveData<Boolean> mutableLiveData;
                boolean z;
                String str;
                this.a.r = Long.valueOf(SystemClock.elapsedRealtime());
                if (seekBar != null) {
                    LABaseSeekBarPresenter lABaseSeekBarPresenter = this.a;
                    Integer numValueOf = Integer.valueOf(seekBar.getMax());
                    if (numValueOf.intValue() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        int iIntValue = numValueOf.intValue();
                        ListenAwemeNewPlayer listenAwemeNewPlayerX = lABaseSeekBarPresenter.X();
                        if (listenAwemeNewPlayerX != null) {
                            listenAwemeNewPlayerX.LJIILIIL((seekBar.getProgress() * 100) / iIntValue);
                        }
                    }
                    ListenAwemeNewPlayer listenAwemeNewPlayerX2 = lABaseSeekBarPresenter.X();
                    if (listenAwemeNewPlayerX2 != null && listenAwemeNewPlayerX2.LJI()) {
                        listenAwemeNewPlayerX2.LJIIJJI();
                    }
                    ListenAwemeFragmentVM listenAwemeFragmentVMU = lABaseSeekBarPresenter.U();
                    if (listenAwemeFragmentVMU != null) {
                        if (seekBar.getProgress() > lABaseSeekBarPresenter.f10991t) {
                            str = "front";
                        } else {
                            str = "back";
                        }
                        EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(listenAwemeFragmentVMU, null);
                        eventMapBuilderLJIIIZ.appendParam("action_type", str);
                        eventMapBuilderLJIIIZ.appendParam("background_type", "listen_video");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_progress_bar", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "clickProgressBarEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Ljava/lang/String;)V", ProfileManager.VERSION);
                    }
                }
                C1400400mR9 c1400400mR9Y = this.a.Y();
                if (c1400400mR9Y != null && (mutableLiveData = c1400400mR9Y.c) != null) {
                    mutableLiveData.setValue(Boolean.FALSE);
                }
                this.a.k0();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                int max;
                if (z) {
                    int i2 = 0;
                    if (seekBar != null) {
                        max = seekBar.getMax();
                    } else {
                        max = 0;
                    }
                    LABaseSeekBarPresenter lABaseSeekBarPresenter = this.a;
                    DuxTextView duxTextView = lABaseSeekBarPresenter.i;
                    if (duxTextView != null) {
                        duxTextView.setText(LABaseSeekBarPresenter.i0(lABaseSeekBarPresenter, i / 1000));
                    }
                    DuxTextView duxTextView2 = this.a.j;
                    if (duxTextView2 != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(LABaseSeekBarPresenter.i0(this.a, i / 1000));
                        sb.append(" / ");
                        sb.append(LABaseSeekBarPresenter.i0(this.a, max / 1000));
                        duxTextView2.setText(sb);
                    }
                    LABaseSeekBarPresenter lABaseSeekBarPresenter2 = this.a;
                    DuxTextView duxTextView3 = lABaseSeekBarPresenter2.k;
                    if (duxTextView3 != null) {
                        List<? extends ChapterInfo> list = lABaseSeekBarPresenter2.u;
                        String str = "";
                        if (list != null) {
                            String str2 = "";
                            for (ChapterInfo chapterInfo : list) {
                                int i3 = chapterInfo.timestamp;
                                if (i3 <= i && i3 >= i2) {
                                    str2 = chapterInfo.desc;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    i2 = i3;
                                }
                            }
                            str = str2;
                        }
                        duxTextView3.setText(str);
                    }
                }
            }
        };
        this.z = new InterfaceC846570X2u() { // from class: X.13un
            @Override // X.InterfaceC846570X2u
            public final void LJL(SeekBar seekBar, int i) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                LABaseSeekBarPresenter lABaseSeekBarPresenter = this.LIZ;
                seekBar.setProgress(seekBar.getProgress() + i);
                Integer numValueOf = Integer.valueOf(seekBar.getMax());
                if (numValueOf.intValue() > 0) {
                    int iIntValue = numValueOf.intValue();
                    ListenAwemeNewPlayer listenAwemeNewPlayerX = lABaseSeekBarPresenter.X();
                    if (listenAwemeNewPlayerX != null) {
                        listenAwemeNewPlayerX.LJIILIIL((seekBar.getProgress() * 100) / iIntValue);
                    }
                }
            }
        };
    }

    public final void m0(int i) {
        ListenAwemeSeekBar listenAwemeSeekBar = this.q;
        if (listenAwemeSeekBar != null) {
            listenAwemeSeekBar.setProgress(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前");
            sb.append(i / 1000);
            sb.append("秒，总");
            sb.append(listenAwemeSeekBar.getMax() / 1000);
            sb.append((char) 31186);
            listenAwemeSeekBar.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public void Z(C20140813kZ c20140813kZ) {
        Aweme aweme;
        C1400400mR9 c1400400mR9Y;
        MutableLiveData<Boolean> mutableLiveData;
        this.i = (DuxTextView) getQuery().find(R.id.n4a).viewNullable();
        this.j = (DuxTextView) getQuery().find(R.id.n5y).viewNullable();
        this.k = (DuxTextView) getQuery().find(R.id.n32).viewNullable();
        this.l = getQuery().find(R.id.dc8).viewNullable();
        this.n = getQuery().find(R.id.ltu).viewNullable();
        this.o = getQuery().find(R.id.bha).viewNullable();
        this.p = (DuxTextView) getQuery().find(R.id.n5o).viewNullable();
        this.f10990m = (DuxTextView) getQuery().find(R.id.n4d).viewNullable();
        ListenAwemeSeekBar listenAwemeSeekBar = (ListenAwemeSeekBar) getQuery().find(R.id.n5b).view();
        C20204113um listener = this.y;
        listenAwemeSeekBar.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        listenAwemeSeekBar.p.add(listener);
        listenAwemeSeekBar.setAccessibilityUpdateListener(this.z);
        this.q = listenAwemeSeekBar;
        Fragment fragment = getFragment();
        if (fragment != null && (c1400400mR9Y = Y()) != null && (mutableLiveData = c1400400mR9Y.b) != null) {
            mutableLiveData.observe(fragment, new C509810JsG(new ALambdaS924S0100000_40(this, 167)));
        }
        if (c20140813kZ != null) {
            aweme = c20140813kZ.getAweme();
        } else {
            aweme = null;
        }
        p0(aweme);
    }

    public final void d0(float f) {
        ListenAwemeSeekBar listenAwemeSeekBar;
        int iRoundToInt;
        Resources resources;
        if (f < 0.0f || f > 1.0f || (listenAwemeSeekBar = this.q) == null) {
            return;
        }
        Context context = getView().getContext();
        if (context != null && (resources = context.getResources()) != null) {
            iRoundToInt = (int) resources.getDimension(R.dimen.__res_0x7f070717);
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        int iRoundToInt2 = iRoundToInt - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * f);
        listenAwemeSeekBar.setPadding(listenAwemeSeekBar.getPaddingStart(), iRoundToInt2, listenAwemeSeekBar.getPaddingEnd(), iRoundToInt2);
        listenAwemeSeekBar.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * f)));
        listenAwemeSeekBar.invalidate();
    }

    public void p0(Aweme aweme) {
        ListenAwemeSeekBar listenAwemeSeekBar;
        C1355390lGY c1355390lGYV;
        MutableLiveData<Boolean> mutableLiveData;
        Integer numValueOf;
        String str;
        if (aweme == null || (listenAwemeSeekBar = this.q) == null) {
            return;
        }
        listenAwemeSeekBar.setMax(f0());
        List<ChapterInfo> moreChapterList = aweme.getMoreChapterList();
        if (moreChapterList == null) {
            moreChapterList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.u = moreChapterList;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (Object obj : moreChapterList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ChapterInfo chapterInfo = (ChapterInfo) obj;
            if ((i2 != 0 || chapterInfo.timestamp != 0 || ((str = chapterInfo.desc) != null && str.length() != 0)) && (numValueOf = Integer.valueOf(chapterInfo.timestamp)) != null) {
                arrayList.add(numValueOf);
            }
            i2 = i3;
        }
        ListenAwemeSeekBar listenAwemeSeekBar2 = this.q;
        if (listenAwemeSeekBar2 != null) {
            listenAwemeSeekBar2.setChrousPoints(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : moreChapterList) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Set<String> set = C21590019Up.LIZ;
            if (C21590019Up.LIZLLL(aweme, Integer.valueOf(i))) {
                arrayList2.add(obj2);
            }
            i = i4;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((ChapterInfo) it.next()).timestamp));
        }
        ListenAwemeSeekBar listenAwemeSeekBar3 = this.q;
        if (listenAwemeSeekBar3 != null) {
            listenAwemeSeekBar3.setAdChrousPoints(arrayList3);
        }
        Fragment fragment = getFragment();
        if (fragment != null && (c1355390lGYV = V()) != null && (mutableLiveData = c1355390lGYV.b) != null) {
            mutableLiveData.observe(fragment, (Observer) this.w.getValue());
        }
        reset();
    }

    public static String i0(LABaseSeekBarPresenter lABaseSeekBarPresenter, int i) {
        lABaseSeekBarPresenter.getClass();
        if (i < 3600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(lABaseSeekBarPresenter.e0(i / 60));
            sb.append(':');
            sb.append(lABaseSeekBarPresenter.e0(i % 60));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(lABaseSeekBarPresenter.e0(i / 3600));
        sb2.append(':');
        sb2.append(i0(lABaseSeekBarPresenter, i % 3600));
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o0(boolean r8, boolean r9) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.listen.v2.widget.ListenAwemeSeekBar r0 = r7.q
            if (r0 != 0) goto L5
            return
        L5:
            android.graphics.drawable.Drawable r3 = r0.getThumb()
            boolean r0 = r3 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto L71
            android.graphics.drawable.GradientDrawable r3 = (android.graphics.drawable.GradientDrawable) r3
            if (r3 == 0) goto L71
            r3.mutate()
            float r6 = r7.s
            if (r8 == 0) goto L36
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r9 == 0) goto L2d
        L1c:
            X.0lGY r0 = r7.V()
            if (r0 == 0) goto L2d
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.b
            if (r1 == 0) goto L2d
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            r1.postValue(r0)
        L2d:
            float r0 = r7.s
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r2 = 1
            r1 = 0
            if (r0 != 0) goto L38
            return
        L36:
            r5 = 0
            goto L1c
        L38:
            r0 = 2
            float[] r0 = new float[r0]
            r0[r1] = r6
            r0[r2] = r5
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r0)
            X.13uo r0 = new X.13uo
            r0.<init>(r5, r3)
            r4.addUpdateListener(r0)
            X.13up r0 = new X.13up
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r4, r0)
            com.bytedance.dux.interpolator.SpringInterpolator r1 = new com.bytedance.dux.interpolator.SpringInterpolator
            r0 = 1082130432(0x40800000, float:4.0)
            r1.<init>(r0)
            r4.setInterpolator(r1)
            r2 = 400(0x190, double:1.976E-321)
            float r1 = (float) r2
            float r5 = r5 - r6
            float r0 = java.lang.Math.abs(r5)
            float r1 = r1 * r0
            long r0 = (long) r1
            r4.setDuration(r0)
            r4.start()
            r7.n0(r4)
            return
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter.o0(boolean, boolean):void");
    }
}
