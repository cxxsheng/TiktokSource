package com.tt.miniapp.video.sr;

import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.component.nativeview.api.DefinitionEntity;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.VideoView;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.plugin.feature.debug.VideoDebugPlugin;
import com.tt.miniapp.video.report.VideoReportLogic;
import com.tt.miniapp.video.strategy.VideoStrategyCenter;
import com.tt.miniapp.video.strategy.module.impl.VideoSrStrategyModule;
import com.tt.miniapp.video.utils.VideoLogger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class VideoSrHandler {
    public static final Companion Companion = new Companion();
    public String TAG;
    public final BdpAppContext appContext;
    public final Handler checkSrStatusHandler;
    public final TTBaseVideoController controller;
    public int currState;
    public final LinkedList<Runnable> eventQueue;
    public int lastState;
    public final VideoReportLogic reporter;
    public TTVideoEngine videoEngine;

    public static final class Companion {
    }

    public final int getErrorCode(int i) {
        if (i == -7892) {
            return 4;
        }
        if (i == -7891) {
            return 5;
        }
        switch (i) {
            case -7898:
            case -7896:
                return 1;
            case -7897:
                return 3;
            default:
                return 2;
        }
    }

    public final boolean isSupportVideoSr() {
        int i = this.currState;
        if (i == 1 || i == 3 || i == 4) {
            return true;
        }
        return false;
    }

    public final void onPlay() {
        if (!this.eventQueue.isEmpty() && !this.controller.isNeedAutoPause()) {
            Iterator<Runnable> it = this.eventQueue.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            this.eventQueue.clear();
        }
    }

    private final File makeSrDir(String str) {
        File tempDir = PathUtil.getTempDir(this.appContext.getApplicationContext());
        File file = new File(tempDir, str);
        if (!file.exists() && !file.mkdirs()) {
            return tempDir;
        }
        return file;
    }

    public final String getErrorMsg(int i) {
        String str;
        if (i == 0) {
            return "";
        }
        switch (i) {
            case 1:
                str = "initFail";
                break;
            case 2:
            default:
                str = "executeFail";
                break;
            case 3:
                str = "playNotCall";
                break;
            case 4:
                str = "FPSNotSupport";
                break;
            case 5:
                str = "resolutionNotSupport";
                break;
            case 6:
                str = "permissionDenied";
                break;
            case 7:
                str = "invalidSourceType";
                break;
            case 8:
                str = "playBackSpeedInvalid";
                break;
            case 9:
                str = "userDisabled";
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" code:");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public final void onPlaybackRateChange(float f) {
        if (this.currState == -1) {
            return;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SR] onPlaybackRateChange, speed: ");
        sb.append(f);
        sb.append(", current state: ");
        sb.append(this.currState);
        VideoLogger.i(str, StringBuilderCache.release(sb));
        if (!((VideoSrStrategyModule) VideoStrategyCenter.INSTANCE.getModule(VideoSrStrategyModule.class)).isSupportedPlaybackRate(f)) {
            int i = this.currState;
            if (i != 1) {
                if (i != 2 && i != 4) {
                    if (i == 3) {
                        VideoLogger.i(this.TAG, "[SR] close sr due to playback rate change");
                        TTVideoEngine tTVideoEngine = this.videoEngine;
                        Intrinsics.checkNotNull(tTVideoEngine);
                        tTVideoEngine.openTextureSR(true, false);
                        this.currState = 5;
                        notifySrStatusChange(false, 8);
                        return;
                    }
                    return;
                }
            } else {
                QmiHandler.removeCallbacksAndMessages2(this.checkSrStatusHandler, null);
            }
            this.currState = 5;
            notifySrStatusChange(false, 8);
        }
    }

    private final void checkSrStatus(final Function0<Unit> function0, final Function1<? super Integer, Unit> function1) {
        this.checkSrStatusHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.video.sr.VideoSrHandler.checkSrStatus.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TTVideoEngine tTVideoEngine = VideoSrHandler.this.videoEngine;
                Intrinsics.checkNotNull(tTVideoEngine);
                boolean zIsplaybackUsedSR = tTVideoEngine.isplaybackUsedSR();
                TTVideoEngine tTVideoEngine2 = VideoSrHandler.this.videoEngine;
                Intrinsics.checkNotNull(tTVideoEngine2);
                int intOption = tTVideoEngine2.getIntOption(660);
                VideoLogger.i(VideoSrHandler.this.TAG, "[SR] checkSrStatus, is playback sr:", Boolean.valueOf(zIsplaybackUsedSR), "reason:", Integer.valueOf(intOption));
                if (zIsplaybackUsedSR) {
                    VideoLogger.i(VideoSrHandler.this.TAG, "[SR] open sr success");
                    VideoSrHandler.this.currState = 3;
                    function0.invoke();
                    VideoSrHandler.this.notifySrStatusChange(true, 0);
                    return;
                }
                String str = VideoSrHandler.this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[SR] open sr fail, reason: ");
                sb.append(intOption);
                VideoLogger.i(str, StringBuilderCache.release(sb));
                VideoSrHandler videoSrHandler = VideoSrHandler.this;
                videoSrHandler.currState = 5;
                int errorCode = videoSrHandler.getErrorCode(intOption);
                function1.invoke(Integer.valueOf(errorCode));
                VideoSrHandler.this.notifySrStatusChange(false, errorCode);
            }
        }, ((VideoSrStrategyModule) VideoStrategyCenter.INSTANCE.getModule(VideoSrStrategyModule.class)).getCheckDelayTime());
    }

    private final void closeSrChecked(int i, int i2) {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine == null) {
            return;
        }
        VideoLogger.i(this.TAG, "[SR] close sr");
        tTVideoEngine.openTextureSR(true, false);
        this.currState = i;
        notifySrStatusChange(false, i2);
    }

    public final void notifySrDebugInfoChange(boolean z, int i) {
        String str;
        VideoDebugPlugin.Companion companion = VideoDebugPlugin.Companion;
        TTBaseVideoController tTBaseVideoController = this.controller;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        companion.notifyDebugInfoChanged(tTBaseVideoController, 7, "sr", str, true);
        companion.notifyDebugInfoChanged(this.controller, 7, MiPushCommandMessage.KEY_REASON, String.valueOf(i), true);
    }

    public final void notifySrStatusChange(final boolean z, final int i) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapp.video.sr.VideoSrHandler$notifySrStatusChange$task$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoView.EventSubscriber eventsSubscriber = this.this$0.controller.getEventsSubscriber();
                boolean z2 = z;
                int i2 = i;
                eventsSubscriber.onEvent(new VideoEvents.OnVideoSuperResolutionResultChange(z2, i2, this.this$0.getErrorMsg(i2)));
                this.this$0.notifySrDebugInfoChange(z, i);
            }
        };
        if (this.controller.isVideoPlaying() && !this.controller.isNeedAutoPause()) {
            runnable.run();
        } else {
            this.eventQueue.offer(runnable);
        }
    }

    public final void reset(TTVideoEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        VideoLogger.i(this.TAG, "[SR] reset, error code:", Integer.valueOf(i));
        this.lastState = -1;
        this.currState = -1;
        this.videoEngine = engine;
        QmiHandler.removeCallbacksAndMessages2(this.checkSrStatusHandler, null);
        this.eventQueue.clear();
        notifySrDebugInfoChange(false, -1);
    }

    public final void init(TTVideoEngine engine, VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(entity, "entity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entity.videoComponentId);
        sb.append("_VideoSrHandler");
        String strRelease = StringBuilderCache.release(sb);
        this.TAG = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[SR] video sr init, engine: ");
        sb2.append(engine);
        sb2.append(", enabled: ");
        sb2.append(entity.enableSuperResolution);
        sb2.append(", curr state: ");
        sb2.append(this.currState);
        VideoLogger.i(strRelease, StringBuilderCache.release(sb2));
        this.lastState = this.currState;
        this.currState = 0;
        this.videoEngine = engine;
        QmiHandler.removeCallbacksAndMessages2(this.checkSrStatusHandler, null);
        this.eventQueue.clear();
        engine.openTextureSR(true, true);
        engine.ignoreSRResolutionLimit(true);
        engine.setSrMaxTextureSize(1300, 1300);
        engine.asyncInitSR(true);
        engine.dynamicControlSR(true);
        Bundle bundle = new Bundle();
        bundle.putInt("effect_type", 5);
        bundle.putInt("action", 21);
        bundle.putInt("enable_bmf", 1);
        bundle.putInt("srAlgType", ((VideoSrStrategyModule) VideoStrategyCenter.INSTANCE.getModule(VideoSrStrategyModule.class)).getAlgorithmType());
        bundle.putInt("sr_backend", 3);
        bundle.putInt("scale_type", 1);
        bundle.putInt("pool_size", 2);
        bundle.putInt("use_bmf_component", 1);
        bundle.putInt("bmf_direct_invoke", 1);
        bundle.putString("oclModleName", "oclModuleName");
        bundle.putString("dspModleName", "dspModuleName");
        File fileMakeSrDir = makeSrDir("video/sr/");
        File fileMakeSrDir2 = makeSrDir("video/sr/cache/");
        bundle.putString("kernelBinPath", fileMakeSrDir.getAbsolutePath());
        bundle.putString("programCacheDir", fileMakeSrDir2.getAbsolutePath());
        engine.setEffect(bundle);
    }

    public final void updateEntity(VideoModelWrap videoModelWrap, VideoModelWrap newEntity) {
        Intrinsics.checkNotNullParameter(newEntity, "newEntity");
        if (videoModelWrap != null && videoModelWrap.enableSuperResolution == newEntity.enableSuperResolution) {
            return;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SR] update entity, enabled: ");
        sb.append(newEntity.enableSuperResolution);
        sb.append(", state: ");
        sb.append(this.currState);
        VideoLogger.i(str, StringBuilderCache.release(sb));
        if (newEntity.enableSuperResolution) {
            int i = this.currState;
            if (i == 4) {
                VideoLogger.i(this.TAG, "[SR] open sr");
                TTVideoEngine tTVideoEngine = this.videoEngine;
                Intrinsics.checkNotNull(tTVideoEngine);
                tTVideoEngine.openTextureSR(true, true);
                this.currState = 1;
                checkSrStatus(AFLambdaS345S0000000_47.get$arr$(146), AFLambdaS365S0000000_12.get$arr$(930));
                return;
            }
            if (i != -1 && i != 2 && i != 5) {
                return;
            }
            notifySrStatusChange(false, 2);
            return;
        }
        int i2 = this.currState;
        if (i2 != 1) {
            if (i2 != 3) {
                if (i2 != -1 && i2 != 2 && i2 != 5) {
                    return;
                }
                notifySrStatusChange(false, 2);
                return;
            }
        } else {
            QmiHandler.removeCallbacksAndMessages2(this.checkSrStatusHandler, null);
        }
        closeSrChecked(4, 9);
    }

    public final void reportSrResult(VideoModelWrap videoModelWrap, boolean z, int i) {
        this.reporter.reportVideoSrResult(videoModelWrap, z, i, getErrorMsg(i));
    }

    public VideoSrHandler(BdpAppContext appContext, TTBaseVideoController controller, VideoReportLogic reporter) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        this.appContext = appContext;
        this.controller = controller;
        this.reporter = reporter;
        this.TAG = "VideoSrHandler";
        this.lastState = -1;
        this.currState = -1;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoSrHandler_<init>_checkSrStatusHandler");
        this.checkSrStatusHandler = transmitHandler;
        this.eventQueue = new LinkedList<>();
    }

    public final void onRenderStart(VideoModelWrap entity, PlaybackParams params, int i, int i2) {
        Integer numValueOf;
        int i3;
        int i4;
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(params, "params");
        VideoStrategyCenter videoStrategyCenter = VideoStrategyCenter.INSTANCE;
        boolean enabled = ((VideoSrStrategyModule) videoStrategyCenter.getModule(VideoSrStrategyModule.class)).getEnabled();
        String str = this.TAG;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SR] onRenderStart, enabled: ");
        sb.append(enabled);
        sb.append(", video sr state: ");
        sb.append(this.currState);
        sb.append(", entity: ");
        sb.append(System.identityHashCode(entity));
        sb.append(", current definition: ");
        sb.append(entity.currentResolution);
        sb.append(", definition size: ");
        DefinitionEntity definitionEntity = entity.definition;
        if (definitionEntity != null && (jSONArray = definitionEntity.list) != null) {
            numValueOf = Integer.valueOf(jSONArray.length());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        VideoLogger.i(str, objArr);
        if (enabled && (i3 = this.currState) <= 0) {
            if (entity.currentResolution != null) {
                if (i3 == -1) {
                    i4 = 6;
                } else {
                    TTVideoEngine tTVideoEngine = this.videoEngine;
                    if (tTVideoEngine == null) {
                        return;
                    }
                    float floatOption = tTVideoEngine.getFloatOption(70);
                    String str2 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[SR] onRenderStart, video sr state: ");
                    sb2.append(this.currState);
                    sb2.append(", videoWidth: ");
                    sb2.append(i);
                    sb2.append(", videoHeight: ");
                    sb2.append(i2);
                    sb2.append(", videoFps: ");
                    sb2.append(floatOption);
                    VideoLogger.i(str2, StringBuilderCache.release(sb2));
                    if (i != 0 && i2 != 0 && floatOption != 0.0f) {
                        QmiHandler.removeCallbacksAndMessages2(this.checkSrStatusHandler, null);
                        int iCheckVideoIsSupportSr = ((VideoSrStrategyModule) videoStrategyCenter.getModule(VideoSrStrategyModule.class)).checkVideoIsSupportSr(this.appContext, params, i, i2, floatOption);
                        if (iCheckVideoIsSupportSr == 0) {
                            String str3 = this.TAG;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[SR] video supports sr, enabled: ");
                            sb3.append(entity.enableSuperResolution);
                            VideoLogger.i(str3, StringBuilderCache.release(sb3));
                            if (entity.enableSuperResolution) {
                                ((VideoSrStrategyModule) videoStrategyCenter.getModule(VideoSrStrategyModule.class)).addOpenSrCount();
                                this.currState = 1;
                                checkSrStatus(new ALambdaS572S0200000_47(this, entity, 63), new ALambdaS519S0200000_47(this, entity, 31));
                                return;
                            } else {
                                closeSrChecked(4, 9);
                                reportSrResult(entity, false, 9);
                                return;
                            }
                        }
                        String str4 = this.TAG;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[SR] video not supports sr, error code: ");
                        sb4.append(iCheckVideoIsSupportSr);
                        VideoLogger.i(str4, StringBuilderCache.release(sb4));
                        if (this.currState == 1) {
                            this.reporter.reportVideoSrResult(entity, false, iCheckVideoIsSupportSr, getErrorMsg(iCheckVideoIsSupportSr));
                        }
                        closeSrChecked(2, iCheckVideoIsSupportSr);
                        reportSrResult(entity, false, iCheckVideoIsSupportSr);
                        return;
                    }
                    return;
                }
            } else {
                i4 = 7;
            }
            reportSrResult(entity, false, i4);
            if (entity.enableSuperResolution) {
                notifySrStatusChange(false, i4);
            } else {
                notifySrStatusChange(false, 9);
            }
        }
    }
}
