package com.ss.texturerender.effect;

import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.TextureRenderLog;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes47.dex */
public class EffectTexture {
    public final String TAG;
    public float alpha;
    public EffectTexture[] extraEffectTextures;
    public int format;
    public HardwareBuffer hardwareBuffer;
    public int height;
    public int internalFormat;
    public FilterType mMagFilterType;
    public FilterType mMinFilterType;
    public TextureWrapType mTextureWrapTypes;
    public TextureWrapType mTextureWrapTypet;
    public EffectTextureManager manager;
    public Bundle rect;
    public int sourceType;
    public int texID;
    public int texTarget;
    public int type;
    public TextureUsage usage;
    public int width;

    public enum FilterType {
        LINEAR,
        NEAREST,
        LINEAR_MIPMAP_LINEAR,
        LINEAR_MIPMAP_NEAREST,
        NEAREST_MIPMAP_LINEAR,
        NEAREST_MIPMAP_NEAREST
    }

    /* loaded from: classes8.dex */
    public enum TextureType {
        TEXTURE_2D,
        TEXTURE_2D_MULTISAMPLE,
        TEXTURE_OES
    }

    /* loaded from: classes46.dex */
    public enum TextureUsage {
        NORMAL,
        LUT_3D
    }

    public enum TextureWrapType {
        WRAP_CLAMP_TO_EDGE,
        WRAP_REPEAT,
        WRAP_MIRRORED_REPEAT
    }

    public float getAlpha() {
        return this.alpha;
    }

    public EffectTexture[] getExtraEffectTexture() {
        return this.extraEffectTextures;
    }

    public int getFormat() {
        return this.format;
    }

    public HardwareBuffer getHardwareBuffer() {
        return this.hardwareBuffer;
    }

    public int getHeight() {
        return this.height;
    }

    public int getInternalFormat() {
        return this.internalFormat;
    }

