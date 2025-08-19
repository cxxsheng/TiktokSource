package com.tt.miniapp.service.audiocross;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.media.AudioService;
import com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.event.Event;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes30.dex */
public class AudioCrossServiceImpl extends ContextService<BdpAppContext> {
    public volatile ConcurrentLinkedDeque<AudioStatus> allAudioStatusQueueComming;
    public CopyOnWriteArrayList<AudioStatus> allAudioStatusStack;
    public Runnable checkAudioCross;
    public final Object commingStatusLock;
    public volatile AtomicBoolean isRunning;
    public final AudioService mAudioService;
    public final BackgroundAudioService mBackgroundAudioService;
    public final BgAudioManagerClient mBgAudioManagerClient;
    public final ForeBackgroundService mForeBackgroundService;
    public final NativeComponentService mNativeComponentService;

    /* renamed from: com.tt.miniapp.service.audiocross.AudioCrossServiceImpl$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] $SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioStatusState;
        public static final /* synthetic */ int[] $SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioType;

        static {
            int[] iArr = new int[AudioStatus.AudioStatusState.values().length];
            $SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioStatusState = iArr;
            try {
                iArr[AudioStatus.AudioStatusState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.se.audiocross.AudioCrossServiceImpl$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioStatusState[AudioStatus.AudioStatusState.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.se.audiocross.AudioCrossServiceImpl$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            int[] iArr2 = new int[AudioStatus.AudioType.values().length];
            $SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioType = iArr2;
            try {
                iArr2[AudioStatus.AudioType.AD.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.se.audiocross.AudioCrossServiceImpl$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioType[AudioStatus.AudioType.COMPONENT.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.se.audiocross.AudioCrossServiceImpl$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioType[AudioStatus.AudioType.BACKGROUND_AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.se.audiocross.AudioCrossServiceImpl$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioType[AudioStatus.AudioType.INNER_AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.m.se.audiocross.AudioCrossServiceImpl$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private void commingNewAudioStatus(AudioStatus audioStatus) {
        this.allAudioStatusQueueComming.remove(audioStatus);
        this.allAudioStatusQueueComming.add(audioStatus);
    }

    public BaseAppComponent getBaseAppComponent(String str) {
        BaseAppComponent componentV1 = this.mNativeComponentService.getComponentV1(str);
        if (componentV1 == null) {
            try {
                componentV1 = this.mNativeComponentService.getComponent(Integer.parseInt(str));
                return componentV1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.se.audiocross.AudioCrossServiceImpl", "getBaseAppComponent", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getComponentV1 error:");
                sb.append(e.getMessage());
                BdpLogger.e("AudioCrossServiceImpl", StringBuilderCache.release(sb));
            }
        }
        return componentV1;
    }

    public AudioCrossServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.commingStatusLock = new Object();
        this.mNativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
        this.mBgAudioManagerClient = new BgAudioManagerClient(getAppContext(), null);
        this.mForeBackgroundService = (ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class);
        this.mAudioService = (AudioService) getAppContext().getService(AudioService.class);
        this.mBackgroundAudioService = (BackgroundAudioService) getAppContext().getService(BackgroundAudioService.class);
        this.allAudioStatusStack = new CopyOnWriteArrayList<>();
        this.allAudioStatusQueueComming = new ConcurrentLinkedDeque<>();
        this.isRunning = new AtomicBoolean(false);
        this.checkAudioCross = new Runnable() { // from class: com.tt.miniapp.service.audiocross.AudioCrossServiceImpl.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:126:0x008b A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:128:0x003c A[SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 896
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.service.audiocross.AudioCrossServiceImpl.AnonymousClass1.run():void");
            }
        };
    }

    public boolean pauseAudio(AudioStatus audioStatus) {
        final boolean[] zArr = {false};
        int i = AnonymousClass6.$SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioType[audioStatus.audioType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    int length = audioStatus.audioType.value.length() + 1;
                    String str = audioStatus.componentId;
                    if (str != null && str.length() > length) {
                        try {
                            this.mAudioService.operateAudio(Integer.parseInt(audioStatus.componentId.substring(length)), AudioService.Companion.getCOMMAND_PAUSE(), new AudioService.ResultLessCallback() { // from class: com.tt.miniapp.service.audiocross.AudioCrossServiceImpl.5
                                @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultLessCallback
                                public void onSucceed() {
                                    BdpLogger.i("AudioCrossServiceImpl", "pauseAudio innerAudio succeed");
                                    zArr[0] = true;
                                }

                                @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultLessCallback
                                public void onFailed(int i2, String str2) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("pauseAudio innerAudio failed, cause: ");
                                    sb.append(i2);
                                    sb.append(", extraMsg: ");
                                    sb.append(str2);
                                    BdpLogger.e("AudioCrossServiceImpl", StringBuilderCache.release(sb));
                                }
                            }, new Object[0]);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.se.audiocross.AudioCrossServiceImpl", "pauau", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pauseAudio innerAudio failed, cause: ");
                            sb.append(e.getMessage());
                            BdpLogger.e("AudioCrossServiceImpl", StringBuilderCache.release(sb));
                        }
                    }
                }
            } else {
                this.mBackgroundAudioService.pauseBgAudio();
            }
        } else {
            BaseAppComponent baseAppComponent = getBaseAppComponent(audioStatus.componentId);
            if (baseAppComponent != null) {
                baseAppComponent.onAdStateChange("other", AudioStatus.AudioStatusState.PLAYING);
                zArr[0] = true;
            } else {
                mpAudioCrossDetectError(getAppContext(), audioStatus.componentName, audioStatus.componentId, audioStatus.shareMode.getValue(), "组件不存在，直接移除");
            }
        }
        return zArr[0];
    }

    public synchronized void sendAudioStatus(AudioStatus audioStatus) {
        if (!BdpAudioCrossConfig.INSTANCE.getCrossTalkOpt()) {
            return;
        }
        synchronized (this.commingStatusLock) {
            if (!audioStatus.forBackGround.booleanValue()) {
                if (audioStatus.isLive()) {
                    if (this.allAudioStatusStack.contains(audioStatus)) {
                        this.allAudioStatusQueueComming.remove(audioStatus);
                    } else {
                        commingNewAudioStatus(audioStatus);
                    }
                } else if (this.allAudioStatusStack.contains(audioStatus)) {
                    commingNewAudioStatus(audioStatus);
                } else if (this.allAudioStatusQueueComming.contains(audioStatus)) {
                    this.allAudioStatusQueueComming.remove(audioStatus);
                }
                if (this.allAudioStatusQueueComming.size() == 0 || this.allAudioStatusQueueComming.size() + this.allAudioStatusStack.size() < 2) {
                    return;
                }
            } else if (this.allAudioStatusStack.size() == 0 && this.allAudioStatusQueueComming.size() == 0) {
                BdpLogger.i("AudioCrossServiceImpl", "退后台，不触发监测：没有组件运行");
                return;
            } else {
                commingNewAudioStatus(audioStatus);
                BdpLogger.i("AudioCrossServiceImpl", "退后台，准备触发检测");
            }
            if (this.isRunning.compareAndSet(false, true)) {
                BdpPool.execute(new BdpTask(BdpTask.TaskType.CPU, r6.getDetectDelayTime(), true, this.checkAudioCross));
            }
        }
    }

    public void onAdStateChange(String str, int i, AudioStatus.AudioStatusState audioStatusState) {
        AudioStatus audioStatus = new AudioStatus();
        audioStatus.audioType = AudioStatus.AudioType.AD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(i);
        audioStatus.componentId = StringBuilderCache.release(sb);
        audioStatus.componentName = str;
        audioStatus.state = audioStatusState;
        audioStatus.shareMode = BDPAudioFocusRequest.ShareMode.DEFAULT;
        sendAudioStatus(audioStatus);
        if (BdpAudioCrossConfig.INSTANCE.enableMpIdAdOpt(getAppContext().getAppInfo().getAppId())) {
            int i2 = AnonymousClass6.$SwitchMap$com$tt$miniapp$component$nativeview$AudioStatus$AudioStatusState[audioStatusState.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 && !this.mForeBackgroundService.isBackgroundOrGoingBackground()) {
                    this.mNativeComponentService.onAdStateChange(str, audioStatusState);
                    this.mAudioService.onEnterForeground();
                    this.mBackgroundAudioService.playBgAudio();
                    return;
                }
                return;
            }
            this.mNativeComponentService.onAdStateChange(str, audioStatusState);
            this.mAudioService.onEnterBackground();
            this.mBgAudioManagerClient.pause(null);
            this.mBackgroundAudioService.pauseBgAudio();
        }
    }

    public static void mpAudioCrossDetectError(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4) {
        Event.Builder builder = Event.builder("mp_on_audio_cross_talk_error", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.service.audiocross.AudioCrossServiceImpl.4
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("componentName", str);
                kv("componentId", str2);
                kv("shareMode", str3);
                kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, str4);
            }
        });
        builder.flush();
    }

    public static void mpOnAudioCrossTalkError(BdpAppContext bdpAppContext, final String str, final int i, final String str2, final String str3) {
        Event.Builder builder = Event.builder("mp_audio_cross_detect_error", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.service.audiocross.AudioCrossServiceImpl.3
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("componentName", str);
                kv("errorCode", Integer.valueOf(i));
                kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
                kv("errorType", str3);
            }
        });
        builder.flush();
    }

    public static void mpAudioCrossDetect(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        Event.Builder builder = Event.builder("mp_audio_cross_detect", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.service.audiocross.AudioCrossServiceImpl.2
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("componentNames", str);
                kv("componentIds", str2);
                kv("shareModes", str3);
                kv(MiPushCommandMessage.KEY_REASON, str4);
                kv("dealed", str5);
                kv("notDealed", str6);
            }
        });
        builder.flush();
    }
}
