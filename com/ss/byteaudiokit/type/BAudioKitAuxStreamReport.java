package com.ss.byteaudiokit.type;

/* loaded from: classes19.dex */
public class BAudioKitAuxStreamReport {
    public String auxSinkAddr;
    public double auxSinkFrameRate;
    public double auxSinkRtf;
    public float brightness;
    public int fileAudioTrack;
    public int fileDuration;
    public int fileLoopCount;
    public int filePosition;
    public float integratedLoudness;
    public float keyEstimation;
    public boolean mixToInput;
    public int mixToInputGain;
    public boolean mixToOutput;
    public int mixToOutputGain;
    public int playoutDropCount;
    public double playoutDuration;
    public double playoutEnergy;
    public double playoutLevel;
    public int publishDropCount;
    public double publishLevel;
    public int publishToPlayoutDelayMs;
    public double publishTotalDuration;
    public double publishTotalEnergy;
    public float spectralCentroid;
    public String streamAddr;
    public int streamGain;
    public int streamId;
    public boolean streamMuted;
    public String streamName;
    public int streamType;

    public static BAudioKitAuxStreamReport create() {
        return new BAudioKitAuxStreamReport();
    }

    public void setAuxSinkAddr(String str) {
        this.auxSinkAddr = str;
    }

    public void setAuxSinkFrameRate(double d) {
        this.auxSinkFrameRate = d;
    }

    public void setAuxSinkRtf(double d) {
        this.auxSinkRtf = d;
    }

    public void setBrightness(float f) {
        this.brightness = f;
    }

    public void setFileAudioTrack(int i) {
        this.fileAudioTrack = i;
    }

    public void setFileDuration(int i) {
        this.fileDuration = i;
    }

    public void setFileLoopCount(int i) {
        this.fileLoopCount = i;
    }

    public void setFilePosition(int i) {
        this.filePosition = i;
    }

    public void setIntegratedLoudness(float f) {
        this.integratedLoudness = f;
    }

    public void setKeyEstimation(float f) {
        this.keyEstimation = f;
    }

    public void setMixToInput(boolean z) {
        this.mixToInput = z;
    }

    public void setMixToInputGain(int i) {
        this.mixToInputGain = i;
    }

    public void setMixToOutput(boolean z) {
        this.mixToOutput = z;
    }

    public void setMixToOutputGain(int i) {
        this.mixToOutputGain = i;
    }

    public void setPlayoutDropCount(int i) {
        this.playoutDropCount = i;
    }

    public void setPlayoutDuration(double d) {
        this.playoutDuration = d;
    }

    public void setPlayoutEnergy(double d) {
        this.playoutEnergy = d;
    }

    public void setPlayoutLevel(double d) {
        this.playoutLevel = d;
    }

    public void setPublishDropCount(int i) {
        this.publishDropCount = i;
    }

    public void setPublishLevel(double d) {
        this.publishLevel = d;
    }

    public void setPublishToPlayoutDelayMs(int i) {
        this.publishToPlayoutDelayMs = i;
    }

    public void setPublishTotalDuration(double d) {
        this.publishTotalDuration = d;
    }

    public void setPublishTotalEnergy(double d) {
        this.publishTotalEnergy = d;
    }

    public void setSpectralCentroid(float f) {
        this.spectralCentroid = f;
    }

    public void setStreamAddr(String str) {
        this.streamAddr = str;
    }

    public void setStreamGain(int i) {
        this.streamGain = i;
    }

    public void setStreamId(int i) {
        this.streamId = i;
    }

    public void setStreamMuted(boolean z) {
        this.streamMuted = z;
    }

    public void setStreamName(String str) {
        this.streamName = str;
    }

    public void setStreamType(int i) {
        this.streamType = i;
    }
}
