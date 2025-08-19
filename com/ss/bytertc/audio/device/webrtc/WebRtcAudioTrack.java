package com.ss.bytertc.audio.device.webrtc;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.ExceptionUtils;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.base.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.nio.ByteBuffer;

/* loaded from: classes43.dex */
public class WebRtcAudioTrack {
    public static final int DEFAULT_USAGE;
    public static ErrorCallback errorCallback;
    public static WebRtcAudioTrackErrorCallback errorCallbackOld;
    public static boolean sForbidVoip;
    public static volatile boolean speakerMute;
    public static int usageAttribute;
    public String apiResult;
    public final AudioManager audioManager;
    public AudioTrackThread audioThread;
    public AudioTrack audioTrack;
    public ByteBuffer byteBuffer;
    public byte[] emptyBytes;
    public final long nativeAudioTrack;
    public final ThreadUtils.ThreadChecker threadChecker;

    /* loaded from: classes30.dex */
    public static class AudioTrackErrorCode {
    }

    /* loaded from: classes30.dex */
    public enum AudioTrackStartErrorCode {
        AUDIO_TRACK_START_EXCEPTION,
        AUDIO_TRACK_START_STATE_MISMATCH
    }

    public interface ErrorCallback {
        void onWebRtcAudioTrackError(String str);

        void onWebRtcAudioTrackInitError(String str);

        void onWebRtcAudioTrackStartError(AudioTrackStartErrorCode audioTrackStartErrorCode, String str);
    }

    public interface WebRtcAudioTrackErrorCallback {
        void onWebRtcAudioTrackError(String str);

        void onWebRtcAudioTrackInitError(String str);

        void onWebRtcAudioTrackStartError(String str);
    }

    private int channelCountToConfiguration(int i) {
        return i == 1 ? 4 : 12;
    }

    public static int getDefaultUsageAttribute() {
        return 2;
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer byteBuffer, long j);

    public native void nativeGetPlayoutData(int i, long j);

    private String getApiResult() {
        this.threadChecker.checkIsOnValidThread();
        return this.apiResult;
    }

    private boolean isVolumeFixed() {
        return this.audioManager.isVolumeFixed();
    }

    private void logMainParametersExtended() {
        logBufferSizeInFrames();
        logBufferCapacityInFrames();
    }

    public class AudioTrackThread extends TransmitThread {
        public CallbackRunnable _d_p;
        public volatile boolean keepAlive;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_ss_bytertc_audio_device_webrtc_WebRtcAudioTrack$AudioTrackThread_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void stopThread() {
            synchronized (this) {
                RXLogging.i("WebRtcAudioTrack", "stopThread");
                this.keepAlive = false;
            }
        }

