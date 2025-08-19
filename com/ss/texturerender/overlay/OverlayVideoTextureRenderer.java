package com.ss.texturerender.overlay;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.texturerender.ITexture;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.base.EGLRuntime;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLDefaultFilter;
import com.ss.texturerender.effect.GLOesTo2DFilter;
import com.ss.texturerender.overlay.FrameTimeQueue;
import com.ss.texturerender.vsync.VsyncHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes47.dex */
public class OverlayVideoTextureRenderer extends TextureRenderer {
    public static int ALL_VIDEO_STREAM_NUM = 2;
    public static int DROP_NUM_THRESHOLD = 3;
    public static int DROP_THRESHOLD_MS = 500;
    public int mAvailCount;
    public NormalClock mClock;
    public Surface mCurrentSurface;
    public GLDefaultFilter mDefaultDrawer;
    public EGLSurface mEglSurface;
    public FrameBuffer mFBO;
    public int mFBOTexH;
    public int mFBOTexW;
    public boolean mIsMakeCurrent;
    public boolean mIsOverlayRatioChanged;
    public boolean mIsVsyncWorking;
    public FrameTimeQueue mMainFrameTimeQueue;
    public VideoSurfaceTexture mMainSurfaceTexture;
    public ITexture mMainTex;
    public float[] mMainTexVerticesData;
    public int mMainVideoFastDropNum;
    public boolean mNeedSync;
    public GLOesTo2DFilter mOESDrawer;
    public float mOverlayRatio;
    public Vector<SurfaceTextureStatus> mReadySurfaceTextureVector;
    public FrameTimeQueue mSubFrameTimeQueue;
    public ITexture mSubTex;
    public float[] mSubTexVerticesData;
    public int mSubVideoFastDropNum;
    public int mTexType;
    public HashMap<VideoSurfaceTexture, Message> mTextureNotifyMap;
    public long mTid;
    public long mUpdateSurfaceTime;
    public VsyncHelper.VsyncCallback mVsyncCallback;
    public VsyncHelper mVsyncHelper;

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitEffectComponents() {
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void onInternalStateChanged(int i) {
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void updateDisplaySize(int i, int i2) {
    }

    public long getSurfaceUpdateTime() {
        return this.mUpdateSurfaceTime;
    }

    public long getMasterTimeStamp() {
        return this.mClock.getClock();
    }

    public int getConsumerHeight() {
        EGLSurface eGLSurface = this.mEglSurface;
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEGLRuntime.eglDisplay, eGLSurface, 12374, iArr, 0);
        return iArr[0];
    }

    public int getConsumerWidth() {
        EGLSurface eGLSurface = this.mEglSurface;
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEGLRuntime.eglDisplay, eGLSurface, 12375, iArr, 0);
        return iArr[0];
    }

    @Override // com.ss.texturerender.TextureRenderer
    public synchronized void release() {
        super.release();
        _dropAllFrames();
        this.mAvailCount = 0;
        this.mClock.stop();
    }

    private void _dropAllFrames() {
        Iterator<SurfaceTextureStatus> it = this.mReadySurfaceTextureVector.iterator();
        while (it.hasNext()) {
            SurfaceTextureStatus next = it.next();
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_dropAllFrames isMain:");
            sb.append(isMainSurface(next.surfaceTexture));
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            _updateTexImage(next.surfaceTexture);
            notify(next.surfaceTexture);
            it.remove();
        }
    }

