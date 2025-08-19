package com.ss.texturerender.effect;

import android.opengl.GLES30;
import android.os.Bundle;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes47.dex */
public class GLBlitOESFliter extends GLBlitFilter {
    public GLBlitOESFliter(int i) {
        super(i, 26);
        this.mInTextureTarget = 36197;
        this.mOrder = -1;
        this.mFrameBufferTarget = 36160;
    }

    @Override // com.ss.texturerender.effect.GLBlitFilter
    public void glblitAfter(FrameBuffer frameBuffer) {
        GLES30.glBindFramebuffer(36008, 0);
        GLES30.glBindFramebuffer(36009, 0);
        this.mReadFrameBuffer.bind();
        this.mReadFrameBuffer.unbindTexture();
        if (frameBuffer != null) {
            frameBuffer.bind();
            frameBuffer.unbindTexture();
        }
    }

    @Override // com.ss.texturerender.effect.GLBlitFilter, com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
            this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
        }
        if (this.mReadFrameBuffer == null) {
            this.mReadFrameBuffer = new FrameBufferOES();
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLBlitFilter
    public int glBlitProcess(FrameBuffer frameBuffer, EffectTexture effectTexture) {
        GLES30.glBindFramebuffer(36008, this.mReadFrameBuffer.getFboId());
        if (frameBuffer != null) {
            GLES30.glBindFramebuffer(36009, frameBuffer.getFboId());
        } else {
            GLES30.glBindFramebuffer(36009, 0);
        }
        int i = this.mSrcx0;
        int i2 = this.mSrcy1;
        int i3 = this.mSrcx1;
        int i4 = this.mSrcy0;
        int i5 = ((GLBlitFilter) this).mViewPortX;
        int i6 = ((GLBlitFilter) this).mViewPortY;
        GLES30.glBlitFramebuffer(i, i2, i3, i4, i5, i6, i5 + ((GLBlitFilter) this).mViewPortWidth, i6 + ((GLBlitFilter) this).mViewPortHeight, 16384, 9729);
        if (this.mProcessSuccess != 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "gl oes blit success");
            this.mProcessSuccess = 0;
        }
        return 0;
    }
}
