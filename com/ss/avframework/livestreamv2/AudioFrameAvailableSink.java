package com.ss.avframework.livestreamv2;

import android.os.Handler;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.livestreamv2.ILiveStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class AudioFrameAvailableSink extends AudioSink {
    public AudioDeviceModule mAdm;
    public final boolean mEnableAsyncDataConsume;
    public final Handler mHandler;
    public final Handler mWorkHandler;
    public List<ILiveStream.IAudioFrameAvailableListener> mListeners = new ArrayList();
    public List<ILiveStream.IAudioFrameAvailableListener> mListenersToBeAdded = new ArrayList();
    public List<ILiveStream.IAudioFrameAvailableListener> mListenersToBeRemoved = new ArrayList();
    public List<ILiveStream.IAudioFrameAvailableListener> mListenersCurrent = new ArrayList();
    public final Object mFence = new Object();
    public boolean mAudioFrameConsumeIsEnable = false;

    @Override // com.ss.avframework.engine.AudioSink
    public void onNoData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$DisableTrueAudioConsumeByListerner$2() {
        this.mAdm.removeAudioSink(3, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$EnableTrueAudioConsumeByListerner$1() {
        this.mAdm.addAudioSink(3, this);
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        if (this.mEnableAsyncDataConsume) {
            this.mAdm.removeAudioSink(3, this);
        }
        super.release();
    }

    private void DisableTrueAudioConsumeByListerner(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        if (iAudioFrameAvailableListener == null) {
            return;
        }
        if (this.mListenersCurrent.contains(iAudioFrameAvailableListener)) {
            this.mListenersCurrent.remove(iAudioFrameAvailableListener);
        }
        if (this.mAudioFrameConsumeIsEnable && this.mListenersCurrent.isEmpty()) {
            this.mAudioFrameConsumeIsEnable = false;
            this.mWorkHandler.post(new Runnable() { // from class: X.0Obe
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$DisableTrueAudioConsumeByListerner$2();
                }
            });
        }
    }

    private void EnableTrueAudioConsumeByListerner(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        if (iAudioFrameAvailableListener == null) {
            return;
        }
        if (!this.mListenersCurrent.contains(iAudioFrameAvailableListener)) {
            this.mListenersCurrent.add(iAudioFrameAvailableListener);
        }
        if (!this.mAudioFrameConsumeIsEnable && !this.mListenersCurrent.isEmpty()) {
            this.mAudioFrameConsumeIsEnable = true;
            this.mWorkHandler.post(new Runnable() { // from class: X.0Obd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$EnableTrueAudioConsumeByListerner$1();
                }
            });
        }
    }

    public void addListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        synchronized (this.mFence) {
            this.mListenersToBeRemoved.remove(iAudioFrameAvailableListener);
            if (!this.mListeners.contains(iAudioFrameAvailableListener) && !this.mListenersToBeAdded.contains(iAudioFrameAvailableListener)) {
                this.mListenersToBeAdded.add(iAudioFrameAvailableListener);
            }
            if (this.mEnableAsyncDataConsume) {
                EnableTrueAudioConsumeByListerner(iAudioFrameAvailableListener);
            }
        }
    }

    public void removeListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        synchronized (this.mFence) {
            this.mListenersToBeAdded.remove(iAudioFrameAvailableListener);
            if (this.mListeners.contains(iAudioFrameAvailableListener) && !this.mListenersToBeRemoved.contains(iAudioFrameAvailableListener)) {
                this.mListenersToBeRemoved.add(iAudioFrameAvailableListener);
            }
            if (this.mEnableAsyncDataConsume) {
                DisableTrueAudioConsumeByListerner(iAudioFrameAvailableListener);
            }
        }
    }

    public AudioFrameAvailableSink(Handler handler, Handler handler2, AudioDeviceModule audioDeviceModule, boolean z) {
        this.mHandler = handler2;
        this.mEnableAsyncDataConsume = z;
        this.mWorkHandler = handler;
        this.mAdm = audioDeviceModule;
    }

    @Override // com.ss.avframework.engine.AudioSink
    public void onData(Buffer buffer, final int i, final int i2, final int i3, final long j) {
        final Buffer buffer2;
        Handler handler;
        if (this.mEnableAsyncDataConsume) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(buffer.capacity());
            buffer.position(0);
            byteBufferAllocateDirect.put((ByteBuffer) buffer);
            byteBufferAllocateDirect.position(0);
            buffer2 = byteBufferAllocateDirect;
        } else {
            buffer2 = buffer;
        }
        Runnable runnable = new Runnable() { // from class: X.0Obc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onData$0(buffer2, i, i2, i3, j);
            }
        };
        if (this.mEnableAsyncDataConsume && (handler = this.mHandler) != null) {
            handler.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onData$0(Buffer buffer, int i, int i2, int i3, long j) {
        synchronized (this.mFence) {
            if (!this.mListenersToBeAdded.isEmpty()) {
                this.mListeners.addAll(this.mListenersToBeAdded);
                this.mListenersToBeAdded.clear();
            }
            if (!this.mListenersToBeRemoved.isEmpty()) {
                this.mListeners.removeAll(this.mListenersToBeRemoved);
                this.mListenersToBeRemoved.clear();
            }
        }
        for (ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener : this.mListeners) {
            if (iAudioFrameAvailableListener != null) {
                buffer.position(0);
                iAudioFrameAvailableListener.onAudioFrameAvailable(buffer, i, i2, i3, j);
            }
        }
    }
}
