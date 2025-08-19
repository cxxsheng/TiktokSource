package com.bytedance.ieslivestreamsdk.legacy;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.livestreamv2.core.IAudioDeviceControl;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class IAudioTrackImpl implements IAudioDeviceControl.IAudioTrack {
    public final IAudioDeviceControl.IAudioTrack audioTrack;
    public final boolean useLiveCore;

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public void dispose() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.dispose");
        if (this.useLiveCore && (iAudioTrack = this.audioTrack) != null) {
            iAudioTrack.dispose();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public int getChannel() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.getChannel");
        if (!this.useLiveCore || (iAudioTrack = this.audioTrack) == null) {
            return -1;
        }
        return iAudioTrack.getChannel();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public long getQuirks() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.getQuirks");
        if (!this.useLiveCore || (iAudioTrack = this.audioTrack) == null) {
            return 0L;
        }
        return iAudioTrack.getQuirks();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public int getSampleHz() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.getSampleHz");
        if (!this.useLiveCore || (iAudioTrack = this.audioTrack) == null) {
            return -1;
        }
        return iAudioTrack.getSampleHz();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public float getVolume() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.getVolume");
        if (!this.useLiveCore || (iAudioTrack = this.audioTrack) == null) {
            return 0.0f;
        }
        return iAudioTrack.getVolume();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public boolean isEnableAGC() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.isEnableAGC");
        if (!this.useLiveCore || (iAudioTrack = this.audioTrack) == null) {
            return false;
        }
        return iAudioTrack.isEnableAGC();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public boolean isMute() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.isMute");
        if (!this.useLiveCore || (iAudioTrack = this.audioTrack) == null) {
            return false;
        }
        return iAudioTrack.isMute();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public String name() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        String strName;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.name");
        if (!this.useLiveCore || (iAudioTrack = this.audioTrack) == null || (strName = iAudioTrack.name()) == null) {
            return "";
        }
        return strName;
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public void start() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.start");
        if (this.useLiveCore && (iAudioTrack = this.audioTrack) != null) {
            iAudioTrack.start();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public void stop() {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter.INSTANCE.println("IAudioTrackImpl.stop");
        if (this.useLiveCore && (iAudioTrack = this.audioTrack) != null) {
            iAudioTrack.stop();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public double getOption(int i) {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAudioTrackImpl.getOption, key: ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (iAudioTrack = this.audioTrack) == null) {
            return 0.0d;
        }
        return iAudioTrack.getOption(i);
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public void setAudioTrack(AudioTrack audioTrack) {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAudioTrackImpl.setAudioTrack, track: ");
        sb.append(audioTrack);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioTrack instanceof AudioTrackImpl) && (iAudioTrack = this.audioTrack) != null) {
            iAudioTrack.setAudioTrack(((AudioTrackImpl) audioTrack).getAudioTrack());
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public boolean setMute(boolean z) {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAudioTrackImpl.setMute, mute: ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (iAudioTrack = this.audioTrack) == null) {
            return false;
        }
        return iAudioTrack.setMute(z);
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public void setQuirks(long j) {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAudioTrackImpl.setQuirks, quirks: ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAudioTrack = this.audioTrack) != null) {
            iAudioTrack.setQuirks(j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public void setVolume(float f) {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAudioTrackImpl.setVolume, volume: ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAudioTrack = this.audioTrack) != null) {
            iAudioTrack.setVolume(f);
        }
    }

    public IAudioTrackImpl(IAudioDeviceControl.IAudioTrack iAudioTrack, boolean z) {
        this.audioTrack = iAudioTrack;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public void enableAGC(boolean z, boolean z2) {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAudioTrackImpl.enableAGC, enable: ");
        sb.append(z);
        sb.append(", isVoice: ");
        sb.append(z2);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAudioTrack = this.audioTrack) != null) {
            iAudioTrack.enableAGC(z, z2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public void onData(ByteBuffer byteBuffer, int i, long j) {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAudioTrackImpl.onData, buffer: ");
        sb.append(byteBuffer);
        sb.append(", samplePerChannel: ");
        sb.append(i);
        sb.append(", timestampNs: ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAudioTrack = this.audioTrack) != null) {
            iAudioTrack.onData(byteBuffer, i, j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
    public void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        IAudioDeviceControl.IAudioTrack iAudioTrack;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAudioTrackImpl.onData, buffer: ");
        sb.append(byteBuffer);
        sb.append(", sampleHz: ");
        sb.append(i);
        sb.append(", channel: ");
        sb.append(i2);
        sb.append(", samplePerChannel: ");
        sb.append(i3);
        sb.append(", timestampNs: ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iAudioTrack = this.audioTrack) != null) {
            iAudioTrack.onData(byteBuffer, i, i2, i3, j);
        }
    }
}
