package com.ss.android.vesdk.audio;

import X.C1763770vtE;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class VEAudioSample {
    public int byteSize;
    public SampleBuffer sampleBuffer;
    public long timeStamp;

    public static class SampleBuffer {
    }

    public static class ByteBufferSampleBuffer extends SampleBuffer {
        public final ByteBuffer LIZ;

        public ByteBuffer getBuffer() {
            return this.LIZ;
        }

        public ByteBufferSampleBuffer(ByteBuffer byteBuffer) {
            this.LIZ = byteBuffer;
        }
    }

    public int getByteSize() {
        return this.byteSize;
    }

    public SampleBuffer getSampleBuffer() {
        return this.sampleBuffer;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public VEAudioSample(SampleBuffer sampleBuffer, int i) {
        this.sampleBuffer = sampleBuffer;
        this.byteSize = i;
    }

    public static VEAudioSample createByteArrayAudioSample(byte[] bArr, int i) {
        return new VEAudioSample(new C1763770vtE(bArr), i);
    }

    public static VEAudioSample createByteBufferAudioSample(ByteBuffer byteBuffer, int i) {
        return new VEAudioSample(new ByteBufferSampleBuffer(byteBuffer), i);
    }
}
