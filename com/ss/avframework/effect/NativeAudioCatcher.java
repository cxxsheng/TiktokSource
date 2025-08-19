package com.ss.avframework.effect;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.utils.AVLog;
import java.lang.ref.WeakReference;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public class NativeAudioCatcher extends AudioSink {
    public WeakReference<AudioDeviceModule> mAdmWeakRef;
    public int mCatchAudioType;
    public long mNativeAudioCature;
    public int mStatus;

    public interface Observer {
        void onCompleteAll();

        void onCompleteOnce(String str, long j, long j2, int i, int i2, int i3);

        void onError(int i, String str);
    }

    private native long nativeCreate();

    private native boolean nativeInit(long j, String str, long j2, int i, boolean z, long j3, int i2, int i3);

    private native void nativeProcess(long j, Buffer buffer, int i, int i2, int i3, long j2);

    private native void nativeRelease(long j);

    private native void nativeStart(long j, Observer observer);

    private native void nativeStop(long j);

    @Override // com.ss.avframework.engine.AudioSink
    public void onNoData() {
    }

    public int getStatus() {
        return this.mStatus;
    }

    public static class NativeObserver extends NativeObject implements Observer {
        public final Observer mObserver;

        @Override // com.ss.avframework.effect.NativeAudioCatcher.Observer
        public void onCompleteAll() {
            this.mObserver.onCompleteAll();
        }

        public NativeObserver(Observer observer) {
            this.mObserver = observer;
        }

        @Override // com.ss.avframework.effect.NativeAudioCatcher.Observer
        public void onError(int i, String str) {
            this.mObserver.onError(i, str);
        }

        @Override // com.ss.avframework.effect.NativeAudioCatcher.Observer
        public void onCompleteOnce(String str, long j, long j2, int i, int i2, int i3) {
            this.mObserver.onCompleteOnce(str, j, j2, i, i2, i3);
        }
    }

    public void complete() {
        int i = this.mStatus;
        if (i != -1 && i != 3) {
            this.mStatus = 2;
        }
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        int i = this.mStatus;
        if (i != 3 && i != -1) {
            this.mStatus = 3;
            AudioDeviceModule audioDeviceModule = this.mAdmWeakRef.get();
            if (audioDeviceModule != null) {
                audioDeviceModule.removeAudioSink(this.mCatchAudioType, this);
            }
            AVLog.iod("NativeAudioCatcher", "release invoked.");
            nativeStop(this.mNativeAudioCature);
            long j = this.mNativeAudioCature;
            if (j != 0) {
                nativeRelease(j);
                this.mNativeAudioCature = 0L;
            }
            super.release();
        }
    }

    @Override // com.ss.avframework.engine.AudioSink
    public void onData(Buffer buffer, int i, int i2, int i3, long j) {
        int i4;
        long j2 = this.mNativeAudioCature;
        if (j2 != 0 && (i4 = this.mStatus) != -1 && i4 != 2) {
            this.mStatus = 1;
            nativeProcess(j2, buffer, i, i2, i3, j);
        }
    }

    public NativeAudioCatcher(Observer observer, int i, String str, long j, int i2, boolean z, long j2, int i3, int i4, AudioDeviceModule audioDeviceModule) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create NativeAudioCatcher, filePath=");
        sb.append(str);
        sb.append(",durationMs=");
        sb.append(j);
        sb.append(",format=");
        sb.append(i2);
        sb.append(",periodCatch=");
        sb.append(z);
        sb.append(",outSampleRate=");
        sb.append(i3);
        sb.append("outChannel");
        sb.append(i4);
        AVLog.iod("NativeAudioCatcher", StringBuilderCache.release(sb));
        long jNativeCreate = nativeCreate();
        if (jNativeCreate != 0 && audioDeviceModule != null) {
            this.mNativeAudioCature = jNativeCreate;
            if (nativeInit(jNativeCreate, str, j, i2, z, j2, i3, i4)) {
                nativeStart(this.mNativeAudioCature, new NativeObserver(observer));
            }
            this.mAdmWeakRef = new WeakReference<>(audioDeviceModule);
            this.mCatchAudioType = i;
            audioDeviceModule.addAudioSink(i, this);
            return;
        }
        this.mStatus = -1;
    }
}
