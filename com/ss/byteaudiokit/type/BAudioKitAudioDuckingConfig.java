package com.ss.byteaudiokit.type;

import com.ss.byteaudiokit.type.stream.BAudioKitEffectState;

/* loaded from: classes13.dex */
public class BAudioKitAudioDuckingConfig {
    public boolean enable;
    public BAudioKitEffectState state;
    public String streamName;

    public boolean getEnable() {
        return this.enable;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public int getState() {
        return this.state.value();
    }
}
