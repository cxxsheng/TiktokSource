package com.ss.avframework.livestreamv2.audioeffect;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.effect.NativeAudioCatcher;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.audioeffect.AudioCatcher;
import com.ss.avframework.utils.AVLog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class AudioCatcher {
    public static AudioCatcher instance;
    public final WeakReference<AudioDeviceModule> mADM;
    public ILiveStream.CatchMediaDataCallback mCallback;
    public final Handler mWorkThreadHandler;
    public final HashMap<Integer, NativeAudioCatcher> mAudioSinks = new HashMap<>();
    public int mStatus = 0;

    public static /* synthetic */ void lambda$Stop$1() {
        AudioCatcher audioCatcher = instance;
        if (audioCatcher != null) {
            audioCatcher.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stop() {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mWorkThreadHandler.getLooper())) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0Obk
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.stop();
                }
            });
            return;
        }
        for (NativeAudioCatcher nativeAudioCatcher : this.mAudioSinks.values()) {
            if (nativeAudioCatcher.getStatus() != 3) {
                nativeAudioCatcher.release();
            }
        }
        instance = null;
        AVLog.ioi("AudioCatcher", "stop done.");
    }

    public static void Stop(Handler handler) {
        handler.post(new Runnable() { // from class: X.0Obm
            @Override // java.lang.Runnable
            public final void run() {
                AudioCatcher.lambda$Stop$1();
            }
        });
    }

    /* renamed from: onComplete, reason: merged with bridge method [inline-methods] */
    public void lambda$onComplete$3(final int i) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mWorkThreadHandler.getLooper())) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0Obl
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onComplete$3(i);
                }
            });
            return;
        }
        int i2 = this.mStatus;
        if (i2 != -1 && i2 != 2) {
            NativeAudioCatcher nativeAudioCatcher = this.mAudioSinks.get(Integer.valueOf(i));
            if (nativeAudioCatcher != null) {
                nativeAudioCatcher.complete();
                nativeAudioCatcher.release();
                this.mAudioSinks.remove(Integer.valueOf(i));
            }
            Iterator<NativeAudioCatcher> it = this.mAudioSinks.values().iterator();
            while (it.hasNext()) {
                if (it.next().getStatus() != 2) {
                    return;
                }
            }
            AVLog.ioi("AudioCatcher", "All NativeAudioCatcher onComplete");
            this.mStatus = 2;
            ILiveStream.CatchMediaDataCallback catchMediaDataCallback = this.mCallback;
            if (catchMediaDataCallback != null) {
                catchMediaDataCallback.onComplete();
            }
            stop();
        }
    }

    public AudioCatcher(WeakReference<AudioDeviceModule> weakReference, Handler handler) {
        this.mADM = weakReference;
        this.mWorkThreadHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onError, reason: merged with bridge method [inline-methods] */
    public void lambda$onError$2(final int i, final Exception exc) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mWorkThreadHandler.getLooper())) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0Obj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onError$2(i, exc);
                }
            });
            return;
        }
        int i2 = this.mStatus;
        if (i2 != -1 && i2 != 2) {
            this.mStatus = -1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError: error code ");
            sb.append(i);
            AVLog.logToIODevice(6, "AudioCatcher", StringBuilderCache.release(sb), exc);
            ILiveStream.CatchMediaDataCallback catchMediaDataCallback = this.mCallback;
            if (catchMediaDataCallback != null) {
                catchMediaDataCallback.onError(i, exc.getMessage());
            }
            stop();
        }
    }

    private void catchAudio(Bundle bundle, final ILiveStream.CatchMediaDataCallback catchMediaDataCallback) {
        this.mCallback = catchMediaDataCallback;
        if (this.mADM.get() != null && this.mWorkThreadHandler != null && bundle != null) {
            float f = bundle.getFloat("duration");
            if (((int) f) <= 0) {
                lambda$onError$2(-201, new Exception("duration should be greater than 0."));
                return;
            }
            String[] strArr = {"outputPathOrigin", "outputPathWith3A", "outputPathWithEffect", "outputPathForLinkMic", "outputPathForPushStream"};
            int[] iArr = {0, 1, 2, 3, 4};
            boolean z = false;
            for (int i = 0; i < 5; i++) {
                String string = bundle.getString(strArr[i]);
                if (!TextUtils.isEmpty(string)) {
                    int i2 = bundle.getInt("sampleRate", 16000);
                    int i3 = bundle.getInt("sampleChannel", 1);
                    long j = ((long) bundle.getFloat("segmentDuration")) * 1000;
                    boolean z2 = bundle.getBoolean("periodCatch", false);
                    long j2 = ((long) f) * 1000;
                    if (j == 0 && !z2) {
                        j = j2;
                    }
                    final int i4 = iArr[i];
                    this.mAudioSinks.put(Integer.valueOf(i4), new NativeAudioCatcher(new NativeAudioCatcher.Observer() { // from class: com.ss.avframework.livestreamv2.audioeffect.AudioCatcher.1
                        @Override // com.ss.avframework.effect.NativeAudioCatcher.Observer
                        public void onCompleteAll() {
                            AudioCatcher.this.lambda$onComplete$3(i4);
                        }

                        @Override // com.ss.avframework.effect.NativeAudioCatcher.Observer
                        public void onError(int i5, String str) {
                            catchMediaDataCallback.onError(i5, str);
                        }

                        @Override // com.ss.avframework.effect.NativeAudioCatcher.Observer
                        public void onCompleteOnce(String str, long j3, long j4, int i5, int i6, int i7) {
                            catchMediaDataCallback.onCompleteOnce(str, j3, j4, i5, i6, i7);
                        }
                    }, i4, string, j, 1, z2, j2, i2, i3, this.mADM.get()));
                    z = true;
                }
            }
            if (!z) {
                lambda$onError$2(-201, new Exception("one of \"outputPathOrigin\", \"outputPathWith3A\", \"outputPathWithEffect\", \"outputPathForLinkMic\", \"outputPathForPushStream\" should be specified."));
                return;
            } else {
                this.mStatus = 1;
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param error: mADM.get() ");
        sb.append(this.mADM.get());
        sb.append(", mWorkThreadHandler ");
        sb.append(this.mWorkThreadHandler);
        sb.append(", param ");
        sb.append(bundle);
        lambda$onError$2(-201, new Exception(StringBuilderCache.release(sb)));
    }

    public static void CatchAudio(AudioDeviceModule audioDeviceModule, final Handler handler, final Bundle bundle, final ILiveStream.CatchMediaDataCallback catchMediaDataCallback) {
        final WeakReference weakReference = new WeakReference(audioDeviceModule);
        handler.post(new Runnable() { // from class: X.0Obi
            @Override // java.lang.Runnable
            public final void run() {
                AudioCatcher.lambda$CatchAudio$0(catchMediaDataCallback, weakReference, handler, bundle);
            }
        });
    }

    public static /* synthetic */ void lambda$CatchAudio$0(ILiveStream.CatchMediaDataCallback catchMediaDataCallback, WeakReference weakReference, Handler handler, Bundle bundle) {
        if (instance != null) {
            if (catchMediaDataCallback != null) {
                catchMediaDataCallback.onError(-202, "Already started a catching task.");
            }
        } else {
            instance = new AudioCatcher(weakReference, handler);
            instance.catchAudio(bundle, catchMediaDataCallback);
        }
    }
}
