package com.ss.avframework.capture.video;

import X.C625990OaA;
import X.RunnableC627730Ocy;
import android.content.Context;
import android.content.Intent;
import android.media.AudioFormat;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.push.BuildConfig;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class ScreenVideoCaptureWithInnerRecord extends ScreenVideoCapturer {
    public int SCREEN_VIDEO_CAPTURE_INNER_AUDIO_ERROR;
    public boolean enableStereoCapture;
    public AudioRecord mAudioRecord;
    public AudioRecordThread mAudioRecordThread;
    public C625990OaA mCaptureMonitor;
    public Context mContext;
    public int mMaxAudioRecordRestartCount;
    public int mRetryCount;

    /* renamed from: com_ss_avframework_capture_video_ScreenVideoCaptureWithInnerRecord_-1527744982_android_media_AudioRecord_startRecording, reason: not valid java name */
    public static void m999x38d10a28(AudioRecord audioRecord) throws IllegalStateException {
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
        extraInfo.setHashTokenValue(-1527744982);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.startRecording();
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_avframework_capture_video_ScreenVideoCaptureWithInnerRecord_-909684931_android_media_AudioRecord_stop, reason: not valid java name */
    public static void m1000x6ece5121(AudioRecord audioRecord) throws IllegalStateException {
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
        extraInfo.setHashTokenValue(-909684931);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.stop();
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, null, extraInfo, true);
        }
    }

    public static void com_ss_avframework_capture_video_ScreenVideoCaptureWithInnerRecord_177368898_android_media_AudioRecord_release(AudioRecord audioRecord) {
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
        extraInfo.setHashTokenValue(177368898);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.release();
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, null, extraInfo, true);
        }
    }

    @Override // com.ss.avframework.capture.video.ScreenVideoCapturer, com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        AVLog.logKibana(4, "ScreenVideoCaptureWithInnerRecord", "release()", null);
        AudioRecord audioRecord = this.mAudioRecord;
        this.mAudioRecord = null;
        if (audioRecord != null) {
            com_ss_avframework_capture_video_ScreenVideoCaptureWithInnerRecord_177368898_android_media_AudioRecord_release(audioRecord);
        }
        this.mAudioRecordThread = null;
        super.release();
    }

    @Override // com.ss.avframework.capture.video.ScreenVideoCapturer, com.ss.avframework.capture.video.VideoCapturer
    public void stop() {
        Handler handler;
        AVLog.logKibana(4, "ScreenVideoCaptureWithInnerRecord", "stop()", null);
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord != null) {
            try {
                m1000x6ece5121(audioRecord);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.cap.vi.ScreenVideoCaptureWithInnerRecord", "sto", "java/lang/Throwable", ProfileManager.VERSION);
                AVLog.logKibana(6, "ScreenVideoCaptureWithInnerRecord", "stop()", th);
            }
            C625990OaA c625990OaA = this.mCaptureMonitor;
            if (c625990OaA != null && (handler = c625990OaA.LIZIZ) != null) {
                handler.post(new RunnableC627730Ocy(c625990OaA, false));
            }
        }
        AudioRecordThread audioRecordThread = this.mAudioRecordThread;
        if (audioRecordThread != null) {
            audioRecordThread.stop();
        }
        super.stop();
    }

    private void startAudioPlayBack() throws IllegalStateException {
        int i;
        Handler handler;
        if ((this.mEnableCapturePermissionsConflictOpt || this.mediaProjection != null) && this.mAudioRecord == null && this.mAudioRecordThread == null) {
            if (this.enableStereoCapture) {
                AVLog.logKibana(4, "ScreenVideoCaptureWithInnerRecord", "AudioRecords, channel: 2", null);
                i = 12;
            } else {
                AVLog.logKibana(4, "ScreenVideoCaptureWithInnerRecord", "AudioRecords, channel: 1", null);
                i = 16;
            }
            int minBufferSize = AudioRecord.getMinBufferSize(44100, i, 2);
            if (minBufferSize != -1 && minBufferSize != -2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AudioRecord.getMinBufferSize: ");
                sb.append(minBufferSize);
                AVLog.d("ScreenVideoCaptureWithInnerRecord", StringBuilderCache.release(sb));
                if (this.mEnableCapturePermissionsConflictOpt) {
                    this.mAudioRecord = getAudioRecord(this.mContext, 44100, i);
                } else {
                    AudioPlaybackCaptureConfiguration.Builder builder = new AudioPlaybackCaptureConfiguration.Builder(this.mediaProjection);
                    builder.addMatchingUsage(14);
                    builder.addMatchingUsage(1);
                    this.mAudioRecord = new AudioRecord.Builder().setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(44100).setChannelMask(i).build()).setBufferSizeInBytes(minBufferSize).setAudioPlaybackCaptureConfig(builder.build()).build();
                }
                m999x38d10a28(this.mAudioRecord);
                AudioRecordThread audioRecordThread = new AudioRecordThread(this.mAudioRecord, 0);
                this.mAudioRecordThread = audioRecordThread;
                audioRecordThread.start();
                C625990OaA c625990OaA = this.mCaptureMonitor;
                if (c625990OaA != null && (handler = c625990OaA.LIZIZ) != null) {
                    handler.post(new RunnableC627730Ocy(c625990OaA, true));
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AudioRecord.getMinBufferSize failed: ");
            sb2.append(minBufferSize);
            AVLog.logKibana(6, "ScreenVideoCaptureWithInnerRecord", StringBuilderCache.release(sb2), null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AudioRecord.getMinBufferSize failed: ");
            sb3.append(minBufferSize);
            throw new IllegalStateException(StringBuilderCache.release(sb3));
        }
    }

    public void setCaptureMonitor(C625990OaA c625990OaA) {
        this.mCaptureMonitor = c625990OaA;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void enableScreenAudioStereoCapture(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableScreenAudioStereoCapture: ");
        sb.append(z);
        AVLog.logKibana(4, "ScreenVideoCaptureWithInnerRecord", StringBuilderCache.release(sb), null);
        this.enableStereoCapture = z;
    }

    public void setAudioPlayBackObserver(AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver) {
        int i;
        if (Build.VERSION.SDK_INT >= 29) {
            StringBuilder sb = new StringBuilder("setAudioPlayBackObserver: ");
            if (iAudioRecordThreadObserver == null) {
                i = 0;
            } else {
                i = 1;
            }
            sb.append(i);
            AVLog.logKibana(4, "ScreenVideoCaptureWithInnerRecord", sb.toString(), null);
            if (iAudioRecordThreadObserver != null) {
                try {
                    startAudioPlayBack();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.cap.vi.ScreenVideoCaptureWithInnerRecord", "setAudioPlayBackObserver", "java/lang/Exception", ProfileManager.VERSION);
                    int i2 = this.mRetryCount;
                    this.mRetryCount = i2 + 1;
                    if (i2 < this.mMaxAudioRecordRestartCount) {
                        setAudioPlayBackObserver(iAudioRecordThreadObserver);
                        AVLog.logKibana(5, "ScreenVideoCaptureWithInnerRecord", "try restart audioRecord", e);
                        return;
                    }
                    if (iAudioRecordThreadObserver != null) {
                        iAudioRecordThreadObserver.onError(this.SCREEN_VIDEO_CAPTURE_INNER_AUDIO_ERROR, e);
                    }
                    AVLog.logKibana(5, "ScreenVideoCaptureWithInnerRecord", "ScreenVideoCaptureWithInnerRecordError,code:" + this.SCREEN_VIDEO_CAPTURE_INNER_AUDIO_ERROR, e);
                    return;
                }
            }
            AudioRecordThread audioRecordThread = this.mAudioRecordThread;
            if (audioRecordThread != null) {
                audioRecordThread.setAudioDataObserver(iAudioRecordThreadObserver);
            }
        }
    }

    public ScreenVideoCaptureWithInnerRecord(Intent intent, VideoCapturer.VideoCapturerObserver videoCapturerObserver) {
        super(intent, videoCapturerObserver);
        this.mMaxAudioRecordRestartCount = 10;
        this.SCREEN_VIDEO_CAPTURE_INNER_AUDIO_ERROR = -207;
    }

    private AudioRecord getAudioRecord(Context context, int i, int i2) throws NoSuchMethodException, SecurityException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.media.AudioRecord");
            Class<?> cls = Integer.TYPE;
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getAudioRecord", Context.class, cls, cls, cls);
            if (declaredMethod == null) {
                AVLog.i("ScreenVideoCaptureWithInnerRecord", "reflect method is null");
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ok ");
            sb.append(declaredMethod);
            AVLog.i("ScreenVideoCaptureWithInnerRecord", StringBuilderCache.release(sb));
            declaredMethod.setAccessible(true);
            AudioRecord audioRecord = (AudioRecord) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{context, Integer.valueOf(i), 2, Integer.valueOf(i2)});
            if (audioRecord == null) {
                AVLog.i("ScreenVideoCaptureWithInnerRecord", "audioRecord is null");
                return null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("audioRecord is  ");
            sb2.append(audioRecord.getAudioFormat());
            sb2.append(" ");
            sb2.append(audioRecord.getChannelCount());
            AVLog.i("ScreenVideoCaptureWithInnerRecord", StringBuilderCache.release(sb2));
            return audioRecord;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cap.vi.ScreenVideoCaptureWithInnerRecord", "getAudioRecord", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("error ");
            sb3.append(e);
            AVLog.i("ScreenVideoCaptureWithInnerRecord", StringBuilderCache.release(sb3));
            return null;
        }
    }
}
