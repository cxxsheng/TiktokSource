package com.ss.android.vesdk.audio;

import X.C0R6G;
import X.C1763910vtS;
import X.C1763970vtY;
import X.C1764230vty;
import X.C1764250vu0;
import X.C1764260vu1;
import X.C1765120vvP;
import X.C1765520vw3;
import X.InterfaceC1763680vt5;
import X.InterfaceC1763810vtI;
import X.InterfaceC1763860vtN;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Handler;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEAudioDeviceType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.runtime.VERuntime;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class TEAudioRecord implements InterfaceC1763860vtN {
    public InterfaceC1763810vtI mAudioCallback;
    public VEAudioCaptureSettings mAudioCaptureSettings;
    public AudioRecord mAudioRecord;
    public long mAudioRecordStartTime;
    public long mAudioRecordStopTime;
    public int mBufferSizeInBytes;
    public ByteBuffer mByteBuffer;
    public Handler mHandler;
    public double mSampleNanoTimePerSecond;
    public int mSampleSize;
    public C1763910vtS mTimestampStrategy;
    public static final String TAG = "TEAudioRecord";
    public static final int[] SUGGEST_SAMPLERATE_ARRAY = {44100, 8000, 11025, 16000, 22050};
    public static final int[] SUGGEST_CHANNEL_ARRAY = {2, 1};
    public int mSampleRate = 44100;
    public int mChannels = 2;
    public int mBitsPerSample = 16;
    public int mAudioSource = 1;
    public int hasInited = -1;

    private int getSysAudioFormat(int i) {
        if (i != 8) {
            return i != 16 ? 1 : 2;
        }
        return 3;
    }

    private int getSysAudioSource(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 5;
            if (i != 5) {
                i2 = 6;
                if (i != 6) {
                    return 0;
                }
            }
        }
        return i2;
    }

    private int getSysChannelConfig(int i) {
        if (i != 1) {
            return i != 2 ? 1 : 12;
        }
        return 16;
    }

    public void setAudioDevice(C0R6G c0r6g) {
    }

    @Override // X.InterfaceC1763860vtN
    public void setNativeAudioDataCallback(InterfaceC1763680vt5 interfaceC1763680vt5) {
    }

    public int getBufferSize() {
        return this.mBufferSizeInBytes;
    }

    public int getChannels() {
        return this.mChannels;
    }

    public ByteBuffer getPcmBuffer() {
        return this.mByteBuffer;
    }

    public int getSampleRate() {
        return this.mSampleRate;
    }

    public int getRecordingState() {
        return this.mAudioRecord.getRecordingState();
    }

    public int getState() {
        return this.mAudioRecord.getState();
    }

    public void release() {
        release(null);
    }

    public int start() {
        return start(null);
    }

    public int stop() {
        return stop(null);
    }

    public TEAudioRecord() {
    }

    public int init() {
        return init(this.mAudioSource, this.mSampleRate, this.mChannels, this.mBitsPerSample);
    }

    public int read() throws JSONException {
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord == null) {
            return -108;
        }
        if (audioRecord.getRecordingState() != 3) {
            return -105;
        }
        try {
            int i = this.mAudioRecord.read(this.mByteBuffer, this.mBufferSizeInBytes);
            if (i > 0 && this.mAudioRecordStartTime != 0) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", System.currentTimeMillis() - this.mAudioRecordStartTime);
                    C1765520vw3.onEvent("vesdk_record_audio_first_frame", jSONObject, "business");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.au.TEAudioRecord", "rea", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.mAudioRecordStartTime = 0L;
            }
            return i;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.au.TEAudioRecord", "rea", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // X.InterfaceC1763860vtN
    public void setAudioCallback(InterfaceC1763810vtI interfaceC1763810vtI) {
        this.mAudioCallback = interfaceC1763810vtI;
    }

    @Override // X.InterfaceC1763860vtN
    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public int init(int i) {
        this.mAudioSource = i;
        return init(i, this.mSampleRate, this.mChannels, this.mBitsPerSample);
    }

    public TEAudioRecord(C1763910vtS c1763910vtS) {
        this.mTimestampStrategy = c1763910vtS;
    }

    @Override // X.InterfaceC1763880vtP
    public void release(Object obj) {
        if (this.mAudioRecord != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final AudioRecord audioRecord = this.mAudioRecord;
            C1764250vu0.LIZ().getClass();
            try {
                VEPrivacyCertCheckEntry.AudioRecord.release((Cert) obj, new VEPrivacyCertCheckEntry.ApiInvoker<Object>() { // from class: X.0OdQ
                    @Override // com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry.ApiInvoker
                    public final Object invoke() {
                        AudioRecord audioRecord2 = audioRecord;
                        if (!HeliosOptimize.shouldSkip(100403, audioRecord2)) {
                            Object[] objArr = new Object[0];
                            if (!HeliosOptimize.shouldSkip(100403, audioRecord2, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                                extraInfo.setHashTokenValue(615015425);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord2, objArr, "void", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    return null;
                                }
                                audioRecord2.release();
                                heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord2, objArr, null, extraInfo, true);
                                return null;
                            }
                        }
                        audioRecord2.release();
                        return null;
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.TEAudioPolicyAdapter", "relaurec", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZIZ(C1764260vu1.class, "Exception occur:", e);
            }
            this.hasInited = -1;
            C1763970vtY.LJFF(0, System.currentTimeMillis() - jCurrentTimeMillis, "te_record_audio_release_record_time");
        }
    }

    @Override // X.InterfaceC1763880vtP
    public int init(VEAudioCaptureSettings vEAudioCaptureSettings) throws Exception {
        VEAudioCaptureSettings vEAudioCaptureSettings2;
        this.mAudioCaptureSettings = vEAudioCaptureSettings;
        int iInit = init(vEAudioCaptureSettings.getAudioSource(), vEAudioCaptureSettings.getSampleRate(), vEAudioCaptureSettings.getChannel(), vEAudioCaptureSettings.getBitSamples());
        if (this.mAudioCallback != null && (vEAudioCaptureSettings2 = this.mAudioCaptureSettings) != null) {
            VEAudioCaptureSettings.Builder builder = new VEAudioCaptureSettings.Builder(vEAudioCaptureSettings2);
            builder.setSampleRate(this.mSampleRate);
            builder.setChannel(this.mChannels);
            builder.setBitSamples(this.mBitsPerSample);
            this.mAudioCallback.LIZ(VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_INIT, 0, this.mAudioCaptureSettings);
        }
        C1763970vtY.LJFF(0, 1L, "te_record_audio_mic_type");
        C1763970vtY.LJFF(0, this.mSampleRate, "te_record_audio_mic_sample_rate");
        int i = this.mBufferSizeInBytes;
        int i2 = this.mChannels;
        if (i2 == 0) {
            i2 = 1;
        }
        C1763970vtY.LJFF(0, (i / i2) / 2, "te_record_audio_mic_frame_per_buffer");
        return iInit;
    }

    public int read(byte[] bArr) throws JSONException {
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord == null) {
            return -108;
        }
        if (audioRecord.getRecordingState() != 3) {
            return -105;
        }
        try {
            int i = this.mAudioRecord.read(bArr, 0, this.mBufferSizeInBytes);
            if (i > 0 && this.mAudioRecordStartTime != 0) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", System.currentTimeMillis() - this.mAudioRecordStartTime);
                    C1765520vw3.onEvent("vesdk_record_audio_first_frame", jSONObject, "business");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.au.TEAudioRecord", "rea", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.mAudioRecordStartTime = 0L;
            }
            return i;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.au.TEAudioRecord", "rea", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // X.InterfaceC1763880vtP
    public int stop(Object obj) {
        this.mAudioRecordStartTime = 0L;
        this.mAudioRecordStopTime = System.currentTimeMillis();
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord == null) {
            return -108;
        }
        if (audioRecord.getState() != 1) {
            return -105;
        }
        try {
            final AudioRecord audioRecord2 = this.mAudioRecord;
            C1764250vu0.LIZ().getClass();
            try {
                VEPrivacyCertCheckEntry.AudioRecord.stop((Cert) obj, new VEPrivacyCertCheckEntry.ApiInvoker<Object>() { // from class: X.0OdP
                    @Override // com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry.ApiInvoker
                    public final Object invoke() throws IllegalStateException {
                        AudioRecord audioRecord3 = audioRecord2;
                        if (!HeliosOptimize.shouldSkip(100401, audioRecord3)) {
                            Object[] objArr = new Object[0];
                            if (!HeliosOptimize.shouldSkip(100401, audioRecord3, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                                extraInfo.setHashTokenValue(615015424);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(100401, "android/media/AudioRecord", "stop", audioRecord3, objArr, "void", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord3, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    return null;
                                }
                                audioRecord3.stop();
                                heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord3, objArr, null, extraInfo, true);
                                return null;
                            }
                        }
                        audioRecord3.stop();
                        return null;
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.TEAudioPolicyAdapter", "stopAudioRecord", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZIZ(C1764260vu1.class, "Exception occur:", e);
            }
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop hashCode:");
            sb.append(this.mAudioRecord.hashCode());
            C1765120vvP.LJI(str, StringBuilderCache.release(sb));
            C1763970vtY.LJFF(0, System.currentTimeMillis() - this.mAudioRecordStopTime, "te_record_audio_stop_record_time");
            return 0;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.au.TEAudioRecord", "sto", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ(TAG, Log.getStackTraceString(e2));
            return -1;
        }
    }

    @Override // X.InterfaceC1763880vtP
    public int start(Object obj) {
        this.mAudioRecordStartTime = System.currentTimeMillis();
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord == null) {
            return -108;
        }
        if (audioRecord.getState() != 1) {
            return -105;
        }
        if (this.mAudioRecord.getRecordingState() == 3) {
            return -2;
        }
        try {
            final AudioRecord audioRecord2 = this.mAudioRecord;
            C1764250vu0.LIZ().getClass();
            try {
                VEPrivacyCertCheckEntry.AudioRecord.start((Cert) obj, new VEPrivacyCertCheckEntry.ApiInvoker<Object>() { // from class: X.0OdO
                    @Override // com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry.ApiInvoker
                    public final Object invoke() throws IllegalStateException {
                        AudioRecord audioRecord3 = audioRecord2;
                        if (!HeliosOptimize.shouldSkip(100400, audioRecord3)) {
                            Object[] objArr = new Object[0];
                            if (!HeliosOptimize.shouldSkip(100400, audioRecord3, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                                extraInfo.setHashTokenValue(615015423);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord3, objArr, "void", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord3, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    return null;
                                }
                                audioRecord3.startRecording();
                                heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord3, objArr, null, extraInfo, true);
                                return null;
                            }
                        }
                        audioRecord3.startRecording();
                        return null;
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.TEAudioPolicyAdapter", "startAudioRecord", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZIZ(C1764260vu1.class, "Exception occur:", e);
            }
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start hashCode:");
            sb.append(this.mAudioRecord.hashCode());
            C1765120vvP.LJI(str, StringBuilderCache.release(sb));
            C1763910vtS c1763910vtS = this.mTimestampStrategy;
            if (c1763910vtS != null) {
                c1763910vtS.LIZ = 0L;
                Context context = VERuntime.getInstance().getContext();
                String str2 = C1763910vtS.LIZIZ;
                if (context == null) {
                    C1765120vvP.LIZJ(str2, "context null");
                } else {
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager == null) {
                        C1765120vvP.LIZJ(str2, "pm null");
                    } else {
                        packageManager.hasSystemFeature("android.hardware.audio.pro");
                    }
                }
            }
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X.0vtx
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[PHI: r3
                      0x005c: PHI (r3v1 int) = (r3v0 int), (r3v6 int) binds: [B:16:0x004f, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 339
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1764220vtx.run():void");
                    }
                });
            }
            C1763970vtY.LJFF(0, System.currentTimeMillis() - this.mAudioRecordStartTime, "te_record_audio_start_record_time");
            return 0;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.au.TEAudioRecord", "st", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ(TAG, Log.getStackTraceString(e2));
            release(null);
            return -603;
        }
    }

    public int init(int i, int i2, int i3) {
        return init(this.mAudioSource, i, i2, i3);
    }

    public int init(int i, int i2, int i3, int i4) throws Exception {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init audioSource: ");
        sb.append(i);
        sb.append(", sampleRate: ");
        sb.append(i2);
        sb.append(", channels: ");
        sb.append(i3);
        sb.append(", bitsPerSample: ");
        sb.append(i4);
        C1765120vvP.LJI(str, StringBuilderCache.release(sb));
        if (this.hasInited == 0) {
            C1765120vvP.LJI(str, "has inited");
            return 0;
        }
        int iInitAudioRecord = initAudioRecord(i, i2, i3, i4);
        if (iInitAudioRecord == 0) {
            this.hasInited = 0;
            return 0;
        }
        release(null);
        for (int i5 : SUGGEST_SAMPLERATE_ARRAY) {
            for (int i6 : SUGGEST_CHANNEL_ARRAY) {
                iInitAudioRecord = initAudioRecord(i, i5, i6, i4);
                if (iInitAudioRecord == 0) {
                    return 0;
                }
                release(null);
            }
        }
        this.hasInited = iInitAudioRecord;
        return iInitAudioRecord;
    }

    private int initAudioRecord(int i, int i2, int i3, int i4) throws Exception {
        AudioDeviceInfo audioDeviceInfo;
        int sysAudioSource = getSysAudioSource(i);
        int sysChannelConfig = getSysChannelConfig(i3);
        int sysAudioFormat = getSysAudioFormat(i4);
        int minBufferSize = AudioRecord.getMinBufferSize(i2, sysChannelConfig, sysAudioFormat);
        try {
            AudioRecord audioRecord = new AudioRecord(sysAudioSource, i2, sysChannelConfig, sysAudioFormat, minBufferSize);
            this.mAudioRecord = audioRecord;
            if (audioRecord.getState() == 1) {
                VEAudioCaptureSettings vEAudioCaptureSettings = this.mAudioCaptureSettings;
                if (vEAudioCaptureSettings != null && vEAudioCaptureSettings.isPreferBuiltinMicInBluetoothScene()) {
                    new C1764230vty();
                    if (C1764230vty.LIZ() == VEAudioDeviceType.BLUETOOTH) {
                        AudioRecord audioRecord2 = this.mAudioRecord;
                        AudioDeviceInfo[] devices = ((AudioManager) VERuntime.getInstance().getContext().getSystemService("audio")).getDevices(1);
                        int length = devices.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length) {
                                audioDeviceInfo = devices[i5];
                                if (audioDeviceInfo.getType() == 15) {
                                    break;
                                }
                                i5++;
                            } else {
                                audioDeviceInfo = null;
                                break;
                            }
                        }
                        audioRecord2.setPreferredDevice(audioDeviceInfo);
                    }
                }
                this.mSampleRate = i2;
                this.mChannels = i3;
                this.mBitsPerSample = i4;
                this.mBufferSizeInBytes = minBufferSize;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Init audio recorder succeed, apply audio record sample rate ");
                sb.append(this.mSampleRate);
                sb.append(" channels ");
                sb.append(this.mChannels);
                sb.append(" buffer ");
                sb.append(this.mBufferSizeInBytes);
                sb.append(" state ");
                sb.append(this.mAudioRecord.getState());
                C1765120vvP.LJI(str, StringBuilderCache.release(sb));
                this.mByteBuffer = ByteBuffer.allocateDirect(this.mBufferSizeInBytes);
                this.mSampleNanoTimePerSecond = 1.0E9d / this.mSampleRate;
                this.mSampleSize = (this.mChannels * this.mBitsPerSample) / 8;
                return 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Audio record is not initialized![");
            sb2.append(this.mSampleRate);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(this.mChannels);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(i4);
            throw new Exception(StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.au.TEAudioRecord", "inaurec", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ(TAG, Log.getStackTraceString(e));
            release(null);
            this.mSampleRate = 44100;
            this.mChannels = 2;
            this.mBitsPerSample = 16;
            return -100;
        }
    }
}
