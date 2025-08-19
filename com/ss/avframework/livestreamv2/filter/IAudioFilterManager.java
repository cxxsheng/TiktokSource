package com.ss.avframework.livestreamv2.filter;

import android.content.Context;
import android.os.Handler;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public abstract class IAudioFilterManager extends AudioEffectProcessor {
    public boolean mEnable;

    public void enableKtvAccurateProgress(boolean z) {
    }

    public void enablePulseGeneratorFilter(boolean z) {
    }

    public IAudioStrangeVoice getAudioStrangeVoice() {
        return null;
    }

    public double getPitchShift() {
        return 0.0d;
    }

    public long getProgressInMs() {
        return 0L;
    }

    public boolean isDummy() {
        return true;
    }

    public abstract String name();

    public void setChorusMode(boolean z) {
    }

    public void setDeviceLoopDelay(int i) {
    }

    public void setNativeAudioEffectProcessorPointer(long j) {
    }

    public void setPitchShift(double d) {
    }

    public void setPulseGeneratorFrequency(int i) {
    }

    public void setTranspose(int i) {
    }

    public void setVoiceAccompanySourceLufs(float f) {
    }

    public void setVoiceAccompanySourcePeak(float f) {
    }

    public void setVoiceAccompanyTargetLufs(float f) {
    }

    public void setVoiceTargetLufs(float f) {
    }

    public void start() {
    }

    public void stop() {
    }

    public boolean isEnable() {
        return this.mEnable;
    }

    public void setEnable(boolean z) {
        this.mEnable = z;
    }

    public static IAudioFilterManager create(Context context, Handler handler, AudioDeviceModule audioDeviceModule, LiveStreamBuilder liveStreamBuilder, IFilterManager iFilterManager, boolean z) {
        if (audioDeviceModule != null) {
            if (!z) {
                return new LiveCoreKaraokFilter(audioDeviceModule, handler, liveStreamBuilder, iFilterManager);
            }
            return new LiveCoreKaraokFilter2(audioDeviceModule, handler, liveStreamBuilder, iFilterManager);
        }
        return new IAudioFilterManager() { // from class: com.ss.avframework.livestreamv2.filter.IAudioFilterManager.1
            @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
            public void enableKtvAccurateProgress(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
            public long getProgressInMs() {
                return 0L;
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void initEarMonitor() {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public boolean isSupportHardWareEarMonitor() {
                return false;
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public boolean isSupportSoftWareEarMonitor() {
                return false;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
            public String name() {
                return "dummy";
            }

            @Override // com.ss.avframework.engine.AudioProcessor
            public Buffer process(Buffer buffer, int i, int i2, int i3, long j) {
                return buffer;
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setAudioFadingParams(int i, int i2, int i3, int i4) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setBGMMusic(String str) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setBGMMusic(String str, long j) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setBGMMusic(String str, String str2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setBGMMusic(String str, String str2, long j) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setBGMPlayerVolume(float f) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setBGMProgressListener(AudioEffectProcessor.Callback callback) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setBGMPushVolume(float f) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setBGMVolume(float f) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
            public void setChorusMode(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setDRCEnable(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setEchoMode(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setEnableAudioFading(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setHardwareEarMonitorVolume(float f) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setHardwareEchoMode(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setLoopEnable(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setMixerEnable(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setMusicPitch(int i) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setOnlyMixWithRTC(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setOriginEnable(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setPlayOriginEnable(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setSoftwareEarMonitorVolume(float f) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setSoftwareEchoMode(boolean z2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setTuningParams(String str) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setTuningParams(String str, String str2) {
            }

            @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
            public void setVoiceVolume(float f) {
            }
        };
    }
}
