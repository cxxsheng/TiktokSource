package com.ss.avframework.utils;

import android.graphics.Matrix;
import android.opengl.GLES20;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class LoadYUVHelper {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public boolean mDrawerNeedRelease;
    public GlRenderDrawer mGlDrawer;
    public int mHeight;
    public ByteBuffer mNewBuffersU;
    public ByteBuffer mNewBuffersV;
    public ByteBuffer mNewBuffersY;
    public boolean mRelease;
    public GlTextureFrameBuffer mTextureFrameBuffer;
    public boolean mTextureFrameBufferNeedRelease;
    public int mWidth;
    public final int[] mYuvTex = {0, 0, 0};

    public int getTextureId() {
        GlTextureFrameBuffer glTextureFrameBuffer = this.mTextureFrameBuffer;
        if (glTextureFrameBuffer != null) {
            return glTextureFrameBuffer.getTextureId();
        }
        return 0;
    }

    private void releaseTextureOnGlThread() {
        releaseYuvTexturesOnGlThread();
        GlRenderDrawer glRenderDrawer = this.mGlDrawer;
        if (glRenderDrawer != null) {
            if (this.mDrawerNeedRelease) {
                glRenderDrawer.release();
            }
            this.mGlDrawer = null;
        }
        GlTextureFrameBuffer glTextureFrameBuffer = this.mTextureFrameBuffer;
        if (glTextureFrameBuffer != null) {
            if (this.mTextureFrameBufferNeedRelease) {
                glTextureFrameBuffer.release();
            }
            this.mTextureFrameBuffer = null;
        }
    }

    private void releaseYuvTexturesOnGlThread() {
        int[] iArr = this.mYuvTex;
        if (iArr[0] > 0) {
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            int i = 0;
            while (true) {
                int[] iArr2 = this.mYuvTex;
                if (i < iArr2.length) {
                    iArr2[i] = 0;
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void release() {
        this.mRelease = true;
        if (!GlUtil.nativeIsOpenGlThread()) {
            ThreadUtils.invokeAtFrontUninterruptibly(GLThreadManager.getMainGlHandle(), new Runnable() { // from class: X.0ObF
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.release();
                }
            });
        } else if (this.mGlDrawer != null || this.mTextureFrameBuffer != null) {
            AVLog.ioi("LoadYUVHelper", "Release Yuv texture on LoadYUVHelper.");
            releaseTextureOnGlThread();
        }
    }

    private int align(int i) {
        return (((i + 8) - 1) / 8) * 8;
    }

    public LoadYUVHelper(int i, int i2) {
        lambda$createTexture$0(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: createTexture, reason: merged with bridge method [inline-methods] */
    public void lambda$createTexture$0(final int i, final int i2) {
        if (!GlUtil.nativeIsOpenGlThread()) {
            ThreadUtils.invokeAtFrontUninterruptibly(GLThreadManager.getMainGlHandle(), new Runnable() { // from class: X.0ObG
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$createTexture$0(i, i2);
                }
            });
            return;
        }
        if (this.mRelease) {
            return;
        }
        if (this.mGlDrawer == null) {
            this.mDrawerNeedRelease = true;
            this.mGlDrawer = new GlRenderDrawer();
        }
        GlTextureFrameBuffer glTextureFrameBuffer = this.mTextureFrameBuffer;
        if (glTextureFrameBuffer != null) {
            glTextureFrameBuffer.setSize(i, i2);
        } else {
            this.mTextureFrameBufferNeedRelease = true;
            GlTextureFrameBuffer glTextureFrameBuffer2 = new GlTextureFrameBuffer(6408);
            this.mTextureFrameBuffer = glTextureFrameBuffer2;
            glTextureFrameBuffer2.setSize(i, i2);
        }
        int iAlign = align(i);
        int i3 = (iAlign + 1) >> 1;
        int i4 = (i2 + 1) >> 1;
        releaseYuvTexturesOnGlThread();
        this.mYuvTex[0] = genTextureWithInit(33984, iAlign, i2);
        this.mYuvTex[1] = genTextureWithInit(33985, i3, i4);
        this.mYuvTex[2] = genTextureWithInit(33986, i3, i4);
        this.mWidth = i;
        this.mHeight = i2;
        AVLog.ioi("LoadYUVHelper", "create Yuv texture on LoadYUVHelper.");
    }

    private int genTextureWithInit(int i, int i2, int i3) {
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

    public LoadYUVHelper(int i, int i2, GlTextureFrameBuffer glTextureFrameBuffer, GlRenderDrawer glRenderDrawer) {
        this.mTextureFrameBuffer = glTextureFrameBuffer;
        this.mGlDrawer = glRenderDrawer;
        lambda$createTexture$0(i, i2);
    }

    public boolean loadYuvAndDraw(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2) {
        return loadYuvAndDraw(byteBuffer, byteBuffer2, byteBuffer3, i, i2, 0, null);
    }

    private void updateTexSubImage(int i, int i2, int i3, int i4, ByteBuffer byteBuffer) {
        GLES20.glActiveTexture(i);
        GLES20.glBindTexture(3553, i2);
        GLES20.glTexSubImage2D(3553, 0, 0, 0, i3, i4, 6409, 5121, byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$loadYuvAndDraw$1(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, Matrix matrix) {
        return Boolean.valueOf(loadYuvAndDraw(byteBuffer, byteBuffer2, byteBuffer3, i, i2, i3, matrix));
    }

    private void updateI420Image(int[] iArr, int i, int i2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int[] iArr2) {
        int i3 = (i + 1) >> 1;
        int i4 = (i2 + 1) >> 1;
        updateTexSubImage(33984, iArr[0], i, i2, byteBuffer);
        updateTexSubImage(33985, iArr[1], i3, i4, byteBuffer2);
        updateTexSubImage(33986, iArr[2], i3, i4, byteBuffer3);
    }

    public boolean loadYuvAndDraw(final ByteBuffer byteBuffer, final ByteBuffer byteBuffer2, final ByteBuffer byteBuffer3, final int i, final int i2, final int i3, final Matrix matrix) {
        int i4;
        int i5;
        int i6;
        int i7;
        final LoadYUVHelper loadYUVHelper = this;
        if (!GlUtil.nativeIsOpenGlThread()) {
            return ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(GLThreadManager.getMainGlHandle(), new Callable() { // from class: X.0ObE
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$loadYuvAndDraw$1(byteBuffer, byteBuffer2, byteBuffer3, i, i2, i3, matrix);
                }
            })).booleanValue();
        }
        if (loadYUVHelper.mRelease || byteBuffer == null || byteBuffer2 == null || byteBuffer3 == null || loadYUVHelper.mTextureFrameBuffer == null || loadYUVHelper.mGlDrawer == null || loadYUVHelper.mYuvTex[0] <= 0) {
            return false;
        }
        if (i3 % 180 != 0) {
            i5 = i;
            i4 = i2;
        } else {
            i4 = i;
            i5 = i2;
        }
        if (i4 != loadYUVHelper.mWidth || i5 != loadYUVHelper.mHeight) {
            loadYUVHelper.lambda$createTexture$0(i4, i5);
            loadYUVHelper.mWidth = i4;
            loadYUVHelper.mHeight = i5;
        }
        int iAlign = loadYUVHelper.align(i);
        if (iAlign != i) {
            int i8 = iAlign * i2;
            int i9 = i8 / 4;
            ByteBuffer byteBuffer4 = loadYUVHelper.mNewBuffersY;
            if (byteBuffer4 == null || byteBuffer4.capacity() != i8) {
                loadYUVHelper.mNewBuffersY = ByteBuffer.allocateDirect(i8);
            }
            ByteBuffer byteBuffer5 = loadYUVHelper.mNewBuffersU;
            if (byteBuffer5 == null || byteBuffer5.capacity() != i9) {
                loadYUVHelper.mNewBuffersU = ByteBuffer.allocateDirect(i9);
            }
            ByteBuffer byteBuffer6 = loadYUVHelper.mNewBuffersV;
            if (byteBuffer6 == null || byteBuffer6.capacity() != i9) {
                loadYUVHelper.mNewBuffersV = ByteBuffer.allocateDirect(i9);
            }
            loadYUVHelper.mNewBuffersY.clear();
            loadYUVHelper.mNewBuffersU.clear();
            loadYUVHelper.mNewBuffersV.clear();
            byteBuffer.position(0);
            for (int i10 = 0; i10 < i2; i10++) {
                byteBuffer.limit(byteBuffer.position() + i);
                loadYUVHelper.mNewBuffersY.put(byteBuffer);
                ByteBuffer byteBuffer7 = loadYUVHelper.mNewBuffersY;
                byteBuffer7.position((byteBuffer7.position() + iAlign) - i);
            }
            loadYUVHelper.mNewBuffersY.position(0);
            byteBuffer2.position(0);
            int i11 = 0;
            while (true) {
                i7 = i2 / 2;
                if (i11 >= i7) {
                    break;
                }
                byteBuffer2.limit(byteBuffer2.position() + (i / 2));
                loadYUVHelper.mNewBuffersU.put(byteBuffer2);
                ByteBuffer byteBuffer8 = loadYUVHelper.mNewBuffersU;
                byteBuffer8.position(byteBuffer8.position() + ((iAlign - i) / 2));
                i11++;
            }
            loadYUVHelper.mNewBuffersU.position(0);
            byteBuffer3.position(0);
            for (int i12 = 0; i12 < i7; i12++) {
                byteBuffer3.limit(byteBuffer3.position() + (i / 2));
                loadYUVHelper.mNewBuffersV.put(byteBuffer3);
                ByteBuffer byteBuffer9 = loadYUVHelper.mNewBuffersV;
                byteBuffer9.position(byteBuffer9.position() + ((iAlign - i) / 2));
            }
            loadYUVHelper.mNewBuffersV.position(0);
            int[] iArr = loadYUVHelper.mYuvTex;
            ByteBuffer byteBuffer10 = loadYUVHelper.mNewBuffersY;
            ByteBuffer byteBuffer11 = loadYUVHelper.mNewBuffersU;
            ByteBuffer byteBuffer12 = loadYUVHelper.mNewBuffersV;
            i6 = iAlign;
            loadYUVHelper = loadYUVHelper;
            loadYUVHelper.updateI420Image(iArr, i6, i2, byteBuffer10, byteBuffer11, byteBuffer12, null);
        } else {
            i6 = iAlign;
            loadYUVHelper.updateI420Image(loadYUVHelper.mYuvTex, i6, i2, byteBuffer, byteBuffer2, byteBuffer3, null);
        }
        loadYUVHelper.mTextureFrameBuffer.setSize(i4, i5);
        GLES20.glBindFramebuffer(36160, loadYUVHelper.mTextureFrameBuffer.getFrameBufferId());
        float[] fArrIdentityMatrix = RendererCommon.identityMatrix();
        if (i6 != i) {
            android.opengl.Matrix.orthoM(fArrIdentityMatrix, 0, -1.0f, ((((i * 1.0f) - 0.45f) / i6) * 2.0f) - 1.0f, -1.0f, 1.0f, 1.0f, -1.0f);
        }
        Matrix matrix2 = new Matrix();
        matrix2.preTranslate(0.5f, 0.5f);
        matrix2.preRotate(i3);
        matrix2.preScale(1.0f, -1.0f);
        matrix2.preTranslate(-0.5f, -0.5f);
        if (matrix != null) {
            matrix2.preConcat(matrix);
        }
        loadYUVHelper.mGlDrawer.drawYuv(loadYUVHelper.mYuvTex, fArrIdentityMatrix, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix2), 0, 0, i, i2, 0);
        GLES20.glFinish();
        GLES20.glBindFramebuffer(36160, 0);
        return true;
    }
}
