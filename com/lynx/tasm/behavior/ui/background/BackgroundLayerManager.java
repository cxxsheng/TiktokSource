package com.lynx.tasm.behavior.ui.background;

import android.graphics.drawable.Drawable;
import com.lynx.tasm.behavior.LynxContext;

/* loaded from: classes46.dex */
public class BackgroundLayerManager extends LayerManager {
    @Override // com.lynx.tasm.behavior.ui.background.LayerManager
    public boolean isMask() {
        return false;
    }

    public boolean hasBackgroundLayers() {
        return hasImageLayers();
    }

    public BackgroundLayerManager(LynxContext lynxContext, Drawable drawable, float f) {
        super(lynxContext, drawable, f);
    }
}
