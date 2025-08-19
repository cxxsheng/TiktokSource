package com.ss.bytertc.base.media.screen;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class ScreenAudioCaptureAndroidManager extends MediaProjection.Callback {
    public int mAudioMode;
    public AudioRecord mAudioRecord;
    public ScreenAudioCaptureObserver mCaptureObserver;
    public WeakReference<Context> mContextRef;
    public boolean mIsDisposed;
    public volatile boolean mIsRecording;
    public MediaProjection mMediaProjection;
    public Thread mRecordingThread;
    public Handler sHandler;
    public HandlerThread sHandlerThread;

    public static final class HOLDER {
        public static final ScreenAudioCaptureAndroidManager INSTANCE = new ScreenAudioCaptureAndroidManager();
    }

    /* renamed from: com_ss_bytertc_base_media_screen_ScreenAudioCaptureAndroidManager_-1997282964_android_content_Context_checkSelfPermission, reason: not valid java name */
    public static int m1023xabb96ac8(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1997282964));
        extraInfo.setHashTokenValue(-1997282964);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    /* renamed from: com_ss_bytertc_base_media_screen_ScreenAudioCaptureAndroidManager_-638828851_android_media_AudioRecord_release, reason: not valid java name */
    public static void m1024x39f35f7d(AudioRecord audioRecord) {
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
        extraInfo.setHashTokenValue(-638828851);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.release();
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_bytertc_base_media_screen_ScreenAudioCaptureAndroidManager_-638828851_android_media_AudioRecord_stop, reason: not valid java name */
    public static void m1025x874df44c(AudioRecord audioRecord) throws IllegalStateException {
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
        extraInfo.setHashTokenValue(-638828851);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.stop();
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_bytertc_base_media_screen_ScreenAudioCaptureAndroidManager_-926466242_android_media_AudioRecord_startRecording, reason: not valid java name */
    public static void m1026xa881bab1(AudioRecord audioRecord) throws IllegalStateException {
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
        extraInfo.setHashTokenValue(-926466242);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.startRecording();
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, null, extraInfo, true);
        }
    }

    public void dispose() {
        this.mIsDisposed = true;
    }

    public static ScreenAudioCaptureAndroidManager INSTANCE() {
        return HOLDER.INSTANCE;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public void onStop() throws IllegalStateException {
        super.onStop();
        stopAudioCapture_();
    }

    private void checkNotDisposed() {
        if (!this.mIsDisposed) {
        } else {
            throw new RuntimeException("screen audio capturer is disposed.");
        }
    }

    public void stopAudioCapture() {
        checkNotDisposed();
        MediaProjection mediaProjection = this.mMediaProjection;
        if (mediaProjection != null) {
            mediaProjection.unregisterCallback(this);
        }
        QmiHandler.removeCallbacksAndMessages2(this.sHandler, null);
        this.sHandler.post(new Runnable() { // from class: X.0OkI
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                this.a.stopAudioCapture_();
            }
        });
    }

    public ScreenAudioCaptureAndroidManager() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("sdk-audio-share");
        this.sHandlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.sHandlerThread.getLooper());
        QmiHandler.setName2(transmitHandler, "ScreenAudioCaptureAndroidManager_<init>_sHandler");
        this.sHandler = transmitHandler;
        this.mIsRecording = false;
        this.mCaptureObserver = null;
        this.mAudioRecord = null;
        this.mRecordingThread = null;
        this.mIsDisposed = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRun() {
        AudioRecord audioRecord;
        short[] sArr = new short[1024];
        while (this.mIsRecording && (audioRecord = this.mAudioRecord) != null) {
            if (audioRecord.read(sArr, 0, 1024) >= 0) {
                byte[] bArrShort2byte = short2byte(sArr);
                ScreenAudioCaptureObserver screenAudioCaptureObserver = this.mCaptureObserver;
                if (screenAudioCaptureObserver != null) {
                    screenAudioCaptureObserver.onAudioFrameCapture(bArrShort2byte, 1024, 48000, 1);
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopAudioCapture_() throws IllegalStateException {
        if (Build.VERSION.SDK_INT <= 28 || !this.mIsRecording) {
            return;
        }
        this.mIsRecording = false;
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord != null) {
            m1025x874df44c(audioRecord);
            m1024x39f35f7d(this.mAudioRecord);
            this.mAudioRecord = null;
        }
        this.mCaptureObserver.onCapturerStopped();
        this.mMediaProjection = null;
    }

    public void startAudioCapture(final MediaProjection mediaProjection) {
        checkNotDisposed();
        this.sHandler.post(new Runnable() { // from class: X.0OkG
            @Override // java.lang.Runnable
            public final void run() throws UnsupportedOperationException, IllegalStateException {
                this.a.lambda$startAudioCapture$0(mediaProjection);
            }
        });
    }

    private byte[] short2byte(short[] sArr) {
        int length = sArr.length;
        byte[] bArr = new byte[length * 2];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            short s = sArr[i];
            bArr[i2] = (byte) (s & 255);
            bArr[i2 + 1] = (byte) (s >> 8);
            sArr[i] = 0;
        }
        return bArr;
    }

    private void setMusicMode(boolean z) {
        AudioManager audioManager = (AudioManager) this.mContextRef.get().getSystemService("audio");
        try {
            if (z) {
                this.mAudioMode = audioManager.getMode();
                audioManager.setMode(0);
            } else {
                audioManager.setMode(this.mAudioMode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.scr56", "semumod1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startAudioCapture_, reason: merged with bridge method [inline-methods] */
    public void lambda$startAudioCapture$0(MediaProjection mediaProjection) throws UnsupportedOperationException, IllegalStateException {
        if (Build.VERSION.SDK_INT <= 28 || this.mIsRecording) {
            return;
        }
        this.mMediaProjection = mediaProjection;
        if (mediaProjection == null) {
            return;
        }
        try {
            AudioRecord audioRecordBuild = new AudioRecord.Builder().setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(48000).setChannelMask(16).build()).setBufferSizeInBytes(2048).setAudioPlaybackCaptureConfig(new AudioPlaybackCaptureConfiguration.Builder(this.mMediaProjection).addMatchingUsage(1).addMatchingUsage(14).addMatchingUsage(0).build()).build();
            this.mAudioRecord = audioRecordBuild;
            if (audioRecordBuild.getState() == 0) {
                hasPermissions(this.mContextRef.get(), "android.permission.RECORD_AUDIO");
                this.mAudioRecord = null;
                return;
            }
            this.mMediaProjection.registerCallback(this, this.sHandler);
            this.mCaptureObserver.onCapturerStarted();
            setMusicMode(true);
            this.mIsRecording = true;
            m1026xa881bab1(this.mAudioRecord);
            TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: X.0OkH
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.doRun();
                }
            });
            this.mRecordingThread = transmitThread;
            ThreadMethodProxy.start(transmitThread);
            setMusicMode(false);
        } catch (UnsupportedOperationException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.scr56", "startAudioCapture_", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
        }
    }

    public static boolean hasPermissions(Context context, String... strArr) {
        for (String str : strArr) {
            if (!selfPermissionGranted(context, str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean selfPermissionGranted(Context context, String str) {
        if (context.getApplicationInfo().targetSdkVersion >= 23) {
            if (m1023xabb96ac8(context, str) == 0) {
                return true;
            }
            return false;
        }
        if (ContextCompat.checkSelfPermission(context, str) == 0) {
            return true;
        }
        return false;
    }

    public void initialize(Context context, ScreenAudioCaptureObserver screenAudioCaptureObserver) {
        if (screenAudioCaptureObserver != null) {
            this.mCaptureObserver = screenAudioCaptureObserver;
            this.mContextRef = new WeakReference<>(context);
            this.mIsDisposed = false;
            return;
        }
        throw new RuntimeException("audio capture observer not set.");
    }
}
