package com.ss.byteaudiokit.type;

import com.ss.byteaudiokit.type.stream.BAudioKitEffectState;

/* loaded from: classes13.dex */
public class BAudioKitVoiceEqualizationConfig {
    public int frequency;
    public int gain;
    public BAudioKitEffectState state;
    public String streamName;

    public int getFrequency() {
        return this.frequency;
    }

    public int getGain() {
        return this.gain;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public int getState() {
        return this.state.value();
    }
}
