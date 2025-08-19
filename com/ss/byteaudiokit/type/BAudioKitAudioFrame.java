package com.ss.byteaudiokit.type;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes49.dex */
public class BAudioKitAudioFrame {
    public long accompanyTimestampUs;
    public int bitrateBps;
    public ByteBuffer data;
    public int dataSize;
    public long encodeTimestampUs;
    public long inputTimestampUs;
    public long publishEventSessionId;
    public long renderTimestampUs;
    public long sequenceNumber;
    public long subscribeEventSessionId;
    public long timestampMs;
    public BAudioKitAudioCodecType codecType = BAudioKitAudioCodecType.RAW;
    public BAudioKitAACTransType aacTransType = BAudioKitAACTransType.TTInvalid;
    public BAudioKitAudioFormatType formatType = BAudioKitAudioFormatType.PCM_I32;
    public BAudioKitSampleRate sampleRate = BAudioKitSampleRate.SAMPLE_RATE_48000;
    public BAudioKitChannelNumber channelNumber = BAudioKitChannelNumber.CHANNEL_STEREO;
    public long frameLengthMs = 20;

    public long getAccompanyTimestampUs() {
        return this.accompanyTimestampUs;
    }

    public int getBitrateBps() {
        return this.bitrateBps;
    }

    public int getDataSize() {
        return this.dataSize;
    }

    public long getEncodeTimestampUs() {
        return this.encodeTimestampUs;
    }

    public long getFrameLengthMs() {
        return this.frameLengthMs;
    }

    public long getInputTimestampUs() {
        return this.inputTimestampUs;
    }

    public long getPublishEventSessionId() {
        return this.publishEventSessionId;
    }

    public long getRenderTimestampUs() {
        return this.renderTimestampUs;
    }

    public long getSequenceNumber() {
        return this.sequenceNumber;
    }

    public long getSubscribeEventSessionId() {
        return this.subscribeEventSessionId;
    }

    public long getTimestampMs() {
        return this.timestampMs;
    }

    public static BAudioKitAudioFrame create() {
        return new BAudioKitAudioFrame();
    }

    public int getAacTransType() {
        return this.aacTransType.value();
    }

    public int getChannelNumber() {
        return this.channelNumber.value();
    }

    public int getCodecType() {
        return this.codecType.value();
    }

    public byte[] getData() {
        return this.data.array();
    }

    public int getFormatType() {
        return this.formatType.value();
    }

    public int getSampleRate() {
        return this.sampleRate.value();
    }

    private void setAccompanyTimestampUs(long j) {
        this.accompanyTimestampUs = j;
    }

    private void setBitrateBps(int i) {
        this.bitrateBps = i;
    }

    private void setDataSize(int i) {
        this.dataSize = i;
    }

    private void setEncodeTimestampUs(long j) {
        this.encodeTimestampUs = j;
    }

    private void setFrameLengthMs(long j) {
        this.frameLengthMs = j;
    }

    private void setInputTimestampUs(long j) {
        this.inputTimestampUs = j;
    }

    private void setPublishEventSessionId(long j) {
        this.publishEventSessionId = j;
    }

    private void setRenderTimestampUs(long j) {
        this.renderTimestampUs = j;
    }

    private void setSequenceNumber(long j) {
        this.sequenceNumber = j;
    }

    private void setSubscribeEventSessionId(long j) {
        this.subscribeEventSessionId = j;
    }

    private void setTimestampMs(long j) {
        this.timestampMs = j;
    }

    private void setAacTransType(int i) {
        this.aacTransType = BAudioKitAACTransType.fromId(i);
    }

    private void setChannelNumber(int i) {
        this.channelNumber = BAudioKitChannelNumber.fromId(i);
    }

    private void setCodecType(int i) {
        this.codecType = BAudioKitAudioCodecType.fromId(i);
    }

    private void setFormatType(int i) {
        this.formatType = BAudioKitAudioFormatType.fromId(i);
    }

    private void setSampleRate(int i) {
        this.sampleRate = BAudioKitSampleRate.fromId(i);
    }

    private void setData(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        this.data = byteBuffer;
    }
}
