package com.ss.avframework.buffer;

import android.opengl.GLES20;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public class GlTextureFrameBuffer {
    public final Config config;
    public int frameBufferId;
    public int height;
    public final int pixelFormat;
    public int textureId;
    public int width;

    public static class Config {
        public boolean mDeleteTextureWhenResize;
    }

    public int getFrameBufferId() {
        return this.frameBufferId;
    }

    public int getHeight() {
        return this.height;
    }

    public int getTextureId() {
        return this.textureId;
    }

    public int getWidth() {
        return this.width;
    }

    private void releaseTexture() {
        int i = this.textureId;
        if (i > 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.textureId = 0;
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BUG! glDeleteTextures fail with ");
                sb.append(iGlGetError);
                AVLog.logKibana(6, "GLTextureFrameBuffer", StringBuilderCache.release(sb), null);
            }
        }
    }

    private void createTexture() {
        String str;
        try {
            this.textureId = GlUtil.generateTexture(3553);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.buf.glt2", "ctex", "java/lang/Exception", ProfileManager.VERSION);
            if (e.getMessage() != null) {
                str = "exception:" + e.getMessage();
            } else {
                str = "";
            }
            this.textureId = -1;
            int iGlGetError = GLES20.glGetError();
            int i = 0;
            while (iGlGetError != 0) {
                str = str + ", error code:" + iGlGetError;
                iGlGetError = GLES20.glGetError();
                i++;
                if (i >= 10) {
                    break;
                }
            }
        }
        if (this.textureId == -1) {
            this.textureId = GlUtil.generateTexture(3553);
        }
    }

    public void release() {
        int i = this.frameBufferId;
        if (i > 0) {
            GLES20.glBindFramebuffer(36160, i);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.frameBufferId}, 0);
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BUG! glDeleteFramebuffers fail with ");
                sb.append(iGlGetError);
                AVLog.logKibana(6, "GLTextureFrameBuffer", StringBuilderCache.release(sb), null);
            }
        }
        releaseTexture();
        this.frameBufferId = 0;
        this.width = 0;
        this.height = 0;
    }

    public GlTextureFrameBuffer(int i) {
        this(i, null);
    }

    public GlTextureFrameBuffer(int i, Config config) {
        this.config = config;
        switch (i) {
            case 6407:
            case 6408:
            case 6409:
                this.pixelFormat = i;
                createTexture();
                this.width = 0;
                this.height = 0;
                int[] iArr = new int[1];
                GLES20.glGenFramebuffers(1, iArr, 0);
                this.frameBufferId = iArr[0];
                return;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid pixel format: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    private void reSizeTextureInner(int i, int i2) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.textureId);
        int i3 = this.pixelFormat;
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i3, 5121, null);
        GLES20.glBindTexture(3553, 0);
        GlUtil.checkNoGLES2Error("GlTextureFrameBuffer setSize");
    }

    public boolean setSize(int i, int i2) {
        if (i != 0 && i2 != 0) {
            if (i == this.width && i2 == this.height) {
                return false;
            }
            this.width = i;
            this.height = i2;
            GlUtil.clearAllGLError();
            Config config = this.config;
            if (config != null && config.mDeleteTextureWhenResize) {
                releaseTexture();
                createTexture();
            }
            try {
                reSizeTextureInner(i, i2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.buf.glt2", "sesi", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.ioe("GLTextureFrameBuffer", "try reSizeTextureInner first time with exception", e);
                reSizeTextureInner(i, i2);
            }
            GLES20.glBindFramebuffer(36160, this.frameBufferId);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.textureId, 0);
            int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
            if (iGlCheckFramebufferStatus == 36053) {
                GLES20.glBindFramebuffer(36160, 0);
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Framebuffer not complete, status: ");
            sb.append(iGlCheckFramebufferStatus);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Invalid size: ");
        sb2.append(i);
        sb2.append("x");
        sb2.append(i2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
