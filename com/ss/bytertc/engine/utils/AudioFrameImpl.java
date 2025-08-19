package com.ss.bytertc.engine.utils;

import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioFrameType;
import com.ss.bytertc.engine.data.AudioSampleRate;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class AudioFrameImpl implements IAudioFrame {
    public ByteBuffer byteBuffer;
    public AudioChannel channel;
    public ByteBuffer extraBuffer;
    public AudioFrameType frameType;
    public AudioSampleRate sampleRate;
    public int samplesPerChannel;
    public long timestamp;

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public void release() {
    }

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public AudioChannel channel() {
        return this.channel;
    }

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public AudioFrameType frame_type() {
        return this.frameType;
    }

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public ByteBuffer getDataBuffer() {
        return this.byteBuffer;
    }

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public ByteBuffer getExtraInfo() {
        return this.extraBuffer;
    }

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public AudioSampleRate sample_rate() {
        return this.sampleRate;
    }

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public long timestamp_us() {
        return this.timestamp;
    }

    public AudioFrameImpl() {
        this.frameType = AudioFrameType.FRAME_TYPE_PCM16;
    }

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public int data_size() {
        return this.samplesPerChannel * this.channel.value() * 2;
    }

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public int extraInfoSize() {
        ByteBuffer byteBuffer = this.extraBuffer;
        if (byteBuffer != null) {
            return byteBuffer.capacity();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.utils.IAudioFrame
    public int setExtraInfo(ByteBuffer byteBuffer) {
        this.extraBuffer = byteBuffer;
        return 0;
    }

    public AudioFrameImpl(ByteBuffer byteBuffer, int i, AudioSampleRate audioSampleRate, AudioChannel audioChannel) {
        this.frameType = AudioFrameType.FRAME_TYPE_PCM16;
        this.byteBuffer = byteBuffer;
        this.samplesPerChannel = i;
        this.sampleRate = audioSampleRate;
        this.channel = audioChannel;
    }

    public AudioFrameImpl(byte[] bArr, int i, AudioSampleRate audioSampleRate, AudioChannel audioChannel, byte[] bArr2) {
        this(ByteBuffer.wrap(bArr), i, audioSampleRate, audioChannel, ByteBuffer.wrap(bArr2));
    }

    public AudioFrameImpl(ByteBuffer byteBuffer, int i, AudioSampleRate audioSampleRate, AudioChannel audioChannel, ByteBuffer byteBuffer2) {
        this.frameType = AudioFrameType.FRAME_TYPE_PCM16;
        this.byteBuffer = byteBuffer;
        this.samplesPerChannel = i;
        this.sampleRate = audioSampleRate;
        this.channel = audioChannel;
        this.extraBuffer = byteBuffer2;
    }
}
