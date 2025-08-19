package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes47.dex */
public class GLBlitFilter extends GLDefaultFilter {
    public int mFrameBufferTarget;
    public int mGLError;
    public int mIsCallGLfinish;
    public int mLayoutMode;
    public boolean mNeedClear;
    public int mOutTexHeight;
    public int mOutTexWidth;
    public int mProcessSuccess;
    public FrameBuffer mReadFrameBuffer;
    public int mSrcx0;
    public int mSrcx1;
    public int mSrcy0;
    public int mSrcy1;
    public int mViewPortHeight;
    public int mViewPortWidth;
    public int mViewPortX;
    public int mViewPortY;

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        FrameBuffer frameBuffer = this.mReadFrameBuffer;
        if (frameBuffer != null) {
            frameBuffer.release();
            this.mReadFrameBuffer = null;
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public EffectTexture genTexture() {
        TextureRenderer textureRenderer = this.mParentRender;
        if (textureRenderer == null || textureRenderer.getEffectTextureManager() == null) {
            return null;
        }
        if (this.mSurfaceTexture != null) {
            return this.mParentRender.getEffectTextureManager().genTexture(this.mOutTexWidth, this.mOutTexHeight, this.mSurfaceTexture.getIntOption(130), null);
        }
        return this.mParentRender.getEffectTextureManager().genTexture(this.mOutTexWidth, this.mOutTexHeight, null);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public void resetCropParams() {
        Bundle bundle = new Bundle();
        bundle.putInt("action", 21);
        bundle.putInt("effect_type", 11);
        bundle.putFloat("width", 1.0f);
        bundle.putFloat("height", 1.0f);
        bundle.putFloat("x", 0.0f);
        bundle.putFloat("y", 0.0f);
        setOption(bundle);
    }

    public GLBlitFilter(int i) {
        this(i, 25);
    }

    public void glblitAfter(FrameBuffer frameBuffer) {
        GLES20.glFramebufferTexture2D(36008, 36064, 3553, 0, 0);
        GLES30.glBindFramebuffer(36008, 0);
        GLES30.glBindFramebuffer(36009, 0);
        if (frameBuffer != null) {
            frameBuffer.unbindTexture();
        } else {
            GLES30.glBindFramebuffer(36160, 0);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
            this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
        }
        if (this.mReadFrameBuffer == null) {
            this.mReadFrameBuffer = new FrameBuffer();
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i = bundle.getInt("action", -1);
        if (bundle.getInt("effect_type", -1) == 11) {
            if (i == 21 || i == 28 || i == 35) {
                float f = bundle.getFloat("width", 1.0f);
                float f2 = bundle.getFloat("height", 1.0f);
                float f3 = 0.0f;
                float f4 = bundle.getFloat("x", 0.0f);
                float f5 = bundle.getFloat("y", 0.0f);
                if (f4 <= 1.0f && f4 >= 0.0f && f5 <= 1.0f && f5 >= 0.0f && f > 0.0f && f2 > 0.0f) {
                    if (f5 == this.mCropYNormalize && f4 == this.mCropXNormalize && f == this.mCropWidthNormalize && f2 == this.mCropHeightNormalize) {
                        return;
                    }
                    this.mCropWidthNormalize = f;
                    this.mCropHeightNormalize = f2;
                    this.mCropXNormalize = f4;
                    this.mCropYNormalize = f5;
                    if (f4 < 0.0f) {
                        f4 = 0.0f;
                    }
                    this.mCropXNormalize = f4;
                    if (f5 >= 0.0f) {
                        f3 = f5;
                    }
                    this.mCropYNormalize = f3;
                    if (f4 + f > 1.0f) {
                        f = 1.0f - f4;
                    }
                    this.mCropWidthNormalize = f;
                    if (f3 + f2 > 1.0f) {
                        f2 = 1.0f - f3;
                    }
                    this.mCropHeightNormalize = f2;
                    int i2 = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("param set success, bundle:");
                    sb.append(bundle);
                    TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
                }
            }
        }
    }

    public GLBlitFilter(int i, int i2) {
        super(i, i2);
        this.mViewPortWidth = -1;
        this.mViewPortHeight = -1;
        this.mNeedClear = true;
        this.mIsCallGLfinish = 1;
        this.mLayoutMode = 1;
        this.mProcessSuccess = Integer.MIN_VALUE;
        this.mInTextureTarget = 3553;
        this.mOrder = -1;
        this.mFrameBufferTarget = 36160;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        if (i != 26) {
            if (i != 20006) {
                switch (i) {
                    case 10006:
                        this.mViewPortWidth = i2;
                        break;
                    case 10007:
                        this.mViewPortHeight = i2;
                        break;
                    case 10008:
                        this.mViewPortX = i2;
                        break;
                    case 10009:
                        this.mViewPortY = i2;
                        break;
                    case 10010:
                        boolean z = true;
                        if (i2 != 1) {
                            z = false;
                        }
                        this.mNeedClear = z;
                        break;
                    default:
                        super.setOption(i, i2);
                        break;
                }
                return;
            }
            this.mIsCallGLfinish = i2;
            return;
        }
        if (this.mLayoutMode == i2) {
            return;
        }
        this.mLayoutMode = i2;
    }

    public int glBlitProcess(FrameBuffer frameBuffer, EffectTexture effectTexture) {
        if (frameBuffer != null) {
            GLES30.glBindFramebuffer(36009, frameBuffer.getFboId());
            GLES30.glDrawBuffers(1, new int[]{36064}, 0);
        } else {
            GLES30.glBindFramebuffer(36160, 0);
            GLES30.glBindFramebuffer(36009, 0);
            GLES30.glDrawBuffers(1, new int[]{1029}, 0);
        }
        GLES30.glBindFramebuffer(36008, this.mReadFrameBuffer.getFboId());
        GLES20.glFramebufferTexture2D(36008, 36064, 3553, effectTexture.getTexID(), 0);
        if (GLES20.glCheckFramebufferStatus(36008) != 36053) {
            return -1;
        }
        GLES30.glReadBuffer(36064);
        int i = this.mSrcx0;
        int i2 = this.mSrcy0;
        int i3 = this.mSrcx1;
        int i4 = this.mSrcy1;
        int i5 = this.mViewPortX;
        int i6 = this.mViewPortY;
        GLES30.glBlitFramebuffer(i, i2, i3, i4, i5, i6, i5 + this.mViewPortWidth, i6 + this.mViewPortHeight, 16384, 9729);
        if (this.mProcessSuccess != 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "gl blit success");
            this.mProcessSuccess = 0;
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateDefaultRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int iRound = Math.round(effectTexture.getWidth());
        int iRound2 = Math.round(effectTexture.getHeight());
        if (frameBuffer != null) {
            this.mOutTexWidth = iRound;
            this.mOutTexHeight = iRound2;
            this.mViewPortWidth = iRound;
            this.mViewPortHeight = iRound2;
            this.mViewPortY = 0;
            this.mViewPortX = 0;
        } else {
            int i = this.mViewPortWidth;
            int i2 = this.mViewPortHeight;
            float f = iRound2;
            float f2 = iRound;
            float f3 = (f * 1.0f) / f2;
            float f4 = i2 * 1.0f;
            float f5 = i;
            float f6 = f4 / f5;
            this.mViewPortY = 0;
            this.mViewPortX = 0;
            this.mSrcy0 = 0;
            this.mSrcx0 = 0;
            this.mSrcx1 = iRound;
            this.mSrcy1 = iRound2;
            int i3 = this.mLayoutMode;
            if (i3 == 0) {
                this.mSrcy0 = 0;
                this.mSrcx0 = 0;
                this.mSrcx1 = iRound;
                this.mSrcy1 = iRound2;
                float f7 = this.mCropXNormalize;
                if (f7 > 0.0f || this.mCropYNormalize > 0.0f || this.mCropWidthNormalize < 1.0f || this.mCropHeightNormalize < 1.0f) {
                    int i4 = (int) (f7 * f2);
                    this.mSrcx0 = i4;
                    this.mSrcy0 = (int) (this.mCropYNormalize * f);
                    int i5 = (int) (this.mCropWidthNormalize * f2);
                    int i6 = (int) (this.mCropHeightNormalize * f);
                    this.mSrcx1 = Math.min(i4 + i5, iRound);
                    this.mSrcy1 = Math.min(this.mSrcy0 + i6, iRound2);
                    f3 = ((r2 - this.mSrcy0) * 1.0f) / (this.mSrcx1 - this.mSrcx0);
                }
                if (f6 > f3) {
                    this.mViewPortWidth = i;
                    this.mViewPortHeight = (int) (f5 * 1.0f * f3);
                    this.mViewPortX = 0;
                    this.mViewPortY = (int) ((i2 - r0) * this.mLayoutAspectRatio);
                    return 0;
                }
                this.mViewPortWidth = (int) (f4 / f3);
                this.mViewPortHeight = i2;
                this.mViewPortX = (int) ((i - r0) * this.mLayoutAspectRatio);
                this.mViewPortY = 0;
                return 0;
            }
            if (i3 == 2) {
                this.mViewPortWidth = i;
                this.mViewPortHeight = i2;
                this.mViewPortY = 0;
                this.mViewPortX = 0;
                float f8 = this.mCropXNormalize;
                if (f8 > 0.0f || this.mCropYNormalize > 0.0f || this.mCropWidthNormalize < 1.0f || this.mCropHeightNormalize < 1.0f) {
                    int i7 = (int) (f8 * f2);
                    this.mSrcx0 = i7;
                    this.mSrcy0 = (int) (this.mCropYNormalize * f);
                    int i8 = (int) (this.mCropWidthNormalize * f2);
                    int i9 = (int) (this.mCropHeightNormalize * f);
                    this.mSrcx1 = Math.min(i7 + i8, iRound);
                    int iMin = Math.min(this.mSrcy0 + i9, iRound2);
                    this.mSrcy1 = iMin;
                    iRound = this.mSrcx1 - this.mSrcx0;
                    iRound2 = iMin - this.mSrcy0;
                    f3 = (iRound2 * 1.0f) / iRound;
                }
                if (f6 > f3) {
                    int i10 = (int) ((iRound2 * 1.0f) / f6);
                    int i11 = this.mSrcx0 + ((int) ((iRound - i10) * 1.0d * this.mLayoutAspectRatio));
                    this.mSrcx0 = i11;
                    this.mSrcx1 = i11 + i10;
                    return 0;
                }
                int i12 = (int) (f6 * iRound);
                int i13 = this.mSrcy0 + ((int) ((iRound2 - i12) * 1.0d * this.mLayoutAspectRatio));
                this.mSrcy0 = i13;
                this.mSrcy1 = i13 + i12;
                return 0;
            }
            this.mViewPortWidth = i;
            this.mViewPortHeight = i2;
            this.mViewPortY = 0;
            this.mViewPortX = 0;
            this.mSrcy0 = 0;
            this.mSrcx0 = 0;
            this.mSrcx1 = iRound;
            this.mSrcy1 = iRound2;
            float f9 = this.mCropXNormalize;
            if (f9 > 0.0f || this.mCropYNormalize > 0.0f || this.mCropWidthNormalize < 1.0f || this.mCropHeightNormalize < 1.0f) {
                int i14 = (int) (f9 * f2);
                this.mSrcx0 = i14;
                this.mSrcy0 = (int) (this.mCropYNormalize * f);
                int i15 = (int) (this.mCropWidthNormalize * f2);
                int i16 = (int) (this.mCropHeightNormalize * f);
                this.mSrcx1 = Math.min(i14 + i15, iRound);
                this.mSrcy1 = Math.min(this.mSrcy0 + i16, iRound2);
                return 0;
            }
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        EffectTexture effectTextureGenTexture;
        if (effectTexture != null && this.mReadFrameBuffer != null) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            int i = 0;
            if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
                this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
            }
            if (effectTexture.getTexTarget() != this.mInTextureTarget) {
                int i2 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error, texture miss match, accept:");
                sb.append(this.mInTextureTarget);
                sb.append(",in:");
                sb.append(effectTexture.getTexTarget());
                TextureRenderLog.e(i2, str, StringBuilderCache.release(sb));
                VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                if (videoSurfaceTexture2 != null) {
                    int i3 = this.mEffectType;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("error, texture miss match, accept:");
                    sb2.append(this.mInTextureTarget);
                    sb2.append(",in:");
                    sb2.append(effectTexture.getTexTarget());
                    videoSurfaceTexture2.notifyError(12, i3, StringBuilderCache.release(sb2));
                }
                return effectTexture;
            }
            int i4 = this.mTexType;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("filter process start,type:");
            sb3.append(this.mEffectType);
            int iCheckGLError = TexGLUtils.checkGLError(i4, StringBuilderCache.release(sb3));
            if (iCheckGLError != 0) {
                this.mGLError = -1;
                VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
                if (videoSurfaceTexture3 != null) {
                    videoSurfaceTexture3.notifyError(iCheckGLError, this.mEffectType, "");
                }
                return effectTexture;
            }
            VideoSurfaceTexture videoSurfaceTexture4 = this.mSurfaceTexture;
            if (videoSurfaceTexture4 != null) {
                videoSurfaceTexture4.currentEffectProcessBegin(this.mEffectType);
            }
            updateDefaultRenderParam(effectTexture, frameBuffer);
            if (frameBuffer != null) {
                if (frameBuffer.mFrameBufferTarget != this.mFrameBufferTarget) {
                    return effectTexture;
                }
                if (this.mOutTexWidth == 0 || this.mOutTexHeight == 0) {
                    int i5 = this.mTexType;
                    String str2 = this.LOG_TAG;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("error width or height, w:");
                    sb4.append(this.mOutTexWidth);
                    sb4.append(" h:");
                    sb4.append(this.mOutTexHeight);
                    TextureRenderLog.e(i5, str2, StringBuilderCache.release(sb4));
                    VideoSurfaceTexture videoSurfaceTexture5 = this.mSurfaceTexture;
                    if (videoSurfaceTexture5 != null) {
                        int i6 = this.mEffectType;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("error width or height, w:");
                        sb5.append(this.mOutTexWidth);
                        sb5.append(" h:");
                        sb5.append(this.mOutTexHeight);
                        videoSurfaceTexture5.notifyError(14, i6, StringBuilderCache.release(sb5));
                    }
                }
                effectTextureGenTexture = genTexture();
                if (effectTextureGenTexture == null) {
                    return effectTexture;
                }
                frameBuffer.bindTexture(effectTextureGenTexture.getTexID());
            } else {
                effectTextureGenTexture = null;
            }
            Boolean boolValueOf = Boolean.valueOf(this.mNeedClear);
            VideoSurfaceTexture videoSurfaceTexture6 = this.mSurfaceTexture;
            if (videoSurfaceTexture6 != null && videoSurfaceTexture6.getIntOption(179) != 0) {
                boolValueOf = Boolean.FALSE;
            }
            if (this.mNeedClear && boolValueOf.booleanValue()) {
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16384);
            }
            int i7 = this.mTexType;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("filter glDrawArrays before,type:");
            sb6.append(this.mEffectType);
            int iCheckGLError2 = TexGLUtils.checkGLError(i7, StringBuilderCache.release(sb6));
            if (iCheckGLError2 == 0) {
                this.mGLError = glBlitProcess(frameBuffer, effectTexture);
            } else {
                this.mGLError = -1;
                VideoSurfaceTexture videoSurfaceTexture7 = this.mSurfaceTexture;
                if (videoSurfaceTexture7 != null) {
                    int i8 = this.mEffectType;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("filter glDrawArrays before,type:");
                    sb7.append(this.mEffectType);
                    videoSurfaceTexture7.notifyError(iCheckGLError2, i8, StringBuilderCache.release(sb7));
                }
            }
            int i9 = this.mIsCallGLfinish;
            VideoSurfaceTexture videoSurfaceTexture8 = this.mSurfaceTexture;
            if (videoSurfaceTexture8 == null || videoSurfaceTexture8.getIntOption(183) == 0) {
                i = i9;
            }
            VideoSurfaceTexture videoSurfaceTexture9 = this.mSurfaceTexture;
            if (videoSurfaceTexture9 != null && videoSurfaceTexture9.getLastComeFrameType() == 3) {
                i = 1;
            }
            if (this.mIsCallGLfinish == 1 && i == 1) {
                GLES20.glFinish();
            }
            glblitAfter(frameBuffer);
            VideoSurfaceTexture videoSurfaceTexture10 = this.mSurfaceTexture;
            if (videoSurfaceTexture10 != null) {
                videoSurfaceTexture10.currentEffectProcessEnd(this.mEffectType);
            }
            int i10 = this.mTexType;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("filter glDrawArrays after,type:");
            sb8.append(this.mEffectType);
            int iCheckGLError3 = TexGLUtils.checkGLError(i10, StringBuilderCache.release(sb8));
            if (this.mGLError == 0 && iCheckGLError3 == 0) {
                VideoSurfaceTexture videoSurfaceTexture11 = this.mSurfaceTexture;
                if (videoSurfaceTexture11 != null) {
                    videoSurfaceTexture11.setOption(19, this.mEffectType, 1);
                    if (this.mTrackEvent) {
                        this.mSurfaceTexture.getEventLogger().setViewPort(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
                        this.mSurfaceTexture.getEventLogger().setTexSize(effectTexture.getWidth(), effectTexture.getHeight());
                        this.mSurfaceTexture.getEventLogger().setUseGLBlit(1);
                    }
                }
                effectTexture.giveBack();
                return effectTextureGenTexture;
            }
            VideoSurfaceTexture videoSurfaceTexture12 = this.mSurfaceTexture;
            if (videoSurfaceTexture12 != null) {
                int i11 = this.mEffectType;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("filter glDrawArrays after,type:");
                sb9.append(this.mEffectType);
                videoSurfaceTexture12.notifyError(iCheckGLError3, i11, StringBuilderCache.release(sb9));
            }
            if (effectTextureGenTexture != null) {
                effectTextureGenTexture.giveBack();
            }
            if (frameBuffer == null) {
                effectTexture.giveBack();
                this.mGLError = -1;
                return null;
            }
            this.mGLError = -1;
        }
        return effectTexture;
    }
}
