package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public class VoiceEqualizationConfig {
    public VoiceEqualizationBandFrequency frequency;
    public int gain;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the frequency: ");
        sb.append(this.frequency);
        sb.append(", the gain: ");
        sb.append(this.gain);
        return StringBuilderCache.release(sb);
    }

    public VoiceEqualizationConfig(VoiceEqualizationBandFrequency voiceEqualizationBandFrequency, int i) {
        this.frequency = voiceEqualizationBandFrequency;
        this.gain = i;
    }
}
