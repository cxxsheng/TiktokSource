package com.ss.bytedance.ies.audiorecord.api.model;

/* loaded from: classes8.dex */
public final class AudioStreamFormat {
    public int bitRateBps;
    public int channelNum;
    public int codecType;
    public int frameSizeMs = 20;
    public int sampleRate;

    public final int getBitRateBps() {
        return this.bitRateBps;
    }

    public final int getChannelNum() {
        return this.channelNum;
    }

    public final int getCodecType() {
        return this.codecType;
    }

    public final int getFrameSizeMs() {
        return this.frameSizeMs;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final void setBitRateBps(int i) {
        this.bitRateBps = i;
    }

    public final void setChannelNum(int i) {
        this.channelNum = i;
    }

    public final void setCodecType(int i) {
        this.codecType = i;
    }

    public final void setFrameSizeMs(int i) {
        this.frameSizeMs = i;
    }

    public final void setSampleRate(int i) {
        this.sampleRate = i;
    }

    private final AudioStreamFormat create(int i, int i2, int i3, int i4) {
        return new AudioStreamFormat(i, i2, i3, i4);
    }

    public AudioStreamFormat(int i, int i2, int i3, int i4) {
        this.sampleRate = i;
        this.channelNum = i2;
        this.codecType = i3;
        this.bitRateBps = i4;
    }
}
