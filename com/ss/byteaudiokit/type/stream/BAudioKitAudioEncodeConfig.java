package com.ss.byteaudiokit.type.stream;

import com.ss.byteaudiokit.type.BAudioKitAudioCodecType;
import com.ss.byteaudiokit.type.BAudioKitChannelNumber;
import com.ss.byteaudiokit.type.BAudioKitSampleRate;

/* loaded from: classes49.dex */
public class BAudioKitAudioEncodeConfig {
    public boolean encEnableBandinFec;
    public boolean encEnableDtx;
    public BAudioKitAudioCodecType codecType = BAudioKitAudioCodecType.AAC;
    public BAudioKitChannelNumber channelNumber = BAudioKitChannelNumber.CHANNEL_STEREO;
    public BAudioKitSampleRate sampleRate = BAudioKitSampleRate.SAMPLE_RATE_48000;
    public int bitrateBps = 128000;
    public int frameLengthMs = 10;

    public int getBitrateBps() {
        return this.bitrateBps;
    }

    public boolean getEncEnableBandinFec() {
        return this.encEnableBandinFec;
    }

    public boolean getEncEnableDtx() {
        return this.encEnableDtx;
    }

    public int getFrameLengthMs() {
        return this.frameLengthMs;
    }

    public int getChannelNumber() {
        return this.channelNumber.value();
    }

    public int getCodecType() {
        return this.codecType.value();
    }

    public int getSampleRate() {
        return this.sampleRate.value();
    }
}
