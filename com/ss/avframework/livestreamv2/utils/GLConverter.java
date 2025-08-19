package com.ss.avframework.livestreamv2.utils;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.GlobalControler;
import com.ss.avframework.utils.ThreadUtils;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class GLConverter {
    public final int mAlignment;
    public TinyTextureBufferPool.TinyTextureBuffer mCurrentTextureBuffer;
    public GlRenderDrawer mGlDrawer;
    public final Handler mHandler;
    public int mHeight;
    public float[] mProj;
    public GlTextureFrameBuffer mTextureFrameBuffer;
    public final Map<Integer, TinyGLTextureFrameBufferPool.TinyGLTextureFrameBuffer> mTextureFrameBufferMap;
    public final float[] mTextureMatrix;
    public final TinyGLTextureFrameBufferPool mTinyGLTextureFrameBufferPool;
    public final TinyTextureBufferPool mTinyTextureBufferPool;
    public int mWidth;
    public ByteBuffer mYuvBuffer;
    public final int[] mYuvTex;

    public void release() {
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.GLConverter.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                GLConverter.this.releaseYuvTexturesOnGlThread();
                GLConverter.this.releaseTextureOnGlThread();
            }
        });
    }

    public void unlockYuvTextures() {
        TinyTextureBufferPool.TinyTextureBuffer tinyTextureBuffer = this.mCurrentTextureBuffer;
        if (tinyTextureBuffer != null) {
            this.mTinyTextureBufferPool.unlockTexture(tinyTextureBuffer);
            this.mCurrentTextureBuffer = null;
        }
    }

    public int[] lockYuvTextures() {
        if (this.mTinyTextureBufferPool != null) {
            unlockYuvTextures();
            TinyTextureBufferPool.TinyTextureBuffer tinyTextureBufferLockTexture = this.mTinyTextureBufferPool.lockTexture(this.mWidth, this.mHeight);
            this.mCurrentTextureBuffer = tinyTextureBufferLockTexture;
            if (tinyTextureBufferLockTexture != null) {
                return tinyTextureBufferLockTexture.textures;
            }
            return null;
        }
        return this.mYuvTex;
    }

    public void releaseTextureOnGlThread() {
        GlRenderDrawer glRenderDrawer = this.mGlDrawer;
        if (glRenderDrawer != null) {
            glRenderDrawer.release();
            this.mGlDrawer = null;
        }
        GlTextureFrameBuffer glTextureFrameBuffer = this.mTextureFrameBuffer;
        if (glTextureFrameBuffer != null) {
            glTextureFrameBuffer.release();
            this.mTextureFrameBuffer = null;
        }
    }

    public void releaseYuvTexturesOnGlThread() {
        int[] iArr = this.mYuvTex;
        if (iArr[0] > 0) {
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            int[] iArr2 = this.mYuvTex;
            iArr2[0] = 0;
            iArr2[1] = 0;
            iArr2[2] = 0;
        }
    }

    public void removeUnLockedBuffers() {
        if (this.mTinyTextureBufferPool != null || this.mTinyGLTextureFrameBufferPool != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.GLConverter.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    TinyTextureBufferPool tinyTextureBufferPool = GLConverter.this.mTinyTextureBufferPool;
                    if (tinyTextureBufferPool != null) {
                        tinyTextureBufferPool.removeUnLockedTextures();
                    }
                    TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool = GLConverter.this.mTinyGLTextureFrameBufferPool;
                    if (tinyGLTextureFrameBufferPool != null) {
                        tinyGLTextureFrameBufferPool.removeUnLockedFrameBuffers();
                    }
                }
            });
        }
    }

    public int align(int i) {
        int i2 = this.mAlignment;
        return (((i + i2) - 1) / i2) * i2;
    }

    public void unLockTexture(final int i) {
        if (this.mTinyGLTextureFrameBufferPool != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.GLConverter.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GLConverter gLConverter = GLConverter.this;
                    gLConverter.mTinyGLTextureFrameBufferPool.unlockTextureFrameBuffer(gLConverter.mTextureFrameBufferMap.remove(Integer.valueOf(i)));
                }
            });
        }
    }

    private void createTexture(final int i, final int i2) {
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.GLConverter.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                GLConverter gLConverter = GLConverter.this;
                if (gLConverter.mGlDrawer == null) {
                    gLConverter.mGlDrawer = new GlRenderDrawer();
                }
                GLConverter gLConverter2 = GLConverter.this;
                if (gLConverter2.mTinyGLTextureFrameBufferPool == null) {
                    if (gLConverter2.mTextureFrameBuffer == null) {
                        gLConverter2.mTextureFrameBuffer = new GlTextureFrameBuffer(6408);
                    }
                    GLConverter.this.mTextureFrameBuffer.setSize(i, i2);
                }
                int iAlign = GLConverter.this.align(i);
                int i3 = (iAlign + 1) >> 1;
                int i4 = (i2 + 1) >> 1;
                GLConverter gLConverter3 = GLConverter.this;
                if (gLConverter3.mTinyTextureBufferPool == null) {
                    gLConverter3.releaseYuvTexturesOnGlThread();
                    GLConverter gLConverter4 = GLConverter.this;
                    gLConverter4.mYuvTex[0] = gLConverter4.genTextureWithInit(33984, iAlign, i2);
                    GLConverter gLConverter5 = GLConverter.this;
                    gLConverter5.mYuvTex[1] = gLConverter5.genTextureWithInit(33985, i3, i4);
                    GLConverter gLConverter6 = GLConverter.this;
                    gLConverter6.mYuvTex[2] = gLConverter6.genTextureWithInit(33986, i3, i4);
                }
                GLConverter gLConverter7 = GLConverter.this;
                gLConverter7.mWidth = i;
                gLConverter7.mHeight = i2;
                gLConverter7.mProj = null;
            }
        });
    }

    public GLConverter(TinyTextureBufferPool tinyTextureBufferPool, TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool, Handler handler) {
        this(tinyTextureBufferPool, tinyGLTextureFrameBufferPool, handler, false);
    }

    public int convertAndLockTexture(final int i, final int i2, final int i3) {
        if (this.mGlDrawer == null || i2 != this.mWidth || i3 != this.mHeight) {
            createTexture(i2, i3);
        }
        final GlRenderDrawer glRenderDrawer = this.mGlDrawer;
        if (this.mTinyTextureBufferPool == null && i <= 0) {
            return -102;
        }
        if (this.mTinyGLTextureFrameBufferPool == null && this.mTextureFrameBuffer == null) {
            return -103;
        }
        final int[] iArr = new int[1];
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.GLConverter.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                GLConverter gLConverter = GLConverter.this;
                GlTextureFrameBuffer glTextureFrameBuffer = gLConverter.mTextureFrameBuffer;
                TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool = gLConverter.mTinyGLTextureFrameBufferPool;
                if (tinyGLTextureFrameBufferPool != null) {
                    TinyGLTextureFrameBufferPool.TinyGLTextureFrameBuffer tinyGLTextureFrameBufferLockTextureFrameBuffer = tinyGLTextureFrameBufferPool.lockTextureFrameBuffer(i2, i3);
                    if (tinyGLTextureFrameBufferLockTextureFrameBuffer != null) {
                        glTextureFrameBuffer = tinyGLTextureFrameBufferLockTextureFrameBuffer.glTextureFrameBuffer;
                        GLConverter.this.mTextureFrameBufferMap.put(Integer.valueOf(glTextureFrameBuffer.getTextureId()), tinyGLTextureFrameBufferLockTextureFrameBuffer);
                        iArr[0] = glTextureFrameBuffer.getTextureId();
                    } else {
                        iArr[0] = -1;
                        return;
                    }
                } else if (glTextureFrameBuffer != null) {
                    glTextureFrameBuffer.setSize(i2, i3);
                    iArr[0] = glTextureFrameBuffer.getTextureId();
                } else {
                    iArr[0] = -1;
                    return;
                }
                GLES20.glBindFramebuffer(36160, glTextureFrameBuffer.getFrameBufferId());
                GlRenderDrawer glRenderDrawer2 = glRenderDrawer;
                int i4 = i;
                GLConverter gLConverter2 = GLConverter.this;
                glRenderDrawer2.drawOes(i4, gLConverter2.mProj, gLConverter2.mTextureMatrix, 0, 0, i2, i3);
                if (GLThreadManager.isEnableForceGLFinish()) {
                    GLES20.glFinish();
                } else {
                    GLES20.glFlush();
                }
                GLES20.glBindFramebuffer(36160, 0);
            }
        });
        return iArr[0];
    }

    public int genTextureWithInit(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glActiveTexture(i);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameterf(3553, 10241, GlUtil.getFilterType(9729));
        GLES20.glTexParameterf(3553, 10240, GlUtil.getFilterType(9729));
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6409, i2, i3, 0, 6409, 5121, null);
        return iArr[0];
    }

    public GLConverter(TinyTextureBufferPool tinyTextureBufferPool, TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool, Handler handler, boolean z) {
        float[] fArrIdentityMatrix;
        boolean z2;
        this.mYuvTex = new int[]{0, 0, 0};
        AVLog.iow("GLConverter", "create GLConverter.");
        this.mTinyTextureBufferPool = tinyTextureBufferPool;
        this.mTinyGLTextureFrameBufferPool = tinyGLTextureFrameBufferPool;
        this.mHandler = handler;
        this.mAlignment = GlobalControler.getYuvBufferAlignment();
        if (z) {
            fArrIdentityMatrix = RendererCommon.verticalFlipMatrix();
        } else {
            fArrIdentityMatrix = RendererCommon.identityMatrix();
        }
        this.mTextureMatrix = fArrIdentityMatrix;
        this.mTextureFrameBufferMap = new ConcurrentHashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Create GLConverter: TinyGLTextureFrameBufferPool:");
        if (tinyGLTextureFrameBufferPool != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(" TinyTextureBufferPool:");
        sb.append(tinyTextureBufferPool != null);
        AVLog.iow("GLConverter", StringBuilderCache.release(sb));
    }

    public int convertAndLockTexture(final ByteBuffer byteBuffer, final int i, final int i2, final int i3) {
        if (this.mGlDrawer == null || i2 != this.mWidth || i3 != this.mHeight) {
            createTexture(i2, i3);
        }
        if (this.mTinyTextureBufferPool == null && this.mYuvTex[0] <= 0) {
            return -102;
        }
        if (this.mTinyGLTextureFrameBufferPool == null && this.mTextureFrameBuffer == null) {
            return -103;
        }
        if (byteBuffer.capacity() < ((i2 * i3) * 3) / 2) {
            return -104;
        }
        final int[] iArr = new int[1];
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.GLConverter.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ByteBuffer byteBufferSlice;
                ByteBuffer byteBufferSlice2;
                ByteBuffer byteBufferSlice3;
                GLConverter gLConverter = GLConverter.this;
                if (gLConverter.mGlDrawer == null) {
                    iArr[0] = -1;
                    return;
                }
                int iAlign = gLConverter.align(i2);
                if (iAlign == i2 && byteBuffer.isDirect()) {
                    byteBuffer.position(0);
                    byteBuffer.limit(i2 * i3);
                    byteBufferSlice = byteBuffer.slice();
                    byteBuffer.position(i2 * i3);
                    byteBuffer.limit(((i2 * i3) * 5) / 4);
                    byteBufferSlice2 = byteBuffer.slice();
                    byteBuffer.position(((i2 * i3) * 5) / 4);
                    byteBuffer.limit(((i2 * i3) * 3) / 2);
                    byteBufferSlice3 = byteBuffer.slice();
                } else {
                    int i4 = ((i3 * iAlign) * 3) / 2;
                    ByteBuffer byteBuffer2 = GLConverter.this.mYuvBuffer;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < i4) {
                        GLConverter.this.mYuvBuffer = ByteBuffer.allocateDirect(i4);
                    }
                    byteBuffer.position(0);
                    GLConverter.this.mYuvBuffer.position(0);
                    GLConverter.this.mYuvBuffer.limit(i3 * iAlign);
                    byteBufferSlice = GLConverter.this.mYuvBuffer.slice();
                    int i5 = i2;
                    if (iAlign == i5) {
                        byteBuffer.limit(i5 * i3);
                        byteBufferSlice.put(byteBuffer);
                    } else {
                        for (int i6 = 0; i6 < i3; i6++) {
                            ByteBuffer byteBuffer3 = byteBuffer;
                            byteBuffer3.limit(byteBuffer3.position() + i2);
                            byteBufferSlice.put(byteBuffer);
                            byteBufferSlice.position((byteBufferSlice.position() + iAlign) - i2);
                        }
                    }
                    byteBufferSlice.position(0);
                    GLConverter.this.mYuvBuffer.position(i3 * iAlign);
                    GLConverter.this.mYuvBuffer.limit(((i3 * iAlign) * 5) / 4);
                    byteBufferSlice2 = GLConverter.this.mYuvBuffer.slice();
                    int i7 = i2;
                    if (iAlign == i7) {
                        byteBuffer.limit(((i7 * i3) * 5) / 4);
                        byteBufferSlice2.put(byteBuffer);
                    } else {
                        for (int i8 = 0; i8 < i3 / 2; i8++) {
                            ByteBuffer byteBuffer4 = byteBuffer;
                            byteBuffer4.limit(byteBuffer4.position() + (i2 / 2));
                            byteBufferSlice2.put(byteBuffer);
                            byteBufferSlice2.position(byteBufferSlice2.position() + ((iAlign - i2) / 2));
                        }
                    }
                    byteBufferSlice2.position(0);
                    GLConverter.this.mYuvBuffer.position(((i3 * iAlign) * 5) / 4);
                    GLConverter.this.mYuvBuffer.limit(((i3 * iAlign) * 3) / 2);
                    byteBufferSlice3 = GLConverter.this.mYuvBuffer.slice();
                    int i9 = i2;
                    if (iAlign == i9) {
                        byteBuffer.limit(((i9 * i3) * 3) / 2);
                        byteBufferSlice3.put(byteBuffer);
                    } else {
                        for (int i10 = 0; i10 < i3 / 2; i10++) {
                            ByteBuffer byteBuffer5 = byteBuffer;
                            byteBuffer5.limit(byteBuffer5.position() + (i2 / 2));
                            byteBufferSlice3.put(byteBuffer);
                            byteBufferSlice3.position(byteBufferSlice3.position() + ((iAlign - i2) / 2));
                        }
                    }
                    byteBufferSlice3.position(0);
                }
                int[] iArrLockYuvTextures = GLConverter.this.lockYuvTextures();
                if (iArrLockYuvTextures == null) {
                    iArr[0] = -1;
                    return;
                }
                GLConverter.this.updateI420Image(iArrLockYuvTextures, iAlign, i3, byteBufferSlice, byteBufferSlice2, byteBufferSlice3);
                GLConverter gLConverter2 = GLConverter.this;
                GlTextureFrameBuffer glTextureFrameBuffer = gLConverter2.mTextureFrameBuffer;
                TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool = gLConverter2.mTinyGLTextureFrameBufferPool;
                if (tinyGLTextureFrameBufferPool != null) {
                    TinyGLTextureFrameBufferPool.TinyGLTextureFrameBuffer tinyGLTextureFrameBufferLockTextureFrameBuffer = tinyGLTextureFrameBufferPool.lockTextureFrameBuffer(i2, i3);
                    if (tinyGLTextureFrameBufferLockTextureFrameBuffer != null) {
                        glTextureFrameBuffer = tinyGLTextureFrameBufferLockTextureFrameBuffer.glTextureFrameBuffer;
                        GLConverter.this.mTextureFrameBufferMap.put(Integer.valueOf(glTextureFrameBuffer.getTextureId()), tinyGLTextureFrameBufferLockTextureFrameBuffer);
                        iArr[0] = glTextureFrameBuffer.getTextureId();
                    } else {
                        iArr[0] = -1;
                        return;
                    }
                } else if (glTextureFrameBuffer != null) {
                    glTextureFrameBuffer.setSize(i2, i3);
                    iArr[0] = glTextureFrameBuffer.getTextureId();
                } else {
                    iArr[0] = -1;
                    return;
                }
                GLES20.glBindFramebuffer(36160, glTextureFrameBuffer.getFrameBufferId());
                GLConverter gLConverter3 = GLConverter.this;
                if (gLConverter3.mProj == null) {
                    gLConverter3.mProj = RendererCommon.identityMatrix();
                    int i11 = i2;
                    if (iAlign != i11) {
                        Matrix.orthoM(GLConverter.this.mProj, 0, -1.0f, ((((i11 * 1.0f) - 0.45f) / iAlign) * 2.0f) - 1.0f, -1.0f, 1.0f, 1.0f, -1.0f);
                    }
                }
                GLConverter gLConverter4 = GLConverter.this;
                gLConverter4.mGlDrawer.drawYuv(iArrLockYuvTextures, gLConverter4.mProj, gLConverter4.mTextureMatrix, 0, 0, i2, i3, i);
                if (GLThreadManager.isEnableForceGLFinish()) {
                    GLES20.glFinish();
                } else {
                    GLES20.glFlush();
                }
                GLES20.glBindFramebuffer(36160, 0);
                GLConverter.this.unlockYuvTextures();
            }
        });
        return iArr[0];
    }

    private void updateTexSubImage(int i, int i2, int i3, int i4, ByteBuffer byteBuffer) {
        GLES20.glActiveTexture(i);
        GLES20.glBindTexture(3553, i2);
        GLES20.glTexSubImage2D(3553, 0, 0, 0, i3, i4, 6409, 5121, byteBuffer);
    }

    public void updateI420Image(int[] iArr, int i, int i2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3) {
        int i3 = (i + 1) >> 1;
        int i4 = (i2 + 1) >> 1;
        updateTexSubImage(33984, iArr[0], i, i2, byteBuffer);
        updateTexSubImage(33985, iArr[1], i3, i4, byteBuffer2);
        updateTexSubImage(33986, iArr[2], i3, i4, byteBuffer3);
    }

    public int convertAndLockTexture(final ByteBuffer byteBuffer, final ByteBuffer byteBuffer2, final ByteBuffer byteBuffer3, final int i, final int i2, final int i3) {
        if (this.mGlDrawer == null || i2 != this.mWidth || i3 != this.mHeight) {
            createTexture(i2, i3);
        }
        final GlRenderDrawer glRenderDrawer = this.mGlDrawer;
        if (this.mTinyTextureBufferPool == null && this.mYuvTex[0] <= 0) {
            return -102;
        }
        if (this.mTinyGLTextureFrameBufferPool == null && this.mTextureFrameBuffer == null) {
            return -103;
        }
        final int[] iArr = new int[1];
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.utils.GLConverter.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iAlign = GLConverter.this.align(i2);
                int[] iArrLockYuvTextures = GLConverter.this.lockYuvTextures();
                if (iArrLockYuvTextures == null) {
                    iArr[0] = -1;
                    return;
                }
                GLConverter.this.updateI420Image(iArrLockYuvTextures, iAlign, i3, byteBuffer, byteBuffer2, byteBuffer3);
                GLConverter gLConverter = GLConverter.this;
                GlTextureFrameBuffer glTextureFrameBuffer = gLConverter.mTextureFrameBuffer;
                TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool = gLConverter.mTinyGLTextureFrameBufferPool;
                if (tinyGLTextureFrameBufferPool != null) {
                    TinyGLTextureFrameBufferPool.TinyGLTextureFrameBuffer tinyGLTextureFrameBufferLockTextureFrameBuffer = tinyGLTextureFrameBufferPool.lockTextureFrameBuffer(i2, i3);
                    if (tinyGLTextureFrameBufferLockTextureFrameBuffer != null) {
                        glTextureFrameBuffer = tinyGLTextureFrameBufferLockTextureFrameBuffer.glTextureFrameBuffer;
                        GLConverter.this.mTextureFrameBufferMap.put(Integer.valueOf(glTextureFrameBuffer.getTextureId()), tinyGLTextureFrameBufferLockTextureFrameBuffer);
                        iArr[0] = glTextureFrameBuffer.getTextureId();
                    } else {
                        iArr[0] = -1;
                        return;
                    }
                } else if (glTextureFrameBuffer != null) {
                    glTextureFrameBuffer.setSize(i2, i3);
                    iArr[0] = glTextureFrameBuffer.getTextureId();
                } else {
                    iArr[0] = -1;
                    return;
                }
                GLES20.glBindFramebuffer(36160, glTextureFrameBuffer.getFrameBufferId());
                GLConverter gLConverter2 = GLConverter.this;
                if (gLConverter2.mProj == null) {
                    gLConverter2.mProj = RendererCommon.identityMatrix();
                    int i4 = i2;
                    if (iAlign != i4) {
                        Matrix.orthoM(GLConverter.this.mProj, 0, -1.0f, ((((i4 * 1.0f) - 0.45f) / iAlign) * 2.0f) - 1.0f, -1.0f, 1.0f, 1.0f, -1.0f);
                    }
                }
                GlRenderDrawer glRenderDrawer2 = glRenderDrawer;
                GLConverter gLConverter3 = GLConverter.this;
                glRenderDrawer2.drawYuv(iArrLockYuvTextures, gLConverter3.mProj, gLConverter3.mTextureMatrix, 0, 0, i2, i3, i);
                if (GLThreadManager.isEnableForceGLFinish()) {
                    GLES20.glFinish();
                } else {
                    GLES20.glFlush();
                }
                GLES20.glBindFramebuffer(36160, 0);
                GLConverter.this.unlockYuvTextures();
            }
        });
        return iArr[0];
    }
}