        public void com_ss_bytertc_audio_device_webrtc_WebRtcAudioTrack$AudioTrackThread_fork_by_async_run() throws IllegalStateException, SecurityException, IllegalArgumentException {
            int iWriteBytes;
            if (WebRtcAudioTrack.this.audioTrack == null) {
                RXLogging.e("WebRtcAudioTrack", "null audio track instance");
                this.keepAlive = false;
            } else {
                RXLogging.i("WebRtcAudioTrack", "AudioTrackThread" + WebRtcAudioUtils.getThreadInfo());
                RXLogging.i("WebRtcAudioTrack", "AudioTrack state: " + WebRtcAudioTrack.this.audioTrack.getPlayState());
            }
            Process.setThreadPriority(-19);
            int iCapacity = WebRtcAudioTrack.this.byteBuffer.capacity();
            while (this.keepAlive) {
                synchronized (this) {
                    if (this.keepAlive) {
                        WebRtcAudioTrack webRtcAudioTrack = WebRtcAudioTrack.this;
                        webRtcAudioTrack.nativeGetPlayoutData(iCapacity, webRtcAudioTrack.nativeAudioTrack);
                    }
                }
                if (WebRtcAudioTrack.speakerMute) {
                    WebRtcAudioTrack.this.byteBuffer.clear();
                    WebRtcAudioTrack webRtcAudioTrack2 = WebRtcAudioTrack.this;
                    webRtcAudioTrack2.byteBuffer.put(webRtcAudioTrack2.emptyBytes);
                    WebRtcAudioTrack.this.byteBuffer.position(0);
                }
                try {
                    WebRtcAudioTrack webRtcAudioTrack3 = WebRtcAudioTrack.this;
                    iWriteBytes = writeBytes(webRtcAudioTrack3.audioTrack, webRtcAudioTrack3.byteBuffer, iCapacity);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.web42", "com_ss_bytertc_audio_device_webrtc_WebRtcAudioTrack$AudioTrackThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                    this.keepAlive = false;
                    RXLogging.e("WebRtcAudioTrack", "AudioTrack.write error, Exception: " + e.getMessage());
                    WebRtcAudioTrack.this.reportWebRtcAudioTrackError("AudioTrack.write error, Exception: " + e.getMessage());
                    iWriteBytes = -1;
                }
                if (iWriteBytes != iCapacity && iWriteBytes < 0) {
                    this.keepAlive = false;
                    RXLogging.e("WebRtcAudioTrack", "AudioTrack.write played invalid number of bytes: " + iWriteBytes);
                    WebRtcAudioTrack.this.reportWebRtcAudioTrackError("AudioTrack.write failed: " + iWriteBytes);
                }
                WebRtcAudioTrack.this.byteBuffer.rewind();
            }
            if (WebRtcAudioTrack.this.audioTrack != null) {
                RXLogging.i("WebRtcAudioTrack", "Calling AudioTrack.stop...");
                try {
                    WebRtcAudioTrack.this.audioTrack.stop();
                    RXLogging.i("WebRtcAudioTrack", "AudioTrack.stop is done.");
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.byt.au.dev.web23.web42", "com_ss_bytertc_audio_device_webrtc_WebRtcAudioTrack$AudioTrackThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                    RXLogging.e("WebRtcAudioTrack", "AudioTrack.stop failed: " + e2.getMessage());
                }
            }
        }

        public AudioTrackThread(String str) {
            super(str);
            this.keepAlive = true;
        }

        private int writeBytes(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
            if (audioTrack == null) {
                return -1;
            }
            return audioTrack.write(byteBuffer, i, 0);
        }
    }

    static {
        int defaultUsageAttribute = getDefaultUsageAttribute();
        DEFAULT_USAGE = defaultUsageAttribute;
        usageAttribute = defaultUsageAttribute;
    }

