package com.ss.byteaudiokit.type.stream;

/* loaded from: classes.dex */
public class BAudioKitStreamMixingOptions {
    public boolean asyncMixing;
    public boolean bypass;
    public BAudioKitAudioStreamMixingPositionType mixingType;

    public boolean getAsyncMixing() {
        return this.asyncMixing;
    }

    public boolean getBypass() {
        return this.bypass;
    }

    public int getMixingType() {
        return this.mixingType.value();
    }
}
