package com.ss.android.ugc.aweme.o.oplayer.modules.control;

import X.C09DR;
import X.C09DT;
import X.C1683570tns;
import X.C1683650to0;
import X.C1683660to1;
import X.C869570XxA;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import X.InterfaceC2334408yZ;
import X.InterfaceC2363391HWs;
import X.RunnableC1683670to2;
import Y.AObjectS166S0100000_29;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class OControlCleanModePresenter extends OBasePlayerPresenter {
    public final C1683570tns b;
    public View c;
    public ViewPropertyAnimator d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 714));
    public final RunnableC1683670to2 f = new Runnable() { // from class: X.0to2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            QArchLiveData<Boolean> qArchLiveData;
            C09DT c09dt = (C09DT) this.a.e.getValue();
            if (c09dt != null && (qArchLiveData = c09dt.f) != null) {
                qArchLiveData.setValue(Boolean.TRUE);
            }
        }
    };
    public final AObjectS166S0100000_29 g = new AObjectS166S0100000_29(this, 168);
    public final C1683650to0 h = new InterfaceC2363391HWs() { // from class: X.0to0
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
        public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
        }

        @Override // X.InterfaceC2363391HWs
        public final void LJJLJ(MotionEvent motionEvent) {
        }

        @Override // X.InterfaceC2363391HWs
        public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        }

        @Override // X.InterfaceC2363391HWs
        public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
        }

        @Override // X.InterfaceC2363391HWs
        public final void onUp(MotionEvent motionEvent) {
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
        public final void LLIIZ(MotionEvent motionEvent) {
            QArchLiveData<Boolean> qArchLiveData;
            Boolean boolValueOf;
            QArchLiveData<Boolean> qArchLiveData2;
            Boolean value;
            C09DT c09dt = (C09DT) this.a.e.getValue();
            if (c09dt != null && (qArchLiveData = c09dt.f) != null) {
                C09DT c09dt2 = (C09DT) this.a.e.getValue();
                if (c09dt2 != null && (qArchLiveData2 = c09dt2.f) != null && (value = qArchLiveData2.getValue()) != null) {
                    boolValueOf = Boolean.valueOf(!value.booleanValue());
                } else {
                    boolValueOf = Boolean.TRUE;
                }
                qArchLiveData.setValue(boolValueOf);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
            Intrinsics.checkNotNullParameter(touchSide, "touchSide");
        }
    };
    public final C1683660to1 i = new InterfaceC2363391HWs() { // from class: X.0to1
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
        public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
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
        public final void onUp(MotionEvent motionEvent) {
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
        public void onTouchEvent(MotionEvent motionEvent) {
            C2334508ya.onTouchEvent(this, motionEvent);
            if (motionEvent != null) {
                if (motionEvent.getActionMasked() == 0) {
                    this.a.U();
                } else {
                    if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                        return;
                    }
                    this.a.T();
                }
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
            Intrinsics.checkNotNullParameter(touchSide, "touchSide");
        }
    };
    public final C869570XxA j = new InterfaceC1689750txq() { // from class: X.0XxA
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
            if (newState == DPlayerState.STATE_PLAYING) {
                this.a.T();
            }
        }
    };
    public boolean k;

    public final void T() {
        if (this.k) {
            return;
        }
        this.k = true;
        View view = this.c;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, this.f, PageSessionHandleDelay.DEFAULT);
        }
    }

    public final void U() {
        if (!this.k) {
            return;
        }
        this.k = false;
        View view = this.c;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.f);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Boolean> qArchLiveData;
        this.a = null;
        U();
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        C09DT c09dt = (C09DT) this.e.getValue();
        if (c09dt != null && (qArchLiveData = c09dt.f) != null) {
            qArchLiveData.removeObserver(this.g);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0to2] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0to0] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0to1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0XxA] */
    public OControlCleanModePresenter(C1683570tns c1683570tns) {
        this.b = c1683570tns;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        View viewViewNullable;
        DPlayerState playerState;
        QArchLiveData<Boolean> qArchLiveData;
        C09DR player;
        C09DR player2;
        InterfaceC2334408yZ gesture;
        InterfaceC2334408yZ gesture2;
        super.onBind(qModel);
        Query query = getQuery();
        if (this.b == null || (viewViewNullable = query.find(R.id.smv).viewNullable()) == null) {
            return;
        }
        this.c = viewViewNullable;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (gesture2 = interfaceC1684230tow.getGesture()) != null) {
            gesture2.LL(this.h);
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (gesture = interfaceC1684230tow2.getGesture()) != null) {
            gesture.LJJL(this.i);
        }
        InterfaceC1684230tow interfaceC1684230tow3 = this.a;
        if (interfaceC1684230tow3 != null && (player2 = interfaceC1684230tow3.getPlayer()) != null) {
            player2.LJLZ(this.j);
        }
        InterfaceC1684230tow interfaceC1684230tow4 = this.a;
        if (interfaceC1684230tow4 != null && (player = interfaceC1684230tow4.getPlayer()) != null) {
            playerState = player.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState == DPlayerState.STATE_PLAYING) {
            T();
        }
        C09DT c09dt = (C09DT) this.e.getValue();
        if (c09dt != null && (qArchLiveData = c09dt.f) != null) {
            qArchLiveData.observeForever(this.g);
        }
    }
}
