package com.ss.texturerender.effect;

import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.base.EGLExt;
import com.xiaomi.push.BuildConfig;

/* loaded from: classes47.dex */
public class HardwareBufferEglPoolFilter extends AbsEffect {
    public SparseArray<EffectTexture> mEffectTextures;
    public long mHardwareBufferEglPoolPtr;
    public float[] mRect;

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, BuildConfig.BUILD_TYPE);
        long j = this.mHardwareBufferEglPoolPtr;
        if (j != 0) {
            EGLExt.destroyHardwareBufferEglPool(j);
        }
        this.mEffectTextures.clear();
        return super.release();
    }

    public HardwareBufferEglPoolFilter(int i) {
        super(i, 24);
        this.mEffectTextures = new SparseArray<>();
        this.mRect = new float[]{0.0f, 0.0f, 1.0f, 1.0f};
        this.mHardwareBufferEglPoolPtr = 0L;
    }

    private boolean rectChanged(EffectTexture effectTexture) {
        Bundle rect = effectTexture.getRect();
        if (rect == null || rect.getFloat("x") != this.mRect[0] || rect.getFloat("y") != this.mRect[1] || rect.getFloat("width") != this.mRect[2] || rect.getFloat("height") != this.mRect[3]) {
            return true;
        }
        return false;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int i;
        int i2;
        if (effectTexture != null && effectTexture.getSourceType() == 3) {
            if (this.mHardwareBufferEglPoolPtr == 0) {
                this.mHardwareBufferEglPoolPtr = EGLExt.createHardwareBufferEglPool(30);
            }
            if (effectTexture.getHardwareBuffer() != null && !effectTexture.getHardwareBuffer().isClosed()) {
                int orCreateTextureByHardwareBuffer = EGLExt.getOrCreateTextureByHardwareBuffer(this.mHardwareBufferEglPoolPtr, effectTexture.getHardwareBuffer(), effectTexture.getWidth(), effectTexture.getHeight(), 36197);
                if (orCreateTextureByHardwareBuffer <= 0) {
                    int i3 = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getOrCreateTextureByHardwareBuffer fail,ret:");
                    sb.append(orCreateTextureByHardwareBuffer);
                    TextureRenderLog.e(i3, str, StringBuilderCache.release(sb));
                    VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                    if (videoSurfaceTexture != null) {
                        videoSurfaceTexture.getEventLogger().setHardwareBufferProcessError(TexGLUtils.checkGLError(this.mTexType, "HardwareBuffer process failed"));
                    }
                    return effectTexture;
                }
                int width = effectTexture.getWidth();
                int height = effectTexture.getHeight();
                int[] rect = this.mSurfaceTexture.getRect();
                if (rect != null && rect.length == 4) {
                    i = rect[0];
                    i2 = rect[1];
                    width = rect[2];
                    height = rect[3];
                } else {
                    i = 0;
                    i2 = 0;
                }
                int width2 = effectTexture.getWidth();
                int height2 = effectTexture.getHeight();
                float[] fArr = this.mRect;
                float f = width2;
                fArr[0] = (i * 1.0f) / f;
                float f2 = ((height2 - height) - i2) * 1.0f;
                float f3 = height2;
                fArr[1] = f2 / f3;
                fArr[2] = (width * 1.0f) / f;
                fArr[3] = (height * 1.0f) / f3;
                EffectTexture effectTexture2 = this.mEffectTextures.get(orCreateTextureByHardwareBuffer);
                if (effectTexture2 == null || effectTexture2.getWidth() != effectTexture.getWidth() || effectTexture2.getHeight() != effectTexture.getHeight() || effectTexture2.getTexTarget() != 36197 || rectChanged(effectTexture2)) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("x", this.mRect[0]);
                    bundle.putFloat("y", this.mRect[1]);
                    bundle.putFloat("width", this.mRect[2]);
                    bundle.putFloat("height", this.mRect[3]);
                    EffectTexture effectTexture3 = new EffectTexture(null, orCreateTextureByHardwareBuffer, effectTexture.getWidth(), effectTexture.getHeight(), 36197, effectTexture.getInternalFormat(), effectTexture.getFormat(), effectTexture.getType(), bundle);
                    int i4 = this.mTexType;
                    String str2 = this.LOG_TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("create effectTexture:");
                    sb2.append(effectTexture3);
                    sb2.append(" rect:");
                    sb2.append(bundle);
                    TextureRenderLog.i(i4, str2, StringBuilderCache.release(sb2));
                    this.mEffectTextures.put(orCreateTextureByHardwareBuffer, effectTexture3);
                    return effectTexture3;
                }
                return effectTexture2;
            }
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "getOrCreateTextureByHardwareBuffer fail, invalid HardwareBuffer");
        }
        return effectTexture;
    }
}
