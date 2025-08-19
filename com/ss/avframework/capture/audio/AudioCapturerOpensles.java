package com.ss.avframework.capture.audio;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.capture.audio.AudioCapturer;

/* loaded from: classes8.dex */
public class AudioCapturerOpensles extends AudioCapturer {
    public AudioCapturer.AudioCaptureObserver mAudioCaptureObserver;
    public int mChannel;
    public Runnable mCheckRecordingRunnable;
    public Handler mHandler;
    public int mStat;

    private native void nativeCreate(int i, int i2, int i3, int i4);

    private native void nativePause();

    private native void nativeResume();

    private native int nativeStart();

    private native void nativeStop();

    public native boolean nativeRecording();

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void pause() {
        nativePause();
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void resume() {
        nativeResume();
    }

    @Override // com.ss.avframework.engine.MediaSource
    public int status() {
        return this.mStat;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int updateChannel() {
        return this.mChannel;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        stop();
        Handler handler = this.mHandler;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.mCheckRecordingRunnable);
        }
        super.release();
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void stop() {
        if (this.mStat != 2) {
            pause();
            nativeStop();
            this.mStat = 2;
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void start() {
        int iNativeStart = nativeStart();
        if (iNativeStart == 0) {
            this.mStat = 1;
            if (this.mHandler == null) {
                TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
                QmiHandler.setName2(transmitHandler, "AudioCapturerOpensles_start_mHandler");
                this.mHandler = transmitHandler;
                this.mCheckRecordingRunnable = new Runnable() { // from class: com.ss.avframework.capture.audio.AudioCapturerOpensles.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AudioCapturer.AudioCaptureObserver audioCaptureObserver;
                        if (!AudioCapturerOpensles.this.nativeRecording() && (audioCaptureObserver = AudioCapturerOpensles.this.mAudioCaptureObserver) != null) {
                            audioCaptureObserver.onAudioCaptureError(-303, new Exception("OpenSL ES is not recording."));
                        }
                    }
                };
            }
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.postDelayed(this.mCheckRecordingRunnable, PageSessionHandleDelay.DEFAULT);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start failure (");
        sb.append(iNativeStart);
        sb.append(")");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    private void channelChange(int i) {
        this.mChannel = i;
    }

    public AudioCapturerOpensles(int i, int i2, int i3, AudioCapturer.AudioCaptureObserver audioCaptureObserver) {
        this(1, i, i2, i3, audioCaptureObserver);
    }

    public AudioCapturerOpensles(int i, int i2, int i3, int i4, AudioCapturer.AudioCaptureObserver audioCaptureObserver) {
        this.mChannel = i3;
        this.mAudioCaptureObserver = audioCaptureObserver;
        nativeCreate(i, i2, i3, i4);
        setMode(i);
    }
}
