package com.ss.avframework.livestreamv2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;

/* loaded from: classes8.dex */
public class BgRenderManager {
    public volatile Bitmap mBgBitMap;
    public int mBgBitmapTextureID;
    public VideoFrame mBgBitmapVideoFrame;
    public Context mContext;
    public final float[] mBitMapPrj = new float[16];
    public final float[] mBitMapTexMatrix = new float[16];
    public Object mBitmapFence = new Object();
    public volatile boolean mBitmapChange = false;

    public VideoFrame getBgVideoFrame() {
        return this.mBgBitmapVideoFrame;
    }

    public float[] getBitMapPrj() {
        return this.mBitMapPrj;
    }

    public float[] getBitMapTexMatrix() {
        return this.mBitMapTexMatrix;
    }

    public boolean isBitmapChange() {
        return this.mBitmapChange;
    }

    public void release() {
        releaseBgBitmapResource();
    }

    public void releaseBgBitmapResource() {
        VideoFrame videoFrame = this.mBgBitmapVideoFrame;
        if (videoFrame != null) {
            videoFrame.release();
            this.mBgBitmapVideoFrame = null;
        }
        if (this.mBgBitMap != null) {
            this.mBgBitMap.recycle();
            this.mBgBitMap = null;
        }
        int i = this.mBgBitmapTextureID;
        if (i > 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.mBgBitmapTextureID = 0;
        }
    }

    public void convertBitmapToTexture() {
        synchronized (this.mBitmapFence) {
            if (this.mBitmapChange && this.mBgBitMap == null) {
                releaseBgBitmapResource();
                return;
            }
            if (this.mBgBitMap == null) {
                return;
            }
            if (this.mBgBitmapTextureID == 0) {
                this.mBgBitmapTextureID = GlUtil.generateTexture(3553);
            }
            GLES20.glBindTexture(3553, this.mBgBitmapTextureID);
            GLUtils.texImage2D(3553, 0, this.mBgBitMap, 0);
            GLES20.glBindTexture(3553, 0);
            Matrix matrix = new Matrix();
            matrix.preTranslate(0.5f, 0.5f);
            matrix.preScale(1.0f, -1.0f);
            matrix.preTranslate(-0.5f, -0.5f);
            VideoFrame videoFrame = this.mBgBitmapVideoFrame;
            if (videoFrame != null) {
                videoFrame.release();
                this.mBgBitmapVideoFrame = null;
            }
            this.mBgBitmapVideoFrame = new VideoFrame(new TextureBufferImpl(this.mBgBitMap.getWidth(), this.mBgBitMap.getHeight(), VideoFrame.TextureBuffer.Type.RGB, this.mBgBitmapTextureID, matrix, (SurfaceTextureHelper) null, new Runnable() { // from class: com.ss.avframework.livestreamv2.BgRenderManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                }
            }), 0, 0L);
            this.mBgBitMap.recycle();
            this.mBgBitMap = null;
            this.mBitmapChange = false;
        }
    }

    public BgRenderManager(Context context) {
        this.mContext = context;
    }

    public void setBitMap(Bitmap bitmap) {
        synchronized (this.mBitmapFence) {
            if (bitmap == null) {
                this.mBgBitMap = null;
            } else {
                this.mBgBitMap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
            }
        }
        this.mBitmapChange = true;
    }

    public boolean prepareBitmap(int i, int i2) {
        if (this.mBitmapChange) {
            if (this.mBgBitMap == null) {
                releaseBgBitmapResource();
            } else {
                calcViewRatio(i, i2);
                convertBitmapToTexture();
            }
            this.mBitmapChange = false;
        }
        if (this.mBgBitmapVideoFrame == null) {
            return false;
        }
        return true;
    }

    public void calcViewRatio(int i, int i2) {
        if (this.mBgBitMap == null) {
            return;
        }
        android.opengl.Matrix.setIdentityM(this.mBitMapTexMatrix, 0);
        android.opengl.Matrix.setIdentityM(this.mBitMapPrj, 0);
        RendererCommon.calcWindRatio(false, false, false, i, i2, this.mBgBitMap.getWidth(), this.mBgBitMap.getHeight(), this.mBitMapPrj);
    }
}
