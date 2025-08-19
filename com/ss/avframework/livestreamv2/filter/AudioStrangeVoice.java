package com.ss.avframework.livestreamv2.filter;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.utils.AVLog;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public class AudioStrangeVoice extends IAudioStrangeVoice {
    public IVideoEffectProcessor mEffect;
    public IKaraokFilterForAudioEffect mKaraokFilter;
    public AudioDeviceModule.AudioRenderSink mPlayer;

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void release() {
        super.release();
        if (this.mPlayInVoipMode) {
            this.mPlayer.openForceMediaMode(Boolean.TRUE);
        }
        this.mEffect = null;
        this.mPlayer = null;
    }

    public void setKaraokFilter(IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect) {
        this.mKaraokFilter = iKaraokFilterForAudioEffect;
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void setEnable(boolean z) {
        super.setEnable(z);
        IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = this.mKaraokFilter;
        if (iKaraokFilterForAudioEffect != null) {
            iKaraokFilterForAudioEffect.enableAudioStrangeVoice(z);
        }
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public int setAudioStrangeResource(String str) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null) {
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            return iVideoEffectProcessor.setAudioEffectConfig(str);
        }
        return -1;
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void enablePlayerMode(boolean z, boolean z2) {
        this.mIsPlayerMode = z;
        this.mPlayInVoipMode = z2;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mPlayer;
        if (audioRenderSink != null) {
            if (z2) {
                audioRenderSink.openForceMediaMode(Boolean.valueOf(!z));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isEnable()");
            sb.append(isEnable());
            sb.append(", enablePlayerMode enable:");
            sb.append(z);
            AVLog.ioi("AudioStrangeVoice", StringBuilderCache.release(sb));
            if (isEnable()) {
                if (this.mIsPlayerMode) {
                    this.mPlayer.start();
                } else {
                    this.mPlayer.stop();
                }
            }
        }
        IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = this.mKaraokFilter;
        if (iKaraokFilterForAudioEffect != null) {
            iKaraokFilterForAudioEffect.enableAudioStrangPlayerMode(this.mIsPlayerMode);
        }
    }

    public AudioStrangeVoice(AudioDeviceModule.AudioRenderSink audioRenderSink, IVideoEffectProcessor iVideoEffectProcessor, int i, int i2) {
        this.mEffect = iVideoEffectProcessor;
        this.mPlayer = audioRenderSink;
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public Buffer process(Buffer buffer, int i, int i2, int i3, long j) {
        IVideoEffectProcessor iVideoEffectProcessor;
        AudioDeviceModule.AudioRenderSink audioRenderSink;
        if (this.mEnable && (iVideoEffectProcessor = this.mEffect) != null && iVideoEffectProcessor.processStrangeVoice(buffer, i, i2, i3, j) == 0 && this.mIsPlayerMode && (audioRenderSink = this.mPlayer) != null) {
            audioRenderSink.onData(buffer, i, i2, i3, j);
        }
        return buffer;
    }
}
