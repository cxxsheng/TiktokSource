package com.lynx.tasm;

import com.lynx.tasm.ClayDelegate;
import com.lynx.tasm.behavior.LynxUIRenderClayCreator;
import com.lynx.tasm.behavior.LynxUIRenderCreator;

/* loaded from: classes46.dex */
public class LynxUIRendererBuilder {
    public LynxViewBuilder mLynxViewBuilder;

    public enum LynxUIRenderMode {
        Native,
        Clay
    }

    /* renamed from: com.lynx.tasm.LynxUIRendererBuilder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$LynxUIRendererBuilder$LynxUIRenderMode;

        static {
            int[] iArr = new int[LynxUIRenderMode.values().length];
            $SwitchMap$com$lynx$tasm$LynxUIRendererBuilder$LynxUIRenderMode = iArr;
            try {
                iArr[LynxUIRenderMode.Native.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$tasm$LynxUIRendererBuilder$LynxUIRenderMode[LynxUIRenderMode.Clay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public LynxUIRendererBuilder(LynxViewBuilder lynxViewBuilder) {
        this.mLynxViewBuilder = lynxViewBuilder;
    }

    public LynxUIRendererBuilder setClayRenderMode(ClayDelegate.RenderMode renderMode) {
        IUIRenderCreator uIRenderCreator = this.mLynxViewBuilder.getUIRenderCreator();
        if (uIRenderCreator instanceof LynxUIRenderClayCreator) {
            ((LynxUIRenderClayCreator) uIRenderCreator).setClayRenderMode(renderMode);
        }
        return this;
    }

    public LynxUIRendererBuilder setEnableClayCompatMode(boolean z) {
        IUIRenderCreator uIRenderCreator = this.mLynxViewBuilder.getUIRenderCreator();
        if (uIRenderCreator instanceof LynxUIRenderClayCreator) {
            ((LynxUIRenderClayCreator) uIRenderCreator).setEnableClayCompatMode(z);
        }
        return this;
    }

    public LynxUIRendererBuilder setEnableClayRecycleEngine(boolean z) {
        IUIRenderCreator uIRenderCreator = this.mLynxViewBuilder.getUIRenderCreator();
        if (uIRenderCreator instanceof LynxUIRenderClayCreator) {
            ((LynxUIRenderClayCreator) uIRenderCreator).setEnableClayRecycleEngine(z);
        }
        return this;
    }

    public LynxUIRendererBuilder setEnableDelegateInRenderkitMode(boolean z) {
        IUIRenderCreator uIRenderCreator = this.mLynxViewBuilder.getUIRenderCreator();
        if (uIRenderCreator instanceof LynxUIRenderClayCreator) {
            ((LynxUIRenderClayCreator) uIRenderCreator).setEnableDelegateInRenderkitMode(z);
        }
        return this;
    }

    public LynxUIRendererBuilder setEnableGLFunctorInRenderkitMode(boolean z) {
        IUIRenderCreator uIRenderCreator = this.mLynxViewBuilder.getUIRenderCreator();
        if (uIRenderCreator instanceof LynxUIRenderClayCreator) {
            ((LynxUIRenderClayCreator) uIRenderCreator).setEnableGLFunctorInRenderkitMode(z);
        }
        return this;
    }

    public LynxUIRendererBuilder setImageTextureCacheMaxLimit(int i) {
        IUIRenderCreator uIRenderCreator = this.mLynxViewBuilder.getUIRenderCreator();
        if (uIRenderCreator instanceof LynxUIRenderClayCreator) {
            ((LynxUIRenderClayCreator) uIRenderCreator).setImageTextureCacheMaxLimit(i);
        }
        return this;
    }

    public LynxUIRendererBuilder setLowEndImageTextureCacheMaxLimit(int i) {
        IUIRenderCreator uIRenderCreator = this.mLynxViewBuilder.getUIRenderCreator();
        if (uIRenderCreator instanceof LynxUIRenderClayCreator) {
            ((LynxUIRenderClayCreator) uIRenderCreator).setLowEndImageTextureCacheMaxLimit(i);
        }
        return this;
    }

    public LynxUIRendererBuilder setUseTextureViewInRenderkitMode(boolean z) {
        IUIRenderCreator uIRenderCreator = this.mLynxViewBuilder.getUIRenderCreator();
        if (uIRenderCreator instanceof LynxUIRenderClayCreator) {
            ((LynxUIRenderClayCreator) uIRenderCreator).setUseTextureViewInRenderkitMode(z);
        }
        return this;
    }

    public LynxUIRendererBuilder setLynxUIRenderMode(LynxUIRenderMode lynxUIRenderMode) {
        int i = AnonymousClass1.$SwitchMap$com$lynx$tasm$LynxUIRendererBuilder$LynxUIRenderMode[lynxUIRenderMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.mLynxViewBuilder.setUIRenderCreator(new LynxUIRenderClayCreator());
            }
            return this;
        }
        this.mLynxViewBuilder.setUIRenderCreator(new LynxUIRenderCreator());
        return this;
    }
}
