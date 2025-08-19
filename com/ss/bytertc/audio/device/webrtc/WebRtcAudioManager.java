package com.ss.bytertc.audio.device.webrtc;

import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTrack;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.audio.device.webrtc.observer.MicMuteChangedObserver;
import com.ss.bytertc.audio.device.webrtc.observer.VolumeChangedObserver;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes43.dex */
public class WebRtcAudioManager implements VolumeChangedObserver.OnVolumeChangedListener, MicMuteChangedObserver.OnMicMuteChangedListener {
    public static int MAX_VOLUMED;
    public static int MAX_VOLUMED_VOIP;
    public static boolean blacklistDeviceForOpenSLESUsage;
    public static boolean blacklistDeviceForOpenSLESUsageIsOverridden;
    public static boolean useStereoInput;
    public static boolean useStereoOutput;
    public boolean aAudio;
    public int apiLevel;
    public final AudioManager audioManager;
    public boolean hardwareAEC;
    public boolean hardwareAGC;
    public boolean hardwareNS;
    public boolean initialized;
    public int inputBufferSize;
    public int inputChannels;
    public Set<NativeRecordCallbackInfo> lastRecordcallbackInfos;
    public boolean lowLatencyInput;
    public boolean lowLatencyOutput;
    public WebRtcAudioEarBack mByteAudioEarback;
    public MicMuteChangedObserver mMicMuteChangedObserver;
    public VolumeChangedObserver mVolumeChangedObserver;
    public boolean modeInvalid;
    public long nativeAudioManager;
    public int nativeChannels;
    public int nativeSampleRate;
    public int outputBufferSize;
    public int outputChannels;
    public AudioManagerPhoneStateListener phoneStateListener;
    public int preferAudioLayer;
    public boolean proAudio;
    public AudioManagerRecordingCallback recordingCallback;
    public int sampleRate;
    public int microphoneVolume = 100;
    public int curMode = -2;

    public static final class NativeAudioLayer {
    }

    private int getPreferAudioLayer() {
        return 0;
    }

    private native void nativeCacheAudioParameters(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i5, int i6, int i7, long j);

    private native void nativeOnHardwareEarbackReleased(boolean z, long j);

    private native void nativeOnHardwareEarbackSupportParamsGet(String str, long j);

    private native void nativeOnHardwareEarbackSupported(boolean z, long j);

    private native void nativeOnMicMuteChanged(boolean z, long j);

    private native void nativeOnPhoneStateListenerRegisterChanged(boolean z, long j);

    private native void onVolumeChanged(int i, int i2, long j);

    public native void nativeOnPhoneCallEnd(long j);

    public native void nativeOnPhoneCallStart(long j);

    public native void nativeRecordCallbackChanged(Object[] objArr, long j);

    private int getFixedDeviceRecordVolume() {
        return this.microphoneVolume;
    }

    private int getLowLatencyInputFramesPerBuffer() {
        return getLowLatencyOutputFramesPerBuffer();
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return WebRtcAudioEffects.canUseAcousticEchoCanceler();
    }

    public static boolean isNoiseSuppressorSupported() {
        return WebRtcAudioEffects.canUseNoiseSuppressor();
    }

    private boolean isPermissionGranted() {
        return WebRtcAudioUtils.isPermissionGranted();
    }

    private boolean earBackGetIsSupport() {
        WebRtcAudioEarBack webRtcAudioEarBack = this.mByteAudioEarback;
        if (webRtcAudioEarBack != null) {
            return webRtcAudioEarBack.ByteAudioEarBackSupport();
        }
        return false;
    }

    private int earBackGetLatency() {
        WebRtcAudioEarBack webRtcAudioEarBack = this.mByteAudioEarback;
        if (webRtcAudioEarBack != null) {
            return webRtcAudioEarBack.ByteAudioEarBackGetLatency();
        }
        return -1;
    }

    public static synchronized boolean getStereoInput() {
        return useStereoInput;
    }

    public static synchronized boolean getStereoOutput() {
        return useStereoOutput;
    }

