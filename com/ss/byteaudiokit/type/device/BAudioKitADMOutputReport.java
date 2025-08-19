package com.ss.byteaudiokit.type.device;

/* loaded from: classes19.dex */
public class BAudioKitADMOutputReport {
    public String audioLayer;
    public double auxDuration;
    public int auxLevel;
    public int duckingAuxInputLevel;
    public int duckingAuxOutputLevel;
    public double duckingRtf;
    public int duckingSpeechInputLevel;
    public int duckingSpeechOutputLevel;
    public long earmonitorDelayMs;
    public int headsetMonitorVolume;
    public boolean isPlayStarted;
    public boolean isSystemDefaultPlayDevice;
    public int playChannels;
    public double playFrameRate;
    public double playLevel;
    public double playLevelFullRange;
    public double playLevelRight;
    public int playSampleRate;
    public double playTotalDuration;
    public double playTotalEnergy;
    public boolean playbackDownmixEnable;
    public boolean playbackPostEnable;
    public int playbackPostInputLevel;
    public int playbackPostOutputLevel;
    public float playbackVolume;
    public int postChannelNum;
    public boolean postEnableDrc;
    public boolean postEnableEq;
    public int postFilterInputLevel;
    public int postFilterOutputLevel;
    public double postFilterRtf;
    public int postPlayGain;
    public int postSampleRate;
    public double premixFilterInputLevel;
    public double premixFilterOutputLevel;
    public double premixFilterRtf;
    public boolean spatialAudioExternalModelAvailable;
    public int speakerAppVolume;
    public boolean speakerMute;
    public int speakerSysVolume;

    public static BAudioKitADMOutputReport create() {
        return new BAudioKitADMOutputReport();
    }

    private void setAudioLayer(String str) {
        this.audioLayer = str;
    }

    private void setAuxDuration(double d) {
        this.auxDuration = d;
    }

    private void setAuxLevel(int i) {
        this.auxLevel = i;
    }

    private void setDuckingAuxInputLevel(int i) {
        this.duckingAuxInputLevel = i;
    }

    private void setDuckingAuxOutputLevel(int i) {
        this.duckingAuxOutputLevel = i;
    }

    private void setDuckingRtf(double d) {
        this.duckingRtf = d;
    }

    private void setDuckingSpeechInputLevel(int i) {
        this.duckingSpeechInputLevel = i;
    }

    private void setDuckingSpeechOutputLevel(int i) {
        this.duckingSpeechOutputLevel = i;
    }

    private void setEarmonitorDelayMs(long j) {
        this.earmonitorDelayMs = j;
    }

    private void setHeadsetMonitorVolume(int i) {
        this.headsetMonitorVolume = i;
    }

    private void setPlayChannels(int i) {
        this.playChannels = i;
    }

    private void setPlayFrameRate(double d) {
        this.playFrameRate = d;
    }

    private void setPlayLevel(double d) {
        this.playLevel = d;
    }

    private void setPlayLevelFullRange(double d) {
        this.playLevelFullRange = d;
    }

    private void setPlayLevelRight(double d) {
        this.playLevelRight = d;
    }

    private void setPlaySampleRate(int i) {
        this.playSampleRate = i;
    }

    private void setPlayStarted(boolean z) {
        this.isPlayStarted = z;
    }

    private void setPlayTotalDuration(double d) {
        this.playTotalDuration = d;
    }

    private void setPlayTotalEnergy(double d) {
        this.playTotalEnergy = d;
    }

    private void setPlaybackDownmixEnable(boolean z) {
        this.playbackDownmixEnable = z;
    }

    private void setPlaybackPostEnable(boolean z) {
        this.playbackPostEnable = z;
    }

    private void setPlaybackPostInputLevel(int i) {
        this.playbackPostInputLevel = i;
    }

    private void setPlaybackPostOutputLevel(int i) {
        this.playbackPostOutputLevel = i;
    }

    private void setPlaybackVolume(float f) {
        this.playbackVolume = f;
    }

    private void setPostChannelNum(int i) {
        this.postChannelNum = i;
    }

    private void setPostEnableDrc(boolean z) {
        this.postEnableDrc = z;
    }

    private void setPostEnableEq(boolean z) {
        this.postEnableEq = z;
    }

    private void setPostFilterInputLevel(int i) {
        this.postFilterInputLevel = i;
    }

    private void setPostFilterOutputLevel(int i) {
        this.postFilterOutputLevel = i;
    }

    private void setPostFilterRtf(double d) {
        this.postFilterRtf = d;
    }

    private void setPostPlayGain(int i) {
        this.postPlayGain = i;
    }

    private void setPostSampleRate(int i) {
        this.postSampleRate = i;
    }

    private void setPremixFilterInputLevel(double d) {
        this.premixFilterInputLevel = d;
    }

    private void setPremixFilterOutputLevel(double d) {
        this.premixFilterOutputLevel = d;
    }

    private void setPremixFilterRtf(double d) {
        this.premixFilterRtf = d;
    }

    private void setSpatialAudioExternalModelAvailable(boolean z) {
        this.spatialAudioExternalModelAvailable = z;
    }

    private void setSpeakerAppVolume(int i) {
        this.speakerAppVolume = i;
    }

    private void setSpeakerMute(boolean z) {
        this.speakerMute = z;
    }

    private void setSpeakerSysVolume(int i) {
        this.speakerSysVolume = i;
    }

    private void setSystemDefaultPlayDevice(boolean z) {
        this.isSystemDefaultPlayDevice = z;
    }
}
