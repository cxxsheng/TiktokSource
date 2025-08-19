package com.bytedance.ieslivestreamsdk.legacy;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.IAudioDeviceControl;
import com.ss.avframework.livestreamv2.core.LiveCore;

/* loaded from: classes8.dex */
public final class AudioDeviceControlImpl implements IAudioDeviceControl {
    public final LiveCore liveCore;
    public final boolean useLiveCore;

    private final IAudioDeviceControl getAudioDeviceControl() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getAudioDeviceControl();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public IAudioDeviceControl.IAudioTrack[] getTracks() {
        IAudioDeviceControl audioDeviceControl;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceControlImpl.getTracks called");
        if (!this.useLiveCore || (audioDeviceControl = getAudioDeviceControl()) == null) {
            return null;
        }
        return audioDeviceControl.getTracks();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public float getVolume() {
        IAudioDeviceControl audioDeviceControl;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceControlImpl.getVolume called");
        if (!this.useLiveCore || (audioDeviceControl = getAudioDeviceControl()) == null) {
            return 0.0f;
        }
        return audioDeviceControl.getVolume();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public boolean isEnableAEC() {
        IAudioDeviceControl audioDeviceControl;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceControlImpl.isEnableAEC called");
        if (!this.useLiveCore || (audioDeviceControl = getAudioDeviceControl()) == null) {
            return false;
        }
        return audioDeviceControl.isEnableAEC();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public boolean isEnableEcho() {
        IAudioDeviceControl audioDeviceControl;
        LiveStreamPrinter.INSTANCE.println("AudioDeviceControlImpl.isEnableEcho called");
        if (!this.useLiveCore || (audioDeviceControl = getAudioDeviceControl()) == null) {
            return false;
        }
        return audioDeviceControl.isEnableEcho();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public boolean enableAEC(boolean z) {
        IAudioDeviceControl audioDeviceControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceControlImpl.enableAEC called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (audioDeviceControl = getAudioDeviceControl()) == null) {
            return false;
        }
        return audioDeviceControl.enableAEC(z);
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public boolean enableEcho(boolean z) {
        IAudioDeviceControl audioDeviceControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceControlImpl.enableEcho called with enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (audioDeviceControl = getAudioDeviceControl()) == null) {
            return false;
        }
        return audioDeviceControl.enableEcho(z);
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public IAudioDeviceControl.IAudioTrack getTrack(String str) {
        IAudioDeviceControl.IAudioTrack track;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceControlImpl.getTrack called with name = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        IAudioDeviceControl audioDeviceControl = getAudioDeviceControl();
        if (audioDeviceControl != null) {
            track = audioDeviceControl.getTrack(str);
        } else {
            track = null;
        }
        return new IAudioTrackImpl(track, this.useLiveCore);
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public void setOriginTriggering(String str) {
        IAudioDeviceControl audioDeviceControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceControlImpl.setOriginTriggering called with name = ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioDeviceControl = getAudioDeviceControl()) != null) {
            audioDeviceControl.setOriginTriggering(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public void setVolume(float f) {
        IAudioDeviceControl audioDeviceControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceControlImpl.setVolume called with volume = ");
        sb.append(f);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioDeviceControl = getAudioDeviceControl()) != null) {
            audioDeviceControl.setVolume(f);
        }
    }

    public AudioDeviceControlImpl(LiveCore liveCore, boolean z) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public IAudioDeviceControl.IAudioTrack createTrack(String str, int i, int i2, int i3) {
        IAudioDeviceControl.IAudioTrack iAudioTrackCreateTrack;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDeviceControlImpl.createTrack called with name = ");
        sb.append(str);
        sb.append(", sampleHz = ");
        sb.append(i);
        sb.append(", channel = ");
        sb.append(i2);
        sb.append(", bitWidth = ");
        sb.append(i3);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        IAudioDeviceControl audioDeviceControl = getAudioDeviceControl();
        if (audioDeviceControl != null) {
            iAudioTrackCreateTrack = audioDeviceControl.createTrack(str, i, i2, i3);
        } else {
            iAudioTrackCreateTrack = null;
        }
        return new IAudioTrackImpl(iAudioTrackCreateTrack, this.useLiveCore);
    }
}
