package com.lynx.canvas.live;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonAudioModule;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonLiveModule;
import com.lynx.canvas.live.KryptonDefaultLiveModule;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public class KryptonDefaultLiveModule extends KryptonLiveModule {
    public int mCacheFrameCount;
    public String mCanvasName;
    public int mCaptureFPS;
    public volatile boolean mCaptureMicrophone;
    public boolean mFlipY;
    public boolean mHasAudioEngine;
    public volatile boolean mHasBootstrap;
    public boolean mHasFirstAudioFrame;
    public boolean mHasFirstVideoFrame;
    public volatile boolean mHasPendingStartRequest;
    public int mHeight;
    public KryptonApp mKryptonApp;
    public long mNativePtr;
    public Handler mRuntimeHandler;
    public int mWidth;
    public volatile float mBackgroundVolume = 0.65f;
    public volatile float mMicrophoneVolume = 1.1f;

    public static native long nativeCreateInstance(Object obj, long j, String str, int i, int i2, boolean z);

    public static native void nativeDestroyInstance(long j);

    public static native void nativeFlushCapture(long j, Object obj, Object obj2);

    public static native void nativePostStartAudioEngine(long j, long j2, float f, boolean z, float f2);

    public static native void nativeSetBackgroundVolume(long j, float f);

    public static native void nativeSetEnableCaptureMicrophone(long j, boolean z);

    public static native void nativeSetMicrophoneVolume(long j, float f);

    public static native boolean nativeStart(long j, int i, int i2);

    public static native boolean nativeStop(long j);

    private synchronized void postStartAudioEngine() {
        nativePostStartAudioEngine(this.mNativePtr, this.mKryptonApp.getJsEnv(), this.mBackgroundVolume, this.mCaptureMicrophone, this.mMicrophoneVolume);
    }

    @Override // com.lynx.canvas.KryptonLiveModule
    public void stopCapture() {
        this.mHasPendingStartRequest = false;
        if (!this.mHasBootstrap) {
            KryptonLLog.i("KryptonLive", "startCapture schedule has been canceled");
        } else {
            runOnJS(new Runnable() { // from class: X.1Gxl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.mNativePtr != 0) {
                        KryptonLLog.i("KryptonLive", "stop capture");
                        KryptonDefaultLiveModule.nativeStop(this.a.mNativePtr);
                    }
                }
            });
        }
    }

    private boolean tryToStartAudioEngine() {
        if (this.mHasAudioEngine) {
            KryptonLLog.i("KryptonLive", "audio engine has already been loaded");
            postStartAudioEngine();
            return true;
        }
        KryptonAudioModule kryptonAudioModule = (KryptonAudioModule) this.mKryptonApp.getModule(KryptonAudioModule.class);
        if (kryptonAudioModule == null) {
            KryptonLLog.e("KryptonLive", "audio module is null");
            return false;
        }
        boolean zStartAudioEngine = kryptonAudioModule.startAudioEngine(this.mKryptonApp);
        this.mHasAudioEngine = zStartAudioEngine;
        if (!zStartAudioEngine) {
            KryptonLLog.e("KryptonLive", "start audio engine by audio module failed");
            return false;
        }
        postStartAudioEngine();
        KryptonLLog.i("KryptonLive", "load audio engine success");
        return true;
    }

    @Override // com.lynx.canvas.KryptonModule
    public synchronized void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on destroy ");
        sb.append(this.mNativePtr);
        KryptonLLog.i("KryptonLive", StringBuilderCache.release(sb));
        this.mHasPendingStartRequest = false;
        this.mHasBootstrap = false;
        long j = this.mNativePtr;
        if (j != 0) {
            nativeDestroyInstance(j);
            this.mNativePtr = 0L;
        }
    }

    public void createNativeAndStartIfNeeded() {
        if (this.mHasBootstrap && this.mHasPendingStartRequest) {
            if (this.mNativePtr == 0) {
                this.mNativePtr = nativeCreateInstance(this, this.mKryptonApp.newNativeWeakPtr(), this.mCanvasName, this.mCaptureFPS, this.mCacheFrameCount, this.mFlipY);
            }
            if (this.mNativePtr == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create native instance failed for ");
                sb.append(this.mCanvasName);
                sb.append(" ");
                sb.append(this.mCacheFrameCount);
                KryptonLLog.e("KryptonLive", StringBuilderCache.release(sb));
                return;
            }
            if (!tryToStartAudioEngine()) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create native instance ");
            sb2.append(this.mNativePtr);
            sb2.append(" success for ");
            sb2.append(this.mCanvasName);
            sb2.append(" ");
            sb2.append(this.mCacheFrameCount);
            KryptonLLog.i("KryptonLive", StringBuilderCache.release(sb2));
            nativeStart(this.mNativePtr, this.mWidth, this.mHeight);
            this.mHasPendingStartRequest = false;
        }
    }

    private void runOnJS(Runnable runnable) {
        this.mRuntimeHandler.post(runnable);
    }

    @Override // com.lynx.canvas.KryptonModule
    public void onBootstrap(KryptonApp kryptonApp) {
        if (this.mHasBootstrap) {
            KryptonLLog.w("KryptonLive", "onBootstrap has already been called.");
            return;
        }
        KryptonLLog.i("KryptonLive", "on boot strap");
        this.mKryptonApp = kryptonApp;
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "KryptonDefaultLiveModule_onBootstrap_mRuntimeHandler");
        this.mRuntimeHandler = transmitHandler;
        this.mHasBootstrap = true;
        createNativeAndStartIfNeeded();
    }

    @Override // com.lynx.canvas.KryptonLiveModule
    public void setBackgroundVolume(final float f) {
        this.mBackgroundVolume = f;
        if (!this.mHasBootstrap) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBackgroundVolume ");
            sb.append(f);
            sb.append(", value will be used on start audio engine");
            KryptonLLog.i("KryptonLive", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setBackgroundVolume ");
        sb2.append(f);
        KryptonLLog.i("KryptonLive", StringBuilderCache.release(sb2));
        runOnJS(new Runnable() { // from class: X.1Gxm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                KryptonDefaultLiveModule kryptonDefaultLiveModule = this.b;
                long j = kryptonDefaultLiveModule.mNativePtr;
                if (j != 0 && kryptonDefaultLiveModule.mHasAudioEngine) {
                    KryptonDefaultLiveModule.nativeSetBackgroundVolume(j, f);
                }
            }
        });
    }

    @Override // com.lynx.canvas.KryptonLiveModule
    public void setEnableCaptureMicrophone(final boolean z) {
        this.mCaptureMicrophone = z;
        if (!this.mHasBootstrap) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setEnableCaptureMicrophone ");
            sb.append(z);
            sb.append(", value will be used on start audio engine");
            KryptonLLog.i("KryptonLive", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setEnableCaptureMicrophone ");
        sb2.append(z);
        KryptonLLog.i("KryptonLive", StringBuilderCache.release(sb2));
        runOnJS(new Runnable() { // from class: X.1Gxo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                KryptonDefaultLiveModule kryptonDefaultLiveModule = this.b;
                long j = kryptonDefaultLiveModule.mNativePtr;
                if (j != 0 && kryptonDefaultLiveModule.mHasAudioEngine) {
                    KryptonDefaultLiveModule.nativeSetEnableCaptureMicrophone(j, z);
                }
            }
        });
    }

    @Override // com.lynx.canvas.KryptonLiveModule
    public void setMicrophoneVolume(final float f) {
        this.mMicrophoneVolume = f;
        if (!this.mHasBootstrap) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMicrophoneVolume ");
            sb.append(f);
            sb.append(", value will be used on start audio engine");
            KryptonLLog.i("KryptonLive", StringBuilderCache.release(sb));
            return;
        }
        runOnJS(new Runnable() { // from class: X.1Gxn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                KryptonDefaultLiveModule kryptonDefaultLiveModule = this.b;
                long j = kryptonDefaultLiveModule.mNativePtr;
                if (j != 0 && kryptonDefaultLiveModule.mHasAudioEngine) {
                    KryptonDefaultLiveModule.nativeSetMicrophoneVolume(j, f);
                }
            }
        });
    }

    @Override // com.lynx.canvas.KryptonLiveModule
    public synchronized void flushCapture(KryptonLiveModule.IVideoFrameListener iVideoFrameListener, KryptonLiveModule.IAudioSampleListener iAudioSampleListener) {
        long j = this.mNativePtr;
        if (j != 0) {
            if (!this.mHasAudioEngine) {
                iAudioSampleListener = null;
            }
            nativeFlushCapture(j, iVideoFrameListener, iAudioSampleListener);
        }
    }

    private void onVideoFrame(Object obj, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return;
        }
        if (!this.mHasFirstVideoFrame) {
            this.mHasFirstVideoFrame = true;
            KryptonLLog.i("KryptonLive", "first onVideoFrame with buffer");
        }
        byteBuffer.position(0);
        if (obj != null) {
            ((KryptonLiveModule.IVideoFrameListener) obj).onVideoFrame(byteBuffer, this.mWidth, this.mHeight);
        }
    }

    private void onAudioSample(Object obj, ByteBuffer byteBuffer, int i) {
        if (byteBuffer == null) {
            return;
        }
        if (!this.mHasFirstAudioFrame) {
            this.mHasFirstAudioFrame = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first onAudioSample length ");
            sb.append(i);
            KryptonLLog.i("KryptonLive", StringBuilderCache.release(sb));
        }
        byteBuffer.position(0);
        byteBuffer.limit(i);
        if (obj != null) {
            ((KryptonLiveModule.IAudioSampleListener) obj).onAudioSample(byteBuffer, i);
        }
    }

    @Override // com.lynx.canvas.KryptonLiveModule
    public boolean startCapture(int i, int i2, int i3, String str, int i4, boolean z) {
        if (i > 0 && i2 > 0 && i3 > 0) {
            this.mWidth = i;
            this.mHeight = i2;
            this.mCaptureFPS = i3;
            this.mCanvasName = str;
            this.mCacheFrameCount = i4;
            this.mFlipY = z;
            this.mHasFirstVideoFrame = false;
            this.mHasFirstAudioFrame = false;
            this.mHasPendingStartRequest = true;
            if (!this.mHasBootstrap) {
                KryptonLLog.i("KryptonLive", "startCapture scheduled, capture will be started on bootstrap");
                return true;
            }
            runOnJS(new Runnable() { // from class: X.1Gxp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.createNativeAndStartIfNeeded();
                }
            });
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCapture failed with wrong params: with = ");
        sb.append(i);
        sb.append(", height = ");
        sb.append(i2);
        sb.append(", fps ");
        sb.append(i3);
        KryptonLLog.e("KryptonLive", StringBuilderCache.release(sb));
        return false;
    }
}
