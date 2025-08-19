package com.ss.byteaudiokit.type.stream;

/* loaded from: classes49.dex */
public class BAudioKitAudioInputStreamConfig {
    public boolean mute;
    public int volume = 100;
    public BAudioKitAudioMetaData inputFormat = new BAudioKitAudioMetaData();
    public BAudioKitAudioEncodeConfig outputFormat = new BAudioKitAudioEncodeConfig();

    public boolean getMute() {
        return this.mute;
    }

    public int getVolume() {
        return this.volume;
    }

    public int getInputFrameLength() {
        return this.inputFormat.frameLength;
    }

    public int getOutputBitrateBps() {
        return this.outputFormat.bitrateBps;
    }

    public boolean getOutputEncEnableBandinFec() {
        return this.outputFormat.encEnableBandinFec;
    }

    public boolean getOutputEncEnableDtx() {
        return this.outputFormat.encEnableDtx;
    }

    public int getOutputFrameLengthMs() {
        return this.outputFormat.frameLengthMs;
    }

    public int getInputChannelNumber() {
        return this.inputFormat.channelNumber.value();
    }

    public int getInputFormatType() {
        return this.inputFormat.formatType.value();
    }

    public int getInputSampleRate() {
        return this.inputFormat.sampleRate.value();
    }

    public int getOutputChannelNumber() {
        return this.outputFormat.channelNumber.value();
    }

    public int getOutputCodecType() {
        return this.outputFormat.codecType.value();
    }

    public int getOutputSampleRate() {
        return this.outputFormat.sampleRate.value();
    }
}
