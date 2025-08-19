package com.ss.byteaudiokit.type.stream;

/* loaded from: classes49.dex */
public class BAudioKitInputStreamReport {
    public int audioSendDelayTime;
    public int encAacAot;
    public boolean encAacHw;
    public int encAacTranstype;
    public int encBitrate;
    public int encChannelNum;
    public String encCodecType;
    public int encDtxCount;
    public int encFecOffset;
    public int encFrameLength;
    public double encInbandFecLossrate;
    public double encInbandFecRate;
    public double encInputAudioLevel;
    public double encInputAudioLevelFullRange;
    public int encInputChannelNum;
    public double encInputDuration;
    public double encInputEnergy;
    public int encInputGain;
    public boolean encInputMute;
    public int encInputSampleRate;
    public double encRtf;
    public int encSampleRate;
    public int encTargetBitrate;
    public float[] encodeSpectrumIndication;
    public int encodeVadIndication;
    public boolean impactDevice;
    public String inputSinkAddr;
    public double inputSinkFrameRate;
    public int inputSinkPtsMs;
    public double inputSinkRtf;
    public boolean localCaptureEnabled;
    public boolean loudnormEnable;
    public int mixOutChannels;
    public int mixOutLevel;
    public int mixOutSampleRate;
    public int mixSource;
    public boolean smartMixEnable;
    public String streamAddr;
    public int streamId;
    public String streamName;
    public int streamState;

    public static BAudioKitInputStreamReport create() {
        return new BAudioKitInputStreamReport();
    }

    public void setAudioSendDelayTime(int i) {
        this.audioSendDelayTime = i;
    }

    public void setEncAacAot(int i) {
        this.encAacAot = i;
    }

    public void setEncAacHw(boolean z) {
        this.encAacHw = z;
    }

    public void setEncAacTranstype(int i) {
        this.encAacTranstype = i;
    }

    public void setEncBitrate(int i) {
        this.encBitrate = i;
    }

    public void setEncChannelNum(int i) {
        this.encChannelNum = i;
    }

    public void setEncCodecType(String str) {
        this.encCodecType = str;
    }

    public void setEncDtxCount(int i) {
        this.encDtxCount = i;
    }

    public void setEncFecOffset(int i) {
        this.encFecOffset = i;
    }

    public void setEncFrameLength(int i) {
        this.encFrameLength = i;
    }

    public void setEncInbandFecLossrate(double d) {
        this.encInbandFecLossrate = d;
    }

    public void setEncInbandFecRate(double d) {
        this.encInbandFecRate = d;
    }

    public void setEncInputAudioLevel(double d) {
        this.encInputAudioLevel = d;
    }

    public void setEncInputAudioLevelFullRange(double d) {
        this.encInputAudioLevelFullRange = d;
    }

    public void setEncInputChannelNum(int i) {
        this.encInputChannelNum = i;
    }

    public void setEncInputDuration(double d) {
        this.encInputDuration = d;
    }

    public void setEncInputEnergy(double d) {
        this.encInputEnergy = d;
    }

    public void setEncInputGain(int i) {
        this.encInputGain = i;
    }

    public void setEncInputMute(boolean z) {
        this.encInputMute = z;
    }

    public void setEncInputSampleRate(int i) {
        this.encInputSampleRate = i;
    }

    public void setEncRtf(double d) {
        this.encRtf = d;
    }

    public void setEncSampleRate(int i) {
        this.encSampleRate = i;
    }

    public void setEncTargetBitrate(int i) {
        this.encTargetBitrate = i;
    }

    public void setEncodeVadIndication(int i) {
        this.encodeVadIndication = i;
    }

    public void setImpactDevice(boolean z) {
        this.impactDevice = z;
    }

    public void setInputSinkAddr(String str) {
        this.inputSinkAddr = str;
    }

    public void setInputSinkFrameRate(double d) {
        this.inputSinkFrameRate = d;
    }

    public void setInputSinkPtsMs(int i) {
        this.inputSinkPtsMs = i;
    }

    public void setInputSinkRtf(double d) {
        this.inputSinkRtf = d;
    }

    public void setLocalCaptureEnabled(boolean z) {
        this.localCaptureEnabled = z;
    }

    public void setLoudnormEnable(boolean z) {
        this.loudnormEnable = z;
    }

    public void setMixOutChannels(int i) {
        this.mixOutChannels = i;
    }

    public void setMixOutLevel(int i) {
        this.mixOutLevel = i;
    }

    public void setMixOutSampleRate(int i) {
        this.mixOutSampleRate = i;
    }

    public void setMixSource(int i) {
        this.mixSource = i;
    }

    public void setSmartMixEnable(boolean z) {
        this.smartMixEnable = z;
    }

    public void setStreamAddr(String str) {
        this.streamAddr = str;
    }

    public void setStreamId(int i) {
        this.streamId = i;
    }

    public void setStreamName(String str) {
        this.streamName = str;
    }

    public void setStreamState(int i) {
        this.streamState = i;
    }
}
