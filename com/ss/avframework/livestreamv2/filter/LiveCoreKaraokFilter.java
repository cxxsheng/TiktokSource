package com.ss.avframework.livestreamv2.filter;

import X.C0OZP;
import X.InterfaceC627600Ocl;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.effect.AudioDrivePicture;
import com.ss.avframework.effect.AudioKaraokeWrapper;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.Receiver;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor;
import com.ss.avframework.livestreamv2.utils.DeprecatedLogReportHelper;
import com.ss.avframework.receiver.NativeReceiver;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveCoreKaraokFilter extends IAudioFilterManager {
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
    public ReentrantLock mAudioKaraokeWrapperFence;
    public AudioDeviceModule.AudioRenderSink mAudioRenderSink;
    public IAudioStrangeVoice mAudioStrangeVoice;
    public String mBGMFile;
    public int mChannel;
    public boolean mCloseReceiverAsync;
    public boolean mEnableKtvAccurateProgressFromVpaas;
    public boolean mEnablePulseGeneratorFilterFromVpaas;
    public boolean mEnableSeekANRFix;
    public final Handler mHandler;
    public InterfaceC627600Ocl mKaraokeMovie;
    public final boolean mMixBgmWithQuirk;
    public boolean mNeedReceiver;
    public AudioDeviceModule.AudioRenderSink mOriginAudioRenderSink;
    public String mOriginMusicFile;
    public Receiver mOriginMusicReceiver;
    public double mPitchShift;
    public ByteBuffer mReadAudioBuffer;
    public ByteBuffer mReadAudioBufferOriginPlay;
    public Receiver mReceiver;
    public final KaraokeRegulator mRegulator;
    public int mSampleHz;
    public long mStartTimeMs;
    public TEBundle mStreamInfo;
    public long mTotalDurationMs;
    public boolean mUpdatePitchShift;
    public IFilterManager mVideoEffect;
    public final String TAG = "LiveCoreKaraokFilter";
    public int mAudioFadingInDuration = 1000;
    public int mAudioFadingOutDuration = 1000;
    public IntBuffer mTimeStampMs = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder()).asIntBuffer();
    public boolean mNeedPlayOrigin = false;
    public final Object mFence = new Object();
    public boolean mNeedOrigin = true;
    public boolean mNeedMixer = false;
    public boolean mLoopPlayer = true;
    public float mBGMAGC = 0.75f;
    public float mVoiceEq = 0.75f;
    public float mEarMonitorVolume = 0.75f;
    public float mVoice = 0.75f;
    public AudioEffectProcessor.Callback mCallback = null;
    public boolean mNeedReportEnd = false;
    public boolean mPause = false;
    public boolean mStart = false;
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

    private void cleanStatusException() {
        this.mStatusException = false;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public boolean isDummy() {
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public String name() {
        return "LiveCoreKaraokFilter";
    }

    public void onPause() {
    }

    public void onResume() {
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str, long j) {
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setDRCEnable(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setMusicPitch(int i) {
    }

    private boolean supportPitchShift() {
        return this.enablePitchShift;
    }

    private boolean isAdmByteAudio() {
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null && audioDeviceModule.getAdmType() == 1) {
            return true;
        }
        return false;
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

    private void releaseScoringModule() {
        this.mAudioKaraokeWrapperFence.lock();
        AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
        if (audioKaraokeWrapper != null) {
            audioKaraokeWrapper.release();
            this.mAudioKaraokeWrapper = null;
        }
        this.mAudioKaraokeWrapperFence.unlock();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public long getProgressInMs() {
        long playDelayInMs;
        AudioDeviceModule.AudioRenderSink audioRenderSink;
        long j = this.mProgressMs.get();
        if (this.mEnableKtvAccurateProgress && (audioRenderSink = this.mAudioRenderSink) != null) {
            playDelayInMs = audioRenderSink.getPlayDelayInMs();
        } else {
            playDelayInMs = 0;
        }
        long j2 = j - playDelayInMs;
        if (j2 <= 0) {
            return 0L;
        }
        return j2;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void pause() {
        AVLog.onLiveCoreAPI("pause", "");
        this.mPause = true;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null) {
            audioRenderSink.stop();
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void resume() {
        AudioDeviceModule.AudioRenderSink audioRenderSink;
        AVLog.onLiveCoreAPI("resume", "");
        this.mPause = false;
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null && audioDeviceModule.isAudioSinkStartOpt()) {
            if (this.mStart && (audioRenderSink = this.mAudioRenderSink) != null) {
                audioRenderSink.start();
                return;
            }
            return;
        }
        AudioDeviceModule.AudioRenderSink audioRenderSink2 = this.mAudioRenderSink;
        if (audioRenderSink2 == null) {
            return;
        }
        audioRenderSink2.start();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public IAudioStrangeVoice getAudioStrangeVoice() {
        String string;
        IFilterManager iFilterManager;
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (this.mAudioStrangeVoice == null && (iFilterManager = this.mVideoEffect) != null && iFilterManager.isValid()) {
            this.mAudioStrangeVoice = this.mVideoEffect.createAudioStrangeVoice(this.mAudioRenderSink, this.mSampleHz, this.mChannel);
            if (audioDeviceModule != null && !audioDeviceModule.isPlayer()) {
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
        AVLog.iod("LiveCoreKaraokFilter", StringBuilderCache.release(sb));
        return this.mAudioStrangeVoice;
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        AVLog.onLiveCoreAPI(BuildConfig.BUILD_TYPE, "");
        AVLog.iod("LiveCoreKaraokFilter", "release karaoke.");
        setEnable(false);
        this.mNeedReceiver = false;
        this.mStart = false;
        synchronized (this.mFence) {
            Receiver receiver = this.mReceiver;
            if (receiver != null) {
                receiver.closeStream(this.mCloseReceiverAsync);
                this.mReceiver.release();
                this.mReceiver = null;
            }
            Receiver receiver2 = this.mOriginMusicReceiver;
            if (receiver2 != null) {
                receiver2.closeStream(this.mCloseReceiverAsync);
                this.mOriginMusicReceiver.release();
                this.mOriginMusicReceiver = null;
            }
        }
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

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setChorusMode(boolean z) {
        this.mIsChorusMode = z;
    }

    public void setKaraokeMovieMode(InterfaceC627600Ocl interfaceC627600Ocl) {
        this.mKaraokeMovie = interfaceC627600Ocl;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMProgressListener(AudioEffectProcessor.Callback callback) {
        DeprecatedLogReportHelper.onSetBGMProgressListener(callback);
        this.mCallback = callback;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setEnableAudioFading(boolean z) {
        DeprecatedLogReportHelper.onSetEnableAudioFading("LiveCoreKaraokFilter", z);
        this.enableAudioFading = z;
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
            audioRenderSink.setPushVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMVolume(float f) {
        DeprecatedLogReportHelper.onSetBGMVolume(f);
        this.mBGMAGC = f;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null) {
            audioRenderSink.setVolume(f);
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
    public void getScoreInfo(double[] dArr) {
        this.mAudioKaraokeWrapperFence.lock();
        AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
        if (audioKaraokeWrapper != null) {
            audioKaraokeWrapper.getScoreInfo(dArr);
        }
        this.mAudioKaraokeWrapperFence.unlock();
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMPlayerVolume(float f) {
        DeprecatedLogReportHelper.onSetBGMPlayerVolume(f);
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null) {
            audioRenderSink.setPlayerVolume(f);
        }
        AudioDeviceModule.AudioRenderSink audioRenderSink2 = this.mOriginAudioRenderSink;
        if (audioRenderSink2 != null) {
            audioRenderSink2.setPlayerVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setOriginEnable(boolean z) {
        DeprecatedLogReportHelper.onSetOriginEnable(z);
        Receiver receiver = this.mReceiver;
        if (receiver != null && this.mOriginMusicReceiver == null) {
            TEBundle option = receiver.getOption();
            option.setBool("receiver_enable_origin_audio", z);
            receiver.setOption(option);
            option.release();
        }
        this.mNeedOrigin = z;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setTranspose(int i) {
        this.mAudioKaraokeWrapperFence.lock();
        AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
        if (audioKaraokeWrapper != null) {
            audioKaraokeWrapper.nativeSetTranspose(i, DeprecatedLogReportHelper.disableLog());
        }
        this.mAudioKaraokeWrapperFence.unlock();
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
                audioRenderSink.enableProgressAsTimestamp(true);
                return;
            }
            return;
        }
        this.mEnableKtvAccurateProgress = false;
        AudioDeviceModule.AudioRenderSink audioRenderSink2 = this.mAudioRenderSink;
        if (audioRenderSink2 == null) {
            return;
        }
        audioRenderSink2.enableProgressAsTimestamp(false);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void enablePulseGeneratorFilter(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            jSONObject.put("vpaas_enable", this.mEnablePulseGeneratorFilterFromVpaas);
            AVLog.onLiveCoreAPI("enablePulseGeneratorFilter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "enablePulseGeneratorFilter", "java/lang/Exception", ProfileManager.VERSION);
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
    public void seekLyricPos(double d) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("newPosInMs", d);
            AVLog.onLiveCoreAPI("seekLyricPos", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "seelyrpos1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.mAudioKaraokeWrapperFence.lock();
        AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
        if (audioKaraokeWrapper != null) {
            audioKaraokeWrapper.nativeSeekLyricPos(d);
        }
        this.mAudioKaraokeWrapperFence.unlock();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setDeviceLoopDelay(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceLoopDelay", i);
            AVLog.onLiveCoreAPI("setDeviceLoopDelay", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "setDeviceLoopDelay", "java/lang/Exception", ProfileManager.VERSION);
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
        DeprecatedLogReportHelper.onSetMixerEnable("LiveCoreKaraokFilter", this.mNeedMixer, z);
        this.mNeedMixer = z;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null && this.mMixBgmWithQuirk) {
            if (!this.mIsChorusMode) {
                if (z) {
                    j = 1;
                } else {
                    j = 0;
                }
                audioRenderSink.setQuirks(j);
                return;
            }
            setOnlyMixWithRTC(true);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setPulseGeneratorFrequency(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("frequency", i);
            AVLog.onLiveCoreAPI("setPulseGeneratorFrequency", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "setPulseGeneratorFrequency", "java/lang/Exception", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "setunp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        final AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.LiveCoreKaraokFilter.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    audioDeviceModule.setTuningType(0, str);
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceTargetLufs(float f) {
        DeprecatedLogReportHelper.onSetVoiceTargetLufs("LiveCoreKaraokFilter", f);
        if (isAdmByteAudio() && this.enableAutoVolume == 2) {
            AVLog.ioi("LiveCoreKaraokFilter", "ByteAudio not support setVoiceTargetLufs");
            return;
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            TEBundle parameter = audioDeviceModule.getParameter();
            parameter.setDouble("target_lufs", f);
            this.mAudioDeviceModule.setParameter(parameter);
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

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void seek(long j) throws JSONException {
        AudioDeviceModule.AudioRenderSink audioRenderSink;
        AudioDeviceModule.AudioRenderSink audioRenderSink2;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timeMs", j);
            AVLog.onLiveCoreAPI("seek", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "see", "java/lang/Exception", ProfileManager.VERSION);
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
        synchronized (this.mFence) {
            Receiver receiver = this.mReceiver;
            Receiver receiver2 = this.mOriginMusicReceiver;
            if (receiver != null) {
                receiver.seek(j3, true);
            }
            if (receiver2 != null) {
                receiver2.seek(j3, true);
            }
            if (!this.mEnableSeekANRFix && (audioRenderSink2 = this.mAudioRenderSink) != null) {
                audioRenderSink2.clearBuffer();
            }
        }
        if (this.mEnableSeekANRFix && (audioRenderSink = this.mAudioRenderSink) != null) {
            audioRenderSink.clearBuffer();
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setEchoMode(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setEchoMode", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "seechmod1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (z) {
            setHardwareEarMonitorVolume(this.mEarMonitorVolume);
            AVLog.logKibana(4, "LiveCoreKaraokFilter", "EnableEarMonitoring, volume = " + this.mEarMonitorVolume, null);
        }
        if (audioDeviceModule != null) {
            audioDeviceModule.enableEchoMode(z);
        }
        AVLog.iod("LiveCoreKaraokFilter", "setEchoMode " + z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setEnable(boolean z) {
        DeprecatedLogReportHelper.onSetEnable(z);
        super.setEnable(z);
        if (z) {
            setVoiceVolume(this.mVoice);
            AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
            if (audioDeviceModule != null && !audioDeviceModule.isPlayer()) {
                this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.LiveCoreKaraokFilter.4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AudioDeviceModule audioDeviceModule2 = LiveCoreKaraokFilter.this.mAudioDeviceModule;
                        if (audioDeviceModule2 != null && !audioDeviceModule2.isPlayer()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("startPlayer adm ");
                            sb.append(audioDeviceModule2);
                            AVLog.iod("LiveCoreKaraokFilter", StringBuilderCache.release(sb));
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
        AVLog.iod("LiveCoreKaraokFilter", "setEnable " + z + " adm " + this.mAudioDeviceModule + " voice " + this.mVoice);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setHardwareEchoMode(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setHardwareEchoMode", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "seharechmod1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (z) {
            setHardwareEarMonitorVolume(this.mEarMonitorVolume);
            AVLog.logKibana(4, "LiveCoreKaraokFilter", "EnableHardwareEarMonitoring, volume = " + this.mEarMonitorVolume, null);
        }
        if (audioDeviceModule != null) {
            audioDeviceModule.enableHardwareEchoMode(z);
        }
        AVLog.iod("LiveCoreKaraokFilter", "setHardwareEchoMode " + z);
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setLoopEnable(boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setLoopEnable", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "selooena", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.mLoopPlayer = z;
        Receiver receiver = this.mReceiver;
        int i2 = -1;
        if (receiver != null) {
            TEBundle option = receiver.getOption();
            if (z) {
                i = -1;
            } else {
                i = 1;
            }
            option.setInt("decode_stream_loop", i);
            receiver.setOption(option);
            option.release();
        }
        Receiver receiver2 = this.mOriginMusicReceiver;
        if (receiver2 != null) {
            TEBundle option2 = receiver2.getOption();
            if (!z) {
                i2 = 1;
            }
            option2.setInt("decode_stream_loop", i2);
            receiver2.setOption(option2);
            option2.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setOnlyMixWithRTC(boolean z) throws JSONException {
        long j;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("flag", z);
            AVLog.onLiveCoreAPI("setOnlyMixWithRTC", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "seonlmixwrtc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AVLog.iod("LiveCoreKaraokFilter", " setOnlyMixWithMic: flag = " + z);
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
        if (audioRenderSink != null && this.mNeedMixer) {
            if (z) {
                j = 4;
            } else {
                j = 1;
            }
            audioRenderSink.setQuirks(j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setPitchShift(double d) throws JSONException {
        Receiver receiver;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pitch", d);
            AVLog.onLiveCoreAPI("setPitchShift", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "sepit3shi1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!supportPitchShift()) {
            return;
        }
        this.mPitchShift = d;
        Receiver receiver2 = this.mReceiver;
        if (this.mNeedOrigin && (receiver = this.mOriginMusicReceiver) != null) {
            receiver2 = receiver;
        } else if (receiver2 == null) {
            return;
        }
        TEBundle option = receiver2.getOption();
        option.setDouble("pitch_shift", d);
        receiver2.setOption(option);
        option.release();
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setPlayOriginEnable(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setPlayOriginEnable", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "seploriena", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.mReceiver != null && this.mOriginMusicReceiver != null) {
            if (z) {
                if (this.mOriginAudioRenderSink == null) {
                    this.mOriginAudioRenderSink = this.mAudioDeviceModule.createRenderSinkV2();
                }
                this.mOriginAudioRenderSink.setQuirks(0L);
                this.mOriginAudioRenderSink.enablePlayback(true);
                this.mOriginAudioRenderSink.start();
                this.mAudioRenderSink.setQuirks(1L);
                this.mAudioRenderSink.enablePlayback(false);
            } else {
                AudioDeviceModule.AudioRenderSink audioRenderSink = this.mOriginAudioRenderSink;
                if (audioRenderSink != null) {
                    audioRenderSink.enablePlayback(false);
                    this.mOriginAudioRenderSink.stop();
                }
                this.mAudioRenderSink.enablePlayback(true);
            }
            this.mNeedPlayOrigin = z;
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setSoftwareEchoMode(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            AVLog.onLiveCoreAPI("setSoftwareEchoMode", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "sesof1echmod1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (z) {
            setSoftwareEarMonitorVolume(this.mEarMonitorVolume);
            AVLog.logKibana(4, "LiveCoreKaraokFilter", "EnableSoftwareEarMonitoring, volume = " + this.mEarMonitorVolume, null);
        }
        if (audioDeviceModule != null) {
            audioDeviceModule.enableSoftwareEchoMode(z);
        }
        AVLog.iod("LiveCoreKaraokFilter", "setSoftwareEchoMode " + z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceAccompanySourceLufs(float f) {
        Receiver receiver;
        DeprecatedLogReportHelper.onSetVoiceAccompanySourceLufs("LiveCoreKaraokFilter", f);
        if (!supportAutoVolume()) {
            AVLog.ioi("LiveCoreKaraokFilter", "AutoVolume is disabled");
            return;
        }
        if (isAdmByteAudio() && this.enableAutoVolume == 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ByteAudio setVoiceAccompanySourceLufs:");
            sb.append(f);
            AVLog.ioi("LiveCoreKaraokFilter", StringBuilderCache.release(sb));
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.setAudioLoudNormParam(f);
                return;
            }
            return;
        }
        Receiver receiver2 = this.mReceiver;
        if (this.mNeedOrigin && (receiver = this.mOriginMusicReceiver) != null) {
            receiver2 = receiver;
        } else if (receiver2 == null) {
            return;
        }
        TEBundle option = receiver2.getOption();
        option.setDouble("source_lufs", f);
        receiver2.setOption(option);
        option.release();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceAccompanySourcePeak(float f) {
        Receiver receiver;
        DeprecatedLogReportHelper.onSetVoiceAccompanySourcePeak("LiveCoreKaraokFilter", f);
        if (!supportAutoVolume()) {
            AVLog.ioi("LiveCoreKaraokFilter", "AutoVolume is disabled");
            return;
        }
        if (isAdmByteAudio() && this.enableAutoVolume == 2) {
            AVLog.ioi("LiveCoreKaraokFilter", "ByteAudio not support setVoiceAccompanySourcePeak");
            return;
        }
        Receiver receiver2 = this.mReceiver;
        if (this.mNeedOrigin && (receiver = this.mOriginMusicReceiver) != null) {
            receiver2 = receiver;
        } else if (receiver2 == null) {
            return;
        }
        TEBundle option = receiver2.getOption();
        option.setDouble("source_peak", f);
        receiver2.setOption(option);
        option.release();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IAudioFilterManager
    public void setVoiceAccompanyTargetLufs(float f) {
        Receiver receiver;
        DeprecatedLogReportHelper.onSetVoiceAccompanyTargetLufs("LiveCoreKaraokFilter", f);
        if (!supportAutoVolume()) {
            AVLog.ioi("LiveCoreKaraokFilter", "AutoVolume is disabled");
            return;
        }
        if (isAdmByteAudio() && this.enableAutoVolume == 2) {
            AVLog.ioi("LiveCoreKaraokFilter", "ByteAudio not support setVoiceAccompanyTargetLufs");
            return;
        }
        Receiver receiver2 = this.mReceiver;
        if (this.mNeedOrigin && (receiver = this.mOriginMusicReceiver) != null) {
            receiver2 = receiver;
        } else if (receiver2 == null) {
            return;
        }
        TEBundle option = receiver2.getOption();
        option.setDouble("target_lufs", f);
        receiver2.setOption(option);
        option.release();
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str, String str2) {
        setBGMMusic(str, str2, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: reportError, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$processOriginBGM$1(Receiver receiver, int i) {
        String string;
        TEBundle option;
        if (receiver != null) {
            if (this.asyncReportError && (option = receiver.getOption()) != null && option.contains("receiver_last_error_message")) {
                string = option.getString("receiver_last_error_message");
            } else {
                string = "none";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("err occurs: ");
            sb.append(string);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(i);
            AVLog.logKibana(6, "LiveCoreKaraokFilter", StringBuilderCache.release(sb), null);
            AudioEffectProcessor.Callback callback = this.mCallback;
            if ((callback instanceof AudioEffectProcessor.CallbackV2) && !this.mStatusException) {
                this.mStatusException = true;
                ((AudioEffectProcessor.CallbackV2) callback).onError(i, new Exception(string));
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setTuningParams(final String str, final String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("json", str);
            jSONObject.put("name", str2);
            AVLog.onLiveCoreAPI("setTuningParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.liv26", "setunp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        final AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.LiveCoreKaraokFilter.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    audioDeviceModule.setTuningType(0, str);
                    audioDeviceModule.setTuningName(str2);
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTuningParams name:");
        sb.append(str2);
        AVLog.iod("LiveCoreKaraokFilter", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public int setScoringSources(String str, String str2, double d) {
        DeprecatedLogReportHelper.onKaraokeSetScoringSources(str, str2, d);
        AudioKaraokeWrapper audioKaraokeWrapperCreate = AudioKaraokeWrapper.create(this.mSampleHz, this.mChannel, str, str2);
        if (audioKaraokeWrapperCreate != null) {
            audioKaraokeWrapperCreate.nativeSeekLyricPos(d);
            this.mAudioKaraokeWrapperFence.lock();
            AudioKaraokeWrapper audioKaraokeWrapper = this.mAudioKaraokeWrapper;
            if (audioKaraokeWrapper != null) {
                audioKaraokeWrapper.release();
            }
            this.mAudioKaraokeWrapper = audioKaraokeWrapperCreate;
            this.mAudioKaraokeWrapperFence.unlock();
            return 0;
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setBGMMusic(String str, String str2, long j) {
        DeprecatedLogReportHelper.onSetBGMMusic(str, str2, j);
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null && audioDeviceModule.isAudioSinkStartOpt()) {
            if (str == null) {
                this.mStart = false;
            } else {
                AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
                if (audioRenderSink != null) {
                    audioRenderSink.start();
                }
                this.mStart = true;
            }
        } else {
            AudioDeviceModule.AudioRenderSink audioRenderSink2 = this.mAudioRenderSink;
            if (audioRenderSink2 != null) {
                audioRenderSink2.start();
            }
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
        AVLog.iod("LiveCoreKaraokFilter", StringBuilderCache.release(sb));
        int i = this.mSampleHz;
        createReceiver(i, this.mChannel, i / 100);
    }

    private void createReceiver(int i, int i2, int i3) {
        int i4;
        boolean z;
        Receiver receiver;
        synchronized (this.mFence) {
            if (!this.mNeedReceiver) {
                return;
            }
            Receiver receiver2 = this.mReceiver;
            if (receiver2 != null) {
                receiver2.closeStream(this.mCloseReceiverAsync);
                this.mReceiver.release();
                this.mReceiver = null;
            }
            Receiver receiver3 = this.mOriginMusicReceiver;
            if (receiver3 != null) {
                receiver3.closeStream(this.mCloseReceiverAsync);
                this.mOriginMusicReceiver.release();
                this.mOriginMusicReceiver = null;
            }
            TEBundle tEBundle = this.mStreamInfo;
            if (tEBundle != null) {
                tEBundle.clear();
            } else {
                this.mStreamInfo = new TEBundle();
            }
            cleanStatusException();
            boolean z2 = false;
            this.mNeedReceiver = false;
            if (this.mBGMFile == null) {
                return;
            }
            NativeReceiver nativeReceiver = new NativeReceiver(null, null);
            this.mReceiver = nativeReceiver;
            TEBundle option = nativeReceiver.getOption();
            option.setInt("decode_stream_audio_channel", i2);
            option.setInt("decode_stream_audio_sample", i);
            if (this.mLoopPlayer) {
                i4 = -1;
            } else {
                i4 = 1;
            }
            option.setInt("decode_stream_loop", i4);
            if (this.mOriginMusicFile == null) {
                z = true;
            } else {
                z = false;
            }
            option.setBool("receiver_enable_origin_audio", z);
            if (this.enableAutoVolume == 1) {
                z2 = true;
            }
            option.setBool("receiver_enable_auto_volume", z2);
            option.setBool("receiver_enable_audio_fading", this.enableAudioFading);
            if (this.enableAudioFading) {
                option.setInt("receiver_audio_fading_in_curve", this.mAudioFadingInCurve);
                option.setInt("receiver_audio_fading_out_curve", this.mAudioFadingOutCurve);
                option.setInt("receiver_audio_fading_in_duration", this.mAudioFadingInDuration);
                option.setInt("receiver_audio_fading_out_duration", this.mAudioFadingOutDuration);
            }
            option.setBool("enable_ffmpeg_avframe_reused", this.enableFFmpegAvframeReused);
            this.mReceiver.setOption(option);
            int iOpenStream = this.mReceiver.openStream(this.mBGMFile);
            if (iOpenStream != 0) {
                this.mStreamInfo.setLong("receiver_total_duration", -1L);
                lambda$processOriginBGM$1(this.mReceiver, iOpenStream);
                this.mReceiver.closeStream(this.mCloseReceiverAsync);
                this.mReceiver.release();
                this.mReceiver = null;
            } else {
                if (this.mOriginMusicFile != null) {
                    this.mOriginMusicReceiver = new NativeReceiver(null, null);
                    option.setBool("receiver_enable_origin_audio", true);
                    option.setBool("enable_ffmpeg_avframe_reused", this.enableFFmpegAvframeReused);
                    this.mOriginMusicReceiver.setOption(option);
                }
                int i5 = i3 * 2 * i2;
                this.mReadAudioBuffer = ByteBuffer.allocateDirect(i5);
                this.mReadAudioBufferOriginPlay = ByteBuffer.allocateDirect(i5);
                this.mReceiver.getStreamInfo(this.mStreamInfo);
                long j = this.mStreamInfo.getLong("receiver_total_duration");
                this.mTotalDurationMs = j;
                long j2 = this.mStartTimeMs;
                if (j2 > 0) {
                    if (j2 > j) {
                        this.mStartTimeMs = j;
                    }
                    this.mReceiver.seek(this.mStartTimeMs, true);
                }
                AVLog.iod("LiveCoreKaraokFilter", this.mStreamInfo.toString());
                this.mNeedReportStart = true;
            }
            option.release();
            if (this.mReceiver != null && (receiver = this.mOriginMusicReceiver) != null) {
                int iOpenStream2 = receiver.openStream(this.mOriginMusicFile);
                if (iOpenStream2 != 0) {
                    lambda$processOriginBGM$1(this.mOriginMusicReceiver, iOpenStream2);
                    this.mOriginMusicReceiver.closeStream(this.mCloseReceiverAsync);
                    this.mOriginMusicReceiver.release();
                    this.mOriginMusicReceiver = null;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Open OriginMusic file ");
                    sb.append(this.mOriginMusicFile);
                    sb.append(" failed ");
                    sb.append(iOpenStream2);
                    AVLog.ioe("LiveCoreKaraokFilter", StringBuilderCache.release(sb));
                } else {
                    TEBundle tEBundle2 = new TEBundle();
                    this.mOriginMusicReceiver.getStreamInfo(tEBundle2);
                    long j3 = tEBundle2.getLong("receiver_total_duration");
                    tEBundle2.release();
                    long j4 = this.mTotalDurationMs - j3;
                    long j5 = this.mStartTimeMs;
                    if (j5 > 0) {
                        this.mOriginMusicReceiver.seek(j5, true);
                    }
                    if (j4 != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("bgm duration error(");
                        sb2.append(j4);
                        sb2.append(") at file ");
                        sb2.append(this.mBGMFile);
                        sb2.append(" VS ");
                        sb2.append(this.mOriginMusicFile);
                        String strRelease = StringBuilderCache.release(sb2);
                        AVLog.ioe("LiveCoreKaraokFilter", strRelease);
                        AVLog.logKibana(6, "LiveCoreKaraokFilter", strRelease, null);
                    }
                }
            }
            if (this.mPitchShift != 0.0d) {
                this.mUpdatePitchShift = true;
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor
    public void setAudioFadingParams(int i, int i2, int i3, int i4) {
        DeprecatedLogReportHelper.onSetAudioFadingParams("LiveCoreKaraokFilter", i, i2, i3, i4);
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

    private void processOriginBGM(int i, int i2, int i3, long j) {
        final Receiver receiver = this.mOriginMusicReceiver;
        if (receiver == null) {
            return;
        }
        final int audioBuffer2 = receiver.readAudioBuffer2(this.mReadAudioBufferOriginPlay, supportPitchShift(), this.mTimeStampMs);
        if (audioBuffer2 < 0) {
            if (this.asyncReportError) {
                this.mHandler.post(new Runnable() { // from class: X.0P8H
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$processOriginBGM$1(receiver, audioBuffer2);
                    }
                });
            } else {
                lambda$processOriginBGM$1(receiver, audioBuffer2);
            }
        }
        this.mOriginAudioRenderSink.onData(this.mReadAudioBufferOriginPlay, i, i2, i3, j);
    }

    public LiveCoreKaraokFilter(AudioDeviceModule audioDeviceModule, Handler handler, LiveStreamBuilder liveStreamBuilder, IFilterManager iFilterManager) {
        int i;
        this.mEnableKtvAccurateProgressFromVpaas = false;
        this.mEnableSeekANRFix = false;
        this.mEnablePulseGeneratorFilterFromVpaas = false;
        this.mCloseReceiverAsync = false;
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
        if (liveStreamBuilder.isEnableByteAudioFilterOptimize()) {
            this.mAudioRenderSink = audioDeviceModule.createRenderSink(this.mSampleHz, this.mChannel);
        } else {
            this.mAudioRenderSink = audioDeviceModule.createRenderSinkV2();
        }
        C0OZP pushBase = liveStreamBuilder.getPushBase();
        if (liveStreamBuilder.isEnableAutoVolume()) {
            if (isAdmByteAudio() && pushBase.byteAudioInternalMixBgm && pushBase.byteAudioInternalAutoVolume) {
                i = 2;
            } else {
                i = 1;
            }
        } else {
            i = 0;
        }
        this.enableAutoVolume = i;
        this.enableFFmpegAvframeReused = pushBase.enableFFmpegAvframeReused;
        this.mNeedReceiver = true;
        this.mHandler = handler;
        this.mVideoEffect = iFilterManager;
        this.mAudioKaraokeWrapperFence = new ReentrantLock();
        if (liveStreamBuilder.enableKaraokeRegulator() && (!isAdmByteAudio() || !liveStreamBuilder.getPushBase().byteAudioInternalMixBgm)) {
            this.mRegulator = new KaraokeRegulator();
            this.mMixBgmWithQuirk = false;
        } else {
            this.mRegulator = null;
            this.mMixBgmWithQuirk = true;
        }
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
        if (liveStreamBuilder.getPushBase().enableAudioDriverPictureV2) {
            IFilterManager iFilterManager2 = this.mVideoEffect;
            if (iFilterManager2 instanceof FilterManager) {
                this.mAudioDrivePicture = ((FilterManager) iFilterManager2).getAudioDrivePicture();
            }
        }
        this.mEnableSeekANRFix = liveStreamBuilder.getPushBase().enableSeekANRFix;
        this.mCloseReceiverAsync = liveStreamBuilder.getPushBase().closeReceiverAsync;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAutoVolume: ");
        sb.append(i);
        sb.append(", enablePitchShift: ");
        sb.append(zIsEnablePitchShift);
        sb.append(", mMixBgmWithQuirk: ");
        sb.append(this.mMixBgmWithQuirk);
        AVLog.ioi("LiveCoreKaraokFilter", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.engine.AudioProcessor
    public synchronized Buffer process(Buffer buffer, int i, int i2, int i3, long j) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.liv26", "pr", "java/lang/Throwable", ProfileManager.VERSION);
            return buffer;
        }
        return processInternal(buffer, i, i2, i3, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.nio.Buffer processInternal(java.nio.Buffer r26, int r27, int r28, int r29, long r30) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.filter.LiveCoreKaraokFilter.processInternal(java.nio.Buffer, int, int, int, long):java.nio.Buffer");
    }
}
