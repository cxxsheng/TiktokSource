package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.xiaomi.push.BuildConfig;

/* loaded from: classes47.dex */
public class GLLut3DFilter extends GLDefaultFilter {
    public final String fragmentShader;
    public int mLutTextureHandle;
    public int mLutTextureId;
    public float mStrength;
    public int mStrengthHandle;
    public final String vertexShader;

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameAfter() {
        GLES20.glBindTexture(32879, 0);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, BuildConfig.BUILD_TYPE);
        return super.release();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(32879, this.mLutTextureId);
        GLES20.glUniform1i(this.mLutTextureHandle, 1);
        GLES20.glUniform1f(this.mStrengthHandle, this.mStrength);
        return 0;
    }

    public GLLut3DFilter(int i) {
        super(i, 2);
        this.vertexShader = "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
        this.fragmentShader = "#version 300 es\nprecision mediump float;\nuniform sampler2D sTexture;\nuniform mediump sampler3D lutTexture;\nin vec2 vTextureCoord;\nuniform float strength;\nout vec4 fragColor;\nvoid main() {\n    vec4 inputTexColor = texture(sTexture, vTextureCoord);\n    highp vec3 coord = 0.96969696969f * inputTexColor.rgb + 0.01515151515f;\n    vec4 newColor = texture(lutTexture, coord);\n    fragColor = mix(inputTexColor, vec4(newColor.rgb, inputTexColor.w), strength);\n}";
        this.mStrength = 1.0f;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLLut3DFilter");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                return super.getStringOption(i);
            }
            return "#version 300 es\nprecision mediump float;\nuniform sampler2D sTexture;\nuniform mediump sampler3D lutTexture;\nin vec2 vTextureCoord;\nuniform float strength;\nout vec4 fragColor;\nvoid main() {\n    vec4 inputTexColor = texture(sTexture, vTextureCoord);\n    highp vec3 coord = 0.96969696969f * inputTexColor.rgb + 0.01515151515f;\n    vec4 newColor = texture(lutTexture, coord);\n    fragColor = mix(inputTexColor, vec4(newColor.rgb, inputTexColor.w), strength);\n}";
        }
        return "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
    }

    public void setLutTexture(int i) {
        if (this.mLutTextureId != i) {
            this.mLutTextureId = i;
            int i2 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set lutTexture = ");
            sb.append(this.mLutTextureId);
            TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (super.init(bundle) != 0) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.notifyInitError(10, this.mEffectType, "super.init(bundle) != TR_OK");
                return -1;
            }
            return -1;
        }
        this.mStrengthHandle = GLES20.glGetUniformLocation(this.mProgram, "strength");
        this.mLutTextureHandle = GLES20.glGetUniformLocation(this.mProgram, "lutTexture");
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init = ");
        sb.append(bundle);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        }
        if (this.mLutTextureId > 0) {
            effectTexture = super.process(effectTexture, frameBuffer);
        } else {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "process failed, invalid lutTexture");
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.notifyError(7, this.mEffectType, "invalid lutTexture");
            }
        }
        VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
        if (videoSurfaceTexture3 != null) {
            videoSurfaceTexture3.currentEffectProcessEnd(this.mEffectType);
        }
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f) {
        if (i != 20) {
            super.setOption(i, f);
            return;
        }
        if (f >= 0.0f && f <= 1.0f) {
            if (this.mStrength == f) {
                return;
            }
            int i2 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set strength = ");
            sb.append(f);
            TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
            this.mStrength = f;
            return;
        }
        int i3 = this.mTexType;
        String str2 = this.LOG_TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid strength = ");
        sb2.append(f);
        TextureRenderLog.e(i3, str2, StringBuilderCache.release(sb2));
    }
}
