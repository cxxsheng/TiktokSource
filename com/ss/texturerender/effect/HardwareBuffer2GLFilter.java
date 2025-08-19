package com.ss.texturerender.effect;

import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.base.EGLExt;
import com.xiaomi.push.BuildConfig;

/* loaded from: classes47.dex */
public class HardwareBuffer2GLFilter extends AbsEffect {
    public EGLDisplay mDisplay;
    public EffectTexture mEffectTexture;
    public int mTexID;

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        TexGLUtils.deleteTexture(this.mTexID);
        this.mTexID = 0;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, BuildConfig.BUILD_TYPE);
        return super.release();
    }

    public HardwareBuffer2GLFilter(int i, EGLDisplay eGLDisplay) {
        super(i, 23);
        this.mDisplay = eGLDisplay;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        if (effectTexture != null && effectTexture.getSourceType() != 1) {
            if (this.mTexID == 0) {
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                int i = iArr[0];
                this.mTexID = i;
                if (i == 0) {
                    return effectTexture;
                }
            }
            int iBindHardwareBufferToTexture = EGLExt.bindHardwareBufferToTexture(this.mDisplay, effectTexture.getHardwareBuffer(), this.mTexID, 36197);
            if (iBindHardwareBufferToTexture != 0) {
                int i2 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindHardwareBufferToTexture fail,ret:");
                sb.append(iBindHardwareBufferToTexture);
                TextureRenderLog.e(i2, str, StringBuilderCache.release(sb));
                return effectTexture;
            }
            EffectTexture effectTexture2 = this.mEffectTexture;
            if (effectTexture2 == null || effectTexture2.getWidth() != effectTexture.getWidth() || this.mEffectTexture.getHeight() != effectTexture.getHeight() || this.mEffectTexture.getTexTarget() != 36197) {
                this.mEffectTexture = new EffectTexture(null, this.mTexID, effectTexture.getWidth(), effectTexture.getHeight(), 36197, effectTexture.getInternalFormat(), effectTexture.getFormat(), effectTexture.getType(), null);
            }
            return this.mEffectTexture;
        }
        return effectTexture;
    }
}
