package com.bytedance.minigame.merge.app.minigame.live.impl;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook;
import com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveStreamManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.Library;
import com.libyuv.util.YuvUtil;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLiveModule;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class GameLiveStreamManagerLynxKrypton implements ILiveStreamManager {
    public static boolean sIsYuvInited;
    public final AudioCapture mAudioCapture;
    public int mCaptureHeight;
    public CaptureRunnable mCaptureRunnable;
    public HandlerThread mCaptureThread;
    public Handler mCaptureThreadHandler;
    public int mCaptureWidth;
    public int mFPS;
    public final KryptonLiveModule mKryptonLiveModule;
    public ILiveCoreFunctionHook mLiveCore;
    public final Reporter mReporter;
    public final VideoCapture mVideoCapture;

    public class AudioCapture implements KryptonLiveModule.IAudioSampleListener {
        public ByteBuffer mAudio10MSByteBuffer;
        public long mAudioFrameCountForLog;
        public ByteBuffer mCacheAudioByteBuffer;
        public int mCacheSampleSize;
        public long mPresentationTimeMillis;

        public void onEnd() {
            this.mCacheAudioByteBuffer.clear();
        }

        public void onStart() {
            this.mPresentationTimeMillis = SystemClock.uptimeMillis();
        }

        public AudioCapture() {
            this.mCacheAudioByteBuffer = ByteBuffer.allocateDirect(1764);
            this.mAudio10MSByteBuffer = ByteBuffer.allocateDirect(1764);
        }

        private void pushBufferToLiveCore(ByteBuffer byteBuffer) {
            byteBuffer.position(0);
            GameLiveStreamManagerLynxKrypton.this.mLiveCore.pushAudioFrame(byteBuffer, 44100, 2, 16, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, this.mPresentationTimeMillis * 1000);
        }

        private void logAudioSample(int i) {
            long j = this.mAudioFrameCountForLog;
            this.mAudioFrameCountForLog = 1 + j;
            if (j % PageSessionHandleDelay.DEFAULT == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("audioSample: ");
                sb.append(i);
                sb.append(" time:");
                sb.append(this.mPresentationTimeMillis);
                BdpLogger.i("LynxKryptonLive", StringBuilderCache.release(sb));
            }
        }

        @Override // com.lynx.canvas.KryptonLiveModule.IAudioSampleListener
        public void onAudioSample(ByteBuffer byteBuffer, int i) {
            logAudioSample(i);
            int i2 = 0;
            for (int i3 = this.mCacheSampleSize + (i / 4); i3 >= 441; i3 -= 441) {
                ByteBuffer byteBuffer2 = this.mAudio10MSByteBuffer;
                byteBuffer2.clear();
                int i4 = this.mCacheSampleSize * 4;
                if (i4 > 0) {
                    this.mCacheAudioByteBuffer.position(0);
                    this.mCacheAudioByteBuffer.limit(i4);
                    byteBuffer2.put(this.mCacheAudioByteBuffer);
                    this.mCacheAudioByteBuffer.clear();
                    this.mCacheAudioByteBuffer.limit(1764);
                    this.mCacheSampleSize = 0;
                }
                byteBuffer.position(i2);
                i2 += 1764 - i4;
                byteBuffer.limit(i2);
                byteBuffer2.put(byteBuffer);
                byteBuffer2.flip();
                pushBufferToLiveCore(byteBuffer2);
                this.mPresentationTimeMillis += 10;
            }
            if (i > i2) {
                byteBuffer.position(i2);
                byteBuffer.limit(i);
                this.mCacheAudioByteBuffer.put(byteBuffer);
                this.mCacheSampleSize += (i - i2) / 4;
            }
        }
    }

    public class VideoCapture implements KryptonLiveModule.IVideoFrameListener {
        public byte[] mCacheRGBAByteArray;
        public ByteBuffer mCacheVideoPushFrameByteBuffer;
        public byte[] mCacheYUVByteArray;
        public long mVideoFrameCount;

        public void onEnd() {
            this.mVideoFrameCount = 0L;
        }

        public void onStart() {
            allocateRGBAByteArray();
            allocateYUVByteArrayAndBuffer();
        }

        private void allocateRGBAByteArray() {
            GameLiveStreamManagerLynxKrypton gameLiveStreamManagerLynxKrypton = GameLiveStreamManagerLynxKrypton.this;
            int i = gameLiveStreamManagerLynxKrypton.mCaptureWidth * gameLiveStreamManagerLynxKrypton.mCaptureHeight * 4;
            byte[] bArr = this.mCacheRGBAByteArray;
            if (bArr == null || bArr.length != i) {
                this.mCacheRGBAByteArray = new byte[i];
            }
        }

        private void pushVideoFrame() {
            this.mCacheVideoPushFrameByteBuffer.position(0);
            GameLiveStreamManagerLynxKrypton gameLiveStreamManagerLynxKrypton = GameLiveStreamManagerLynxKrypton.this;
            gameLiveStreamManagerLynxKrypton.mLiveCore.pushVideoFrame(this.mCacheVideoPushFrameByteBuffer, gameLiveStreamManagerLynxKrypton.mCaptureWidth, gameLiveStreamManagerLynxKrypton.mCaptureHeight, 2, SystemClock.uptimeMillis() * 1000);
        }

        private void allocateYUVByteArrayAndBuffer() {
            GameLiveStreamManagerLynxKrypton gameLiveStreamManagerLynxKrypton = GameLiveStreamManagerLynxKrypton.this;
            int i = ((gameLiveStreamManagerLynxKrypton.mCaptureWidth * gameLiveStreamManagerLynxKrypton.mCaptureHeight) * 3) / 2;
            byte[] bArr = this.mCacheYUVByteArray;
            if (bArr == null || bArr.length != i) {
                this.mCacheYUVByteArray = new byte[i];
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
                this.mCacheVideoPushFrameByteBuffer = byteBufferAllocateDirect;
                byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            }
        }

        public VideoCapture() {
        }

        private void convertAndPushYUVFrame(ByteBuffer byteBuffer) throws JSONException {
            byteBuffer.position(0);
            try {
                byte[] bArr = this.mCacheRGBAByteArray;
                GameLiveStreamManagerLynxKrypton gameLiveStreamManagerLynxKrypton = GameLiveStreamManagerLynxKrypton.this;
                byteBuffer.get(bArr, 0, gameLiveStreamManagerLynxKrypton.mCaptureWidth * gameLiveStreamManagerLynxKrypton.mCaptureHeight * 4);
                long jUptimeMillis = SystemClock.uptimeMillis();
                byte[] bArr2 = this.mCacheRGBAByteArray;
                GameLiveStreamManagerLynxKrypton gameLiveStreamManagerLynxKrypton2 = GameLiveStreamManagerLynxKrypton.this;
                YuvUtil.RGBAToI420(bArr2, gameLiveStreamManagerLynxKrypton2.mCaptureWidth, gameLiveStreamManagerLynxKrypton2.mCaptureHeight, this.mCacheYUVByteArray, true);
                GameLiveStreamManagerLynxKrypton.this.mReporter.onConvertYUVFinish(SystemClock.uptimeMillis() - jUptimeMillis);
                this.mCacheVideoPushFrameByteBuffer.clear();
                this.mCacheVideoPushFrameByteBuffer.put(this.mCacheYUVByteArray);
            } catch (IndexOutOfBoundsException | BufferUnderflowException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.im.gam60", "con1andpusyuvfra", "java/nio/BufferUnderflowException", ProfileManager.VERSION);
                GameLiveStreamManagerLynxKrypton.this.mReporter.onException(e);
            }
        }

        private void logVideoFrame(int i, int i2) {
            long j = this.mVideoFrameCount;
            this.mVideoFrameCount = 1 + j;
            if (j % PageSessionHandleDelay.DEFAULT == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("videoFrame width:");
                sb.append(i);
                sb.append(" height:");
                sb.append(i2);
                BdpLogger.i("LynxKryptonLive", StringBuilderCache.release(sb));
            }
        }

        @Override // com.lynx.canvas.KryptonLiveModule.IVideoFrameListener
        public void onVideoFrame(ByteBuffer byteBuffer, int i, int i2) throws JSONException {
            if (this.mVideoFrameCount == 0) {
                GameLiveStreamManagerLynxKrypton.this.mReporter.onFirstVideoFrame();
            }
            logVideoFrame(i, i2);
            GameLiveStreamManagerLynxKrypton.this.mReporter.onVideoFrame();
            convertAndPushYUVFrame(byteBuffer);
            pushVideoFrame();
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveStreamManager
    public void startMicrophoneCapture() {
        this.mKryptonLiveModule.setEnableCaptureMicrophone(true);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveStreamManager
    public void stopMicrophoneCapture() {
        this.mKryptonLiveModule.setEnableCaptureMicrophone(false);
    }

    public class Reporter {
        public long mConvertYUVIndex;
        public long mConvertYUVTime;
        public long mLastFrameFpsMarkTime;
        public long mLastFrameTime;
        public long mPushEndTime;
        public long mPushStartTime;
        public long mStartVideoPushFrameTime;
        public long mTotalConvertYUVIndex;
        public long mTotalConvertYUVTime;
        public long mTotalFrameIndex;
        public long mVideoFrameIndex;

        public void onFirstVideoFrame() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.mStartVideoPushFrameTime = jUptimeMillis;
            this.mLastFrameFpsMarkTime = jUptimeMillis;
            this.mVideoFrameIndex = 0L;
        }

        public void onVideoFrame() {
            this.mVideoFrameIndex++;
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.mLastFrameTime = jUptimeMillis;
            if (jUptimeMillis - this.mLastFrameFpsMarkTime > 4000) {
                this.mTotalFrameIndex += this.mVideoFrameIndex;
                this.mTotalConvertYUVIndex += this.mConvertYUVIndex;
                this.mTotalConvertYUVTime += this.mConvertYUVTime;
                this.mLastFrameFpsMarkTime = jUptimeMillis;
                this.mVideoFrameIndex = 0L;
                this.mConvertYUVIndex = 0L;
                this.mConvertYUVTime = 0L;
            }
        }

        public void onStart() throws JSONException {
            this.mPushStartTime = SystemClock.uptimeMillis();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pushWidth", GameLiveStreamManagerLynxKrypton.this.mCaptureWidth);
                jSONObject.put("pushHeight", GameLiveStreamManagerLynxKrypton.this.mCaptureHeight);
                jSONObject.put("pushFps", GameLiveStreamManagerLynxKrypton.this.mFPS);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report live start ");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                BdpLogger.i("LynxKryptonLive", StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.im.gam39", "ost", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("report live start error ");
                sb2.append(e.getMessage());
                BdpLogger.e("LynxKryptonLive", StringBuilderCache.release(sb2));
            }
        }

        public void onEnd() throws JSONException {
            if (this.mPushStartTime == -1) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.mPushEndTime = jUptimeMillis;
            long j = (jUptimeMillis - this.mPushStartTime) / 1000;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                if (j != 0) {
                    jSONObject.put("realPushFps", this.mTotalFrameIndex / j);
                }
                long j2 = this.mTotalConvertYUVIndex;
                if (j2 != 0) {
                    jSONObject.put("mConvertYUVTime", this.mTotalConvertYUVTime / j2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report live end ");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                BdpLogger.i("LynxKryptonLive", StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.im.gam39", "oend", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("report live end error ");
                sb2.append(e.getMessage());
                BdpLogger.e("LynxKryptonLive", StringBuilderCache.release(sb2));
            }
            this.mTotalFrameIndex = 0L;
            this.mTotalConvertYUVIndex = 0L;
            this.mTotalConvertYUVTime = 0L;
            this.mPushStartTime = -1L;
            this.mPushEndTime = -1L;
        }

        public Reporter() {
            this.mPushStartTime = -1L;
            this.mPushEndTime = -1L;
        }

        public void onConvertYUVFinish(long j) {
            this.mConvertYUVTime += j;
            this.mConvertYUVIndex++;
        }

        public void onException(Throwable th) throws JSONException {
            StackTraceElement[] stackTrace = th.getStackTrace();
            StringBuilder sb = new StringBuilder();
            if (stackTrace != null) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    sb.append(stackTraceElement);
                    sb.append("\n");
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(th.getMessage());
            sb2.append(sb.toString());
            onError(StringBuilderCache.release(sb2));
        }

        public void onError(String str) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report live error ");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                BdpLogger.e("LynxKryptonLive", StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.im.gam39", "oer", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("report live error ");
                sb2.append(e.getMessage());
                BdpLogger.e("LynxKryptonLive", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveStreamManager
    public void stopStreaming() {
        if (this.mCaptureThread == null) {
            return;
        }
        this.mCaptureThreadHandler.post(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.impl.GameLiveStreamManagerLynxKrypton.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                GameLiveStreamManagerLynxKrypton.this.mVideoCapture.onEnd();
                GameLiveStreamManagerLynxKrypton.this.mAudioCapture.onEnd();
                GameLiveStreamManagerLynxKrypton.this.mReporter.onEnd();
            }
        });
        this.mCaptureThread.quitSafely();
        this.mCaptureThread = null;
        this.mLiveCore.stopStreaming();
        this.mKryptonLiveModule.stopCapture();
    }

    public class CaptureRunnable implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            GameLiveStreamManagerLynxKrypton gameLiveStreamManagerLynxKrypton = GameLiveStreamManagerLynxKrypton.this;
            gameLiveStreamManagerLynxKrypton.mKryptonLiveModule.flushCapture(gameLiveStreamManagerLynxKrypton.mVideoCapture, gameLiveStreamManagerLynxKrypton.mAudioCapture);
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            GameLiveStreamManagerLynxKrypton gameLiveStreamManagerLynxKrypton2 = GameLiveStreamManagerLynxKrypton.this;
            long j = (1000 / gameLiveStreamManagerLynxKrypton2.mFPS) - (jUptimeMillis2 - jUptimeMillis);
            try {
                if (j > 0) {
                    gameLiveStreamManagerLynxKrypton2.mCaptureThreadHandler.postAtTime(gameLiveStreamManagerLynxKrypton2.mCaptureRunnable, SystemClock.uptimeMillis() + j);
                } else {
                    gameLiveStreamManagerLynxKrypton2.mCaptureThreadHandler.post(gameLiveStreamManagerLynxKrypton2.mCaptureRunnable);
                }
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.im.gam126", "ru", "java/lang/RuntimeException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("post capture task error ");
                sb.append(e.toString());
                BdpLogger.i("LynxKryptonLive", StringBuilderCache.release(sb));
            }
        }

        public CaptureRunnable() {
        }
    }

    private boolean ensureYuvEnv() {
        if (!((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).isMiniAppPluginFreeLaunch().booleanValue()) {
            return true;
        }
        try {
            if (!sIsYuvInited) {
                BdpLogger.i("LynxKryptonLive", "Init yuv lib for first time");
                try {
                    try {
                        Library.load("bdp_yuvutil");
                    } catch (Exception unused) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bdp_yuvutil");
                    }
                } catch (Exception unused2) {
                }
                BdpLogger.i("LynxKryptonLive", "Init yuv lib inited");
                sIsYuvInited = true;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.l.im.GameLiveStreamManagerLynxKrypton", "ensureYuvEnv", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveStreamManager
    public void startStreaming() throws JSONException {
        this.mCaptureWidth = this.mLiveCore.getLiveCoreParams().getCaptureWidth();
        this.mCaptureHeight = this.mLiveCore.getLiveCoreParams().getCaptureHeight();
        this.mFPS = this.mLiveCore.getLiveCoreParams().getFps();
        if (!ensureYuvEnv()) {
            this.mReporter.onError("live service start capture failed： yuv init failed");
            return;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LynxKryptonLive");
        this.mCaptureThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.mCaptureThread.getLooper());
        QmiHandler.setName2(transmitHandler, "GameLiveStreamManagerLynxKrypton_startStreaming_mCaptureThreadHandler");
        this.mCaptureThreadHandler = transmitHandler;
        transmitHandler.post(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.impl.GameLiveStreamManagerLynxKrypton.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                GameLiveStreamManagerLynxKrypton.this.mVideoCapture.onStart();
                GameLiveStreamManagerLynxKrypton.this.mAudioCapture.onStart();
                GameLiveStreamManagerLynxKrypton.this.mReporter.onStart();
            }
        });
        CaptureRunnable captureRunnable = new CaptureRunnable();
        this.mCaptureRunnable = captureRunnable;
        this.mCaptureThreadHandler.post(captureRunnable);
        this.mLiveCore.startStreaming();
        if (!this.mKryptonLiveModule.startCapture(this.mCaptureWidth, this.mCaptureHeight, this.mFPS, "miniGame", 2, false)) {
            this.mReporter.onError("live service start capture failed");
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveStreamManager
    public void setBgmVolume(Float f) {
        this.mKryptonLiveModule.setBackgroundVolume(f.floatValue());
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveStreamManager
    public void setMicVolume(Float f) {
        this.mKryptonLiveModule.setMicrophoneVolume(f.floatValue());
    }

    public GameLiveStreamManagerLynxKrypton(Object obj, ILiveCoreFunctionHook iLiveCoreFunctionHook) {
        this.mAudioCapture = new AudioCapture();
        this.mVideoCapture = new VideoCapture();
        this.mReporter = new Reporter();
        BdpLogger.i("LynxKryptonLive", " GameLiveStreamManagerLynxKrypton init");
        this.mKryptonLiveModule = (KryptonLiveModule) ((KryptonApp) obj).getModule(KryptonLiveModule.class);
        this.mLiveCore = iLiveCoreFunctionHook;
    }
}
