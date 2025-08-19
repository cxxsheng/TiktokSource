package com.ss.texturerender;

import O.O;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.texturerender.base.EGLExt;
import com.ss.texturerender.base.EGLRuntime;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectTextureManager;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes47.dex */
public abstract class TextureRenderer implements Handler.Callback {
    public static final String VERSION = "3.236.3";
    public String LOG_TAG;
    public ExecutorService es;
    public RenderCheckDispatcher mCheckDispatcher;
    public EGLRuntime mEGLRuntime;
    public EffectConfig mEffectConfig;
    public EffectConfig mEffectConfigWant;
    public EffectTextureManager mEffectTextureManager;
    public OnEglErrorListener mErrorListener;
    public String mErrorReason;
    public volatile Handler mHandler;
    public final Object mHandlerObject;
    public HandlerThread mHandlerThread;
    public Handler mNotifyHandler;
    public int mRenderDirectly;
    public Object mSetupFence;
    public volatile int mState;
    public OnStateChangeListener mStateChangeListener;
    public int mTexType;
    public TextureFactory mTextureFactory;
    public List<VideoSurfaceTexture> mTextureList;
    public ThreadLocal<ThreadRuntime> mThreadRuntime;
    public int mUpdateSurfaceCount;
    public ReentrantLock mUpdateSurfaceCountLock;

    public interface OnEglErrorListener {
        void onError(int i, String str);
    }

    public interface OnStateChangeListener {
        void onStateChanged(int i);
    }

    public interface OnTextureFocusLossListener {
        void onFocusLoss();
    }

    public static class ThreadRuntime {
        public MyRenderTask renderTask;
        public final Semaphore semaphore;

        public static class MyRenderTask implements Runnable {
            public CallbackRunnable _d_p;
            public HardwareBuffer hardwareBuffer;
            public int[] hardwareBufferRect;
            public Message message;
            public Semaphore semaphore;
            public final int texType;
            public WeakReference<TextureRenderer> textureRenderRef;
            public int fenceFd = -1;
            public final String TAG = TextureRenderLog.getLogTag(this);

            public String toString() {
                return this.TAG;
            }

            public int addReleaseFence() {
                int iAddReleaseFence = EGLExt.addReleaseFence();
                if (iAddReleaseFence < 0) {
                    return -1;
                }
                this.fenceFd = iAddReleaseFence;
                return 0;
            }

            public int syncForRelease() {
                int i = this.fenceFd;
                if (i != -1) {
                    int iSyncForRelease = EGLExt.syncForRelease(i, PageSessionHandleDelay.DEFAULT);
                    this.fenceFd = -1;
                    if (iSyncForRelease < 0) {
                        return -1;
                    }
                    return 0;
                }
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[DONT_GENERATE] */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0067 A[DONT_GENERATE] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x007b A[Catch: Exception -> 0x00b7, all -> 0x00ff, TRY_ENTER, TryCatch #0 {Exception -> 0x00b7, blocks: (B:3:0x0007, B:5:0x0011, B:7:0x0019, B:9:0x0020, B:11:0x0024, B:13:0x0029, B:16:0x0033, B:17:0x003a, B:31:0x007b, B:33:0x0086, B:39:0x00a4, B:41:0x00aa), top: B:64:0x0007, outer: #1 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 286
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.TextureRenderer.ThreadRuntime.MyRenderTask.run():void");
            }

            public void setMessage(Message message) {
                this.message = message;
            }

            public void setSemaphore(Semaphore semaphore) {
                this.semaphore = semaphore;
            }

            public MyRenderTask(TextureRenderer textureRenderer) {
                this.texType = textureRenderer.mTexType;
                this.textureRenderRef = new WeakReference<>(textureRenderer);
            }

            public void setHardwareBuffer(HardwareBuffer hardwareBuffer, int[] iArr) {
                this.hardwareBuffer = hardwareBuffer;
                this.hardwareBufferRect = iArr;
            }
        }

        public ThreadRuntime() {
            this.semaphore = new Semaphore(1, true);
        }
    }

    public abstract void deinitEffectComponents();

    public abstract void deinitGLComponents();

    public VideoSurfaceTexture getExtraVideoSurfaceTexture() {
        return null;
    }

    public Object getOption(Bundle bundle) {
        return null;
    }

    public abstract void handleFrameAvailable(Message message);

    public abstract void handleGLThreadMessage(Message message);

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_texturerender_TextureRenderer_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public abstract void handleSetSurface(Message message);

    public abstract void initGLComponents();

    public abstract void onInternalStateChanged(int i);