    private int getAudioSessionId() {
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack == null) {
            return -1;
        }
        return audioTrack.getAudioSessionId();
    }

    private int getStreamType() {
        this.threadChecker.checkIsOnValidThread();
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack == null) {
            return -1;
        }
        return audioTrack.getStreamType();
    }

    private int getStreamMaxVolume() {
        this.threadChecker.checkIsOnValidThread();
        RXLogging.i("WebRtcAudioTrack", "getStreamMaxVolume");
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            return -1;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 0);
    }

    private int getStreamVolume() {
        this.threadChecker.checkIsOnValidThread();
        RXLogging.i("WebRtcAudioTrack", "getStreamVolume");
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            return -1;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 0);
    }

    private void logBufferSizeInFrames() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioTrack: buffer size in frames: ");
        sb.append(this.audioTrack.getBufferSizeInFrames());
        RXLogging.i("WebRtcAudioTrack", StringBuilderCache.release(sb));
    }

    private void releaseAudioResources() {
        RXLogging.i("WebRtcAudioTrack", "releaseAudioResources");
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack != null) {
            audioTrack.release();
            this.audioTrack = null;
        }
    }

    private void logBufferCapacityInFrames() {
        if (Build.VERSION.SDK_INT >= 24) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioTrack: buffer capacity in frames: ");
            sb.append(this.audioTrack.getBufferCapacityInFrames());
            RXLogging.i("WebRtcAudioTrack", StringBuilderCache.release(sb));
        }
    }

    private void logUnderrunCount() {
        if (Build.VERSION.SDK_INT >= 24 && this.audioTrack != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("underrun count: ");
            sb.append(this.audioTrack.getUnderrunCount());
            RXLogging.i("WebRtcAudioTrack", StringBuilderCache.release(sb));
        }
    }

    private void logMainParameters() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioTrack: session ID: ");
        sb.append(this.audioTrack.getAudioSessionId());
        sb.append(", channels: ");
        sb.append(this.audioTrack.getChannelCount());
        sb.append(", sample rate: ");
        sb.append(this.audioTrack.getSampleRate());
        sb.append(", max gain: ");
        sb.append(AudioTrack.getMaxVolume());
        RXLogging.i("WebRtcAudioTrack", StringBuilderCache.release(sb));
    }

    private boolean stopPlayout() {
        this.threadChecker.checkIsOnValidThread();
        RXLogging.i("WebRtcAudioTrack", "stopPlayout");
        this.apiResult = "StopPlayout:";
        logUnderrunCount();
        if (this.audioThread != null) {
            RXLogging.i("WebRtcAudioTrack", "Stopping the AudioTrackThread...");
            this.audioThread.stopThread();
            RXLogging.i("WebRtcAudioTrack", "interrupt the AudioTrackThread...");
            this.audioThread.interrupt();
            if (!ThreadUtils.joinUninterruptibly(this.audioThread, 2000L)) {
                RXLogging.e("WebRtcAudioTrack", "Join of AudioTrackThread timed out.");
                WebRtcAudioUtils.logAudioState("WebRtcAudioTrack");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.apiResult);
                sb.append("Join of AudioTrackThread timed out.");
                this.apiResult = StringBuilderCache.release(sb);
            }
            RXLogging.i("WebRtcAudioTrack", "AudioTrackThread has now been stopped.");
            this.audioThread = null;
        }
        releaseAudioResources();
        RXLogging.i("WebRtcAudioTrack", "stopPlayout release done.");
        return true;
    }

    private int startPlayout() throws IllegalStateException {
        this.threadChecker.checkIsOnValidThread();
        RXLogging.i("WebRtcAudioTrack", "startPlayout");
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack == null) {
            RXLogging.e("WebRtcAudioTrack", "null audio track object");
            return -100;
        }
        if (this.audioThread != null) {
            RXLogging.e("WebRtcAudioTrack", "the previous audio thread leak");
            return -101;
        }
        this.apiResult = "StartPlayout:";
        try {
            audioTrack.play();
            if (this.audioTrack.getPlayState() != 3) {
                AudioTrackStartErrorCode audioTrackStartErrorCode = AudioTrackStartErrorCode.AUDIO_TRACK_START_STATE_MISMATCH;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AudioTrack.play failed - incorrect state :");
                sb.append(this.audioTrack.getPlayState());
                reportWebRtcAudioTrackStartError(audioTrackStartErrorCode, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.apiResult);
                sb2.append("AudioTrack.play failed - incorrect state :");
                sb2.append(this.audioTrack.getPlayState());
                this.apiResult = StringBuilderCache.release(sb2);
                releaseAudioResources();
                return -103;
            }
            AudioTrackThread audioTrackThread = new AudioTrackThread("BaeTrackJavaThread");
            this.audioThread = audioTrackThread;
            ThreadMethodProxy.start(audioTrackThread);
            return 0;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioTrack", "startPlayout", "java/lang/IllegalStateException", ProfileManager.VERSION);
            AudioTrackStartErrorCode audioTrackStartErrorCode2 = AudioTrackStartErrorCode.AUDIO_TRACK_START_EXCEPTION;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AudioTrack.play failed: ");
            sb3.append(e.getMessage());
            reportWebRtcAudioTrackStartError(audioTrackStartErrorCode2, StringBuilderCache.release(sb3));
            releaseAudioResources();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.apiResult);
            sb4.append("AudioTrack.play failed: ");
            sb4.append(e.getMessage());
            this.apiResult = StringBuilderCache.release(sb4);
            return -102;
        }
    }

    public static void assertTrue(boolean z) {
        if (z) {
        } else {
            throw new AssertionError("Expected condition to be true");
        }
    }

    public static void setErrorCallback(WebRtcAudioTrackErrorCallback webRtcAudioTrackErrorCallback) {
        RXLogging.i("WebRtcAudioTrack", "Set error callback (deprecated");
        errorCallbackOld = webRtcAudioTrackErrorCallback;
    }

    public static void setErrorCallback(ErrorCallback errorCallback2) {
        RXLogging.i("WebRtcAudioTrack", "Set extended error callback");
        errorCallback = errorCallback2;
    }

    public static void setSpeakerMute(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSpeakerMute(");
        sb.append(z);
        sb.append(")");
        RXLogging.w("WebRtcAudioTrack", StringBuilderCache.release(sb));
        speakerMute = z;
    }

    public WebRtcAudioTrack(long j) {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.threadChecker = threadChecker;
        this.apiResult = "";
        threadChecker.checkIsOnValidThread();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ctor");
        sb.append(WebRtcAudioUtils.getThreadInfo());
        RXLogging.i("WebRtcAudioTrack", StringBuilderCache.release(sb));
        this.nativeAudioTrack = j;
        this.audioManager = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
    }

    private void reportWebRtcAudioTrackInitError(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Init playout error: ");
        sb.append(str);
        RXLogging.e("WebRtcAudioTrack", StringBuilderCache.release(sb));
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrack");
        WebRtcAudioTrackErrorCallback webRtcAudioTrackErrorCallback = errorCallbackOld;
        if (webRtcAudioTrackErrorCallback != null) {
            webRtcAudioTrackErrorCallback.onWebRtcAudioTrackInitError(str);
        }
        ErrorCallback errorCallback2 = errorCallback;
        if (errorCallback2 != null) {
            errorCallback2.onWebRtcAudioTrackInitError(str);
        }
    }

    public static synchronized void setAudioTrackUsageAttribute(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default usage attribute is changed from: ");
        sb.append(DEFAULT_USAGE);
        sb.append(" to ");
        sb.append(i);
        RXLogging.w("WebRtcAudioTrack", StringBuilderCache.release(sb));
        usageAttribute = i;
    }

    private boolean setStreamVolume(int i) {
        this.threadChecker.checkIsOnValidThread();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStreamVolume(");
        sb.append(i);
        sb.append(")");
        RXLogging.i("WebRtcAudioTrack", StringBuilderCache.release(sb));
        if (this.audioManager == null) {
            return false;
        }
        if (isVolumeFixed()) {
            RXLogging.e("WebRtcAudioTrack", "The device implements a fixed volume policy.");
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(this.audioManager, 0, i, 0);
        return true;
    }

    public void reportWebRtcAudioTrackError(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Run-time playback error: ");
        sb.append(str);
        RXLogging.e("WebRtcAudioTrack", StringBuilderCache.release(sb));
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrack");
        WebRtcAudioTrackErrorCallback webRtcAudioTrackErrorCallback = errorCallbackOld;
        if (webRtcAudioTrackErrorCallback != null) {
            webRtcAudioTrackErrorCallback.onWebRtcAudioTrackError(str);
        }
        ErrorCallback errorCallback2 = errorCallback;
        if (errorCallback2 != null) {
            errorCallback2.onWebRtcAudioTrackError(str);
        }
    }

    private void reportWebRtcAudioTrackStartError(AudioTrackStartErrorCode audioTrackStartErrorCode, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start playout error: ");
        sb.append(audioTrackStartErrorCode);
        sb.append(". ");
        sb.append(str);
        RXLogging.e("WebRtcAudioTrack", StringBuilderCache.release(sb));
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrack");
        WebRtcAudioTrackErrorCallback webRtcAudioTrackErrorCallback = errorCallbackOld;
        if (webRtcAudioTrackErrorCallback != null) {
            webRtcAudioTrackErrorCallback.onWebRtcAudioTrackStartError(str);
        }
        ErrorCallback errorCallback2 = errorCallback;
        if (errorCallback2 != null) {
            errorCallback2.onWebRtcAudioTrackStartError(audioTrackStartErrorCode, str);
        }
    }

    public static AudioTrack createAudioTrackOnLowerThanLollipop(int i, int i2, int i3) {
        if (sForbidVoip) {
            return new AudioTrack(3, i, i2, 2, i3, 1);
        }
        return new AudioTrack(0, i, i2, 2, i3, 1);
    }

    public static AudioTrack createAudioTrackOnLollipopOrHigher(int i, int i2, int i3) {
        int i4;
        RXLogging.i("WebRtcAudioTrack", "createAudioTrackOnLollipopOrHigher");
        if (sForbidVoip) {
            i4 = 3;
        } else {
            i4 = 0;
        }
        int nativeOutputSampleRate = AudioTrack.getNativeOutputSampleRate(i4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nativeOutputSampleRate: ");
        sb.append(nativeOutputSampleRate);
        RXLogging.i("WebRtcAudioTrack", StringBuilderCache.release(sb));
        if (i != nativeOutputSampleRate) {
            RXLogging.w("WebRtcAudioTrack", "Unable to use fast mode since requested sample rate is not native");
        }
        if (sForbidVoip) {
            usageAttribute = 1;
        } else {
            usageAttribute = DEFAULT_USAGE;
        }
        if (usageAttribute != DEFAULT_USAGE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("A non default usage attribute is used: ");
            sb2.append(usageAttribute);
            RXLogging.w("WebRtcAudioTrack", StringBuilderCache.release(sb2));
        }
        return new AudioTrack(new AudioAttributes.Builder().setUsage(usageAttribute).setContentType(1).build(), new AudioFormat.Builder().setEncoding(2).setSampleRate(i).setChannelMask(i2).build(), i3, 1, 0);
    }

    private int initPlayout(int i, int i2, boolean z) {
        this.apiResult = "InitPlayout(sampleRate=" + i + ", channels=" + i2 + ", forbidVoip=" + z + "):";
        sForbidVoip = z;
        try {
            this.threadChecker.checkIsOnValidThread();
            RXLogging.i("WebRtcAudioTrack", "initPlayout(sampleRate=" + i + ", channels=" + i2 + ")");
            this.byteBuffer = ByteBuffer.allocateDirect(i2 * 2 * (i / 100));
            StringBuilder sb = new StringBuilder("byteBuffer.capacity: ");
            sb.append(this.byteBuffer.capacity());
            RXLogging.i("WebRtcAudioTrack", sb.toString());
            this.emptyBytes = new byte[this.byteBuffer.capacity()];
            nativeCacheDirectBufferAddress(this.byteBuffer, this.nativeAudioTrack);
            int iChannelCountToConfiguration = channelCountToConfiguration(i2);
            int minBufferSize = AudioTrack.getMinBufferSize(i, iChannelCountToConfiguration, 2);
            RXLogging.i("WebRtcAudioTrack", "AudioTrack.getMinBufferSize: " + minBufferSize);
            if (minBufferSize < this.byteBuffer.capacity()) {
                reportWebRtcAudioTrackInitError("AudioTrack.getMinBufferSize returns an invalid value.");
                this.apiResult += "AudioTrack.getMinBufferSize returns an invalid value.";
                return -200;
            }
            if (this.audioTrack != null) {
                reportWebRtcAudioTrackInitError("Conflict with existing AudioTrack.");
                this.apiResult += "Conflict with existing AudioTrack.";
                return -201;
            }
            try {
                this.apiResult += "minBufferSizeInBytes: " + minBufferSize;
                AudioTrack audioTrackCreateAudioTrackOnLollipopOrHigher = createAudioTrackOnLollipopOrHigher(i, iChannelCountToConfiguration, minBufferSize);
                this.audioTrack = audioTrackCreateAudioTrackOnLollipopOrHigher;
                if (audioTrackCreateAudioTrackOnLollipopOrHigher != null && audioTrackCreateAudioTrackOnLollipopOrHigher.getState() == 1) {
                    logMainParameters();
                    logMainParametersExtended();
                    return 0;
                }
                reportWebRtcAudioTrackInitError("Initialization of audio track failed.");
                releaseAudioResources();
                this.apiResult += "Initialization of audio track failed.";
                if (this.audioTrack == null) {
                    return -203;
                }
                return -204;
            } catch (IllegalArgumentException e) {
                try {
                    CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioTrack", "initPlayout", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    reportWebRtcAudioTrackInitError(ExceptionUtils.stackTrace(e) + e.getMessage());
                    releaseAudioResources();
                    return -202;
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioTrack", "initPlayout", "java/lang/Exception", ProfileManager.VERSION);
                    RXLogging.w("WebRtcAudioTrack", "initPlayout exception", e);
                    reportWebRtcAudioTrackInitError(ExceptionUtils.stackTrace(e));
                    this.apiResult += "initPlayout exception";
                    return -205;
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
