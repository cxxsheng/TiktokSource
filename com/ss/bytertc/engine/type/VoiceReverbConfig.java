package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public class VoiceReverbConfig {
    public float damping;
    public float decayTime;
    public float dryGain;
    public float preDelay;
    public float roomSize;
    public float wetGain;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceReverbConfig, room_size: ");
        sb.append(this.roomSize);
        sb.append(", decay_time: ");
        sb.append(this.decayTime);
        sb.append(", damping: ");
        sb.append(this.damping);
        sb.append(", wet_gain: ");
        sb.append(this.wetGain);
        sb.append(", dry_gain: ");
        sb.append(this.dryGain);
        sb.append(", pre_delay: ");
        sb.append(this.preDelay);
        return StringBuilderCache.release(sb);
    }

    public VoiceReverbConfig(float f, float f2, float f3, float f4, float f5, float f6) {
        this.roomSize = f;
        this.decayTime = f2;
        this.damping = f3;
        this.wetGain = f4;
        this.dryGain = f5;
        this.preDelay = f6;
    }
}
