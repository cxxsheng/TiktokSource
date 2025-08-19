package com.ss.texturerender.effect;

import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes47.dex */
public abstract class AbsEffect {
    public final String LOG_TAG = TextureRenderLog.getLogTag(this);
    public Bundle mBundle;
    public boolean mDoClip;
    public int mEffectType;
    public int mInTextureTarget;
    public int mIsSupportClip;
    public int mIsSupportOes;
    public AbsEffect mNext;
    public int mOrder;
    public TextureRenderer mParentRender;
    public AbsEffect mPrevious;
    public boolean mRenderToScreen;
    public VideoSurfaceTexture mSurfaceTexture;
    public int mTexType;
    public boolean mTrackEvent;

    public float getFloatOption(int i) {
        return 0.0f;
    }

    public Object getOption(Bundle bundle) {
        return null;
    }

    public String getStringOption(int i) {
        return "";
    }

    public abstract EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer);

    public EffectTexture[] processWithMRT(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return null;
    }

    public void setEGLShareContext(EGLContext eGLContext) {
    }

    public void setShareEGLShareConfig(EGLConfig eGLConfig) {
    }

    public int effectType() {
        return this.mEffectType;
    }

    public Bundle getInitBundle() {
        return this.mBundle;
    }

    public AbsEffect getNextEffect() {
        return this.mNext;
    }

    public AbsEffect getPreviousEffect() {
        return this.mPrevious;
    }

    public int texType() {
        return this.mTexType;
    }

    public AbsEffect release() {
        AbsEffect absEffect = this.mNext;
        removeEffect();
        return absEffect;
    }

    public void removeEffect() {
        AbsEffect absEffect = this.mPrevious;
        if (absEffect != null) {
            absEffect.mNext = this.mNext;
        }
        AbsEffect absEffect2 = this.mNext;
        if (absEffect2 != null) {
            absEffect2.mPrevious = absEffect;
        }
        this.mNext = null;
        this.mPrevious = null;
    }

    public String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LOG_TAG);
        sb.append("[");
        sb.append(this.mOrder);
        sb.append("]->");
        AbsEffect absEffect = this.mNext;
        if (absEffect != null) {
            string = absEffect.toString();
        } else {
            string = "end";
        }
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    public void setParentRender(TextureRenderer textureRenderer) {
        this.mParentRender = textureRenderer;
    }

    public void setSurfaceTexture(VideoSurfaceTexture videoSurfaceTexture) {
        this.mSurfaceTexture = videoSurfaceTexture;
        if (videoSurfaceTexture != null) {
            this.mTexType = videoSurfaceTexture.texType();
        }
    }

    public int getIntOption(int i) {
        if (i != 10004) {
            if (i != 10005) {
                if (i != 10011) {
                    if (i != 10014) {
                        if (i != 10016) {
                            return -1;
                        }
                        return this.mIsSupportClip;
                    }
                    return this.mIsSupportOes;
                }
                return this.mOrder;
            }
            return this.mEffectType;
        }
        return this.mInTextureTarget;
    }

    public int init(Bundle bundle) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
            this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
            this.mSurfaceTexture.setOption(NitaOptAB.OPEN_ALL, this.mEffectType, "");
        }
        this.mBundle = bundle;
        return 0;
    }

    public void insertEffect(AbsEffect absEffect) {
        int i = absEffect.mOrder;
        if (i <= this.mOrder) {
            AbsEffect absEffect2 = this.mNext;
            if (absEffect2 == null) {
                this.mNext = absEffect;
                absEffect.mPrevious = this;
                return;
            } else {
                if (absEffect2.mOrder >= i) {
                    absEffect2.insertEffect(absEffect);
                    return;
                }
                absEffect.mPrevious = this;
                absEffect.mNext = absEffect2;
                this.mNext.mPrevious = absEffect;
                this.mNext = absEffect;
                return;
            }
        }
        AbsEffect absEffect3 = this.mPrevious;
        if (absEffect3 == null) {
            this.mPrevious = absEffect;
            absEffect.mNext = this;
        } else {
            if (absEffect3.mOrder >= i) {
                absEffect3.mNext = absEffect;
                absEffect.mPrevious = absEffect3;
                absEffect.mNext = this;
                this.mPrevious = absEffect;
                return;
            }
            absEffect3.insertEffect(absEffect);
        }
    }

    public void setOption(Bundle bundle) {
        AbsEffect absEffect = this.mNext;
        if (absEffect != null) {
            absEffect.setOption(bundle);
        }
    }

    public void setOption(int i, float f) {
        AbsEffect absEffect = this.mNext;
        if (absEffect != null) {
            absEffect.setOption(i, f);
        }
    }

    public void setOption(int i, Object obj) {
        AbsEffect absEffect = this.mNext;
        if (absEffect != null) {
            absEffect.setOption(i, obj);
        }
    }

    public AbsEffect(int i, int i2) {
        this.mTexType = -1;
        this.mEffectType = i2;
        this.mTexType = i;
    }

    public void setOption(int i, float[] fArr) {
        AbsEffect absEffect = this.mNext;
        if (absEffect != null) {
            absEffect.setOption(i, fArr);
        }
    }

    public void setOption(int i, int i2) {
        AbsEffect absEffect;
        if (i != 10011) {
            boolean z = true;
            if (i != 10015) {
                if (i != 10017) {
                    if (i != 10018) {
                        AbsEffect absEffect2 = this.mNext;
                        if (absEffect2 != null) {
                            absEffect2.setOption(i, i2);
                            return;
                        }
                        return;
                    }
                    if (i2 <= 0) {
                        z = false;
                    }
                    this.mTrackEvent = z;
                    return;
                }
                if (i2 <= 0) {
                    z = false;
                }
                this.mDoClip = z;
                return;
            }
            if (i2 <= 0) {
                z = false;
            }
            this.mRenderToScreen = z;
            return;
        }
        this.mOrder = i2;
        AbsEffect absEffect3 = this.mPrevious;
        if ((absEffect3 == null || i2 <= absEffect3.mOrder) && ((absEffect = this.mNext) == null || i2 >= absEffect.mOrder)) {
            return;
        }
        removeEffect();
        insertEffect(this);
    }
}
