package com.ss.android.ugc.aweme.legoImp.task.mainProcessTask;

import X.AbstractC392601Xt;
import X.C01VX;
import X.C1237890iD2;
import X.C1238510iE2;
import X.C1238730iEO;
import X.C1256520ih5;
import X.C1259950imc;
import X.C13N2;
import X.C167500dq;
import X.C1690690tzM;
import X.C1C7B;
import X.C20101313eC;
import X.C20101413eD;
import X.C20118513gy;
import X.C334501Bk;
import X.C687002fR;
import X.C997103oM;
import Y.ARunnableS155S0000000_27;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.awemepaas_adapt.DouyinLauncherFlavorService;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.experiment.ColdBootInitPlayerKitAsyncAB;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BaseLandingPageCondition;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValueV2670;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.log.AppVideoLog;
import com.ss.android.ugc.aweme.player.dasp.DaspSignalMonitor;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.SimSmartServiceProvider;
import com.ss.android.ugc.aweme.video.WindowFocusTransmitter;
import com.ss.android.ugc.aweme.video.experiment.PlayerSettingCenterPreInit;
import com.ss.android.ugc.aweme.video.experiment.SimKitIniInWorkThreadExp;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class PlayerKitInitTask extends LegoRunStateTask {
    public static final /* synthetic */ int b = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1260));

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        try {
            NimbleWorker.checkPointStartLock(1);
            LIZ();
        } finally {
            NimbleWorker.checkPointEndLock(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return DouyinLauncherFlavorService.LJJ().LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        if (LandingPageClientExperimentValueV2670.INSTANCE.getPlayKitOpt()) {
            return (Condition) this.a.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        if (LandingPageClientExperimentValueV2670.INSTANCE.getPlayKitOpt()) {
            return ((BaseLandingPageCondition) this.a.getValue()).getPriority();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ScheduleType getScheduleType() {
        if (LandingPageClientExperimentValueV2670.INSTANCE.getPlayKitOpt() && (LegoTask.CC.$default$getState(this) & 3) == 0) {
            return ScheduleType.NORMAL_DEFAULT;
        }
        return ScheduleType.IMMEDIATELY;
    }

    public final void LIZ() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZLLL("method_init_player_kit_duration", false);
        boolean zBooleanValue = ((Boolean) ColdBootInitPlayerKitAsyncAB.LIZIZ.getValue()).booleanValue();
        if (C334501Bk.LIZ.getValue().intValue() == C334501Bk.LIZIZ) {
            ARunnableS155S0000000_27 aRunnableS155S0000000_27 = new ARunnableS155S0000000_27(58);
            if (!C1238510iE2.LIZIZ) {
                synchronized (C1238510iE2.LIZ) {
                    if (!C1238510iE2.LIZIZ) {
                        C1238510iE2.LIZJ.add(aRunnableS155S0000000_27);
                    }
                }
            }
        }
        if (new AbstractC392601Xt() { // from class: X.01BZ
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "simplayer_player_kit_init_opt";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Integer abValue() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "simplayer_player_kit_init_opt", 31744, 0));
            }
        }.getValue().intValue() > 0) {
            SimRadar.keyScan("PlayerKitInitHelper", "init", new Object[0]);
            ThreadPoolHelper.getIOExecutor().execute(new ARunnableS155S0000000_27(63));
            ArrayList<Runnable> arrayList = Cbof.LIZ;
            Lazy lazy = DaspSignalMonitor.LIZ;
            Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS155S0000000_27(64), "TASK_DASP_SIGNAL_MONITOR_START"));
        } else {
            C20118513gy.LIZIZ = zBooleanValue;
            if (zBooleanValue) {
                C20118513gy.LIZ = new SimKitConfigImpl();
                C01VX.LIZ().init(AppContextManager.INSTANCE.getApplicationContext(), C20118513gy.LIZ);
            } else if (!((Boolean) SimKitIniInWorkThreadExp.LIZ.getValue()).booleanValue()) {
                C01VX.LIZ().initInWorkThread();
            }
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.02dY
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerSettingCenterPreInit.LIZIZ(PlayerSettingCenterPreInit.LIZIZ);
                }
            });
            ArrayList<Runnable> arrayList2 = Cbof.LIZ;
            Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS155S0000000_27(54), "TASK_BRIGHTNESS_MONITOR_INIT"));
            ThreadPoolHelper.getIOExecutor().execute(new ARunnableS155S0000000_27(56));
            if (C1256520ih5.LIZIZ(3) && C1256520ih5.LIZ) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJJL();
            }
            C20101313eC.LIZIZ = new AppVideoLog();
            Set<String> set = C1237890iD2.LIZ;
            ThreadPoolExecutor threadPoolExecutorLIZ = C1237890iD2.LIZ();
            if (threadPoolExecutorLIZ != null) {
                C1C7B.LJI(threadPoolExecutorLIZ);
            }
            C20101413eD.LIZ = new WindowFocusTransmitter();
            C13N2.LIZ = new SimSmartServiceProvider();
            ABManager.getInstance().getIntValue(true, "player_enable_v3_alog", 31744, 0);
            int i = C167500dq.LIZ;
            if (i > 0) {
                C1256520ih5.LJFF = false;
                MainThreadExecutor.INSTANCE.LIZ(i, new Runnable() { // from class: X.0ih7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1256520ih5.LJFF = true;
                    }
                });
            }
            PlayerLog.LIZIZ = new PlayerLog.PlayerLogCallback() { // from class: com.ss.android.ugc.aweme.video.PlayerKitInitHelper$1
                public final AtomicInteger LIZ = new AtomicInteger(0);

                @Override // com.ss.android.ugc.aweme.player.sdk.PlayerLog.PlayerLogCallback
                public final void onLog(String str, String str2) {
                    if (C687002fR.LIZ()) {
                        CrashlyticsWrapper.log(6, str, str2);
                    }
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.PlayerLog.PlayerLogCallback
                public final void ensureNotReachHere(Throwable th, String str) {
                    String channel;
                    if (this.LIZ.get() < PlayerSettingCenter.INSTANCE.getPLAYER_IMPL_PREPARE_CUSTOM_EXCEPTION_REPORT_LIMIT()) {
                        EnsureManager.ensureNotReachHere(th, str);
                        this.LIZ.incrementAndGet();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (C01VX.LIZ() != null && C01VX.LIZ().getConfig() != null && C01VX.LIZ().getConfig().getAppConfig() != null) {
                        channel = C01VX.LIZ().getConfig().getAppConfig().getChannel();
                    } else {
                        channel = "";
                    }
                    if (!"local_test".equals(channel) && !"test".equals(channel)) {
                    } else {
                        throw new RuntimeException(th);
                    }
                }
            };
            C01VX.LIZ().addGlobalPlayListener(new OnUIPlayListener() { // from class: X.0XyN
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                    return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                    OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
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
                public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                    OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                    OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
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
                public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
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
                public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                    OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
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
                public final /* synthetic */ void onSeekStart(String str, int i2, float f) {
                    OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str, float f) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                    OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                    OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPreparePlay(String str, PlayerEvent playerEvent) {
                    boolean z;
                    InterfaceC870340XyP interfaceC870340XyP = C20083413bJ.LIZ;
                    if (str != null && playerEvent != null && interfaceC870340XyP != null) {
                        if (playerEvent.LJIIIIZZ != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC870340XyP.LIZ(str, z);
                    }
                }
            });
            Lazy lazy2 = DaspSignalMonitor.LIZ;
            Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS155S0000000_27(57), "TASK_DASP_SIGNAL_MONITOR_START"));
        }
        c1259950imc.LJI("method_init_player_kit_duration", false);
    }
}
