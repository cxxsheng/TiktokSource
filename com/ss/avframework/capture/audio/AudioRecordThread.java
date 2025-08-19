package com.ss.avframework.capture.audio;

import android.media.AudioRecord;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ByteBufferUtils;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TimeUtils;
import java.nio.ByteBuffer;
import java.util.Deque;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class AudioRecordThread implements Runnable {
    public CallbackRunnable _d_p;
    public int delayIndex;
    public AudioRecord mAudioRecord;
    public IAudioRecordThreadObserver mAudioRecordThreadObserver;
    public final ByteBuffer mByteBuffer;
    public final int mChannel;
    public int mContinueAudioSilenceTimeInMs;
    public SafeHandlerThread mDeliverThread;
    public final int mSample;
    public final int mScreenAudioCaptureDelayMicPackage;
    public volatile boolean keepAlive = true;
    public Deque<ByteBuffer> mQueue = new LinkedList();

    public interface IAudioRecordThreadObserver {
        void onAudioDataIsSilence();

        void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

        void onError(int i, Exception exc);
    }

    public void start() {
        this.mDeliverThread.post(this);
    }

    public void stop() {
        SafeHandlerThreadPoolExecutor.unlockThread(this.mDeliverThread);
        AVLog.d("AudioRecordThread", "stop");
        this.keepAlive = false;
        Deque<ByteBuffer> deque = this.mQueue;
        if (deque != null) {
            deque.clear();
            this.mQueue = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        int i;
        IAudioRecordThreadObserver iAudioRecordThreadObserver;
        Process.setThreadPriority(-19);
        long jNanoTime = TimeUtils.nanoTime() / 1000;
        while (this.keepAlive) {
            try {
                AudioRecord audioRecord = this.mAudioRecord;
                ByteBuffer byteBuffer = this.mByteBuffer;
                i = audioRecord.read(byteBuffer, byteBuffer.capacity());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.cap.au.AudioRecordThread", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                i = -3;
            }
            if (i == this.mByteBuffer.capacity()) {
                if (isSilence(this.mByteBuffer)) {
                    this.mContinueAudioSilenceTimeInMs += 10;
                } else {
                    this.mContinueAudioSilenceTimeInMs = 0;
                }
                if (this.mContinueAudioSilenceTimeInMs > 5000 && (iAudioRecordThreadObserver = this.mAudioRecordThreadObserver) != null) {
                    iAudioRecordThreadObserver.onAudioDataIsSilence();
                    this.mContinueAudioSilenceTimeInMs = 0;
                }
                IAudioRecordThreadObserver iAudioRecordThreadObserver2 = this.mAudioRecordThreadObserver;
                Deque<ByteBuffer> deque = this.mQueue;
                if (this.mScreenAudioCaptureDelayMicPackage > 0 && deque != null) {
                    ByteBuffer byteBufferClone = ByteBufferUtils.clone(this.mByteBuffer);
                    int i2 = this.delayIndex;
                    this.delayIndex = i2 + 1;
                    if (i2 < this.mScreenAudioCaptureDelayMicPackage) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.mByteBuffer.capacity());
                        while (byteBufferAllocate.hasRemaining()) {
                            byteBufferAllocate.put((byte) 0);
                        }
                        byteBufferAllocate.flip();
                        deque.addFirst(byteBufferAllocate);
                    }
                    deque.addLast(byteBufferClone);
                    this.mByteBuffer.rewind();
                    this.mByteBuffer.put(deque.poll());
                }
                if (iAudioRecordThreadObserver2 != null) {
                    ByteBuffer byteBuffer2 = this.mByteBuffer;
                    int i3 = this.mSample;
                    iAudioRecordThreadObserver2.onData(byteBuffer2, i3 / 100, i3, this.mChannel, jNanoTime);
                }
                jNanoTime += ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            } else {
                AVLog.e("AudioRecordThread", "AudioRecord.read failed: " + i);
                if (i == -3) {
                    this.keepAlive = false;
                    AVLog.e("AudioRecordThread", "AudioRecord read error, invalid operation");
                    IAudioRecordThreadObserver iAudioRecordThreadObserver3 = this.mAudioRecordThreadObserver;
                    if (iAudioRecordThreadObserver3 != null) {
                        iAudioRecordThreadObserver3.onError(-302, new Exception("AudioRecord read error, invalid operation"));
                    }
                }
                AudioRecord audioRecord2 = this.mAudioRecord;
                if (audioRecord2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AudioRecord read error (");
                    sb.append(i);
                    sb.append(") stat ");
                    String strRelease = StringBuilderCache.release(sb);
                    try {
                        int state = audioRecord2.getState();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(state);
                        strRelease = StringBuilderCache.release(sb2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.av.cap.au.AudioRecordThread", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append("unknown");
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    AVLog.logToIODevice2(4, "AudioRecordThread", strRelease, (Throwable) null, 49, 10000);
                }
            }
        }
    }

    public void setAudioDataObserver(IAudioRecordThreadObserver iAudioRecordThreadObserver) {
        this.mAudioRecordThreadObserver = iAudioRecordThreadObserver;
    }

    private boolean isSilence(ByteBuffer byteBuffer) {
        for (int i = 0; i < byteBuffer.capacity(); i++) {
            if (byteBuffer.get(i) != 0) {
                return false;
            }
        }
        return true;
    }

    public AudioRecordThread(AudioRecord audioRecord, int i) {
        this.mScreenAudioCaptureDelayMicPackage = i;
        int channelCount = audioRecord.getChannelCount();
        this.mChannel = channelCount;
        int sampleRate = audioRecord.getSampleRate();
        this.mSample = sampleRate;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(channelCount * 2 * (sampleRate / 100));
        this.mByteBuffer = byteBufferAllocateDirect;
        if (byteBufferAllocateDirect.hasArray()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("byteBuffer.capacity: ");
            sb.append(byteBufferAllocateDirect.capacity());
            sb.append(" mScreenAudioCaptureDelayMicPackage :");
            sb.append(i);
            AVLog.d("AudioRecordThread", StringBuilderCache.release(sb));
            this.mAudioRecord = audioRecord;
            SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSAudioRecordJavaThread");
            this.mDeliverThread = safeHandlerThreadLockThread;
            ThreadMethodProxy.start(safeHandlerThreadLockThread);
            return;
        }
        AVLog.logKibana(6, "AudioRecordThread", "ByteBuffer does not have backing array.", null);
        throw new IllegalStateException("ByteBuffer does not have backing array.");
    }
}
