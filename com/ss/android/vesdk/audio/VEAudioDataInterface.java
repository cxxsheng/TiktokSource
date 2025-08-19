package com.ss.android.vesdk.audio;

import X.C1763770vtE;
import X.InterfaceC1763780vtF;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.audio.VEAudioSample;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class VEAudioDataInterface implements VEAudioCaptureListener, InterfaceC1763780vtF {
    public long handle = nativeCreate();
    public VEAudioCaptureSettings mAudioCaptureSettings;

    private native long nativeCreate();

    private native int nativeOnAudioCapture(long j, byte[] bArr, int i, int i2, int i3, int i4, int i5, long j2, long j3);

    private native void nativeRelease(long j);

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
    public void onError(int i, int i2, String str) {
    }

    @Override // X.InterfaceC1763780vtF
    public long getNativeHandle() {
        return this.handle;
    }

    public synchronized void release() {
        long j = this.handle;
        if (j != 0) {
            nativeRelease(j);
            this.handle = 0L;
        }
    }

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener
    public void onReceive(VEAudioSample vEAudioSample) {
        byte[] bArrArray;
        int iArrayOffset;
        if (this.handle != 0 && this.mAudioCaptureSettings != null) {
            int byteSize = vEAudioSample.getByteSize();
            if (this.mAudioCaptureSettings.getDataStore() == 0) {
                bArrArray = ((C1763770vtE) vEAudioSample.getSampleBuffer()).LIZ;
            } else {
                ByteBuffer buffer = ((VEAudioSample.ByteBufferSampleBuffer) vEAudioSample.getSampleBuffer()).getBuffer();
                if (buffer.hasArray()) {
                    bArrArray = buffer.array();
                    iArrayOffset = buffer.arrayOffset();
                    onAudioCapture(bArrArray, iArrayOffset, byteSize, this.mAudioCaptureSettings.getSampleRate(), this.mAudioCaptureSettings.getChannel(), this.mAudioCaptureSettings.getBitSamples(), vEAudioSample.getTimeStamp(), (System.nanoTime() / 1000) - vEAudioSample.getTimeStamp());
                }
                bArrArray = new byte[byteSize];
                buffer.get(bArrArray, 0, byteSize);
            }
            iArrayOffset = 0;
            onAudioCapture(bArrArray, iArrayOffset, byteSize, this.mAudioCaptureSettings.getSampleRate(), this.mAudioCaptureSettings.getChannel(), this.mAudioCaptureSettings.getBitSamples(), vEAudioSample.getTimeStamp(), (System.nanoTime() / 1000) - vEAudioSample.getTimeStamp());
        }
    }

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
    public void onInfo(int i, int i2, double d, Object obj) {
        if (i == VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_INIT) {
            this.mAudioCaptureSettings = (VEAudioCaptureSettings) obj;
        }
    }

    public synchronized void onAudioCapture(byte[] bArr, int i, int i2, int i3, int i4, int i5, long j, long j2) {
        if (this.handle != 0) {
            nativeOnAudioCapture(getNativeHandle(), bArr, i, i2, i3, i4, i5, j, j2);
        }
    }
}
