package com.ss.byteaudiokit.type.device;

import com.ss.byteaudiokit.type.stream.BAudioKitAudioMetaData;

/* loaded from: classes42.dex */
public class BAudioKitScreenConfig {
    public boolean mute;
    public BAudioKitAudioScreenSourceType sourceType = BAudioKitAudioScreenSourceType.BUILD_IN;
    public int volume = 100;
    public BAudioKitAudioMetaData outputFormat = new BAudioKitAudioMetaData();

    public int getVolume() {
        return this.volume;
    }

    public boolean isMute() {
        return this.mute;
    }

    public int getSourceType() {
        return this.sourceType.value();
    }
}