    private int _render() {
        EGLSurface eGLSurface = this.mEglSurface;
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "no surface to render");
            return -1;
        }
        if (!EGL14.eglSwapBuffers(this.mEGLRuntime.eglDisplay, eGLSurface)) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "swap buffer failed");
            return -1;
        }
        return 0;
    }

    private void handleVsyncDraw() {
        _avSyncByVsync();
        if (_draw()) {
            _render();
        }
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleVsyncDraw end, ReadyVector size:");
        sb.append(this.mReadySurfaceTextureVector.size());
        TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
        if (this.mReadySurfaceTextureVector.isEmpty()) {
            this.mVsyncHelper.removeObserver(this.mVsyncCallback);
            this.mIsVsyncWorking = false;
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitGLComponents() {
        GLOesTo2DFilter gLOesTo2DFilter = this.mOESDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.release();
            this.mOESDrawer = null;
        }
        GLDefaultFilter gLDefaultFilter = this.mDefaultDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.release();
            this.mDefaultDrawer = null;
        }
        FrameBuffer frameBuffer = this.mFBO;
        if (frameBuffer != null) {
            frameBuffer.release();
            this.mFBO = null;
        }
        ITexture iTexture = this.mMainTex;
        if (iTexture != null) {
            iTexture.decRef();
            this.mMainTex = null;
        }
        ITexture iTexture2 = this.mSubTex;
        if (iTexture2 != null) {
            iTexture2.decRef();
            this.mSubTex = null;
        }
    }

    private boolean _makeCurrent() {
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "no surface for make current");
            return false;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "make current again");
        GLES20.glFinish();
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        EGLDisplay eGLDisplay = eGLRuntime.eglDisplay;
        EGLSurface eGLSurface = this.mEglSurface;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLRuntime.eglContext)) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("make current failed = ");
            sb.append(this.mEglSurface);
            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            return false;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "make current done");
        this.mIsMakeCurrent = true;
        return true;
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void initGLComponents() {
        if (this.mState == -1) {
            return;
        }
        try {
            GLOesTo2DFilter gLOesTo2DFilter = this.mOESDrawer;
            if (gLOesTo2DFilter != null) {
                gLOesTo2DFilter.release();
            }
            GLOesTo2DFilter gLOesTo2DFilter2 = new GLOesTo2DFilter(this.mTexType);
            this.mOESDrawer = gLOesTo2DFilter2;
            gLOesTo2DFilter2.init(null);
            GLDefaultFilter gLDefaultFilter = this.mDefaultDrawer;
            if (gLDefaultFilter != null) {
                gLDefaultFilter.release();
            }
            GLDefaultFilter gLDefaultFilter2 = new GLDefaultFilter(this.mTexType);
            this.mDefaultDrawer = gLDefaultFilter2;
            gLDefaultFilter2.init(null);
            this.mVsyncCallback = new VsyncHelper.VsyncCallback(this.mHandler);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.ov.OverlayVideoTextureRenderer", "initGLComponents", "java/lang/Exception", ProfileManager.VERSION);
            notifyEGLError(0, e.toString());
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "initGLComponents done");
    }

    private void _avSyncByVsync() {
        int i;
        long masterTimeStamp = getMasterTimeStamp();
        Iterator<SurfaceTextureStatus> it = this.mReadySurfaceTextureVector.iterator();
        while (it.hasNext()) {
            SurfaceTextureStatus next = it.next();
            long j = next.frameTime.pts - masterTimeStamp;
            if (j > DROP_THRESHOLD_MS) {
                if (isMainSurface(next.surfaceTexture)) {
                    i = this.mMainVideoFastDropNum + 1;
                    this.mMainVideoFastDropNum = i;
                } else {
                    i = this.mSubVideoFastDropNum + 1;
                    this.mSubVideoFastDropNum = i;
                }
                if (i <= DROP_NUM_THRESHOLD) {
                    next.status = SurfaceTextureStatus.NEED_DROP;
                } else {
                    next.status = SurfaceTextureStatus.NEED_NOT_DRAW;
                }
            } else {
                long j2 = 1000000 * j;
                if (j2 < this.mVsyncHelper.getVsyncDurationNs() * (-2)) {
                    next.status = SurfaceTextureStatus.NEED_DROP;
                } else if (j2 > this.mVsyncHelper.getVsyncDurationNs()) {
                    next.status = SurfaceTextureStatus.NEED_NOT_DRAW;
                } else {
                    next.status = SurfaceTextureStatus.NEED_DRAW;
                }
            }
            int i2 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_avSyncByVsync pts:");
            sb.append(next.frameTime.pts);
            sb.append(" master:");
            sb.append(masterTimeStamp);
            sb.append(" diff:");
            sb.append(j);
            sb.append(" isMainSurface:");
            sb.append(isMainSurface(next.surfaceTexture));
            sb.append(" status:");
            sb.append(next.status);
            TextureRenderLog.d(i2, str, StringBuilderCache.release(sb));
        }
    }

    private void _initFBOComponents() {
        VideoSurfaceTexture videoSurfaceTexture;
        VideoSurfaceTexture videoSurfaceTexture2;
        if (this.mFBO == null) {
            this.mFBO = new FrameBuffer();
        }
        if (this.mSubTex == null) {
            this.mSubTex = this.mTextureFactory.createTexture(3553, this.mTexType);
        }
        if (this.mMainTex == null) {
            this.mMainTex = this.mTextureFactory.createTexture(3553, this.mTexType);
        }
        int consumerWidth = getConsumerWidth();
        int consumerHeight = getConsumerHeight();
        if (consumerWidth > 0 && consumerHeight > 0) {
            if (this.mFBOTexW != consumerWidth || this.mFBOTexH != consumerHeight) {
                int i = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_initFBOComponents surface H:");
                sb.append(consumerHeight);
                sb.append(" W:");
                sb.append(consumerWidth);
                sb.append(" mFBOTexH:");
                sb.append(this.mFBOTexH);
                sb.append(" mFBOTexW:");
                sb.append(this.mFBOTexW);
                TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                GLES20.glBindTexture(3553, this.mSubTex.lock());
                GLES20.glTexImage2D(3553, 0, 6408, consumerWidth, consumerHeight, 0, 6408, 5121, null);
                this.mSubTex.unlock();
                int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "createTexture sub");
                if (iCheckGLError != 0 && (videoSurfaceTexture2 = this.mMainSurfaceTexture) != null) {
                    videoSurfaceTexture2.notifyError(iCheckGLError, 0, "createTexture sub");
                }
                ITexture iTexture = this.mMainTex;
                if (iTexture != null) {
                    GLES20.glBindTexture(3553, iTexture.lock());
                    GLES20.glTexImage2D(3553, 0, 6408, consumerWidth, consumerHeight, 0, 6408, 5121, null);
                    this.mMainTex.unlock();
                }
                int iCheckGLError2 = TexGLUtils.checkGLError(this.mTexType, "createTexture main");
                if (iCheckGLError2 != 0 && (videoSurfaceTexture = this.mMainSurfaceTexture) != null) {
                    videoSurfaceTexture.notifyError(iCheckGLError2, 0, "createTexture main");
                }
                this.mFBOTexH = consumerHeight;
                this.mFBOTexW = consumerWidth;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    private boolean _draw() {
        boolean z;
        boolean z2;
        ITexture iTexture;
        _initFBOComponents();
        Iterator<SurfaceTextureStatus> it = this.mReadySurfaceTextureVector.iterator();
        ?? r3 = 0;
        int i = 0;
        while (it.hasNext()) {
            SurfaceTextureStatus next = it.next();
            int i2 = next.status;
            if (i2 == SurfaceTextureStatus.NEED_DRAW) {
                i++;
            } else if (i2 == SurfaceTextureStatus.NEED_DROP) {
                int i3 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_draw drop isMainSurface:");
                sb.append(isMainSurface(next.surfaceTexture));
                TextureRenderLog.d(i3, str, StringBuilderCache.release(sb));
                _updateTexImage(next.surfaceTexture);
                notify(next.surfaceTexture);
                it.remove();
            }
        }
        if (!this.mNeedSync ? i <= 0 : i < ALL_VIDEO_STREAM_NUM) {
            z = false;
        } else {
            z = true;
        }
        int consumerWidth = getConsumerWidth();
        int consumerHeight = getConsumerHeight();
        Iterator<SurfaceTextureStatus> it2 = this.mReadySurfaceTextureVector.iterator();
        while (it2.hasNext()) {
            SurfaceTextureStatus next2 = it2.next();
            if (next2.status == SurfaceTextureStatus.NEED_DRAW) {
                if (isMainSurface(next2.surfaceTexture)) {
                    this.mMainVideoFastDropNum = r3;
                } else {
                    this.mSubVideoFastDropNum = r3;
                }
                _updateTexImage(next2.surfaceTexture);
                if (z && !next2.surfaceTexture.needDrop()) {
                    this.mNeedSync = r3;
                    ITexture texId = next2.surfaceTexture.getTexId();
                    int iLock = texId.lock();
                    GLOesTo2DFilter gLOesTo2DFilter = this.mOESDrawer;
                    if (isMainSurface(next2.surfaceTexture)) {
                        iTexture = this.mMainTex;
                    } else {
                        iTexture = this.mSubTex;
                    }
                    this.mFBO.bindTexture2D(iTexture.lock());
                    gLOesTo2DFilter.setSurfaceTexture(next2.surfaceTexture);
                    gLOesTo2DFilter.setOption(13000, GLDefaultFilter.mTextureVerticesData);
                    gLOesTo2DFilter.setOption(10006, consumerWidth);
                    gLOesTo2DFilter.setOption(10007, consumerHeight);
                    gLOesTo2DFilter.setOption(10010, 1);
                    gLOesTo2DFilter.process(new EffectTexture((EffectTextureManager) null, iLock, -1, -1, 36197, (Bundle) null), null);
                    iTexture.unlock();
                    texId.unlock();
                    notify(next2.surfaceTexture);
                    VideoSurfaceTexture videoSurfaceTexture = next2.surfaceTexture;
                    videoSurfaceTexture.notifyRenderFrame(videoSurfaceTexture.getSerial());
                    it2.remove();
                } else {
                    notify(next2.surfaceTexture);
                    it2.remove();
                }
            }
            r3 = 0;
        }
        if (!z && !this.mIsOverlayRatioChanged) {
            z2 = false;
        } else {
            z2 = true;
        }
        int i4 = this.mTexType;
        String str2 = this.LOG_TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("_draw needDrawCount:");
        sb2.append(i);
        sb2.append(" needDrawToFBO:");
        sb2.append(z);
        sb2.append(" needDrawToScreen");
        sb2.append(z2);
        sb2.append(" mNeedSync:");
        sb2.append(this.mNeedSync);
        TextureRenderLog.d(i4, str2, StringBuilderCache.release(sb2));
        if (z2) {
            GLES20.glBindFramebuffer(36160, 0);
            float[] fArr = this.mMainTexVerticesData;
            float f = this.mOverlayRatio;
            fArr[2] = f;
            fArr[6] = f;
            this.mDefaultDrawer.setOption(10008, 0);
            float f2 = consumerWidth;
            this.mDefaultDrawer.setOption(10006, (int) (this.mOverlayRatio * f2));
            this.mDefaultDrawer.setOption(10007, consumerHeight);
            this.mDefaultDrawer.setOption(13000, this.mMainTexVerticesData);
            this.mDefaultDrawer.setOption(10010, 1);
            this.mDefaultDrawer.process(new EffectTexture((EffectTextureManager) null, this.mMainTex.lock(), -1, -1, 3553, (Bundle) null), null);
            this.mMainTex.unlock();
            float[] fArr2 = this.mSubTexVerticesData;
            float f3 = this.mOverlayRatio;
            fArr2[0] = f3;
            fArr2[4] = f3;
            this.mDefaultDrawer.setOption(10008, (int) (f3 * f2));
            this.mDefaultDrawer.setOption(10006, (int) (f2 * (1.0f - this.mOverlayRatio)));
            this.mDefaultDrawer.setOption(10007, getConsumerHeight());
            this.mDefaultDrawer.setOption(13000, this.mSubTexVerticesData);
            this.mDefaultDrawer.setOption(10010, 0);
            this.mDefaultDrawer.process(new EffectTexture((EffectTextureManager) null, this.mSubTex.lock(), -1, -1, 3553, (Bundle) null), null);
            this.mSubTex.unlock();
            this.mIsOverlayRatioChanged = false;
        }
        return z2;
    }

    public void handleVsyncComing(Message message) {
        handleVsyncDraw();
    }

    private boolean isMainSurface(VideoSurfaceTexture videoSurfaceTexture) {
        if (videoSurfaceTexture == this.mMainSurfaceTexture) {
            return true;
        }
        return false;
    }

    public void updateMaster(long j) {
        this.mClock.updateClock(j);
    }

    private void _updateTexImage(VideoSurfaceTexture videoSurfaceTexture) {
        try {
            try {
                videoSurfaceTexture.lock();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.ov.OverlayVideoTextureRenderer", "_updateTexImage", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (videoSurfaceTexture.isRelease()) {
                return;
            }
            videoSurfaceTexture.updateTexImage();
        } finally {
            videoSurfaceTexture.unlock();
        }
    }

    private boolean needNotify(VideoSurfaceTexture videoSurfaceTexture) {
        Iterator<SurfaceTextureStatus> it = this.mReadySurfaceTextureVector.iterator();
        while (it.hasNext()) {
            if (it.next().surfaceTexture == videoSurfaceTexture) {
                return false;
            }
        }
        if (isMainSurface(videoSurfaceTexture)) {
            if (this.mMainFrameTimeQueue.getSize() > 0) {
                return false;
            }
            return true;
        }
        if (this.mSubFrameTimeQueue.getSize() > 0) {
            return false;
        }
        return true;
    }

    public void handleSetOverlayRatio(Message message) {
        float f = message.getData().getFloat("overlay_ratio");
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetOverlayRatio ratio:");
        sb.append(f);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        if (f != this.mOverlayRatio) {
            this.mOverlayRatio = f;
            this.mIsOverlayRatioChanged = true;
            if (!this.mIsVsyncWorking) {
                this.mVsyncHelper.addObserver(this.mVsyncCallback);
                this.mIsVsyncWorking = true;
            }
        }
    }

    private void notify(VideoSurfaceTexture videoSurfaceTexture) {
        Message message = this.mTextureNotifyMap.get(videoSurfaceTexture);
        if (message != null) {
            synchronized (message) {
                int i = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notify st:");
                sb.append(videoSurfaceTexture);
                sb.append(" MainQueue:");
                sb.append(this.mMainFrameTimeQueue.toString());
                sb.append(" SubQueue:");
                sb.append(this.mSubFrameTimeQueue.toString());
                TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                message.arg1 = Integer.MIN_VALUE;
                message.notify();
            }
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleFrameAvailable(Message message) {
        FrameTimeQueue.FrameTime frameTimePoll;
        long masterTimeStamp;
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) message.obj;
        if (isMainSurface(videoSurfaceTexture)) {
            frameTimePoll = this.mMainFrameTimeQueue.poll(videoSurfaceTexture.getTimestamp());
        } else {
            frameTimePoll = this.mSubFrameTimeQueue.poll(videoSurfaceTexture.getTimestamp());
        }
        long j = -1;
        if (frameTimePoll != null) {
            masterTimeStamp = frameTimePoll.pts - getMasterTimeStamp();
        } else {
            masterTimeStamp = -1;
        }
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleFrameAvailable,st = ");
        sb.append(videoSurfaceTexture);
        sb.append(" isMainSurface:");
        sb.append(isMainSurface(videoSurfaceTexture));
        sb.append(" pts:");
        if (frameTimePoll != null) {
            j = frameTimePoll.pts;
        }
        sb.append(j);
        sb.append(" master:");
        sb.append(getMasterTimeStamp());
        sb.append(" diff:");
        sb.append(masterTimeStamp);
        TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
        if (masterTimeStamp < 0) {
            _updateTexImage(videoSurfaceTexture);
            notify(videoSurfaceTexture);
        } else {
            if (!this.mIsVsyncWorking) {
                this.mVsyncHelper.addObserver(this.mVsyncCallback);
                this.mIsVsyncWorking = true;
            }
            this.mReadySurfaceTextureVector.add(new SurfaceTextureStatus(videoSurfaceTexture, frameTimePoll));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.texturerender.TextureRenderer
    public void handleGLThreadMessage(Message message) {
        boolean z = true;
        switch (message.what) {
            case 26:
                if (!isMainSurface((VideoSurfaceTexture) message.obj)) {
                    return;
                }
                int i = message.arg1;
                if (i != 1) {
                    if (i != 3) {
                        if (i != 4) {
                            return;
                        }
                        this.mClock.pause();
                        return;
                    } else {
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "TEXTURE_STATE_STOP");
                        this.mMainFrameTimeQueue.clear();
                        this.mSubFrameTimeQueue.clear();
                        this.mClock.stop();
                        return;
                    }
                }
                this.mClock.start();
                return;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                handleSetOverlayRatio(message);
                return;
            case 28:
                handleVsyncComing(message);
                return;
            case 29:
            case 30:
            default:
                return;
            case 31:
                if (message.arg1 != 1) {
                    z = false;
                }
                this.mNeedSync = z;
                int i2 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MSG_SET_OVERLAY_SYNC mNeedSync:");
                sb.append(this.mNeedSync);
                TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
                return;
            case 32:
                Bundle data = message.getData();
                VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) data.getSerializable("texture");
                FrameTimeQueue.FrameTime frameTime = (FrameTimeQueue.FrameTime) data.getSerializable("update_frame_time");
                if (isMainSurface(videoSurfaceTexture)) {
                    String string = data.getString("master_clock");
                    if (!TextUtils.isEmpty(string)) {
                        updateMaster(Long.parseLong(string.trim()) + (SystemClock.elapsedRealtime() - data.getLong("master_clock_diff")));
                    }
                }
                boolean zNeedNotify = needNotify(videoSurfaceTexture);
                if (zNeedNotify) {
                    Message message2 = (Message) message.obj;
                    synchronized (message2) {
                        message2.arg1 = (int) frameTime.pts;
                        message.obj.notify();
                    }
                }
                this.mTextureNotifyMap.put(videoSurfaceTexture, message.obj);
                if (isMainSurface(videoSurfaceTexture)) {
                    this.mMainFrameTimeQueue.add(frameTime);
                } else {
                    this.mSubFrameTimeQueue.add(frameTime);
                }
                int i3 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MSG_UPDATE_FRAME_TIME needNotify:");
                sb2.append(zNeedNotify);
                sb2.append(" MainQueue:");
                sb2.append(this.mMainFrameTimeQueue.getSize());
                sb2.append(" SubQueue:");
                sb2.append(this.mSubFrameTimeQueue.getSize());
                TextureRenderLog.i(i3, str2, StringBuilderCache.release(sb2));
                return;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                this.mMainSurfaceTexture = (VideoSurfaceTexture) message.obj;
                int i4 = this.mTexType;
                String str3 = this.LOG_TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("MSG_SET_MAIN_SURFACE st:");
                sb3.append(this.mMainSurfaceTexture);
                TextureRenderLog.i(i4, str3, StringBuilderCache.release(sb3));
                return;
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleSetSurface(Message message) {
        Bundle data = message.getData();
        if (data != null) {
            VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) data.getSerializable("texture");
            if (videoSurfaceTexture != null) {
                Surface updateSurface = videoSurfaceTexture.getUpdateSurface();
                Surface surface = this.mCurrentSurface;
                if (surface != null && surface == updateSurface) {
                    if (updateSurface.toString().contains("SurfaceTexture")) {
                        TextureRenderLog.e(this.mTexType, this.LOG_TAG, "set same surface, return");
                        return;
                    }
                } else if (updateSurface == null) {
                    _dropAllFrames();
                    if (this.mCurrentSurface == null) {
                        TextureRenderLog.e(this.mTexType, this.LOG_TAG, "reset null surface, return");
                        return;
                    }
                }
                if (this.mEglSurface != EGL14.EGL_NO_SURFACE) {
                    int i = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("destory previous surface = ");
                    sb.append(this.mEglSurface);
                    TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                    if (updateSurface == null) {
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "make current to dummy surface due to non render surface");
                        EGLRuntime eGLRuntime = this.mEGLRuntime;
                        EGLDisplay eGLDisplay = eGLRuntime.eglDisplay;
                        EGLSurface eGLSurface = eGLRuntime.eglDummySurface;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLRuntime.eglContext);
                    }
                    boolean zEglDestroySurface = EGL14.eglDestroySurface(this.mEGLRuntime.eglDisplay, this.mEglSurface);
                    this.mEglSurface = EGL14.EGL_NO_SURFACE;
                    this.mIsMakeCurrent = false;
                    int i2 = this.mTexType;
                    String str2 = this.LOG_TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("destory previous surface done = ");
                    sb2.append(this.mEglSurface);
                    sb2.append(" ret:");
                    sb2.append(zEglDestroySurface);
                    TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
                }
                if (updateSurface != null && updateSurface.isValid()) {
                    int[] iArr = {12344};
                    try {
                        int i3 = this.mTexType;
                        String str3 = this.LOG_TAG;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("create window surface from ");
                        sb3.append(updateSurface);
                        TextureRenderLog.i(i3, str3, StringBuilderCache.release(sb3));
                        EGLRuntime eGLRuntime2 = this.mEGLRuntime;
                        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLRuntime2.eglDisplay, eGLRuntime2.eglConfig, updateSurface, iArr, 0);
                        this.mEglSurface = eGLSurfaceEglCreateWindowSurface;
                        if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
                            int i4 = this.mTexType;
                            String str4 = this.LOG_TAG;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("create window surface failed");
                            sb4.append(GLUtils.getEGLErrorString(EGL14.eglGetError()));
                            TextureRenderLog.i(i4, str4, StringBuilderCache.release(sb4));
                            return;
                        }
                        _makeCurrent();
                        float[] fArr = GLDefaultFilter.mTextureVerticesData;
                        int length = fArr.length;
                        float[] fArr2 = new float[length];
                        this.mMainTexVerticesData = fArr2;
                        System.arraycopy(fArr, 0, fArr2, 0, length);
                        float[] fArr3 = new float[length];
                        this.mSubTexVerticesData = fArr3;
                        System.arraycopy(GLDefaultFilter.mTextureVerticesData, 0, fArr3, 0, length);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.texturerender.ov.OverlayVideoTextureRenderer", "handleSetSurface", "java/lang/Exception", ProfileManager.VERSION);
                        TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create current exception failed");
                        return;
                    }
                }
                this.mUpdateSurfaceTime = System.nanoTime();
                this.mCurrentSurface = updateSurface;
                Object obj = message.obj;
                if (obj != null) {
                    synchronized (obj) {
                        obj.notify();
                    }
                }
                int i5 = this.mTexType;
                String str5 = this.LOG_TAG;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("set surface done, mEglSurface=");
                sb5.append(this.mEglSurface);
                TextureRenderLog.i(i5, str5, StringBuilderCache.release(sb5));
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(this.LOG_TAG);
            sb6.append(" update surface but missing texture");
            throw new RuntimeException(StringBuilderCache.release(sb6));
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(this.LOG_TAG);
        sb7.append(" update surface but missing bundle?");
        throw new RuntimeException(StringBuilderCache.release(sb7));
    }

    public OverlayVideoTextureRenderer(EffectConfig effectConfig, int i) {
        this(effectConfig, i, null, null);
    }

    public static class SurfaceTextureStatus {
        public static int NEED_DRAW = 1;
        public static int NEED_DROP = 3;
        public static int NEED_NOT_DRAW = 2;
        public FrameTimeQueue.FrameTime frameTime;
        public int status = NEED_DRAW;
        public VideoSurfaceTexture surfaceTexture;

        public SurfaceTextureStatus(VideoSurfaceTexture videoSurfaceTexture, FrameTimeQueue.FrameTime frameTime) {
            this.surfaceTexture = videoSurfaceTexture;
            this.frameTime = frameTime;
        }
    }

    public OverlayVideoTextureRenderer(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        super(effectConfig, i, eGLContext, eGLConfig, false);
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mOverlayRatio = 0.5f;
        this.mTextureNotifyMap = new HashMap<>();
        this.mTexType = -1;
        this.mReadySurfaceTextureVector = new Vector<>(2);
        this.mVsyncHelper = new VsyncHelper(TextureRenderManager.getManager().getContext(), this.mTexType);
        this.mMainFrameTimeQueue = new FrameTimeQueue();
        this.mSubFrameTimeQueue = new FrameTimeQueue();
        this.mTexType = i;
        this.mClock = new NormalClock(i);
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "OverlayVideoTextureRenderer");
    }
}
