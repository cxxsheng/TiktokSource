package com.bytedance.ieslivestreamsdk.legacy;

import X.InterfaceC644060P7x;
import X.RunnableC643940P7l;
import X.RunnableC643960P7n;
import X.RunnableC643970P7o;
import android.media.AudioManager;
import android.os.Handler;
import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.WrapperNativeAudioBuffer;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.audio.AudioFocusChangedCallBackInfo;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioDeviceModuleStats;
import com.ss.avframework.engine.AudioProcessor;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.utils.TEBundle;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AudioDeviceModuleImpl2 extends AudioDeviceModule {
    public final com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule adm;
    public AudioSinkWrapper recordingCallback;
    public final Map<AudioSink, AudioSinkWrapper> audioSinkMap = new LinkedHashMap();
    public final Map<AudioDeviceModule.AudioFocusChangedCallBack, AudioFocusChangedCallBackWrapper> audioFocusCallbackMap = new LinkedHashMap();

    public static final class AudioInfoObserverWrapper implements AudioDeviceModule.AudioInfoObserver {
        public final AudioDeviceModule.AudioInfoObserver observer;

        public final AudioDeviceModule.AudioInfoObserver getObserver() {
            return this.observer;
        }

        public AudioInfoObserverWrapper(AudioDeviceModule.AudioInfoObserver audioInfoObserver) {
            this.observer = audioInfoObserver;
        }

        public void onAudioAEDStateUpdate(int i) {
            AudioDeviceModule.AudioInfoObserver audioInfoObserver = this.observer;
            if (audioInfoObserver != null) {
                audioInfoObserver.onAudioAEDStateUpdate(i);
            }
        }

        public void onAudioVADStateUpdate(int i) {
            AudioDeviceModule.AudioInfoObserver audioInfoObserver = this.observer;
            if (audioInfoObserver != null) {
                audioInfoObserver.onAudioVADStateUpdate(i);
            }
        }

        public void onAudioRhythmUpdate(float f, float f2) {
            AudioDeviceModule.AudioInfoObserver audioInfoObserver = this.observer;
            if (audioInfoObserver != null) {
                audioInfoObserver.onAudioRhythmUpdate(f, f2);
            }
        }
    }

    public static final class AudioRenderSinkWrapper extends AudioDeviceModule.AudioRenderSink {
        public final AudioDeviceModule.AudioRenderSink renderSink;

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink, com.ss.avframework.engine.AudioSink
        public void onNoData() {
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setAudioTrack(AudioTrack audioTrack) {
        }

        public final AudioDeviceModule.AudioRenderSink getRenderSink() {
            return this.renderSink;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink, com.bytedance.velivepusher.engine.NativeObject
        public void release() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                audioRenderSink.release();
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void clearBuffer() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeClearBuffer(audioRenderSink.mNativeObj);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public long getPlayDelayInMs() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                return com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeGetPlayDelayInMs(audioRenderSink.mNativeObj);
            }
            return 0L;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public float getPushVolume() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                return com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkGetPushVolume(audioRenderSink.mNativeObj);
            }
            return 0.0f;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public long getQuirks() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                return com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkGetQuirks(audioRenderSink.mNativeObj);
            }
            return 0L;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public long getRenderDelayMs() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                return com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderDelayMs(audioRenderSink.mNativeObj);
            }
            return 0L;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public int getRenderTrackId() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                return com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkTrackId(audioRenderSink.mNativeObj);
            }
            return 0;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public boolean isEnableAGC() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                return com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkisEnableAgc(audioRenderSink.mNativeObj);
            }
            return false;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public boolean isMute() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                return com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkIsMute(audioRenderSink.mNativeObj);
            }
            return false;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void start() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null && audioRenderSink.c) {
                Handler handler = audioRenderSink.a;
                if (handler != null) {
                    handler.post(new RunnableC643960P7n(audioRenderSink));
                } else {
                    com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeStartAudioRenderSink(audioRenderSink.mNativeObj);
                }
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void stop() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null && audioRenderSink.c) {
                Handler handler = audioRenderSink.a;
                if (handler != null) {
                    handler.post(new RunnableC643970P7o(audioRenderSink));
                } else {
                    com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeStopAudioRenderSink(audioRenderSink.mNativeObj);
                }
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setQuirks(long j) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                audioRenderSink.LIZ(j);
            }
        }

        public AudioRenderSinkWrapper(AudioDeviceModule.AudioRenderSink audioRenderSink) {
            super(0L, (Handler) null);
            this.renderSink = audioRenderSink;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void enableMix2Output(boolean z) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkMix2Output(audioRenderSink.mNativeObj, z);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void enablePlayback(boolean z) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkEnablePlayback(audioRenderSink.mNativeObj, z);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void enableProgressAsTimestamp(boolean z) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeEnableProgressAsTimestamp(audioRenderSink.mNativeObj, z);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public double getOption(int i) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                return com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkGetOption(audioRenderSink.mNativeObj, i);
            }
            return 0.0d;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void openForceMediaMode(Boolean bool) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkOpenForceMediaMode(audioRenderSink.mNativeObj, bool.booleanValue());
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setAudioLoudNormParam(float f) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeSetAudioLoudNormParam(audioRenderSink.mNativeObj, f);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setMute(boolean z) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkSetMute(audioRenderSink.mNativeObj, z);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setPlayerVolume(float f) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkSetPlayerVolume(audioRenderSink.mNativeObj, f);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setPushVolume(float f) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkSetPushVolume(audioRenderSink.mNativeObj, f);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setPlayerVolume2(final float f) {
            final AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null && audioRenderSink.c) {
                Handler handler = audioRenderSink.a;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: X.0P7j
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkSetPlayerVolume(audioRenderSink.mNativeObj, f);
                        }
                    });
                } else {
                    com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkSetPlayerVolume(audioRenderSink.mNativeObj, f);
                }
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setPushVolume2(final float f) {
            final AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null && audioRenderSink.c) {
                Handler handler = audioRenderSink.a;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: X.0P7k
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkSetPushVolume(audioRenderSink.mNativeObj, f);
                        }
                    });
                } else {
                    com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkSetPushVolume(audioRenderSink.mNativeObj, f);
                }
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setVolume(float f) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                Handler handler = audioRenderSink.a;
                if (handler != null) {
                    handler.post(new RunnableC643940P7l(audioRenderSink, f));
                } else {
                    com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkSetVolume(audioRenderSink.mNativeObj, f);
                }
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setEnableAGC(boolean z, boolean z2) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkEnableAgc(audioRenderSink.mNativeObj, z, z2);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink
        public void setExhaustMode(boolean z, String str) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.nativeRenderSinkSetExhaustMode(audioRenderSink.mNativeObj, z, str);
            }
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink, com.ss.avframework.engine.AudioSink
        public void onData(Buffer buffer, int i, int i2, int i3, long j) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.renderSink;
            if (audioRenderSink != null) {
                audioRenderSink.onData(buffer, i, i2, i3, j);
            }
        }
    }

    public static final class AudioSinkWrapper extends com.bytedance.ieslivestreamsdk.audio.AudioSink {
        public final AudioSink sink;

        public final AudioSink getSink() {
            return this.sink;
        }

        @Override // com.bytedance.ieslivestreamsdk.audio.AudioSink
        public void onNoData() {
            AudioSink audioSink = this.sink;
            if (audioSink != null) {
                audioSink.onNoData();
            }
        }

        public AudioSinkWrapper(AudioSink audioSink) {
            this.sink = audioSink;
        }

        @Override // com.bytedance.ieslivestreamsdk.audio.AudioSink
        public void onData(WrapperNativeAudioBuffer wrapperNativeAudioBuffer) {
            AudioSink audioSink = this.sink;
            if (audioSink != null) {
                audioSink.onData(wrapperNativeAudioBuffer);
            }
        }

        @Override // com.bytedance.ieslivestreamsdk.audio.AudioSink
        public void onData(Buffer buffer, int i, int i2, int i3, long j) {
            AudioSink audioSink = this.sink;
            if (audioSink != null) {
                audioSink.onData(buffer, i, i2, i3, j);
            }
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void EnableServerCfg() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.EnableServerCfg called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.EnableServerCfg();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public com.ss.avframework.engine.AudioDeviceModule addRef() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.addRef called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.addRef();
        }
        return this;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void clearLogState() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.clearLogState called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.clearLogState();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void decRef() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.decRef called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.decRef();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public TEBundle getParameter() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getParameter called");
        return new TEBundle();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void pause() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.pause called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.pause();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule, com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.release called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.release();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void resume() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.resume called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.resume();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setupHeadsetListener() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.setupHeadsetListener called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setupHeadsetListener();
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModule.AudioRenderSink createRenderSink() {
        AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.createRenderSink called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioRenderSinkCreateRenderSink = audioDeviceModule.createRenderSink();
        } else {
            audioRenderSinkCreateRenderSink = null;
        }
        return new AudioRenderSinkWrapper(audioRenderSinkCreateRenderSink);
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModule.AudioRenderSink createRenderSinkV2() {
        AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSinkV2;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.createRenderSinkV2 called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioRenderSinkCreateRenderSinkV2 = audioDeviceModule.createRenderSinkV2();
        } else {
            audioRenderSinkCreateRenderSinkV2 = null;
        }
        return new AudioRenderSinkWrapper(audioRenderSinkCreateRenderSinkV2);
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int getAdmType() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getAdmType called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getAdmType();
        }
        return -1;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModuleStats getAudioDeviceModuleStats() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getAudioDeviceModuleStats called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getAudioDeviceModuleStats();
        }
        return null;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getCaptureDelayMs() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getCaptureDelayMs called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getCaptureDelayMs();
        }
        return -1L;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getCaptureTimeDiff() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getCaptureTimeDiff called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getCaptureTimeDiff();
        }
        return -1L;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public String getDiagnosisFinalResult() {
        String diagnosisFinalResult;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getDiagnosisFinalResult called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null && (diagnosisFinalResult = audioDeviceModule.getDiagnosisFinalResult()) != null) {
            return diagnosisFinalResult;
        }
        return "";
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public String getDiagnosisResult() {
        String diagnosisResult;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getDiagnosisResult called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null && (diagnosisResult = audioDeviceModule.getDiagnosisResult()) != null) {
            return diagnosisResult;
        }
        return "";
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getLatestAudioPts() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getLatestAudioPts called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getLatestAudioPts();
        }
        return -1L;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public float getMicVolume() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getMicVolume called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getMicVolume();
        }
        return 0.0f;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public float getMicVolumedB() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getMicVolumedB called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getMicVolumedB();
        }
        return 0.0f;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getNowTimeDiff() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getNowTimeDiff called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getNowTimeDiff();
        }
        return -1L;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public long getPlayerDelayMs() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getPlayerDelayMs called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getPlayerDelayMs();
        }
        return -1L;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioMixer getRenderMixer() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getRenderMixer called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getRenderMixer();
        }
        return null;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public JSONObject getReportJsonStats() {
        JSONObject reportJsonStats;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getReportJsonStats called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null && (reportJsonStats = audioDeviceModule.getReportJsonStats()) != null) {
            return reportJsonStats;
        }
        return new JSONObject();
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int getResetPtsIndex() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.getResetPtsIndex called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getResetPtsIndex();
        }
        return -1;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isAudioSinkStartOpt() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isAudioSinkStartOpt called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isAudioSinkStartOpt();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isBluetoothConnected() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isBluetoothConnected called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isBluetoothConnected();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isDisableLocalAudioStream() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isDisableLocalAudioStream called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isDisableLocalAudioStream();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEchoMode() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEchoMode called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isEchoMode();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEnableBuiltInAEC() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEnableBuiltInAEC called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isEnableBuiltInAEC();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEnableBuiltInAGC() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEnableBuiltInAGC called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isEnableBuiltInAGC();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEnableBuiltInNS() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEnableBuiltInNS called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isEnableBuiltInNS();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isEnableExternalSoundCard() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isEnableExternalSoundCard called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isEnableExternalSoundCard();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isExternalRecording() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isExternalRecording called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isExternalRecording();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isHeadSet() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isHeadSet called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isHeadSet();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isMicOccupiedSilenced() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isMicOccupiedSilenced called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isMicOccupiedSilenced();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isMute() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isMute called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isMute();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isPlayer() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isPlayer called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isPlayer();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isRecording() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isRecording called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isRecording();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isSeperateRecordingCallback() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isSeperateRecordingCallback called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isSeperateRecordingCallback();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public boolean isVoIPMode() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.isVoIPMode called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.isVoIPMode();
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int startPlayer() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.startPlayer called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.startPlayer();
        }
        return 0;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int startRecording() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.startRecording called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.startRecording();
        }
        return -1;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int stopPlayer() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.stopPlayer called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.stopPlayer();
        }
        return -1;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public int stopRecording() {
        LiveStreamPrinter.INSTANCE.println("AudioDeviceModuleImpl.stopRecording called");
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.stopRecording();
        }
        return -1;
    }

    public static final class AudioFocusChangedCallBackWrapper implements InterfaceC644060P7x {
        public final AudioDeviceModule.AudioFocusChangedCallBack focusChangedCallBack;

        public AudioFocusChangedCallBackWrapper(AudioDeviceModule.AudioFocusChangedCallBack audioFocusChangedCallBack) {
            this.focusChangedCallBack = audioFocusChangedCallBack;
        }

        @Override // X.InterfaceC644060P7x
        public void onRecordingConfigChanged(List<AudioFocusChangedCallBackInfo.RecordCallbackInfo> list) {
            AudioDeviceModule.AudioFocusChangedCallBack audioFocusChangedCallBack = this.focusChangedCallBack;
            if (audioFocusChangedCallBack != null) {
                audioFocusChangedCallBack.onRecordingConfigChanged(list);
            }
            LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioDeviceModuleImpl.onRecordingConfigChanged configs = ");
            sb.append(list);
            liveStreamPrinter.println(StringBuilderCache.release(sb));
        }
    }

    public AudioDeviceModuleImpl2(com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule) {
        this.adm = audioDeviceModule;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void disableLocalAudioStream(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.disableLocalAudioStream called with disable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.disableLocalAudioStream(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableADMStatsReport(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableADMStatsReport called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableADMStatsReport(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAecAutoSwitch(boolean z) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAecAutoSwitch called with enableAecAutoSwitch = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAecAutoSwitch(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAecOnHeadSetMode(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAecOnHeadSetMode called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAecOnHeadSetMode(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioPushStream(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioPushStream called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAudioPushStream(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioSinkStartOpt(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioSinkStartOpt called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAudioSinkStartOpt(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAuxReport(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAuxReport called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAuxReport(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableBuiltInAEC(boolean z) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableBuiltInAEC called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableBuiltInAEC(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableBuiltInAGC(boolean z) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableBuiltInAGC called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableBuiltInAGC(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableBuiltInNS(boolean z) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableBuiltInNS called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableBuiltInNS(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableCalculateAudioLoudness(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableCalculateAudioLoudness called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableCalculateAudioLoudness(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableEarMonitorRoute(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableEarMonitorRoute called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableEarMonitorRoute(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableEchoMode(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableEchoMode called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableEchoMode(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableExternalSoundCard(boolean z) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableExternalSoundCard called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableExternalSoundCard(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableHardwareEchoMode(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableHardwareEchoMode called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableHardwareEchoMode(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableLocalRecord(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableLocalRecord called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableLocalRecord(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableNew3ARmsStatistics(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableNew3ARmsStatistics called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableNew3ARmsStatistics(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableOuterAudioFarend(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableOuterAudioFarend called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableOuterAudioFarend(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableRemoteAudio(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableRemoteAudio called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableRemoteAudio(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableSoftwareEchoMode(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableSoftwareEchoMode called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableSoftwareEchoMode(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void onInteractEvent(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.onInteractEvent called with start = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.onInteractEvent(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioCaptureObserver(AudioCapturer.AudioCaptureObserver audioCaptureObserver) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioCaptureObserver called with captureObserver = ");
        sb.append(audioCaptureObserver);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setAudioCaptureObserver(audioCaptureObserver);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioProcessor(AudioProcessor audioProcessor) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioProcessor called with processor = ");
        sb.append(audioProcessor);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioQuantizeGapPeriod(long j) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioQuantizeGapPeriod called with ms = ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setAudioQuantizeGapPeriod(j);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioScenario(int i) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioScenario called with scenario = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setAudioScenario(i);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setDiagnosisModelPath(String str) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setDiagnosisModelPath called with modelPath = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setDiagnosisModelPath(str);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setExternalRecording(boolean z) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setExternalRecording called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setExternalRecording(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setHardwareEarMonitorVolume(float f) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setHardwareEarMonitorVolume called with volume = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setHardwareEarMonitorVolume(f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setInputStreamRuntimeParams(JSONObject jSONObject) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setInputStreamRuntimeParams called with parameters = ");
        sb.append(jSONObject);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setInputStreamRuntimeParams(jSONObject);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setMicMute(boolean z) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setMicMute called with mute = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setMicMute(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setMicVolume(float f) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setMicVolume called with mVoice = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setMicVolume(f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setParameter(TEBundle tEBundle) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setParameter called with param = ");
        sb.append(tEBundle);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setParameter(null);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setServerMixStopBaestream(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setServerMixStopBaestream called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setServerMixStopBaestream(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setSoftwareEarMonitorVolume(float f) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setSoftwareEarMonitorVolume called with volume = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setSoftwareEarMonitorVolume(f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setTimeSyncMode(int i) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setTimeSyncMode called with mode = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setTimeSyncMode(i);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setTuningName(String str) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setTuningName called with name = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setTuningName(str);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void switchToVoIP(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.switchToVoIP called with voip = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.switchToVoIP(z);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.unRegisterAudioRecordingCallback called with cb = ");
        sb.append(audioRecordingCallback);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.unRegisterAudioRecordingCallback(audioRecordingCallback);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public double getOption(int i) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.getOption called with key = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            return audioDeviceModule.getOption(i);
        }
        return 0.0d;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void registerAudioRecordingCallback(AudioDeviceModule.AudioFocusChangedCallBack audioFocusChangedCallBack) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.registerAudioRecordingCallback called with cb = ");
        sb.append(audioFocusChangedCallBack);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (audioFocusChangedCallBack != null) {
            AudioFocusChangedCallBackWrapper audioFocusChangedCallBackWrapper = new AudioFocusChangedCallBackWrapper(audioFocusChangedCallBack);
            this.audioFocusCallbackMap.put(audioFocusChangedCallBack, audioFocusChangedCallBackWrapper);
            com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
            if (audioDeviceModule != null) {
                audioDeviceModule.registerAudioRecordingCallback(audioFocusChangedCallBackWrapper);
            }
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setAudioInformationObserver(AudioDeviceModule.AudioInfoObserver audioInfoObserver) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setAudioInformationObserver called with audioInfoObserver = ");
        sb.append(audioInfoObserver);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        AudioInfoObserverWrapper audioInfoObserverWrapper = new AudioInfoObserverWrapper(audioInfoObserver);
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setAudioInformationObserver(audioInfoObserverWrapper);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setRecordingCallack(AudioSink audioSink) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setRecordingCallack called with sink = ");
        sb.append(audioSink);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (audioSink != null) {
            AudioSinkWrapper audioSinkWrapper = new AudioSinkWrapper(audioSink);
            this.recordingCallback = audioSinkWrapper;
            com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
            if (audioDeviceModule != null) {
                audioDeviceModule.setRecordingCallack(audioSinkWrapper);
                return;
            }
            return;
        }
        this.recordingCallback = null;
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule2 = this.adm;
        if (audioDeviceModule2 == null) {
            return;
        }
        audioDeviceModule2.setRecordingCallack(null);
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void unRegisterAudioRecordingCallback(AudioDeviceModule.AudioFocusChangedCallBack audioFocusChangedCallBack) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.unRegisterAudioRecordingCallback called with cb = ");
        sb.append(audioFocusChangedCallBack);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (audioFocusChangedCallBack != null) {
            AudioFocusChangedCallBackWrapper audioFocusChangedCallBackWrapperRemove = this.audioFocusCallbackMap.remove(audioFocusChangedCallBack);
            com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
            if (audioDeviceModule != null) {
                audioDeviceModule.unRegisterAudioRecordingCallback(audioFocusChangedCallBackWrapperRemove);
            }
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModule.AudioRenderSink createRenderSink(int i) {
        AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.createRenderSink called with sinkType = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioRenderSinkCreateRenderSink = audioDeviceModule.createRenderSink(i);
        } else {
            audioRenderSinkCreateRenderSink = null;
        }
        return new AudioRenderSinkWrapper(audioRenderSinkCreateRenderSink);
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void addAudioSink(int i, AudioSink audioSink) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.addAudioSink called with audioSinkType = ");
        sb.append(i);
        sb.append(", audioSink = ");
        sb.append(audioSink);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (audioSink != null) {
            AudioSinkWrapper audioSinkWrapper = new AudioSinkWrapper(audioSink);
            this.audioSinkMap.put(audioSink, audioSinkWrapper);
            com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
            if (audioDeviceModule != null) {
                audioDeviceModule.addAudioSink(i, audioSinkWrapper);
            }
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public AudioDeviceModule.AudioRenderSink createRenderSink(int i, int i2) {
        AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.createRenderSink called with sampleHz = ");
        sb.append(i);
        sb.append(", channels = ");
        sb.append(i2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioRenderSinkCreateRenderSink = audioDeviceModule.createRenderSink(i, i2);
        } else {
            audioRenderSinkCreateRenderSink = null;
        }
        return new AudioRenderSinkWrapper(audioRenderSinkCreateRenderSink);
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioAEDReport(int i, float f) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioAEDReport called with interval = ");
        sb.append(i);
        sb.append(", percentage = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAudioAEDReport(i, f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioDeviceInputMonitor(boolean z, int i) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioDeviceInputMonitor called with enable = ");
        sb.append(z);
        sb.append(", time_durantion_in_ms = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAudioDeviceInputMonitor(z, i);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioVADReport(int i, float f) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioVADReport called with interval = ");
        sb.append(i);
        sb.append(", percentage = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAudioVADReport(i, f);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void removeAudioSink(int i, AudioSink audioSink) {
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.removeAudioSink called with audioSinkType = ");
        sb.append(i);
        sb.append(", audioSink = ");
        sb.append(audioSink);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (audioSink != null) {
            AudioSinkWrapper audioSinkWrapper = this.audioSinkMap.get(audioSink);
            if (audioSinkWrapper != null && (audioDeviceModule = this.adm) != null) {
                audioDeviceModule.removeAudioSink(i, audioSinkWrapper);
            }
            this.audioSinkMap.remove(audioSink);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setExternalRecording(boolean z, AudioCapturer audioCapturer) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setExternalRecording called with enable = ");
        sb.append(z);
        sb.append(", extCapture = ");
        sb.append(audioCapturer);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setExternalRecording(z, audioCapturer);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void setTuningType(int i, String str) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.setTuningType called with type = ");
        sb.append(i);
        sb.append(", params = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setTuningType(i, str);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void registerAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback, Handler handler) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.registerAudioRecordingCallback called with cb = ");
        sb.append(audioRecordingCallback);
        sb.append(", handler = ");
        sb.append(handler);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.registerAudioRecordingCallback(audioRecordingCallback, handler);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void enableAudioRhythmReport(boolean z, boolean z2, int i, String str) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.enableAudioRhythmReport called with enable = ");
        sb.append(z);
        sb.append(", isSync = ");
        sb.append(z2);
        sb.append(", rhythmType = ");
        sb.append(i);
        sb.append(", modlePath = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAudioRhythmReport(z, z2, i, str);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void addAudioSink(int i, AudioSink audioSink, int i2, int i3) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.addAudioSink called with audioSinkType = ");
        sb.append(i);
        sb.append(", audioSink = ");
        sb.append(audioSink);
        sb.append(", sampleRate = ");
        sb.append(i2);
        sb.append(", channels = ");
        sb.append(i3);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (audioSink != null) {
            AudioSinkWrapper audioSinkWrapper = new AudioSinkWrapper(audioSink);
            this.audioSinkMap.put(audioSink, audioSinkWrapper);
            com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
            if (audioDeviceModule != null) {
                audioDeviceModule.addAudioSink(i, audioSinkWrapper, i2, i3);
            }
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void removeAudioSink(int i, AudioSink audioSink, int i2, int i3) {
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.removeAudioSink called with audioSinkType = ");
        sb.append(i);
        sb.append(", audioSink = ");
        sb.append(audioSink);
        sb.append(", sampleRate = ");
        sb.append(i2);
        sb.append(", channels = ");
        sb.append(i3);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (audioSink != null) {
            AudioSinkWrapper audioSinkWrapper = this.audioSinkMap.get(audioSink);
            if (audioSinkWrapper != null && (audioDeviceModule = this.adm) != null) {
                audioDeviceModule.removeAudioSink(i, audioSinkWrapper, i2, i3);
            }
            this.audioSinkMap.remove(audioSink);
        }
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule
    public void pushOuterAudioFarend(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceModuleImpl.pushOuterAudioFarend called with buffer = ");
        sb.append(byteBuffer);
        sb.append(", samples_per_channel = ");
        sb.append(i);
        sb.append(", sample_rate = ");
        sb.append(i2);
        sb.append(", channel = ");
        sb.append(i3);
        sb.append(", timestamp = ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = this.adm;
        if (audioDeviceModule != null) {
            audioDeviceModule.pushOuterAudioFarend(byteBuffer, i, i2, i3, j);
        }
    }
}
