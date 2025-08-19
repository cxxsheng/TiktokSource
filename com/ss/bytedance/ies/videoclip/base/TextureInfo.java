package com.ss.bytedance.ies.videoclip.base;

import android.graphics.Matrix;
import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class TextureInfo {
    public final int height;
    public boolean needRelease;
    public final int preferRotation;
    public boolean released;
    public final int textureID;
    public Matrix textureMatrix;
    public final int textureType;
    public final int width;
    public int frameBuffer = -1;
    public boolean mixAlpha = true;
    public int format = 6407;

    public int getFormat() {
        return this.format;
    }

    public int getFrameBuffer() {
        return this.frameBuffer;
    }

    public Matrix getTextureMatrix() {
        return this.textureMatrix;
    }

    public boolean isMixAlpha() {
        return this.mixAlpha;
    }

    public boolean isNeedRelease() {
        return this.needRelease;
    }

    public boolean isReleased() {
        return this.released;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TextureInfo m1016clone() {
        TextureInfo textureInfo = new TextureInfo(this.textureID, this.textureType, this.width, this.height, this.textureMatrix, this.preferRotation);
        textureInfo.needRelease = true;
        return textureInfo;
    }

    public void release() {
        this.released = true;
        int i = this.frameBuffer;
        if (i != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.frameBuffer = -1;
        }
        GLES20.glDeleteTextures(1, new int[]{this.textureID}, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextureInfo{textureID=");
        sb.append(this.textureID);
        sb.append(", textureType=");
        sb.append(this.textureType);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", preferRotation=");
        sb.append(this.preferRotation);
        sb.append(", textureMatrix=");
        sb.append(this.textureMatrix);
        sb.append(", frameBuffer=");
        sb.append(this.frameBuffer);
        sb.append(", needRelease=");
        sb.append(this.needRelease);
        sb.append(", mixAlpha=");
        sb.append(this.mixAlpha);
        sb.append(", format=");
        sb.append(this.format);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setFormat(int i) {
        this.format = i;
    }

    public void setFrameBuffer(int i) {
        this.frameBuffer = i;
    }

    public void setMixAlpha(boolean z) {
        this.mixAlpha = z;
    }

    public void setTextureMatrix(Matrix matrix) {
        this.textureMatrix = matrix;
    }

    public TextureInfo(int i, int i2, int i3, int i4, int i5) {
        this.textureID = i;
        this.textureType = i2;
        this.width = i3;
        this.height = i4;
        this.preferRotation = i5;
    }

    public TextureInfo(int i, int i2, int i3, int i4, Matrix matrix, int i5) {
        this.textureMatrix = matrix;
        this.textureID = i;
        this.textureType = i2;
        this.width = i3;
        this.height = i4;
        this.preferRotation = i5;
    }
}
