package com.ss.avframework.engine;

import O.O;
import X.C0P8C;
import X.C0P8R;
import X.C625990OaA;
import X.RunnableC626050OaG;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.velivepusher.engine.NativeObject;
import com.hihonor.android.magicx.media.audio.interfaces.HnAdvancedRecordClient;
import com.hihonor.android.magicx.media.audio.interfaces.HnAudioClient;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.audio.AudioFocusChangedCallBackInfo;
import com.ss.avframework.livestreamv2.utils.DeprecatedLogReportHelper;
import com.ss.avframework.livestreamv2.vendor.VendorAudioSupportFactory;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AudioDeviceModule extends NativeObject {
    public static String ADM_HARDWARE_AUDIOEFFECT_TABLE = "";
    public static long mLastCallTime = -1;
    public static AudioManager sAudioManager;
    public boolean aecAutoSwitch;
    public AudioFocusChangedCallBackInfo audioFocusChangedCallBackInfo;
    public String mAdmABConfig;
    public int mAdmSubType;
    public int mAdmType;
    public AudioMixer mAudioMixer;
    public int mBGMMode;
    public C625990OaA mCaptureMonitor;
    public WeakReference<AudioCapturer.AudioCaptureObserver> mCaptureObserver;
    public Context mContext;
    public long mDiagnosisSwitchFreq;
    public float mEarMonitorVolume;
    public boolean mEnableAecOnHeadset;
    public boolean mEnableAudioSinkStartOpt;
    public boolean mEnableNsInWorkThread;
    public boolean mEnableStereoProcess;
    public WeakReference<AudioCapturer> mExtAudioCapture;
    public Handler mHandler;
    public boolean mHeadSetStat;
    public boolean mHeadSetStatWithVoip;
    public boolean mIsSupportHardwareEarback;
    public float mMicVolume;
    public NativeADMAudioInfoObserver mNativeADMAudioInfoObserver;
    public NativeADMObserver mObserver;
    public final TEBundle mParam;
    public HeadsetPlugReceiver mReceiver;
    public List<AudioFocusChangedCallBack> mRecordCallbackList;
    public volatile boolean mRelease;
    public boolean mServerMixStopBaestream;
    public float mSoftwareEarMonitorVolume;
    public boolean mStatusBluetoothIsConnected;
    public boolean mStatusHeadSetIsConnected;
    public boolean mStatusIsVoIPMode;
    public boolean mSyncRelease;
    public final AtomicInteger mUseCount;
    public C0P8C vendorAudioSupport;

    /* loaded from: classes4.dex */
    public enum AudioAEDState {
        AudioAedNoSpeech,
        AudioAedSpeech
    }

    public interface AudioDeviceStatusObserver {
        void audioDeviceStatus(String str);

        void onAudioDeviceStatus(JSONArray jSONArray);
    }

    public interface AudioFocusChangedCallBack {
        void onRecordingConfigChanged(List<AudioFocusChangedCallBackInfo.RecordCallbackInfo> list);
    }

    public interface AudioInfoObserver {

        /* renamed from: com.ss.avframework.engine.AudioDeviceModule$AudioInfoObserver$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onAudioRhythmUpdate(AudioInfoObserver audioInfoObserver, float f, float f2) {
            }
        }

        void onAudioAEDStateUpdate(int i);

        void onAudioRhythmUpdate(float f, float f2);

        void onAudioVADStateUpdate(int i);
    }

    public interface AudioKitDiagnosisObserver {
        void onAudioKitDiagnosisResult(AudioDiagnosisResult audioDiagnosisResult);
    }

    /* loaded from: classes4.dex */
    public enum AudioVADState {
        AudioVadNoSpeech,
        AudioVadSpeech
    }

    public interface Observer {
        void onADMInfo(int i, int i2, long j);
    }

    private native void nativeAddAudioSink(int i, AudioSink audioSink);

    private native void nativeAddAudioSinkWithResample(int i, AudioSink audioSink, int i2, int i3);

    public static native void nativeClearBuffer(long j);

    private native void nativeClearLogState();

    private native long nativeCreate(AudioPlayer audioPlayer, AudioCapturer audioCapturer, Context context, IntBuffer intBuffer, IntBuffer intBuffer2, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7);

    private native long nativeCreateRenderSink(int i, boolean z);

    private native long nativeCreateRenderSinkV2(int i, int i2, int i3, boolean z);

    private native void nativeDisableLocalAudioStream(boolean z);

    private native void nativeEnableADMStatsReport(boolean z);

    private native void nativeEnableAudioAEDReport(int i, float f);

    private native void nativeEnableAudioMonitor(boolean z, int i);

    private native void nativeEnableAudioRhythmReport(boolean z, boolean z2, int i, String str);

    private native void nativeEnableAudioVADReport(int i, float f);

    private native void nativeEnableAuxReport(boolean z);

    private native void nativeEnableBuiltInAEC(boolean z);

    private native void nativeEnableBuiltInAGC(boolean z);

    private native void nativeEnableBuiltInNS(boolean z, TEBundle tEBundle);

    private native void nativeEnableCalculateAudioLoudness(boolean z);

    private native void nativeEnableEarMonitorRoute(boolean z);

    private native void nativeEnableEchoMode(boolean z);

    private native void nativeEnableExternalSoundCard(boolean z);

    private native void nativeEnableHardwareEchoMode(boolean z);

    private native void nativeEnableLocalRecord(boolean z);

    private native void nativeEnableNew3ARmsStatistics(boolean z);

    private native void nativeEnableOuterFarend(boolean z);

    public static native void nativeEnableProgressAsTimestamp(long j, boolean z);

    private native void nativeEnablePulseGeneratorFilter(boolean z);

    private native void nativeEnableRemoteAudio(boolean z);

    private native void nativeEnableSoftwareEchoMode(boolean z);

    private native AudioDeviceModuleStats nativeGetAudioDeviceModuleStats();

    private native long nativeGetCaptureTimeDiff();

    private native String nativeGetDiagnosisFinalResult();

    private native String nativeGetDiagnosisResult();

    private native long nativeGetLatestAudioPts();

    private native float nativeGetMicVolumedB();

    private native long nativeGetNowTimeDiff();

    private native double nativeGetOption(int i);

    private native TEBundle nativeGetParameter();

    public static native long nativeGetPlayDelayInMs(long j);

    private native long nativeGetRenderMixer();

    private native String nativeGetReportStats();

    private native int nativeGetResetPtsIndex();

    private native boolean nativeIsDisableLocalAudioStream();

    private native boolean nativeIsEchoMode();

    private native boolean nativeIsEnableBuiltInAEC();

    private native boolean nativeIsEnableBuiltInAGC();

    private native boolean nativeIsEnableBuiltInNS();

    private native boolean nativeIsEnableExternalSoundCard();

    private native boolean nativeIsExternalRecording();

    private native boolean nativeIsMicSilenced();

    private native boolean nativeIsPlayer();

    private native boolean nativeIsRecoding();

    private native boolean nativeIsResumeStatus();

    private native boolean nativeIsSeperateRecordingCallback();

    private native boolean nativeIsVoIPMode();

    private native void nativePushOuterAudioFarend(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

    private native void nativeRegisterAudioInfoObserver(AudioInfoObserver audioInfoObserver);

    private native void nativeRegisterAudioKitDiagnosisObserver(NativeAudioKitDiagnosisObserver nativeAudioKitDiagnosisObserver);

    private native void nativeRegisterObserver(Observer observer);

    private native void nativeRemoveAudioSink(int i, AudioSink audioSink);

    private native void nativeRemoveAudioSinkWithResample(int i, AudioSink audioSink, int i2, int i3);

    public static native long nativeRenderDelayMs(long j);

    public static native void nativeRenderSinkData(long j, Buffer buffer, int i, int i2, int i3, long j2);

    public static native void nativeRenderSinkEnableAgc(long j, boolean z, boolean z2);

    public static native void nativeRenderSinkEnablePlayback(long j, boolean z);

    public static native double nativeRenderSinkGetOption(long j, int i);

    public static native float nativeRenderSinkGetPushVolume(long j);

    public static native long nativeRenderSinkGetQuirks(long j);

    public static native boolean nativeRenderSinkIsMute(long j);

    public static native void nativeRenderSinkMix2Output(long j, boolean z);

    public static native void nativeRenderSinkOpenForceMediaMode(long j, boolean z);

    public static native void nativeRenderSinkRelease(long j);

    public static native void nativeRenderSinkSetExhaustMode(long j, boolean z, String str);

    public static native void nativeRenderSinkSetMute(long j, boolean z);

    public static native void nativeRenderSinkSetPlayerVolume(long j, float f);

    public static native void nativeRenderSinkSetPushVolume(long j, float f);

    public static native void nativeRenderSinkSetQuirks(long j, long j2);

    public static native void nativeRenderSinkSetVolume(long j, float f);

    public static native int nativeRenderSinkTrackId(long j);

    public static native boolean nativeRenderSinkisEnableAgc(long j);

    public static native void nativeSetAudioLoudNormParam(long j, float f);

    private native void nativeSetAudioProcessor(AudioProcessor audioProcessor);

    private native void nativeSetAudioQuantizeGapPeriod(long j);

    private native void nativeSetAudioScenario(int i);

    public static native int nativeSetAudioTrack(long j, AudioTrack audioTrack);

    private native void nativeSetBGMPlayPosition(int i);

    private native void nativeSetDeviceLoopDelay(int i);

    private native void nativeSetDiagnosisModelPath(Object obj);

    private native void nativeSetEnableLSBundleCrashFix(boolean z);

    private native void nativeSetExternalRecording(boolean z);

    private native void nativeSetInputStreamRuntimeParams(String str);

    private native void nativeSetParameter(TEBundle tEBundle);

    private native void nativeSetPulseGeneratorFrequency(int i);

    private native void nativeSetRecordingCallback(AudioSink audioSink);

    private native void nativeSetTimeSyncMode(int i);

    private native void nativeSetTuningName(Object obj);

    private native void nativeSetTuningType(int i, Object obj);

    private native void nativeStartAudioKitDiagnosis(int i, int i2, int i3);

    public static native void nativeStartAudioRenderSink(long j);

    private native void nativeStopAsyncProcess();

    private native void nativeStopAudioKitDiagnosis();

    public static native void nativeStopAudioRenderSink(long j);

    private native void nativeUpdateOriginTrackIndex(int i);

    private native void nativesetHeadSetStat(boolean z);

    private native void nativesetInteractState(boolean z);

    public native void nativeEnableAudioPushStream(boolean z);

    public native int nativeEnableServerCfg();

    public native void nativeInitEarMonitor();

    public native boolean nativeIsMicMute();

    public native boolean nativeIsSupportHardwareEarMonitor();

    public native boolean nativeIsSupportSoftwareEarMonitor();

    public native int nativeMicVolume(float f, boolean z);

    public native void nativeRelease();

    public native void nativeResetRecordingPlayer(int i);

    public native void nativeResumeStatus(boolean z);

    public native int nativeSetHardwareEarMonitorVolume(float f);

    public native int nativeSetSoftwareEarMonitorVolume(float f);

    public native int nativeStartPlayer();

    public native int nativeStartRecording();

    public native int nativeStopPlayer();

    public native int nativeStopRecording();

    public native void nativeSwitchToVoIP(boolean z);

    public native void nativesetBluetoothState(boolean z);

    public static class AudioRenderSink extends AudioSink {
        public volatile boolean mEnableAudioSinkCreateOpt;
        public volatile boolean mReleased;
        public final Handler mWorkHandler;

        @Override // com.ss.avframework.engine.AudioSink
        public void onNoData() {
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public void finalize() {
            release();
        }

        public void clearBuffer() {
            AudioDeviceModule.nativeClearBuffer(this.mNativeObj);
        }

        public long getPlayDelayInMs() {
            return AudioDeviceModule.nativeGetPlayDelayInMs(this.mNativeObj);
        }

        public float getPushVolume() {
            return AudioDeviceModule.nativeRenderSinkGetPushVolume(this.mNativeObj);
        }

        public long getQuirks() {
            return AudioDeviceModule.nativeRenderSinkGetQuirks(this.mNativeObj);
        }

        public long getRenderDelayMs() {
            return AudioDeviceModule.nativeRenderDelayMs(this.mNativeObj);
        }

        public int getRenderTrackId() {
            return AudioDeviceModule.nativeRenderSinkTrackId(this.mNativeObj);
        }

        public boolean isEnableAGC() {
            return AudioDeviceModule.nativeRenderSinkisEnableAgc(this.mNativeObj);
        }

        public boolean isMute() {
            return AudioDeviceModule.nativeRenderSinkIsMute(this.mNativeObj);
        }

        public void start() {
            if (this.mEnableAudioSinkCreateOpt) {
                Handler handler = this.mWorkHandler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AudioDeviceModule.nativeStartAudioRenderSink(AudioRenderSink.this.mNativeObj);
                        }
                    });
                } else {
                    AudioDeviceModule.nativeStartAudioRenderSink(this.mNativeObj);
                }
            }
        }

        public void stop() {
            if (this.mEnableAudioSinkCreateOpt) {
                Handler handler = this.mWorkHandler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AudioDeviceModule.nativeStopAudioRenderSink(AudioRenderSink.this.mNativeObj);
                        }
                    });
                } else {
                    AudioDeviceModule.nativeStopAudioRenderSink(this.mNativeObj);
                }
            }
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public synchronized void release() {
            if (this.mReleased) {
                return;
            }
            this.mReleased = true;
            Handler handler = this.mWorkHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink.7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AudioDeviceModule.nativeRenderSinkRelease(AudioRenderSink.this.mNativeObj);
                        AudioRenderSink.this.setNativeObj(0L);
                    }
                });
            } else {
                AudioDeviceModule.nativeRenderSinkRelease(this.mNativeObj);
                setNativeObj(0L);
            }
        }

        public void enableMix2Output(boolean z) {
            AudioDeviceModule.nativeRenderSinkMix2Output(this.mNativeObj, z);
        }

        public void enablePlayback(boolean z) {
            AudioDeviceModule.nativeRenderSinkEnablePlayback(this.mNativeObj, z);
        }

        public void enableProgressAsTimestamp(boolean z) {
            AudioDeviceModule.nativeEnableProgressAsTimestamp(this.mNativeObj, z);
        }

        public double getOption(int i) {
            return AudioDeviceModule.nativeRenderSinkGetOption(this.mNativeObj, i);
        }

        public void setAudioLoudNormParam(float f) {
            AudioDeviceModule.nativeSetAudioLoudNormParam(this.mNativeObj, f);
        }

        public void setAudioTrack(AudioTrack audioTrack) {
            AudioDeviceModule.nativeSetAudioTrack(this.mNativeObj, audioTrack);
        }

        public void setMute(boolean z) {
            AudioDeviceModule.nativeRenderSinkSetMute(this.mNativeObj, z);
        }

        public void setPlayerVolume(float f) {
            AudioDeviceModule.nativeRenderSinkSetPlayerVolume(this.mNativeObj, f);
        }

        public void setPushVolume(float f) {
            AudioDeviceModule.nativeRenderSinkSetPushVolume(this.mNativeObj, f);
        }

        public void openForceMediaMode(Boolean bool) {
            AudioDeviceModule.nativeRenderSinkOpenForceMediaMode(this.mNativeObj, bool.booleanValue());
        }

        public void setPlayerVolume2(final float f) {
            if (this.mEnableAudioSinkCreateOpt) {
                Handler handler = this.mWorkHandler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AudioDeviceModule.nativeRenderSinkSetPlayerVolume(AudioRenderSink.this.mNativeObj, f);
                        }
                    });
                } else {
                    AudioDeviceModule.nativeRenderSinkSetPlayerVolume(this.mNativeObj, f);
                }
            }
        }

        public void setPushVolume2(final float f) {
            if (this.mEnableAudioSinkCreateOpt) {
                Handler handler = this.mWorkHandler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink.4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AudioDeviceModule.nativeRenderSinkSetPushVolume(AudioRenderSink.this.mNativeObj, f);
                        }
                    });
                } else {
                    AudioDeviceModule.nativeRenderSinkSetPushVolume(this.mNativeObj, f);
                }
            }
        }

        public void setQuirks(final long j) {
            Handler handler = this.mWorkHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink.6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AudioDeviceModule.nativeRenderSinkSetQuirks(AudioRenderSink.this.mNativeObj, j);
                    }
                });
            } else {
                AudioDeviceModule.nativeRenderSinkSetQuirks(this.mNativeObj, j);
            }
        }

        public void setVolume(final float f) {
            Handler handler = this.mWorkHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.AudioRenderSink.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AudioDeviceModule.nativeRenderSinkSetVolume(AudioRenderSink.this.mNativeObj, f);
                    }
                });
            } else {
                AudioDeviceModule.nativeRenderSinkSetVolume(this.mNativeObj, f);
            }
        }

        public AudioRenderSink(long j, boolean z) {
            this(j, null, z);
        }

        public void setEnableAGC(boolean z, boolean z2) {
            AudioDeviceModule.nativeRenderSinkEnableAgc(this.mNativeObj, z, z2);
        }

        public void setExhaustMode(boolean z, String str) {
            AudioDeviceModule.nativeRenderSinkSetExhaustMode(this.mNativeObj, z, str);
        }

        public AudioRenderSink(long j, Handler handler) {
            setNativeObj(j);
            this.mWorkHandler = handler;
        }

        public AudioRenderSink(long j, Handler handler, boolean z) {
            setNativeObj(j);
            this.mWorkHandler = handler;
            this.mEnableAudioSinkCreateOpt = z;
        }

        @Override // com.ss.avframework.engine.AudioSink
        public void onData(Buffer buffer, int i, int i2, int i3, long j) {
            AudioDeviceModule.nativeRenderSinkData(this.mNativeObj, buffer, i, i2, i3, j);
        }
    }

    public void clearLogState() {
        nativeClearLogState();
    }

    public int getAdmType() {
        return this.mAdmType;
    }

    public float getMicVolume() {
        return this.mMicVolume;
    }

    public boolean isAudioSinkStartOpt() {
        return this.mEnableAudioSinkStartOpt;
    }

    public boolean isBluetoothConnected() {
        return this.mStatusBluetoothIsConnected;
    }

    public boolean isHeadSet() {
        return this.mHeadSetStat;
    }

    public void stopAudioKitDiagnosis() {
        nativeStopAudioKitDiagnosis();
    }

    public class InteralAudioMixer extends AudioMixer {
        @Override // com.ss.avframework.mixer.Mixer
        public void setOriginTrackIndex(int i) {
        }

        @Override // com.ss.avframework.mixer.Mixer
        public boolean enable() {
            return super.enable();
        }

        @Override // com.ss.avframework.mixer.Mixer
        public void setEnable(boolean z) throws JSONException {
            super.setEnable(z);
            AudioDeviceModule.this.mObserver.onADMInfo(4, enable() ? 1 : 0, 0L);
        }

        public InteralAudioMixer(long j) {
            super(j);
        }
    }

    public void decRef() {
        this.mUseCount.decrementAndGet();
    }

    public AudioDeviceModuleStats getAudioDeviceModuleStats() {
        return nativeGetAudioDeviceModuleStats();
    }

    public long getCaptureDelayMs() {
        return (long) getOption(5);
    }

    public long getCaptureTimeDiff() {
        return nativeGetCaptureTimeDiff();
    }

    public String getDiagnosisFinalResult() {
        return nativeGetDiagnosisFinalResult();
    }

    public String getDiagnosisResult() {
        return nativeGetDiagnosisResult();
    }

    public long getLatestAudioPts() {
        return nativeGetLatestAudioPts();
    }

    public float getMicVolumedB() {
        return (float) getOption(3);
    }

    public long getNowTimeDiff() {
        return nativeGetNowTimeDiff();
    }

    public long getPlayerDelayMs() {
        return (long) getOption(4);
    }

    public int getResetPtsIndex() {
        return nativeGetResetPtsIndex();
    }

    public boolean isDisableLocalAudioStream() {
        return nativeIsDisableLocalAudioStream();
    }

    public boolean isEchoMode() {
        return nativeIsEchoMode();
    }

    public boolean isEnableBuiltInAEC() {
        return nativeIsEnableBuiltInAEC();
    }

    public boolean isEnableBuiltInAGC() {
        return nativeIsEnableBuiltInAGC();
    }

    public boolean isEnableBuiltInNS() {
        return nativeIsEnableBuiltInNS();
    }

    public boolean isEnableExternalSoundCard() {
        return nativeIsEnableExternalSoundCard();
    }

    public boolean isExternalRecording() {
        return nativeIsExternalRecording();
    }

    public boolean isMicOccupiedSilenced() {
        return nativeIsMicSilenced();
    }

    public boolean isMute() {
        return nativeIsMicMute();
    }

    public boolean isPlayer() {
        return nativeIsPlayer();
    }

    public boolean isRecording() {
        return nativeIsRecoding();
    }

    public boolean isSeperateRecordingCallback() {
        return nativeIsSeperateRecordingCallback();
    }

    public boolean isVoIPMode() {
        return nativeIsVoIPMode();
    }

    public class NativeADMObserver extends NativeObject implements Observer, AudioDeviceStatusObserver {
        public Observer mObserver;

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioDeviceStatusObserver
        public void onAudioDeviceStatus(JSONArray jSONArray) {
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public synchronized void release() {
            this.mObserver = null;
            super.release();
        }

        public void registerObserver(Observer observer) {
            this.mObserver = observer;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioDeviceStatusObserver
        public void audioDeviceStatus(String str) {
            try {
                AVLog.d("AudioDeviceModule", O.C("AudioDeviceModule.java audioDeviceStatus, message is  ", str));
                JSONArray jSONArray = new JSONArray(str);
                Observer observer = this.mObserver;
                if (observer != null && (observer instanceof AudioDeviceStatusObserver)) {
                    ((AudioDeviceStatusObserver) observer).onAudioDeviceStatus(jSONArray);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.eng.AudioDeviceModule$NativeADMObserver", "audioDeviceStatus", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public void recordCallBack(String str) {
            try {
                List<AudioFocusChangedCallBackInfo.RecordCallbackInfo> recordItemLists = AudioDeviceModule.this.audioFocusChangedCallBackInfo.getRecordItemLists();
                if (recordItemLists == null) {
                    return;
                }
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    recordItemLists.add(new AudioFocusChangedCallBackInfo.RecordCallbackInfo(JSONObjectProtectorUtils.getInt(jSONObject, "audioSessionId"), JSONObjectProtectorUtils.getInt(jSONObject, "clientAudioSource"), JSONObjectProtectorUtils.getInt(jSONObject, "audioSource"), JSONObjectProtectorUtils.getInt(jSONObject, "isClientSilenced"), JSONObjectProtectorUtils.getInt(jSONObject, "isBySelf")));
                }
                synchronized (AudioDeviceModule.this.mRecordCallbackList) {
                    Iterator<AudioFocusChangedCallBack> it = AudioDeviceModule.this.mRecordCallbackList.iterator();
                    while (it.hasNext()) {
                        it.next().onRecordingConfigChanged(recordItemLists);
                    }
                }
                recordItemLists.clear();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.eng.AudioDeviceModule$NativeADMObserver", "recordCallBack", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public NativeADMObserver(Observer observer) {
            this.mObserver = observer;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.Observer
        public void onADMInfo(int i, final int i2, long j) throws JSONException {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioDeviceModule.java onADMInfo ");
            sb.append(i);
            sb.append(" ");
            sb.append(i2);
            sb.append(" ");
            sb.append(j);
            AVLog.d("AudioDeviceModule", StringBuilderCache.release(sb));
            Observer observer = this.mObserver;
            if (observer != null) {
                observer.onADMInfo(i, i2, j);
            }
            if (i == 8) {
                int mode = AudioDeviceModule.getMode();
                if (mode != 3 && mode != 2) {
                    AudioDeviceModule.this.mStatusIsVoIPMode = false;
                } else {
                    AudioDeviceModule.this.mStatusIsVoIPMode = true;
                }
                AudioDeviceModule.this.audioRouteChanged();
                return;
            }
            if (i == 9) {
                Handler handler = AudioDeviceModule.this.mHandler;
                if (handler == null) {
                    return;
                }
                handler.postDelayed(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.NativeADMObserver.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AudioDeviceModule.this.nativeResetRecordingPlayer(i2);
                    }
                }, 200L);
                return;
            }
            if (i != 10) {
                return;
            }
            if (j == 1) {
                AudioDeviceModule.this.mIsSupportHardwareEarback = true;
            } else {
                if (j != 0) {
                    return;
                }
                AudioDeviceModule.this.mIsSupportHardwareEarback = false;
            }
        }
    }

    public static int getMode() {
        AudioManager audioManager = sAudioManager;
        if (audioManager != null) {
            return audioManager.getMode();
        }
        return 0;
    }

    public static boolean isMicMute() {
        AudioManager audioManager = sAudioManager;
        if (audioManager != null) {
            return audioManager.isMicrophoneMute();
        }
        return true;
    }

    public static boolean isSpeakerphoneOn() {
        AudioManager audioManager = sAudioManager;
        if (audioManager != null) {
            return audioManager.isSpeakerphoneOn();
        }
        return false;
    }

    private void releaseAllAudioRecordingCbs() {
        unRegisterAudioRecordingCallback();
        synchronized (this.mRecordCallbackList) {
            this.mRecordCallbackList.clear();
        }
    }

    public void EnableServerCfg() {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.nativeEnableServerCfg();
            }
        });
    }

    public AudioRenderSink createRenderSink() {
        return new AudioRenderSink(nativeCreateRenderSink(0, false), this.mHandler, false);
    }

    public void pause() {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.19
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.nativeResumeStatus(false);
                C625990OaA c625990OaA = AudioDeviceModule.this.mCaptureMonitor;
                if (c625990OaA != null) {
                    c625990OaA.LIZIZ(false);
                }
            }
        });
    }

    public void resume() {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.20
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.nativeResumeStatus(true);
                C625990OaA c625990OaA = AudioDeviceModule.this.mCaptureMonitor;
                if (c625990OaA != null) {
                    c625990OaA.LIZIZ(true);
                }
            }
        });
    }

    public int startPlayer() {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule.this.nativeStartPlayer();
            }
        });
        return 0;
    }

    public int stopPlayer() {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!AudioDeviceModule.this.mRelease) {
                    AudioDeviceModule.this.nativeStopPlayer();
                }
            }
        });
        return 0;
    }

    public AudioDeviceModule addRef() {
        this.mUseCount.incrementAndGet();
        if (this.mRelease) {
            this.mUseCount.decrementAndGet();
            return null;
        }
        return this;
    }

    public void audioRouteChanged() throws JSONException {
        Handler handler = this.mHandler;
        if (handler == null || !handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                AudioDeviceModule.this.onAudioRouteChanged();
            }
        })) {
            onAudioRouteChanged();
        }
    }

    public AudioRenderSink createRenderSinkV2() {
        return new AudioRenderSink(nativeCreateRenderSink(0, this.mEnableAudioSinkStartOpt), this.mHandler, this.mEnableAudioSinkStartOpt);
    }

    public TEBundle getParameter() {
        TEBundle tEBundleNativeGetParameter = nativeGetParameter();
        synchronized (this.mParam) {
            this.mParam.updateFrom(tEBundleNativeGetParameter);
        }
        return tEBundleNativeGetParameter;
    }

    public synchronized AudioMixer getRenderMixer() {
        if (this.mAudioMixer == null) {
            this.mAudioMixer = new InteralAudioMixer(nativeGetRenderMixer());
        }
        return this.mAudioMixer;
    }

    public int startRecording() {
        AVLog.onLiveCoreAPI("startRecording", "");
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.14
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                C0P8C c0p8c = AudioDeviceModule.this.vendorAudioSupport;
                if (c0p8c != null) {
                    C0P8R c0p8r = (C0P8R) c0p8c;
                    c0p8r.getClass();
                    HnAudioClient hnAudioClient = new HnAudioClient(c0p8r.LIZJ, c0p8r);
                    c0p8r.LIZ = hnAudioClient;
                    hnAudioClient.initialize();
                    AVLog.ioi("HNAudioSupportImpl", "init");
                    ((C0P8R) AudioDeviceModule.this.vendorAudioSupport).LIZ(true);
                    AVLog.onLiveCoreAPI("enableAdvanceRecording", "true");
                }
                int iNativeStartRecording = AudioDeviceModule.this.nativeStartRecording();
                if (iNativeStartRecording != 0) {
                    AudioCapturer.AudioCaptureObserver audioCaptureObserver = AudioDeviceModule.this.mCaptureObserver.get();
                    if (audioCaptureObserver != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ADM start recording failed: ");
                        sb.append(iNativeStartRecording);
                        audioCaptureObserver.onAudioCaptureError(iNativeStartRecording, new Exception(StringBuilderCache.release(sb)));
                        return;
                    }
                    return;
                }
                C625990OaA c625990OaA = AudioDeviceModule.this.mCaptureMonitor;
                if (c625990OaA == null) {
                    return;
                }
                c625990OaA.LIZIZ(true);
            }
        });
        return 0;
    }

    public int stopRecording() {
        AVLog.onLiveCoreAPI("stopRecording", "");
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!AudioDeviceModule.this.mRelease) {
                    AudioDeviceModule.this.nativeStopRecording();
                }
                C625990OaA c625990OaA = AudioDeviceModule.this.mCaptureMonitor;
                if (c625990OaA != null) {
                    c625990OaA.LIZIZ(false);
                }
                C0P8C c0p8c = AudioDeviceModule.this.vendorAudioSupport;
                if (c0p8c != null) {
                    ((C0P8R) c0p8c).LIZ(false);
                    C0P8R c0p8r = (C0P8R) AudioDeviceModule.this.vendorAudioSupport;
                    HnAdvancedRecordClient hnAdvancedRecordClient = c0p8r.LIZIZ;
                    if (hnAdvancedRecordClient != null) {
                        hnAdvancedRecordClient.disableAdvancedRecord(c0p8r.LIZJ);
                        c0p8r.LIZIZ.destroy();
                        c0p8r.LIZIZ = null;
                    }
                    HnAudioClient hnAudioClient = c0p8r.LIZ;
                    if (hnAudioClient != null) {
                        hnAudioClient.destroy();
                        c0p8r.LIZ = null;
                    }
                    c0p8r.LIZLLL = false;
                    AVLog.onLiveCoreAPI("enableAdvanceRecording", "false");
                }
            }
        });
        return 0;
    }

    private void checkUseCount() {
        int i = 10;
        while (true) {
            if (this.mUseCount.get() > 0) {
                if (i < 0) {
                    break;
                }
                try {
                    Thread.sleep(10L);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.av.eng.AudioDeviceModule", "checkUseCount", "java/lang/Throwable", ProfileManager.VERSION);
                }
                i--;
            } else if (i >= 0) {
                return;
            }
        }
        AVLog.logKibana(6, "AudioDeviceModule", "Someone keeps holding adm!", null);
    }

    private void unRegisterAudioRecordingCallback() {
        if (Build.VERSION.SDK_INT >= 29) {
            synchronized (this.mRecordCallbackList) {
                if (this.mRecordCallbackList.size() == 0) {
                    return;
                }
                Iterator<AudioFocusChangedCallBack> it = this.mRecordCallbackList.iterator();
                while (it.hasNext()) {
                    this.mRecordCallbackList.remove(it.next());
                }
            }
        }
    }

    public AudioDeviceModule() {
        this.mParam = new TEBundle();
        this.mEnableAecOnHeadset = false;
        this.mObserver = null;
        this.mCaptureObserver = new WeakReference<>(null);
        this.mUseCount = new AtomicInteger(0);
        this.mMicVolume = 1.0f;
        this.mEarMonitorVolume = 1.0f;
        this.mSoftwareEarMonitorVolume = 1.0f;
        this.mBGMMode = -2;
        this.mAdmType = 1;
        this.mAdmSubType = 0;
        this.mAdmABConfig = "{\"ak_switch\": {\"enable_stream_decouple\": 0}}";
        this.mStatusBluetoothIsConnected = false;
        this.mStatusHeadSetIsConnected = false;
        this.mStatusIsVoIPMode = false;
        this.aecAutoSwitch = false;
        this.audioFocusChangedCallBackInfo = null;
        this.mRecordCallbackList = new ArrayList();
        this.mEnableNsInWorkThread = true;
        this.mEnableStereoProcess = false;
        this.mDiagnosisSwitchFreq = -1L;
        this.mServerMixStopBaestream = false;
        this.mSyncRelease = false;
        this.mEnableAudioSinkStartOpt = false;
    }

    public void onAudioRouteChanged() throws JSONException {
        AudioManager audioManager = sAudioManager;
        if (audioManager == null) {
            return;
        }
        boolean z = this.mStatusIsVoIPMode;
        boolean z2 = this.mStatusBluetoothIsConnected;
        boolean z3 = this.mStatusHeadSetIsConnected;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioRouteChanged voip ");
        sb.append(z);
        sb.append(" bluetooth ");
        sb.append(z2);
        sb.append(" headset ");
        sb.append(z3);
        AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
        if (z) {
            if (z3) {
                changeToHeadset(audioManager);
                return;
            } else if (z2) {
                changeToBluetooth(audioManager);
                return;
            } else {
                changeToSpeaker(audioManager);
                return;
            }
        }
        changeToSpeaker(audioManager);
    }

    public void setupHeadsetListener() {
        if (this.mContext != null && this.mReceiver == null) {
            this.mReceiver = new HeadsetPlugReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
            if (Build.VERSION.SDK_INT >= 34) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this.mReceiver, intentFilter, 2);
                return;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this.mReceiver, intentFilter);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setupHeadsetListener skiped  mAdmType ");
        sb.append(this.mAdmType);
        sb.append(" ");
        sb.append(this);
        AVLog.ioi("AudioDeviceModule", StringBuilderCache.release(sb));
    }

    public JSONObject getReportJsonStats() throws JSONException {
        boolean z;
        int admType = getAdmType();
        JSONObject jSONObject = new JSONObject();
        if (addRef() == null) {
            return jSONObject;
        }
        try {
            String strNativeGetReportStats = nativeGetReportStats();
            if (!TextUtils.isEmpty(strNativeGetReportStats)) {
                try {
                    jSONObject = new JSONObject(strNativeGetReportStats);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.eng.AudioDeviceModule", "getReportJsonStats", "org/json/JSONException", ProfileManager.VERSION);
                    jSONObject.put("adm_native_exp_error", strNativeGetReportStats);
                }
            }
            jSONObject.put("adm_type", admType);
            jSONObject.put("adm_sub_type", this.mAdmSubType);
            jSONObject.put("adm_ab_config", this.mAdmABConfig);
            jSONObject.put("bluetooth", this.mStatusBluetoothIsConnected);
            jSONObject.put("headset", this.mStatusHeadSetIsConnected);
            jSONObject.put("is_mute", nativeIsMicMute());
            jSONObject.put("is_silenced", nativeIsMicSilenced());
            jSONObject.put("aec_enable", isEnableBuiltInAEC());
            if (!nativeIsResumeStatus()) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("is_paused", z);
            jSONObject.put("mic_volume", this.mMicVolume);
            jSONObject.put("echo_volume", this.mEarMonitorVolume);
            jSONObject.put("is_support_hardware_earback", this.mIsSupportHardwareEarback);
            jSONObject.put("stereo_process", this.mEnableStereoProcess);
            if (admType == 0) {
                try {
                    jSONObject.put("voip", this.mStatusIsVoIPMode);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.eng.AudioDeviceModule", "getReportJsonStats", "org/json/JSONException", ProfileManager.VERSION);
                    decRef();
                    return jSONObject;
                }
            }
            decRef();
            return jSONObject;
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.av.eng.AudioDeviceModule", "getReportJsonStats", "org/json/JSONException", ProfileManager.VERSION);
            decRef();
            return jSONObject;
        }
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        HeadsetPlugReceiver headsetPlugReceiver;
        Handler handler = this.mHandler;
        if (handler != null && ThreadMethodProxy.getLooperThread(handler.getLooper()) != ThreadMethodProxy.currentThread()) {
            String name = ThreadMethodProxy.getLooperThread(this.mHandler.getLooper()).getName();
            String name2 = ThreadMethodProxy.currentThread().getName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release ADM ");
            sb.append(this);
            sb.append(" on thread \"");
            sb.append(name2);
            sb.append("\", handler's thread is \"");
            sb.append(name);
            sb.append("\", stack: ");
            AVLog.logToIODevice(4, "AudioDeviceModule", StringBuilderCache.release(sb), new Throwable());
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("release ADM ");
            sb2.append(this);
            AVLog.ioi("AudioDeviceModule", StringBuilderCache.release(sb2));
        }
        this.mRelease = true;
        checkUseCount();
        AudioMixer audioMixer = this.mAudioMixer;
        if (audioMixer != null) {
            audioMixer.release();
            this.mAudioMixer = null;
        }
        nativeRegisterObserver(null);
        if (this.mSyncRelease) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cleanup ADM sync");
            sb3.append(this);
            AVLog.ioi("AudioDeviceModule", StringBuilderCache.release(sb3));
            nativeStopAsyncProcess();
        }
        boolean zPost = this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVLog.ioi("AudioDeviceModule", "release ADM async");
                AudioDeviceModule.this.nativeRelease();
                AudioDeviceModule.this.setNativeObj(0L);
            }
        });
        Context context = this.mContext;
        if (context != null && (headsetPlugReceiver = this.mReceiver) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, headsetPlugReceiver);
            this.mContext = null;
            this.mReceiver = null;
        }
        NativeADMObserver nativeADMObserver = this.mObserver;
        if (nativeADMObserver != null) {
            nativeADMObserver.release();
        }
        if (!zPost) {
            nativeRelease();
            setNativeObj(0L);
        }
        this.mParam.release();
        this.mCaptureMonitor = null;
    }

    public static class Builder {
        public int mAdmSubType;
        public int mAudioSource;
        public Context mContext;
        public boolean mEnableAudioConsumeAsync;
        public boolean mEnableAudioPipeline;
        public boolean mEnableGetPropertyANR;
        public boolean mEnableLSBundleCrashFix;
        public boolean mEnableOptimizeAudioInputStream;
        public boolean mEnableVendorAdvanceAudio;
        public Handler mHandler;
        public Observer mObserver;
        public int mAdmType = 1;
        public String mAdmABConfig = "{\"ak_switch\": {\"enable_stream_decouple\": 0}}";
        public boolean mEnableMutexCallbackLog = true;
        public boolean mEnableADMInitNotOpenMicFix = true;
        public boolean mEnableDeviceEventReport = true;

        public Builder setAdmABConfig(String str) {
            this.mAdmABConfig = str;
            return this;
        }

        public Builder setAdmSubType(int i) {
            this.mAdmSubType = i;
            return this;
        }

        public Builder setAdmType(int i) {
            this.mAdmType = i;
            return this;
        }

        public Builder setAudioSource(int i) {
            this.mAudioSource = i;
            return this;
        }

        public Builder setContext(Context context) {
            this.mContext = context;
            return this;
        }

        public Builder setEnableADMInitNotOpenMicFix(boolean z) {
            this.mEnableADMInitNotOpenMicFix = z;
            return this;
        }

        public Builder setEnableAudioConsumeAsync(boolean z) {
            this.mEnableAudioConsumeAsync = z;
            return this;
        }

        public Builder setEnableAudioPipeLine(boolean z) {
            this.mEnableAudioPipeline = z;
            return this;
        }

        public Builder setEnableDeviceEventReport(boolean z) {
            this.mEnableDeviceEventReport = z;
            return this;
        }

        public Builder setEnableGetPropertyANR(boolean z) {
            this.mEnableGetPropertyANR = z;
            return this;
        }

        public Builder setEnableLSBundleCrashFix(boolean z) {
            this.mEnableLSBundleCrashFix = z;
            return this;
        }

        public Builder setEnableMutexCallbackLog(boolean z) {
            this.mEnableMutexCallbackLog = z;
            return this;
        }

        public Builder setEnableOptimizeAudioInputStream(boolean z) {
            this.mEnableOptimizeAudioInputStream = z;
            return this;
        }

        public Builder setEnableVendorAdvanceAudio(boolean z) {
            this.mEnableVendorAdvanceAudio = z;
            return this;
        }

        public Builder setObserver(Observer observer) {
            this.mObserver = observer;
            return this;
        }

        public Builder setWorkThreadHandler(Handler handler) {
            this.mHandler = handler;
            return this;
        }
    }

    private void updateOriginTrackIndex(int i) {
        nativeUpdateOriginTrackIndex(i);
    }

    public void disableLocalAudioStream(boolean z) {
        nativeDisableLocalAudioStream(z);
    }

    public void enableADMStatsReport(boolean z) {
        nativeEnableADMStatsReport(z);
    }

    public void enableAecOnHeadSetMode(boolean z) {
        this.mEnableAecOnHeadset = z;
    }

    public void enableAudioSinkStartOpt(boolean z) {
        this.mEnableAudioSinkStartOpt = z;
    }

    public void enableAuxReport(boolean z) {
        nativeEnableAuxReport(z);
    }

    public void enableCalculateAudioLoudness(boolean z) {
        nativeEnableCalculateAudioLoudness(z);
    }

    public void enableEarMonitorRoute(boolean z) {
        nativeEnableEarMonitorRoute(z);
    }

    public void enableLocalRecord(boolean z) {
        nativeEnableLocalRecord(z);
    }

    public void enableNew3ARmsStatistics(boolean z) {
        nativeEnableNew3ARmsStatistics(z);
    }

    public void enableOuterAudioFarend(boolean z) {
        nativeEnableOuterFarend(z);
    }

    public void enablePulseGeneratorFilter(boolean z) {
        nativeEnablePulseGeneratorFilter(z);
    }

    public void enableRemoteAudio(boolean z) {
        nativeEnableRemoteAudio(z);
    }

    public void onInteractEvent(boolean z) {
        nativesetInteractState(z);
    }

    public void setAudioProcessor(AudioProcessor audioProcessor) {
        nativeSetAudioProcessor(audioProcessor);
    }

    public void setAudioQuantizeGapPeriod(long j) {
        nativeSetAudioQuantizeGapPeriod(j);
    }

    public void setBGMPlayPosition(int i) {
        nativeSetBGMPlayPosition(i);
    }

    public void setCaptureMonitor(C625990OaA c625990OaA) {
        this.mCaptureMonitor = c625990OaA;
    }

    public void setDeviceLoopDelay(int i) {
        nativeSetDeviceLoopDelay(i);
    }

    public void setPulseGeneratorFrequency(int i) {
        nativeSetPulseGeneratorFrequency(i);
    }

    public void setRecordingCallack(AudioSink audioSink) {
        nativeSetRecordingCallback(audioSink);
    }

    public void setServerMixStopBaestream(boolean z) {
        this.mServerMixStopBaestream = z;
    }

    public void setSyncRelease(boolean z) {
        this.mSyncRelease = z;
    }

    public void setTimeSyncMode(int i) {
        nativeSetTimeSyncMode(i);
    }

    public void setTuningName(String str) {
        nativeSetTuningName(str);
    }

    /* loaded from: classes14.dex */
    public class HeadsetPlugReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_ss_avframework_engine_AudioDeviceModule$HeadsetPlugReceiver_fork_by_transmit_onReceive(Context context, Intent intent) throws JSONException {
            com_ss_avframework_engine_AudioDeviceModule$HeadsetPlugReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ss_avframework_engine_AudioDeviceModule$HeadsetPlugReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public HeadsetPlugReceiver() {
        }

        public void com_ss_avframework_engine_AudioDeviceModule$HeadsetPlugReceiver__onReceive$___twin___(Context context, Intent intent) throws JSONException {
            String action = intent.getAction();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action:");
            sb.append(action);
            AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
            if (action.equals("android.intent.action.HEADSET_PLUG")) {
                int intExtra = intent.getIntExtra("state", 0);
                if (intExtra == 0) {
                    AudioDeviceModule audioDeviceModule = AudioDeviceModule.this;
                    audioDeviceModule.mStatusHeadSetIsConnected = false;
                    audioDeviceModule.setHeadSetStat(false);
                } else if (intExtra == 1) {
                    AudioDeviceModule audioDeviceModule2 = AudioDeviceModule.this;
                    audioDeviceModule2.mStatusHeadSetIsConnected = true;
                    audioDeviceModule2.setHeadSetStat(true);
                }
            } else if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                AudioDeviceModule.this.updateBluetoothIndication(intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0));
                AudioDeviceModule audioDeviceModule3 = AudioDeviceModule.this;
                audioDeviceModule3.setBluetoothStat(audioDeviceModule3.mStatusBluetoothIsConnected);
            } else {
                "android.media.AUDIO_BECOMING_NOISY".equals(action);
            }
            AudioDeviceModule.this.audioRouteChanged();
        }

        public static void com_ss_avframework_engine_AudioDeviceModule$HeadsetPlugReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(HeadsetPlugReceiver headsetPlugReceiver, Context context, Intent intent) throws JSONException {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_ss_avframework_engine_AudioDeviceModule$HeadsetPlugReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(headsetPlugReceiver, context, intent);
        }

        public static void com_ss_avframework_engine_AudioDeviceModule$HeadsetPlugReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(HeadsetPlugReceiver headsetPlugReceiver, Context context, Intent intent) throws JSONException {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            headsetPlugReceiver.com_ss_avframework_engine_AudioDeviceModule$HeadsetPlugReceiver__onReceive$___twin___(context, intent);
        }
    }

    public class NativeADMAudioInfoObserver extends NativeObject implements AudioInfoObserver {
        public AudioInfoObserver mAudioInfoObserver;

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioInfoObserver
        public void onAudioAEDStateUpdate(int i) {
            this.mAudioInfoObserver.onAudioAEDStateUpdate(i);
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioInfoObserver
        public void onAudioVADStateUpdate(int i) {
            this.mAudioInfoObserver.onAudioVADStateUpdate(i);
        }

        public NativeADMAudioInfoObserver(AudioInfoObserver audioInfoObserver) {
            this.mAudioInfoObserver = audioInfoObserver;
        }

        @Override // com.ss.avframework.engine.AudioDeviceModule.AudioInfoObserver
        public void onAudioRhythmUpdate(float f, float f2) {
            this.mAudioInfoObserver.onAudioRhythmUpdate(f, f2);
        }
    }

    public double getOption(int i) {
        return nativeGetOption(i);
    }

    public void setAudioCaptureObserver(AudioCapturer.AudioCaptureObserver audioCaptureObserver) {
        this.mCaptureObserver = new WeakReference<>(audioCaptureObserver);
    }

    public void setInputStreamRuntimeParams(JSONObject jSONObject) {
        nativeSetInputStreamRuntimeParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public void enableAecAutoSwitch(boolean z) throws JSONException {
        this.aecAutoSwitch = z;
        if (z) {
            enableAEC(false);
        }
    }

    public void enableBuiltInAEC(boolean z) throws JSONException {
        if (this.aecAutoSwitch) {
            return;
        }
        enableAEC(z);
    }

    public void enableBuiltInAGC(boolean z) throws JSONException {
        nativeEnableBuiltInAGC(z);
        this.mObserver.onADMInfo(6, isEnableBuiltInAGC() ? 1 : 0, 0L);
    }

    public void enableEchoMode(final boolean z) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                AudioDeviceModule.this.enableEchoModeInternal(z);
            }
        });
    }

    public void enableHardwareEchoMode(final boolean z) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                AudioDeviceModule.this.enableHardwareEchoModeInternal(z);
            }
        });
    }

    public void enableSoftwareEchoMode(final boolean z) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                AudioDeviceModule.this.enableSoftwareEchoModeInternal(z);
            }
        });
    }

    public void setAudioInformationObserver(AudioInfoObserver audioInfoObserver) {
        NativeADMAudioInfoObserver nativeADMAudioInfoObserver = new NativeADMAudioInfoObserver(audioInfoObserver);
        this.mNativeADMAudioInfoObserver = nativeADMAudioInfoObserver;
        nativeRegisterAudioInfoObserver(nativeADMAudioInfoObserver);
    }

    public void setAudioKitDiagnosisObserver(AudioKitDiagnosisObserver audioKitDiagnosisObserver) {
        nativeRegisterAudioKitDiagnosisObserver(new NativeAudioKitDiagnosisObserver(audioKitDiagnosisObserver));
    }

    public void startAudioKitDiagnosis(AudioDiagnosisConfig audioDiagnosisConfig) {
        nativeStartAudioKitDiagnosis(audioDiagnosisConfig.type.value(), audioDiagnosisConfig.loop_callback_time, audioDiagnosisConfig.dianosis_duration);
    }

    public void switchToVoIP(final boolean z) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule audioDeviceModule = AudioDeviceModule.this;
                audioDeviceModule.mHeadSetStatWithVoip = z;
                if ((audioDeviceModule.isHeadSet() || AudioDeviceModule.this.isBluetoothConnected()) && z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Head set stat ");
                    sb.append(AudioDeviceModule.this.isHeadSet());
                    sb.append(" bluetooth ");
                    sb.append(AudioDeviceModule.this.isBluetoothConnected());
                    sb.append(" and ignore switch to voip mode.");
                    AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
                    return;
                }
                AudioDeviceModule.this.nativeSwitchToVoIP(z);
            }
        });
    }

    private void changeToBluetooth(AudioManager audioManager) throws JSONException {
        try {
            audioManager.startBluetoothSco();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.eng.AudioDeviceModule", "changeToBluetooth", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            audioManager.setBluetoothScoOn(true);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.av.eng.AudioDeviceModule", "changeToBluetooth", "java/lang/Throwable", ProfileManager.VERSION);
        }
        setSpeakerphoneOn(false);
    }

    private void changeToHeadset(AudioManager audioManager) throws JSONException {
        try {
            audioManager.stopBluetoothSco();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.eng.AudioDeviceModule", "changeToHeadset", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            audioManager.setBluetoothScoOn(false);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.av.eng.AudioDeviceModule", "changeToHeadset", "java/lang/Throwable", ProfileManager.VERSION);
        }
        setSpeakerphoneOn(false);
    }

    private void changeToSpeaker(AudioManager audioManager) throws JSONException {
        try {
            audioManager.stopBluetoothSco();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.eng.AudioDeviceModule", "changeToSpeaker", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            audioManager.setBluetoothScoOn(false);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.av.eng.AudioDeviceModule", "changeToSpeaker", "java/lang/Throwable", ProfileManager.VERSION);
        }
        setSpeakerphoneOn(true);
    }

    private void enableAEC(boolean z) throws JSONException {
        nativeEnableBuiltInAEC(z);
        NativeADMObserver nativeADMObserver = this.mObserver;
        if (nativeADMObserver != null) {
            nativeADMObserver.onADMInfo(2, isEnableBuiltInAEC() ? 1 : 0, 0L);
        }
    }

    public static void setMode(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Setup mode ");
        sb.append(i);
        AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
        AudioManager audioManager = sAudioManager;
        if (audioManager != null) {
            audioManager.setMode(i);
        }
    }

    public void enableBuiltInNS(final boolean z) throws JSONException {
        if (this.mEnableNsInWorkThread) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.12
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        AudioDeviceModule.this.enableBuiltInNsInternal(z);
                    }
                });
                return;
            }
            return;
        }
        enableBuiltInNsInternal(z);
    }

    public void enableBuiltInNsInternal(boolean z) throws JSONException {
        TEBundle tEBundle = new TEBundle();
        nativeEnableBuiltInNS(z, tEBundle);
        this.mObserver.onADMInfo(7, isEnableBuiltInNS() ? 1 : 0, 0L);
        tEBundle.release();
    }

    public void setAecInHeadSetStatState(boolean z) throws JSONException {
        isEnableBuiltInAEC();
        if (this.aecAutoSwitch && z) {
            enableAEC(false);
        }
        nativesetHeadSetStat(z);
    }

    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) {
        Context context;
        AudioManager audioManager;
        if (Build.VERSION.SDK_INT >= 24 && (context = this.mContext) != null && (audioManager = (AudioManager) context.getSystemService("audio")) != null && audioRecordingCallback != null) {
            audioManager.unregisterAudioRecordingCallback(audioRecordingCallback);
        }
    }

    public void updateBluetoothIndication(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBluetoothIndication:");
        sb.append(i);
        AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
        if (i == 2) {
            this.mStatusBluetoothIsConnected = true;
        } else {
            this.mStatusBluetoothIsConnected = false;
        }
    }

    private void initAudioRouteStatus(AudioManager audioManager) {
        boolean z;
        boolean z2 = false;
        if (!audioManager.isBluetoothScoOn() && !audioManager.isBluetoothA2dpOn()) {
            z = false;
        } else {
            z = true;
        }
        this.mStatusBluetoothIsConnected = z;
        if (audioManager.getMode() == 2 || audioManager.getMode() == 3) {
            z2 = true;
        }
        this.mStatusIsVoIPMode = z2;
        try {
            this.mStatusHeadSetIsConnected = audioManager.isWiredHeadsetOn();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.eng.AudioDeviceModule", "initAudioRouteStatus", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void setSpeakerphoneOn(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("on", z);
            AVLog.onLiveCoreAPI("setSpeakerphoneOn", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.eng.AudioDeviceModule", "setSpeakerphoneOn", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioManager audioManager = sAudioManager;
        if (audioManager != null) {
            try {
                audioManager.setSpeakerphoneOn(z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.eng.AudioDeviceModule", "setSpeakerphoneOn", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public AudioRenderSink createRenderSink(int i) {
        return new AudioRenderSink(nativeCreateRenderSink(i, this.mEnableAudioSinkStartOpt), this.mHandler, this.mEnableAudioSinkStartOpt);
    }

    public void enableEchoModeInternal(boolean z) throws JSONException {
        if (this.aecAutoSwitch && z && isEnableBuiltInAEC()) {
            enableAEC(false);
        }
        nativeEnableEchoMode(z);
        NativeADMObserver nativeADMObserver = this.mObserver;
        if (nativeADMObserver != null) {
            nativeADMObserver.onADMInfo(3, isEchoMode() ? 1 : 0, 0L);
        }
    }

    public void enableExternalSoundCard(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("enableExternalSoundCard", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.eng.AudioDeviceModule", "enableExternalSoundCard", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        nativeEnableExternalSoundCard(z);
    }

    public void enableHardwareEchoModeInternal(boolean z) throws JSONException {
        if (this.aecAutoSwitch && z && isEnableBuiltInAEC()) {
            enableAEC(false);
        }
        nativeEnableHardwareEchoMode(z);
        NativeADMObserver nativeADMObserver = this.mObserver;
        if (nativeADMObserver != null) {
            nativeADMObserver.onADMInfo(3, isEchoMode() ? 1 : 0, 0L);
        }
    }

    public void enableSoftwareEchoModeInternal(boolean z) throws JSONException {
        if (this.aecAutoSwitch && z && isEnableBuiltInAEC()) {
            enableAEC(false);
        }
        nativeEnableSoftwareEchoMode(z);
        NativeADMObserver nativeADMObserver = this.mObserver;
        if (nativeADMObserver != null) {
            nativeADMObserver.onADMInfo(3, isEchoMode() ? 1 : 0, 0L);
        }
    }

    public void registerAudioRecordingCallback(AudioFocusChangedCallBack audioFocusChangedCallBack) {
        if (Build.VERSION.SDK_INT >= 29) {
            synchronized (this.mRecordCallbackList) {
                if (audioFocusChangedCallBack != null) {
                    if (!this.mRecordCallbackList.contains(audioFocusChangedCallBack)) {
                        this.mRecordCallbackList.add(audioFocusChangedCallBack);
                    }
                }
            }
        }
    }

    public void setAudioScenario(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scenario", i);
            AVLog.onLiveCoreAPI("setAudioScenario", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.eng.AudioDeviceModule", "seausce3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            nativeSetAudioScenario(i);
        }
    }

    public void setBluetoothStat(final boolean z) throws JSONException {
        if (!this.mEnableAecOnHeadset) {
            enableAEC(!z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bluetooth status ");
        sb.append(z);
        sb.append(" enable aec on bluetooth mode ");
        sb.append(this.mEnableAecOnHeadset);
        AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                AudioDeviceModule.this.setAecInHeadSetStatState(z);
                AudioDeviceModule.this.nativesetBluetoothState(z);
                if (z) {
                    AudioDeviceModule audioDeviceModule = AudioDeviceModule.this;
                    if (audioDeviceModule.mHeadSetStatWithVoip) {
                        audioDeviceModule.nativeSwitchToVoIP(false);
                        return;
                    }
                    return;
                }
                AudioDeviceModule audioDeviceModule2 = AudioDeviceModule.this;
                if (!audioDeviceModule2.mHeadSetStatWithVoip || audioDeviceModule2.isHeadSet()) {
                    return;
                }
                AudioDeviceModule.this.nativeSwitchToVoIP(true);
            }
        });
    }

    public void setExternalRecording(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setExternalRecording", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.eng.AudioDeviceModule", "setExternalRecording", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        nativeSetExternalRecording(z);
    }

    public void setHardwareEarMonitorVolume(final float f) {
        this.mEarMonitorVolume = f;
        Handler handler = this.mHandler;
        if (handler != null && ThreadMethodProxy.getLooperThread(handler.getLooper()) != ThreadMethodProxy.currentThread()) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule.this.nativeSetHardwareEarMonitorVolume(f);
                }
            });
        } else {
            nativeSetHardwareEarMonitorVolume(f);
        }
    }

    public void setHeadSetStat(final boolean z) throws JSONException {
        this.mHeadSetStat = z;
        if (!this.mEnableAecOnHeadset) {
            enableAEC(!z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Heat set status ");
        sb.append(this.mHeadSetStat);
        sb.append(" enable aec on headset mode ");
        sb.append(this.mEnableAecOnHeadset);
        AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                AudioDeviceModule.this.setAecInHeadSetStatState(z);
                if (z) {
                    AudioDeviceModule audioDeviceModule = AudioDeviceModule.this;
                    if (audioDeviceModule.mHeadSetStatWithVoip) {
                        audioDeviceModule.nativeSwitchToVoIP(false);
                        return;
                    }
                    return;
                }
                AudioDeviceModule audioDeviceModule2 = AudioDeviceModule.this;
                if (!audioDeviceModule2.mHeadSetStatWithVoip || audioDeviceModule2.isBluetoothConnected()) {
                    return;
                }
                AudioDeviceModule.this.nativeSwitchToVoIP(true);
            }
        });
    }

    public void setMicVolume(final float f) {
        DeprecatedLogReportHelper.onSetMicVolume(f);
        AudioCapturer audioCapturer = this.mExtAudioCapture.get();
        if (audioCapturer != null && !audioCapturer.isMute()) {
            audioCapturer.setVolume(f);
            return;
        }
        this.mMicVolume = f;
        Handler handler = this.mHandler;
        if (handler != null && ThreadMethodProxy.getLooperThread(handler.getLooper()) != ThreadMethodProxy.currentThread()) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule audioDeviceModule = AudioDeviceModule.this;
                    audioDeviceModule.nativeMicVolume(f, audioDeviceModule.nativeIsMicMute());
                }
            });
        } else {
            nativeMicVolume(f, nativeIsMicMute());
        }
    }

    public void setSoftwareEarMonitorVolume(final float f) {
        this.mSoftwareEarMonitorVolume = f;
        Handler handler = this.mHandler;
        if (handler != null && ThreadMethodProxy.getLooperThread(handler.getLooper()) != ThreadMethodProxy.currentThread()) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule.this.nativeSetSoftwareEarMonitorVolume(f);
                }
            });
        } else {
            nativeSetSoftwareEarMonitorVolume(f);
        }
    }

    public void enableAudioPushStream(final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioPushStream: enable:");
        sb.append(z);
        sb.append(",cfg:");
        sb.append(this.mServerMixStopBaestream);
        AVLog.logKibana(5, "AudioDeviceModule", StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enableAudioPushStream: enable:");
        sb2.append(z);
        sb2.append(",cfg:");
        sb2.append(this.mServerMixStopBaestream);
        AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb2));
        if (!this.mServerMixStopBaestream) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.21
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!AudioDeviceModule.this.mRelease) {
                    AudioDeviceModule.this.nativeEnableAudioPushStream(z);
                }
            }
        });
    }

    public void setDiagnosisModelPath(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j = this.mDiagnosisSwitchFreq;
        if (j == -1) {
            return;
        }
        long j2 = mLastCallTime;
        if (j2 != -1 && jCurrentTimeMillis - j2 <= j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can not enable sami diagnosis because sample logic:");
            sb.append(jCurrentTimeMillis - mLastCallTime);
            AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb), null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("can enable sami diagnosis because sample logic:");
        sb2.append(jCurrentTimeMillis - mLastCallTime);
        AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb2), null);
        mLastCallTime = jCurrentTimeMillis;
        nativeSetDiagnosisModelPath(str);
    }

    public void setMicMute(final boolean z) throws JSONException {
        Handler handler;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mute", z);
            AVLog.onLiveCoreAPI("setMicMute", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.eng.AudioDeviceModule", "setMicMute", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMicMute(");
        sb.append(z);
        sb.append(")");
        AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
        Handler handler2 = this.mHandler;
        if (handler2 != null && ThreadMethodProxy.getLooperThread(handler2.getLooper()) != ThreadMethodProxy.currentThread()) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.engine.AudioDeviceModule.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule audioDeviceModule = AudioDeviceModule.this;
                    audioDeviceModule.nativeMicVolume(audioDeviceModule.mMicVolume, z);
                    C625990OaA c625990OaA = AudioDeviceModule.this.mCaptureMonitor;
                    if (c625990OaA != null) {
                        boolean z2 = z;
                        Handler handler3 = c625990OaA.LIZIZ;
                        if (handler3 != null) {
                            handler3.post(new RunnableC626050OaG(c625990OaA, z2));
                        }
                    }
                }
            });
            return;
        }
        nativeMicVolume(this.mMicVolume, z);
        C625990OaA c625990OaA = this.mCaptureMonitor;
        if (c625990OaA == null || (handler = c625990OaA.LIZIZ) == null) {
            return;
        }
        handler.post(new RunnableC626050OaG(c625990OaA, z));
    }

    public void setParameter(TEBundle tEBundle) {
        if (tEBundle == null) {
            return;
        }
        nativeSetParameter(tEBundle);
        if (!tEBundle.contains("adm_ns_type")) {
            synchronized (this.mParam) {
                this.mParam.updateFrom(tEBundle);
            }
        }
        if (tEBundle.contains("enable_ns_work_thread")) {
            this.mEnableNsInWorkThread = tEBundle.getBool("enable_ns_work_thread");
        }
        if (tEBundle.contains("SamiDiagnosisSwitchSampleFreq")) {
            this.mDiagnosisSwitchFreq = tEBundle.getLong("SamiDiagnosisSwitchSampleFreq");
        }
        if (tEBundle.contains("enableStereoProcess")) {
            this.mEnableStereoProcess = tEBundle.getBool("enableStereoProcess");
        }
    }

    public void unRegisterAudioRecordingCallback(AudioFocusChangedCallBack audioFocusChangedCallBack) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        synchronized (this.mRecordCallbackList) {
            if (audioFocusChangedCallBack != null) {
                if (this.mRecordCallbackList.contains(audioFocusChangedCallBack)) {
                    this.mRecordCallbackList.remove(audioFocusChangedCallBack);
                }
            }
        }
    }

    public AudioDeviceModule(Builder builder) {
        AudioManager audioManager;
        Context context;
        Context context2;
        this.mParam = new TEBundle();
        this.mEnableAecOnHeadset = false;
        this.mObserver = null;
        this.mCaptureObserver = new WeakReference<>(null);
        this.mUseCount = new AtomicInteger(0);
        this.mMicVolume = 1.0f;
        this.mEarMonitorVolume = 1.0f;
        this.mSoftwareEarMonitorVolume = 1.0f;
        this.mBGMMode = -2;
        this.mAdmType = 1;
        this.mAdmSubType = 0;
        this.mAdmABConfig = "{\"ak_switch\": {\"enable_stream_decouple\": 0}}";
        this.mStatusBluetoothIsConnected = false;
        this.mStatusHeadSetIsConnected = false;
        this.mStatusIsVoIPMode = false;
        this.aecAutoSwitch = false;
        this.audioFocusChangedCallBackInfo = null;
        this.mRecordCallbackList = new ArrayList();
        this.mEnableNsInWorkThread = true;
        this.mEnableStereoProcess = false;
        this.mDiagnosisSwitchFreq = -1L;
        this.mServerMixStopBaestream = false;
        this.mSyncRelease = false;
        this.mEnableAudioSinkStartOpt = false;
        IntBuffer intBufferAsIntBuffer = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder()).asIntBuffer();
        intBufferAsIntBuffer.put(builder.mAdmType);
        intBufferAsIntBuffer.position(0);
        IntBuffer intBufferAsIntBuffer2 = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder()).asIntBuffer();
        intBufferAsIntBuffer2.put(builder.mAdmSubType);
        intBufferAsIntBuffer2.position(0);
        setNativeObj(nativeCreate(null, null, builder.mContext, intBufferAsIntBuffer, intBufferAsIntBuffer2, builder.mAdmABConfig, builder.mAudioSource, builder.mAdmSubType == 1 ? builder.mEnableOptimizeAudioInputStream : builder.mEnableAudioPipeline, builder.mEnableGetPropertyANR, builder.mEnableAudioConsumeAsync, DeprecatedLogReportHelper.disableAudioLog(), builder.mEnableMutexCallbackLog, builder.mEnableADMInitNotOpenMicFix, builder.mEnableDeviceEventReport));
        boolean z = builder.mEnableLSBundleCrashFix;
        if (z) {
            nativeSetEnableLSBundleCrashFix(z);
        }
        this.audioFocusChangedCallBackInfo = new AudioFocusChangedCallBackInfo();
        this.mHandler = builder.mHandler;
        this.mContext = builder.mContext;
        this.mAdmType = intBufferAsIntBuffer.get();
        this.mAdmSubType = intBufferAsIntBuffer2.get();
        this.mAdmABConfig = builder.mAdmABConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdmType: ");
        sb.append(this.mAdmType);
        AVLog.w("AudioDeviceModule", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AdmType: ");
        sb2.append(this.mAdmType);
        AVLog.iow("AudioDeviceModule", StringBuilderCache.release(sb2));
        if (this.mHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AudioDeviceModule_<init>_mHandler");
            this.mHandler = transmitHandler;
        }
        this.mExtAudioCapture = new WeakReference<>(null);
        if (this.mAdmType != 1 && (context2 = builder.mContext) != null) {
            audioManager = (AudioManager) context2.getSystemService("audio");
        } else {
            audioManager = null;
        }
        sAudioManager = audioManager;
        if (audioManager != null) {
            initAudioRouteStatus(audioManager);
        }
        NativeADMObserver nativeADMObserver = new NativeADMObserver(builder.mObserver);
        this.mObserver = nativeADMObserver;
        nativeRegisterObserver(nativeADMObserver);
        updateOriginTrackIndex(-10);
        if (builder.mEnableVendorAdvanceAudio && (context = builder.mContext) != null) {
            String str = Build.BRAND;
            VendorAudioSupportFactory.Type type = VendorAudioSupportFactory.LIZ;
            if (type == null) {
                if (str != null && !str.isEmpty()) {
                    StringBuilder sb3 = new StringBuilder(str);
                    sb3.reverse();
                    String lowerCase = sb3.toString().toLowerCase();
                    if (lowerCase.equalsIgnoreCase("imoaix")) {
                        VendorAudioSupportFactory.LIZ = VendorAudioSupportFactory.Type.XM;
                    } else if (lowerCase.equalsIgnoreCase("imder")) {
                        VendorAudioSupportFactory.LIZ = VendorAudioSupportFactory.Type.RM;
                    } else if (lowerCase.equalsIgnoreCase("iewauh")) {
                        VendorAudioSupportFactory.LIZ = VendorAudioSupportFactory.Type.HW;
                    } else if (lowerCase.equalsIgnoreCase("ronoh")) {
                        VendorAudioSupportFactory.LIZ = VendorAudioSupportFactory.Type.HR;
                    } else if (lowerCase.equalsIgnoreCase("oviv")) {
                        VendorAudioSupportFactory.LIZ = VendorAudioSupportFactory.Type.VO;
                    } else if ((lowerCase.length() != 4 || !lowerCase.startsWith("op") || !lowerCase.endsWith("po")) && !lowerCase.equalsIgnoreCase("sulpeno") && !lowerCase.equalsIgnoreCase("emlaer")) {
                        VendorAudioSupportFactory.LIZ = VendorAudioSupportFactory.Type.UNKNOWN;
                    } else {
                        VendorAudioSupportFactory.LIZ = VendorAudioSupportFactory.Type.OP;
                    }
                    type = VendorAudioSupportFactory.LIZ;
                } else {
                    type = VendorAudioSupportFactory.Type.UNKNOWN;
                }
            }
            this.vendorAudioSupport = type == VendorAudioSupportFactory.Type.HR ? new C0P8R(context) : null;
        }
    }

    public void addAudioSink(int i, AudioSink audioSink) {
        nativeAddAudioSink(i, audioSink);
    }

    public void enableAudioAEDReport(int i, float f) {
        nativeEnableAudioAEDReport(i, f);
    }

    public void enableAudioDeviceInputMonitor(boolean z, int i) {
        nativeEnableAudioMonitor(z, i);
    }

    public void enableAudioVADReport(int i, float f) {
        nativeEnableAudioVADReport(i, f);
    }

    public void removeAudioSink(int i, AudioSink audioSink) {
        nativeRemoveAudioSink(i, audioSink);
    }

    public void setTuningType(int i, String str) {
        nativeSetTuningType(i, str);
    }

    public class NativeAudioKitDiagnosisObserver extends NativeObject {
        public AudioKitDiagnosisObserver mAudioKitDiagnosisObserver;

        public NativeAudioKitDiagnosisObserver(AudioKitDiagnosisObserver audioKitDiagnosisObserver) {
            this.mAudioKitDiagnosisObserver = audioKitDiagnosisObserver;
        }

        public void onAudioKitDiagnosisResult(int i, int i2, int i3, String str, String str2, int i4) {
            AudioDiagnosisResult audioDiagnosisResult = new AudioDiagnosisResult();
            audioDiagnosisResult.diagnosis_reason = AudioDiagnosisReason.fromId(i);
            audioDiagnosisResult.diagnosis_level = AudioDiagnosisLevel.fromId(i2);
            AudioDiagnosisInfo audioDiagnosisInfo = new AudioDiagnosisInfo();
            audioDiagnosisResult.diagnosis_info = audioDiagnosisInfo;
            audioDiagnosisInfo.route = AudioRouteType.fromId(i3);
            AudioDiagnosisInfo audioDiagnosisInfo2 = audioDiagnosisResult.diagnosis_info;
            audioDiagnosisInfo2.capture_device_name = str;
            audioDiagnosisInfo2.playback_device_name = str2;
            audioDiagnosisInfo2.app_state = AppState.fromId(i4);
            this.mAudioKitDiagnosisObserver.onAudioKitDiagnosisResult(audioDiagnosisResult);
        }
    }

    public void setExternalRecording(boolean z, AudioCapturer audioCapturer) throws JSONException {
        setExternalRecording(z);
        if (audioCapturer != null) {
            this.mExtAudioCapture = new WeakReference<>(audioCapturer);
        }
    }

    public AudioRenderSink createRenderSink(int i, int i2) {
        return new AudioRenderSink(nativeCreateRenderSinkV2(0, i, i2, this.mEnableAudioSinkStartOpt), this.mHandler, this.mEnableAudioSinkStartOpt);
    }

    public void registerAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback, Handler handler) {
        if (Build.VERSION.SDK_INT >= 24) {
            AudioManager audioManager = sAudioManager;
            if (audioManager == null) {
                Context context = this.mContext;
                if (context == null) {
                    return;
                } else {
                    audioManager = (AudioManager) context.getSystemService("audio");
                }
            }
            if (audioRecordingCallback != null && handler != null) {
                audioManager.registerAudioRecordingCallback(audioRecordingCallback, handler);
            }
        }
    }

    public void enableAudioRhythmReport(boolean z, boolean z2, int i, String str) {
        nativeEnableAudioRhythmReport(z, z2, i, str);
    }

    public void addAudioSink(int i, AudioSink audioSink, int i2, int i3) {
        nativeAddAudioSinkWithResample(i, audioSink, i2, i3);
    }

    public void removeAudioSink(int i, AudioSink audioSink, int i2, int i3) {
        nativeRemoveAudioSinkWithResample(i, audioSink, i2, i3);
    }

    public AudioDeviceModule(Observer observer, Context context, Handler handler, int i) {
        Builder builder = new Builder();
        builder.setObserver(observer);
        builder.setContext(context);
        builder.setWorkThreadHandler(handler);
        builder.setAdmType(i);
        this(builder);
    }

    public void pushOuterAudioFarend(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        nativePushOuterAudioFarend(byteBuffer, i, i2, i3, j);
    }
}
