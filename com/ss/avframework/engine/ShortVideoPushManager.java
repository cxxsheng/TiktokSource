package com.ss.avframework.engine;

import X.InterfaceC627850OdA;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoProcessUnit;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class ShortVideoPushManager implements IShortVideoPushManager, Runnable {
    public CallbackRunnable _d_p;
    public Surface mCurrentActiveSurface;
    public int mDefaultBufferHeight;
    public int mDefaultBufferWidth;
    public final IFrameAvailableListener mFrameAvailableListener;
    public final long mFrameInterval;
    public final GLThread mGLThread;
    public final Handler mGLTreadHandler;
    public boolean mHorizontalMirror;
    public long mNextFrameTimeStamp;
    public int mOutputHeight;
    public int mOutputWidth;
    public final Map<Surface, SurfaceTextureHelper> mSurfaceMap;
    public boolean mVerticalMirror;
    public int mVideoHeight;
    public VideoProcessUnit mVideoProcessUnit;
    public int mVideoWidth;
    public int mOutputTextureId = -1;
    public final Object mReleaseFence = new Object();
    public boolean mReleased = false;

    public interface IFrameAvailableListener {
        void onFrameAvailable(int i, int i2, int i3, long j);
    }

    @Override // com.ss.avframework.engine.IShortVideoPushManager
    public boolean isVideoMirror(boolean z) {
        return false;
    }

    @Override // com.ss.avframework.engine.IShortVideoPushManager
    public void setFitMode(boolean z) {
    }

    public void finalize() {
        release();
    }

    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public static class ShortVideoSurfaceTextureHelper extends SurfaceTextureHelper {
        @Override // com.ss.avframework.buffer.SurfaceTextureHelper
        public void handlerExit() {
            AVLog.ioi("ShortVideoPushManager", "call handlerExit.");
        }

        public ShortVideoSurfaceTextureHelper(Handler handler) {
            super(handler, true);
        }
    }

    @Override // com.ss.avframework.engine.IShortVideoPushManager
    public synchronized void release() {
        synchronized (this.mReleaseFence) {
            doRelease();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.mReleased) {
            QmiHandler.removeCallbacks2(this.mGLTreadHandler, this);
            return;
        }
        QmiHandler.removeCallbacks2(this.mGLTreadHandler, this);
        AVLog.logToIODevice2(5, "ShortVideoPushManager", "Short video frame comes.", (Throwable) null, 61, 10000);
        IFrameAvailableListener iFrameAvailableListener = this.mFrameAvailableListener;
        if (iFrameAvailableListener != null) {
            iFrameAvailableListener.onFrameAvailable(this.mOutputTextureId, this.mOutputWidth, this.mOutputHeight, TimeUtils.nanoTime() / 1000);
        }
        this.mGLTreadHandler.postDelayed(this, 100L);
    }

    private void doRelease() {
        if (this.mReleased) {
            return;
        }
        this.mReleased = true;
        this.mCurrentActiveSurface = null;
        Map<Surface, SurfaceTextureHelper> map = this.mSurfaceMap;
        if (map != null && map.size() >= 1) {
            for (Map.Entry<Surface, SurfaceTextureHelper> entry : this.mSurfaceMap.entrySet()) {
                Surface key = entry.getKey();
                if (key != null) {
                    key.release();
                }
                SurfaceTextureHelper value = entry.getValue();
                if (value != null) {
                    value.dispose();
                }
            }
            this.mSurfaceMap.clear();
        }
        VideoProcessUnit videoProcessUnit = this.mVideoProcessUnit;
        if (videoProcessUnit != null) {
            videoProcessUnit.release();
            this.mVideoProcessUnit = null;
        }
        SafeHandlerThreadPoolExecutor.unlockThread(this.mGLThread);
    }

    @Override // com.ss.avframework.engine.IShortVideoPushManager
    public Surface getSurface() {
        final SurfaceTextureHelper surfaceTextureHelper = (SurfaceTextureHelper) ThreadUtils.invokeAtFrontUninterruptibly(this.mGLTreadHandler, new Callable<SurfaceTextureHelper>() { // from class: com.ss.avframework.engine.ShortVideoPushManager.1
            @Override // java.util.concurrent.Callable
            /* renamed from: call, reason: merged with bridge method [inline-methods] */
            public SurfaceTextureHelper call2() {
                try {
                    return new ShortVideoSurfaceTextureHelper(ShortVideoPushManager.this.mGLTreadHandler);
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.eng.ShortVideoPushManager$1", "cal", "java/lang/RuntimeException", ProfileManager.VERSION);
                    AVLog.e("ShortVideoPushManager", "call:  create failure");
                    return null;
                }
            }
        });
        if (surfaceTextureHelper == null) {
            return null;
        }
        SurfaceTexture surfaceTexture = surfaceTextureHelper.getSurfaceTexture();
        surfaceTexture.setDefaultBufferSize(this.mDefaultBufferWidth, this.mDefaultBufferHeight);
        final Surface surface = new Surface(surfaceTexture);
        surfaceTextureHelper.startListening(new InterfaceC627850OdA() { // from class: com.ss.avframework.engine.ShortVideoPushManager.2
            @Override // X.InterfaceC627850OdA
            public void onTextureFrameAvailable(int i, float[] fArr, long j) {
                float f;
                synchronized (ShortVideoPushManager.this.mSurfaceMap) {
                    ShortVideoPushManager shortVideoPushManager = ShortVideoPushManager.this;
                    if (shortVideoPushManager.mCurrentActiveSurface != surface) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Current surface (");
                        sb.append(surface);
                        sb.append(")is not active,active is:");
                        sb.append(ShortVideoPushManager.this.mCurrentActiveSurface);
                        AVLog.logToIODevice2(5, "ShortVideoPushManager", StringBuilderCache.release(sb), (Throwable) null, 62, 10000);
                        surfaceTextureHelper.returnTextureFrame(true);
                        return;
                    }
                    if (!shortVideoPushManager.keepFrame(j / 1000000)) {
                        surfaceTextureHelper.returnTextureFrame(true);
                        return;
                    }
                    int videoWidth = ShortVideoPushManager.this.getVideoWidth();
                    int videoHeight = ShortVideoPushManager.this.getVideoHeight();
                    if (i >= 1 && videoWidth >= 1 && videoHeight >= 1) {
                        Matrix matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr, false);
                        matrixConvertMatrixToAndroidGraphicsMatrix.preTranslate(0.5f, 0.5f);
                        ShortVideoPushManager shortVideoPushManager2 = ShortVideoPushManager.this;
                        float f2 = -1.0f;
                        if (shortVideoPushManager2.mHorizontalMirror) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (!shortVideoPushManager2.mVerticalMirror) {
                            f2 = 1.0f;
                        }
                        matrixConvertMatrixToAndroidGraphicsMatrix.preScale(f, f2);
                        matrixConvertMatrixToAndroidGraphicsMatrix.preTranslate(-0.5f, -0.5f);
                        ShortVideoPushManager shortVideoPushManager3 = ShortVideoPushManager.this;
                        shortVideoPushManager3.mOutputTextureId = shortVideoPushManager3.mVideoProcessUnit.process(i, videoWidth, videoHeight, true, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixConvertMatrixToAndroidGraphicsMatrix));
                        ShortVideoPushManager.this.run();
                        surfaceTextureHelper.returnTextureFrame();
                        return;
                    }
                    surfaceTextureHelper.returnTextureFrame(true);
                }
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSurface(");
        sb.append(surface);
        sb.append(")");
        AVLog.w("ShortVideoPushManager", StringBuilderCache.release(sb));
        this.mSurfaceMap.put(surface, surfaceTextureHelper);
        return surface;
    }

    @Override // com.ss.avframework.engine.IShortVideoPushManager
    public void releaseSurface(Surface surface) {
        synchronized (this.mReleaseFence) {
            doReleaseSurface(surface);
        }
    }

    public boolean keepFrame(long j) {
        long j2 = this.mNextFrameTimeStamp;
        if (j2 > 0) {
            long j3 = j2 - j;
            long jAbs = Math.abs(j3);
            long j4 = this.mFrameInterval;
            if (jAbs < j4 * 2) {
                if (j3 > 0) {
                    return false;
                }
                this.mNextFrameTimeStamp += j4;
                return true;
            }
        }
        this.mNextFrameTimeStamp = j + (this.mFrameInterval / 2);
        return true;
    }

    private void doReleaseSurface(Surface surface) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseSurface(");
        sb.append(surface);
        sb.append(")");
        AVLog.iow("ShortVideoPushManager", StringBuilderCache.release(sb));
        QmiHandler.removeCallbacks2(this.mGLTreadHandler, this);
        if (this.mCurrentActiveSurface == surface) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not release surface cause active(");
            sb2.append(surface);
            sb2.append(")");
            AVLog.w("ShortVideoPushManager", StringBuilderCache.release(sb2));
            return;
        }
        if (this.mSurfaceMap != null && surface != null) {
            surface.release();
            SurfaceTextureHelper surfaceTextureHelper = this.mSurfaceMap.get(surface);
            if (surfaceTextureHelper != null) {
                surfaceTextureHelper.dispose();
            }
            this.mSurfaceMap.remove(surface);
        }
    }

    @Override // com.ss.avframework.engine.IShortVideoPushManager
    public void enableVideoMirror(boolean z, boolean z2) {
        this.mHorizontalMirror = z;
        this.mVerticalMirror = z2;
    }

    @Override // com.ss.avframework.engine.IShortVideoPushManager
    public void updateOutputSize(final int i, final int i2) {
        this.mOutputWidth = i;
        this.mOutputHeight = i2;
        ThreadUtils.invokeAtFrontUninterruptibly(this.mGLTreadHandler, new Runnable() { // from class: com.ss.avframework.engine.ShortVideoPushManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                VideoProcessUnit videoProcessUnit = ShortVideoPushManager.this.mVideoProcessUnit;
                if (videoProcessUnit != null) {
                    videoProcessUnit.updateCrop(i, i2);
                }
            }
        });
    }

    @Override // com.ss.avframework.engine.IShortVideoPushManager
    public void activeSurface(Surface surface, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activeSurface(");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        sb.append("),surface");
        sb.append(surface);
        AVLog.iow("ShortVideoPushManager", StringBuilderCache.release(sb));
        synchronized (this.mSurfaceMap) {
            this.mCurrentActiveSurface = surface;
            this.mVideoWidth = i;
            this.mVideoHeight = i2;
        }
    }

    public static IShortVideoPushManager createShortVideoPushManager(Context context, int i, int i2, int i3, IFrameAvailableListener iFrameAvailableListener) {
        return new ShortVideoPushManager(context, i, i2, i3, iFrameAvailableListener);
    }

    public ShortVideoPushManager(Context context, int i, int i2, int i3, IFrameAvailableListener iFrameAvailableListener) {
        this.mDefaultBufferWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.mDefaultBufferHeight = OpenOptimizeTakePhotoMaxH.OPTION_H;
        AVLog.w("ShortVideoPushManager", "ShortVideoPushManager ctor");
        AVLog.logKibana(4, "ShortVideoPushManager", "ShortVideoPushManager ctor", null);
        this.mFrameAvailableListener = iFrameAvailableListener;
        this.mFrameInterval = 1000 / i3;
        this.mOutputWidth = i;
        this.mOutputHeight = i2;
        this.mSurfaceMap = new HashMap();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            this.mDefaultBufferWidth = displayMetrics.widthPixels;
            this.mDefaultBufferHeight = displayMetrics.heightPixels;
        }
        GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LSGLShortVideoThread");
        this.mGLThread = gLThreadLockGLThread;
        ThreadMethodProxy.start(gLThreadLockGLThread);
        Handler handler = gLThreadLockGLThread.getHandler();
        this.mGLTreadHandler = handler;
        VideoProcessUnit videoProcessUnit = new VideoProcessUnit(handler, VideoProcessUnit.Mode.MODE_FIT);
        this.mVideoProcessUnit = videoProcessUnit;
        videoProcessUnit.updateCrop(this.mOutputWidth, this.mOutputHeight);
    }
}
