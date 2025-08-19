package com.ss.avframework.livestreamv2.capture;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.utils.ThreadUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class AudioCapturerExternal extends AudioCapturer {

    /* renamed from: m, reason: collision with root package name */
    public int f14116m;
    public AudioCapturer.AudioCaptureObserver mAudioCaptureObserver;
    public int mBitwidth;
    public int mChannel;
    public Handler mHandler;
    public int mSampleHZ;
    public long mStartTimestamp;
    public Object mStopFence = new Object();
    public boolean mStart = false;
    public int mSize = 0;
    public ByteBuffer mByteBuffer10ms = ByteBuffer.allocateDirect(4096);

    @Override // com.ss.avframework.engine.MediaSource
    public int status() {
        return 1;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int updateChannel() {
        return this.mChannel;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void stop() {
        synchronized (this.mStopFence) {
            this.mStart = false;
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void start() {
        nativeAdaptedOutputFormat(this.mSampleHZ, this.mChannel, this.mBitwidth);
        synchronized (this.mStopFence) {
            this.mStart = true;
        }
    }

    public void onData(final Buffer buffer, final int i, final int i2, final int i3, final long j) {
        Handler handler = this.mHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: X.0OaQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.f.nativeOnData(buffer, i, i2, i3, j);
                }
            });
        } else {
            nativeOnData(buffer, i, i2, i3, j);
        }
    }

    public AudioCapturerExternal(int i, int i2, int i3, Handler handler, AudioCapturer.AudioCaptureObserver audioCaptureObserver) {
        this.mAudioCaptureObserver = audioCaptureObserver;
        this.mSampleHZ = i;
        this.mChannel = i2;
        this.mBitwidth = i3;
        this.mHandler = handler;
    }

    public int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        ByteBuffer byteBufferAllocateDirect;
        if (this.mStart) {
            if (!byteBuffer.isDirect()) {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.capacity());
                byteBuffer.position(0);
                byteBufferAllocateDirect.put(byteBuffer);
                byteBufferAllocateDirect.position(0);
            } else {
                byteBufferAllocateDirect = byteBuffer;
            }
            onData(byteBufferAllocateDirect, i4 / i2, i, i2, j);
            return 0;
        }
        return -1;
    }

    private void adjustBufferTo10MsAndSend(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        ByteBuffer byteBufferAllocate;
        int i5 = ((i2 * i) / 100) * 2;
        byteBuffer.position(0);
        int i6 = i4 * 2;
        if (byteBuffer.capacity() < i6) {
            return;
        }
        if (i5 > this.mSize) {
            int iPosition = this.mByteBuffer10ms.position();
            if (iPosition > 0) {
                byteBufferAllocate = ByteBuffer.allocate(iPosition);
                this.mByteBuffer10ms.position(0);
                this.mByteBuffer10ms.limit(iPosition);
                byteBufferAllocate.put(this.mByteBuffer10ms);
            } else {
                byteBufferAllocate = null;
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i5);
            this.mByteBuffer10ms = byteBufferAllocateDirect;
            byteBufferAllocateDirect.position(0);
            this.mSize = i5;
            if (byteBufferAllocate != null) {
                byteBufferAllocate.position(0);
                this.mByteBuffer10ms.put(byteBufferAllocate);
            }
        }
        if (this.mByteBuffer10ms.position() + i6 >= i5) {
            this.mStartTimestamp = j / 1000;
            boolean z = true;
            int i7 = 0;
            do {
                int iPosition2 = this.mByteBuffer10ms.position();
                byteBuffer.position(i7);
                if (iPosition2 > 0) {
                    int i8 = i5 - iPosition2;
                    byteBuffer.limit(i8);
                    this.mByteBuffer10ms.put(byteBuffer.slice());
                    this.mByteBuffer10ms.position(0);
                    this.mByteBuffer10ms.limit(i5);
                    this.mByteBuffer10ms.limit(this.mSize);
                    this.mByteBuffer10ms.position(0);
                    onData(byteBuffer.slice(), i / 100, i, i2, this.mStartTimestamp * 1000);
                    i7 += i8;
                    byteBuffer.limit(i6);
                } else if (i6 - i7 > i5) {
                    byteBuffer.limit(i5);
                    onData(byteBuffer.slice(), i / 100, i, i2, this.mStartTimestamp * 1000);
                    i7 += i5;
                } else {
                    byteBuffer.limit(i6);
                    this.mByteBuffer10ms.put(byteBuffer.slice());
                    z = false;
                }
                this.mStartTimestamp += 10;
            } while (z);
        }
    }
}