    public abstract void updateDisplaySize(int i, int i2);

    public EffectConfig getEffectConfig() {
        return this.mEffectConfig;
    }

    public EffectTextureManager getEffectTextureManager() {
        return this.mEffectTextureManager;
    }

    public String getErrorReason() {
        return this.mErrorReason;
    }

    public int getState() {
        return this.mState;
    }

    public int texType() {
        return this.mTexType;
    }

    public String toString() {
        return this.LOG_TAG;
    }

    private void handleStartRenderCheck() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handleStartRenderCheck");
        if (this.mHandler != null) {
            this.mHandler.sendEmptyMessage(37);
        }
    }

    private void handleStopRenderCheck() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handleStopRenderCheck");
        if (this.mHandler != null) {
            QmiHandler.removeMessages2(this.mHandler, 37);
        }
    }

    public void addUpdateSurfaceCount() {
        this.mUpdateSurfaceCountLock.lock();
        this.mUpdateSurfaceCount++;
        this.mUpdateSurfaceCountLock.unlock();
    }

    public void decUpdateSurfaceCount() {
        this.mUpdateSurfaceCountLock.lock();
        this.mUpdateSurfaceCount--;
        this.mUpdateSurfaceCountLock.unlock();
    }

    public VideoSurface genOffscreenSurface() {
        VideoSurfaceTexture surfaceTexture;
        if (this.mState < 1 || (surfaceTexture = getSurfaceTexture()) == null) {
            return null;
        }
        return surfaceTexture.getOffScreenSurface();
    }

    private VideoSurfaceTexture getSurfaceTexture() {
        int i;
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && (i = this.mTexType) == 0) {
            TextureRenderLog.i(i, this.LOG_TAG, "getSurfaceTexture new");
            return getSurfaceTextureNew();
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "getSurfaceTexture old");
        return getSurfaceTextureOld();
    }

    public void handleCheckFrameCallback() {
        if (this.mCheckDispatcher.isEnabled() && this.mCheckDispatcher.isStarted()) {
            QmiHandler.removeMessages2(this.mHandler, 37);
            this.mCheckDispatcher.checkSurfaceTextureCallbackTime();
            this.mHandler.sendEmptyMessageDelayed(37, 500L);
            return;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handleCheckFrameCallback invalid state");
    }

    public void handleDeinit() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "deinit");
        changeState(0, true);
        deinitEffectComponents();
        deleteTextures();
        deinitGLComponents();
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        if (eGLRuntime != null) {
            eGLRuntime.deinitEGL();
        }
        this.mHandler = null;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "deinit done");
    }

    private boolean isSupportGL3() {
        ActivityManager activityManager;
        ConfigurationInfo deviceConfigurationInfo;
        boolean z = false;
        try {
            Context context = TextureRenderManager.getManager().getContext();
            if (context != null && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && (deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo()) != null) {
                if (deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                    z = true;
                }
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "gles version: " + deviceConfigurationInfo.reqGlEsVersion + ", isSupportGL3: " + z);
                return z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "isSupportGL3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return z;
    }

    public void deleteTextures() {
        synchronized (this.mTextureList) {
            if (this.mTextureList.size() > 0) {
                Iterator<VideoSurfaceTexture> it = this.mTextureList.iterator();
                while (it.hasNext()) {
                    it.next().release(true);
                    it.remove();
                }
            }
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete textures : ");
            sb.append(this.mTextureList.size());
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            this.mTextureFactory.release();
        }
    }

    public ITexture getTexture() {
        try {
            Message messageObtainMessage = this.mHandler.obtainMessage(9);
            Message message = new Message();
            messageObtainMessage.obj = message;
            try {
                synchronized (message) {
                    AsyncStackHandler.sendMessageAtFrontOfQueue(this.mHandler, messageObtainMessage);
                    message.wait(1000L);
                }
                if (message.obj == null) {
                    if (QmiHandler.hasMessages2(this.mHandler, 9)) {
                        this.mErrorReason = "The handler is busy for other operation timeout";
                    } else {
                        this.mErrorReason = "Try modify the wait timeOut";
                    }
                }
                return (ITexture) message.obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "gtex", "java/lang/Exception", ProfileManager.VERSION);
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, O.C("texture render may exit, error:", e.toString()));
                return null;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.texturerender.TextureRenderer", "gtex", "java/lang/Exception", ProfileManager.VERSION);
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "texture render already exit");
            return null;
        }
    }

    public int handleAttachGLContext() {
        if (this.mRenderDirectly == 0) {
            return -1;
        }
        if (this.mThreadRuntime.get() != null) {
            return 0;
        }
        ThreadRuntime threadRuntime = new ThreadRuntime();
        threadRuntime.renderTask = new ThreadRuntime.MyRenderTask(this);
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach runtime = ");
        sb.append(threadRuntime);
        sb.append(" renderTask = ");
        sb.append(threadRuntime.renderTask);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        this.mThreadRuntime.set(threadRuntime);
        return 0;
    }

    public void handleDetachGLContext() {
        if (this.mRenderDirectly == 0) {
            return;
        }
        ThreadRuntime threadRuntime = this.mThreadRuntime.get();
        if (threadRuntime != null) {
            Semaphore semaphore = threadRuntime.semaphore;
            try {
                try {
                    semaphore.acquire();
                    threadRuntime.renderTask.syncForRelease();
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "detach runtime = " + threadRuntime + " renderTask = " + threadRuntime.renderTask);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "handleDetachGLContext", "java/lang/Exception", ProfileManager.VERSION);
                    TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleDetachGLContext exp = " + e);
                }
                semaphore.release();
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "detach runtime = " + threadRuntime);
            } catch (Throwable th) {
                semaphore.release();
                throw th;
            }
        }
        this.mThreadRuntime.remove();
    }

    public void release() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "call release");
        synchronized (this) {
            if (this.mState != 0 && this.mHandler != null) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "send deinit");
                this.mHandler.sendEmptyMessage(3);
                try {
                    this.mHandlerThread.quitSafely();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "rel", "java/lang/Exception", ProfileManager.VERSION);
                }
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "call release end");
                return;
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release return");
        }
    }

    private void checkExpired() {
        if (this.mHandler != null) {
            if ((this.mEffectConfig.isOpenSR() || this.mEffectConfig.isOpenSharpen() || this.mEffectConfig.getEffectOpen(14)) && (this.mTexType & 4) == 0) {
                return;
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "check expired");
            synchronized (this.mTextureList) {
                if (!QmiHandler.hasMessages2(this.mHandler, 8) && !QmiHandler.hasMessages2(this.mHandler, 9)) {
                    if (this.mTextureList.size() == 0) {
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "renderer is expired");
                        release();
                        return;
                    }
                    for (VideoSurfaceTexture videoSurfaceTexture : this.mTextureList) {
                        if (!videoSurfaceTexture.isRelease() && (videoSurfaceTexture.isAlive() || !videoSurfaceTexture.couldForceRelease())) {
                            int i = this.mTexType;
                            String str = this.LOG_TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("a texture is still working ");
                            sb.append(videoSurfaceTexture);
                            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                            this.mHandler.sendEmptyMessageDelayed(11, 120000L);
                            return;
                        }
                    }
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "non live texture , renderer is expired");
                    release();
                    return;
                }
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "renderer is excuting");
                this.mHandler.sendEmptyMessageDelayed(11, 120000L);
            }
        }
    }

    private VideoSurfaceTexture getSurfaceTextureNew() {
        synchronized (this.mTextureList) {
            Iterator<VideoSurfaceTexture> it = this.mTextureList.iterator();
            int i = 0;
            VideoSurfaceTexture videoSurfaceTexture = null;
            final VideoSurfaceTexture videoSurfaceTextureGenNewVideoSurfaceTexture = null;
            while (true) {
                if (it.hasNext()) {
                    videoSurfaceTextureGenNewVideoSurfaceTexture = it.next();
                    if (!videoSurfaceTextureGenNewVideoSurfaceTexture.isRelease() && !videoSurfaceTextureGenNewVideoSurfaceTexture.isAlive()) {
                        i++;
                        if (videoSurfaceTexture == null) {
                            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "get surfacetexture new reuse texture");
                            videoSurfaceTextureGenNewVideoSurfaceTexture.pause(false, false);
                            videoSurfaceTextureGenNewVideoSurfaceTexture.getOffScreenSurface();
                            videoSurfaceTextureGenNewVideoSurfaceTexture.setFrameRenderChecker(this.mCheckDispatcher);
                            videoSurfaceTexture = videoSurfaceTextureGenNewVideoSurfaceTexture;
                        } else if (i > 3) {
                            int i2 = this.mTexType;
                            String str = this.LOG_TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("reused count of supply too max,can't reuse, delete = ");
                            sb.append(videoSurfaceTextureGenNewVideoSurfaceTexture);
                            TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
                            this.es.execute(new Runnable() { // from class: com.ss.texturerender.TextureRenderer.3
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    videoSurfaceTextureGenNewVideoSurfaceTexture.release(false);
                                }
                            });
                            it.remove();
                            break;
                        }
                    } else {
                        int i3 = this.mTexType;
                        String str2 = this.LOG_TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("still living relese:");
                        sb2.append(videoSurfaceTextureGenNewVideoSurfaceTexture.isRelease());
                        sb2.append("alive:");
                        sb2.append(videoSurfaceTextureGenNewVideoSurfaceTexture.isAlive());
                        TextureRenderLog.i(i3, str2, StringBuilderCache.release(sb2));
                    }
                } else if (videoSurfaceTexture == null) {
                    ITexture texture = getTexture();
                    if (texture != null) {
                        videoSurfaceTextureGenNewVideoSurfaceTexture = genNewVideoSurfaceTexture(texture);
                        videoSurfaceTextureGenNewVideoSurfaceTexture.setOption(5, this.mTexType);
                        videoSurfaceTextureGenNewVideoSurfaceTexture.bindEGLEnv(this.mEGLRuntime);
                        texture.decRef();
                        videoSurfaceTextureGenNewVideoSurfaceTexture.getOffScreenSurface();
                        videoSurfaceTextureGenNewVideoSurfaceTexture.setFrameRenderChecker(this.mCheckDispatcher);
                        videoSurfaceTextureGenNewVideoSurfaceTexture.mReleaseOffScreenSurfaceFinish = false;
                        videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().setSurfaceTextureReuse(0);
                        this.mTextureList.add(videoSurfaceTextureGenNewVideoSurfaceTexture);
                    } else if (videoSurfaceTextureGenNewVideoSurfaceTexture == null || videoSurfaceTextureGenNewVideoSurfaceTexture.isRelease() || videoSurfaceTextureGenNewVideoSurfaceTexture.isAlive()) {
                        return null;
                    }
                    return videoSurfaceTextureGenNewVideoSurfaceTexture;
                }
            }
            videoSurfaceTexture.mReleaseOffScreenSurfaceFinish = false;
            videoSurfaceTexture.getEventLogger().resetAllEvents();
            videoSurfaceTexture.getEventLogger().setSurfaceTextureReuse(1);
            return videoSurfaceTexture;
        }
    }

    private VideoSurfaceTexture getSurfaceTextureOld() {
        synchronized (this.mTextureList) {
            Iterator<VideoSurfaceTexture> it = this.mTextureList.iterator();
            while (true) {
                VideoSurfaceTexture videoSurfaceTextureGenNewVideoSurfaceTexture = null;
                while (it.hasNext()) {
                    videoSurfaceTextureGenNewVideoSurfaceTexture = it.next();
                    if (!videoSurfaceTextureGenNewVideoSurfaceTexture.isRelease() && !videoSurfaceTextureGenNewVideoSurfaceTexture.isAlive()) {
                        if (videoSurfaceTextureGenNewVideoSurfaceTexture.canReuse(Looper.myLooper())) {
                            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "same looper reuse texture");
                            videoSurfaceTextureGenNewVideoSurfaceTexture.pause(false, false);
                            videoSurfaceTextureGenNewVideoSurfaceTexture.getOffScreenSurface();
                            videoSurfaceTextureGenNewVideoSurfaceTexture.setFrameRenderChecker(this.mCheckDispatcher);
                            videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().resetAllEvents();
                            videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().setSurfaceTextureReuse(1);
                            return videoSurfaceTextureGenNewVideoSurfaceTexture;
                        }
                        int i = this.mTexType;
                        String str = this.LOG_TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("can't reuse, delete = ");
                        sb.append(videoSurfaceTextureGenNewVideoSurfaceTexture);
                        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                        videoSurfaceTextureGenNewVideoSurfaceTexture.release(false);
                        it.remove();
                    } else if (!this.mEffectConfig.isOpenSR() && !this.mEffectConfig.isOpenSharpen() && !this.mEffectConfig.getEffectOpen(14) && !this.mEffectConfig.getEffectOpen(16) && !this.mEffectConfig.getEffectOpen(28) && !this.mEffectConfig.getEffectOpen(30)) {
                        int i2 = this.mTexType;
                        if ((i2 & 4) == 0) {
                            TextureRenderLog.i(i2, this.LOG_TAG, "still living");
                            return null;
                        }
                    }
                }
                ITexture texture = getTexture();
                if (texture != null) {
                    videoSurfaceTextureGenNewVideoSurfaceTexture = genNewVideoSurfaceTexture(texture);
                    videoSurfaceTextureGenNewVideoSurfaceTexture.setOption(5, this.mTexType);
                    videoSurfaceTextureGenNewVideoSurfaceTexture.bindEGLEnv(this.mEGLRuntime);
                    texture.decRef();
                    videoSurfaceTextureGenNewVideoSurfaceTexture.getOffScreenSurface();
                    videoSurfaceTextureGenNewVideoSurfaceTexture.setFrameRenderChecker(this.mCheckDispatcher);
                    videoSurfaceTextureGenNewVideoSurfaceTexture.getEventLogger().setSurfaceTextureReuse(0);
                    this.mTextureList.add(videoSurfaceTextureGenNewVideoSurfaceTexture);
                } else if (videoSurfaceTextureGenNewVideoSurfaceTexture == null || videoSurfaceTextureGenNewVideoSurfaceTexture.isRelease() || videoSurfaceTextureGenNewVideoSurfaceTexture.isAlive()) {
                    return null;
                }
                return videoSurfaceTextureGenNewVideoSurfaceTexture;
            }
        }
    }

    public class MyEGLErrorCallback implements EGLRuntime.ErrorCallback {
        public MyEGLErrorCallback() {
        }

        @Override // com.ss.texturerender.base.EGLRuntime.ErrorCallback
        public void onError(EGLRuntime eGLRuntime, int i, String str) {
            TextureRenderer.this.notifyEGLError(i, str);
        }
    }

    public VideoSurfaceTexture genNewVideoSurfaceTexture(ITexture iTexture) {
        return new VideoSurfaceTexture(iTexture, this.mHandler, this);
    }

    private final void msgNotify(Message message) {
        if (message != null) {
            synchronized (message) {
                message.arg1 = this.mState;
                message.notify();
            }
        }
    }

    public void setVQSCoreInitResult(boolean z) {
        EffectConfig effectConfig;
        if (z && (effectConfig = this.mEffectConfig) != null) {
            effectConfig.setEffectOpen(16, 1);
        }
    }

    public void setOnErrorListener(OnEglErrorListener onEglErrorListener) {
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOnErrorListener =  ");
        sb.append(onEglErrorListener);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        this.mErrorListener = onEglErrorListener;
    }

    public void setOnStateChangedListener(OnStateChangeListener onStateChangeListener) {
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOnStateChangedListener =  ");
        sb.append(onStateChangeListener);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        this.mStateChangeListener = onStateChangeListener;
    }

    private void handleChangeActiveTexture(VideoSurfaceTexture videoSurfaceTexture) {
        if (videoSurfaceTexture == null) {
            return;
        }
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume texture =");
        sb.append(videoSurfaceTexture);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        if (!videoSurfaceTexture.isCurrentObject()) {
            videoSurfaceTexture.makeCurrent();
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "change active drawing id");
        }
    }

    private void handleGenTexture(Message message) {
        ITexture iTextureCreateTexture = this.mTextureFactory.createTexture(36197, this.mTexType);
        if (iTextureCreateTexture == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "Create Texture failed.");
        }
        message.obj = iTextureCreateTexture;
        synchronized (message) {
            message.notify();
        }
    }

    public boolean com_ss_texturerender_TextureRenderer_fork_by_async_handleMessage(Message message) {
        int i = message.what;
        if (i != 6) {
            if (i != 7) {
                if (i == 8) {
                    int i2 = message.arg1;
                    VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) message.obj;
                    if (videoSurfaceTexture != null) {
                        videoSurfaceTexture.notifyRenderFrame(i2);
                        return true;
                    }
                    return true;
                }
                return true;
            }
            OnStateChangeListener onStateChangeListener = this.mStateChangeListener;
            if (onStateChangeListener == null) {
                return true;
            }
            onStateChangeListener.onStateChanged(message.arg1);
            if (message.arg1 != 0) {
                return true;
            }
            QmiHandler.removeCallbacksAndMessages2(this.mNotifyHandler, null);
            this.mNotifyHandler = null;
            return true;
        }
        OnEglErrorListener onEglErrorListener = this.mErrorListener;
        if (onEglErrorListener == null) {
            return true;
        }
        onEglErrorListener.onError(message.arg1, message.obj.toString());
        return true;
    }

    public void handleInit(Object obj) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init start");
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        if (eGLRuntime != null) {
            eGLRuntime.initEGL();
        }
        if (this.mState == -1) {
            return;
        }
        initGLComponents();
        if (this.mState == -1) {
            return;
        }
        changeState(1, true);
        synchronized (obj) {
            obj.notify();
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init done");
        }
    }

    private void handleClearSurface(Message message) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handle clear surface");
        Message message2 = (Message) message.obj;
        if (this.mState < 1) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state is invalid : ");
            sb.append(this.mState);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            msgNotify(message2);
            return;
        }
        if (this.mEGLRuntime != null) {
            this.mEGLRuntime.clearSurface((Surface) message.getData().getParcelable("surface"));
        }
        msgNotify(message2);
    }

    public int handleHardwareBufferAvailable(VideoSurfaceTexture videoSurfaceTexture) throws InterruptedException {
        if (this.mState < 1) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleHardwareBufferAvailable failed, state is invalid = ");
            sb.append(this.mState);
            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            return -1;
        }
        try {
            final Message messageObtainMessage = this.mHandler.obtainMessage(2);
            messageObtainMessage.obj = videoSurfaceTexture;
            messageObtainMessage.arg1 = 1;
            messageObtainMessage.arg2 = 0;
            Bundle saveFrameBundle = videoSurfaceTexture.getSaveFrameBundle();
            if (saveFrameBundle != null) {
                messageObtainMessage.setData(saveFrameBundle);
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            this.mHandler.post(new Runnable() { // from class: com.ss.texturerender.TextureRenderer.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    VideoSurfaceTexture videoSurfaceTexture2;
                    try {
                        try {
                            videoSurfaceTexture2 = (VideoSurfaceTexture) messageObtainMessage.obj;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            TextureRenderer textureRenderer = TextureRenderer.this;
                            TextureRenderLog.e(textureRenderer.mTexType, textureRenderer.LOG_TAG, "handleFrameAvailable exp = " + e);
                        }
                        if (videoSurfaceTexture2 != null && videoSurfaceTexture2.getState() != 3) {
                            TextureRenderer.this.handleFrameAvailable(messageObtainMessage);
                        }
                    } finally {
                        messageObtainMessage.recycle();
                        countDownLatch.countDown();
                    }
                }
            });
            countDownLatch.await();
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "handleHardwareBufferAvailable", "java/lang/Exception", ProfileManager.VERSION);
            int i2 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleHardwareBufferAvailable exp = ");
            sb2.append(e);
            TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb2));
            return -1;
        }
    }

    public void handleTextureRenderMsg(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 13) {
                            if (i != 14) {
                                switch (i) {
                                    case 9:
                                        handleGenTexture((Message) message.obj);
                                        break;
                                    case 10:
                                        handleChangeActiveTexture((VideoSurfaceTexture) message.obj);
                                        break;
                                    case 11:
                                        checkExpired();
                                        break;
                                    default:
                                        switch (i) {
                                            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                                handleCheckFrameCallback();
                                                break;
                                            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                                handleStartRenderCheck();
                                                break;
                                            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                                handleStopRenderCheck();
                                                break;
                                            default:
                                                handleGLThreadMessage(message);
                                                break;
                                        }
                                }
                                return;
                            }
                            handleSaveFrame(message);
                            return;
                        }
                        handleClearSurface(message);
                        return;
                    }
                    handleSetSurface(message);
                    return;
                }
                handleDeinit();
                return;
            }
            handleFrameAvailable(message);
            return;
        }
        handleInit(message.obj);
    }

    public void init(int i) {
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.getEnableSetTRThreadPriority() && this.mTexType == 0) {
            EffectConfig effectConfig = this.mEffectConfigWant;
            if (effectConfig != null && effectConfig.getEffectOpen(8)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TRThread_");
                sb.append(i);
                this.mHandlerThread = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TRThread_");
                sb2.append(i);
                this.mHandlerThread = new PthreadHandlerThreadV2(StringBuilderCache.release(sb2), manager.getTrThreadPriority());
                int i2 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("enable set tr thread priority:");
                sb3.append(manager.getTrThreadPriority());
                TextureRenderLog.i(i2, str, StringBuilderCache.release(sb3));
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("TRThread_");
            sb4.append(i);
            this.mHandlerThread = new PthreadHandlerThreadV2(StringBuilderCache.release(sb4));
        }
        ThreadMethodProxy.start(this.mHandlerThread);
        TransmitHandler transmitHandler = new TransmitHandler(this.mHandlerThread.getLooper()) { // from class: com.ss.texturerender.TextureRenderer.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_ss_texturerender_TextureRenderer$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_ss_texturerender_TextureRenderer$1_fork_by_async_handleMessage(Message message) {
                TextureRenderer.this.handleTextureRenderMsg(message);
            }
        };
        QmiHandler.setName2(transmitHandler, "TextureRenderer_init_mHandler");
        this.mHandler = transmitHandler;
        this.mRenderDirectly = this.mEffectConfigWant.isOpenRenderDirectly();
        this.mCheckDispatcher = new RenderCheckDispatcher(this.mHandler, this.mTexType);
        Message messageObtainMessage = this.mHandler.obtainMessage(1);
        Object obj = this.mSetupFence;
        messageObtainMessage.obj = obj;
        synchronized (obj) {
            messageObtainMessage.sendToTarget();
            try {
                this.mSetupFence.wait(1000L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "in", "java/lang/InterruptedException", ProfileManager.VERSION);
                throw new RuntimeException("EGL initial timeout");
            }
        }
        this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(11), 120000L);
    }

    private void handleSaveFrame(Message message) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handle save frame");
        Bundle data = message.getData();
        if (data != null) {
            VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) data.getSerializable("texture");
            if (videoSurfaceTexture != null) {
                Message message2 = (Message) message.obj;
                if (this.mState < 1) {
                    int i = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("state is invalid : ");
                    sb.append(this.mState);
                    TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
                    msgNotify(message2);
                    return;
                }
                try {
                    int viewportWidth = videoSurfaceTexture.getViewportWidth();
                    int viewportHeight = videoSurfaceTexture.getViewportHeight();
                    if (viewportWidth == 0 || viewportHeight == 0) {
                        int i2 = this.mTexType;
                        String str2 = this.LOG_TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("texture size is invalid = ");
                        sb2.append(viewportWidth);
                        sb2.append(", height =");
                        sb2.append(viewportHeight);
                        TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb2));
                    }
                    int i3 = this.mTexType;
                    String str3 = this.LOG_TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("savexx frame = ");
                    sb3.append(viewportWidth);
                    sb3.append(", ");
                    sb3.append(viewportHeight);
                    TextureRenderLog.i(i3, str3, StringBuilderCache.release(sb3));
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(viewportWidth * viewportHeight * 4);
                    byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                    GLES20.glFinish();
                    GLES20.glReadPixels(0, 0, viewportWidth, viewportHeight, 6408, 5121, byteBufferAllocateDirect);
                    int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "handleSaveFrame");
                    if (iCheckGLError != 0) {
                        videoSurfaceTexture.notifyError(iCheckGLError, 0, "handleSaveFrame");
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewportWidth, viewportHeight, Bitmap.Config.ARGB_8888);
                    byteBufferAllocateDirect.rewind();
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f, -1.0f);
                    message2.obj = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, viewportWidth, viewportHeight, matrix, true);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "handleSaveFrame", "java/lang/Exception", ProfileManager.VERSION);
                    int i4 = this.mTexType;
                    String str4 = this.LOG_TAG;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("save frame failed ");
                    sb4.append(e.getMessage());
                    TextureRenderLog.e(i4, str4, StringBuilderCache.release(sb4));
                }
                msgNotify(message2);
                return;
            }
            throw new RuntimeException("update surface but missing texture");
        }
        throw new RuntimeException("update surface but missing bundle?");
    }

    public void sendMessage(int i, Bundle bundle) {
        if (this.mHandler != null) {
            try {
                Message messageObtainMessage = this.mHandler.obtainMessage(i);
                messageObtainMessage.setData(bundle);
                this.mHandler.sendMessage(messageObtainMessage);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "senme", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public TextureRenderer(EffectConfig effectConfig, int i) {
        this(effectConfig, i, null, null, false);
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version :3.236.3 config:");
        sb.append(effectConfig);
        sb.append(" type:");
        sb.append(i);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
    }

    public void changeState(int i, boolean z) {
        Handler handler;
        if (this.mState == i) {
            return;
        }
        if (this.mState == -1 && i != 0) {
            return;
        }
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state change from ");
        sb.append(this.mState);
        sb.append(" to ");
        sb.append(i);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        this.mState = i;
        if (!z) {
            return;
        }
        synchronized (this.mHandlerObject) {
            if (this.mStateChangeListener != null && (handler = this.mNotifyHandler) != null) {
                Message messageObtainMessage = handler.obtainMessage(7);
                messageObtainMessage.arg1 = i;
                messageObtainMessage.sendToTarget();
            }
        }
    }

    public boolean clearSurface(Surface surface, boolean z) {
        Message messageObtainMessage = this.mHandler.obtainMessage(13);
        Bundle bundle = new Bundle();
        bundle.putParcelable("surface", surface);
        messageObtainMessage.setData(bundle);
        if (!z) {
            Message message = new Message();
            messageObtainMessage.obj = message;
            try {
                synchronized (message) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "clear surface start");
                    this.mHandler.sendMessage(messageObtainMessage);
                    message.wait(1000L);
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "clear surface end : ret = " + message.arg1);
                }
                if (message.arg1 < 1) {
                    return false;
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "clesur", "java/lang/InterruptedException", ProfileManager.VERSION);
                return false;
            }
        } else {
            this.mHandler.sendMessage(messageObtainMessage);
        }
        return true;
    }

    public void notifyEGLError(int i, String str) {
        synchronized (this.mHandlerObject) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(", reason = ");
            sb.append(GLUtils.getEGLErrorString(EGL14.eglGetError()));
            this.mErrorReason = StringBuilderCache.release(sb);
            changeState(-1, false);
            if (this.mErrorListener != null) {
                Message messageObtainMessage = this.mNotifyHandler.obtainMessage(6);
                messageObtainMessage.arg1 = i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EGL fail = ");
                sb2.append(str);
                sb2.append(", reason = ");
                sb2.append(GLUtils.getEGLErrorString(EGL14.eglGetError()));
                messageObtainMessage.obj = StringBuilderCache.release(sb2);
                messageObtainMessage.sendToTarget();
            }
        }
    }

    public int handleHardwareBufferDirectly(VideoSurfaceTexture videoSurfaceTexture, HardwareBuffer hardwareBuffer, int[] iArr) throws InterruptedException {
        if (this.mRenderDirectly == 0) {
            return -1;
        }
        if (this.mState < 1) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferDirectly failed, state is invalid = " + this.mState);
            return -1;
        }
        ThreadRuntime threadRuntime = this.mThreadRuntime.get();
        if (threadRuntime == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferDirectly failed, runtime is invalid");
            return -1;
        }
        Semaphore semaphore = threadRuntime.semaphore;
        try {
            semaphore.acquire();
            if (threadRuntime.renderTask.syncForRelease() != 0) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferDirectly sync for release failed");
                semaphore.release();
                return -1;
            }
            Message messageObtainMessage = this.mHandler.obtainMessage(2);
            messageObtainMessage.obj = videoSurfaceTexture;
            messageObtainMessage.arg1 = 1;
            messageObtainMessage.arg2 = 0;
            Bundle saveFrameBundle = videoSurfaceTexture.getSaveFrameBundle();
            if (saveFrameBundle != null) {
                messageObtainMessage.setData(saveFrameBundle);
            }
            threadRuntime.renderTask.setMessage(messageObtainMessage);
            threadRuntime.renderTask.setSemaphore(semaphore);
            threadRuntime.renderTask.setHardwareBuffer(hardwareBuffer, iArr);
            this.mHandler.post(threadRuntime.renderTask);
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderer", "handleHardwareBufferDirectly", "java/lang/Exception", ProfileManager.VERSION);
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "handleHardwareBufferDirectly exp = " + e);
            semaphore.release();
            return -1;
        }
    }

    public TextureRenderer(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig, boolean z) {
        int eGLBitDepth;
        this.mHandlerObject = new Object();
        this.mSetupFence = new Object();
        this.mUpdateSurfaceCount = 0;
        this.es = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        this.mRenderDirectly = 0;
        this.mThreadRuntime = new ThreadLocal<>();
        String logTag = TextureRenderLog.getLogTag(this);
        this.LOG_TAG = logTag;
        int i2 = this.mTexType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version :3.236.3 config:");
        sb.append(effectConfig);
        sb.append(" type:");
        sb.append(i);
        sb.append(", useGL3: ");
        sb.append(z);
        TextureRenderLog.i(i2, logTag, StringBuilderCache.release(sb));
        EGLRuntime eGLRuntime = new EGLRuntime(i, new MyEGLErrorCallback(), eGLContext, eGLConfig);
        this.mEGLRuntime = eGLRuntime;
        eGLRuntime.setUseGL3(z);
        EGLRuntime eGLRuntime2 = this.mEGLRuntime;
        if (effectConfig != null) {
            eGLBitDepth = effectConfig.getEGLBitDepth();
        } else {
            eGLBitDepth = 8;
        }
        eGLRuntime2.setBitDepth(eGLBitDepth);
        this.mState = 0;
        this.mErrorReason = null;
        this.mEffectConfig = new EffectConfig(i);
        this.mEffectConfigWant = effectConfig;
        this.mTexType = i;
        this.mTextureFactory = new TextureFactory(this);
        this.mTextureList = new ArrayList();
        init(i);
        this.mUpdateSurfaceCountLock = new ReentrantLock();
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "construct done");
    }
}
