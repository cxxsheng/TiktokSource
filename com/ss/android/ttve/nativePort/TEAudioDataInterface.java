package com.ss.android.ttve.nativePort;

import X.C1763770vtE;
import X.C1765120vvP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.audio.VEAudioSample;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class TEAudioDataInterface implements VEAudioCaptureListener {
    public long handle = nativeCreate();
    public VEAudioCaptureSettings mAudioCaptureSettings;

    private native long nativeCreate();

    private native int nativeInit(long j, int i, int i2, int i3);

    private native void nativeRelease(long j);

    private native int nativeSendArrayData(long j, byte[] bArr, int i, long j2, long j3);

    private native int nativeSendBufferData(long j, ByteBuffer byteBuffer, int i, long j2, long j3);

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
    public void onError(int i, int i2, String str) {
    }

    static {
        TENativeLibsLoader.loadRecorder();
    }

    public long getHandle() {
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
    public synchronized void onReceive(VEAudioSample vEAudioSample) {
        if (this.handle != 0 && this.mAudioCaptureSettings != null && !VEConfigCenter.getInstance().getValue("ve_enable_aaudio_mic_record", false).booleanValue()) {
            if (vEAudioSample.getSampleBuffer() instanceof C1763770vtE) {
                nativeSendArrayData(this.handle, ((C1763770vtE) vEAudioSample.getSampleBuffer()).LIZ, vEAudioSample.getByteSize(), vEAudioSample.getTimeStamp(), (System.nanoTime() / 1000) - vEAudioSample.getTimeStamp());
            } else if (vEAudioSample.getSampleBuffer() instanceof VEAudioSample.ByteBufferSampleBuffer) {
                nativeSendBufferData(this.handle, ((VEAudioSample.ByteBufferSampleBuffer) vEAudioSample.getSampleBuffer()).getBuffer(), vEAudioSample.getByteSize(), vEAudioSample.getTimeStamp(), (System.nanoTime() / 1000) - vEAudioSample.getTimeStamp());
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can not send sample for type=");
                sb.append(this.mAudioCaptureSettings.getDataStore());
                C1765120vvP.LJIIIIZZ("TEAudioDataInterface", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
    public void onInfo(int i, int i2, double d, Object obj) {
        if (i == VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_INIT) {
            VEAudioCaptureSettings vEAudioCaptureSettings = (VEAudioCaptureSettings) obj;
            this.mAudioCaptureSettings = vEAudioCaptureSettings;
            long j = this.handle;
            if (j != 0) {
                nativeInit(j, vEAudioCaptureSettings.getSampleRate(), this.mAudioCaptureSettings.getChannel(), this.mAudioCaptureSettings.getBitSamples());
            }
        }
    }
}
