package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.opengl.GLES30;
import com.ss.texturerender.TexGLUtils;

/* loaded from: classes47.dex */
public class FrameBuffer {
    public static int[] GL_COLOR_ATTACHMENTS = {36064, 36065};
    public int mFboID = TexGLUtils.createFbo();
    public int mFrameBufferTarget = 36160;

    public int getFboId() {
        return this.mFboID;
    }

    public void unbindTexture() {
        unbindTexture2D();
    }

    public void release() {
        TexGLUtils.deleteFbo(this.mFboID);
    }

    public void unBind() {
        GLES20.glBindFramebuffer(36160, 0);
    }

    public void bind() {
        GLES20.glBindFramebuffer(36160, this.mFboID);
    }

    public void unbindTexture2D() {
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
        unBind();
    }

    public int bindTexture(int i) {
        return bindTexture2D(i);
    }

    public int bindTexture2D(int i) {
        bind();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            return 0;
        }
        return -1;
    }

    public void unbindTexture2Ds(int[] iArr) {
        for (int i : iArr) {
            GLES20.glFramebufferTexture2D(36160, i, 3553, 0, 0);
        }
        unBind();
    }

    public int bindTexture2Ds(int[] iArr, int[] iArr2) {
        bind();
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            GLES20.glFramebufferTexture2D(36160, iArr2[i], 3553, iArr[i], 0);
        }
        GLES30.glDrawBuffers(length, iArr2, 0);
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            return 0;
        }
        return -1;
    }
}
