package com.bytedance.grecorder.adapter.unity;

import O.O;
import X.C1784370wQS;
import X.C1784430wQY;
import X.C1784440wQZ;
import X.C1784450wQa;
import X.C1799610wp2;
import X.C1799640wp5;
import X.C1799680wp9;
import X.C1799920wpX;
import X.C1799960wpb;
import X.HandlerC1784310wQM;
import X.InterfaceC1784410wQW;
import X.InterfaceC1799710wpC;
import X.InterfaceC1799870wpS;
import X.InterfaceC1799880wpT;
import X.RunnableC1784320wQN;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.audio.unity.UnityAudioSource;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.grecorder.base.api.IEncoder;
import com.bytedance.grecorder.base.api.IRecorderListener;
import com.bytedance.grecorder.base.codec.AudioConfig;
import com.bytedance.grecorder.base.codec.VideoConfig;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.unity3d.player.UnityPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class UnityRecorderAdapter {
    public static volatile UnityRecorderAdapter instance;
    public static long mLastPauseTimeNanos;
    public static long mTotalPauseTimeNanos;
    public int audioEngineType;
    public UnityAudioSource mAudioSource;
    public UnityRecorderV2 mRecorder;
    public long mSamples;
    public long mStartTimeNanos;
    public StopListener mStopListener;
    public int mUnityVersion;
    public float[] nativeBuffer;

    public interface StopListener {
        void onError(int i, String str);

        void onSuccess(String str);
    }

    public native void injectAudioBufferToNative(float[] fArr);

    public native void setJNIDebug(boolean z);

    public UnityAudioSource getAudioSource() {
        return this.mAudioSource;
    }

    public UnityRecorderV2 getRecorder() {
        return this.mRecorder;
    }

    public int getUnityVersion() {
        return this.mUnityVersion;
    }

    public void stopRecord() {
        this.mRecorder.LIZLLL();
    }

    public UnityRecorderAdapter() {
        RecorderLog.LIZ("UnityRecorderAdapter", "UnityRecorderAdapter construct");
        init();
    }

    public void disableUnityVoice() {
        InterfaceC1799870wpS interfaceC1799870wpS = this.mAudioSource.LIZLLL;
        if (interfaceC1799870wpS != null) {
            interfaceC1799870wpS.disableUnityVoice();
        }
    }

    public int getAndroidVersion() {
        RecorderLog.LIZ("UnityRecorderAdapter", "response Unity getAndroidVersion call");
        return 10;
    }

    public long getRecordTimeNanos() {
        return (System.nanoTime() - this.mStartTimeNanos) - mTotalPauseTimeNanos;
    }

    public boolean isStarted() {
        return this.mRecorder.LIZJ.isStarted();
    }

    public static UnityRecorderAdapter getInstance() {
        if (instance == null) {
            synchronized (UnityRecorderAdapter.class) {
                if (instance == null) {
                    instance = new UnityRecorderAdapter();
                }
            }
        }
        return instance;
    }

    public static boolean isSupportAudio() {
        if (getInstance().getUnityVersion() >= 2 && getInstance().audioEngineType != -1) {
            return true;
        }
        return false;
    }

    public void enableUnityVoice() {
        RecorderLog.LIZ("UnityRecorderAdapter", "#enableUnityVoice");
        InterfaceC1799870wpS interfaceC1799870wpS = this.mAudioSource.LIZLLL;
        if (interfaceC1799870wpS != null) {
            interfaceC1799870wpS.enableUnityVoice();
        }
    }

    public void release() {
        UnityRecorderV2 unityRecorderV2 = this.mRecorder;
        unityRecorderV2.LJFF = null;
        if (unityRecorderV2.LIZIZ != null) {
            RecorderLog.LIZ("UnityRecorderV2", "#release");
            unityRecorderV2.LIZIZ.LIZJ();
            unityRecorderV2.LIZIZ.LJ = null;
        }
        unityRecorderV2.LJII = null;
    }

    public void screenShot() {
        UnityRecorderV2 unityRecorderV2 = this.mRecorder;
        if (unityRecorderV2.LIZ != null) {
            C1784440wQZ.LIZIZ("UnityRecorder#capture");
            unityRecorderV2.LIZ.captureScreen();
        }
    }

    public void startRecord() {
        if (this.mUnityVersion >= 6) {
            callUnityMethod("StartRecord", "");
        } else {
            this.mRecorder.LIZJ();
        }
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("byte_rec");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gre3.ada.unity.UnityRecorderAdapter", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C1784450wQa c1784450wQaLIZ = C1784450wQa.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadlibrary byte_rec failed:");
            sb.append(th.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            c1784450wQaLIZ.getClass();
            C1784450wQa.LJ(30000, strRelease);
        }
    }

    private void init() {
        if (UnityRecorderV2.LJIIIZ == null) {
            synchronized (UnityRecorderV2.class) {
                if (UnityRecorderV2.LJIIIZ == null) {
                    UnityRecorderV2.LJIIIZ = new UnityRecorderV2();
                }
            }
        }
        this.mRecorder = UnityRecorderV2.LJIIIZ;
        this.mAudioSource = UnityAudioSource.getInstance();
        UnityRecorderV2 unityRecorderV2 = this.mRecorder;
        unityRecorderV2.getClass();
        C1784430wQY c1784430wQY = new C1784430wQY();
        c1784430wQY.LIZ = 3;
        unityRecorderV2.LIZIZ = new C1784370wQS(unityRecorderV2, c1784430wQY, unityRecorderV2);
        initUnityListener();
        RecorderLog.LIZ("UnityRecorderAdapter", "init");
    }

    private void initUnityListener() {
        this.mRecorder.LIZ = new InterfaceC1799710wpC() { // from class: com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter.1
            @Override // X.InterfaceC1799710wpC
            public void captureScreen() {
                UnityPlayer.UnitySendMessage("ByteREC", "NativeTakeShoot", "");
            }

            @Override // X.InterfaceC1799710wpC
            public void stop() {
                RecorderLog.LIZ("UnityRecorderAdapter", " stop NativeStopRecord");
                UnityPlayer.UnitySendMessage("ByteREC", "NativeStopRecord", "");
            }

            @Override // X.InterfaceC1799710wpC
            public void start() {
                UnityRecorderAdapter.this.mStartTimeNanos = System.nanoTime();
                UnityRecorderAdapter.mTotalPauseTimeNanos = 0L;
                UnityRecorderAdapter.mLastPauseTimeNanos = 0L;
                UnityRecorderAdapter.this.mSamples = 0L;
                RecorderLog.LIZ("UnityRecorderAdapter", " start NativeStartRecord");
                UnityPlayer.UnitySendMessage("ByteREC", "NativeStartRecord", "");
            }

            public void setUnityConvertPCM(boolean z) {
                UnityPlayer.UnitySendMessage("ByteREC", "NativeSetUnityConvertPCM", String.valueOf(z));
            }

            public void setUnityIsDebug(boolean z) {
                UnityPlayer.UnitySendMessage("ByteREC", "NativeSetIsDebug", String.valueOf(z));
            }
        };
        this.mAudioSource.LIZLLL = new InterfaceC1799870wpS() { // from class: com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter.2
            @Override // X.InterfaceC1799870wpS
            public void disableUnityVoice() {
                RecorderLog.LIZ("UnityRecorderAdapter", "disable NativeRecordVoice");
                UnityPlayer.UnitySendMessage("ByteREC", "NativeRecordVoice", "false");
            }

            @Override // X.InterfaceC1799870wpS
            public void enableUnityVoice() {
                if (C1799960wpb.LIZ().LJ.LIZLLL) {
                    RecorderLog.LIZ("UnityRecorderAdapter", "enable NativeRecordVoice");
                    UnityRecorderAdapter.this.mSamples = 0L;
                    UnityPlayer.UnitySendMessage("ByteREC", "NativeRecordVoice", "true");
                }
            }
        };
        UnityRecorderV2 unityRecorderV2 = this.mRecorder;
        InterfaceC1799880wpT interfaceC1799880wpT = new InterfaceC1799880wpT() { // from class: com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter.3
            @Override // X.InterfaceC1799880wpT
            public void onSuccess(final String str) {
                if (UnityRecorderAdapter.this.mStopListener != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "UnityRecorderAdapter$3_onSuccess");
                    transmitHandler.post(new Runnable() { // from class: com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter.3.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            RecorderLog.LIZ("UnityRecorderAdapter", "mStopListener.onSuccess");
                            UnityRecorderAdapter.this.mStopListener.onSuccess(str);
                        }
                    });
                }
            }

            @Override // X.InterfaceC1799880wpT
            public void onError(final int i, final String str) {
                if (UnityRecorderAdapter.this.mStopListener != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "UnityRecorderAdapter$3_onError");
                    transmitHandler.post(new Runnable() { // from class: com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter.3.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mStopListener.onError:");
                            sb.append(i);
                            sb.append(", msg:");
                            sb.append(str);
                            RecorderLog.LIZ("UnityRecorderAdapter", StringBuilderCache.release(sb));
                            UnityRecorderAdapter.this.mStopListener.onError(i, str);
                        }
                    });
                }
            }
        };
        unityRecorderV2.getClass();
        unityRecorderV2.LJ = new C1799640wp5(unityRecorderV2, interfaceC1799880wpT);
    }

    public static void reset() {
        if (instance != null) {
            instance.release();
            synchronized (UnityRecorderV2.class) {
                UnityRecorderV2.LJIIIZ = null;
            }
            instance.init();
        }
        RecorderLog.LIZ("UnityRecorderAdapter", "reset");
    }

    public boolean setUnityVersion(int i) {
        this.mUnityVersion = i;
        return true;
    }

    public static void nativeRecordTexture(int i) throws JSONException {
        getInstance().recordTexture(i);
    }

    public static void nativeRecordVoiceConfig(String str) {
        getInstance().recordVoiceConfig(str);
    }

    public void onUnitLogInfo(String str) throws JSONException {
        C1784450wQa.LIZ().getClass();
        C1784450wQa.LJ(31000, str);
    }

    public void setStopListener(StopListener stopListener) {
        RecorderLog.LIZ("UnityRecorderAdapter", "#setStopListener");
        this.mStopListener = stopListener;
    }

    public void setAudioEngineType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioEngineType, type = ");
        sb.append(i);
        RecorderLog.LIZ("UnityRecorderAdapter", StringBuilderCache.release(sb));
        this.audioEngineType = i;
    }

    public void setScreenOrientation(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScreenOrientation, isPortrait = ");
        sb.append(z);
        RecorderLog.LIZ("UnityRecorderAdapter", StringBuilderCache.release(sb));
    }

    private void recordVoiceConfig(String str) {
        UnityAudioSource unityAudioSource = this.mAudioSource;
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("UnityAudioSource", O.C("UnityAudioSource : recordVoiceConfig：", str));
        }
        UnityAudioSource.UnityAudioConfig unityAudioConfig = new UnityAudioSource.UnityAudioConfig();
        try {
            int iOptInt = new JSONObject(str).optInt("sampleRate", 44100);
            unityAudioConfig.sampleRate = iOptInt;
            unityAudioSource.LJ = iOptInt;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.au.unity.UnityAudioSource", "recordVoiceConfig", "org/json/JSONException", ProfileManager.VERSION);
            String message = e.getMessage();
            RecorderLog.ILogger iLogger = RecorderLog.LIZ;
            if (iLogger != null) {
                iLogger.w("ByteREC[Java]", message, null);
            }
        }
        UnityAudioSource.UnityAudioListener unityAudioListener = unityAudioSource.LIZJ;
        if (unityAudioListener != null) {
            unityAudioListener.onAudioConfig(unityAudioConfig);
        }
    }

    public void startRecordV2(String str) throws JSONException {
        WindowManager windowManager;
        RecorderLog.LIZ("UnityRecorderAdapter", O.C("startRecordV2：", str));
        C1799680wp9 c1799680wp9 = new C1799680wp9();
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optInt("enableAudio", 0);
            c1799680wp9.LIZ = jSONObject.optInt("sampleRate", 48000);
            c1799680wp9.LIZIZ = jSONObject.optInt("screenWidth", 0);
            c1799680wp9.LIZJ = jSONObject.optInt("screenHeight", 0);
            c1799680wp9.LIZLLL = jSONObject.optInt("resolution", 2);
            c1799680wp9.LJ = jSONObject.optInt("colorSpace", 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ada.unity.UnityRecorderAdapter", "startRecordV2", "org/json/JSONException", ProfileManager.VERSION);
            String message = e.getMessage();
            C1784450wQa.LIZ();
            C1784450wQa.LJ(32000, message);
            RecorderLog.ILogger iLogger = RecorderLog.LIZ;
            if (iLogger != null) {
                iLogger.e("ByteREC[Java]", message, null);
            }
        }
        if ((c1799680wp9.LIZIZ == 0 || c1799680wp9.LIZJ == 0) && (windowManager = (WindowManager) GRecorderSDK.LIZ.getSystemService("window")) != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            c1799680wp9.LIZIZ = displayMetrics.widthPixels;
            c1799680wp9.LIZJ = displayMetrics.heightPixels;
        }
        VideoConfig videoConfigCreateVideoConfig = VideoConfig.createVideoConfig(c1799680wp9.LIZLLL, c1799680wp9.LIZIZ, c1799680wp9.LIZJ);
        videoConfigCreateVideoConfig.LJI = c1799680wp9.LJ;
        IEncoder iEncoder = this.mRecorder.LJIIIIZZ;
        if (iEncoder != null) {
            iEncoder.LJFF(videoConfigCreateVideoConfig);
        }
        AudioConfig audioConfig = new AudioConfig();
        int i = c1799680wp9.LIZ;
        audioConfig.sampleRate = i;
        audioConfig.channelCount = 2;
        audioConfig.bitRate = i * 2 * 16;
        IEncoder iEncoder2 = this.mRecorder.LJIIIIZZ;
        if (iEncoder2 != null) {
            iEncoder2.LJI(audioConfig);
        }
        this.mRecorder.LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void recordTexture(int i) throws JSONException {
        InterfaceC1784410wQW interfaceC1784410wQW;
        HandlerC1784310wQM handlerC1784310wQM;
        long jNanoTime = (System.nanoTime() - this.mStartTimeNanos) - mTotalPauseTimeNanos;
        UnityRecorderV2 unityRecorderV2 = this.mRecorder;
        if (RecorderLog.LIZJ()) {
            unityRecorderV2.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordTexture: timestampNs=");
            sb.append(jNanoTime);
            RecorderLog.LIZ("UnityRecorderV2", StringBuilderCache.release(sb));
        }
        C1784370wQS c1784370wQS = unityRecorderV2.LIZIZ;
        if (c1784370wQS != null) {
            if (RecorderLog.LIZJ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Frame loop interval(ns):");
                sb2.append(jNanoTime - c1784370wQS.LIZLLL);
                RecorderLog.LIZ("GlRecorderCore", StringBuilderCache.release(sb2));
            }
            long j = c1784370wQS.LIZLLL;
            if (j > 0 && jNanoTime - j < c1784370wQS.LIZJ) {
                if (RecorderLog.LIZJ()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Frame interval loop drop frame:");
                    sb3.append(jNanoTime - c1784370wQS.LIZLLL);
                    sb3.append("<");
                    sb3.append(c1784370wQS.LIZJ);
                    RecorderLog.LIZ("GlRecorderCore", StringBuilderCache.release(sb3));
                    return;
                }
                return;
            }
            c1784370wQS.LIZLLL = jNanoTime;
            if (c1784370wQS.LIZ > 0) {
                int i2 = c1784370wQS.LIZ;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("error to start,unknown status ");
                            sb4.append(c1784370wQS.LIZ);
                            RecorderLog.LIZIZ("GlRecorderCore", StringBuilderCache.release(sb4));
                            IRecorderListener iRecorderListener = c1784370wQS.LJ;
                            if (iRecorderListener == null) {
                                return;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("GLRecorder: unknown status ");
                            sb5.append(c1784370wQS.LIZ);
                            iRecorderListener.onError(-2, StringBuilderCache.release(sb5));
                            return;
                        }
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("GlRecorderCore", "RESUME recording");
                        }
                        RunnableC1784320wQN runnableC1784320wQN = c1784370wQS.LIZIZ;
                        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
                        HandlerC1784310wQM handlerC1784310wQM2 = runnableC1784320wQN.o;
                        if (handlerC1784310wQM2 != null) {
                            handlerC1784310wQM2.sendMessage(handlerC1784310wQM2.obtainMessage(4, eGLContextEglGetCurrentContext));
                        }
                        c1784370wQS.LIZ = 1;
                        IRecorderListener iRecorderListener2 = c1784370wQS.LJ;
                        if (iRecorderListener2 == null) {
                            return;
                        }
                        iRecorderListener2.onResume();
                        return;
                    }
                    if (RecorderLog.LIZJ()) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("onFrame recording:");
                        sb6.append(i);
                        RecorderLog.LIZ("GlRecorderCore", StringBuilderCache.release(sb6));
                    }
                    RunnableC1784320wQN runnableC1784320wQN2 = c1784370wQS.LIZIZ;
                    if (runnableC1784320wQN2.q && (handlerC1784310wQM = runnableC1784320wQN2.o) != null) {
                        handlerC1784310wQM.sendMessage(handlerC1784310wQM.obtainMessage(3, i, 0, null));
                    }
                    RunnableC1784320wQN runnableC1784320wQN3 = c1784370wQS.LIZIZ;
                    if (!runnableC1784320wQN3.q) {
                        return;
                    }
                    if (runnableC1784320wQN3.s && runnableC1784320wQN3.k != null && runnableC1784320wQN3.j != null && runnableC1784320wQN3.l != null) {
                        if (jNanoTime == 0) {
                            RecorderLog.LJI("GlesTextureReader", "HEY: got SurfaceTexture with timestamp of zero");
                            C1784450wQa.LIZ().LIZIZ(0, 11200, jNanoTime / 1000, null);
                            return;
                        }
                        HandlerC1784310wQM handlerC1784310wQM3 = runnableC1784320wQN3.o;
                        if (handlerC1784310wQM3 == null) {
                            return;
                        }
                        handlerC1784310wQM3.sendMessage(handlerC1784310wQM3.obtainMessage(2, (int) (jNanoTime >> 32), (int) jNanoTime, null));
                        if (runnableC1784320wQN3.x == null || (interfaceC1784410wQW = runnableC1784320wQN3.w) == null) {
                            return;
                        }
                        ((UnityRecorderV2) interfaceC1784410wQW).LIZ(0, 0L, null, 0);
                        return;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("onFrame when Reader stopped. mRunning = ");
                    sb7.append(runnableC1784320wQN3.s);
                    sb7.append(" , mEglCore = ");
                    sb7.append(runnableC1784320wQN3.k);
                    sb7.append(" , mInputWindowSurface = ");
                    sb7.append(runnableC1784320wQN3.j);
                    sb7.append(" , mFullScreen = ");
                    sb7.append(runnableC1784320wQN3.l);
                    RecorderLog.LJI("GlesTextureReader", StringBuilderCache.release(sb7));
                    int i3 = runnableC1784320wQN3.u + 1;
                    runnableC1784320wQN3.u = i3;
                    if (i3 != 100) {
                        return;
                    }
                    RecorderLog.LIZIZ("GlesTextureReader", "onFrame when Reader stopped 100 times,release and quit current thread loop.");
                    if (runnableC1784320wQN3.v != null) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("mThread.state:");
                        sb8.append(runnableC1784320wQN3.v.getState());
                        RecorderLog.LIZIZ("GlesTextureReader", StringBuilderCache.release(sb8));
                    }
                    C1784450wQa.LIZ().LIZIZ(0, 11100, jNanoTime / 1000, "GLReader stopped 100 times");
                    if (RecorderLog.LIZJ()) {
                        RecorderLog.LIZ("GlesTextureReader", "#onThreadNotResponseErr");
                    }
                    try {
                        if (runnableC1784320wQN3.v == null) {
                            return;
                        }
                        try {
                            runnableC1784320wQN3.q = false;
                            runnableC1784320wQN3.LJ();
                            runnableC1784320wQN3.v.interrupt();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.gre3.gra3.ope44.rea1.GlesTextureReader", "onThreadNotResponseErr", "java/lang/Exception", ProfileManager.VERSION);
                            RecorderLog.LIZIZ("GlesTextureReader", "onThreadNotResponseErr exception:" + e.getMessage());
                            if (RecorderLog.LIZJ()) {
                            }
                        }
                        return;
                    } finally {
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("GlesTextureReader", "#onThreadNotResponseErr Ready = mRunning = false;");
                        }
                        runnableC1784320wQN3.s = false;
                        runnableC1784320wQN3.r = true;
                        runnableC1784320wQN3.o = null;
                        runnableC1784320wQN3.v = null;
                    }
                }
                if (RecorderLog.LIZJ()) {
                    RecorderLog.LIZ("GlRecorderCore", "START recording");
                }
                RunnableC1784320wQN runnableC1784320wQN4 = c1784370wQS.LIZIZ;
                if (RecorderLog.LIZJ()) {
                    runnableC1784320wQN4.getClass();
                    RecorderLog.LIZ("GlesTextureReader", "Encoder: startRecording()");
                }
                runnableC1784320wQN4.u = 0;
                if (runnableC1784320wQN4.s) {
                    RecorderLog.LIZIZ("GlesTextureReader", "Encoder thread already running");
                } else {
                    runnableC1784320wQN4.p = EGL14.eglGetCurrentContext();
                    runnableC1784320wQN4.s = true;
                    runnableC1784320wQN4.r = false;
                    if (runnableC1784320wQN4.v == null) {
                        runnableC1784320wQN4.v = new TransmitThread(runnableC1784320wQN4, "GlesTextureReader");
                        ThreadMethodProxy.start(runnableC1784320wQN4.v);
                    } else {
                        HandlerC1784310wQM handlerC1784310wQM4 = runnableC1784320wQN4.o;
                        if (handlerC1784310wQM4 != null) {
                            handlerC1784310wQM4.sendMessage(handlerC1784310wQM4.obtainMessage(0, EGL14.eglGetCurrentContext()));
                            runnableC1784320wQN4.q = true;
                        }
                    }
                }
                c1784370wQS.LIZ = 2;
                IRecorderListener iRecorderListener3 = c1784370wQS.LJ;
                if (iRecorderListener3 == null) {
                    return;
                }
                iRecorderListener3.onStart();
                return;
            }
            if (RecorderLog.LIZJ()) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("switch (mRecordingStatus):");
                sb9.append(c1784370wQS.LIZ);
                RecorderLog.LIZ("GlRecorderCore", StringBuilderCache.release(sb9));
            }
            int i4 = c1784370wQS.LIZ;
            if (i4 == 0) {
                return;
            }
            if (i4 != 1 && i4 != 3) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("error to stop,unknown status ");
                sb10.append(c1784370wQS.LIZ);
                RecorderLog.LIZIZ("GlRecorderCore", StringBuilderCache.release(sb10));
                IRecorderListener iRecorderListener4 = c1784370wQS.LJ;
                if (iRecorderListener4 == null) {
                    return;
                }
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("GLRecorder: unknown status ");
                sb11.append(c1784370wQS.LIZ);
                iRecorderListener4.onError(-3, StringBuilderCache.release(sb11));
                return;
            }
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("GlRecorderCore", "STOP recording");
            }
            c1784370wQS.LIZIZ.LJFF();
            c1784370wQS.LIZ = 0;
            IRecorderListener iRecorderListener5 = c1784370wQS.LJ;
            if (iRecorderListener5 == null) {
                return;
            }
            iRecorderListener5.onStop();
        }
    }

    private void callUnityMethod(String str, String str2) {
        UnityPlayer.UnitySendMessage("ByteREC", str, str2);
    }

    private void sendApplicationPauseStatus(boolean z, long j) {
        getRecorder().LIZIZ.LIZIZ.getClass();
        if (z) {
            RunnableC1784320wQN.B = System.nanoTime();
        } else {
            if (RunnableC1784320wQN.B <= 0) {
                return;
            }
            RunnableC1784320wQN.C += System.nanoTime() - RunnableC1784320wQN.B;
            RunnableC1784320wQN.B = 0L;
        }
    }

    public static void nativeSendApplicationPauseStatus(boolean z, long j) {
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nativeSendApplicationPauseStatus:");
            sb.append(z);
            sb.append(", time=");
            sb.append(j);
            RecorderLog.LIZ("UnityRecorderAdapter", StringBuilderCache.release(sb));
        }
        getInstance().sendApplicationPauseStatus(z, j);
        if (z) {
            mLastPauseTimeNanos = System.nanoTime();
        } else {
            if (mLastPauseTimeNanos <= 0) {
                return;
            }
            mTotalPauseTimeNanos += System.nanoTime() - mLastPauseTimeNanos;
            mLastPauseTimeNanos = 0L;
        }
    }

    public static void nativeRecordBitmap(int i, int i2, byte[] bArr, int i3) throws JSONException {
        getInstance().recordBitmap(i, i2, bArr, i3);
    }

    public static void nativeRecordVoice(int i, byte[] bArr, int i2, int i3) throws JSONException {
        getInstance().recordVoice(i, bArr, i2, 2, i3);
    }

    private void recordBitmap(int i, int i2, byte[] bArr, int i3) throws JSONException {
        int i4;
        int i5;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        int i6;
        final UnityRecorderV2 unityRecorderV2 = this.mRecorder;
        unityRecorderV2.getClass();
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("UnityRecorderV2", "UnityRecorder : recordBitmap method call");
        }
        if (bArr != null && i3 > 0) {
            C1784440wQZ.LIZIZ("UnityRecorder#rgb2Bitmap");
            int length = bArr.length;
            int i7 = 1;
            if (length == 0) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
            } else {
                if (length % 3 != 0) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                int i8 = (length / 3) + i4;
                int[] iArr = new int[i8];
                if (i4 == 0) {
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 * 3;
                        iArr[i9] = C1799920wpX.LIZ(bArr[i10 + 2]) | (C1799920wpX.LIZ(bArr[i10]) << 16) | (C1799920wpX.LIZ(bArr[i10 + 1]) << 8) | ViewCompat.MEASURED_STATE_MASK;
                    }
                } else {
                    int i11 = 0;
                    while (true) {
                        i5 = i8 - 1;
                        if (i11 >= i5) {
                            break;
                        }
                        int i12 = i11 * 3;
                        iArr[i11] = C1799920wpX.LIZ(bArr[i12 + 2]) | (C1799920wpX.LIZ(bArr[i12]) << 16) | (C1799920wpX.LIZ(bArr[i12 + 1]) << 8) | ViewCompat.MEASURED_STATE_MASK;
                        i11++;
                    }
                    iArr[i5] = -16777216;
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, 0, i, i, i2, Bitmap.Config.ARGB_8888);
            }
            Matrix matrix = new Matrix();
            matrix.setRotate(180);
            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), matrix, false);
            if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            }
            C1784440wQZ.LIZJ("UnityRecorder#rgb2Bitmap");
            long jLIZJ = C1784440wQZ.LIZJ("UnityRecorder#capture");
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 != null) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            if (!unityRecorderV2.LIZJ.isStarted() && !unityRecorderV2.LIZJ.isStopping()) {
                i7 = 0;
            }
            SDKMonitor sDKMonitor = C1799610wp2.LIZ;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "unity");
                jSONObject.put("status", i6);
                jSONObject.put("is_recording", i7);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("duration", jLIZJ);
                C1799610wp2.LIZ("grecorder_duration_capture", jSONObject, jSONObject2, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.Monitor", "reportCaptureDurationEvent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 == null) {
                unityRecorderV2.LIZLLL.post(new Runnable() { // from class: X.0wp8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IRecorderListener iRecorderListener = unityRecorderV2.LJII;
                        if (iRecorderListener != null) {
                            iRecorderListener.onError(-4, "UnityRecorder: capture bitmap is null.");
                        }
                    }
                });
            } else {
                unityRecorderV2.LIZLLL.post(new Runnable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2) { // from class: X.0wpA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getClass();
                    }
                });
            }
        }
    }

    public static void nativeRecordVoice(int i, float[] fArr, int i2, int i3, int i4) {
        getInstance().recordVoice(i, fArr, i2, i3, i4);
    }

    public static void nativeRecordVoiceV2(int i, byte[] bArr, int i2, int i3, int i4) throws JSONException {
        getInstance().recordVoice(i, bArr, i2, i3, i4);
    }

    private void recordVoice(int i, byte[] bArr, int i2, int i3, int i4) throws JSONException {
        long j = this.mSamples;
        UnityAudioSource unityAudioSource = this.mAudioSource;
        long j2 = (((j * 1000) * 1000) * 1000) / unityAudioSource.LJ;
        this.mSamples = j + (i2 / (i3 * i));
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnityAudioSource : recordVoice[B],channels:");
            sb.append(i);
            sb.append(",length:");
            sb.append(i2);
            sb.append(", timestampNs:");
            sb.append(j2);
            RecorderLog.LIZ("UnityAudioSource", StringBuilderCache.release(sb));
        }
        UnityAudioSource.UnityAudioListener unityAudioListener = unityAudioSource.LIZJ;
        if (unityAudioListener != null) {
            unityAudioListener.onAudioRead(i, bArr, i2, i4);
        }
        IEncoder iEncoder = unityAudioSource.LIZIZ;
        if (iEncoder != null) {
            iEncoder.LJII(bArr, i2, j2);
        } else {
            C1784450wQa.LIZ().LIZLLL(1, 22100, j2 / 1000);
        }
    }

    private void recordVoice(int i, float[] fArr, int i2, int i3, int i4) {
        long j = this.mSamples;
        UnityAudioSource unityAudioSource = this.mAudioSource;
        long j2 = (((j * 1000) * 1000) * 1000) / unityAudioSource.LJ;
        this.mSamples = j + (fArr.length / i);
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnityAudioSource : recordVoice[F],channels:");
            sb.append(i);
            sb.append(",length:");
            sb.append(i2);
            sb.append(", timestampNs:");
            sb.append(j2);
            RecorderLog.LIZ("UnityAudioSource", StringBuilderCache.release(sb));
        }
        UnityAudioSource.UnityAudioListener unityAudioListener = unityAudioSource.LIZJ;
        if (unityAudioListener != null) {
            unityAudioListener.onAudioRead(i, fArr, i2, i3);
        }
        IEncoder iEncoder = unityAudioSource.LIZIZ;
        if (iEncoder != null) {
            iEncoder.LIZLLL(j2, fArr, i, i2);
        }
        float[] fArr2 = this.nativeBuffer;
        if (fArr2 == null || fArr2.length != i4) {
            float[] fArr3 = new float[i4];
            this.nativeBuffer = fArr3;
            injectAudioBufferToNative(fArr3);
        }
    }
}
