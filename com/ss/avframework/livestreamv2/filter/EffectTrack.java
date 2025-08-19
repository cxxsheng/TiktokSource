package com.ss.avframework.livestreamv2.filter;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.livestreamv2.filter.IEffectTrack;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class EffectTrack implements IEffectTrack {
    public long mEffectTrackId;
    public IVideoEffectProcessor mEffectWrapper;
    public IEffectTrack.IEventListener mEventListener;
    public Handler mHandler;
    public int mHeight;
    public Matrix mMatrix;
    public RenderView mRenderView;
    public SurfaceView mSurfaceView;
    public int mWidth;
    public int texture;
    public final String TAG = "EffectTrack";
    public boolean isFirstFrame = true;
    public final AtomicBoolean mOnFrame = new AtomicBoolean(false);
    public final AtomicBoolean mOnRelease = new AtomicBoolean(false);

    public void destroyTexture() {
        GLES20.glDeleteTextures(1, new int[]{this.texture}, 0);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IEffectTrack
    public int start() {
        Handler handler = this.mHandler;
        if (handler == null) {
            return -1;
        }
        handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.EffectTrack.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                EffectTrack effectTrack = EffectTrack.this;
                if (effectTrack.texture == 0) {
                    effectTrack.createTexture(effectTrack.mWidth, effectTrack.mHeight);
                }
                EffectTrack effectTrack2 = EffectTrack.this;
                int i = effectTrack2.texture;
                if (i > 0) {
                    effectTrack2.mEffectWrapper.setEffectTrackOutputTexture(effectTrack2.mEffectTrackId, i, effectTrack2.mWidth, effectTrack2.mHeight);
                    EffectTrack effectTrack3 = EffectTrack.this;
                    effectTrack3.mEffectWrapper.startEffectTrack(effectTrack3.mEffectTrackId);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IEffectTrack
    public int stop() {
        Handler handler = this.mHandler;
        if (handler == null) {
            return -1;
        }
        handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.EffectTrack.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                EffectTrack effectTrack = EffectTrack.this;
                effectTrack.mEffectWrapper.stopEffectTrack(effectTrack.mEffectTrackId, true);
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IEffectTrack
    public synchronized void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release. mOnRelease ");
        sb.append(this.mOnRelease.get());
        sb.append(", mOnFrame ");
        sb.append(this.mOnFrame.get());
        sb.append(". ");
        reportTrace(StringBuilderCache.release(sb), true);
        if (!this.mOnRelease.compareAndSet(false, true)) {
            return;
        }
        while (this.mOnFrame.get()) {
        }
        if (this.mEventListener != null) {
            this.mEventListener = null;
        }
        RenderView renderView = this.mRenderView;
        if (renderView != null) {
            renderView.release();
            this.mRenderView = null;
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.EffectTrack.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                EffectTrack.this.destroyTexture();
                EffectTrack effectTrack = EffectTrack.this;
                effectTrack.mEffectWrapper.destroyEffectTrack(effectTrack.mEffectTrackId);
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IEffectTrack
    public void setEventListener(IEffectTrack.IEventListener iEventListener) {
        this.mEventListener = iEventListener;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IEffectTrack
    public int setSurfaceView(SurfaceView surfaceView) {
        this.mSurfaceView = surfaceView;
        this.mRenderView = new RenderView(surfaceView);
        return 0;
    }

    private void reportTrace(String str, boolean z) {
        String strRelease;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stack trace: ");
            sb.append(Log.getStackTraceString(new Throwable()));
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(strRelease);
        AVLog.ioi("EffectTrack", StringBuilderCache.release(sb2));
    }

    public void createTexture(int i, int i2) {
        int iGenerateTexture = GlUtil.generateTexture(3553);
        this.texture = iGenerateTexture;
        if (iGenerateTexture > 0) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.texture);
            GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
            GLES20.glBindTexture(3553, 0);
        }
    }

    public void onFrame(final int i, final int i2) {
        this.mOnFrame.set(true);
        if (this.mOnRelease.get()) {
            this.mOnFrame.set(false);
            return;
        }
        int i3 = this.mWidth;
        if (i == i3 && i2 == this.mHeight) {
            if (this.mRenderView != null) {
                if (this.mMatrix == null) {
                    Matrix matrix = new Matrix();
                    this.mMatrix = matrix;
                    matrix.reset();
                    this.mMatrix.preTranslate(0.5f, 0.5f);
                    this.mMatrix.preScale(1.0f, -1.0f);
                    this.mMatrix.preTranslate(-0.5f, -0.5f);
                }
                TextureBufferImpl textureBufferImpl = new TextureBufferImpl(this.mWidth, this.mHeight, VideoFrame.TextureBuffer.Type.RGB, this.texture, this.mMatrix, (TextureBufferImpl.ToI420Interface) null, (Runnable) null, (VideoFrame.IExtraData) null);
                textureBufferImpl.updateCaptureMs(TimeUtils.currentTimeMs());
                textureBufferImpl.setROIInfo(null);
                VideoFrame videoFrame = new VideoFrame(textureBufferImpl, 0, TimeUtils.nanoTime());
                this.mRenderView.onFrame(videoFrame);
                videoFrame.release();
                if (this.isFirstFrame) {
                    this.isFirstFrame = false;
                    IEffectTrack.IEventListener iEventListener = this.mEventListener;
                    if (iEventListener != null) {
                        iEventListener.onEvent(1, "");
                    }
                }
            }
            this.mOnFrame.set(false);
            return;
        }
        reportTrace(String.format("frame size change: %dx%d -> %dx%d", Integer.valueOf(i3), Integer.valueOf(this.mHeight), Integer.valueOf(i), Integer.valueOf(i2)), false);
        destroyTexture();
        createTexture(i, i2);
        this.mWidth = i;
        this.mHeight = i2;
        Handler handler = this.mHandler;
        if (handler != null && this.mEffectWrapper != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.EffectTrack.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (EffectTrack.this.mOnRelease.get()) {
                        return;
                    }
                    EffectTrack effectTrack = EffectTrack.this;
                    effectTrack.mEffectWrapper.setEffectTrackOutputTexture(effectTrack.mEffectTrackId, effectTrack.texture, i, i2);
                }
            });
        }
        this.mOnFrame.set(false);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IEffectTrack
    public int setStickerPaths(final String[] strArr, final int[] iArr, final String str) {
        Handler handler = this.mHandler;
        if (handler == null) {
            return -1;
        }
        handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.EffectTrack.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                EffectTrack effectTrack = EffectTrack.this;
                IVideoEffectProcessor iVideoEffectProcessor = effectTrack.mEffectWrapper;
                long j = effectTrack.mEffectTrackId;
                String[] strArr2 = strArr;
                iVideoEffectProcessor.setEffectTrackStickerPaths(j, strArr2, iArr, strArr2.length, str);
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IEffectTrack
    public int updateStickerIntensity(final String str, final String str2, final float f) {
        Handler handler = this.mHandler;
        if (handler == null) {
            return -1;
        }
        handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.EffectTrack.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                EffectTrack effectTrack = EffectTrack.this;
                effectTrack.mEffectWrapper.updateEffectTrackStickerIntensity(effectTrack.mEffectTrackId, str, str2, f);
            }
        });
        return 0;
    }

    public EffectTrack(IVideoEffectProcessor iVideoEffectProcessor, Handler handler, int i, int i2) {
        this.mEffectWrapper = iVideoEffectProcessor;
        this.mHandler = handler;
        this.mWidth = i;
        this.mHeight = i2;
        if (iVideoEffectProcessor != null) {
            this.mEffectTrackId = iVideoEffectProcessor.createEffectTrack();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create effect track success. trackId:");
            sb.append(this.mEffectTrackId);
            AVLog.ioi("EffectTrack", StringBuilderCache.release(sb));
        }
    }
}
