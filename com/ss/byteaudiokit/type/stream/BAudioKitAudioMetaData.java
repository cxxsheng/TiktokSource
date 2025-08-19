package com.ss.byteaudiokit.type.stream;

import com.ss.byteaudiokit.type.BAudioKitAudioFormatType;
import com.ss.byteaudiokit.type.BAudioKitChannelNumber;
import com.ss.byteaudiokit.type.BAudioKitSampleRate;

/* loaded from: classes49.dex */
public class BAudioKitAudioMetaData {
    public BAudioKitSampleRate sampleRate = BAudioKitSampleRate.SAMPLE_RATE_48000;
    public BAudioKitChannelNumber channelNumber = BAudioKitChannelNumber.CHANNEL_STEREO;
    public int frameLength = 10;
    public BAudioKitAudioFormatType formatType = BAudioKitAudioFormatType.PCM_I16;

    public int getFrameLength() {
        return this.frameLength;
    }

    public int getChannelNumber() {
        return this.channelNumber.value();
    }

    public int getFormatType() {
        return this.formatType.value();
    }

    public int getSampleRate() {
        return this.sampleRate.value();
    }
}
