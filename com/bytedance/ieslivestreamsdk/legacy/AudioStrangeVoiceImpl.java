package com.bytedance.ieslivestreamsdk.legacy;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.effect.IAudioStrangeVoice;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public final class AudioStrangeVoiceImpl extends IAudioStrangeVoice {
    public final IAudioStrangeVoice audioStrangeVoice;
    public final boolean useLiveCore;

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public boolean isEnable() {
        IAudioStrangeVoice iAudioStrangeVoice;
        LiveStreamPrinter.INSTANCE.println("AudioStrangeVoiceImpl.isEnable()");
        if (!this.useLiveCore || (iAudioStrangeVoice = this.audioStrangeVoice) == null) {
            return false;
        }
        return iAudioStrangeVoice.isEnable();
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public boolean isPlayerMode() {
        IAudioStrangeVoice iAudioStrangeVoice;
        LiveStreamPrinter.INSTANCE.println("AudioStrangeVoiceImpl.isPlayerMode()");
        if (!this.useLiveCore || (iAudioStrangeVoice = this.audioStrangeVoice) == null) {
            return false;
        }
        return iAudioStrangeVoice.isPlayerMode();
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void release() {
        IAudioStrangeVoice iAudioStrangeVoice;
        LiveStreamPrinter.INSTANCE.println("AudioStrangeVoiceImpl.release()");
        if (this.useLiveCore && (iAudioStrangeVoice = this.audioStrangeVoice) != null) {
            iAudioStrangeVoice.release();
        }
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void setEnable(boolean z) {
        IAudioStrangeVoice iAudioStrangeVoice;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioStrangeVoiceImpl.setEnable(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAudioStrangeVoice = this.audioStrangeVoice) != null) {
            iAudioStrangeVoice.setEnable(z);
        }
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void enablePlayerMode(boolean z) {
        IAudioStrangeVoice iAudioStrangeVoice;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioStrangeVoiceImpl.enablePlayerMode(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAudioStrangeVoice = this.audioStrangeVoice) != null) {
            iAudioStrangeVoice.enablePlayerMode(z);
        }
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public int setAudioStrangeResource(String str) {
        IAudioStrangeVoice iAudioStrangeVoice;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioStrangeVoiceImpl.setAudioStrangeResource(name=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (iAudioStrangeVoice = this.audioStrangeVoice) == null) {
            return -1;
        }
        return iAudioStrangeVoice.setAudioStrangeResource(str);
    }

    public AudioStrangeVoiceImpl(IAudioStrangeVoice iAudioStrangeVoice, boolean z) {
        this.audioStrangeVoice = iAudioStrangeVoice;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void enablePlayerMode(boolean z, boolean z2) {
        IAudioStrangeVoice iAudioStrangeVoice;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioStrangeVoiceImpl.enablePlayerMode(enable=");
        sb.append(z);
        sb.append(", isPlayInVoipMode=");
        sb.append(z2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAudioStrangeVoice = this.audioStrangeVoice) != null) {
            iAudioStrangeVoice.enablePlayerMode(z, z2);
        }
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public int setAudioStrangeResource(String str, String str2) {
        IAudioStrangeVoice iAudioStrangeVoice;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioStrangeVoiceImpl.setAudioStrangeResource(jsonName=");
        sb.append(str);
        sb.append(", resPath=");
        sb.append(str2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (iAudioStrangeVoice = this.audioStrangeVoice) == null) {
            return -1;
        }
        return iAudioStrangeVoice.setAudioStrangeResource(str, str2);
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public Buffer process(Buffer buffer, int i, int i2, int i3, long j) {
        IAudioStrangeVoice iAudioStrangeVoice;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioStrangeVoiceImpl.process(buffer=");
        sb.append(buffer);
        sb.append(", samples_per_channel=");
        sb.append(i);
        sb.append(", sample_rate=");
        sb.append(i2);
        sb.append(", channel=");
        sb.append(i3);
        sb.append(", timestamp=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (iAudioStrangeVoice = this.audioStrangeVoice) == null) {
            return null;
        }
        return iAudioStrangeVoice.process(buffer, i, i2, i3, j);
    }
}
