package com.bytedance.ieslivestreamsdk.legacy;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.utils.TEBundle;
import java.nio.Buffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AudioFilterManagerImpl extends IAudioFilterManager {
    public final LiveCore liveCore;
    public final boolean useLiveCore;

    private final IAudioFilterManager getAudioFilterManager() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getAudioFilterMgr();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public IAudioStrangeVoice getAudioStrangeVoice() {
        IAudioStrangeVoice audioStrangeVoice;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.getAudioStrangeVoice()");
        IAudioFilterManager audioFilterManager = getAudioFilterManager();
        if (audioFilterManager != null) {
            audioStrangeVoice = audioFilterManager.getAudioStrangeVoice();
        } else {
            audioStrangeVoice = null;
        }
        return new AudioStrangeVoiceImpl(audioStrangeVoice, this.useLiveCore);
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public String getDerivedClassName() {
        IAudioFilterManager audioFilterManager;
        String derivedClassName;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.getDerivedClassName()");
        if (!this.useLiveCore || (audioFilterManager = getAudioFilterManager()) == null || (derivedClassName = audioFilterManager.getDerivedClassName()) == null) {
            return "";
        }
        return derivedClassName;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public double getPitchShift() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.getPitchShift()");
        if (!this.useLiveCore || (audioFilterManager = getAudioFilterManager()) == null) {
            return 0.0d;
        }
        return audioFilterManager.getPitchShift();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public long getProgressInMs() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.getProgressInMs()");
        if (!this.useLiveCore || (audioFilterManager = getAudioFilterManager()) == null) {
            return 0L;
        }
        return audioFilterManager.getProgressInMs();
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void initEarMonitor() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.initEarMonitor()");
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.initEarMonitor();
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public boolean isDummy() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.isDummy()");
        if (!this.useLiveCore || (audioFilterManager = getAudioFilterManager()) == null) {
            return false;
        }
        return audioFilterManager.isDummy();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public boolean isEnable() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.isEnable()");
        if (!this.useLiveCore || (audioFilterManager = getAudioFilterManager()) == null) {
            return false;
        }
        return audioFilterManager.isEnable();
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public boolean isSupportHardWareEarMonitor() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.isSupportHardWareEarMonitor()");
        if (!this.useLiveCore || (audioFilterManager = getAudioFilterManager()) == null) {
            return false;
        }
        return audioFilterManager.isSupportHardWareEarMonitor();
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public boolean isSupportSoftWareEarMonitor() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.isSupportSoftWareEarMonitor()");
        if (!this.useLiveCore || (audioFilterManager = getAudioFilterManager()) == null) {
            return false;
        }
        return audioFilterManager.isSupportSoftWareEarMonitor();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public String name() {
        IAudioFilterManager audioFilterManager;
        String strName;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.name()");
        if (!this.useLiveCore || (audioFilterManager = getAudioFilterManager()) == null || (strName = audioFilterManager.name()) == null) {
            return "";
        }
        return strName;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void pause() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.pause()");
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.pause();
        }
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.release()");
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void resume() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.resume()");
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.resume();
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void start() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.start()");
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.start();
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void stop() {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.stop()");
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.stop();
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public TEBundle getStreamInfo() {
        TEBundle streamInfo;
        LiveStreamPrinter.INSTANCE.println("AudioFilterManagerImpl.getStreamInfo()");
        if (this.useLiveCore) {
            IAudioFilterManager audioFilterManager = getAudioFilterManager();
            if (audioFilterManager != null && (streamInfo = audioFilterManager.getStreamInfo()) != null) {
                return streamInfo;
            }
            return new TEBundle();
        }
        return new TEBundle();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void enablePulseGeneratorFilter(boolean z) {
        IAudioFilterManager audioFilterManager;
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.enablePulseGeneratorFilter(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setDeviceLoopDelay(int i) {
        IAudioFilterManager audioFilterManager;
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setDeviceLoopDelay(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setPulseGeneratorFrequency(int i) {
        IAudioFilterManager audioFilterManager;
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setPulseGeneratorFrequency(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void enableKtvAccurateProgress(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.enableKtvAccurateProgress(bEnable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.enableKtvAccurateProgress(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void getScoreInfo(double[] dArr) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.getScoreInfo(scoreInfo=");
        sb.append(dArr);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.getScoreInfo(dArr);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void seek(long j) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.seek(timeMs=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.seek(j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void seekLyricPos(double d) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.seekLyricPos(newPosInMs=");
        sb.append(d);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.seekLyricPos(d);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setBGMMusic(bgm=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setBGMMusic(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMPlayerVolume(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setBGMPlayerVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setBGMPlayerVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMProgressListener(AudioEffectProcessor.Callback callback) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setBGMProgressListener(callback=");
        sb.append(callback);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setBGMProgressListener(callback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMPushVolume(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setBGMPushVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setBGMPushVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMVolume(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setBGMVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setBGMVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setChorusMode(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setChorusMode(isChorusMode=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setChorusMode(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setDRCEnable(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setDRCEnable(drcEnable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setDRCEnable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setEchoMode(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setEchoMode(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setEchoMode(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setEnable(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setEnable(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setEnable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setEnableAudioFading(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setEnableAudioFading(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setEnableAudioFading(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setHardwareEarMonitorVolume(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setHardwareEarMonitorVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setHardwareEarMonitorVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setHardwareEchoMode(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setHardwareEchoMode(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setHardwareEchoMode(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setLoopEnable(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setLoopEnable(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setLoopEnable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setMixerEnable(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setMixerEnable(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setMixerEnable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setMusicPitch(int i) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setMusicPitch(pitch=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setMusicPitch(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setOnlyMixWithRTC(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setOnlyMixWithRTC(flag=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setOnlyMixWithRTC(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setOriginEnable(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setOriginEnable(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setOriginEnable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setPitchShift(double d) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setPitchShift(pitch=");
        sb.append(d);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setPitchShift(d);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setPlayOriginEnable(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setPlayOriginEnable(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setPlayOriginEnable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setSoftwareEarMonitorVolume(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setSoftwareEarMonitorVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setSoftwareEarMonitorVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setSoftwareEchoMode(boolean z) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setSoftwareEchoMode(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setSoftwareEchoMode(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setTranspose(int i) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setTranspose(transpose=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setTranspose(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setTuningParams(String str) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setTuningParams(json=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setTuningParams(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceAccompanySourceLufs(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setVoiceAccompanySourceLufs(lufs=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setVoiceAccompanySourceLufs(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceAccompanySourcePeak(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setVoiceAccompanySourcePeak(peak=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setVoiceAccompanySourcePeak(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceAccompanyTargetLufs(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setVoiceAccompanyTargetLufs(lufs=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setVoiceAccompanyTargetLufs(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceTargetLufs(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setVoiceTargetLufs(lufs=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setVoiceTargetLufs(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setVoiceVolume(float f) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setVoiceVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setVoiceVolume(f);
        }
    }

    public AudioFilterManagerImpl(LiveCore liveCore, boolean z) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str, String str2) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setBGMMusic(bgmFile=");
        sb.append(str);
        sb.append(", originFile=");
        sb.append(str2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setBGMMusic(str, str2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setTuningParams(String str, String str2) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setTuningParams(json=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setTuningParams(str, str2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str, long j) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setBGMMusic(file=");
        sb.append(str);
        sb.append(", startms=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setBGMMusic(str, j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public int setScoringSources(String str, String str2, double d) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setScoringSources(midiFile=");
        sb.append(str);
        sb.append(", lyricFiles=");
        sb.append(str2);
        sb.append(", offsetInSecond=");
        sb.append(d);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (audioFilterManager = getAudioFilterManager()) == null) {
            return -1;
        }
        return audioFilterManager.setScoringSources(str, str2, d);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str, String str2, long j) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setBGMMusic(bgmFile=");
        sb.append(str);
        sb.append(", originFile=");
        sb.append(str2);
        sb.append(", startms=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setBGMMusic(str, str2, j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setAudioFadingParams(int i, int i2, int i3, int i4) {
        IAudioFilterManager audioFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.setAudioFadingParams(in_curve=");
        sb.append(i);
        sb.append(", out_curve=");
        sb.append(i2);
        sb.append(", in_duration=");
        sb.append(i3);
        sb.append(", out_duration=");
        sb.append(i4);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioFilterManager = getAudioFilterManager()) != null) {
            audioFilterManager.setAudioFadingParams(i, i2, i3, i4);
        }
    }

    @Override // com.ss.avframework.engine.AudioProcessor
    public Buffer process(Buffer buffer, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFilterManagerImpl.process(buffer=");
        sb.append(buffer);
        sb.append(", samples_per_channel=");
        sb.append(i);
        sb.append(", sample_rate=");
        sb.append(i2);
        sb.append(", channel=");
        sb.append(i3);
        sb.append(", timestampMs=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        return buffer;
    }
}
