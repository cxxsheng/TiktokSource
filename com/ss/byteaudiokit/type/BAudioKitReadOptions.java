package com.ss.byteaudiokit.type;

/* loaded from: classes.dex */
public class BAudioKitReadOptions {
    public BAudioKitFileDecoderType decoderType;
    public boolean isAsync;
    public BAudioKitSeekMode seekMode;
    public int seekTimeUs;

    public boolean getIsAsync() {
        return this.isAsync;
    }

    public int getSeekTimeUs() {
        return this.seekTimeUs;
    }

    public int getDecoderType() {
        return this.decoderType.value();
    }

    public int getSeekMode() {
        return this.seekMode.value();
    }
}
