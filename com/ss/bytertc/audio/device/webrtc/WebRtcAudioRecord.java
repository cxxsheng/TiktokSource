package com.ss.bytertc.audio.device.webrtc;

import android.media.AudioRecord;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.base.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.push.BuildConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class WebRtcAudioRecord {
    public static final int DEFAULT_AUDIO_SOURCE;
    public static WebRtcAudioRecordSamplesReadyCallback audioSamplesReadyCallback;
    public static int defaultMediaModeAudioSource;
    public static WebRtcAudioRecordErrorCallback errorCallback;
    public static volatile boolean microphoneMute;
    public String apiResult = "";
    public AudioRecord audioRecord;
    public AudioRecordThread audioThread;
    public ByteBuffer byteBuffer;
    public WebRtcAudioEffects effects;
    public byte[] emptyBytes;
    public final long nativeAudioRecord;

    public static class AudioRecordErrorCode {
    }

    public enum AudioRecordStartErrorCode {
        AUDIO_RECORD_START_EXCEPTION,
        AUDIO_RECORD_START_STATE_MISMATCH
    }

    public interface WebRtcAudioRecordErrorCallback {
        void onWebRtcAudioRecordError(String str);

        void onWebRtcAudioRecordInitError(String str);

        void onWebRtcAudioRecordStartError(AudioRecordStartErrorCode audioRecordStartErrorCode, String str);
    }

    public interface WebRtcAudioRecordSamplesReadyCallback {
        void onWebRtcAudioRecordSamplesReady(AudioSamples audioSamples);
    }

    private int channelCountToConfiguration(int i) {
        return i == 1 ? 16 : 12;
    }

    public static void com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord_174820812_android_media_AudioRecord_release(AudioRecord audioRecord) {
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
        extraInfo.setHashTokenValue(174820812);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.release();
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, null, extraInfo, true);
        }
    }

    public static void com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord_741287576_android_media_AudioRecord_startRecording(AudioRecord audioRecord) throws IllegalStateException {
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
        extraInfo.setHashTokenValue(741287576);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.startRecording();
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, null, extraInfo, true);
        }
    }

    public static int getDefaultAudioSource() {
        return 0;
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer byteBuffer, long j);

    public native void nativeDataIsRecorded(int i, long j);

    public static class AudioSamples {
        public final int audioFormat;
        public final int channelCount;
        public final byte[] data;
        public final int sampleRate;

        public int getAudioFormat() {
            return this.audioFormat;
        }

        public int getChannelCount() {
            return this.channelCount;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getSampleRate() {
            return this.sampleRate;
        }

        public AudioSamples(AudioRecord audioRecord, byte[] bArr) {
            this.audioFormat = audioRecord.getAudioFormat();
            this.channelCount = audioRecord.getChannelCount();
            this.sampleRate = audioRecord.getSampleRate();
            this.data = bArr;
        }
    }

    private String getApiResult() {
        return this.apiResult;
    }

    public class AudioRecordThread extends TransmitThread {
        public CallbackRunnable _d_p;
        public volatile boolean keepAlive;

        public static void com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord$AudioRecordThread_65767983_android_media_AudioRecord_stop(AudioRecord audioRecord) throws IllegalStateException {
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
            extraInfo.setHashTokenValue(65767983);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, "void", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            } else {
                audioRecord.stop();
                heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, null, extraInfo, true);
            }
        }

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord$AudioRecordThread_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void stopThread() {
            synchronized (this) {
                RXLogging.i("WebRtcAudioRecord", "stopThread");
                this.keepAlive = false;
            }
        }

        public void com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord$AudioRecordThread_fork_by_async_run() throws SecurityException, IllegalArgumentException {
            Object objValueOf;
            int i;
            Process.setThreadPriority(-19);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioRecordThread");
            sb.append(WebRtcAudioUtils.getThreadInfo());
            RXLogging.i("WebRtcAudioRecord", StringBuilderCache.release(sb));
            AudioRecord audioRecord = WebRtcAudioRecord.this.audioRecord;
            if (audioRecord == null || audioRecord.getRecordingState() != 3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AudioRecord.run failed: incorrect state :");
                AudioRecord audioRecord2 = WebRtcAudioRecord.this.audioRecord;
                if (audioRecord2 == null) {
                    objValueOf = "null";
                } else {
                    objValueOf = Integer.valueOf(audioRecord2.getRecordingState());
                }
                sb2.append(objValueOf);
                String strRelease = StringBuilderCache.release(sb2);
                RXLogging.e("WebRtcAudioRecord", strRelease);
                this.keepAlive = false;
                WebRtcAudioRecord.this.reportWebRtcAudioRecordError(strRelease);
            }
            System.nanoTime();
            while (this.keepAlive) {
                try {
                    WebRtcAudioRecord webRtcAudioRecord = WebRtcAudioRecord.this;
                    AudioRecord audioRecord3 = webRtcAudioRecord.audioRecord;
                    ByteBuffer byteBuffer = webRtcAudioRecord.byteBuffer;
                    i = audioRecord3.read(byteBuffer, byteBuffer.capacity());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.web39", "com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord$AudioRecordThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                    RXLogging.e("WebRtcAudioRecord", "audioRecord.read failed: " + e.getMessage());
                    this.keepAlive = false;
                    i = -1;
                }
                if (i == WebRtcAudioRecord.this.byteBuffer.capacity()) {
                    if (WebRtcAudioRecord.microphoneMute) {
                        WebRtcAudioRecord.this.byteBuffer.clear();
                        WebRtcAudioRecord webRtcAudioRecord2 = WebRtcAudioRecord.this;
                        webRtcAudioRecord2.byteBuffer.put(webRtcAudioRecord2.emptyBytes);
                    }
                    synchronized (this) {
                        if (this.keepAlive) {
                            WebRtcAudioRecord webRtcAudioRecord3 = WebRtcAudioRecord.this;
                            webRtcAudioRecord3.nativeDataIsRecorded(i, webRtcAudioRecord3.nativeAudioRecord);
                        }
                    }
                    if (WebRtcAudioRecord.audioSamplesReadyCallback != null) {
                        WebRtcAudioRecord.audioSamplesReadyCallback.onWebRtcAudioRecordSamplesReady(new AudioSamples(WebRtcAudioRecord.this.audioRecord, Arrays.copyOf(WebRtcAudioRecord.this.byteBuffer.array(), WebRtcAudioRecord.this.byteBuffer.capacity())));
                    }
                } else if (i == -3 || i == -6) {
                    this.keepAlive = false;
                    String str = "AudioRecord.read failed: " + i;
                    RXLogging.e("WebRtcAudioRecord", str);
                    WebRtcAudioRecord.this.reportWebRtcAudioRecordError(str);
                }
            }
            try {
                AudioRecord audioRecord4 = WebRtcAudioRecord.this.audioRecord;
                if (audioRecord4 != null) {
                    com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord$AudioRecordThread_65767983_android_media_AudioRecord_stop(audioRecord4);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.au.dev.web23.web39", "com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord$AudioRecordThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.e("WebRtcAudioRecord", "AudioRecord.stop failed: " + e2.getMessage());
            }
        }

        public AudioRecordThread(String str) {
            super(str);
            this.keepAlive = true;
        }
    }

    static {
        int defaultAudioSource = getDefaultAudioSource();
        DEFAULT_AUDIO_SOURCE = defaultAudioSource;
        defaultMediaModeAudioSource = defaultAudioSource;
    }

    private int getAudioSessionId() {
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord == null) {
            return -1;
        }
        return audioRecord.getAudioSessionId();
    }

    private int getAudioSource() {
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord == null) {
            return -1;
        }
        return audioRecord.getAudioSource();
    }

    private void logMainParametersExtended() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioRecord: buffer size in frames: ");
        sb.append(this.audioRecord.getBufferSizeInFrames());
        RXLogging.w("WebRtcAudioRecord", StringBuilderCache.release(sb));
    }

    private void releaseAudioResources() {
        RXLogging.i("WebRtcAudioRecord", "releaseAudioResources");
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord_174820812_android_media_AudioRecord_release(audioRecord);
            this.audioRecord = null;
        }
    }

    private void logMainParameters() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioRecord: session ID: ");
        sb.append(this.audioRecord.getAudioSessionId());
        sb.append(", channels: ");
        sb.append(this.audioRecord.getChannelCount());
        sb.append(", sample rate: ");
        sb.append(this.audioRecord.getSampleRate());
        sb.append(", source:");
        sb.append(this.audioRecord.getAudioSource());
        RXLogging.w("WebRtcAudioRecord", StringBuilderCache.release(sb));
    }

    private boolean stopRecording() {
        this.apiResult = "StopRecording:";
        RXLogging.i("WebRtcAudioRecord", "StopRecording:");
        AudioRecordThread audioRecordThread = this.audioThread;
        if (audioRecordThread != null) {
            audioRecordThread.stopThread();
            if (!ThreadUtils.joinUninterruptibly(this.audioThread, 2000L)) {
                RXLogging.e("WebRtcAudioRecord", "Join of AudioRecordJavaThread timed out");
                WebRtcAudioUtils.logAudioState("WebRtcAudioRecord");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.apiResult);
                sb.append("Join of AudioRecordJavaThread timed out");
                this.apiResult = StringBuilderCache.release(sb);
            }
            this.audioThread = null;
        }
        WebRtcAudioEffects webRtcAudioEffects = this.effects;
        if (webRtcAudioEffects != null) {
            webRtcAudioEffects.release();
        }
        releaseAudioResources();
        RXLogging.i("WebRtcAudioRecord", "stopRecording release done.");
        return true;
    }

    private int startRecording() {
        this.apiResult = "StartRecording:";
        RXLogging.i("WebRtcAudioRecord", "StartRecording:");
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord == null) {
            RXLogging.e("WebRtcAudioRecord", "null audio record object");
            return -300;
        }
        if (this.audioThread != null) {
            RXLogging.e("WebRtcAudioRecord", "the previous audio thread leak");
            return -301;
        }
        try {
            com_ss_bytertc_audio_device_webrtc_WebRtcAudioRecord_741287576_android_media_AudioRecord_startRecording(audioRecord);
            if (this.audioRecord.getRecordingState() != 3) {
                AudioRecordStartErrorCode audioRecordStartErrorCode = AudioRecordStartErrorCode.AUDIO_RECORD_START_STATE_MISMATCH;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AudioRecord.startRecording failed - incorrect state :");
                sb.append(this.audioRecord.getRecordingState());
                reportWebRtcAudioRecordStartError(audioRecordStartErrorCode, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.apiResult);
                sb2.append("AudioRecord.startRecording failed - incorrect state :");
                sb2.append(this.audioRecord.getRecordingState());
                this.apiResult = StringBuilderCache.release(sb2);
                WebRtcAudioEffects webRtcAudioEffects = this.effects;
                if (webRtcAudioEffects != null) {
                    webRtcAudioEffects.release();
                }
                releaseAudioResources();
                return -303;
            }
            AudioRecordThread audioRecordThread = new AudioRecordThread("BaeRecordJavaThread");
            this.audioThread = audioRecordThread;
            ThreadMethodProxy.start(audioRecordThread);
            return 0;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioRecord", "strec17", "java/lang/IllegalStateException", ProfileManager.VERSION);
            AudioRecordStartErrorCode audioRecordStartErrorCode2 = AudioRecordStartErrorCode.AUDIO_RECORD_START_EXCEPTION;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AudioRecord.startRecording failed: ");
            sb3.append(e.getMessage());
            reportWebRtcAudioRecordStartError(audioRecordStartErrorCode2, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.apiResult);
            sb4.append("AudioRecord.startRecording failed: ");
            sb4.append(e.getMessage());
            this.apiResult = StringBuilderCache.release(sb4);
            releaseAudioResources();
            return -302;
        }
    }

    public static void setOnAudioSamplesReady(WebRtcAudioRecordSamplesReadyCallback webRtcAudioRecordSamplesReadyCallback) {
        audioSamplesReadyCallback = webRtcAudioRecordSamplesReadyCallback;
    }

    public static void assertTrue(boolean z) {
        if (z) {
        } else {
            throw new AssertionError("Expected condition to be true");
        }
    }

    public static void setErrorCallback(WebRtcAudioRecordErrorCallback webRtcAudioRecordErrorCallback) {
        RXLogging.i("WebRtcAudioRecord", "Set error callback");
        errorCallback = webRtcAudioRecordErrorCallback;
    }

    private void reportWebRtcAudioRecordInitError(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Init recording error: ");
        sb.append(str);
        RXLogging.e("WebRtcAudioRecord", StringBuilderCache.release(sb));
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecord");
        WebRtcAudioRecordErrorCallback webRtcAudioRecordErrorCallback = errorCallback;
        if (webRtcAudioRecordErrorCallback != null) {
            webRtcAudioRecordErrorCallback.onWebRtcAudioRecordInitError(str);
        }
    }

    public static void setMicrophoneMute(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMicrophoneMute(");
        sb.append(z);
        sb.append(")");
        RXLogging.w("WebRtcAudioRecord", StringBuilderCache.release(sb));
        microphoneMute = z;
    }

    public void reportWebRtcAudioRecordError(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Run-time recording error: ");
        sb.append(str);
        RXLogging.e("WebRtcAudioRecord", StringBuilderCache.release(sb));
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecord");
        WebRtcAudioRecordErrorCallback webRtcAudioRecordErrorCallback = errorCallback;
        if (webRtcAudioRecordErrorCallback != null) {
            webRtcAudioRecordErrorCallback.onWebRtcAudioRecordError(str);
        }
    }

    public WebRtcAudioRecord(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ctor");
        sb.append(WebRtcAudioUtils.getThreadInfo());
        RXLogging.i("WebRtcAudioRecord", StringBuilderCache.release(sb));
        this.nativeAudioRecord = j;
        if (WebRtcAudioEffects.IsAudioEffectSupported()) {
            this.effects = WebRtcAudioEffects.create();
        }
    }

    private boolean enableBuiltInAEC(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableBuiltInAEC(");
        sb.append(z);
        sb.append(')');
        RXLogging.i("WebRtcAudioRecord", StringBuilderCache.release(sb));
        WebRtcAudioEffects webRtcAudioEffects = this.effects;
        if (webRtcAudioEffects == null) {
            RXLogging.e("WebRtcAudioRecord", "Built-in AEC is not supported on this platform");
            return false;
        }
        return webRtcAudioEffects.setAEC(z);
    }

    private boolean enableBuiltInNS(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableBuiltInNS(");
        sb.append(z);
        sb.append(')');
        RXLogging.i("WebRtcAudioRecord", StringBuilderCache.release(sb));
        WebRtcAudioEffects webRtcAudioEffects = this.effects;
        if (webRtcAudioEffects == null) {
            RXLogging.e("WebRtcAudioRecord", "Built-in NS is not supported on this platform");
            return false;
        }
        return webRtcAudioEffects.setNS(z);
    }

    private int cvtNativeSetAudioSource(int i, boolean z) {
        int i2 = defaultMediaModeAudioSource;
        int i3 = 7;
        if (!z) {
            i2 = 7;
        }
        if (i != 0) {
            int i4 = 1;
            if (i != 1) {
                i4 = 5;
                if (i != 5) {
                    i4 = 6;
                    if (i != 6) {
                        if (i != 7) {
                            i3 = 9;
                            if (i != 9) {
                                i3 = 10;
                                if (i != 10) {
                                    return i2;
                                }
                            }
                        }
                        return i3;
                    }
                }
            }
            return i4;
        }
        return 0;
    }

    private void reportWebRtcAudioRecordStartError(AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start recording error: ");
        sb.append(audioRecordStartErrorCode);
        sb.append(". ");
        sb.append(str);
        RXLogging.e("WebRtcAudioRecord", StringBuilderCache.release(sb));
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecord");
        WebRtcAudioRecordErrorCallback webRtcAudioRecordErrorCallback = errorCallback;
        if (webRtcAudioRecordErrorCallback != null) {
            webRtcAudioRecordErrorCallback.onWebRtcAudioRecordStartError(audioRecordStartErrorCode, str);
        }
    }

    private int initRecording(int i, int i2, int i3, boolean z, int i4) throws IllegalStateException {
        AudioRecord audioRecord;
        Object objValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitRecording(sampleRate=");
        sb.append(i);
        sb.append(", channels=");
        sb.append(i2);
        sb.append(", frameSizeMs=");
        sb.append(i3);
        sb.append(", forbidVoip=");
        sb.append(z);
        sb.append(", preferredSource=");
        sb.append(i4);
        sb.append("):");
        String strRelease = StringBuilderCache.release(sb);
        this.apiResult = strRelease;
        RXLogging.w("WebRtcAudioRecord", strRelease);
        if (this.audioRecord != null) {
            reportWebRtcAudioRecordInitError("InitRecording called twice without StopRecording.");
            return -400;
        }
        int i5 = i2 * 2;
        int i6 = i / 100;
        if (i3 > 0 && i3 % 10 == 0) {
            i6 = (i3 * i) / 1000;
        }
        this.byteBuffer = ByteBuffer.allocateDirect(i5 * i6);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("byteBuffer.capacity: ");
        sb2.append(this.byteBuffer.capacity());
        RXLogging.i("WebRtcAudioRecord", StringBuilderCache.release(sb2));
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.byteBuffer, this.nativeAudioRecord);
        int iChannelCountToConfiguration = channelCountToConfiguration(i2);
        int minBufferSize = AudioRecord.getMinBufferSize(i, iChannelCountToConfiguration, 2);
        if (minBufferSize != -1 && minBufferSize != -2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AudioRecord.getMinBufferSize: ");
            sb3.append(minBufferSize);
            RXLogging.i("WebRtcAudioRecord", StringBuilderCache.release(sb3));
            int iMax = Math.max(minBufferSize, this.byteBuffer.capacity() * 2);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("bufferSizeInBytes: ");
            sb4.append(iMax);
            RXLogging.i("WebRtcAudioRecord", StringBuilderCache.release(sb4));
            try {
                synchronized (this) {
                    int iCvtNativeSetAudioSource = cvtNativeSetAudioSource(i4, z);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(this.apiResult);
                    sb5.append(",AudioSource:");
                    sb5.append(iCvtNativeSetAudioSource);
                    sb5.append(",MinBufferSize:");
                    sb5.append(minBufferSize);
                    sb5.append(",byteBuffer.capcity:");
                    sb5.append(this.byteBuffer.capacity());
                    sb5.append(", bufferSizeInBytes:");
                    sb5.append(iMax);
                    this.apiResult = StringBuilderCache.release(sb5);
                    audioRecord = this.audioRecord;
                    if (audioRecord == null) {
                        audioRecord = new AudioRecord(iCvtNativeSetAudioSource, i, iChannelCountToConfiguration, 2, iMax);
                    }
                    this.audioRecord = audioRecord;
                }
                if (audioRecord.getState() != 1) {
                    reportWebRtcAudioRecordInitError("Failed to create a new AudioRecord instance");
                    releaseAudioResources();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(this.apiResult);
                    sb6.append("Failed to create a new AudioRecord instance state:");
                    AudioRecord audioRecord2 = this.audioRecord;
                    if (audioRecord2 == null) {
                        objValueOf = "null";
                    } else {
                        objValueOf = Integer.valueOf(audioRecord2.getState());
                    }
                    sb6.append(objValueOf);
                    this.apiResult = StringBuilderCache.release(sb6);
                    if (this.audioRecord == null) {
                        return -402;
                    }
                    return -403;
                }
                WebRtcAudioEffects webRtcAudioEffects = this.effects;
                if (webRtcAudioEffects != null) {
                    webRtcAudioEffects.enable(this.audioRecord.getAudioSessionId());
                }
                logMainParameters();
                logMainParametersExtended();
                return i6;
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioRecord", "initRecording", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("AudioRecord ctor error: ");
                sb7.append(e.getMessage());
                reportWebRtcAudioRecordInitError(StringBuilderCache.release(sb7));
                releaseAudioResources();
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(this.apiResult);
                sb8.append("AudioRecord ctor error: ");
                sb8.append(e.getMessage());
                this.apiResult = StringBuilderCache.release(sb8);
                return -401;
            }
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("AudioRecord.getMinBufferSize failed: ");
        sb9.append(minBufferSize);
        reportWebRtcAudioRecordInitError(StringBuilderCache.release(sb9));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(this.apiResult);
        sb10.append("AudioRecord.getMinBufferSize failed: ");
        sb10.append(minBufferSize);
        this.apiResult = StringBuilderCache.release(sb10);
        return minBufferSize;
    }
}
