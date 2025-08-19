package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.seekbar;

import X.C094F;
import X.C09DR;
import X.C0IP2;
import X.C20055313Si;
import X.C20848816bT;
import X.C2315108vS;
import X.C2334908ye;
import X.C2335808yn;
import X.C2336908yy;
import X.C2337208z1;
import X.C846600X2x;
import X.C869350Xwo;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import X.InterfaceC2334408yZ;
import X.InterfaceC2336808yx;
import X.InterfaceC2363391HWs;
import Y.AObjectS144S0100000_4;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.seekbar.LandscapeOSeekbarBottomPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.video.simplayer.tt.DashPlayHelper;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ugc.aweme.ChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class LandscapeOSeekbarBottomPresenter extends LandscapeFragmentBasePresenter {
    public final Lazy A;
    public float B;
    public float C;
    public boolean D;
    public Long E;
    public float F;
    public long G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11095J;
    public final C869350Xwo K;
    public final C2336908yy L;
    public final AObjectS144S0100000_4 M;
    public final AObjectS144S0100000_4 N;

    /* renamed from: O, reason: collision with root package name */
    public final C2334908ye f11096O;
    public final AObjectS144S0100000_4 P;
    public int u;
    public LandscapeFeedItem v;
    public OSeekBar w;
    public boolean x;
    public int y;
    public final Lazy z;

    public final C094F LLLIILIL() {
        return (C094F) this.A.getValue();
    }

    public final C2337208z1 LLLIL() {
        return (C2337208z1) this.H.getValue();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        InterfaceC2334408yZ gesture;
        super.onUnBind();
        OSeekBar oSeekBar = this.w;
        if (oSeekBar != null) {
            C2334908ye listener = this.f11096O;
            Intrinsics.checkNotNullParameter(listener, "listener");
            C846600X2x c846600X2x = oSeekBar.E;
            c846600X2x.getClass();
            ((ArrayList) c846600X2x.a).remove(listener);
        }
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (gesture = interfaceC1684230tow.getGesture()) != null) {
            gesture.LLFF(this.L);
        }
        LLJZIJLIL().d.removeObserver(this.M);
        LLJZIJLIL().s.removeObserver(this.N);
        InterfaceC2336808yx interfaceC2336808yx = (InterfaceC2336808yx) this.f11095J.getValue();
        if (interfaceC2336808yx != null) {
            interfaceC2336808yx.d50(this.P);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Xwo] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.08yy] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.08ye] */
    public LandscapeOSeekbarBottomPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.z = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(691));
        this.A = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(692));
        this.B = -1.0f;
        this.C = -1.0f;
        this.E = -1L;
        this.F = 1.0f;
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 379));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 381));
        this.f11095J = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 380));
        this.K = new InterfaceC1689750txq() { // from class: X.0Xwo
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
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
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

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
                OSeekBar oSeekBar = this.a.w;
                if (oSeekBar != null) {
                    oSeekBar.setEnabled(true);
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
                OSeekBar oSeekBar = this.a.w;
                if (oSeekBar != null) {
                    oSeekBar.setEnabled(true);
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
                OSeekBar oSeekBar = this.a.w;
                if (oSeekBar != null) {
                    oSeekBar.setEnabled(true);
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }
        };
        this.L = new InterfaceC2363391HWs() { // from class: X.08yy
            @Override // X.InterfaceC2363391HWs
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLJ(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLIIZ(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public void onTouchEvent(MotionEvent motionEvent) {
                C2334508ya.onTouchEvent(this, motionEvent);
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIZ(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJLJJL(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILLL(C09F6 scaleParams) {
                Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
            }

            @Override // X.InterfaceC2363391HWs
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC2363391HWs
            public final void onUp(MotionEvent motionEvent) {
                NextLiveData<C2337008yz> nextLiveData;
                LandscapeOSeekbarBottomPresenter landscapeOSeekbarBottomPresenter = this.a;
                if (!landscapeOSeekbarBottomPresenter.b) {
                    return;
                }
                landscapeOSeekbarBottomPresenter.E = -1L;
                LandscapeOSeekbarBottomPresenter landscapeOSeekbarBottomPresenter2 = this.a;
                landscapeOSeekbarBottomPresenter2.D = false;
                if (landscapeOSeekbarBottomPresenter2.x) {
                    C2337208z1 c2337208z1LLLIL = landscapeOSeekbarBottomPresenter2.LLLIL();
                    if (c2337208z1LLLIL != null && (nextLiveData = c2337208z1LLLIL.f) != null) {
                        C2337008yz c2337008yz = new C2337008yz();
                        c2337008yz.LIZ = OSeekbarTrackEvent.END_TOUCH;
                        nextLiveData.postValue(c2337008yz);
                    }
                    this.a.x = false;
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(touchSide, "touchSide");
                LandscapeOSeekbarBottomPresenter landscapeOSeekbarBottomPresenter = this.a;
                if (motionEvent != null) {
                    lValueOf = Long.valueOf(motionEvent.getEventTime());
                } else {
                    lValueOf = null;
                }
                landscapeOSeekbarBottomPresenter.E = lValueOf;
            }

            /* JADX WARN: Removed duplicated region for block: B:58:0x0111 A[PHI: r3
              0x0111: PHI (r3v5 long) = (r3v3 long), (r3v7 long) binds: [B:52:0x00ef, B:44:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC2363391HWs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJL(android.view.MotionEvent r15, android.view.MotionEvent r16, float r17) {
                /*
                    Method dump skipped, instructions count: 302
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2336908yy.LJJL(android.view.MotionEvent, android.view.MotionEvent, float):void");
            }
        };
        this.M = new AObjectS144S0100000_4(this, 113);
        this.N = new AObjectS144S0100000_4(this, 112);
        this.f11096O = new SeekBar.OnSeekBarChangeListener() { // from class: X.08ye
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                int progress;
                LandscapeOSeekbarBottomPresenter landscapeOSeekbarBottomPresenter = this.a;
                if (!landscapeOSeekbarBottomPresenter.b) {
                    return;
                }
                MutableLiveData<Boolean> mutableLiveData = landscapeOSeekbarBottomPresenter.LLJZIJLIL().f;
                Boolean bool = Boolean.TRUE;
                mutableLiveData.setValue(bool);
                this.a.LLJZIJLIL().i.setValue(bool);
                MutableLiveData<Boolean> mutableLiveData2 = this.a.LLJZ().W;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.postValue(bool);
                }
                LandscapeOSeekbarBottomPresenter landscapeOSeekbarBottomPresenter2 = this.a;
                OSeekBar oSeekBar = landscapeOSeekbarBottomPresenter2.w;
                if (oSeekBar != null) {
                    progress = oSeekBar.getProgress();
                } else {
                    progress = 0;
                }
                landscapeOSeekbarBottomPresenter2.u = progress;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                LandscapeFeedItem landscapeFeedItem;
                Aweme aweme;
                Video video;
                Integer numValueOf;
                float progress;
                String aid;
                int progress2;
                int max;
                boolean z;
                DPlayerState playerState;
                boolean z2;
                LandscapeFeedItem landscapeFeedItem2;
                Aweme aweme2;
                Integer numValueOf2;
                int iIntValue;
                int i;
                Boolean boolValueOf;
                Float[] lastSlidePositionInfo;
                C2335008yf c2335008yf;
                float duration;
                C09DR player;
                Aweme aweme3;
                Integer num;
                int iIntValue2;
                List<ChapterInfo> moreChapterList;
                ChapterInfo chapterInfo;
                boolean z3;
                List<ChapterInfo> moreChapterList2;
                ChapterInfo chapterInfo2;
                String str;
                C09DR player2;
                int progress3;
                C20848816bT c20848816bTLJFF;
                C20848816bT c20848816bTLJIIJ;
                Aweme aweme4;
                int progress4;
                LandscapeOSeekbarBottomPresenter landscapeOSeekbarBottomPresenter = this.a;
                if (landscapeOSeekbarBottomPresenter.b && (landscapeFeedItem = landscapeOSeekbarBottomPresenter.v) != null && (aweme = landscapeFeedItem.getAweme()) != null && (video = aweme.getVideo()) != null && (numValueOf = Integer.valueOf(video.getDuration())) != null && numValueOf.intValue() > 0) {
                    OSeekBar oSeekBar = this.a.w;
                    if (oSeekBar != null) {
                        progress = oSeekBar.getProgress();
                    } else {
                        progress = 0.0f;
                    }
                    if (Intrinsics.areEqual(this.a.LLJZ().q4.getValue(), Boolean.TRUE)) {
                        OSeekBar oSeekBar2 = this.a.w;
                        if (oSeekBar2 != null) {
                            progress4 = oSeekBar2.getProgress();
                        } else {
                            progress4 = 0;
                        }
                        this.a.LLJZIJLIL().s.setValue(Integer.valueOf((int) ((progress4 / numValueOf.intValue()) * 10000)));
                        this.a.LLJZIJLIL().u.setValue(3);
                    }
                    ICastService iCastService = (ICastService) this.a.z.getValue();
                    LandscapeFeedItem landscapeFeedItem3 = this.a.v;
                    if (landscapeFeedItem3 != null && (aweme4 = landscapeFeedItem3.getAweme()) != null) {
                        aid = aweme4.getAid();
                    } else {
                        aid = null;
                    }
                    if (iCastService.LJIIL(aid)) {
                        OSeekBar oSeekBar3 = this.a.w;
                        if (oSeekBar3 != null) {
                            progress3 = oSeekBar3.getProgress();
                        } else {
                            progress3 = 0;
                        }
                        float fIntValue = (progress3 / numValueOf.intValue()) * 100.0f;
                        C094F c094fLLLIILIL = this.a.LLLIILIL();
                        if (c094fLLLIILIL != null && (c20848816bTLJIIJ = c094fLLLIILIL.LJIIJ()) != null) {
                            c20848816bTLJIIJ.setValue(Float.valueOf(fIntValue));
                        }
                        C094F c094fLLLIILIL2 = this.a.LLLIILIL();
                        if (c094fLLLIILIL2 != null && (c20848816bTLJFF = c094fLLLIILIL2.LJFF()) != null) {
                            c20848816bTLJFF.setValue(new C2049607tj(1, 6));
                        }
                    }
                    this.a.LLJZIJLIL().y2.setValue(Float.valueOf(progress));
                    this.a.LLJZIJLIL().d.setValue(Float.valueOf(progress));
                    MutableLiveData<Boolean> mutableLiveData = this.a.LLJZIJLIL().f;
                    Boolean bool = Boolean.FALSE;
                    mutableLiveData.setValue(bool);
                    this.a.LLJZIJLIL().i.setValue(bool);
                    MutableLiveData<Boolean> mutableLiveData2 = this.a.LLJZ().W;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.postValue(bool);
                    }
                    LandscapeOSeekbarBottomPresenter landscapeOSeekbarBottomPresenter2 = this.a;
                    OSeekBar oSeekBar4 = landscapeOSeekbarBottomPresenter2.w;
                    if (oSeekBar4 != null) {
                        progress2 = oSeekBar4.getProgress();
                    } else {
                        progress2 = 0;
                    }
                    OSeekBar oSeekBar5 = landscapeOSeekbarBottomPresenter2.w;
                    if (oSeekBar5 != null) {
                        max = oSeekBar5.getMax();
                    } else {
                        max = 0;
                    }
                    if (progress2 < landscapeOSeekbarBottomPresenter2.u) {
                        z = true;
                    } else {
                        z = false;
                    }
                    InterfaceC1684230tow interfaceC1684230tow = landscapeOSeekbarBottomPresenter2.h;
                    if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
                        playerState = player2.getPlayerState();
                    } else {
                        playerState = null;
                    }
                    if (playerState == DPlayerState.STATE_PAUSED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    OSeekBar oSeekBar6 = landscapeOSeekbarBottomPresenter2.w;
                    if (oSeekBar6 != null && oSeekBar6.isPressed() && (landscapeFeedItem2 = landscapeOSeekbarBottomPresenter2.v) != null && (aweme2 = landscapeFeedItem2.getAweme()) != null) {
                        LandscapeFeedItem landscapeFeedItem4 = landscapeOSeekbarBottomPresenter2.v;
                        String str2 = landscapeOSeekbarBottomPresenter2.LLJZ().g1;
                        Disposable disposable = ChapterUtil.LIZ;
                        List<ChapterInfo> moreChapterList3 = aweme2.getMoreChapterList();
                        if (moreChapterList3 != null && !moreChapterList3.isEmpty() && (num = aweme2.duration) != null && (iIntValue2 = num.intValue()) != 0 && max != 0) {
                            List<ChapterInfo> moreChapterList4 = aweme2.getMoreChapterList();
                            if ((moreChapterList4 == null || (chapterInfo2 = (ChapterInfo) CollectionsKt___CollectionsKt.firstOrNull((List) moreChapterList4)) == null || (str = chapterInfo2.desc) == null || str.length() == 0) && (moreChapterList = aweme2.getMoreChapterList()) != null && (chapterInfo = (ChapterInfo) CollectionsKt___CollectionsKt.firstOrNull((List) moreChapterList)) != null && chapterInfo.timestamp == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((!z3 || progress2 != 0) && (moreChapterList2 = aweme2.getMoreChapterList()) != null) {
                                int i2 = 0;
                                for (Object obj : moreChapterList2) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    if (MathKt__MathJVMKt.roundToInt((((ChapterInfo) obj).timestamp / iIntValue2) * max) == progress2) {
                                        if (z3) {
                                            numValueOf2 = Integer.valueOf(i2);
                                        } else {
                                            numValueOf2 = Integer.valueOf(i3);
                                        }
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                numValueOf2 = -2;
                            } else {
                                numValueOf2 = -2;
                            }
                        } else {
                            numValueOf2 = null;
                        }
                        Integer value = landscapeOSeekbarBottomPresenter2.LLJZ().V0.getValue();
                        if (value != null) {
                            iIntValue = value.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        C2302508tQ value2 = landscapeOSeekbarBottomPresenter2.LLJZIJLIL().v1.getValue();
                        if (value2 != null) {
                            i = value2.LIZ;
                        } else {
                            i = 0;
                        }
                        LandscapeFeedItem landscapeFeedItem5 = landscapeOSeekbarBottomPresenter2.l;
                        if (landscapeFeedItem5 != null && (aweme3 = landscapeFeedItem5.getAweme()) != null) {
                            boolValueOf = Boolean.valueOf(C2315108vS.LIZLLL(aweme3));
                        } else {
                            boolValueOf = null;
                        }
                        Boolean bool2 = Boolean.FALSE;
                        HashMap<String, String> mapLLJLILLLLZIIL = landscapeOSeekbarBottomPresenter2.LLJLILLLLZIIL();
                        mapLLJLILLLLZIIL.put("from_moment", String.valueOf(landscapeOSeekbarBottomPresenter2.u));
                        mapLLJLILLLLZIIL.put("to_moment", String.valueOf(progress2));
                        OSeekBar oSeekBar7 = landscapeOSeekbarBottomPresenter2.w;
                        if (oSeekBar7 != null) {
                            lastSlidePositionInfo = oSeekBar7.getLastSlidePositionInfo();
                        } else {
                            lastSlidePositionInfo = null;
                        }
                        C2298008sh landscapeScreenSize = C2297808sf.LIZIZ(landscapeOSeekbarBottomPresenter2.getQContext().activity());
                        Intrinsics.checkNotNullParameter(landscapeScreenSize, "landscapeScreenSize");
                        if (lastSlidePositionInfo != null && lastSlidePositionInfo.length >= 4) {
                            c2335008yf = new C2335008yf(lastSlidePositionInfo[0], lastSlidePositionInfo[1], lastSlidePositionInfo[2].floatValue(), lastSlidePositionInfo[3].floatValue(), landscapeScreenSize);
                            c2335008yf.LJFF = landscapeOSeekbarBottomPresenter2.u;
                            c2335008yf.LJI = progress2;
                            InterfaceC1684230tow interfaceC1684230tow2 = landscapeOSeekbarBottomPresenter2.h;
                            if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
                                duration = player.getDuration();
                            } else {
                                duration = 0.0f;
                            }
                            c2335008yf.LJII = duration;
                        } else {
                            c2335008yf = null;
                        }
                        C09CE.LJIILJJIL(aweme2, landscapeFeedItem4, str2, z, z2, "click_icon", numValueOf2, iIntValue, i, boolValueOf, bool2, mapLLJLILLLLZIIL, c2335008yf);
                    }
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                LandscapeOSeekbarBottomPresenter landscapeOSeekbarBottomPresenter = this.a;
                if (landscapeOSeekbarBottomPresenter.b && landscapeOSeekbarBottomPresenter.k && Intrinsics.areEqual(landscapeOSeekbarBottomPresenter.LLJZIJLIL().f.getValue(), Boolean.TRUE)) {
                    this.a.LLJZIJLIL().d.postValue(Float.valueOf(i));
                }
            }
        };
        this.P = new AObjectS144S0100000_4(this, 114);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        int duration;
        float f;
        DashVideoInfo dashVideoInfo;
        String aid;
        String aid2;
        Aweme aweme2;
        C094F c094fLLLIILIL;
        C20848816bT c20848816bTLJIIJ;
        C09DR player;
        InterfaceC2334408yZ gesture;
        LandscapeListData inputListData;
        Aweme awemeLIZ;
        Aweme aweme3;
        Video video;
        Video video2;
        LandscapeFeedItem landscapeFeedItem2;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z = qModel instanceof LandscapeFeedItem;
        Aweme aweme4 = null;
        if (z) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        this.v = landscapeFeedItem;
        if (z && (landscapeFeedItem2 = (LandscapeFeedItem) qModel) != null) {
            aweme = landscapeFeedItem2.getAweme();
        } else {
            aweme = null;
        }
        int currentPosition = 0;
        if (aweme != null && (video2 = aweme.getVideo()) != null) {
            duration = video2.getDuration();
        } else {
            duration = 0;
        }
        this.y = duration;
        if (duration == 0) {
            f = 1.0f;
        } else {
            f = duration / 60000.0f;
        }
        this.F = f;
        this.B = -1.0f;
        this.C = -1.0f;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            dashVideoInfo = video.getDashVideoInfo();
        } else {
            dashVideoInfo = null;
        }
        VideoModel videoModelLIZIZ = DashPlayHelper.LIZIZ(C20055313Si.LIZ(dashVideoInfo));
        if (videoModelLIZIZ != null) {
            try {
                C0IP2 seekTs = videoModelLIZIZ.getVideoRef().getSeekTs();
                if (seekTs != null) {
                    this.B = seekTs.LIZIZ(0) * 1000.0f;
                    this.C = seekTs.LIZIZ(1) * 1000.0f;
                }
                if (Float.isNaN(this.B)) {
                    this.B = -1.0f;
                }
                if (Float.isNaN(this.C)) {
                    this.C = -1.0f;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.new5.pre.see.lan53", "gviseets", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        ChapterUtil.LIZJ(aweme, "");
        OSeekBar oSeekBar = (OSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.srd);
        this.w = oSeekBar;
        if (oSeekBar != null) {
            oSeekBar.LIZIZ(this.f11096O);
        }
        OSeekBar oSeekBar2 = this.w;
        if (oSeekBar2 != null) {
            LandscapeStartEndDrawer landscapeStartEndDrawer = new LandscapeStartEndDrawer();
            if (LLJZ().U4 != -1.0f && LLJZ().V4 != -1.0f) {
                landscapeStartEndDrawer.markVideoStartEnd(LLJZ().U4, LLJZ().V4, this.y);
            } else {
                landscapeStartEndDrawer.markVideoStartEnd(this.B, this.C, this.y);
            }
            landscapeStartEndDrawer.attach(oSeekBar2);
        }
        LandscapeFeedItem landscapeFeedItem3 = this.v;
        if (landscapeFeedItem3 != null && (aweme3 = landscapeFeedItem3.getAweme()) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        ILandscapeDataSource iLandscapeDataSource = LLJZ().j;
        if (iLandscapeDataSource != null && (inputListData = iLandscapeDataSource.getInputListData()) != null && (awemeLIZ = inputListData.LIZ()) != null) {
            aid2 = awemeLIZ.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            currentPosition = (int) LLJZ().LLIIJLIL().getVideoInfoProvider().getCurrentPosition();
            LLJZIJLIL().y2.setValue(Float.valueOf(currentPosition));
        }
        LLJZIJLIL().b.setValue(Integer.valueOf(currentPosition));
        OSeekBar oSeekBar3 = this.w;
        if (oSeekBar3 != null) {
            oSeekBar3.setProgress(currentPosition);
        }
        OSeekBar oSeekBar4 = this.w;
        if (oSeekBar4 != null) {
            oSeekBar4.setEnabled(true);
        }
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (gesture = interfaceC1684230tow.getGesture()) != null) {
            gesture.LL(this.L);
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
            player.LJLZ(this.K);
        }
        LLJZIJLIL().c.observe(getQContext().lifecycleOwner(), new C2335808yn(new ALambdaS888S0100000_4(this, 391)));
        LLJZIJLIL().s.observe(getQContext().lifecycleOwner(), this.N);
        ICastService iCastService = (ICastService) this.z.getValue();
        LandscapeFeedItem landscapeFeedItem4 = this.v;
        if (landscapeFeedItem4 != null) {
            aweme2 = landscapeFeedItem4.getAweme();
        } else {
            aweme2 = null;
        }
        if (iCastService.LJIIJ(aweme2, LLJZ().y1, true) && (c094fLLLIILIL = LLLIILIL()) != null && (c20848816bTLJIIJ = c094fLLLIILIL.LJIIJ()) != null) {
            c20848816bTLJIIJ.observe(getQContext().lifecycleOwner(), new C2335808yn(new ALambdaS888S0100000_4(this, 390)));
        }
        InterfaceC2336808yx interfaceC2336808yx = (InterfaceC2336808yx) this.f11095J.getValue();
        if (interfaceC2336808yx != null) {
            interfaceC2336808yx.Lb1(this.P);
        }
        LandscapeFeedItem landscapeFeedItem5 = this.l;
        if (landscapeFeedItem5 != null) {
            aweme4 = landscapeFeedItem5.getAweme();
        }
        if (C2315108vS.LIZLLL(aweme4)) {
            LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new C2335808yn(new ALambdaS888S0100000_4(this, 392)));
            LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C2335808yn(new ALambdaS888S0100000_4(this, 393)));
        }
    }
}
