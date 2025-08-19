package com.ss.avframework.capture.audio;

import O.O;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.push.BuildConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public class AudioCapturerAudioRecord extends AudioCapturer {
    public static String TAG = "AudioCapturerAudioRecord";
    public AudioCapturer.AudioCaptureObserver mAudioCaptureObserver;
    public AudioRecord mAudioRecord;
    public int mAudioSource;
    public AudioRecordThread mAudioThread;
    public final int mBitWidth;
    public int mChannel;
    public boolean mPause;
    public List<AudioManager.AudioRecordingCallback> mRecordCallbackList;
    public final int mSample;
    public int mScreenAudioCaptureDelayMicPackage;
    public int mStat;

    private int channelCountToConfiguration(int i) {
        return i == 1 ? 16 : 12;
    }

    /* renamed from: com_ss_avframework_capture_audio_AudioCapturerAudioRecord_-1208790043_android_media_AudioRecord_release, reason: not valid java name */
    public static void m995xf39df61b(AudioRecord audioRecord) {
        if (HeliosOptimize.shouldSkip(100403, audioRecord)) {
            audioRecord.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100403, audioRecord, objArr)) {
            audioRecord.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1208790043);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.release();
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_avframework_capture_audio_AudioCapturerAudioRecord_-1315006587_android_media_AudioRecord_release, reason: not valid java name */
    public static void m996xde207f55(AudioRecord audioRecord) {
        if (HeliosOptimize.shouldSkip(100403, audioRecord)) {
            audioRecord.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100403, audioRecord, objArr)) {
            audioRecord.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1315006587);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.release();
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_avframework_capture_audio_AudioCapturerAudioRecord_-1315006587_android_media_AudioRecord_stop, reason: not valid java name */
    public static void m997x2d80a374(AudioRecord audioRecord) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100401, audioRecord)) {
            audioRecord.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100401, audioRecord, objArr)) {
            audioRecord.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1315006587);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.stop();
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_avframework_capture_audio_AudioCapturerAudioRecord_-679332046_android_media_AudioRecord_startRecording, reason: not valid java name */
    public static void m998x40d0f945(AudioRecord audioRecord) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100400, audioRecord)) {
            audioRecord.startRecording();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100400, audioRecord, objArr)) {
            audioRecord.startRecording();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-679332046);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.startRecording();
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, null, extraInfo, true);
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void pause() {
        this.mPause = true;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void resume() {
        this.mPause = false;
    }

    public int getAudioSource() {
        return this.mAudioSource;
    }

    @Override // com.ss.avframework.engine.MediaSource
    public int status() {
        return this.mStat;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int updateChannel() {
        return this.mChannel;
    }

    private synchronized void releaseAllAudioRecordingCbs() {
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.mRecordCallbackList.size() != 0 && this.mAudioRecord != null) {
                Iterator<AudioManager.AudioRecordingCallback> it = this.mRecordCallbackList.iterator();
                while (it.hasNext()) {
                    this.mAudioRecord.unregisterAudioRecordingCallback(it.next());
                }
                this.mRecordCallbackList.clear();
            }
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Release audioRecord ");
        sb.append(this);
        AVLog.iod(str, StringBuilderCache.release(sb));
        releaseAllAudioRecordingCbs();
        stop();
        super.release();
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void stop() {
        AudioRecordThread audioRecordThread = this.mAudioThread;
        if (audioRecordThread != null) {
            audioRecordThread.stop();
            this.mAudioThread = null;
        }
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord != null) {
            try {
                m997x2d80a374(audioRecord);
                AVLog.iow(TAG, "AudioRecord stopped");
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cap.au.AudioCapturerAudioRecord", "sto", "java/lang/IllegalStateException", ProfileManager.VERSION);
                AVLog.ioe(TAG, O.C("AudioRecord.stop() error: ", e.toString()));
            }
            m996xde207f55(this.mAudioRecord);
            this.mAudioRecord = null;
            AVLog.iow(TAG, "AudioRecord released");
            this.mAudioCaptureObserver = null;
            this.mStat = 2;
        } else {
            this.mAudioCaptureObserver = null;
            this.mStat = 2;
        }
    }

    private void startRecording() {
        AVLog.d(TAG, "startRecording");
        try {
            m998x40d0f945(this.mAudioRecord);
            if (this.mAudioRecord.getRecordingState() == 3) {
                AudioRecordThread audioRecordThread = new AudioRecordThread(this.mAudioRecord, this.mScreenAudioCaptureDelayMicPackage);
                this.mAudioThread = audioRecordThread;
                audioRecordThread.setAudioDataObserver(new AudioRecordThread.IAudioRecordThreadObserver() { // from class: com.ss.avframework.capture.audio.AudioCapturerAudioRecord.1
                    @Override // com.ss.avframework.capture.audio.AudioRecordThread.IAudioRecordThreadObserver
                    public void onAudioDataIsSilence() {
                    }

                    @Override // com.ss.avframework.capture.audio.AudioRecordThread.IAudioRecordThreadObserver
                    public void onError(int i, Exception exc) {
                        AudioCapturer.AudioCaptureObserver audioCaptureObserver = AudioCapturerAudioRecord.this.mAudioCaptureObserver;
                        if (audioCaptureObserver != null) {
                            audioCaptureObserver.onAudioCaptureError(i, exc);
                        }
                    }

                    @Override // com.ss.avframework.capture.audio.AudioRecordThread.IAudioRecordThreadObserver
                    public void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
                        AudioCapturerAudioRecord audioCapturerAudioRecord = AudioCapturerAudioRecord.this;
                        if (!audioCapturerAudioRecord.mPause) {
                            audioCapturerAudioRecord.nativeOnData(byteBuffer, i, i2, i3, j);
                        }
                    }
                });
                this.mAudioThread.start();
                this.mStat = 1;
                AVLog.iow(TAG, "AudioRecord started");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioRecord.startRecording failed - incorrect state :");
            sb.append(this.mAudioRecord.getRecordingState());
            IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb));
            AVLog.w(TAG, illegalStateException.getMessage());
            AVLog.logKibana(6, TAG, illegalStateException.getMessage(), null);
            throw illegalStateException;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cap.au.AudioCapturerAudioRecord", "strec17", "java/lang/IllegalStateException", ProfileManager.VERSION);
            String str = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AudioRecord.startRecording failed: ");
            sb2.append(e.getMessage());
            AVLog.logKibana(6, str, StringBuilderCache.release(sb2), null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AudioRecord.startRecording failed: ");
            sb3.append(e.getMessage());
            throw new IllegalStateException(StringBuilderCache.release(sb3));
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void start() {
        int iChannelCountToConfiguration = channelCountToConfiguration(this.mChannel);
        int minBufferSize = AudioRecord.getMinBufferSize(this.mSample, iChannelCountToConfiguration, 2);
        if (minBufferSize != -1 && minBufferSize != -2) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioRecord.getMinBufferSize: ");
            sb.append(minBufferSize);
            AVLog.d(str, StringBuilderCache.release(sb));
            int iMax = Math.max(minBufferSize * 2, this.mChannel * (this.mBitWidth / 8) * (this.mSample / 100));
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bufferSizeInBytes: ");
            sb2.append(iMax);
            AVLog.d(str2, StringBuilderCache.release(sb2));
            try {
                String str3 = TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Using audio mode ");
                sb3.append(this.mAudioSource);
                sb3.append(" at AudioRecord ");
                sb3.append(this);
                AVLog.ioi(str3, StringBuilderCache.release(sb3));
                AudioRecord audioRecord = new AudioRecord(this.mAudioSource, this.mSample, iChannelCountToConfiguration, 2, iMax);
                this.mAudioRecord = audioRecord;
                if (audioRecord.getState() == 1) {
                    startRecording();
                    return;
                } else {
                    AVLog.logKibana(6, TAG, "Failed to create a new AudioRecord instance", null);
                    throw new IllegalStateException("Failed to create a new AudioRecord instance");
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cap.au.AudioCapturerAudioRecord", "st", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                if (this.mChannel != 1) {
                    AudioRecord audioRecord2 = this.mAudioRecord;
                    if (audioRecord2 != null) {
                        m995xf39df61b(audioRecord2);
                    }
                    this.mChannel = 1;
                    AVLog.d(TAG, "AudioRecord trying mono...");
                    start();
                    return;
                }
                String str4 = TAG;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("AudioRecord ctor error: ");
                sb4.append(e.getMessage());
                AVLog.logKibana(6, str4, StringBuilderCache.release(sb4), null);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("AudioRecord ctor error: ");
                sb5.append(e.getMessage());
                throw new IllegalStateException(StringBuilderCache.release(sb5));
            }
        }
        String str5 = TAG;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("AudioRecord.getMinBufferSize failed: ");
        sb6.append(minBufferSize);
        AVLog.logKibana(6, str5, StringBuilderCache.release(sb6), null);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("AudioRecord.getMinBufferSize failed: ");
        sb7.append(minBufferSize);
        throw new IllegalStateException(StringBuilderCache.release(sb7));
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) {
        if (Build.VERSION.SDK_INT < 29 || audioRecordingCallback == null || this.mAudioRecord == null || !this.mRecordCallbackList.contains(audioRecordingCallback)) {
            return;
        }
        this.mRecordCallbackList.remove(audioRecordingCallback);
        this.mAudioRecord.unregisterAudioRecordingCallback(audioRecordingCallback);
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void registerAudioRecordingCallback(Executor executor, AudioManager.AudioRecordingCallback audioRecordingCallback) {
        if (Build.VERSION.SDK_INT >= 29 && audioRecordingCallback != null && this.mAudioRecord != null && executor != null) {
            if (this.mRecordCallbackList.contains(audioRecordingCallback)) {
                return;
            }
            this.mRecordCallbackList.add(audioRecordingCallback);
            this.mAudioRecord.registerAudioRecordingCallback(executor, audioRecordingCallback);
        }
    }

    public AudioCapturerAudioRecord(int i, int i2, int i3) {
        this(1, i, i2, i3, null, 0);
    }

    public AudioCapturerAudioRecord(int i, int i2, int i3, AudioCapturer.AudioCaptureObserver audioCaptureObserver) {
        this(1, i, i2, i3, audioCaptureObserver, 0);
    }

    public AudioCapturerAudioRecord(int i, int i2, int i3, int i4, AudioCapturer.AudioCaptureObserver audioCaptureObserver, int i5) {
        this.mRecordCallbackList = new ArrayList();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Construct audioRecord ");
        sb.append(this);
        AVLog.iod(str, StringBuilderCache.release(sb));
        this.mStat = 0;
        this.mSample = i2;
        this.mChannel = i3;
        this.mBitWidth = i4;
        this.mAudioSource = i;
        this.mAudioCaptureObserver = audioCaptureObserver;
        this.mScreenAudioCaptureDelayMicPackage = i5;
        setMode(i);
        pause();
    }
}
