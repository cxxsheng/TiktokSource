package com.bytedance.ieslivestreamsdk.legacy;

import com.ss.avframework.engine.AudioTrack;

/* loaded from: classes8.dex */
public final class AudioTrackImpl extends AudioTrack {
    public final AudioTrack audioTrack;
    public final boolean useLiveCore;

    public final AudioTrack getAudioTrack() {
        return this.audioTrack;
    }

    public final boolean getUseLiveCore() {
        return this.useLiveCore;
    }

    public AudioTrackImpl(AudioTrack audioTrack, boolean z) {
        super(-1L, null);
        this.audioTrack = audioTrack;
        this.useLiveCore = z;
    }
}
