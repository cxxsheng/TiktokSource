package com.bytedance.ieslivestreamsdk.legacy;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RecorderManagerImpl implements IRecorderManager {
    public final LiveCore liveCore;
    public Intent mScreenIntent;
    public final boolean useLiveCore;

    private final IRecorderManager getRecorderManager() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getRecorderMgr();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void release() {
        IRecorderManager recorderManager;
        LiveStreamPrinter.INSTANCE.println("RecorderManagerImpl.release: 无参数");
        if (this.useLiveCore && (recorderManager = getRecorderManager()) != null) {
            recorderManager.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void stop() {
        IRecorderManager recorderManager;
        LiveStreamPrinter.INSTANCE.println("RecorderManagerImpl.stop: 无参数");
        if (this.useLiveCore && (recorderManager = getRecorderManager()) != null) {
            recorderManager.stop();
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public IRecorderManager.Config getConfig() {
        IRecorderManager.Config config;
        LiveStreamPrinter.INSTANCE.println("RecorderManagerImpl.getConfig: 无参数");
        if (this.useLiveCore) {
            IRecorderManager recorderManager = getRecorderManager();
            if (recorderManager != null && (config = recorderManager.getConfig()) != null) {
                return config;
            }
            return new IRecorderManager.Config();
        }
        return new IRecorderManager.Config();
    }

    private final void setMScreenIntent(Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.mScreenIntent = intent;
        configIntent(intent);
    }

    private final void configIntent(Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            IRecorderManager recorderManager = getRecorderManager();
            if (recorderManager != null) {
                Field declaredField = recorderManager.getClass().getDeclaredField("mScreenIntent");
                Intrinsics.checkNotNullExpressionValue(declaredField, "record.javaClass.getDeclaredField(\"mScreenIntent\")");
                declaredField.setAccessible(true);
                declaredField.set(recorderManager, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.leg.RecorderManagerImpl", "conint2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void addAudioTrack(AudioTrack audioTrack) {
        IRecorderManager recorderManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecorderManagerImpl.addAudioTrack: track = ");
        sb.append(audioTrack);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioTrack instanceof AudioTrackImpl) && (recorderManager = getRecorderManager()) != null) {
            recorderManager.addAudioTrack(((AudioTrackImpl) audioTrack).getAudioTrack());
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public Canvas lock(Rect rect) {
        Canvas canvasLock;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecorderManagerImpl.lock: rect = ");
        sb.append(rect);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            IRecorderManager recorderManager = getRecorderManager();
            if (recorderManager != null && (canvasLock = recorderManager.lock(rect)) != null) {
                return canvasLock;
            }
            return new Canvas();
        }
        return new Canvas();
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void removeAudioTrack(AudioTrack audioTrack) {
        IRecorderManager recorderManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecorderManagerImpl.removeAudioTrack: track = ");
        sb.append(audioTrack);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioTrack instanceof AudioTrackImpl) && (recorderManager = getRecorderManager()) != null) {
            recorderManager.removeAudioTrack(((AudioTrackImpl) audioTrack).getAudioTrack());
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void setupAudioSource(AudioCapturer audioCapturer) {
        IRecorderManager recorderManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecorderManagerImpl.setupAudioSource: capturer = ");
        sb.append(audioCapturer);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (recorderManager = getRecorderManager()) != null) {
            recorderManager.setupAudioSource(audioCapturer);
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void setupVideoSource(VideoCapturer videoCapturer) {
        IRecorderManager recorderManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecorderManagerImpl.setupVideoSource: capturer = ");
        sb.append(videoCapturer);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (recorderManager = getRecorderManager()) != null) {
            recorderManager.setupVideoSource(videoCapturer);
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void unlockAndPost(Canvas canvas) {
        IRecorderManager recorderManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecorderManagerImpl.unlockAndPost: canvas = ");
        sb.append(canvas);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (recorderManager = getRecorderManager()) != null) {
            recorderManager.unlockAndPost(canvas);
        }
    }

    public RecorderManagerImpl(LiveCore liveCore, boolean z) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
        if (z) {
            getRecorderManager();
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void start(String str, IRecorderManager.IRecorderListener iRecorderListener, IRecorderManager.Config config, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecorderManagerImpl.start: file = ");
        sb.append(str);
        sb.append(", listener = ");
        sb.append(iRecorderListener);
        sb.append(", config = ");
        sb.append(config);
        sb.append(", mode = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            configIntent(this.mScreenIntent);
            IRecorderManager recorderManager = getRecorderManager();
            if (recorderManager != null) {
                recorderManager.start(str, iRecorderListener, config, i);
            }
        }
    }
}
