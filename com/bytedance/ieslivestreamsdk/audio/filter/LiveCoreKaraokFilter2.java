package com.bytedance.ieslivestreamsdk.audio.filter;

import X.C0OZP;
import X.C0P8J;
import X.InterfaceC627600Ocl;
import X.InterfaceC631580OjB;
import X.RunnableC643940P7l;
import X.RunnableC643960P7n;
import X.RunnableC643970P7o;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.bytedance.ieslivestreamsdk.audio.AudioKaraokeWrapper;
import com.bytedance.ieslivestreamsdk.audio.filter.LiveCoreKaraokFilter2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.effect.AudioDrivePicture;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.KtvMidiData;
import com.ss.avframework.livestreamv2.utils.DeprecatedLogReportHelper;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.xiaomi.push.BuildConfig;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveCoreKaraokFilter2 extends IAudioFilterManager implements InterfaceC631580OjB {
    public static boolean nativeLoaded;
    public final boolean asyncReportError;
    public boolean enableAudioFading;
    public final int enableAutoVolume;
    public final boolean enableFFmpegAvframeReused;
    public final boolean enablePitchShift;
    public AudioDeviceModule mAudioDeviceModule;
    public AudioDrivePicture mAudioDrivePicture;
    public int mAudioFadingInCurve;
    public int mAudioFadingOutCurve;
    public AudioKaraokeWrapper mAudioKaraokeWrapper;
    public AudioDeviceModule.AudioRenderSink mAudioRenderSink;
    public IAudioStrangeVoice mAudioStrangeVoice;
    public String mBGMFile;
    public int mChannel;
    public boolean mEnableKtvAccurateProgressFromVpaas;
    public boolean mEnablePulseGeneratorFilterFromVpaas;
    public final Handler mHandler;
    public boolean mIsEnableByteAudioFilterOptimize;
    public InterfaceC627600Ocl mKaraokeMovie;
    public final boolean mMixBgmWithQuirk;
    public boolean mNeedPlayOrigin;
    public boolean mNeedReceiver;
    public AudioDeviceModule.AudioRenderSink mOriginAudioRenderSink;
    public String mOriginMusicFile;
    public double mPitchShift;
    public final C0P8J mRegulator;
    public int mSampleHz;
    public long mStartTimeMs;
    public AudioDeviceModule.AudioRenderSink mStrangeVoiceRenderSink;
    public TEBundle mStreamInfo;
    public long mTotalDurationMs;
    public boolean mUpdatePitchShift;
    public final String TAG = "LiveCoreKaraokFilter2";
    public final int BGM_RENDER_SINK = 2;
    public int mAudioFadingInDuration = 1000;
    public int mAudioFadingOutDuration = 1000;
    public Object mFence = new Object();
    public boolean mNeedOrigin = true;
    public boolean mNeedMixer = false;
    public boolean mLoopPlayer = true;
    public float mBGMAGC = 0.75f;
    public float mVoiceEq = 0.75f;
    public float mEarMonitorVolume = 0.75f;
    public float mSoftwareEarMonitorVolume = 0.75f;
    public float mVoice = 0.75f;
    public AudioEffectProcessor.Callback mCallback = null;
    public boolean mNeedReportEnd = false;
    public boolean mPause = false;
    public com.bytedance.ieslivestreamsdk.audio.TEBundle mStreamInfoNew = new com.bytedance.ieslivestreamsdk.audio.TEBundle();
    public boolean mAecStatus = false;
    public long mRenderCounts = 0;
    public boolean mNeedReportStart = false;
    public boolean mStatusException = false;
    public boolean mIsChorusMode = false;
    public boolean mEnableKtvAccurateProgress = false;
    public final AtomicLong mProgressMs = new AtomicLong(0);
    public boolean mEnablePulseGeneratorFilter = false;
    public int mPluseFilterIndex = 0;
    public final AtomicLong mLastUpdatedProgressMs = new AtomicLong(0);

    private boolean isAdmByteAudio() {
        return true;
    }

    private native void nativeAudioDrivePicturePause(boolean z);

    private native void nativeAudioDrivePictureStart(AudioDeviceModule.AudioRenderSink audioRenderSink, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2);

    private native void nativeAudioDrivePictureStop();

    private native void nativeAudioStrangeVoiceEnable(boolean z);

    private native void nativeAudioStrangeVoiceEnablePlayerMode(boolean z);

    private native void nativeAudioStrangeVoiceInit(AudioDeviceModule.AudioRenderSink audioRenderSink);

    private native void nativeBGMPause(boolean z);

    private native long nativeCreate(AudioDeviceModule audioDeviceModule, AudioDeviceModule.AudioRenderSink audioRenderSink);

    private native void nativeEnableAutoVolume(boolean z);

    private native void nativeGetStreamInfo(com.bytedance.ieslivestreamsdk.audio.TEBundle tEBundle);

    private native void nativeInitAudioDrivePicture();

    private native void nativeRelease();

    private native void nativeSeek(long j);

    private native void nativeSetAudioEffectProcessor(long j);

    private native void nativeSetAudioKaraokWrapper(AudioKaraokeWrapper audioKaraokeWrapper);

    private native void nativeSetAuxThreadPriority(int i);

    private native void nativeSetBGMMusic(String str, String str2, long j);

    private native void nativeSetEnable(boolean z);

    private native void nativeSetLoopEnable(boolean z);

    private native void nativeSetOriginEnable(boolean z);

    private native void nativeSetPitchShift(double d);

    private native void nativeSetPlayOriginEnable(boolean z);

    private native void nativeSetPlayOriginRenderSink(AudioDeviceModule.AudioRenderSink audioRenderSink);

    private native void nativeSetVoiceAccompanySourceLufs(float f);

    private native void nativeSetVoiceAccompanySourcePeak(float f);

    private native void nativeSetVoiceAccompanyTargetLufs(float f);

    private native void nativeSingCoreMutexLock();

    private native void nativeSingCoreMutexUnLock();

    private native void nativeUpdateAudioDrivePicture(boolean z, boolean z2, boolean z3, boolean z4);

    private native void nativeUpdateAudioDrivePicture2(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2);

    @Override // X.InterfaceC631580OjB
    public void initAudioDrivePicture() {
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public boolean isDummy() {
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public String name() {
        return "LiveCoreKaraokFilter2";
    }

    public void onPause() {
    }

    public void onResume() {
    }

    @Override // com.ss.avframework.engine.AudioProcessor
    public Buffer process(Buffer buffer, int i, int i2, int i3, long j) {
        return buffer;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str, long j) {
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setDRCEnable(boolean z) {
    }

    public void setKaraokeMovieMode(InterfaceC627600Ocl interfaceC627600Ocl) {
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setMusicPitch(int i) {
    }

    private boolean supportPitchShift() {
        return this.enablePitchShift;
    }

    @Override // X.InterfaceC631580OjB
    public void stopAudioDrivePicture() {
        nativeAudioDrivePictureStop();
    }

    public void OnBGMStop() {
        AudioEffectProcessor.Callback callback = this.mCallback;
        if (callback != null) {
            callback.stop();
        }
    }

    private boolean supportAutoVolume() {
        int i = this.enableAutoVolume;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public double getPitchShift() {
        if (!supportPitchShift()) {
            return 0.0d;
        }
        return this.mPitchShift;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public TEBundle getStreamInfo() {
        TEBundle tEBundle = this.mStreamInfo;
        if (tEBundle != null) {
            return tEBundle.copy();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void initEarMonitor() {
        AVLog.onLiveCoreAPI("initEarMonitor", "");
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            audioDeviceModule.nativeInitEarMonitor();
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public boolean isSupportHardWareEarMonitor() {
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            return audioDeviceModule.nativeIsSupportHardwareEarMonitor();
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public boolean isSupportSoftWareEarMonitor() {
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            return audioDeviceModule.nativeIsSupportSoftwareEarMonitor();
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void pause() {
        AVLog.onLiveCoreAPI("pause", "");
        this.mPause = true;
        nativeBGMPause(true);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void resume() {
        AVLog.onLiveCoreAPI("resume", "");
        this.mPause = false;
        nativeBGMPause(false);
    }

    private void releaseScoringModule() {
        nativeSingCoreMutexLock();
        AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
        if (audioKaraokeWrapper != null) {
            audioKaraokeWrapper.release();
            this.mAudioKaraokeWrapper = null;
            nativeSetAudioKaraokWrapper(null);
        }
        nativeSingCoreMutexUnLock();
    }

    public void OnBGMStart() {
        if (this.mCallback != null) {
            this.mProgressMs.set(0L);
            this.mCallback.start();
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public long getProgressInMs() {
        long jNativeGetPlayDelayInMs;
        AudioDeviceModule.AudioRenderSink audioRenderSink;
        long j = this.mProgressMs.get();
        if (this.mEnableKtvAccurateProgress && (audioRenderSink = this.mAudioRenderSink) != null) {
            jNativeGetPlayDelayInMs = AudioDeviceModule.nativeGetPlayDelayInMs(audioRenderSink.mNativeObj);
        } else {
            jNativeGetPlayDelayInMs = 0;
        }
        long j2 = j - jNativeGetPlayDelayInMs;
        if (j2 <= 0) {
            return 0L;
        }
        return j2;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public IAudioStrangeVoice getAudioStrangeVoice() {
        String string;
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (this.mAudioStrangeVoice == null) {
            if (this.mIsEnableByteAudioFilterOptimize) {
                this.mStrangeVoiceRenderSink = audioDeviceModule.createRenderSink(this.mSampleHz, this.mChannel);
            } else {
                this.mStrangeVoiceRenderSink = audioDeviceModule.createRenderSinkV2();
            }
            final AudioDeviceModule.AudioRenderSink audioRenderSink = this.mStrangeVoiceRenderSink;
            this.mAudioStrangeVoice = new IAudioStrangeVoice(this, audioRenderSink) { // from class: X.0OjC
                public final InterfaceC631580OjB LIZ;

                @Override // com.ss.avframework.effect.IAudioStrangeVoice
                public final Buffer process(Buffer buffer, int i, int i2, int i3, long j) {
                    return buffer;
                }

                @Override // com.ss.avframework.effect.IAudioStrangeVoice
                public final int setAudioStrangeResource(String str) {
                    return -1;
                }

                @Override // com.ss.avframework.effect.IAudioStrangeVoice
                public final void release() {
                    super.release();
                }

                @Override // com.ss.avframework.effect.IAudioStrangeVoice
                public final void setEnable(boolean z) {
                    super.setEnable(z);
                    InterfaceC631580OjB interfaceC631580OjB = this.LIZ;
                    if (interfaceC631580OjB != null) {
                        interfaceC631580OjB.enableAudioStrangeVoice(z);
                    }
                }

                {
                    this.LIZ = this;
                    if (this != null) {
                        this.initAudioStrangeVoice(audioRenderSink);
                    }
                }

                @Override // com.ss.avframework.effect.IAudioStrangeVoice
                public final void enablePlayerMode(boolean z, boolean z2) {
                    InterfaceC631580OjB interfaceC631580OjB = this.LIZ;
                    if (interfaceC631580OjB != null) {
                        interfaceC631580OjB.enableAudioStrangPlayerMode(this.mIsPlayerMode);
                    }
                }
            };
            if (!audioDeviceModule.isPlayer()) {
                audioDeviceModule.startPlayer();
            }
        }
        IAudioStrangeVoice iAudioStrangeVoice = this.mAudioStrangeVoice;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Have audio strange voice ");
        if (iAudioStrangeVoice != null) {
            string = iAudioStrangeVoice.toString();
        } else {
            string = "false";
        }
        sb.append(string);
        AVLog.iod("LiveCoreKaraokFilter2", StringBuilderCache.release(sb));
        return this.mAudioStrangeVoice;
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        AVLog.onLiveCoreAPI(BuildConfig.BUILD_TYPE, "");
        AVLog.iod("LiveCoreKaraokFilter2", "release karaoke.");
        setEnable(false);
        this.mNeedReceiver = false;
        nativeRelease();
        IAudioStrangeVoice iAudioStrangeVoice = this.mAudioStrangeVoice;
        if (iAudioStrangeVoice != null) {
            iAudioStrangeVoice.release();
            this.mAudioStrangeVoice = null;
        }
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null) {
            audioRenderSink.release();
            this.mAudioRenderSink = null;
        }
        this.mAudioDeviceModule = null;
        releaseScoringModule();
        TEBundle tEBundle = this.mStreamInfo;
        if (tEBundle != null) {
            tEBundle.release();
            this.mStreamInfo = null;
        }
        super.release();
    }

    @Override // X.InterfaceC631580OjB
    public void enableAudioStrangPlayerMode(boolean z) {
        nativeAudioStrangeVoiceEnablePlayerMode(z);
    }

    @Override // X.InterfaceC631580OjB
    public void enableAudioStrangeVoice(boolean z) {
        nativeAudioStrangeVoiceEnable(z);
    }

    @Override // X.InterfaceC631580OjB
    public void initAudioStrangeVoice(AudioDeviceModule.AudioRenderSink audioRenderSink) {
        nativeAudioStrangeVoiceInit(audioRenderSink);
    }

    @Override // X.InterfaceC631580OjB
    public void pauseAudioDrivePicture(boolean z) {
        nativeAudioDrivePicturePause(z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setChorusMode(boolean z) {
        this.mIsChorusMode = z;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setLoopEnable(boolean z) {
        nativeSetLoopEnable(z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setNativeAudioEffectProcessorPointer(long j) {
        nativeSetAudioEffectProcessor(j);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMProgressListener(AudioEffectProcessor.Callback callback) {
        DeprecatedLogReportHelper.onSetBGMProgressListener(callback);
        this.mCallback = callback;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setEnableAudioFading(boolean z) {
        DeprecatedLogReportHelper.onSetEnableAudioFading("LiveCoreKaraokFilter2", z);
        this.enableAudioFading = z;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setOriginEnable(boolean z) {
        this.mNeedOrigin = z;
        nativeSetOriginEnable(z);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void getScoreInfo(double[] dArr) {
        nativeSingCoreMutexLock();
        AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
        if (audioKaraokeWrapper != null) {
            audioKaraokeWrapper.LIZIZ(dArr);
        }
        nativeSingCoreMutexUnLock();
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str) {
        setBGMMusic(str, (String) null);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMPushVolume(float f) {
        DeprecatedLogReportHelper.onSetBGMPushVolume(f);
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null) {
            AudioDeviceModule.nativeRenderSinkSetPushVolume(audioRenderSink.mNativeObj, f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setHardwareEarMonitorVolume(float f) {
        DeprecatedLogReportHelper.onSetHardwareEarMonitorVolume(f);
        this.mEarMonitorVolume = f;
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            audioDeviceModule.setHardwareEarMonitorVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setSoftwareEarMonitorVolume(float f) {
        DeprecatedLogReportHelper.onSoftwareEarMonitorVolume(f);
        this.mSoftwareEarMonitorVolume = f;
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            audioDeviceModule.setSoftwareEarMonitorVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setVoiceVolume(float f) {
        DeprecatedLogReportHelper.onSetVoiceVolume(f);
        this.mVoice = f;
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            audioDeviceModule.setMicVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMPlayerVolume(float f) {
        DeprecatedLogReportHelper.onSetBGMPlayerVolume(f);
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null) {
            AudioDeviceModule.nativeRenderSinkSetPlayerVolume(audioRenderSink.mNativeObj, f);
        }
        AudioDeviceModule.AudioRenderSink audioRenderSink2 = this.mOriginAudioRenderSink;
        if (audioRenderSink2 != null) {
            AudioDeviceModule.nativeRenderSinkSetPlayerVolume(audioRenderSink2.mNativeObj, f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMVolume(float f) {
        DeprecatedLogReportHelper.onSetBGMVolume(f);
        this.mBGMAGC = f;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null) {
            Handler handler = audioRenderSink.a;
            if (handler != null) {
                handler.post(new RunnableC643940P7l(audioRenderSink, f));
            } else {
                AudioDeviceModule.nativeRenderSinkSetVolume(audioRenderSink.mNativeObj, f);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setTranspose(int i) {
        nativeSingCoreMutexLock();
        AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
        if (audioKaraokeWrapper != null) {
            audioKaraokeWrapper.nativeSetTranspose(i, DeprecatedLogReportHelper.disableLog());
        }
        nativeSingCoreMutexUnLock();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceTargetLufs(float f) {
        DeprecatedLogReportHelper.onSetVoiceTargetLufs("LiveCoreKaraokFilter2", f);
        if (isAdmByteAudio() && this.enableAutoVolume == 2) {
            AVLog.ioi("LiveCoreKaraokFilter2", "ByteAudio not support setVoiceTargetLufs");
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void enablePulseGeneratorFilter(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            jSONObject.put("vpaas_enable", this.mEnablePulseGeneratorFilterFromVpaas);
            AVLog.onLiveCoreAPI("enablePulseGeneratorFilter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "enablePulseGeneratorFilter", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!this.mEnablePulseGeneratorFilterFromVpaas) {
            return;
        }
        this.mEnablePulseGeneratorFilter = z;
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            audioDeviceModule.enablePulseGeneratorFilter(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void seek(long j) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timeMs", j);
            AVLog.onLiveCoreAPI("seek", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "see", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        long j2 = this.mTotalDurationMs;
        long j3 = 0;
        if (j > j2 && j2 > 0) {
            j = j2;
        }
        if (j >= 0) {
            j3 = j;
        }
        nativeSeek(j3);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void seekLyricPos(double d) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("newPosInMs", d);
            AVLog.onLiveCoreAPI("seekLyricPos", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "seelyrpos1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        nativeSingCoreMutexLock();
        AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
        if (audioKaraokeWrapper != null) {
            audioKaraokeWrapper.nativeSeekLyricPos(d);
        }
        nativeSingCoreMutexUnLock();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setDeviceLoopDelay(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceLoopDelay", i);
            AVLog.onLiveCoreAPI("setDeviceLoopDelay", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "setDeviceLoopDelay", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            audioDeviceModule.setDeviceLoopDelay(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setMixerEnable(boolean z) {
        long j;
        DeprecatedLogReportHelper.onSetMixerEnable("LiveCoreKaraokFilter2", this.mNeedMixer, z);
        this.mNeedMixer = z;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null && this.mMixBgmWithQuirk) {
            if (!this.mIsChorusMode) {
                if (z) {
                    j = 1;
                } else {
                    j = 0;
                }
                audioRenderSink.LIZ(j);
                return;
            }
            setOnlyMixWithRTC(true);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setPitchShift(double d) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pitch", d);
            AVLog.onLiveCoreAPI("setPitchShift", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "sepit3shi1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!supportPitchShift()) {
            return;
        }
        this.mPitchShift = d;
        nativeSetPitchShift(d);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setPulseGeneratorFrequency(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("frequency", i);
            AVLog.onLiveCoreAPI("setPulseGeneratorFrequency", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "setPulseGeneratorFrequency", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            audioDeviceModule.setPulseGeneratorFrequency(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setTuningParams(final String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("json", str);
            AVLog.onLiveCoreAPI("setTuningParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "setunp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        final AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            this.mHandler.post(new Runnable() { // from class: X.0P89
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    audioDeviceModule.setTuningType(0, str);
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceAccompanySourceLufs(float f) {
        DeprecatedLogReportHelper.onSetVoiceAccompanySourceLufs("LiveCoreKaraokFilter2", f);
        if (!supportAutoVolume()) {
            AVLog.ioi("LiveCoreKaraokFilter2", "AutoVolume is disabled");
            return;
        }
        if (isAdmByteAudio() && this.enableAutoVolume == 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ByteAudio setVoiceAccompanySourceLufs:");
            sb.append(f);
            AVLog.ioi("LiveCoreKaraokFilter2", StringBuilderCache.release(sb));
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                AudioDeviceModule.nativeSetAudioLoudNormParam(audioRenderSink.mNativeObj, f);
                return;
            }
            return;
        }
        nativeSetVoiceAccompanySourceLufs(f);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceAccompanySourcePeak(float f) {
        DeprecatedLogReportHelper.onSetVoiceAccompanySourcePeak("LiveCoreKaraokFilter2", f);
        if (!supportAutoVolume()) {
            AVLog.ioi("LiveCoreKaraokFilter2", "AutoVolume is disabled");
        } else if (isAdmByteAudio() && this.enableAutoVolume == 2) {
            AVLog.ioi("LiveCoreKaraokFilter2", "ByteAudio not support setVoiceAccompanySourcePeak");
        } else {
            nativeSetVoiceAccompanySourcePeak(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceAccompanyTargetLufs(float f) {
        DeprecatedLogReportHelper.onSetVoiceAccompanyTargetLufs("LiveCoreKaraokFilter2", f);
        if (!supportAutoVolume()) {
            AVLog.ioi("LiveCoreKaraokFilter2", "AutoVolume is disabled");
        } else if (isAdmByteAudio() && this.enableAutoVolume == 2) {
            AVLog.ioi("LiveCoreKaraokFilter2", "ByteAudio not support setVoiceAccompanyTargetLufs");
        } else {
            nativeSetVoiceAccompanyTargetLufs(f);
        }
    }

    public static List<KtvMidiData> getMidiDrawingData(String str) {
        if (!nativeLoaded) {
            nativeLoaded = true;
            MediaEngineFactory.loadLibrary();
        }
        if (str == null) {
            return Collections.emptyList();
        }
        int[] iArr = new int[1];
        int[] iArrNativeGetMidiDrawingData = AudioKaraokeWrapper.nativeGetMidiDrawingData(str, iArr);
        if (iArrNativeGetMidiDrawingData == null) {
            return Collections.emptyList();
        }
        int i = iArr[0] / 4;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 4;
            int i4 = i3 + 1;
            int i5 = iArrNativeGetMidiDrawingData[i3];
            int i6 = i4 + 1;
            arrayList.add(new KtvMidiData(i5, iArrNativeGetMidiDrawingData[i4], iArrNativeGetMidiDrawingData[i6], iArrNativeGetMidiDrawingData[i6 + 1]));
        }
        return arrayList;
    }

    public void OnBGMProgress(long j) {
        boolean z;
        if (this.mEnableKtvAccurateProgress) {
            this.mProgressMs.set(j);
        }
        AudioEffectProcessor.Callback callback = this.mCallback;
        if (callback != null) {
            callback.onProgress(j);
        }
        if (this.mEnablePulseGeneratorFilter && this.mAudioDeviceModule != null && this.mHandler != null) {
            if (this.mPluseFilterIndex % 100 != 0 && Math.abs(this.mLastUpdatedProgressMs.get() - this.mProgressMs.get()) <= 100) {
                z = false;
            } else {
                z = true;
            }
            this.mLastUpdatedProgressMs.set(this.mProgressMs.get());
            this.mPluseFilterIndex++;
            if (z) {
                this.mHandler.post(new Runnable() { // from class: X.0P8G
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveCoreKaraokFilter2 liveCoreKaraokFilter2 = this.a;
                        AudioDeviceModule audioDeviceModule = liveCoreKaraokFilter2.mAudioDeviceModule;
                        if (audioDeviceModule != null) {
                            audioDeviceModule.setBGMPlayPosition((int) liveCoreKaraokFilter2.getProgressInMs());
                        }
                    }
                });
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void enableKtvAccurateProgress(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable:");
        sb.append(z);
        sb.append(" enableFromBuiler:");
        sb.append(this.mEnableKtvAccurateProgressFromVpaas);
        AVLog.onLiveCoreAPI("enableKtvAccurateProgress", StringBuilderCache.release(sb));
        if (this.mEnableKtvAccurateProgress == z) {
            return;
        }
        if (this.mEnableKtvAccurateProgressFromVpaas && z) {
            this.mEnableKtvAccurateProgress = true;
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                AudioDeviceModule.nativeEnableProgressAsTimestamp(audioRenderSink.mNativeObj, true);
                return;
            }
            return;
        }
        this.mEnableKtvAccurateProgress = false;
        AudioDeviceModule.AudioRenderSink audioRenderSink2 = this.mAudioRenderSink;
        if (audioRenderSink2 == null) {
            return;
        }
        AudioDeviceModule.nativeEnableProgressAsTimestamp(audioRenderSink2.mNativeObj, false);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setEchoMode(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setEchoMode", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "seechmod1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (z) {
            setHardwareEarMonitorVolume(this.mEarMonitorVolume);
            AVLog.logKibana(4, "LiveCoreKaraokFilter2", "EnableEarMonitoring, volume = " + this.mEarMonitorVolume, null);
        }
        if (audioDeviceModule != null) {
            audioDeviceModule.enableEchoMode(z);
        }
        AVLog.iod("LiveCoreKaraokFilter2", "setEchoMode " + z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setEnable(boolean z) {
        DeprecatedLogReportHelper.onSetEnable(z);
        super.setEnable(z);
        if (z) {
            setVoiceVolume(this.mVoice);
            AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
            if (audioDeviceModule != null && !audioDeviceModule.isPlayer()) {
                this.mHandler.post(new Runnable() { // from class: X.0P8F
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioDeviceModule audioDeviceModule2 = this.a.mAudioDeviceModule;
                        if (audioDeviceModule2 != null && !audioDeviceModule2.isPlayer()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("startPlayer adm ");
                            sb.append(audioDeviceModule2);
                            AVLog.iod("LiveCoreKaraokFilter2", StringBuilderCache.release(sb));
                            audioDeviceModule2.startPlayer();
                        }
                    }
                });
            }
        } else {
            AudioDeviceModule audioDeviceModule2 = this.mAudioDeviceModule;
            if (audioDeviceModule2 != null) {
                audioDeviceModule2.setMicVolume(1.0f);
            }
        }
        nativeSetEnable(z);
        AVLog.iod("LiveCoreKaraokFilter2", "setEnable " + z + " adm " + this.mAudioDeviceModule + " voice " + this.mVoice);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setHardwareEchoMode(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setHardwareEchoMode", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "seharechmod1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (z) {
            setHardwareEarMonitorVolume(this.mEarMonitorVolume);
            AVLog.logKibana(4, "LiveCoreKaraokFilter2", "EnableHardwareEarMonitoring, volume = " + this.mEarMonitorVolume, null);
        }
        if (audioDeviceModule != null) {
            audioDeviceModule.enableHardwareEchoMode(z);
        }
        AVLog.iod("LiveCoreKaraokFilter2", "setHardwareEchoMode " + z);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setOnlyMixWithRTC(boolean z) throws JSONException {
        long j;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("flag", z);
            AVLog.onLiveCoreAPI("setOnlyMixWithRTC", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "seonlmixwrtc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.iod("LiveCoreKaraokFilter2", " setOnlyMixWithMic: flag = " + z);
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null && this.mNeedMixer) {
            if (z) {
                j = 4;
            } else {
                j = 1;
            }
            audioRenderSink.LIZ(j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setSoftwareEchoMode(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setSoftwareEchoMode", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "sesof1echmod1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (z) {
            setSoftwareEarMonitorVolume(this.mEarMonitorVolume);
            AVLog.logKibana(4, "LiveCoreKaraokFilter2", "EnableSoftwareEarMonitoring, volume = " + this.mEarMonitorVolume, null);
        }
        if (audioDeviceModule != null) {
            audioDeviceModule.enableSoftwareEchoMode(z);
        }
        AVLog.iod("LiveCoreKaraokFilter2", "setSoftwareEchoMode " + z);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setPlayOriginEnable(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setPlayOriginEnable", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "seploriena", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (z) {
            if (this.mOriginAudioRenderSink == null) {
                AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSinkV2 = this.mAudioDeviceModule.createRenderSinkV2();
                this.mOriginAudioRenderSink = audioRenderSinkCreateRenderSinkV2;
                nativeSetPlayOriginRenderSink(audioRenderSinkCreateRenderSinkV2);
            }
            this.mOriginAudioRenderSink.LIZ(0L);
            AudioDeviceModule.nativeRenderSinkEnablePlayback(this.mOriginAudioRenderSink.mNativeObj, true);
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mOriginAudioRenderSink;
            if (audioRenderSink.c) {
                Handler handler = audioRenderSink.a;
                if (handler != null) {
                    handler.post(new RunnableC643960P7n(audioRenderSink));
                } else {
                    AudioDeviceModule.nativeStartAudioRenderSink(audioRenderSink.mNativeObj);
                }
            }
            this.mAudioRenderSink.LIZ(1L);
            AudioDeviceModule.nativeRenderSinkEnablePlayback(this.mAudioRenderSink.mNativeObj, false);
        } else {
            AudioDeviceModule.AudioRenderSink audioRenderSink2 = this.mOriginAudioRenderSink;
            if (audioRenderSink2 != null) {
                AudioDeviceModule.nativeRenderSinkEnablePlayback(audioRenderSink2.mNativeObj, false);
                AudioDeviceModule.AudioRenderSink audioRenderSink3 = this.mOriginAudioRenderSink;
                if (audioRenderSink3.c) {
                    Handler handler2 = audioRenderSink3.a;
                    if (handler2 != null) {
                        handler2.post(new RunnableC643970P7o(audioRenderSink3));
                    } else {
                        AudioDeviceModule.nativeStopAudioRenderSink(audioRenderSink3.mNativeObj);
                    }
                }
            }
            AudioDeviceModule.nativeRenderSinkEnablePlayback(this.mAudioRenderSink.mNativeObj, true);
        }
        this.mNeedPlayOrigin = z;
        nativeSetPlayOriginEnable(z);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str, String str2) {
        setBGMMusic(str, str2, 0L);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setTuningParams(final String str, final String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("json", str);
            jSONObject.put("name", str2);
            AVLog.onLiveCoreAPI("setTuningParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.fi.LiveCoreKaraokFilter2", "setunp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        final AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            this.mHandler.post(new Runnable() { // from class: X.0P87
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    audioDeviceModule.setTuningType(0, str);
                    audioDeviceModule.setTuningName(str2);
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTuningParams name:");
        sb.append(str2);
        AVLog.iod("LiveCoreKaraokFilter2", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public int setScoringSources(String str, String str2, double d) {
        DeprecatedLogReportHelper.onKaraokeSetScoringSources(str, str2, d);
        AudioKaraokeWrapper audioKaraokeWrapperLIZ = AudioKaraokeWrapper.LIZ(this.mSampleHz, this.mChannel, str, str2);
        if (audioKaraokeWrapperLIZ != null) {
            audioKaraokeWrapperLIZ.nativeSeekLyricPos(d);
            nativeSingCoreMutexLock();
            AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
            if (audioKaraokeWrapper != null) {
                audioKaraokeWrapper.release();
            }
            this.mAudioKaraokeWrapper = audioKaraokeWrapperLIZ;
            nativeSetAudioKaraokWrapper(audioKaraokeWrapperLIZ);
            nativeSingCoreMutexUnLock();
            return 0;
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str, String str2, long j) {
        DeprecatedLogReportHelper.onSetBGMMusic(str, str2, j);
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        this.mBGMFile = str;
        this.mOriginMusicFile = str2;
        this.mStartTimeMs = j;
        this.mNeedReceiver = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBGMFile ");
        sb.append(str);
        sb.append(" origin ");
        sb.append(str2);
        sb.append(" startms: ");
        sb.append(j);
        sb.append(", mNeedReceiver: ");
        sb.append(this.mNeedReceiver);
        AVLog.iod("LiveCoreKaraokFilter2", StringBuilderCache.release(sb));
        nativeSetBGMMusic(str, str2, j);
        nativeSetOriginEnable(this.mNeedOrigin);
        TEBundle tEBundle = this.mStreamInfo;
        if (tEBundle != null) {
            tEBundle.clear();
        } else {
            this.mStreamInfo = new TEBundle();
        }
        nativeGetStreamInfo(this.mStreamInfoNew);
        this.mStreamInfo.setInt("audio_sample", this.mStreamInfoNew.LIZJ("audio_sample"));
        this.mStreamInfo.setInt("audio_channels", this.mStreamInfoNew.LIZJ("audio_channels"));
        this.mStreamInfo.setInt("audio_sample_format", this.mStreamInfoNew.LIZJ("audio_sample_format"));
        this.mStreamInfo.setInt("receiver_total_duration", this.mStreamInfoNew.LIZJ("receiver_total_duration"));
        this.mStreamInfo.setBool("receiver_has_audio_stream", this.mStreamInfoNew.LIZIZ("receiver_has_audio_stream"));
        this.mStreamInfo.setBool("receiver_has_video_stream", this.mStreamInfoNew.LIZIZ("receiver_has_video_stream"));
        this.mStreamInfo.setBool("receiver_has_origin_track", this.mStreamInfoNew.LIZIZ("receiver_has_origin_track"));
    }

    public LiveCoreKaraokFilter2(AudioDeviceModule audioDeviceModule, Handler handler, LiveStreamBuilder liveStreamBuilder) {
        int i = 2;
        this.mEnableKtvAccurateProgressFromVpaas = false;
        this.mIsEnableByteAudioFilterOptimize = false;
        this.mEnablePulseGeneratorFilterFromVpaas = false;
        if (liveStreamBuilder.isEnableByteAudioFilterOptimize()) {
            this.mSampleHz = 48000;
        } else {
            this.mSampleHz = liveStreamBuilder.getAudioSampleHZ();
        }
        this.mChannel = liveStreamBuilder.getAudioChannel();
        boolean zIsEnablePitchShift = liveStreamBuilder.isEnablePitchShift();
        this.enablePitchShift = zIsEnablePitchShift;
        this.asyncReportError = liveStreamBuilder.getPushBase().audioFilterAsyncReportError;
        this.mAudioDeviceModule = audioDeviceModule;
        this.mIsEnableByteAudioFilterOptimize = liveStreamBuilder.isEnableByteAudioFilterOptimize();
        this.mAudioRenderSink = audioDeviceModule.createRenderSink(2);
        C0OZP pushBase = liveStreamBuilder.getPushBase();
        if (liveStreamBuilder.isEnableAutoVolume()) {
            if (!pushBase.byteAudioInternalMixBgm || !pushBase.byteAudioInternalAutoVolume) {
                i = 1;
            }
        } else {
            i = 0;
        }
        this.enableAutoVolume = i;
        this.enableFFmpegAvframeReused = pushBase.enableFFmpegAvframeReused;
        this.mNeedReceiver = true;
        this.mHandler = handler;
        this.mMixBgmWithQuirk = true;
        if (liveStreamBuilder.getPushBase().enableKtvAccurateProgressFromVpaas) {
            this.mEnableKtvAccurateProgressFromVpaas = true;
        } else {
            this.mEnableKtvAccurateProgressFromVpaas = false;
        }
        if (liveStreamBuilder.getPushBase().enablePulseGeneratorFilterFromVpaas) {
            this.mEnablePulseGeneratorFilterFromVpaas = true;
        } else {
            this.mEnablePulseGeneratorFilterFromVpaas = false;
        }
        setMixerEnable(this.mNeedMixer);
        setNativeObj(nativeCreate(this.mAudioDeviceModule, this.mAudioRenderSink));
        if (liveStreamBuilder.getPushBase().enableAudioDriverPictureV2) {
            nativeInitAudioDrivePicture();
        }
        nativeEnableAutoVolume(i == 1);
        nativeSetAuxThreadPriority(liveStreamBuilder.getPushBase().auxThreadPriority);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAutoVolume: ");
        sb.append(i);
        sb.append(", enablePitchShift: ");
        sb.append(zIsEnablePitchShift);
        sb.append(", mMixBgmWithQuirk: ");
        sb.append(true);
        AVLog.ioi("LiveCoreKaraokFilter2", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC631580OjB
    public void updateAudioDrivePicture(boolean z, boolean z2, boolean z3, boolean z4) {
        nativeUpdateAudioDrivePicture(z, z2, z3, z4);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setAudioFadingParams(int i, int i2, int i3, int i4) {
        DeprecatedLogReportHelper.onSetAudioFadingParams("LiveCoreKaraokFilter2", i, i2, i3, i4);
        if (i < 0 || i >= 3) {
            i = 2;
        }
        this.mAudioFadingInCurve = i;
        if (i2 < 0 || i2 >= 3) {
            i2 = 2;
        }
        this.mAudioFadingOutCurve = i2;
        this.mAudioFadingInDuration = i3;
        this.mAudioFadingOutDuration = i4;
    }

    @Override // X.InterfaceC631580OjB
    public void updateAudioDrivePicture(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
        nativeUpdateAudioDrivePicture2(z, z, z3, z4, f, f2);
    }

    @Override // X.InterfaceC631580OjB
    public void startAudioDrivePicture(AudioDeviceModule.AudioRenderSink audioRenderSink, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
        nativeAudioDrivePictureStart(audioRenderSink, z, z2, z3, z4, f, f2);
    }
}
