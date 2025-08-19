package com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown;

import X.C0YCB;
import X.C0YCC;
import X.C1106210eme;
import X.C1318800kJX;
import X.C1318880kJf;
import X.C1318890kJg;
import X.C20092213cj;
import X.RunnableC1318860kJd;
import Y.ACallableS415S0100000_28;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseActivity;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.CountDownDispatcher;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.CountDownState;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownCancelToken;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownTaskType;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.playcontroller.TimingClosePlayController;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class CountDownDispatcher {
    public final long LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final TimingCloseType LJFF;
    public final String LJI;
    public final Function1<CountDownCancelToken, Unit> LJII;
    public final TransmitHandler LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public int LJIIJJI;
    public long LJIIL;
    public CountDownState LJIILIIL;
    public C1318800kJX LJIILJJIL;
    public String LJIILL;
    public final C1318890kJg LJIILLIIL;
    public final C0YCC LJIIZILJ;
    public final C0YCB LJIJ;
    public boolean LJIJI;

    public final void LJ() {
        int i = this.LJIIJJI;
        if (i <= 0) {
            C1318880kJf.LIZ("轮询次数到了，展示弹窗，结束任务");
            TimingCloseActivity.p = true;
            this.LJIIIIZZ.post(new RunnableC1318860kJd(this));
            LIZJ(CountDownCancelToken.COUNT_DOWN_END);
            return;
        }
        this.LJIILIIL = CountDownState.POLLING;
        this.LJIIJJI = i - 1;
        C1318800kJX c1318800kJX = this.LJIILJJIL;
        if (c1318800kJX != null) {
            c1318800kJX.LIZIZ(CountDownCancelToken.HAS_NEW_POLLING_COUNT_DOWN_TASK);
        }
        C1318800kJX c1318800kJX2 = new C1318800kJX(this.LIZJ, this.LJIIIIZZ, CountDownTaskType.POLLING, this.LJIILLIIL);
        c1318800kJX2.LJFF();
        this.LJIILJJIL = c1318800kJX2;
    }

    public final void LIZIZ() {
        this.LJIILJJIL = null;
        if (AppMonitor.INSTANCE.isAppBackground()) {
            ((TimingClosePlayController) this.LJIIIZ.getValue()).LIZIZ();
            if (PortraitSupportTimingCloseExp.LIZ()) {
                this.LJIJI = true;
                C20092213cj c20092213cj = C20092213cj.b;
                c20092213cj.LJI(this.LJIJ);
                c20092213cj.LJFF(this.LJIJ);
            } else {
                LIZJ(CountDownCancelToken.COUNT_DOWN_END);
            }
            C1318880kJf.LIZ("倒计时结束，应用当前处于后台，直接暂停播放");
            return;
        }
        C1318880kJf.LIZ("倒计时结束，应用当前处于前台");
        Task.callInBackground(new ACallableS415S0100000_28(this, 27));
    }

    public final void LIZJ(CountDownCancelToken countDownCancelToken) {
        this.LJII.invoke(countDownCancelToken);
        this.LJIILIIL = CountDownState.END;
    }

    public final void LIZ(CountDownCancelToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        C1318800kJX c1318800kJX = this.LJIILJJIL;
        if (c1318800kJX != null) {
            c1318800kJX.LIZIZ(token);
        }
        this.LJIILJJIL = null;
        this.LJIILL = "";
        C20092213cj.b.LJI(this.LJIIZILJ);
        this.LJIILIIL = CountDownState.END;
    }

    public final void LIZLLL(long j) {
        this.LJIILIIL = CountDownState.AVOID;
        C1318800kJX c1318800kJX = this.LJIILJJIL;
        if (c1318800kJX != null) {
            c1318800kJX.LIZIZ(CountDownCancelToken.HAS_NEW_AVOID_COUNT_DOWN_TASK);
        }
        C1318800kJX c1318800kJX2 = new C1318800kJX(j, this.LJIIIIZZ, CountDownTaskType.AVOID, this.LJIILLIIL);
        c1318800kJX2.LJFF();
        this.LJIILJJIL = c1318800kJX2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0YCC] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0YCB] */
    public CountDownDispatcher(long j, int i, long j2, long j3, boolean z, TimingCloseType timingCloseType, String str, Function1<? super CountDownCancelToken, Unit> onCountDownTaskFinish) {
        Intrinsics.checkNotNullParameter(timingCloseType, "timingCloseType");
        Intrinsics.checkNotNullParameter(onCountDownTaskFinish, "onCountDownTaskFinish");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = z;
        this.LJFF = timingCloseType;
        this.LJI = str;
        this.LJII = onCountDownTaskFinish;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CountDownDispatcher_<init>_mainHandler");
        this.LJIIIIZZ = transmitHandler;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(245));
        this.LJIIJ = FeedDescExternalKt.LIZLLL(AFLambdaS326S0000000_28.get$arr$(244));
        this.LJIIJJI = i;
        this.LJIIL = C1106210eme.LIZ();
        this.LJIILIIL = CountDownState.INIT;
        this.LJIILL = "";
        this.LJIILLIIL = new C1318890kJg(this);
        this.LJIIZILJ = new OnUIPlayListener() { // from class: X.0YCC
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str2, long j4, int i2) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str2, j4, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str2, long j4) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str2, j4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z2) {
                OnUIPlayListener.CC.$default$onBuffering(this, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j4, long j5, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j4, j5, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i2) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str2, manualResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str2, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str2, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str2) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str2) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j4, long j5, boolean z2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j4, j5, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str2) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str2, int i2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str2, i2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str2) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str2, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str2) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str2, int i2, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str2, i2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str2, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str2, IResolution iResolution, int i2) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str2, iResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str2, int i2, int i3) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str2, i2, i3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str2, int i2) {
                C20092213cj.b.LJI(this);
                this.a.LJIILLIIL.onFinish();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str2, long j4, long j5) {
                CountDownDispatcher countDownDispatcher = this.a;
                if (countDownDispatcher.LJIILIIL != CountDownState.PLAY_OVER) {
                    C20092213cj.b.LJI(this);
                    return;
                }
                String str3 = countDownDispatcher.LJIILL;
                if (str3 != null && str3.length() != 0) {
                    if (!Intrinsics.areEqual(this.a.LJIILL, str2)) {
                        this.a.LIZJ(CountDownCancelToken.COUNT_DOWN_END);
                        C20092213cj.b.LJI(this);
                        return;
                    }
                    return;
                }
                this.a.LJIILL = str2;
            }
        };
        this.LJIJ = new OnUIPlayListener() { // from class: X.0YCB
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str2, long j4, int i2) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str2, j4, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str2, long j4) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str2, j4);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z2) {
                OnUIPlayListener.CC.$default$onBuffering(this, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j4, long j5, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j4, j5, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i2) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str2, manualResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str2, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str2, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str2) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str2, int i2) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str2, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str2) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j4, long j5) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j4, j5);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j4, long j5, boolean z2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j4, j5, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str2) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str2, int i2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str2, i2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str2) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str2, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str2) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str2, boolean z2) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str2, int i2, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str2, i2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str2, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str2, IResolution iResolution, int i2) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str2, iResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str2, int i2, int i3) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str2, i2, i3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str2) {
                CountDownDispatcher countDownDispatcher = this.a;
                if (countDownDispatcher.LJIJI) {
                    countDownDispatcher.LJIJI = false;
                    countDownDispatcher.LIZJ(CountDownCancelToken.COUNT_DOWN_END);
                }
                C20092213cj.b.LJI(this);
            }
        };
    }
}