    private boolean hasEarpiece() {
        return ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    private boolean isAAudioSupported() {
        if (Build.VERSION.SDK_INT >= 28) {
            return true;
        }
        return false;
    }

    private boolean isLowLatencyOutputSupported() {
        return ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }

    private boolean isRecordShouldUseVoiceRecognition() {
        if (Build.BRAND.equals("samsung")) {
            return true;
        }
        return false;
    }

    public boolean isLowLatencyInputSupported() {
        if (isLowLatencyOutputSupported()) {
            return true;
        }
        return false;
    }

    private void earBackInit() {
        if (this.mByteAudioEarback == null) {
            this.mByteAudioEarback = new WebRtcAudioEarBack(this);
        }
        this.mByteAudioEarback.ByteAudioEarBackInit();
    }

    private boolean isProAudioSupported() {
        if (ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.audio.pro")) {
            return true;
        }
        return false;
    }

    public final class NativeRecordCallbackInfo {
        public int audio_session_id;
        public int audio_source;
        public int client_audio_source;
        public int is_client_silenced;

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.audio_session_id), Integer.valueOf(this.client_audio_source), Integer.valueOf(this.audio_source), Integer.valueOf(this.is_client_silenced));
        }

        public NativeRecordCallbackInfo() {
            this.audio_session_id = -1;
            this.client_audio_source = -1;
            this.audio_source = -1;
            this.is_client_silenced = -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || NativeRecordCallbackInfo.class != obj.getClass()) {
                return false;
            }
            NativeRecordCallbackInfo nativeRecordCallbackInfo = (NativeRecordCallbackInfo) obj;
            if (this.audio_session_id == nativeRecordCallbackInfo.audio_session_id && this.client_audio_source == nativeRecordCallbackInfo.client_audio_source && this.audio_source == nativeRecordCallbackInfo.audio_source && this.is_client_silenced == nativeRecordCallbackInfo.is_client_silenced) {
                return true;
            }
            return false;
        }
    }

    private int getMicrophoneMuteState() {
        try {
            return this.audioManager.isMicrophoneMute() ? 1 : 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioManager", "getMicrophoneMuteState", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            RXLogging.e("WebRtcAudioManager", stringWriter.toString());
            return -1;
        }
    }

    private int getMode() {
        try {
            return this.audioManager.getMode();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioManager", "getMode", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            RXLogging.e("WebRtcAudioManager", stringWriter.toString());
            return -1;
        }
    }

    private int getSampleRateForApiLevel() {
        String property;
        try {
            property = this.audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
            if (property == null) {
                return WebRtcAudioUtils.getDefaultSampleRateHz();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioManager", "getSampleRateForApiLevel", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            RXLogging.e("WebRtcAudioManager", stringWriter.toString());
            property = "";
        }
        return Integer.parseInt(property);
    }

    private boolean isCommunicationModeEnabled() {
        try {
            if (3 != this.audioManager.getMode()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioManager", "isCommunicationModeEnabled", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            RXLogging.e("WebRtcAudioManager", stringWriter.toString());
            return false;
        }
    }

    private boolean isDeviceBlacklistedForOpenSLESUsage() {
        boolean zDeviceIsBlacklistedForOpenSLESUsage;
        if (blacklistDeviceForOpenSLESUsageIsOverridden) {
            zDeviceIsBlacklistedForOpenSLESUsage = blacklistDeviceForOpenSLESUsage;
        } else {
            zDeviceIsBlacklistedForOpenSLESUsage = WebRtcAudioUtils.deviceIsBlacklistedForOpenSLESUsage();
        }
        if (zDeviceIsBlacklistedForOpenSLESUsage) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Build.MODEL);
            sb.append(" is blacklisted for OpenSL ES usage!");
            RXLogging.i("WebRtcAudioManager", StringBuilderCache.release(sb));
        }
        return zDeviceIsBlacklistedForOpenSLESUsage;
    }

    private boolean isWiredHeadsetOn() {
        try {
            return this.audioManager.isWiredHeadsetOn();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioManager", "isWiredHeadsetOn", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            RXLogging.e("WebRtcAudioManager", stringWriter.toString());
            return false;
        }
    }

    private void refreshAudioParameters() {
        storeAudioParameters();
        nativeCacheAudioParameters(this.apiLevel, this.sampleRate, this.outputChannels, this.inputChannels, this.hardwareAEC, this.hardwareAGC, this.hardwareNS, this.lowLatencyOutput, this.lowLatencyInput, this.proAudio, this.aAudio, this.outputBufferSize, this.inputBufferSize, this.preferAudioLayer, this.nativeAudioManager);
    }

    private int[] getActiveRecordingSessionIds() {
        AudioManager audioManager = this.audioManager;
        if (Build.VERSION.SDK_INT >= 24 && audioManager != null) {
            try {
                List<AudioRecordingConfiguration> activeRecordingConfigurations = audioManager.getActiveRecordingConfigurations();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < activeRecordingConfigurations.size(); i++) {
                    AudioRecordingConfiguration audioRecordingConfiguration = activeRecordingConfigurations.get(i);
                    if (audioRecordingConfiguration != null) {
                        arrayList.add(Integer.valueOf(audioRecordingConfiguration.getClientAudioSessionId()));
                    }
                }
                int[] iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
                }
                return iArr;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.web23.WebRtcAudioManager", "getActiveRecordingSessionIds", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return new int[0];
            }
        }
        return new int[0];
    }

    private int getFixedDevicePlayVolume() {
        try {
            int mode = this.audioManager.getMode();
            int i = 3;
            if (mode != 0) {
                if (mode != 1) {
                    if (mode == 2 || mode == 3) {
                        i = 0;
                    }
                } else {
                    i = 2;
                }
            }
            return (int) ((GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.audioManager, i) * 100.0d) / GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.audioManager, i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioManager", "getFixedDevicePlayVolume", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            RXLogging.e("WebRtcAudioManager", stringWriter.toString());
            return -1;
        }
    }

    private int getLowLatencyOutputFramesPerBuffer() {
        String property;
        if (isLowLatencyOutputSupported()) {
            try {
                property = this.audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioManager", "getLowLatencyOutputFramesPerBuffer", "java/lang/Exception", ProfileManager.VERSION);
                StringWriter stringWriter = new StringWriter();
                e.printStackTrace(new PrintWriter(stringWriter));
                RXLogging.e("WebRtcAudioManager", stringWriter.toString());
                property = "";
            }
            if (property != null) {
                if (Integer.parseInt(property) != 0) {
                    return Integer.parseInt(property);
                }
            }
        }
        return 256;
    }

    private int getNativeOutputSampleRate() {
        if (WebRtcAudioUtils.runningOnEmulator()) {
            RXLogging.i("WebRtcAudioManager", "Running emulator, overriding sample rate to 8 kHz.");
            return 8000;
        }
        if (WebRtcAudioUtils.isDefaultSampleRateOverridden()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Default sample rate is overriden to ");
            sb.append(WebRtcAudioUtils.getDefaultSampleRateHz());
            sb.append(" Hz");
            RXLogging.i("WebRtcAudioManager", StringBuilderCache.release(sb));
            return WebRtcAudioUtils.getDefaultSampleRateHz();
        }
        int defaultSampleRateHz = WebRtcAudioUtils.getDefaultSampleRateHz();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Sample rate is set to ");
        sb2.append(defaultSampleRateHz);
        sb2.append(" Hz");
        RXLogging.i("WebRtcAudioManager", StringBuilderCache.release(sb2));
        return defaultSampleRateHz;
    }

    private void storeAudioParameters() {
        int i;
        int minOutputFrameSize;
        int minInputFrameSize;
        this.apiLevel = Build.VERSION.SDK_INT;
        int i2 = 2;
        if (getStereoOutput()) {
            i = 2;
        } else {
            i = 1;
        }
        this.outputChannels = i;
        if (!getStereoInput()) {
            i2 = 1;
        }
        this.inputChannels = i2;
        this.sampleRate = getNativeOutputSampleRate();
        this.hardwareAEC = isAcousticEchoCancelerSupported();
        this.hardwareAGC = false;
        this.hardwareNS = isNoiseSuppressorSupported();
        this.lowLatencyOutput = isLowLatencyOutputSupported();
        this.lowLatencyInput = isLowLatencyInputSupported();
        this.proAudio = isProAudioSupported();
        this.aAudio = isAAudioSupported();
        if (this.lowLatencyOutput) {
            minOutputFrameSize = getLowLatencyOutputFramesPerBuffer();
        } else {
            minOutputFrameSize = getMinOutputFrameSize(this.sampleRate, this.outputChannels);
        }
        this.outputBufferSize = minOutputFrameSize;
        if (this.lowLatencyInput) {
            minInputFrameSize = getLowLatencyInputFramesPerBuffer();
        } else {
            minInputFrameSize = getMinInputFrameSize(this.sampleRate, this.inputChannels);
        }
        this.inputBufferSize = minInputFrameSize;
        this.preferAudioLayer = getPreferAudioLayer();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d A[Catch: all -> 0x007c, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0027, B:8:0x002b, B:11:0x0053, B:10:0x0032, B:12:0x0055, B:14:0x005d, B:15:0x0062, B:17:0x0066, B:18:0x006b, B:20:0x006f, B:21:0x0074, B:22:0x007a), top: B:27:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066 A[Catch: all -> 0x007c, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0027, B:8:0x002b, B:11:0x0053, B:10:0x0032, B:12:0x0055, B:14:0x005d, B:15:0x0062, B:17:0x0066, B:18:0x006b, B:20:0x006f, B:21:0x0074, B:22:0x007a), top: B:27:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f A[Catch: all -> 0x007c, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0027, B:8:0x002b, B:11:0x0053, B:10:0x0032, B:12:0x0055, B:14:0x005d, B:15:0x0062, B:17:0x0066, B:18:0x006b, B:20:0x006f, B:21:0x0074, B:22:0x007a), top: B:27:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void terminate() {
        /*
            r6 = this;
            java.lang.String r0 = "terminate("
            monitor-enter(r6)
            java.lang.String r2 = "WebRtcAudioManager"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L7c
            r1.append(r6)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = ")"
            r1.append(r0)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = com.ss.bytertc.audio.device.webrtc.WebRtcAudioUtils.getThreadInfo()     // Catch: java.lang.Throwable -> L7c
            r1.append(r0)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L7c
            com.bytedance.realx.base.RXLogging.i(r2, r0)     // Catch: java.lang.Throwable -> L7c
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L7c
            r0 = 24
            r5 = 0
            if (r1 < r0) goto L55
            com.ss.bytertc.audio.device.webrtc.WebRtcAudioManager$AudioManagerRecordingCallback r1 = r6.recordingCallback     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L55
            android.media.AudioManager r0 = r6.audioManager     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L7c
            r0.unregisterAudioRecordingCallback(r1)     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L7c
            goto L53
        L31:
            r4 = move-exception
            java.lang.String r3 = "c.s.byt.au.dev.web23.WebRtcAudioManager"
            java.lang.String r2 = "terminate"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L7c
            java.io.StringWriter r2 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L7c
            r2.<init>()     // Catch: java.lang.Throwable -> L7c
            java.io.PrintWriter r0 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L7c
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L7c
            r4.printStackTrace(r0)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = "WebRtcAudioManager"
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L7c
            com.bytedance.realx.base.RXLogging.e(r1, r0)     // Catch: java.lang.Throwable -> L7c
        L53:
            r6.recordingCallback = r5     // Catch: java.lang.Throwable -> L7c
        L55:
            r2 = 0
            r6.registerPhoneStateListener(r2)     // Catch: java.lang.Throwable -> L7c
            com.ss.bytertc.audio.device.webrtc.observer.VolumeChangedObserver r0 = r6.mVolumeChangedObserver     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L62
            r0.release()     // Catch: java.lang.Throwable -> L7c
            r6.mVolumeChangedObserver = r5     // Catch: java.lang.Throwable -> L7c
        L62:
            com.ss.bytertc.audio.device.webrtc.observer.MicMuteChangedObserver r0 = r6.mMicMuteChangedObserver     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L6b
            r0.release()     // Catch: java.lang.Throwable -> L7c
            r6.mMicMuteChangedObserver = r5     // Catch: java.lang.Throwable -> L7c
        L6b:
            com.ss.bytertc.audio.device.webrtc.WebRtcAudioEarBack r0 = r6.mByteAudioEarback     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L74
            r0.ByteAudioEarBackRelease()     // Catch: java.lang.Throwable -> L7c
            r6.mByteAudioEarback = r5     // Catch: java.lang.Throwable -> L7c
        L74:
            r0 = 0
            r6.nativeAudioManager = r0     // Catch: java.lang.Throwable -> L7c
            r6.initialized = r2     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7c
            return
        L7c:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.audio.device.webrtc.WebRtcAudioManager.terminate():void");
    }

    private String getAudioDeviceInfo() {
        try {
            return "{ Audio State: audio mode: " + WebRtcAudioUtils.modeToString(this.audioManager.getMode()) + ", has mic: " + WebRtcAudioUtils.hasMicrophone() + ", music active: " + this.audioManager.isMusicActive() + ", speakerphone: " + this.audioManager.isSpeakerphoneOn() + ", headset: " + this.audioManager.isWiredHeadsetOn() + "BT SCO: " + this.audioManager.isBluetoothScoOn() + "music actived: " + this.audioManager.isMusicActive() + "permission: " + WebRtcAudioUtils.isPermissionGranted() + " bt_sco_available_off_call: " + this.audioManager.isBluetoothScoAvailableOffCall() + " }";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioManager", "getAudioDeviceInfo", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            RXLogging.e("WebRtcAudioManager", stringWriter.toString());
            return stringWriter.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00bd A[Catch: Exception -> 0x00d6, all -> 0x0101, TryCatch #2 {Exception -> 0x00d6, blocks: (B:19:0x00b4, B:21:0x00bd, B:22:0x00c6, B:24:0x00cb), top: B:36:0x00b4, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean init() {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.audio.device.webrtc.WebRtcAudioManager.init():boolean");
    }

    /* loaded from: classes3.dex */
    public class AudioManagerPhoneStateListener extends PhoneStateListener {
        public int callState;

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            Object[] objArr = {serviceState};
            if (!HeliosOptimize.shouldSkip(100923, this, objArr) && !HeliosOptimize.shouldSkip(100923, this)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/ServiceState;)V");
                extraInfo.setHashTokenValue(-436624897);
                extraInfo.psm = 0;
                heliosApiHook.preInvoke(100923, "com/ss/bytertc/audio/device/webrtc/WebRtcAudioManager$AudioManagerPhoneStateListener", "onServiceStateChanged", this, objArr, "void", extraInfo).isIntercept();
            }
        }

        public AudioManagerPhoneStateListener() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i, String str) {
            boolean zShouldSkip = HeliosOptimize.shouldSkip(104600, this);
            Object[] objArr = {Integer.valueOf(i), str};
            if (!(HeliosOptimize.shouldSkip(104600, this, objArr) | zShouldSkip)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(ILjava/lang/String;)V");
                extraInfo.setHashTokenValue(-2041681171);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(104600, "com/ss/bytertc/audio/device/webrtc/WebRtcAudioManager$AudioManagerPhoneStateListener", "onCallStateChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            synchronized (WebRtcAudioManager.this) {
                int i2 = this.callState;
                this.callState = i;
                RXLogging.i("WebRtcAudioManager", "onCallStateChanged, from: " + i2 + ", to: " + i);
                if (i != 0) {
                    if ((i == 1 || i == 2) && i2 == 0) {
                        if (WebRtcAudioManager.this.nativeAudioManager != 0) {
                            RXLogging.i("WebRtcAudioManager", "startPhoneCall");
                            WebRtcAudioManager webRtcAudioManager = WebRtcAudioManager.this;
                            webRtcAudioManager.nativeOnPhoneCallStart(webRtcAudioManager.nativeAudioManager);
                        } else {
                            RXLogging.e("WebRtcAudioManager", "nativeAudioManager is null");
                        }
                    }
                } else if (i2 == 1 || i2 == 2) {
                    if (WebRtcAudioManager.this.nativeAudioManager != 0) {
                        RXLogging.i("WebRtcAudioManager", "endPhoneCall");
                        WebRtcAudioManager webRtcAudioManager2 = WebRtcAudioManager.this;
                        webRtcAudioManager2.nativeOnPhoneCallEnd(webRtcAudioManager2.nativeAudioManager);
                    } else {
                        RXLogging.e("WebRtcAudioManager", "nativeAudioManager is null");
                    }
                }
            }
        }
    }

    public void notifyEarbackRecordStateChanged(boolean z) {
        WebRtcAudioEarBack webRtcAudioEarBack = this.mByteAudioEarback;
        if (webRtcAudioEarBack != null) {
            webRtcAudioEarBack.notifyEarbackRecordStateChanged(z);
        }
    }

    public static void assertTrue(boolean z) {
        if (z) {
        } else {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private int earBackEnable(boolean z) {
        WebRtcAudioEarBack webRtcAudioEarBack = this.mByteAudioEarback;
        if (webRtcAudioEarBack != null) {
            return webRtcAudioEarBack.ByteAudioEarBackEnable(z);
        }
        return -1;
    }

    private int earBackSetEffect(int i) {
        WebRtcAudioEarBack webRtcAudioEarBack = this.mByteAudioEarback;
        if (webRtcAudioEarBack != null) {
            webRtcAudioEarBack.ByteAudioEarBackEffect(i);
            return 0;
        }
        return 0;
    }

    private int earBackSetEqualizer(int i) {
        WebRtcAudioEarBack webRtcAudioEarBack = this.mByteAudioEarback;
        if (webRtcAudioEarBack != null) {
            webRtcAudioEarBack.ByteAudioEarBackEqualizer(i);
            return 0;
        }
        return 0;
    }

    private int earBackSetVolume(int i) {
        WebRtcAudioEarBack webRtcAudioEarBack = this.mByteAudioEarback;
        if (webRtcAudioEarBack != null) {
            webRtcAudioEarBack.ByteAudioEarBackSetVolume(i);
            return 0;
        }
        return 0;
    }

    public static synchronized void setBlacklistDeviceForOpenSLESUsage(boolean z) {
        blacklistDeviceForOpenSLESUsageIsOverridden = true;
        blacklistDeviceForOpenSLESUsage = z;
    }

    private void registerPhoneStateListener(final int i) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WebRtcAudioManager_registerPhoneStateListener_handler");
        transmitHandler.post(new Runnable() { // from class: com.ss.bytertc.audio.device.webrtc.WebRtcAudioManager.1
            public CallbackRunnable _d_p;

            public static void com_ss_bytertc_audio_device_webrtc_WebRtcAudioManager$1_1634086346_android_telephony_TelephonyManager_listen(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i2) {
                if (HeliosOptimize.shouldSkip(100913, telephonyManager)) {
                    telephonyManager.listen(phoneStateListener, i2);
                    return;
                }
                Object[] objArr = {phoneStateListener, Integer.valueOf(i2)};
                if (HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
                    telephonyManager.listen(phoneStateListener, i2);
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
                extraInfo.setHashTokenValue(1634086346);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                telephonyManager.listen(phoneStateListener, i2);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebRtcAudioManager webRtcAudioManager = WebRtcAudioManager.this;
                    if (webRtcAudioManager.phoneStateListener == null) {
                        webRtcAudioManager.phoneStateListener = WebRtcAudioManager.this.new AudioManagerPhoneStateListener();
                    }
                    if (i == 0) {
                        WebRtcAudioManager.this.notifyPhoneStateListenerRegistered(false);
                    }
                    TelephonyManager telephonyManager = (TelephonyManager) ContextUtils.getApplicationContext().getSystemService("phone");
                    if (telephonyManager != null) {
                        com_ss_bytertc_audio_device_webrtc_WebRtcAudioManager$1_1634086346_android_telephony_TelephonyManager_listen(telephonyManager, WebRtcAudioManager.this.phoneStateListener, i);
                    }
                    if (i == 32) {
                        WebRtcAudioManager.this.notifyPhoneStateListenerRegistered(true);
                    }
                    RXLogging.i("WebRtcAudioManager", "registerPhoneStateListener success with event: " + i);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.web23.WebRtcAudioManager$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    RXLogging.e("WebRtcAudioManager", "registerPhoneStateListener (" + i + "), error: " + th.getCause() + ", " + th.getMessage());
                }
            }
        });
    }

    public void onHardwareEarbackReleased(boolean z) {
        synchronized (this) {
            long j = this.nativeAudioManager;
            if (j != 0) {
                nativeOnHardwareEarbackReleased(z, j);
            }
        }
    }

    public void onHardwareEarbackSupportParamsGet(String str) {
        synchronized (this) {
            long j = this.nativeAudioManager;
            if (j != 0) {
                nativeOnHardwareEarbackSupportParamsGet(str, j);
            }
        }
    }

    public void onHardwareEarbackSupported(boolean z) {
        synchronized (this) {
            long j = this.nativeAudioManager;
            if (j != 0) {
                nativeOnHardwareEarbackSupported(z, j);
            }
        }
    }

    @Override // com.ss.bytertc.audio.device.webrtc.observer.MicMuteChangedObserver.OnMicMuteChangedListener
    public void onMicMuteChanged(boolean z) {
        synchronized (this) {
            long j = this.nativeAudioManager;
            if (j != 0) {
                nativeOnMicMuteChanged(z, j);
            }
        }
    }

    public static synchronized void setStereoInput(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Overriding default input behavior: setStereoInput(");
        sb.append(z);
        sb.append(')');
        RXLogging.w("WebRtcAudioManager", StringBuilderCache.release(sb));
        useStereoInput = z;
    }

    public static synchronized void setStereoOutput(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Overriding default output behavior: setStereoOutput(");
        sb.append(z);
        sb.append(')');
        RXLogging.w("WebRtcAudioManager", StringBuilderCache.release(sb));
        useStereoOutput = z;
    }

    public void notifyPhoneStateListenerRegistered(boolean z) {
        synchronized (this) {
            if (this.nativeAudioManager != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dixing: notifyPhoneStateListenerRegistered: ");
                sb.append(z);
                sb.append(", ");
                sb.append(this.nativeAudioManager);
                RXLogging.i("WebRtcAudioManager", StringBuilderCache.release(sb));
                nativeOnPhoneStateListenerRegisterChanged(z, this.nativeAudioManager);
            }
        }
    }

    public class AudioManagerRecordingCallback extends AudioManager.AudioRecordingCallback {
        public WebRtcAudioManager manager;

        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            Set<NativeRecordCallbackInfo> set;
            int audioSource;
            super.onRecordingConfigChanged(list);
            HashSet hashSet = new HashSet();
            for (int i = 0; i < list.size(); i++) {
                AudioRecordingConfiguration audioRecordingConfiguration = list.get(i);
                NativeRecordCallbackInfo nativeRecordCallbackInfo = new NativeRecordCallbackInfo();
                nativeRecordCallbackInfo.audio_session_id = audioRecordingConfiguration.getClientAudioSessionId();
                nativeRecordCallbackInfo.client_audio_source = audioRecordingConfiguration.getClientAudioSource();
                int i2 = Build.VERSION.SDK_INT;
                int i3 = -1;
                if (i2 >= 29) {
                    audioSource = audioRecordingConfiguration.getAudioSource();
                } else {
                    audioSource = -1;
                }
                nativeRecordCallbackInfo.audio_source = audioSource;
                if (i2 >= 29) {
                    if (audioRecordingConfiguration.isClientSilenced()) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                }
                nativeRecordCallbackInfo.is_client_silenced = i3;
                hashSet.add(nativeRecordCallbackInfo);
            }
            synchronized (this.manager) {
                WebRtcAudioManager webRtcAudioManager = WebRtcAudioManager.this;
                if (webRtcAudioManager.nativeAudioManager != 0 && ((set = webRtcAudioManager.lastRecordcallbackInfos) == null || !set.equals(hashSet))) {
                    WebRtcAudioManager.this.nativeRecordCallbackChanged(hashSet.toArray(new NativeRecordCallbackInfo[hashSet.size()]), WebRtcAudioManager.this.nativeAudioManager);
                    WebRtcAudioManager.this.lastRecordcallbackInfos = hashSet;
                }
            }
        }

        public AudioManagerRecordingCallback(WebRtcAudioManager webRtcAudioManager) {
            this.manager = webRtcAudioManager;
        }
    }

    public WebRtcAudioManager(long j) {
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ctor(");
            sb.append(this);
            sb.append(")");
            sb.append(WebRtcAudioUtils.getThreadInfo());
            RXLogging.i("WebRtcAudioManager", StringBuilderCache.release(sb));
            this.nativeAudioManager = j;
            AudioManager audioManager = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
            this.audioManager = audioManager;
            MAX_VOLUMED = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3);
            MAX_VOLUMED_VOIP = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 0);
            refreshAudioParameters();
            WebRtcAudioUtils.logAudioState("WebRtcAudioManager");
        }
    }

    private int SetAudioMode(int i) {
        boolean z;
        RXLogging.i("WebRtcAudioManager", "SetAudioMode enter, modeInvalid: " + this.modeInvalid + ", curMode: " + this.curMode + ", setMode: " + i);
        try {
            if (i != this.curMode || this.modeInvalid) {
                this.audioManager.setMode(i);
                RXLogging.w("WebRtcAudioManager", "set mode from: " + this.curMode + ", to: " + i + ", modeInvalid is: " + this.modeInvalid);
            }
            int mode = getMode();
            this.curMode = mode;
            if (mode != i) {
                z = true;
            } else {
                z = false;
            }
            this.modeInvalid = z;
            RXLogging.i("WebRtcAudioManager", "SetAudioMode leave, modeInvalid: " + this.modeInvalid + ", curMode: " + this.curMode + ", setMode: " + i);
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.web23.WebRtcAudioManager", "SetAudioMode", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    public static int getMinOutputFrameSize(int i, int i2) {
        int i3;
        int i4 = i2 * 2;
        if (i2 == 1) {
            i3 = 4;
        } else {
            i3 = 12;
        }
        return AudioTrack.getMinBufferSize(i, i3, 2) / i4;
    }

    public static int getMinInputFrameSize(int i, int i2) {
        int i3;
        int i4 = i2 * 2;
        if (i2 == 1) {
            i3 = 16;
        } else {
            i3 = 12;
        }
        return AudioRecord.getMinBufferSize(i, i3, 2) / i4;
    }

    @Override // com.ss.bytertc.audio.device.webrtc.observer.VolumeChangedObserver.OnVolumeChangedListener
    public void onVolumeChanged(int i, int i2) {
        int i3;
        if (i == 0) {
            i3 = MAX_VOLUMED_VOIP;
        } else {
            i3 = MAX_VOLUMED;
        }
        double d = ((i2 * 1.0d) / i3) * 100.0d;
        synchronized (this) {
            long j = this.nativeAudioManager;
            if (j != 0) {
                onVolumeChanged(i, (int) d, j);
            }
        }
    }
}
