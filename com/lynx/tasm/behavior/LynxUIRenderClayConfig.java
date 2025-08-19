package com.lynx.tasm.behavior;

/* loaded from: classes46.dex */
public class LynxUIRenderClayConfig {
    public boolean enableClayCompatMode;
    public boolean enableDelegateWithRenderkitMode;
    public boolean enableTextureViewWithRenderkitMode;
    public int imageTextureCacheMaxLimit;
    public int lowEndImageTextureCacheMaxLimit;
    public boolean enableGLFunctorWithRenderkitMode = true;
    public boolean enableClayRecycleEngine = true;

    public int getImageTextureCacheMaxLimit() {
        return this.imageTextureCacheMaxLimit;
    }

    public int getLowEndImageTextureCacheMaxLimit() {
        return this.lowEndImageTextureCacheMaxLimit;
    }

    public boolean isEnableClayCompatMode() {
        return this.enableClayCompatMode;
    }

    public boolean isEnableClayRecycleEngine() {
        return this.enableClayRecycleEngine;
    }

    public boolean isEnableDelegateWithRenderkitMode() {
        return this.enableDelegateWithRenderkitMode;
    }

    public boolean isEnableGLFunctorWithRenderkitMode() {
        return this.enableGLFunctorWithRenderkitMode;
    }

    public boolean isEnableTextureViewWithRenderkitMode() {
        return this.enableTextureViewWithRenderkitMode;
    }

    public void setEnableClayCompatMode(boolean z) {
        this.enableClayCompatMode = z;
    }

    public void setEnableClayRecycleEngine(boolean z) {
        this.enableClayRecycleEngine = z;
    }

    public void setEnableDelegateWithRenderkitMode(boolean z) {
        this.enableDelegateWithRenderkitMode = z;
    }

    public void setEnableGLFunctorWithRenderkitMode(boolean z) {
        this.enableGLFunctorWithRenderkitMode = z;
    }

    public void setEnableTextureViewWithRenderkitMode(boolean z) {
        this.enableTextureViewWithRenderkitMode = z;
    }

    public void setImageTextureCacheMaxLimit(int i) {
        this.imageTextureCacheMaxLimit = i;
    }

    public void setLowEndImageTextureCacheMaxLimit(int i) {
        this.lowEndImageTextureCacheMaxLimit = i;
    }
}
