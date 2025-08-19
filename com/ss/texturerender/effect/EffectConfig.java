package com.ss.texturerender.effect;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes47.dex */
public class EffectConfig {
    public static boolean sEnableEGLCheckSupportGL3V;
    public static boolean sTRUseVBO;
    public final String LOG_TAG;
    public int mEGLBitDepth;
    public ConcurrentHashMap<Integer, Integer> mEffectOpenMap;
    public int mTexType;
    public int openRenderDirectly;
    public boolean openSR;
    public boolean openSharpen;
    public boolean openTile;

    public int getEGLBitDepth() {
        return this.mEGLBitDepth;
    }

    public ConcurrentHashMap<Integer, Integer> getEffectConfigMap() {
        return this.mEffectOpenMap;
    }

    public int isOpenRenderDirectly() {
        return this.openRenderDirectly;
    }

    public boolean isOpenSR() {
        return this.openSR;
    }

    public boolean isOpenSharpen() {
        return this.openSharpen;
    }

    public boolean isOpenTile() {
        return this.openTile;
    }

    public int texType() {
        return this.mTexType;
    }

    public EffectConfig() {
        this(-1);
    }

    public void reset() {
        this.mEffectOpenMap.clear();
        this.openSR = false;
        this.openSharpen = false;
    }

    public boolean hasFboEffect() {
        for (Map.Entry<Integer, Integer> entry : this.mEffectOpenMap.entrySet()) {
            if (entry.getKey().intValue() != 1 && entry.getKey().intValue() != 5) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LOG_TAG);
        sb.append("[opengSR:");
        sb.append(this.openSR);
        sb.append(" opengSharpen:");
        sb.append(this.openSharpen);
        sb.append(" config:");
        sb.append(this.mEffectOpenMap.toString());
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public void setEGLBitDepth(int i) {
        this.mEGLBitDepth = i;
    }

    public EffectConfig setOpenRenderDirectly(int i) {
        this.openRenderDirectly = i;
        return this;
    }

    public EffectConfig setOpenTile(boolean z) {
        this.openTile = z;
        return this;
    }

    public void setTexType(int i) {
        this.mTexType = i;
    }

    public EffectConfig(int i) {
        this.mEffectOpenMap = new ConcurrentHashMap<>();
        this.mTexType = -1;
        this.mEGLBitDepth = 8;
        this.LOG_TAG = TextureRenderLog.getLogTag(this);
        this.mTexType = i;
    }

    public boolean getEffectOpen(int i) {
        Integer num = this.mEffectOpenMap.get(Integer.valueOf(i));
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public EffectConfig setOpenSR(boolean z) {
        this.openSR = z;
        this.mEffectOpenMap.put(5, Integer.valueOf(z ? 1 : 0));
        return this;
    }

    public EffectConfig setOpenSharpen(boolean z) {
        this.openSharpen = z;
        this.mEffectOpenMap.put(1, Integer.valueOf(z ? 1 : 0));
        return this;
    }

    public boolean isSubSet(EffectConfig effectConfig) {
        boolean zIsAsyncRelaseSurfaceTexture;
        boolean enableBmfOrLensAsyncInit;
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null) {
            enableBmfOrLensAsyncInit = manager.getEnableBmfOrLensAsyncInit();
            zIsAsyncRelaseSurfaceTexture = manager.isAsyncRelaseSurfaceTexture();
        } else {
            zIsAsyncRelaseSurfaceTexture = false;
            enableBmfOrLensAsyncInit = false;
        }
        boolean effectOpen = effectConfig.getEffectOpen(8);
        boolean effectOpen2 = getEffectOpen(8);
        if ((zIsAsyncRelaseSurfaceTexture || enableBmfOrLensAsyncInit) && this.mTexType == 0 && (effectOpen2 || effectOpen)) {
            return false;
        }
        if (enableBmfOrLensAsyncInit && this.mTexType == 0 && effectOpen == effectOpen2 && !effectOpen) {
            return true;
        }
        if (effectConfig.openSR && !this.openSR) {
            return false;
        }
        if (effectConfig.openSharpen && !this.openSharpen) {
            return false;
        }
        if (effectConfig.getEffectOpen(14) && !getEffectOpen(14)) {
            return false;
        }
        if (effectConfig.getEffectOpen(16) && !getEffectOpen(16)) {
            return false;
        }
        if (!effectConfig.openSharpen && !effectConfig.openSR && !effectConfig.getEffectOpen(14) && !effectConfig.getEffectOpen(16) && (this.openSR || this.openSharpen || getEffectOpen(14) || getEffectOpen(16))) {
            return false;
        }
        return true;
    }

    public EffectConfig setEffectOpen(int i, int i2) {
        boolean z;
        int i3 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectOpen effect:");
        sb.append(i);
        sb.append(",isOpen:");
        sb.append(i2);
        TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
        boolean z2 = false;
        if (i == 1) {
            if (i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            this.openSharpen = z;
        } else if (i == 5) {
            if (i2 == 1) {
                z2 = true;
            }
            this.openSR = z2;
        }
        this.mEffectOpenMap.put(Integer.valueOf(i), Integer.valueOf(i2));
        return this;
    }
}
