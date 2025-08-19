package com.ss.bytertc.engine.mediaio;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ThreadUtils;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.RendererCommon;
import com.bytedance.realx.video.VideoFrame;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.base.media.EglRenderer;
import com.ss.bytertc.engine.mediaio.TextureEglRenderer;
import com.ss.bytertc.engine.ui.VideoFrameRender;
import com.ss.bytertc.engine.utils.LogUtil;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes48.dex */
public class TextureEglRenderer extends EglRenderer implements TextureView.SurfaceTextureListener {
    public final AtomicBoolean mHasBindAtomic;
    public final AtomicBoolean mHasInitAtomic;
    public VideoFrameRender.SurfaceLifecycleCallback mSurfaceLifecycleCallback;
    public TextureView.SurfaceTextureListener mSurfaceTextureListener;
    public final Object mSurfaceTextureListenerLock;
    public volatile WeakReference<TextureView> mTextureViewRef;
    public final Handler mainHandler;

    @Override // com.ss.bytertc.base.media.EglRenderer
    public void release() {
        TextureView textureView;
        if (this.mHasInitAtomic.compareAndSet(true, false)) {
            LogUtil.d("TextureEglRenderer", BuildConfig.BUILD_TYPE);
            super.release();
            this.mHasBindAtomic.compareAndSet(true, false);
            if (this.mTextureViewRef != null && (textureView = this.mTextureViewRef.get()) != null) {
                textureView.setSurfaceTextureListener(null);
                return;
            }
            return;
        }
        throw new IllegalStateException("TextureEglRenderer has not init or already released!!!!!");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        synchronized (this.mSurfaceTextureListenerLock) {
            TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
            if (surfaceTextureListener != null) {
                surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
            }
        }
    }

    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        synchronized (this.mSurfaceTextureListenerLock) {
            this.mSurfaceTextureListener = surfaceTextureListener;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bind$0(TextureView textureView) {
        if (textureView.getSurfaceTexture() != null) {
            createEglSurface(textureView.getSurfaceTexture());
            VideoFrameRender.SurfaceLifecycleCallback surfaceLifecycleCallback = this.mSurfaceLifecycleCallback;
            if (surfaceLifecycleCallback != null) {
                surfaceLifecycleCallback.onCreated();
            }
        }
        textureView.setSurfaceTextureListener(this);
    }

    public TextureEglRenderer(String str) {
        super(str);
        this.mSurfaceTextureListenerLock = new Object();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TextureEglRenderer_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        this.mHasInitAtomic = new AtomicBoolean(false);
        this.mHasBindAtomic = new AtomicBoolean(false);
        this.mTextureViewRef = new WeakReference<>(null);
    }

    private void runOnUIThread(Runnable runnable) {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TextureEglRenderer_runOnUIThread");
        transmitHandler.post(runnable);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) throws InterruptedException {
        ThreadUtils.checkIsOnMainThread();
        LogUtil.d("TextureEglRenderer", "onSurfaceTextureDestroyed");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        releaseEglSurface(new Runnable() { // from class: X.1HUb
            @Override // java.lang.Runnable
            public final void run() {
                countDownLatch.countDown();
            }
        });
        int i = EglRenderer.mDestroyTimeoutMs;
        if (i <= 0) {
            ThreadUtils.awaitUninterruptibly(countDownLatch);
        } else {
            ThreadUtils.awaitUninterruptibly(countDownLatch, i);
        }
        VideoFrameRender.SurfaceLifecycleCallback surfaceLifecycleCallback = this.mSurfaceLifecycleCallback;
        if (surfaceLifecycleCallback != null) {
            surfaceLifecycleCallback.onDestroy();
        }
        synchronized (this.mSurfaceTextureListenerLock) {
            TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
            if (surfaceTextureListener != null) {
                surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
            }
        }
        return true;
    }

    @Override // com.ss.bytertc.base.media.EglRenderer, com.ss.bytertc.base.media.VideoSink
    public void onFrame(final VideoFrame videoFrame) {
        if (this.mHasInitAtomic.get() && this.mHasBindAtomic.get() && this.mTextureViewRef != null) {
            TextureView textureView = this.mTextureViewRef.get();
            if (videoFrame != null && textureView != null && textureView.isShown()) {
                if (videoFrame.getBuffer() instanceof CountDownLatchI420Buffer) {
                    final CountDownLatchI420Buffer countDownLatchI420Buffer = (CountDownLatchI420Buffer) videoFrame.getBuffer();
                    countDownLatchI420Buffer.retain();
                    if (!postOnMainThreadAndLock(new Runnable() { // from class: X.1HUZ
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onFrame$1(videoFrame, countDownLatchI420Buffer);
                        }
                    }, countDownLatchI420Buffer.getLatch())) {
                        countDownLatchI420Buffer.release();
                        return;
                    }
                    return;
                }
                super.onFrame(videoFrame);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFrame$1(VideoFrame videoFrame, CountDownLatchI420Buffer countDownLatchI420Buffer) {
        super.onFrame(videoFrame);
        countDownLatchI420Buffer.release();
    }

    private boolean postOnMainThreadAndLock(final Runnable runnable, final CountDownLatch countDownLatch) {
        return this.mainHandler.post(new Runnable() { // from class: X.1HUc
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                TextureEglRenderer.lambda$postOnMainThreadAndLock$2(runnable, countDownLatch);
            }
        });
    }

    public static /* synthetic */ void lambda$postOnMainThreadAndLock$2(Runnable runnable, CountDownLatch countDownLatch) throws InterruptedException {
        runnable.run();
        try {
            if (countDownLatch.getCount() != 0) {
                countDownLatch.await();
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.med35.tex45", "lam21omaithandloc13", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void bind(final TextureView textureView, VideoFrameRender.SurfaceLifecycleCallback surfaceLifecycleCallback) {
        if (this.mHasInitAtomic.get()) {
            if (this.mHasBindAtomic.compareAndSet(false, true)) {
                LogUtil.d("TextureEglRenderer", "bind");
                this.mTextureViewRef = new WeakReference<>(textureView);
                this.mSurfaceLifecycleCallback = surfaceLifecycleCallback;
                runOnUIThread(new Runnable() { // from class: X.1HUd
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$bind$0(textureView);
                    }
                });
                return;
            }
            throw new IllegalStateException("Called bind functions multiple times!!!!!!");
        }
        throw new IllegalStateException("TextureEglRenderer has not init!!!!!!");
    }

    @Override // com.ss.bytertc.base.media.EglRenderer
    public void init(EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        if (this.mHasInitAtomic.compareAndSet(false, true)) {
            LogUtil.d("TextureEglRenderer", "init");
            super.init(context, iArr, glDrawer);
            return;
        }
        throw new IllegalStateException("TextureEglRenderer has already init!!!!!!");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        LogUtil.d("TextureEglRenderer", "onSurfaceTextureSizeChanged");
        synchronized (this.mSurfaceTextureListenerLock) {
            TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
            if (surfaceTextureListener != null) {
                surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ThreadUtils.checkIsOnMainThread();
        LogUtil.d("TextureEglRenderer", "onSurfaceTextureAvailable");
        createEglSurface(surfaceTexture);
        VideoFrameRender.SurfaceLifecycleCallback surfaceLifecycleCallback = this.mSurfaceLifecycleCallback;
        if (surfaceLifecycleCallback != null) {
            surfaceLifecycleCallback.onCreated();
        }
        synchronized (this.mSurfaceTextureListenerLock) {
            TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
            if (surfaceTextureListener != null) {
                surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
            }
        }
    }
}
