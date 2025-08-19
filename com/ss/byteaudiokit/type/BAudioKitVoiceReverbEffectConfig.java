package com.ss.byteaudiokit.type;

import com.ss.byteaudiokit.type.stream.BAudioKitEffectState;

/* loaded from: classes13.dex */
public class BAudioKitVoiceReverbEffectConfig {
    public float damping;
    public float decayTime;
    public float dryGain;
    public float preDelay;
    public float roomSize;
    public BAudioKitEffectState state;
    public String streamName;
    public float wetGain;

    public float getDamping() {
        return this.damping;
    }

    public float getDecayTime() {
        return this.decayTime;
    }

    public float getDryGain() {
        return this.dryGain;
    }

    public float getPreDelay() {
        return this.preDelay;
    }

    public float getRoomSize() {
        return this.roomSize;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public float getWetGain() {
        return this.wetGain;
    }

    public int getState() {
        return this.state.value();
    }
}