    public Bundle getRect() {
        return this.rect;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public int getTexID() {
        return this.texID;
    }

    public int getTexTarget() {
        return this.texTarget;
    }

    public int getType() {
        return this.type;
    }

    public TextureUsage getUsage() {
        return this.usage;
    }

    public int getWidth() {
        return this.width;
    }

    public void giveBack() {
        EffectTextureManager effectTextureManager = this.manager;
        if (effectTextureManager != null) {
            effectTextureManager.onTextureReturn(this);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append("[manager:");
        sb.append(this.manager);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.texID);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.texTarget);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.width);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.height);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.internalFormat);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.format);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.type);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    /* renamed from: com.ss.texturerender.effect.EffectTexture$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$texturerender$effect$EffectTexture$FilterType;
        public static final /* synthetic */ int[] $SwitchMap$com$ss$texturerender$effect$EffectTexture$TextureWrapType;

        static {
            int[] iArr = new int[TextureWrapType.values().length];
            $SwitchMap$com$ss$texturerender$effect$EffectTexture$TextureWrapType = iArr;
            try {
                iArr[TextureWrapType.WRAP_CLAMP_TO_EDGE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.EffectTexture$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$EffectTexture$TextureWrapType[TextureWrapType.WRAP_REPEAT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.texturerender.ef.EffectTexture$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$EffectTexture$TextureWrapType[TextureWrapType.WRAP_MIRRORED_REPEAT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.texturerender.ef.EffectTexture$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            int[] iArr2 = new int[FilterType.values().length];
            $SwitchMap$com$ss$texturerender$effect$EffectTexture$FilterType = iArr2;
            try {
                iArr2[FilterType.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.texturerender.ef.EffectTexture$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$EffectTexture$FilterType[FilterType.NEAREST.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.texturerender.ef.EffectTexture$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$EffectTexture$FilterType[FilterType.LINEAR_MIPMAP_LINEAR.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.texturerender.ef.EffectTexture$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$EffectTexture$FilterType[FilterType.LINEAR_MIPMAP_NEAREST.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.texturerender.ef.EffectTexture$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$EffectTexture$FilterType[FilterType.NEAREST_MIPMAP_LINEAR.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.texturerender.ef.EffectTexture$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$EffectTexture$FilterType[FilterType.NEAREST_MIPMAP_NEAREST.ordinal()] = 6;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.s.texturerender.ef.EffectTexture$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public void setAlpha(float f) {
        this.alpha = f;
    }

    public void setExtraEffectTexture(EffectTexture[] effectTextureArr) {
        this.extraEffectTextures = effectTextureArr;
    }

    public void setManager(EffectTextureManager effectTextureManager) {
        this.manager = effectTextureManager;
    }

    public void setUsage(TextureUsage textureUsage) {
        this.usage = textureUsage;
    }

    public boolean isEqualTo(EffectTexture effectTexture) {
        if (effectTexture == null || this.texID != effectTexture.texID) {
            return false;
        }
        return true;
    }

    public static int getGLWrapperType(TextureWrapType textureWrapType) {
        int i = AnonymousClass1.$SwitchMap$com$ss$texturerender$effect$EffectTexture$TextureWrapType[textureWrapType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                return 33071;
            }
            return 33648;
        }
        return 10497;
    }

    public static int getGLFilerType(FilterType filterType) {
        switch (AnonymousClass1.$SwitchMap$com$ss$texturerender$effect$EffectTexture$FilterType[filterType.ordinal()]) {
            case 1:
                return 9729;
            case 2:
                return 9728;
            case 3:
                return 9987;
            case 4:
                return 9985;
            case 5:
                return 9986;
            case 6:
                return 9984;
            default:
                return 0;
        }
    }

    public void switchFilterType(FilterType filterType, FilterType filterType2) {
        if (this.mMinFilterType != filterType || this.mMagFilterType != filterType2) {
            this.mMinFilterType = filterType;
            this.mMagFilterType = filterType2;
            GLES20.glBindTexture(this.texTarget, this.texID);
            int i = this.texTarget;
            if (i != 37120) {
                GLES20.glTexParameteri(i, 10241, getGLFilerType(filterType));
                GLES20.glTexParameteri(this.texTarget, 10240, getGLFilerType(filterType2));
            }
            GLES20.glBindTexture(this.texTarget, 0);
        }
    }

    public void switchWrapType(TextureWrapType textureWrapType, TextureWrapType textureWrapType2) {
        if (this.mTextureWrapTypes != textureWrapType || this.mTextureWrapTypet != textureWrapType2) {
            this.mTextureWrapTypes = textureWrapType;
            this.mTextureWrapTypet = textureWrapType2;
            GLES20.glBindTexture(this.texTarget, this.texID);
            GLES20.glTexParameteri(this.texTarget, 10242, getGLWrapperType(textureWrapType));
            GLES20.glTexParameteri(this.texTarget, 10243, getGLWrapperType(textureWrapType2));
            GLES20.glBindTexture(this.texTarget, 0);
        }
    }

    public EffectTexture(EffectTextureManager effectTextureManager, HardwareBuffer hardwareBuffer, int i, int i2, int i3, int i4) {
        this.usage = TextureUsage.NORMAL;
        this.alpha = 1.0f;
        TextureWrapType textureWrapType = TextureWrapType.WRAP_CLAMP_TO_EDGE;
        this.mTextureWrapTypes = textureWrapType;
        this.mTextureWrapTypet = textureWrapType;
        this.TAG = TextureRenderLog.getLogTag(this);
        this.hardwareBuffer = hardwareBuffer;
        this.manager = effectTextureManager;
        this.width = i;
        this.height = i2;
        this.format = i3;
        this.sourceType = i4;
    }

    public EffectTexture(EffectTextureManager effectTextureManager, int i, int i2, int i3, int i4, Bundle bundle) {
        this.usage = TextureUsage.NORMAL;
        this.alpha = 1.0f;
        TextureWrapType textureWrapType = TextureWrapType.WRAP_CLAMP_TO_EDGE;
        this.mTextureWrapTypes = textureWrapType;
        this.mTextureWrapTypet = textureWrapType;
        this.TAG = TextureRenderLog.getLogTag(this);
        this.manager = effectTextureManager;
        this.texID = i;
        this.width = i2;
        this.height = i3;
        this.texTarget = i4;
        FilterType filterType = FilterType.LINEAR;
        this.mMinFilterType = filterType;
        this.mMagFilterType = filterType;
        this.mTextureWrapTypes = textureWrapType;
        this.mTextureWrapTypet = textureWrapType;
        this.extraEffectTextures = null;
        this.sourceType = 1;
        this.rect = bundle;
    }

    public EffectTexture(EffectTextureManager effectTextureManager, int i, int i2, int i3, int i4, FilterType filterType, FilterType filterType2, Bundle bundle) {
        this.usage = TextureUsage.NORMAL;
        this.alpha = 1.0f;
        TextureWrapType textureWrapType = TextureWrapType.WRAP_CLAMP_TO_EDGE;
        this.mTextureWrapTypes = textureWrapType;
        this.mTextureWrapTypet = textureWrapType;
        this.TAG = TextureRenderLog.getLogTag(this);
        this.manager = effectTextureManager;
        this.texID = i;
        this.width = i2;
        this.height = i3;
        this.texTarget = i4;
        this.mMinFilterType = filterType;
        this.mMagFilterType = filterType2;
        this.mTextureWrapTypes = textureWrapType;
        this.mTextureWrapTypet = textureWrapType;
        this.extraEffectTextures = null;
        this.sourceType = 1;
        this.rect = bundle;
    }

    public EffectTexture(EffectTextureManager effectTextureManager, int i, int i2, int i3, int i4, int i5, int i6, int i7, Bundle bundle) {
        this(effectTextureManager, i, i2, i3, i4, bundle);
        this.internalFormat = i5;
        this.format = i6;
        this.type = i7;
    }
}
