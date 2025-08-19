package com.ss.avframework.recorder;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.util.AndroidRuntimeException;
import com.ss.avframework.transport.MP4Transport;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class NativeMp4Recorder extends MP4Transport implements MediaRecorder {
    @Override // com.ss.avframework.recorder.MediaRecorder
    public int start() {
        nativeStartRecord();
        return 0;
    }

    @Override // com.ss.avframework.recorder.MediaRecorder
    public int stop() {
        nativeStopRecord();
        return 0;
    }

    @Override // com.ss.avframework.transport.MP4Transport, com.ss.avframework.transport.NativeTransport, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        super.release();
    }

    @Override // com.ss.avframework.recorder.MediaRecorder
    public int addTrack(MediaFormat mediaFormat) {
        throw new AndroidRuntimeException("Should not be here.");
    }

    public NativeMp4Recorder(boolean z, boolean z2) {
        super(z, z2);
    }

    @Override // com.ss.avframework.recorder.MediaRecorder
    public int writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        throw new AndroidRuntimeException("Should not be here.");
    }
}
