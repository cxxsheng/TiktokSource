package com.ss.byteaudiokit.type.stream;

/* loaded from: classes49.dex */
public class BAudioKitAudioAuxStreamConfig {
    public int volume = 100;
    public BAudioKitAudioMetaData outputFormat = new BAudioKitAudioMetaData();
    public BAudioKitMixingWithADMOption mixingOptions = new BAudioKitMixingWithADMOption();

    public static class BAudioKitMixingWithADMOption {
        public boolean mixWithCapture;
        public boolean mixWithPlayback;
        public boolean mixWithScreenCapture;
        public boolean mixWithScreenPlayback;
        public int mixWithCaptureVolume = 100;
        public int mixWithPlaybackVolume = 100;
        public int mixWithScreenCaptureVolume = 100;
        public int mixWithScreenPlaybackVolume = 100;
    }

    public int getVolume() {
        return this.volume;
    }

    public boolean getMixWithCaptureOpt() {
        return this.mixingOptions.mixWithCapture;
    }

    public int getMixWithCaptureVolume() {
        return this.mixingOptions.mixWithCaptureVolume;
    }

    public boolean getMixWithPlaybackOpt() {
        return this.mixingOptions.mixWithPlayback;
    }

    public int getMixWithPlaybackVolume() {
        return this.mixingOptions.mixWithPlaybackVolume;
    }

    public boolean getMixWithScreenCaptureOpt() {
        return this.mixingOptions.mixWithScreenCapture;
    }

    public int getMixWithScreenCaptureVolume() {
        return this.mixingOptions.mixWithScreenCaptureVolume;
    }

    public boolean getMixWithScreenPlaybackOpt() {
        return this.mixingOptions.mixWithScreenPlayback;
    }

    public int getMixWithScreenPlaybackVolume() {
        return this.mixingOptions.mixWithScreenPlaybackVolume;
    }

    public int getOutputFrameLength() {
        return this.outputFormat.frameLength;
    }

    public int geOutputSampleRate() {
        return this.outputFormat.sampleRate.value();
    }

    public int getOutputChannelNumber() {
        return this.outputFormat.channelNumber.value();
    }

    public int getOutputFormatType() {
        return this.outputFormat.formatType.value();
    }
}
