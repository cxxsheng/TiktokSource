package com.lynx.tasm.behavior;

import com.lynx.tasm.ClayDelegate;
import com.lynx.tasm.IUIRenderCreator;

/* loaded from: classes46.dex */
public class LynxUIRenderClayCreator implements IUIRenderCreator {
    public final LynxUIRenderClayConfig config = new LynxUIRenderClayConfig();

    @Override // com.lynx.tasm.IUIRenderCreator
    public ILynxUIRenderer createLynxUIRender() {
        LynxUIRendererClay.tryInitClaySo();
        if (LynxUIRendererClay.isClayInited()) {
            return new LynxUIRendererClay(this.config);
        }
        return new LynxUIRenderer();
    }

    /* renamed from: com.lynx.tasm.behavior.LynxUIRenderClayCreator$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$ClayDelegate$RenderMode;

        static {
            int[] iArr = new int[ClayDelegate.RenderMode.values().length];
            $SwitchMap$com$lynx$tasm$ClayDelegate$RenderMode = iArr;
            try {
                iArr[ClayDelegate.RenderMode.TEXTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$tasm$ClayDelegate$RenderMode[ClayDelegate.RenderMode.SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lynx$tasm$ClayDelegate$RenderMode[ClayDelegate.RenderMode.SURFACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public LynxUIRenderClayCreator setEnableClayCompatMode(boolean z) {
        this.config.setEnableClayCompatMode(z);
        return this;
    }

    public LynxUIRenderClayCreator setEnableClayRecycleEngine(boolean z) {
        this.config.setEnableClayRecycleEngine(z);
        return this;
    }

    public LynxUIRenderClayCreator setEnableDelegateInRenderkitMode(boolean z) {
        this.config.setEnableDelegateWithRenderkitMode(z);
        return this;
    }

    public LynxUIRenderClayCreator setEnableGLFunctorInRenderkitMode(boolean z) {
        this.config.setEnableGLFunctorWithRenderkitMode(z);
        return this;
    }

    public LynxUIRenderClayCreator setImageTextureCacheMaxLimit(int i) {
        this.config.setImageTextureCacheMaxLimit(i);
        return this;
    }

    public LynxUIRenderClayCreator setLowEndImageTextureCacheMaxLimit(int i) {
        this.config.setLowEndImageTextureCacheMaxLimit(i);
        return this;
    }

    public LynxUIRenderClayCreator setUseTextureViewInRenderkitMode(boolean z) {
        this.config.setEnableTextureViewWithRenderkitMode(z);
        return this;
    }

    public LynxUIRenderClayCreator setClayRenderMode(ClayDelegate.RenderMode renderMode) {
        int i = AnonymousClass1.$SwitchMap$com$lynx$tasm$ClayDelegate$RenderMode[renderMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                setUseTextureViewInRenderkitMode(false);
                setEnableGLFunctorInRenderkitMode(false);
                return this;
            }
            setUseTextureViewInRenderkitMode(false);
            setEnableGLFunctorInRenderkitMode(true);
            return this;
        }
        setUseTextureViewInRenderkitMode(true);
        setEnableGLFunctorInRenderkitMode(false);
        return this;
    }
}
