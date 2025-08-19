package com.bytedance.ieslivestreamsdk.audio;

import O.O;
import X.C0P88;
import X.C0P8A;
import X.C0P8B;
import X.C0P8Q;
import X.C0WOL;
import X.C627080Obv;
import X.InterfaceC644060P7x;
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
import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.bytedance.ieslivestreamsdk.audio.vendor.VendorAudioSupportFactory;
import com.bytedance.ieslivestreamsdk.tools.NativeObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import com.ss.avframework.engine.AudioDeviceModuleStats;
import com.ss.avframework.engine.AudioPlayer;
import com.ss.avframework.livestreamv2.utils.DeprecatedLogReportHelper;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.utils.AVLog;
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
    public C0P88 mNativeADMAudioInfoObserver;
    public NativeADMObserver mObserver;
    public final TEBundle mParam;
    public C0WOL mReceiver;
    public List<InterfaceC644060P7x> mRecordCallbackList;
    public volatile boolean mRelease;
    public boolean mServerMixStopBaestream;
    public float mSoftwareEarMonitorVolume;
    public boolean mStatusBluetoothIsConnected;
    public boolean mStatusHeadSetIsConnected;
    public boolean mStatusIsVoIPMode;
    public final AtomicInteger mUseCount;
    public C0P8B vendorAudioSupport;

    public interface AudioInfoObserver {
    }

    public interface Observer {
        void onADMInfo(int i, int i2, long j);
    }

    private native void nativeAddAudioSink(int i, AudioSink audioSink);

    private native void nativeAddAudioSinkWithResample(int i, AudioSink audioSink, int i2, int i3);

    public static native void nativeClearBuffer(long j);

    private native void nativeClearLogState();

    private native long nativeCreate(AudioPlayer audioPlayer, AudioCapturer audioCapturer, Context context, IntBuffer intBuffer, IntBuffer intBuffer2, String str, int i, boolean z, boolean z2, boolean z3, boolean z4);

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

    private native void nativeSetInnerRecordVolume(float f);

    private native void nativeSetInputStreamRuntimeParams(String str);

    private native void nativeSetParameter(TEBundle tEBundle);

    private native void nativeSetPulseGeneratorFrequency(int i);

    private native void nativeSetRecordingCallback(AudioSink audioSink);

    private native void nativeSetTimeSyncMode(int i);

    private native void nativeSetTuningName(Object obj);

    private native void nativeSetTuningType(int i, Object obj);

    public static native void nativeStartAudioRenderSink(long j);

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
        public final Handler a;
        public volatile boolean b;
        public volatile boolean c;

        @Override // com.bytedance.ieslivestreamsdk.audio.AudioSink
        public final void onNoData() {
        }

        @Override // com.bytedance.ieslivestreamsdk.tools.NativeObject
        public final void finalize() {
            release();
        }

        @Override // com.bytedance.ieslivestreamsdk.tools.NativeObject
        public final synchronized void release() {
            if (this.b) {
                return;
            }
            this.b = true;
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X.0OsG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioDeviceModule.nativeRenderSinkRelease(this.a.mNativeObj);
                        this.a.setNativeObj(0L);
                    }
                });
            } else {
                AudioDeviceModule.nativeRenderSinkRelease(this.mNativeObj);
                setNativeObj(0L);
            }
        }

        public final void LIZ(final long j) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X.0OsH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioDeviceModule.nativeRenderSinkSetQuirks(this.b.mNativeObj, j);
                    }
                });
            } else {
                AudioDeviceModule.nativeRenderSinkSetQuirks(this.mNativeObj, j);
            }
        }

        public AudioRenderSink(long j, Handler handler, boolean z) {
            setNativeObj(j);
            this.a = handler;
            this.c = z;
        }

        @Override // com.bytedance.ieslivestreamsdk.audio.AudioSink
        public final void onData(Buffer buffer, int i, int i2, int i3, long j) {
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

    public class NativeADMObserver extends NativeObject implements Observer, C0P8A {
        public Observer mObserver;

        @Override // X.C0P8A
        public void onAudioDeviceStatus(JSONArray jSONArray) {
        }

        @Override // com.bytedance.ieslivestreamsdk.tools.NativeObject
        public synchronized void release() {
            this.mObserver = null;
            super.release();
        }

        public void registerObserver(Observer observer) {
            this.mObserver = observer;
        }

        public void audioDeviceStatus(String str) {
            try {
                AVLog.d("AudioDeviceModule", O.C("AudioDeviceModule.java audioDeviceStatus, message is  ", str));
                JSONArray jSONArray = new JSONArray(str);
                Observer observer = this.mObserver;
                if (observer != null && (observer instanceof C0P8A)) {
                    ((C0P8A) observer).onAudioDeviceStatus(jSONArray);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.AudioDeviceModule$NativeADMObserver", "audioDeviceStatus", "java/lang/Exception", ProfileManager.VERSION);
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
                    Iterator<InterfaceC644060P7x> it = AudioDeviceModule.this.mRecordCallbackList.iterator();
                    while (it.hasNext()) {
                        it.next().onRecordingConfigChanged(recordItemLists);
                    }
                }
                recordItemLists.clear();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.AudioDeviceModule$NativeADMObserver", "recordCallBack", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public NativeADMObserver(Observer observer) {
            this.mObserver = observer;
        }

        @Override // com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule.Observer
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
                handler.postDelayed(new Runnable() { // from class: X.0P7r
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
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
        this.mHandler.post(new Runnable() { // from class: X.0P81
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.nativeEnableServerCfg();
            }
        });
    }

    public AudioRenderSink createRenderSink() {
        return new AudioRenderSink(nativeCreateRenderSink(0, false), this.mHandler, false);
    }

    public void pause() {
        this.mHandler.post(new Runnable() { // from class: X.0P83
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.nativeResumeStatus(false);
            }
        });
    }

    public void resume() {
        this.mHandler.post(new Runnable() { // from class: X.0P85
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.nativeResumeStatus(true);
            }
        });
    }

    public int startPlayer() {
        this.mHandler.post(new Runnable() { // from class: X.0P82
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.nativeStartPlayer();
            }
        });
        return 0;
    }

    public int stopPlayer() {
        this.mHandler.post(new Runnable() { // from class: X.0P7v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.mRelease) {
                    this.a.nativeStopPlayer();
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
        if (handler == null || !handler.post(new Runnable() { // from class: X.0P84
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.onAudioRouteChanged();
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
            this.mParam.LJIIIZ(tEBundleNativeGetParameter);
        }
        return tEBundleNativeGetParameter;
    }

    public synchronized AudioMixer getRenderMixer() {
        if (this.mAudioMixer == null) {
            final long jNativeGetRenderMixer = nativeGetRenderMixer();
            this.mAudioMixer = new AudioMixer(jNativeGetRenderMixer) { // from class: X.0OsD
                @Override // com.ss.avframework.mixer.Mixer
                public final void setOriginTrackIndex(int i) {
                }

                @Override // com.ss.avframework.mixer.Mixer
                public final boolean enable() {
                    return super.enable();
                }

                @Override // com.ss.avframework.mixer.Mixer
                public final void setEnable(boolean z) throws JSONException {
                    super.setEnable(z);
                    this.a.mObserver.onADMInfo(4, super.enable() ? 1 : 0, 0L);
                }
            };
        }
        return this.mAudioMixer;
    }

    public int startRecording() {
        AVLog.onLiveCoreAPI("startRecording", "");
        this.mHandler.post(new Runnable() { // from class: X.0P8D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioCapturer.AudioCaptureObserver audioCaptureObserver;
                C0P8B c0p8b = this.a.vendorAudioSupport;
                if (c0p8b != null) {
                    C0P8Q c0p8q = (C0P8Q) c0p8b;
                    c0p8q.getClass();
                    HnAudioClient hnAudioClient = new HnAudioClient(c0p8q.LIZJ, c0p8q);
                    c0p8q.LIZ = hnAudioClient;
                    hnAudioClient.initialize();
                    AVLog.ioi("HNAudioSupportImpl", "init");
                    ((C0P8Q) this.a.vendorAudioSupport).LIZ(true);
                    AVLog.onLiveCoreAPI("enableAdvanceRecording", "true");
                }
                int iNativeStartRecording = this.a.nativeStartRecording();
                if (iNativeStartRecording != 0 && (audioCaptureObserver = this.a.mCaptureObserver.get()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ADM start recording failed: ");
                    sb.append(iNativeStartRecording);
                    audioCaptureObserver.onAudioCaptureError(iNativeStartRecording, new Exception(StringBuilderCache.release(sb)));
                }
            }
        });
        return 0;
    }

    public int stopRecording() {
        AVLog.onLiveCoreAPI("stopRecording", "");
        this.mHandler.post(new Runnable() { // from class: X.0P8E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.mRelease) {
                    this.a.nativeStopRecording();
                }
                C0P8B c0p8b = this.a.vendorAudioSupport;
                if (c0p8b != null) {
                    ((C0P8Q) c0p8b).LIZ(false);
                    C0P8Q c0p8q = (C0P8Q) this.a.vendorAudioSupport;
                    HnAdvancedRecordClient hnAdvancedRecordClient = c0p8q.LIZIZ;
                    if (hnAdvancedRecordClient != null) {
                        hnAdvancedRecordClient.disableAdvancedRecord(c0p8q.LIZJ);
                        c0p8q.LIZIZ.destroy();
                        c0p8q.LIZIZ = null;
                    }
                    HnAudioClient hnAudioClient = c0p8q.LIZ;
                    if (hnAudioClient != null) {
                        hnAudioClient.destroy();
                        c0p8q.LIZ = null;
                    }
                    c0p8q.LIZLLL = false;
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
                    CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "checkUseCount", "java/lang/Throwable", ProfileManager.VERSION);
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
                Iterator<InterfaceC644060P7x> it = this.mRecordCallbackList.iterator();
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

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0WOL] */
    public void setupHeadsetListener() {
        if (this.mContext != null && this.mReceiver == null) {
            this.mReceiver = new BroadcastReceiver() { // from class: X.0WOL
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ(Intent intent) throws JSONException {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    String action = intent.getAction();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("action:");
                    sb.append(action);
                    AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
                    if (action.equals("android.intent.action.HEADSET_PLUG")) {
                        int intExtra = intent.getIntExtra("state", 0);
                        if (intExtra == 0) {
                            AudioDeviceModule audioDeviceModule = this.LIZ;
                            audioDeviceModule.mStatusHeadSetIsConnected = false;
                            audioDeviceModule.setHeadSetStat(false);
                        } else if (intExtra == 1) {
                            AudioDeviceModule audioDeviceModule2 = this.LIZ;
                            audioDeviceModule2.mStatusHeadSetIsConnected = true;
                            audioDeviceModule2.setHeadSetStat(true);
                        }
                    } else if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                        this.LIZ.updateBluetoothIndication(intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0));
                        AudioDeviceModule audioDeviceModule3 = this.LIZ;
                        audioDeviceModule3.setBluetoothStat(audioDeviceModule3.mStatusBluetoothIsConnected);
                    } else {
                        "android.media.AUDIO_BECOMING_NOISY".equals(action);
                    }
                    this.LIZ.audioRouteChanged();
                }
            };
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
                    CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "getReportJsonStats", "org/json/JSONException", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(e2, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "getReportJsonStats", "org/json/JSONException", ProfileManager.VERSION);
                    decRef();
                    return jSONObject;
                }
            }
            decRef();
            return jSONObject;
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "getReportJsonStats", "org/json/JSONException", ProfileManager.VERSION);
            decRef();
            return jSONObject;
        }
    }

    @Override // com.bytedance.ieslivestreamsdk.tools.NativeObject
    public synchronized void release() {
        C0WOL c0wol;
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
        boolean zPost = this.mHandler.post(new Runnable() { // from class: X.0P7p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.nativeRelease();
                this.a.setNativeObj(0L);
            }
        });
        Context context = this.mContext;
        if (context != null && (c0wol = this.mReceiver) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, c0wol);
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

    public void setDeviceLoopDelay(int i) {
        nativeSetDeviceLoopDelay(i);
    }

    public void setInnerRecordAudioRecord(float f) {
        nativeSetInnerRecordVolume(f);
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

    public void setTimeSyncMode(int i) {
        nativeSetTimeSyncMode(i);
    }

    public void setTuningName(String str) {
        nativeSetTuningName(str);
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
        this.mHandler.post(new Runnable() { // from class: X.0P86
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.b.enableEchoModeInternal(z);
            }
        });
    }

    public void enableHardwareEchoMode(final boolean z) {
        this.mHandler.post(new Runnable() { // from class: X.0P7y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.b.enableHardwareEchoModeInternal(z);
            }
        });
    }

    public void enableSoftwareEchoMode(final boolean z) {
        this.mHandler.post(new Runnable() { // from class: X.0P7z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.b.enableSoftwareEchoModeInternal(z);
            }
        });
    }

    public void setAudioInformationObserver(AudioInfoObserver audioInfoObserver) {
        C0P88 c0p88 = new C0P88(this, audioInfoObserver);
        this.mNativeADMAudioInfoObserver = c0p88;
        nativeRegisterAudioInfoObserver(c0p88);
    }

    public void switchToVoIP(final boolean z) {
        this.mHandler.post(new Runnable() { // from class: X.0P7h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioDeviceModule audioDeviceModule = this.b;
                audioDeviceModule.mHeadSetStatWithVoip = z;
                if ((audioDeviceModule.isHeadSet() || this.b.isBluetoothConnected()) && z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Head set stat ");
                    sb.append(this.b.isHeadSet());
                    sb.append(" bluetooth ");
                    sb.append(this.b.isBluetoothConnected());
                    sb.append(" and ignore switch to voip mode.");
                    AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
                    return;
                }
                this.b.nativeSwitchToVoIP(z);
            }
        });
    }

    private void changeToBluetooth(AudioManager audioManager) throws JSONException {
        try {
            audioManager.startBluetoothSco();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "changeToBluetooth", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            audioManager.setBluetoothScoOn(true);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "changeToBluetooth", "java/lang/Throwable", ProfileManager.VERSION);
        }
        setSpeakerphoneOn(false);
    }

    private void changeToHeadset(AudioManager audioManager) throws JSONException {
        try {
            audioManager.stopBluetoothSco();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "changeToHeadset", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            audioManager.setBluetoothScoOn(false);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "changeToHeadset", "java/lang/Throwable", ProfileManager.VERSION);
        }
        setSpeakerphoneOn(false);
    }

    private void changeToSpeaker(AudioManager audioManager) throws JSONException {
        try {
            audioManager.stopBluetoothSco();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "changeToSpeaker", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            audioManager.setBluetoothScoOn(false);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "changeToSpeaker", "java/lang/Throwable", ProfileManager.VERSION);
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
                handler.post(new Runnable() { // from class: X.0P80
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.b.enableBuiltInNsInternal(z);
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
            CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "initAudioRouteStatus", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void setSpeakerphoneOn(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("on", z);
            AVLog.onLiveCoreAPI("setSpeakerphoneOn", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "setSpeakerphoneOn", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioManager audioManager = sAudioManager;
        if (audioManager != null) {
            try {
                audioManager.setSpeakerphoneOn(z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "setSpeakerphoneOn", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "enableExternalSoundCard", "java/lang/Exception", ProfileManager.VERSION);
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

    public void registerAudioRecordingCallback(InterfaceC644060P7x interfaceC644060P7x) {
        if (Build.VERSION.SDK_INT >= 29) {
            synchronized (this.mRecordCallbackList) {
                if (interfaceC644060P7x != null) {
                    if (!this.mRecordCallbackList.contains(interfaceC644060P7x)) {
                        this.mRecordCallbackList.add(interfaceC644060P7x);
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
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "seausce3", "java/lang/Exception", ProfileManager.VERSION);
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
        this.mHandler.post(new Runnable() { // from class: X.0P7i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.b.setAecInHeadSetStatState(z);
                this.b.nativesetBluetoothState(z);
                if (z) {
                    AudioDeviceModule audioDeviceModule = this.b;
                    if (audioDeviceModule.mHeadSetStatWithVoip) {
                        audioDeviceModule.nativeSwitchToVoIP(false);
                        return;
                    }
                    return;
                }
                AudioDeviceModule audioDeviceModule2 = this.b;
                if (!audioDeviceModule2.mHeadSetStatWithVoip || audioDeviceModule2.isHeadSet()) {
                    return;
                }
                this.b.nativeSwitchToVoIP(true);
            }
        });
    }

    public void setExternalRecording(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setExternalRecording", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "setExternalRecording", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        nativeSetExternalRecording(z);
    }

    public void setHardwareEarMonitorVolume(final float f) {
        this.mEarMonitorVolume = f;
        Handler handler = this.mHandler;
        if (handler != null && ThreadMethodProxy.getLooperThread(handler.getLooper()) != ThreadMethodProxy.currentThread()) {
            this.mHandler.post(new Runnable() { // from class: X.0P7t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.nativeSetHardwareEarMonitorVolume(f);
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
        this.mHandler.post(new Runnable() { // from class: X.0P7m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.b.setAecInHeadSetStatState(z);
                if (z) {
                    AudioDeviceModule audioDeviceModule = this.b;
                    if (audioDeviceModule.mHeadSetStatWithVoip) {
                        audioDeviceModule.nativeSwitchToVoIP(false);
                        return;
                    }
                    return;
                }
                AudioDeviceModule audioDeviceModule2 = this.b;
                if (!audioDeviceModule2.mHeadSetStatWithVoip || audioDeviceModule2.isBluetoothConnected()) {
                    return;
                }
                this.b.nativeSwitchToVoIP(true);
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
            this.mHandler.post(new Runnable() { // from class: X.0P7q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AudioDeviceModule audioDeviceModule = this.b;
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
            this.mHandler.post(new Runnable() { // from class: X.0P7u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.nativeSetSoftwareEarMonitorVolume(f);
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
        this.mHandler.post(new Runnable() { // from class: X.0P7w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.b.mRelease) {
                    this.b.nativeEnableAudioPushStream(z);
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
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mute", z);
            AVLog.onLiveCoreAPI("setMicMute", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.AudioDeviceModule", "setMicMute", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMicMute(");
        sb.append(z);
        sb.append(")");
        AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
        Handler handler = this.mHandler;
        if (handler != null && ThreadMethodProxy.getLooperThread(handler.getLooper()) != ThreadMethodProxy.currentThread()) {
            this.mHandler.post(new Runnable() { // from class: X.0P7s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AudioDeviceModule audioDeviceModule = this.b;
                    audioDeviceModule.nativeMicVolume(audioDeviceModule.mMicVolume, z);
                }
            });
        } else {
            nativeMicVolume(this.mMicVolume, z);
        }
    }

    public void setParameter(TEBundle tEBundle) {
        if (tEBundle == null) {
            return;
        }
        nativeSetParameter(tEBundle);
        if (!tEBundle.LIZ("adm_ns_type")) {
            synchronized (this.mParam) {
                this.mParam.LJIIIZ(tEBundle);
            }
        }
        if (tEBundle.LIZ("enable_ns_work_thread")) {
            this.mEnableNsInWorkThread = tEBundle.LIZIZ("enable_ns_work_thread");
        }
        if (tEBundle.LIZ("SamiDiagnosisSwitchSampleFreq")) {
            this.mDiagnosisSwitchFreq = tEBundle.LIZLLL("SamiDiagnosisSwitchSampleFreq");
        }
        if (tEBundle.LIZ("enableStereoProcess")) {
            this.mEnableStereoProcess = tEBundle.LIZIZ("enableStereoProcess");
        }
    }

    public void unRegisterAudioRecordingCallback(InterfaceC644060P7x interfaceC644060P7x) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        synchronized (this.mRecordCallbackList) {
            if (interfaceC644060P7x != null) {
                if (this.mRecordCallbackList.contains(interfaceC644060P7x)) {
                    this.mRecordCallbackList.remove(interfaceC644060P7x);
                }
            }
        }
    }

    public AudioDeviceModule(C627080Obv c627080Obv) {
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
        this.mEnableAudioSinkStartOpt = false;
        IntBuffer intBufferAsIntBuffer = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder()).asIntBuffer();
        intBufferAsIntBuffer.put(c627080Obv.LIZLLL);
        intBufferAsIntBuffer.position(0);
        IntBuffer intBufferAsIntBuffer2 = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder()).asIntBuffer();
        intBufferAsIntBuffer2.put(c627080Obv.LJ);
        intBufferAsIntBuffer2.position(0);
        setNativeObj(nativeCreate(null, null, c627080Obv.LIZIZ, intBufferAsIntBuffer, intBufferAsIntBuffer2, c627080Obv.LJFF, c627080Obv.LJI, c627080Obv.LJ == 1 ? c627080Obv.LJIIIIZZ : c627080Obv.LJII, c627080Obv.LJIIIZ, c627080Obv.LJIIJ, DeprecatedLogReportHelper.disableAudioLog()));
        boolean z = c627080Obv.LJIIJJI;
        if (z) {
            nativeSetEnableLSBundleCrashFix(z);
        }
        this.audioFocusChangedCallBackInfo = new AudioFocusChangedCallBackInfo();
        this.mHandler = c627080Obv.LIZJ;
        this.mContext = c627080Obv.LIZIZ;
        this.mAdmType = intBufferAsIntBuffer.get();
        this.mAdmSubType = intBufferAsIntBuffer2.get();
        this.mAdmABConfig = c627080Obv.LJFF;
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
        if (this.mAdmType != 1 && (context2 = c627080Obv.LIZIZ) != null) {
            audioManager = (AudioManager) context2.getSystemService("audio");
        } else {
            audioManager = null;
        }
        sAudioManager = audioManager;
        if (audioManager != null) {
            initAudioRouteStatus(audioManager);
        }
        NativeADMObserver nativeADMObserver = new NativeADMObserver(c627080Obv.LIZ);
        this.mObserver = nativeADMObserver;
        nativeRegisterObserver(nativeADMObserver);
        updateOriginTrackIndex(-10);
        if (c627080Obv.LJIIL && (context = c627080Obv.LIZIZ) != null) {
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
            this.vendorAudioSupport = type == VendorAudioSupportFactory.Type.HR ? new C0P8Q(context) : null;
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
        C627080Obv c627080Obv = new C627080Obv();
        c627080Obv.LIZ = observer;
        c627080Obv.LIZIZ = context;
        c627080Obv.LIZJ = handler;
        c627080Obv.LIZLLL = i;
        this(c627080Obv);
    }

    public void pushOuterAudioFarend(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        nativePushOuterAudioFarend(byteBuffer, i, i2, i3, j);
    }
}
